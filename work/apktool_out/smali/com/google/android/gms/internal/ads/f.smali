.class public final Lcom/google/android/gms/internal/ads/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/google/android/gms/internal/ads/b;

.field public final b:Lcom/google/android/gms/internal/ads/j;

.field public c:Z

.field public d:I

.field public e:J

.field public f:J

.field public g:J

.field public h:J

.field public i:Z

.field public j:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/google/android/gms/internal/ads/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/f;->a:Lcom/google/android/gms/internal/ads/b;

    .line 5
    .line 6
    new-instance p2, Lcom/google/android/gms/internal/ads/j;

    .line 7
    .line 8
    invoke-direct {p2, p1}, Lcom/google/android/gms/internal/ads/j;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/google/android/gms/internal/ads/f;->b:Lcom/google/android/gms/internal/ads/j;

    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    iput p1, p0, Lcom/google/android/gms/internal/ads/f;->d:I

    .line 15
    .line 16
    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 17
    .line 18
    .line 19
    .line 20
    .line 21
    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/f;->e:J

    .line 22
    .line 23
    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/f;->g:J

    .line 24
    .line 25
    iput-wide p1, p0, Lcom/google/android/gms/internal/ads/f;->h:J

    .line 26
    .line 27
    const/high16 p1, 0x3f800000    # 1.0f

    .line 28
    .line 29
    iput p1, p0, Lcom/google/android/gms/internal/ads/f;->j:F

    .line 30
    .line 31
    return-void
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


# virtual methods
.method public final a(JJJJZLcom/google/android/gms/internal/ads/e;)I
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-wide/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v5, p10

    .line 8
    .line 9
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    iput-wide v6, v5, Lcom/google/android/gms/internal/ads/e;->a:J

    .line 15
    .line 16
    iput-wide v6, v5, Lcom/google/android/gms/internal/ads/e;->b:J

    .line 17
    .line 18
    iget-wide v8, v0, Lcom/google/android/gms/internal/ads/f;->e:J

    .line 19
    .line 20
    cmp-long v10, v8, v6

    .line 21
    .line 22
    if-nez v10, :cond_0

    .line 23
    .line 24
    iput-wide v3, v0, Lcom/google/android/gms/internal/ads/f;->e:J

    .line 25
    .line 26
    :cond_0
    iget-wide v8, v0, Lcom/google/android/gms/internal/ads/f;->g:J

    .line 27
    .line 28
    const-wide/16 v10, -0x1

    .line 29
    .line 30
    move-wide/from16 v16, v6

    .line 31
    .line 32
    const/4 v6, 0x0

    .line 33
    const/4 v7, 0x1

    .line 34
    cmp-long v18, v8, v1

    .line 35
    .line 36
    if-eqz v18, :cond_9

    .line 37
    .line 38
    iget-object v8, v0, Lcom/google/android/gms/internal/ads/f;->b:Lcom/google/android/gms/internal/ads/j;

    .line 39
    .line 40
    const-wide/16 v18, 0x3e8

    .line 41
    .line 42
    iget-wide v14, v8, Lcom/google/android/gms/internal/ads/j;->n:J

    .line 43
    .line 44
    cmp-long v9, v14, v10

    .line 45
    .line 46
    if-eqz v9, :cond_1

    .line 47
    .line 48
    iput-wide v14, v8, Lcom/google/android/gms/internal/ads/j;->p:J

    .line 49
    .line 50
    iget-wide v14, v8, Lcom/google/android/gms/internal/ads/j;->o:J

    .line 51
    .line 52
    iput-wide v14, v8, Lcom/google/android/gms/internal/ads/j;->q:J

    .line 53
    .line 54
    :cond_1
    iget-wide v14, v8, Lcom/google/android/gms/internal/ads/j;->m:J

    .line 55
    .line 56
    const-wide/16 v20, 0x1

    .line 57
    .line 58
    add-long v14, v14, v20

    .line 59
    .line 60
    iput-wide v14, v8, Lcom/google/android/gms/internal/ads/j;->m:J

    .line 61
    .line 62
    mul-long v14, v1, v18

    .line 63
    .line 64
    iget-object v9, v8, Lcom/google/android/gms/internal/ads/j;->a:Lcom/google/android/gms/internal/ads/EG;

    .line 65
    .line 66
    move-wide/from16 v20, v10

    .line 67
    .line 68
    iget-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->a:Lcom/google/android/gms/internal/ads/DG;

    .line 69
    .line 70
    invoke-virtual {v10, v14, v15}, Lcom/google/android/gms/internal/ads/DG;->a(J)V

    .line 71
    .line 72
    .line 73
    iget-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->a:Lcom/google/android/gms/internal/ads/DG;

    .line 74
    .line 75
    invoke-virtual {v10}, Lcom/google/android/gms/internal/ads/DG;->c()Z

    .line 76
    .line 77
    .line 78
    move-result v10

    .line 79
    if-eqz v10, :cond_3

    .line 80
    .line 81
    iput-boolean v6, v9, Lcom/google/android/gms/internal/ads/EG;->c:Z

    .line 82
    .line 83
    :cond_2
    const-wide/16 v22, 0x0

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_3
    iget-wide v10, v9, Lcom/google/android/gms/internal/ads/EG;->d:J

    .line 87
    .line 88
    cmp-long v22, v10, v16

    .line 89
    .line 90
    if-eqz v22, :cond_2

    .line 91
    .line 92
    iget-boolean v10, v9, Lcom/google/android/gms/internal/ads/EG;->c:Z

    .line 93
    .line 94
    if-eqz v10, :cond_5

    .line 95
    .line 96
    iget-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->b:Lcom/google/android/gms/internal/ads/DG;

    .line 97
    .line 98
    const-wide/16 v22, 0x0

    .line 99
    .line 100
    iget-wide v12, v10, Lcom/google/android/gms/internal/ads/DG;->d:J

    .line 101
    .line 102
    cmp-long v11, v12, v22

    .line 103
    .line 104
    if-nez v11, :cond_4

    .line 105
    .line 106
    const/4 v10, 0x0

    .line 107
    goto :goto_0

    .line 108
    :cond_4
    add-long v12, v12, v20

    .line 109
    .line 110
    const-wide/16 v24, 0xf

    .line 111
    .line 112
    rem-long v12, v12, v24

    .line 113
    .line 114
    long-to-int v11, v12

    .line 115
    iget-object v10, v10, Lcom/google/android/gms/internal/ads/DG;->g:[Z

    .line 116
    .line 117
    aget-boolean v10, v10, v11

    .line 118
    .line 119
    :goto_0
    if-eqz v10, :cond_6

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :cond_5
    const-wide/16 v22, 0x0

    .line 123
    .line 124
    :goto_1
    iget-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->b:Lcom/google/android/gms/internal/ads/DG;

    .line 125
    .line 126
    invoke-virtual {v10}, Lcom/google/android/gms/internal/ads/DG;->b()V

    .line 127
    .line 128
    .line 129
    iget-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->b:Lcom/google/android/gms/internal/ads/DG;

    .line 130
    .line 131
    iget-wide v11, v9, Lcom/google/android/gms/internal/ads/EG;->d:J

    .line 132
    .line 133
    invoke-virtual {v10, v11, v12}, Lcom/google/android/gms/internal/ads/DG;->a(J)V

    .line 134
    .line 135
    .line 136
    :cond_6
    iput-boolean v7, v9, Lcom/google/android/gms/internal/ads/EG;->c:Z

    .line 137
    .line 138
    iget-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->b:Lcom/google/android/gms/internal/ads/DG;

    .line 139
    .line 140
    invoke-virtual {v10, v14, v15}, Lcom/google/android/gms/internal/ads/DG;->a(J)V

    .line 141
    .line 142
    .line 143
    :goto_2
    iget-boolean v10, v9, Lcom/google/android/gms/internal/ads/EG;->c:Z

    .line 144
    .line 145
    if-eqz v10, :cond_7

    .line 146
    .line 147
    iget-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->b:Lcom/google/android/gms/internal/ads/DG;

    .line 148
    .line 149
    invoke-virtual {v10}, Lcom/google/android/gms/internal/ads/DG;->c()Z

    .line 150
    .line 151
    .line 152
    move-result v10

    .line 153
    if-eqz v10, :cond_7

    .line 154
    .line 155
    iget-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->a:Lcom/google/android/gms/internal/ads/DG;

    .line 156
    .line 157
    iget-object v11, v9, Lcom/google/android/gms/internal/ads/EG;->b:Lcom/google/android/gms/internal/ads/DG;

    .line 158
    .line 159
    iput-object v11, v9, Lcom/google/android/gms/internal/ads/EG;->a:Lcom/google/android/gms/internal/ads/DG;

    .line 160
    .line 161
    iput-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->b:Lcom/google/android/gms/internal/ads/DG;

    .line 162
    .line 163
    iput-boolean v6, v9, Lcom/google/android/gms/internal/ads/EG;->c:Z

    .line 164
    .line 165
    :cond_7
    iput-wide v14, v9, Lcom/google/android/gms/internal/ads/EG;->d:J

    .line 166
    .line 167
    iget-object v10, v9, Lcom/google/android/gms/internal/ads/EG;->a:Lcom/google/android/gms/internal/ads/DG;

    .line 168
    .line 169
    invoke-virtual {v10}, Lcom/google/android/gms/internal/ads/DG;->c()Z

    .line 170
    .line 171
    .line 172
    move-result v10

    .line 173
    if-eqz v10, :cond_8

    .line 174
    .line 175
    const/4 v10, 0x0

    .line 176
    goto :goto_3

    .line 177
    :cond_8
    iget v10, v9, Lcom/google/android/gms/internal/ads/EG;->e:I

    .line 178
    .line 179
    add-int/2addr v10, v7

    .line 180
    :goto_3
    iput v10, v9, Lcom/google/android/gms/internal/ads/EG;->e:I

    .line 181
    .line 182
    invoke-virtual {v8}, Lcom/google/android/gms/internal/ads/j;->c()V

    .line 183
    .line 184
    .line 185
    iput-wide v1, v0, Lcom/google/android/gms/internal/ads/f;->g:J

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_9
    move-wide/from16 v20, v10

    .line 189
    .line 190
    const-wide/16 v18, 0x3e8

    .line 191
    .line 192
    const-wide/16 v22, 0x0

    .line 193
    .line 194
    :goto_4
    sub-long/2addr v1, v3

    .line 195
    iget v8, v0, Lcom/google/android/gms/internal/ads/f;->j:F

    .line 196
    .line 197
    float-to-double v8, v8

    .line 198
    iget-boolean v10, v0, Lcom/google/android/gms/internal/ads/f;->c:Z

    .line 199
    .line 200
    long-to-double v1, v1

    .line 201
    div-double/2addr v1, v8

    .line 202
    double-to-long v1, v1

    .line 203
    if-eqz v10, :cond_a

    .line 204
    .line 205
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 206
    .line 207
    .line 208
    move-result-wide v8

    .line 209
    invoke-static {v8, v9}, Lcom/google/android/gms/internal/ads/sp;->u(J)J

    .line 210
    .line 211
    .line 212
    move-result-wide v8

    .line 213
    sub-long v8, v8, p5

    .line 214
    .line 215
    sub-long/2addr v1, v8

    .line 216
    :cond_a
    iput-wide v1, v5, Lcom/google/android/gms/internal/ads/e;->a:J

    .line 217
    .line 218
    iget-wide v8, v0, Lcom/google/android/gms/internal/ads/f;->h:J

    .line 219
    .line 220
    const-wide/16 v10, -0x7530

    .line 221
    .line 222
    const/4 v12, 0x3

    .line 223
    const/4 v13, 0x2

    .line 224
    cmp-long v14, v8, v16

    .line 225
    .line 226
    if-eqz v14, :cond_b

    .line 227
    .line 228
    iget-boolean v8, v0, Lcom/google/android/gms/internal/ads/f;->i:Z

    .line 229
    .line 230
    if-nez v8, :cond_b

    .line 231
    .line 232
    goto :goto_6

    .line 233
    :cond_b
    iget v8, v0, Lcom/google/android/gms/internal/ads/f;->d:I

    .line 234
    .line 235
    if-eqz v8, :cond_e

    .line 236
    .line 237
    if-eq v8, v7, :cond_f

    .line 238
    .line 239
    if-eq v8, v13, :cond_d

    .line 240
    .line 241
    if-ne v8, v12, :cond_c

    .line 242
    .line 243
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 244
    .line 245
    .line 246
    move-result-wide v8

    .line 247
    invoke-static {v8, v9}, Lcom/google/android/gms/internal/ads/sp;->u(J)J

    .line 248
    .line 249
    .line 250
    move-result-wide v8

    .line 251
    iget-wide v14, v0, Lcom/google/android/gms/internal/ads/f;->f:J

    .line 252
    .line 253
    sub-long/2addr v8, v14

    .line 254
    iget-boolean v14, v0, Lcom/google/android/gms/internal/ads/f;->c:Z

    .line 255
    .line 256
    if-eqz v14, :cond_10

    .line 257
    .line 258
    cmp-long v14, v1, v10

    .line 259
    .line 260
    if-gez v14, :cond_10

    .line 261
    .line 262
    const-wide/32 v1, 0x186a0

    .line 263
    .line 264
    .line 265
    cmp-long v14, v8, v1

    .line 266
    .line 267
    if-lez v14, :cond_10

    .line 268
    .line 269
    goto :goto_5

    .line 270
    :cond_c
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 271
    .line 272
    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    .line 273
    .line 274
    .line 275
    throw v1

    .line 276
    :cond_d
    cmp-long v1, v3, p7

    .line 277
    .line 278
    if-ltz v1, :cond_10

    .line 279
    .line 280
    goto :goto_5

    .line 281
    :cond_e
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/f;->c:Z

    .line 282
    .line 283
    if-eqz v1, :cond_10

    .line 284
    .line 285
    :cond_f
    :goto_5
    return v6

    .line 286
    :cond_10
    :goto_6
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/f;->c:Z

    .line 287
    .line 288
    if-eqz v1, :cond_24

    .line 289
    .line 290
    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/f;->e:J

    .line 291
    .line 292
    cmp-long v8, v3, v1

    .line 293
    .line 294
    if-nez v8, :cond_11

    .line 295
    .line 296
    goto/16 :goto_10

    .line 297
    .line 298
    :cond_11
    iget-object v1, v0, Lcom/google/android/gms/internal/ads/f;->b:Lcom/google/android/gms/internal/ads/j;

    .line 299
    .line 300
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 301
    .line 302
    .line 303
    move-result-wide v8

    .line 304
    iget-wide v14, v5, Lcom/google/android/gms/internal/ads/e;->a:J

    .line 305
    .line 306
    invoke-static {v14, v15}, Ljava/lang/Long;->signum(J)I

    .line 307
    .line 308
    .line 309
    mul-long v14, v14, v18

    .line 310
    .line 311
    add-long/2addr v14, v8

    .line 312
    const/16 v24, 0x1

    .line 313
    .line 314
    iget-wide v6, v1, Lcom/google/android/gms/internal/ads/j;->p:J

    .line 315
    .line 316
    cmp-long v25, v6, v20

    .line 317
    .line 318
    if-eqz v25, :cond_15

    .line 319
    .line 320
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/j;->a:Lcom/google/android/gms/internal/ads/EG;

    .line 321
    .line 322
    iget-object v6, v6, Lcom/google/android/gms/internal/ads/EG;->a:Lcom/google/android/gms/internal/ads/DG;

    .line 323
    .line 324
    invoke-virtual {v6}, Lcom/google/android/gms/internal/ads/DG;->c()Z

    .line 325
    .line 326
    .line 327
    move-result v6

    .line 328
    if-eqz v6, :cond_15

    .line 329
    .line 330
    iget-object v6, v1, Lcom/google/android/gms/internal/ads/j;->a:Lcom/google/android/gms/internal/ads/EG;

    .line 331
    .line 332
    iget-object v7, v6, Lcom/google/android/gms/internal/ads/EG;->a:Lcom/google/android/gms/internal/ads/DG;

    .line 333
    .line 334
    invoke-virtual {v7}, Lcom/google/android/gms/internal/ads/DG;->c()Z

    .line 335
    .line 336
    .line 337
    move-result v7

    .line 338
    if-eqz v7, :cond_13

    .line 339
    .line 340
    iget-object v6, v6, Lcom/google/android/gms/internal/ads/EG;->a:Lcom/google/android/gms/internal/ads/DG;

    .line 341
    .line 342
    iget-wide v2, v6, Lcom/google/android/gms/internal/ads/DG;->e:J

    .line 343
    .line 344
    cmp-long v4, v2, v22

    .line 345
    .line 346
    if-nez v4, :cond_12

    .line 347
    .line 348
    move-wide/from16 v6, v22

    .line 349
    .line 350
    goto :goto_7

    .line 351
    :cond_12
    iget-wide v6, v6, Lcom/google/android/gms/internal/ads/DG;->f:J

    .line 352
    .line 353
    div-long/2addr v6, v2

    .line 354
    goto :goto_7

    .line 355
    :cond_13
    move-wide/from16 v6, v16

    .line 356
    .line 357
    :goto_7
    iget-wide v2, v1, Lcom/google/android/gms/internal/ads/j;->q:J

    .line 358
    .line 359
    move-wide/from16 p5, v10

    .line 360
    .line 361
    iget-wide v10, v1, Lcom/google/android/gms/internal/ads/j;->m:J

    .line 362
    .line 363
    const/16 p2, 0x3

    .line 364
    .line 365
    const/4 v4, 0x2

    .line 366
    iget-wide v12, v1, Lcom/google/android/gms/internal/ads/j;->p:J

    .line 367
    .line 368
    sub-long/2addr v10, v12

    .line 369
    mul-long v10, v10, v6

    .line 370
    .line 371
    iget v6, v1, Lcom/google/android/gms/internal/ads/j;->i:F

    .line 372
    .line 373
    long-to-float v7, v10

    .line 374
    div-float/2addr v7, v6

    .line 375
    float-to-long v6, v7

    .line 376
    add-long/2addr v2, v6

    .line 377
    sub-long v6, v14, v2

    .line 378
    .line 379
    invoke-static {v6, v7}, Ljava/lang/Math;->abs(J)J

    .line 380
    .line 381
    .line 382
    move-result-wide v6

    .line 383
    const-wide/32 v10, 0x1312d00

    .line 384
    .line 385
    .line 386
    cmp-long v12, v6, v10

    .line 387
    .line 388
    if-lez v12, :cond_14

    .line 389
    .line 390
    move-wide/from16 v6, v22

    .line 391
    .line 392
    iput-wide v6, v1, Lcom/google/android/gms/internal/ads/j;->m:J

    .line 393
    .line 394
    move-wide/from16 v2, v20

    .line 395
    .line 396
    iput-wide v2, v1, Lcom/google/android/gms/internal/ads/j;->p:J

    .line 397
    .line 398
    iput-wide v2, v1, Lcom/google/android/gms/internal/ads/j;->n:J

    .line 399
    .line 400
    goto :goto_8

    .line 401
    :cond_14
    move-wide v14, v2

    .line 402
    goto :goto_8

    .line 403
    :cond_15
    move-wide/from16 p5, v10

    .line 404
    .line 405
    const/16 p2, 0x3

    .line 406
    .line 407
    const/4 v4, 0x2

    .line 408
    :goto_8
    iget-wide v2, v1, Lcom/google/android/gms/internal/ads/j;->m:J

    .line 409
    .line 410
    iput-wide v2, v1, Lcom/google/android/gms/internal/ads/j;->n:J

    .line 411
    .line 412
    iput-wide v14, v1, Lcom/google/android/gms/internal/ads/j;->o:J

    .line 413
    .line 414
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/j;->c:Lcom/google/android/gms/internal/ads/i;

    .line 415
    .line 416
    if-eqz v2, :cond_19

    .line 417
    .line 418
    iget-wide v6, v1, Lcom/google/android/gms/internal/ads/j;->k:J

    .line 419
    .line 420
    cmp-long v3, v6, v16

    .line 421
    .line 422
    if-nez v3, :cond_16

    .line 423
    .line 424
    goto :goto_b

    .line 425
    :cond_16
    iget-wide v2, v2, Lcom/google/android/gms/internal/ads/i;->k:J

    .line 426
    .line 427
    cmp-long v6, v2, v16

    .line 428
    .line 429
    if-eqz v6, :cond_19

    .line 430
    .line 431
    iget-wide v6, v1, Lcom/google/android/gms/internal/ads/j;->k:J

    .line 432
    .line 433
    sub-long v10, v14, v2

    .line 434
    .line 435
    div-long/2addr v10, v6

    .line 436
    mul-long v10, v10, v6

    .line 437
    .line 438
    add-long/2addr v10, v2

    .line 439
    cmp-long v2, v14, v10

    .line 440
    .line 441
    if-gtz v2, :cond_17

    .line 442
    .line 443
    sub-long v2, v10, v6

    .line 444
    .line 445
    goto :goto_9

    .line 446
    :cond_17
    add-long/2addr v6, v10

    .line 447
    move-wide v2, v10

    .line 448
    move-wide v10, v6

    .line 449
    :goto_9
    iget-wide v6, v1, Lcom/google/android/gms/internal/ads/j;->l:J

    .line 450
    .line 451
    sub-long v12, v10, v14

    .line 452
    .line 453
    sub-long/2addr v14, v2

    .line 454
    cmp-long v1, v12, v14

    .line 455
    .line 456
    if-gez v1, :cond_18

    .line 457
    .line 458
    goto :goto_a

    .line 459
    :cond_18
    move-wide v10, v2

    .line 460
    :goto_a
    sub-long v14, v10, v6

    .line 461
    .line 462
    :cond_19
    :goto_b
    iput-wide v14, v5, Lcom/google/android/gms/internal/ads/e;->b:J

    .line 463
    .line 464
    sub-long/2addr v14, v8

    .line 465
    div-long v14, v14, v18

    .line 466
    .line 467
    iput-wide v14, v5, Lcom/google/android/gms/internal/ads/e;->a:J

    .line 468
    .line 469
    iget-wide v1, v0, Lcom/google/android/gms/internal/ads/f;->h:J

    .line 470
    .line 471
    cmp-long v3, v1, v16

    .line 472
    .line 473
    if-eqz v3, :cond_1a

    .line 474
    .line 475
    iget-boolean v1, v0, Lcom/google/android/gms/internal/ads/f;->i:Z

    .line 476
    .line 477
    if-nez v1, :cond_1a

    .line 478
    .line 479
    const/4 v1, 0x1

    .line 480
    goto :goto_c

    .line 481
    :cond_1a
    const/4 v1, 0x0

    .line 482
    :goto_c
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/f;->a:Lcom/google/android/gms/internal/ads/b;

    .line 483
    .line 484
    const-wide/32 v6, -0x7a120

    .line 485
    .line 486
    .line 487
    cmp-long v3, v14, v6

    .line 488
    .line 489
    if-gez v3, :cond_20

    .line 490
    .line 491
    if-nez p9, :cond_20

    .line 492
    .line 493
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/VE;->s:Lcom/google/android/gms/internal/ads/PF;

    .line 494
    .line 495
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 496
    .line 497
    .line 498
    iget-wide v6, v2, Lcom/google/android/gms/internal/ads/VE;->u:J

    .line 499
    .line 500
    sub-long v6, p3, v6

    .line 501
    .line 502
    invoke-interface {v3, v6, v7}, Lcom/google/android/gms/internal/ads/PF;->b(J)I

    .line 503
    .line 504
    .line 505
    move-result v3

    .line 506
    if-nez v3, :cond_1b

    .line 507
    .line 508
    const/4 v6, 0x0

    .line 509
    goto :goto_e

    .line 510
    :cond_1b
    if-eqz v1, :cond_1c

    .line 511
    .line 512
    iget-object v6, v2, Lcom/google/android/gms/internal/ads/VE;->z0:Lcom/google/android/gms/internal/ads/KC;

    .line 513
    .line 514
    iget v7, v6, Lcom/google/android/gms/internal/ads/KC;->d:I

    .line 515
    .line 516
    add-int/2addr v7, v3

    .line 517
    iput v7, v6, Lcom/google/android/gms/internal/ads/KC;->d:I

    .line 518
    .line 519
    iget v3, v6, Lcom/google/android/gms/internal/ads/KC;->f:I

    .line 520
    .line 521
    iget v7, v2, Lcom/google/android/gms/internal/ads/b;->Y0:I

    .line 522
    .line 523
    add-int/2addr v3, v7

    .line 524
    iput v3, v6, Lcom/google/android/gms/internal/ads/KC;->f:I

    .line 525
    .line 526
    goto :goto_d

    .line 527
    :cond_1c
    iget-object v6, v2, Lcom/google/android/gms/internal/ads/VE;->z0:Lcom/google/android/gms/internal/ads/KC;

    .line 528
    .line 529
    iget v7, v6, Lcom/google/android/gms/internal/ads/KC;->j:I

    .line 530
    .line 531
    add-int/lit8 v7, v7, 0x1

    .line 532
    .line 533
    iput v7, v6, Lcom/google/android/gms/internal/ads/KC;->j:I

    .line 534
    .line 535
    iget v6, v2, Lcom/google/android/gms/internal/ads/b;->Y0:I

    .line 536
    .line 537
    invoke-virtual {v2, v3, v6}, Lcom/google/android/gms/internal/ads/b;->r0(II)V

    .line 538
    .line 539
    .line 540
    :goto_d
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/VE;->B()Z

    .line 541
    .line 542
    .line 543
    move-result v3

    .line 544
    if-eqz v3, :cond_1d

    .line 545
    .line 546
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/VE;->u()V

    .line 547
    .line 548
    .line 549
    :cond_1d
    iget-boolean v3, v2, Lcom/google/android/gms/internal/ads/b;->M0:Z

    .line 550
    .line 551
    if-eqz v3, :cond_1e

    .line 552
    .line 553
    iget-object v2, v2, Lcom/google/android/gms/internal/ads/b;->H0:Lcom/google/android/gms/internal/ads/BG;

    .line 554
    .line 555
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/BG;->a()V

    .line 556
    .line 557
    .line 558
    :cond_1e
    const/4 v6, 0x1

    .line 559
    :goto_e
    if-nez v6, :cond_1f

    .line 560
    .line 561
    goto :goto_f

    .line 562
    :cond_1f
    const/4 v1, 0x4

    .line 563
    return v1

    .line 564
    :cond_20
    :goto_f
    iget-wide v2, v5, Lcom/google/android/gms/internal/ads/e;->a:J

    .line 565
    .line 566
    cmp-long v5, v2, p5

    .line 567
    .line 568
    if-gez v5, :cond_22

    .line 569
    .line 570
    if-nez p9, :cond_22

    .line 571
    .line 572
    if-eqz v1, :cond_21

    .line 573
    .line 574
    return p2

    .line 575
    :cond_21
    return v4

    .line 576
    :cond_22
    const-wide/32 v4, 0xc350

    .line 577
    .line 578
    .line 579
    cmp-long v1, v2, v4

    .line 580
    .line 581
    if-lez v1, :cond_23

    .line 582
    .line 583
    goto :goto_10

    .line 584
    :cond_23
    return v24

    .line 585
    :cond_24
    :goto_10
    const/4 v1, 0x5

    .line 586
    return v1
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
.end method

.method public final b()V
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/f;->c:Z

    .line 3
    .line 4
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    .line 5
    .line 6
    .line 7
    move-result-wide v1

    .line 8
    invoke-static {v1, v2}, Lcom/google/android/gms/internal/ads/sp;->u(J)J

    .line 9
    .line 10
    .line 11
    move-result-wide v1

    .line 12
    iput-wide v1, p0, Lcom/google/android/gms/internal/ads/f;->f:J

    .line 13
    .line 14
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/f;->b:Lcom/google/android/gms/internal/ads/j;

    .line 15
    .line 16
    iput-boolean v0, v1, Lcom/google/android/gms/internal/ads/j;->d:Z

    .line 17
    .line 18
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    iput-wide v2, v1, Lcom/google/android/gms/internal/ads/j;->m:J

    .line 21
    .line 22
    const-wide/16 v2, -0x1

    .line 23
    .line 24
    iput-wide v2, v1, Lcom/google/android/gms/internal/ads/j;->p:J

    .line 25
    .line 26
    iput-wide v2, v1, Lcom/google/android/gms/internal/ads/j;->n:J

    .line 27
    .line 28
    const/4 v2, 0x0

    .line 29
    iget-object v3, v1, Lcom/google/android/gms/internal/ads/j;->b:Lcom/google/android/gms/internal/ads/h;

    .line 30
    .line 31
    if-eqz v3, :cond_0

    .line 32
    .line 33
    iget-object v4, v1, Lcom/google/android/gms/internal/ads/j;->c:Lcom/google/android/gms/internal/ads/i;

    .line 34
    .line 35
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 36
    .line 37
    .line 38
    iget-object v4, v4, Lcom/google/android/gms/internal/ads/i;->l:Landroid/os/Handler;

    .line 39
    .line 40
    invoke-virtual {v4, v0}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 41
    .line 42
    .line 43
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/K;->w(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    new-instance v4, Landroid/os/Handler;

    .line 51
    .line 52
    const/4 v5, 0x0

    .line 53
    invoke-direct {v4, v0, v5}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 54
    .line 55
    .line 56
    iget-object v0, v3, Lcom/google/android/gms/internal/ads/h;->a:Landroid/hardware/display/DisplayManager;

    .line 57
    .line 58
    invoke-virtual {v0, v3, v4}, Landroid/hardware/display/DisplayManager;->registerDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Handler;)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v2}, Landroid/hardware/display/DisplayManager;->getDisplay(I)Landroid/view/Display;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v3, v3, Lcom/google/android/gms/internal/ads/h;->b:Lcom/google/android/gms/internal/ads/j;

    .line 66
    .line 67
    invoke-static {v3, v0}, Lcom/google/android/gms/internal/ads/j;->a(Lcom/google/android/gms/internal/ads/j;Landroid/view/Display;)V

    .line 68
    .line 69
    .line 70
    :cond_0
    invoke-virtual {v1, v2}, Lcom/google/android/gms/internal/ads/j;->d(Z)V

    .line 71
    .line 72
    .line 73
    return-void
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

.method public final c()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/google/android/gms/internal/ads/f;->c:Z

    .line 3
    .line 4
    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    .line 5
    .line 6
    .line 7
    .line 8
    .line 9
    iput-wide v1, p0, Lcom/google/android/gms/internal/ads/f;->h:J

    .line 10
    .line 11
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/f;->b:Lcom/google/android/gms/internal/ads/j;

    .line 12
    .line 13
    iput-boolean v0, v1, Lcom/google/android/gms/internal/ads/j;->d:Z

    .line 14
    .line 15
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/j;->b:Lcom/google/android/gms/internal/ads/h;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/h;->a:Landroid/hardware/display/DisplayManager;

    .line 20
    .line 21
    invoke-virtual {v2, v0}, Landroid/hardware/display/DisplayManager;->unregisterDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;)V

    .line 22
    .line 23
    .line 24
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/j;->c:Lcom/google/android/gms/internal/ads/i;

    .line 25
    .line 26
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 27
    .line 28
    .line 29
    iget-object v0, v0, Lcom/google/android/gms/internal/ads/i;->l:Landroid/os/Handler;

    .line 30
    .line 31
    const/4 v2, 0x2

    .line 32
    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/j;->b()V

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

.method public final d(F)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/f;->b:Lcom/google/android/gms/internal/ads/j;

    .line 2
    .line 3
    iput p1, v0, Lcom/google/android/gms/internal/ads/j;->f:F

    .line 4
    .line 5
    iget-object p1, v0, Lcom/google/android/gms/internal/ads/j;->a:Lcom/google/android/gms/internal/ads/EG;

    .line 6
    .line 7
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/EG;->a:Lcom/google/android/gms/internal/ads/DG;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/DG;->b()V

    .line 10
    .line 11
    .line 12
    iget-object v1, p1, Lcom/google/android/gms/internal/ads/EG;->b:Lcom/google/android/gms/internal/ads/DG;

    .line 13
    .line 14
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/DG;->b()V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    iput-boolean v1, p1, Lcom/google/android/gms/internal/ads/EG;->c:Z

    .line 19
    .line 20
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
    iput-wide v2, p1, Lcom/google/android/gms/internal/ads/EG;->d:J

    .line 26
    .line 27
    iput v1, p1, Lcom/google/android/gms/internal/ads/EG;->e:I

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/j;->c()V

    .line 30
    .line 31
    .line 32
    return-void
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final e(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/f;->d:I

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/google/android/gms/internal/ads/f;->d:I

    .line 8
    .line 9
    return-void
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
