.class public final synthetic Lcom/anagh/openliquid/internal/leftpage/widgets/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c;->l:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance v0, Ln/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, v1}, Ln/a;-><init>(I)V

    .line 10
    .line 11
    .line 12
    sget-object v1, Lp0/c;->a:Lcom/bumptech/glide/manager/e;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c;->l:Landroid/content/Context;

    .line 16
    .line 17
    invoke-static {v3, v0, v1, v2}, Lp0/c;->t(Landroid/content/Context;Ljava/util/concurrent/Executor;Lp0/b;Z)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :pswitch_0
    new-instance v4, Ljava/util/concurrent/ThreadPoolExecutor;

    .line 22
    .line 23
    sget-object v9, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 24
    .line 25
    new-instance v10, Ljava/util/concurrent/LinkedBlockingQueue;

    .line 26
    .line 27
    invoke-direct {v10}, Ljava/util/concurrent/LinkedBlockingQueue;-><init>()V

    .line 28
    .line 29
    .line 30
    const/4 v6, 0x1

    .line 31
    const-wide/16 v7, 0x0

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-direct/range {v4 .. v10}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    .line 35
    .line 36
    .line 37
    new-instance v0, Lcom/anagh/openliquid/internal/leftpage/widgets/c;

    .line 38
    .line 39
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c;->l:Landroid/content/Context;

    .line 40
    .line 41
    const/4 v2, 0x3

    .line 42
    invoke-direct {v0, v1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/c;-><init>(Landroid/content/Context;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :pswitch_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c;->l:Landroid/content/Context;

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    const/4 v2, 0x0

    .line 53
    :try_start_0
    new-instance v3, Ljava/io/File;

    .line 54
    .line 55
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    const-string v5, "current_weather.json"

    .line 60
    .line 61
    invoke-direct {v3, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    const-class v4, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 65
    .line 66
    invoke-static {v3, v4}, Lcom/anagh/weather/network/n;->A(Ljava/io/File;Ljava/lang/Class;)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    check-cast v3, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 71
    .line 72
    if-eqz v3, :cond_0

    .line 73
    .line 74
    invoke-static {v0}, Lcom/anagh/weather/network/n;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v4

    .line 78
    invoke-static {v0}, Lcom/anagh/weather/network/n;->k(Landroid/content/Context;)Ljava/lang/String;

    .line 79
    .line 80
    .line 81
    move-result-object v5

    .line 82
    invoke-static {v0, v4, v3, v5}, Lcom/anagh/weather/network/n;->I(Landroid/content/Context;Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 83
    .line 84
    .line 85
    const/4 v3, 0x1

    .line 86
    goto :goto_0

    .line 87
    :catchall_0
    move-exception v0

    .line 88
    const/4 v3, 0x0

    .line 89
    goto :goto_3

    .line 90
    :cond_0
    const/4 v3, 0x0

    .line 91
    :goto_0
    :try_start_1
    new-instance v4, Ljava/io/File;

    .line 92
    .line 93
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    .line 94
    .line 95
    .line 96
    move-result-object v5

    .line 97
    const-string v6, "hourly_weather.json"

    .line 98
    .line 99
    invoke-direct {v4, v5, v6}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    const-class v5, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 103
    .line 104
    invoke-static {v4, v5}, Lcom/anagh/weather/network/n;->A(Ljava/io/File;Ljava/lang/Class;)Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object v4

    .line 108
    check-cast v4, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 109
    .line 110
    if-eqz v4, :cond_1

    .line 111
    .line 112
    invoke-static {v0, v4}, Lcom/anagh/weather/network/n;->K(Landroid/content/Context;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;)V

    .line 113
    .line 114
    .line 115
    const/4 v3, 0x1

    .line 116
    goto :goto_1

    .line 117
    :catchall_1
    move-exception v0

    .line 118
    goto :goto_3

    .line 119
    :cond_1
    :goto_1
    if-eqz v3, :cond_2

    .line 120
    .line 121
    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 122
    .line 123
    .line 124
    move-result-object v0

    .line 125
    const-string v4, "weather_shared_cache_meta"

    .line 126
    .line 127
    invoke-virtual {v0, v4, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    const-string v4, "cache_version"

    .line 132
    .line 133
    const-wide/16 v5, 0x0

    .line 134
    .line 135
    invoke-interface {v0, v4, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 136
    .line 137
    .line 138
    move-result-wide v4

    .line 139
    const-wide/16 v6, 0x1

    .line 140
    .line 141
    add-long/2addr v4, v6

    .line 142
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 143
    .line 144
    .line 145
    move-result-object v0

    .line 146
    const-string v6, "cache_version"

    .line 147
    .line 148
    invoke-interface {v0, v6, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 153
    .line 154
    .line 155
    :cond_2
    sget-object v4, Lcom/anagh/weather/network/n;->E:Ljava/lang/Object;

    .line 156
    .line 157
    monitor-enter v4

    .line 158
    :try_start_2
    sput-boolean v1, Lcom/anagh/weather/network/n;->D:Z

    .line 159
    .line 160
    new-instance v0, Ljava/util/ArrayList;

    .line 161
    .line 162
    sget-object v1, Lcom/anagh/weather/network/n;->F:Ljava/util/ArrayList;

    .line 163
    .line 164
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 165
    .line 166
    .line 167
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 168
    .line 169
    .line 170
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 171
    if-eqz v3, :cond_3

    .line 172
    .line 173
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 174
    .line 175
    .line 176
    move-result v1

    .line 177
    :goto_2
    if-ge v2, v1, :cond_3

    .line 178
    .line 179
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    add-int/lit8 v2, v2, 0x1

    .line 184
    .line 185
    check-cast v3, Ljava/lang/Runnable;

    .line 186
    .line 187
    :try_start_3
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 188
    .line 189
    .line 190
    goto :goto_2

    .line 191
    :catchall_2
    nop

    .line 192
    goto :goto_2

    .line 193
    :catchall_3
    move-exception v0

    .line 194
    :try_start_4
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 195
    throw v0

    .line 196
    :goto_3
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    .line 197
    .line 198
    .line 199
    sget-object v4, Lcom/anagh/weather/network/n;->E:Ljava/lang/Object;

    .line 200
    .line 201
    monitor-enter v4

    .line 202
    :try_start_6
    sput-boolean v1, Lcom/anagh/weather/network/n;->D:Z

    .line 203
    .line 204
    new-instance v0, Ljava/util/ArrayList;

    .line 205
    .line 206
    sget-object v1, Lcom/anagh/weather/network/n;->F:Ljava/util/ArrayList;

    .line 207
    .line 208
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 212
    .line 213
    .line 214
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    .line 215
    if-eqz v3, :cond_3

    .line 216
    .line 217
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    :goto_4
    if-ge v2, v1, :cond_3

    .line 222
    .line 223
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 224
    .line 225
    .line 226
    move-result-object v3

    .line 227
    add-int/lit8 v2, v2, 0x1

    .line 228
    .line 229
    check-cast v3, Ljava/lang/Runnable;

    .line 230
    .line 231
    :try_start_7
    invoke-interface {v3}, Ljava/lang/Runnable;->run()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 232
    .line 233
    .line 234
    goto :goto_4

    .line 235
    :catchall_4
    nop

    .line 236
    goto :goto_4

    .line 237
    :cond_3
    return-void

    .line 238
    :catchall_5
    move-exception v0

    .line 239
    :try_start_8
    monitor-exit v4
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    .line 240
    throw v0

    .line 241
    :catchall_6
    move-exception v0

    .line 242
    sget-object v4, Lcom/anagh/weather/network/n;->E:Ljava/lang/Object;

    .line 243
    .line 244
    monitor-enter v4

    .line 245
    :try_start_9
    sput-boolean v1, Lcom/anagh/weather/network/n;->D:Z

    .line 246
    .line 247
    new-instance v1, Ljava/util/ArrayList;

    .line 248
    .line 249
    sget-object v5, Lcom/anagh/weather/network/n;->F:Ljava/util/ArrayList;

    .line 250
    .line 251
    invoke-direct {v1, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 252
    .line 253
    .line 254
    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    .line 255
    .line 256
    .line 257
    monitor-exit v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    .line 258
    if-eqz v3, :cond_4

    .line 259
    .line 260
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    :goto_5
    if-ge v2, v3, :cond_4

    .line 265
    .line 266
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v4

    .line 270
    add-int/lit8 v2, v2, 0x1

    .line 271
    .line 272
    check-cast v4, Ljava/lang/Runnable;

    .line 273
    .line 274
    :try_start_a
    invoke-interface {v4}, Ljava/lang/Runnable;->run()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 275
    .line 276
    .line 277
    goto :goto_5

    .line 278
    :catchall_7
    nop

    .line 279
    goto :goto_5

    .line 280
    :cond_4
    throw v0

    .line 281
    :catchall_8
    move-exception v0

    .line 282
    :try_start_b
    monitor-exit v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 283
    throw v0

    .line 284
    :pswitch_2
    const/4 v0, 0x0

    .line 285
    sput-object v0, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->t1:Lcom/anagh/openliquid/internal/leftpage/widgets/c;

    .line 286
    .line 287
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/c;->l:Landroid/content/Context;

    .line 288
    .line 289
    invoke-static {v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AppSuggestionsWidget;->S0(Landroid/content/Context;)V

    .line 290
    .line 291
    .line 292
    return-void

    .line 293
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
