.class public abstract Lcom/google/android/gms/internal/ads/bF;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/regex/Pattern;

.field public static final b:Ljava/util/HashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "^\\D?(\\d+)$"

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/android/gms/internal/ads/bF;->a:Ljava/util/regex/Pattern;

    .line 8
    .line 9
    new-instance v0, Ljava/util/HashMap;

    .line 10
    .line 11
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/google/android/gms/internal/ads/bF;->b:Ljava/util/HashMap;

    .line 15
    .line 16
    return-void
    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public static a(Lcom/google/android/gms/internal/ads/A0;)Landroid/util/Pair;
    .locals 31

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/A0;->j:Ljava/lang/String;

    .line 4
    .line 5
    if-nez v1, :cond_0

    .line 6
    .line 7
    const/16 v16, 0x0

    .line 8
    .line 9
    goto/16 :goto_12

    .line 10
    .line 11
    :cond_0
    const-string v3, "\\."

    .line 12
    .line 13
    invoke-virtual {v1, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 18
    .line 19
    const-string v4, "video/dolby-vision"

    .line 20
    .line 21
    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    sget-object v4, Lcom/google/android/gms/internal/ads/bF;->a:Ljava/util/regex/Pattern;

    .line 26
    .line 27
    const/4 v14, 0x3

    .line 28
    const/16 v15, 0x10

    .line 29
    .line 30
    const/16 v16, 0x0

    .line 31
    .line 32
    const/4 v2, 0x4

    .line 33
    const/16 v17, 0x800

    .line 34
    .line 35
    const/16 v18, 0x400

    .line 36
    .line 37
    const/4 v6, 0x1

    .line 38
    const/16 v19, 0x80

    .line 39
    .line 40
    iget-object v7, v0, Lcom/google/android/gms/internal/ads/A0;->j:Ljava/lang/String;

    .line 41
    .line 42
    if-eqz v3, :cond_a

    .line 43
    .line 44
    array-length v0, v1

    .line 45
    const-string v3, "Ignoring malformed Dolby Vision codec string: "

    .line 46
    .line 47
    if-ge v0, v14, :cond_1

    .line 48
    .line 49
    invoke-static {v7, v3}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    .line 51
    .line 52
    return-object v16

    .line 53
    :cond_1
    aget-object v0, v1, v6

    .line 54
    .line 55
    invoke-virtual {v4, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 60
    .line 61
    .line 62
    move-result v4

    .line 63
    if-nez v4, :cond_2

    .line 64
    .line 65
    invoke-static {v7, v3}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    return-object v16

    .line 69
    :cond_2
    invoke-virtual {v0, v6}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v3, "10"

    .line 74
    .line 75
    const-string v4, "01"

    .line 76
    .line 77
    const-string v7, "02"

    .line 78
    .line 79
    const-string v14, "03"

    .line 80
    .line 81
    const/16 v20, 0x100

    .line 82
    .line 83
    const-string v8, "04"

    .line 84
    .line 85
    const/16 v21, 0x200

    .line 86
    .line 87
    const-string v9, "05"

    .line 88
    .line 89
    const/16 v22, 0x20

    .line 90
    .line 91
    const-string v10, "06"

    .line 92
    .line 93
    const/16 v23, 0x40

    .line 94
    .line 95
    const-string v11, "07"

    .line 96
    .line 97
    const/16 v24, 0x1000

    .line 98
    .line 99
    const-string v12, "08"

    .line 100
    .line 101
    const/16 v25, 0x1

    .line 102
    .line 103
    const-string v6, "09"

    .line 104
    .line 105
    if-nez v0, :cond_3

    .line 106
    .line 107
    move-object/from16 v5, v16

    .line 108
    .line 109
    const/16 v26, 0x8

    .line 110
    .line 111
    const/16 v27, 0x2

    .line 112
    .line 113
    goto/16 :goto_0

    .line 114
    .line 115
    :cond_3
    const/16 v26, 0x8

    .line 116
    .line 117
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 118
    .line 119
    .line 120
    move-result v13

    .line 121
    const/16 v27, 0x2

    .line 122
    .line 123
    const/16 v5, 0x61f

    .line 124
    .line 125
    if-eq v13, v5, :cond_5

    .line 126
    .line 127
    packed-switch v13, :pswitch_data_0

    .line 128
    .line 129
    .line 130
    :cond_4
    move-object/from16 v5, v16

    .line 131
    .line 132
    goto/16 :goto_0

    .line 133
    .line 134
    :pswitch_0
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    if-eqz v5, :cond_4

    .line 139
    .line 140
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 141
    .line 142
    .line 143
    move-result-object v5

    .line 144
    goto/16 :goto_0

    .line 145
    .line 146
    :pswitch_1
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v5

    .line 150
    if-eqz v5, :cond_4

    .line 151
    .line 152
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    .line 154
    .line 155
    move-result-object v5

    .line 156
    goto/16 :goto_0

    .line 157
    .line 158
    :pswitch_2
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    if-eqz v5, :cond_4

    .line 163
    .line 164
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 165
    .line 166
    .line 167
    move-result-object v5

    .line 168
    goto :goto_0

    .line 169
    :pswitch_3
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    if-eqz v5, :cond_4

    .line 174
    .line 175
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    goto :goto_0

    .line 180
    :pswitch_4
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v5

    .line 184
    if-eqz v5, :cond_4

    .line 185
    .line 186
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 187
    .line 188
    .line 189
    move-result-object v5

    .line 190
    goto :goto_0

    .line 191
    :pswitch_5
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    move-result v5

    .line 195
    if-eqz v5, :cond_4

    .line 196
    .line 197
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 198
    .line 199
    .line 200
    move-result-object v5

    .line 201
    goto :goto_0

    .line 202
    :pswitch_6
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    if-eqz v5, :cond_4

    .line 207
    .line 208
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 209
    .line 210
    .line 211
    move-result-object v5

    .line 212
    goto :goto_0

    .line 213
    :pswitch_7
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    if-eqz v5, :cond_4

    .line 218
    .line 219
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    goto :goto_0

    .line 224
    :pswitch_8
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v5

    .line 228
    if-eqz v5, :cond_4

    .line 229
    .line 230
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 231
    .line 232
    .line 233
    move-result-object v5

    .line 234
    goto :goto_0

    .line 235
    :pswitch_9
    const-string v5, "00"

    .line 236
    .line 237
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    if-eqz v5, :cond_4

    .line 242
    .line 243
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 244
    .line 245
    .line 246
    move-result-object v5

    .line 247
    goto :goto_0

    .line 248
    :cond_5
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    if-eqz v5, :cond_4

    .line 253
    .line 254
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    :goto_0
    if-nez v5, :cond_6

    .line 259
    .line 260
    const-string v1, "Unknown Dolby Vision profile string: "

    .line 261
    .line 262
    invoke-static {v0, v1}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 263
    .line 264
    .line 265
    return-object v16

    .line 266
    :cond_6
    aget-object v0, v1, v27

    .line 267
    .line 268
    if-nez v0, :cond_8

    .line 269
    .line 270
    :cond_7
    :goto_1
    move-object/from16 v1, v16

    .line 271
    .line 272
    goto/16 :goto_2

    .line 273
    .line 274
    :cond_8
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    packed-switch v1, :pswitch_data_1

    .line 279
    .line 280
    .line 281
    packed-switch v1, :pswitch_data_2

    .line 282
    .line 283
    .line 284
    goto :goto_1

    .line 285
    :pswitch_a
    const-string v1, "13"

    .line 286
    .line 287
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    move-result v1

    .line 291
    if-eqz v1, :cond_7

    .line 292
    .line 293
    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    goto/16 :goto_2

    .line 298
    .line 299
    :pswitch_b
    const-string v1, "12"

    .line 300
    .line 301
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    if-eqz v1, :cond_7

    .line 306
    .line 307
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 308
    .line 309
    .line 310
    move-result-object v1

    .line 311
    goto/16 :goto_2

    .line 312
    .line 313
    :pswitch_c
    const-string v1, "11"

    .line 314
    .line 315
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    if-eqz v1, :cond_7

    .line 320
    .line 321
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 322
    .line 323
    .line 324
    move-result-object v1

    .line 325
    goto/16 :goto_2

    .line 326
    .line 327
    :pswitch_d
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v1

    .line 331
    if-eqz v1, :cond_7

    .line 332
    .line 333
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 334
    .line 335
    .line 336
    move-result-object v1

    .line 337
    goto :goto_2

    .line 338
    :pswitch_e
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 339
    .line 340
    .line 341
    move-result v1

    .line 342
    if-eqz v1, :cond_7

    .line 343
    .line 344
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 345
    .line 346
    .line 347
    move-result-object v1

    .line 348
    goto :goto_2

    .line 349
    :pswitch_f
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    move-result v1

    .line 353
    if-eqz v1, :cond_7

    .line 354
    .line 355
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 356
    .line 357
    .line 358
    move-result-object v1

    .line 359
    goto :goto_2

    .line 360
    :pswitch_10
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v1

    .line 364
    if-eqz v1, :cond_7

    .line 365
    .line 366
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    goto :goto_2

    .line 371
    :pswitch_11
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 372
    .line 373
    .line 374
    move-result v1

    .line 375
    if-eqz v1, :cond_7

    .line 376
    .line 377
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 378
    .line 379
    .line 380
    move-result-object v1

    .line 381
    goto :goto_2

    .line 382
    :pswitch_12
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    if-eqz v1, :cond_7

    .line 387
    .line 388
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 389
    .line 390
    .line 391
    move-result-object v1

    .line 392
    goto :goto_2

    .line 393
    :pswitch_13
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 394
    .line 395
    .line 396
    move-result v1

    .line 397
    if-eqz v1, :cond_7

    .line 398
    .line 399
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 400
    .line 401
    .line 402
    move-result-object v1

    .line 403
    goto :goto_2

    .line 404
    :pswitch_14
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    if-eqz v1, :cond_7

    .line 409
    .line 410
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    goto :goto_2

    .line 415
    :pswitch_15
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 416
    .line 417
    .line 418
    move-result v1

    .line 419
    if-eqz v1, :cond_7

    .line 420
    .line 421
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 422
    .line 423
    .line 424
    move-result-object v1

    .line 425
    goto :goto_2

    .line 426
    :pswitch_16
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result v1

    .line 430
    if-eqz v1, :cond_7

    .line 431
    .line 432
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    :goto_2
    if-nez v1, :cond_9

    .line 437
    .line 438
    const-string v1, "Unknown Dolby Vision level string: "

    .line 439
    .line 440
    invoke-static {v0, v1}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 441
    .line 442
    .line 443
    return-object v16

    .line 444
    :cond_9
    new-instance v0, Landroid/util/Pair;

    .line 445
    .line 446
    invoke-direct {v0, v5, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 447
    .line 448
    .line 449
    return-object v0

    .line 450
    :cond_a
    const/16 v20, 0x100

    .line 451
    .line 452
    const/16 v21, 0x200

    .line 453
    .line 454
    const/16 v22, 0x20

    .line 455
    .line 456
    const/16 v23, 0x40

    .line 457
    .line 458
    const/16 v24, 0x1000

    .line 459
    .line 460
    const/16 v25, 0x1

    .line 461
    .line 462
    const/16 v26, 0x8

    .line 463
    .line 464
    const/16 v27, 0x2

    .line 465
    .line 466
    const/4 v3, 0x0

    .line 467
    aget-object v5, v1, v3

    .line 468
    .line 469
    invoke-virtual {v5}, Ljava/lang/String;->hashCode()I

    .line 470
    .line 471
    .line 472
    move-result v6

    .line 473
    const/4 v9, 0x6

    .line 474
    const/4 v10, -0x1

    .line 475
    sparse-switch v6, :sswitch_data_0

    .line 476
    .line 477
    .line 478
    goto :goto_3

    .line 479
    :sswitch_0
    const-string v6, "vp09"

    .line 480
    .line 481
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 482
    .line 483
    .line 484
    move-result v5

    .line 485
    if-eqz v5, :cond_b

    .line 486
    .line 487
    const/4 v5, 0x2

    .line 488
    goto :goto_4

    .line 489
    :sswitch_1
    const-string v6, "mp4a"

    .line 490
    .line 491
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 492
    .line 493
    .line 494
    move-result v5

    .line 495
    if-eqz v5, :cond_b

    .line 496
    .line 497
    const/4 v5, 0x6

    .line 498
    goto :goto_4

    .line 499
    :sswitch_2
    const-string v6, "hvc1"

    .line 500
    .line 501
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 502
    .line 503
    .line 504
    move-result v5

    .line 505
    if-eqz v5, :cond_b

    .line 506
    .line 507
    const/4 v5, 0x4

    .line 508
    goto :goto_4

    .line 509
    :sswitch_3
    const-string v6, "hev1"

    .line 510
    .line 511
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 512
    .line 513
    .line 514
    move-result v5

    .line 515
    if-eqz v5, :cond_b

    .line 516
    .line 517
    const/4 v5, 0x3

    .line 518
    goto :goto_4

    .line 519
    :sswitch_4
    const-string v6, "avc2"

    .line 520
    .line 521
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 522
    .line 523
    .line 524
    move-result v5

    .line 525
    if-eqz v5, :cond_b

    .line 526
    .line 527
    const/4 v5, 0x1

    .line 528
    goto :goto_4

    .line 529
    :sswitch_5
    const-string v6, "avc1"

    .line 530
    .line 531
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 532
    .line 533
    .line 534
    move-result v5

    .line 535
    if-eqz v5, :cond_b

    .line 536
    .line 537
    const/4 v5, 0x0

    .line 538
    goto :goto_4

    .line 539
    :sswitch_6
    const-string v6, "av01"

    .line 540
    .line 541
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 542
    .line 543
    .line 544
    move-result v5

    .line 545
    if-eqz v5, :cond_b

    .line 546
    .line 547
    const/4 v5, 0x5

    .line 548
    goto :goto_4

    .line 549
    :cond_b
    :goto_3
    const/4 v5, -0x1

    .line 550
    :goto_4
    const/high16 v12, 0x10000

    .line 551
    .line 552
    const/16 v13, 0xa

    .line 553
    .line 554
    const/16 v28, 0x4000

    .line 555
    .line 556
    const/16 v6, 0x17

    .line 557
    .line 558
    const/16 v8, 0x11

    .line 559
    .line 560
    const/16 v29, 0x2000

    .line 561
    .line 562
    const v30, 0x8000

    .line 563
    .line 564
    .line 565
    const/16 v11, 0x14

    .line 566
    .line 567
    packed-switch v5, :pswitch_data_3

    .line 568
    .line 569
    .line 570
    goto/16 :goto_12

    .line 571
    .line 572
    :pswitch_17
    array-length v0, v1

    .line 573
    const-string v4, "Ignoring malformed MP4A codec string: "

    .line 574
    .line 575
    if-eq v0, v14, :cond_c

    .line 576
    .line 577
    invoke-static {v7, v4}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    return-object v16

    .line 581
    :cond_c
    :try_start_0
    aget-object v0, v1, v25

    .line 582
    .line 583
    invoke-static {v0, v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 584
    .line 585
    .line 586
    move-result v0

    .line 587
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/ha;->d(I)Ljava/lang/String;

    .line 588
    .line 589
    .line 590
    move-result-object v0

    .line 591
    const-string v5, "audio/mp4a-latm"

    .line 592
    .line 593
    invoke-virtual {v5, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 594
    .line 595
    .line 596
    move-result v0

    .line 597
    if-eqz v0, :cond_3f

    .line 598
    .line 599
    aget-object v0, v1, v27

    .line 600
    .line 601
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 602
    .line 603
    .line 604
    move-result v0

    .line 605
    if-eq v0, v8, :cond_12

    .line 606
    .line 607
    if-eq v0, v11, :cond_11

    .line 608
    .line 609
    if-eq v0, v6, :cond_10

    .line 610
    .line 611
    const/16 v1, 0x1d

    .line 612
    .line 613
    if-eq v0, v1, :cond_f

    .line 614
    .line 615
    const/16 v1, 0x27

    .line 616
    .line 617
    if-eq v0, v1, :cond_e

    .line 618
    .line 619
    const/16 v1, 0x2a

    .line 620
    .line 621
    if-eq v0, v1, :cond_d

    .line 622
    .line 623
    packed-switch v0, :pswitch_data_4

    .line 624
    .line 625
    .line 626
    const/4 v14, -0x1

    .line 627
    goto :goto_5

    .line 628
    :pswitch_18
    const/4 v14, 0x6

    .line 629
    goto :goto_5

    .line 630
    :pswitch_19
    const/4 v14, 0x5

    .line 631
    goto :goto_5

    .line 632
    :pswitch_1a
    const/4 v14, 0x4

    .line 633
    goto :goto_5

    .line 634
    :pswitch_1b
    const/4 v14, 0x2

    .line 635
    goto :goto_5

    .line 636
    :pswitch_1c
    const/4 v14, 0x1

    .line 637
    goto :goto_5

    .line 638
    :cond_d
    const/16 v14, 0x2a

    .line 639
    .line 640
    goto :goto_5

    .line 641
    :cond_e
    const/16 v14, 0x27

    .line 642
    .line 643
    goto :goto_5

    .line 644
    :cond_f
    const/16 v14, 0x1d

    .line 645
    .line 646
    goto :goto_5

    .line 647
    :cond_10
    const/16 v14, 0x17

    .line 648
    .line 649
    goto :goto_5

    .line 650
    :cond_11
    const/16 v14, 0x14

    .line 651
    .line 652
    goto :goto_5

    .line 653
    :cond_12
    const/16 v14, 0x11

    .line 654
    .line 655
    :goto_5
    :pswitch_1d
    if-eq v14, v10, :cond_3f

    .line 656
    .line 657
    new-instance v0, Landroid/util/Pair;

    .line 658
    .line 659
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 660
    .line 661
    .line 662
    move-result-object v1

    .line 663
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 664
    .line 665
    .line 666
    move-result-object v2

    .line 667
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 668
    .line 669
    .line 670
    return-object v0

    .line 671
    :catch_0
    invoke-static {v7, v4}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    goto/16 :goto_12

    .line 675
    .line 676
    :pswitch_1e
    array-length v4, v1

    .line 677
    if-ge v4, v2, :cond_13

    .line 678
    .line 679
    const-string v0, "Ignoring malformed AV1 codec string: "

    .line 680
    .line 681
    invoke-static {v7, v0}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    return-object v16

    .line 685
    :cond_13
    :try_start_1
    aget-object v4, v1, v25

    .line 686
    .line 687
    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 688
    .line 689
    .line 690
    move-result v4

    .line 691
    aget-object v5, v1, v27

    .line 692
    .line 693
    const/4 v6, 0x2

    .line 694
    invoke-virtual {v5, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 695
    .line 696
    .line 697
    move-result-object v3

    .line 698
    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 699
    .line 700
    .line 701
    move-result v3

    .line 702
    aget-object v1, v1, v14

    .line 703
    .line 704
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 705
    .line 706
    .line 707
    move-result v1
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 708
    if-eqz v4, :cond_14

    .line 709
    .line 710
    const-string v0, "Unknown AV1 profile: "

    .line 711
    .line 712
    invoke-static {v0, v4}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 713
    .line 714
    .line 715
    return-object v16

    .line 716
    :cond_14
    const/16 v4, 0x8

    .line 717
    .line 718
    if-eq v1, v4, :cond_18

    .line 719
    .line 720
    if-eq v1, v13, :cond_15

    .line 721
    .line 722
    const-string v0, "Unknown AV1 bit depth: "

    .line 723
    .line 724
    invoke-static {v0, v1}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 725
    .line 726
    .line 727
    return-object v16

    .line 728
    :cond_15
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/A0;->y:Lcom/google/android/gms/internal/ads/PD;

    .line 729
    .line 730
    if-eqz v0, :cond_17

    .line 731
    .line 732
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/PD;->d:[B

    .line 733
    .line 734
    if-nez v1, :cond_16

    .line 735
    .line 736
    const/4 v1, 0x7

    .line 737
    iget v0, v0, Lcom/google/android/gms/internal/ads/PD;->c:I

    .line 738
    .line 739
    if-eq v0, v1, :cond_16

    .line 740
    .line 741
    if-ne v0, v9, :cond_17

    .line 742
    .line 743
    :cond_16
    const/16 v0, 0x1000

    .line 744
    .line 745
    goto :goto_6

    .line 746
    :cond_17
    const/4 v0, 0x2

    .line 747
    goto :goto_6

    .line 748
    :cond_18
    const/4 v0, 0x1

    .line 749
    :goto_6
    packed-switch v3, :pswitch_data_5

    .line 750
    .line 751
    .line 752
    const/4 v5, -0x1

    .line 753
    goto :goto_7

    .line 754
    :pswitch_1f
    const/high16 v5, 0x800000

    .line 755
    .line 756
    goto :goto_7

    .line 757
    :pswitch_20
    const/high16 v5, 0x400000

    .line 758
    .line 759
    goto :goto_7

    .line 760
    :pswitch_21
    const/high16 v5, 0x200000

    .line 761
    .line 762
    goto :goto_7

    .line 763
    :pswitch_22
    const/high16 v5, 0x100000

    .line 764
    .line 765
    goto :goto_7

    .line 766
    :pswitch_23
    const/high16 v5, 0x80000

    .line 767
    .line 768
    goto :goto_7

    .line 769
    :pswitch_24
    const/high16 v5, 0x40000

    .line 770
    .line 771
    goto :goto_7

    .line 772
    :pswitch_25
    const/high16 v5, 0x20000

    .line 773
    .line 774
    goto :goto_7

    .line 775
    :pswitch_26
    const/high16 v5, 0x10000

    .line 776
    .line 777
    goto :goto_7

    .line 778
    :pswitch_27
    const v5, 0x8000

    .line 779
    .line 780
    .line 781
    goto :goto_7

    .line 782
    :pswitch_28
    const/16 v5, 0x4000

    .line 783
    .line 784
    goto :goto_7

    .line 785
    :pswitch_29
    const/16 v5, 0x2000

    .line 786
    .line 787
    goto :goto_7

    .line 788
    :pswitch_2a
    const/16 v5, 0x1000

    .line 789
    .line 790
    goto :goto_7

    .line 791
    :pswitch_2b
    const/16 v5, 0x800

    .line 792
    .line 793
    goto :goto_7

    .line 794
    :pswitch_2c
    const/16 v5, 0x400

    .line 795
    .line 796
    goto :goto_7

    .line 797
    :pswitch_2d
    const/16 v5, 0x200

    .line 798
    .line 799
    goto :goto_7

    .line 800
    :pswitch_2e
    const/16 v5, 0x100

    .line 801
    .line 802
    goto :goto_7

    .line 803
    :pswitch_2f
    const/16 v5, 0x80

    .line 804
    .line 805
    goto :goto_7

    .line 806
    :pswitch_30
    const/16 v5, 0x40

    .line 807
    .line 808
    goto :goto_7

    .line 809
    :pswitch_31
    const/16 v5, 0x20

    .line 810
    .line 811
    goto :goto_7

    .line 812
    :pswitch_32
    const/16 v5, 0x10

    .line 813
    .line 814
    goto :goto_7

    .line 815
    :pswitch_33
    const/16 v5, 0x8

    .line 816
    .line 817
    goto :goto_7

    .line 818
    :pswitch_34
    const/4 v5, 0x4

    .line 819
    goto :goto_7

    .line 820
    :pswitch_35
    const/4 v5, 0x2

    .line 821
    goto :goto_7

    .line 822
    :pswitch_36
    const/4 v5, 0x1

    .line 823
    :goto_7
    if-ne v5, v10, :cond_19

    .line 824
    .line 825
    const-string v0, "Unknown AV1 level: "

    .line 826
    .line 827
    invoke-static {v0, v3}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 828
    .line 829
    .line 830
    return-object v16

    .line 831
    :cond_19
    new-instance v1, Landroid/util/Pair;

    .line 832
    .line 833
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 834
    .line 835
    .line 836
    move-result-object v0

    .line 837
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 838
    .line 839
    .line 840
    move-result-object v2

    .line 841
    invoke-direct {v1, v0, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 842
    .line 843
    .line 844
    return-object v1

    .line 845
    :catch_1
    const-string v0, "Ignoring malformed AV1 codec string: "

    .line 846
    .line 847
    invoke-static {v7, v0}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 848
    .line 849
    .line 850
    goto/16 :goto_12

    .line 851
    .line 852
    :pswitch_37
    array-length v5, v1

    .line 853
    if-ge v5, v2, :cond_1a

    .line 854
    .line 855
    const-string v0, "Ignoring malformed HEVC codec string: "

    .line 856
    .line 857
    invoke-static {v7, v0}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 858
    .line 859
    .line 860
    return-object v16

    .line 861
    :cond_1a
    aget-object v5, v1, v25

    .line 862
    .line 863
    invoke-virtual {v4, v5}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 864
    .line 865
    .line 866
    move-result-object v4

    .line 867
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->matches()Z

    .line 868
    .line 869
    .line 870
    move-result v5

    .line 871
    if-nez v5, :cond_1b

    .line 872
    .line 873
    const-string v0, "Ignoring malformed HEVC codec string: "

    .line 874
    .line 875
    invoke-static {v7, v0}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 876
    .line 877
    .line 878
    return-object v16

    .line 879
    :cond_1b
    const/4 v5, 0x1

    .line 880
    invoke-virtual {v4, v5}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 881
    .line 882
    .line 883
    move-result-object v4

    .line 884
    const-string v5, "1"

    .line 885
    .line 886
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 887
    .line 888
    .line 889
    move-result v5

    .line 890
    if-eqz v5, :cond_1c

    .line 891
    .line 892
    const/4 v0, 0x1

    .line 893
    goto :goto_8

    .line 894
    :cond_1c
    const-string v5, "2"

    .line 895
    .line 896
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 897
    .line 898
    .line 899
    move-result v5

    .line 900
    if-eqz v5, :cond_21

    .line 901
    .line 902
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/A0;->y:Lcom/google/android/gms/internal/ads/PD;

    .line 903
    .line 904
    if-eqz v0, :cond_1d

    .line 905
    .line 906
    iget v0, v0, Lcom/google/android/gms/internal/ads/PD;->c:I

    .line 907
    .line 908
    if-ne v0, v9, :cond_1d

    .line 909
    .line 910
    const/16 v0, 0x1000

    .line 911
    .line 912
    goto :goto_8

    .line 913
    :cond_1d
    const/4 v0, 0x2

    .line 914
    :goto_8
    aget-object v1, v1, v14

    .line 915
    .line 916
    if-nez v1, :cond_1e

    .line 917
    .line 918
    :goto_9
    move-object/from16 v2, v16

    .line 919
    .line 920
    goto/16 :goto_c

    .line 921
    .line 922
    :cond_1e
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 923
    .line 924
    .line 925
    move-result v4

    .line 926
    sparse-switch v4, :sswitch_data_1

    .line 927
    .line 928
    .line 929
    goto/16 :goto_a

    .line 930
    .line 931
    :sswitch_7
    const-string v3, "L186"

    .line 932
    .line 933
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 934
    .line 935
    .line 936
    move-result v3

    .line 937
    if-eqz v3, :cond_1f

    .line 938
    .line 939
    const/16 v14, 0xc

    .line 940
    .line 941
    goto/16 :goto_b

    .line 942
    .line 943
    :sswitch_8
    const-string v3, "L183"

    .line 944
    .line 945
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 946
    .line 947
    .line 948
    move-result v3

    .line 949
    if-eqz v3, :cond_1f

    .line 950
    .line 951
    const/16 v14, 0xb

    .line 952
    .line 953
    goto/16 :goto_b

    .line 954
    .line 955
    :sswitch_9
    const-string v3, "L180"

    .line 956
    .line 957
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 958
    .line 959
    .line 960
    move-result v3

    .line 961
    if-eqz v3, :cond_1f

    .line 962
    .line 963
    const/16 v14, 0xa

    .line 964
    .line 965
    goto/16 :goto_b

    .line 966
    .line 967
    :sswitch_a
    const-string v3, "L156"

    .line 968
    .line 969
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 970
    .line 971
    .line 972
    move-result v3

    .line 973
    if-eqz v3, :cond_1f

    .line 974
    .line 975
    const/16 v14, 0x9

    .line 976
    .line 977
    goto/16 :goto_b

    .line 978
    .line 979
    :sswitch_b
    const-string v3, "L153"

    .line 980
    .line 981
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 982
    .line 983
    .line 984
    move-result v3

    .line 985
    if-eqz v3, :cond_1f

    .line 986
    .line 987
    const/16 v14, 0x8

    .line 988
    .line 989
    goto/16 :goto_b

    .line 990
    .line 991
    :sswitch_c
    const-string v3, "L150"

    .line 992
    .line 993
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 994
    .line 995
    .line 996
    move-result v3

    .line 997
    if-eqz v3, :cond_1f

    .line 998
    .line 999
    const/4 v14, 0x7

    .line 1000
    goto/16 :goto_b

    .line 1001
    .line 1002
    :sswitch_d
    const-string v3, "L123"

    .line 1003
    .line 1004
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1005
    .line 1006
    .line 1007
    move-result v3

    .line 1008
    if-eqz v3, :cond_1f

    .line 1009
    .line 1010
    const/4 v14, 0x6

    .line 1011
    goto/16 :goto_b

    .line 1012
    .line 1013
    :sswitch_e
    const-string v3, "L120"

    .line 1014
    .line 1015
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1016
    .line 1017
    .line 1018
    move-result v3

    .line 1019
    if-eqz v3, :cond_1f

    .line 1020
    .line 1021
    const/4 v14, 0x5

    .line 1022
    goto/16 :goto_b

    .line 1023
    .line 1024
    :sswitch_f
    const-string v3, "H186"

    .line 1025
    .line 1026
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1027
    .line 1028
    .line 1029
    move-result v3

    .line 1030
    if-eqz v3, :cond_1f

    .line 1031
    .line 1032
    const/16 v14, 0x19

    .line 1033
    .line 1034
    goto/16 :goto_b

    .line 1035
    .line 1036
    :sswitch_10
    const-string v3, "H183"

    .line 1037
    .line 1038
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1039
    .line 1040
    .line 1041
    move-result v3

    .line 1042
    if-eqz v3, :cond_1f

    .line 1043
    .line 1044
    const/16 v14, 0x18

    .line 1045
    .line 1046
    goto/16 :goto_b

    .line 1047
    .line 1048
    :sswitch_11
    const-string v3, "H180"

    .line 1049
    .line 1050
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1051
    .line 1052
    .line 1053
    move-result v3

    .line 1054
    if-eqz v3, :cond_1f

    .line 1055
    .line 1056
    const/16 v14, 0x17

    .line 1057
    .line 1058
    goto/16 :goto_b

    .line 1059
    .line 1060
    :sswitch_12
    const-string v3, "H156"

    .line 1061
    .line 1062
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1063
    .line 1064
    .line 1065
    move-result v3

    .line 1066
    if-eqz v3, :cond_1f

    .line 1067
    .line 1068
    const/16 v14, 0x16

    .line 1069
    .line 1070
    goto/16 :goto_b

    .line 1071
    .line 1072
    :sswitch_13
    const-string v3, "H153"

    .line 1073
    .line 1074
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1075
    .line 1076
    .line 1077
    move-result v3

    .line 1078
    if-eqz v3, :cond_1f

    .line 1079
    .line 1080
    const/16 v14, 0x15

    .line 1081
    .line 1082
    goto/16 :goto_b

    .line 1083
    .line 1084
    :sswitch_14
    const-string v3, "H150"

    .line 1085
    .line 1086
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1087
    .line 1088
    .line 1089
    move-result v3

    .line 1090
    if-eqz v3, :cond_1f

    .line 1091
    .line 1092
    const/16 v14, 0x14

    .line 1093
    .line 1094
    goto/16 :goto_b

    .line 1095
    .line 1096
    :sswitch_15
    const-string v3, "H123"

    .line 1097
    .line 1098
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1099
    .line 1100
    .line 1101
    move-result v3

    .line 1102
    if-eqz v3, :cond_1f

    .line 1103
    .line 1104
    const/16 v14, 0x13

    .line 1105
    .line 1106
    goto/16 :goto_b

    .line 1107
    .line 1108
    :sswitch_16
    const-string v3, "H120"

    .line 1109
    .line 1110
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1111
    .line 1112
    .line 1113
    move-result v3

    .line 1114
    if-eqz v3, :cond_1f

    .line 1115
    .line 1116
    const/16 v14, 0x12

    .line 1117
    .line 1118
    goto/16 :goto_b

    .line 1119
    .line 1120
    :sswitch_17
    const-string v3, "L93"

    .line 1121
    .line 1122
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1123
    .line 1124
    .line 1125
    move-result v3

    .line 1126
    if-eqz v3, :cond_1f

    .line 1127
    .line 1128
    const/4 v14, 0x4

    .line 1129
    goto :goto_b

    .line 1130
    :sswitch_18
    const-string v3, "L90"

    .line 1131
    .line 1132
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1133
    .line 1134
    .line 1135
    move-result v3

    .line 1136
    if-eqz v3, :cond_1f

    .line 1137
    .line 1138
    goto :goto_b

    .line 1139
    :sswitch_19
    const-string v3, "L63"

    .line 1140
    .line 1141
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1142
    .line 1143
    .line 1144
    move-result v3

    .line 1145
    if-eqz v3, :cond_1f

    .line 1146
    .line 1147
    const/4 v14, 0x2

    .line 1148
    goto :goto_b

    .line 1149
    :sswitch_1a
    const-string v3, "L60"

    .line 1150
    .line 1151
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1152
    .line 1153
    .line 1154
    move-result v3

    .line 1155
    if-eqz v3, :cond_1f

    .line 1156
    .line 1157
    const/4 v14, 0x1

    .line 1158
    goto :goto_b

    .line 1159
    :sswitch_1b
    const-string v4, "L30"

    .line 1160
    .line 1161
    invoke-virtual {v1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1162
    .line 1163
    .line 1164
    move-result v4

    .line 1165
    if-eqz v4, :cond_1f

    .line 1166
    .line 1167
    const/4 v14, 0x0

    .line 1168
    goto :goto_b

    .line 1169
    :sswitch_1c
    const-string v3, "H93"

    .line 1170
    .line 1171
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1172
    .line 1173
    .line 1174
    move-result v3

    .line 1175
    if-eqz v3, :cond_1f

    .line 1176
    .line 1177
    const/16 v14, 0x11

    .line 1178
    .line 1179
    goto :goto_b

    .line 1180
    :sswitch_1d
    const-string v3, "H90"

    .line 1181
    .line 1182
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1183
    .line 1184
    .line 1185
    move-result v3

    .line 1186
    if-eqz v3, :cond_1f

    .line 1187
    .line 1188
    const/16 v14, 0x10

    .line 1189
    .line 1190
    goto :goto_b

    .line 1191
    :sswitch_1e
    const-string v3, "H63"

    .line 1192
    .line 1193
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1194
    .line 1195
    .line 1196
    move-result v3

    .line 1197
    if-eqz v3, :cond_1f

    .line 1198
    .line 1199
    const/16 v14, 0xf

    .line 1200
    .line 1201
    goto :goto_b

    .line 1202
    :sswitch_1f
    const-string v3, "H60"

    .line 1203
    .line 1204
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1205
    .line 1206
    .line 1207
    move-result v3

    .line 1208
    if-eqz v3, :cond_1f

    .line 1209
    .line 1210
    const/16 v14, 0xe

    .line 1211
    .line 1212
    goto :goto_b

    .line 1213
    :sswitch_20
    const-string v3, "H30"

    .line 1214
    .line 1215
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1216
    .line 1217
    .line 1218
    move-result v3

    .line 1219
    if-eqz v3, :cond_1f

    .line 1220
    .line 1221
    const/16 v14, 0xd

    .line 1222
    .line 1223
    goto :goto_b

    .line 1224
    :cond_1f
    :goto_a
    const/4 v14, -0x1

    .line 1225
    :goto_b
    packed-switch v14, :pswitch_data_6

    .line 1226
    .line 1227
    .line 1228
    goto/16 :goto_9

    .line 1229
    .line 1230
    :pswitch_38
    const/high16 v2, 0x2000000

    .line 1231
    .line 1232
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1233
    .line 1234
    .line 1235
    move-result-object v2

    .line 1236
    goto/16 :goto_c

    .line 1237
    .line 1238
    :pswitch_39
    const/high16 v2, 0x800000

    .line 1239
    .line 1240
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1241
    .line 1242
    .line 1243
    move-result-object v2

    .line 1244
    goto/16 :goto_c

    .line 1245
    .line 1246
    :pswitch_3a
    const/high16 v2, 0x200000

    .line 1247
    .line 1248
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1249
    .line 1250
    .line 1251
    move-result-object v2

    .line 1252
    goto/16 :goto_c

    .line 1253
    .line 1254
    :pswitch_3b
    const/high16 v2, 0x80000

    .line 1255
    .line 1256
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1257
    .line 1258
    .line 1259
    move-result-object v2

    .line 1260
    goto/16 :goto_c

    .line 1261
    .line 1262
    :pswitch_3c
    const/high16 v2, 0x20000

    .line 1263
    .line 1264
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1265
    .line 1266
    .line 1267
    move-result-object v2

    .line 1268
    goto/16 :goto_c

    .line 1269
    .line 1270
    :pswitch_3d
    invoke-static/range {v30 .. v30}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1271
    .line 1272
    .line 1273
    move-result-object v2

    .line 1274
    goto/16 :goto_c

    .line 1275
    .line 1276
    :pswitch_3e
    invoke-static/range {v29 .. v29}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1277
    .line 1278
    .line 1279
    move-result-object v2

    .line 1280
    goto/16 :goto_c

    .line 1281
    .line 1282
    :pswitch_3f
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1283
    .line 1284
    .line 1285
    move-result-object v2

    .line 1286
    goto/16 :goto_c

    .line 1287
    .line 1288
    :pswitch_40
    invoke-static/range {v21 .. v21}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v2

    .line 1292
    goto/16 :goto_c

    .line 1293
    .line 1294
    :pswitch_41
    invoke-static/range {v19 .. v19}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1295
    .line 1296
    .line 1297
    move-result-object v2

    .line 1298
    goto :goto_c

    .line 1299
    :pswitch_42
    invoke-static/range {v22 .. v22}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1300
    .line 1301
    .line 1302
    move-result-object v2

    .line 1303
    goto :goto_c

    .line 1304
    :pswitch_43
    const/16 v26, 0x8

    .line 1305
    .line 1306
    invoke-static/range {v26 .. v26}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1307
    .line 1308
    .line 1309
    move-result-object v2

    .line 1310
    goto :goto_c

    .line 1311
    :pswitch_44
    const/16 v27, 0x2

    .line 1312
    .line 1313
    invoke-static/range {v27 .. v27}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1314
    .line 1315
    .line 1316
    move-result-object v2

    .line 1317
    goto :goto_c

    .line 1318
    :pswitch_45
    const/high16 v2, 0x1000000

    .line 1319
    .line 1320
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1321
    .line 1322
    .line 1323
    move-result-object v2

    .line 1324
    goto :goto_c

    .line 1325
    :pswitch_46
    const/high16 v2, 0x400000

    .line 1326
    .line 1327
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1328
    .line 1329
    .line 1330
    move-result-object v2

    .line 1331
    goto :goto_c

    .line 1332
    :pswitch_47
    const/high16 v2, 0x100000

    .line 1333
    .line 1334
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1335
    .line 1336
    .line 1337
    move-result-object v2

    .line 1338
    goto :goto_c

    .line 1339
    :pswitch_48
    const/high16 v2, 0x40000

    .line 1340
    .line 1341
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1342
    .line 1343
    .line 1344
    move-result-object v2

    .line 1345
    goto :goto_c

    .line 1346
    :pswitch_49
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1347
    .line 1348
    .line 1349
    move-result-object v2

    .line 1350
    goto :goto_c

    .line 1351
    :pswitch_4a
    invoke-static/range {v28 .. v28}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v2

    .line 1355
    goto :goto_c

    .line 1356
    :pswitch_4b
    invoke-static/range {v24 .. v24}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1357
    .line 1358
    .line 1359
    move-result-object v2

    .line 1360
    goto :goto_c

    .line 1361
    :pswitch_4c
    invoke-static/range {v18 .. v18}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1362
    .line 1363
    .line 1364
    move-result-object v2

    .line 1365
    goto :goto_c

    .line 1366
    :pswitch_4d
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1367
    .line 1368
    .line 1369
    move-result-object v2

    .line 1370
    goto :goto_c

    .line 1371
    :pswitch_4e
    invoke-static/range {v23 .. v23}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1372
    .line 1373
    .line 1374
    move-result-object v2

    .line 1375
    goto :goto_c

    .line 1376
    :pswitch_4f
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1377
    .line 1378
    .line 1379
    move-result-object v2

    .line 1380
    goto :goto_c

    .line 1381
    :pswitch_50
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1382
    .line 1383
    .line 1384
    move-result-object v2

    .line 1385
    goto :goto_c

    .line 1386
    :pswitch_51
    const/16 v25, 0x1

    .line 1387
    .line 1388
    invoke-static/range {v25 .. v25}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1389
    .line 1390
    .line 1391
    move-result-object v2

    .line 1392
    :goto_c
    if-nez v2, :cond_20

    .line 1393
    .line 1394
    const-string v0, "Unknown HEVC level string: "

    .line 1395
    .line 1396
    invoke-static {v1, v0}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 1397
    .line 1398
    .line 1399
    return-object v16

    .line 1400
    :cond_20
    new-instance v1, Landroid/util/Pair;

    .line 1401
    .line 1402
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1403
    .line 1404
    .line 1405
    move-result-object v0

    .line 1406
    invoke-direct {v1, v0, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1407
    .line 1408
    .line 1409
    return-object v1

    .line 1410
    :cond_21
    const-string v0, "Unknown HEVC profile string: "

    .line 1411
    .line 1412
    invoke-static {v4, v0}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 1413
    .line 1414
    .line 1415
    return-object v16

    .line 1416
    :pswitch_52
    array-length v0, v1

    .line 1417
    if-ge v0, v14, :cond_22

    .line 1418
    .line 1419
    const-string v0, "Ignoring malformed VP9 codec string: "

    .line 1420
    .line 1421
    invoke-static {v7, v0}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 1422
    .line 1423
    .line 1424
    return-object v16

    .line 1425
    :cond_22
    const/4 v5, 0x1

    .line 1426
    :try_start_2
    aget-object v0, v1, v5

    .line 1427
    .line 1428
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1429
    .line 1430
    .line 1431
    move-result v0

    .line 1432
    const/4 v6, 0x2

    .line 1433
    aget-object v1, v1, v6

    .line 1434
    .line 1435
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1436
    .line 1437
    .line 1438
    move-result v1
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 1439
    if-eqz v0, :cond_26

    .line 1440
    .line 1441
    if-eq v0, v5, :cond_25

    .line 1442
    .line 1443
    if-eq v0, v6, :cond_24

    .line 1444
    .line 1445
    if-eq v0, v14, :cond_23

    .line 1446
    .line 1447
    const/4 v3, -0x1

    .line 1448
    goto :goto_d

    .line 1449
    :cond_23
    const/16 v3, 0x8

    .line 1450
    .line 1451
    goto :goto_d

    .line 1452
    :cond_24
    const/4 v3, 0x4

    .line 1453
    goto :goto_d

    .line 1454
    :cond_25
    const/4 v3, 0x2

    .line 1455
    goto :goto_d

    .line 1456
    :cond_26
    const/4 v3, 0x1

    .line 1457
    :goto_d
    if-ne v3, v10, :cond_27

    .line 1458
    .line 1459
    const-string v1, "Unknown VP9 profile: "

    .line 1460
    .line 1461
    invoke-static {v1, v0}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 1462
    .line 1463
    .line 1464
    return-object v16

    .line 1465
    :cond_27
    if-eq v1, v13, :cond_31

    .line 1466
    .line 1467
    const/16 v0, 0xb

    .line 1468
    .line 1469
    if-eq v1, v0, :cond_30

    .line 1470
    .line 1471
    if-eq v1, v11, :cond_2f

    .line 1472
    .line 1473
    const/16 v0, 0x15

    .line 1474
    .line 1475
    if-eq v1, v0, :cond_2e

    .line 1476
    .line 1477
    const/16 v0, 0x1e

    .line 1478
    .line 1479
    if-eq v1, v0, :cond_2d

    .line 1480
    .line 1481
    const/16 v0, 0x1f

    .line 1482
    .line 1483
    if-eq v1, v0, :cond_2c

    .line 1484
    .line 1485
    const/16 v0, 0x28

    .line 1486
    .line 1487
    if-eq v1, v0, :cond_2b

    .line 1488
    .line 1489
    const/16 v0, 0x29

    .line 1490
    .line 1491
    if-eq v1, v0, :cond_2a

    .line 1492
    .line 1493
    const/16 v0, 0x32

    .line 1494
    .line 1495
    if-eq v1, v0, :cond_29

    .line 1496
    .line 1497
    const/16 v0, 0x33

    .line 1498
    .line 1499
    if-eq v1, v0, :cond_28

    .line 1500
    .line 1501
    packed-switch v1, :pswitch_data_7

    .line 1502
    .line 1503
    .line 1504
    const/4 v5, -0x1

    .line 1505
    goto :goto_e

    .line 1506
    :pswitch_53
    const/16 v5, 0x2000

    .line 1507
    .line 1508
    goto :goto_e

    .line 1509
    :pswitch_54
    const/16 v5, 0x1000

    .line 1510
    .line 1511
    goto :goto_e

    .line 1512
    :pswitch_55
    const/16 v5, 0x800

    .line 1513
    .line 1514
    goto :goto_e

    .line 1515
    :cond_28
    const/16 v5, 0x200

    .line 1516
    .line 1517
    goto :goto_e

    .line 1518
    :cond_29
    const/16 v5, 0x100

    .line 1519
    .line 1520
    goto :goto_e

    .line 1521
    :cond_2a
    const/16 v5, 0x80

    .line 1522
    .line 1523
    goto :goto_e

    .line 1524
    :cond_2b
    const/16 v5, 0x40

    .line 1525
    .line 1526
    goto :goto_e

    .line 1527
    :cond_2c
    const/16 v5, 0x20

    .line 1528
    .line 1529
    goto :goto_e

    .line 1530
    :cond_2d
    const/16 v5, 0x10

    .line 1531
    .line 1532
    goto :goto_e

    .line 1533
    :cond_2e
    const/16 v5, 0x8

    .line 1534
    .line 1535
    goto :goto_e

    .line 1536
    :cond_2f
    const/4 v5, 0x4

    .line 1537
    goto :goto_e

    .line 1538
    :cond_30
    const/4 v5, 0x2

    .line 1539
    goto :goto_e

    .line 1540
    :cond_31
    const/4 v5, 0x1

    .line 1541
    :goto_e
    if-ne v5, v10, :cond_32

    .line 1542
    .line 1543
    const-string v0, "Unknown VP9 level: "

    .line 1544
    .line 1545
    invoke-static {v0, v1}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 1546
    .line 1547
    .line 1548
    return-object v16

    .line 1549
    :cond_32
    new-instance v0, Landroid/util/Pair;

    .line 1550
    .line 1551
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1552
    .line 1553
    .line 1554
    move-result-object v1

    .line 1555
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1556
    .line 1557
    .line 1558
    move-result-object v2

    .line 1559
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1560
    .line 1561
    .line 1562
    return-object v0

    .line 1563
    :catch_2
    const-string v0, "Ignoring malformed VP9 codec string: "

    .line 1564
    .line 1565
    invoke-static {v7, v0}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 1566
    .line 1567
    .line 1568
    goto/16 :goto_12

    .line 1569
    .line 1570
    :pswitch_56
    array-length v0, v1

    .line 1571
    const-string v4, "Ignoring malformed AVC codec string: "

    .line 1572
    .line 1573
    const/4 v6, 0x2

    .line 1574
    if-ge v0, v6, :cond_33

    .line 1575
    .line 1576
    invoke-static {v7, v4}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 1577
    .line 1578
    .line 1579
    return-object v16

    .line 1580
    :cond_33
    const/16 v25, 0x1

    .line 1581
    .line 1582
    :try_start_3
    aget-object v5, v1, v25

    .line 1583
    .line 1584
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 1585
    .line 1586
    .line 1587
    move-result v5

    .line 1588
    if-ne v5, v9, :cond_34

    .line 1589
    .line 1590
    aget-object v0, v1, v25

    .line 1591
    .line 1592
    invoke-virtual {v0, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1593
    .line 1594
    .line 1595
    move-result-object v0

    .line 1596
    invoke-static {v0, v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 1597
    .line 1598
    .line 1599
    move-result v0

    .line 1600
    aget-object v1, v1, v25

    .line 1601
    .line 1602
    invoke-virtual {v1, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 1603
    .line 1604
    .line 1605
    move-result-object v1

    .line 1606
    invoke-static {v1, v15}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;I)I

    .line 1607
    .line 1608
    .line 1609
    move-result v1

    .line 1610
    const/16 v25, 0x1

    .line 1611
    .line 1612
    const/16 v27, 0x2

    .line 1613
    .line 1614
    goto :goto_f

    .line 1615
    :cond_34
    if-lt v0, v14, :cond_3e

    .line 1616
    .line 1617
    const/16 v25, 0x1

    .line 1618
    .line 1619
    aget-object v0, v1, v25

    .line 1620
    .line 1621
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1622
    .line 1623
    .line 1624
    move-result v0

    .line 1625
    const/16 v27, 0x2

    .line 1626
    .line 1627
    aget-object v1, v1, v27

    .line 1628
    .line 1629
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 1630
    .line 1631
    .line 1632
    move-result v1
    :try_end_3
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_3

    .line 1633
    :goto_f
    const/16 v3, 0x42

    .line 1634
    .line 1635
    if-eq v0, v3, :cond_3b

    .line 1636
    .line 1637
    const/16 v3, 0x4d

    .line 1638
    .line 1639
    if-eq v0, v3, :cond_3a

    .line 1640
    .line 1641
    const/16 v3, 0x58

    .line 1642
    .line 1643
    if-eq v0, v3, :cond_39

    .line 1644
    .line 1645
    const/16 v3, 0x64

    .line 1646
    .line 1647
    if-eq v0, v3, :cond_38

    .line 1648
    .line 1649
    const/16 v3, 0x6e

    .line 1650
    .line 1651
    if-eq v0, v3, :cond_37

    .line 1652
    .line 1653
    const/16 v3, 0x7a

    .line 1654
    .line 1655
    if-eq v0, v3, :cond_36

    .line 1656
    .line 1657
    const/16 v3, 0xf4

    .line 1658
    .line 1659
    if-eq v0, v3, :cond_35

    .line 1660
    .line 1661
    const/4 v5, -0x1

    .line 1662
    goto :goto_10

    .line 1663
    :cond_35
    const/16 v5, 0x40

    .line 1664
    .line 1665
    goto :goto_10

    .line 1666
    :cond_36
    const/16 v5, 0x20

    .line 1667
    .line 1668
    goto :goto_10

    .line 1669
    :cond_37
    const/16 v5, 0x10

    .line 1670
    .line 1671
    goto :goto_10

    .line 1672
    :cond_38
    const/16 v5, 0x8

    .line 1673
    .line 1674
    goto :goto_10

    .line 1675
    :cond_39
    const/4 v5, 0x4

    .line 1676
    goto :goto_10

    .line 1677
    :cond_3a
    const/4 v5, 0x2

    .line 1678
    goto :goto_10

    .line 1679
    :cond_3b
    const/4 v5, 0x1

    .line 1680
    :goto_10
    if-ne v5, v10, :cond_3c

    .line 1681
    .line 1682
    const-string v1, "Unknown AVC profile: "

    .line 1683
    .line 1684
    invoke-static {v1, v0}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 1685
    .line 1686
    .line 1687
    return-object v16

    .line 1688
    :cond_3c
    packed-switch v1, :pswitch_data_8

    .line 1689
    .line 1690
    .line 1691
    packed-switch v1, :pswitch_data_9

    .line 1692
    .line 1693
    .line 1694
    packed-switch v1, :pswitch_data_a

    .line 1695
    .line 1696
    .line 1697
    packed-switch v1, :pswitch_data_b

    .line 1698
    .line 1699
    .line 1700
    packed-switch v1, :pswitch_data_c

    .line 1701
    .line 1702
    .line 1703
    const/4 v2, -0x1

    .line 1704
    goto :goto_11

    .line 1705
    :pswitch_57
    const/high16 v2, 0x10000

    .line 1706
    .line 1707
    goto :goto_11

    .line 1708
    :pswitch_58
    const v2, 0x8000

    .line 1709
    .line 1710
    .line 1711
    goto :goto_11

    .line 1712
    :pswitch_59
    const/16 v2, 0x4000

    .line 1713
    .line 1714
    goto :goto_11

    .line 1715
    :pswitch_5a
    const/16 v2, 0x2000

    .line 1716
    .line 1717
    goto :goto_11

    .line 1718
    :pswitch_5b
    const/16 v2, 0x1000

    .line 1719
    .line 1720
    goto :goto_11

    .line 1721
    :pswitch_5c
    const/16 v2, 0x800

    .line 1722
    .line 1723
    goto :goto_11

    .line 1724
    :pswitch_5d
    const/16 v2, 0x400

    .line 1725
    .line 1726
    goto :goto_11

    .line 1727
    :pswitch_5e
    const/16 v2, 0x200

    .line 1728
    .line 1729
    goto :goto_11

    .line 1730
    :pswitch_5f
    const/16 v2, 0x100

    .line 1731
    .line 1732
    goto :goto_11

    .line 1733
    :pswitch_60
    const/16 v2, 0x80

    .line 1734
    .line 1735
    goto :goto_11

    .line 1736
    :pswitch_61
    const/16 v2, 0x40

    .line 1737
    .line 1738
    goto :goto_11

    .line 1739
    :pswitch_62
    const/16 v2, 0x20

    .line 1740
    .line 1741
    goto :goto_11

    .line 1742
    :pswitch_63
    const/16 v2, 0x10

    .line 1743
    .line 1744
    goto :goto_11

    .line 1745
    :pswitch_64
    const/16 v2, 0x8

    .line 1746
    .line 1747
    goto :goto_11

    .line 1748
    :pswitch_65
    const/4 v2, 0x1

    .line 1749
    :goto_11
    :pswitch_66
    if-ne v2, v10, :cond_3d

    .line 1750
    .line 1751
    const-string v0, "Unknown AVC level: "

    .line 1752
    .line 1753
    invoke-static {v0, v1}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 1754
    .line 1755
    .line 1756
    return-object v16

    .line 1757
    :cond_3d
    new-instance v0, Landroid/util/Pair;

    .line 1758
    .line 1759
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1760
    .line 1761
    .line 1762
    move-result-object v1

    .line 1763
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1764
    .line 1765
    .line 1766
    move-result-object v2

    .line 1767
    invoke-direct {v0, v1, v2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 1768
    .line 1769
    .line 1770
    return-object v0

    .line 1771
    :cond_3e
    :try_start_4
    new-instance v0, Ljava/lang/StringBuilder;

    .line 1772
    .line 1773
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 1774
    .line 1775
    .line 1776
    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 1777
    .line 1778
    .line 1779
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 1780
    .line 1781
    .line 1782
    move-result-object v0

    .line 1783
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/NumberFormatException; {:try_start_4 .. :try_end_4} :catch_3

    .line 1784
    .line 1785
    .line 1786
    return-object v16

    .line 1787
    :catch_3
    invoke-static {v7, v4}, Lk0/a;->u(Ljava/lang/String;Ljava/lang/String;)V

    .line 1788
    .line 1789
    .line 1790
    :cond_3f
    :goto_12
    return-object v16

    .line 1791
    :pswitch_data_0
    .packed-switch 0x600
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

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
    :pswitch_data_1
    .packed-switch 0x601
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
    .end packed-switch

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
    :pswitch_data_2
    .packed-switch 0x61f
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
    .end packed-switch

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
    :sswitch_data_0
    .sparse-switch
        0x2dd8f6 -> :sswitch_6
        0x2ddf23 -> :sswitch_5
        0x2ddf24 -> :sswitch_4
        0x30d038 -> :sswitch_3
        0x310dbc -> :sswitch_2
        0x333790 -> :sswitch_1
        0x374e43 -> :sswitch_0
    .end sparse-switch

    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    :pswitch_data_3
    .packed-switch 0x0
        :pswitch_56
        :pswitch_56
        :pswitch_52
        :pswitch_37
        :pswitch_37
        :pswitch_1e
        :pswitch_17
    .end packed-switch

    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    :pswitch_data_4
    .packed-switch 0x1
        :pswitch_1c
        :pswitch_1b
        :pswitch_1d
        :pswitch_1a
        :pswitch_19
        :pswitch_18
    .end packed-switch

    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    :pswitch_data_5
    .packed-switch 0x0
        :pswitch_36
        :pswitch_35
        :pswitch_34
        :pswitch_33
        :pswitch_32
        :pswitch_31
        :pswitch_30
        :pswitch_2f
        :pswitch_2e
        :pswitch_2d
        :pswitch_2c
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
        :pswitch_21
        :pswitch_20
        :pswitch_1f
    .end packed-switch

    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    :sswitch_data_1
    .sparse-switch
        0x114a5 -> :sswitch_20
        0x11502 -> :sswitch_1f
        0x11505 -> :sswitch_1e
        0x1155f -> :sswitch_1d
        0x11562 -> :sswitch_1c
        0x123a9 -> :sswitch_1b
        0x12406 -> :sswitch_1a
        0x12409 -> :sswitch_19
        0x12463 -> :sswitch_18
        0x12466 -> :sswitch_17
        0x2178e7 -> :sswitch_16
        0x2178ea -> :sswitch_15
        0x217944 -> :sswitch_14
        0x217947 -> :sswitch_13
        0x21794a -> :sswitch_12
        0x2179a1 -> :sswitch_11
        0x2179a4 -> :sswitch_10
        0x2179a7 -> :sswitch_f
        0x234a63 -> :sswitch_e
        0x234a66 -> :sswitch_d
        0x234ac0 -> :sswitch_c
        0x234ac3 -> :sswitch_b
        0x234ac6 -> :sswitch_a
        0x234b1d -> :sswitch_9
        0x234b20 -> :sswitch_8
        0x234b23 -> :sswitch_7
    .end sparse-switch

    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    :pswitch_data_6
    .packed-switch 0x0
        :pswitch_51
        :pswitch_50
        :pswitch_4f
        :pswitch_4e
        :pswitch_4d
        :pswitch_4c
        :pswitch_4b
        :pswitch_4a
        :pswitch_49
        :pswitch_48
        :pswitch_47
        :pswitch_46
        :pswitch_45
        :pswitch_44
        :pswitch_43
        :pswitch_42
        :pswitch_41
        :pswitch_40
        :pswitch_3f
        :pswitch_3e
        :pswitch_3d
        :pswitch_3c
        :pswitch_3b
        :pswitch_3a
        :pswitch_39
        :pswitch_38
    .end packed-switch

    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    :pswitch_data_7
    .packed-switch 0x3c
        :pswitch_55
        :pswitch_54
        :pswitch_53
    .end packed-switch

    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    :pswitch_data_8
    .packed-switch 0xa
        :pswitch_65
        :pswitch_66
        :pswitch_64
        :pswitch_63
    .end packed-switch

    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    :pswitch_data_9
    .packed-switch 0x14
        :pswitch_62
        :pswitch_61
        :pswitch_60
    .end packed-switch

    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    :pswitch_data_a
    .packed-switch 0x1e
        :pswitch_5f
        :pswitch_5e
        :pswitch_5d
    .end packed-switch

    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    :pswitch_data_b
    .packed-switch 0x28
        :pswitch_5c
        :pswitch_5b
        :pswitch_5a
    .end packed-switch

    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    :pswitch_data_c
    .packed-switch 0x32
        :pswitch_59
        :pswitch_58
        :pswitch_57
    .end packed-switch
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    .line 2916
    .line 2917
    .line 2918
    .line 2919
    .line 2920
    .line 2921
    .line 2922
    .line 2923
    .line 2924
    .line 2925
    .line 2926
    .line 2927
    .line 2928
    .line 2929
    .line 2930
    .line 2931
    .line 2932
    .line 2933
    .line 2934
    .line 2935
    .line 2936
    .line 2937
    .line 2938
    .line 2939
    .line 2940
    .line 2941
    .line 2942
    .line 2943
    .line 2944
    .line 2945
    .line 2946
    .line 2947
    .line 2948
    .line 2949
    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    .line 2981
    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    .line 2991
    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
.end method

.method public static b(Lcom/google/android/gms/internal/ads/A0;)Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 2
    .line 3
    const-string v1, "audio/eac3-joc"

    .line 4
    .line 5
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const-string p0, "audio/eac3"

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 15
    .line 16
    const-string v1, "video/dolby-vision"

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_4

    .line 23
    .line 24
    invoke-static {p0}, Lcom/google/android/gms/internal/ads/bF;->a(Lcom/google/android/gms/internal/ads/A0;)Landroid/util/Pair;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    if-eqz p0, :cond_4

    .line 29
    .line 30
    iget-object p0, p0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast p0, Ljava/lang/Integer;

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    const/16 v0, 0x10

    .line 39
    .line 40
    if-eq p0, v0, :cond_3

    .line 41
    .line 42
    const/16 v0, 0x100

    .line 43
    .line 44
    if-ne p0, v0, :cond_1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/16 v0, 0x200

    .line 48
    .line 49
    if-ne p0, v0, :cond_2

    .line 50
    .line 51
    const-string p0, "video/avc"

    .line 52
    .line 53
    return-object p0

    .line 54
    :cond_2
    const/16 v0, 0x400

    .line 55
    .line 56
    if-ne p0, v0, :cond_4

    .line 57
    .line 58
    const-string p0, "video/av01"

    .line 59
    .line 60
    return-object p0

    .line 61
    :cond_3
    :goto_0
    const-string p0, "video/hevc"

    .line 62
    .line 63
    return-object p0

    .line 64
    :cond_4
    const/4 p0, 0x0

    .line 65
    return-object p0
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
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
    .line 108
.end method

.method public static declared-synchronized c(Ljava/lang/String;ZZ)Ljava/util/List;
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const-string v2, "MediaCodecList API didn\'t list secure decoder for: "

    .line 4
    .line 5
    const-class v3, Lcom/google/android/gms/internal/ads/bF;

    .line 6
    .line 7
    monitor-enter v3

    .line 8
    :try_start_0
    new-instance v4, Lcom/google/android/gms/internal/ads/XE;

    .line 9
    .line 10
    invoke-direct {v4, p0, p1, p2}, Lcom/google/android/gms/internal/ads/XE;-><init>(Ljava/lang/String;ZZ)V

    .line 11
    .line 12
    .line 13
    sget-object v5, Lcom/google/android/gms/internal/ads/bF;->b:Ljava/util/HashMap;

    .line 14
    .line 15
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v6

    .line 19
    check-cast v6, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    if-eqz v6, :cond_0

    .line 22
    .line 23
    monitor-exit v3

    .line 24
    return-object v6

    .line 25
    :cond_0
    :try_start_1
    sget v6, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 26
    .line 27
    new-instance v6, LE1/h;

    .line 28
    .line 29
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 30
    .line 31
    .line 32
    if-nez p1, :cond_1

    .line 33
    .line 34
    if-eqz p2, :cond_2

    .line 35
    .line 36
    :cond_1
    const/4 p2, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const/4 p2, 0x0

    .line 39
    :goto_0
    iput p2, v6, LE1/h;->k:I

    .line 40
    .line 41
    invoke-static {v4, v6}, Lcom/google/android/gms/internal/ads/bF;->e(Lcom/google/android/gms/internal/ads/XE;Lcom/google/android/gms/internal/ads/ZE;)Ljava/util/ArrayList;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    sget p1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 54
    .line 55
    const/16 v6, 0x17

    .line 56
    .line 57
    if-gt p1, v6, :cond_3

    .line 58
    .line 59
    new-instance p1, Lcom/google/android/gms/internal/ads/cE;

    .line 60
    .line 61
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 62
    .line 63
    .line 64
    invoke-static {v4, p1}, Lcom/google/android/gms/internal/ads/bF;->e(Lcom/google/android/gms/internal/ads/XE;Lcom/google/android/gms/internal/ads/ZE;)Ljava/util/ArrayList;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_3

    .line 73
    .line 74
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Lcom/google/android/gms/internal/ads/OE;

    .line 79
    .line 80
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/OE;->a:Ljava/lang/String;

    .line 81
    .line 82
    new-instance v6, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v6, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    const-string v2, ". Assuming: "

    .line 91
    .line 92
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 93
    .line 94
    .line 95
    invoke-virtual {v6, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 96
    .line 97
    .line 98
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V

    .line 103
    .line 104
    .line 105
    goto :goto_1

    .line 106
    :catchall_0
    move-exception v0

    .line 107
    move-object p0, v0

    .line 108
    goto/16 :goto_2

    .line 109
    .line 110
    :cond_3
    :goto_1
    const-string p1, "audio/raw"

    .line 111
    .line 112
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result p0

    .line 116
    if-eqz p0, :cond_5

    .line 117
    .line 118
    sget p0, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 119
    .line 120
    const/16 p1, 0x1a

    .line 121
    .line 122
    if-ge p0, p1, :cond_4

    .line 123
    .line 124
    sget-object p0, Lcom/google/android/gms/internal/ads/sp;->b:Ljava/lang/String;

    .line 125
    .line 126
    const-string p1, "R9"

    .line 127
    .line 128
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result p0

    .line 132
    if-eqz p0, :cond_4

    .line 133
    .line 134
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 135
    .line 136
    .line 137
    move-result p0

    .line 138
    if-ne p0, v1, :cond_4

    .line 139
    .line 140
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object p0

    .line 144
    check-cast p0, Lcom/google/android/gms/internal/ads/OE;

    .line 145
    .line 146
    iget-object p0, p0, Lcom/google/android/gms/internal/ads/OE;->a:Ljava/lang/String;

    .line 147
    .line 148
    const-string p1, "OMX.MTK.AUDIO.DECODER.RAW"

    .line 149
    .line 150
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result p0

    .line 154
    if-eqz p0, :cond_4

    .line 155
    .line 156
    const-string v6, "OMX.google.raw.decoder"

    .line 157
    .line 158
    const-string v7, "audio/raw"

    .line 159
    .line 160
    const-string v8, "audio/raw"

    .line 161
    .line 162
    const/4 v9, 0x0

    .line 163
    const/4 v10, 0x0

    .line 164
    const/4 v11, 0x0

    .line 165
    invoke-static/range {v6 .. v11}, Lcom/google/android/gms/internal/ads/OE;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZ)Lcom/google/android/gms/internal/ads/OE;

    .line 166
    .line 167
    .line 168
    move-result-object p0

    .line 169
    invoke-interface {p2, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    :cond_4
    new-instance p0, Lcom/google/android/gms/internal/ads/cE;

    .line 173
    .line 174
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 175
    .line 176
    .line 177
    new-instance p1, Lcom/google/android/gms/internal/ads/WE;

    .line 178
    .line 179
    invoke-direct {p1, p0}, Lcom/google/android/gms/internal/ads/WE;-><init>(Lcom/google/android/gms/internal/ads/aF;)V

    .line 180
    .line 181
    .line 182
    invoke-static {p2, p1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 183
    .line 184
    .line 185
    :cond_5
    sget p0, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 186
    .line 187
    const/16 p1, 0x20

    .line 188
    .line 189
    if-ge p0, p1, :cond_6

    .line 190
    .line 191
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 192
    .line 193
    .line 194
    move-result p0

    .line 195
    if-le p0, v1, :cond_6

    .line 196
    .line 197
    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 198
    .line 199
    .line 200
    move-result-object p0

    .line 201
    check-cast p0, Lcom/google/android/gms/internal/ads/OE;

    .line 202
    .line 203
    iget-object p0, p0, Lcom/google/android/gms/internal/ads/OE;->a:Ljava/lang/String;

    .line 204
    .line 205
    const-string p1, "OMX.qti.audio.decoder.flac"

    .line 206
    .line 207
    invoke-virtual {p1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result p0

    .line 211
    if-eqz p0, :cond_6

    .line 212
    .line 213
    invoke-interface {p2, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    move-result-object p0

    .line 217
    check-cast p0, Lcom/google/android/gms/internal/ads/OE;

    .line 218
    .line 219
    invoke-interface {p2, p0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 220
    .line 221
    .line 222
    :cond_6
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/ru;->m(Ljava/util/Collection;)Lcom/google/android/gms/internal/ads/ru;

    .line 223
    .line 224
    .line 225
    move-result-object p0

    .line 226
    invoke-virtual {v5, v4, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 227
    .line 228
    .line 229
    monitor-exit v3

    .line 230
    return-object p0

    .line 231
    :goto_2
    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 232
    throw p0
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
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
    .line 531
    .line 532
    .line 533
    .line 534
    .line 535
    .line 536
    .line 537
    .line 538
    .line 539
    .line 540
    .line 541
    .line 542
    .line 543
    .line 544
    .line 545
    .line 546
    .line 547
    .line 548
    .line 549
    .line 550
    .line 551
    .line 552
    .line 553
    .line 554
    .line 555
    .line 556
    .line 557
    .line 558
    .line 559
    .line 560
    .line 561
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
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
.end method

.method public static d(Lcom/google/android/gms/internal/ads/A0;ZZ)Lcom/google/android/gms/internal/ads/Iu;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Lcom/google/android/gms/internal/ads/bF;->c(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0}, Lcom/google/android/gms/internal/ads/bF;->b(Lcom/google/android/gms/internal/ads/A0;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    if-nez p0, :cond_0

    .line 12
    .line 13
    sget-object p0, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-static {p0, p1, p2}, Lcom/google/android/gms/internal/ads/bF;->c(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    new-instance p1, Lcom/google/android/gms/internal/ads/ou;

    .line 21
    .line 22
    const/4 p2, 0x4

    .line 23
    invoke-direct {p1, p2}, Lcom/google/android/gms/internal/ads/lu;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p1, v0}, Lcom/google/android/gms/internal/ads/lu;->c(Ljava/lang/Iterable;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p1, p0}, Lcom/google/android/gms/internal/ads/lu;->c(Ljava/lang/Iterable;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/ou;->f()Lcom/google/android/gms/internal/ads/Iu;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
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
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method

.method public static e(Lcom/google/android/gms/internal/ads/XE;Lcom/google/android/gms/internal/ads/ZE;)Ljava/util/ArrayList;
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    const-string v3, "secure-playback"

    .line 6
    .line 7
    const-string v4, "tunneled-playback"

    .line 8
    .line 9
    :try_start_0
    new-instance v5, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 12
    .line 13
    .line 14
    iget-object v7, v1, Lcom/google/android/gms/internal/ads/XE;->a:Ljava/lang/String;

    .line 15
    .line 16
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/ZE;->b()I

    .line 17
    .line 18
    .line 19
    move-result v12

    .line 20
    invoke-interface {v2}, Lcom/google/android/gms/internal/ads/ZE;->a()Z

    .line 21
    .line 22
    .line 23
    move-result v13

    .line 24
    const/4 v15, 0x0

    .line 25
    :goto_0
    if-ge v15, v12, :cond_1a

    .line 26
    .line 27
    invoke-interface {v2, v15}, Lcom/google/android/gms/internal/ads/ZE;->v(I)Landroid/media/MediaCodecInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sget v6, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 32
    .line 33
    const/16 v8, 0x1d

    .line 34
    .line 35
    if-lt v6, v8, :cond_1

    .line 36
    .line 37
    invoke-static {v0}, La5/a;->u(Landroid/media/MediaCodecInfo;)Z

    .line 38
    .line 39
    .line 40
    move-result v9

    .line 41
    if-eqz v9, :cond_1

    .line 42
    .line 43
    :cond_0
    move-object/from16 v16, v4

    .line 44
    .line 45
    goto/16 :goto_9

    .line 46
    .line 47
    :cond_1
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo;->getName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo;->isEncoder()Z

    .line 52
    .line 53
    .line 54
    move-result v10
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    .line 55
    if-nez v10, :cond_0

    .line 56
    .line 57
    const-string v10, ".secure"

    .line 58
    .line 59
    if-nez v13, :cond_2

    .line 60
    .line 61
    :try_start_1
    invoke-virtual {v9, v10}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v11

    .line 65
    if-nez v11, :cond_0

    .line 66
    .line 67
    :cond_2
    const/16 v11, 0x18

    .line 68
    .line 69
    if-ge v6, v11, :cond_4

    .line 70
    .line 71
    const-string v11, "OMX.SEC.aac.dec"

    .line 72
    .line 73
    invoke-virtual {v11, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v11

    .line 77
    if-nez v11, :cond_3

    .line 78
    .line 79
    const-string v11, "OMX.Exynos.AAC.Decoder"

    .line 80
    .line 81
    invoke-virtual {v11, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v11

    .line 85
    if-eqz v11, :cond_4

    .line 86
    .line 87
    :cond_3
    const-string v11, "samsung"

    .line 88
    .line 89
    sget-object v14, Lcom/google/android/gms/internal/ads/sp;->c:Ljava/lang/String;

    .line 90
    .line 91
    invoke-virtual {v11, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v11

    .line 95
    if-eqz v11, :cond_4

    .line 96
    .line 97
    sget-object v11, Lcom/google/android/gms/internal/ads/sp;->b:Ljava/lang/String;

    .line 98
    .line 99
    const-string v14, "zeroflte"

    .line 100
    .line 101
    invoke-virtual {v11, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 102
    .line 103
    .line 104
    move-result v14

    .line 105
    if-nez v14, :cond_0

    .line 106
    .line 107
    const-string v14, "zerolte"

    .line 108
    .line 109
    invoke-virtual {v11, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 110
    .line 111
    .line 112
    move-result v14

    .line 113
    if-nez v14, :cond_0

    .line 114
    .line 115
    const-string v14, "zenlte"

    .line 116
    .line 117
    invoke-virtual {v11, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 118
    .line 119
    .line 120
    move-result v14

    .line 121
    if-nez v14, :cond_0

    .line 122
    .line 123
    const-string v14, "SC-05G"

    .line 124
    .line 125
    invoke-virtual {v14, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v14

    .line 129
    if-nez v14, :cond_0

    .line 130
    .line 131
    const-string v14, "marinelteatt"

    .line 132
    .line 133
    invoke-virtual {v14, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v14

    .line 137
    if-nez v14, :cond_0

    .line 138
    .line 139
    const-string v14, "404SC"

    .line 140
    .line 141
    invoke-virtual {v14, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 142
    .line 143
    .line 144
    move-result v14

    .line 145
    if-nez v14, :cond_0

    .line 146
    .line 147
    const-string v14, "SC-04G"

    .line 148
    .line 149
    invoke-virtual {v14, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result v14

    .line 153
    if-nez v14, :cond_0

    .line 154
    .line 155
    const-string v14, "SCV31"

    .line 156
    .line 157
    invoke-virtual {v14, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 158
    .line 159
    .line 160
    move-result v11

    .line 161
    if-nez v11, :cond_0

    .line 162
    .line 163
    :cond_4
    const/16 v14, 0x17

    .line 164
    .line 165
    if-gt v6, v14, :cond_5

    .line 166
    .line 167
    const-string v6, "audio/eac3-joc"

    .line 168
    .line 169
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    move-result v6

    .line 173
    if-eqz v6, :cond_5

    .line 174
    .line 175
    const-string v6, "OMX.MTK.AUDIO.DECODER.DSPAC3"

    .line 176
    .line 177
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    if-nez v6, :cond_0

    .line 182
    .line 183
    :cond_5
    invoke-virtual {v0}, Landroid/media/MediaCodecInfo;->getSupportedTypes()[Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v6

    .line 187
    array-length v11, v6

    .line 188
    const/4 v14, 0x0

    .line 189
    :goto_1
    if-ge v14, v11, :cond_7

    .line 190
    .line 191
    aget-object v8, v6, v14

    .line 192
    .line 193
    invoke-virtual {v8, v7}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 194
    .line 195
    .line 196
    move-result v16

    .line 197
    if-eqz v16, :cond_6

    .line 198
    .line 199
    goto :goto_2

    .line 200
    :cond_6
    add-int/lit8 v14, v14, 0x1

    .line 201
    .line 202
    const/16 v8, 0x1d

    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_7
    const-string v6, "video/dolby-vision"

    .line 206
    .line 207
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    move-result v6

    .line 211
    const/4 v8, 0x0

    .line 212
    if-eqz v6, :cond_a

    .line 213
    .line 214
    const-string v6, "OMX.MS.HEVCDV.Decoder"

    .line 215
    .line 216
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 217
    .line 218
    .line 219
    move-result v6

    .line 220
    if-eqz v6, :cond_8

    .line 221
    .line 222
    const-string v8, "video/hevcdv"

    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_8
    const-string v6, "OMX.RTK.video.decoder"

    .line 226
    .line 227
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 228
    .line 229
    .line 230
    move-result v6

    .line 231
    if-nez v6, :cond_9

    .line 232
    .line 233
    const-string v6, "OMX.realtek.video.decoder.tunneled"

    .line 234
    .line 235
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    move-result v6

    .line 239
    if-eqz v6, :cond_d

    .line 240
    .line 241
    :cond_9
    const-string v8, "video/dv_hevc"

    .line 242
    .line 243
    goto :goto_2

    .line 244
    :cond_a
    const-string v6, "audio/alac"

    .line 245
    .line 246
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v6

    .line 250
    if-eqz v6, :cond_b

    .line 251
    .line 252
    const-string v6, "OMX.lge.alac.decoder"

    .line 253
    .line 254
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 255
    .line 256
    .line 257
    move-result v6

    .line 258
    if-eqz v6, :cond_b

    .line 259
    .line 260
    const-string v8, "audio/x-lg-alac"

    .line 261
    .line 262
    goto :goto_2

    .line 263
    :cond_b
    const-string v6, "audio/flac"

    .line 264
    .line 265
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 266
    .line 267
    .line 268
    move-result v6

    .line 269
    if-eqz v6, :cond_c

    .line 270
    .line 271
    const-string v6, "OMX.lge.flac.decoder"

    .line 272
    .line 273
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 274
    .line 275
    .line 276
    move-result v6

    .line 277
    if-eqz v6, :cond_c

    .line 278
    .line 279
    const-string v8, "audio/x-lg-flac"

    .line 280
    .line 281
    goto :goto_2

    .line 282
    :cond_c
    const-string v6, "audio/ac3"

    .line 283
    .line 284
    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    move-result v6

    .line 288
    if-eqz v6, :cond_d

    .line 289
    .line 290
    const-string v6, "OMX.lge.ac3.decoder"

    .line 291
    .line 292
    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v6

    .line 296
    if-eqz v6, :cond_d

    .line 297
    .line 298
    const-string v8, "audio/lg-ac3"
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    .line 299
    .line 300
    :cond_d
    :goto_2
    if-eqz v8, :cond_0

    .line 301
    .line 302
    move-object v6, v9

    .line 303
    :try_start_2
    invoke-virtual {v0, v8}, Landroid/media/MediaCodecInfo;->getCapabilitiesForType(Ljava/lang/String;)Landroid/media/MediaCodecInfo$CodecCapabilities;

    .line 304
    .line 305
    .line 306
    move-result-object v9

    .line 307
    invoke-interface {v2, v4, v8, v9}, Lcom/google/android/gms/internal/ads/ZE;->c(Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;)Z

    .line 308
    .line 309
    .line 310
    move-result v11

    .line 311
    invoke-interface {v2, v4, v9}, Lcom/google/android/gms/internal/ads/ZE;->d(Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;)Z

    .line 312
    .line 313
    .line 314
    move-result v14
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 315
    move-object/from16 v16, v4

    .line 316
    .line 317
    :try_start_3
    iget-boolean v4, v1, Lcom/google/android/gms/internal/ads/XE;->c:Z

    .line 318
    .line 319
    if-nez v4, :cond_e

    .line 320
    .line 321
    if-nez v14, :cond_19

    .line 322
    .line 323
    goto :goto_3

    .line 324
    :cond_e
    if-nez v11, :cond_f

    .line 325
    .line 326
    goto/16 :goto_9

    .line 327
    .line 328
    :cond_f
    :goto_3
    invoke-interface {v2, v3, v8, v9}, Lcom/google/android/gms/internal/ads/ZE;->c(Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;)Z

    .line 329
    .line 330
    .line 331
    move-result v4

    .line 332
    invoke-interface {v2, v3, v9}, Lcom/google/android/gms/internal/ads/ZE;->d(Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;)Z

    .line 333
    .line 334
    .line 335
    move-result v11
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 336
    iget-boolean v14, v1, Lcom/google/android/gms/internal/ads/XE;->b:Z

    .line 337
    .line 338
    if-nez v14, :cond_10

    .line 339
    .line 340
    if-nez v11, :cond_19

    .line 341
    .line 342
    goto :goto_4

    .line 343
    :cond_10
    if-eqz v4, :cond_19

    .line 344
    .line 345
    const/4 v4, 0x1

    .line 346
    :goto_4
    :try_start_4
    sget v11, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 347
    .line 348
    const/16 v1, 0x1d

    .line 349
    .line 350
    if-lt v11, v1, :cond_11

    .line 351
    .line 352
    invoke-static {v0}, La5/a;->y(Landroid/media/MediaCodecInfo;)Z

    .line 353
    .line 354
    .line 355
    move-result v1

    .line 356
    move-object/from16 v18, v10

    .line 357
    .line 358
    move v10, v1

    .line 359
    move-object/from16 v1, v18

    .line 360
    .line 361
    goto :goto_6

    .line 362
    :catch_0
    move-exception v0

    .line 363
    :goto_5
    move-object v14, v6

    .line 364
    goto/16 :goto_8

    .line 365
    .line 366
    :cond_11
    invoke-static {v0, v7}, Lcom/google/android/gms/internal/ads/bF;->f(Landroid/media/MediaCodecInfo;Ljava/lang/String;)Z

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    if-nez v1, :cond_12

    .line 371
    .line 372
    move-object v1, v10

    .line 373
    const/4 v10, 0x1

    .line 374
    goto :goto_6

    .line 375
    :cond_12
    move-object v1, v10

    .line 376
    const/4 v10, 0x0

    .line 377
    :goto_6
    invoke-static {v0, v7}, Lcom/google/android/gms/internal/ads/bF;->f(Landroid/media/MediaCodecInfo;Ljava/lang/String;)Z

    .line 378
    .line 379
    .line 380
    move-object/from16 v17, v0

    .line 381
    .line 382
    const/16 v0, 0x1d

    .line 383
    .line 384
    if-lt v11, v0, :cond_13

    .line 385
    .line 386
    invoke-static/range {v17 .. v17}, La5/a;->A(Landroid/media/MediaCodecInfo;)Z

    .line 387
    .line 388
    .line 389
    goto :goto_7

    .line 390
    :cond_13
    invoke-virtual/range {v17 .. v17}, Landroid/media/MediaCodecInfo;->getName()Ljava/lang/String;

    .line 391
    .line 392
    .line 393
    move-result-object v0

    .line 394
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/L;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 395
    .line 396
    .line 397
    move-result-object v0

    .line 398
    const-string v11, "omx.google."

    .line 399
    .line 400
    invoke-virtual {v0, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 401
    .line 402
    .line 403
    move-result v11

    .line 404
    if-nez v11, :cond_14

    .line 405
    .line 406
    const-string v11, "c2.android."

    .line 407
    .line 408
    invoke-virtual {v0, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 409
    .line 410
    .line 411
    move-result v11

    .line 412
    if-nez v11, :cond_14

    .line 413
    .line 414
    const-string v11, "c2.google."

    .line 415
    .line 416
    invoke-virtual {v0, v11}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 417
    .line 418
    .line 419
    :cond_14
    :goto_7
    if-eqz v13, :cond_15

    .line 420
    .line 421
    if-eq v14, v4, :cond_16

    .line 422
    .line 423
    :cond_15
    if-nez v13, :cond_17

    .line 424
    .line 425
    if-nez v14, :cond_17

    .line 426
    .line 427
    :cond_16
    const/4 v11, 0x0

    .line 428
    invoke-static/range {v6 .. v11}, Lcom/google/android/gms/internal/ads/OE;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZ)Lcom/google/android/gms/internal/ads/OE;

    .line 429
    .line 430
    .line 431
    move-result-object v0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 432
    move-object v14, v6

    .line 433
    :try_start_5
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 434
    .line 435
    .line 436
    goto :goto_9

    .line 437
    :catch_1
    move-exception v0

    .line 438
    goto :goto_8

    .line 439
    :cond_17
    move-object v14, v6

    .line 440
    if-nez v13, :cond_19

    .line 441
    .line 442
    if-eqz v4, :cond_19

    .line 443
    .line 444
    new-instance v0, Ljava/lang/StringBuilder;

    .line 445
    .line 446
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 447
    .line 448
    .line 449
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 453
    .line 454
    .line 455
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 456
    .line 457
    .line 458
    move-result-object v6

    .line 459
    const/4 v11, 0x1

    .line 460
    invoke-static/range {v6 .. v11}, Lcom/google/android/gms/internal/ads/OE;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;ZZ)Lcom/google/android/gms/internal/ads/OE;

    .line 461
    .line 462
    .line 463
    move-result-object v0

    .line 464
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 465
    .line 466
    .line 467
    goto :goto_a

    .line 468
    :catch_2
    move-exception v0

    .line 469
    move-object/from16 v16, v4

    .line 470
    .line 471
    goto :goto_5

    .line 472
    :goto_8
    :try_start_6
    sget v1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 473
    .line 474
    const/16 v4, 0x17

    .line 475
    .line 476
    if-gt v1, v4, :cond_18

    .line 477
    .line 478
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 479
    .line 480
    .line 481
    move-result v1

    .line 482
    if-nez v1, :cond_18

    .line 483
    .line 484
    new-instance v0, Ljava/lang/StringBuilder;

    .line 485
    .line 486
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 487
    .line 488
    .line 489
    const-string v1, "Skipping codec "

    .line 490
    .line 491
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 492
    .line 493
    .line 494
    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 495
    .line 496
    .line 497
    const-string v1, " (failed to query capabilities)"

    .line 498
    .line 499
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/jb;->p(Ljava/lang/String;)V

    .line 507
    .line 508
    .line 509
    goto :goto_9

    .line 510
    :cond_18
    new-instance v1, Ljava/lang/StringBuilder;

    .line 511
    .line 512
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 513
    .line 514
    .line 515
    const-string v2, "Failed to query codec "

    .line 516
    .line 517
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 518
    .line 519
    .line 520
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 521
    .line 522
    .line 523
    const-string v2, " ("

    .line 524
    .line 525
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 526
    .line 527
    .line 528
    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    const-string v2, ")"

    .line 532
    .line 533
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 534
    .line 535
    .line 536
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v1

    .line 540
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/jb;->p(Ljava/lang/String;)V

    .line 541
    .line 542
    .line 543
    throw v0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    .line 544
    :cond_19
    :goto_9
    add-int/lit8 v15, v15, 0x1

    .line 545
    .line 546
    move-object/from16 v1, p0

    .line 547
    .line 548
    move-object/from16 v4, v16

    .line 549
    .line 550
    goto/16 :goto_0

    .line 551
    .line 552
    :cond_1a
    :goto_a
    return-object v5

    .line 553
    :catch_3
    move-exception v0

    .line 554
    new-instance v1, Lcom/google/android/gms/internal/ads/YE;

    .line 555
    .line 556
    const-string v2, "Failed to query underlying media codecs"

    .line 557
    .line 558
    invoke-direct {v1, v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 559
    .line 560
    .line 561
    throw v1
    .line 562
    .line 563
    .line 564
    .line 565
    .line 566
    .line 567
    .line 568
    .line 569
    .line 570
    .line 571
    .line 572
    .line 573
    .line 574
    .line 575
    .line 576
    .line 577
    .line 578
    .line 579
    .line 580
    .line 581
    .line 582
    .line 583
    .line 584
    .line 585
    .line 586
    .line 587
    .line 588
    .line 589
    .line 590
    .line 591
    .line 592
    .line 593
    .line 594
    .line 595
    .line 596
    .line 597
    .line 598
    .line 599
    .line 600
    .line 601
    .line 602
    .line 603
    .line 604
    .line 605
    .line 606
    .line 607
    .line 608
    .line 609
    .line 610
    .line 611
    .line 612
    .line 613
    .line 614
    .line 615
    .line 616
    .line 617
    .line 618
    .line 619
    .line 620
    .line 621
    .line 622
    .line 623
    .line 624
    .line 625
    .line 626
    .line 627
    .line 628
    .line 629
    .line 630
    .line 631
    .line 632
    .line 633
    .line 634
    .line 635
    .line 636
    .line 637
    .line 638
    .line 639
    .line 640
    .line 641
    .line 642
    .line 643
    .line 644
    .line 645
    .line 646
    .line 647
    .line 648
    .line 649
    .line 650
    .line 651
    .line 652
    .line 653
    .line 654
    .line 655
    .line 656
    .line 657
    .line 658
    .line 659
    .line 660
    .line 661
    .line 662
    .line 663
    .line 664
    .line 665
    .line 666
    .line 667
    .line 668
    .line 669
    .line 670
    .line 671
    .line 672
    .line 673
    .line 674
    .line 675
    .line 676
    .line 677
    .line 678
    .line 679
    .line 680
    .line 681
    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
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
.end method

.method public static f(Landroid/media/MediaCodecInfo;Ljava/lang/String;)Z
    .locals 2

    .line 1
    sget v0, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 2
    .line 3
    const/16 v1, 0x1d

    .line 4
    .line 5
    if-lt v0, v1, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, La5/a;->C(Landroid/media/MediaCodecInfo;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    const-string v0, "audio"

    .line 13
    .line 14
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/ha;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_1

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_1
    invoke-virtual {p0}, Landroid/media/MediaCodecInfo;->getName()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    invoke-static {p0}, Lcom/google/android/gms/internal/ads/L;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    const-string p1, "arc."

    .line 34
    .line 35
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    if-eqz p1, :cond_2

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const-string p1, "omx.google."

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_5

    .line 49
    .line 50
    const-string p1, "omx.ffmpeg."

    .line 51
    .line 52
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_5

    .line 57
    .line 58
    const-string p1, "omx.sec."

    .line 59
    .line 60
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    const-string p1, ".sw."

    .line 67
    .line 68
    invoke-virtual {p0, p1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 69
    .line 70
    .line 71
    move-result p1

    .line 72
    if-nez p1, :cond_5

    .line 73
    .line 74
    :cond_3
    const-string p1, "omx.qcom.video.decoder.hevcswvdec"

    .line 75
    .line 76
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    .line 78
    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_5

    .line 81
    .line 82
    const-string p1, "c2.android."

    .line 83
    .line 84
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    if-nez p1, :cond_5

    .line 89
    .line 90
    const-string p1, "c2.google."

    .line 91
    .line 92
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-nez p1, :cond_5

    .line 97
    .line 98
    const-string p1, "omx."

    .line 99
    .line 100
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 101
    .line 102
    .line 103
    move-result p1

    .line 104
    if-nez p1, :cond_4

    .line 105
    .line 106
    const-string p1, "c2."

    .line 107
    .line 108
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 109
    .line 110
    .line 111
    move-result p0

    .line 112
    if-nez p0, :cond_4

    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_4
    :goto_0
    const/4 p0, 0x0

    .line 116
    return p0

    .line 117
    :cond_5
    :goto_1
    const/4 p0, 0x1

    .line 118
    return p0
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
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
.end method
