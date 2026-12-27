.class public abstract Lb4/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile a:Lcom/anagh/weather/request/openweatherrequest/WeatherService;


# direct methods
.method public static a(Landroid/content/Context;DDZLjava/lang/String;)Lm3/d;
    .locals 43

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    sget-object v2, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-nez v2, :cond_0

    .line 13
    .line 14
    const-string v2, "com.anagh.openliquid"

    .line 15
    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    const-string v1, "c2b4356399bad096b3c343b9b5f99a42"

    .line 23
    .line 24
    move-object v11, v1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v11, 0x0

    .line 27
    :goto_0
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    if-nez v1, :cond_2d

    .line 32
    .line 33
    sget-object v1, Lcom/anagh/weather/network/n;->a:Ljava/lang/Object;

    .line 34
    .line 35
    if-eqz p5, :cond_1

    .line 36
    .line 37
    const-string v1, "metric"

    .line 38
    .line 39
    :goto_1
    move-object v9, v1

    .line 40
    goto :goto_2

    .line 41
    :cond_1
    const-string v1, "imperial"

    .line 42
    .line 43
    goto :goto_1

    .line 44
    :goto_2
    sget-object v1, Lb4/b;->a:Lcom/anagh/weather/request/openweatherrequest/WeatherService;

    .line 45
    .line 46
    if-nez v1, :cond_4

    .line 47
    .line 48
    const-class v2, Lb4/b;

    .line 49
    .line 50
    monitor-enter v2

    .line 51
    :try_start_0
    sget-object v1, Lb4/b;->a:Lcom/anagh/weather/request/openweatherrequest/WeatherService;

    .line 52
    .line 53
    if-nez v1, :cond_3

    .line 54
    .line 55
    invoke-static {}, Lcom/anagh/weather/network/c;->b()LT4/x;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    .line 61
    .line 62
    new-instance v4, LT4/w;

    .line 63
    .line 64
    invoke-direct {v4, v1}, LT4/w;-><init>(LT4/x;)V

    .line 65
    .line 66
    .line 67
    sget-object v1, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    .line 68
    .line 69
    const-wide/16 v5, 0x4

    .line 70
    .line 71
    invoke-static {v5, v6}, LU4/b;->b(J)I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    iput v1, v4, LT4/w;->v:I

    .line 76
    .line 77
    const-wide/16 v7, 0x5

    .line 78
    .line 79
    invoke-static {v7, v8}, LU4/b;->b(J)I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    iput v1, v4, LT4/w;->w:I

    .line 84
    .line 85
    invoke-static {v5, v6}, LU4/b;->b(J)I

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    iput v1, v4, LT4/w;->x:I

    .line 90
    .line 91
    const-wide/16 v5, 0x6

    .line 92
    .line 93
    invoke-static {v5, v6}, LU4/b;->b(J)I

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    iput v1, v4, LT4/w;->u:I

    .line 98
    .line 99
    new-instance v1, LT4/x;

    .line 100
    .line 101
    invoke-direct {v1, v4}, LT4/x;-><init>(LT4/w;)V

    .line 102
    .line 103
    .line 104
    new-instance v4, LB1/n;

    .line 105
    .line 106
    const/16 v5, 0x14

    .line 107
    .line 108
    invoke-direct {v4, v5}, LB1/n;-><init>(I)V

    .line 109
    .line 110
    .line 111
    const-string v5, "https://api.openweathermap.org/"

    .line 112
    .line 113
    invoke-virtual {v4, v5}, LB1/n;->c(Ljava/lang/String;)V

    .line 114
    .line 115
    .line 116
    iput-object v1, v4, LB1/n;->m:Ljava/lang/Object;

    .line 117
    .line 118
    sget-object v1, Lcom/anagh/weather/network/n;->j:LD1/m;

    .line 119
    .line 120
    if-eqz v1, :cond_2

    .line 121
    .line 122
    new-instance v5, Li5/a;

    .line 123
    .line 124
    invoke-direct {v5, v1}, Li5/a;-><init>(LD1/m;)V

    .line 125
    .line 126
    .line 127
    iget-object v1, v4, LB1/n;->o:Ljava/lang/Object;

    .line 128
    .line 129
    check-cast v1, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    invoke-virtual {v4}, LB1/n;->h()LA1/p;

    .line 135
    .line 136
    .line 137
    move-result-object v1

    .line 138
    const-class v4, Lcom/anagh/weather/request/openweatherrequest/WeatherService;

    .line 139
    .line 140
    invoke-virtual {v1, v4}, LA1/p;->c(Ljava/lang/Class;)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v1

    .line 144
    check-cast v1, Lcom/anagh/weather/request/openweatherrequest/WeatherService;

    .line 145
    .line 146
    sput-object v1, Lb4/b;->a:Lcom/anagh/weather/request/openweatherrequest/WeatherService;

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :catchall_0
    move-exception v0

    .line 150
    goto :goto_4

    .line 151
    :cond_2
    new-instance v0, Ljava/lang/NullPointerException;

    .line 152
    .line 153
    const-string v1, "gson == null"

    .line 154
    .line 155
    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 156
    .line 157
    .line 158
    throw v0

    .line 159
    :cond_3
    :goto_3
    monitor-exit v2

    .line 160
    :cond_4
    move-wide/from16 v5, p1

    .line 161
    .line 162
    move-wide/from16 v7, p3

    .line 163
    .line 164
    move-object/from16 v10, p6

    .line 165
    .line 166
    move-object v4, v1

    .line 167
    goto :goto_5

    .line 168
    :goto_4
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 169
    throw v0

    .line 170
    :goto_5
    invoke-interface/range {v4 .. v11}, Lcom/anagh/weather/request/openweatherrequest/WeatherService;->getCurrentWeatherData(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh5/c;

    .line 171
    .line 172
    .line 173
    move-result-object v1

    .line 174
    invoke-interface/range {v4 .. v11}, Lcom/anagh/weather/request/openweatherrequest/WeatherService;->getFreeForecastData(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lh5/c;

    .line 175
    .line 176
    .line 177
    move-result-object v2

    .line 178
    new-instance v4, Ljava/util/concurrent/CountDownLatch;

    .line 179
    .line 180
    const/4 v5, 0x2

    .line 181
    invoke-direct {v4, v5}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 182
    .line 183
    .line 184
    new-instance v6, Ljava/util/concurrent/atomic/AtomicReference;

    .line 185
    .line 186
    invoke-direct {v6}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 187
    .line 188
    .line 189
    new-instance v7, Ljava/util/concurrent/atomic/AtomicReference;

    .line 190
    .line 191
    invoke-direct {v7}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 192
    .line 193
    .line 194
    new-instance v8, Ljava/util/concurrent/atomic/AtomicReference;

    .line 195
    .line 196
    invoke-direct {v8}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 197
    .line 198
    .line 199
    new-instance v9, Ljava/util/concurrent/atomic/AtomicReference;

    .line 200
    .line 201
    invoke-direct {v9}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 202
    .line 203
    .line 204
    sget-object v10, Lt4/f;->b:Lf4/e;

    .line 205
    .line 206
    new-instance v11, Lb4/a;

    .line 207
    .line 208
    const/4 v12, 0x0

    .line 209
    move-object/from16 p3, v1

    .line 210
    .line 211
    move-object/from16 p5, v4

    .line 212
    .line 213
    move-object/from16 p2, v6

    .line 214
    .line 215
    move-object/from16 p4, v7

    .line 216
    .line 217
    move-object/from16 p1, v11

    .line 218
    .line 219
    const/16 p6, 0x0

    .line 220
    .line 221
    invoke-direct/range {p1 .. p6}, Lb4/a;-><init>(Ljava/util/concurrent/atomic/AtomicReference;Lh5/c;Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/CountDownLatch;I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v10, v11}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 225
    .line 226
    .line 227
    new-instance v11, Lb4/a;

    .line 228
    .line 229
    const/4 v12, 0x1

    .line 230
    move-object/from16 p3, v2

    .line 231
    .line 232
    move-object/from16 p5, v4

    .line 233
    .line 234
    move-object/from16 p2, v8

    .line 235
    .line 236
    move-object/from16 p4, v9

    .line 237
    .line 238
    move-object/from16 p1, v11

    .line 239
    .line 240
    const/16 p6, 0x1

    .line 241
    .line 242
    invoke-direct/range {p1 .. p6}, Lb4/a;-><init>(Ljava/util/concurrent/atomic/AtomicReference;Lh5/c;Ljava/util/concurrent/atomic/AtomicReference;Ljava/util/concurrent/CountDownLatch;I)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v10, v11}, Lf4/e;->b(Ljava/lang/Runnable;)Lh4/b;

    .line 246
    .line 247
    .line 248
    const-wide/16 v10, 0x1770

    .line 249
    .line 250
    sget-object v12, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    .line 251
    .line 252
    invoke-virtual {v4, v10, v11, v12}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    .line 253
    .line 254
    .line 255
    move-result v4

    .line 256
    if-nez v4, :cond_5

    .line 257
    .line 258
    :try_start_1
    invoke-interface {v1}, Lh5/c;->cancel()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 259
    .line 260
    .line 261
    :catchall_1
    :try_start_2
    invoke-interface {v2}, Lh5/c;->cancel()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 262
    .line 263
    .line 264
    goto :goto_6

    .line 265
    :catchall_2
    nop

    .line 266
    :cond_5
    :goto_6
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v1

    .line 270
    check-cast v1, Ljava/lang/Throwable;

    .line 271
    .line 272
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v2

    .line 276
    check-cast v2, Lh5/M;

    .line 277
    .line 278
    if-nez v2, :cond_8

    .line 279
    .line 280
    instance-of v0, v1, Ljava/lang/Exception;

    .line 281
    .line 282
    if-nez v0, :cond_7

    .line 283
    .line 284
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 285
    .line 286
    if-eqz v1, :cond_6

    .line 287
    .line 288
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 289
    .line 290
    .line 291
    move-result-object v1

    .line 292
    goto :goto_7

    .line 293
    :cond_6
    const-string v1, "OpenWeather current request timed out"

    .line 294
    .line 295
    :goto_7
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    throw v0

    .line 299
    :cond_7
    check-cast v1, Ljava/lang/Exception;

    .line 300
    .line 301
    throw v1

    .line 302
    :cond_8
    iget-object v1, v2, Lh5/M;->a:LT4/G;

    .line 303
    .line 304
    invoke-virtual {v1}, LT4/G;->c()Z

    .line 305
    .line 306
    .line 307
    move-result v1

    .line 308
    if-eqz v1, :cond_2c

    .line 309
    .line 310
    iget-object v1, v2, Lh5/M;->b:Ljava/lang/Object;

    .line 311
    .line 312
    check-cast v1, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 313
    .line 314
    if-eqz v1, :cond_2b

    .line 315
    .line 316
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getMain()Lcom/anagh/weather/model/openweathermodel/Main;

    .line 317
    .line 318
    .line 319
    move-result-object v2

    .line 320
    if-eqz v2, :cond_2b

    .line 321
    .line 322
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getWeather()Ljava/util/List;

    .line 323
    .line 324
    .line 325
    move-result-object v2

    .line 326
    if-eqz v2, :cond_2b

    .line 327
    .line 328
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getWeather()Ljava/util/List;

    .line 329
    .line 330
    .line 331
    move-result-object v2

    .line 332
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 333
    .line 334
    .line 335
    move-result v2

    .line 336
    if-nez v2, :cond_2b

    .line 337
    .line 338
    invoke-virtual {v8}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    check-cast v2, Lh5/M;

    .line 343
    .line 344
    if-eqz v2, :cond_29

    .line 345
    .line 346
    iget-object v4, v2, Lh5/M;->a:LT4/G;

    .line 347
    .line 348
    invoke-virtual {v4}, LT4/G;->c()Z

    .line 349
    .line 350
    .line 351
    move-result v4

    .line 352
    if-eqz v4, :cond_26

    .line 353
    .line 354
    iget-object v2, v2, Lh5/M;->b:Ljava/lang/Object;

    .line 355
    .line 356
    check-cast v2, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 357
    .line 358
    if-eqz v2, :cond_25

    .line 359
    .line 360
    invoke-virtual {v2}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->getList()Ljava/util/List;

    .line 361
    .line 362
    .line 363
    move-result-object v4

    .line 364
    if-eqz v4, :cond_25

    .line 365
    .line 366
    invoke-virtual {v2}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->getList()Ljava/util/List;

    .line 367
    .line 368
    .line 369
    move-result-object v4

    .line 370
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 371
    .line 372
    .line 373
    move-result v4

    .line 374
    if-nez v4, :cond_25

    .line 375
    .line 376
    invoke-virtual {v2}, Lcom/anagh/weather/model/openweathermodel/HourlyResponse;->getList()Ljava/util/List;

    .line 377
    .line 378
    .line 379
    move-result-object v4

    .line 380
    if-eqz v4, :cond_f

    .line 381
    .line 382
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 383
    .line 384
    .line 385
    move-result v6

    .line 386
    if-eqz v6, :cond_9

    .line 387
    .line 388
    goto :goto_a

    .line 389
    :cond_9
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 390
    .line 391
    .line 392
    move-result-object v6

    .line 393
    invoke-static {v6}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    .line 394
    .line 395
    .line 396
    move-result-object v6

    .line 397
    new-instance v7, Ljava/util/LinkedHashMap;

    .line 398
    .line 399
    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    .line 400
    .line 401
    .line 402
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 403
    .line 404
    .line 405
    move-result v8

    .line 406
    const/4 v9, 0x0

    .line 407
    const/4 v10, 0x0

    .line 408
    :goto_8
    const-wide/16 v11, 0x0

    .line 409
    .line 410
    if-ge v10, v8, :cond_e

    .line 411
    .line 412
    invoke-interface {v4, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 413
    .line 414
    .line 415
    move-result-object v13

    .line 416
    check-cast v13, Lcom/anagh/weather/model/openweathermodel/Hourly;

    .line 417
    .line 418
    if-eqz v13, :cond_d

    .line 419
    .line 420
    invoke-virtual {v13}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getMain()Lcom/anagh/weather/model/openweathermodel/Main;

    .line 421
    .line 422
    .line 423
    move-result-object v14

    .line 424
    if-nez v14, :cond_a

    .line 425
    .line 426
    goto :goto_9

    .line 427
    :cond_a
    invoke-virtual {v13}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getDt()J

    .line 428
    .line 429
    .line 430
    move-result-wide v14

    .line 431
    cmp-long v16, v14, v11

    .line 432
    .line 433
    if-gtz v16, :cond_b

    .line 434
    .line 435
    goto :goto_9

    .line 436
    :cond_b
    invoke-virtual {v6, v14, v15}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v6, v0}, Ljava/util/Calendar;->get(I)I

    .line 440
    .line 441
    .line 442
    move-result v11

    .line 443
    mul-int/lit16 v11, v11, 0x3e8

    .line 444
    .line 445
    const/4 v12, 0x6

    .line 446
    invoke-virtual {v6, v12}, Ljava/util/Calendar;->get(I)I

    .line 447
    .line 448
    .line 449
    move-result v12

    .line 450
    add-int/2addr v12, v11

    .line 451
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 452
    .line 453
    .line 454
    move-result-object v11

    .line 455
    invoke-virtual {v7, v11}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v11

    .line 459
    check-cast v11, Ljava/util/List;

    .line 460
    .line 461
    if-nez v11, :cond_c

    .line 462
    .line 463
    new-instance v11, Ljava/util/ArrayList;

    .line 464
    .line 465
    const/16 v14, 0x8

    .line 466
    .line 467
    invoke-direct {v11, v14}, Ljava/util/ArrayList;-><init>(I)V

    .line 468
    .line 469
    .line 470
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 471
    .line 472
    .line 473
    move-result-object v12

    .line 474
    invoke-virtual {v7, v12, v11}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 475
    .line 476
    .line 477
    :cond_c
    invoke-interface {v11, v13}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 478
    .line 479
    .line 480
    :cond_d
    :goto_9
    add-int/2addr v10, v0

    .line 481
    goto :goto_8

    .line 482
    :cond_e
    invoke-virtual {v7}, Ljava/util/AbstractMap;->isEmpty()Z

    .line 483
    .line 484
    .line 485
    move-result v4

    .line 486
    if-eqz v4, :cond_10

    .line 487
    .line 488
    :cond_f
    :goto_a
    move-object/from16 v24, v1

    .line 489
    .line 490
    move-object/from16 v27, v2

    .line 491
    .line 492
    :goto_b
    const/4 v3, 0x0

    .line 493
    goto/16 :goto_16

    .line 494
    .line 495
    :cond_10
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getSys()Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;

    .line 496
    .line 497
    .line 498
    move-result-object v4

    .line 499
    const-wide/16 v13, 0x3e8

    .line 500
    .line 501
    if-eqz v4, :cond_11

    .line 502
    .line 503
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getSys()Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;

    .line 504
    .line 505
    .line 506
    move-result-object v4

    .line 507
    invoke-virtual {v4}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;->getSunrise()J

    .line 508
    .line 509
    .line 510
    move-result-wide v15

    .line 511
    div-long/2addr v15, v13

    .line 512
    goto :goto_c

    .line 513
    :cond_11
    move-wide v15, v11

    .line 514
    :goto_c
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getSys()Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;

    .line 515
    .line 516
    .line 517
    move-result-object v4

    .line 518
    if-eqz v4, :cond_12

    .line 519
    .line 520
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getSys()Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;

    .line 521
    .line 522
    .line 523
    move-result-object v4

    .line 524
    invoke-virtual {v4}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;->getSunset()J

    .line 525
    .line 526
    .line 527
    move-result-wide v17

    .line 528
    div-long v17, v17, v13

    .line 529
    .line 530
    goto :goto_d

    .line 531
    :cond_12
    move-wide/from16 v17, v11

    .line 532
    .line 533
    :goto_d
    new-instance v4, Ljava/util/ArrayList;

    .line 534
    .line 535
    invoke-virtual {v7}, Ljava/util/AbstractMap;->size()I

    .line 536
    .line 537
    .line 538
    move-result v8

    .line 539
    invoke-direct {v4, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    .line 543
    .line 544
    .line 545
    move-result-object v7

    .line 546
    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 547
    .line 548
    .line 549
    move-result-object v7

    .line 550
    const/4 v8, 0x0

    .line 551
    :goto_e
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    .line 552
    .line 553
    .line 554
    move-result v10

    .line 555
    if-eqz v10, :cond_23

    .line 556
    .line 557
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v10

    .line 561
    check-cast v10, Ljava/util/Map$Entry;

    .line 562
    .line 563
    invoke-interface {v10}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 564
    .line 565
    .line 566
    move-result-object v10

    .line 567
    check-cast v10, Ljava/util/List;

    .line 568
    .line 569
    if-eqz v10, :cond_13

    .line 570
    .line 571
    invoke-interface {v10}, Ljava/util/List;->isEmpty()Z

    .line 572
    .line 573
    .line 574
    move-result v19

    .line 575
    if-eqz v19, :cond_14

    .line 576
    .line 577
    :cond_13
    move-object/from16 v24, v1

    .line 578
    .line 579
    move-object/from16 v27, v2

    .line 580
    .line 581
    move-object v1, v4

    .line 582
    move-object v0, v6

    .line 583
    move-object/from16 v37, v7

    .line 584
    .line 585
    move-wide/from16 p0, v11

    .line 586
    .line 587
    const/4 v2, 0x0

    .line 588
    const/16 v20, 0x1

    .line 589
    .line 590
    goto/16 :goto_15

    .line 591
    .line 592
    :cond_14
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 593
    .line 594
    .line 595
    move-result v19

    .line 596
    const/16 v20, 0x1

    .line 597
    .line 598
    div-int/lit8 v0, v19, 0x2

    .line 599
    .line 600
    invoke-interface {v10, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    check-cast v0, Lcom/anagh/weather/model/openweathermodel/Hourly;

    .line 605
    .line 606
    invoke-interface {v10, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 607
    .line 608
    .line 609
    move-result-object v19

    .line 610
    check-cast v19, Lcom/anagh/weather/model/openweathermodel/Hourly;

    .line 611
    .line 612
    invoke-virtual/range {v19 .. v19}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getDt()J

    .line 613
    .line 614
    .line 615
    move-result-wide v21

    .line 616
    move-wide/from16 p0, v11

    .line 617
    .line 618
    div-long v11, v21, v13

    .line 619
    .line 620
    invoke-interface {v10}, Ljava/util/List;->size()I

    .line 621
    .line 622
    .line 623
    move-result v3

    .line 624
    const-wide/high16 v21, 0x7ff0000000000000L    # Double.POSITIVE_INFINITY

    .line 625
    .line 626
    const-wide/high16 v23, -0x10000000000000L    # Double.NEGATIVE_INFINITY

    .line 627
    .line 628
    const v25, 0x7fffffff

    .line 629
    .line 630
    .line 631
    move-wide/from16 v33, p0

    .line 632
    .line 633
    move-object/from16 v27, v2

    .line 634
    .line 635
    move-object/from16 v37, v7

    .line 636
    .line 637
    move-wide/from16 v13, v21

    .line 638
    .line 639
    const/4 v7, 0x0

    .line 640
    const v9, 0x7fffffff

    .line 641
    .line 642
    .line 643
    const-wide/16 v25, 0x0

    .line 644
    .line 645
    const/16 v28, 0x0

    .line 646
    .line 647
    const-wide/16 v29, 0x0

    .line 648
    .line 649
    const-wide/16 v31, 0x0

    .line 650
    .line 651
    const-wide/16 v35, 0x0

    .line 652
    .line 653
    move-object/from16 v21, v6

    .line 654
    .line 655
    move-wide/from16 v5, v23

    .line 656
    .line 657
    move-object/from16 v23, v0

    .line 658
    .line 659
    move-object/from16 v24, v1

    .line 660
    .line 661
    const/4 v0, 0x0

    .line 662
    move-wide/from16 v1, v33

    .line 663
    .line 664
    :goto_f
    if-ge v0, v3, :cond_1c

    .line 665
    .line 666
    invoke-interface {v10, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v38

    .line 670
    check-cast v38, Lcom/anagh/weather/model/openweathermodel/Hourly;

    .line 671
    .line 672
    invoke-virtual/range {v38 .. v38}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getMain()Lcom/anagh/weather/model/openweathermodel/Main;

    .line 673
    .line 674
    .line 675
    move-result-object v39

    .line 676
    if-nez v39, :cond_15

    .line 677
    .line 678
    move/from16 v40, v0

    .line 679
    .line 680
    move/from16 v42, v3

    .line 681
    .line 682
    move-object/from16 v41, v4

    .line 683
    .line 684
    move-object/from16 v0, v21

    .line 685
    .line 686
    goto/16 :goto_12

    .line 687
    .line 688
    :cond_15
    move/from16 v40, v0

    .line 689
    .line 690
    invoke-virtual/range {v39 .. v39}, Lcom/anagh/weather/model/openweathermodel/Main;->getTemp()I

    .line 691
    .line 692
    .line 693
    move-result v0

    .line 694
    move/from16 v42, v3

    .line 695
    .line 696
    move-object/from16 v41, v4

    .line 697
    .line 698
    int-to-double v3, v0

    .line 699
    cmpg-double v0, v3, v13

    .line 700
    .line 701
    if-gez v0, :cond_16

    .line 702
    .line 703
    move-wide v13, v3

    .line 704
    :cond_16
    cmpl-double v0, v3, v5

    .line 705
    .line 706
    if-lez v0, :cond_17

    .line 707
    .line 708
    move-wide v5, v3

    .line 709
    :cond_17
    add-double v25, v25, v3

    .line 710
    .line 711
    invoke-virtual/range {v38 .. v38}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getPop()D

    .line 712
    .line 713
    .line 714
    move-result-wide v3

    .line 715
    cmpl-double v0, v3, v31

    .line 716
    .line 717
    if-lez v0, :cond_18

    .line 718
    .line 719
    invoke-virtual/range {v38 .. v38}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getPop()D

    .line 720
    .line 721
    .line 722
    move-result-wide v3

    .line 723
    move-wide/from16 v31, v3

    .line 724
    .line 725
    :cond_18
    invoke-virtual/range {v38 .. v38}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getClouds()Lcom/anagh/weather/model/openweathermodel/Clouds;

    .line 726
    .line 727
    .line 728
    move-result-object v0

    .line 729
    if-eqz v0, :cond_19

    .line 730
    .line 731
    invoke-virtual/range {v38 .. v38}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getClouds()Lcom/anagh/weather/model/openweathermodel/Clouds;

    .line 732
    .line 733
    .line 734
    move-result-object v0

    .line 735
    invoke-virtual {v0}, Lcom/anagh/weather/model/openweathermodel/Clouds;->getAll()I

    .line 736
    .line 737
    .line 738
    move-result v0

    .line 739
    int-to-double v3, v0

    .line 740
    add-double v29, v29, v3

    .line 741
    .line 742
    :cond_19
    :try_start_3
    invoke-virtual/range {v39 .. v39}, Lcom/anagh/weather/model/openweathermodel/Main;->getHumidity()Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v0

    .line 746
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 747
    .line 748
    .line 749
    move-result v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 750
    int-to-long v3, v0

    .line 751
    add-long v3, v33, v3

    .line 752
    .line 753
    move-wide/from16 v33, v3

    .line 754
    .line 755
    goto :goto_10

    .line 756
    :catchall_3
    nop

    .line 757
    :goto_10
    invoke-virtual/range {v39 .. v39}, Lcom/anagh/weather/model/openweathermodel/Main;->getPressure()J

    .line 758
    .line 759
    .line 760
    move-result-wide v3

    .line 761
    add-long/2addr v1, v3

    .line 762
    invoke-virtual/range {v38 .. v38}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getWind()Lcom/anagh/weather/model/openweathermodel/Wind;

    .line 763
    .line 764
    .line 765
    move-result-object v0

    .line 766
    if-eqz v0, :cond_1a

    .line 767
    .line 768
    invoke-virtual {v0}, Lcom/anagh/weather/model/openweathermodel/Wind;->getSpeed()D

    .line 769
    .line 770
    .line 771
    move-result-wide v3

    .line 772
    add-double v35, v3, v35

    .line 773
    .line 774
    invoke-virtual {v0}, Lcom/anagh/weather/model/openweathermodel/Wind;->getDeg()I

    .line 775
    .line 776
    .line 777
    move-result v0

    .line 778
    add-int/2addr v7, v0

    .line 779
    :cond_1a
    invoke-virtual/range {v38 .. v38}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getDt()J

    .line 780
    .line 781
    .line 782
    move-result-wide v3

    .line 783
    move-object/from16 v0, v21

    .line 784
    .line 785
    invoke-virtual {v0, v3, v4}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 786
    .line 787
    .line 788
    const/16 v3, 0xb

    .line 789
    .line 790
    invoke-virtual {v0, v3}, Ljava/util/Calendar;->get(I)I

    .line 791
    .line 792
    .line 793
    move-result v3

    .line 794
    add-int/lit8 v3, v3, -0xc

    .line 795
    .line 796
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 797
    .line 798
    .line 799
    move-result v3

    .line 800
    if-ge v3, v9, :cond_1b

    .line 801
    .line 802
    invoke-virtual/range {v38 .. v38}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getWeather()Ljava/util/List;

    .line 803
    .line 804
    .line 805
    move-result-object v4

    .line 806
    if-eqz v4, :cond_1b

    .line 807
    .line 808
    invoke-virtual/range {v38 .. v38}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getWeather()Ljava/util/List;

    .line 809
    .line 810
    .line 811
    move-result-object v4

    .line 812
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    .line 813
    .line 814
    .line 815
    move-result v4

    .line 816
    if-nez v4, :cond_1b

    .line 817
    .line 818
    move v9, v3

    .line 819
    goto :goto_11

    .line 820
    :cond_1b
    move-object/from16 v38, v23

    .line 821
    .line 822
    :goto_11
    add-int/lit8 v3, v28, 0x1

    .line 823
    .line 824
    move/from16 v28, v3

    .line 825
    .line 826
    move-object/from16 v23, v38

    .line 827
    .line 828
    :goto_12
    add-int/lit8 v3, v40, 0x1

    .line 829
    .line 830
    move-object/from16 v21, v0

    .line 831
    .line 832
    move v0, v3

    .line 833
    move-object/from16 v4, v41

    .line 834
    .line 835
    move/from16 v3, v42

    .line 836
    .line 837
    goto/16 :goto_f

    .line 838
    .line 839
    :cond_1c
    move-object/from16 v41, v4

    .line 840
    .line 841
    move-object/from16 v0, v21

    .line 842
    .line 843
    if-eqz v28, :cond_1d

    .line 844
    .line 845
    invoke-static {v13, v14}, Ljava/lang/Double;->isNaN(D)Z

    .line 846
    .line 847
    .line 848
    move-result v3

    .line 849
    if-nez v3, :cond_1d

    .line 850
    .line 851
    invoke-static {v13, v14}, Ljava/lang/Double;->isInfinite(D)Z

    .line 852
    .line 853
    .line 854
    move-result v3

    .line 855
    if-nez v3, :cond_1d

    .line 856
    .line 857
    invoke-static {v5, v6}, Ljava/lang/Double;->isNaN(D)Z

    .line 858
    .line 859
    .line 860
    move-result v3

    .line 861
    if-nez v3, :cond_1d

    .line 862
    .line 863
    invoke-static {v5, v6}, Ljava/lang/Double;->isInfinite(D)Z

    .line 864
    .line 865
    .line 866
    move-result v3

    .line 867
    if-eqz v3, :cond_1e

    .line 868
    .line 869
    :cond_1d
    move-object/from16 v1, v41

    .line 870
    .line 871
    const/4 v2, 0x0

    .line 872
    goto/16 :goto_15

    .line 873
    .line 874
    :cond_1e
    new-instance v3, Lcom/anagh/weather/model/openweathermodel/Daily;

    .line 875
    .line 876
    invoke-direct {v3}, Lcom/anagh/weather/model/openweathermodel/Daily;-><init>()V

    .line 877
    .line 878
    .line 879
    invoke-virtual {v3, v11, v12}, Lcom/anagh/weather/model/openweathermodel/Daily;->setDt(J)V

    .line 880
    .line 881
    .line 882
    const-wide/32 v9, 0x15180

    .line 883
    .line 884
    .line 885
    cmp-long v4, v15, p0

    .line 886
    .line 887
    if-lez v4, :cond_1f

    .line 888
    .line 889
    int-to-long v11, v8

    .line 890
    mul-long v11, v11, v9

    .line 891
    .line 892
    add-long/2addr v11, v15

    .line 893
    invoke-virtual {v3, v11, v12}, Lcom/anagh/weather/model/openweathermodel/Daily;->setSunrise(J)V

    .line 894
    .line 895
    .line 896
    :cond_1f
    cmp-long v4, v17, p0

    .line 897
    .line 898
    if-lez v4, :cond_20

    .line 899
    .line 900
    int-to-long v11, v8

    .line 901
    mul-long v11, v11, v9

    .line 902
    .line 903
    add-long v11, v11, v17

    .line 904
    .line 905
    invoke-virtual {v3, v11, v12}, Lcom/anagh/weather/model/openweathermodel/Daily;->setSunset(J)V

    .line 906
    .line 907
    .line 908
    :cond_20
    new-instance v4, Lcom/anagh/weather/model/openweathermodel/Temp;

    .line 909
    .line 910
    invoke-direct {v4}, Lcom/anagh/weather/model/openweathermodel/Temp;-><init>()V

    .line 911
    .line 912
    .line 913
    invoke-virtual {v4, v13, v14}, Lcom/anagh/weather/model/openweathermodel/Temp;->setMin(D)V

    .line 914
    .line 915
    .line 916
    invoke-virtual {v4, v5, v6}, Lcom/anagh/weather/model/openweathermodel/Temp;->setMax(D)V

    .line 917
    .line 918
    .line 919
    move/from16 v9, v28

    .line 920
    .line 921
    int-to-double v5, v9

    .line 922
    div-double v25, v25, v5

    .line 923
    .line 924
    invoke-static/range {v25 .. v26}, Ljava/lang/Math;->round(D)J

    .line 925
    .line 926
    .line 927
    move-result-wide v10

    .line 928
    long-to-double v10, v10

    .line 929
    invoke-virtual {v4, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Temp;->setDay(D)V

    .line 930
    .line 931
    .line 932
    invoke-virtual {v4, v13, v14}, Lcom/anagh/weather/model/openweathermodel/Temp;->setMorn(D)V

    .line 933
    .line 934
    .line 935
    invoke-virtual {v4, v13, v14}, Lcom/anagh/weather/model/openweathermodel/Temp;->setNight(D)V

    .line 936
    .line 937
    .line 938
    invoke-virtual {v4}, Lcom/anagh/weather/model/openweathermodel/Temp;->getDay()D

    .line 939
    .line 940
    .line 941
    move-result-wide v10

    .line 942
    invoke-virtual {v4, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Temp;->setEve(D)V

    .line 943
    .line 944
    .line 945
    invoke-virtual {v3, v4}, Lcom/anagh/weather/model/openweathermodel/Daily;->setTemp(Lcom/anagh/weather/model/openweathermodel/Temp;)V

    .line 946
    .line 947
    .line 948
    div-double v29, v29, v5

    .line 949
    .line 950
    invoke-static/range {v29 .. v30}, Ljava/lang/Math;->round(D)J

    .line 951
    .line 952
    .line 953
    move-result-wide v10

    .line 954
    long-to-int v4, v10

    .line 955
    invoke-virtual {v3, v4}, Lcom/anagh/weather/model/openweathermodel/Daily;->setClouds(I)V

    .line 956
    .line 957
    .line 958
    const-wide/high16 v10, 0x3ff0000000000000L    # 1.0

    .line 959
    .line 960
    move-wide/from16 v13, v31

    .line 961
    .line 962
    invoke-static {v10, v11, v13, v14}, Ljava/lang/Math;->min(DD)D

    .line 963
    .line 964
    .line 965
    move-result-wide v10

    .line 966
    const-wide/16 v12, 0x0

    .line 967
    .line 968
    invoke-static {v12, v13, v10, v11}, Ljava/lang/Math;->max(DD)D

    .line 969
    .line 970
    .line 971
    move-result-wide v10

    .line 972
    invoke-virtual {v3, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Daily;->setPop(D)V

    .line 973
    .line 974
    .line 975
    move-wide/from16 v10, v33

    .line 976
    .line 977
    long-to-double v10, v10

    .line 978
    div-double/2addr v10, v5

    .line 979
    invoke-static {v10, v11}, Ljava/lang/Math;->round(D)J

    .line 980
    .line 981
    .line 982
    move-result-wide v10

    .line 983
    invoke-virtual {v3, v10, v11}, Lcom/anagh/weather/model/openweathermodel/Daily;->setHumidity(J)V

    .line 984
    .line 985
    .line 986
    long-to-double v1, v1

    .line 987
    div-double/2addr v1, v5

    .line 988
    invoke-static {v1, v2}, Ljava/lang/Math;->round(D)J

    .line 989
    .line 990
    .line 991
    move-result-wide v1

    .line 992
    invoke-virtual {v3, v1, v2}, Lcom/anagh/weather/model/openweathermodel/Daily;->setPressure(J)V

    .line 993
    .line 994
    .line 995
    div-double v1, v35, v5

    .line 996
    .line 997
    invoke-virtual {v3, v1, v2}, Lcom/anagh/weather/model/openweathermodel/Daily;->setSpeed(D)V

    .line 998
    .line 999
    .line 1000
    int-to-float v1, v7

    .line 1001
    int-to-float v2, v9

    .line 1002
    div-float/2addr v1, v2

    .line 1003
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 1004
    .line 1005
    .line 1006
    move-result v1

    .line 1007
    int-to-long v1, v1

    .line 1008
    invoke-virtual {v3, v1, v2}, Lcom/anagh/weather/model/openweathermodel/Daily;->setDeg(J)V

    .line 1009
    .line 1010
    .line 1011
    invoke-virtual/range {v23 .. v23}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getWeather()Ljava/util/List;

    .line 1012
    .line 1013
    .line 1014
    move-result-object v1

    .line 1015
    if-eqz v1, :cond_22

    .line 1016
    .line 1017
    invoke-virtual/range {v23 .. v23}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getWeather()Ljava/util/List;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v1

    .line 1021
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 1022
    .line 1023
    .line 1024
    move-result v1

    .line 1025
    if-nez v1, :cond_22

    .line 1026
    .line 1027
    invoke-virtual/range {v23 .. v23}, Lcom/anagh/weather/model/openweathermodel/Hourly;->getWeather()Ljava/util/List;

    .line 1028
    .line 1029
    .line 1030
    move-result-object v1

    .line 1031
    const/4 v2, 0x0

    .line 1032
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v1

    .line 1036
    check-cast v1, Lcom/anagh/weather/model/openweathermodel/Weather;

    .line 1037
    .line 1038
    if-eqz v1, :cond_21

    .line 1039
    .line 1040
    new-instance v4, Lcom/anagh/weather/model/openweathermodel/Weather;

    .line 1041
    .line 1042
    invoke-direct {v4}, Lcom/anagh/weather/model/openweathermodel/Weather;-><init>()V

    .line 1043
    .line 1044
    .line 1045
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/Weather;->getId()I

    .line 1046
    .line 1047
    .line 1048
    move-result v5

    .line 1049
    invoke-virtual {v4, v5}, Lcom/anagh/weather/model/openweathermodel/Weather;->setId(I)V

    .line 1050
    .line 1051
    .line 1052
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/Weather;->getMain()Ljava/lang/String;

    .line 1053
    .line 1054
    .line 1055
    move-result-object v5

    .line 1056
    invoke-virtual {v4, v5}, Lcom/anagh/weather/model/openweathermodel/Weather;->setMain(Ljava/lang/String;)V

    .line 1057
    .line 1058
    .line 1059
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/Weather;->getDescription()Ljava/lang/String;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v5

    .line 1063
    invoke-virtual {v4, v5}, Lcom/anagh/weather/model/openweathermodel/Weather;->setDescription(Ljava/lang/String;)V

    .line 1064
    .line 1065
    .line 1066
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/Weather;->getIcon()Ljava/lang/String;

    .line 1067
    .line 1068
    .line 1069
    move-result-object v1

    .line 1070
    invoke-virtual {v4, v1}, Lcom/anagh/weather/model/openweathermodel/Weather;->setIcon(Ljava/lang/String;)V

    .line 1071
    .line 1072
    .line 1073
    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v1

    .line 1077
    invoke-virtual {v3, v1}, Lcom/anagh/weather/model/openweathermodel/Daily;->setWeather(Ljava/util/List;)V

    .line 1078
    .line 1079
    .line 1080
    :cond_21
    :goto_13
    move-object/from16 v1, v41

    .line 1081
    .line 1082
    goto :goto_14

    .line 1083
    :cond_22
    const/4 v2, 0x0

    .line 1084
    goto :goto_13

    .line 1085
    :goto_14
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1086
    .line 1087
    .line 1088
    add-int/lit8 v8, v8, 0x1

    .line 1089
    .line 1090
    :goto_15
    move-wide/from16 v11, p0

    .line 1091
    .line 1092
    move-object v6, v0

    .line 1093
    move-object v4, v1

    .line 1094
    move-object/from16 v1, v24

    .line 1095
    .line 1096
    move-object/from16 v2, v27

    .line 1097
    .line 1098
    move-object/from16 v7, v37

    .line 1099
    .line 1100
    const/4 v0, 0x1

    .line 1101
    const/4 v5, 0x2

    .line 1102
    const/4 v9, 0x0

    .line 1103
    const-wide/16 v13, 0x3e8

    .line 1104
    .line 1105
    goto/16 :goto_e

    .line 1106
    .line 1107
    :cond_23
    move-object/from16 v24, v1

    .line 1108
    .line 1109
    move-object/from16 v27, v2

    .line 1110
    .line 1111
    move-object v1, v4

    .line 1112
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1113
    .line 1114
    .line 1115
    move-result v0

    .line 1116
    if-eqz v0, :cond_24

    .line 1117
    .line 1118
    goto/16 :goto_b

    .line 1119
    .line 1120
    :cond_24
    new-instance v3, Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 1121
    .line 1122
    invoke-direct {v3}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;-><init>()V

    .line 1123
    .line 1124
    .line 1125
    const-string v0, "200"

    .line 1126
    .line 1127
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->setCod(Ljava/lang/String;)V

    .line 1128
    .line 1129
    .line 1130
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 1131
    .line 1132
    .line 1133
    move-result v0

    .line 1134
    int-to-long v4, v0

    .line 1135
    invoke-virtual {v3, v4, v5}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->setCnt(J)V

    .line 1136
    .line 1137
    .line 1138
    invoke-virtual {v3, v1}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->setList(Ljava/util/List;)V

    .line 1139
    .line 1140
    .line 1141
    new-instance v0, Lcom/anagh/weather/model/openweathermodel/DailyCity;

    .line 1142
    .line 1143
    invoke-direct {v0}, Lcom/anagh/weather/model/openweathermodel/DailyCity;-><init>()V

    .line 1144
    .line 1145
    .line 1146
    invoke-virtual/range {v24 .. v24}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getName()Ljava/lang/String;

    .line 1147
    .line 1148
    .line 1149
    move-result-object v1

    .line 1150
    invoke-virtual {v0, v1}, Lcom/anagh/weather/model/openweathermodel/DailyCity;->setName(Ljava/lang/String;)V

    .line 1151
    .line 1152
    .line 1153
    invoke-virtual/range {v24 .. v24}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getCoord()Lcom/anagh/weather/model/openweathermodel/Coord;

    .line 1154
    .line 1155
    .line 1156
    move-result-object v1

    .line 1157
    invoke-virtual {v0, v1}, Lcom/anagh/weather/model/openweathermodel/DailyCity;->setCoord(Lcom/anagh/weather/model/openweathermodel/Coord;)V

    .line 1158
    .line 1159
    .line 1160
    invoke-virtual/range {v24 .. v24}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getTimezone()J

    .line 1161
    .line 1162
    .line 1163
    move-result-wide v1

    .line 1164
    invoke-virtual {v0, v1, v2}, Lcom/anagh/weather/model/openweathermodel/DailyCity;->setTimezone(J)V

    .line 1165
    .line 1166
    .line 1167
    invoke-virtual {v3, v0}, Lcom/anagh/weather/model/openweathermodel/DailyResponse;->setCity(Lcom/anagh/weather/model/openweathermodel/DailyCity;)V

    .line 1168
    .line 1169
    .line 1170
    :goto_16
    move-object/from16 v19, v3

    .line 1171
    .line 1172
    move-object/from16 v3, v27

    .line 1173
    .line 1174
    goto :goto_18

    .line 1175
    :cond_25
    move-object/from16 v24, v1

    .line 1176
    .line 1177
    goto :goto_17

    .line 1178
    :cond_26
    move-object/from16 v24, v1

    .line 1179
    .line 1180
    iget-object v0, v2, Lh5/M;->a:LT4/G;

    .line 1181
    .line 1182
    iget v0, v0, LT4/G;->m:I

    .line 1183
    .line 1184
    const/16 v1, 0x1ad

    .line 1185
    .line 1186
    if-ne v0, v1, :cond_27

    .line 1187
    .line 1188
    invoke-static/range {p0 .. p0}, Ld4/a;->f(Landroid/content/Context;)V

    .line 1189
    .line 1190
    .line 1191
    goto :goto_17

    .line 1192
    :cond_27
    const/16 v1, 0x1f4

    .line 1193
    .line 1194
    if-ge v0, v1, :cond_28

    .line 1195
    .line 1196
    const/16 v1, 0x191

    .line 1197
    .line 1198
    if-ne v0, v1, :cond_2a

    .line 1199
    .line 1200
    :cond_28
    invoke-static/range {p0 .. p0}, Ld4/a;->g(Landroid/content/Context;)V

    .line 1201
    .line 1202
    .line 1203
    goto :goto_17

    .line 1204
    :cond_29
    move-object/from16 v24, v1

    .line 1205
    .line 1206
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 1207
    .line 1208
    .line 1209
    move-result-object v0

    .line 1210
    if-eqz v0, :cond_2a

    .line 1211
    .line 1212
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v0

    .line 1216
    check-cast v0, Ljava/lang/Throwable;

    .line 1217
    .line 1218
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1219
    .line 1220
    .line 1221
    :cond_2a
    :goto_17
    const/4 v3, 0x0

    .line 1222
    const/16 v19, 0x0

    .line 1223
    .line 1224
    :goto_18
    new-instance v0, Lm3/d;

    .line 1225
    .line 1226
    const-string v1, "open_weather"

    .line 1227
    .line 1228
    const/16 v2, 0xb

    .line 1229
    .line 1230
    const/4 v4, 0x0

    .line 1231
    move-object/from16 p0, v0

    .line 1232
    .line 1233
    move-object/from16 p4, v1

    .line 1234
    .line 1235
    move-object/from16 p2, v3

    .line 1236
    .line 1237
    move-object/from16 p3, v19

    .line 1238
    .line 1239
    move-object/from16 p1, v24

    .line 1240
    .line 1241
    const/16 p5, 0xb

    .line 1242
    .line 1243
    const/16 p6, 0x0

    .line 1244
    .line 1245
    invoke-direct/range {p0 .. p6}, Lm3/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 1246
    .line 1247
    .line 1248
    return-object v0

    .line 1249
    :cond_2b
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1250
    .line 1251
    const-string v1, "Invalid OpenWeather current payload"

    .line 1252
    .line 1253
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1254
    .line 1255
    .line 1256
    throw v0

    .line 1257
    :cond_2c
    new-instance v0, Ld4/b;

    .line 1258
    .line 1259
    iget-object v1, v2, Lh5/M;->a:LT4/G;

    .line 1260
    .line 1261
    iget v2, v1, LT4/G;->m:I

    .line 1262
    .line 1263
    iget-object v1, v1, LT4/G;->n:Ljava/lang/String;

    .line 1264
    .line 1265
    const-string v3, "open_weather"

    .line 1266
    .line 1267
    invoke-direct {v0, v2, v1, v3}, Ld4/b;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    .line 1268
    .line 1269
    .line 1270
    throw v0

    .line 1271
    :cond_2d
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 1272
    .line 1273
    const-string v1, "Missing OpenWeather API key"

    .line 1274
    .line 1275
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 1276
    .line 1277
    .line 1278
    throw v0
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
.end method
