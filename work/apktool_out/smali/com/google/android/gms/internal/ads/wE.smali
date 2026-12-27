.class public final Lcom/google/android/gms/internal/ads/wE;
.super Lcom/google/android/gms/internal/ads/VE;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/jD;


# instance fields
.field public final G0:Landroid/content/Context;

.field public final H0:Lcom/google/android/gms/internal/ads/p;

.field public final I0:Lcom/google/android/gms/internal/ads/uE;

.field public J0:I

.field public K0:Z

.field public L0:Z

.field public M0:Lcom/google/android/gms/internal/ads/A0;

.field public N0:Lcom/google/android/gms/internal/ads/A0;

.field public O0:J

.field public P0:Z

.field public Q0:Z

.field public R0:Z

.field public S0:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/an;Landroid/os/Handler;Lcom/google/android/gms/internal/ads/WC;Lcom/google/android/gms/internal/ads/uE;)V
    .locals 2

    .line 1
    const v0, 0x472c4400    # 44100.0f

    .line 2
    .line 3
    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-direct {p0, v1, p2, v0}, Lcom/google/android/gms/internal/ads/VE;-><init>(ILcom/google/android/gms/internal/ads/an;F)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/wE;->G0:Landroid/content/Context;

    .line 13
    .line 14
    iput-object p5, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 15
    .line 16
    const/16 p1, -0x3e8

    .line 17
    .line 18
    iput p1, p0, Lcom/google/android/gms/internal/ads/wE;->S0:I

    .line 19
    .line 20
    new-instance p1, Lcom/google/android/gms/internal/ads/p;

    .line 21
    .line 22
    invoke-direct {p1, p3, p4}, Lcom/google/android/gms/internal/ads/p;-><init>(Landroid/os/Handler;Lcom/google/android/gms/internal/ads/WC;)V

    .line 23
    .line 24
    .line 25
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/wE;->H0:Lcom/google/android/gms/internal/ads/p;

    .line 26
    .line 27
    new-instance p1, Lcom/google/android/gms/internal/ads/pt;

    .line 28
    .line 29
    const/16 p2, 0x10

    .line 30
    .line 31
    invoke-direct {p1, p2, p0}, Lcom/google/android/gms/internal/ads/pt;-><init>(ILjava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    iput-object p1, p5, Lcom/google/android/gms/internal/ads/uE;->m:Lcom/google/android/gms/internal/ads/pt;

    .line 35
    .line 36
    return-void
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
.end method


# virtual methods
.method public final J(Lcom/google/android/gms/internal/ads/q;Lcom/google/android/gms/internal/ads/A0;)I
    .locals 16

    .line 1
    move-object/from16 v0, p2

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 5
    .line 6
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/ha;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v2

    .line 10
    const-string v3, "audio"

    .line 11
    .line 12
    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const/16 v4, 0x80

    .line 17
    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    return v4

    .line 21
    :cond_0
    sget v2, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 22
    .line 23
    const/4 v2, 0x0

    .line 24
    iget v5, v0, Lcom/google/android/gms/internal/ads/A0;->G:I

    .line 25
    .line 26
    if-eqz v5, :cond_1

    .line 27
    .line 28
    const/4 v6, 0x0

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v6, 0x1

    .line 31
    :goto_0
    const-string v8, "audio/raw"

    .line 32
    .line 33
    iget-object v9, v0, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 34
    .line 35
    move-object/from16 v10, p0

    .line 36
    .line 37
    iget-object v11, v10, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 38
    .line 39
    iget v12, v0, Lcom/google/android/gms/internal/ads/A0;->z:I

    .line 40
    .line 41
    iget v13, v0, Lcom/google/android/gms/internal/ads/A0;->A:I

    .line 42
    .line 43
    if-eqz v6, :cond_3

    .line 44
    .line 45
    if-eqz v5, :cond_4

    .line 46
    .line 47
    invoke-static {v8, v2, v2}, Lcom/google/android/gms/internal/ads/bF;->c(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 48
    .line 49
    .line 50
    move-result-object v5

    .line 51
    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    .line 52
    .line 53
    .line 54
    move-result v14

    .line 55
    if-eqz v14, :cond_2

    .line 56
    .line 57
    const/4 v5, 0x0

    .line 58
    goto :goto_1

    .line 59
    :cond_2
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    check-cast v5, Lcom/google/android/gms/internal/ads/OE;

    .line 64
    .line 65
    :goto_1
    if-eqz v5, :cond_3

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_3
    const/4 v5, 0x0

    .line 69
    goto/16 :goto_b

    .line 70
    .line 71
    :cond_4
    :goto_2
    iget-boolean v5, v11, Lcom/google/android/gms/internal/ads/uE;->T:Z

    .line 72
    .line 73
    if-eqz v5, :cond_5

    .line 74
    .line 75
    sget-object v3, Lcom/google/android/gms/internal/ads/ZD;->d:Lcom/google/android/gms/internal/ads/ZD;

    .line 76
    .line 77
    goto/16 :goto_8

    .line 78
    .line 79
    :cond_5
    iget-object v5, v11, Lcom/google/android/gms/internal/ads/uE;->u:Lcom/google/android/gms/internal/ads/mB;

    .line 80
    .line 81
    iget-object v14, v11, Lcom/google/android/gms/internal/ads/uE;->Z:Lcom/google/android/gms/internal/ads/oy;

    .line 82
    .line 83
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    sget v15, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 90
    .line 91
    const/16 v7, 0x1d

    .line 92
    .line 93
    if-lt v15, v7, :cond_f

    .line 94
    .line 95
    const/4 v7, -0x1

    .line 96
    if-ne v13, v7, :cond_6

    .line 97
    .line 98
    goto/16 :goto_7

    .line 99
    .line 100
    :cond_6
    iget-object v7, v14, Lcom/google/android/gms/internal/ads/oy;->l:Ljava/lang/Object;

    .line 101
    .line 102
    check-cast v7, Ljava/lang/Boolean;

    .line 103
    .line 104
    if-eqz v7, :cond_7

    .line 105
    .line 106
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    goto :goto_5

    .line 111
    :cond_7
    iget-object v7, v14, Lcom/google/android/gms/internal/ads/oy;->k:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v7, Landroid/content/Context;

    .line 114
    .line 115
    if-eqz v7, :cond_a

    .line 116
    .line 117
    invoke-virtual {v7, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    check-cast v3, Landroid/media/AudioManager;

    .line 122
    .line 123
    if-eqz v3, :cond_9

    .line 124
    .line 125
    const-string v7, "offloadVariableRateSupported"

    .line 126
    .line 127
    invoke-virtual {v3, v7}, Landroid/media/AudioManager;->getParameters(Ljava/lang/String;)Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object v3

    .line 131
    if-eqz v3, :cond_8

    .line 132
    .line 133
    const-string v7, "offloadVariableRateSupported=1"

    .line 134
    .line 135
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result v3

    .line 139
    if-eqz v3, :cond_8

    .line 140
    .line 141
    const/4 v3, 0x1

    .line 142
    goto :goto_3

    .line 143
    :cond_8
    const/4 v3, 0x0

    .line 144
    :goto_3
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 145
    .line 146
    .line 147
    move-result-object v3

    .line 148
    iput-object v3, v14, Lcom/google/android/gms/internal/ads/oy;->l:Ljava/lang/Object;

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_9
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 152
    .line 153
    iput-object v3, v14, Lcom/google/android/gms/internal/ads/oy;->l:Ljava/lang/Object;

    .line 154
    .line 155
    goto :goto_4

    .line 156
    :cond_a
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 157
    .line 158
    iput-object v3, v14, Lcom/google/android/gms/internal/ads/oy;->l:Ljava/lang/Object;

    .line 159
    .line 160
    :goto_4
    iget-object v3, v14, Lcom/google/android/gms/internal/ads/oy;->l:Ljava/lang/Object;

    .line 161
    .line 162
    check-cast v3, Ljava/lang/Boolean;

    .line 163
    .line 164
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    :goto_5
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    iget-object v7, v0, Lcom/google/android/gms/internal/ads/A0;->j:Ljava/lang/String;

    .line 172
    .line 173
    invoke-static {v9, v7}, Lcom/google/android/gms/internal/ads/ha;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 174
    .line 175
    .line 176
    move-result v7

    .line 177
    if-eqz v7, :cond_e

    .line 178
    .line 179
    invoke-static {v7}, Lcom/google/android/gms/internal/ads/sp;->n(I)I

    .line 180
    .line 181
    .line 182
    move-result v14

    .line 183
    if-ge v15, v14, :cond_b

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_b
    invoke-static {v12}, Lcom/google/android/gms/internal/ads/sp;->o(I)I

    .line 187
    .line 188
    .line 189
    move-result v14

    .line 190
    if-nez v14, :cond_c

    .line 191
    .line 192
    sget-object v3, Lcom/google/android/gms/internal/ads/ZD;->d:Lcom/google/android/gms/internal/ads/ZD;

    .line 193
    .line 194
    goto :goto_8

    .line 195
    :cond_c
    :try_start_0
    invoke-static {v13, v14, v7}, Lcom/google/android/gms/internal/ads/sp;->y(III)Landroid/media/AudioFormat;

    .line 196
    .line 197
    .line 198
    move-result-object v7
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 199
    const/16 v14, 0x1f

    .line 200
    .line 201
    if-lt v15, v14, :cond_d

    .line 202
    .line 203
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/mB;->a()Lcom/google/android/gms/internal/ads/Cl;

    .line 204
    .line 205
    .line 206
    move-result-object v5

    .line 207
    iget-object v5, v5, Lcom/google/android/gms/internal/ads/Cl;->l:Ljava/lang/Object;

    .line 208
    .line 209
    check-cast v5, Landroid/media/AudioAttributes;

    .line 210
    .line 211
    invoke-static {v7, v5, v3}, Lcom/google/android/gms/internal/ads/lE;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Lcom/google/android/gms/internal/ads/ZD;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    goto :goto_8

    .line 216
    :cond_d
    invoke-virtual {v5}, Lcom/google/android/gms/internal/ads/mB;->a()Lcom/google/android/gms/internal/ads/Cl;

    .line 217
    .line 218
    .line 219
    move-result-object v5

    .line 220
    iget-object v5, v5, Lcom/google/android/gms/internal/ads/Cl;->l:Ljava/lang/Object;

    .line 221
    .line 222
    check-cast v5, Landroid/media/AudioAttributes;

    .line 223
    .line 224
    invoke-static {v7, v5, v3}, Lcom/google/android/gms/internal/ads/kE;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)Lcom/google/android/gms/internal/ads/ZD;

    .line 225
    .line 226
    .line 227
    move-result-object v3

    .line 228
    goto :goto_8

    .line 229
    :catch_0
    sget-object v3, Lcom/google/android/gms/internal/ads/ZD;->d:Lcom/google/android/gms/internal/ads/ZD;

    .line 230
    .line 231
    goto :goto_8

    .line 232
    :cond_e
    :goto_6
    sget-object v3, Lcom/google/android/gms/internal/ads/ZD;->d:Lcom/google/android/gms/internal/ads/ZD;

    .line 233
    .line 234
    goto :goto_8

    .line 235
    :cond_f
    :goto_7
    sget-object v3, Lcom/google/android/gms/internal/ads/ZD;->d:Lcom/google/android/gms/internal/ads/ZD;

    .line 236
    .line 237
    :goto_8
    iget-boolean v5, v3, Lcom/google/android/gms/internal/ads/ZD;->a:Z

    .line 238
    .line 239
    if-nez v5, :cond_10

    .line 240
    .line 241
    const/4 v5, 0x0

    .line 242
    goto :goto_a

    .line 243
    :cond_10
    iget-boolean v5, v3, Lcom/google/android/gms/internal/ads/ZD;->b:Z

    .line 244
    .line 245
    if-eq v1, v5, :cond_11

    .line 246
    .line 247
    const/16 v5, 0x200

    .line 248
    .line 249
    goto :goto_9

    .line 250
    :cond_11
    const/16 v5, 0x600

    .line 251
    .line 252
    :goto_9
    iget-boolean v3, v3, Lcom/google/android/gms/internal/ads/ZD;->c:Z

    .line 253
    .line 254
    if-eqz v3, :cond_12

    .line 255
    .line 256
    or-int/lit16 v5, v5, 0x800

    .line 257
    .line 258
    :cond_12
    :goto_a
    invoke-virtual {v11, v0}, Lcom/google/android/gms/internal/ads/uE;->k(Lcom/google/android/gms/internal/ads/A0;)I

    .line 259
    .line 260
    .line 261
    move-result v3

    .line 262
    if-eqz v3, :cond_13

    .line 263
    .line 264
    or-int/lit16 v0, v5, 0xac

    .line 265
    .line 266
    return v0

    .line 267
    :cond_13
    :goto_b
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 268
    .line 269
    .line 270
    move-result v3

    .line 271
    if-eqz v3, :cond_14

    .line 272
    .line 273
    invoke-virtual {v11, v0}, Lcom/google/android/gms/internal/ads/uE;->k(Lcom/google/android/gms/internal/ads/A0;)I

    .line 274
    .line 275
    .line 276
    move-result v3

    .line 277
    if-eqz v3, :cond_20

    .line 278
    .line 279
    :cond_14
    new-instance v3, Lcom/google/android/gms/internal/ads/S;

    .line 280
    .line 281
    invoke-direct {v3}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v3, v8}, Lcom/google/android/gms/internal/ads/S;->b(Ljava/lang/String;)V

    .line 285
    .line 286
    .line 287
    iput v12, v3, Lcom/google/android/gms/internal/ads/S;->y:I

    .line 288
    .line 289
    iput v13, v3, Lcom/google/android/gms/internal/ads/S;->z:I

    .line 290
    .line 291
    const/4 v7, 0x2

    .line 292
    iput v7, v3, Lcom/google/android/gms/internal/ads/S;->A:I

    .line 293
    .line 294
    new-instance v12, Lcom/google/android/gms/internal/ads/A0;

    .line 295
    .line 296
    invoke-direct {v12, v3}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 297
    .line 298
    .line 299
    invoke-virtual {v11, v12}, Lcom/google/android/gms/internal/ads/uE;->k(Lcom/google/android/gms/internal/ads/A0;)I

    .line 300
    .line 301
    .line 302
    move-result v3

    .line 303
    if-eqz v3, :cond_20

    .line 304
    .line 305
    if-nez v9, :cond_15

    .line 306
    .line 307
    sget-object v3, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

    .line 308
    .line 309
    goto :goto_d

    .line 310
    :cond_15
    invoke-virtual {v11, v0}, Lcom/google/android/gms/internal/ads/uE;->k(Lcom/google/android/gms/internal/ads/A0;)I

    .line 311
    .line 312
    .line 313
    move-result v3

    .line 314
    if-eqz v3, :cond_17

    .line 315
    .line 316
    invoke-static {v8, v2, v2}, Lcom/google/android/gms/internal/ads/bF;->c(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 317
    .line 318
    .line 319
    move-result-object v3

    .line 320
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 321
    .line 322
    .line 323
    move-result v8

    .line 324
    if-eqz v8, :cond_16

    .line 325
    .line 326
    const/4 v3, 0x0

    .line 327
    goto :goto_c

    .line 328
    :cond_16
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v3

    .line 332
    check-cast v3, Lcom/google/android/gms/internal/ads/OE;

    .line 333
    .line 334
    :goto_c
    if-eqz v3, :cond_17

    .line 335
    .line 336
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/ru;->o(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Iu;

    .line 337
    .line 338
    .line 339
    move-result-object v3

    .line 340
    goto :goto_d

    .line 341
    :cond_17
    invoke-static {v0, v2, v2}, Lcom/google/android/gms/internal/ads/bF;->d(Lcom/google/android/gms/internal/ads/A0;ZZ)Lcom/google/android/gms/internal/ads/Iu;

    .line 342
    .line 343
    .line 344
    move-result-object v3

    .line 345
    :goto_d
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 346
    .line 347
    .line 348
    move-result v8

    .line 349
    if-eqz v8, :cond_18

    .line 350
    .line 351
    goto :goto_12

    .line 352
    :cond_18
    if-nez v6, :cond_19

    .line 353
    .line 354
    const/4 v1, 0x2

    .line 355
    goto :goto_12

    .line 356
    :cond_19
    invoke-virtual {v3, v2}, Lcom/google/android/gms/internal/ads/Iu;->get(I)Ljava/lang/Object;

    .line 357
    .line 358
    .line 359
    move-result-object v6

    .line 360
    check-cast v6, Lcom/google/android/gms/internal/ads/OE;

    .line 361
    .line 362
    invoke-virtual {v6, v0}, Lcom/google/android/gms/internal/ads/OE;->c(Lcom/google/android/gms/internal/ads/A0;)Z

    .line 363
    .line 364
    .line 365
    move-result v7

    .line 366
    if-nez v7, :cond_1b

    .line 367
    .line 368
    const/4 v8, 0x1

    .line 369
    :goto_e
    iget v9, v3, Lcom/google/android/gms/internal/ads/Iu;->n:I

    .line 370
    .line 371
    if-ge v8, v9, :cond_1b

    .line 372
    .line 373
    invoke-virtual {v3, v8}, Lcom/google/android/gms/internal/ads/Iu;->get(I)Ljava/lang/Object;

    .line 374
    .line 375
    .line 376
    move-result-object v9

    .line 377
    check-cast v9, Lcom/google/android/gms/internal/ads/OE;

    .line 378
    .line 379
    invoke-virtual {v9, v0}, Lcom/google/android/gms/internal/ads/OE;->c(Lcom/google/android/gms/internal/ads/A0;)Z

    .line 380
    .line 381
    .line 382
    move-result v11

    .line 383
    if-eqz v11, :cond_1a

    .line 384
    .line 385
    move-object v6, v9

    .line 386
    const/4 v3, 0x0

    .line 387
    const/4 v7, 0x1

    .line 388
    goto :goto_f

    .line 389
    :cond_1a
    add-int/2addr v8, v1

    .line 390
    goto :goto_e

    .line 391
    :cond_1b
    const/4 v3, 0x1

    .line 392
    :goto_f
    if-eq v1, v7, :cond_1c

    .line 393
    .line 394
    const/4 v8, 0x3

    .line 395
    goto :goto_10

    .line 396
    :cond_1c
    const/4 v8, 0x4

    .line 397
    :goto_10
    const/16 v9, 0x8

    .line 398
    .line 399
    if-eqz v7, :cond_1d

    .line 400
    .line 401
    invoke-virtual {v6, v0}, Lcom/google/android/gms/internal/ads/OE;->d(Lcom/google/android/gms/internal/ads/A0;)Z

    .line 402
    .line 403
    .line 404
    move-result v0

    .line 405
    if-eqz v0, :cond_1d

    .line 406
    .line 407
    const/16 v9, 0x10

    .line 408
    .line 409
    :cond_1d
    iget-boolean v0, v6, Lcom/google/android/gms/internal/ads/OE;->g:Z

    .line 410
    .line 411
    if-eq v1, v0, :cond_1e

    .line 412
    .line 413
    const/4 v0, 0x0

    .line 414
    goto :goto_11

    .line 415
    :cond_1e
    const/16 v0, 0x40

    .line 416
    .line 417
    :goto_11
    if-eq v1, v3, :cond_1f

    .line 418
    .line 419
    const/4 v4, 0x0

    .line 420
    :cond_1f
    or-int v1, v8, v9

    .line 421
    .line 422
    or-int/lit8 v1, v1, 0x20

    .line 423
    .line 424
    or-int/2addr v0, v1

    .line 425
    or-int/2addr v0, v4

    .line 426
    or-int/2addr v0, v5

    .line 427
    return v0

    .line 428
    :cond_20
    :goto_12
    or-int/lit16 v0, v1, 0x80

    .line 429
    .line 430
    return v0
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
.end method

.method public final K(Lcom/google/android/gms/internal/ads/OE;Lcom/google/android/gms/internal/ads/A0;Lcom/google/android/gms/internal/ads/A0;)Lcom/google/android/gms/internal/ads/LC;
    .locals 10

    .line 1
    invoke-virtual {p1, p2, p3}, Lcom/google/android/gms/internal/ads/OE;->a(Lcom/google/android/gms/internal/ads/A0;Lcom/google/android/gms/internal/ads/A0;)Lcom/google/android/gms/internal/ads/LC;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/VE;->E0:Lcom/google/android/gms/internal/ads/Cl;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, p3}, Lcom/google/android/gms/internal/ads/wE;->b0(Lcom/google/android/gms/internal/ads/A0;)Z

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    if-eqz v1, :cond_0

    .line 15
    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    iget v3, v0, Lcom/google/android/gms/internal/ads/LC;->e:I

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    const v1, 0x8000

    .line 24
    .line 25
    .line 26
    or-int/2addr v3, v1

    .line 27
    :cond_1
    invoke-virtual {p0, p1, p3}, Lcom/google/android/gms/internal/ads/wE;->q0(Lcom/google/android/gms/internal/ads/OE;Lcom/google/android/gms/internal/ads/A0;)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iget v4, p0, Lcom/google/android/gms/internal/ads/wE;->J0:I

    .line 32
    .line 33
    if-le v1, v4, :cond_2

    .line 34
    .line 35
    or-int/lit8 v3, v3, 0x40

    .line 36
    .line 37
    :cond_2
    new-instance v4, Lcom/google/android/gms/internal/ads/LC;

    .line 38
    .line 39
    if-eqz v3, :cond_3

    .line 40
    .line 41
    move v9, v3

    .line 42
    const/4 v8, 0x0

    .line 43
    goto :goto_1

    .line 44
    :cond_3
    iget v0, v0, Lcom/google/android/gms/internal/ads/LC;->d:I

    .line 45
    .line 46
    move v8, v0

    .line 47
    const/4 v9, 0x0

    .line 48
    :goto_1
    iget-object v5, p1, Lcom/google/android/gms/internal/ads/OE;->a:Ljava/lang/String;

    .line 49
    .line 50
    move-object v6, p2

    .line 51
    move-object v7, p3

    .line 52
    invoke-direct/range {v4 .. v9}, Lcom/google/android/gms/internal/ads/LC;-><init>(Ljava/lang/String;Lcom/google/android/gms/internal/ads/A0;Lcom/google/android/gms/internal/ads/A0;II)V

    .line 53
    .line 54
    .line 55
    return-object v4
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

.method public final L(Lcom/google/android/gms/internal/ads/es;)Lcom/google/android/gms/internal/ads/LC;
    .locals 5

    .line 1
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/es;->k:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lcom/google/android/gms/internal/ads/A0;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->M0:Lcom/google/android/gms/internal/ads/A0;

    .line 9
    .line 10
    invoke-super {p0, p1}, Lcom/google/android/gms/internal/ads/VE;->L(Lcom/google/android/gms/internal/ads/es;)Lcom/google/android/gms/internal/ads/LC;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/wE;->H0:Lcom/google/android/gms/internal/ads/p;

    .line 15
    .line 16
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/p;->a:Landroid/os/Handler;

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    new-instance v3, Lcom/google/android/gms/internal/ads/o;

    .line 21
    .line 22
    const/16 v4, 0xc

    .line 23
    .line 24
    invoke-direct {v3, v1, v0, p1, v4}, Lcom/google/android/gms/internal/ads/o;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    return-object p1
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final O(Lcom/google/android/gms/internal/ads/OE;Lcom/google/android/gms/internal/ads/A0;F)Lcom/google/android/gms/internal/ads/KE;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/VE;->t:[Lcom/google/android/gms/internal/ads/A0;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    array-length v1, v0

    .line 7
    invoke-virtual {p0, p1, p2}, Lcom/google/android/gms/internal/ads/wE;->q0(Lcom/google/android/gms/internal/ads/OE;Lcom/google/android/gms/internal/ads/A0;)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    const/4 v3, 0x1

    .line 12
    const/4 v4, 0x0

    .line 13
    if-ne v1, v3, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    const/4 v5, 0x0

    .line 17
    :goto_0
    if-ge v5, v1, :cond_2

    .line 18
    .line 19
    aget-object v6, v0, v5

    .line 20
    .line 21
    invoke-virtual {p1, p2, v6}, Lcom/google/android/gms/internal/ads/OE;->a(Lcom/google/android/gms/internal/ads/A0;Lcom/google/android/gms/internal/ads/A0;)Lcom/google/android/gms/internal/ads/LC;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    iget v7, v7, Lcom/google/android/gms/internal/ads/LC;->d:I

    .line 26
    .line 27
    if-eqz v7, :cond_1

    .line 28
    .line 29
    invoke-virtual {p0, p1, v6}, Lcom/google/android/gms/internal/ads/wE;->q0(Lcom/google/android/gms/internal/ads/OE;Lcom/google/android/gms/internal/ads/A0;)I

    .line 30
    .line 31
    .line 32
    move-result v6

    .line 33
    invoke-static {v2, v6}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    :cond_1
    add-int/lit8 v5, v5, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    :goto_1
    iput v2, p0, Lcom/google/android/gms/internal/ads/wE;->J0:I

    .line 41
    .line 42
    sget v0, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 43
    .line 44
    const/16 v1, 0x18

    .line 45
    .line 46
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/OE;->a:Ljava/lang/String;

    .line 47
    .line 48
    if-ge v0, v1, :cond_4

    .line 49
    .line 50
    const-string v5, "OMX.SEC.aac.dec"

    .line 51
    .line 52
    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_4

    .line 57
    .line 58
    const-string v5, "samsung"

    .line 59
    .line 60
    sget-object v6, Lcom/google/android/gms/internal/ads/sp;->c:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    if-eqz v5, :cond_4

    .line 67
    .line 68
    sget-object v5, Lcom/google/android/gms/internal/ads/sp;->b:Ljava/lang/String;

    .line 69
    .line 70
    const-string v6, "zeroflte"

    .line 71
    .line 72
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 73
    .line 74
    .line 75
    move-result v6

    .line 76
    if-nez v6, :cond_3

    .line 77
    .line 78
    const-string v6, "herolte"

    .line 79
    .line 80
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 81
    .line 82
    .line 83
    move-result v6

    .line 84
    if-nez v6, :cond_3

    .line 85
    .line 86
    const-string v6, "heroqlte"

    .line 87
    .line 88
    invoke-virtual {v5, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_4

    .line 93
    .line 94
    :cond_3
    const/4 v5, 0x1

    .line 95
    goto :goto_2

    .line 96
    :cond_4
    const/4 v5, 0x0

    .line 97
    :goto_2
    iput-boolean v5, p0, Lcom/google/android/gms/internal/ads/wE;->K0:Z

    .line 98
    .line 99
    const-string v5, "OMX.google.opus.decoder"

    .line 100
    .line 101
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    if-nez v5, :cond_5

    .line 106
    .line 107
    const-string v5, "c2.android.opus.decoder"

    .line 108
    .line 109
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-nez v5, :cond_5

    .line 114
    .line 115
    const-string v5, "OMX.google.vorbis.decoder"

    .line 116
    .line 117
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    if-nez v5, :cond_5

    .line 122
    .line 123
    const-string v5, "c2.android.vorbis.decoder"

    .line 124
    .line 125
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    if-eqz v2, :cond_6

    .line 130
    .line 131
    :cond_5
    const/4 v2, 0x1

    .line 132
    goto :goto_3

    .line 133
    :cond_6
    const/4 v2, 0x0

    .line 134
    :goto_3
    iput-boolean v2, p0, Lcom/google/android/gms/internal/ads/wE;->L0:Z

    .line 135
    .line 136
    iget v2, p0, Lcom/google/android/gms/internal/ads/wE;->J0:I

    .line 137
    .line 138
    new-instance v5, Landroid/media/MediaFormat;

    .line 139
    .line 140
    invoke-direct {v5}, Landroid/media/MediaFormat;-><init>()V

    .line 141
    .line 142
    .line 143
    iget-object v6, p1, Lcom/google/android/gms/internal/ads/OE;->c:Ljava/lang/String;

    .line 144
    .line 145
    const-string v7, "mime"

    .line 146
    .line 147
    invoke-virtual {v5, v7, v6}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    iget v6, p2, Lcom/google/android/gms/internal/ads/A0;->z:I

    .line 151
    .line 152
    const-string v7, "channel-count"

    .line 153
    .line 154
    invoke-virtual {v5, v7, v6}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 155
    .line 156
    .line 157
    const-string v6, "sample-rate"

    .line 158
    .line 159
    iget v7, p2, Lcom/google/android/gms/internal/ads/A0;->A:I

    .line 160
    .line 161
    invoke-virtual {v5, v6, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 162
    .line 163
    .line 164
    iget-object v6, p2, Lcom/google/android/gms/internal/ads/A0;->o:Ljava/util/List;

    .line 165
    .line 166
    invoke-static {v5, v6}, Lcom/google/android/gms/internal/ads/L;->I(Landroid/media/MediaFormat;Ljava/util/List;)V

    .line 167
    .line 168
    .line 169
    const-string v6, "max-input-size"

    .line 170
    .line 171
    invoke-static {v5, v6, v2}, Lcom/google/android/gms/internal/ads/L;->p(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    .line 172
    .line 173
    .line 174
    const/16 v2, 0x17

    .line 175
    .line 176
    if-lt v0, v2, :cond_8

    .line 177
    .line 178
    const-string v6, "priority"

    .line 179
    .line 180
    invoke-virtual {v5, v6, v4}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 181
    .line 182
    .line 183
    const/high16 v6, -0x40800000    # -1.0f

    .line 184
    .line 185
    cmpl-float v6, p3, v6

    .line 186
    .line 187
    if-eqz v6, :cond_8

    .line 188
    .line 189
    if-ne v0, v2, :cond_7

    .line 190
    .line 191
    sget-object v2, Lcom/google/android/gms/internal/ads/sp;->d:Ljava/lang/String;

    .line 192
    .line 193
    const-string v6, "ZTE B2017G"

    .line 194
    .line 195
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    if-nez v6, :cond_8

    .line 200
    .line 201
    const-string v6, "AXON 7 mini"

    .line 202
    .line 203
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    move-result v2

    .line 207
    if-nez v2, :cond_8

    .line 208
    .line 209
    :cond_7
    const-string v2, "operating-rate"

    .line 210
    .line 211
    invoke-virtual {v5, v2, p3}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    .line 212
    .line 213
    .line 214
    :cond_8
    const/16 p3, 0x1c

    .line 215
    .line 216
    iget-object v2, p2, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 217
    .line 218
    if-gt v0, p3, :cond_9

    .line 219
    .line 220
    const-string p3, "audio/ac4"

    .line 221
    .line 222
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result p3

    .line 226
    if-eqz p3, :cond_9

    .line 227
    .line 228
    const-string p3, "ac4-is-sync"

    .line 229
    .line 230
    invoke-virtual {v5, p3, v3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 231
    .line 232
    .line 233
    :cond_9
    const-string p3, "audio/raw"

    .line 234
    .line 235
    if-lt v0, v1, :cond_a

    .line 236
    .line 237
    new-instance v1, Lcom/google/android/gms/internal/ads/S;

    .line 238
    .line 239
    invoke-direct {v1}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v1, p3}, Lcom/google/android/gms/internal/ads/S;->b(Ljava/lang/String;)V

    .line 243
    .line 244
    .line 245
    iget v3, p2, Lcom/google/android/gms/internal/ads/A0;->z:I

    .line 246
    .line 247
    iput v3, v1, Lcom/google/android/gms/internal/ads/S;->y:I

    .line 248
    .line 249
    iput v7, v1, Lcom/google/android/gms/internal/ads/S;->z:I

    .line 250
    .line 251
    const/4 v3, 0x4

    .line 252
    iput v3, v1, Lcom/google/android/gms/internal/ads/S;->A:I

    .line 253
    .line 254
    new-instance v6, Lcom/google/android/gms/internal/ads/A0;

    .line 255
    .line 256
    invoke-direct {v6, v1}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 257
    .line 258
    .line 259
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 260
    .line 261
    invoke-virtual {v1, v6}, Lcom/google/android/gms/internal/ads/uE;->k(Lcom/google/android/gms/internal/ads/A0;)I

    .line 262
    .line 263
    .line 264
    move-result v1

    .line 265
    const/4 v6, 0x2

    .line 266
    if-ne v1, v6, :cond_a

    .line 267
    .line 268
    const-string v1, "pcm-encoding"

    .line 269
    .line 270
    invoke-virtual {v5, v1, v3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 271
    .line 272
    .line 273
    :cond_a
    const/16 v1, 0x20

    .line 274
    .line 275
    if-lt v0, v1, :cond_b

    .line 276
    .line 277
    const-string v1, "max-output-channel-count"

    .line 278
    .line 279
    const/16 v3, 0x63

    .line 280
    .line 281
    invoke-virtual {v5, v1, v3}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 282
    .line 283
    .line 284
    :cond_b
    const/16 v1, 0x23

    .line 285
    .line 286
    if-lt v0, v1, :cond_c

    .line 287
    .line 288
    iget v0, p0, Lcom/google/android/gms/internal/ads/wE;->S0:I

    .line 289
    .line 290
    neg-int v0, v0

    .line 291
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    .line 292
    .line 293
    .line 294
    move-result v0

    .line 295
    const-string v1, "importance"

    .line 296
    .line 297
    invoke-virtual {v5, v1, v0}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    .line 298
    .line 299
    .line 300
    :cond_c
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/OE;->b:Ljava/lang/String;

    .line 301
    .line 302
    invoke-virtual {p3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    .line 304
    .line 305
    move-result v0

    .line 306
    const/4 v1, 0x0

    .line 307
    if-eqz v0, :cond_d

    .line 308
    .line 309
    invoke-virtual {p3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 310
    .line 311
    .line 312
    move-result p3

    .line 313
    if-nez p3, :cond_d

    .line 314
    .line 315
    move-object p3, p2

    .line 316
    goto :goto_4

    .line 317
    :cond_d
    move-object p3, v1

    .line 318
    :goto_4
    iput-object p3, p0, Lcom/google/android/gms/internal/ads/wE;->N0:Lcom/google/android/gms/internal/ads/A0;

    .line 319
    .line 320
    new-instance p3, Lcom/google/android/gms/internal/ads/KE;

    .line 321
    .line 322
    invoke-direct {p3, p1, v5, p2, v1}, Lcom/google/android/gms/internal/ads/KE;-><init>(Lcom/google/android/gms/internal/ads/OE;Landroid/media/MediaFormat;Lcom/google/android/gms/internal/ads/A0;Landroid/view/Surface;)V

    .line 323
    .line 324
    .line 325
    return-object p3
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

.method public final P(Lcom/google/android/gms/internal/ads/q;Lcom/google/android/gms/internal/ads/A0;)Ljava/util/ArrayList;
    .locals 2

    .line 1
    iget-object p1, p2, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    sget-object p1, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 9
    .line 10
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/uE;->k(Lcom/google/android/gms/internal/ads/A0;)I

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    const/4 v0, 0x0

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    const-string p1, "audio/raw"

    .line 18
    .line 19
    invoke-static {p1, v0, v0}, Lcom/google/android/gms/internal/ads/bF;->c(Ljava/lang/String;ZZ)Ljava/util/List;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    check-cast p1, Lcom/google/android/gms/internal/ads/OE;

    .line 36
    .line 37
    :goto_0
    if-eqz p1, :cond_2

    .line 38
    .line 39
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/ru;->o(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Iu;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    invoke-static {p2, v0, v0}, Lcom/google/android/gms/internal/ads/bF;->d(Lcom/google/android/gms/internal/ads/A0;ZZ)Lcom/google/android/gms/internal/ads/Iu;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    :goto_1
    sget-object v0, Lcom/google/android/gms/internal/ads/bF;->a:Ljava/util/regex/Pattern;

    .line 49
    .line 50
    new-instance v0, Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 53
    .line 54
    .line 55
    new-instance p1, Lcom/google/android/gms/internal/ads/GD;

    .line 56
    .line 57
    invoke-direct {p1, p2}, Lcom/google/android/gms/internal/ads/GD;-><init>(Lcom/google/android/gms/internal/ads/A0;)V

    .line 58
    .line 59
    .line 60
    new-instance p2, Lcom/google/android/gms/internal/ads/WE;

    .line 61
    .line 62
    invoke-direct {p2, p1}, Lcom/google/android/gms/internal/ads/WE;-><init>(Lcom/google/android/gms/internal/ads/aF;)V

    .line 63
    .line 64
    .line 65
    invoke-static {v0, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 66
    .line 67
    .line 68
    return-object v0
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
.end method

.method public final S(Lcom/google/android/gms/internal/ads/YB;)V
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
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/YB;->c:Lcom/google/android/gms/internal/ads/A0;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 12
    .line 13
    const-string v1, "audio/opus"

    .line 14
    .line 15
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/VE;->k0:Z

    .line 22
    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/YB;->h:Ljava/nio/ByteBuffer;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    .line 29
    .line 30
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/YB;->c:Lcom/google/android/gms/internal/ads/A0;

    .line 31
    .line 32
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    const/16 v1, 0x8

    .line 40
    .line 41
    if-ne p1, v1, :cond_0

    .line 42
    .line 43
    sget-object p1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 44
    .line 45
    invoke-virtual {v0, p1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->getLong()J

    .line 50
    .line 51
    .line 52
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 53
    .line 54
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/uE;->q:Landroid/media/AudioTrack;

    .line 55
    .line 56
    if-eqz p1, :cond_0

    .line 57
    .line 58
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/uE;->j(Landroid/media/AudioTrack;)Z

    .line 59
    .line 60
    .line 61
    :cond_0
    return-void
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
.end method

.method public final T(Ljava/lang/Exception;)V
    .locals 4

    .line 1
    const-string v0, "Audio codec error"

    .line 2
    .line 3
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/jb;->s(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->H0:Lcom/google/android/gms/internal/ads/p;

    .line 7
    .line 8
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/p;->a:Landroid/os/Handler;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    new-instance v2, Lcom/google/android/gms/internal/ads/aE;

    .line 13
    .line 14
    const/4 v3, 0x5

    .line 15
    invoke-direct {v2, v0, p1, v3}, Lcom/google/android/gms/internal/ads/aE;-><init>(Lcom/google/android/gms/internal/ads/p;Ljava/lang/Object;I)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final U(JJLjava/lang/String;)V
    .locals 8

    .line 1
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/wE;->H0:Lcom/google/android/gms/internal/ads/p;

    .line 2
    .line 3
    iget-object v7, v1, Lcom/google/android/gms/internal/ads/p;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v7, :cond_0

    .line 6
    .line 7
    new-instance v0, Lcom/google/android/gms/internal/ads/aE;

    .line 8
    .line 9
    move-wide v3, p1

    .line 10
    move-wide v5, p3

    .line 11
    move-object v2, p5

    .line 12
    invoke-direct/range {v0 .. v6}, Lcom/google/android/gms/internal/ads/aE;-><init>(Lcom/google/android/gms/internal/ads/p;Ljava/lang/String;JJ)V

    .line 13
    .line 14
    .line 15
    invoke-virtual {v7, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    return-void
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
    .line 34
    .line 35
    .line 36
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

.method public final V(Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->H0:Lcom/google/android/gms/internal/ads/p;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/p;->a:Landroid/os/Handler;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    new-instance v2, Lcom/google/android/gms/internal/ads/aE;

    .line 8
    .line 9
    const/16 v3, 0x8

    .line 10
    .line 11
    invoke-direct {v2, v0, p1, v3}, Lcom/google/android/gms/internal/ads/aE;-><init>(Lcom/google/android/gms/internal/ads/p;Ljava/lang/Object;I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final W(Lcom/google/android/gms/internal/ads/A0;Landroid/media/MediaFormat;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->N0:Lcom/google/android/gms/internal/ads/A0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    move-object p1, v0

    .line 9
    goto/16 :goto_3

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/VE;->P:Lcom/google/android/gms/internal/ads/LE;

    .line 12
    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    goto/16 :goto_3

    .line 16
    .line 17
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    .line 19
    .line 20
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/A0;->m:Ljava/lang/String;

    .line 21
    .line 22
    const-string v4, "audio/raw"

    .line 23
    .line 24
    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    const/4 v5, 0x2

    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    iget v0, p1, Lcom/google/android/gms/internal/ads/A0;->B:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    sget v0, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 35
    .line 36
    const/16 v6, 0x18

    .line 37
    .line 38
    if-lt v0, v6, :cond_3

    .line 39
    .line 40
    const-string v0, "pcm-encoding"

    .line 41
    .line 42
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_3

    .line 47
    .line 48
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    const-string v0, "v-bits-per-sample"

    .line 54
    .line 55
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    if-eqz v6, :cond_4

    .line 60
    .line 61
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/sp;->r(I)I

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    goto :goto_0

    .line 70
    :cond_4
    const/4 v0, 0x2

    .line 71
    :goto_0
    new-instance v6, Lcom/google/android/gms/internal/ads/S;

    .line 72
    .line 73
    invoke-direct {v6}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v6, v4}, Lcom/google/android/gms/internal/ads/S;->b(Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    iput v0, v6, Lcom/google/android/gms/internal/ads/S;->A:I

    .line 80
    .line 81
    iget v0, p1, Lcom/google/android/gms/internal/ads/A0;->C:I

    .line 82
    .line 83
    iput v0, v6, Lcom/google/android/gms/internal/ads/S;->B:I

    .line 84
    .line 85
    iget v0, p1, Lcom/google/android/gms/internal/ads/A0;->D:I

    .line 86
    .line 87
    iput v0, v6, Lcom/google/android/gms/internal/ads/S;->C:I

    .line 88
    .line 89
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/A0;->k:Lcom/google/android/gms/internal/ads/y9;

    .line 90
    .line 91
    iput-object v0, v6, Lcom/google/android/gms/internal/ads/S;->j:Lcom/google/android/gms/internal/ads/y9;

    .line 92
    .line 93
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/A0;->a:Ljava/lang/String;

    .line 94
    .line 95
    iput-object v0, v6, Lcom/google/android/gms/internal/ads/S;->a:Ljava/lang/String;

    .line 96
    .line 97
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/A0;->b:Ljava/lang/String;

    .line 98
    .line 99
    iput-object v0, v6, Lcom/google/android/gms/internal/ads/S;->b:Ljava/lang/String;

    .line 100
    .line 101
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/A0;->c:Lcom/google/android/gms/internal/ads/ru;

    .line 102
    .line 103
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/ru;->m(Ljava/util/Collection;)Lcom/google/android/gms/internal/ads/ru;

    .line 104
    .line 105
    .line 106
    move-result-object v0

    .line 107
    iput-object v0, v6, Lcom/google/android/gms/internal/ads/S;->c:Lcom/google/android/gms/internal/ads/ru;

    .line 108
    .line 109
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/A0;->d:Ljava/lang/String;

    .line 110
    .line 111
    iput-object v0, v6, Lcom/google/android/gms/internal/ads/S;->d:Ljava/lang/String;

    .line 112
    .line 113
    iget v0, p1, Lcom/google/android/gms/internal/ads/A0;->e:I

    .line 114
    .line 115
    iput v0, v6, Lcom/google/android/gms/internal/ads/S;->e:I

    .line 116
    .line 117
    iget v0, p1, Lcom/google/android/gms/internal/ads/A0;->f:I

    .line 118
    .line 119
    iput v0, v6, Lcom/google/android/gms/internal/ads/S;->f:I

    .line 120
    .line 121
    const-string v0, "channel-count"

    .line 122
    .line 123
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 124
    .line 125
    .line 126
    move-result v0

    .line 127
    iput v0, v6, Lcom/google/android/gms/internal/ads/S;->y:I

    .line 128
    .line 129
    const-string v0, "sample-rate"

    .line 130
    .line 131
    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    .line 132
    .line 133
    .line 134
    move-result p2

    .line 135
    iput p2, v6, Lcom/google/android/gms/internal/ads/S;->z:I

    .line 136
    .line 137
    new-instance p2, Lcom/google/android/gms/internal/ads/A0;

    .line 138
    .line 139
    invoke-direct {p2, v6}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 140
    .line 141
    .line 142
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/wE;->K0:Z

    .line 143
    .line 144
    const/4 v4, 0x6

    .line 145
    iget v6, p2, Lcom/google/android/gms/internal/ads/A0;->z:I

    .line 146
    .line 147
    if-eqz v0, :cond_6

    .line 148
    .line 149
    if-ne v6, v4, :cond_6

    .line 150
    .line 151
    iget p1, p1, Lcom/google/android/gms/internal/ads/A0;->z:I

    .line 152
    .line 153
    if-ge p1, v4, :cond_6

    .line 154
    .line 155
    new-array v1, p1, [I

    .line 156
    .line 157
    const/4 v0, 0x0

    .line 158
    :goto_1
    if-ge v0, p1, :cond_5

    .line 159
    .line 160
    aput v0, v1, v0

    .line 161
    .line 162
    add-int/lit8 v0, v0, 0x1

    .line 163
    .line 164
    goto :goto_1

    .line 165
    :cond_5
    :goto_2
    move-object p1, p2

    .line 166
    goto :goto_3

    .line 167
    :cond_6
    iget-boolean p1, p0, Lcom/google/android/gms/internal/ads/wE;->L0:Z

    .line 168
    .line 169
    if-eqz p1, :cond_5

    .line 170
    .line 171
    const/4 p1, 0x3

    .line 172
    if-eq v6, p1, :cond_b

    .line 173
    .line 174
    const/4 v0, 0x4

    .line 175
    const/4 v7, 0x5

    .line 176
    if-eq v6, v7, :cond_a

    .line 177
    .line 178
    if-eq v6, v4, :cond_9

    .line 179
    .line 180
    const/4 v8, 0x7

    .line 181
    if-eq v6, v8, :cond_8

    .line 182
    .line 183
    const/16 v9, 0x8

    .line 184
    .line 185
    if-eq v6, v9, :cond_7

    .line 186
    .line 187
    goto :goto_2

    .line 188
    :cond_7
    new-array v1, v9, [I

    .line 189
    .line 190
    aput v3, v1, v3

    .line 191
    .line 192
    aput v5, v1, v2

    .line 193
    .line 194
    aput v2, v1, v5

    .line 195
    .line 196
    aput v8, v1, p1

    .line 197
    .line 198
    aput v7, v1, v0

    .line 199
    .line 200
    aput v4, v1, v7

    .line 201
    .line 202
    aput p1, v1, v4

    .line 203
    .line 204
    aput v0, v1, v8

    .line 205
    .line 206
    goto :goto_2

    .line 207
    :cond_8
    new-array v1, v8, [I

    .line 208
    .line 209
    aput v3, v1, v3

    .line 210
    .line 211
    aput v5, v1, v2

    .line 212
    .line 213
    aput v2, v1, v5

    .line 214
    .line 215
    aput v4, v1, p1

    .line 216
    .line 217
    aput v7, v1, v0

    .line 218
    .line 219
    aput p1, v1, v7

    .line 220
    .line 221
    aput v0, v1, v4

    .line 222
    .line 223
    goto :goto_2

    .line 224
    :cond_9
    new-array v1, v4, [I

    .line 225
    .line 226
    aput v3, v1, v3

    .line 227
    .line 228
    aput v5, v1, v2

    .line 229
    .line 230
    aput v2, v1, v5

    .line 231
    .line 232
    aput v7, v1, p1

    .line 233
    .line 234
    aput p1, v1, v0

    .line 235
    .line 236
    aput v0, v1, v7

    .line 237
    .line 238
    goto :goto_2

    .line 239
    :cond_a
    new-array v1, v7, [I

    .line 240
    .line 241
    aput v3, v1, v3

    .line 242
    .line 243
    aput v5, v1, v2

    .line 244
    .line 245
    aput v2, v1, v5

    .line 246
    .line 247
    aput p1, v1, p1

    .line 248
    .line 249
    aput v0, v1, v0

    .line 250
    .line 251
    goto :goto_2

    .line 252
    :cond_b
    new-array v1, p1, [I

    .line 253
    .line 254
    aput v3, v1, v3

    .line 255
    .line 256
    aput v5, v1, v2

    .line 257
    .line 258
    aput v2, v1, v5

    .line 259
    .line 260
    goto :goto_2

    .line 261
    :goto_3
    :try_start_0
    sget p2, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 262
    .line 263
    const/16 v0, 0x1d

    .line 264
    .line 265
    if-lt p2, v0, :cond_e

    .line 266
    .line 267
    iget-boolean v4, p0, Lcom/google/android/gms/internal/ads/VE;->k0:Z

    .line 268
    .line 269
    if-eqz v4, :cond_c

    .line 270
    .line 271
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/VE;->i0()V

    .line 272
    .line 273
    .line 274
    goto :goto_4

    .line 275
    :catch_0
    move-exception p1

    .line 276
    goto :goto_6

    .line 277
    :cond_c
    :goto_4
    if-lt p2, v0, :cond_d

    .line 278
    .line 279
    goto :goto_5

    .line 280
    :cond_d
    const/4 v2, 0x0

    .line 281
    :goto_5
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/K;->W(Z)V

    .line 282
    .line 283
    .line 284
    :cond_e
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 285
    .line 286
    invoke-virtual {p2, p1, v1}, Lcom/google/android/gms/internal/ads/uE;->l(Lcom/google/android/gms/internal/ads/A0;[I)V
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/dE; {:try_start_0 .. :try_end_0} :catch_0

    .line 287
    .line 288
    .line 289
    return-void

    .line 290
    :goto_6
    iget-object p2, p1, Lcom/google/android/gms/internal/ads/dE;->k:Lcom/google/android/gms/internal/ads/A0;

    .line 291
    .line 292
    const/16 v0, 0x1389

    .line 293
    .line 294
    invoke-virtual {p0, p1, p2, v3, v0}, Lcom/google/android/gms/internal/ads/VE;->g0(Ljava/lang/Exception;Lcom/google/android/gms/internal/ads/A0;ZI)Lcom/google/android/gms/internal/ads/PC;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    throw p1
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
.end method

.method public final Y()V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 3
    .line 4
    iput-boolean v0, v1, Lcom/google/android/gms/internal/ads/uE;->E:Z

    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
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

.method public final Z()V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 3
    .line 4
    iget-boolean v2, v1, Lcom/google/android/gms/internal/ads/uE;->L:Z

    .line 5
    .line 6
    if-nez v2, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/uE;->i()Z

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/uE;->h()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/uE;->e()V

    .line 21
    .line 22
    .line 23
    iput-boolean v0, v1, Lcom/google/android/gms/internal/ads/uE;->L:Z
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/fE; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    .line 25
    :cond_0
    return-void

    .line 26
    :catch_0
    move-exception v1

    .line 27
    iget-boolean v2, p0, Lcom/google/android/gms/internal/ads/VE;->k0:Z

    .line 28
    .line 29
    if-eq v0, v2, :cond_1

    .line 30
    .line 31
    const/16 v0, 0x138a

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/16 v0, 0x138b

    .line 35
    .line 36
    :goto_0
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/fE;->m:Lcom/google/android/gms/internal/ads/A0;

    .line 37
    .line 38
    iget-boolean v3, v1, Lcom/google/android/gms/internal/ads/fE;->l:Z

    .line 39
    .line 40
    invoke-virtual {p0, v1, v2, v3, v0}, Lcom/google/android/gms/internal/ads/VE;->g0(Ljava/lang/Exception;Lcom/google/android/gms/internal/ads/A0;ZI)Lcom/google/android/gms/internal/ads/PC;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    throw v0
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
.end method

.method public final a(ILjava/lang/Object;)V
    .locals 8

    .line 1
    const/4 v0, 0x2

    .line 2
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 3
    .line 4
    if-eq p1, v0, :cond_c

    .line 5
    .line 6
    const/4 v0, 0x3

    .line 7
    if-eq p1, v0, :cond_9

    .line 8
    .line 9
    const/4 v0, 0x6

    .line 10
    if-eq p1, v0, :cond_6

    .line 11
    .line 12
    const/16 v0, 0xc

    .line 13
    .line 14
    if-eq p1, v0, :cond_5

    .line 15
    .line 16
    const/16 v0, 0x10

    .line 17
    .line 18
    if-eq p1, v0, :cond_3

    .line 19
    .line 20
    const/16 v0, 0x9

    .line 21
    .line 22
    if-eq p1, v0, :cond_1

    .line 23
    .line 24
    const/16 v0, 0xa

    .line 25
    .line 26
    if-eq p1, v0, :cond_0

    .line 27
    .line 28
    const/16 v0, 0xb

    .line 29
    .line 30
    if-ne p1, v0, :cond_e

    .line 31
    .line 32
    check-cast p2, Lcom/google/android/gms/internal/ads/aD;

    .line 33
    .line 34
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/VE;->N:Lcom/google/android/gms/internal/ads/aD;

    .line 35
    .line 36
    return-void

    .line 37
    :cond_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    .line 39
    .line 40
    check-cast p2, Ljava/lang/Integer;

    .line 41
    .line 42
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    iget p2, v1, Lcom/google/android/gms/internal/ads/uE;->P:I

    .line 47
    .line 48
    if-eq p2, p1, :cond_e

    .line 49
    .line 50
    iput p1, v1, Lcom/google/android/gms/internal/ads/uE;->P:I

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/uE;->m()V

    .line 53
    .line 54
    .line 55
    return-void

    .line 56
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    .line 58
    .line 59
    check-cast p2, Ljava/lang/Boolean;

    .line 60
    .line 61
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 62
    .line 63
    .line 64
    move-result p1

    .line 65
    iput-boolean p1, v1, Lcom/google/android/gms/internal/ads/uE;->y:Z

    .line 66
    .line 67
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/uE;->x:Lcom/google/android/gms/internal/ads/Ya;

    .line 68
    .line 69
    new-instance v2, Lcom/google/android/gms/internal/ads/pE;

    .line 70
    .line 71
    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    move-wide v6, v4

    .line 77
    invoke-direct/range {v2 .. v7}, Lcom/google/android/gms/internal/ads/pE;-><init>(Lcom/google/android/gms/internal/ads/Ya;JJ)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/uE;->i()Z

    .line 81
    .line 82
    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_2

    .line 85
    .line 86
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/uE;->v:Lcom/google/android/gms/internal/ads/pE;

    .line 87
    .line 88
    return-void

    .line 89
    :cond_2
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/uE;->w:Lcom/google/android/gms/internal/ads/pE;

    .line 90
    .line 91
    return-void

    .line 92
    :cond_3
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    check-cast p2, Ljava/lang/Integer;

    .line 96
    .line 97
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iput p1, p0, Lcom/google/android/gms/internal/ads/wE;->S0:I

    .line 102
    .line 103
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/VE;->P:Lcom/google/android/gms/internal/ads/LE;

    .line 104
    .line 105
    if-nez p1, :cond_4

    .line 106
    .line 107
    goto/16 :goto_0

    .line 108
    .line 109
    :cond_4
    sget p2, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 110
    .line 111
    const/16 v0, 0x23

    .line 112
    .line 113
    if-lt p2, v0, :cond_e

    .line 114
    .line 115
    new-instance p2, Landroid/os/Bundle;

    .line 116
    .line 117
    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    .line 118
    .line 119
    .line 120
    iget v0, p0, Lcom/google/android/gms/internal/ads/wE;->S0:I

    .line 121
    .line 122
    neg-int v0, v0

    .line 123
    const/4 v1, 0x0

    .line 124
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    const-string v1, "importance"

    .line 129
    .line 130
    invoke-virtual {p2, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 131
    .line 132
    .line 133
    invoke-interface {p1, p2}, Lcom/google/android/gms/internal/ads/LE;->i(Landroid/os/Bundle;)V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_5
    sget p1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 138
    .line 139
    const/16 v0, 0x17

    .line 140
    .line 141
    if-lt p1, v0, :cond_e

    .line 142
    .line 143
    invoke-static {v1, p2}, Lcom/google/android/gms/internal/ads/vE;->a(Lcom/google/android/gms/internal/ads/gE;Ljava/lang/Object;)V

    .line 144
    .line 145
    .line 146
    return-void

    .line 147
    :cond_6
    check-cast p2, Lcom/google/android/gms/internal/ads/QC;

    .line 148
    .line 149
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 150
    .line 151
    .line 152
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/uE;->Q:Lcom/google/android/gms/internal/ads/QC;

    .line 153
    .line 154
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/QC;->equals(Ljava/lang/Object;)Z

    .line 155
    .line 156
    .line 157
    move-result p1

    .line 158
    if-eqz p1, :cond_7

    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_7
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/uE;->q:Landroid/media/AudioTrack;

    .line 162
    .line 163
    if-eqz p1, :cond_8

    .line 164
    .line 165
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/uE;->Q:Lcom/google/android/gms/internal/ads/QC;

    .line 166
    .line 167
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 168
    .line 169
    .line 170
    :cond_8
    iput-object p2, v1, Lcom/google/android/gms/internal/ads/uE;->Q:Lcom/google/android/gms/internal/ads/QC;

    .line 171
    .line 172
    return-void

    .line 173
    :cond_9
    check-cast p2, Lcom/google/android/gms/internal/ads/mB;

    .line 174
    .line 175
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 176
    .line 177
    .line 178
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/uE;->u:Lcom/google/android/gms/internal/ads/mB;

    .line 179
    .line 180
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/mB;->equals(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    if-eqz p1, :cond_a

    .line 185
    .line 186
    goto :goto_0

    .line 187
    :cond_a
    iput-object p2, v1, Lcom/google/android/gms/internal/ads/uE;->u:Lcom/google/android/gms/internal/ads/mB;

    .line 188
    .line 189
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/uE;->s:Lcom/google/android/gms/internal/ads/Sb;

    .line 190
    .line 191
    if-eqz p1, :cond_b

    .line 192
    .line 193
    iput-object p2, p1, Lcom/google/android/gms/internal/ads/Sb;->s:Ljava/lang/Object;

    .line 194
    .line 195
    iget-object v0, p1, Lcom/google/android/gms/internal/ads/Sb;->r:Ljava/lang/Object;

    .line 196
    .line 197
    check-cast v0, Lcom/google/android/gms/internal/ads/YD;

    .line 198
    .line 199
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    .line 200
    .line 201
    invoke-static {v2, p2, v0}, Lcom/google/android/gms/internal/ads/UD;->b(Landroid/content/Context;Lcom/google/android/gms/internal/ads/mB;Lcom/google/android/gms/internal/ads/YD;)Lcom/google/android/gms/internal/ads/UD;

    .line 202
    .line 203
    .line 204
    move-result-object p2

    .line 205
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/Sb;->j(Lcom/google/android/gms/internal/ads/UD;)V

    .line 206
    .line 207
    .line 208
    :cond_b
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/uE;->m()V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :cond_c
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 213
    .line 214
    .line 215
    check-cast p2, Ljava/lang/Float;

    .line 216
    .line 217
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 218
    .line 219
    .line 220
    move-result p1

    .line 221
    iget p2, v1, Lcom/google/android/gms/internal/ads/uE;->H:F

    .line 222
    .line 223
    cmpl-float p2, p2, p1

    .line 224
    .line 225
    if-eqz p2, :cond_e

    .line 226
    .line 227
    iput p1, v1, Lcom/google/android/gms/internal/ads/uE;->H:F

    .line 228
    .line 229
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/uE;->i()Z

    .line 230
    .line 231
    .line 232
    move-result p1

    .line 233
    if-nez p1, :cond_d

    .line 234
    .line 235
    goto :goto_0

    .line 236
    :cond_d
    sget p1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 237
    .line 238
    iget-object p1, v1, Lcom/google/android/gms/internal/ads/uE;->q:Landroid/media/AudioTrack;

    .line 239
    .line 240
    iget p2, v1, Lcom/google/android/gms/internal/ads/uE;->H:F

    .line 241
    .line 242
    invoke-virtual {p1, p2}, Landroid/media/AudioTrack;->setVolume(F)I

    .line 243
    .line 244
    .line 245
    :cond_e
    :goto_0
    return-void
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
.end method

.method public final a0(JJLcom/google/android/gms/internal/ads/LE;Ljava/nio/ByteBuffer;IIIJZZLcom/google/android/gms/internal/ads/A0;)Z
    .locals 0

    .line 1
    invoke-virtual {p6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/wE;->N0:Lcom/google/android/gms/internal/ads/A0;

    .line 5
    .line 6
    const/4 p2, 0x1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    and-int/lit8 p1, p8, 0x2

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    invoke-interface {p5, p7}, Lcom/google/android/gms/internal/ads/LE;->c(I)V

    .line 17
    .line 18
    .line 19
    return p2

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 21
    .line 22
    if-eqz p12, :cond_2

    .line 23
    .line 24
    if-eqz p5, :cond_1

    .line 25
    .line 26
    invoke-interface {p5, p7}, Lcom/google/android/gms/internal/ads/LE;->c(I)V

    .line 27
    .line 28
    .line 29
    :cond_1
    iget-object p3, p0, Lcom/google/android/gms/internal/ads/VE;->z0:Lcom/google/android/gms/internal/ads/KC;

    .line 30
    .line 31
    iget p4, p3, Lcom/google/android/gms/internal/ads/KC;->f:I

    .line 32
    .line 33
    add-int/2addr p4, p9

    .line 34
    iput p4, p3, Lcom/google/android/gms/internal/ads/KC;->f:I

    .line 35
    .line 36
    iput-boolean p2, p1, Lcom/google/android/gms/internal/ads/uE;->E:Z

    .line 37
    .line 38
    return p2

    .line 39
    :cond_2
    :try_start_0
    invoke-virtual {p1, p6, p10, p11, p9}, Lcom/google/android/gms/internal/ads/uE;->p(Ljava/nio/ByteBuffer;JI)Z

    .line 40
    .line 41
    .line 42
    move-result p1
    :try_end_0
    .catch Lcom/google/android/gms/internal/ads/eE; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/google/android/gms/internal/ads/fE; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    if-eqz p1, :cond_4

    .line 44
    .line 45
    if-eqz p5, :cond_3

    .line 46
    .line 47
    invoke-interface {p5, p7}, Lcom/google/android/gms/internal/ads/LE;->c(I)V

    .line 48
    .line 49
    .line 50
    :cond_3
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/VE;->z0:Lcom/google/android/gms/internal/ads/KC;

    .line 51
    .line 52
    iget p3, p1, Lcom/google/android/gms/internal/ads/KC;->e:I

    .line 53
    .line 54
    add-int/2addr p3, p9

    .line 55
    iput p3, p1, Lcom/google/android/gms/internal/ads/KC;->e:I

    .line 56
    .line 57
    return p2

    .line 58
    :cond_4
    const/4 p1, 0x0

    .line 59
    return p1

    .line 60
    :catch_0
    move-exception p1

    .line 61
    iget-boolean p2, p0, Lcom/google/android/gms/internal/ads/VE;->k0:Z

    .line 62
    .line 63
    if-nez p2, :cond_5

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_5
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/VE;->i0()V

    .line 67
    .line 68
    .line 69
    :goto_0
    iget-boolean p2, p1, Lcom/google/android/gms/internal/ads/fE;->l:Z

    .line 70
    .line 71
    const/16 p3, 0x138a

    .line 72
    .line 73
    invoke-virtual {p0, p1, p14, p2, p3}, Lcom/google/android/gms/internal/ads/VE;->g0(Ljava/lang/Exception;Lcom/google/android/gms/internal/ads/A0;ZI)Lcom/google/android/gms/internal/ads/PC;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    throw p1

    .line 78
    :catch_1
    move-exception p1

    .line 79
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/wE;->M0:Lcom/google/android/gms/internal/ads/A0;

    .line 80
    .line 81
    iget-boolean p3, p0, Lcom/google/android/gms/internal/ads/VE;->k0:Z

    .line 82
    .line 83
    if-eqz p3, :cond_6

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/VE;->i0()V

    .line 86
    .line 87
    .line 88
    :cond_6
    iget-boolean p3, p1, Lcom/google/android/gms/internal/ads/eE;->l:Z

    .line 89
    .line 90
    const/16 p4, 0x1389

    .line 91
    .line 92
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/android/gms/internal/ads/VE;->g0(Ljava/lang/Exception;Lcom/google/android/gms/internal/ads/A0;ZI)Lcom/google/android/gms/internal/ads/PC;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    throw p1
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
.end method

.method public final b()J
    .locals 2

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/VE;->r:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/wE;->r0()V

    .line 7
    .line 8
    .line 9
    :cond_0
    iget-wide v0, p0, Lcom/google/android/gms/internal/ads/wE;->O0:J

    .line 10
    .line 11
    return-wide v0
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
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

.method public final b0(Lcom/google/android/gms/internal/ads/A0;)Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/VE;->i0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/uE;->k(Lcom/google/android/gms/internal/ads/A0;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    const/4 p1, 0x1

    .line 13
    return p1

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    return p1
    .line 16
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final c(Lcom/google/android/gms/internal/ads/Ya;)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    new-instance v1, Lcom/google/android/gms/internal/ads/Ya;

    .line 7
    .line 8
    iget v2, p1, Lcom/google/android/gms/internal/ads/Ya;->a:F

    .line 9
    .line 10
    const/high16 v3, 0x41000000    # 8.0f

    .line 11
    .line 12
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    const v4, 0x3dcccccd    # 0.1f

    .line 17
    .line 18
    .line 19
    invoke-static {v4, v2}, Ljava/lang/Math;->max(FF)F

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    iget v5, p1, Lcom/google/android/gms/internal/ads/Ya;->b:F

    .line 24
    .line 25
    invoke-static {v5, v3}, Ljava/lang/Math;->min(FF)F

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    invoke-direct {v1, v2, v3}, Lcom/google/android/gms/internal/ads/Ya;-><init>(FF)V

    .line 34
    .line 35
    .line 36
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/uE;->x:Lcom/google/android/gms/internal/ads/Ya;

    .line 37
    .line 38
    new-instance v4, Lcom/google/android/gms/internal/ads/pE;

    .line 39
    .line 40
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    move-wide v8, v6

    .line 46
    move-object v5, p1

    .line 47
    invoke-direct/range {v4 .. v9}, Lcom/google/android/gms/internal/ads/pE;-><init>(Lcom/google/android/gms/internal/ads/Ya;JJ)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/uE;->i()Z

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    if-eqz p1, :cond_0

    .line 55
    .line 56
    iput-object v4, v0, Lcom/google/android/gms/internal/ads/uE;->v:Lcom/google/android/gms/internal/ads/pE;

    .line 57
    .line 58
    return-void

    .line 59
    :cond_0
    iput-object v4, v0, Lcom/google/android/gms/internal/ads/uE;->w:Lcom/google/android/gms/internal/ads/pE;

    .line 60
    .line 61
    return-void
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
.end method

.method public final d()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/uE;->s:Lcom/google/android/gms/internal/ads/Sb;

    .line 4
    .line 5
    if-eqz v0, :cond_4

    .line 6
    .line 7
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v1, 0x0

    .line 13
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/Sb;->q:Ljava/lang/Object;

    .line 14
    .line 15
    sget v1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 16
    .line 17
    const/16 v2, 0x17

    .line 18
    .line 19
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/Sb;->k:Landroid/content/Context;

    .line 20
    .line 21
    if-lt v1, v2, :cond_1

    .line 22
    .line 23
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Sb;->n:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v1, Lcom/google/android/gms/internal/ads/WD;

    .line 26
    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-static {v3, v1}, Lcom/google/android/gms/internal/ads/VD;->b(Landroid/content/Context;Landroid/media/AudioDeviceCallback;)V

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Sb;->o:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Landroid/content/BroadcastReceiver;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v3, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/Sb;->p:Ljava/lang/Object;

    .line 42
    .line 43
    check-cast v1, Lcom/google/android/gms/internal/ads/XD;

    .line 44
    .line 45
    if-eqz v1, :cond_3

    .line 46
    .line 47
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/XD;->a:Landroid/content/ContentResolver;

    .line 48
    .line 49
    invoke-virtual {v2, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    .line 50
    .line 51
    .line 52
    :cond_3
    const/4 v1, 0x0

    .line 53
    iput-boolean v1, v0, Lcom/google/android/gms/internal/ads/Sb;->l:Z

    .line 54
    .line 55
    :cond_4
    :goto_0
    return-void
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
.end method

.method public final e()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/wE;->R0:Z

    .line 5
    .line 6
    const/4 v2, 0x0

    .line 7
    :try_start_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/VE;->M()V

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/VE;->y()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 11
    .line 12
    .line 13
    :try_start_1
    iput-object v2, p0, Lcom/google/android/gms/internal/ads/VE;->E0:Lcom/google/android/gms/internal/ads/Cl;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 14
    .line 15
    iget-boolean v2, p0, Lcom/google/android/gms/internal/ads/wE;->Q0:Z

    .line 16
    .line 17
    if-eqz v2, :cond_0

    .line 18
    .line 19
    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/wE;->Q0:Z

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/uE;->o()V

    .line 22
    .line 23
    .line 24
    :cond_0
    return-void

    .line 25
    :catchall_0
    move-exception v2

    .line 26
    goto :goto_0

    .line 27
    :catchall_1
    move-exception v3

    .line 28
    :try_start_2
    iput-object v2, p0, Lcom/google/android/gms/internal/ads/VE;->E0:Lcom/google/android/gms/internal/ads/Cl;

    .line 29
    .line 30
    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    :goto_0
    iget-boolean v3, p0, Lcom/google/android/gms/internal/ads/wE;->Q0:Z

    .line 32
    .line 33
    if-nez v3, :cond_1

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/wE;->Q0:Z

    .line 37
    .line 38
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/uE;->o()V

    .line 39
    .line 40
    .line 41
    :goto_1
    throw v2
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
.end method

.method public final f()Lcom/google/android/gms/internal/ads/Ya;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/uE;->x:Lcom/google/android/gms/internal/ads/Ya;

    .line 4
    .line 5
    return-object v0
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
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

.method public final g()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/uE;->n()V

    .line 4
    .line 5
    .line 6
    return-void
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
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

.method public final h()V
    .locals 8

    .line 1
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/wE;->r0()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-boolean v1, v0, Lcom/google/android/gms/internal/ads/uE;->O:Z

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/uE;->i()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_1

    .line 14
    .line 15
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/uE;->g:Lcom/google/android/gms/internal/ads/iE;

    .line 16
    .line 17
    const-wide/16 v3, 0x0

    .line 18
    .line 19
    iput-wide v3, v2, Lcom/google/android/gms/internal/ads/iE;->k:J

    .line 20
    .line 21
    iput v1, v2, Lcom/google/android/gms/internal/ads/iE;->w:I

    .line 22
    .line 23
    iput v1, v2, Lcom/google/android/gms/internal/ads/iE;->v:I

    .line 24
    .line 25
    iput-wide v3, v2, Lcom/google/android/gms/internal/ads/iE;->l:J

    .line 26
    .line 27
    iput-wide v3, v2, Lcom/google/android/gms/internal/ads/iE;->C:J

    .line 28
    .line 29
    iput-wide v3, v2, Lcom/google/android/gms/internal/ads/iE;->F:J

    .line 30
    .line 31
    iput-boolean v1, v2, Lcom/google/android/gms/internal/ads/iE;->j:Z

    .line 32
    .line 33
    iget-wide v3, v2, Lcom/google/android/gms/internal/ads/iE;->x:J

    .line 34
    .line 35
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    cmp-long v7, v3, v5

    .line 41
    .line 42
    if-nez v7, :cond_0

    .line 43
    .line 44
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/iE;->e:Lcom/google/android/gms/internal/ads/hE;

    .line 45
    .line 46
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    invoke-virtual {v2, v1}, Lcom/google/android/gms/internal/ads/hE;->a(I)V

    .line 50
    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/iE;->d()J

    .line 54
    .line 55
    .line 56
    move-result-wide v3

    .line 57
    iput-wide v3, v2, Lcom/google/android/gms/internal/ads/iE;->z:J

    .line 58
    .line 59
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/uE;->q:Landroid/media/AudioTrack;

    .line 60
    .line 61
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/uE;->j(Landroid/media/AudioTrack;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    :goto_0
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/uE;->q:Landroid/media/AudioTrack;

    .line 68
    .line 69
    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V

    .line 70
    .line 71
    .line 72
    :cond_1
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

.method public final h0()Lcom/google/android/gms/internal/ads/jD;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final i()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/wE;->R0:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/wE;->R0:Z

    return v0
.end method

.method public final m0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->H0:Lcom/google/android/gms/internal/ads/p;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/wE;->Q0:Z

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/wE;->M0:Lcom/google/android/gms/internal/ads/A0;

    .line 8
    .line 9
    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 10
    .line 11
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/uE;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 12
    .line 13
    .line 14
    :try_start_1
    invoke-super {p0}, Lcom/google/android/gms/internal/ads/VE;->m0()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    .line 16
    .line 17
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/VE;->z0:Lcom/google/android/gms/internal/ads/KC;

    .line 18
    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    .line 21
    .line 22
    monitor-enter v1

    .line 23
    monitor-exit v1

    .line 24
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/p;->a:Landroid/os/Handler;

    .line 25
    .line 26
    if-eqz v2, :cond_0

    .line 27
    .line 28
    new-instance v3, Lcom/google/android/gms/internal/ads/Ym;

    .line 29
    .line 30
    const/16 v4, 0xf

    .line 31
    .line 32
    invoke-direct {v3, v4, v0, v1}, Lcom/google/android/gms/internal/ads/Ym;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 36
    .line 37
    .line 38
    :cond_0
    return-void

    .line 39
    :catchall_0
    move-exception v1

    .line 40
    goto :goto_0

    .line 41
    :catchall_1
    move-exception v1

    .line 42
    :try_start_2
    invoke-super {p0}, Lcom/google/android/gms/internal/ads/VE;->m0()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 43
    .line 44
    .line 45
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/VE;->z0:Lcom/google/android/gms/internal/ads/KC;

    .line 46
    .line 47
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/ads/p;->b(Lcom/google/android/gms/internal/ads/KC;)V

    .line 48
    .line 49
    .line 50
    throw v1

    .line 51
    :goto_0
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/VE;->z0:Lcom/google/android/gms/internal/ads/KC;

    .line 52
    .line 53
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/ads/p;->b(Lcom/google/android/gms/internal/ads/KC;)V

    .line 54
    .line 55
    .line 56
    throw v1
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
.end method

.method public final n0(ZZ)V
    .locals 3

    .line 1
    new-instance p1, Lcom/google/android/gms/internal/ads/KC;

    .line 2
    .line 3
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/VE;->z0:Lcom/google/android/gms/internal/ads/KC;

    .line 7
    .line 8
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/wE;->H0:Lcom/google/android/gms/internal/ads/p;

    .line 9
    .line 10
    iget-object v0, p2, Lcom/google/android/gms/internal/ads/p;->a:Landroid/os/Handler;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    new-instance v1, Lcom/google/android/gms/internal/ads/aE;

    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-direct {v1, p2, p1, v2}, Lcom/google/android/gms/internal/ads/aE;-><init>(Lcom/google/android/gms/internal/ads/p;Ljava/lang/Object;I)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/VE;->i0()V

    .line 24
    .line 25
    .line 26
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/VE;->p:Lcom/google/android/gms/internal/ads/OD;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 29
    .line 30
    .line 31
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 32
    .line 33
    iput-object p1, p2, Lcom/google/android/gms/internal/ads/uE;->l:Lcom/google/android/gms/internal/ads/OD;

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/google/android/gms/internal/ads/VE;->f0()V

    .line 36
    .line 37
    .line 38
    return-void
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
.end method

.method public final o()Ljava/lang/String;
    .locals 1

    .line 1
    const-string v0, "MediaCodecAudioRenderer"

    return-object v0
.end method

.method public final p0(JZ)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/google/android/gms/internal/ads/VE;->p0(JZ)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 5
    .line 6
    invoke-virtual {p3}, Lcom/google/android/gms/internal/ads/uE;->m()V

    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/wE;->O0:J

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/wE;->R0:Z

    .line 13
    .line 14
    const/4 p1, 0x1

    .line 15
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/wE;->P0:Z

    .line 16
    .line 17
    return-void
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
    .line 34
    .line 35
    .line 36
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
.end method

.method public final q()Z
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/google/android/gms/internal/ads/VE;->x0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/uE;->i()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/uE;->L:Z

    .line 14
    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/uE;->q()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_1

    .line 22
    .line 23
    :cond_0
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_1
    const/4 v0, 0x0

    .line 26
    return v0
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final q0(Lcom/google/android/gms/internal/ads/OE;Lcom/google/android/gms/internal/ads/A0;)I
    .locals 1

    .line 1
    const-string v0, "OMX.google.raw.decoder"

    .line 2
    .line 3
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/OE;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    sget p1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 12
    .line 13
    const/16 v0, 0x18

    .line 14
    .line 15
    if-ge p1, v0, :cond_1

    .line 16
    .line 17
    const/16 v0, 0x17

    .line 18
    .line 19
    if-ne p1, v0, :cond_0

    .line 20
    .line 21
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/wE;->G0:Landroid/content/Context;

    .line 22
    .line 23
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/sp;->f(Landroid/content/Context;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    :cond_0
    const/4 p1, -0x1

    .line 30
    return p1

    .line 31
    :cond_1
    iget p1, p2, Lcom/google/android/gms/internal/ads/A0;->n:I

    .line 32
    .line 33
    return p1
    .line 34
    .line 35
    .line 36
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
.end method

.method public final r()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/uE;->q()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    invoke-super {p0}, Lcom/google/android/gms/internal/ads/VE;->r()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0

    .line 18
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 19
    return v0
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

.method public final r0()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/wE;->q()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/wE;->I0:Lcom/google/android/gms/internal/ads/uE;

    .line 8
    .line 9
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/uE;->i()Z

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    const-wide/high16 v4, -0x8000000000000000L

    .line 14
    .line 15
    if-eqz v3, :cond_7

    .line 16
    .line 17
    iget-boolean v3, v2, Lcom/google/android/gms/internal/ads/uE;->F:Z

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    goto/16 :goto_3

    .line 22
    .line 23
    :cond_0
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/uE;->g:Lcom/google/android/gms/internal/ads/iE;

    .line 24
    .line 25
    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/ads/iE;->a(Z)J

    .line 26
    .line 27
    .line 28
    move-result-wide v6

    .line 29
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->o:Lcom/google/android/gms/internal/ads/oE;

    .line 30
    .line 31
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/uE;->b()J

    .line 32
    .line 33
    .line 34
    move-result-wide v8

    .line 35
    iget v1, v1, Lcom/google/android/gms/internal/ads/oE;->e:I

    .line 36
    .line 37
    invoke-static {v1, v8, v9}, Lcom/google/android/gms/internal/ads/sp;->v(IJ)J

    .line 38
    .line 39
    .line 40
    move-result-wide v8

    .line 41
    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(JJ)J

    .line 42
    .line 43
    .line 44
    move-result-wide v6

    .line 45
    :goto_0
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->h:Ljava/util/ArrayDeque;

    .line 46
    .line 47
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 48
    .line 49
    .line 50
    move-result v3

    .line 51
    if-nez v3, :cond_1

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->getFirst()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    check-cast v3, Lcom/google/android/gms/internal/ads/pE;

    .line 58
    .line 59
    iget-wide v8, v3, Lcom/google/android/gms/internal/ads/pE;->c:J

    .line 60
    .line 61
    cmp-long v3, v6, v8

    .line 62
    .line 63
    if-ltz v3, :cond_1

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    check-cast v1, Lcom/google/android/gms/internal/ads/pE;

    .line 70
    .line 71
    iput-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->w:Lcom/google/android/gms/internal/ads/pE;

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_1
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/uE;->w:Lcom/google/android/gms/internal/ads/pE;

    .line 75
    .line 76
    iget-wide v8, v3, Lcom/google/android/gms/internal/ads/pE;->c:J

    .line 77
    .line 78
    sub-long v10, v6, v8

    .line 79
    .line 80
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    .line 81
    .line 82
    .line 83
    move-result v3

    .line 84
    iget-object v8, v2, Lcom/google/android/gms/internal/ads/uE;->Y:Lcom/google/android/gms/internal/ads/Bt;

    .line 85
    .line 86
    if-eqz v3, :cond_5

    .line 87
    .line 88
    iget-object v1, v8, Lcom/google/android/gms/internal/ads/Bt;->d:Ljava/lang/Object;

    .line 89
    .line 90
    check-cast v1, Lcom/google/android/gms/internal/ads/yh;

    .line 91
    .line 92
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/yh;->h()Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_4

    .line 97
    .line 98
    iget-wide v14, v1, Lcom/google/android/gms/internal/ads/yh;->o:J

    .line 99
    .line 100
    const-wide/16 v6, 0x400

    .line 101
    .line 102
    cmp-long v3, v14, v6

    .line 103
    .line 104
    if-ltz v3, :cond_3

    .line 105
    .line 106
    iget-wide v6, v1, Lcom/google/android/gms/internal/ads/yh;->n:J

    .line 107
    .line 108
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/yh;->j:Lcom/google/android/gms/internal/ads/qh;

    .line 109
    .line 110
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    .line 112
    .line 113
    iget v9, v3, Lcom/google/android/gms/internal/ads/qh;->k:I

    .line 114
    .line 115
    iget v3, v3, Lcom/google/android/gms/internal/ads/qh;->b:I

    .line 116
    .line 117
    mul-int v9, v9, v3

    .line 118
    .line 119
    add-int/2addr v9, v9

    .line 120
    int-to-long v12, v9

    .line 121
    sub-long v12, v6, v12

    .line 122
    .line 123
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/yh;->h:Lcom/google/android/gms/internal/ads/Ig;

    .line 124
    .line 125
    iget v3, v3, Lcom/google/android/gms/internal/ads/Ig;->a:I

    .line 126
    .line 127
    iget-object v1, v1, Lcom/google/android/gms/internal/ads/yh;->g:Lcom/google/android/gms/internal/ads/Ig;

    .line 128
    .line 129
    iget v1, v1, Lcom/google/android/gms/internal/ads/Ig;->a:I

    .line 130
    .line 131
    if-ne v3, v1, :cond_2

    .line 132
    .line 133
    sget-object v16, Ljava/math/RoundingMode;->FLOOR:Ljava/math/RoundingMode;

    .line 134
    .line 135
    invoke-static/range {v10 .. v16}, Lcom/google/android/gms/internal/ads/sp;->w(JJJLjava/math/RoundingMode;)J

    .line 136
    .line 137
    .line 138
    move-result-wide v10

    .line 139
    goto :goto_1

    .line 140
    :cond_2
    int-to-long v6, v3

    .line 141
    mul-long v12, v12, v6

    .line 142
    .line 143
    int-to-long v6, v1

    .line 144
    mul-long v14, v14, v6

    .line 145
    .line 146
    sget-object v16, Ljava/math/RoundingMode;->FLOOR:Ljava/math/RoundingMode;

    .line 147
    .line 148
    invoke-static/range {v10 .. v16}, Lcom/google/android/gms/internal/ads/sp;->w(JJJLjava/math/RoundingMode;)J

    .line 149
    .line 150
    .line 151
    move-result-wide v10

    .line 152
    goto :goto_1

    .line 153
    :cond_3
    iget v1, v1, Lcom/google/android/gms/internal/ads/yh;->c:F

    .line 154
    .line 155
    float-to-double v6, v1

    .line 156
    long-to-double v9, v10

    .line 157
    mul-double v6, v6, v9

    .line 158
    .line 159
    double-to-long v10, v6

    .line 160
    :cond_4
    :goto_1
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->w:Lcom/google/android/gms/internal/ads/pE;

    .line 161
    .line 162
    iget-wide v6, v1, Lcom/google/android/gms/internal/ads/pE;->b:J

    .line 163
    .line 164
    add-long/2addr v6, v10

    .line 165
    goto :goto_2

    .line 166
    :cond_5
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->getFirst()Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v1

    .line 170
    check-cast v1, Lcom/google/android/gms/internal/ads/pE;

    .line 171
    .line 172
    iget-wide v9, v1, Lcom/google/android/gms/internal/ads/pE;->c:J

    .line 173
    .line 174
    sub-long/2addr v9, v6

    .line 175
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/uE;->w:Lcom/google/android/gms/internal/ads/pE;

    .line 176
    .line 177
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/pE;->a:Lcom/google/android/gms/internal/ads/Ya;

    .line 178
    .line 179
    iget v3, v3, Lcom/google/android/gms/internal/ads/Ya;->a:F

    .line 180
    .line 181
    invoke-static {v9, v10, v3}, Lcom/google/android/gms/internal/ads/sp;->t(JF)J

    .line 182
    .line 183
    .line 184
    move-result-wide v6

    .line 185
    iget-wide v9, v1, Lcom/google/android/gms/internal/ads/pE;->b:J

    .line 186
    .line 187
    sub-long v6, v9, v6

    .line 188
    .line 189
    :goto_2
    iget-object v1, v8, Lcom/google/android/gms/internal/ads/Bt;->c:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast v1, Lcom/google/android/gms/internal/ads/xE;

    .line 192
    .line 193
    iget-wide v8, v1, Lcom/google/android/gms/internal/ads/xE;->l:J

    .line 194
    .line 195
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->o:Lcom/google/android/gms/internal/ads/oE;

    .line 196
    .line 197
    iget v1, v1, Lcom/google/android/gms/internal/ads/oE;->e:I

    .line 198
    .line 199
    invoke-static {v1, v8, v9}, Lcom/google/android/gms/internal/ads/sp;->v(IJ)J

    .line 200
    .line 201
    .line 202
    move-result-wide v10

    .line 203
    add-long/2addr v10, v6

    .line 204
    iget-wide v6, v2, Lcom/google/android/gms/internal/ads/uE;->V:J

    .line 205
    .line 206
    cmp-long v1, v8, v6

    .line 207
    .line 208
    if-lez v1, :cond_8

    .line 209
    .line 210
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->o:Lcom/google/android/gms/internal/ads/oE;

    .line 211
    .line 212
    iget v1, v1, Lcom/google/android/gms/internal/ads/oE;->e:I

    .line 213
    .line 214
    sub-long v6, v8, v6

    .line 215
    .line 216
    invoke-static {v1, v6, v7}, Lcom/google/android/gms/internal/ads/sp;->v(IJ)J

    .line 217
    .line 218
    .line 219
    move-result-wide v6

    .line 220
    iput-wide v8, v2, Lcom/google/android/gms/internal/ads/uE;->V:J

    .line 221
    .line 222
    iget-wide v8, v2, Lcom/google/android/gms/internal/ads/uE;->W:J

    .line 223
    .line 224
    add-long/2addr v8, v6

    .line 225
    iput-wide v8, v2, Lcom/google/android/gms/internal/ads/uE;->W:J

    .line 226
    .line 227
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->X:Landroid/os/Handler;

    .line 228
    .line 229
    if-nez v1, :cond_6

    .line 230
    .line 231
    new-instance v1, Landroid/os/Handler;

    .line 232
    .line 233
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    invoke-direct {v1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 238
    .line 239
    .line 240
    iput-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->X:Landroid/os/Handler;

    .line 241
    .line 242
    :cond_6
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->X:Landroid/os/Handler;

    .line 243
    .line 244
    const/4 v3, 0x0

    .line 245
    invoke-virtual {v1, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 246
    .line 247
    .line 248
    iget-object v1, v2, Lcom/google/android/gms/internal/ads/uE;->X:Landroid/os/Handler;

    .line 249
    .line 250
    new-instance v3, Lcom/google/android/gms/internal/ads/hm;

    .line 251
    .line 252
    const/16 v6, 0x13

    .line 253
    .line 254
    invoke-direct {v3, v6, v2}, Lcom/google/android/gms/internal/ads/hm;-><init>(ILjava/lang/Object;)V

    .line 255
    .line 256
    .line 257
    const-wide/16 v6, 0x64

    .line 258
    .line 259
    invoke-virtual {v1, v3, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 260
    .line 261
    .line 262
    goto :goto_4

    .line 263
    :cond_7
    :goto_3
    move-wide v10, v4

    .line 264
    :cond_8
    :goto_4
    cmp-long v1, v10, v4

    .line 265
    .line 266
    if-eqz v1, :cond_a

    .line 267
    .line 268
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/wE;->P0:Z

    .line 269
    .line 270
    if-eqz v1, :cond_9

    .line 271
    .line 272
    goto :goto_5

    .line 273
    :cond_9
    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/wE;->O0:J

    .line 274
    .line 275
    invoke-static {v1, v2, v10, v11}, Ljava/lang/Math;->max(JJ)J

    .line 276
    .line 277
    .line 278
    move-result-wide v10

    .line 279
    :goto_5
    iput-wide v10, v0, Lcom/google/android/gms/internal/ads/wE;->O0:J

    .line 280
    .line 281
    const/4 v1, 0x0

    .line 282
    iput-boolean v1, v0, Lcom/google/android/gms/internal/ads/wE;->P0:Z

    .line 283
    .line 284
    :cond_a
    return-void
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

.method public final t(F[Lcom/google/android/gms/internal/ads/A0;)F
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, -0x1

    .line 3
    const/4 v2, -0x1

    .line 4
    :goto_0
    array-length v3, p2

    .line 5
    if-ge v0, v3, :cond_1

    .line 6
    .line 7
    aget-object v3, p2, v0

    .line 8
    .line 9
    iget v3, v3, Lcom/google/android/gms/internal/ads/A0;->A:I

    .line 10
    .line 11
    if-eq v3, v1, :cond_0

    .line 12
    .line 13
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    if-ne v2, v1, :cond_2

    .line 21
    .line 22
    const/high16 p1, -0x40800000    # -1.0f

    .line 23
    .line 24
    return p1

    .line 25
    :cond_2
    int-to-float p2, v2

    .line 26
    mul-float p2, p2, p1

    .line 27
    .line 28
    return p2
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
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
.end method
