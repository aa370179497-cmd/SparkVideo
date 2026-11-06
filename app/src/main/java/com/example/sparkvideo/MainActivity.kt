package com.example.sparkvideo

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.json.JSONArray
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader

class MainActivity : AppCompatActivity() {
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

            // 默认取出第一部片子展示到手机屏幕上
            if (jsonArray.length() > 0) {
                val firstObject = jsonArray.get(0) as JSONObject
                val firstMovieName = firstObject.getString("vod_name")

                val tvMovieName = findViewById<TextView>(R.id.tvMovieName)
                tvMovieName.text = firstMovieName
            }

            // 3. 在后台 Logcat 里整整齐齐打印出来
            var idx = 0
            while (idx < jsonArray.length()) {
                // 🚀 核心改动：用最单纯的 get(idx) 配合强制转换，彻底绕开 getJSonObject 的拼写大坑！
                val jsonObject = jsonArray.get(idx) as JSONObject
                val id = jsonObject.getString("vod_id")
                val name = jsonObject.getString("vod_name")
                val pic = jsonObject.getString("vod_pic")
                val url = jsonObject.getString("vod_play_url")

                Log.d("SparkProject", "=== 星火点播多数据引擎已成功加载 ===")
                Log.d("SparkProject", "【影片序号】-> " + idx)
                Log.d("SparkProject", "【成功提取视频ID】-> " + id)
                Log.d("SparkProject", "【成功提取视频名称】-> " + name)
                Log.d("SparkProject", "【成功提取海报地址】-> " + pic)
                Log.d("SparkProject", "【成功提取播放链接】-> " + url)

                idx = idx + 1
            }

        } catch (e: Exception) {
            Log.e("SparkProject", "解析点播接口失败，内鬼原因: " + e.message)
        }
    }
}
