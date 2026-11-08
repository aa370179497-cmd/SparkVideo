package com.example.sparkvideo

import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

class MainActivity : AppCompatActivity() {

    // 🚀 声明我们强大的谷歌万能解码芯片 ExoPlayer
    private var player: ExoPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        try {
            // 1. 读取本地影视数据库
            val assetManager = assets
            val inputStream = assetManager.open("test.json")
            val reader = BufferedReader(InputStreamReader(inputStream))
            val stringBuilder = StringBuilder()
            var line: String? = reader.readLine()
            while (line != null) {
                stringBuilder.append(line)
                line = reader.readLine()
            }
            val jsonString = stringBuilder.toString()

            // 2. 解析多部大片合集
            val jsonArray = JSONArray(jsonString)
            var currentMovieName = "未知电影"

            // 🚀 大哥找的真超清大片网址！我们直接用最稳妥的变量焊死它！
            val myRealVideoUrl = "https://www.sudytech.com/_upload/article/videos/4a/d4/1249306e42068b955eb855cf3410/4aa29840-e7f3-4063-a8ab-ac6e83f99bfb.mp4"

            // 默认取出第一部片子展示到手机屏幕上
            if (jsonArray.length() > 0) {
                val firstObject = jsonArray.get(0) as JSONObject
                currentMovieName = firstObject.getString("vod_name")

                val tvMovieName = findViewById<TextView>(R.id.tvMovieName)
                tvMovieName.text = currentMovieName
            }

            // 3. 在后台 Logcat 里整整齐齐打印出来
            var idx = 0
            while (idx < jsonArray.length()) {
                val jsonObject = jsonArray.get(idx) as JSONObject
                val id = jsonObject.getString("vod_id")
                val name = jsonObject.getString("vod_name")
                Log.d("SparkProject", "【引擎成功预加载】-> " + name)
                idx = idx + 1
            }

            // 🚀 4. 【万能影院总控通电】初始化 ExoPlayer 核心设备
            val playerView = findViewById<PlayerView>(R.id.playerView)
            val btnPlay = findViewById<Button>(R.id.btnPlay)

            // 实例化我们的万能解码芯片，并把它塞进屏幕上的 PlayerView 放映厅窗口里
            player = ExoPlayer.Builder(this).build()
            playerView.player = player

            btnPlay.setOnClickListener {
                Log.d("SparkProject", ">>> 大哥核动力点火成功！万能解码芯片启动...")
                Log.d("SparkProject", ">>> 正在强行灌入苏迪科技真超清大片流：" + myRealVideoUrl)

                // 将大片直链打包成万能引擎认识的 MediaItem
                val mediaItem = MediaItem.fromUri(Uri.parse(myRealVideoUrl))

                player?.setMediaItem(mediaItem)
                player?.prepare() // 芯片全速缓冲
                player?.play()    // 正式起飞播放！
            }

        } catch (e: Exception) {
            Log.e("SparkProject", "解析点播接口失败，内鬼原因: " + e.message)
        }
    }

    // 💡 极其严谨的安全动作：当 App 退出时，我们要安全断开解码芯片，防爆防卡死
    override fun onDestroy() {
        super.onDestroy()
        player?.release()
        player = null
    }
}
