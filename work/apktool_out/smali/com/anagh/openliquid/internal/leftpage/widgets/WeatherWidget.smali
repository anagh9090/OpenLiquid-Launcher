.class public Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;
.super Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;
.source "SourceFile"


# static fields
.field public static final synthetic A1:I


# instance fields
.field public final z1:LX3/k;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 6

    const/4 v4, 0x2

    const v5, 0x7f0d0124

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    .line 3
    invoke-direct/range {v0 .. v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;III)V

    .line 4
    iget-object p1, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->c1:Landroid/view/View;

    const p2, 0x7f0a01f2

    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    new-instance p2, Landroidx/recyclerview/widget/GridLayoutManager;

    const/4 p3, 0x0

    const/4 v1, 0x6

    invoke-direct {p2, v1, p3}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(II)V

    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    const/4 p2, 0x1

    .line 6
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    const/4 p2, 0x0

    .line 7
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 8
    new-instance p2, LX3/k;

    iget-object p3, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    invoke-direct {p2, p3}, LX3/k;-><init>(Landroid/content/Context;)V

    iput-object p2, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;->z1:LX3/k;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->K0()V

    return-void
.end method

.method private setListHourlyForecast(Ljava/util/List;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/anagh/weather/model/openweathermodel/Hourly;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_5

    .line 2
    .line 3
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_5

    .line 8
    .line 9
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_4

    .line 14
    .line 15
    :cond_0
    invoke-static {}, Lcom/anagh/weather/network/n;->r()Ljava/text/SimpleDateFormat;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x6

    .line 24
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    new-instance v2, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    :goto_0
    if-ge v4, v1, :cond_4

    .line 36
    .line 37
    invoke-interface {p1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v5

    .line 41
    check-cast v5, Lcom/anagh/weather/model/openweathermodel/Hourly;

    .line 42
    .line 43
    if-nez v5, :cond_1

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_1
    new-instance v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;

    .line 47
    .line 48
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getDt()J

    .line 52
    .line 53
    .line 54
    move-result-wide v7

    .line 55
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 56
    .line 57
    .line 58
    move-result-object v7

    .line 59
    invoke-virtual {v0, v7}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v7

    .line 63
    iput-object v7, v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->a:Ljava/lang/String;

    .line 64
    .line 65
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getMain()Lcom/anagh/weather/model/openweathermodel/Main;

    .line 66
    .line 67
    .line 68
    move-result-object v7

    .line 69
    new-instance v8, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    if-eqz v7, :cond_2

    .line 75
    .line 76
    invoke-virtual {v7}, Lcom/anagh/weather/model/openweathermodel/Main;->getTemp()I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    goto :goto_1

    .line 81
    :cond_2
    const/4 v7, 0x0

    .line 82
    :goto_1
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const/16 v7, 0xb0

    .line 86
    .line 87
    invoke-static {v7}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v7

    .line 91
    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    .line 93
    .line 94
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 95
    .line 96
    .line 97
    move-result-object v7

    .line 98
    iput-object v7, v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->b:Ljava/lang/String;

    .line 99
    .line 100
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getWeather()Ljava/util/List;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    if-eqz v5, :cond_3

    .line 105
    .line 106
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    if-nez v7, :cond_3

    .line 111
    .line 112
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object v7

    .line 116
    if-eqz v7, :cond_3

    .line 117
    .line 118
    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    check-cast v5, Lcom/anagh/weather/model/openweathermodel/Weather;

    .line 123
    .line 124
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Weather;->getId()I

    .line 125
    .line 126
    .line 127
    move-result v7

    .line 128
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/Weather;->getIcon()Ljava/lang/String;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    invoke-static {v7, v5}, Lcom/anagh/weather/network/n;->q(ILjava/lang/String;)I

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    iput v5, v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->c:I

    .line 137
    .line 138
    goto :goto_2

    .line 139
    :cond_3
    const v5, 0x7f0800cf

    .line 140
    .line 141
    .line 142
    iput v5, v6, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->c:I

    .line 143
    .line 144
    :goto_2
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    :goto_3
    add-int/lit8 v4, v4, 0x1

    .line 148
    .line 149
    goto :goto_0

    .line 150
    :cond_4
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    if-nez p1, :cond_5

    .line 155
    .line 156
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;->z1:LX3/k;

    .line 157
    .line 158
    if-eqz p1, :cond_5

    .line 159
    .line 160
    new-instance p1, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;

    .line 161
    .line 162
    const/4 v0, 0x1

    .line 163
    invoke-direct {p1, p0, v2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;Ljava/util/ArrayList;I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0, p1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 167
    .line 168
    .line 169
    :cond_5
    :goto_4
    return-void
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method


# virtual methods
.method public final J0()V
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_9

    .line 4
    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;->z1:LX3/k;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_5

    .line 10
    .line 11
    :cond_0
    const-string v1, "daily_weather_day"

    .line 12
    .line 13
    invoke-virtual {v0, v1}, Lw3/k0;->e(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 18
    .line 19
    const-string v2, "daily_weather_temp_low"

    .line 20
    .line 21
    invoke-virtual {v1, v2}, Lw3/k0;->e(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 26
    .line 27
    const-string v3, "hourly_weather_codes"

    .line 28
    .line 29
    invoke-virtual {v2, v3}, Lw3/k0;->c(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 34
    .line 35
    const-string v4, "hourly_weather_icons"

    .line 36
    .line 37
    invoke-virtual {v3, v4}, Lw3/k0;->e(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    const/4 v5, 0x0

    .line 46
    if-nez v4, :cond_1

    .line 47
    .line 48
    move-object v6, v5

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 51
    .line 52
    const-string v7, "daily_weather_drawable_id"

    .line 53
    .line 54
    invoke-virtual {v6, v7}, Lw3/k0;->c(Ljava/lang/String;)Ljava/util/ArrayList;

    .line 55
    .line 56
    .line 57
    move-result-object v6

    .line 58
    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    if-nez v7, :cond_8

    .line 63
    .line 64
    const/4 v7, 0x0

    .line 65
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v8

    .line 69
    check-cast v8, Ljava/lang/CharSequence;

    .line 70
    .line 71
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    if-nez v8, :cond_8

    .line 76
    .line 77
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v9

    .line 85
    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    const/4 v9, 0x6

    .line 90
    invoke-static {v9, v8}, Ljava/lang/Math;->min(II)I

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-nez v4, :cond_2

    .line 95
    .line 96
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    move-result v9

    .line 100
    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    .line 101
    .line 102
    .line 103
    move-result v8

    .line 104
    goto :goto_1

    .line 105
    :cond_2
    if-eqz v6, :cond_3

    .line 106
    .line 107
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 108
    .line 109
    .line 110
    move-result v9

    .line 111
    if-nez v9, :cond_3

    .line 112
    .line 113
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 114
    .line 115
    .line 116
    move-result v9

    .line 117
    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    .line 118
    .line 119
    .line 120
    move-result v8

    .line 121
    :cond_3
    :goto_1
    new-instance v9, Ljava/util/ArrayList;

    .line 122
    .line 123
    invoke-direct {v9, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 124
    .line 125
    .line 126
    :goto_2
    if-ge v7, v8, :cond_7

    .line 127
    .line 128
    new-instance v10, Lcom/anagh/openliquid/internal/leftpage/widgets/l;

    .line 129
    .line 130
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v11

    .line 137
    check-cast v11, Ljava/lang/String;

    .line 138
    .line 139
    iput-object v11, v10, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->a:Ljava/lang/String;

    .line 140
    .line 141
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v11

    .line 145
    check-cast v11, Ljava/lang/String;

    .line 146
    .line 147
    iput-object v11, v10, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->b:Ljava/lang/String;

    .line 148
    .line 149
    if-nez v4, :cond_5

    .line 150
    .line 151
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 152
    .line 153
    .line 154
    move-result v11

    .line 155
    if-ge v7, v11, :cond_4

    .line 156
    .line 157
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v11

    .line 161
    check-cast v11, Ljava/lang/String;

    .line 162
    .line 163
    goto :goto_3

    .line 164
    :cond_4
    move-object v11, v5

    .line 165
    :goto_3
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 166
    .line 167
    .line 168
    move-result-object v12

    .line 169
    check-cast v12, Ljava/lang/Integer;

    .line 170
    .line 171
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 172
    .line 173
    .line 174
    move-result v12

    .line 175
    invoke-static {v12, v11}, Lcom/anagh/weather/network/n;->q(ILjava/lang/String;)I

    .line 176
    .line 177
    .line 178
    move-result v11

    .line 179
    iput v11, v10, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->c:I

    .line 180
    .line 181
    goto :goto_4

    .line 182
    :cond_5
    const v11, 0x7f0800cf

    .line 183
    .line 184
    .line 185
    if-eqz v6, :cond_6

    .line 186
    .line 187
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 188
    .line 189
    .line 190
    move-result v12

    .line 191
    if-ge v7, v12, :cond_6

    .line 192
    .line 193
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 194
    .line 195
    .line 196
    move-result-object v12

    .line 197
    check-cast v12, Ljava/lang/Integer;

    .line 198
    .line 199
    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    .line 200
    .line 201
    .line 202
    move-result v12

    .line 203
    invoke-static {v12, v11}, Lcom/anagh/weather/network/n;->C(II)I

    .line 204
    .line 205
    .line 206
    move-result v11

    .line 207
    iput v11, v10, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->c:I

    .line 208
    .line 209
    goto :goto_4

    .line 210
    :cond_6
    iput v11, v10, Lcom/anagh/openliquid/internal/leftpage/widgets/l;->c:I

    .line 211
    .line 212
    :goto_4
    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 213
    .line 214
    .line 215
    add-int/lit8 v7, v7, 0x1

    .line 216
    .line 217
    goto :goto_2

    .line 218
    :cond_7
    new-instance v0, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;

    .line 219
    .line 220
    const/4 v1, 0x0

    .line 221
    invoke-direct {v0, p0, v9, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/g0;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;Ljava/util/ArrayList;I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p0, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 225
    .line 226
    .line 227
    :cond_8
    if-eqz v4, :cond_9

    .line 228
    .line 229
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 230
    .line 231
    if-eqz v0, :cond_9

    .line 232
    .line 233
    new-instance v1, Lcom/anagh/openliquid/internal/leftpage/widgets/h0;

    .line 234
    .line 235
    const/4 v2, 0x0

    .line 236
    invoke-direct {v1, p0, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/h0;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;I)V

    .line 237
    .line 238
    .line 239
    invoke-static {v0, v1}, Lcom/anagh/weather/network/n;->D(Landroid/content/Context;Ljava/lang/Runnable;)V

    .line 240
    .line 241
    .line 242
    :cond_9
    :goto_5
    return-void
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public final e(Lcom/anagh/weather/model/openweathermodel/HourlyResponse;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v0}, Lcom/anagh/weather/network/n;->f(Landroid/content/Context;)J

    .line 11
    .line 12
    .line 13
    move-result-wide v0

    .line 14
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->o1:J

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->getList()Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    if-eqz p1, :cond_1

    .line 21
    .line 22
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    invoke-direct {p0, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/WeatherWidget;->setListHourlyForecast(Ljava/util/List;)V

    .line 29
    .line 30
    .line 31
    :cond_1
    :goto_0
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
