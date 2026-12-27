.class public final Lcom/google/android/gms/internal/ads/Bq;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/List;

.field public final b:Ljava/lang/String;

.field public final c:I

.field public final d:I

.field public final e:Ljava/lang/String;

.field public final f:I

.field public final g:J

.field public final h:Z

.field public final i:Ljava/lang/String;

.field public final j:Lcom/google/android/gms/internal/ads/Gw;

.field public final k:Landroid/os/Bundle;

.field public final l:Ljava/lang/String;

.field public final m:Ljava/lang/String;

.field public final n:Ljava/lang/String;

.field public final o:Lorg/json/JSONObject;

.field public final p:Lorg/json/JSONObject;

.field public final q:Ljava/lang/String;

.field public final r:I


# direct methods
.method public constructor <init>(Landroid/util/JsonReader;)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 7
    .line 8
    new-instance v2, Landroid/os/Bundle;

    .line 9
    .line 10
    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    .line 11
    .line 12
    .line 13
    new-instance v3, Lorg/json/JSONObject;

    .line 14
    .line 15
    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 16
    .line 17
    .line 18
    new-instance v4, Lorg/json/JSONObject;

    .line 19
    .line 20
    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    .line 21
    .line 22
    .line 23
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->beginObject()V

    .line 24
    .line 25
    .line 26
    const-string v6, ""

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    move-object v7, v6

    .line 30
    move-object v9, v7

    .line 31
    move-object/from16 v19, v9

    .line 32
    .line 33
    move-object/from16 v20, v19

    .line 34
    .line 35
    move-object/from16 v21, v20

    .line 36
    .line 37
    move-object/from16 v22, v21

    .line 38
    .line 39
    move-object/from16 v23, v22

    .line 40
    .line 41
    const/4 v10, 0x0

    .line 42
    const/4 v12, 0x0

    .line 43
    const-wide/16 v13, 0x0

    .line 44
    .line 45
    const/4 v15, -0x1

    .line 46
    const-wide/16 v16, 0x0

    .line 47
    .line 48
    const/16 v18, 0x0

    .line 49
    .line 50
    const/16 v24, 0x1

    .line 51
    .line 52
    :goto_0
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->hasNext()Z

    .line 53
    .line 54
    .line 55
    move-result v25

    .line 56
    if-eqz v25, :cond_1d

    .line 57
    .line 58
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v11

    .line 62
    const-string v5, "nofill_urls"

    .line 63
    .line 64
    invoke-static {v11, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 65
    .line 66
    .line 67
    move-result v5

    .line 68
    if-eqz v5, :cond_0

    .line 69
    .line 70
    invoke-static/range {p1 .. p1}, Landroid/support/v4/media/session/i;->g0(Landroid/util/JsonReader;)Ljava/util/ArrayList;

    .line 71
    .line 72
    .line 73
    move-result-object v1

    .line 74
    :goto_1
    move-object/from16 v26, v6

    .line 75
    .line 76
    :goto_2
    const/4 v6, 0x1

    .line 77
    goto/16 :goto_9

    .line 78
    .line 79
    :cond_0
    const-string v5, "refresh_interval"

    .line 80
    .line 81
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_1

    .line 86
    .line 87
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextInt()I

    .line 88
    .line 89
    .line 90
    move-result v12

    .line 91
    goto :goto_1

    .line 92
    :cond_1
    const-string v5, "refresh_load_delay_time_interval"

    .line 93
    .line 94
    invoke-static {v11, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 95
    .line 96
    .line 97
    move-result v5

    .line 98
    if-eqz v5, :cond_2

    .line 99
    .line 100
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextInt()I

    .line 101
    .line 102
    .line 103
    move-result v15

    .line 104
    goto :goto_1

    .line 105
    :cond_2
    const-string v5, "gws_query_id"

    .line 106
    .line 107
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    if-eqz v5, :cond_3

    .line 112
    .line 113
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v7

    .line 117
    goto :goto_1

    .line 118
    :cond_3
    const-string v5, "analytics_query_ad_event_id"

    .line 119
    .line 120
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v5

    .line 124
    if-eqz v5, :cond_4

    .line 125
    .line 126
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v9

    .line 130
    goto :goto_1

    .line 131
    :cond_4
    const-string v5, "is_idless"

    .line 132
    .line 133
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v5

    .line 137
    if-eqz v5, :cond_5

    .line 138
    .line 139
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 140
    .line 141
    .line 142
    move-result v18

    .line 143
    goto :goto_1

    .line 144
    :cond_5
    const-string v5, "response_code"

    .line 145
    .line 146
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_6

    .line 151
    .line 152
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextInt()I

    .line 153
    .line 154
    .line 155
    move-result v10

    .line 156
    goto :goto_1

    .line 157
    :cond_6
    const-string v5, "latency"

    .line 158
    .line 159
    invoke-virtual {v5, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    move-result v5

    .line 163
    if-eqz v5, :cond_7

    .line 164
    .line 165
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextLong()J

    .line 166
    .line 167
    .line 168
    move-result-wide v13

    .line 169
    goto :goto_1

    .line 170
    :cond_7
    sget-object v5, Lcom/google/android/gms/internal/ads/u7;->u7:Lcom/google/android/gms/internal/ads/r7;

    .line 171
    .line 172
    move-object/from16 v26, v6

    .line 173
    .line 174
    sget-object v6, LB1/r;->d:LB1/r;

    .line 175
    .line 176
    move-object/from16 v27, v4

    .line 177
    .line 178
    iget-object v4, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 179
    .line 180
    invoke-virtual {v4, v5}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v4

    .line 184
    check-cast v4, Ljava/lang/Boolean;

    .line 185
    .line 186
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 187
    .line 188
    .line 189
    move-result v4

    .line 190
    if-eqz v4, :cond_f

    .line 191
    .line 192
    const-string v4, "public_error"

    .line 193
    .line 194
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 195
    .line 196
    .line 197
    move-result v4

    .line 198
    if-eqz v4, :cond_f

    .line 199
    .line 200
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->peek()Landroid/util/JsonToken;

    .line 201
    .line 202
    .line 203
    move-result-object v4

    .line 204
    sget-object v5, Landroid/util/JsonToken;->BEGIN_OBJECT:Landroid/util/JsonToken;

    .line 205
    .line 206
    if-ne v4, v5, :cond_f

    .line 207
    .line 208
    new-instance v4, Lcom/google/android/gms/internal/ads/Gw;

    .line 209
    .line 210
    invoke-direct {v4}, Lcom/google/android/gms/internal/ads/Gw;-><init>()V

    .line 211
    .line 212
    .line 213
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->beginObject()V

    .line 214
    .line 215
    .line 216
    move-object/from16 v5, v26

    .line 217
    .line 218
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->hasNext()Z

    .line 219
    .line 220
    .line 221
    move-result v6

    .line 222
    if-eqz v6, :cond_d

    .line 223
    .line 224
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextName()Ljava/lang/String;

    .line 225
    .line 226
    .line 227
    move-result-object v6

    .line 228
    invoke-virtual {v6}, Ljava/lang/String;->hashCode()I

    .line 229
    .line 230
    .line 231
    move-result v8

    .line 232
    const v11, -0x66ca7c04

    .line 233
    .line 234
    .line 235
    if-eq v8, v11, :cond_9

    .line 236
    .line 237
    const v11, 0x2eaded

    .line 238
    .line 239
    .line 240
    if-eq v8, v11, :cond_8

    .line 241
    .line 242
    goto :goto_4

    .line 243
    :cond_8
    const-string v8, "code"

    .line 244
    .line 245
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 246
    .line 247
    .line 248
    move-result v6

    .line 249
    if-eqz v6, :cond_a

    .line 250
    .line 251
    const/4 v6, 0x0

    .line 252
    goto :goto_5

    .line 253
    :cond_9
    const-string v8, "description"

    .line 254
    .line 255
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    move-result v6

    .line 259
    if-eqz v6, :cond_a

    .line 260
    .line 261
    const/4 v6, 0x1

    .line 262
    goto :goto_5

    .line 263
    :cond_a
    :goto_4
    const/4 v6, -0x1

    .line 264
    :goto_5
    if-eqz v6, :cond_c

    .line 265
    .line 266
    const/4 v8, 0x1

    .line 267
    if-eq v6, v8, :cond_b

    .line 268
    .line 269
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->skipValue()V

    .line 270
    .line 271
    .line 272
    goto :goto_3

    .line 273
    :cond_b
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v5

    .line 277
    goto :goto_3

    .line 278
    :cond_c
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextInt()I

    .line 279
    .line 280
    .line 281
    goto :goto_3

    .line 282
    :cond_d
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->endObject()V

    .line 283
    .line 284
    .line 285
    iput-object v5, v4, Lcom/google/android/gms/internal/ads/Gw;->l:Ljava/lang/String;

    .line 286
    .line 287
    move-object v8, v4

    .line 288
    :cond_e
    :goto_6
    move-object/from16 v4, v27

    .line 289
    .line 290
    goto/16 :goto_2

    .line 291
    .line 292
    :cond_f
    const-string v4, "bidding_data"

    .line 293
    .line 294
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v4

    .line 298
    if-eqz v4, :cond_10

    .line 299
    .line 300
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v19

    .line 304
    goto :goto_6

    .line 305
    :cond_10
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->w9:Lcom/google/android/gms/internal/ads/r7;

    .line 306
    .line 307
    iget-object v5, v6, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 308
    .line 309
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v4

    .line 313
    check-cast v4, Ljava/lang/Boolean;

    .line 314
    .line 315
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 316
    .line 317
    .line 318
    move-result v4

    .line 319
    if-eqz v4, :cond_11

    .line 320
    .line 321
    const-string v4, "topics_should_record_observation"

    .line 322
    .line 323
    invoke-static {v11, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 324
    .line 325
    .line 326
    move-result v4

    .line 327
    if-eqz v4, :cond_11

    .line 328
    .line 329
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextBoolean()Z

    .line 330
    .line 331
    .line 332
    :goto_7
    const/4 v6, 0x1

    .line 333
    goto/16 :goto_8

    .line 334
    .line 335
    :cond_11
    const-string v4, "adapter_response_replacement_key"

    .line 336
    .line 337
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 338
    .line 339
    .line 340
    move-result v4

    .line 341
    if-eqz v4, :cond_12

    .line 342
    .line 343
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v23

    .line 347
    goto :goto_6

    .line 348
    :cond_12
    const-string v4, "response_info_extras"

    .line 349
    .line 350
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 351
    .line 352
    .line 353
    move-result v4

    .line 354
    if-eqz v4, :cond_14

    .line 355
    .line 356
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->f6:Lcom/google/android/gms/internal/ads/r7;

    .line 357
    .line 358
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v4

    .line 362
    check-cast v4, Ljava/lang/Boolean;

    .line 363
    .line 364
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 365
    .line 366
    .line 367
    move-result v4

    .line 368
    if-eqz v4, :cond_13

    .line 369
    .line 370
    :try_start_0
    invoke-static/range {p1 .. p1}, Landroid/support/v4/media/session/i;->j0(Landroid/util/JsonReader;)Lorg/json/JSONObject;

    .line 371
    .line 372
    .line 373
    move-result-object v4

    .line 374
    invoke-static {v4}, Landroid/support/v4/media/session/i;->c0(Lorg/json/JSONObject;)Landroid/os/Bundle;

    .line 375
    .line 376
    .line 377
    move-result-object v4
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1

    .line 378
    if-eqz v4, :cond_e

    .line 379
    .line 380
    move-object v2, v4

    .line 381
    goto :goto_6

    .line 382
    :catch_0
    nop

    .line 383
    goto :goto_7

    .line 384
    :catch_1
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->skipValue()V

    .line 385
    .line 386
    .line 387
    goto :goto_7

    .line 388
    :cond_13
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->skipValue()V

    .line 389
    .line 390
    .line 391
    goto :goto_7

    .line 392
    :cond_14
    const-string v4, "adRequestPostBody"

    .line 393
    .line 394
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 395
    .line 396
    .line 397
    move-result v4

    .line 398
    if-eqz v4, :cond_16

    .line 399
    .line 400
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->r8:Lcom/google/android/gms/internal/ads/r7;

    .line 401
    .line 402
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 403
    .line 404
    .line 405
    move-result-object v4

    .line 406
    check-cast v4, Ljava/lang/Boolean;

    .line 407
    .line 408
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 409
    .line 410
    .line 411
    move-result v4

    .line 412
    if-eqz v4, :cond_15

    .line 413
    .line 414
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v21

    .line 418
    goto/16 :goto_6

    .line 419
    .line 420
    :cond_15
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->skipValue()V

    .line 421
    .line 422
    .line 423
    goto :goto_7

    .line 424
    :cond_16
    const-string v4, "adRequestUrl"

    .line 425
    .line 426
    invoke-virtual {v4, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result v4

    .line 430
    if-eqz v4, :cond_18

    .line 431
    .line 432
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->r8:Lcom/google/android/gms/internal/ads/r7;

    .line 433
    .line 434
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v4

    .line 438
    check-cast v4, Ljava/lang/Boolean;

    .line 439
    .line 440
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 441
    .line 442
    .line 443
    move-result v4

    .line 444
    if-eqz v4, :cond_17

    .line 445
    .line 446
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 447
    .line 448
    .line 449
    move-result-object v20

    .line 450
    goto/16 :goto_6

    .line 451
    .line 452
    :cond_17
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->skipValue()V

    .line 453
    .line 454
    .line 455
    goto :goto_7

    .line 456
    :cond_18
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->s8:Lcom/google/android/gms/internal/ads/r7;

    .line 457
    .line 458
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 459
    .line 460
    .line 461
    move-result-object v6

    .line 462
    check-cast v6, Ljava/lang/Boolean;

    .line 463
    .line 464
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 465
    .line 466
    .line 467
    move-result v6

    .line 468
    if-eqz v6, :cond_19

    .line 469
    .line 470
    const-string v6, "adResponseBody"

    .line 471
    .line 472
    invoke-static {v11, v6}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    move-result v6

    .line 476
    if-eqz v6, :cond_19

    .line 477
    .line 478
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextString()Ljava/lang/String;

    .line 479
    .line 480
    .line 481
    move-result-object v22

    .line 482
    goto/16 :goto_6

    .line 483
    .line 484
    :cond_19
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v4

    .line 488
    check-cast v4, Ljava/lang/Boolean;

    .line 489
    .line 490
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 491
    .line 492
    .line 493
    move-result v4

    .line 494
    if-eqz v4, :cond_1a

    .line 495
    .line 496
    const-string v4, "adResponseHeaders"

    .line 497
    .line 498
    invoke-static {v11, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 499
    .line 500
    .line 501
    move-result v4

    .line 502
    if-eqz v4, :cond_1a

    .line 503
    .line 504
    invoke-static/range {p1 .. p1}, Landroid/support/v4/media/session/i;->j0(Landroid/util/JsonReader;)Lorg/json/JSONObject;

    .line 505
    .line 506
    .line 507
    move-result-object v3

    .line 508
    goto/16 :goto_6

    .line 509
    .line 510
    :cond_1a
    const-string v4, "max_parallel_renderers"

    .line 511
    .line 512
    invoke-static {v11, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    move-result v4

    .line 516
    if-eqz v4, :cond_1b

    .line 517
    .line 518
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->nextInt()I

    .line 519
    .line 520
    .line 521
    move-result v4

    .line 522
    const/4 v6, 0x1

    .line 523
    invoke-static {v6, v4}, Ljava/lang/Math;->max(II)I

    .line 524
    .line 525
    .line 526
    move-result v24

    .line 527
    :goto_8
    move-object/from16 v4, v27

    .line 528
    .line 529
    goto :goto_9

    .line 530
    :cond_1b
    const/4 v6, 0x1

    .line 531
    sget-object v4, Lcom/google/android/gms/internal/ads/u7;->z8:Lcom/google/android/gms/internal/ads/r7;

    .line 532
    .line 533
    invoke-virtual {v5, v4}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 534
    .line 535
    .line 536
    move-result-object v4

    .line 537
    check-cast v4, Ljava/lang/Boolean;

    .line 538
    .line 539
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 540
    .line 541
    .line 542
    move-result v4

    .line 543
    if-eqz v4, :cond_1c

    .line 544
    .line 545
    const-string v4, "inspector_ad_transaction_extras"

    .line 546
    .line 547
    invoke-static {v11, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    move-result v4

    .line 551
    if-eqz v4, :cond_1c

    .line 552
    .line 553
    invoke-static/range {p1 .. p1}, Landroid/support/v4/media/session/i;->j0(Landroid/util/JsonReader;)Lorg/json/JSONObject;

    .line 554
    .line 555
    .line 556
    move-result-object v4

    .line 557
    goto :goto_9

    .line 558
    :cond_1c
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->skipValue()V

    .line 559
    .line 560
    .line 561
    goto :goto_8

    .line 562
    :goto_9
    move-object/from16 v6, v26

    .line 563
    .line 564
    goto/16 :goto_0

    .line 565
    .line 566
    :cond_1d
    move-object/from16 v27, v4

    .line 567
    .line 568
    invoke-virtual/range {p1 .. p1}, Landroid/util/JsonReader;->endObject()V

    .line 569
    .line 570
    .line 571
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/Bq;->a:Ljava/util/List;

    .line 572
    .line 573
    iput v12, v0, Lcom/google/android/gms/internal/ads/Bq;->c:I

    .line 574
    .line 575
    sget-object v1, Lcom/google/android/gms/internal/ads/b8;->d:Lcom/google/android/gms/internal/ads/O3;

    .line 576
    .line 577
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 578
    .line 579
    .line 580
    move-result-object v1

    .line 581
    check-cast v1, Ljava/lang/Boolean;

    .line 582
    .line 583
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 584
    .line 585
    .line 586
    move-result v1

    .line 587
    if-eqz v1, :cond_1e

    .line 588
    .line 589
    const/4 v1, -0x1

    .line 590
    iput v1, v0, Lcom/google/android/gms/internal/ads/Bq;->d:I

    .line 591
    .line 592
    goto :goto_a

    .line 593
    :cond_1e
    sget-object v1, Lcom/google/android/gms/internal/ads/K7;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 594
    .line 595
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 596
    .line 597
    .line 598
    move-result-object v4

    .line 599
    check-cast v4, Ljava/lang/Long;

    .line 600
    .line 601
    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    .line 602
    .line 603
    .line 604
    move-result-wide v4

    .line 605
    const-wide/16 v11, -0x1

    .line 606
    .line 607
    cmp-long v6, v4, v11

    .line 608
    .line 609
    if-lez v6, :cond_1f

    .line 610
    .line 611
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 612
    .line 613
    .line 614
    move-result-object v1

    .line 615
    check-cast v1, Ljava/lang/Long;

    .line 616
    .line 617
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 618
    .line 619
    .line 620
    move-result v1

    .line 621
    iput v1, v0, Lcom/google/android/gms/internal/ads/Bq;->d:I

    .line 622
    .line 623
    goto :goto_a

    .line 624
    :cond_1f
    iput v15, v0, Lcom/google/android/gms/internal/ads/Bq;->d:I

    .line 625
    .line 626
    :goto_a
    iput-object v7, v0, Lcom/google/android/gms/internal/ads/Bq;->b:Ljava/lang/String;

    .line 627
    .line 628
    iput-object v9, v0, Lcom/google/android/gms/internal/ads/Bq;->e:Ljava/lang/String;

    .line 629
    .line 630
    iput v10, v0, Lcom/google/android/gms/internal/ads/Bq;->f:I

    .line 631
    .line 632
    iput-wide v13, v0, Lcom/google/android/gms/internal/ads/Bq;->g:J

    .line 633
    .line 634
    iput-object v8, v0, Lcom/google/android/gms/internal/ads/Bq;->j:Lcom/google/android/gms/internal/ads/Gw;

    .line 635
    .line 636
    move/from16 v7, v18

    .line 637
    .line 638
    iput-boolean v7, v0, Lcom/google/android/gms/internal/ads/Bq;->h:Z

    .line 639
    .line 640
    move-object/from16 v6, v19

    .line 641
    .line 642
    iput-object v6, v0, Lcom/google/android/gms/internal/ads/Bq;->i:Ljava/lang/String;

    .line 643
    .line 644
    iput-object v2, v0, Lcom/google/android/gms/internal/ads/Bq;->k:Landroid/os/Bundle;

    .line 645
    .line 646
    move-object/from16 v6, v20

    .line 647
    .line 648
    iput-object v6, v0, Lcom/google/android/gms/internal/ads/Bq;->l:Ljava/lang/String;

    .line 649
    .line 650
    move-object/from16 v6, v21

    .line 651
    .line 652
    iput-object v6, v0, Lcom/google/android/gms/internal/ads/Bq;->m:Ljava/lang/String;

    .line 653
    .line 654
    move-object/from16 v6, v22

    .line 655
    .line 656
    iput-object v6, v0, Lcom/google/android/gms/internal/ads/Bq;->n:Ljava/lang/String;

    .line 657
    .line 658
    iput-object v3, v0, Lcom/google/android/gms/internal/ads/Bq;->o:Lorg/json/JSONObject;

    .line 659
    .line 660
    move-object/from16 v4, v27

    .line 661
    .line 662
    iput-object v4, v0, Lcom/google/android/gms/internal/ads/Bq;->p:Lorg/json/JSONObject;

    .line 663
    .line 664
    move-object/from16 v6, v23

    .line 665
    .line 666
    iput-object v6, v0, Lcom/google/android/gms/internal/ads/Bq;->q:Ljava/lang/String;

    .line 667
    .line 668
    sget-object v1, Lcom/google/android/gms/internal/ads/Z7;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 669
    .line 670
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 671
    .line 672
    .line 673
    move-result-object v2

    .line 674
    check-cast v2, Ljava/lang/Long;

    .line 675
    .line 676
    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    .line 677
    .line 678
    .line 679
    move-result-wide v2

    .line 680
    cmp-long v4, v2, v16

    .line 681
    .line 682
    if-lez v4, :cond_20

    .line 683
    .line 684
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 685
    .line 686
    .line 687
    move-result-object v1

    .line 688
    check-cast v1, Ljava/lang/Long;

    .line 689
    .line 690
    invoke-virtual {v1}, Ljava/lang/Long;->intValue()I

    .line 691
    .line 692
    .line 693
    move-result v24

    .line 694
    :cond_20
    move/from16 v1, v24

    .line 695
    .line 696
    iput v1, v0, Lcom/google/android/gms/internal/ads/Bq;->r:I

    .line 697
    .line 698
    return-void
    .line 699
    .line 700
    .line 701
    .line 702
    .line 703
    .line 704
    .line 705
    .line 706
    .line 707
    .line 708
    .line 709
    .line 710
    .line 711
    .line 712
    .line 713
    .line 714
    .line 715
    .line 716
    .line 717
    .line 718
    .line 719
    .line 720
    .line 721
    .line 722
    .line 723
    .line 724
    .line 725
    .line 726
    .line 727
    .line 728
    .line 729
    .line 730
    .line 731
    .line 732
    .line 733
    .line 734
    .line 735
    .line 736
    .line 737
    .line 738
    .line 739
    .line 740
    .line 741
    .line 742
    .line 743
    .line 744
    .line 745
    .line 746
    .line 747
    .line 748
    .line 749
    .line 750
    .line 751
    .line 752
    .line 753
    .line 754
    .line 755
    .line 756
    .line 757
    .line 758
    .line 759
    .line 760
    .line 761
    .line 762
    .line 763
    .line 764
    .line 765
    .line 766
    .line 767
    .line 768
    .line 769
    .line 770
    .line 771
    .line 772
    .line 773
    .line 774
    .line 775
    .line 776
    .line 777
    .line 778
    .line 779
    .line 780
    .line 781
    .line 782
    .line 783
    .line 784
    .line 785
    .line 786
    .line 787
    .line 788
    .line 789
    .line 790
    .line 791
    .line 792
    .line 793
    .line 794
    .line 795
    .line 796
    .line 797
    .line 798
    .line 799
    .line 800
    .line 801
    .line 802
    .line 803
    .line 804
    .line 805
    .line 806
    .line 807
    .line 808
    .line 809
    .line 810
    .line 811
    .line 812
    .line 813
    .line 814
    .line 815
    .line 816
    .line 817
    .line 818
    .line 819
    .line 820
    .line 821
    .line 822
    .line 823
    .line 824
    .line 825
    .line 826
    .line 827
    .line 828
    .line 829
    .line 830
    .line 831
    .line 832
    .line 833
    .line 834
    .line 835
    .line 836
    .line 837
    .line 838
    .line 839
    .line 840
    .line 841
    .line 842
    .line 843
    .line 844
    .line 845
    .line 846
    .line 847
    .line 848
    .line 849
    .line 850
    .line 851
    .line 852
    .line 853
    .line 854
    .line 855
    .line 856
    .line 857
    .line 858
    .line 859
    .line 860
    .line 861
    .line 862
    .line 863
    .line 864
    .line 865
    .line 866
    .line 867
    .line 868
    .line 869
    .line 870
    .line 871
    .line 872
    .line 873
    .line 874
    .line 875
    .line 876
    .line 877
    .line 878
    .line 879
    .line 880
    .line 881
    .line 882
    .line 883
    .line 884
    .line 885
    .line 886
    .line 887
    .line 888
    .line 889
    .line 890
    .line 891
    .line 892
    .line 893
    .line 894
    .line 895
    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    .line 902
    .line 903
    .line 904
    .line 905
    .line 906
    .line 907
    .line 908
    .line 909
    .line 910
    .line 911
    .line 912
    .line 913
    .line 914
    .line 915
    .line 916
    .line 917
    .line 918
    .line 919
    .line 920
    .line 921
    .line 922
    .line 923
    .line 924
    .line 925
    .line 926
    .line 927
    .line 928
    .line 929
    .line 930
    .line 931
    .line 932
    .line 933
    .line 934
    .line 935
    .line 936
    .line 937
    .line 938
    .line 939
    .line 940
    .line 941
    .line 942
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
.end method
