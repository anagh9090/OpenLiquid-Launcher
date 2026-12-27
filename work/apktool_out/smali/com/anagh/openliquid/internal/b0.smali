.class public final Lcom/anagh/openliquid/internal/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile n0:F = -1.0f


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public D:I

.field public E:I

.field public F:I

.field public G:I

.field public H:I

.field public I:I

.field public J:I

.field public K:I

.field public L:I

.field public M:I

.field public N:I

.field public O:I

.field public P:I

.field public Q:Z

.field public R:I

.field public S:I

.field public T:I

.field public U:I

.field public V:I

.field public W:I

.field public X:I

.field public Y:I

.field public Z:Z

.field public final a:Lcom/anagh/openliquid/internal/g1;

.field public final a0:I

.field public final b:I

.field public b0:I

.field public final c:F

.field public c0:I

.field public final d:Z

.field public d0:I

.field public final e:Z

.field public e0:I

.field public final f:Z

.field public f0:I

.field public final g:Z

.field public g0:I

.field public final h:Z

.field public h0:I

.field public final i:Z

.field public i0:I

.field public final j:F

.field public j0:I

.field public final k:I

.field public k0:I

.field public final l:I

.field public l0:I

.field public final m:I

.field public m0:I

.field public final n:I

.field public final o:I

.field public final p:I

.field public final q:I

.field public final r:I

.field public final s:I

.field public final t:F

.field public final u:I

.field public final v:I

.field public final w:Landroid/graphics/Rect;

.field public x:I

.field public final y:I

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/anagh/openliquid/internal/g1;Landroid/graphics/Point;Landroid/graphics/Point;IIZ)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p2

    .line 4
    .line 5
    move-object/from16 v3, p3

    .line 6
    .line 7
    move-object/from16 v4, p4

    .line 8
    .line 9
    move/from16 v5, p5

    .line 10
    .line 11
    move/from16 v6, p6

    .line 12
    .line 13
    move/from16 v7, p7

    .line 14
    .line 15
    const-string v8, "dimen"

    .line 16
    .line 17
    const-string v9, "android"

    .line 18
    .line 19
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 20
    .line 21
    .line 22
    const/4 v10, 0x0

    .line 23
    iput-boolean v10, v1, Lcom/anagh/openliquid/internal/b0;->i:Z

    .line 24
    .line 25
    iput v10, v1, Lcom/anagh/openliquid/internal/b0;->Y:I

    .line 26
    .line 27
    iput-boolean v10, v1, Lcom/anagh/openliquid/internal/b0;->Z:Z

    .line 28
    .line 29
    iput-object v2, v1, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 30
    .line 31
    iput-boolean v7, v1, Lcom/anagh/openliquid/internal/b0;->g:Z

    .line 32
    .line 33
    if-le v5, v6, :cond_0

    .line 34
    .line 35
    int-to-float v0, v5

    .line 36
    int-to-float v11, v6

    .line 37
    :goto_0
    div-float/2addr v0, v11

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    int-to-float v0, v6

    .line 40
    int-to-float v11, v5

    .line 41
    goto :goto_0

    .line 42
    :goto_1
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->j:F

    .line 43
    .line 44
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    :try_start_0
    iget-object v0, v2, Lcom/anagh/openliquid/internal/g1;->v:Landroid/content/Context;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v11, "status_bar_height"

    .line 54
    .line 55
    invoke-virtual {v0, v11, v8, v9}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 56
    .line 57
    .line 58
    move-result v11

    .line 59
    if-lez v11, :cond_1

    .line 60
    .line 61
    invoke-virtual {v0, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 62
    .line 63
    .line 64
    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    goto :goto_2

    .line 66
    :catchall_0
    nop

    .line 67
    :cond_1
    const/4 v0, 0x0

    .line 68
    :goto_2
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->k:I

    .line 69
    .line 70
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 71
    .line 72
    .line 73
    move-result-object v11

    .line 74
    invoke-virtual {v11}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 75
    .line 76
    .line 77
    move-result-object v12

    .line 78
    invoke-static/range {p1 .. p1}, Lcom/anagh/openliquid/internal/b0;->j(Landroid/content/Context;)Z

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 83
    .line 84
    const/16 v14, 0x18

    .line 85
    .line 86
    if-lt v13, v14, :cond_2

    .line 87
    .line 88
    invoke-static {}, Lcom/google/android/gms/internal/ads/Kp;->a()I

    .line 89
    .line 90
    .line 91
    move-result v13

    .line 92
    if-lez v13, :cond_2

    .line 93
    .line 94
    invoke-static {}, Lcom/google/android/gms/internal/ads/Kp;->a()I

    .line 95
    .line 96
    .line 97
    move-result v13

    .line 98
    goto :goto_3

    .line 99
    :cond_2
    iget v13, v12, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 100
    .line 101
    :goto_3
    invoke-static/range {p5 .. p6}, Ljava/lang/Math;->min(II)I

    .line 102
    .line 103
    .line 104
    move-result v14

    .line 105
    int-to-float v14, v14

    .line 106
    const/high16 v15, 0x43200000    # 160.0f

    .line 107
    .line 108
    mul-float v14, v14, v15

    .line 109
    .line 110
    const/4 v15, 0x1

    .line 111
    invoke-static {v15, v13}, Ljava/lang/Math;->max(II)I

    .line 112
    .line 113
    .line 114
    move-result v13

    .line 115
    int-to-float v13, v13

    .line 116
    div-float/2addr v14, v13

    .line 117
    if-nez v0, :cond_4

    .line 118
    .line 119
    const v13, 0x7f05000c

    .line 120
    .line 121
    .line 122
    invoke-virtual {v11, v13}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 123
    .line 124
    .line 125
    move-result v13

    .line 126
    if-eqz v13, :cond_3

    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_3
    const/4 v13, 0x0

    .line 130
    goto :goto_5

    .line 131
    :cond_4
    :goto_4
    const/4 v13, 0x1

    .line 132
    :goto_5
    iput-boolean v13, v1, Lcom/anagh/openliquid/internal/b0;->d:Z

    .line 133
    .line 134
    if-eqz v0, :cond_5

    .line 135
    .line 136
    const/high16 v0, 0x44340000    # 720.0f

    .line 137
    .line 138
    cmpl-float v0, v14, v0

    .line 139
    .line 140
    if-ltz v0, :cond_5

    .line 141
    .line 142
    const/4 v0, 0x1

    .line 143
    goto :goto_6

    .line 144
    :cond_5
    const/4 v0, 0x0

    .line 145
    :goto_6
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/b0;->e:Z

    .line 146
    .line 147
    if-nez v13, :cond_6

    .line 148
    .line 149
    if-nez v0, :cond_6

    .line 150
    .line 151
    const/4 v0, 0x1

    .line 152
    goto :goto_7

    .line 153
    :cond_6
    const/4 v0, 0x0

    .line 154
    :goto_7
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/b0;->f:Z

    .line 155
    .line 156
    if-nez v7, :cond_8

    .line 157
    .line 158
    if-nez v13, :cond_8

    .line 159
    .line 160
    int-to-float v0, v5

    .line 161
    int-to-float v13, v6

    .line 162
    div-float v14, v13, v0

    .line 163
    .line 164
    const v16, 0x3feccccd    # 1.85f

    .line 165
    .line 166
    .line 167
    cmpl-float v14, v14, v16

    .line 168
    .line 169
    if-gtz v14, :cond_7

    .line 170
    .line 171
    div-float/2addr v0, v13

    .line 172
    cmpl-float v0, v0, v16

    .line 173
    .line 174
    if-lez v0, :cond_8

    .line 175
    .line 176
    :cond_7
    const/4 v0, 0x1

    .line 177
    goto :goto_8

    .line 178
    :cond_8
    const/4 v0, 0x0

    .line 179
    :goto_8
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/b0;->h:Z

    .line 180
    .line 181
    iget-object v0, v1, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 182
    .line 183
    iget-object v0, v0, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    .line 184
    .line 185
    const-string v13, "marginHotseat"

    .line 186
    .line 187
    invoke-virtual {v0, v13}, Lw3/k0;->b(Ljava/lang/String;)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/b0;->Q:Z

    .line 192
    .line 193
    iget-object v0, v1, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 194
    .line 195
    iget-object v0, v0, Lcom/anagh/openliquid/internal/g1;->D:Lw3/k0;

    .line 196
    .line 197
    const-string v13, "iphone_8_style"

    .line 198
    .line 199
    invoke-virtual {v0, v13}, Lw3/k0;->b(Ljava/lang/String;)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/b0;->Z:Z

    .line 204
    .line 205
    const/4 v13, 0x2

    .line 206
    :try_start_1
    const-string v0, "config_navBarInteractionMode"

    .line 207
    .line 208
    const-string v14, "integer"

    .line 209
    .line 210
    invoke-virtual {v11, v0, v14, v9}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-lez v0, :cond_9

    .line 215
    .line 216
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 217
    .line 218
    .line 219
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 220
    if-ne v0, v13, :cond_9

    .line 221
    .line 222
    const/4 v0, 0x1

    .line 223
    goto :goto_a

    .line 224
    :cond_9
    :goto_9
    const/4 v0, 0x0

    .line 225
    goto :goto_a

    .line 226
    :catchall_1
    move-exception v0

    .line 227
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 228
    .line 229
    .line 230
    goto :goto_9

    .line 231
    :goto_a
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/b0;->i:Z

    .line 232
    .line 233
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 234
    .line 235
    .line 236
    move-result-object v0

    .line 237
    const-string v14, "navigation_bar_gesture_height"

    .line 238
    .line 239
    invoke-virtual {v0, v14, v8, v9}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-eqz v0, :cond_a

    .line 244
    .line 245
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 246
    .line 247
    .line 248
    move-result-object v8

    .line 249
    invoke-virtual {v8, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 250
    .line 251
    .line 252
    goto :goto_b

    .line 253
    :cond_a
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 258
    .line 259
    .line 260
    move-result-object v0

    .line 261
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 262
    .line 263
    :goto_b
    const v0, 0x7f05000b

    .line 264
    .line 265
    .line 266
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 267
    .line 268
    .line 269
    new-instance v0, Landroid/content/ComponentName;

    .line 270
    .line 271
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v8

    .line 275
    const-class v9, Lcom/anagh/openliquid/internal/b0;

    .line 276
    .line 277
    invoke-virtual {v9}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 278
    .line 279
    .line 280
    move-result-object v9

    .line 281
    invoke-direct {v0, v8, v9}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 282
    .line 283
    .line 284
    const/4 v8, 0x0

    .line 285
    move-object/from16 v9, p1

    .line 286
    .line 287
    invoke-static {v9, v0, v8}, Landroid/appwidget/AppWidgetHostView;->getDefaultPaddingForWidget(Landroid/content/Context;Landroid/content/ComponentName;Landroid/graphics/Rect;)Landroid/graphics/Rect;

    .line 288
    .line 289
    .line 290
    move-result-object v0

    .line 291
    iput-object v0, v1, Lcom/anagh/openliquid/internal/b0;->w:Landroid/graphics/Rect;

    .line 292
    .line 293
    const v0, 0x7f0700f5

    .line 294
    .line 295
    .line 296
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->v:I

    .line 301
    .line 302
    mul-int/lit8 v0, v0, 0x2

    .line 303
    .line 304
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->u:I

    .line 305
    .line 306
    const v0, 0x7f0700fd

    .line 307
    .line 308
    .line 309
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    const v8, 0x7f0700fe

    .line 314
    .line 315
    .line 316
    invoke-virtual {v11, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 317
    .line 318
    .line 319
    move-result v8

    .line 320
    add-int/2addr v8, v0

    .line 321
    iput v8, v1, Lcom/anagh/openliquid/internal/b0;->x:I

    .line 322
    .line 323
    const v0, 0x7f070108

    .line 324
    .line 325
    .line 326
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->y:I

    .line 331
    .line 332
    const v0, 0x7f0700fc

    .line 333
    .line 334
    .line 335
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->p:I

    .line 340
    .line 341
    const v0, 0x7f0700fb

    .line 342
    .line 343
    .line 344
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 345
    .line 346
    .line 347
    move-result v0

    .line 348
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->q:I

    .line 349
    .line 350
    const v0, 0x7f0700f9

    .line 351
    .line 352
    .line 353
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 354
    .line 355
    .line 356
    move-result v0

    .line 357
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->r:I

    .line 358
    .line 359
    const v0, 0x7f0700fa

    .line 360
    .line 361
    .line 362
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->s:I

    .line 367
    .line 368
    const v0, 0x7f0b000a

    .line 369
    .line 370
    .line 371
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getInteger(I)I

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    int-to-float v0, v0

    .line 376
    const/high16 v8, 0x42c80000    # 100.0f

    .line 377
    .line 378
    div-float/2addr v0, v8

    .line 379
    iput v0, v1, Lcom/anagh/openliquid/internal/b0;->t:F

    .line 380
    .line 381
    const v0, 0x7f0700f8

    .line 382
    .line 383
    .line 384
    invoke-virtual {v11, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 385
    .line 386
    .line 387
    move-result v0

    .line 388
    iget v2, v2, Lcom/anagh/openliquid/internal/g1;->g:F

    .line 389
    .line 390
    sget-object v8, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 391
    .line 392
    invoke-static {v15, v2, v12}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 397
    .line 398
    .line 399
    move-result v2

    .line 400
    iput v2, v1, Lcom/anagh/openliquid/internal/b0;->a0:I

    .line 401
    .line 402
    iput v5, v1, Lcom/anagh/openliquid/internal/b0;->l:I

    .line 403
    .line 404
    iput v6, v1, Lcom/anagh/openliquid/internal/b0;->m:I

    .line 405
    .line 406
    invoke-static/range {p5 .. p6}, Ljava/lang/Math;->min(II)I

    .line 407
    .line 408
    .line 409
    move-result v2

    .line 410
    iput v2, v1, Lcom/anagh/openliquid/internal/b0;->b:I

    .line 411
    .line 412
    const v5, 0x7f0703df

    .line 413
    .line 414
    .line 415
    invoke-virtual {v11, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 416
    .line 417
    .line 418
    move-result v5

    .line 419
    int-to-float v5, v5

    .line 420
    int-to-float v2, v2

    .line 421
    const v6, 0x3d810625    # 0.063f

    .line 422
    .line 423
    .line 424
    mul-float v2, v2, v6

    .line 425
    .line 426
    invoke-static {v5, v2}, Ljava/lang/Math;->max(FF)F

    .line 427
    .line 428
    .line 429
    move-result v2

    .line 430
    iput v2, v1, Lcom/anagh/openliquid/internal/b0;->c:F

    .line 431
    .line 432
    sput v2, Lcom/anagh/openliquid/internal/b0;->n0:F

    .line 433
    .line 434
    if-eqz v7, :cond_b

    .line 435
    .line 436
    iget v2, v4, Landroid/graphics/Point;->x:I

    .line 437
    .line 438
    iput v2, v1, Lcom/anagh/openliquid/internal/b0;->n:I

    .line 439
    .line 440
    iget v2, v3, Landroid/graphics/Point;->y:I

    .line 441
    .line 442
    iput v2, v1, Lcom/anagh/openliquid/internal/b0;->o:I

    .line 443
    .line 444
    goto :goto_c

    .line 445
    :cond_b
    iget v2, v3, Landroid/graphics/Point;->x:I

    .line 446
    .line 447
    iput v2, v1, Lcom/anagh/openliquid/internal/b0;->n:I

    .line 448
    .line 449
    iget v2, v4, Landroid/graphics/Point;->y:I

    .line 450
    .line 451
    iput v2, v1, Lcom/anagh/openliquid/internal/b0;->o:I

    .line 452
    .line 453
    :goto_c
    invoke-static {v9}, Lw3/P;->e(Landroid/content/Context;)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v1, v0, v11, v12}, Lcom/anagh/openliquid/internal/b0;->m(ILandroid/content/res/Resources;Landroid/util/DisplayMetrics;)V

    .line 457
    .line 458
    .line 459
    iget v2, v1, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 460
    .line 461
    iget-object v3, v1, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 462
    .line 463
    iget v3, v3, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 464
    .line 465
    mul-int v2, v2, v3

    .line 466
    .line 467
    int-to-float v2, v2

    .line 468
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/b0;->i()Landroid/graphics/Rect;

    .line 469
    .line 470
    .line 471
    move-result-object v3

    .line 472
    iget v4, v1, Lcom/anagh/openliquid/internal/b0;->o:I

    .line 473
    .line 474
    iget v5, v3, Landroid/graphics/Rect;->top:I

    .line 475
    .line 476
    sub-int/2addr v4, v5

    .line 477
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 478
    .line 479
    sub-int/2addr v4, v3

    .line 480
    int-to-float v3, v4

    .line 481
    cmpl-float v2, v2, v3

    .line 482
    .line 483
    if-lez v2, :cond_c

    .line 484
    .line 485
    goto :goto_d

    .line 486
    :cond_c
    move v10, v0

    .line 487
    :goto_d
    invoke-virtual {v1, v10, v11, v12}, Lcom/anagh/openliquid/internal/b0;->m(ILandroid/content/res/Resources;Landroid/util/DisplayMetrics;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 491
    .line 492
    .line 493
    move-result-object v0

    .line 494
    const v2, 0x7f0b0005

    .line 495
    .line 496
    .line 497
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 498
    .line 499
    .line 500
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 501
    .line 502
    .line 503
    move-result-object v0

    .line 504
    const v2, 0x7f070056

    .line 505
    .line 506
    .line 507
    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 508
    .line 509
    .line 510
    return-void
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
.end method

.method public static a(Landroid/content/res/Resources;F)F
    .locals 3

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    sget-object v1, Lw3/m0;->a:Ljava/util/concurrent/ConcurrentHashMap;

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    sget-object v1, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 13
    .line 14
    const-string v2, "fonts/TextMedium.otf"

    .line 15
    .line 16
    invoke-static {p0, v2, v1}, Lw3/m0;->b(Landroid/content/res/AssetManager;Ljava/lang/String;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    invoke-virtual {v0, p0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    iget p1, p0, Landroid/graphics/Paint$FontMetrics;->top:F

    .line 31
    .line 32
    neg-float p1, p1

    .line 33
    iget p0, p0, Landroid/graphics/Paint$FontMetrics;->bottom:F

    .line 34
    .line 35
    add-float/2addr p1, p0

    .line 36
    return p1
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

.method public static h(Landroid/content/Context;)F
    .locals 5

    .line 1
    sget v0, Lcom/anagh/openliquid/internal/b0;->n0:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    cmpl-float v0, v0, v1

    .line 5
    .line 6
    if-lez v0, :cond_0

    .line 7
    .line 8
    sget p0, Lcom/anagh/openliquid/internal/b0;->n0:F

    .line 9
    .line 10
    return p0

    .line 11
    :cond_0
    const/high16 v0, 0x42700000    # 60.0f

    .line 12
    .line 13
    if-nez p0, :cond_1

    .line 14
    .line 15
    return v0

    .line 16
    :cond_1
    instance-of v2, p0, Lcom/anagh/openliquid/internal/Launcher;

    .line 17
    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    move-object v2, p0

    .line 21
    check-cast v2, Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 24
    .line 25
    .line 26
    move-result-object v3

    .line 27
    if-eqz v3, :cond_2

    .line 28
    .line 29
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    iget p0, p0, Lcom/anagh/openliquid/internal/b0;->c:F

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_2
    invoke-static {p0}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eqz v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    if-eqz v3, :cond_3

    .line 47
    .line 48
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 49
    .line 50
    .line 51
    move-result-object p0

    .line 52
    iget p0, p0, Lcom/anagh/openliquid/internal/b0;->c:F

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    iget v3, v2, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 64
    .line 65
    iget v2, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 66
    .line 67
    invoke-static {v3, v2}, Ljava/lang/Math;->min(II)I

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    const v3, 0x3d810625    # 0.063f

    .line 72
    .line 73
    .line 74
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    const v4, 0x7f0703df

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 82
    .line 83
    .line 84
    move-result p0

    .line 85
    int-to-float p0, p0

    .line 86
    int-to-float v4, v2

    .line 87
    mul-float v4, v4, v3

    .line 88
    .line 89
    invoke-static {p0, v4}, Ljava/lang/Math;->max(FF)F

    .line 90
    .line 91
    .line 92
    move-result p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    goto :goto_0

    .line 94
    :catch_0
    int-to-float p0, v2

    .line 95
    mul-float p0, p0, v3

    .line 96
    .line 97
    :goto_0
    cmpl-float v1, p0, v1

    .line 98
    .line 99
    if-lez v1, :cond_4

    .line 100
    .line 101
    sput p0, Lcom/anagh/openliquid/internal/b0;->n0:F

    .line 102
    .line 103
    :cond_4
    if-lez v1, :cond_5

    .line 104
    .line 105
    move v0, p0

    .line 106
    :cond_5
    return v0
    .line 107
    .line 108
.end method

.method public static j(Landroid/content/Context;)Z
    .locals 5

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    const v2, 0x7f05000d

    .line 6
    .line 7
    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-lt v0, v1, :cond_2

    .line 11
    .line 12
    invoke-static {p0}, Ll3/f;->n(Landroid/content/Context;)[I

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    aget v1, v0, v4

    .line 17
    .line 18
    aget v0, v0, v3

    .line 19
    .line 20
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    invoke-static {}, Lcom/google/android/gms/internal/ads/Kp;->a()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-gtz v1, :cond_0

    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 35
    .line 36
    .line 37
    move-result-object v1

    .line 38
    iget v1, v1, Landroid/util/DisplayMetrics;->densityDpi:I

    .line 39
    .line 40
    :cond_0
    if-gtz v1, :cond_1

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 47
    .line 48
    .line 49
    move-result p0

    .line 50
    return p0

    .line 51
    :cond_1
    int-to-float p0, v0

    .line 52
    const/high16 v0, 0x43200000    # 160.0f

    .line 53
    .line 54
    mul-float p0, p0, v0

    .line 55
    .line 56
    int-to-float v0, v1

    .line 57
    div-float/2addr p0, v0

    .line 58
    const/high16 v0, 0x44160000    # 600.0f

    .line 59
    .line 60
    cmpl-float p0, p0, v0

    .line 61
    .line 62
    if-ltz p0, :cond_3

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    iget v0, v0, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 74
    .line 75
    const/16 v1, 0x258

    .line 76
    .line 77
    if-ge v0, v1, :cond_4

    .line 78
    .line 79
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    invoke-virtual {p0, v2}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 84
    .line 85
    .line 86
    move-result p0

    .line 87
    if-eqz p0, :cond_3

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_3
    return v4

    .line 91
    :cond_4
    :goto_0
    return v3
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


# virtual methods
.method public final b(I)I
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget-object v1, p0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 7
    .line 8
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/g1;->w:Z

    .line 9
    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/g1;->x:Z

    .line 13
    .line 14
    if-eqz v1, :cond_1

    .line 15
    .line 16
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/b0;->Z:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->R:I

    .line 23
    .line 24
    :cond_1
    :goto_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/b0;->Q:Z

    .line 25
    .line 26
    if-eqz v1, :cond_2

    .line 27
    .line 28
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->R:I

    .line 29
    .line 30
    add-int/2addr p1, v1

    .line 31
    :cond_2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    return p1
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final c(ILandroid/content/res/Resources;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 7
    .line 8
    sget-object p1, Lw3/P;->b:Lw3/O;

    .line 9
    .line 10
    iget p1, p1, Lw3/O;->c:I

    .line 11
    .line 12
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 13
    .line 14
    int-to-float v1, v1

    .line 15
    const/high16 v2, 0x40a00000    # 5.0f

    .line 16
    .line 17
    div-float/2addr v1, v2

    .line 18
    int-to-float p1, p1

    .line 19
    const/high16 v2, 0x42c80000    # 100.0f

    .line 20
    .line 21
    div-float/2addr p1, v2

    .line 22
    mul-float p1, p1, v1

    .line 23
    .line 24
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 25
    .line 26
    .line 27
    move-result p1

    .line 28
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->H:I

    .line 33
    .line 34
    int-to-float p1, p1

    .line 35
    invoke-static {p2, p1}, Lcom/anagh/openliquid/internal/b0;->a(Landroid/content/res/Resources;F)F

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    float-to-int p1, p1

    .line 40
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 41
    .line 42
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 43
    .line 44
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->U:I

    .line 45
    .line 46
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->S:I

    .line 47
    .line 48
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->T:I

    .line 49
    .line 50
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/b0;->d:Z

    .line 51
    .line 52
    const v1, 0x40533333    # 3.3f

    .line 53
    .line 54
    .line 55
    const-wide v2, 0x400f333333333333L    # 3.9

    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    const-wide v4, 0x3fe999999999999aL    # 0.8

    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    const/4 v6, 0x0

    .line 66
    if-nez p2, :cond_8

    .line 67
    .line 68
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/b0;->g:Z

    .line 69
    .line 70
    if-eqz p2, :cond_0

    .line 71
    .line 72
    goto/16 :goto_6

    .line 73
    .line 74
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->f()I

    .line 75
    .line 76
    .line 77
    move-result p1

    .line 78
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 79
    .line 80
    mul-int/lit8 p2, p2, 0x4

    .line 81
    .line 82
    sub-int/2addr p1, p2

    .line 83
    div-int/lit8 p1, p1, 0xa

    .line 84
    .line 85
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 90
    .line 91
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->F:I

    .line 92
    .line 93
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->b:I

    .line 94
    .line 95
    div-int/lit8 p1, p1, 0xf

    .line 96
    .line 97
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 98
    .line 99
    .line 100
    move-result p1

    .line 101
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->B:I

    .line 102
    .line 103
    div-int/lit8 p2, p1, 0x3

    .line 104
    .line 105
    iput p2, p0, Lcom/anagh/openliquid/internal/b0;->C:I

    .line 106
    .line 107
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 108
    .line 109
    int-to-double v7, p2

    .line 110
    div-double/2addr v7, v2

    .line 111
    double-to-int v0, v7

    .line 112
    iput v0, p0, Lcom/anagh/openliquid/internal/b0;->Y:I

    .line 113
    .line 114
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 115
    .line 116
    iget v3, p0, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 117
    .line 118
    add-int/2addr v2, v3

    .line 119
    int-to-double v2, v2

    .line 120
    int-to-double v7, p1

    .line 121
    mul-double v7, v7, v4

    .line 122
    .line 123
    add-double/2addr v7, v2

    .line 124
    mul-int/lit8 p1, v0, 0x2

    .line 125
    .line 126
    int-to-double v2, p1

    .line 127
    add-double/2addr v2, v7

    .line 128
    double-to-int p1, v2

    .line 129
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->V:I

    .line 130
    .line 131
    double-to-int v2, v7

    .line 132
    iput v2, p0, Lcom/anagh/openliquid/internal/b0;->W:I

    .line 133
    .line 134
    int-to-float p1, p1

    .line 135
    div-float/2addr p1, v1

    .line 136
    float-to-int p1, p1

    .line 137
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->x:I

    .line 138
    .line 139
    sub-int/2addr p2, v0

    .line 140
    invoke-static {v6, p2}, Ljava/lang/Math;->max(II)I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->R:I

    .line 145
    .line 146
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->f()I

    .line 147
    .line 148
    .line 149
    move-result p1

    .line 150
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->F:I

    .line 151
    .line 152
    mul-int/lit8 p2, p2, 0x2

    .line 153
    .line 154
    sub-int/2addr p1, p2

    .line 155
    iget-object p2, p0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 156
    .line 157
    iget p2, p2, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 158
    .line 159
    div-int/2addr p1, p2

    .line 160
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->K:I

    .line 161
    .line 162
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->e()I

    .line 163
    .line 164
    .line 165
    move-result p1

    .line 166
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->x:I

    .line 167
    .line 168
    sub-int/2addr p1, p2

    .line 169
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/b0;->h:Z

    .line 170
    .line 171
    if-eqz v0, :cond_1

    .line 172
    .line 173
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/b0;->i:Z

    .line 174
    .line 175
    if-eqz v1, :cond_1

    .line 176
    .line 177
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->R:I

    .line 178
    .line 179
    goto :goto_0

    .line 180
    :cond_1
    const/4 v1, 0x0

    .line 181
    :goto_0
    sub-int/2addr p1, v1

    .line 182
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->X:I

    .line 183
    .line 184
    sub-int/2addr p1, v1

    .line 185
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/b0;->Q:Z

    .line 186
    .line 187
    if-eqz v1, :cond_2

    .line 188
    .line 189
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->R:I

    .line 190
    .line 191
    goto :goto_1

    .line 192
    :cond_2
    const/4 v1, 0x0

    .line 193
    :goto_1
    sub-int/2addr p1, v1

    .line 194
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->k:I

    .line 195
    .line 196
    sub-int/2addr p1, v1

    .line 197
    iget-object v1, p0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 198
    .line 199
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/g1;->w:Z

    .line 200
    .line 201
    if-eqz v2, :cond_3

    .line 202
    .line 203
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/g1;->x:Z

    .line 204
    .line 205
    if-nez v2, :cond_3

    .line 206
    .line 207
    iget v2, v1, Lcom/anagh/openliquid/internal/g1;->y:I

    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_3
    const/4 v2, 0x0

    .line 211
    :goto_2
    sub-int/2addr p1, v2

    .line 212
    if-eqz v0, :cond_4

    .line 213
    .line 214
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 215
    .line 216
    goto :goto_3

    .line 217
    :cond_4
    const/4 v2, 0x0

    .line 218
    :goto_3
    sub-int/2addr p1, v2

    .line 219
    if-eqz v0, :cond_6

    .line 220
    .line 221
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 222
    .line 223
    int-to-double v2, p2

    .line 224
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->j:F

    .line 225
    .line 226
    float-to-double v4, p2

    .line 227
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/b0;->i:Z

    .line 228
    .line 229
    if-eqz p2, :cond_5

    .line 230
    .line 231
    const-wide v6, 0x400199999999999aL    # 2.2

    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    goto :goto_4

    .line 237
    :cond_5
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    .line 238
    .line 239
    :goto_4
    add-double/2addr v4, v6

    .line 240
    mul-double v4, v4, v2

    .line 241
    .line 242
    double-to-int v6, v4

    .line 243
    goto :goto_5

    .line 244
    :cond_6
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/b0;->i:Z

    .line 245
    .line 246
    if-eqz v0, :cond_7

    .line 247
    .line 248
    move v6, p2

    .line 249
    :cond_7
    :goto_5
    sub-int/2addr p1, v6

    .line 250
    iget p2, v1, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 251
    .line 252
    div-int/2addr p1, p2

    .line 253
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 254
    .line 255
    goto/16 :goto_b

    .line 256
    .line 257
    :cond_8
    :goto_6
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->b:I

    .line 258
    .line 259
    mul-int/lit8 p1, p1, 0x4

    .line 260
    .line 261
    sub-int/2addr p2, p1

    .line 262
    div-int/lit8 p2, p2, 0xa

    .line 263
    .line 264
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 265
    .line 266
    .line 267
    move-result p1

    .line 268
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 269
    .line 270
    int-to-float p2, p2

    .line 271
    const v7, 0x3ee66666    # 0.45f

    .line 272
    .line 273
    .line 274
    mul-float p2, p2, v7

    .line 275
    .line 276
    float-to-int p2, p2

    .line 277
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 278
    .line 279
    .line 280
    move-result p1

    .line 281
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 282
    .line 283
    .line 284
    move-result p1

    .line 285
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 286
    .line 287
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->b:I

    .line 288
    .line 289
    div-int/lit8 p1, p1, 0xf

    .line 290
    .line 291
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 292
    .line 293
    int-to-float p2, p2

    .line 294
    const v7, 0x3ef5c28f    # 0.48f

    .line 295
    .line 296
    .line 297
    mul-float p2, p2, v7

    .line 298
    .line 299
    float-to-int p2, p2

    .line 300
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 301
    .line 302
    .line 303
    move-result p1

    .line 304
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 305
    .line 306
    .line 307
    move-result p1

    .line 308
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->B:I

    .line 309
    .line 310
    div-int/lit8 p2, p1, 0x3

    .line 311
    .line 312
    iput p2, p0, Lcom/anagh/openliquid/internal/b0;->C:I

    .line 313
    .line 314
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 315
    .line 316
    int-to-double v7, p2

    .line 317
    div-double/2addr v7, v2

    .line 318
    double-to-int v0, v7

    .line 319
    iput v0, p0, Lcom/anagh/openliquid/internal/b0;->Y:I

    .line 320
    .line 321
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 322
    .line 323
    iget v3, p0, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 324
    .line 325
    add-int/2addr v2, v3

    .line 326
    int-to-double v2, v2

    .line 327
    int-to-double v7, p1

    .line 328
    mul-double v7, v7, v4

    .line 329
    .line 330
    add-double/2addr v7, v2

    .line 331
    mul-int/lit8 p1, v0, 0x2

    .line 332
    .line 333
    int-to-double v2, p1

    .line 334
    add-double/2addr v2, v7

    .line 335
    double-to-int p1, v2

    .line 336
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->V:I

    .line 337
    .line 338
    double-to-int v2, v7

    .line 339
    iput v2, p0, Lcom/anagh/openliquid/internal/b0;->W:I

    .line 340
    .line 341
    int-to-float p1, p1

    .line 342
    div-float/2addr p1, v1

    .line 343
    float-to-int p1, p1

    .line 344
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->x:I

    .line 345
    .line 346
    sub-int/2addr p2, v0

    .line 347
    invoke-static {v6, p2}, Ljava/lang/Math;->max(II)I

    .line 348
    .line 349
    .line 350
    move-result p1

    .line 351
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->R:I

    .line 352
    .line 353
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->e()I

    .line 354
    .line 355
    .line 356
    move-result p1

    .line 357
    int-to-float p1, p1

    .line 358
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/b0;->g:Z

    .line 359
    .line 360
    if-eqz p2, :cond_9

    .line 361
    .line 362
    const p2, 0x3f8a3d71    # 1.08f

    .line 363
    .line 364
    .line 365
    goto :goto_7

    .line 366
    :cond_9
    const p2, 0x3f47ae14    # 0.78f

    .line 367
    .line 368
    .line 369
    :goto_7
    mul-float p1, p1, p2

    .line 370
    .line 371
    float-to-int p1, p1

    .line 372
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 373
    .line 374
    mul-int/lit8 p2, p2, 0x4

    .line 375
    .line 376
    iget v0, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 377
    .line 378
    mul-int/lit8 v0, v0, 0x8

    .line 379
    .line 380
    add-int/2addr v0, p2

    .line 381
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->f()I

    .line 382
    .line 383
    .line 384
    move-result p2

    .line 385
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 386
    .line 387
    mul-int/lit8 v1, v1, 0x2

    .line 388
    .line 389
    sub-int/2addr p2, v1

    .line 390
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 391
    .line 392
    .line 393
    move-result p1

    .line 394
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 395
    .line 396
    .line 397
    move-result p1

    .line 398
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 399
    .line 400
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->f()I

    .line 401
    .line 402
    .line 403
    move-result v0

    .line 404
    sub-int/2addr v0, p1

    .line 405
    div-int/lit8 v0, v0, 0x2

    .line 406
    .line 407
    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    .line 408
    .line 409
    .line 410
    move-result p1

    .line 411
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->F:I

    .line 412
    .line 413
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 414
    .line 415
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->f()I

    .line 416
    .line 417
    .line 418
    move-result p2

    .line 419
    iget v0, p0, Lcom/anagh/openliquid/internal/b0;->F:I

    .line 420
    .line 421
    mul-int/lit8 v0, v0, 0x2

    .line 422
    .line 423
    sub-int/2addr p2, v0

    .line 424
    iget-object v0, p0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 425
    .line 426
    iget v0, v0, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 427
    .line 428
    div-int/2addr p2, v0

    .line 429
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 430
    .line 431
    .line 432
    move-result p1

    .line 433
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->K:I

    .line 434
    .line 435
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->X:I

    .line 436
    .line 437
    if-lez p1, :cond_a

    .line 438
    .line 439
    goto :goto_8

    .line 440
    :cond_a
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->V:I

    .line 441
    .line 442
    :goto_8
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/b0;->g:Z

    .line 443
    .line 444
    if-eqz p2, :cond_b

    .line 445
    .line 446
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 447
    .line 448
    goto :goto_9

    .line 449
    :cond_b
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 450
    .line 451
    int-to-float p2, p2

    .line 452
    const v0, 0x3f99999a    # 1.2f

    .line 453
    .line 454
    .line 455
    mul-float p2, p2, v0

    .line 456
    .line 457
    float-to-int p2, p2

    .line 458
    :goto_9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->e()I

    .line 459
    .line 460
    .line 461
    move-result v0

    .line 462
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->x:I

    .line 463
    .line 464
    sub-int/2addr v0, v1

    .line 465
    sub-int/2addr v0, p1

    .line 466
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/b0;->Q:Z

    .line 467
    .line 468
    if-eqz p1, :cond_c

    .line 469
    .line 470
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->R:I

    .line 471
    .line 472
    goto :goto_a

    .line 473
    :cond_c
    const/4 p1, 0x0

    .line 474
    :goto_a
    sub-int/2addr v0, p1

    .line 475
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->k:I

    .line 476
    .line 477
    sub-int/2addr v0, p1

    .line 478
    iget-object p1, p0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 479
    .line 480
    iget-boolean v1, p1, Lcom/anagh/openliquid/internal/g1;->w:Z

    .line 481
    .line 482
    if-eqz v1, :cond_d

    .line 483
    .line 484
    iget-boolean v1, p1, Lcom/anagh/openliquid/internal/g1;->x:Z

    .line 485
    .line 486
    if-nez v1, :cond_d

    .line 487
    .line 488
    iget v6, p1, Lcom/anagh/openliquid/internal/g1;->y:I

    .line 489
    .line 490
    :cond_d
    sub-int/2addr v0, v6

    .line 491
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 492
    .line 493
    sub-int/2addr v0, v1

    .line 494
    sub-int/2addr v0, p2

    .line 495
    iget p1, p1, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 496
    .line 497
    div-int/2addr v0, p1

    .line 498
    iput v0, p0, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 499
    .line 500
    :goto_b
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 501
    .line 502
    mul-int/lit8 p1, p1, 0x3

    .line 503
    .line 504
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 505
    .line 506
    mul-int/lit8 p2, p2, 0x4

    .line 507
    .line 508
    add-int/2addr p2, p1

    .line 509
    iput p2, p0, Lcom/anagh/openliquid/internal/b0;->A:I

    .line 510
    .line 511
    iput p2, p0, Lcom/anagh/openliquid/internal/b0;->z:I

    .line 512
    .line 513
    return-void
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

.method public final d(I)I
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget v0, p0, Lcom/anagh/openliquid/internal/b0;->X:I

    .line 7
    .line 8
    add-int/2addr p1, v0

    .line 9
    int-to-double v0, p1

    .line 10
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->x:I

    .line 11
    .line 12
    int-to-double v2, p1

    .line 13
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/b0;->h:Z

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const-wide/high16 v4, 0x3fe8000000000000L    # 0.75

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 21
    .line 22
    iget p1, p1, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 23
    .line 24
    const/4 v4, 0x6

    .line 25
    if-lt p1, v4, :cond_1

    .line 26
    .line 27
    const-wide/high16 v4, 0x3fe0000000000000L    # 0.5

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const-wide v4, 0x3fe3333333333333L    # 0.6

    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    :goto_0
    mul-double v2, v2, v4

    .line 36
    .line 37
    add-double/2addr v2, v0

    .line 38
    double-to-int p1, v2

    .line 39
    return p1
.end method

.method public final e()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/b0;->g:Z

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->m:I

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->l:I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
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

.method public final f()I
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/b0;->g:Z

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->m:I

    .line 4
    .line 5
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->l:I

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    return v0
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

.method public final g()Landroid/graphics/Rect;
    .locals 8

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->m0:I

    .line 7
    .line 8
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->d0:I

    .line 9
    .line 10
    iget v3, p0, Lcom/anagh/openliquid/internal/b0;->g0:I

    .line 11
    .line 12
    add-int/2addr v2, v3

    .line 13
    iget v3, p0, Lcom/anagh/openliquid/internal/b0;->j0:I

    .line 14
    .line 15
    add-int/2addr v2, v3

    .line 16
    add-int/2addr v2, v1

    .line 17
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/b0;->d:Z

    .line 18
    .line 19
    iget v3, p0, Lcom/anagh/openliquid/internal/b0;->n:I

    .line 20
    .line 21
    const/4 v4, 0x0

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->f()I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iget v5, p0, Lcom/anagh/openliquid/internal/b0;->v:I

    .line 29
    .line 30
    mul-int/lit8 v6, v5, 0x2

    .line 31
    .line 32
    sub-int/2addr v1, v6

    .line 33
    iget-object v6, p0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 34
    .line 35
    iget v6, v6, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 36
    .line 37
    iget v7, p0, Lcom/anagh/openliquid/internal/b0;->K:I

    .line 38
    .line 39
    mul-int v7, v7, v6

    .line 40
    .line 41
    sub-int/2addr v1, v7

    .line 42
    add-int/lit8 v6, v6, 0x1

    .line 43
    .line 44
    mul-int/lit8 v6, v6, 0x2

    .line 45
    .line 46
    div-int/2addr v1, v6

    .line 47
    add-int/2addr v1, v5

    .line 48
    sub-int/2addr v3, v1

    .line 49
    invoke-virtual {v0, v1, v4, v3, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 50
    .line 51
    .line 52
    return-object v0

    .line 53
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/b0;->w:Landroid/graphics/Rect;

    .line 54
    .line 55
    iget v5, v1, Landroid/graphics/Rect;->left:I

    .line 56
    .line 57
    iget v6, p0, Lcom/anagh/openliquid/internal/b0;->u:I

    .line 58
    .line 59
    sub-int v5, v6, v5

    .line 60
    .line 61
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 62
    .line 63
    sub-int/2addr v6, v1

    .line 64
    sub-int/2addr v3, v6

    .line 65
    invoke-virtual {v0, v5, v4, v3, v2}, Landroid/graphics/Rect;->set(IIII)V

    .line 66
    .line 67
    .line 68
    return-object v0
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

.method public final i()Landroid/graphics/Rect;
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->g()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/b0;->d:Z

    .line 10
    .line 11
    const/4 v2, 0x0

    .line 12
    if-eqz v1, :cond_2

    .line 13
    .line 14
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/b0;->g:Z

    .line 15
    .line 16
    if-eqz v1, :cond_0

    .line 17
    .line 18
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 22
    .line 23
    int-to-float v1, v1

    .line 24
    const v3, 0x3f99999a    # 1.2f

    .line 25
    .line 26
    .line 27
    mul-float v1, v1, v3

    .line 28
    .line 29
    float-to-int v1, v1

    .line 30
    :goto_0
    iget v3, p0, Lcom/anagh/openliquid/internal/b0;->X:I

    .line 31
    .line 32
    iget v4, p0, Lcom/anagh/openliquid/internal/b0;->x:I

    .line 33
    .line 34
    add-int/2addr v3, v4

    .line 35
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/b0;->Q:Z

    .line 36
    .line 37
    if-eqz v4, :cond_1

    .line 38
    .line 39
    iget v4, p0, Lcom/anagh/openliquid/internal/b0;->R:I

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 v4, 0x0

    .line 43
    :goto_1
    add-int/2addr v3, v4

    .line 44
    add-int/2addr v3, v1

    .line 45
    goto :goto_5

    .line 46
    :cond_2
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->X:I

    .line 47
    .line 48
    iget v3, p0, Lcom/anagh/openliquid/internal/b0;->x:I

    .line 49
    .line 50
    add-int/2addr v1, v3

    .line 51
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/b0;->Q:Z

    .line 52
    .line 53
    if-eqz v4, :cond_3

    .line 54
    .line 55
    iget v4, p0, Lcom/anagh/openliquid/internal/b0;->R:I

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    const/4 v4, 0x0

    .line 59
    :goto_2
    add-int/2addr v1, v4

    .line 60
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/b0;->i:Z

    .line 61
    .line 62
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/b0;->h:Z

    .line 63
    .line 64
    if-eqz v5, :cond_5

    .line 65
    .line 66
    iget v3, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 67
    .line 68
    int-to-double v5, v3

    .line 69
    iget v3, p0, Lcom/anagh/openliquid/internal/b0;->j:F

    .line 70
    .line 71
    float-to-double v7, v3

    .line 72
    if-eqz v4, :cond_4

    .line 73
    .line 74
    const-wide v3, 0x400199999999999aL    # 2.2

    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    goto :goto_3

    .line 80
    :cond_4
    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    .line 81
    .line 82
    :goto_3
    add-double/2addr v7, v3

    .line 83
    mul-double v7, v7, v5

    .line 84
    .line 85
    double-to-int v3, v7

    .line 86
    goto :goto_4

    .line 87
    :cond_5
    if-eqz v4, :cond_6

    .line 88
    .line 89
    goto :goto_4

    .line 90
    :cond_6
    const/4 v3, 0x0

    .line 91
    :goto_4
    add-int/2addr v3, v1

    .line 92
    :goto_5
    invoke-virtual {v0, v2, v2, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 93
    .line 94
    .line 95
    return-object v0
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

.method public final k(Lcom/anagh/openliquid/internal/Launcher;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getOverviewPanel()Landroid/view/ViewGroup;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_3

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 10
    .line 11
    .line 12
    move-result-object p1

    .line 13
    invoke-static {p1}, Lcom/anagh/openliquid/internal/f3;->z(Landroid/content/res/Resources;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->o:I

    .line 18
    .line 19
    int-to-float v1, v1

    .line 20
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->t:F

    .line 21
    .line 22
    mul-float v2, v2, v1

    .line 23
    .line 24
    float-to-int v1, v2

    .line 25
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->p:I

    .line 26
    .line 27
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->q:I

    .line 32
    .line 33
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    check-cast v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 42
    .line 43
    const/16 v3, 0x51

    .line 44
    .line 45
    iput v3, v2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    const/4 v4, 0x0

    .line 49
    const/4 v5, 0x0

    .line 50
    :goto_0
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    const/16 v7, 0x8

    .line 55
    .line 56
    if-ge v4, v6, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eq v6, v7, :cond_1

    .line 67
    .line 68
    add-int/lit8 v5, v5, 0x1

    .line 69
    .line 70
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_2
    iget v4, p0, Lcom/anagh/openliquid/internal/b0;->r:I

    .line 74
    .line 75
    mul-int v4, v4, v5

    .line 76
    .line 77
    add-int/lit8 v6, v5, -0x1

    .line 78
    .line 79
    iget v8, p0, Lcom/anagh/openliquid/internal/b0;->s:I

    .line 80
    .line 81
    mul-int v8, v8, v6

    .line 82
    .line 83
    add-int/2addr v8, v4

    .line 84
    iget v9, p0, Lcom/anagh/openliquid/internal/b0;->n:I

    .line 85
    .line 86
    invoke-static {v9, v8}, Ljava/lang/Math;->min(II)I

    .line 87
    .line 88
    .line 89
    move-result v8

    .line 90
    iput v8, v2, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 91
    .line 92
    iput v1, v2, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 93
    .line 94
    invoke-virtual {v0, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 95
    .line 96
    .line 97
    iget v1, v2, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 98
    .line 99
    if-le v1, v4, :cond_6

    .line 100
    .line 101
    const/4 v2, 0x1

    .line 102
    if-le v5, v2, :cond_6

    .line 103
    .line 104
    sub-int/2addr v1, v4

    .line 105
    div-int/2addr v1, v6

    .line 106
    const/4 v2, 0x0

    .line 107
    move-object v4, v2

    .line 108
    :goto_1
    if-ge v3, v5, :cond_6

    .line 109
    .line 110
    if-eqz v4, :cond_4

    .line 111
    .line 112
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 113
    .line 114
    .line 115
    move-result-object v6

    .line 116
    check-cast v6, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 117
    .line 118
    if-eqz p1, :cond_3

    .line 119
    .line 120
    iput v1, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 121
    .line 122
    goto :goto_2

    .line 123
    :cond_3
    iput v1, v6, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 124
    .line 125
    :goto_2
    invoke-virtual {v4, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 126
    .line 127
    .line 128
    move-object v4, v2

    .line 129
    :cond_4
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 130
    .line 131
    .line 132
    move-result-object v6

    .line 133
    invoke-virtual {v6}, Landroid/view/View;->getVisibility()I

    .line 134
    .line 135
    .line 136
    move-result v8

    .line 137
    if-eq v8, v7, :cond_5

    .line 138
    .line 139
    move-object v4, v6

    .line 140
    :cond_5
    add-int/lit8 v3, v3, 0x1

    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_6
    :goto_3
    return-void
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
.end method

.method public final l(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p1, v0, :cond_1

    .line 3
    .line 4
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->W:I

    .line 5
    .line 6
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->X:I

    .line 7
    .line 8
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->l0:I

    .line 9
    .line 10
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->m0:I

    .line 11
    .line 12
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->i0:I

    .line 13
    .line 14
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->j0:I

    .line 15
    .line 16
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/b0;->f:Z

    .line 17
    .line 18
    if-eqz p1, :cond_0

    .line 19
    .line 20
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->e0:I

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->f0:I

    .line 24
    .line 25
    :goto_0
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->g0:I

    .line 26
    .line 27
    return-void

    .line 28
    :cond_1
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->V:I

    .line 29
    .line 30
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->X:I

    .line 31
    .line 32
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->k0:I

    .line 33
    .line 34
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->m0:I

    .line 35
    .line 36
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->h0:I

    .line 37
    .line 38
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->j0:I

    .line 39
    .line 40
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->f0:I

    .line 41
    .line 42
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->g0:I

    .line 43
    .line 44
    return-void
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
.end method

.method public final m(ILandroid/content/res/Resources;Landroid/util/DisplayMetrics;)V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 3
    .line 4
    iget v2, v1, Lcom/anagh/openliquid/internal/g1;->h:I

    .line 5
    .line 6
    iput v2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 7
    .line 8
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->J:I

    .line 9
    .line 10
    const p1, 0x7f070105

    .line 11
    .line 12
    .line 13
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->k0:I

    .line 18
    .line 19
    const p1, 0x7f070106

    .line 20
    .line 21
    .line 22
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->l0:I

    .line 27
    .line 28
    const p1, 0x7f0702f5

    .line 29
    .line 30
    .line 31
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->b0:I

    .line 36
    .line 37
    const p1, 0x7f0702f4

    .line 38
    .line 39
    .line 40
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->c0:I

    .line 45
    .line 46
    const p1, 0x7f070104

    .line 47
    .line 48
    .line 49
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->f0:I

    .line 54
    .line 55
    const p1, 0x7f070107

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, p1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 59
    .line 60
    .line 61
    move-result p1

    .line 62
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->e0:I

    .line 63
    .line 64
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/b0;->d:Z

    .line 65
    .line 66
    if-eqz p1, :cond_0

    .line 67
    .line 68
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->b0:I

    .line 69
    .line 70
    iput v2, p0, Lcom/anagh/openliquid/internal/b0;->d0:I

    .line 71
    .line 72
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->c0:I

    .line 73
    .line 74
    const v3, 0x7f070103

    .line 75
    .line 76
    .line 77
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 78
    .line 79
    .line 80
    move-result v3

    .line 81
    add-int/2addr v3, v2

    .line 82
    iput v3, p0, Lcom/anagh/openliquid/internal/b0;->h0:I

    .line 83
    .line 84
    iput v3, p0, Lcom/anagh/openliquid/internal/b0;->i0:I

    .line 85
    .line 86
    goto :goto_0

    .line 87
    :cond_0
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->b0:I

    .line 88
    .line 89
    iput v2, p0, Lcom/anagh/openliquid/internal/b0;->d0:I

    .line 90
    .line 91
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->c0:I

    .line 92
    .line 93
    const v3, 0x7f070102

    .line 94
    .line 95
    .line 96
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 97
    .line 98
    .line 99
    move-result v3

    .line 100
    add-int/2addr v3, v2

    .line 101
    iput v3, p0, Lcom/anagh/openliquid/internal/b0;->h0:I

    .line 102
    .line 103
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->c0:I

    .line 104
    .line 105
    const v3, 0x7f070101

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 109
    .line 110
    .line 111
    move-result v3

    .line 112
    add-int/2addr v3, v2

    .line 113
    iput v3, p0, Lcom/anagh/openliquid/internal/b0;->i0:I

    .line 114
    .line 115
    :goto_0
    iget v2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 116
    .line 117
    invoke-virtual {p0, v2, p2}, Lcom/anagh/openliquid/internal/b0;->c(ILandroid/content/res/Resources;)V

    .line 118
    .line 119
    .line 120
    const/4 v2, 0x0

    .line 121
    const/4 v3, 0x2

    .line 122
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/b0;->g:Z

    .line 123
    .line 124
    if-nez p1, :cond_1

    .line 125
    .line 126
    if-eqz v4, :cond_4

    .line 127
    .line 128
    :cond_1
    sget-object v5, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 129
    .line 130
    const/high16 v5, 0x42100000    # 36.0f

    .line 131
    .line 132
    invoke-static {v0, v5, p3}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 133
    .line 134
    .line 135
    move-result p3

    .line 136
    invoke-static {p3}, Ljava/lang/Math;->round(F)I

    .line 137
    .line 138
    .line 139
    move-result p3

    .line 140
    const/4 v5, 0x0

    .line 141
    :goto_1
    if-ge v5, v3, :cond_4

    .line 142
    .line 143
    iget v6, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 144
    .line 145
    iget v7, p0, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 146
    .line 147
    add-int/2addr v7, v6

    .line 148
    int-to-float v7, v7

    .line 149
    const v8, 0x3f8a3d71    # 1.08f

    .line 150
    .line 151
    .line 152
    mul-float v7, v7, v8

    .line 153
    .line 154
    float-to-int v7, v7

    .line 155
    iget v8, p0, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 156
    .line 157
    if-ge v8, v7, :cond_4

    .line 158
    .line 159
    if-gt v6, p3, :cond_2

    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_2
    int-to-float v6, v6

    .line 163
    int-to-float v8, v8

    .line 164
    invoke-static {v0, v7}, Ljava/lang/Math;->max(II)I

    .line 165
    .line 166
    .line 167
    move-result v7

    .line 168
    int-to-float v7, v7

    .line 169
    div-float/2addr v8, v7

    .line 170
    mul-float v8, v8, v6

    .line 171
    .line 172
    const v6, 0x3f75c28f    # 0.96f

    .line 173
    .line 174
    .line 175
    mul-float v8, v8, v6

    .line 176
    .line 177
    float-to-int v6, v8

    .line 178
    invoke-static {p3, v6}, Ljava/lang/Math;->max(II)I

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    iget v7, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 183
    .line 184
    if-lt v6, v7, :cond_3

    .line 185
    .line 186
    goto :goto_2

    .line 187
    :cond_3
    invoke-virtual {p0, v6, p2}, Lcom/anagh/openliquid/internal/b0;->c(ILandroid/content/res/Resources;)V

    .line 188
    .line 189
    .line 190
    add-int/2addr v5, v0

    .line 191
    goto :goto_1

    .line 192
    :cond_4
    :goto_2
    iget p3, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 193
    .line 194
    iget v5, p0, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 195
    .line 196
    add-int/2addr p3, v5

    .line 197
    iget v5, p0, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 198
    .line 199
    invoke-static {p3, v5}, Ljava/lang/Math;->max(II)I

    .line 200
    .line 201
    .line 202
    move-result p3

    .line 203
    iput p3, p0, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 204
    .line 205
    const p3, 0x7f0700f1

    .line 206
    .line 207
    .line 208
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 209
    .line 210
    .line 211
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 212
    .line 213
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 214
    .line 215
    .line 216
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 217
    .line 218
    int-to-double v5, p2

    .line 219
    const-wide v7, 0x3fdccccccccccccdL    # 0.45

    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    mul-double v5, v5, v7

    .line 225
    .line 226
    double-to-int p3, v5

    .line 227
    iput p3, p0, Lcom/anagh/openliquid/internal/b0;->D:I

    .line 228
    .line 229
    if-nez p1, :cond_6

    .line 230
    .line 231
    if-eqz v4, :cond_5

    .line 232
    .line 233
    goto :goto_3

    .line 234
    :cond_5
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->K:I

    .line 235
    .line 236
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->N:I

    .line 237
    .line 238
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 239
    .line 240
    iget p3, p0, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 241
    .line 242
    add-int/2addr p2, p3

    .line 243
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 244
    .line 245
    .line 246
    move-result p1

    .line 247
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->O:I

    .line 248
    .line 249
    goto/16 :goto_5

    .line 250
    .line 251
    :cond_6
    :goto_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->f()I

    .line 252
    .line 253
    .line 254
    move-result p1

    .line 255
    int-to-float p1, p1

    .line 256
    if-eqz v4, :cond_7

    .line 257
    .line 258
    const p2, 0x3f147ae1    # 0.58f

    .line 259
    .line 260
    .line 261
    goto :goto_4

    .line 262
    :cond_7
    const p2, 0x3f428f5c    # 0.76f

    .line 263
    .line 264
    .line 265
    :goto_4
    mul-float p1, p1, p2

    .line 266
    .line 267
    float-to-int p1, p1

    .line 268
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/b0;->e()I

    .line 269
    .line 270
    .line 271
    move-result p2

    .line 272
    int-to-float p2, p2

    .line 273
    const p3, 0x3f28f5c3    # 0.66f

    .line 274
    .line 275
    .line 276
    mul-float p2, p2, p3

    .line 277
    .line 278
    float-to-int p2, p2

    .line 279
    iget p3, v1, Lcom/anagh/openliquid/internal/g1;->f:I

    .line 280
    .line 281
    invoke-static {v0, p3}, Ljava/lang/Math;->max(II)I

    .line 282
    .line 283
    .line 284
    move-result p3

    .line 285
    iget v1, v1, Lcom/anagh/openliquid/internal/g1;->e:I

    .line 286
    .line 287
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 288
    .line 289
    .line 290
    move-result v0

    .line 291
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->K:I

    .line 292
    .line 293
    iget v4, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 294
    .line 295
    iget v5, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 296
    .line 297
    add-int/2addr v5, v4

    .line 298
    int-to-float v4, v4

    .line 299
    const/high16 v6, 0x3fe00000    # 1.75f

    .line 300
    .line 301
    mul-float v4, v4, v6

    .line 302
    .line 303
    float-to-int v4, v4

    .line 304
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 305
    .line 306
    .line 307
    move-result v4

    .line 308
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 309
    .line 310
    .line 311
    move-result v1

    .line 312
    iput v1, p0, Lcom/anagh/openliquid/internal/b0;->N:I

    .line 313
    .line 314
    iget v4, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 315
    .line 316
    add-int/lit8 v4, v4, 0x8

    .line 317
    .line 318
    iget v5, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 319
    .line 320
    mul-int/lit8 v5, v5, 0x2

    .line 321
    .line 322
    sub-int/2addr p1, v5

    .line 323
    div-int/2addr p1, p3

    .line 324
    invoke-static {v4, p1}, Ljava/lang/Math;->max(II)I

    .line 325
    .line 326
    .line 327
    move-result p1

    .line 328
    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    .line 329
    .line 330
    .line 331
    move-result p1

    .line 332
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->N:I

    .line 333
    .line 334
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 335
    .line 336
    iget p3, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 337
    .line 338
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 339
    .line 340
    add-int/2addr v1, p3

    .line 341
    iget v4, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 342
    .line 343
    int-to-float v4, v4

    .line 344
    const v5, 0x3ecccccd    # 0.4f

    .line 345
    .line 346
    .line 347
    mul-float v4, v4, v5

    .line 348
    .line 349
    float-to-int v4, v4

    .line 350
    add-int/2addr v1, v4

    .line 351
    int-to-float p3, p3

    .line 352
    mul-float p3, p3, v6

    .line 353
    .line 354
    float-to-int p3, p3

    .line 355
    invoke-static {v1, p3}, Ljava/lang/Math;->max(II)I

    .line 356
    .line 357
    .line 358
    move-result p3

    .line 359
    invoke-static {p1, p3}, Ljava/lang/Math;->min(II)I

    .line 360
    .line 361
    .line 362
    move-result p1

    .line 363
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->O:I

    .line 364
    .line 365
    iget p3, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 366
    .line 367
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 368
    .line 369
    add-int/2addr p3, v1

    .line 370
    iget v1, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 371
    .line 372
    mul-int/lit8 v1, v1, 0x4

    .line 373
    .line 374
    sub-int/2addr p2, v1

    .line 375
    div-int/2addr p2, v0

    .line 376
    invoke-static {p3, p2}, Ljava/lang/Math;->max(II)I

    .line 377
    .line 378
    .line 379
    move-result p2

    .line 380
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 381
    .line 382
    .line 383
    move-result p1

    .line 384
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->O:I

    .line 385
    .line 386
    :goto_5
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 387
    .line 388
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->M:I

    .line 389
    .line 390
    iget p1, p0, Lcom/anagh/openliquid/internal/b0;->H:I

    .line 391
    .line 392
    int-to-float p1, p1

    .line 393
    sget-object p2, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 394
    .line 395
    new-instance p2, Landroid/graphics/Paint;

    .line 396
    .line 397
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 398
    .line 399
    .line 400
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {p2}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    .line 404
    .line 405
    .line 406
    move-result-object p1

    .line 407
    iget p2, p1, Landroid/graphics/Paint$FontMetrics;->top:F

    .line 408
    .line 409
    neg-float p2, p2

    .line 410
    iget p1, p1, Landroid/graphics/Paint$FontMetrics;->bottom:F

    .line 411
    .line 412
    add-float/2addr p2, p1

    .line 413
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 414
    .line 415
    .line 416
    move-result p1

    .line 417
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->O:I

    .line 418
    .line 419
    iget p3, p0, Lcom/anagh/openliquid/internal/b0;->M:I

    .line 420
    .line 421
    sub-int/2addr p2, p3

    .line 422
    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    .line 423
    .line 424
    .line 425
    move-result p1

    .line 426
    sub-int/2addr p2, p1

    .line 427
    invoke-static {v2, p2}, Ljava/lang/Math;->max(II)I

    .line 428
    .line 429
    .line 430
    move-result p1

    .line 431
    iget p2, p0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 432
    .line 433
    mul-int/lit8 p2, p2, 0x2

    .line 434
    .line 435
    sub-int/2addr p2, p1

    .line 436
    invoke-static {v2, p2}, Ljava/lang/Math;->max(II)I

    .line 437
    .line 438
    .line 439
    move-result p1

    .line 440
    iput p1, p0, Lcom/anagh/openliquid/internal/b0;->P:I

    .line 441
    .line 442
    return-void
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
