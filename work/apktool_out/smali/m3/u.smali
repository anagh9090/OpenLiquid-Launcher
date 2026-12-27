.class public final Lm3/u;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:[Lm3/m;

.field public final c:Landroid/graphics/Path;

.field public d:I

.field public e:I

.field public f:F

.field public final g:[I

.field public final h:[I

.field public final i:[F

.field public final j:[F

.field public final k:[F

.field public final l:[F

.field public final m:[F

.field public final n:[I

.field public final o:[I

.field public final p:[I

.field public final q:[Landroid/graphics/Bitmap;

.field public final r:[I


# direct methods
.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Path;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lm3/u;->c:Landroid/graphics/Path;

    .line 10
    .line 11
    const/4 v0, -0x1

    .line 12
    iput v0, p0, Lm3/u;->d:I

    .line 13
    .line 14
    iput v0, p0, Lm3/u;->e:I

    .line 15
    .line 16
    const/high16 v0, -0x40800000    # -1.0f

    .line 17
    .line 18
    iput v0, p0, Lm3/u;->f:F

    .line 19
    .line 20
    const/4 v0, 0x2

    .line 21
    new-array v0, v0, [I

    .line 22
    .line 23
    iput-object v0, p0, Lm3/u;->r:[I

    .line 24
    .line 25
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    const/4 p1, 0x1

    .line 29
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    iput p1, p0, Lm3/u;->a:I

    .line 34
    .line 35
    new-array p2, p1, [Lm3/m;

    .line 36
    .line 37
    iput-object p2, p0, Lm3/u;->b:[Lm3/m;

    .line 38
    .line 39
    new-array p2, p1, [I

    .line 40
    .line 41
    iput-object p2, p0, Lm3/u;->g:[I

    .line 42
    .line 43
    new-array p2, p1, [I

    .line 44
    .line 45
    iput-object p2, p0, Lm3/u;->h:[I

    .line 46
    .line 47
    new-array p2, p1, [F

    .line 48
    .line 49
    iput-object p2, p0, Lm3/u;->i:[F

    .line 50
    .line 51
    new-array p2, p1, [F

    .line 52
    .line 53
    iput-object p2, p0, Lm3/u;->j:[F

    .line 54
    .line 55
    new-array p2, p1, [F

    .line 56
    .line 57
    iput-object p2, p0, Lm3/u;->k:[F

    .line 58
    .line 59
    new-array p2, p1, [F

    .line 60
    .line 61
    iput-object p2, p0, Lm3/u;->l:[F

    .line 62
    .line 63
    new-array p2, p1, [F

    .line 64
    .line 65
    iput-object p2, p0, Lm3/u;->m:[F

    .line 66
    .line 67
    new-array p2, p1, [I

    .line 68
    .line 69
    iput-object p2, p0, Lm3/u;->n:[I

    .line 70
    .line 71
    new-array p2, p1, [I

    .line 72
    .line 73
    iput-object p2, p0, Lm3/u;->o:[I

    .line 74
    .line 75
    new-array p2, p1, [I

    .line 76
    .line 77
    iput-object p2, p0, Lm3/u;->p:[I

    .line 78
    .line 79
    new-array p1, p1, [Landroid/graphics/Bitmap;

    .line 80
    .line 81
    iput-object p1, p0, Lm3/u;->q:[Landroid/graphics/Bitmap;

    .line 82
    .line 83
    invoke-virtual {p0}, Lm3/u;->d()V

    .line 84
    .line 85
    .line 86
    return-void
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
.end method


# virtual methods
.method public final a(Landroid/graphics/Canvas;IFFIIFFFFLm3/e;)Z
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v2, p2

    .line 6
    .line 7
    move/from16 v3, p3

    .line 8
    .line 9
    move/from16 v4, p4

    .line 10
    .line 11
    move/from16 v5, p5

    .line 12
    .line 13
    move/from16 v6, p6

    .line 14
    .line 15
    move-object/from16 v7, p11

    .line 16
    .line 17
    sget-object v8, Lcom/anagh/openliquid/internal/BubbleTextView;->x1:Landroid/util/SparseArray;

    .line 18
    .line 19
    invoke-static {}, Lw3/b;->q()Z

    .line 20
    .line 21
    .line 22
    move-result v8

    .line 23
    const/4 v9, 0x0

    .line 24
    if-eqz v8, :cond_17

    .line 25
    .line 26
    if-lez v5, :cond_17

    .line 27
    .line 28
    if-gtz v6, :cond_0

    .line 29
    .line 30
    goto/16 :goto_a

    .line 31
    .line 32
    :cond_0
    iget-object v11, v7, Lm3/e;->a:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    if-eqz v11, :cond_17

    .line 35
    .line 36
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 37
    .line 38
    .line 39
    move-result v8

    .line 40
    if-eqz v8, :cond_1

    .line 41
    .line 42
    goto/16 :goto_a

    .line 43
    .line 44
    :cond_1
    if-ltz v2, :cond_2

    .line 45
    .line 46
    iget v8, v0, Lm3/u;->a:I

    .line 47
    .line 48
    if-ge v2, v8, :cond_2

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_2
    const/4 v2, 0x0

    .line 52
    :goto_0
    if-ltz v2, :cond_7

    .line 53
    .line 54
    iget v10, v0, Lm3/u;->a:I

    .line 55
    .line 56
    if-lt v2, v10, :cond_3

    .line 57
    .line 58
    goto :goto_3

    .line 59
    :cond_3
    iget-object v10, v0, Lm3/u;->b:[Lm3/m;

    .line 60
    .line 61
    aget-object v12, v10, v2

    .line 62
    .line 63
    if-nez v12, :cond_6

    .line 64
    .line 65
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 66
    .line 67
    const/16 v13, 0x21

    .line 68
    .line 69
    if-lt v12, v13, :cond_4

    .line 70
    .line 71
    const/4 v12, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    const/4 v12, 0x2

    .line 74
    :goto_1
    invoke-static {v12}, Lm3/n;->e(I)Lm3/m;

    .line 75
    .line 76
    .line 77
    move-result-object v12

    .line 78
    instance-of v13, v12, Lm3/y;

    .line 79
    .line 80
    if-eqz v13, :cond_5

    .line 81
    .line 82
    move-object v13, v12

    .line 83
    check-cast v13, Lm3/y;

    .line 84
    .line 85
    invoke-virtual {v7}, Lm3/e;->c()Lm3/x;

    .line 86
    .line 87
    .line 88
    move-result-object v14

    .line 89
    invoke-virtual {v13, v14}, Lm3/y;->A(Lm3/x;)V

    .line 90
    .line 91
    .line 92
    :cond_5
    invoke-interface {v12}, Lm3/m;->a()V

    .line 93
    .line 94
    .line 95
    invoke-interface {v12}, Lm3/m;->f()V

    .line 96
    .line 97
    .line 98
    sget-object v13, Lm3/p;->k:Lm3/p;

    .line 99
    .line 100
    invoke-interface {v12, v13}, Lm3/m;->g(Lm3/p;)V

    .line 101
    .line 102
    .line 103
    aput-object v12, v10, v2

    .line 104
    .line 105
    :cond_6
    :goto_2
    move-object v10, v12

    .line 106
    goto :goto_4

    .line 107
    :cond_7
    :goto_3
    const/4 v12, 0x0

    .line 108
    goto :goto_2

    .line 109
    :goto_4
    if-nez v10, :cond_8

    .line 110
    .line 111
    goto/16 :goto_a

    .line 112
    .line 113
    :cond_8
    invoke-static/range {p5 .. p6}, Ljava/lang/Math;->min(II)I

    .line 114
    .line 115
    .line 116
    move-result v12

    .line 117
    int-to-float v12, v12

    .line 118
    const/high16 v13, 0x3f000000    # 0.5f

    .line 119
    .line 120
    mul-float v13, v13, v12

    .line 121
    .line 122
    sget v14, Lcom/anagh/openliquid/internal/ioslauncher/j;->c:F

    .line 123
    .line 124
    mul-float v14, v14, v13

    .line 125
    .line 126
    iget v13, v0, Lm3/u;->d:I

    .line 127
    .line 128
    if-ne v5, v13, :cond_a

    .line 129
    .line 130
    iget v13, v0, Lm3/u;->e:I

    .line 131
    .line 132
    if-ne v6, v13, :cond_a

    .line 133
    .line 134
    iget v13, v0, Lm3/u;->f:F

    .line 135
    .line 136
    cmpl-float v13, v14, v13

    .line 137
    .line 138
    if-eqz v13, :cond_9

    .line 139
    .line 140
    goto :goto_5

    .line 141
    :cond_9
    move/from16 v20, v14

    .line 142
    .line 143
    const/16 p2, 0x1

    .line 144
    .line 145
    goto :goto_6

    .line 146
    :cond_a
    :goto_5
    iput v5, v0, Lm3/u;->d:I

    .line 147
    .line 148
    iput v6, v0, Lm3/u;->e:I

    .line 149
    .line 150
    iput v14, v0, Lm3/u;->f:F

    .line 151
    .line 152
    iget-object v15, v0, Lm3/u;->c:Landroid/graphics/Path;

    .line 153
    .line 154
    int-to-float v13, v5

    .line 155
    const/16 p2, 0x1

    .line 156
    .line 157
    int-to-float v8, v6

    .line 158
    const/16 v16, 0x0

    .line 159
    .line 160
    const/16 v17, 0x0

    .line 161
    .line 162
    move/from16 v21, v14

    .line 163
    .line 164
    move/from16 v19, v8

    .line 165
    .line 166
    move/from16 v18, v13

    .line 167
    .line 168
    move/from16 v20, v14

    .line 169
    .line 170
    invoke-static/range {v15 .. v21}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 171
    .line 172
    .line 173
    :goto_6
    iget-object v8, v0, Lm3/u;->g:[I

    .line 174
    .line 175
    aget v8, v8, v2

    .line 176
    .line 177
    if-ne v8, v5, :cond_c

    .line 178
    .line 179
    iget-object v8, v0, Lm3/u;->h:[I

    .line 180
    .line 181
    aget v8, v8, v2

    .line 182
    .line 183
    if-eq v8, v6, :cond_b

    .line 184
    .line 185
    goto :goto_7

    .line 186
    :cond_b
    const/4 v8, 0x0

    .line 187
    goto :goto_8

    .line 188
    :cond_c
    :goto_7
    const/4 v8, 0x1

    .line 189
    :goto_8
    iget-object v13, v0, Lm3/u;->i:[F

    .line 190
    .line 191
    aget v13, v13, v2

    .line 192
    .line 193
    sub-float v13, v13, v20

    .line 194
    .line 195
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 196
    .line 197
    .line 198
    move-result v13

    .line 199
    const/high16 v14, 0x3e800000    # 0.25f

    .line 200
    .line 201
    cmpl-float v13, v13, v14

    .line 202
    .line 203
    if-lez v13, :cond_d

    .line 204
    .line 205
    const/4 v13, 0x1

    .line 206
    goto :goto_9

    .line 207
    :cond_d
    const/4 v13, 0x0

    .line 208
    :goto_9
    if-nez v8, :cond_e

    .line 209
    .line 210
    if-eqz v13, :cond_10

    .line 211
    .line 212
    :cond_e
    iget-object v13, v0, Lm3/u;->g:[I

    .line 213
    .line 214
    aput v5, v13, v2

    .line 215
    .line 216
    iget-object v13, v0, Lm3/u;->h:[I

    .line 217
    .line 218
    aput v6, v13, v2

    .line 219
    .line 220
    iget-object v13, v0, Lm3/u;->i:[F

    .line 221
    .line 222
    aput v20, v13, v2

    .line 223
    .line 224
    if-eqz v8, :cond_f

    .line 225
    .line 226
    invoke-interface {v10, v5, v6}, Lm3/m;->h(II)V

    .line 227
    .line 228
    .line 229
    :cond_f
    const v5, 0x3d1ba5e3    # 0.038f

    .line 230
    .line 231
    .line 232
    mul-float v12, v12, v5

    .line 233
    .line 234
    const v5, 0x3f99999a    # 1.2f

    .line 235
    .line 236
    .line 237
    invoke-static {v5, v12}, Ljava/lang/Math;->max(FF)F

    .line 238
    .line 239
    .line 240
    move-result v5

    .line 241
    invoke-interface {v10, v5}, Lm3/m;->k(F)V

    .line 242
    .line 243
    .line 244
    const v5, 0x3e8f5c29    # 0.28f

    .line 245
    .line 246
    .line 247
    invoke-static {v5}, Lw3/P;->b(F)F

    .line 248
    .line 249
    .line 250
    move-result v16

    .line 251
    sget v19, Lw3/P;->c:F

    .line 252
    .line 253
    const/high16 v17, 0x3f800000    # 1.0f

    .line 254
    .line 255
    const v18, 0x3ee66666    # 0.45f

    .line 256
    .line 257
    .line 258
    const v15, 0x3e8f5c29    # 0.28f

    .line 259
    .line 260
    .line 261
    move-object v13, v10

    .line 262
    move/from16 v14, v20

    .line 263
    .line 264
    invoke-interface/range {v13 .. v19}, Lm3/m;->b(FFFFFF)V

    .line 265
    .line 266
    .line 267
    :cond_10
    iget-object v5, v0, Lm3/u;->r:[I

    .line 268
    .line 269
    invoke-virtual {v7, v5}, Lm3/e;->b([I)V

    .line 270
    .line 271
    .line 272
    iget-object v5, v0, Lm3/u;->r:[I

    .line 273
    .line 274
    aget v6, v5, v9

    .line 275
    .line 276
    int-to-float v6, v6

    .line 277
    sub-float v6, p7, v6

    .line 278
    .line 279
    aget v8, v5, p2

    .line 280
    .line 281
    int-to-float v8, v8

    .line 282
    sub-float v8, p8, v8

    .line 283
    .line 284
    iget v12, v7, Lm3/e;->h:I

    .line 285
    .line 286
    iget v13, v7, Lm3/e;->i:I

    .line 287
    .line 288
    iget v7, v7, Lm3/e;->j:I

    .line 289
    .line 290
    iget-object v14, v0, Lm3/u;->j:[F

    .line 291
    .line 292
    aget v15, v14, v2

    .line 293
    .line 294
    cmpl-float v15, v6, v15

    .line 295
    .line 296
    if-nez v15, :cond_11

    .line 297
    .line 298
    iget-object v15, v0, Lm3/u;->k:[F

    .line 299
    .line 300
    aget v15, v15, v2

    .line 301
    .line 302
    cmpl-float v15, v8, v15

    .line 303
    .line 304
    if-nez v15, :cond_11

    .line 305
    .line 306
    iget-object v15, v0, Lm3/u;->l:[F

    .line 307
    .line 308
    aget v15, v15, v2

    .line 309
    .line 310
    cmpl-float v15, p9, v15

    .line 311
    .line 312
    if-nez v15, :cond_11

    .line 313
    .line 314
    iget-object v15, v0, Lm3/u;->m:[F

    .line 315
    .line 316
    aget v15, v15, v2

    .line 317
    .line 318
    cmpl-float v15, p10, v15

    .line 319
    .line 320
    if-nez v15, :cond_11

    .line 321
    .line 322
    iget-object v15, v0, Lm3/u;->n:[I

    .line 323
    .line 324
    aget v15, v15, v2

    .line 325
    .line 326
    if-ne v12, v15, :cond_11

    .line 327
    .line 328
    iget-object v15, v0, Lm3/u;->o:[I

    .line 329
    .line 330
    aget v15, v15, v2

    .line 331
    .line 332
    if-ne v13, v15, :cond_11

    .line 333
    .line 334
    iget-object v15, v0, Lm3/u;->q:[Landroid/graphics/Bitmap;

    .line 335
    .line 336
    aget-object v15, v15, v2

    .line 337
    .line 338
    if-ne v11, v15, :cond_11

    .line 339
    .line 340
    iget-object v15, v0, Lm3/u;->p:[I

    .line 341
    .line 342
    aget v15, v15, v2

    .line 343
    .line 344
    if-eq v7, v15, :cond_12

    .line 345
    .line 346
    :cond_11
    aput v6, v14, v2

    .line 347
    .line 348
    iget-object v6, v0, Lm3/u;->k:[F

    .line 349
    .line 350
    aput v8, v6, v2

    .line 351
    .line 352
    iget-object v6, v0, Lm3/u;->l:[F

    .line 353
    .line 354
    aput p9, v6, v2

    .line 355
    .line 356
    iget-object v6, v0, Lm3/u;->m:[F

    .line 357
    .line 358
    aput p10, v6, v2

    .line 359
    .line 360
    iget-object v6, v0, Lm3/u;->n:[I

    .line 361
    .line 362
    aput v12, v6, v2

    .line 363
    .line 364
    iget-object v6, v0, Lm3/u;->o:[I

    .line 365
    .line 366
    aput v13, v6, v2

    .line 367
    .line 368
    iget-object v6, v0, Lm3/u;->q:[Landroid/graphics/Bitmap;

    .line 369
    .line 370
    aput-object v11, v6, v2

    .line 371
    .line 372
    iget-object v6, v0, Lm3/u;->p:[I

    .line 373
    .line 374
    aput v7, v6, v2

    .line 375
    .line 376
    aget v15, v5, v9

    .line 377
    .line 378
    aget v16, v5, p2

    .line 379
    .line 380
    move/from16 v14, p8

    .line 381
    .line 382
    move/from16 v19, p9

    .line 383
    .line 384
    move/from16 v20, p10

    .line 385
    .line 386
    move/from16 v17, v12

    .line 387
    .line 388
    move/from16 v18, v13

    .line 389
    .line 390
    move/from16 v13, p7

    .line 391
    .line 392
    move v12, v7

    .line 393
    invoke-interface/range {v10 .. v20}, Lm3/m;->j(Landroid/graphics/Bitmap;IFFIIIIFF)V

    .line 394
    .line 395
    .line 396
    :cond_12
    const/4 v2, 0x0

    .line 397
    cmpl-float v5, v3, v2

    .line 398
    .line 399
    if-nez v5, :cond_13

    .line 400
    .line 401
    cmpl-float v2, v4, v2

    .line 402
    .line 403
    if-eqz v2, :cond_14

    .line 404
    .line 405
    :cond_13
    const/4 v9, 0x1

    .line 406
    :cond_14
    if-eqz v9, :cond_15

    .line 407
    .line 408
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 409
    .line 410
    .line 411
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 412
    .line 413
    .line 414
    :cond_15
    iget-object v2, v0, Lm3/u;->c:Landroid/graphics/Path;

    .line 415
    .line 416
    invoke-interface {v10, v1, v2}, Lm3/m;->n(Landroid/graphics/Canvas;Landroid/graphics/Path;)V

    .line 417
    .line 418
    .line 419
    if-eqz v9, :cond_16

    .line 420
    .line 421
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 422
    .line 423
    .line 424
    :cond_16
    return p2

    .line 425
    :cond_17
    :goto_a
    return v9
.end method

.method public final b()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lm3/u;->a:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v1, p0, Lm3/u;->j:[F

    .line 7
    .line 8
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 9
    .line 10
    aput v2, v1, v0

    .line 11
    .line 12
    iget-object v1, p0, Lm3/u;->k:[F

    .line 13
    .line 14
    aput v2, v1, v0

    .line 15
    .line 16
    iget-object v1, p0, Lm3/u;->l:[F

    .line 17
    .line 18
    aput v2, v1, v0

    .line 19
    .line 20
    iget-object v1, p0, Lm3/u;->m:[F

    .line 21
    .line 22
    aput v2, v1, v0

    .line 23
    .line 24
    iget-object v1, p0, Lm3/u;->q:[Landroid/graphics/Bitmap;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    aput-object v2, v1, v0

    .line 28
    .line 29
    add-int/lit8 v0, v0, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    return-void
    .line 33
.end method

.method public final c()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget v1, p0, Lm3/u;->a:I

    .line 3
    .line 4
    if-ge v0, v1, :cond_1

    .line 5
    .line 6
    iget-object v1, p0, Lm3/u;->b:[Lm3/m;

    .line 7
    .line 8
    aget-object v2, v1, v0

    .line 9
    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    invoke-interface {v2}, Lm3/m;->c()V

    .line 13
    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    aput-object v2, v1, v0

    .line 17
    .line 18
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_1
    invoke-virtual {p0}, Lm3/u;->d()V

    .line 22
    .line 23
    .line 24
    const/4 v0, -0x1

    .line 25
    iput v0, p0, Lm3/u;->d:I

    .line 26
    .line 27
    iput v0, p0, Lm3/u;->e:I

    .line 28
    .line 29
    const/high16 v0, -0x40800000    # -1.0f

    .line 30
    .line 31
    iput v0, p0, Lm3/u;->f:F

    .line 32
    .line 33
    return-void
.end method

.method public final d()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget v2, p0, Lm3/u;->a:I

    .line 4
    .line 5
    if-ge v1, v2, :cond_0

    .line 6
    .line 7
    iget-object v2, p0, Lm3/u;->g:[I

    .line 8
    .line 9
    const/4 v3, -0x1

    .line 10
    aput v3, v2, v1

    .line 11
    .line 12
    iget-object v2, p0, Lm3/u;->h:[I

    .line 13
    .line 14
    aput v3, v2, v1

    .line 15
    .line 16
    iget-object v2, p0, Lm3/u;->i:[F

    .line 17
    .line 18
    const/high16 v3, -0x40800000    # -1.0f

    .line 19
    .line 20
    aput v3, v2, v1

    .line 21
    .line 22
    iget-object v2, p0, Lm3/u;->j:[F

    .line 23
    .line 24
    const/high16 v3, 0x7fc00000    # Float.NaN

    .line 25
    .line 26
    aput v3, v2, v1

    .line 27
    .line 28
    iget-object v2, p0, Lm3/u;->k:[F

    .line 29
    .line 30
    aput v3, v2, v1

    .line 31
    .line 32
    iget-object v2, p0, Lm3/u;->l:[F

    .line 33
    .line 34
    aput v3, v2, v1

    .line 35
    .line 36
    iget-object v2, p0, Lm3/u;->m:[F

    .line 37
    .line 38
    aput v3, v2, v1

    .line 39
    .line 40
    iget-object v2, p0, Lm3/u;->n:[I

    .line 41
    .line 42
    aput v0, v2, v1

    .line 43
    .line 44
    iget-object v2, p0, Lm3/u;->o:[I

    .line 45
    .line 46
    aput v0, v2, v1

    .line 47
    .line 48
    iget-object v2, p0, Lm3/u;->p:[I

    .line 49
    .line 50
    aput v0, v2, v1

    .line 51
    .line 52
    iget-object v2, p0, Lm3/u;->q:[Landroid/graphics/Bitmap;

    .line 53
    .line 54
    const/4 v3, 0x0

    .line 55
    aput-object v3, v2, v1

    .line 56
    .line 57
    add-int/lit8 v1, v1, 0x1

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    return-void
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
