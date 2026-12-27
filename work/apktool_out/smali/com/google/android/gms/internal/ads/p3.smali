.class public final Lcom/google/android/gms/internal/ads/p3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/F;


# instance fields
.field public a:Lcom/google/android/gms/internal/ads/H;

.field public b:Lcom/google/android/gms/internal/ads/b0;

.field public c:I

.field public d:J

.field public e:Lcom/google/android/gms/internal/ads/n3;

.field public f:I

.field public g:J


# virtual methods
.method public final c()V
    .locals 0

    .line 1
    return-void
.end method

.method public final e(JJ)V
    .locals 3

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v2, p1, v0

    .line 4
    .line 5
    if-nez v2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 p1, 0x4

    .line 10
    :goto_0
    iput p1, p0, Lcom/google/android/gms/internal/ads/p3;->c:I

    .line 11
    .line 12
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/p3;->e:Lcom/google/android/gms/internal/ads/n3;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    invoke-interface {p1, p3, p4}, Lcom/google/android/gms/internal/ads/n3;->b(J)V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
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

.method public final synthetic f()Lcom/google/android/gms/internal/ads/F;
    .locals 0

    .line 1
    return-object p0
.end method

.method public final h(Lcom/google/android/gms/internal/ads/G;Lcom/google/android/gms/internal/ads/J;)I
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    sget v1, Lcom/google/android/gms/internal/ads/sp;->a:I

    .line 9
    .line 10
    iget v1, v0, Lcom/google/android/gms/internal/ads/p3;->c:I

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, -0x1

    .line 14
    const/4 v4, 0x4

    .line 15
    const/4 v5, 0x1

    .line 16
    if-eqz v1, :cond_11

    .line 17
    .line 18
    const/4 v6, 0x2

    .line 19
    const-wide/16 v7, -0x1

    .line 20
    .line 21
    const/16 v9, 0x8

    .line 22
    .line 23
    if-eq v1, v5, :cond_f

    .line 24
    .line 25
    const/4 v10, 0x3

    .line 26
    if-eq v1, v6, :cond_5

    .line 27
    .line 28
    if-eq v1, v10, :cond_2

    .line 29
    .line 30
    iget-wide v9, v0, Lcom/google/android/gms/internal/ads/p3;->g:J

    .line 31
    .line 32
    cmp-long v1, v9, v7

    .line 33
    .line 34
    if-eqz v1, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v5, 0x0

    .line 38
    :goto_0
    invoke-static {v5}, Lcom/google/android/gms/internal/ads/K;->W(Z)V

    .line 39
    .line 40
    .line 41
    iget-wide v4, v0, Lcom/google/android/gms/internal/ads/p3;->g:J

    .line 42
    .line 43
    move-object/from16 v1, p1

    .line 44
    .line 45
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 46
    .line 47
    iget-wide v6, v1, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 48
    .line 49
    sub-long/2addr v4, v6

    .line 50
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->e:Lcom/google/android/gms/internal/ads/n3;

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    .line 54
    .line 55
    move-object/from16 v6, p1

    .line 56
    .line 57
    check-cast v6, Lcom/google/android/gms/internal/ads/B;

    .line 58
    .line 59
    invoke-interface {v1, v6, v4, v5}, Lcom/google/android/gms/internal/ads/n3;->f(Lcom/google/android/gms/internal/ads/B;J)Z

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    if-eqz v1, :cond_1

    .line 64
    .line 65
    return v3

    .line 66
    :cond_1
    return v2

    .line 67
    :cond_2
    move-object/from16 v1, p1

    .line 68
    .line 69
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 70
    .line 71
    iput v2, v1, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 72
    .line 73
    new-instance v1, Lcom/google/android/gms/internal/ads/fo;

    .line 74
    .line 75
    invoke-direct {v1, v9}, Lcom/google/android/gms/internal/ads/fo;-><init>(I)V

    .line 76
    .line 77
    .line 78
    move-object/from16 v3, p1

    .line 79
    .line 80
    check-cast v3, Lcom/google/android/gms/internal/ads/B;

    .line 81
    .line 82
    const v5, 0x64617461

    .line 83
    .line 84
    .line 85
    invoke-static {v5, v3, v1}, Lcom/google/android/gms/internal/ads/K;->J(ILcom/google/android/gms/internal/ads/B;Lcom/google/android/gms/internal/ads/fo;)Lcom/google/android/gms/internal/ads/q3;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    move-object/from16 v5, p1

    .line 90
    .line 91
    check-cast v5, Lcom/google/android/gms/internal/ads/B;

    .line 92
    .line 93
    invoke-virtual {v5, v9}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 94
    .line 95
    .line 96
    iget-wide v5, v3, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 97
    .line 98
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    iget-wide v9, v1, Lcom/google/android/gms/internal/ads/q3;->b:J

    .line 103
    .line 104
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 105
    .line 106
    .line 107
    move-result-object v1

    .line 108
    invoke-static {v5, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    iget-object v5, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 113
    .line 114
    check-cast v5, Ljava/lang/Long;

    .line 115
    .line 116
    invoke-virtual {v5}, Ljava/lang/Long;->intValue()I

    .line 117
    .line 118
    .line 119
    move-result v5

    .line 120
    iput v5, v0, Lcom/google/android/gms/internal/ads/p3;->f:I

    .line 121
    .line 122
    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 123
    .line 124
    check-cast v1, Ljava/lang/Long;

    .line 125
    .line 126
    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    .line 127
    .line 128
    .line 129
    move-result-wide v5

    .line 130
    iget-wide v9, v0, Lcom/google/android/gms/internal/ads/p3;->d:J

    .line 131
    .line 132
    cmp-long v1, v9, v7

    .line 133
    .line 134
    if-eqz v1, :cond_3

    .line 135
    .line 136
    const-wide v11, 0xffffffffL

    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    cmp-long v1, v5, v11

    .line 142
    .line 143
    if-nez v1, :cond_3

    .line 144
    .line 145
    move-wide v5, v9

    .line 146
    :cond_3
    iget v1, v0, Lcom/google/android/gms/internal/ads/p3;->f:I

    .line 147
    .line 148
    int-to-long v9, v1

    .line 149
    add-long/2addr v9, v5

    .line 150
    iput-wide v9, v0, Lcom/google/android/gms/internal/ads/p3;->g:J

    .line 151
    .line 152
    iget-wide v5, v3, Lcom/google/android/gms/internal/ads/B;->m:J

    .line 153
    .line 154
    cmp-long v1, v5, v7

    .line 155
    .line 156
    if-eqz v1, :cond_4

    .line 157
    .line 158
    cmp-long v1, v9, v5

    .line 159
    .line 160
    if-lez v1, :cond_4

    .line 161
    .line 162
    new-instance v1, Ljava/lang/StringBuilder;

    .line 163
    .line 164
    const-string v3, "Data exceeds input length: "

    .line 165
    .line 166
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v1, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 170
    .line 171
    .line 172
    const-string v3, ", "

    .line 173
    .line 174
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 175
    .line 176
    .line 177
    invoke-virtual {v1, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/jb;->x(Ljava/lang/String;)V

    .line 185
    .line 186
    .line 187
    iput-wide v5, v0, Lcom/google/android/gms/internal/ads/p3;->g:J

    .line 188
    .line 189
    move-wide v9, v5

    .line 190
    :cond_4
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->e:Lcom/google/android/gms/internal/ads/n3;

    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    .line 194
    .line 195
    iget v3, v0, Lcom/google/android/gms/internal/ads/p3;->f:I

    .line 196
    .line 197
    invoke-interface {v1, v3, v9, v10}, Lcom/google/android/gms/internal/ads/n3;->e(IJ)V

    .line 198
    .line 199
    .line 200
    iput v4, v0, Lcom/google/android/gms/internal/ads/p3;->c:I

    .line 201
    .line 202
    return v2

    .line 203
    :cond_5
    new-instance v1, Lcom/google/android/gms/internal/ads/fo;

    .line 204
    .line 205
    const/16 v3, 0x10

    .line 206
    .line 207
    invoke-direct {v1, v3}, Lcom/google/android/gms/internal/ads/fo;-><init>(I)V

    .line 208
    .line 209
    .line 210
    move-object/from16 v6, p1

    .line 211
    .line 212
    check-cast v6, Lcom/google/android/gms/internal/ads/B;

    .line 213
    .line 214
    const v7, 0x666d7420

    .line 215
    .line 216
    .line 217
    invoke-static {v7, v6, v1}, Lcom/google/android/gms/internal/ads/K;->J(ILcom/google/android/gms/internal/ads/B;Lcom/google/android/gms/internal/ads/fo;)Lcom/google/android/gms/internal/ads/q3;

    .line 218
    .line 219
    .line 220
    move-result-object v7

    .line 221
    const-wide/16 v8, 0x10

    .line 222
    .line 223
    iget-wide v11, v7, Lcom/google/android/gms/internal/ads/q3;->b:J

    .line 224
    .line 225
    cmp-long v7, v11, v8

    .line 226
    .line 227
    if-ltz v7, :cond_6

    .line 228
    .line 229
    const/4 v7, 0x1

    .line 230
    goto :goto_1

    .line 231
    :cond_6
    const/4 v7, 0x0

    .line 232
    :goto_1
    invoke-static {v7}, Lcom/google/android/gms/internal/ads/K;->W(Z)V

    .line 233
    .line 234
    .line 235
    iget-object v7, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 236
    .line 237
    move-object/from16 v8, p1

    .line 238
    .line 239
    check-cast v8, Lcom/google/android/gms/internal/ads/B;

    .line 240
    .line 241
    invoke-virtual {v8, v7, v2, v3, v2}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 242
    .line 243
    .line 244
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->s()I

    .line 248
    .line 249
    .line 250
    move-result v15

    .line 251
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->s()I

    .line 252
    .line 253
    .line 254
    move-result v16

    .line 255
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->r()I

    .line 256
    .line 257
    .line 258
    move-result v17

    .line 259
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->r()I

    .line 260
    .line 261
    .line 262
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->s()I

    .line 263
    .line 264
    .line 265
    move-result v18

    .line 266
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->s()I

    .line 267
    .line 268
    .line 269
    move-result v19

    .line 270
    long-to-int v1, v11

    .line 271
    add-int/lit8 v1, v1, -0x10

    .line 272
    .line 273
    if-lez v1, :cond_7

    .line 274
    .line 275
    new-array v3, v1, [B

    .line 276
    .line 277
    invoke-virtual {v8, v3, v2, v1, v2}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 278
    .line 279
    .line 280
    :goto_2
    move-object v14, v3

    .line 281
    goto :goto_3

    .line 282
    :cond_7
    sget-object v3, Lcom/google/android/gms/internal/ads/sp;->f:[B

    .line 283
    .line 284
    goto :goto_2

    .line 285
    :goto_3
    invoke-virtual {v6}, Lcom/google/android/gms/internal/ads/B;->a()J

    .line 286
    .line 287
    .line 288
    move-result-wide v7

    .line 289
    iget-wide v11, v6, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 290
    .line 291
    sub-long/2addr v7, v11

    .line 292
    long-to-int v1, v7

    .line 293
    invoke-virtual {v6, v1}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 294
    .line 295
    .line 296
    new-instance v23, Lcom/google/android/gms/internal/ads/t1;

    .line 297
    .line 298
    move-object/from16 v13, v23

    .line 299
    .line 300
    invoke-direct/range {v13 .. v19}, Lcom/google/android/gms/internal/ads/t1;-><init>([BIIIII)V

    .line 301
    .line 302
    .line 303
    move/from16 v1, v19

    .line 304
    .line 305
    const/16 v3, 0x11

    .line 306
    .line 307
    if-ne v15, v3, :cond_8

    .line 308
    .line 309
    new-instance v1, Lcom/google/android/gms/internal/ads/m3;

    .line 310
    .line 311
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/p3;->a:Lcom/google/android/gms/internal/ads/H;

    .line 312
    .line 313
    iget-object v4, v0, Lcom/google/android/gms/internal/ads/p3;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 314
    .line 315
    invoke-direct {v1, v3, v4, v13}, Lcom/google/android/gms/internal/ads/m3;-><init>(Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/b0;Lcom/google/android/gms/internal/ads/t1;)V

    .line 316
    .line 317
    .line 318
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->e:Lcom/google/android/gms/internal/ads/n3;

    .line 319
    .line 320
    goto/16 :goto_5

    .line 321
    .line 322
    :cond_8
    const/4 v3, 0x6

    .line 323
    if-ne v15, v3, :cond_9

    .line 324
    .line 325
    new-instance v20, Lcom/google/android/gms/internal/ads/o3;

    .line 326
    .line 327
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->a:Lcom/google/android/gms/internal/ads/H;

    .line 328
    .line 329
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/p3;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 330
    .line 331
    const-string v24, "audio/g711-alaw"

    .line 332
    .line 333
    const/16 v25, -0x1

    .line 334
    .line 335
    move-object/from16 v21, v1

    .line 336
    .line 337
    move-object/from16 v22, v3

    .line 338
    .line 339
    move-object/from16 v23, v13

    .line 340
    .line 341
    invoke-direct/range {v20 .. v25}, Lcom/google/android/gms/internal/ads/o3;-><init>(Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/b0;Lcom/google/android/gms/internal/ads/t1;Ljava/lang/String;I)V

    .line 342
    .line 343
    .line 344
    move-object/from16 v1, v20

    .line 345
    .line 346
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->e:Lcom/google/android/gms/internal/ads/n3;

    .line 347
    .line 348
    goto :goto_5

    .line 349
    :cond_9
    move-object/from16 v23, v13

    .line 350
    .line 351
    const/4 v3, 0x7

    .line 352
    if-ne v15, v3, :cond_a

    .line 353
    .line 354
    new-instance v20, Lcom/google/android/gms/internal/ads/o3;

    .line 355
    .line 356
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->a:Lcom/google/android/gms/internal/ads/H;

    .line 357
    .line 358
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/p3;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 359
    .line 360
    const-string v24, "audio/g711-mlaw"

    .line 361
    .line 362
    const/16 v25, -0x1

    .line 363
    .line 364
    move-object/from16 v21, v1

    .line 365
    .line 366
    move-object/from16 v22, v3

    .line 367
    .line 368
    invoke-direct/range {v20 .. v25}, Lcom/google/android/gms/internal/ads/o3;-><init>(Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/b0;Lcom/google/android/gms/internal/ads/t1;Ljava/lang/String;I)V

    .line 369
    .line 370
    .line 371
    move-object/from16 v1, v20

    .line 372
    .line 373
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->e:Lcom/google/android/gms/internal/ads/n3;

    .line 374
    .line 375
    goto :goto_5

    .line 376
    :cond_a
    if-eq v15, v5, :cond_d

    .line 377
    .line 378
    if-eq v15, v10, :cond_c

    .line 379
    .line 380
    const v3, 0xfffe

    .line 381
    .line 382
    .line 383
    if-eq v15, v3, :cond_d

    .line 384
    .line 385
    :cond_b
    const/16 v25, 0x0

    .line 386
    .line 387
    goto :goto_4

    .line 388
    :cond_c
    const/16 v3, 0x20

    .line 389
    .line 390
    if-ne v1, v3, :cond_b

    .line 391
    .line 392
    const/16 v25, 0x4

    .line 393
    .line 394
    goto :goto_4

    .line 395
    :cond_d
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/sp;->r(I)I

    .line 396
    .line 397
    .line 398
    move-result v4

    .line 399
    move/from16 v25, v4

    .line 400
    .line 401
    :goto_4
    if-eqz v25, :cond_e

    .line 402
    .line 403
    new-instance v20, Lcom/google/android/gms/internal/ads/o3;

    .line 404
    .line 405
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->a:Lcom/google/android/gms/internal/ads/H;

    .line 406
    .line 407
    iget-object v3, v0, Lcom/google/android/gms/internal/ads/p3;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 408
    .line 409
    const-string v24, "audio/raw"

    .line 410
    .line 411
    move-object/from16 v21, v1

    .line 412
    .line 413
    move-object/from16 v22, v3

    .line 414
    .line 415
    invoke-direct/range {v20 .. v25}, Lcom/google/android/gms/internal/ads/o3;-><init>(Lcom/google/android/gms/internal/ads/H;Lcom/google/android/gms/internal/ads/b0;Lcom/google/android/gms/internal/ads/t1;Ljava/lang/String;I)V

    .line 416
    .line 417
    .line 418
    move-object/from16 v1, v20

    .line 419
    .line 420
    iput-object v1, v0, Lcom/google/android/gms/internal/ads/p3;->e:Lcom/google/android/gms/internal/ads/n3;

    .line 421
    .line 422
    :goto_5
    iput v10, v0, Lcom/google/android/gms/internal/ads/p3;->c:I

    .line 423
    .line 424
    return v2

    .line 425
    :cond_e
    new-instance v1, Ljava/lang/StringBuilder;

    .line 426
    .line 427
    const-string v2, "Unsupported WAV format type: "

    .line 428
    .line 429
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 430
    .line 431
    .line 432
    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 433
    .line 434
    .line 435
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 436
    .line 437
    .line 438
    move-result-object v1

    .line 439
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/ua;->b(Ljava/lang/String;)Lcom/google/android/gms/internal/ads/ua;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    throw v1

    .line 444
    :cond_f
    new-instance v1, Lcom/google/android/gms/internal/ads/fo;

    .line 445
    .line 446
    invoke-direct {v1, v9}, Lcom/google/android/gms/internal/ads/fo;-><init>(I)V

    .line 447
    .line 448
    .line 449
    move-object/from16 v3, p1

    .line 450
    .line 451
    check-cast v3, Lcom/google/android/gms/internal/ads/B;

    .line 452
    .line 453
    invoke-static {v3, v1}, Lcom/google/android/gms/internal/ads/q3;->a(Lcom/google/android/gms/internal/ads/B;Lcom/google/android/gms/internal/ads/fo;)Lcom/google/android/gms/internal/ads/q3;

    .line 454
    .line 455
    .line 456
    move-result-object v4

    .line 457
    iget v5, v4, Lcom/google/android/gms/internal/ads/q3;->a:I

    .line 458
    .line 459
    const v10, 0x64733634

    .line 460
    .line 461
    .line 462
    if-eq v5, v10, :cond_10

    .line 463
    .line 464
    iput v2, v3, Lcom/google/android/gms/internal/ads/B;->p:I

    .line 465
    .line 466
    goto :goto_6

    .line 467
    :cond_10
    move-object/from16 v3, p1

    .line 468
    .line 469
    check-cast v3, Lcom/google/android/gms/internal/ads/B;

    .line 470
    .line 471
    invoke-virtual {v3, v9, v2}, Lcom/google/android/gms/internal/ads/B;->g(IZ)Z

    .line 472
    .line 473
    .line 474
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/fo;->i(I)V

    .line 475
    .line 476
    .line 477
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/fo;->a:[B

    .line 478
    .line 479
    invoke-virtual {v3, v5, v2, v9, v2}, Lcom/google/android/gms/internal/ads/B;->D([BIIZ)Z

    .line 480
    .line 481
    .line 482
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/fo;->z()J

    .line 483
    .line 484
    .line 485
    move-result-wide v7

    .line 486
    iget-wide v4, v4, Lcom/google/android/gms/internal/ads/q3;->b:J

    .line 487
    .line 488
    long-to-int v1, v4

    .line 489
    add-int/2addr v1, v9

    .line 490
    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 491
    .line 492
    .line 493
    :goto_6
    iput-wide v7, v0, Lcom/google/android/gms/internal/ads/p3;->d:J

    .line 494
    .line 495
    iput v6, v0, Lcom/google/android/gms/internal/ads/p3;->c:I

    .line 496
    .line 497
    return v2

    .line 498
    :cond_11
    move-object/from16 v1, p1

    .line 499
    .line 500
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 501
    .line 502
    iget-wide v6, v1, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 503
    .line 504
    const-wide/16 v8, 0x0

    .line 505
    .line 506
    cmp-long v1, v6, v8

    .line 507
    .line 508
    if-nez v1, :cond_12

    .line 509
    .line 510
    const/4 v1, 0x1

    .line 511
    goto :goto_7

    .line 512
    :cond_12
    const/4 v1, 0x0

    .line 513
    :goto_7
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/K;->W(Z)V

    .line 514
    .line 515
    .line 516
    iget v1, v0, Lcom/google/android/gms/internal/ads/p3;->f:I

    .line 517
    .line 518
    if-eq v1, v3, :cond_13

    .line 519
    .line 520
    move-object/from16 v3, p1

    .line 521
    .line 522
    check-cast v3, Lcom/google/android/gms/internal/ads/B;

    .line 523
    .line 524
    invoke-virtual {v3, v1}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 525
    .line 526
    .line 527
    iput v4, v0, Lcom/google/android/gms/internal/ads/p3;->c:I

    .line 528
    .line 529
    return v2

    .line 530
    :cond_13
    move-object/from16 v1, p1

    .line 531
    .line 532
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 533
    .line 534
    invoke-static {v1}, Lcom/google/android/gms/internal/ads/K;->E(Lcom/google/android/gms/internal/ads/B;)Z

    .line 535
    .line 536
    .line 537
    move-result v3

    .line 538
    if-eqz v3, :cond_14

    .line 539
    .line 540
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/B;->a()J

    .line 541
    .line 542
    .line 543
    move-result-wide v3

    .line 544
    iget-wide v6, v1, Lcom/google/android/gms/internal/ads/B;->n:J

    .line 545
    .line 546
    sub-long/2addr v3, v6

    .line 547
    move-object/from16 v1, p1

    .line 548
    .line 549
    check-cast v1, Lcom/google/android/gms/internal/ads/B;

    .line 550
    .line 551
    long-to-int v4, v3

    .line 552
    invoke-virtual {v1, v4}, Lcom/google/android/gms/internal/ads/B;->h(I)V

    .line 553
    .line 554
    .line 555
    iput v5, v0, Lcom/google/android/gms/internal/ads/p3;->c:I

    .line 556
    .line 557
    return v2

    .line 558
    :cond_14
    const-string v1, "Unsupported or unrecognized wav file type."

    .line 559
    .line 560
    const/4 v2, 0x0

    .line 561
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/ua;->a(Ljava/lang/RuntimeException;Ljava/lang/String;)Lcom/google/android/gms/internal/ads/ua;

    .line 562
    .line 563
    .line 564
    move-result-object v1

    .line 565
    throw v1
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

.method public final i(Lcom/google/android/gms/internal/ads/H;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/p3;->a:Lcom/google/android/gms/internal/ads/H;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    const/4 v1, 0x1

    .line 5
    invoke-interface {p1, v0, v1}, Lcom/google/android/gms/internal/ads/H;->r(II)Lcom/google/android/gms/internal/ads/b0;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/p3;->b:Lcom/google/android/gms/internal/ads/b0;

    .line 10
    .line 11
    invoke-interface {p1}, Lcom/google/android/gms/internal/ads/H;->q()V

    .line 12
    .line 13
    .line 14
    return-void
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
.end method

.method public final j()Ljava/util/List;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/android/gms/internal/ads/ru;->l:Lcom/google/android/gms/internal/ads/pu;

    .line 2
    .line 3
    sget-object v0, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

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

.method public final k(Lcom/google/android/gms/internal/ads/G;)Z
    .locals 0

    .line 1
    check-cast p1, Lcom/google/android/gms/internal/ads/B;

    .line 2
    .line 3
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/K;->E(Lcom/google/android/gms/internal/ads/B;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
