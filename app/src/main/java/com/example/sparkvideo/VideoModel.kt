package com.example.sparkvideo

/**
 * 星火点播项目 - 核心视频数据模型（小抽屉）
 * 这里的每一个变量名，都必须和 test.json 里的键值（Key）完全一模一样！
 */
data class VideoModel(
    val vod_id: String,       // 视频唯一身份证号 (对应 1001)
    val vod_name: String,     // 视频名称 (对应 流浪地球 4K版)
    val vod_pic: String,      // 视频海报图片网络地址
    val vod_play_url: String  // 播放线路与真正的视频流流向
)
