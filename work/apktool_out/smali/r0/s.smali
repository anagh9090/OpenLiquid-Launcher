.class public final Lr0/s;
.super Lr0/J;
.source "SourceFile"

# interfaces
.implements Lr0/N;


# instance fields
.field public A:I

.field public B:Landroidx/recyclerview/widget/RecyclerView;

.field public final C:Lcom/google/android/gms/ads/internal/util/G;

.field public D:Landroid/view/VelocityTracker;

.field public E:Ljava/util/ArrayList;

.field public F:Ljava/util/ArrayList;

.field public G:Landroid/view/View;

.field public H:LO/k;

.field public I:Lr0/r;

.field public final J:Lr0/o;

.field public K:Landroid/graphics/Rect;

.field public L:J

.field public final k:Ljava/util/ArrayList;

.field public final l:[F

.field public m:Lr0/e0;

.field public n:F

.field public o:F

.field public p:F

.field public q:F

.field public r:F

.field public s:F

.field public t:F

.field public u:F

.field public v:I

.field public final w:Lr0/q;

.field public x:I

.field public y:I

.field public final z:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>(Lr0/q;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lr0/s;->k:Ljava/util/ArrayList;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    new-array v0, v0, [F

    .line 13
    .line 14
    iput-object v0, p0, Lr0/s;->l:[F

    .line 15
    .line 16
    const/4 v0, 0x0

    .line 17
    iput-object v0, p0, Lr0/s;->m:Lr0/e0;

    .line 18
    .line 19
    const/4 v1, -0x1

    .line 20
    iput v1, p0, Lr0/s;->v:I

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    iput v1, p0, Lr0/s;->x:I

    .line 24
    .line 25
    new-instance v1, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object v1, p0, Lr0/s;->z:Ljava/util/ArrayList;

    .line 31
    .line 32
    new-instance v1, Lcom/google/android/gms/ads/internal/util/G;

    .line 33
    .line 34
    const/16 v2, 0xc

    .line 35
    .line 36
    invoke-direct {v1, v2, p0}, Lcom/google/android/gms/ads/internal/util/G;-><init>(ILjava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    iput-object v1, p0, Lr0/s;->C:Lcom/google/android/gms/ads/internal/util/G;

    .line 40
    .line 41
    iput-object v0, p0, Lr0/s;->G:Landroid/view/View;

    .line 42
    .line 43
    new-instance v0, Lr0/o;

    .line 44
    .line 45
    invoke-direct {v0, p0}, Lr0/o;-><init>(Lr0/s;)V

    .line 46
    .line 47
    .line 48
    iput-object v0, p0, Lr0/s;->J:Lr0/o;

    .line 49
    .line 50
    iput-object p1, p0, Lr0/s;->w:Lr0/q;

    .line 51
    .line 52
    return-void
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

.method public static p(Landroid/view/View;FFFF)Z
    .locals 1

    .line 1
    cmpl-float v0, p1, p3

    .line 2
    .line 3
    if-ltz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    add-float/2addr p3, v0

    .line 11
    cmpg-float p1, p1, p3

    .line 12
    .line 13
    if-gtz p1, :cond_0

    .line 14
    .line 15
    cmpl-float p1, p2, p4

    .line 16
    .line 17
    if-ltz p1, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    int-to-float p0, p0

    .line 24
    add-float/2addr p4, p0

    .line 25
    cmpg-float p0, p2, p4

    .line 26
    .line 27
    if-gtz p0, :cond_0

    .line 28
    .line 29
    const/4 p0, 0x1

    .line 30
    return p0

    .line 31
    :cond_0
    const/4 p0, 0x0

    .line 32
    return p0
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
.method public final a(Landroid/view/View;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final c(Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-virtual {p0, p1}, Lr0/s;->r(Landroid/view/View;)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroidx/recyclerview/widget/RecyclerView;->R(Landroid/view/View;)Lr0/e0;

    .line 7
    .line 8
    .line 9
    move-result-object p1

    .line 10
    if-nez p1, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object v0, p0, Lr0/s;->m:Lr0/e0;

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    if-ne p1, v0, :cond_1

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p0, p1, v1}, Lr0/s;->s(Lr0/e0;I)V

    .line 22
    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0, p1, v1}, Lr0/s;->m(Lr0/e0;Z)V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lr0/s;->k:Ljava/util/ArrayList;

    .line 29
    .line 30
    iget-object v1, p1, Lr0/e0;->k:Landroid/view/View;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    iget-object v0, p0, Lr0/s;->w:Lr0/q;

    .line 39
    .line 40
    iget-object v1, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 41
    .line 42
    invoke-virtual {v0, v1, p1}, Lr0/q;->a(Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    :goto_0
    return-void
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

.method public final f(Landroid/graphics/Rect;Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Rect;->setEmpty()V

    .line 2
    .line 3
    .line 4
    return-void
    .line 5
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

.method public final g(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lr0/s;->m:Lr0/e0;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    iget-object v1, v0, Lr0/s;->l:[F

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lr0/s;->o([F)V

    .line 11
    .line 12
    .line 13
    aget v3, v1, v2

    .line 14
    .line 15
    const/4 v4, 0x1

    .line 16
    aget v1, v1, v4

    .line 17
    .line 18
    move v9, v1

    .line 19
    move v10, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const/4 v3, 0x0

    .line 22
    const/4 v9, 0x0

    .line 23
    const/4 v10, 0x0

    .line 24
    :goto_0
    iget-object v11, v0, Lr0/s;->m:Lr0/e0;

    .line 25
    .line 26
    iget-object v12, v0, Lr0/s;->z:Ljava/util/ArrayList;

    .line 27
    .line 28
    iget v13, v0, Lr0/s;->x:I

    .line 29
    .line 30
    iget-object v1, v0, Lr0/s;->w:Lr0/q;

    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v14

    .line 39
    const/4 v15, 0x0

    .line 40
    :goto_1
    if-ge v15, v14, :cond_3

    .line 41
    .line 42
    invoke-interface {v12, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Lr0/p;

    .line 47
    .line 48
    iget-object v3, v2, Lr0/p;->o:Lr0/e0;

    .line 49
    .line 50
    iget v4, v2, Lr0/p;->k:F

    .line 51
    .line 52
    iget v5, v2, Lr0/p;->m:F

    .line 53
    .line 54
    cmpl-float v6, v4, v5

    .line 55
    .line 56
    if-nez v6, :cond_1

    .line 57
    .line 58
    iget-object v4, v3, Lr0/e0;->k:Landroid/view/View;

    .line 59
    .line 60
    invoke-virtual {v4}, Landroid/view/View;->getTranslationX()F

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    iput v4, v2, Lr0/p;->s:F

    .line 65
    .line 66
    goto :goto_2

    .line 67
    :cond_1
    iget v6, v2, Lr0/p;->w:F

    .line 68
    .line 69
    invoke-static {v5, v4, v6, v4}, Lw3/a0;->a(FFFF)F

    .line 70
    .line 71
    .line 72
    move-result v4

    .line 73
    iput v4, v2, Lr0/p;->s:F

    .line 74
    .line 75
    :goto_2
    iget v4, v2, Lr0/p;->l:F

    .line 76
    .line 77
    iget v5, v2, Lr0/p;->n:F

    .line 78
    .line 79
    cmpl-float v6, v4, v5

    .line 80
    .line 81
    if-nez v6, :cond_2

    .line 82
    .line 83
    iget-object v3, v3, Lr0/e0;->k:Landroid/view/View;

    .line 84
    .line 85
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    iput v3, v2, Lr0/p;->t:F

    .line 90
    .line 91
    goto :goto_3

    .line 92
    :cond_2
    iget v3, v2, Lr0/p;->w:F

    .line 93
    .line 94
    invoke-static {v5, v4, v3, v4}, Lw3/a0;->a(FFFF)F

    .line 95
    .line 96
    .line 97
    move-result v3

    .line 98
    iput v3, v2, Lr0/p;->t:F

    .line 99
    .line 100
    :goto_3
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    .line 101
    .line 102
    .line 103
    move-result v3

    .line 104
    iget v5, v2, Lr0/p;->s:F

    .line 105
    .line 106
    iget v6, v2, Lr0/p;->t:F

    .line 107
    .line 108
    iget-object v4, v2, Lr0/p;->o:Lr0/e0;

    .line 109
    .line 110
    iget v7, v2, Lr0/p;->p:I

    .line 111
    .line 112
    const/4 v8, 0x0

    .line 113
    move-object/from16 v2, p1

    .line 114
    .line 115
    move v0, v3

    .line 116
    move-object/from16 v3, p2

    .line 117
    .line 118
    invoke-virtual/range {v1 .. v8}, Lr0/q;->l(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;FFIZ)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 122
    .line 123
    .line 124
    add-int/lit8 v15, v15, 0x1

    .line 125
    .line 126
    move-object/from16 v0, p0

    .line 127
    .line 128
    goto :goto_1

    .line 129
    :cond_3
    move-object/from16 v2, p1

    .line 130
    .line 131
    if-eqz v11, :cond_4

    .line 132
    .line 133
    invoke-virtual {v2}, Landroid/graphics/Canvas;->save()I

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    const/4 v8, 0x1

    .line 138
    move-object/from16 v3, p2

    .line 139
    .line 140
    move v6, v9

    .line 141
    move v5, v10

    .line 142
    move-object v4, v11

    .line 143
    move v7, v13

    .line 144
    invoke-virtual/range {v1 .. v8}, Lr0/q;->l(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;FFIZ)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v2, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 148
    .line 149
    .line 150
    :cond_4
    return-void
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

.method public final h(Landroid/graphics/Canvas;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 9

    .line 1
    iget-object v0, p0, Lr0/s;->m:Lr0/e0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lr0/s;->l:[F

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lr0/s;->o([F)V

    .line 10
    .line 11
    .line 12
    aget v3, v0, v1

    .line 13
    .line 14
    aget v0, v0, v2

    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lr0/s;->m:Lr0/e0;

    .line 17
    .line 18
    iget-object v3, p0, Lr0/s;->z:Ljava/util/ArrayList;

    .line 19
    .line 20
    iget-object v4, p0, Lr0/s;->w:Lr0/q;

    .line 21
    .line 22
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v5

    .line 29
    const/4 v6, 0x0

    .line 30
    :goto_0
    if-ge v6, v5, :cond_1

    .line 31
    .line 32
    invoke-interface {v3, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v7

    .line 36
    check-cast v7, Lr0/p;

    .line 37
    .line 38
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 39
    .line 40
    .line 41
    move-result v8

    .line 42
    iget-object v7, v7, Lr0/p;->o:Lr0/e0;

    .line 43
    .line 44
    invoke-virtual {v4, v7}, Lr0/q;->m(Lr0/e0;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p1, v8}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v6, v6, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_1
    if-eqz v0, :cond_2

    .line 54
    .line 55
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 56
    .line 57
    .line 58
    move-result v6

    .line 59
    invoke-virtual {v4, v0}, Lr0/q;->m(Lr0/e0;)V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p1, v6}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 63
    .line 64
    .line 65
    :cond_2
    sub-int/2addr v5, v2

    .line 66
    :goto_1
    if-ltz v5, :cond_5

    .line 67
    .line 68
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    check-cast p1, Lr0/p;

    .line 73
    .line 74
    iget-boolean v0, p1, Lr0/p;->v:Z

    .line 75
    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    iget-boolean p1, p1, Lr0/p;->r:Z

    .line 79
    .line 80
    if-nez p1, :cond_3

    .line 81
    .line 82
    invoke-interface {v3, v5}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    goto :goto_2

    .line 86
    :cond_3
    if-nez v0, :cond_4

    .line 87
    .line 88
    const/4 v1, 0x1

    .line 89
    :cond_4
    :goto_2
    add-int/lit8 v5, v5, -0x1

    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_5
    if-eqz v1, :cond_6

    .line 93
    .line 94
    invoke-virtual {p2}, Landroid/view/View;->invalidate()V

    .line 95
    .line 96
    .line 97
    :cond_6
    return-void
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

.method public final i(Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget-object v1, p0, Lr0/s;->J:Lr0/o;

    .line 8
    .line 9
    if-eqz v0, :cond_6

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView;->k0(Lr0/J;)V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 15
    .line 16
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->A:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    iget-object v2, v0, Landroidx/recyclerview/widget/RecyclerView;->B:Lr0/P;

    .line 22
    .line 23
    const/4 v3, 0x0

    .line 24
    if-ne v2, v1, :cond_1

    .line 25
    .line 26
    iput-object v3, v0, Landroidx/recyclerview/widget/RecyclerView;->B:Lr0/P;

    .line 27
    .line 28
    :cond_1
    iget-object v0, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 29
    .line 30
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->M:Ljava/util/ArrayList;

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    :goto_0
    iget-object v0, p0, Lr0/s;->z:Ljava/util/ArrayList;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 41
    .line 42
    .line 43
    move-result v2

    .line 44
    add-int/lit8 v2, v2, -0x1

    .line 45
    .line 46
    :goto_1
    const/4 v4, 0x0

    .line 47
    if-ltz v2, :cond_3

    .line 48
    .line 49
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    check-cast v4, Lr0/p;

    .line 54
    .line 55
    iget-object v5, v4, Lr0/p;->q:Landroid/animation/ValueAnimator;

    .line 56
    .line 57
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->cancel()V

    .line 58
    .line 59
    .line 60
    iget-object v5, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 61
    .line 62
    iget-object v4, v4, Lr0/p;->o:Lr0/e0;

    .line 63
    .line 64
    iget-object v6, p0, Lr0/s;->w:Lr0/q;

    .line 65
    .line 66
    invoke-virtual {v6, v5, v4}, Lr0/q;->a(Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;)V

    .line 67
    .line 68
    .line 69
    add-int/lit8 v2, v2, -0x1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 73
    .line 74
    .line 75
    iput-object v3, p0, Lr0/s;->G:Landroid/view/View;

    .line 76
    .line 77
    iget-object v0, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 78
    .line 79
    if-eqz v0, :cond_4

    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 82
    .line 83
    .line 84
    iput-object v3, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 85
    .line 86
    :cond_4
    iget-object v0, p0, Lr0/s;->I:Lr0/r;

    .line 87
    .line 88
    if-eqz v0, :cond_5

    .line 89
    .line 90
    iput-boolean v4, v0, Lr0/r;->a:Z

    .line 91
    .line 92
    iput-object v3, p0, Lr0/s;->I:Lr0/r;

    .line 93
    .line 94
    :cond_5
    iget-object v0, p0, Lr0/s;->H:LO/k;

    .line 95
    .line 96
    if-eqz v0, :cond_6

    .line 97
    .line 98
    iput-object v3, p0, Lr0/s;->H:LO/k;

    .line 99
    .line 100
    :cond_6
    iput-object p1, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 101
    .line 102
    if-eqz p1, :cond_8

    .line 103
    .line 104
    invoke-virtual {p1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 105
    .line 106
    .line 107
    move-result-object p1

    .line 108
    const v0, 0x7f07013b

    .line 109
    .line 110
    .line 111
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    iput v0, p0, Lr0/s;->p:F

    .line 116
    .line 117
    const v0, 0x7f07013a

    .line 118
    .line 119
    .line 120
    invoke-virtual {p1, v0}, Landroid/content/res/Resources;->getDimension(I)F

    .line 121
    .line 122
    .line 123
    move-result p1

    .line 124
    iput p1, p0, Lr0/s;->q:F

    .line 125
    .line 126
    iget-object p1, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 127
    .line 128
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 137
    .line 138
    .line 139
    move-result p1

    .line 140
    iput p1, p0, Lr0/s;->A:I

    .line 141
    .line 142
    iget-object p1, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 143
    .line 144
    invoke-virtual {p1, p0}, Landroidx/recyclerview/widget/RecyclerView;->l(Lr0/J;)V

    .line 145
    .line 146
    .line 147
    iget-object p1, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 148
    .line 149
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->A:Ljava/util/ArrayList;

    .line 150
    .line 151
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    iget-object p1, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 155
    .line 156
    iget-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->M:Ljava/util/ArrayList;

    .line 157
    .line 158
    if-nez v0, :cond_7

    .line 159
    .line 160
    new-instance v0, Ljava/util/ArrayList;

    .line 161
    .line 162
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 163
    .line 164
    .line 165
    iput-object v0, p1, Landroidx/recyclerview/widget/RecyclerView;->M:Ljava/util/ArrayList;

    .line 166
    .line 167
    :cond_7
    iget-object p1, p1, Landroidx/recyclerview/widget/RecyclerView;->M:Ljava/util/ArrayList;

    .line 168
    .line 169
    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 170
    .line 171
    .line 172
    new-instance p1, Lr0/r;

    .line 173
    .line 174
    invoke-direct {p1, p0}, Lr0/r;-><init>(Lr0/s;)V

    .line 175
    .line 176
    .line 177
    iput-object p1, p0, Lr0/s;->I:Lr0/r;

    .line 178
    .line 179
    new-instance p1, LO/k;

    .line 180
    .line 181
    iget-object v0, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 182
    .line 183
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 184
    .line 185
    .line 186
    move-result-object v0

    .line 187
    iget-object v1, p0, Lr0/s;->I:Lr0/r;

    .line 188
    .line 189
    invoke-direct {p1, v0, v1}, LO/k;-><init>(Landroid/content/Context;Landroid/view/GestureDetector$OnGestureListener;)V

    .line 190
    .line 191
    .line 192
    iput-object p1, p0, Lr0/s;->H:LO/k;

    .line 193
    .line 194
    :cond_8
    :goto_2
    return-void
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

.method public final j(Lr0/e0;I)I
    .locals 7

    .line 1
    and-int/lit8 p1, p2, 0xc

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    iget p1, p0, Lr0/s;->r:F

    .line 6
    .line 7
    const/4 v0, 0x4

    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    cmpl-float p1, p1, v2

    .line 12
    .line 13
    if-lez p1, :cond_0

    .line 14
    .line 15
    const/16 p1, 0x8

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x4

    .line 19
    :goto_0
    iget-object v3, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 20
    .line 21
    iget-object v4, p0, Lr0/s;->w:Lr0/q;

    .line 22
    .line 23
    if-eqz v3, :cond_2

    .line 24
    .line 25
    iget v5, p0, Lr0/s;->v:I

    .line 26
    .line 27
    const/4 v6, -0x1

    .line 28
    if-le v5, v6, :cond_2

    .line 29
    .line 30
    iget v5, p0, Lr0/s;->q:F

    .line 31
    .line 32
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    .line 34
    .line 35
    const/16 v6, 0x3e8

    .line 36
    .line 37
    invoke-virtual {v3, v6, v5}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 38
    .line 39
    .line 40
    iget-object v3, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 41
    .line 42
    iget v5, p0, Lr0/s;->v:I

    .line 43
    .line 44
    invoke-virtual {v3, v5}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    iget-object v5, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 49
    .line 50
    iget v6, p0, Lr0/s;->v:I

    .line 51
    .line 52
    invoke-virtual {v5, v6}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    cmpl-float v2, v3, v2

    .line 57
    .line 58
    if-lez v2, :cond_1

    .line 59
    .line 60
    const/16 v0, 0x8

    .line 61
    .line 62
    :cond_1
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 63
    .line 64
    .line 65
    move-result v1

    .line 66
    and-int v2, v0, p2

    .line 67
    .line 68
    if-eqz v2, :cond_2

    .line 69
    .line 70
    if-ne p1, v0, :cond_2

    .line 71
    .line 72
    iget v2, p0, Lr0/s;->p:F

    .line 73
    .line 74
    cmpl-float v2, v1, v2

    .line 75
    .line 76
    if-ltz v2, :cond_2

    .line 77
    .line 78
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    cmpl-float v1, v1, v2

    .line 83
    .line 84
    if-lez v1, :cond_2

    .line 85
    .line 86
    return v0

    .line 87
    :cond_2
    iget-object v0, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    int-to-float v0, v0

    .line 94
    invoke-virtual {v4}, Lr0/q;->g()F

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    mul-float v1, v1, v0

    .line 99
    .line 100
    and-int/2addr p2, p1

    .line 101
    if-eqz p2, :cond_3

    .line 102
    .line 103
    iget p2, p0, Lr0/s;->r:F

    .line 104
    .line 105
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    cmpl-float p2, p2, v1

    .line 110
    .line 111
    if-lez p2, :cond_3

    .line 112
    .line 113
    return p1

    .line 114
    :cond_3
    const/4 p1, 0x0

    .line 115
    return p1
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

.method public final k(IILandroid/view/MotionEvent;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lr0/s;->m:Lr0/e0;

    .line 3
    .line 4
    if-nez v1, :cond_e

    .line 5
    .line 6
    const/4 v1, 0x2

    .line 7
    if-ne p1, v1, :cond_e

    .line 8
    .line 9
    iget p1, p0, Lr0/s;->x:I

    .line 10
    .line 11
    if-eq p1, v1, :cond_e

    .line 12
    .line 13
    iget-object p1, p0, Lr0/s;->w:Lr0/q;

    .line 14
    .line 15
    invoke-virtual {p1}, Lr0/q;->i()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-nez v2, :cond_0

    .line 20
    .line 21
    goto/16 :goto_1

    .line 22
    .line 23
    :cond_0
    iget-object v2, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 24
    .line 25
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getScrollState()I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-ne v2, v0, :cond_1

    .line 30
    .line 31
    goto/16 :goto_1

    .line 32
    .line 33
    :cond_1
    iget-object v2, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 34
    .line 35
    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Lr0/L;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    iget v3, p0, Lr0/s;->v:I

    .line 40
    .line 41
    const/4 v4, -0x1

    .line 42
    const/4 v5, 0x0

    .line 43
    if-ne v3, v4, :cond_2

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-virtual {p3, v3}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    invoke-virtual {p3, v3}, Landroid/view/MotionEvent;->getX(I)F

    .line 51
    .line 52
    .line 53
    move-result v4

    .line 54
    iget v6, p0, Lr0/s;->n:F

    .line 55
    .line 56
    sub-float/2addr v4, v6

    .line 57
    invoke-virtual {p3, v3}, Landroid/view/MotionEvent;->getY(I)F

    .line 58
    .line 59
    .line 60
    move-result v3

    .line 61
    iget v6, p0, Lr0/s;->o:F

    .line 62
    .line 63
    sub-float/2addr v3, v6

    .line 64
    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    .line 65
    .line 66
    .line 67
    move-result v4

    .line 68
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    iget v6, p0, Lr0/s;->A:I

    .line 73
    .line 74
    int-to-float v6, v6

    .line 75
    cmpg-float v7, v4, v6

    .line 76
    .line 77
    if-gez v7, :cond_3

    .line 78
    .line 79
    cmpg-float v6, v3, v6

    .line 80
    .line 81
    if-gez v6, :cond_3

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    cmpl-float v6, v4, v3

    .line 85
    .line 86
    if-lez v6, :cond_4

    .line 87
    .line 88
    invoke-virtual {v2}, Lr0/L;->d()Z

    .line 89
    .line 90
    .line 91
    move-result v6

    .line 92
    if-eqz v6, :cond_4

    .line 93
    .line 94
    goto :goto_0

    .line 95
    :cond_4
    cmpl-float v3, v3, v4

    .line 96
    .line 97
    if-lez v3, :cond_5

    .line 98
    .line 99
    invoke-virtual {v2}, Lr0/L;->e()Z

    .line 100
    .line 101
    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_5

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :cond_5
    invoke-virtual {p0, p3}, Lr0/s;->n(Landroid/view/MotionEvent;)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    if-nez v2, :cond_6

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_6
    iget-object v3, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 114
    .line 115
    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView;->R(Landroid/view/View;)Lr0/e0;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    :goto_0
    if-nez v5, :cond_7

    .line 120
    .line 121
    goto/16 :goto_1

    .line 122
    .line 123
    :cond_7
    iget-object v2, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 124
    .line 125
    invoke-virtual {p1, v2, v5}, Lr0/q;->f(Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;)I

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    sget-object v3, LO/S;->a:Ljava/util/WeakHashMap;

    .line 130
    .line 131
    invoke-virtual {v2}, Landroid/view/View;->getLayoutDirection()I

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    invoke-static {p1, v2}, Lr0/q;->b(II)I

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    const v2, 0xff00

    .line 140
    .line 141
    .line 142
    and-int/2addr p1, v2

    .line 143
    shr-int/lit8 p1, p1, 0x8

    .line 144
    .line 145
    if-nez p1, :cond_8

    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_8
    invoke-virtual {p3, p2}, Landroid/view/MotionEvent;->getX(I)F

    .line 149
    .line 150
    .line 151
    move-result v2

    .line 152
    invoke-virtual {p3, p2}, Landroid/view/MotionEvent;->getY(I)F

    .line 153
    .line 154
    .line 155
    move-result p2

    .line 156
    iget v3, p0, Lr0/s;->n:F

    .line 157
    .line 158
    sub-float/2addr v2, v3

    .line 159
    iget v3, p0, Lr0/s;->o:F

    .line 160
    .line 161
    sub-float/2addr p2, v3

    .line 162
    invoke-static {v2}, Ljava/lang/Math;->abs(F)F

    .line 163
    .line 164
    .line 165
    move-result v3

    .line 166
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 167
    .line 168
    .line 169
    move-result v4

    .line 170
    iget v6, p0, Lr0/s;->A:I

    .line 171
    .line 172
    int-to-float v6, v6

    .line 173
    cmpg-float v7, v3, v6

    .line 174
    .line 175
    if-gez v7, :cond_9

    .line 176
    .line 177
    cmpg-float v6, v4, v6

    .line 178
    .line 179
    if-gez v6, :cond_9

    .line 180
    .line 181
    goto :goto_1

    .line 182
    :cond_9
    const/4 v6, 0x0

    .line 183
    cmpl-float v3, v3, v4

    .line 184
    .line 185
    if-lez v3, :cond_b

    .line 186
    .line 187
    cmpg-float p2, v2, v6

    .line 188
    .line 189
    if-gez p2, :cond_a

    .line 190
    .line 191
    and-int/lit8 p2, p1, 0x4

    .line 192
    .line 193
    if-nez p2, :cond_a

    .line 194
    .line 195
    goto :goto_1

    .line 196
    :cond_a
    cmpl-float p2, v2, v6

    .line 197
    .line 198
    if-lez p2, :cond_d

    .line 199
    .line 200
    and-int/lit8 p1, p1, 0x8

    .line 201
    .line 202
    if-nez p1, :cond_d

    .line 203
    .line 204
    goto :goto_1

    .line 205
    :cond_b
    cmpg-float v2, p2, v6

    .line 206
    .line 207
    if-gez v2, :cond_c

    .line 208
    .line 209
    and-int/lit8 v2, p1, 0x1

    .line 210
    .line 211
    if-nez v2, :cond_c

    .line 212
    .line 213
    goto :goto_1

    .line 214
    :cond_c
    cmpl-float p2, p2, v6

    .line 215
    .line 216
    if-lez p2, :cond_d

    .line 217
    .line 218
    and-int/2addr p1, v1

    .line 219
    if-nez p1, :cond_d

    .line 220
    .line 221
    goto :goto_1

    .line 222
    :cond_d
    iput v6, p0, Lr0/s;->s:F

    .line 223
    .line 224
    iput v6, p0, Lr0/s;->r:F

    .line 225
    .line 226
    const/4 p1, 0x0

    .line 227
    invoke-virtual {p3, p1}, Landroid/view/MotionEvent;->getPointerId(I)I

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    iput p1, p0, Lr0/s;->v:I

    .line 232
    .line 233
    invoke-virtual {p0, v5, v0}, Lr0/s;->s(Lr0/e0;I)V

    .line 234
    .line 235
    .line 236
    :cond_e
    :goto_1
    return-void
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

.method public final l(Lr0/e0;I)I
    .locals 7

    .line 1
    and-int/lit8 p1, p2, 0x3

    .line 2
    .line 3
    if-eqz p1, :cond_3

    .line 4
    .line 5
    iget p1, p0, Lr0/s;->s:F

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    const/4 v1, 0x2

    .line 9
    const/4 v2, 0x0

    .line 10
    cmpl-float p1, p1, v2

    .line 11
    .line 12
    if-lez p1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x2

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x1

    .line 17
    :goto_0
    iget-object v3, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 18
    .line 19
    iget-object v4, p0, Lr0/s;->w:Lr0/q;

    .line 20
    .line 21
    if-eqz v3, :cond_2

    .line 22
    .line 23
    iget v5, p0, Lr0/s;->v:I

    .line 24
    .line 25
    const/4 v6, -0x1

    .line 26
    if-le v5, v6, :cond_2

    .line 27
    .line 28
    iget v5, p0, Lr0/s;->q:F

    .line 29
    .line 30
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    .line 32
    .line 33
    const/16 v6, 0x3e8

    .line 34
    .line 35
    invoke-virtual {v3, v6, v5}, Landroid/view/VelocityTracker;->computeCurrentVelocity(IF)V

    .line 36
    .line 37
    .line 38
    iget-object v3, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 39
    .line 40
    iget v5, p0, Lr0/s;->v:I

    .line 41
    .line 42
    invoke-virtual {v3, v5}, Landroid/view/VelocityTracker;->getXVelocity(I)F

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    iget-object v5, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 47
    .line 48
    iget v6, p0, Lr0/s;->v:I

    .line 49
    .line 50
    invoke-virtual {v5, v6}, Landroid/view/VelocityTracker;->getYVelocity(I)F

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    cmpl-float v2, v5, v2

    .line 55
    .line 56
    if-lez v2, :cond_1

    .line 57
    .line 58
    const/4 v0, 0x2

    .line 59
    :cond_1
    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    .line 60
    .line 61
    .line 62
    move-result v1

    .line 63
    and-int v2, v0, p2

    .line 64
    .line 65
    if-eqz v2, :cond_2

    .line 66
    .line 67
    if-ne v0, p1, :cond_2

    .line 68
    .line 69
    iget v2, p0, Lr0/s;->p:F

    .line 70
    .line 71
    cmpl-float v2, v1, v2

    .line 72
    .line 73
    if-ltz v2, :cond_2

    .line 74
    .line 75
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    cmpl-float v1, v1, v2

    .line 80
    .line 81
    if-lez v1, :cond_2

    .line 82
    .line 83
    return v0

    .line 84
    :cond_2
    iget-object v0, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    int-to-float v0, v0

    .line 91
    invoke-virtual {v4}, Lr0/q;->g()F

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    mul-float v1, v1, v0

    .line 96
    .line 97
    and-int/2addr p2, p1

    .line 98
    if-eqz p2, :cond_3

    .line 99
    .line 100
    iget p2, p0, Lr0/s;->s:F

    .line 101
    .line 102
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    cmpl-float p2, p2, v1

    .line 107
    .line 108
    if-lez p2, :cond_3

    .line 109
    .line 110
    return p1

    .line 111
    :cond_3
    const/4 p1, 0x0

    .line 112
    return p1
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

.method public final m(Lr0/e0;Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lr0/s;->z:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 8
    .line 9
    :goto_0
    if-ltz v1, :cond_2

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Lr0/p;

    .line 16
    .line 17
    iget-object v3, v2, Lr0/p;->o:Lr0/e0;

    .line 18
    .line 19
    if-ne v3, p1, :cond_1

    .line 20
    .line 21
    iget-boolean p1, v2, Lr0/p;->u:Z

    .line 22
    .line 23
    or-int/2addr p1, p2

    .line 24
    iput-boolean p1, v2, Lr0/p;->u:Z

    .line 25
    .line 26
    iget-boolean p1, v2, Lr0/p;->v:Z

    .line 27
    .line 28
    if-nez p1, :cond_0

    .line 29
    .line 30
    iget-object p1, v2, Lr0/p;->q:Landroid/animation/ValueAnimator;

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    add-int/lit8 v1, v1, -0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-void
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

.method public final n(Landroid/view/MotionEvent;)Landroid/view/View;
    .locals 7

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    iget-object v1, p0, Lr0/s;->m:Lr0/e0;

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget v2, p0, Lr0/s;->t:F

    .line 14
    .line 15
    iget v3, p0, Lr0/s;->r:F

    .line 16
    .line 17
    add-float/2addr v2, v3

    .line 18
    iget v3, p0, Lr0/s;->u:F

    .line 19
    .line 20
    iget v4, p0, Lr0/s;->s:F

    .line 21
    .line 22
    add-float/2addr v3, v4

    .line 23
    iget-object v1, v1, Lr0/e0;->k:Landroid/view/View;

    .line 24
    .line 25
    invoke-static {v1, v0, p1, v2, v3}, Lr0/s;->p(Landroid/view/View;FFFF)Z

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    return-object v1

    .line 32
    :cond_0
    iget-object v1, p0, Lr0/s;->z:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    add-int/lit8 v2, v2, -0x1

    .line 39
    .line 40
    :goto_0
    if-ltz v2, :cond_2

    .line 41
    .line 42
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v3

    .line 46
    check-cast v3, Lr0/p;

    .line 47
    .line 48
    iget-object v4, v3, Lr0/p;->o:Lr0/e0;

    .line 49
    .line 50
    iget-object v4, v4, Lr0/e0;->k:Landroid/view/View;

    .line 51
    .line 52
    iget v5, v3, Lr0/p;->s:F

    .line 53
    .line 54
    iget v3, v3, Lr0/p;->t:F

    .line 55
    .line 56
    invoke-static {v4, v0, p1, v5, v3}, Lr0/s;->p(Landroid/view/View;FFFF)Z

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_1

    .line 61
    .line 62
    return-object v4

    .line 63
    :cond_1
    add-int/lit8 v2, v2, -0x1

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_2
    iget-object v1, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 67
    .line 68
    iget-object v2, v1, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 69
    .line 70
    invoke-virtual {v2}, Lcom/google/android/gms/ads/internal/util/p;->g()I

    .line 71
    .line 72
    .line 73
    move-result v2

    .line 74
    add-int/lit8 v2, v2, -0x1

    .line 75
    .line 76
    :goto_1
    if-ltz v2, :cond_4

    .line 77
    .line 78
    iget-object v3, v1, Landroidx/recyclerview/widget/RecyclerView;->p:Lcom/google/android/gms/ads/internal/util/p;

    .line 79
    .line 80
    invoke-virtual {v3, v2}, Lcom/google/android/gms/ads/internal/util/p;->f(I)Landroid/view/View;

    .line 81
    .line 82
    .line 83
    move-result-object v3

    .line 84
    invoke-virtual {v3}, Landroid/view/View;->getTranslationX()F

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    invoke-virtual {v3}, Landroid/view/View;->getTranslationY()F

    .line 89
    .line 90
    .line 91
    move-result v5

    .line 92
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 93
    .line 94
    .line 95
    move-result v6

    .line 96
    int-to-float v6, v6

    .line 97
    add-float/2addr v6, v4

    .line 98
    cmpl-float v6, v0, v6

    .line 99
    .line 100
    if-ltz v6, :cond_3

    .line 101
    .line 102
    invoke-virtual {v3}, Landroid/view/View;->getRight()I

    .line 103
    .line 104
    .line 105
    move-result v6

    .line 106
    int-to-float v6, v6

    .line 107
    add-float/2addr v6, v4

    .line 108
    cmpg-float v4, v0, v6

    .line 109
    .line 110
    if-gtz v4, :cond_3

    .line 111
    .line 112
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    int-to-float v4, v4

    .line 117
    add-float/2addr v4, v5

    .line 118
    cmpl-float v4, p1, v4

    .line 119
    .line 120
    if-ltz v4, :cond_3

    .line 121
    .line 122
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    int-to-float v4, v4

    .line 127
    add-float/2addr v4, v5

    .line 128
    cmpg-float v4, p1, v4

    .line 129
    .line 130
    if-gtz v4, :cond_3

    .line 131
    .line 132
    return-object v3

    .line 133
    :cond_3
    add-int/lit8 v2, v2, -0x1

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_4
    const/4 p1, 0x0

    .line 137
    return-object p1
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
.end method

.method public final o([F)V
    .locals 3

    .line 1
    iget v0, p0, Lr0/s;->y:I

    .line 2
    .line 3
    and-int/lit8 v0, v0, 0xc

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v0, p0, Lr0/s;->t:F

    .line 9
    .line 10
    iget v2, p0, Lr0/s;->r:F

    .line 11
    .line 12
    add-float/2addr v0, v2

    .line 13
    iget-object v2, p0, Lr0/s;->m:Lr0/e0;

    .line 14
    .line 15
    iget-object v2, v2, Lr0/e0;->k:Landroid/view/View;

    .line 16
    .line 17
    invoke-virtual {v2}, Landroid/view/View;->getLeft()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    int-to-float v2, v2

    .line 22
    sub-float/2addr v0, v2

    .line 23
    aput v0, p1, v1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v0, p0, Lr0/s;->m:Lr0/e0;

    .line 27
    .line 28
    iget-object v0, v0, Lr0/e0;->k:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getTranslationX()F

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    aput v0, p1, v1

    .line 35
    .line 36
    :goto_0
    iget v0, p0, Lr0/s;->y:I

    .line 37
    .line 38
    and-int/lit8 v0, v0, 0x3

    .line 39
    .line 40
    const/4 v1, 0x1

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    iget v0, p0, Lr0/s;->u:F

    .line 44
    .line 45
    iget v2, p0, Lr0/s;->s:F

    .line 46
    .line 47
    add-float/2addr v0, v2

    .line 48
    iget-object v2, p0, Lr0/s;->m:Lr0/e0;

    .line 49
    .line 50
    iget-object v2, v2, Lr0/e0;->k:Landroid/view/View;

    .line 51
    .line 52
    invoke-virtual {v2}, Landroid/view/View;->getTop()I

    .line 53
    .line 54
    .line 55
    move-result v2

    .line 56
    int-to-float v2, v2

    .line 57
    sub-float/2addr v0, v2

    .line 58
    aput v0, p1, v1

    .line 59
    .line 60
    return-void

    .line 61
    :cond_1
    iget-object v0, p0, Lr0/s;->m:Lr0/e0;

    .line 62
    .line 63
    iget-object v0, v0, Lr0/e0;->k:Landroid/view/View;

    .line 64
    .line 65
    invoke-virtual {v0}, Landroid/view/View;->getTranslationY()F

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    aput v0, p1, v1

    .line 70
    .line 71
    return-void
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

.method public final q(Lr0/e0;)V
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/view/View;->isLayoutRequested()Z

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    goto/16 :goto_8

    .line 14
    .line 15
    :cond_0
    iget v2, v0, Lr0/s;->x:I

    .line 16
    .line 17
    const/4 v3, 0x2

    .line 18
    if-eq v2, v3, :cond_1

    .line 19
    .line 20
    goto/16 :goto_8

    .line 21
    .line 22
    :cond_1
    iget-object v2, v0, Lr0/s;->w:Lr0/q;

    .line 23
    .line 24
    invoke-virtual {v2}, Lr0/q;->e()F

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    iget v5, v0, Lr0/s;->t:F

    .line 29
    .line 30
    iget v6, v0, Lr0/s;->r:F

    .line 31
    .line 32
    add-float/2addr v5, v6

    .line 33
    float-to-int v5, v5

    .line 34
    iget v6, v0, Lr0/s;->u:F

    .line 35
    .line 36
    iget v7, v0, Lr0/s;->s:F

    .line 37
    .line 38
    add-float/2addr v6, v7

    .line 39
    float-to-int v6, v6

    .line 40
    iget-object v7, v1, Lr0/e0;->k:Landroid/view/View;

    .line 41
    .line 42
    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    sub-int v7, v6, v7

    .line 47
    .line 48
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    int-to-float v7, v7

    .line 53
    iget-object v8, v1, Lr0/e0;->k:Landroid/view/View;

    .line 54
    .line 55
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 56
    .line 57
    .line 58
    move-result v9

    .line 59
    int-to-float v9, v9

    .line 60
    mul-float v9, v9, v4

    .line 61
    .line 62
    cmpg-float v7, v7, v9

    .line 63
    .line 64
    if-gez v7, :cond_2

    .line 65
    .line 66
    invoke-virtual {v8}, Landroid/view/View;->getLeft()I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    sub-int v7, v5, v7

    .line 71
    .line 72
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    int-to-float v7, v7

    .line 77
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 78
    .line 79
    .line 80
    move-result v9

    .line 81
    int-to-float v9, v9

    .line 82
    mul-float v9, v9, v4

    .line 83
    .line 84
    cmpg-float v4, v7, v9

    .line 85
    .line 86
    if-gez v4, :cond_2

    .line 87
    .line 88
    goto/16 :goto_8

    .line 89
    .line 90
    :cond_2
    iget-object v4, v0, Lr0/s;->E:Ljava/util/ArrayList;

    .line 91
    .line 92
    if-nez v4, :cond_3

    .line 93
    .line 94
    new-instance v4, Ljava/util/ArrayList;

    .line 95
    .line 96
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 97
    .line 98
    .line 99
    iput-object v4, v0, Lr0/s;->E:Ljava/util/ArrayList;

    .line 100
    .line 101
    new-instance v4, Ljava/util/ArrayList;

    .line 102
    .line 103
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 104
    .line 105
    .line 106
    iput-object v4, v0, Lr0/s;->F:Ljava/util/ArrayList;

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_3
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 110
    .line 111
    .line 112
    iget-object v4, v0, Lr0/s;->F:Ljava/util/ArrayList;

    .line 113
    .line 114
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 115
    .line 116
    .line 117
    :goto_0
    iget v4, v0, Lr0/s;->t:F

    .line 118
    .line 119
    iget v7, v0, Lr0/s;->r:F

    .line 120
    .line 121
    add-float/2addr v4, v7

    .line 122
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    iget v7, v0, Lr0/s;->u:F

    .line 127
    .line 128
    iget v9, v0, Lr0/s;->s:F

    .line 129
    .line 130
    add-float/2addr v7, v9

    .line 131
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 132
    .line 133
    .line 134
    move-result v7

    .line 135
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 136
    .line 137
    .line 138
    move-result v9

    .line 139
    add-int/2addr v9, v4

    .line 140
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    add-int/2addr v10, v7

    .line 145
    add-int v11, v4, v9

    .line 146
    .line 147
    div-int/2addr v11, v3

    .line 148
    add-int v12, v7, v10

    .line 149
    .line 150
    div-int/2addr v12, v3

    .line 151
    iget-object v13, v0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 152
    .line 153
    invoke-virtual {v13}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Lr0/L;

    .line 154
    .line 155
    .line 156
    move-result-object v13

    .line 157
    invoke-virtual {v13}, Lr0/L;->v()I

    .line 158
    .line 159
    .line 160
    move-result v14

    .line 161
    const/4 v3, 0x0

    .line 162
    const/16 v16, 0x2

    .line 163
    .line 164
    :goto_1
    if-ge v3, v14, :cond_8

    .line 165
    .line 166
    invoke-virtual {v13, v3}, Lr0/L;->u(I)Landroid/view/View;

    .line 167
    .line 168
    .line 169
    move-result-object v15

    .line 170
    if-ne v15, v8, :cond_5

    .line 171
    .line 172
    move/from16 v18, v3

    .line 173
    .line 174
    :cond_4
    :goto_2
    move/from16 v19, v4

    .line 175
    .line 176
    move/from16 v20, v5

    .line 177
    .line 178
    move/from16 v21, v6

    .line 179
    .line 180
    goto/16 :goto_4

    .line 181
    .line 182
    :cond_5
    move/from16 v18, v3

    .line 183
    .line 184
    invoke-virtual {v15}, Landroid/view/View;->getBottom()I

    .line 185
    .line 186
    .line 187
    move-result v3

    .line 188
    if-lt v3, v7, :cond_4

    .line 189
    .line 190
    invoke-virtual {v15}, Landroid/view/View;->getTop()I

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-gt v3, v10, :cond_4

    .line 195
    .line 196
    invoke-virtual {v15}, Landroid/view/View;->getRight()I

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    if-lt v3, v4, :cond_4

    .line 201
    .line 202
    invoke-virtual {v15}, Landroid/view/View;->getLeft()I

    .line 203
    .line 204
    .line 205
    move-result v3

    .line 206
    if-le v3, v9, :cond_6

    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_6
    iget-object v3, v0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 210
    .line 211
    invoke-virtual {v3, v15}, Landroidx/recyclerview/widget/RecyclerView;->R(Landroid/view/View;)Lr0/e0;

    .line 212
    .line 213
    .line 214
    move-result-object v3

    .line 215
    invoke-virtual {v15}, Landroid/view/View;->getLeft()I

    .line 216
    .line 217
    .line 218
    move-result v19

    .line 219
    invoke-virtual {v15}, Landroid/view/View;->getRight()I

    .line 220
    .line 221
    .line 222
    move-result v20

    .line 223
    add-int v20, v20, v19

    .line 224
    .line 225
    div-int/lit8 v20, v20, 0x2

    .line 226
    .line 227
    sub-int v19, v11, v20

    .line 228
    .line 229
    invoke-static/range {v19 .. v19}, Ljava/lang/Math;->abs(I)I

    .line 230
    .line 231
    .line 232
    move-result v19

    .line 233
    invoke-virtual {v15}, Landroid/view/View;->getTop()I

    .line 234
    .line 235
    .line 236
    move-result v20

    .line 237
    invoke-virtual {v15}, Landroid/view/View;->getBottom()I

    .line 238
    .line 239
    .line 240
    move-result v15

    .line 241
    add-int v15, v15, v20

    .line 242
    .line 243
    div-int/lit8 v15, v15, 0x2

    .line 244
    .line 245
    sub-int v15, v12, v15

    .line 246
    .line 247
    invoke-static {v15}, Ljava/lang/Math;->abs(I)I

    .line 248
    .line 249
    .line 250
    move-result v15

    .line 251
    mul-int v19, v19, v19

    .line 252
    .line 253
    mul-int v15, v15, v15

    .line 254
    .line 255
    add-int v15, v15, v19

    .line 256
    .line 257
    move/from16 v19, v4

    .line 258
    .line 259
    iget-object v4, v0, Lr0/s;->E:Ljava/util/ArrayList;

    .line 260
    .line 261
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 262
    .line 263
    .line 264
    move-result v4

    .line 265
    move/from16 v20, v5

    .line 266
    .line 267
    move/from16 v21, v6

    .line 268
    .line 269
    const/4 v5, 0x0

    .line 270
    const/4 v6, 0x0

    .line 271
    :goto_3
    if-ge v5, v4, :cond_7

    .line 272
    .line 273
    move/from16 v22, v4

    .line 274
    .line 275
    iget-object v4, v0, Lr0/s;->F:Ljava/util/ArrayList;

    .line 276
    .line 277
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object v4

    .line 281
    check-cast v4, Ljava/lang/Integer;

    .line 282
    .line 283
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 284
    .line 285
    .line 286
    move-result v4

    .line 287
    if-le v15, v4, :cond_7

    .line 288
    .line 289
    add-int/lit8 v6, v6, 0x1

    .line 290
    .line 291
    add-int/lit8 v5, v5, 0x1

    .line 292
    .line 293
    move/from16 v4, v22

    .line 294
    .line 295
    goto :goto_3

    .line 296
    :cond_7
    iget-object v4, v0, Lr0/s;->E:Ljava/util/ArrayList;

    .line 297
    .line 298
    invoke-virtual {v4, v6, v3}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 299
    .line 300
    .line 301
    iget-object v3, v0, Lr0/s;->F:Ljava/util/ArrayList;

    .line 302
    .line 303
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 304
    .line 305
    .line 306
    move-result-object v4

    .line 307
    invoke-virtual {v3, v6, v4}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 308
    .line 309
    .line 310
    :goto_4
    add-int/lit8 v3, v18, 0x1

    .line 311
    .line 312
    move/from16 v4, v19

    .line 313
    .line 314
    move/from16 v5, v20

    .line 315
    .line 316
    move/from16 v6, v21

    .line 317
    .line 318
    goto/16 :goto_1

    .line 319
    .line 320
    :cond_8
    move/from16 v20, v5

    .line 321
    .line 322
    move/from16 v21, v6

    .line 323
    .line 324
    iget-object v3, v0, Lr0/s;->E:Ljava/util/ArrayList;

    .line 325
    .line 326
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 327
    .line 328
    .line 329
    move-result v4

    .line 330
    if-nez v4, :cond_9

    .line 331
    .line 332
    goto/16 :goto_8

    .line 333
    .line 334
    :cond_9
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 335
    .line 336
    .line 337
    move-result v4

    .line 338
    add-int v4, v4, v20

    .line 339
    .line 340
    invoke-virtual {v8}, Landroid/view/View;->getHeight()I

    .line 341
    .line 342
    .line 343
    move-result v5

    .line 344
    add-int v5, v5, v21

    .line 345
    .line 346
    invoke-virtual {v8}, Landroid/view/View;->getLeft()I

    .line 347
    .line 348
    .line 349
    move-result v6

    .line 350
    sub-int v6, v20, v6

    .line 351
    .line 352
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 353
    .line 354
    .line 355
    move-result v7

    .line 356
    sub-int v7, v21, v7

    .line 357
    .line 358
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 359
    .line 360
    .line 361
    move-result v9

    .line 362
    const/4 v11, 0x0

    .line 363
    const/4 v12, -0x1

    .line 364
    const/4 v15, 0x0

    .line 365
    :goto_5
    if-ge v15, v9, :cond_f

    .line 366
    .line 367
    invoke-interface {v3, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 368
    .line 369
    .line 370
    move-result-object v13

    .line 371
    check-cast v13, Lr0/e0;

    .line 372
    .line 373
    if-lez v6, :cond_a

    .line 374
    .line 375
    iget-object v14, v13, Lr0/e0;->k:Landroid/view/View;

    .line 376
    .line 377
    invoke-virtual {v14}, Landroid/view/View;->getRight()I

    .line 378
    .line 379
    .line 380
    move-result v14

    .line 381
    sub-int/2addr v14, v4

    .line 382
    if-gez v14, :cond_a

    .line 383
    .line 384
    iget-object v10, v13, Lr0/e0;->k:Landroid/view/View;

    .line 385
    .line 386
    invoke-virtual {v10}, Landroid/view/View;->getRight()I

    .line 387
    .line 388
    .line 389
    move-result v10

    .line 390
    move-object/from16 v17, v3

    .line 391
    .line 392
    invoke-virtual {v8}, Landroid/view/View;->getRight()I

    .line 393
    .line 394
    .line 395
    move-result v3

    .line 396
    if-le v10, v3, :cond_b

    .line 397
    .line 398
    invoke-static {v14}, Ljava/lang/Math;->abs(I)I

    .line 399
    .line 400
    .line 401
    move-result v3

    .line 402
    if-le v3, v12, :cond_b

    .line 403
    .line 404
    move v12, v3

    .line 405
    move-object v11, v13

    .line 406
    goto :goto_6

    .line 407
    :cond_a
    move-object/from16 v17, v3

    .line 408
    .line 409
    :cond_b
    :goto_6
    if-gez v6, :cond_c

    .line 410
    .line 411
    iget-object v3, v13, Lr0/e0;->k:Landroid/view/View;

    .line 412
    .line 413
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 414
    .line 415
    .line 416
    move-result v3

    .line 417
    sub-int v3, v3, v20

    .line 418
    .line 419
    if-lez v3, :cond_c

    .line 420
    .line 421
    iget-object v10, v13, Lr0/e0;->k:Landroid/view/View;

    .line 422
    .line 423
    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    .line 424
    .line 425
    .line 426
    move-result v10

    .line 427
    invoke-virtual {v8}, Landroid/view/View;->getLeft()I

    .line 428
    .line 429
    .line 430
    move-result v14

    .line 431
    if-ge v10, v14, :cond_c

    .line 432
    .line 433
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 434
    .line 435
    .line 436
    move-result v3

    .line 437
    if-le v3, v12, :cond_c

    .line 438
    .line 439
    move v12, v3

    .line 440
    move-object v11, v13

    .line 441
    :cond_c
    if-gez v7, :cond_d

    .line 442
    .line 443
    iget-object v3, v13, Lr0/e0;->k:Landroid/view/View;

    .line 444
    .line 445
    invoke-virtual {v3}, Landroid/view/View;->getTop()I

    .line 446
    .line 447
    .line 448
    move-result v3

    .line 449
    sub-int v3, v3, v21

    .line 450
    .line 451
    if-lez v3, :cond_d

    .line 452
    .line 453
    iget-object v10, v13, Lr0/e0;->k:Landroid/view/View;

    .line 454
    .line 455
    invoke-virtual {v10}, Landroid/view/View;->getTop()I

    .line 456
    .line 457
    .line 458
    move-result v10

    .line 459
    invoke-virtual {v8}, Landroid/view/View;->getTop()I

    .line 460
    .line 461
    .line 462
    move-result v14

    .line 463
    if-ge v10, v14, :cond_d

    .line 464
    .line 465
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 466
    .line 467
    .line 468
    move-result v3

    .line 469
    if-le v3, v12, :cond_d

    .line 470
    .line 471
    move v12, v3

    .line 472
    move-object v11, v13

    .line 473
    :cond_d
    if-lez v7, :cond_e

    .line 474
    .line 475
    iget-object v3, v13, Lr0/e0;->k:Landroid/view/View;

    .line 476
    .line 477
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 478
    .line 479
    .line 480
    move-result v3

    .line 481
    sub-int/2addr v3, v5

    .line 482
    if-gez v3, :cond_e

    .line 483
    .line 484
    iget-object v10, v13, Lr0/e0;->k:Landroid/view/View;

    .line 485
    .line 486
    invoke-virtual {v10}, Landroid/view/View;->getBottom()I

    .line 487
    .line 488
    .line 489
    move-result v10

    .line 490
    invoke-virtual {v8}, Landroid/view/View;->getBottom()I

    .line 491
    .line 492
    .line 493
    move-result v14

    .line 494
    if-le v10, v14, :cond_e

    .line 495
    .line 496
    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    .line 497
    .line 498
    .line 499
    move-result v3

    .line 500
    if-le v3, v12, :cond_e

    .line 501
    .line 502
    move v12, v3

    .line 503
    move-object v11, v13

    .line 504
    :cond_e
    add-int/lit8 v15, v15, 0x1

    .line 505
    .line 506
    move-object/from16 v3, v17

    .line 507
    .line 508
    goto/16 :goto_5

    .line 509
    .line 510
    :cond_f
    if-nez v11, :cond_10

    .line 511
    .line 512
    iget-object v1, v0, Lr0/s;->E:Ljava/util/ArrayList;

    .line 513
    .line 514
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 515
    .line 516
    .line 517
    iget-object v1, v0, Lr0/s;->F:Ljava/util/ArrayList;

    .line 518
    .line 519
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 520
    .line 521
    .line 522
    return-void

    .line 523
    :cond_10
    invoke-virtual {v11}, Lr0/e0;->f()I

    .line 524
    .line 525
    .line 526
    move-result v3

    .line 527
    invoke-virtual {v1}, Lr0/e0;->f()I

    .line 528
    .line 529
    .line 530
    iget-object v4, v0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 531
    .line 532
    invoke-virtual {v2, v4, v1, v11}, Lr0/q;->n(Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;Lr0/e0;)Z

    .line 533
    .line 534
    .line 535
    move-result v1

    .line 536
    if-eqz v1, :cond_19

    .line 537
    .line 538
    iget-object v1, v0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 539
    .line 540
    invoke-virtual {v1}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Lr0/L;

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    instance-of v4, v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 545
    .line 546
    iget-object v5, v11, Lr0/e0;->k:Landroid/view/View;

    .line 547
    .line 548
    if-eqz v4, :cond_15

    .line 549
    .line 550
    check-cast v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 551
    .line 552
    const-string v1, "Cannot drop a view during a scroll or layout calculation"

    .line 553
    .line 554
    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->c(Ljava/lang/String;)V

    .line 555
    .line 556
    .line 557
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->J0()V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v2}, Landroidx/recyclerview/widget/LinearLayoutManager;->b1()V

    .line 561
    .line 562
    .line 563
    invoke-static {v8}, Lr0/L;->I(Landroid/view/View;)I

    .line 564
    .line 565
    .line 566
    move-result v1

    .line 567
    invoke-static {v5}, Lr0/L;->I(Landroid/view/View;)I

    .line 568
    .line 569
    .line 570
    move-result v3

    .line 571
    const/4 v4, 0x1

    .line 572
    if-ge v1, v3, :cond_11

    .line 573
    .line 574
    const/4 v1, 0x1

    .line 575
    goto :goto_7

    .line 576
    :cond_11
    const/4 v1, -0x1

    .line 577
    :goto_7
    iget-boolean v6, v2, Landroidx/recyclerview/widget/LinearLayoutManager;->u:Z

    .line 578
    .line 579
    if-eqz v6, :cond_13

    .line 580
    .line 581
    if-ne v1, v4, :cond_12

    .line 582
    .line 583
    iget-object v1, v2, Landroidx/recyclerview/widget/LinearLayoutManager;->r:Landroidx/emoji2/text/e;

    .line 584
    .line 585
    invoke-virtual {v1}, Landroidx/emoji2/text/e;->g()I

    .line 586
    .line 587
    .line 588
    move-result v1

    .line 589
    iget-object v4, v2, Landroidx/recyclerview/widget/LinearLayoutManager;->r:Landroidx/emoji2/text/e;

    .line 590
    .line 591
    invoke-virtual {v4, v5}, Landroidx/emoji2/text/e;->e(Landroid/view/View;)I

    .line 592
    .line 593
    .line 594
    move-result v4

    .line 595
    iget-object v5, v2, Landroidx/recyclerview/widget/LinearLayoutManager;->r:Landroidx/emoji2/text/e;

    .line 596
    .line 597
    invoke-virtual {v5, v8}, Landroidx/emoji2/text/e;->c(Landroid/view/View;)I

    .line 598
    .line 599
    .line 600
    move-result v5

    .line 601
    add-int/2addr v5, v4

    .line 602
    sub-int/2addr v1, v5

    .line 603
    invoke-virtual {v2, v3, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->d1(II)V

    .line 604
    .line 605
    .line 606
    return-void

    .line 607
    :cond_12
    iget-object v1, v2, Landroidx/recyclerview/widget/LinearLayoutManager;->r:Landroidx/emoji2/text/e;

    .line 608
    .line 609
    invoke-virtual {v1}, Landroidx/emoji2/text/e;->g()I

    .line 610
    .line 611
    .line 612
    move-result v1

    .line 613
    iget-object v4, v2, Landroidx/recyclerview/widget/LinearLayoutManager;->r:Landroidx/emoji2/text/e;

    .line 614
    .line 615
    invoke-virtual {v4, v5}, Landroidx/emoji2/text/e;->b(Landroid/view/View;)I

    .line 616
    .line 617
    .line 618
    move-result v4

    .line 619
    sub-int/2addr v1, v4

    .line 620
    invoke-virtual {v2, v3, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->d1(II)V

    .line 621
    .line 622
    .line 623
    return-void

    .line 624
    :cond_13
    const/4 v4, -0x1

    .line 625
    if-ne v1, v4, :cond_14

    .line 626
    .line 627
    iget-object v1, v2, Landroidx/recyclerview/widget/LinearLayoutManager;->r:Landroidx/emoji2/text/e;

    .line 628
    .line 629
    invoke-virtual {v1, v5}, Landroidx/emoji2/text/e;->e(Landroid/view/View;)I

    .line 630
    .line 631
    .line 632
    move-result v1

    .line 633
    invoke-virtual {v2, v3, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->d1(II)V

    .line 634
    .line 635
    .line 636
    return-void

    .line 637
    :cond_14
    iget-object v1, v2, Landroidx/recyclerview/widget/LinearLayoutManager;->r:Landroidx/emoji2/text/e;

    .line 638
    .line 639
    invoke-virtual {v1, v5}, Landroidx/emoji2/text/e;->b(Landroid/view/View;)I

    .line 640
    .line 641
    .line 642
    move-result v1

    .line 643
    iget-object v4, v2, Landroidx/recyclerview/widget/LinearLayoutManager;->r:Landroidx/emoji2/text/e;

    .line 644
    .line 645
    invoke-virtual {v4, v8}, Landroidx/emoji2/text/e;->c(Landroid/view/View;)I

    .line 646
    .line 647
    .line 648
    move-result v4

    .line 649
    sub-int/2addr v1, v4

    .line 650
    invoke-virtual {v2, v3, v1}, Landroidx/recyclerview/widget/LinearLayoutManager;->d1(II)V

    .line 651
    .line 652
    .line 653
    return-void

    .line 654
    :cond_15
    invoke-virtual {v2}, Lr0/L;->d()Z

    .line 655
    .line 656
    .line 657
    move-result v4

    .line 658
    if-eqz v4, :cond_17

    .line 659
    .line 660
    invoke-static {v5}, Lr0/L;->z(Landroid/view/View;)I

    .line 661
    .line 662
    .line 663
    move-result v4

    .line 664
    invoke-virtual {v1}, Landroid/view/View;->getPaddingLeft()I

    .line 665
    .line 666
    .line 667
    move-result v6

    .line 668
    if-gt v4, v6, :cond_16

    .line 669
    .line 670
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->p0(I)V

    .line 671
    .line 672
    .line 673
    :cond_16
    invoke-static {v5}, Lr0/L;->B(Landroid/view/View;)I

    .line 674
    .line 675
    .line 676
    move-result v4

    .line 677
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 678
    .line 679
    .line 680
    move-result v6

    .line 681
    invoke-virtual {v1}, Landroid/view/View;->getPaddingRight()I

    .line 682
    .line 683
    .line 684
    move-result v7

    .line 685
    sub-int/2addr v6, v7

    .line 686
    if-lt v4, v6, :cond_17

    .line 687
    .line 688
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->p0(I)V

    .line 689
    .line 690
    .line 691
    :cond_17
    invoke-virtual {v2}, Lr0/L;->e()Z

    .line 692
    .line 693
    .line 694
    move-result v2

    .line 695
    if-eqz v2, :cond_19

    .line 696
    .line 697
    invoke-static {v5}, Lr0/L;->C(Landroid/view/View;)I

    .line 698
    .line 699
    .line 700
    move-result v2

    .line 701
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 702
    .line 703
    .line 704
    move-result v4

    .line 705
    if-gt v2, v4, :cond_18

    .line 706
    .line 707
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->p0(I)V

    .line 708
    .line 709
    .line 710
    :cond_18
    invoke-static {v5}, Lr0/L;->y(Landroid/view/View;)I

    .line 711
    .line 712
    .line 713
    move-result v2

    .line 714
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 715
    .line 716
    .line 717
    move-result v4

    .line 718
    invoke-virtual {v1}, Landroid/view/View;->getPaddingBottom()I

    .line 719
    .line 720
    .line 721
    move-result v5

    .line 722
    sub-int/2addr v4, v5

    .line 723
    if-lt v2, v4, :cond_19

    .line 724
    .line 725
    invoke-virtual {v1, v3}, Landroidx/recyclerview/widget/RecyclerView;->p0(I)V

    .line 726
    .line 727
    .line 728
    :cond_19
    :goto_8
    return-void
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

.method public final r(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lr0/s;->G:Landroid/view/View;

    .line 2
    .line 3
    if-ne p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lr0/s;->G:Landroid/view/View;

    .line 7
    .line 8
    :cond_0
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
.end method

.method public final s(Lr0/e0;I)V
    .locals 22

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    move/from16 v11, p2

    .line 6
    .line 7
    const/16 v12, 0x8

    .line 8
    .line 9
    iget-object v0, v1, Lr0/s;->m:Lr0/e0;

    .line 10
    .line 11
    if-ne v10, v0, :cond_0

    .line 12
    .line 13
    iget v0, v1, Lr0/s;->x:I

    .line 14
    .line 15
    if-ne v11, v0, :cond_0

    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    const-wide/high16 v2, -0x8000000000000000L

    .line 19
    .line 20
    iput-wide v2, v1, Lr0/s;->L:J

    .line 21
    .line 22
    iget v3, v1, Lr0/s;->x:I

    .line 23
    .line 24
    const/4 v13, 0x1

    .line 25
    invoke-virtual {v1, v10, v13}, Lr0/s;->m(Lr0/e0;Z)V

    .line 26
    .line 27
    .line 28
    iput v11, v1, Lr0/s;->x:I

    .line 29
    .line 30
    const/4 v14, 0x2

    .line 31
    if-ne v11, v14, :cond_2

    .line 32
    .line 33
    if-eqz v10, :cond_1

    .line 34
    .line 35
    iget-object v0, v10, Lr0/e0;->k:Landroid/view/View;

    .line 36
    .line 37
    iput-object v0, v1, Lr0/s;->G:Landroid/view/View;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 41
    .line 42
    const-string v2, "Must pass a ViewHolder when dragging"

    .line 43
    .line 44
    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    .line 46
    .line 47
    throw v0

    .line 48
    :cond_2
    :goto_0
    mul-int/lit8 v0, v11, 0x8

    .line 49
    .line 50
    add-int/2addr v0, v12

    .line 51
    shl-int v0, v13, v0

    .line 52
    .line 53
    add-int/lit8 v15, v0, -0x1

    .line 54
    .line 55
    iget-object v2, v1, Lr0/s;->m:Lr0/e0;

    .line 56
    .line 57
    iget-object v0, v1, Lr0/s;->w:Lr0/q;

    .line 58
    .line 59
    if-eqz v2, :cond_11

    .line 60
    .line 61
    iget-object v5, v2, Lr0/e0;->k:Landroid/view/View;

    .line 62
    .line 63
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 64
    .line 65
    .line 66
    move-result-object v6

    .line 67
    const/4 v7, 0x0

    .line 68
    if-eqz v6, :cond_10

    .line 69
    .line 70
    if-ne v3, v14, :cond_4

    .line 71
    .line 72
    :cond_3
    :goto_1
    const/4 v8, 0x0

    .line 73
    goto :goto_2

    .line 74
    :cond_4
    iget v5, v1, Lr0/s;->x:I

    .line 75
    .line 76
    if-ne v5, v14, :cond_5

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_5
    iget-object v5, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 80
    .line 81
    invoke-virtual {v0, v5, v2}, Lr0/q;->f(Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;)I

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    iget-object v6, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 86
    .line 87
    sget-object v8, LO/S;->a:Ljava/util/WeakHashMap;

    .line 88
    .line 89
    invoke-virtual {v6}, Landroid/view/View;->getLayoutDirection()I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    invoke-static {v5, v6}, Lr0/q;->b(II)I

    .line 94
    .line 95
    .line 96
    move-result v6

    .line 97
    const v8, 0xff00

    .line 98
    .line 99
    .line 100
    and-int/2addr v6, v8

    .line 101
    shr-int/2addr v6, v12

    .line 102
    if-nez v6, :cond_6

    .line 103
    .line 104
    goto :goto_1

    .line 105
    :cond_6
    and-int/2addr v5, v8

    .line 106
    shr-int/2addr v5, v12

    .line 107
    iget v8, v1, Lr0/s;->r:F

    .line 108
    .line 109
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    iget v9, v1, Lr0/s;->s:F

    .line 114
    .line 115
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 116
    .line 117
    .line 118
    move-result v9

    .line 119
    cmpl-float v8, v8, v9

    .line 120
    .line 121
    if-lez v8, :cond_8

    .line 122
    .line 123
    invoke-virtual {v1, v2, v6}, Lr0/s;->j(Lr0/e0;I)I

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    if-lez v8, :cond_7

    .line 128
    .line 129
    and-int/2addr v5, v8

    .line 130
    if-nez v5, :cond_a

    .line 131
    .line 132
    iget-object v5, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 133
    .line 134
    invoke-virtual {v5}, Landroid/view/View;->getLayoutDirection()I

    .line 135
    .line 136
    .line 137
    move-result v5

    .line 138
    invoke-static {v8, v5}, Lr0/q;->c(II)I

    .line 139
    .line 140
    .line 141
    move-result v8

    .line 142
    goto :goto_2

    .line 143
    :cond_7
    invoke-virtual {v1, v2, v6}, Lr0/s;->l(Lr0/e0;I)I

    .line 144
    .line 145
    .line 146
    move-result v8

    .line 147
    if-lez v8, :cond_3

    .line 148
    .line 149
    goto :goto_2

    .line 150
    :cond_8
    invoke-virtual {v1, v2, v6}, Lr0/s;->l(Lr0/e0;I)I

    .line 151
    .line 152
    .line 153
    move-result v8

    .line 154
    if-lez v8, :cond_9

    .line 155
    .line 156
    goto :goto_2

    .line 157
    :cond_9
    invoke-virtual {v1, v2, v6}, Lr0/s;->j(Lr0/e0;I)I

    .line 158
    .line 159
    .line 160
    move-result v8

    .line 161
    if-lez v8, :cond_3

    .line 162
    .line 163
    and-int/2addr v5, v8

    .line 164
    if-nez v5, :cond_a

    .line 165
    .line 166
    iget-object v5, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 167
    .line 168
    invoke-virtual {v5}, Landroid/view/View;->getLayoutDirection()I

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    invoke-static {v8, v5}, Lr0/q;->c(II)I

    .line 173
    .line 174
    .line 175
    move-result v8

    .line 176
    :cond_a
    :goto_2
    iget-object v5, v1, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 177
    .line 178
    if-eqz v5, :cond_b

    .line 179
    .line 180
    invoke-virtual {v5}, Landroid/view/VelocityTracker;->recycle()V

    .line 181
    .line 182
    .line 183
    iput-object v7, v1, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 184
    .line 185
    :cond_b
    const/4 v5, 0x4

    .line 186
    const/4 v6, 0x0

    .line 187
    if-eq v8, v13, :cond_d

    .line 188
    .line 189
    if-eq v8, v14, :cond_d

    .line 190
    .line 191
    if-eq v8, v5, :cond_c

    .line 192
    .line 193
    if-eq v8, v12, :cond_c

    .line 194
    .line 195
    const/16 v9, 0x10

    .line 196
    .line 197
    if-eq v8, v9, :cond_c

    .line 198
    .line 199
    const/16 v9, 0x20

    .line 200
    .line 201
    if-eq v8, v9, :cond_c

    .line 202
    .line 203
    move-object v4, v7

    .line 204
    const/4 v7, 0x0

    .line 205
    const/16 v16, 0x0

    .line 206
    .line 207
    goto :goto_3

    .line 208
    :cond_c
    iget v9, v1, Lr0/s;->r:F

    .line 209
    .line 210
    invoke-static {v9}, Ljava/lang/Math;->signum(F)F

    .line 211
    .line 212
    .line 213
    move-result v9

    .line 214
    const/16 v16, 0x0

    .line 215
    .line 216
    iget-object v4, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 217
    .line 218
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 219
    .line 220
    .line 221
    move-result v4

    .line 222
    int-to-float v4, v4

    .line 223
    mul-float v9, v9, v4

    .line 224
    .line 225
    move-object v4, v7

    .line 226
    move v6, v9

    .line 227
    const/4 v7, 0x0

    .line 228
    goto :goto_3

    .line 229
    :cond_d
    const/16 v16, 0x0

    .line 230
    .line 231
    iget v4, v1, Lr0/s;->s:F

    .line 232
    .line 233
    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    .line 234
    .line 235
    .line 236
    move-result v4

    .line 237
    iget-object v9, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 238
    .line 239
    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    .line 240
    .line 241
    .line 242
    move-result v9

    .line 243
    int-to-float v9, v9

    .line 244
    mul-float v4, v4, v9

    .line 245
    .line 246
    move-object/from16 v21, v7

    .line 247
    .line 248
    move v7, v4

    .line 249
    move-object/from16 v4, v21

    .line 250
    .line 251
    :goto_3
    if-ne v3, v14, :cond_e

    .line 252
    .line 253
    const/16 v5, 0x8

    .line 254
    .line 255
    goto :goto_4

    .line 256
    :cond_e
    if-lez v8, :cond_f

    .line 257
    .line 258
    const/4 v5, 0x2

    .line 259
    :cond_f
    :goto_4
    iget-object v9, v1, Lr0/s;->l:[F

    .line 260
    .line 261
    invoke-virtual {v1, v9}, Lr0/s;->o([F)V

    .line 262
    .line 263
    .line 264
    move-object/from16 v17, v4

    .line 265
    .line 266
    aget v4, v9, v16

    .line 267
    .line 268
    aget v9, v9, v13

    .line 269
    .line 270
    move-object/from16 v18, v0

    .line 271
    .line 272
    new-instance v0, Lr0/p;

    .line 273
    .line 274
    move/from16 v19, v5

    .line 275
    .line 276
    move v5, v9

    .line 277
    move-object v9, v2

    .line 278
    move-object/from16 v13, v18

    .line 279
    .line 280
    move/from16 v14, v19

    .line 281
    .line 282
    const/4 v12, 0x0

    .line 283
    const/16 v20, 0x8

    .line 284
    .line 285
    invoke-direct/range {v0 .. v9}, Lr0/p;-><init>(Lr0/s;Lr0/e0;IFFFFILr0/e0;)V

    .line 286
    .line 287
    .line 288
    iget-object v3, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 289
    .line 290
    invoke-virtual {v13, v3, v14}, Lr0/q;->d(Landroidx/recyclerview/widget/RecyclerView;I)J

    .line 291
    .line 292
    .line 293
    move-result-wide v3

    .line 294
    iget-object v5, v0, Lr0/p;->q:Landroid/animation/ValueAnimator;

    .line 295
    .line 296
    invoke-virtual {v5, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 297
    .line 298
    .line 299
    iget-object v3, v1, Lr0/s;->z:Ljava/util/ArrayList;

    .line 300
    .line 301
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    invoke-virtual {v2, v12}, Lr0/e0;->C(Z)V

    .line 305
    .line 306
    .line 307
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->start()V

    .line 308
    .line 309
    .line 310
    const/4 v4, 0x1

    .line 311
    :goto_5
    const/4 v0, 0x0

    .line 312
    goto :goto_6

    .line 313
    :cond_10
    move-object v13, v0

    .line 314
    const/4 v12, 0x0

    .line 315
    const/16 v20, 0x8

    .line 316
    .line 317
    invoke-virtual {v1, v5}, Lr0/s;->r(Landroid/view/View;)V

    .line 318
    .line 319
    .line 320
    iget-object v0, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 321
    .line 322
    invoke-virtual {v13, v0, v2}, Lr0/q;->a(Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;)V

    .line 323
    .line 324
    .line 325
    const/4 v4, 0x0

    .line 326
    goto :goto_5

    .line 327
    :goto_6
    iput-object v0, v1, Lr0/s;->m:Lr0/e0;

    .line 328
    .line 329
    goto :goto_7

    .line 330
    :cond_11
    move-object v13, v0

    .line 331
    const/4 v12, 0x0

    .line 332
    const/16 v20, 0x8

    .line 333
    .line 334
    const/4 v4, 0x0

    .line 335
    :goto_7
    if-eqz v10, :cond_12

    .line 336
    .line 337
    iget-object v0, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 338
    .line 339
    invoke-virtual {v13, v0, v10}, Lr0/q;->f(Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;)I

    .line 340
    .line 341
    .line 342
    move-result v2

    .line 343
    sget-object v3, LO/S;->a:Ljava/util/WeakHashMap;

    .line 344
    .line 345
    invoke-virtual {v0}, Landroid/view/View;->getLayoutDirection()I

    .line 346
    .line 347
    .line 348
    move-result v0

    .line 349
    invoke-static {v2, v0}, Lr0/q;->b(II)I

    .line 350
    .line 351
    .line 352
    move-result v0

    .line 353
    and-int/2addr v0, v15

    .line 354
    iget v2, v1, Lr0/s;->x:I

    .line 355
    .line 356
    mul-int/lit8 v2, v2, 0x8

    .line 357
    .line 358
    shr-int/2addr v0, v2

    .line 359
    iput v0, v1, Lr0/s;->y:I

    .line 360
    .line 361
    iget-object v0, v10, Lr0/e0;->k:Landroid/view/View;

    .line 362
    .line 363
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 364
    .line 365
    .line 366
    move-result v2

    .line 367
    int-to-float v2, v2

    .line 368
    iput v2, v1, Lr0/s;->t:F

    .line 369
    .line 370
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 371
    .line 372
    .line 373
    move-result v2

    .line 374
    int-to-float v2, v2

    .line 375
    iput v2, v1, Lr0/s;->u:F

    .line 376
    .line 377
    iput-object v10, v1, Lr0/s;->m:Lr0/e0;

    .line 378
    .line 379
    const/4 v2, 0x2

    .line 380
    if-ne v11, v2, :cond_12

    .line 381
    .line 382
    invoke-virtual {v0, v12}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 383
    .line 384
    .line 385
    :cond_12
    iget-object v0, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 386
    .line 387
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 388
    .line 389
    .line 390
    move-result-object v0

    .line 391
    if-eqz v0, :cond_14

    .line 392
    .line 393
    iget-object v2, v1, Lr0/s;->m:Lr0/e0;

    .line 394
    .line 395
    if-eqz v2, :cond_13

    .line 396
    .line 397
    const/4 v12, 0x1

    .line 398
    :cond_13
    invoke-interface {v0, v12}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 399
    .line 400
    .line 401
    :cond_14
    if-nez v4, :cond_15

    .line 402
    .line 403
    iget-object v0, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 404
    .line 405
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Lr0/L;

    .line 406
    .line 407
    .line 408
    move-result-object v0

    .line 409
    const/4 v2, 0x1

    .line 410
    iput-boolean v2, v0, Lr0/L;->f:Z

    .line 411
    .line 412
    :cond_15
    iget-object v0, v1, Lr0/s;->m:Lr0/e0;

    .line 413
    .line 414
    iget v2, v1, Lr0/s;->x:I

    .line 415
    .line 416
    invoke-virtual {v13, v0, v2}, Lr0/q;->o(Lr0/e0;I)V

    .line 417
    .line 418
    .line 419
    iget-object v0, v1, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 420
    .line 421
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 422
    .line 423
    .line 424
    return-void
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

.method public final t(LE3/m;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lr0/s;->w:Lr0/q;

    .line 2
    .line 3
    iget-object v1, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 4
    .line 5
    invoke-virtual {v0, v1, p1}, Lr0/q;->f(Landroidx/recyclerview/widget/RecyclerView;Lr0/e0;)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sget-object v2, LO/S;->a:Ljava/util/WeakHashMap;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getLayoutDirection()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-static {v0, v1}, Lr0/q;->b(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/high16 v1, 0xff0000

    .line 20
    .line 21
    and-int/2addr v0, v1

    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p1, Lr0/e0;->k:Landroid/view/View;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lr0/s;->B:Landroidx/recyclerview/widget/RecyclerView;

    .line 31
    .line 32
    if-eq v0, v1, :cond_0

    .line 33
    .line 34
    return-void

    .line 35
    :cond_0
    iget-object v0, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/view/VelocityTracker;->recycle()V

    .line 40
    .line 41
    .line 42
    :cond_1
    invoke-static {}, Landroid/view/VelocityTracker;->obtain()Landroid/view/VelocityTracker;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    iput-object v0, p0, Lr0/s;->D:Landroid/view/VelocityTracker;

    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    iput v0, p0, Lr0/s;->s:F

    .line 50
    .line 51
    iput v0, p0, Lr0/s;->r:F

    .line 52
    .line 53
    const/4 v0, 0x2

    .line 54
    invoke-virtual {p0, p1, v0}, Lr0/s;->s(Lr0/e0;I)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void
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

.method public final u(IILandroid/view/MotionEvent;)V
    .locals 1

    .line 1
    invoke-virtual {p3, p2}, Landroid/view/MotionEvent;->getX(I)F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p3, p2}, Landroid/view/MotionEvent;->getY(I)F

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iget p3, p0, Lr0/s;->n:F

    .line 10
    .line 11
    sub-float/2addr v0, p3

    .line 12
    iput v0, p0, Lr0/s;->r:F

    .line 13
    .line 14
    iget p3, p0, Lr0/s;->o:F

    .line 15
    .line 16
    sub-float/2addr p2, p3

    .line 17
    iput p2, p0, Lr0/s;->s:F

    .line 18
    .line 19
    and-int/lit8 p2, p1, 0x4

    .line 20
    .line 21
    const/4 p3, 0x0

    .line 22
    if-nez p2, :cond_0

    .line 23
    .line 24
    invoke-static {p3, v0}, Ljava/lang/Math;->max(FF)F

    .line 25
    .line 26
    .line 27
    move-result p2

    .line 28
    iput p2, p0, Lr0/s;->r:F

    .line 29
    .line 30
    :cond_0
    and-int/lit8 p2, p1, 0x8

    .line 31
    .line 32
    if-nez p2, :cond_1

    .line 33
    .line 34
    iget p2, p0, Lr0/s;->r:F

    .line 35
    .line 36
    invoke-static {p3, p2}, Ljava/lang/Math;->min(FF)F

    .line 37
    .line 38
    .line 39
    move-result p2

    .line 40
    iput p2, p0, Lr0/s;->r:F

    .line 41
    .line 42
    :cond_1
    and-int/lit8 p2, p1, 0x1

    .line 43
    .line 44
    if-nez p2, :cond_2

    .line 45
    .line 46
    iget p2, p0, Lr0/s;->s:F

    .line 47
    .line 48
    invoke-static {p3, p2}, Ljava/lang/Math;->max(FF)F

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    iput p2, p0, Lr0/s;->s:F

    .line 53
    .line 54
    :cond_2
    and-int/lit8 p1, p1, 0x2

    .line 55
    .line 56
    if-nez p1, :cond_3

    .line 57
    .line 58
    iget p1, p0, Lr0/s;->s:F

    .line 59
    .line 60
    invoke-static {p3, p1}, Ljava/lang/Math;->min(FF)F

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iput p1, p0, Lr0/s;->s:F

    .line 65
    .line 66
    :cond_3
    return-void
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
