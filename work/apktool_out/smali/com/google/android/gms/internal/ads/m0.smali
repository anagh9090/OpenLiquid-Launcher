.class public final Lcom/google/android/gms/internal/ads/m0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/h0;


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/Iu;

.field public final b:I


# direct methods
.method public constructor <init>(ILcom/google/android/gms/internal/ads/Iu;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/google/android/gms/internal/ads/m0;->b:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/m0;->a:Lcom/google/android/gms/internal/ads/Iu;

    .line 7
    .line 8
    return-void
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

.method public static c(ILcom/google/android/gms/internal/ads/fo;)Lcom/google/android/gms/internal/ads/m0;
    .locals 19

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x4

    .line 5
    new-array v3, v2, [Ljava/lang/Object;

    .line 6
    .line 7
    iget v4, v0, Lcom/google/android/gms/internal/ads/fo;->c:I

    .line 8
    .line 9
    const/4 v5, 0x0

    .line 10
    const/4 v6, -0x2

    .line 11
    const/4 v7, 0x0

    .line 12
    :goto_0
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 13
    .line 14
    .line 15
    move-result v8

    .line 16
    const/16 v9, 0x8

    .line 17
    .line 18
    if-le v8, v9, :cond_12

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 21
    .line 22
    .line 23
    move-result v8

    .line 24
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 25
    .line 26
    .line 27
    move-result v10

    .line 28
    iget v11, v0, Lcom/google/android/gms/internal/ads/fo;->b:I

    .line 29
    .line 30
    add-int/2addr v11, v10

    .line 31
    invoke-virtual {v0, v11}, Lcom/google/android/gms/internal/ads/fo;->h(I)V

    .line 32
    .line 33
    .line 34
    const v10, 0x5453494c

    .line 35
    .line 36
    .line 37
    const/4 v12, 0x2

    .line 38
    if-ne v8, v10, :cond_0

    .line 39
    .line 40
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 41
    .line 42
    .line 43
    move-result v8

    .line 44
    invoke-static {v8, v0}, Lcom/google/android/gms/internal/ads/m0;->c(ILcom/google/android/gms/internal/ads/fo;)Lcom/google/android/gms/internal/ads/m0;

    .line 45
    .line 46
    .line 47
    move-result-object v8

    .line 48
    :goto_1
    const/16 v16, 0x1

    .line 49
    .line 50
    goto/16 :goto_6

    .line 51
    .line 52
    :cond_0
    const/16 v10, 0xc

    .line 53
    .line 54
    const/4 v13, 0x0

    .line 55
    sparse-switch v8, :sswitch_data_0

    .line 56
    .line 57
    .line 58
    :goto_2
    move-object v8, v13

    .line 59
    goto :goto_1

    .line 60
    :sswitch_0
    new-instance v8, Lcom/google/android/gms/internal/ads/o0;

    .line 61
    .line 62
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->n()I

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    sget-object v10, Lcom/google/android/gms/internal/ads/yt;->c:Ljava/nio/charset/Charset;

    .line 67
    .line 68
    invoke-virtual {v0, v9, v10}, Lcom/google/android/gms/internal/ads/fo;->a(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 69
    .line 70
    .line 71
    move-result-object v9

    .line 72
    invoke-direct {v8, v9}, Lcom/google/android/gms/internal/ads/o0;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :sswitch_1
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 77
    .line 78
    .line 79
    move-result v14

    .line 80
    invoke-virtual {v0, v10}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 87
    .line 88
    .line 89
    move-result v15

    .line 90
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 91
    .line 92
    .line 93
    move-result v16

    .line 94
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 98
    .line 99
    .line 100
    move-result v17

    .line 101
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 102
    .line 103
    .line 104
    move-result v18

    .line 105
    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 106
    .line 107
    .line 108
    new-instance v13, Lcom/google/android/gms/internal/ads/k0;

    .line 109
    .line 110
    invoke-direct/range {v13 .. v18}, Lcom/google/android/gms/internal/ads/k0;-><init>(IIIII)V

    .line 111
    .line 112
    .line 113
    goto :goto_2

    .line 114
    :sswitch_2
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 115
    .line 116
    .line 117
    move-result v8

    .line 118
    invoke-virtual {v0, v9}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 122
    .line 123
    .line 124
    move-result v9

    .line 125
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 126
    .line 127
    .line 128
    move-result v13

    .line 129
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 133
    .line 134
    .line 135
    invoke-virtual {v0, v10}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 136
    .line 137
    .line 138
    new-instance v10, Lcom/google/android/gms/internal/ads/j0;

    .line 139
    .line 140
    invoke-direct {v10, v8, v9, v13}, Lcom/google/android/gms/internal/ads/j0;-><init>(III)V

    .line 141
    .line 142
    .line 143
    move-object v8, v10

    .line 144
    goto :goto_1

    .line 145
    :sswitch_3
    if-ne v6, v12, :cond_2

    .line 146
    .line 147
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 155
    .line 156
    .line 157
    move-result v9

    .line 158
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 162
    .line 163
    .line 164
    move-result v10

    .line 165
    sparse-switch v10, :sswitch_data_1

    .line 166
    .line 167
    .line 168
    move-object v14, v13

    .line 169
    goto :goto_3

    .line 170
    :sswitch_4
    const-string v14, "video/mjpeg"

    .line 171
    .line 172
    goto :goto_3

    .line 173
    :sswitch_5
    const-string v14, "video/mp43"

    .line 174
    .line 175
    goto :goto_3

    .line 176
    :sswitch_6
    const-string v14, "video/mp42"

    .line 177
    .line 178
    goto :goto_3

    .line 179
    :sswitch_7
    const-string v14, "video/avc"

    .line 180
    .line 181
    goto :goto_3

    .line 182
    :sswitch_8
    const-string v14, "video/mp4v-es"

    .line 183
    .line 184
    :goto_3
    if-nez v14, :cond_1

    .line 185
    .line 186
    const-string v8, "Ignoring track with unsupported compression "

    .line 187
    .line 188
    invoke-static {v8, v10}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 189
    .line 190
    .line 191
    goto/16 :goto_2

    .line 192
    .line 193
    :cond_1
    new-instance v10, Lcom/google/android/gms/internal/ads/S;

    .line 194
    .line 195
    invoke-direct {v10}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 196
    .line 197
    .line 198
    iput v8, v10, Lcom/google/android/gms/internal/ads/S;->q:I

    .line 199
    .line 200
    iput v9, v10, Lcom/google/android/gms/internal/ads/S;->r:I

    .line 201
    .line 202
    invoke-virtual {v10, v14}, Lcom/google/android/gms/internal/ads/S;->b(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    new-instance v8, Lcom/google/android/gms/internal/ads/n0;

    .line 206
    .line 207
    new-instance v9, Lcom/google/android/gms/internal/ads/A0;

    .line 208
    .line 209
    invoke-direct {v9, v10}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 210
    .line 211
    .line 212
    invoke-direct {v8, v9}, Lcom/google/android/gms/internal/ads/n0;-><init>(Lcom/google/android/gms/internal/ads/A0;)V

    .line 213
    .line 214
    .line 215
    goto/16 :goto_1

    .line 216
    .line 217
    :cond_2
    if-ne v6, v1, :cond_b

    .line 218
    .line 219
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->s()I

    .line 220
    .line 221
    .line 222
    move-result v8

    .line 223
    const-string v9, "audio/raw"

    .line 224
    .line 225
    const-string v10, "audio/mp4a-latm"

    .line 226
    .line 227
    if-eq v8, v1, :cond_7

    .line 228
    .line 229
    const/16 v14, 0x55

    .line 230
    .line 231
    if-eq v8, v14, :cond_6

    .line 232
    .line 233
    const/16 v14, 0xff

    .line 234
    .line 235
    if-eq v8, v14, :cond_5

    .line 236
    .line 237
    const/16 v14, 0x2000

    .line 238
    .line 239
    if-eq v8, v14, :cond_4

    .line 240
    .line 241
    const/16 v14, 0x2001

    .line 242
    .line 243
    if-eq v8, v14, :cond_3

    .line 244
    .line 245
    move-object v14, v13

    .line 246
    goto :goto_4

    .line 247
    :cond_3
    const-string v14, "audio/vnd.dts"

    .line 248
    .line 249
    goto :goto_4

    .line 250
    :cond_4
    const-string v14, "audio/ac3"

    .line 251
    .line 252
    goto :goto_4

    .line 253
    :cond_5
    move-object v14, v10

    .line 254
    goto :goto_4

    .line 255
    :cond_6
    const-string v14, "audio/mpeg"

    .line 256
    .line 257
    goto :goto_4

    .line 258
    :cond_7
    move-object v14, v9

    .line 259
    :goto_4
    if-nez v14, :cond_8

    .line 260
    .line 261
    const-string v9, "Ignoring track with unsupported format tag "

    .line 262
    .line 263
    invoke-static {v9, v8}, Lk0/a;->t(Ljava/lang/String;I)V

    .line 264
    .line 265
    .line 266
    goto/16 :goto_2

    .line 267
    .line 268
    :cond_8
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->s()I

    .line 269
    .line 270
    .line 271
    move-result v8

    .line 272
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->q()I

    .line 273
    .line 274
    .line 275
    move-result v13

    .line 276
    const/4 v15, 0x6

    .line 277
    invoke-virtual {v0, v15}, Lcom/google/android/gms/internal/ads/fo;->j(I)V

    .line 278
    .line 279
    .line 280
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->y()I

    .line 281
    .line 282
    .line 283
    move-result v15

    .line 284
    invoke-static {v15}, Lcom/google/android/gms/internal/ads/sp;->r(I)I

    .line 285
    .line 286
    .line 287
    move-result v15

    .line 288
    const/16 v16, 0x1

    .line 289
    .line 290
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/fo;->s()I

    .line 291
    .line 292
    .line 293
    move-result v1

    .line 294
    new-array v2, v1, [B

    .line 295
    .line 296
    invoke-virtual {v0, v2, v5, v1}, Lcom/google/android/gms/internal/ads/fo;->e([BII)V

    .line 297
    .line 298
    .line 299
    new-instance v5, Lcom/google/android/gms/internal/ads/S;

    .line 300
    .line 301
    invoke-direct {v5}, Lcom/google/android/gms/internal/ads/S;-><init>()V

    .line 302
    .line 303
    .line 304
    invoke-virtual {v5, v14}, Lcom/google/android/gms/internal/ads/S;->b(Ljava/lang/String;)V

    .line 305
    .line 306
    .line 307
    iput v8, v5, Lcom/google/android/gms/internal/ads/S;->y:I

    .line 308
    .line 309
    iput v13, v5, Lcom/google/android/gms/internal/ads/S;->z:I

    .line 310
    .line 311
    invoke-virtual {v9, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    .line 313
    .line 314
    move-result v8

    .line 315
    if-eqz v8, :cond_9

    .line 316
    .line 317
    if-eqz v15, :cond_9

    .line 318
    .line 319
    iput v15, v5, Lcom/google/android/gms/internal/ads/S;->A:I

    .line 320
    .line 321
    :cond_9
    invoke-virtual {v10, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 322
    .line 323
    .line 324
    move-result v8

    .line 325
    if-eqz v8, :cond_a

    .line 326
    .line 327
    if-lez v1, :cond_a

    .line 328
    .line 329
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/ru;->o(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Iu;

    .line 330
    .line 331
    .line 332
    move-result-object v1

    .line 333
    iput-object v1, v5, Lcom/google/android/gms/internal/ads/S;->n:Ljava/util/List;

    .line 334
    .line 335
    :cond_a
    new-instance v8, Lcom/google/android/gms/internal/ads/n0;

    .line 336
    .line 337
    new-instance v1, Lcom/google/android/gms/internal/ads/A0;

    .line 338
    .line 339
    invoke-direct {v1, v5}, Lcom/google/android/gms/internal/ads/A0;-><init>(Lcom/google/android/gms/internal/ads/S;)V

    .line 340
    .line 341
    .line 342
    invoke-direct {v8, v1}, Lcom/google/android/gms/internal/ads/n0;-><init>(Lcom/google/android/gms/internal/ads/A0;)V

    .line 343
    .line 344
    .line 345
    goto :goto_6

    .line 346
    :cond_b
    const/16 v16, 0x1

    .line 347
    .line 348
    sget v1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 349
    .line 350
    packed-switch v6, :pswitch_data_0

    .line 351
    .line 352
    .line 353
    const-string v1, "camera motion"

    .line 354
    .line 355
    goto :goto_5

    .line 356
    :pswitch_0
    const-string v1, "metadata"

    .line 357
    .line 358
    goto :goto_5

    .line 359
    :pswitch_1
    const-string v1, "image"

    .line 360
    .line 361
    goto :goto_5

    .line 362
    :pswitch_2
    const-string v1, "text"

    .line 363
    .line 364
    goto :goto_5

    .line 365
    :pswitch_3
    const-string v1, "video"

    .line 366
    .line 367
    goto :goto_5

    .line 368
    :pswitch_4
    const-string v1, "audio"

    .line 369
    .line 370
    goto :goto_5

    .line 371
    :pswitch_5
    const-string v1, "default"

    .line 372
    .line 373
    goto :goto_5

    .line 374
    :pswitch_6
    const-string v1, "unknown"

    .line 375
    .line 376
    goto :goto_5

    .line 377
    :pswitch_7
    const-string v1, "none"

    .line 378
    .line 379
    :goto_5
    const-string v2, "Ignoring strf box for unsupported track type: "

    .line 380
    .line 381
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v1

    .line 385
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V

    .line 386
    .line 387
    .line 388
    move-object v8, v13

    .line 389
    :goto_6
    if-eqz v8, :cond_11

    .line 390
    .line 391
    invoke-interface {v8}, Lcom/google/android/gms/internal/ads/h0;->b()I

    .line 392
    .line 393
    .line 394
    move-result v1

    .line 395
    const v2, 0x68727473

    .line 396
    .line 397
    .line 398
    if-ne v1, v2, :cond_f

    .line 399
    .line 400
    move-object v1, v8

    .line 401
    check-cast v1, Lcom/google/android/gms/internal/ads/k0;

    .line 402
    .line 403
    const v2, 0x73646976

    .line 404
    .line 405
    .line 406
    iget v1, v1, Lcom/google/android/gms/internal/ads/k0;->a:I

    .line 407
    .line 408
    if-eq v1, v2, :cond_e

    .line 409
    .line 410
    const v2, 0x73647561

    .line 411
    .line 412
    .line 413
    if-eq v1, v2, :cond_d

    .line 414
    .line 415
    const v2, 0x73747874

    .line 416
    .line 417
    .line 418
    if-eq v1, v2, :cond_c

    .line 419
    .line 420
    invoke-static {v1}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v1

    .line 424
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 425
    .line 426
    .line 427
    move-result-object v1

    .line 428
    const-string v2, "Found unsupported streamType fourCC: "

    .line 429
    .line 430
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v1

    .line 434
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V

    .line 435
    .line 436
    .line 437
    const/4 v6, -0x1

    .line 438
    goto :goto_7

    .line 439
    :cond_c
    const/4 v6, 0x3

    .line 440
    goto :goto_7

    .line 441
    :cond_d
    const/4 v6, 0x1

    .line 442
    goto :goto_7

    .line 443
    :cond_e
    const/4 v6, 0x2

    .line 444
    :cond_f
    :goto_7
    add-int/lit8 v1, v7, 0x1

    .line 445
    .line 446
    array-length v2, v3

    .line 447
    if-ge v2, v1, :cond_10

    .line 448
    .line 449
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/lu;->d(II)I

    .line 450
    .line 451
    .line 452
    move-result v2

    .line 453
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    :cond_10
    aput-object v8, v3, v7

    .line 458
    .line 459
    move v7, v1

    .line 460
    :cond_11
    invoke-virtual {v0, v11}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v0, v4}, Lcom/google/android/gms/internal/ads/fo;->h(I)V

    .line 464
    .line 465
    .line 466
    const/4 v1, 0x1

    .line 467
    const/4 v2, 0x4

    .line 468
    const/4 v5, 0x0

    .line 469
    goto/16 :goto_0

    .line 470
    .line 471
    :cond_12
    new-instance v0, Lcom/google/android/gms/internal/ads/m0;

    .line 472
    .line 473
    invoke-static {v7, v3}, Lcom/google/android/gms/internal/ads/ru;->l(I[Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Iu;

    .line 474
    .line 475
    .line 476
    move-result-object v1

    .line 477
    move/from16 v2, p0

    .line 478
    .line 479
    invoke-direct {v0, v2, v1}, Lcom/google/android/gms/internal/ads/m0;-><init>(ILcom/google/android/gms/internal/ads/Iu;)V

    .line 480
    .line 481
    .line 482
    return-object v0

    .line 483
    :sswitch_data_0
    .sparse-switch
        0x66727473 -> :sswitch_3
        0x68697661 -> :sswitch_2
        0x68727473 -> :sswitch_1
        0x6e727473 -> :sswitch_0
    .end sparse-switch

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
    :sswitch_data_1
    .sparse-switch
        0x30355844 -> :sswitch_8
        0x31435641 -> :sswitch_7
        0x31637661 -> :sswitch_7
        0x3234504d -> :sswitch_6
        0x3334504d -> :sswitch_5
        0x34363248 -> :sswitch_7
        0x34504d46 -> :sswitch_8
        0x44495633 -> :sswitch_8
        0x44495658 -> :sswitch_8
        0x47504a4d -> :sswitch_4
        0x58564944 -> :sswitch_8
        0x64697678 -> :sswitch_8
        0x67706a6d -> :sswitch_4
        0x78766964 -> :sswitch_8
    .end sparse-switch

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
    :pswitch_data_0
    .packed-switch -0x2
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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


# virtual methods
.method public final a(Ljava/lang/Class;)Lcom/google/android/gms/internal/ads/h0;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/m0;->a:Lcom/google/android/gms/internal/ads/Iu;

    .line 2
    .line 3
    iget v1, v0, Lcom/google/android/gms/internal/ads/Iu;->n:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    :cond_0
    if-ge v2, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/ads/Iu;->get(I)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v3

    .line 12
    check-cast v3, Lcom/google/android/gms/internal/ads/h0;

    .line 13
    .line 14
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    if-ne v4, p1, :cond_0

    .line 21
    .line 22
    return-object v3

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    return-object p1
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

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/m0;->b:I

    return v0
.end method
