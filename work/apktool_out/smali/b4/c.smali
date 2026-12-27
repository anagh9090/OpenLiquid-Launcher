.class public abstract Lb4/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/HashSet;

.field public static volatile b:Lcom/anagh/weather/request/visualcrossing/VisualCrossingAPI;


# direct methods
.method static constructor <clinit>()V
    .locals 29

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    const-string v25, "tr"

    .line 4
    .line 5
    const-string v26, "uk"

    .line 6
    .line 7
    const-string v1, "ar"

    .line 8
    .line 9
    const-string v2, "bg"

    .line 10
    .line 11
    const-string v3, "cs"

    .line 12
    .line 13
    const-string v4, "da"

    .line 14
    .line 15
    const-string v5, "de"

    .line 16
    .line 17
    const-string v6, "el"

    .line 18
    .line 19
    const-string v7, "en"

    .line 20
    .line 21
    const-string v8, "es"

    .line 22
    .line 23
    const-string v9, "fa"

    .line 24
    .line 25
    const-string v10, "fi"

    .line 26
    .line 27
    const-string v11, "fr"

    .line 28
    .line 29
    const-string v12, "he"

    .line 30
    .line 31
    const-string v13, "hu"

    .line 32
    .line 33
    const-string v14, "id"

    .line 34
    .line 35
    const-string v15, "it"

    .line 36
    .line 37
    const-string v16, "ja"

    .line 38
    .line 39
    const-string v17, "ko"

    .line 40
    .line 41
    const-string v18, "nl"

    .line 42
    .line 43
    const-string v19, "pl"

    .line 44
    .line 45
    const-string v20, "pt"

    .line 46
    .line 47
    const-string v21, "ru"

    .line 48
    .line 49
    const-string v22, "sk"

    .line 50
    .line 51
    const-string v23, "sr"

    .line 52
    .line 53
    const-string v24, "sv"

    .line 54
    .line 55
    const-string v27, "vi"

    .line 56
    .line 57
    const-string v28, "zh"

    .line 58
    .line 59
    filled-new-array/range {v1 .. v28}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v1

    .line 63
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-direct {v0, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 68
    .line 69
    .line 70
    sput-object v0, Lb4/c;->a:Ljava/util/HashSet;

    .line 71
    .line 72
    return-void
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public static a(DDLjava/lang/String;Z)Lm3/d;
    .locals 62

    .line 1
    move-wide/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v2, p2

    .line 4
    .line 5
    move/from16 v4, p5

    .line 6
    .line 7
    sget-object v5, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 8
    .line 9
    const-string v6, "%.2f,%.2f"

    .line 10
    .line 11
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 12
    .line 13
    .line 14
    move-result-object v7

    .line 15
    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 16
    .line 17
    .line 18
    move-result-object v8

    .line 19
    const/4 v9, 0x2

    .line 20
    new-array v10, v9, [Ljava/lang/Object;

    .line 21
    .line 22
    const/4 v11, 0x0

    .line 23
    aput-object v7, v10, v11

    .line 24
    .line 25
    const/4 v7, 0x1

    .line 26
    aput-object v8, v10, v7

    .line 27
    .line 28
    invoke-static {v5, v6, v10}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v13

    .line 32
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    invoke-virtual {v6}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object v6

    .line 40
    const-string v8, "en"

    .line 41
    .line 42
    if-nez v6, :cond_1

    .line 43
    .line 44
    :cond_0
    move-object/from16 v18, v8

    .line 45
    .line 46
    goto :goto_1

    .line 47
    :cond_1
    invoke-virtual {v6, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    const-string v6, "in"

    .line 52
    .line 53
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 54
    .line 55
    .line 56
    move-result v6

    .line 57
    if-eqz v6, :cond_2

    .line 58
    .line 59
    const-string v5, "id"

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const-string v6, "iw"

    .line 63
    .line 64
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    if-eqz v6, :cond_3

    .line 69
    .line 70
    const-string v5, "he"

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_3
    const-string v6, "ji"

    .line 74
    .line 75
    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v6

    .line 79
    if-eqz v6, :cond_4

    .line 80
    .line 81
    move-object v5, v8

    .line 82
    :cond_4
    :goto_0
    sget-object v6, Lb4/c;->a:Ljava/util/HashSet;

    .line 83
    .line 84
    invoke-virtual {v6, v5}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    if-eqz v6, :cond_0

    .line 89
    .line 90
    move-object/from16 v18, v5

    .line 91
    .line 92
    :goto_1
    sget-object v5, Lb4/c;->b:Lcom/anagh/weather/request/visualcrossing/VisualCrossingAPI;

    .line 93
    .line 94
    if-nez v5, :cond_7

    .line 95
    .line 96
    const-class v6, Lb4/c;

    .line 97
    .line 98
    monitor-enter v6

    .line 99
    :try_start_0
    sget-object v5, Lb4/c;->b:Lcom/anagh/weather/request/visualcrossing/VisualCrossingAPI;

    .line 100
    .line 101
    if-nez v5, :cond_6

    .line 102
    .line 103
    invoke-static {}, Lcom/anagh/weather/network/c;->b()LT4/x;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 108
    .line 109
    .line 110
    new-instance v8, LT4/w;

    .line 111
    .line 112
    invoke-direct {v8, v5}, LT4/w;-><init>(LT4/x;)V

    .line 113
    .line 114
    .line 115
    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 116
    .line 117
    const-wide/16 v14, 0x5

    .line 118
    .line 119
    invoke-static {v14, v15}, LU4/b;->b(J)I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    iput v5, v8, LT4/w;->v:I

    .line 124
    .line 125
    const-wide/16 v16, 0x6

    .line 126
    .line 127
    invoke-static/range {v16 .. v17}, LU4/b;->b(J)I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    iput v5, v8, LT4/w;->w:I

    .line 132
    .line 133
    invoke-static {v14, v15}, LU4/b;->b(J)I

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    iput v5, v8, LT4/w;->x:I

    .line 138
    .line 139
    const-wide/16 v14, 0x8

    .line 140
    .line 141
    invoke-static {v14, v15}, LU4/b;->b(J)I

    .line 142
    .line 143
    .line 144
    move-result v5

    .line 145
    iput v5, v8, LT4/w;->u:I

    .line 146
    .line 147
    new-instance v5, LT4/x;

    .line 148
    .line 149
    invoke-direct {v5, v8}, LT4/x;-><init>(LT4/w;)V

    .line 150
    .line 151
    .line 152
    new-instance v8, LB1/n;

    .line 153
    .line 154
    const/16 v10, 0x14

    .line 155
    .line 156
    invoke-direct {v8, v10}, LB1/n;-><init>(I)V

    .line 157
    .line 158
    .line 159
    const-string v10, "https://weather.visualcrossing.com/VisualCrossingWebServices/rest/services/timeline/"

    .line 160
    .line 161
    invoke-virtual {v8, v10}, LB1/n;->c(Ljava/lang/String;)V

    .line 162
    .line 163
    .line 164
    iput-object v5, v8, LB1/n;->m:Ljava/lang/Object;

    .line 165
    .line 166
    sget-object v5, Lcom/anagh/weather/network/n;->j:LD1/m;

    .line 167
    .line 168
    if-eqz v5, :cond_5

    .line 169
    .line 170
    new-instance v10, Li5/a;

    .line 171
    .line 172
    invoke-direct {v10, v5}, Li5/a;-><init>(LD1/m;)V

    .line 173
    .line 174
    .line 175
    iget-object v5, v8, LB1/n;->o:Ljava/lang/Object;

    .line 176
    .line 177
    check-cast v5, Ljava/util/ArrayList;

    .line 178
    .line 179
    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    invoke-virtual {v8}, LB1/n;->h()LA1/p;

    .line 183
    .line 184
    .line 185
    move-result-object v5

    .line 186
    const-class v8, Lcom/anagh/weather/request/visualcrossing/VisualCrossingAPI;

    .line 187
    .line 188
    invoke-virtual {v5, v8}, LA1/p;->c(Ljava/lang/Class;)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    check-cast v5, Lcom/anagh/weather/request/visualcrossing/VisualCrossingAPI;

    .line 193
    .line 194
    sput-object v5, Lb4/c;->b:Lcom/anagh/weather/request/visualcrossing/VisualCrossingAPI;

    .line 195
    .line 196
    goto :goto_2

    .line 197
    :catchall_0
    move-exception v0

    .line 198
    goto :goto_3

    .line 199
    :cond_5
    new-instance v0, Ljava/lang/NullPointerException;

    .line 200
    .line 201
    const-string v1, "gson == null"

    .line 202
    .line 203
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 204
    .line 205
    .line 206
    throw v0

    .line 207
    :cond_6
    :goto_2
    monitor-exit v6

    .line 208
    :cond_7
    move-object v12, v5

    .line 209
    goto :goto_4

    .line 210
    :goto_3
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 211
    throw v0

    .line 212
    :goto_4
    const-string v14, "metric"

    .line 213
    .line 214
    const-string v15, "days,hours,current"

    .line 215
    .line 216
    const-string v16, "icons2"

    .line 217
    .line 218
    const-string v17, "datetime,datetimeEpoch,temp,tempmax,tempmin,feelslike,dew,humidity,precip,precipprob,windspeed,winddir,pressure,visibility,cloudcover,uvindex,sunrise,sunriseEpoch,sunset,sunsetEpoch,conditions,icon"

    .line 219
    .line 220
    const-string v19, "U88B98NSB7KJ8FA7TUYJESSZW"

    .line 221
    .line 222
    invoke-interface/range {v12 .. v19}, Lcom/anagh/weather/request/visualcrossing/VisualCrossingAPI;->getTimelineNext7Days(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh5/c;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    invoke-interface {v5}, Lh5/c;->j()Lh5/M;

    .line 227
    .line 228
    .line 229
    move-result-object v5

    .line 230
    iget-object v6, v5, Lh5/M;->a:LT4/G;

    .line 231
    .line 232
    invoke-virtual {v6}, LT4/G;->c()Z

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    if-eqz v6, :cond_7b

    .line 237
    .line 238
    iget-object v5, v5, Lh5/M;->b:Ljava/lang/Object;

    .line 239
    .line 240
    check-cast v5, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;

    .line 241
    .line 242
    if-nez v5, :cond_8

    .line 243
    .line 244
    :goto_5
    const/4 v6, 0x0

    .line 245
    goto/16 :goto_65

    .line 246
    .line 247
    :cond_8
    iget-object v8, v5, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;->days:Ljava/util/List;

    .line 248
    .line 249
    iget-object v10, v5, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;->currentConditions:Lcom/anagh/weather/model/visualcrossing/CurrentConditions;

    .line 250
    .line 251
    if-eqz v8, :cond_9

    .line 252
    .line 253
    invoke-interface {v8}, Ljava/util/List;->isEmpty()Z

    .line 254
    .line 255
    .line 256
    move-result v12

    .line 257
    if-nez v12, :cond_9

    .line 258
    .line 259
    const/4 v12, 0x1

    .line 260
    goto :goto_6

    .line 261
    :cond_9
    const/4 v12, 0x0

    .line 262
    :goto_6
    if-nez v10, :cond_a

    .line 263
    .line 264
    if-nez v12, :cond_a

    .line 265
    .line 266
    goto :goto_5

    .line 267
    :cond_a
    if-eqz v12, :cond_b

    .line 268
    .line 269
    invoke-interface {v8, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 270
    .line 271
    .line 272
    move-result-object v13

    .line 273
    check-cast v13, Lcom/anagh/weather/model/visualcrossing/Day;

    .line 274
    .line 275
    goto :goto_7

    .line 276
    :cond_b
    const/4 v13, 0x0

    .line 277
    :goto_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 278
    .line 279
    .line 280
    move-result-wide v14

    .line 281
    const-wide/16 v16, 0x3e8

    .line 282
    .line 283
    div-long v14, v14, v16

    .line 284
    .line 285
    const/16 v16, 0x1

    .line 286
    .line 287
    if-nez v10, :cond_12

    .line 288
    .line 289
    if-eqz v13, :cond_12

    .line 290
    .line 291
    iget-object v9, v13, Lcom/anagh/weather/model/visualcrossing/Day;->hours:Ljava/util/List;

    .line 292
    .line 293
    if-eqz v9, :cond_c

    .line 294
    .line 295
    invoke-interface {v9}, Ljava/util/List;->isEmpty()Z

    .line 296
    .line 297
    .line 298
    move-result v19

    .line 299
    if-eqz v19, :cond_d

    .line 300
    .line 301
    :cond_c
    const-wide/16 v19, 0x0

    .line 302
    .line 303
    goto :goto_a

    .line 304
    :cond_d
    const-wide/16 v19, 0x0

    .line 305
    .line 306
    invoke-interface {v9}, Ljava/util/List;->size()I

    .line 307
    .line 308
    .line 309
    move-result v6

    .line 310
    const-wide v21, 0x7fffffffffffffffL

    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    const/4 v7, 0x0

    .line 316
    const/16 v23, 0x0

    .line 317
    .line 318
    :goto_8
    if-ge v7, v6, :cond_10

    .line 319
    .line 320
    invoke-interface {v9, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v24

    .line 324
    move-object/from16 v11, v24

    .line 325
    .line 326
    check-cast v11, Lcom/anagh/weather/model/visualcrossing/Hour;

    .line 327
    .line 328
    move/from16 v24, v6

    .line 329
    .line 330
    if-eqz v11, :cond_f

    .line 331
    .line 332
    iget-object v6, v11, Lcom/anagh/weather/model/visualcrossing/Hour;->datetimeEpoch:Ljava/lang/Long;

    .line 333
    .line 334
    if-eqz v6, :cond_f

    .line 335
    .line 336
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 337
    .line 338
    .line 339
    move-result-wide v25

    .line 340
    cmp-long v6, v25, v19

    .line 341
    .line 342
    if-gtz v6, :cond_e

    .line 343
    .line 344
    goto :goto_9

    .line 345
    :cond_e
    iget-object v6, v11, Lcom/anagh/weather/model/visualcrossing/Hour;->datetimeEpoch:Ljava/lang/Long;

    .line 346
    .line 347
    invoke-virtual {v6}, Ljava/lang/Long;->longValue()J

    .line 348
    .line 349
    .line 350
    move-result-wide v25

    .line 351
    sub-long v25, v25, v14

    .line 352
    .line 353
    invoke-static/range {v25 .. v26}, Ljava/lang/Math;->abs(J)J

    .line 354
    .line 355
    .line 356
    move-result-wide v25

    .line 357
    cmp-long v6, v25, v21

    .line 358
    .line 359
    if-gez v6, :cond_f

    .line 360
    .line 361
    move-object/from16 v23, v11

    .line 362
    .line 363
    move-wide/from16 v21, v25

    .line 364
    .line 365
    :cond_f
    :goto_9
    add-int/lit8 v7, v7, 0x1

    .line 366
    .line 367
    move/from16 v6, v24

    .line 368
    .line 369
    const/4 v11, 0x0

    .line 370
    goto :goto_8

    .line 371
    :cond_10
    if-eqz v23, :cond_11

    .line 372
    .line 373
    goto :goto_b

    .line 374
    :cond_11
    const/4 v6, 0x0

    .line 375
    invoke-interface {v9, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 376
    .line 377
    .line 378
    move-result-object v7

    .line 379
    move-object/from16 v23, v7

    .line 380
    .line 381
    check-cast v23, Lcom/anagh/weather/model/visualcrossing/Hour;

    .line 382
    .line 383
    goto :goto_b

    .line 384
    :goto_a
    const/16 v23, 0x0

    .line 385
    .line 386
    :goto_b
    move-object/from16 v6, v23

    .line 387
    .line 388
    goto :goto_c

    .line 389
    :cond_12
    const-wide/16 v19, 0x0

    .line 390
    .line 391
    const/4 v6, 0x0

    .line 392
    :goto_c
    iget-object v7, v5, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;->latitude:Ljava/lang/Double;

    .line 393
    .line 394
    invoke-static {v7, v0, v1}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 395
    .line 396
    .line 397
    move-result-wide v21

    .line 398
    iget-object v7, v5, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;->longitude:Ljava/lang/Double;

    .line 399
    .line 400
    invoke-static {v7, v2, v3}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 401
    .line 402
    .line 403
    move-result-wide v23

    .line 404
    const-wide/16 v0, 0x0

    .line 405
    .line 406
    cmpl-double v7, p0, v0

    .line 407
    .line 408
    if-nez v7, :cond_14

    .line 409
    .line 410
    cmpl-double v7, v2, v0

    .line 411
    .line 412
    if-eqz v7, :cond_13

    .line 413
    .line 414
    goto :goto_d

    .line 415
    :cond_13
    move-wide/from16 v2, v21

    .line 416
    .line 417
    move-wide/from16 v27, v23

    .line 418
    .line 419
    goto :goto_e

    .line 420
    :cond_14
    :goto_d
    move-wide/from16 v27, v2

    .line 421
    .line 422
    move-wide/from16 v2, p0

    .line 423
    .line 424
    :goto_e
    invoke-static/range {p4 .. p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 425
    .line 426
    .line 427
    move-result v7

    .line 428
    if-nez v7, :cond_15

    .line 429
    .line 430
    move-object/from16 v7, p4

    .line 431
    .line 432
    goto :goto_f

    .line 433
    :cond_15
    iget-object v7, v5, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;->resolvedAddress:Ljava/lang/String;

    .line 434
    .line 435
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 436
    .line 437
    .line 438
    move-result v9

    .line 439
    if-nez v9, :cond_17

    .line 440
    .line 441
    invoke-static {v7}, Lb4/d;->i(Ljava/lang/String;)Z

    .line 442
    .line 443
    .line 444
    move-result v9

    .line 445
    if-nez v9, :cond_17

    .line 446
    .line 447
    const/16 v9, 0x2c

    .line 448
    .line 449
    invoke-virtual {v7, v9}, Ljava/lang/String;->indexOf(I)I

    .line 450
    .line 451
    .line 452
    move-result v9

    .line 453
    if-lez v9, :cond_16

    .line 454
    .line 455
    const/4 v11, 0x0

    .line 456
    invoke-virtual {v7, v11, v9}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 457
    .line 458
    .line 459
    move-result-object v7

    .line 460
    :cond_16
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v7

    .line 464
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 465
    .line 466
    .line 467
    move-result v9

    .line 468
    if-nez v9, :cond_17

    .line 469
    .line 470
    invoke-static {v7}, Lb4/d;->i(Ljava/lang/String;)Z

    .line 471
    .line 472
    .line 473
    move-result v9

    .line 474
    if-nez v9, :cond_17

    .line 475
    .line 476
    goto :goto_f

    .line 477
    :cond_17
    iget-object v7, v5, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;->timezone:Ljava/lang/String;

    .line 478
    .line 479
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 480
    .line 481
    .line 482
    move-result v9

    .line 483
    if-nez v9, :cond_19

    .line 484
    .line 485
    const/16 v9, 0x2f

    .line 486
    .line 487
    invoke-virtual {v7, v9}, Ljava/lang/String;->lastIndexOf(I)I

    .line 488
    .line 489
    .line 490
    move-result v9

    .line 491
    if-ltz v9, :cond_18

    .line 492
    .line 493
    add-int/lit8 v9, v9, 0x1

    .line 494
    .line 495
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 496
    .line 497
    .line 498
    move-result v11

    .line 499
    if-ge v9, v11, :cond_18

    .line 500
    .line 501
    invoke-virtual {v7, v9}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 502
    .line 503
    .line 504
    move-result-object v7

    .line 505
    :cond_18
    const/16 v9, 0x5f

    .line 506
    .line 507
    const/16 v11, 0x20

    .line 508
    .line 509
    invoke-virtual {v7, v9, v11}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 510
    .line 511
    .line 512
    move-result-object v7

    .line 513
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v7

    .line 517
    goto :goto_f

    .line 518
    :cond_19
    const-string v7, ""

    .line 519
    .line 520
    :goto_f
    iget-object v5, v5, Lcom/anagh/weather/model/visualcrossing/VisualCrossingWeatherResponse;->tzoffset:Ljava/lang/Double;

    .line 521
    .line 522
    invoke-static {v5, v0, v1}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 523
    .line 524
    .line 525
    move-result-wide v21

    .line 526
    const-wide v23, 0x40ac200000000000L    # 3600.0

    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    mul-double v21, v21, v23

    .line 532
    .line 533
    invoke-static/range {v21 .. v22}, Ljava/lang/Math;->round(D)J

    .line 534
    .line 535
    .line 536
    move-result-wide v0

    .line 537
    new-instance v5, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 538
    .line 539
    invoke-direct {v5}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;-><init>()V

    .line 540
    .line 541
    .line 542
    move v9, v12

    .line 543
    const-wide/16 v11, 0xc8

    .line 544
    .line 545
    invoke-virtual {v5, v11, v12}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setCod(J)V

    .line 546
    .line 547
    .line 548
    invoke-virtual {v5, v7}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setName(Ljava/lang/String;)V

    .line 549
    .line 550
    .line 551
    invoke-virtual {v5, v0, v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setTimezone(J)V

    .line 552
    .line 553
    .line 554
    new-instance v11, Lcom/anagh/weather/model/openweathermodel/Coord;

    .line 555
    .line 556
    invoke-direct {v11}, Lcom/anagh/weather/model/openweathermodel/Coord;-><init>()V

    .line 557
    .line 558
    .line 559
    invoke-virtual {v11, v2, v3}, Lcom/anagh/weather/model/openweathermodel/Coord;->setLat(D)V

    .line 560
    .line 561
    .line 562
    move-wide/from16 v21, v14

    .line 563
    .line 564
    move-wide/from16 v14, v27

    .line 565
    .line 566
    invoke-virtual {v11, v14, v15}, Lcom/anagh/weather/model/openweathermodel/Coord;->setLon(D)V

    .line 567
    .line 568
    .line 569
    invoke-virtual {v5, v11}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setCoord(Lcom/anagh/weather/model/openweathermodel/Coord;)V

    .line 570
    .line 571
    .line 572
    if-eqz v10, :cond_1a

    .line 573
    .line 574
    iget-object v11, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->datetimeEpoch:Ljava/lang/Long;

    .line 575
    .line 576
    goto :goto_10

    .line 577
    :cond_1a
    const/4 v11, 0x0

    .line 578
    :goto_10
    if-eqz v6, :cond_1b

    .line 579
    .line 580
    iget-object v12, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->datetimeEpoch:Ljava/lang/Long;

    .line 581
    .line 582
    goto :goto_11

    .line 583
    :cond_1b
    const/4 v12, 0x0

    .line 584
    :goto_11
    move/from16 p2, v9

    .line 585
    .line 586
    if-eqz v13, :cond_1c

    .line 587
    .line 588
    iget-object v9, v13, Lcom/anagh/weather/model/visualcrossing/Day;->datetimeEpoch:Ljava/lang/Long;

    .line 589
    .line 590
    goto :goto_12

    .line 591
    :cond_1c
    const/4 v9, 0x0

    .line 592
    :goto_12
    if-eqz v11, :cond_1d

    .line 593
    .line 594
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 595
    .line 596
    .line 597
    move-result-wide v25

    .line 598
    cmp-long v27, v25, v19

    .line 599
    .line 600
    if-lez v27, :cond_1d

    .line 601
    .line 602
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 603
    .line 604
    .line 605
    move-result-wide v11

    .line 606
    goto :goto_13

    .line 607
    :cond_1d
    if-eqz v12, :cond_1e

    .line 608
    .line 609
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 610
    .line 611
    .line 612
    move-result-wide v25

    .line 613
    cmp-long v11, v25, v19

    .line 614
    .line 615
    if-lez v11, :cond_1e

    .line 616
    .line 617
    invoke-virtual {v12}, Ljava/lang/Long;->longValue()J

    .line 618
    .line 619
    .line 620
    move-result-wide v11

    .line 621
    goto :goto_13

    .line 622
    :cond_1e
    if-eqz v9, :cond_1f

    .line 623
    .line 624
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 625
    .line 626
    .line 627
    move-result-wide v11

    .line 628
    cmp-long v25, v11, v19

    .line 629
    .line 630
    if-lez v25, :cond_1f

    .line 631
    .line 632
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    .line 633
    .line 634
    .line 635
    move-result-wide v11

    .line 636
    goto :goto_13

    .line 637
    :cond_1f
    move-wide/from16 v11, v21

    .line 638
    .line 639
    :goto_13
    invoke-virtual {v5, v11, v12}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setDt(J)V

    .line 640
    .line 641
    .line 642
    if-eqz v10, :cond_20

    .line 643
    .line 644
    iget-object v9, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->sunriseEpoch:Ljava/lang/Long;

    .line 645
    .line 646
    goto :goto_14

    .line 647
    :cond_20
    const/4 v9, 0x0

    .line 648
    :goto_14
    move-wide/from16 v25, v11

    .line 649
    .line 650
    if-eqz v13, :cond_21

    .line 651
    .line 652
    iget-object v11, v13, Lcom/anagh/weather/model/visualcrossing/Day;->sunriseEpoch:Ljava/lang/Long;

    .line 653
    .line 654
    goto :goto_15

    .line 655
    :cond_21
    const/4 v11, 0x0

    .line 656
    :goto_15
    invoke-static {v9, v11}, Lb4/d;->f(Ljava/lang/Long;Ljava/lang/Long;)J

    .line 657
    .line 658
    .line 659
    move-result-wide v11

    .line 660
    if-eqz v10, :cond_22

    .line 661
    .line 662
    iget-object v9, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->sunsetEpoch:Ljava/lang/Long;

    .line 663
    .line 664
    goto :goto_16

    .line 665
    :cond_22
    const/4 v9, 0x0

    .line 666
    :goto_16
    move-wide/from16 p3, v0

    .line 667
    .line 668
    if-eqz v13, :cond_23

    .line 669
    .line 670
    iget-object v0, v13, Lcom/anagh/weather/model/visualcrossing/Day;->sunsetEpoch:Ljava/lang/Long;

    .line 671
    .line 672
    goto :goto_17

    .line 673
    :cond_23
    const/4 v0, 0x0

    .line 674
    :goto_17
    invoke-static {v9, v0}, Lb4/d;->f(Ljava/lang/Long;Ljava/lang/Long;)J

    .line 675
    .line 676
    .line 677
    move-result-wide v0

    .line 678
    new-instance v9, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;

    .line 679
    .line 680
    invoke-direct {v9, v5}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;-><init>(Lcom/anagh/weather/model/openweathermodel/CurrentResponse;)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v9, v11, v12}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;->setSunrise(J)V

    .line 684
    .line 685
    .line 686
    invoke-virtual {v9, v0, v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;->setSunset(J)V

    .line 687
    .line 688
    .line 689
    invoke-virtual {v5, v9}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setSys(Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;)V

    .line 690
    .line 691
    .line 692
    if-eqz v10, :cond_24

    .line 693
    .line 694
    iget-object v9, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->temp:Ljava/lang/Double;

    .line 695
    .line 696
    goto :goto_18

    .line 697
    :cond_24
    const/4 v9, 0x0

    .line 698
    :goto_18
    move-wide/from16 v29, v0

    .line 699
    .line 700
    if-eqz v6, :cond_25

    .line 701
    .line 702
    iget-object v0, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->temp:Ljava/lang/Double;

    .line 703
    .line 704
    goto :goto_19

    .line 705
    :cond_25
    const/4 v0, 0x0

    .line 706
    :goto_19
    if-eqz v13, :cond_26

    .line 707
    .line 708
    iget-object v1, v13, Lcom/anagh/weather/model/visualcrossing/Day;->temp:Ljava/lang/Double;

    .line 709
    .line 710
    :goto_1a
    move-wide/from16 v27, v11

    .line 711
    .line 712
    const-wide/16 v11, 0x0

    .line 713
    .line 714
    goto :goto_1b

    .line 715
    :cond_26
    const/4 v1, 0x0

    .line 716
    goto :goto_1a

    .line 717
    :goto_1b
    invoke-static {v9, v0, v1, v11, v12}, Lb4/d;->e(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;D)D

    .line 718
    .line 719
    .line 720
    move-result-wide v0

    .line 721
    if-eqz v10, :cond_27

    .line 722
    .line 723
    iget-object v9, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->feelslike:Ljava/lang/Double;

    .line 724
    .line 725
    goto :goto_1c

    .line 726
    :cond_27
    const/4 v9, 0x0

    .line 727
    :goto_1c
    if-eqz v6, :cond_28

    .line 728
    .line 729
    iget-object v11, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->feelslike:Ljava/lang/Double;

    .line 730
    .line 731
    goto :goto_1d

    .line 732
    :cond_28
    const/4 v11, 0x0

    .line 733
    :goto_1d
    if-eqz v13, :cond_29

    .line 734
    .line 735
    iget-object v12, v13, Lcom/anagh/weather/model/visualcrossing/Day;->feelslike:Ljava/lang/Double;

    .line 736
    .line 737
    goto :goto_1e

    .line 738
    :cond_29
    const/4 v12, 0x0

    .line 739
    :goto_1e
    invoke-static {v9, v11, v12, v0, v1}, Lb4/d;->e(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;D)D

    .line 740
    .line 741
    .line 742
    move-result-wide v11

    .line 743
    if-eqz v13, :cond_2a

    .line 744
    .line 745
    iget-object v9, v13, Lcom/anagh/weather/model/visualcrossing/Day;->tempmax:Ljava/lang/Double;

    .line 746
    .line 747
    goto :goto_1f

    .line 748
    :cond_2a
    const/4 v9, 0x0

    .line 749
    :goto_1f
    invoke-static {v9}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 750
    .line 751
    .line 752
    move-result v31

    .line 753
    if-eqz v31, :cond_2b

    .line 754
    .line 755
    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    .line 756
    .line 757
    .line 758
    move-result-wide v31

    .line 759
    move-wide/from16 v60, v31

    .line 760
    .line 761
    move-wide/from16 v31, v14

    .line 762
    .line 763
    move-wide/from16 v14, v60

    .line 764
    .line 765
    goto :goto_20

    .line 766
    :cond_2b
    move-wide/from16 v31, v14

    .line 767
    .line 768
    move-wide v14, v0

    .line 769
    :goto_20
    if-eqz v13, :cond_2c

    .line 770
    .line 771
    iget-object v9, v13, Lcom/anagh/weather/model/visualcrossing/Day;->tempmin:Ljava/lang/Double;

    .line 772
    .line 773
    goto :goto_21

    .line 774
    :cond_2c
    const/4 v9, 0x0

    .line 775
    :goto_21
    invoke-static {v9}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 776
    .line 777
    .line 778
    move-result v33

    .line 779
    if-eqz v33, :cond_2d

    .line 780
    .line 781
    invoke-virtual {v9}, Ljava/lang/Double;->doubleValue()D

    .line 782
    .line 783
    .line 784
    move-result-wide v33

    .line 785
    move-wide/from16 v60, v33

    .line 786
    .line 787
    move-wide/from16 v33, v2

    .line 788
    .line 789
    move-wide/from16 v2, v60

    .line 790
    .line 791
    goto :goto_22

    .line 792
    :cond_2d
    move-wide/from16 v33, v2

    .line 793
    .line 794
    move-wide v2, v0

    .line 795
    :goto_22
    if-eqz v10, :cond_2e

    .line 796
    .line 797
    iget-object v9, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->humidity:Ljava/lang/Double;

    .line 798
    .line 799
    goto :goto_23

    .line 800
    :cond_2e
    const/4 v9, 0x0

    .line 801
    :goto_23
    move-object/from16 v35, v7

    .line 802
    .line 803
    if-eqz v6, :cond_2f

    .line 804
    .line 805
    iget-object v7, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->humidity:Ljava/lang/Double;

    .line 806
    .line 807
    goto :goto_24

    .line 808
    :cond_2f
    const/4 v7, 0x0

    .line 809
    :goto_24
    move-object/from16 v36, v8

    .line 810
    .line 811
    if-eqz v13, :cond_30

    .line 812
    .line 813
    iget-object v8, v13, Lcom/anagh/weather/model/visualcrossing/Day;->humidity:Ljava/lang/Double;

    .line 814
    .line 815
    :goto_25
    move-wide/from16 v37, v2

    .line 816
    .line 817
    const-wide/16 v2, 0x0

    .line 818
    .line 819
    goto :goto_26

    .line 820
    :cond_30
    const/4 v8, 0x0

    .line 821
    goto :goto_25

    .line 822
    :goto_26
    invoke-static {v9, v7, v8, v2, v3}, Lb4/d;->e(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;D)D

    .line 823
    .line 824
    .line 825
    move-result-wide v7

    .line 826
    const-wide/high16 v2, 0x4059000000000000L    # 100.0

    .line 827
    .line 828
    invoke-static {v7, v8, v2, v3}, Lb4/d;->a(DD)D

    .line 829
    .line 830
    .line 831
    move-result-wide v7

    .line 832
    if-eqz v10, :cond_31

    .line 833
    .line 834
    iget-object v9, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->pressure:Ljava/lang/Double;

    .line 835
    .line 836
    goto :goto_27

    .line 837
    :cond_31
    const/4 v9, 0x0

    .line 838
    :goto_27
    if-eqz v6, :cond_32

    .line 839
    .line 840
    iget-object v2, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->pressure:Ljava/lang/Double;

    .line 841
    .line 842
    goto :goto_28

    .line 843
    :cond_32
    const/4 v2, 0x0

    .line 844
    :goto_28
    if-eqz v13, :cond_33

    .line 845
    .line 846
    iget-object v3, v13, Lcom/anagh/weather/model/visualcrossing/Day;->pressure:Ljava/lang/Double;

    .line 847
    .line 848
    :goto_29
    move-wide/from16 v41, v7

    .line 849
    .line 850
    const-wide/16 v7, 0x0

    .line 851
    .line 852
    goto :goto_2a

    .line 853
    :cond_33
    const/4 v3, 0x0

    .line 854
    goto :goto_29

    .line 855
    :goto_2a
    invoke-static {v9, v2, v3, v7, v8}, Lb4/d;->e(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;D)D

    .line 856
    .line 857
    .line 858
    move-result-wide v2

    .line 859
    invoke-static {v7, v8, v2, v3}, Ljava/lang/Math;->max(DD)D

    .line 860
    .line 861
    .line 862
    move-result-wide v2

    .line 863
    if-eqz v10, :cond_34

    .line 864
    .line 865
    iget-object v7, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->dew:Ljava/lang/Double;

    .line 866
    .line 867
    goto :goto_2b

    .line 868
    :cond_34
    const/4 v7, 0x0

    .line 869
    :goto_2b
    if-eqz v6, :cond_35

    .line 870
    .line 871
    iget-object v8, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->dew:Ljava/lang/Double;

    .line 872
    .line 873
    goto :goto_2c

    .line 874
    :cond_35
    const/4 v8, 0x0

    .line 875
    :goto_2c
    if-eqz v13, :cond_36

    .line 876
    .line 877
    iget-object v9, v13, Lcom/anagh/weather/model/visualcrossing/Day;->dew:Ljava/lang/Double;

    .line 878
    .line 879
    goto :goto_2d

    .line 880
    :cond_36
    const/4 v9, 0x0

    .line 881
    :goto_2d
    invoke-static {v7}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 882
    .line 883
    .line 884
    move-result v43

    .line 885
    if-eqz v43, :cond_37

    .line 886
    .line 887
    goto :goto_2e

    .line 888
    :cond_37
    invoke-static {v8}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 889
    .line 890
    .line 891
    move-result v7

    .line 892
    if-eqz v7, :cond_38

    .line 893
    .line 894
    move-object v7, v8

    .line 895
    goto :goto_2e

    .line 896
    :cond_38
    invoke-static {v9}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 897
    .line 898
    .line 899
    move-result v7

    .line 900
    if-eqz v7, :cond_39

    .line 901
    .line 902
    move-object v7, v9

    .line 903
    goto :goto_2e

    .line 904
    :cond_39
    const/4 v7, 0x0

    .line 905
    :goto_2e
    new-instance v8, Lcom/anagh/weather/model/openweathermodel/Main;

    .line 906
    .line 907
    invoke-direct {v8}, Lcom/anagh/weather/model/openweathermodel/Main;-><init>()V

    .line 908
    .line 909
    .line 910
    invoke-static {v0, v1, v4}, Lb4/d;->b(DZ)D

    .line 911
    .line 912
    .line 913
    move-result-wide v0

    .line 914
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 915
    .line 916
    .line 917
    move-result-wide v0

    .line 918
    long-to-double v0, v0

    .line 919
    invoke-virtual {v8, v0, v1}, Lcom/anagh/weather/model/openweathermodel/Main;->setTemp(D)V

    .line 920
    .line 921
    .line 922
    invoke-static {v11, v12, v4}, Lb4/d;->b(DZ)D

    .line 923
    .line 924
    .line 925
    move-result-wide v0

    .line 926
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 927
    .line 928
    .line 929
    move-result-wide v0

    .line 930
    long-to-double v0, v0

    .line 931
    invoke-virtual {v8, v0, v1}, Lcom/anagh/weather/model/openweathermodel/Main;->setFeelsLike(D)V

    .line 932
    .line 933
    .line 934
    invoke-static {v14, v15, v4}, Lb4/d;->b(DZ)D

    .line 935
    .line 936
    .line 937
    move-result-wide v0

    .line 938
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 939
    .line 940
    .line 941
    move-result-wide v0

    .line 942
    long-to-double v0, v0

    .line 943
    invoke-virtual {v8, v0, v1}, Lcom/anagh/weather/model/openweathermodel/Main;->setTempMax(D)V

    .line 944
    .line 945
    .line 946
    move-wide/from16 v0, v37

    .line 947
    .line 948
    invoke-static {v0, v1, v4}, Lb4/d;->b(DZ)D

    .line 949
    .line 950
    .line 951
    move-result-wide v0

    .line 952
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 953
    .line 954
    .line 955
    move-result-wide v0

    .line 956
    long-to-double v0, v0

    .line 957
    invoke-virtual {v8, v0, v1}, Lcom/anagh/weather/model/openweathermodel/Main;->setTempMin(D)V

    .line 958
    .line 959
    .line 960
    invoke-static/range {v41 .. v42}, Ljava/lang/Math;->round(D)J

    .line 961
    .line 962
    .line 963
    move-result-wide v0

    .line 964
    long-to-int v1, v0

    .line 965
    invoke-virtual {v8, v1}, Lcom/anagh/weather/model/openweathermodel/Main;->setHumidity(I)V

    .line 966
    .line 967
    .line 968
    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    .line 969
    .line 970
    .line 971
    move-result-wide v0

    .line 972
    invoke-virtual {v8, v0, v1}, Lcom/anagh/weather/model/openweathermodel/Main;->setPressure(J)V

    .line 973
    .line 974
    .line 975
    if-eqz v7, :cond_3a

    .line 976
    .line 977
    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    .line 978
    .line 979
    .line 980
    move-result-wide v0

    .line 981
    invoke-static {v0, v1, v4}, Lb4/d;->b(DZ)D

    .line 982
    .line 983
    .line 984
    move-result-wide v0

    .line 985
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 986
    .line 987
    .line 988
    move-result-wide v0

    .line 989
    long-to-double v0, v0

    .line 990
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 991
    .line 992
    .line 993
    move-result-object v0

    .line 994
    invoke-virtual {v8, v0}, Lcom/anagh/weather/model/openweathermodel/Main;->setDewPoint(Ljava/lang/Double;)V

    .line 995
    .line 996
    .line 997
    :cond_3a
    invoke-virtual {v5, v8}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setMain(Lcom/anagh/weather/model/openweathermodel/Main;)V

    .line 998
    .line 999
    .line 1000
    if-eqz v10, :cond_3b

    .line 1001
    .line 1002
    iget-object v0, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->windspeed:Ljava/lang/Double;

    .line 1003
    .line 1004
    goto :goto_2f

    .line 1005
    :cond_3b
    const/4 v0, 0x0

    .line 1006
    :goto_2f
    if-eqz v6, :cond_3c

    .line 1007
    .line 1008
    iget-object v1, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->windspeed:Ljava/lang/Double;

    .line 1009
    .line 1010
    goto :goto_30

    .line 1011
    :cond_3c
    const/4 v1, 0x0

    .line 1012
    :goto_30
    if-eqz v13, :cond_3d

    .line 1013
    .line 1014
    iget-object v2, v13, Lcom/anagh/weather/model/visualcrossing/Day;->windspeed:Ljava/lang/Double;

    .line 1015
    .line 1016
    :goto_31
    const-wide/16 v11, 0x0

    .line 1017
    .line 1018
    goto :goto_32

    .line 1019
    :cond_3d
    const/4 v2, 0x0

    .line 1020
    goto :goto_31

    .line 1021
    :goto_32
    invoke-static {v0, v1, v2, v11, v12}, Lb4/d;->e(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;D)D

    .line 1022
    .line 1023
    .line 1024
    move-result-wide v0

    .line 1025
    invoke-static {v11, v12, v0, v1}, Ljava/lang/Math;->max(DD)D

    .line 1026
    .line 1027
    .line 1028
    move-result-wide v0

    .line 1029
    if-eqz v10, :cond_3e

    .line 1030
    .line 1031
    iget-object v2, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->winddir:Ljava/lang/Double;

    .line 1032
    .line 1033
    goto :goto_33

    .line 1034
    :cond_3e
    const/4 v2, 0x0

    .line 1035
    :goto_33
    if-eqz v6, :cond_3f

    .line 1036
    .line 1037
    iget-object v3, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->winddir:Ljava/lang/Double;

    .line 1038
    .line 1039
    goto :goto_34

    .line 1040
    :cond_3f
    const/4 v3, 0x0

    .line 1041
    :goto_34
    if-eqz v13, :cond_40

    .line 1042
    .line 1043
    iget-object v7, v13, Lcom/anagh/weather/model/visualcrossing/Day;->winddir:Ljava/lang/Double;

    .line 1044
    .line 1045
    :goto_35
    const-wide/16 v11, 0x0

    .line 1046
    .line 1047
    goto :goto_36

    .line 1048
    :cond_40
    const/4 v7, 0x0

    .line 1049
    goto :goto_35

    .line 1050
    :goto_36
    invoke-static {v2, v3, v7, v11, v12}, Lb4/d;->e(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;D)D

    .line 1051
    .line 1052
    .line 1053
    move-result-wide v2

    .line 1054
    new-instance v7, Lcom/anagh/weather/model/openweathermodel/Wind;

    .line 1055
    .line 1056
    invoke-direct {v7}, Lcom/anagh/weather/model/openweathermodel/Wind;-><init>()V

    .line 1057
    .line 1058
    .line 1059
    invoke-static {v0, v1, v4}, Lb4/d;->c(DZ)D

    .line 1060
    .line 1061
    .line 1062
    move-result-wide v0

    .line 1063
    invoke-virtual {v7, v0, v1}, Lcom/anagh/weather/model/openweathermodel/Wind;->setSpeed(D)V

    .line 1064
    .line 1065
    .line 1066
    invoke-static {v2, v3}, Lb4/d;->k(D)I

    .line 1067
    .line 1068
    .line 1069
    move-result v0

    .line 1070
    invoke-virtual {v7, v0}, Lcom/anagh/weather/model/openweathermodel/Wind;->setDeg(I)V

    .line 1071
    .line 1072
    .line 1073
    invoke-virtual {v5, v7}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setWind(Lcom/anagh/weather/model/openweathermodel/Wind;)V

    .line 1074
    .line 1075
    .line 1076
    if-eqz v10, :cond_41

    .line 1077
    .line 1078
    iget-object v0, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->visibility:Ljava/lang/Double;

    .line 1079
    .line 1080
    goto :goto_37

    .line 1081
    :cond_41
    const/4 v0, 0x0

    .line 1082
    :goto_37
    if-eqz v6, :cond_42

    .line 1083
    .line 1084
    iget-object v1, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->visibility:Ljava/lang/Double;

    .line 1085
    .line 1086
    goto :goto_38

    .line 1087
    :cond_42
    const/4 v1, 0x0

    .line 1088
    :goto_38
    if-eqz v13, :cond_43

    .line 1089
    .line 1090
    iget-object v2, v13, Lcom/anagh/weather/model/visualcrossing/Day;->visibility:Ljava/lang/Double;

    .line 1091
    .line 1092
    :goto_39
    const-wide/16 v11, 0x0

    .line 1093
    .line 1094
    goto :goto_3a

    .line 1095
    :cond_43
    const/4 v2, 0x0

    .line 1096
    goto :goto_39

    .line 1097
    :goto_3a
    invoke-static {v0, v1, v2, v11, v12}, Lb4/d;->e(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;D)D

    .line 1098
    .line 1099
    .line 1100
    move-result-wide v0

    .line 1101
    invoke-static {v11, v12, v0, v1}, Ljava/lang/Math;->max(DD)D

    .line 1102
    .line 1103
    .line 1104
    move-result-wide v0

    .line 1105
    const-wide v2, 0x408f400000000000L    # 1000.0

    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    mul-double v0, v0, v2

    .line 1111
    .line 1112
    invoke-static {v0, v1}, Ljava/lang/Math;->round(D)J

    .line 1113
    .line 1114
    .line 1115
    move-result-wide v0

    .line 1116
    move-wide/from16 v7, v19

    .line 1117
    .line 1118
    invoke-static {v7, v8, v0, v1}, Ljava/lang/Math;->max(JJ)J

    .line 1119
    .line 1120
    .line 1121
    move-result-wide v0

    .line 1122
    invoke-virtual {v5, v0, v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setVisibility(J)V

    .line 1123
    .line 1124
    .line 1125
    if-eqz v10, :cond_44

    .line 1126
    .line 1127
    iget-object v0, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->precip:Ljava/lang/Double;

    .line 1128
    .line 1129
    goto :goto_3b

    .line 1130
    :cond_44
    const/4 v0, 0x0

    .line 1131
    :goto_3b
    if-eqz v6, :cond_45

    .line 1132
    .line 1133
    iget-object v1, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->precip:Ljava/lang/Double;

    .line 1134
    .line 1135
    goto :goto_3c

    .line 1136
    :cond_45
    const/4 v1, 0x0

    .line 1137
    :goto_3c
    if-eqz v13, :cond_46

    .line 1138
    .line 1139
    iget-object v7, v13, Lcom/anagh/weather/model/visualcrossing/Day;->precip:Ljava/lang/Double;

    .line 1140
    .line 1141
    :goto_3d
    const-wide/16 v11, 0x0

    .line 1142
    .line 1143
    goto :goto_3e

    .line 1144
    :cond_46
    const/4 v7, 0x0

    .line 1145
    goto :goto_3d

    .line 1146
    :goto_3e
    invoke-static {v0, v1, v7, v11, v12}, Lb4/d;->e(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;D)D

    .line 1147
    .line 1148
    .line 1149
    move-result-wide v0

    .line 1150
    invoke-static {v11, v12, v0, v1}, Ljava/lang/Math;->max(DD)D

    .line 1151
    .line 1152
    .line 1153
    move-result-wide v43

    .line 1154
    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    .line 1155
    .line 1156
    cmpl-double v7, v43, v11

    .line 1157
    .line 1158
    if-lez v7, :cond_47

    .line 1159
    .line 1160
    new-instance v7, Lcom/anagh/weather/model/openweathermodel/Rain;

    .line 1161
    .line 1162
    invoke-direct {v7}, Lcom/anagh/weather/model/openweathermodel/Rain;-><init>()V

    .line 1163
    .line 1164
    .line 1165
    mul-double v8, v43, v0

    .line 1166
    .line 1167
    invoke-static {v8, v9}, Ljava/lang/Math;->round(D)J

    .line 1168
    .line 1169
    .line 1170
    move-result-wide v8

    .line 1171
    long-to-double v8, v8

    .line 1172
    div-double/2addr v8, v0

    .line 1173
    invoke-virtual {v7, v8, v9}, Lcom/anagh/weather/model/openweathermodel/Rain;->set1h(D)V

    .line 1174
    .line 1175
    .line 1176
    invoke-virtual {v5, v7}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setRain(Lcom/anagh/weather/model/openweathermodel/Rain;)V

    .line 1177
    .line 1178
    .line 1179
    :cond_47
    if-eqz v10, :cond_48

    .line 1180
    .line 1181
    iget-object v7, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->cloudcover:Ljava/lang/Double;

    .line 1182
    .line 1183
    goto :goto_3f

    .line 1184
    :cond_48
    const/4 v7, 0x0

    .line 1185
    :goto_3f
    if-eqz v6, :cond_49

    .line 1186
    .line 1187
    iget-object v8, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->cloudcover:Ljava/lang/Double;

    .line 1188
    .line 1189
    goto :goto_40

    .line 1190
    :cond_49
    const/4 v8, 0x0

    .line 1191
    :goto_40
    if-eqz v13, :cond_4a

    .line 1192
    .line 1193
    iget-object v9, v13, Lcom/anagh/weather/model/visualcrossing/Day;->cloudcover:Ljava/lang/Double;

    .line 1194
    .line 1195
    :goto_41
    const-wide/16 v11, 0x0

    .line 1196
    .line 1197
    goto :goto_42

    .line 1198
    :cond_4a
    const/4 v9, 0x0

    .line 1199
    goto :goto_41

    .line 1200
    :goto_42
    invoke-static {v7, v8, v9, v11, v12}, Lb4/d;->e(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;D)D

    .line 1201
    .line 1202
    .line 1203
    move-result-wide v7

    .line 1204
    const-wide/high16 v11, 0x4059000000000000L    # 100.0

    .line 1205
    .line 1206
    invoke-static {v7, v8, v11, v12}, Lb4/d;->a(DD)D

    .line 1207
    .line 1208
    .line 1209
    move-result-wide v45

    .line 1210
    new-instance v7, Lcom/anagh/weather/model/openweathermodel/Clouds;

    .line 1211
    .line 1212
    invoke-direct {v7}, Lcom/anagh/weather/model/openweathermodel/Clouds;-><init>()V

    .line 1213
    .line 1214
    .line 1215
    invoke-static/range {v45 .. v46}, Ljava/lang/Math;->round(D)J

    .line 1216
    .line 1217
    .line 1218
    move-result-wide v8

    .line 1219
    long-to-int v9, v8

    .line 1220
    invoke-virtual {v7, v9}, Lcom/anagh/weather/model/openweathermodel/Clouds;->setAll(I)V

    .line 1221
    .line 1222
    .line 1223
    invoke-virtual {v5, v7}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setClouds(Lcom/anagh/weather/model/openweathermodel/Clouds;)V

    .line 1224
    .line 1225
    .line 1226
    if-eqz v10, :cond_4b

    .line 1227
    .line 1228
    iget-object v7, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->uvindex:Ljava/lang/Double;

    .line 1229
    .line 1230
    goto :goto_43

    .line 1231
    :cond_4b
    const/4 v7, 0x0

    .line 1232
    :goto_43
    if-eqz v6, :cond_4c

    .line 1233
    .line 1234
    iget-object v8, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->uvindex:Ljava/lang/Double;

    .line 1235
    .line 1236
    goto :goto_44

    .line 1237
    :cond_4c
    const/4 v8, 0x0

    .line 1238
    :goto_44
    if-eqz v13, :cond_4d

    .line 1239
    .line 1240
    iget-object v9, v13, Lcom/anagh/weather/model/visualcrossing/Day;->uvindex:Ljava/lang/Double;

    .line 1241
    .line 1242
    goto :goto_45

    .line 1243
    :cond_4d
    const/4 v9, 0x0

    .line 1244
    :goto_45
    invoke-static {v7}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 1245
    .line 1246
    .line 1247
    move-result v11

    .line 1248
    if-eqz v11, :cond_4e

    .line 1249
    .line 1250
    goto :goto_46

    .line 1251
    :cond_4e
    invoke-static {v8}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 1252
    .line 1253
    .line 1254
    move-result v7

    .line 1255
    if-eqz v7, :cond_4f

    .line 1256
    .line 1257
    move-object v7, v8

    .line 1258
    goto :goto_46

    .line 1259
    :cond_4f
    invoke-static {v9}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 1260
    .line 1261
    .line 1262
    move-result v7

    .line 1263
    if-eqz v7, :cond_50

    .line 1264
    .line 1265
    move-object v7, v9

    .line 1266
    goto :goto_46

    .line 1267
    :cond_50
    const/4 v7, 0x0

    .line 1268
    :goto_46
    if-eqz v7, :cond_51

    .line 1269
    .line 1270
    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    .line 1271
    .line 1272
    .line 1273
    move-result-wide v7

    .line 1274
    const-wide/high16 v11, 0x4028000000000000L    # 12.0

    .line 1275
    .line 1276
    invoke-static {v7, v8, v11, v12}, Lb4/d;->a(DD)D

    .line 1277
    .line 1278
    .line 1279
    move-result-wide v7

    .line 1280
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1281
    .line 1282
    .line 1283
    move-result-object v7

    .line 1284
    invoke-virtual {v5, v7}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setUvIndex(Ljava/lang/Double;)V

    .line 1285
    .line 1286
    .line 1287
    :cond_51
    if-eqz v10, :cond_52

    .line 1288
    .line 1289
    iget-object v7, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->icon:Ljava/lang/String;

    .line 1290
    .line 1291
    goto :goto_47

    .line 1292
    :cond_52
    const/4 v7, 0x0

    .line 1293
    :goto_47
    if-eqz v6, :cond_53

    .line 1294
    .line 1295
    iget-object v8, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->icon:Ljava/lang/String;

    .line 1296
    .line 1297
    goto :goto_48

    .line 1298
    :cond_53
    const/4 v8, 0x0

    .line 1299
    :goto_48
    if-eqz v13, :cond_54

    .line 1300
    .line 1301
    iget-object v9, v13, Lcom/anagh/weather/model/visualcrossing/Day;->icon:Ljava/lang/String;

    .line 1302
    .line 1303
    goto :goto_49

    .line 1304
    :cond_54
    const/4 v9, 0x0

    .line 1305
    :goto_49
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1306
    .line 1307
    .line 1308
    move-result v11

    .line 1309
    if-nez v11, :cond_55

    .line 1310
    .line 1311
    move-object/from16 v41, v7

    .line 1312
    .line 1313
    goto :goto_4a

    .line 1314
    :cond_55
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1315
    .line 1316
    .line 1317
    move-result v7

    .line 1318
    if-nez v7, :cond_56

    .line 1319
    .line 1320
    move-object/from16 v41, v8

    .line 1321
    .line 1322
    goto :goto_4a

    .line 1323
    :cond_56
    invoke-static {v9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1324
    .line 1325
    .line 1326
    move-result v7

    .line 1327
    if-nez v7, :cond_57

    .line 1328
    .line 1329
    move-object/from16 v41, v9

    .line 1330
    .line 1331
    goto :goto_4a

    .line 1332
    :cond_57
    const/16 v41, 0x0

    .line 1333
    .line 1334
    :goto_4a
    if-eqz v10, :cond_58

    .line 1335
    .line 1336
    iget-object v7, v10, Lcom/anagh/weather/model/visualcrossing/CurrentConditions;->conditions:Ljava/lang/String;

    .line 1337
    .line 1338
    goto :goto_4b

    .line 1339
    :cond_58
    const/4 v7, 0x0

    .line 1340
    :goto_4b
    if-eqz v6, :cond_59

    .line 1341
    .line 1342
    iget-object v6, v6, Lcom/anagh/weather/model/visualcrossing/Hour;->conditions:Ljava/lang/String;

    .line 1343
    .line 1344
    goto :goto_4c

    .line 1345
    :cond_59
    const/4 v6, 0x0

    .line 1346
    :goto_4c
    if-eqz v13, :cond_5a

    .line 1347
    .line 1348
    iget-object v8, v13, Lcom/anagh/weather/model/visualcrossing/Day;->conditions:Ljava/lang/String;

    .line 1349
    .line 1350
    goto :goto_4d

    .line 1351
    :cond_5a
    const/4 v8, 0x0

    .line 1352
    :goto_4d
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1353
    .line 1354
    .line 1355
    move-result v9

    .line 1356
    if-nez v9, :cond_5b

    .line 1357
    .line 1358
    move-object/from16 v42, v7

    .line 1359
    .line 1360
    goto :goto_4e

    .line 1361
    :cond_5b
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1362
    .line 1363
    .line 1364
    move-result v7

    .line 1365
    if-nez v7, :cond_5c

    .line 1366
    .line 1367
    move-object/from16 v42, v6

    .line 1368
    .line 1369
    goto :goto_4e

    .line 1370
    :cond_5c
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 1371
    .line 1372
    .line 1373
    move-result v6

    .line 1374
    if-nez v6, :cond_5d

    .line 1375
    .line 1376
    move-object/from16 v42, v8

    .line 1377
    .line 1378
    goto :goto_4e

    .line 1379
    :cond_5d
    const/16 v42, 0x0

    .line 1380
    .line 1381
    :goto_4e
    invoke-static/range {v25 .. v30}, Lb4/d;->h(JJJ)Z

    .line 1382
    .line 1383
    .line 1384
    move-result v47

    .line 1385
    invoke-static/range {v41 .. v47}, Lb4/d;->j(Ljava/lang/String;Ljava/lang/String;DDZ)Lcom/anagh/weather/model/openweathermodel/Weather;

    .line 1386
    .line 1387
    .line 1388
    move-result-object v6

    .line 1389
    invoke-static {v6}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 1390
    .line 1391
    .line 1392
    move-result-object v6

    .line 1393
    invoke-virtual {v5, v6}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->setWeather(Ljava/util/List;)V

    .line 1394
    .line 1395
    .line 1396
    if-eqz p2, :cond_72

    .line 1397
    .line 1398
    const-wide/16 v6, 0xe0f

    .line 1399
    .line 1400
    sub-long v14, v21, v6

    .line 1401
    .line 1402
    new-instance v6, Ljava/util/ArrayList;

    .line 1403
    .line 1404
    const/16 v7, 0x30

    .line 1405
    .line 1406
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 1407
    .line 1408
    .line 1409
    new-instance v8, Ljava/util/ArrayList;

    .line 1410
    .line 1411
    const/16 v9, 0x18

    .line 1412
    .line 1413
    invoke-direct {v8, v9}, Ljava/util/ArrayList;-><init>(I)V

    .line 1414
    .line 1415
    .line 1416
    invoke-interface/range {v36 .. v36}, Ljava/util/List;->size()I

    .line 1417
    .line 1418
    .line 1419
    move-result v10

    .line 1420
    const/4 v11, 0x3

    .line 1421
    invoke-static {v10, v11}, Ljava/lang/Math;->min(II)I

    .line 1422
    .line 1423
    .line 1424
    move-result v10

    .line 1425
    const/4 v11, 0x0

    .line 1426
    :goto_4f
    if-ge v11, v10, :cond_6e

    .line 1427
    .line 1428
    move-object/from16 v12, v36

    .line 1429
    .line 1430
    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1431
    .line 1432
    .line 1433
    move-result-object v13

    .line 1434
    check-cast v13, Lcom/anagh/weather/model/visualcrossing/Day;

    .line 1435
    .line 1436
    move-wide/from16 v25, v0

    .line 1437
    .line 1438
    if-eqz v13, :cond_5e

    .line 1439
    .line 1440
    iget-object v0, v13, Lcom/anagh/weather/model/visualcrossing/Day;->hours:Ljava/util/List;

    .line 1441
    .line 1442
    if-eqz v0, :cond_5e

    .line 1443
    .line 1444
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 1445
    .line 1446
    .line 1447
    move-result v0

    .line 1448
    if-eqz v0, :cond_5f

    .line 1449
    .line 1450
    :cond_5e
    move-wide/from16 v27, v2

    .line 1451
    .line 1452
    move-object v0, v8

    .line 1453
    move/from16 v47, v10

    .line 1454
    .line 1455
    move/from16 v48, v11

    .line 1456
    .line 1457
    move-wide/from16 v49, v14

    .line 1458
    .line 1459
    const/16 v3, 0x30

    .line 1460
    .line 1461
    goto/16 :goto_58

    .line 1462
    .line 1463
    :cond_5f
    iget-object v0, v13, Lcom/anagh/weather/model/visualcrossing/Day;->sunriseEpoch:Ljava/lang/Long;

    .line 1464
    .line 1465
    move-wide/from16 v27, v2

    .line 1466
    .line 1467
    const-wide/16 v2, 0x0

    .line 1468
    .line 1469
    invoke-static {v2, v3, v0}, Lb4/d;->l(JLjava/lang/Long;)J

    .line 1470
    .line 1471
    .line 1472
    move-result-wide v43

    .line 1473
    iget-object v0, v13, Lcom/anagh/weather/model/visualcrossing/Day;->sunsetEpoch:Ljava/lang/Long;

    .line 1474
    .line 1475
    invoke-static {v2, v3, v0}, Lb4/d;->l(JLjava/lang/Long;)J

    .line 1476
    .line 1477
    .line 1478
    move-result-wide v45

    .line 1479
    iget-object v0, v13, Lcom/anagh/weather/model/visualcrossing/Day;->hours:Ljava/util/List;

    .line 1480
    .line 1481
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 1482
    .line 1483
    .line 1484
    move-result v0

    .line 1485
    const/4 v1, 0x0

    .line 1486
    :goto_50
    if-ge v1, v0, :cond_6c

    .line 1487
    .line 1488
    iget-object v9, v13, Lcom/anagh/weather/model/visualcrossing/Day;->hours:Ljava/util/List;

    .line 1489
    .line 1490
    invoke-interface {v9, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1491
    .line 1492
    .line 1493
    move-result-object v9

    .line 1494
    check-cast v9, Lcom/anagh/weather/model/visualcrossing/Hour;

    .line 1495
    .line 1496
    if-nez v9, :cond_60

    .line 1497
    .line 1498
    move/from16 v36, v0

    .line 1499
    .line 1500
    move/from16 v37, v1

    .line 1501
    .line 1502
    :goto_51
    move-object v0, v8

    .line 1503
    move/from16 v47, v10

    .line 1504
    .line 1505
    move/from16 v48, v11

    .line 1506
    .line 1507
    move-wide/from16 v49, v14

    .line 1508
    .line 1509
    move-object v15, v13

    .line 1510
    goto/16 :goto_57

    .line 1511
    .line 1512
    :cond_60
    iget-object v7, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->datetimeEpoch:Ljava/lang/Long;

    .line 1513
    .line 1514
    move/from16 v36, v0

    .line 1515
    .line 1516
    move/from16 v37, v1

    .line 1517
    .line 1518
    invoke-static {v2, v3, v7}, Lb4/d;->l(JLjava/lang/Long;)J

    .line 1519
    .line 1520
    .line 1521
    move-result-wide v0

    .line 1522
    cmp-long v7, v0, v2

    .line 1523
    .line 1524
    if-gtz v7, :cond_61

    .line 1525
    .line 1526
    :goto_52
    goto :goto_51

    .line 1527
    :cond_61
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 1528
    .line 1529
    .line 1530
    move-result v2

    .line 1531
    const/16 v3, 0x30

    .line 1532
    .line 1533
    if-ge v2, v3, :cond_62

    .line 1534
    .line 1535
    cmp-long v2, v0, v14

    .line 1536
    .line 1537
    if-ltz v2, :cond_62

    .line 1538
    .line 1539
    const/4 v2, 0x1

    .line 1540
    goto :goto_53

    .line 1541
    :cond_62
    const/4 v2, 0x0

    .line 1542
    :goto_53
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1543
    .line 1544
    .line 1545
    move-result v3

    .line 1546
    const/16 v7, 0x18

    .line 1547
    .line 1548
    if-ge v3, v7, :cond_63

    .line 1549
    .line 1550
    const/4 v3, 0x2

    .line 1551
    if-ge v11, v3, :cond_64

    .line 1552
    .line 1553
    const/16 v18, 0x1

    .line 1554
    .line 1555
    goto :goto_54

    .line 1556
    :cond_63
    const/4 v3, 0x2

    .line 1557
    :cond_64
    const/16 v18, 0x0

    .line 1558
    .line 1559
    :goto_54
    if-nez v2, :cond_65

    .line 1560
    .line 1561
    if-nez v18, :cond_65

    .line 1562
    .line 1563
    goto :goto_52

    .line 1564
    :cond_65
    new-instance v3, Lcom/anagh/weather/model/openweathermodel/Hourly;

    .line 1565
    .line 1566
    invoke-direct {v3}, Lcom/anagh/weather/model/openweathermodel/Hourly;-><init>()V

    .line 1567
    .line 1568
    .line 1569
    invoke-virtual {v3, v0, v1}, Lcom/anagh/weather/model/openweathermodel/Hourly;->setDt(J)V

    .line 1570
    .line 1571
    .line 1572
    iget-object v7, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->temp:Ljava/lang/Double;

    .line 1573
    .line 1574
    move-wide/from16 v41, v0

    .line 1575
    .line 1576
    move/from16 v47, v10

    .line 1577
    .line 1578
    move/from16 v48, v11

    .line 1579
    .line 1580
    const-wide/16 v0, 0x0

    .line 1581
    .line 1582
    invoke-static {v7, v0, v1}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1583
    .line 1584
    .line 1585
    move-result-wide v10

    .line 1586
    iget-object v7, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->feelslike:Ljava/lang/Double;

    .line 1587
    .line 1588
    move-wide/from16 v49, v14

    .line 1589
    .line 1590
    move-object v15, v13

    .line 1591
    invoke-static {v7, v10, v11}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1592
    .line 1593
    .line 1594
    move-result-wide v13

    .line 1595
    iget-object v7, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->humidity:Ljava/lang/Double;

    .line 1596
    .line 1597
    move-object/from16 v51, v8

    .line 1598
    .line 1599
    invoke-static {v7, v0, v1}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1600
    .line 1601
    .line 1602
    move-result-wide v7

    .line 1603
    const-wide/high16 v0, 0x4059000000000000L    # 100.0

    .line 1604
    .line 1605
    invoke-static {v7, v8, v0, v1}, Lb4/d;->a(DD)D

    .line 1606
    .line 1607
    .line 1608
    move-result-wide v7

    .line 1609
    iget-object v0, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->pressure:Ljava/lang/Double;

    .line 1610
    .line 1611
    move/from16 v52, v2

    .line 1612
    .line 1613
    move-wide/from16 v53, v7

    .line 1614
    .line 1615
    const-wide/16 v1, 0x0

    .line 1616
    .line 1617
    invoke-static {v0, v1, v2}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1618
    .line 1619
    .line 1620
    move-result-wide v7

    .line 1621
    invoke-static {v1, v2, v7, v8}, Ljava/lang/Math;->max(DD)D

    .line 1622
    .line 1623
    .line 1624
    move-result-wide v7

    .line 1625
    iget-object v0, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->dew:Ljava/lang/Double;

    .line 1626
    .line 1627
    invoke-static {v0}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 1628
    .line 1629
    .line 1630
    move-result v1

    .line 1631
    if-eqz v1, :cond_66

    .line 1632
    .line 1633
    goto :goto_55

    .line 1634
    :cond_66
    const/4 v0, 0x0

    .line 1635
    :goto_55
    new-instance v1, Lcom/anagh/weather/model/openweathermodel/Main;

    .line 1636
    .line 1637
    invoke-direct {v1}, Lcom/anagh/weather/model/openweathermodel/Main;-><init>()V

    .line 1638
    .line 1639
    .line 1640
    invoke-static {v10, v11, v4}, Lb4/d;->b(DZ)D

    .line 1641
    .line 1642
    .line 1643
    move-result-wide v10

    .line 1644
    invoke-static {v10, v11}, Ljava/lang/Math;->round(D)J

    .line 1645
    .line 1646
    .line 1647
    move-result-wide v10

    .line 1648
    long-to-double v10, v10

    .line 1649
    invoke-virtual {v1, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Main;->setTemp(D)V

    .line 1650
    .line 1651
    .line 1652
    invoke-static {v13, v14, v4}, Lb4/d;->b(DZ)D

    .line 1653
    .line 1654
    .line 1655
    move-result-wide v10

    .line 1656
    invoke-static {v10, v11}, Ljava/lang/Math;->round(D)J

    .line 1657
    .line 1658
    .line 1659
    move-result-wide v10

    .line 1660
    long-to-double v10, v10

    .line 1661
    invoke-virtual {v1, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Main;->setFeelsLike(D)V

    .line 1662
    .line 1663
    .line 1664
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/Main;->getTemp()I

    .line 1665
    .line 1666
    .line 1667
    move-result v2

    .line 1668
    int-to-double v10, v2

    .line 1669
    invoke-virtual {v1, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Main;->setTempMin(D)V

    .line 1670
    .line 1671
    .line 1672
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/Main;->getTemp()I

    .line 1673
    .line 1674
    .line 1675
    move-result v2

    .line 1676
    int-to-double v10, v2

    .line 1677
    invoke-virtual {v1, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Main;->setTempMax(D)V

    .line 1678
    .line 1679
    .line 1680
    invoke-static/range {v53 .. v54}, Ljava/lang/Math;->round(D)J

    .line 1681
    .line 1682
    .line 1683
    move-result-wide v10

    .line 1684
    long-to-int v2, v10

    .line 1685
    invoke-virtual {v1, v2}, Lcom/anagh/weather/model/openweathermodel/Main;->setHumidity(I)V

    .line 1686
    .line 1687
    .line 1688
    invoke-static {v7, v8}, Ljava/lang/Math;->round(D)J

    .line 1689
    .line 1690
    .line 1691
    move-result-wide v7

    .line 1692
    invoke-virtual {v1, v7, v8}, Lcom/anagh/weather/model/openweathermodel/Main;->setPressure(J)V

    .line 1693
    .line 1694
    .line 1695
    if-eqz v0, :cond_67

    .line 1696
    .line 1697
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 1698
    .line 1699
    .line 1700
    move-result-wide v7

    .line 1701
    invoke-static {v7, v8, v4}, Lb4/d;->b(DZ)D

    .line 1702
    .line 1703
    .line 1704
    move-result-wide v7

    .line 1705
    invoke-static {v7, v8}, Ljava/lang/Math;->round(D)J

    .line 1706
    .line 1707
    .line 1708
    move-result-wide v7

    .line 1709
    long-to-double v7, v7

    .line 1710
    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 1711
    .line 1712
    .line 1713
    move-result-object v0

    .line 1714
    invoke-virtual {v1, v0}, Lcom/anagh/weather/model/openweathermodel/Main;->setDewPoint(Ljava/lang/Double;)V

    .line 1715
    .line 1716
    .line 1717
    :cond_67
    invoke-virtual {v3, v1}, Lcom/anagh/weather/model/openweathermodel/Hourly;->setMain(Lcom/anagh/weather/model/openweathermodel/Main;)V

    .line 1718
    .line 1719
    .line 1720
    iget-object v0, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->windspeed:Ljava/lang/Double;

    .line 1721
    .line 1722
    const-wide/16 v1, 0x0

    .line 1723
    .line 1724
    invoke-static {v0, v1, v2}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1725
    .line 1726
    .line 1727
    move-result-wide v7

    .line 1728
    invoke-static {v1, v2, v7, v8}, Ljava/lang/Math;->max(DD)D

    .line 1729
    .line 1730
    .line 1731
    move-result-wide v7

    .line 1732
    new-instance v0, Lcom/anagh/weather/model/openweathermodel/Wind;

    .line 1733
    .line 1734
    invoke-direct {v0}, Lcom/anagh/weather/model/openweathermodel/Wind;-><init>()V

    .line 1735
    .line 1736
    .line 1737
    invoke-static {v7, v8, v4}, Lb4/d;->c(DZ)D

    .line 1738
    .line 1739
    .line 1740
    move-result-wide v7

    .line 1741
    invoke-virtual {v0, v7, v8}, Lcom/anagh/weather/model/openweathermodel/Wind;->setSpeed(D)V

    .line 1742
    .line 1743
    .line 1744
    iget-object v7, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->winddir:Ljava/lang/Double;

    .line 1745
    .line 1746
    invoke-static {v7, v1, v2}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1747
    .line 1748
    .line 1749
    move-result-wide v7

    .line 1750
    invoke-static {v7, v8}, Lb4/d;->k(D)I

    .line 1751
    .line 1752
    .line 1753
    move-result v7

    .line 1754
    invoke-virtual {v0, v7}, Lcom/anagh/weather/model/openweathermodel/Wind;->setDeg(I)V

    .line 1755
    .line 1756
    .line 1757
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Hourly;->setWind(Lcom/anagh/weather/model/openweathermodel/Wind;)V

    .line 1758
    .line 1759
    .line 1760
    iget-object v0, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->cloudcover:Ljava/lang/Double;

    .line 1761
    .line 1762
    invoke-static {v0, v1, v2}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1763
    .line 1764
    .line 1765
    move-result-wide v7

    .line 1766
    const-wide/high16 v10, 0x4059000000000000L    # 100.0

    .line 1767
    .line 1768
    invoke-static {v7, v8, v10, v11}, Lb4/d;->a(DD)D

    .line 1769
    .line 1770
    .line 1771
    move-result-wide v57

    .line 1772
    new-instance v0, Lcom/anagh/weather/model/openweathermodel/Clouds;

    .line 1773
    .line 1774
    invoke-direct {v0}, Lcom/anagh/weather/model/openweathermodel/Clouds;-><init>()V

    .line 1775
    .line 1776
    .line 1777
    invoke-static/range {v57 .. v58}, Ljava/lang/Math;->round(D)J

    .line 1778
    .line 1779
    .line 1780
    move-result-wide v7

    .line 1781
    long-to-int v8, v7

    .line 1782
    invoke-virtual {v0, v8}, Lcom/anagh/weather/model/openweathermodel/Clouds;->setAll(I)V

    .line 1783
    .line 1784
    .line 1785
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Hourly;->setClouds(Lcom/anagh/weather/model/openweathermodel/Clouds;)V

    .line 1786
    .line 1787
    .line 1788
    iget-object v0, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->precip:Ljava/lang/Double;

    .line 1789
    .line 1790
    invoke-static {v0, v1, v2}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1791
    .line 1792
    .line 1793
    move-result-wide v7

    .line 1794
    invoke-static {v1, v2, v7, v8}, Ljava/lang/Math;->max(DD)D

    .line 1795
    .line 1796
    .line 1797
    move-result-wide v55

    .line 1798
    cmpl-double v0, v55, v1

    .line 1799
    .line 1800
    if-lez v0, :cond_68

    .line 1801
    .line 1802
    new-instance v0, Lcom/anagh/weather/model/openweathermodel/Rain;

    .line 1803
    .line 1804
    invoke-direct {v0}, Lcom/anagh/weather/model/openweathermodel/Rain;-><init>()V

    .line 1805
    .line 1806
    .line 1807
    mul-double v1, v55, v25

    .line 1808
    .line 1809
    invoke-static {v1, v2}, Ljava/lang/Math;->round(D)J

    .line 1810
    .line 1811
    .line 1812
    move-result-wide v1

    .line 1813
    long-to-double v1, v1

    .line 1814
    div-double v1, v1, v25

    .line 1815
    .line 1816
    invoke-virtual {v0, v1, v2}, Lcom/anagh/weather/model/openweathermodel/Rain;->set1h(D)V

    .line 1817
    .line 1818
    .line 1819
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Hourly;->setRain(Lcom/anagh/weather/model/openweathermodel/Rain;)V

    .line 1820
    .line 1821
    .line 1822
    :cond_68
    iget-object v0, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->visibility:Ljava/lang/Double;

    .line 1823
    .line 1824
    const-wide/16 v1, 0x0

    .line 1825
    .line 1826
    invoke-static {v0, v1, v2}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1827
    .line 1828
    .line 1829
    move-result-wide v7

    .line 1830
    invoke-static {v1, v2, v7, v8}, Ljava/lang/Math;->max(DD)D

    .line 1831
    .line 1832
    .line 1833
    move-result-wide v7

    .line 1834
    mul-double v7, v7, v27

    .line 1835
    .line 1836
    invoke-static {v7, v8}, Ljava/lang/Math;->round(D)J

    .line 1837
    .line 1838
    .line 1839
    move-result-wide v7

    .line 1840
    const-wide/16 v10, 0x0

    .line 1841
    .line 1842
    invoke-static {v10, v11, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 1843
    .line 1844
    .line 1845
    move-result-wide v7

    .line 1846
    invoke-virtual {v3, v7, v8}, Lcom/anagh/weather/model/openweathermodel/Hourly;->setVisibility(J)V

    .line 1847
    .line 1848
    .line 1849
    iget-object v0, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->precipprob:Ljava/lang/Double;

    .line 1850
    .line 1851
    invoke-static {v0, v1, v2}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 1852
    .line 1853
    .line 1854
    move-result-wide v7

    .line 1855
    const-wide/high16 v10, 0x4059000000000000L    # 100.0

    .line 1856
    .line 1857
    invoke-static {v7, v8, v10, v11}, Lb4/d;->a(DD)D

    .line 1858
    .line 1859
    .line 1860
    move-result-wide v0

    .line 1861
    div-double/2addr v0, v10

    .line 1862
    invoke-virtual {v3, v0, v1}, Lcom/anagh/weather/model/openweathermodel/Hourly;->setPop(D)V

    .line 1863
    .line 1864
    .line 1865
    invoke-static/range {v41 .. v46}, Lb4/d;->h(JJJ)Z

    .line 1866
    .line 1867
    .line 1868
    move-result v59

    .line 1869
    new-instance v0, Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;

    .line 1870
    .line 1871
    invoke-direct {v0}, Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;-><init>()V

    .line 1872
    .line 1873
    .line 1874
    if-eqz v59, :cond_69

    .line 1875
    .line 1876
    const-string v1, "n"

    .line 1877
    .line 1878
    goto :goto_56

    .line 1879
    :cond_69
    const-string v1, "d"

    .line 1880
    .line 1881
    :goto_56
    invoke-virtual {v0, v1}, Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;->setPod(Ljava/lang/String;)V

    .line 1882
    .line 1883
    .line 1884
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Hourly;->setSys(Lcom/anagh/weather/model/openweathermodel/Hourly$Sys;)V

    .line 1885
    .line 1886
    .line 1887
    iget-object v0, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->icon:Ljava/lang/String;

    .line 1888
    .line 1889
    iget-object v1, v9, Lcom/anagh/weather/model/visualcrossing/Hour;->conditions:Ljava/lang/String;

    .line 1890
    .line 1891
    move-object/from16 v53, v0

    .line 1892
    .line 1893
    move-object/from16 v54, v1

    .line 1894
    .line 1895
    invoke-static/range {v53 .. v59}, Lb4/d;->j(Ljava/lang/String;Ljava/lang/String;DDZ)Lcom/anagh/weather/model/openweathermodel/Weather;

    .line 1896
    .line 1897
    .line 1898
    move-result-object v0

    .line 1899
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 1900
    .line 1901
    .line 1902
    move-result-object v0

    .line 1903
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Hourly;->setWeather(Ljava/util/List;)V

    .line 1904
    .line 1905
    .line 1906
    if-eqz v52, :cond_6a

    .line 1907
    .line 1908
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1909
    .line 1910
    .line 1911
    :cond_6a
    move-object/from16 v0, v51

    .line 1912
    .line 1913
    if-eqz v18, :cond_6b

    .line 1914
    .line 1915
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1916
    .line 1917
    .line 1918
    :cond_6b
    :goto_57
    add-int/lit8 v1, v37, 0x1

    .line 1919
    .line 1920
    move-object v8, v0

    .line 1921
    move-object v13, v15

    .line 1922
    move/from16 v0, v36

    .line 1923
    .line 1924
    move/from16 v10, v47

    .line 1925
    .line 1926
    move/from16 v11, v48

    .line 1927
    .line 1928
    move-wide/from16 v14, v49

    .line 1929
    .line 1930
    const-wide/16 v2, 0x0

    .line 1931
    .line 1932
    const/16 v7, 0x30

    .line 1933
    .line 1934
    const/16 v9, 0x18

    .line 1935
    .line 1936
    goto/16 :goto_50

    .line 1937
    .line 1938
    :cond_6c
    move-object v0, v8

    .line 1939
    move/from16 v47, v10

    .line 1940
    .line 1941
    move/from16 v48, v11

    .line 1942
    .line 1943
    move-wide/from16 v49, v14

    .line 1944
    .line 1945
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    .line 1946
    .line 1947
    .line 1948
    move-result v1

    .line 1949
    const/16 v3, 0x30

    .line 1950
    .line 1951
    if-lt v1, v3, :cond_6d

    .line 1952
    .line 1953
    goto :goto_59

    .line 1954
    :cond_6d
    :goto_58
    add-int/lit8 v11, v48, 0x1

    .line 1955
    .line 1956
    move-object v8, v0

    .line 1957
    move-object/from16 v36, v12

    .line 1958
    .line 1959
    move-wide/from16 v0, v25

    .line 1960
    .line 1961
    move-wide/from16 v2, v27

    .line 1962
    .line 1963
    move/from16 v10, v47

    .line 1964
    .line 1965
    move-wide/from16 v14, v49

    .line 1966
    .line 1967
    const/16 v7, 0x30

    .line 1968
    .line 1969
    const/16 v9, 0x18

    .line 1970
    .line 1971
    goto/16 :goto_4f

    .line 1972
    .line 1973
    :cond_6e
    move-wide/from16 v25, v0

    .line 1974
    .line 1975
    move-object v0, v8

    .line 1976
    move-object/from16 v12, v36

    .line 1977
    .line 1978
    :goto_59
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1979
    .line 1980
    .line 1981
    move-result v1

    .line 1982
    if-nez v1, :cond_6f

    .line 1983
    .line 1984
    goto :goto_5a

    .line 1985
    :cond_6f
    move-object v6, v0

    .line 1986
    :goto_5a
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    .line 1987
    .line 1988
    .line 1989
    move-result v0

    .line 1990
    if-eqz v0, :cond_70

    .line 1991
    .line 1992
    move-object/from16 v36, v12

    .line 1993
    .line 1994
    move-wide/from16 v14, v31

    .line 1995
    .line 1996
    move-wide/from16 v8, v33

    .line 1997
    .line 1998
    move-object/from16 v7, v35

    .line 1999
    .line 2000
    const/4 v0, 0x0

    .line 2001
    goto :goto_5c

    .line 2002
    :cond_70
    new-instance v0, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 2003
    .line 2004
    invoke-direct {v0}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;-><init>()V

    .line 2005
    .line 2006
    .line 2007
    const-wide/16 v1, 0xc8

    .line 2008
    .line 2009
    invoke-virtual {v0, v1, v2}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->setCod(J)V

    .line 2010
    .line 2011
    .line 2012
    invoke-interface {v6}, Ljava/util/List;->size()I

    .line 2013
    .line 2014
    .line 2015
    move-result v1

    .line 2016
    int-to-long v1, v1

    .line 2017
    invoke-virtual {v0, v1, v2}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->setCnt(J)V

    .line 2018
    .line 2019
    .line 2020
    invoke-virtual {v0, v6}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->setList(Ljava/util/List;)V

    .line 2021
    .line 2022
    .line 2023
    new-instance v1, Lcom/anagh/weather/model/openweathermodel/HourlyCity;

    .line 2024
    .line 2025
    invoke-direct {v1}, Lcom/anagh/weather/model/openweathermodel/HourlyCity;-><init>()V

    .line 2026
    .line 2027
    .line 2028
    move-object/from16 v7, v35

    .line 2029
    .line 2030
    invoke-virtual {v1, v7}, Lcom/anagh/weather/model/openweathermodel/HourlyCity;->setName(Ljava/lang/String;)V

    .line 2031
    .line 2032
    .line 2033
    new-instance v2, Lcom/anagh/weather/model/openweathermodel/Coord;

    .line 2034
    .line 2035
    invoke-direct {v2}, Lcom/anagh/weather/model/openweathermodel/Coord;-><init>()V

    .line 2036
    .line 2037
    .line 2038
    move-wide/from16 v8, v33

    .line 2039
    .line 2040
    invoke-virtual {v2, v8, v9}, Lcom/anagh/weather/model/openweathermodel/Coord;->setLat(D)V

    .line 2041
    .line 2042
    .line 2043
    move-wide/from16 v14, v31

    .line 2044
    .line 2045
    invoke-virtual {v2, v14, v15}, Lcom/anagh/weather/model/openweathermodel/Coord;->setLon(D)V

    .line 2046
    .line 2047
    .line 2048
    invoke-virtual {v1, v2}, Lcom/anagh/weather/model/openweathermodel/HourlyCity;->setCoord(Lcom/anagh/weather/model/openweathermodel/Coord;)V

    .line 2049
    .line 2050
    .line 2051
    move-wide/from16 v2, p3

    .line 2052
    .line 2053
    invoke-virtual {v1, v2, v3}, Lcom/anagh/weather/model/openweathermodel/HourlyCity;->setTimezone(J)V

    .line 2054
    .line 2055
    .line 2056
    const/4 v11, 0x0

    .line 2057
    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2058
    .line 2059
    .line 2060
    move-result-object v6

    .line 2061
    check-cast v6, Lcom/anagh/weather/model/visualcrossing/Day;

    .line 2062
    .line 2063
    if-eqz v6, :cond_71

    .line 2064
    .line 2065
    iget-object v10, v6, Lcom/anagh/weather/model/visualcrossing/Day;->sunriseEpoch:Ljava/lang/Long;

    .line 2066
    .line 2067
    move-wide/from16 p3, v2

    .line 2068
    .line 2069
    move-object/from16 v36, v12

    .line 2070
    .line 2071
    const-wide/16 v11, 0x0

    .line 2072
    .line 2073
    invoke-static {v11, v12, v10}, Lb4/d;->l(JLjava/lang/Long;)J

    .line 2074
    .line 2075
    .line 2076
    move-result-wide v2

    .line 2077
    invoke-virtual {v1, v2, v3}, Lcom/anagh/weather/model/openweathermodel/HourlyCity;->setSunrise(J)V

    .line 2078
    .line 2079
    .line 2080
    iget-object v2, v6, Lcom/anagh/weather/model/visualcrossing/Day;->sunsetEpoch:Ljava/lang/Long;

    .line 2081
    .line 2082
    invoke-static {v11, v12, v2}, Lb4/d;->l(JLjava/lang/Long;)J

    .line 2083
    .line 2084
    .line 2085
    move-result-wide v2

    .line 2086
    invoke-virtual {v1, v2, v3}, Lcom/anagh/weather/model/openweathermodel/HourlyCity;->setSunset(J)V

    .line 2087
    .line 2088
    .line 2089
    goto :goto_5b

    .line 2090
    :cond_71
    move-wide/from16 p3, v2

    .line 2091
    .line 2092
    move-object/from16 v36, v12

    .line 2093
    .line 2094
    :goto_5b
    invoke-virtual {v0, v1}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->setCity(Lcom/anagh/weather/model/openweathermodel/HourlyCity;)V

    .line 2095
    .line 2096
    .line 2097
    :goto_5c
    move-object/from16 v31, v0

    .line 2098
    .line 2099
    goto :goto_5d

    .line 2100
    :cond_72
    move-wide/from16 v25, v0

    .line 2101
    .line 2102
    move-wide/from16 v14, v31

    .line 2103
    .line 2104
    move-wide/from16 v8, v33

    .line 2105
    .line 2106
    move-object/from16 v7, v35

    .line 2107
    .line 2108
    const/16 v31, 0x0

    .line 2109
    .line 2110
    :goto_5d
    if-eqz p2, :cond_79

    .line 2111
    .line 2112
    invoke-interface/range {v36 .. v36}, Ljava/util/List;->size()I

    .line 2113
    .line 2114
    .line 2115
    move-result v0

    .line 2116
    const/16 v1, 0x8

    .line 2117
    .line 2118
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 2119
    .line 2120
    .line 2121
    move-result v0

    .line 2122
    new-instance v1, Ljava/util/ArrayList;

    .line 2123
    .line 2124
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 2125
    .line 2126
    .line 2127
    const/4 v11, 0x0

    .line 2128
    :goto_5e
    if-ge v11, v0, :cond_77

    .line 2129
    .line 2130
    move-object/from16 v12, v36

    .line 2131
    .line 2132
    invoke-interface {v12, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 2133
    .line 2134
    .line 2135
    move-result-object v2

    .line 2136
    check-cast v2, Lcom/anagh/weather/model/visualcrossing/Day;

    .line 2137
    .line 2138
    if-nez v2, :cond_73

    .line 2139
    .line 2140
    move/from16 p0, v0

    .line 2141
    .line 2142
    move-object/from16 v30, v5

    .line 2143
    .line 2144
    move/from16 v18, v11

    .line 2145
    .line 2146
    move-object/from16 v36, v12

    .line 2147
    .line 2148
    move-wide/from16 v32, v14

    .line 2149
    .line 2150
    const-wide/high16 v10, 0x4059000000000000L    # 100.0

    .line 2151
    .line 2152
    const-wide/16 v12, 0x0

    .line 2153
    .line 2154
    goto/16 :goto_62

    .line 2155
    .line 2156
    :cond_73
    new-instance v3, Lcom/anagh/weather/model/openweathermodel/Daily;

    .line 2157
    .line 2158
    invoke-direct {v3}, Lcom/anagh/weather/model/openweathermodel/Daily;-><init>()V

    .line 2159
    .line 2160
    .line 2161
    iget-object v6, v2, Lcom/anagh/weather/model/visualcrossing/Day;->datetimeEpoch:Ljava/lang/Long;

    .line 2162
    .line 2163
    move-object/from16 v36, v12

    .line 2164
    .line 2165
    int-to-long v12, v11

    .line 2166
    const-wide/32 v27, 0x15180

    .line 2167
    .line 2168
    .line 2169
    mul-long v12, v12, v27

    .line 2170
    .line 2171
    add-long v12, v12, v21

    .line 2172
    .line 2173
    invoke-static {v12, v13, v6}, Lb4/d;->l(JLjava/lang/Long;)J

    .line 2174
    .line 2175
    .line 2176
    move-result-wide v12

    .line 2177
    invoke-virtual {v3, v12, v13}, Lcom/anagh/weather/model/openweathermodel/Daily;->setDt(J)V

    .line 2178
    .line 2179
    .line 2180
    iget-object v6, v2, Lcom/anagh/weather/model/visualcrossing/Day;->sunriseEpoch:Ljava/lang/Long;

    .line 2181
    .line 2182
    move-object/from16 v30, v5

    .line 2183
    .line 2184
    const-wide/16 v12, 0x0

    .line 2185
    .line 2186
    invoke-static {v12, v13, v6}, Lb4/d;->l(JLjava/lang/Long;)J

    .line 2187
    .line 2188
    .line 2189
    move-result-wide v5

    .line 2190
    invoke-virtual {v3, v5, v6}, Lcom/anagh/weather/model/openweathermodel/Daily;->setSunrise(J)V

    .line 2191
    .line 2192
    .line 2193
    iget-object v5, v2, Lcom/anagh/weather/model/visualcrossing/Day;->sunsetEpoch:Ljava/lang/Long;

    .line 2194
    .line 2195
    invoke-static {v12, v13, v5}, Lb4/d;->l(JLjava/lang/Long;)J

    .line 2196
    .line 2197
    .line 2198
    move-result-wide v5

    .line 2199
    invoke-virtual {v3, v5, v6}, Lcom/anagh/weather/model/openweathermodel/Daily;->setSunset(J)V

    .line 2200
    .line 2201
    .line 2202
    iget-object v5, v2, Lcom/anagh/weather/model/visualcrossing/Day;->temp:Ljava/lang/Double;

    .line 2203
    .line 2204
    const-wide/16 v12, 0x0

    .line 2205
    .line 2206
    invoke-static {v5, v12, v13}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2207
    .line 2208
    .line 2209
    move-result-wide v5

    .line 2210
    iget-object v10, v2, Lcom/anagh/weather/model/visualcrossing/Day;->tempmin:Ljava/lang/Double;

    .line 2211
    .line 2212
    invoke-static {v10, v5, v6}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2213
    .line 2214
    .line 2215
    move-result-wide v12

    .line 2216
    iget-object v10, v2, Lcom/anagh/weather/model/visualcrossing/Day;->tempmax:Ljava/lang/Double;

    .line 2217
    .line 2218
    invoke-static {v10, v5, v6}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2219
    .line 2220
    .line 2221
    move-result-wide v27

    .line 2222
    cmpg-double v10, v27, v12

    .line 2223
    .line 2224
    move/from16 v18, v11

    .line 2225
    .line 2226
    if-gez v10, :cond_74

    .line 2227
    .line 2228
    move-wide v10, v12

    .line 2229
    move-wide/from16 v12, v27

    .line 2230
    .line 2231
    :goto_5f
    move/from16 p0, v0

    .line 2232
    .line 2233
    goto :goto_60

    .line 2234
    :cond_74
    move-wide/from16 v10, v27

    .line 2235
    .line 2236
    goto :goto_5f

    .line 2237
    :goto_60
    new-instance v0, Lcom/anagh/weather/model/openweathermodel/Temp;

    .line 2238
    .line 2239
    invoke-direct {v0}, Lcom/anagh/weather/model/openweathermodel/Temp;-><init>()V

    .line 2240
    .line 2241
    .line 2242
    invoke-static {v5, v6, v4}, Lb4/d;->b(DZ)D

    .line 2243
    .line 2244
    .line 2245
    move-result-wide v27

    .line 2246
    move-wide/from16 v32, v14

    .line 2247
    .line 2248
    invoke-static/range {v27 .. v28}, Ljava/lang/Math;->round(D)J

    .line 2249
    .line 2250
    .line 2251
    move-result-wide v14

    .line 2252
    long-to-double v14, v14

    .line 2253
    invoke-virtual {v0, v14, v15}, Lcom/anagh/weather/model/openweathermodel/Temp;->setDay(D)V

    .line 2254
    .line 2255
    .line 2256
    invoke-static {v12, v13, v4}, Lb4/d;->b(DZ)D

    .line 2257
    .line 2258
    .line 2259
    move-result-wide v12

    .line 2260
    invoke-static {v12, v13}, Ljava/lang/Math;->round(D)J

    .line 2261
    .line 2262
    .line 2263
    move-result-wide v12

    .line 2264
    long-to-double v12, v12

    .line 2265
    invoke-virtual {v0, v12, v13}, Lcom/anagh/weather/model/openweathermodel/Temp;->setMin(D)V

    .line 2266
    .line 2267
    .line 2268
    invoke-static {v10, v11, v4}, Lb4/d;->b(DZ)D

    .line 2269
    .line 2270
    .line 2271
    move-result-wide v10

    .line 2272
    invoke-static {v10, v11}, Ljava/lang/Math;->round(D)J

    .line 2273
    .line 2274
    .line 2275
    move-result-wide v10

    .line 2276
    long-to-double v10, v10

    .line 2277
    invoke-virtual {v0, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Temp;->setMax(D)V

    .line 2278
    .line 2279
    .line 2280
    invoke-virtual {v0}, Lcom/anagh/weather/model/openweathermodel/Temp;->getMin()I

    .line 2281
    .line 2282
    .line 2283
    move-result v10

    .line 2284
    int-to-double v10, v10

    .line 2285
    invoke-virtual {v0, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Temp;->setMorn(D)V

    .line 2286
    .line 2287
    .line 2288
    invoke-virtual {v0}, Lcom/anagh/weather/model/openweathermodel/Temp;->getMin()I

    .line 2289
    .line 2290
    .line 2291
    move-result v10

    .line 2292
    int-to-double v10, v10

    .line 2293
    invoke-virtual {v0, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Temp;->setNight(D)V

    .line 2294
    .line 2295
    .line 2296
    invoke-virtual {v0}, Lcom/anagh/weather/model/openweathermodel/Temp;->getDay()D

    .line 2297
    .line 2298
    .line 2299
    move-result-wide v10

    .line 2300
    invoke-virtual {v0, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Temp;->setEve(D)V

    .line 2301
    .line 2302
    .line 2303
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Daily;->setTemp(Lcom/anagh/weather/model/openweathermodel/Temp;)V

    .line 2304
    .line 2305
    .line 2306
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->feelslike:Ljava/lang/Double;

    .line 2307
    .line 2308
    invoke-static {v0, v5, v6}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2309
    .line 2310
    .line 2311
    move-result-wide v5

    .line 2312
    new-instance v0, Lcom/anagh/weather/model/openweathermodel/FeelsLike;

    .line 2313
    .line 2314
    invoke-direct {v0}, Lcom/anagh/weather/model/openweathermodel/FeelsLike;-><init>()V

    .line 2315
    .line 2316
    .line 2317
    invoke-static {v5, v6, v4}, Lb4/d;->b(DZ)D

    .line 2318
    .line 2319
    .line 2320
    move-result-wide v5

    .line 2321
    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    .line 2322
    .line 2323
    .line 2324
    move-result-wide v5

    .line 2325
    long-to-double v5, v5

    .line 2326
    invoke-virtual {v0, v5, v6}, Lcom/anagh/weather/model/openweathermodel/FeelsLike;->setDay(D)V

    .line 2327
    .line 2328
    .line 2329
    invoke-virtual {v0, v5, v6}, Lcom/anagh/weather/model/openweathermodel/FeelsLike;->setNight(D)V

    .line 2330
    .line 2331
    .line 2332
    invoke-virtual {v0, v5, v6}, Lcom/anagh/weather/model/openweathermodel/FeelsLike;->setEve(D)V

    .line 2333
    .line 2334
    .line 2335
    invoke-virtual {v0, v5, v6}, Lcom/anagh/weather/model/openweathermodel/FeelsLike;->setMorn(D)V

    .line 2336
    .line 2337
    .line 2338
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Daily;->setFeelsLike(Lcom/anagh/weather/model/openweathermodel/FeelsLike;)V

    .line 2339
    .line 2340
    .line 2341
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->pressure:Ljava/lang/Double;

    .line 2342
    .line 2343
    const-wide/16 v11, 0x0

    .line 2344
    .line 2345
    invoke-static {v0, v11, v12}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2346
    .line 2347
    .line 2348
    move-result-wide v5

    .line 2349
    invoke-static {v11, v12, v5, v6}, Ljava/lang/Math;->max(DD)D

    .line 2350
    .line 2351
    .line 2352
    move-result-wide v5

    .line 2353
    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    .line 2354
    .line 2355
    .line 2356
    move-result-wide v5

    .line 2357
    invoke-virtual {v3, v5, v6}, Lcom/anagh/weather/model/openweathermodel/Daily;->setPressure(J)V

    .line 2358
    .line 2359
    .line 2360
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->humidity:Ljava/lang/Double;

    .line 2361
    .line 2362
    invoke-static {v0, v11, v12}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2363
    .line 2364
    .line 2365
    move-result-wide v5

    .line 2366
    const-wide/high16 v13, 0x4059000000000000L    # 100.0

    .line 2367
    .line 2368
    invoke-static {v5, v6, v13, v14}, Lb4/d;->a(DD)D

    .line 2369
    .line 2370
    .line 2371
    move-result-wide v5

    .line 2372
    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    .line 2373
    .line 2374
    .line 2375
    move-result-wide v5

    .line 2376
    invoke-virtual {v3, v5, v6}, Lcom/anagh/weather/model/openweathermodel/Daily;->setHumidity(J)V

    .line 2377
    .line 2378
    .line 2379
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->windspeed:Ljava/lang/Double;

    .line 2380
    .line 2381
    invoke-static {v0, v11, v12}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2382
    .line 2383
    .line 2384
    move-result-wide v5

    .line 2385
    invoke-static {v11, v12, v5, v6}, Ljava/lang/Math;->max(DD)D

    .line 2386
    .line 2387
    .line 2388
    move-result-wide v5

    .line 2389
    invoke-static {v5, v6, v4}, Lb4/d;->c(DZ)D

    .line 2390
    .line 2391
    .line 2392
    move-result-wide v5

    .line 2393
    invoke-virtual {v3, v5, v6}, Lcom/anagh/weather/model/openweathermodel/Daily;->setSpeed(D)V

    .line 2394
    .line 2395
    .line 2396
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->winddir:Ljava/lang/Double;

    .line 2397
    .line 2398
    invoke-static {v0, v11, v12}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2399
    .line 2400
    .line 2401
    move-result-wide v5

    .line 2402
    invoke-static {v5, v6}, Lb4/d;->k(D)I

    .line 2403
    .line 2404
    .line 2405
    move-result v0

    .line 2406
    int-to-long v5, v0

    .line 2407
    invoke-virtual {v3, v5, v6}, Lcom/anagh/weather/model/openweathermodel/Daily;->setDeg(J)V

    .line 2408
    .line 2409
    .line 2410
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->precipprob:Ljava/lang/Double;

    .line 2411
    .line 2412
    invoke-static {v0, v11, v12}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2413
    .line 2414
    .line 2415
    move-result-wide v5

    .line 2416
    const-wide/high16 v10, 0x4059000000000000L    # 100.0

    .line 2417
    .line 2418
    invoke-static {v5, v6, v10, v11}, Lb4/d;->a(DD)D

    .line 2419
    .line 2420
    .line 2421
    move-result-wide v5

    .line 2422
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->cloudcover:Ljava/lang/Double;

    .line 2423
    .line 2424
    invoke-static {v0}, Lb4/d;->g(Ljava/lang/Double;)Z

    .line 2425
    .line 2426
    .line 2427
    move-result v0

    .line 2428
    if-eqz v0, :cond_75

    .line 2429
    .line 2430
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->cloudcover:Ljava/lang/Double;

    .line 2431
    .line 2432
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    .line 2433
    .line 2434
    .line 2435
    move-result-wide v12

    .line 2436
    invoke-static {v12, v13, v10, v11}, Lb4/d;->a(DD)D

    .line 2437
    .line 2438
    .line 2439
    move-result-wide v12

    .line 2440
    move-wide/from16 v41, v12

    .line 2441
    .line 2442
    goto :goto_61

    .line 2443
    :cond_75
    move-wide/from16 v41, v5

    .line 2444
    .line 2445
    :goto_61
    invoke-static/range {v41 .. v42}, Ljava/lang/Math;->round(D)J

    .line 2446
    .line 2447
    .line 2448
    move-result-wide v12

    .line 2449
    long-to-int v0, v12

    .line 2450
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Daily;->setClouds(I)V

    .line 2451
    .line 2452
    .line 2453
    div-double/2addr v5, v10

    .line 2454
    invoke-virtual {v3, v5, v6}, Lcom/anagh/weather/model/openweathermodel/Daily;->setPop(D)V

    .line 2455
    .line 2456
    .line 2457
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->precip:Ljava/lang/Double;

    .line 2458
    .line 2459
    const-wide/16 v12, 0x0

    .line 2460
    .line 2461
    invoke-static {v0, v12, v13}, Lb4/d;->d(Ljava/lang/Double;D)D

    .line 2462
    .line 2463
    .line 2464
    move-result-wide v5

    .line 2465
    invoke-static {v12, v13, v5, v6}, Ljava/lang/Math;->max(DD)D

    .line 2466
    .line 2467
    .line 2468
    move-result-wide v39

    .line 2469
    cmpl-double v0, v39, v12

    .line 2470
    .line 2471
    if-lez v0, :cond_76

    .line 2472
    .line 2473
    mul-double v5, v39, v25

    .line 2474
    .line 2475
    invoke-static {v5, v6}, Ljava/lang/Math;->round(D)J

    .line 2476
    .line 2477
    .line 2478
    move-result-wide v5

    .line 2479
    long-to-double v5, v5

    .line 2480
    div-double v5, v5, v25

    .line 2481
    .line 2482
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    .line 2483
    .line 2484
    .line 2485
    move-result-object v0

    .line 2486
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Daily;->setRain(Ljava/lang/Double;)V

    .line 2487
    .line 2488
    .line 2489
    :cond_76
    iget-object v0, v2, Lcom/anagh/weather/model/visualcrossing/Day;->icon:Ljava/lang/String;

    .line 2490
    .line 2491
    iget-object v2, v2, Lcom/anagh/weather/model/visualcrossing/Day;->conditions:Ljava/lang/String;

    .line 2492
    .line 2493
    const/16 v43, 0x0

    .line 2494
    .line 2495
    move-object/from16 v37, v0

    .line 2496
    .line 2497
    move-object/from16 v38, v2

    .line 2498
    .line 2499
    invoke-static/range {v37 .. v43}, Lb4/d;->j(Ljava/lang/String;Ljava/lang/String;DDZ)Lcom/anagh/weather/model/openweathermodel/Weather;

    .line 2500
    .line 2501
    .line 2502
    move-result-object v0

    .line 2503
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 2504
    .line 2505
    .line 2506
    move-result-object v0

    .line 2507
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/Daily;->setWeather(Ljava/util/List;)V

    .line 2508
    .line 2509
    .line 2510
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 2511
    .line 2512
    .line 2513
    :goto_62
    add-int/lit8 v0, v18, 0x1

    .line 2514
    .line 2515
    move v11, v0

    .line 2516
    move-object/from16 v5, v30

    .line 2517
    .line 2518
    move-wide/from16 v14, v32

    .line 2519
    .line 2520
    move/from16 v0, p0

    .line 2521
    .line 2522
    goto/16 :goto_5e

    .line 2523
    .line 2524
    :cond_77
    move-object/from16 v30, v5

    .line 2525
    .line 2526
    move-wide/from16 v32, v14

    .line 2527
    .line 2528
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 2529
    .line 2530
    .line 2531
    move-result v0

    .line 2532
    if-eqz v0, :cond_78

    .line 2533
    .line 2534
    const/4 v6, 0x0

    .line 2535
    goto :goto_63

    .line 2536
    :cond_78
    new-instance v6, Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 2537
    .line 2538
    invoke-direct {v6}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;-><init>()V

    .line 2539
    .line 2540
    .line 2541
    const-string v0, "200"

    .line 2542
    .line 2543
    invoke-virtual {v6, v0}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->setCod(Ljava/lang/String;)V

    .line 2544
    .line 2545
    .line 2546
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 2547
    .line 2548
    .line 2549
    move-result v0

    .line 2550
    int-to-long v2, v0

    .line 2551
    invoke-virtual {v6, v2, v3}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->setCnt(J)V

    .line 2552
    .line 2553
    .line 2554
    invoke-virtual {v6, v1}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->setList(Ljava/util/List;)V

    .line 2555
    .line 2556
    .line 2557
    new-instance v0, Lcom/anagh/weather/model/openweathermodel/DailyCity;

    .line 2558
    .line 2559
    invoke-direct {v0}, Lcom/anagh/weather/model/openweathermodel/DailyCity;-><init>()V

    .line 2560
    .line 2561
    .line 2562
    invoke-virtual {v0, v7}, Lcom/anagh/weather/model/openweathermodel/DailyCity;->setName(Ljava/lang/String;)V

    .line 2563
    .line 2564
    .line 2565
    new-instance v1, Lcom/anagh/weather/model/openweathermodel/Coord;

    .line 2566
    .line 2567
    invoke-direct {v1}, Lcom/anagh/weather/model/openweathermodel/Coord;-><init>()V

    .line 2568
    .line 2569
    .line 2570
    invoke-virtual {v1, v8, v9}, Lcom/anagh/weather/model/openweathermodel/Coord;->setLat(D)V

    .line 2571
    .line 2572
    .line 2573
    move-wide/from16 v14, v32

    .line 2574
    .line 2575
    invoke-virtual {v1, v14, v15}, Lcom/anagh/weather/model/openweathermodel/Coord;->setLon(D)V

    .line 2576
    .line 2577
    .line 2578
    invoke-virtual {v0, v1}, Lcom/anagh/weather/model/openweathermodel/DailyCity;->setCoord(Lcom/anagh/weather/model/openweathermodel/Coord;)V

    .line 2579
    .line 2580
    .line 2581
    move-wide/from16 v2, p3

    .line 2582
    .line 2583
    invoke-virtual {v0, v2, v3}, Lcom/anagh/weather/model/openweathermodel/DailyCity;->setTimezone(J)V

    .line 2584
    .line 2585
    .line 2586
    invoke-virtual {v6, v0}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->setCity(Lcom/anagh/weather/model/openweathermodel/DailyCity;)V

    .line 2587
    .line 2588
    .line 2589
    :goto_63
    move-object/from16 v32, v6

    .line 2590
    .line 2591
    goto :goto_64

    .line 2592
    :cond_79
    move-object/from16 v30, v5

    .line 2593
    .line 2594
    const/16 v32, 0x0

    .line 2595
    .line 2596
    :goto_64
    new-instance v29, Lm3/d;

    .line 2597
    .line 2598
    const-string v33, "visual_crossing"

    .line 2599
    .line 2600
    const/16 v34, 0xb

    .line 2601
    .line 2602
    const/16 v35, 0x0

    .line 2603
    .line 2604
    invoke-direct/range {v29 .. v35}, Lm3/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 2605
    .line 2606
    .line 2607
    move-object/from16 v6, v29

    .line 2608
    .line 2609
    :goto_65
    if-eqz v6, :cond_7a

    .line 2610
    .line 2611
    return-object v6

    .line 2612
    :cond_7a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 2613
    .line 2614
    const-string v1, "Invalid Visual Crossing response payload"

    .line 2615
    .line 2616
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 2617
    .line 2618
    .line 2619
    throw v0

    .line 2620
    :cond_7b
    new-instance v0, Ld4/b;

    .line 2621
    .line 2622
    iget-object v1, v5, Lh5/M;->a:LT4/G;

    .line 2623
    .line 2624
    iget v2, v1, LT4/G;->m:I

    .line 2625
    .line 2626
    iget-object v1, v1, LT4/G;->n:Ljava/lang/String;

    .line 2627
    .line 2628
    const-string v3, "visual_crossing"

    .line 2629
    .line 2630
    invoke-direct {v0, v2, v1, v3}, Ld4/b;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 2631
    .line 2632
    .line 2633
    throw v0
.end method
