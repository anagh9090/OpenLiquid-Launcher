.class public final synthetic Lcom/anagh/weather/network/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic k:Landroid/content/Context;

.field public final synthetic l:J

.field public final synthetic m:J

.field public final synthetic n:J

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:D

.field public final synthetic q:D

.field public final synthetic r:J

.field public final synthetic s:Ljava/lang/String;

.field public final synthetic t:Ljava/lang/String;

.field public final synthetic u:Ljava/lang/String;

.field public final synthetic v:Z

.field public final synthetic w:Z

.field public final synthetic x:J

.field public final synthetic y:J

.field public final synthetic z:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;JJJLjava/lang/String;DDJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZJJLjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anagh/weather/network/l;->k:Landroid/content/Context;

    iput-wide p2, p0, Lcom/anagh/weather/network/l;->l:J

    iput-wide p4, p0, Lcom/anagh/weather/network/l;->m:J

    iput-wide p6, p0, Lcom/anagh/weather/network/l;->n:J

    iput-object p8, p0, Lcom/anagh/weather/network/l;->o:Ljava/lang/String;

    iput-wide p9, p0, Lcom/anagh/weather/network/l;->p:D

    iput-wide p11, p0, Lcom/anagh/weather/network/l;->q:D

    iput-wide p13, p0, Lcom/anagh/weather/network/l;->r:J

    iput-object p15, p0, Lcom/anagh/weather/network/l;->s:Ljava/lang/String;

    move-object/from16 p1, p16

    iput-object p1, p0, Lcom/anagh/weather/network/l;->t:Ljava/lang/String;

    move-object/from16 p1, p17

    iput-object p1, p0, Lcom/anagh/weather/network/l;->u:Ljava/lang/String;

    move/from16 p1, p18

    iput-boolean p1, p0, Lcom/anagh/weather/network/l;->v:Z

    move/from16 p1, p19

    iput-boolean p1, p0, Lcom/anagh/weather/network/l;->w:Z

    move-wide/from16 p1, p20

    iput-wide p1, p0, Lcom/anagh/weather/network/l;->x:J

    move-wide/from16 p1, p22

    iput-wide p1, p0, Lcom/anagh/weather/network/l;->y:J

    move-object/from16 p1, p24

    iput-object p1, p0, Lcom/anagh/weather/network/l;->z:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 47

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-object v2, v1, Lcom/anagh/weather/network/l;->k:Landroid/content/Context;

    .line 4
    .line 5
    iget-wide v3, v1, Lcom/anagh/weather/network/l;->l:J

    .line 6
    .line 7
    iget-wide v5, v1, Lcom/anagh/weather/network/l;->m:J

    .line 8
    .line 9
    iget-wide v7, v1, Lcom/anagh/weather/network/l;->n:J

    .line 10
    .line 11
    iget-object v0, v1, Lcom/anagh/weather/network/l;->o:Ljava/lang/String;

    .line 12
    .line 13
    iget-object v9, v1, Lcom/anagh/weather/network/l;->s:Ljava/lang/String;

    .line 14
    .line 15
    const-string v10, "BUNDLE"

    .line 16
    .line 17
    const-string v11, "cache_version"

    .line 18
    .line 19
    :try_start_0
    invoke-static/range {v2 .. v8}, Ld4/a;->a(Landroid/content/Context;JJJ)V

    .line 20
    .line 21
    .line 22
    invoke-static {v2}, Lcom/anagh/weather/network/n;->o(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 23
    .line 24
    .line 25
    move-result-object v3

    .line 26
    const-wide/16 v4, 0x0

    .line 27
    .line 28
    invoke-interface {v3, v11, v4, v5}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 29
    .line 30
    .line 31
    move-result-wide v6

    .line 32
    const-wide/16 v12, 0x1

    .line 33
    .line 34
    add-long/2addr v6, v12

    .line 35
    invoke-interface {v3}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    invoke-interface {v3, v11, v6, v7}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v6

    .line 47
    if-nez v6, :cond_0

    .line 48
    .line 49
    const-string v6, "cached_provider"

    .line 50
    .line 51
    invoke-interface {v3, v6, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v0

    .line 56
    goto/16 :goto_d

    .line 57
    .line 58
    :cond_0
    :goto_0
    iget-wide v6, v1, Lcom/anagh/weather/network/l;->p:D

    .line 59
    .line 60
    iget-wide v11, v1, Lcom/anagh/weather/network/l;->q:D

    .line 61
    .line 62
    iget-wide v13, v1, Lcom/anagh/weather/network/l;->r:J

    .line 63
    .line 64
    const-wide/16 v15, 0x0

    .line 65
    .line 66
    cmpl-double v0, v6, v15

    .line 67
    .line 68
    if-nez v0, :cond_2

    .line 69
    .line 70
    cmpl-double v8, v11, v15

    .line 71
    .line 72
    if-eqz v8, :cond_1

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_1
    move-object/from16 v21, v2

    .line 76
    .line 77
    move-wide/from16 v19, v15

    .line 78
    .line 79
    move/from16 v16, v0

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    :goto_1
    :try_start_1
    invoke-static {v6, v7}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 83
    .line 84
    .line 85
    move-result-wide v4

    .line 86
    move v8, v0

    .line 87
    invoke-static {v11, v12}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 88
    .line 89
    .line 90
    move-result-wide v0

    .line 91
    move-wide/from16 v19, v15

    .line 92
    .line 93
    const-string v15, "cached_weather_lat"

    .line 94
    .line 95
    invoke-interface {v3, v15, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 96
    .line 97
    .line 98
    move-result-object v15

    .line 99
    move/from16 v16, v8

    .line 100
    .line 101
    const-string v8, "cached_weather_lon"

    .line 102
    .line 103
    invoke-interface {v15, v8, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 104
    .line 105
    .line 106
    move-result-object v8

    .line 107
    const-string v15, "cached_coord_key"

    .line 108
    .line 109
    move-object/from16 v21, v2

    .line 110
    .line 111
    invoke-static {v6, v7, v11, v12}, Lcom/anagh/weather/network/n;->b(DD)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v2

    .line 115
    invoke-interface {v8, v15, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    const-string v8, "cached_lat"

    .line 120
    .line 121
    invoke-interface {v2, v8, v4, v5}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 122
    .line 123
    .line 124
    move-result-object v2

    .line 125
    const-string v4, "cached_lon"

    .line 126
    .line 127
    invoke-interface {v2, v4, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    const-string v1, "cached_loc_ts"

    .line 132
    .line 133
    invoke-interface {v0, v1, v13, v14}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 134
    .line 135
    .line 136
    :goto_2
    invoke-virtual {v10, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 140
    move-object/from16 v1, p0

    .line 141
    .line 142
    iget-object v2, v1, Lcom/anagh/weather/network/l;->t:Ljava/lang/String;

    .line 143
    .line 144
    iget-object v4, v1, Lcom/anagh/weather/network/l;->u:Ljava/lang/String;

    .line 145
    .line 146
    iget-boolean v5, v1, Lcom/anagh/weather/network/l;->v:Z

    .line 147
    .line 148
    iget-boolean v8, v1, Lcom/anagh/weather/network/l;->w:Z

    .line 149
    .line 150
    move-wide/from16 v22, v6

    .line 151
    .line 152
    move v7, v5

    .line 153
    iget-wide v5, v1, Lcom/anagh/weather/network/l;->x:J

    .line 154
    .line 155
    move/from16 v24, v7

    .line 156
    .line 157
    move v15, v8

    .line 158
    iget-wide v7, v1, Lcom/anagh/weather/network/l;->y:J

    .line 159
    .line 160
    move/from16 v25, v0

    .line 161
    .line 162
    iget-object v0, v1, Lcom/anagh/weather/network/l;->z:Ljava/lang/String;

    .line 163
    .line 164
    const-string v1, "DAILY"

    .line 165
    .line 166
    move-wide/from16 v26, v11

    .line 167
    .line 168
    const-string v11, "HOURLY"

    .line 169
    .line 170
    const-string v12, "CURRENT"

    .line 171
    .line 172
    move/from16 v28, v15

    .line 173
    .line 174
    const-string v15, "cached_city_schema"

    .line 175
    .line 176
    move-object/from16 v29, v10

    .line 177
    .line 178
    const-string v10, "cached_city_lon"

    .line 179
    .line 180
    move-object/from16 v30, v1

    .line 181
    .line 182
    const-string v1, "cached_city_lat"

    .line 183
    .line 184
    move-object/from16 v31, v11

    .line 185
    .line 186
    const-string v11, "cached_city_lang"

    .line 187
    .line 188
    move-object/from16 v32, v9

    .line 189
    .line 190
    const-string v9, "cached_city"

    .line 191
    .line 192
    move-object/from16 v33, v12

    .line 193
    .line 194
    const-string v12, "cached_sunset_ms"

    .line 195
    .line 196
    move-object/from16 v34, v15

    .line 197
    .line 198
    const-string v15, "cached_sunrise_ms"

    .line 199
    .line 200
    move-object/from16 v35, v10

    .line 201
    .line 202
    const-string v10, "lang_daily"

    .line 203
    .line 204
    move-object/from16 v36, v1

    .line 205
    .line 206
    const-string v1, "unit_daily"

    .line 207
    .line 208
    move-object/from16 v37, v11

    .line 209
    .line 210
    const-string v11, "ts_daily"

    .line 211
    .line 212
    move-object/from16 v38, v0

    .line 213
    .line 214
    const-string v0, "lang_hourly"

    .line 215
    .line 216
    move-object/from16 v39, v9

    .line 217
    .line 218
    const-string v9, "unit_hourly"

    .line 219
    .line 220
    move-wide/from16 v40, v7

    .line 221
    .line 222
    const-string v7, "ts_hourly"

    .line 223
    .line 224
    const-string v8, "lang_current"

    .line 225
    .line 226
    move-object/from16 v42, v12

    .line 227
    .line 228
    const-string v12, "unit_current"

    .line 229
    .line 230
    move-wide/from16 v43, v5

    .line 231
    .line 232
    const-string v5, "ts_current"

    .line 233
    .line 234
    if-eqz v25, :cond_e

    .line 235
    .line 236
    :try_start_2
    invoke-interface {v3, v5, v13, v14}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 237
    .line 238
    .line 239
    move-result-object v5

    .line 240
    const-string v6, "cache_schema_version"

    .line 241
    .line 242
    move-object/from16 v25, v15

    .line 243
    .line 244
    const/4 v15, 0x3

    .line 245
    invoke-interface {v5, v6, v15}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 246
    .line 247
    .line 248
    move-result-object v5

    .line 249
    const-string v6, "last_fetch_start_ms"

    .line 250
    .line 251
    move-object v15, v10

    .line 252
    move-object/from16 v45, v11

    .line 253
    .line 254
    const-wide/16 v10, 0x0

    .line 255
    .line 256
    invoke-interface {v5, v6, v10, v11}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 257
    .line 258
    .line 259
    move-result-object v5

    .line 260
    const-string v6, "last_fetch_key"

    .line 261
    .line 262
    invoke-interface {v5, v6}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 263
    .line 264
    .line 265
    if-eqz v2, :cond_3

    .line 266
    .line 267
    invoke-interface {v3, v12, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 268
    .line 269
    .line 270
    :cond_3
    if-eqz v4, :cond_4

    .line 271
    .line 272
    invoke-interface {v3, v8, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 273
    .line 274
    .line 275
    :cond_4
    if-eqz v24, :cond_6

    .line 276
    .line 277
    invoke-interface {v3, v7, v13, v14}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 278
    .line 279
    .line 280
    if-eqz v2, :cond_5

    .line 281
    .line 282
    invoke-interface {v3, v9, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 283
    .line 284
    .line 285
    :cond_5
    if-eqz v4, :cond_6

    .line 286
    .line 287
    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 288
    .line 289
    .line 290
    :cond_6
    if-eqz v28, :cond_8

    .line 291
    .line 292
    move-object/from16 v6, v45

    .line 293
    .line 294
    invoke-interface {v3, v6, v13, v14}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 295
    .line 296
    .line 297
    if-eqz v2, :cond_7

    .line 298
    .line 299
    invoke-interface {v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 300
    .line 301
    .line 302
    :cond_7
    if-eqz v4, :cond_8

    .line 303
    .line 304
    invoke-interface {v3, v15, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 305
    .line 306
    .line 307
    :cond_8
    const-wide/16 v17, 0x0

    .line 308
    .line 309
    cmp-long v0, v43, v17

    .line 310
    .line 311
    if-lez v0, :cond_9

    .line 312
    .line 313
    cmp-long v0, v40, v17

    .line 314
    .line 315
    if-lez v0, :cond_9

    .line 316
    .line 317
    move-object/from16 v0, v25

    .line 318
    .line 319
    move-wide/from16 v10, v43

    .line 320
    .line 321
    invoke-interface {v3, v0, v10, v11}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    move-wide/from16 v5, v40

    .line 326
    .line 327
    move-object/from16 v1, v42

    .line 328
    .line 329
    invoke-interface {v0, v1, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 330
    .line 331
    .line 332
    :cond_9
    invoke-static/range {v38 .. v38}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 333
    .line 334
    .line 335
    move-result v0

    .line 336
    if-nez v0, :cond_d

    .line 337
    .line 338
    move-object/from16 v0, v38

    .line 339
    .line 340
    move-object/from16 v1, v39

    .line 341
    .line 342
    invoke-interface {v3, v1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 343
    .line 344
    .line 345
    if-eqz v4, :cond_a

    .line 346
    .line 347
    move-object/from16 v1, v37

    .line 348
    .line 349
    invoke-interface {v3, v1, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 350
    .line 351
    .line 352
    :cond_a
    if-nez v16, :cond_c

    .line 353
    .line 354
    cmpl-double v1, v26, v19

    .line 355
    .line 356
    if-eqz v1, :cond_b

    .line 357
    .line 358
    goto :goto_4

    .line 359
    :cond_b
    :goto_3
    move-object/from16 v5, v30

    .line 360
    .line 361
    move-object/from16 v1, v31

    .line 362
    .line 363
    move-object/from16 v15, v32

    .line 364
    .line 365
    move-object/from16 v6, v33

    .line 366
    .line 367
    goto/16 :goto_7

    .line 368
    .line 369
    :cond_c
    :goto_4
    invoke-static/range {v22 .. v23}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 370
    .line 371
    .line 372
    move-result-wide v5

    .line 373
    move-object/from16 v1, v36

    .line 374
    .line 375
    invoke-interface {v3, v1, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 376
    .line 377
    .line 378
    move-result-object v1

    .line 379
    invoke-static/range {v26 .. v27}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 380
    .line 381
    .line 382
    move-result-wide v5

    .line 383
    move-object/from16 v7, v35

    .line 384
    .line 385
    invoke-interface {v1, v7, v5, v6}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 386
    .line 387
    .line 388
    move-result-object v1

    .line 389
    move-object/from16 v6, v34

    .line 390
    .line 391
    const/4 v5, 0x2

    .line 392
    invoke-interface {v1, v6, v5}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 393
    .line 394
    .line 395
    goto :goto_3

    .line 396
    :cond_d
    move-object/from16 v5, v30

    .line 397
    .line 398
    move-object/from16 v1, v31

    .line 399
    .line 400
    move-object/from16 v15, v32

    .line 401
    .line 402
    move-object/from16 v6, v33

    .line 403
    .line 404
    move-object/from16 v0, v38

    .line 405
    .line 406
    goto/16 :goto_7

    .line 407
    .line 408
    :cond_e
    move-object/from16 v25, v10

    .line 409
    .line 410
    move-object/from16 v45, v11

    .line 411
    .line 412
    move-object/from16 v6, v33

    .line 413
    .line 414
    move-wide/from16 v10, v43

    .line 415
    .line 416
    move-object/from16 v33, v1

    .line 417
    .line 418
    move-object/from16 v46, v32

    .line 419
    .line 420
    move-object/from16 v32, v0

    .line 421
    .line 422
    move-wide/from16 v0, v40

    .line 423
    .line 424
    move-object/from16 v40, v37

    .line 425
    .line 426
    move-object/from16 v41, v39

    .line 427
    .line 428
    move-object/from16 v37, v35

    .line 429
    .line 430
    move-object/from16 v39, v36

    .line 431
    .line 432
    move-object/from16 v35, v7

    .line 433
    .line 434
    move-object/from16 v36, v34

    .line 435
    .line 436
    move-object/from16 v7, v42

    .line 437
    .line 438
    move-object/from16 v34, v9

    .line 439
    .line 440
    move-object v9, v15

    .line 441
    move-object/from16 v15, v46

    .line 442
    .line 443
    invoke-virtual {v6, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 444
    .line 445
    .line 446
    move-result v42

    .line 447
    if-eqz v42, :cond_16

    .line 448
    .line 449
    invoke-interface {v3, v5, v13, v14}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 450
    .line 451
    .line 452
    const-wide/16 v17, 0x0

    .line 453
    .line 454
    cmp-long v5, v10, v17

    .line 455
    .line 456
    if-lez v5, :cond_f

    .line 457
    .line 458
    cmp-long v5, v0, v17

    .line 459
    .line 460
    if-lez v5, :cond_f

    .line 461
    .line 462
    invoke-interface {v3, v9, v10, v11}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 463
    .line 464
    .line 465
    move-result-object v5

    .line 466
    invoke-interface {v5, v7, v0, v1}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 467
    .line 468
    .line 469
    :cond_f
    if-eqz v2, :cond_10

    .line 470
    .line 471
    invoke-interface {v3, v12, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 472
    .line 473
    .line 474
    :cond_10
    if-eqz v4, :cond_11

    .line 475
    .line 476
    invoke-interface {v3, v8, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 477
    .line 478
    .line 479
    :cond_11
    invoke-static/range {v38 .. v38}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 480
    .line 481
    .line 482
    move-result v0

    .line 483
    if-nez v0, :cond_15

    .line 484
    .line 485
    move-object/from16 v0, v38

    .line 486
    .line 487
    move-object/from16 v1, v41

    .line 488
    .line 489
    invoke-interface {v3, v1, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 490
    .line 491
    .line 492
    if-eqz v4, :cond_12

    .line 493
    .line 494
    move-object/from16 v1, v40

    .line 495
    .line 496
    invoke-interface {v3, v1, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 497
    .line 498
    .line 499
    :cond_12
    if-nez v16, :cond_14

    .line 500
    .line 501
    cmpl-double v1, v26, v19

    .line 502
    .line 503
    if-eqz v1, :cond_13

    .line 504
    .line 505
    goto :goto_6

    .line 506
    :cond_13
    :goto_5
    move-object/from16 v5, v30

    .line 507
    .line 508
    move-object/from16 v1, v31

    .line 509
    .line 510
    goto :goto_7

    .line 511
    :cond_14
    :goto_6
    invoke-static/range {v22 .. v23}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 512
    .line 513
    .line 514
    move-result-wide v7

    .line 515
    move-object/from16 v1, v39

    .line 516
    .line 517
    invoke-interface {v3, v1, v7, v8}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    invoke-static/range {v26 .. v27}, Ljava/lang/Double;->doubleToRawLongBits(D)J

    .line 522
    .line 523
    .line 524
    move-result-wide v7

    .line 525
    move-object/from16 v5, v37

    .line 526
    .line 527
    invoke-interface {v1, v5, v7, v8}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 528
    .line 529
    .line 530
    move-result-object v1

    .line 531
    move-object/from16 v7, v36

    .line 532
    .line 533
    const/4 v5, 0x2

    .line 534
    invoke-interface {v1, v7, v5}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 535
    .line 536
    .line 537
    goto :goto_5

    .line 538
    :cond_15
    move-object/from16 v0, v38

    .line 539
    .line 540
    goto :goto_5

    .line 541
    :cond_16
    move-object/from16 v1, v31

    .line 542
    .line 543
    move-object/from16 v0, v38

    .line 544
    .line 545
    invoke-virtual {v1, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 546
    .line 547
    .line 548
    move-result v5

    .line 549
    if-eqz v5, :cond_19

    .line 550
    .line 551
    move-object/from16 v5, v35

    .line 552
    .line 553
    invoke-interface {v3, v5, v13, v14}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 554
    .line 555
    .line 556
    if-eqz v2, :cond_17

    .line 557
    .line 558
    move-object/from16 v5, v34

    .line 559
    .line 560
    invoke-interface {v3, v5, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 561
    .line 562
    .line 563
    :cond_17
    if-eqz v4, :cond_18

    .line 564
    .line 565
    move-object/from16 v5, v32

    .line 566
    .line 567
    invoke-interface {v3, v5, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 568
    .line 569
    .line 570
    :cond_18
    move-object/from16 v5, v30

    .line 571
    .line 572
    goto :goto_7

    .line 573
    :cond_19
    move-object/from16 v5, v30

    .line 574
    .line 575
    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 576
    .line 577
    .line 578
    move-result v7

    .line 579
    if-eqz v7, :cond_1b

    .line 580
    .line 581
    move-object/from16 v7, v45

    .line 582
    .line 583
    invoke-interface {v3, v7, v13, v14}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 584
    .line 585
    .line 586
    if-eqz v2, :cond_1a

    .line 587
    .line 588
    move-object/from16 v7, v33

    .line 589
    .line 590
    invoke-interface {v3, v7, v2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 591
    .line 592
    .line 593
    :cond_1a
    if-eqz v4, :cond_1b

    .line 594
    .line 595
    move-object/from16 v7, v25

    .line 596
    .line 597
    invoke-interface {v3, v7, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 598
    .line 599
    .line 600
    :cond_1b
    :goto_7
    invoke-interface {v3}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 601
    .line 602
    .line 603
    invoke-static/range {v21 .. v21}, Lcom/anagh/openliquid/LauncherIOSApplication;->b(Landroid/content/Context;)Z

    .line 604
    .line 605
    .line 606
    move-result v3

    .line 607
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 608
    .line 609
    .line 610
    move-result-object v7

    .line 611
    invoke-virtual {v7}, Lcom/anagh/weather/network/OpenWeather;->hasListeners()Z

    .line 612
    .line 613
    .line 614
    move-result v7

    .line 615
    if-nez v3, :cond_1c

    .line 616
    .line 617
    if-nez v7, :cond_1c

    .line 618
    .line 619
    goto/16 :goto_e

    .line 620
    .line 621
    :cond_1c
    if-eqz v3, :cond_1e

    .line 622
    .line 623
    if-nez v16, :cond_1d

    .line 624
    .line 625
    cmpl-double v7, v26, v19

    .line 626
    .line 627
    if-eqz v7, :cond_1e

    .line 628
    .line 629
    :cond_1d
    invoke-static/range {v21 .. v21}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 630
    .line 631
    .line 632
    move-result-object v7

    .line 633
    const-string v8, "current_lat_location"

    .line 634
    .line 635
    invoke-static/range {v22 .. v23}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v9

    .line 639
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 640
    .line 641
    .line 642
    invoke-interface {v7}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 643
    .line 644
    .line 645
    move-result-object v10

    .line 646
    invoke-interface {v10, v8, v9}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 647
    .line 648
    .line 649
    move-result-object v8

    .line 650
    invoke-interface {v8}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 651
    .line 652
    .line 653
    const-string v8, "current_lon_location"

    .line 654
    .line 655
    invoke-static/range {v26 .. v27}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    .line 656
    .line 657
    .line 658
    move-result-object v9

    .line 659
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 660
    .line 661
    .line 662
    invoke-interface {v7}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 663
    .line 664
    .line 665
    move-result-object v7

    .line 666
    invoke-interface {v7, v8, v9}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 667
    .line 668
    .line 669
    move-result-object v7

    .line 670
    invoke-interface {v7}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 671
    .line 672
    .line 673
    :cond_1e
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 674
    .line 675
    .line 676
    move-result v7

    .line 677
    if-nez v7, :cond_1f

    .line 678
    .line 679
    goto :goto_8

    .line 680
    :cond_1f
    invoke-static/range {v21 .. v21}, Lcom/anagh/weather/network/n;->k(Landroid/content/Context;)Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v2

    .line 684
    :goto_8
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 685
    .line 686
    .line 687
    move-result v7

    .line 688
    if-nez v7, :cond_20

    .line 689
    .line 690
    :goto_9
    move-object/from16 v7, v29

    .line 691
    .line 692
    goto :goto_a

    .line 693
    :cond_20
    invoke-static {}, Lcom/anagh/weather/network/n;->e()Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    move-result-object v4

    .line 697
    goto :goto_9

    .line 698
    :goto_a
    invoke-virtual {v7, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 699
    .line 700
    .line 701
    move-result v7

    .line 702
    if-eqz v7, :cond_28

    .line 703
    .line 704
    move-object/from16 v7, v21

    .line 705
    .line 706
    invoke-static {v7, v2, v4}, Lcom/anagh/weather/network/n;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 707
    .line 708
    .line 709
    move-result-object v1

    .line 710
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 711
    .line 712
    .line 713
    move-result v5

    .line 714
    if-nez v5, :cond_21

    .line 715
    .line 716
    goto :goto_b

    .line 717
    :cond_21
    if-eqz v1, :cond_22

    .line 718
    .line 719
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getName()Ljava/lang/String;

    .line 720
    .line 721
    .line 722
    move-result-object v0

    .line 723
    goto :goto_b

    .line 724
    :cond_22
    invoke-static {v7}, Lcom/anagh/weather/network/n;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 725
    .line 726
    .line 727
    move-result-object v0

    .line 728
    :goto_b
    if-eqz v1, :cond_24

    .line 729
    .line 730
    if-eqz v3, :cond_23

    .line 731
    .line 732
    invoke-static {v7, v0, v1, v2}, Lcom/anagh/weather/network/n;->I(Landroid/content/Context;Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Ljava/lang/String;)V

    .line 733
    .line 734
    .line 735
    :cond_23
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 736
    .line 737
    .line 738
    move-result-object v5

    .line 739
    invoke-virtual {v5}, Lcom/anagh/weather/network/OpenWeather;->hasListeners()Z

    .line 740
    .line 741
    .line 742
    move-result v5

    .line 743
    if-eqz v5, :cond_24

    .line 744
    .line 745
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 746
    .line 747
    .line 748
    move-result-object v5

    .line 749
    invoke-virtual {v5, v0, v1}, Lcom/anagh/weather/network/OpenWeather;->notifyCrossProcessCurrent(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;)V

    .line 750
    .line 751
    .line 752
    :cond_24
    if-eqz v24, :cond_26

    .line 753
    .line 754
    invoke-static {v7, v2, v4}, Lcom/anagh/weather/network/n;->j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 755
    .line 756
    .line 757
    move-result-object v1

    .line 758
    if-eqz v1, :cond_26

    .line 759
    .line 760
    if-eqz v3, :cond_25

    .line 761
    .line 762
    invoke-static {v7, v1}, Lcom/anagh/weather/network/n;->K(Landroid/content/Context;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;)V

    .line 763
    .line 764
    .line 765
    :cond_25
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 766
    .line 767
    .line 768
    move-result-object v5

    .line 769
    invoke-virtual {v5}, Lcom/anagh/weather/network/OpenWeather;->hasListeners()Z

    .line 770
    .line 771
    .line 772
    move-result v5

    .line 773
    if-eqz v5, :cond_26

    .line 774
    .line 775
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 776
    .line 777
    .line 778
    move-result-object v5

    .line 779
    invoke-virtual {v5, v0, v1}, Lcom/anagh/weather/network/OpenWeather;->notifyCrossProcessHourly(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;)V

    .line 780
    .line 781
    .line 782
    :cond_26
    if-eqz v28, :cond_2f

    .line 783
    .line 784
    invoke-static {v7, v2, v4}, Lcom/anagh/weather/network/n;->i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 785
    .line 786
    .line 787
    move-result-object v1

    .line 788
    if-eqz v1, :cond_2f

    .line 789
    .line 790
    if-eqz v3, :cond_27

    .line 791
    .line 792
    invoke-static {v7, v1}, Lcom/anagh/weather/network/n;->J(Landroid/content/Context;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V

    .line 793
    .line 794
    .line 795
    :cond_27
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 796
    .line 797
    .line 798
    move-result-object v2

    .line 799
    invoke-virtual {v2}, Lcom/anagh/weather/network/OpenWeather;->hasListeners()Z

    .line 800
    .line 801
    .line 802
    move-result v2

    .line 803
    if-eqz v2, :cond_2f

    .line 804
    .line 805
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 806
    .line 807
    .line 808
    move-result-object v2

    .line 809
    invoke-virtual {v2, v0, v1}, Lcom/anagh/weather/network/OpenWeather;->notifyCrossProcessDaily(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V

    .line 810
    .line 811
    .line 812
    return-void

    .line 813
    :cond_28
    move-object/from16 v7, v21

    .line 814
    .line 815
    invoke-virtual {v6, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 816
    .line 817
    .line 818
    move-result v6

    .line 819
    if-eqz v6, :cond_2b

    .line 820
    .line 821
    invoke-static {v7, v2, v4}, Lcom/anagh/weather/network/n;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 822
    .line 823
    .line 824
    move-result-object v1

    .line 825
    if-eqz v1, :cond_2f

    .line 826
    .line 827
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 828
    .line 829
    .line 830
    move-result v4

    .line 831
    if-nez v4, :cond_29

    .line 832
    .line 833
    goto :goto_c

    .line 834
    :cond_29
    invoke-virtual {v1}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getName()Ljava/lang/String;

    .line 835
    .line 836
    .line 837
    move-result-object v0

    .line 838
    :goto_c
    if-eqz v3, :cond_2a

    .line 839
    .line 840
    invoke-static {v7, v0, v1, v2}, Lcom/anagh/weather/network/n;->I(Landroid/content/Context;Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Ljava/lang/String;)V

    .line 841
    .line 842
    .line 843
    :cond_2a
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 844
    .line 845
    .line 846
    move-result-object v2

    .line 847
    invoke-virtual {v2}, Lcom/anagh/weather/network/OpenWeather;->hasListeners()Z

    .line 848
    .line 849
    .line 850
    move-result v2

    .line 851
    if-eqz v2, :cond_2f

    .line 852
    .line 853
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 854
    .line 855
    .line 856
    move-result-object v2

    .line 857
    invoke-virtual {v2, v0, v1}, Lcom/anagh/weather/network/OpenWeather;->notifyCrossProcessCurrent(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;)V

    .line 858
    .line 859
    .line 860
    return-void

    .line 861
    :cond_2b
    invoke-virtual {v1, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 862
    .line 863
    .line 864
    move-result v0

    .line 865
    if-eqz v0, :cond_2d

    .line 866
    .line 867
    invoke-static {v7, v2, v4}, Lcom/anagh/weather/network/n;->j(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/anagh/weather/model/openweathermodel/HourlyResponse;

    .line 868
    .line 869
    .line 870
    move-result-object v0

    .line 871
    if-eqz v0, :cond_2f

    .line 872
    .line 873
    if-eqz v3, :cond_2c

    .line 874
    .line 875
    invoke-static {v7, v0}, Lcom/anagh/weather/network/n;->K(Landroid/content/Context;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;)V

    .line 876
    .line 877
    .line 878
    :cond_2c
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 879
    .line 880
    .line 881
    move-result-object v1

    .line 882
    invoke-virtual {v1}, Lcom/anagh/weather/network/OpenWeather;->hasListeners()Z

    .line 883
    .line 884
    .line 885
    move-result v1

    .line 886
    if-eqz v1, :cond_2f

    .line 887
    .line 888
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 889
    .line 890
    .line 891
    move-result-object v1

    .line 892
    invoke-static {v7}, Lcom/anagh/weather/network/n;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 893
    .line 894
    .line 895
    move-result-object v2

    .line 896
    invoke-virtual {v1, v2, v0}, Lcom/anagh/weather/network/OpenWeather;->notifyCrossProcessHourly(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/HourlyResponse;)V

    .line 897
    .line 898
    .line 899
    return-void

    .line 900
    :cond_2d
    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 901
    .line 902
    .line 903
    move-result v0

    .line 904
    if-eqz v0, :cond_2f

    .line 905
    .line 906
    invoke-static {v7, v2, v4}, Lcom/anagh/weather/network/n;->i(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/anagh/weather/model/openweathermodel/DailyResponse;

    .line 907
    .line 908
    .line 909
    move-result-object v0

    .line 910
    if-eqz v0, :cond_2f

    .line 911
    .line 912
    if-eqz v3, :cond_2e

    .line 913
    .line 914
    invoke-static {v7, v0}, Lcom/anagh/weather/network/n;->J(Landroid/content/Context;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V

    .line 915
    .line 916
    .line 917
    :cond_2e
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 918
    .line 919
    .line 920
    move-result-object v1

    .line 921
    invoke-virtual {v1}, Lcom/anagh/weather/network/OpenWeather;->hasListeners()Z

    .line 922
    .line 923
    .line 924
    move-result v1

    .line 925
    if-eqz v1, :cond_2f

    .line 926
    .line 927
    invoke-static {}, Lcom/anagh/weather/network/OpenWeather;->getInstance()Lcom/anagh/weather/network/OpenWeather;

    .line 928
    .line 929
    .line 930
    move-result-object v1

    .line 931
    invoke-static {v7}, Lcom/anagh/weather/network/n;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 932
    .line 933
    .line 934
    move-result-object v2

    .line 935
    invoke-virtual {v1, v2, v0}, Lcom/anagh/weather/network/OpenWeather;->notifyCrossProcessDaily(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 936
    .line 937
    .line 938
    return-void

    .line 939
    :goto_d
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 940
    .line 941
    .line 942
    :cond_2f
    :goto_e
    return-void
    .line 943
    .line 944
    .line 945
    .line 946
    .line 947
    .line 948
    .line 949
    .line 950
    .line 951
    .line 952
    .line 953
    .line 954
    .line 955
    .line 956
    .line 957
    .line 958
    .line 959
    .line 960
    .line 961
    .line 962
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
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
.end method
