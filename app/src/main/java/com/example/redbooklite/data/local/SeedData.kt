package com.example.redbooklite.data.local

import com.example.redbooklite.model.Note

object SeedData {

    fun generate(): List<Note> {
        return listOf(
            Note(
                id = "seed_01",
                title = "夏日的晚风与橘子汽水",
                body = "夏天的傍晚，坐在阳台上喝一瓶冰镇的橘子汽水，看着天空从橙红色渐变成深蓝。这一刻，时间仿佛凝固了。",
                coverUri = "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=400&h=533&fit=crop",
                author = "旅行者小张",
                likeCount = 128
            ),
            Note(
                id = "seed_02",
                title = "周末的咖啡馆",
                body = "藏在弄堂深处的小咖啡馆，老板养了三只猫。手冲咖啡配上刚出炉的可颂，这样的周末太美好了。",
                coverUri = "https://images.unsplash.com/photo-1501339847302-ac426a4a7cbb?w=400&h=533&fit=crop",
                author = "咖啡爱好者",
                likeCount = 56
            ),
            Note(
                id = "seed_03",
                title = "山间徒步日记",
                body = "从清晨出发，穿过竹林和小溪，最终在日落前登顶。山顶的风景让一切疲惫都值得了。",
                coverUri = "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?w=400&h=533&fit=crop",
                author = "户外达人Leo",
                likeCount = 203
            ),
            Note(
                id = "seed_04",
                title = "一束花的仪式感",
                body = "路过花店买了一束洋甘菊，插在窗边的玻璃瓶里。阳光透过花瓣，整个房间都温柔了起来。",
                coverUri = "https://images.unsplash.com/photo-1490750967868-88aa4f44baee?w=400&h=533&fit=crop",
                author = "花艺师小雨",
                likeCount = 89
            ),
            Note(
                id = "seed_05",
                title = "深夜厨房：番茄意面",
                body = "半夜饿了，用冰箱里仅剩的番茄、大蒜和意面做了份简单又美味的宵夜。秘密是多放黑胡椒和帕玛森芝士。",
                coverUri = "https://images.unsplash.com/photo-1473093295043-cdd812d0e601?w=400&h=533&fit=crop",
                author = "深夜食堂主厨",
                likeCount = 167
            ),
            Note(
                id = "seed_06",
                title = "老街的记忆",
                body = "青石板路，斑驳的墙壁，老奶奶坐在门口摇着蒲扇。这条老街承载了几代人的回忆，每次来都有不同的感受。",
                coverUri = "https://images.unsplash.com/photo-1449824913935-59a10b8d2000?w=400&h=533&fit=crop",
                author = "城市漫游者",
                likeCount = 145
            ),
            Note(
                id = "seed_07",
                title = "云朵收藏家",
                body = "今天下午的云特别好看，像一团团棉花糖飘在蓝天上。用手机随手拍了几张，分享给你们。",
                coverUri = "https://images.unsplash.com/photo-1534088568595-a066f410bcda?w=400&h=533&fit=crop",
                author = "天空观察员",
                likeCount = 312
            ),
            Note(
                id = "seed_08",
                title = "读书笔记：追风筝的人",
                body = "'为你，千千万万遍。' 重读这本书，依然被哈桑的忠诚深深打动。有些故事，值得反复品味。",
                coverUri = "https://images.unsplash.com/photo-1544947950-fa07a98d237f?w=400&h=533&fit=crop",
                author = "书虫小婉",
                likeCount = 78
            ),
            Note(
                id = "seed_09",
                title = "健身三个月的蜕变",
                body = "从最开始只能跑1公里到现在轻松5公里，体重减了8公斤。坚持真的能带来改变！继续加油！",
                coverUri = "https://images.unsplash.com/photo-1571019613454-1cb2f99b2d8b?w=400&h=533&fit=crop",
                author = "健身小白逆袭中",
                likeCount = 432
            ),
            Note(
                id = "seed_10",
                title = "秋日穿搭分享",
                body = "卡其色风衣 + 白色针织衫 + 直筒牛仔裤，秋天最舒服的搭配就是它了。简单大方又保暖。",
                coverUri = "https://images.unsplash.com/photo-1445205170230-053b83016050?w=400&h=533&fit=crop",
                author = "穿搭博主Amber",
                likeCount = 256
            ),
            Note(
                id = "seed_11",
                title = "自制手账入门",
                body = "买了胶带、贴纸和各种颜色的笔，正式开始我的手账之旅！第一页记录的是今天的to-do list和小确幸。",
                coverUri = "https://images.unsplash.com/photo-1517842645767-c639042777db?w=400&h=533&fit=crop",
                author = "手账新手",
                likeCount = 94
            ),
            Note(
                id = "seed_12",
                title = "家是避风港",
                body = "窗外下着大雨，我在房间里窝在被子里看电影。这种天气最适合宅家了，谁懂啊！",
                coverUri = "https://images.unsplash.com/photo-1484154218962-a197022b5858?w=400&h=533&fit=crop",
                author = "宅家达人",
                likeCount = 188
            ),
            Note(
                id = "seed_13",
                title = "城市夜景拍摄技巧",
                body = "用三脚架 + 长曝光，就能拍出流光溢彩的夜景大片。教程已发在评论区，记得点赞收藏哦~",
                coverUri = "https://images.unsplash.com/photo-1477959858617-67f85cf4f1df?w=400&h=533&fit=crop",
                author = "摄影师阿杰",
                likeCount = 521
            ),
            Note(
                id = "seed_14",
                title = "一个人的火锅也要仪式感",
                body = "小电锅 + 自己喜欢的食材 = 完美的单人火锅。虾滑、毛肚、肥牛卷，一样都不能少！",
                coverUri = "https://images.unsplash.com/photo-1504674900247-0877df9cc836?w=400&h=533&fit=crop",
                author = "美食猎人",
                likeCount = 278
            ),
            Note(
                id = "seed_15",
                title = "新手养猫指南",
                body = "接回小猫咪之前，猫砂盆、猫抓板、猫粮、食碗水碗、指甲剪都要提前准备好。最重要的是，做好陪它一辈子的决心。",
                coverUri = "https://images.unsplash.com/photo-1514888286974-6c03e2ca1dba?w=400&h=533&fit=crop",
                author = "铲屎官小陈",
                likeCount = 345
            ),
            Note(
                id = "seed_16",
                title = "海边日出",
                body = "凌晨四点半起床，驱车一小时到海边。当太阳从海平面升起的那一刻，所有的困意都消失了。",
                coverUri = "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?w=400&h=533&fit=crop",
                author = "追光者",
                likeCount = 189
            ),
            Note(
                id = "seed_17",
                title = "极简生活的第30天",
                body = "断舍离了一大批东西后，房间变得干净整洁，心情也舒畅了很多。少即是多，生活真的不需要那么多杂物。",
                coverUri = "https://images.unsplash.com/photo-1494438639946-1ebd1d20bf85?w=400&h=533&fit=crop",
                author = "极简主义者",
                likeCount = 156
            ),
            Note(
                id = "seed_18",
                title = "绿植养护小技巧",
                body = "养了半年的龟背竹终于长出新叶子了！关键是用疏松透气的土壤，浇水见干见湿，放在散射光充足的地方。",
                coverUri = "https://images.unsplash.com/photo-1483794344563-d27a8d18014e?w=400&h=533&fit=crop",
                author = "植物爱好者",
                likeCount = 112
            )
        )
    }
}
