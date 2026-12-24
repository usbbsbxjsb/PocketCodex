package com.pocketcodex

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.ComponentName
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private val purple = Color.rgb(103, 80, 164)
    private fun dp(v: Int) = (v * resources.displayMetrics.density).toInt()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(16, 19, 26)
        window.navigationBarColor = Color.rgb(16, 19, 26)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(28), dp(22), dp(22))
            setBackgroundColor(Color.rgb(16, 19, 26))
        }
        val title = TextView(this).apply {
            text = "PocketCodex"
            textSize = 30f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER_VERTICAL
        }
        val subtitle = TextView(this).apply {
            text = "你的手机 AI 编程入口"
            textSize = 15f
            setTextColor(Color.LTGRAY)
            setPadding(0, dp(6), 0, dp(24))
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(actionButton("初始化 / 检查环境", "bash", "-lc", "if ! command -v node >/dev/null 2>&1; then echo '请先在 Termux 安装 Node.js：pkg install nodejs'; else echo 'Node.js 已安装'; fi; if ! command -v codex >/dev/null 2>&1; then echo 'Codex CLI 尚未安装。可运行：npm i -g @openai/codex'; else codex --version; fi; echo; echo '如需安装 Codex CLI，请在 Termux 中运行：npm i -g @openai/codex'"))
        root.addView(actionButton("打开 Termux", "am", "start", "-n", "com.termux/.app.TermuxActivity"))
        root.addView(actionButton("运行 Codex", "bash", "-lc", "if command -v codex >/dev/null 2>&1; then codex; else echo '尚未安装 Codex CLI。请先在 Termux 运行：npm i -g @openai/codex'; fi"))
        val note = TextView(this).apply {
            text = "使用说明\n1. 请先安装并打开 Termux。\n2. 在 Termux 中安装 Node.js：pkg install nodejs\n3. 安装 Codex CLI：npm i -g @openai/codex\n4. 在 Termux 中完成 Codex 登录。\n\n说明：此版本是轻量启动器，命令由 Termux 执行；终端交互和输出仍在 Termux 中显示。"
            textSize = 14f
            setTextColor(Color.rgb(205, 210, 220))
            setPadding(0, dp(24), 0, 0)
            setLineSpacing(dp(5).toFloat(), 1f)
        }
        root.addView(note)
        val scroll = ScrollView(this).apply { addView(root) }
        setContentView(scroll)
    }

    private fun actionButton(label: String, vararg command: String): Button = Button(this).apply {
        text = label
        isAllCaps = false
        setTextColor(Color.WHITE)
        setBackgroundTintList(android.content.res.ColorStateList.valueOf(purple))
        val params = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54))
        params.bottomMargin = dp(12)
        layoutParams = params
        setOnClickListener { runInTermux(command.toList()) }
    }

    private fun runInTermux(command: List<String>) {
        try {
            val intent = Intent("com.termux.RUN_COMMAND").apply {
                component = ComponentName("com.termux", "com.termux.app.RunCommandService")
                putExtra("com.termux.RUN_COMMAND_PATH", "/data/data/com.termux/files/usr/bin/" + command.first())
                putExtra("com.termux.RUN_COMMAND_ARGUMENTS", command.drop(1).toTypedArray())
                putExtra("com.termux.RUN_COMMAND_WORKDIR", "/data/data/com.termux/files/home")
                putExtra("com.termux.RUN_COMMAND_BACKGROUND", false)
            }
            startService(intent)
            Toast.makeText(this, "命令已发送到 Termux，请查看 Termux 窗口", Toast.LENGTH_LONG).show()
        } catch (e: Exception) {
            Toast.makeText(this, "无法启动 Termux。请确认已安装 Termux，并在其设置中允许外部应用执行命令。", Toast.LENGTH_LONG).show()
        }
    }
}
