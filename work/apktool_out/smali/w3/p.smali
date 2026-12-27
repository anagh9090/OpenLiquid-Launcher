.class public final Lw3/p;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"

# interfaces
.implements Lw3/X;


# static fields
.field public static final X:[Ljava/lang/String;

.field public static final Y:[I

.field public static final Z:[I

.field public static final a0:[F

.field public static final b0:Landroid/util/LruCache;


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public final D:Landroid/graphics/Typeface;

.field public E:I

.field public F:I

.field public G:I

.field public H:Z

.field public I:I

.field public J:I

.field public K:I

.field public L:I

.field public M:I

.field public N:I

.field public O:Z

.field public P:Z

.field public Q:Z

.field public final R:Ljava/util/Calendar;

.field public S:F

.field public T:F

.field public U:F

.field public V:I

.field public final W:Lcom/google/android/gms/ads/internal/util/G;

.field public final k:F

.field public final l:F

.field public final m:F

.field public final n:F

.field public final o:I

.field public final p:F

.field public final q:F

.field public final r:F

.field public s:Landroid/graphics/Bitmap;

.field public t:Z

.field public final u:Landroid/graphics/Paint;

.field public final v:Landroid/graphics/Paint;

.field public final w:Landroid/graphics/Paint;

.field public final x:Landroid/graphics/Paint;

.field public final y:Landroid/graphics/Paint;

.field public final z:Landroid/graphics/Paint;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const-string v0, "9"

    .line 2
    .line 3
    const-string v1, "12"

    .line 4
    .line 5
    const-string v2, "3"

    .line 6
    .line 7
    const-string v3, "6"

    .line 8
    .line 9
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lw3/p;->X:[Ljava/lang/String;

    .line 14
    .line 15
    const/16 v0, 0x9

    .line 16
    .line 17
    new-array v1, v0, [I

    .line 18
    .line 19
    fill-array-data v1, :array_0

    .line 20
    .line 21
    .line 22
    sput-object v1, Lw3/p;->Y:[I

    .line 23
    .line 24
    new-array v1, v0, [I

    .line 25
    .line 26
    fill-array-data v1, :array_1

    .line 27
    .line 28
    .line 29
    sput-object v1, Lw3/p;->Z:[I

    .line 30
    .line 31
    new-array v0, v0, [F

    .line 32
    .line 33
    fill-array-data v0, :array_2

    .line 34
    .line 35
    .line 36
    sput-object v0, Lw3/p;->a0:[F

    .line 37
    .line 38
    new-instance v0, Landroid/util/LruCache;

    .line 39
    .line 40
    const/4 v1, 0x4

    .line 41
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 42
    .line 43
    .line 44
    sput-object v0, Lw3/p;->b0:Landroid/util/LruCache;

    .line 45
    .line 46
    return-void

    .line 47
    :array_0
    .array-data 4
        0x4d000000    # 1.3421773E8f
        0x0
        -0x1
        0x0
        0x4d000000    # 1.3421773E8f
        0x0
        -0x1
        0x0
        0x4d000000    # 1.3421773E8f
    .end array-data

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
    :array_1
    .array-data 4
        0x18ffffff
        0x26ffffff
        0x5cffffff
        0x26ffffff
        0x18ffffff
        0x26ffffff
        0x5cffffff
        0x26ffffff
        0x18ffffff
    .end array-data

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
    :array_2
    .array-data 4
        0x0
        0x3da3d70a    # 0.08f
        0x3e800000    # 0.25f
        0x3ed70a3d    # 0.42f
        0x3f000000    # 0.5f
        0x3f147ae1    # 0.58f
        0x3f400000    # 0.75f
        0x3f6b851f    # 0.92f
        0x3f800000    # 1.0f
    .end array-data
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

.method public constructor <init>(Landroid/content/Context;FF)V
    .locals 9

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lw3/p;->t:Z

    .line 6
    .line 7
    new-instance v1, Landroid/graphics/Paint;

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 11
    .line 12
    .line 13
    iput-object v1, p0, Lw3/p;->u:Landroid/graphics/Paint;

    .line 14
    .line 15
    new-instance v1, Landroid/graphics/Paint;

    .line 16
    .line 17
    invoke-direct {v1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 18
    .line 19
    .line 20
    iput-object v1, p0, Lw3/p;->v:Landroid/graphics/Paint;

    .line 21
    .line 22
    new-instance v2, Landroid/graphics/Paint;

    .line 23
    .line 24
    invoke-direct {v2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 25
    .line 26
    .line 27
    iput-object v2, p0, Lw3/p;->w:Landroid/graphics/Paint;

    .line 28
    .line 29
    new-instance v3, Landroid/graphics/Paint;

    .line 30
    .line 31
    invoke-direct {v3, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 32
    .line 33
    .line 34
    iput-object v3, p0, Lw3/p;->x:Landroid/graphics/Paint;

    .line 35
    .line 36
    new-instance v4, Landroid/graphics/Paint;

    .line 37
    .line 38
    invoke-direct {v4, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 39
    .line 40
    .line 41
    iput-object v4, p0, Lw3/p;->y:Landroid/graphics/Paint;

    .line 42
    .line 43
    new-instance v5, Landroid/graphics/Paint;

    .line 44
    .line 45
    invoke-direct {v5, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 46
    .line 47
    .line 48
    iput-object v5, p0, Lw3/p;->z:Landroid/graphics/Paint;

    .line 49
    .line 50
    const/4 v0, 0x0

    .line 51
    iput-boolean v0, p0, Lw3/p;->B:Z

    .line 52
    .line 53
    iput-boolean v0, p0, Lw3/p;->C:Z

    .line 54
    .line 55
    const/high16 v6, -0x1000000

    .line 56
    .line 57
    iput v6, p0, Lw3/p;->E:I

    .line 58
    .line 59
    const v7, -0x777778

    .line 60
    .line 61
    .line 62
    iput v7, p0, Lw3/p;->F:I

    .line 63
    .line 64
    iput v6, p0, Lw3/p;->G:I

    .line 65
    .line 66
    iput-boolean v0, p0, Lw3/p;->H:Z

    .line 67
    .line 68
    iput-boolean v0, p0, Lw3/p;->Q:Z

    .line 69
    .line 70
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iput-object v0, p0, Lw3/p;->R:Ljava/util/Calendar;

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    iput v0, p0, Lw3/p;->S:F

    .line 78
    .line 79
    iput v0, p0, Lw3/p;->T:F

    .line 80
    .line 81
    iput v0, p0, Lw3/p;->U:F

    .line 82
    .line 83
    const/4 v0, -0x1

    .line 84
    iput v0, p0, Lw3/p;->V:I

    .line 85
    .line 86
    new-instance v0, Lcom/google/android/gms/ads/internal/util/G;

    .line 87
    .line 88
    const/16 v6, 0x11

    .line 89
    .line 90
    invoke-direct {v0, v6, p0}, Lcom/google/android/gms/ads/internal/util/G;-><init>(ILjava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    iput-object v0, p0, Lw3/p;->W:Lcom/google/android/gms/ads/internal/util/G;

    .line 94
    .line 95
    iput p2, p0, Lw3/p;->k:F

    .line 96
    .line 97
    iput p3, p0, Lw3/p;->l:F

    .line 98
    .line 99
    const/high16 v0, 0x40000000    # 2.0f

    .line 100
    .line 101
    div-float v6, p2, v0

    .line 102
    .line 103
    iput v6, p0, Lw3/p;->m:F

    .line 104
    .line 105
    div-float v6, p3, v0

    .line 106
    .line 107
    iput v6, p0, Lw3/p;->n:F

    .line 108
    .line 109
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 110
    .line 111
    .line 112
    move-result-object v6

    .line 113
    const v7, 0x7f070083

    .line 114
    .line 115
    .line 116
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    iput v6, p0, Lw3/p;->o:I

    .line 121
    .line 122
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 123
    .line 124
    .line 125
    move-result-object v7

    .line 126
    const v8, 0x7f070084

    .line 127
    .line 128
    .line 129
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 130
    .line 131
    .line 132
    move-result v7

    .line 133
    int-to-float v7, v7

    .line 134
    invoke-static {p3, p2}, Ljava/lang/Math;->min(FF)F

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    div-float p3, p2, v0

    .line 139
    .line 140
    sub-float/2addr p3, v7

    .line 141
    iput p3, p0, Lw3/p;->p:F

    .line 142
    .line 143
    const/high16 v0, 0x41700000    # 15.0f

    .line 144
    .line 145
    div-float v0, p2, v0

    .line 146
    .line 147
    sub-float/2addr p3, v0

    .line 148
    iput p3, p0, Lw3/p;->r:F

    .line 149
    .line 150
    const/high16 v0, 0x41100000    # 9.0f

    .line 151
    .line 152
    div-float/2addr p2, v0

    .line 153
    sub-float/2addr p3, p2

    .line 154
    iput p3, p0, Lw3/p;->q:F

    .line 155
    .line 156
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 157
    .line 158
    invoke-virtual {v3, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 159
    .line 160
    .line 161
    sget-object p2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 162
    .line 163
    invoke-virtual {v1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 164
    .line 165
    .line 166
    sget-object p3, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 167
    .line 168
    invoke-virtual {v1, p3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 169
    .line 170
    .line 171
    int-to-float v0, v6

    .line 172
    const v3, 0x3f666666    # 0.9f

    .line 173
    .line 174
    .line 175
    mul-float v3, v3, v0

    .line 176
    .line 177
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 178
    .line 179
    .line 180
    const v1, -0x9300

    .line 181
    .line 182
    .line 183
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v2, p3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 190
    .line 191
    .line 192
    const v1, 0x3eb851ec    # 0.36f

    .line 193
    .line 194
    .line 195
    mul-float v0, v0, v1

    .line 196
    .line 197
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 198
    .line 199
    .line 200
    const-string v0, "fonts/TextMedium.otf"

    .line 201
    .line 202
    invoke-static {p1, v0}, Lw3/m0;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    iput-object v0, p0, Lw3/p;->D:Landroid/graphics/Typeface;

    .line 207
    .line 208
    invoke-virtual {v4, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 209
    .line 210
    .line 211
    invoke-virtual {v4, p3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 212
    .line 213
    .line 214
    sget-object p2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 215
    .line 216
    invoke-virtual {v5, p2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 220
    .line 221
    .line 222
    invoke-static {p1}, Lw3/M;->l(Landroid/content/Context;)V

    .line 223
    .line 224
    .line 225
    instance-of p2, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 226
    .line 227
    if-eqz p2, :cond_0

    .line 228
    .line 229
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 230
    .line 231
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 232
    .line 233
    iput-boolean p2, p0, Lw3/p;->A:Z

    .line 234
    .line 235
    sget-boolean p2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 236
    .line 237
    iput-boolean p2, p0, Lw3/p;->B:Z

    .line 238
    .line 239
    invoke-virtual {p1, p0}, Lcom/anagh/openliquid/internal/Launcher;->setOnTinyDBChangeListener(Lw3/X;)V

    .line 240
    .line 241
    .line 242
    :cond_0
    invoke-virtual {p0}, Lw3/p;->a()Z

    .line 243
    .line 244
    .line 245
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

.method public static c()V
    .locals 2

    .line 1
    sget-object v0, Lw3/p;->b0:Landroid/util/LruCache;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception v1

    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw v1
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


# virtual methods
.method public final a()Z
    .locals 12

    .line 1
    invoke-static {}, Lcom/anagh/openliquid/internal/Launcher;->getActiveInstance()Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lw3/p;->A:Z

    .line 10
    .line 11
    :cond_0
    invoke-static {}, Lw3/M;->u()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x1

    .line 19
    if-nez v1, :cond_2

    .line 20
    .line 21
    invoke-static {}, Lw3/M;->K()Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    goto :goto_1

    .line 30
    :cond_2
    :goto_0
    const/4 v1, 0x1

    .line 31
    :goto_1
    iput-boolean v1, p0, Lw3/p;->B:Z

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    if-ne v0, v4, :cond_4

    .line 35
    .line 36
    sget v5, Lw3/M;->u:I

    .line 37
    .line 38
    iget-boolean v6, p0, Lw3/p;->C:Z

    .line 39
    .line 40
    if-eqz v6, :cond_3

    .line 41
    .line 42
    invoke-static {}, Lw3/b;->q()Z

    .line 43
    .line 44
    .line 45
    move-result v6

    .line 46
    if-eqz v6, :cond_3

    .line 47
    .line 48
    sget v6, Lw3/M;->u:I

    .line 49
    .line 50
    invoke-static {v6}, Lw3/M;->G(I)I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    goto :goto_2

    .line 55
    :cond_3
    sget v6, Lw3/M;->u:I

    .line 56
    .line 57
    invoke-static {v6}, Lw3/M;->s(I)I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    :goto_2
    invoke-static {v5}, Landroid/graphics/Color;->red(I)I

    .line 62
    .line 63
    .line 64
    move-result v7

    .line 65
    invoke-static {v5}, Landroid/graphics/Color;->green(I)I

    .line 66
    .line 67
    .line 68
    move-result v8

    .line 69
    invoke-static {v5}, Landroid/graphics/Color;->blue(I)I

    .line 70
    .line 71
    .line 72
    move-result v9

    .line 73
    const/16 v10, 0x8c

    .line 74
    .line 75
    invoke-static {v10, v7, v8, v9}, Landroid/graphics/Color;->argb(IIII)I

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    move v8, v5

    .line 80
    move v9, v6

    .line 81
    move v10, v7

    .line 82
    move v6, v8

    .line 83
    move v7, v6

    .line 84
    goto/16 :goto_b

    .line 85
    .line 86
    :cond_4
    const/4 v5, 0x3

    .line 87
    const v6, -0x1a1a16

    .line 88
    .line 89
    .line 90
    const/16 v7, -0x60f6

    .line 91
    .line 92
    const v8, -0xd0d09

    .line 93
    .line 94
    .line 95
    const/4 v9, -0x1

    .line 96
    if-ne v0, v5, :cond_a

    .line 97
    .line 98
    invoke-static {}, Lw3/b;->q()Z

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    if-eqz v5, :cond_a

    .line 103
    .line 104
    iget-boolean v5, p0, Lw3/p;->C:Z

    .line 105
    .line 106
    if-eqz v5, :cond_5

    .line 107
    .line 108
    const/4 v5, 0x0

    .line 109
    goto :goto_3

    .line 110
    :cond_5
    iget-boolean v5, p0, Lw3/p;->A:Z

    .line 111
    .line 112
    if-eqz v5, :cond_6

    .line 113
    .line 114
    sget v5, Lw3/M;->a0:I

    .line 115
    .line 116
    goto :goto_3

    .line 117
    :cond_6
    sget v5, Lw3/M;->b0:I

    .line 118
    .line 119
    :goto_3
    iget-boolean v10, p0, Lw3/p;->A:Z

    .line 120
    .line 121
    if-eqz v10, :cond_7

    .line 122
    .line 123
    const v11, -0xd0d09

    .line 124
    .line 125
    .line 126
    goto :goto_4

    .line 127
    :cond_7
    const/4 v11, -0x1

    .line 128
    :goto_4
    if-eqz v10, :cond_8

    .line 129
    .line 130
    goto :goto_5

    .line 131
    :cond_8
    const/4 v6, -0x1

    .line 132
    :goto_5
    if-eqz v10, :cond_9

    .line 133
    .line 134
    goto :goto_6

    .line 135
    :cond_9
    const/4 v8, -0x1

    .line 136
    :goto_6
    const v9, -0x4c000001

    .line 137
    .line 138
    .line 139
    move v9, v5

    .line 140
    move v5, v11

    .line 141
    const v10, -0x4c000001

    .line 142
    .line 143
    .line 144
    goto :goto_b

    .line 145
    :cond_a
    if-nez v0, :cond_b

    .line 146
    .line 147
    sget v5, Lw3/M;->S:I

    .line 148
    .line 149
    const v9, -0x91918d

    .line 150
    .line 151
    .line 152
    move v9, v5

    .line 153
    const v5, -0xd0d09

    .line 154
    .line 155
    .line 156
    const v10, -0x91918d

    .line 157
    .line 158
    .line 159
    goto :goto_b

    .line 160
    :cond_b
    iget-boolean v5, p0, Lw3/p;->A:Z

    .line 161
    .line 162
    if-eqz v5, :cond_c

    .line 163
    .line 164
    const v6, -0xe7e7e8

    .line 165
    .line 166
    .line 167
    goto :goto_7

    .line 168
    :cond_c
    const v6, -0x262627

    .line 169
    .line 170
    .line 171
    :goto_7
    const/high16 v7, -0x1000000

    .line 172
    .line 173
    if-eqz v5, :cond_d

    .line 174
    .line 175
    const/4 v8, -0x1

    .line 176
    goto :goto_8

    .line 177
    :cond_d
    const/high16 v8, -0x1000000

    .line 178
    .line 179
    :goto_8
    if-eqz v5, :cond_e

    .line 180
    .line 181
    const/4 v10, -0x1

    .line 182
    goto :goto_9

    .line 183
    :cond_e
    const/high16 v10, -0x1000000

    .line 184
    .line 185
    :goto_9
    if-eqz v5, :cond_f

    .line 186
    .line 187
    const/4 v5, -0x1

    .line 188
    goto :goto_a

    .line 189
    :cond_f
    const/high16 v5, -0x1000000

    .line 190
    .line 191
    :goto_a
    const v7, -0x9300

    .line 192
    .line 193
    .line 194
    const v9, -0x777778

    .line 195
    .line 196
    .line 197
    move v9, v8

    .line 198
    move v8, v5

    .line 199
    move v5, v9

    .line 200
    move v9, v6

    .line 201
    move v6, v10

    .line 202
    const v10, -0x777778

    .line 203
    .line 204
    .line 205
    :goto_b
    if-eqz v0, :cond_11

    .line 206
    .line 207
    if-eq v0, v4, :cond_11

    .line 208
    .line 209
    if-ne v0, v3, :cond_10

    .line 210
    .line 211
    iget-boolean v0, p0, Lw3/p;->A:Z

    .line 212
    .line 213
    if-eqz v0, :cond_10

    .line 214
    .line 215
    goto :goto_c

    .line 216
    :cond_10
    const/4 v0, 0x0

    .line 217
    goto :goto_d

    .line 218
    :cond_11
    :goto_c
    const/4 v0, 0x1

    .line 219
    :goto_d
    iget-boolean v4, p0, Lw3/p;->H:Z

    .line 220
    .line 221
    if-eqz v4, :cond_12

    .line 222
    .line 223
    iget v4, p0, Lw3/p;->I:I

    .line 224
    .line 225
    if-ne v4, v9, :cond_12

    .line 226
    .line 227
    iget v4, p0, Lw3/p;->J:I

    .line 228
    .line 229
    if-ne v4, v5, :cond_12

    .line 230
    .line 231
    iget v4, p0, Lw3/p;->K:I

    .line 232
    .line 233
    if-ne v4, v7, :cond_12

    .line 234
    .line 235
    iget v4, p0, Lw3/p;->L:I

    .line 236
    .line 237
    if-ne v4, v6, :cond_12

    .line 238
    .line 239
    iget v4, p0, Lw3/p;->M:I

    .line 240
    .line 241
    if-ne v4, v10, :cond_12

    .line 242
    .line 243
    iget v4, p0, Lw3/p;->N:I

    .line 244
    .line 245
    if-ne v4, v8, :cond_12

    .line 246
    .line 247
    iget-boolean v4, p0, Lw3/p;->O:Z

    .line 248
    .line 249
    if-ne v4, v1, :cond_12

    .line 250
    .line 251
    iget-boolean v4, p0, Lw3/p;->P:Z

    .line 252
    .line 253
    if-ne v4, v0, :cond_12

    .line 254
    .line 255
    return v2

    .line 256
    :cond_12
    iput-boolean v3, p0, Lw3/p;->H:Z

    .line 257
    .line 258
    iput v9, p0, Lw3/p;->I:I

    .line 259
    .line 260
    iput v5, p0, Lw3/p;->J:I

    .line 261
    .line 262
    iput v7, p0, Lw3/p;->K:I

    .line 263
    .line 264
    iput v6, p0, Lw3/p;->L:I

    .line 265
    .line 266
    iput v10, p0, Lw3/p;->M:I

    .line 267
    .line 268
    iput v8, p0, Lw3/p;->N:I

    .line 269
    .line 270
    iput-boolean v1, p0, Lw3/p;->O:Z

    .line 271
    .line 272
    iput-boolean v0, p0, Lw3/p;->P:Z

    .line 273
    .line 274
    iget-object v0, p0, Lw3/p;->x:Landroid/graphics/Paint;

    .line 275
    .line 276
    invoke-virtual {v0, v9}, Landroid/graphics/Paint;->setColor(I)V

    .line 277
    .line 278
    .line 279
    iget-object v0, p0, Lw3/p;->v:Landroid/graphics/Paint;

    .line 280
    .line 281
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 282
    .line 283
    .line 284
    iget-object v0, p0, Lw3/p;->w:Landroid/graphics/Paint;

    .line 285
    .line 286
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 287
    .line 288
    .line 289
    iput v6, p0, Lw3/p;->E:I

    .line 290
    .line 291
    iput v10, p0, Lw3/p;->F:I

    .line 292
    .line 293
    iput v8, p0, Lw3/p;->G:I

    .line 294
    .line 295
    iput-boolean v3, p0, Lw3/p;->t:Z

    .line 296
    .line 297
    return v3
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

.method public final b(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lw3/p;->A:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lw3/p;->a()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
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

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v2, p1

    .line 4
    .line 5
    iget-boolean v0, v1, Lw3/p;->t:Z

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v0, :cond_c

    .line 9
    .line 10
    iget v0, v1, Lw3/p;->k:F

    .line 11
    .line 12
    cmpg-float v4, v0, v3

    .line 13
    .line 14
    if-lez v4, :cond_c

    .line 15
    .line 16
    iget v4, v1, Lw3/p;->l:F

    .line 17
    .line 18
    cmpg-float v5, v4, v3

    .line 19
    .line 20
    if-gtz v5, :cond_0

    .line 21
    .line 22
    goto/16 :goto_a

    .line 23
    .line 24
    :cond_0
    iget-object v5, v1, Lw3/p;->s:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    if-nez v5, :cond_1

    .line 27
    .line 28
    float-to-int v0, v0

    .line 29
    float-to-int v4, v4

    .line 30
    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 31
    .line 32
    invoke-static {v0, v4, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, v1, Lw3/p;->s:Landroid/graphics/Bitmap;

    .line 37
    .line 38
    :cond_1
    iget-object v0, v1, Lw3/p;->s:Landroid/graphics/Bitmap;

    .line 39
    .line 40
    const/4 v4, 0x0

    .line 41
    invoke-virtual {v0, v4}, Landroid/graphics/Bitmap;->eraseColor(I)V

    .line 42
    .line 43
    .line 44
    new-instance v5, Landroid/graphics/Canvas;

    .line 45
    .line 46
    iget-object v0, v1, Lw3/p;->s:Landroid/graphics/Bitmap;

    .line 47
    .line 48
    invoke-direct {v5, v0}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 49
    .line 50
    .line 51
    iget v0, v1, Lw3/p;->k:F

    .line 52
    .line 53
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    int-to-long v6, v0

    .line 58
    const-wide/32 v8, 0xfffff

    .line 59
    .line 60
    .line 61
    and-long/2addr v6, v8

    .line 62
    const/16 v0, 0x28

    .line 63
    .line 64
    shl-long/2addr v6, v0

    .line 65
    iget v0, v1, Lw3/p;->l:F

    .line 66
    .line 67
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    int-to-long v10, v0

    .line 72
    and-long/2addr v10, v8

    .line 73
    const/16 v0, 0x14

    .line 74
    .line 75
    shl-long/2addr v10, v0

    .line 76
    or-long/2addr v6, v10

    .line 77
    iget v0, v1, Lw3/p;->o:I

    .line 78
    .line 79
    int-to-long v10, v0

    .line 80
    and-long/2addr v8, v10

    .line 81
    or-long/2addr v6, v8

    .line 82
    sget-object v8, Lw3/p;->b0:Landroid/util/LruCache;

    .line 83
    .line 84
    monitor-enter v8

    .line 85
    :try_start_0
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    invoke-virtual {v8, v0}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Lw3/o;

    .line 94
    .line 95
    if-eqz v0, :cond_2

    .line 96
    .line 97
    monitor-exit v8

    .line 98
    goto :goto_0

    .line 99
    :catchall_0
    move-exception v0

    .line 100
    goto/16 :goto_9

    .line 101
    .line 102
    :cond_2
    new-instance v9, Lw3/o;

    .line 103
    .line 104
    iget v10, v1, Lw3/p;->k:F

    .line 105
    .line 106
    iget v11, v1, Lw3/p;->l:F

    .line 107
    .line 108
    iget v12, v1, Lw3/p;->m:F

    .line 109
    .line 110
    iget v13, v1, Lw3/p;->n:F

    .line 111
    .line 112
    iget v14, v1, Lw3/p;->o:I

    .line 113
    .line 114
    iget v15, v1, Lw3/p;->p:F

    .line 115
    .line 116
    iget-object v0, v1, Lw3/p;->D:Landroid/graphics/Typeface;

    .line 117
    .line 118
    move-object/from16 v16, v0

    .line 119
    .line 120
    invoke-direct/range {v9 .. v16}, Lw3/o;-><init>(FFFFIFLandroid/graphics/Typeface;)V

    .line 121
    .line 122
    .line 123
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    .line 125
    .line 126
    move-result-object v0

    .line 127
    invoke-virtual {v8, v0, v9}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    .line 129
    .line 130
    monitor-exit v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 131
    move-object v0, v9

    .line 132
    :goto_0
    iget-boolean v6, v1, Lw3/p;->C:Z

    .line 133
    .line 134
    if-eqz v6, :cond_5

    .line 135
    .line 136
    iget-object v6, v1, Lw3/p;->x:Landroid/graphics/Paint;

    .line 137
    .line 138
    invoke-virtual {v6}, Landroid/graphics/Paint;->getColor()I

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    invoke-static {v6}, Landroid/graphics/Color;->alpha(I)I

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    if-lez v6, :cond_7

    .line 147
    .line 148
    iget v6, v1, Lw3/p;->k:F

    .line 149
    .line 150
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 151
    .line 152
    .line 153
    move-result v6

    .line 154
    iget v7, v1, Lw3/p;->l:F

    .line 155
    .line 156
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 157
    .line 158
    .line 159
    move-result v7

    .line 160
    invoke-static {v6, v7}, Lw3/M;->z(II)Lw3/K;

    .line 161
    .line 162
    .line 163
    move-result-object v6

    .line 164
    if-eqz v6, :cond_3

    .line 165
    .line 166
    iget-object v6, v6, Lw3/K;->a:Landroid/graphics/Path;

    .line 167
    .line 168
    goto :goto_1

    .line 169
    :cond_3
    const/4 v6, 0x0

    .line 170
    :goto_1
    if-eqz v6, :cond_4

    .line 171
    .line 172
    goto :goto_2

    .line 173
    :cond_4
    iget-object v6, v0, Lw3/o;->a:Landroid/graphics/Path;

    .line 174
    .line 175
    :goto_2
    iget-object v7, v1, Lw3/p;->x:Landroid/graphics/Paint;

    .line 176
    .line 177
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 178
    .line 179
    .line 180
    goto :goto_4

    .line 181
    :cond_5
    iget-object v6, v0, Lw3/o;->a:Landroid/graphics/Path;

    .line 182
    .line 183
    iget-object v7, v1, Lw3/p;->x:Landroid/graphics/Paint;

    .line 184
    .line 185
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 186
    .line 187
    .line 188
    iget-boolean v6, v1, Lw3/p;->B:Z

    .line 189
    .line 190
    if-eqz v6, :cond_7

    .line 191
    .line 192
    iget-object v6, v0, Lw3/o;->b:Landroid/graphics/Path;

    .line 193
    .line 194
    iget-boolean v7, v1, Lw3/p;->P:Z

    .line 195
    .line 196
    if-eqz v7, :cond_6

    .line 197
    .line 198
    iget-object v7, v0, Lw3/o;->d:Landroid/graphics/Paint;

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_6
    iget-object v7, v0, Lw3/o;->c:Landroid/graphics/Paint;

    .line 202
    .line 203
    :goto_3
    invoke-virtual {v5, v6, v7}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 204
    .line 205
    .line 206
    :cond_7
    :goto_4
    iget-object v11, v0, Lw3/o;->e:[F

    .line 207
    .line 208
    iget-object v12, v0, Lw3/o;->f:[Z

    .line 209
    .line 210
    iget-object v13, v0, Lw3/o;->g:[F

    .line 211
    .line 212
    const/4 v14, 0x0

    .line 213
    :goto_5
    const/16 v6, 0x3c

    .line 214
    .line 215
    if-ge v14, v6, :cond_a

    .line 216
    .line 217
    aget-boolean v6, v12, v14

    .line 218
    .line 219
    if-nez v6, :cond_8

    .line 220
    .line 221
    goto :goto_7

    .line 222
    :cond_8
    mul-int/lit8 v6, v14, 0x4

    .line 223
    .line 224
    iget-object v7, v1, Lw3/p;->y:Landroid/graphics/Paint;

    .line 225
    .line 226
    aget v8, v13, v14

    .line 227
    .line 228
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 229
    .line 230
    .line 231
    iget-object v7, v1, Lw3/p;->y:Landroid/graphics/Paint;

    .line 232
    .line 233
    rem-int/lit8 v8, v14, 0x5

    .line 234
    .line 235
    if-nez v8, :cond_9

    .line 236
    .line 237
    iget v8, v1, Lw3/p;->E:I

    .line 238
    .line 239
    goto :goto_6

    .line 240
    :cond_9
    iget v8, v1, Lw3/p;->F:I

    .line 241
    .line 242
    :goto_6
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 243
    .line 244
    .line 245
    move v7, v6

    .line 246
    aget v6, v11, v7

    .line 247
    .line 248
    add-int/lit8 v8, v7, 0x1

    .line 249
    .line 250
    aget v8, v11, v8

    .line 251
    .line 252
    add-int/lit8 v9, v7, 0x2

    .line 253
    .line 254
    aget v9, v11, v9

    .line 255
    .line 256
    add-int/lit8 v7, v7, 0x3

    .line 257
    .line 258
    aget v7, v11, v7

    .line 259
    .line 260
    iget-object v10, v1, Lw3/p;->y:Landroid/graphics/Paint;

    .line 261
    .line 262
    move/from16 v17, v9

    .line 263
    .line 264
    move v9, v7

    .line 265
    move v7, v8

    .line 266
    move/from16 v8, v17

    .line 267
    .line 268
    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 269
    .line 270
    .line 271
    :goto_7
    add-int/lit8 v14, v14, 0x1

    .line 272
    .line 273
    goto :goto_5

    .line 274
    :cond_a
    iget-object v6, v1, Lw3/p;->z:Landroid/graphics/Paint;

    .line 275
    .line 276
    iget v7, v1, Lw3/p;->G:I

    .line 277
    .line 278
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 279
    .line 280
    .line 281
    iget-object v6, v1, Lw3/p;->z:Landroid/graphics/Paint;

    .line 282
    .line 283
    iget v7, v0, Lw3/o;->j:F

    .line 284
    .line 285
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 286
    .line 287
    .line 288
    const/4 v6, 0x0

    .line 289
    :goto_8
    const/4 v7, 0x4

    .line 290
    if-ge v6, v7, :cond_b

    .line 291
    .line 292
    sget-object v7, Lw3/p;->X:[Ljava/lang/String;

    .line 293
    .line 294
    aget-object v7, v7, v6

    .line 295
    .line 296
    iget-object v8, v0, Lw3/o;->h:[F

    .line 297
    .line 298
    aget v8, v8, v6

    .line 299
    .line 300
    iget-object v9, v0, Lw3/o;->i:[F

    .line 301
    .line 302
    aget v9, v9, v6

    .line 303
    .line 304
    iget-object v10, v1, Lw3/p;->z:Landroid/graphics/Paint;

    .line 305
    .line 306
    invoke-virtual {v5, v7, v8, v9, v10}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 307
    .line 308
    .line 309
    add-int/lit8 v6, v6, 0x1

    .line 310
    .line 311
    goto :goto_8

    .line 312
    :cond_b
    iput-boolean v4, v1, Lw3/p;->t:Z

    .line 313
    .line 314
    goto :goto_a

    .line 315
    :goto_9
    :try_start_1
    monitor-exit v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 316
    throw v0

    .line 317
    :cond_c
    :goto_a
    iget-object v0, v1, Lw3/p;->s:Landroid/graphics/Bitmap;

    .line 318
    .line 319
    if-eqz v0, :cond_d

    .line 320
    .line 321
    iget-object v4, v1, Lw3/p;->u:Landroid/graphics/Paint;

    .line 322
    .line 323
    invoke-virtual {v2, v0, v3, v3, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 324
    .line 325
    .line 326
    :cond_d
    iget-boolean v0, v1, Lw3/p;->Q:Z

    .line 327
    .line 328
    if-nez v0, :cond_e

    .line 329
    .line 330
    invoke-virtual {v1}, Landroid/graphics/drawable/Drawable;->getCallback()Landroid/graphics/drawable/Drawable$Callback;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    if-eqz v0, :cond_e

    .line 335
    .line 336
    const/4 v0, 0x1

    .line 337
    iput-boolean v0, v1, Lw3/p;->Q:Z

    .line 338
    .line 339
    iget-object v0, v1, Lw3/p;->W:Lcom/google/android/gms/ads/internal/util/G;

    .line 340
    .line 341
    invoke-virtual {v0}, Lcom/google/android/gms/ads/internal/util/G;->run()V

    .line 342
    .line 343
    .line 344
    :cond_e
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 345
    .line 346
    .line 347
    move-result-wide v3

    .line 348
    iget-object v0, v1, Lw3/p;->R:Ljava/util/Calendar;

    .line 349
    .line 350
    invoke-virtual {v0, v3, v4}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 351
    .line 352
    .line 353
    const/16 v3, 0xd

    .line 354
    .line 355
    invoke-virtual {v0, v3}, Ljava/util/Calendar;->get(I)I

    .line 356
    .line 357
    .line 358
    move-result v3

    .line 359
    iget v4, v1, Lw3/p;->V:I

    .line 360
    .line 361
    if-eq v3, v4, :cond_f

    .line 362
    .line 363
    const/16 v4, 0xb

    .line 364
    .line 365
    invoke-virtual {v0, v4}, Ljava/util/Calendar;->get(I)I

    .line 366
    .line 367
    .line 368
    move-result v4

    .line 369
    int-to-float v4, v4

    .line 370
    const/16 v5, 0xc

    .line 371
    .line 372
    invoke-virtual {v0, v5}, Ljava/util/Calendar;->get(I)I

    .line 373
    .line 374
    .line 375
    move-result v0

    .line 376
    int-to-float v0, v0

    .line 377
    const/high16 v5, 0x42700000    # 60.0f

    .line 378
    .line 379
    div-float v5, v0, v5

    .line 380
    .line 381
    add-float/2addr v5, v4

    .line 382
    const/high16 v4, 0x41f00000    # 30.0f

    .line 383
    .line 384
    mul-float v5, v5, v4

    .line 385
    .line 386
    iput v5, v1, Lw3/p;->S:F

    .line 387
    .line 388
    const/high16 v4, 0x40c00000    # 6.0f

    .line 389
    .line 390
    mul-float v0, v0, v4

    .line 391
    .line 392
    iput v0, v1, Lw3/p;->T:F

    .line 393
    .line 394
    int-to-float v0, v3

    .line 395
    mul-float v0, v0, v4

    .line 396
    .line 397
    iput v0, v1, Lw3/p;->U:F

    .line 398
    .line 399
    iput v3, v1, Lw3/p;->V:I

    .line 400
    .line 401
    :cond_f
    invoke-virtual {v2}, Landroid/graphics/Canvas;->save()I

    .line 402
    .line 403
    .line 404
    iget v0, v1, Lw3/p;->S:F

    .line 405
    .line 406
    iget v3, v1, Lw3/p;->m:F

    .line 407
    .line 408
    iget v4, v1, Lw3/p;->n:F

    .line 409
    .line 410
    invoke-virtual {v2, v0, v3, v4}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 411
    .line 412
    .line 413
    iget v3, v1, Lw3/p;->m:F

    .line 414
    .line 415
    iget v4, v1, Lw3/p;->n:F

    .line 416
    .line 417
    iget v0, v1, Lw3/p;->q:F

    .line 418
    .line 419
    sub-float v6, v4, v0

    .line 420
    .line 421
    iget-object v7, v1, Lw3/p;->v:Landroid/graphics/Paint;

    .line 422
    .line 423
    move v5, v3

    .line 424
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v2}, Landroid/graphics/Canvas;->restore()V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v2}, Landroid/graphics/Canvas;->save()I

    .line 431
    .line 432
    .line 433
    iget v0, v1, Lw3/p;->T:F

    .line 434
    .line 435
    iget v3, v1, Lw3/p;->m:F

    .line 436
    .line 437
    iget v4, v1, Lw3/p;->n:F

    .line 438
    .line 439
    invoke-virtual {v2, v0, v3, v4}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 440
    .line 441
    .line 442
    iget v3, v1, Lw3/p;->m:F

    .line 443
    .line 444
    iget v4, v1, Lw3/p;->n:F

    .line 445
    .line 446
    iget v0, v1, Lw3/p;->r:F

    .line 447
    .line 448
    sub-float v6, v4, v0

    .line 449
    .line 450
    iget-object v7, v1, Lw3/p;->v:Landroid/graphics/Paint;

    .line 451
    .line 452
    move v5, v3

    .line 453
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v2}, Landroid/graphics/Canvas;->restore()V

    .line 457
    .line 458
    .line 459
    invoke-virtual {v2}, Landroid/graphics/Canvas;->save()I

    .line 460
    .line 461
    .line 462
    iget v0, v1, Lw3/p;->U:F

    .line 463
    .line 464
    iget v3, v1, Lw3/p;->m:F

    .line 465
    .line 466
    iget v4, v1, Lw3/p;->n:F

    .line 467
    .line 468
    invoke-virtual {v2, v0, v3, v4}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 469
    .line 470
    .line 471
    iget-object v0, v1, Lw3/p;->w:Landroid/graphics/Paint;

    .line 472
    .line 473
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 474
    .line 475
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 476
    .line 477
    .line 478
    iget v0, v1, Lw3/p;->m:F

    .line 479
    .line 480
    iget v3, v1, Lw3/p;->n:F

    .line 481
    .line 482
    iget v4, v1, Lw3/p;->o:I

    .line 483
    .line 484
    int-to-float v4, v4

    .line 485
    iget-object v5, v1, Lw3/p;->w:Landroid/graphics/Paint;

    .line 486
    .line 487
    invoke-virtual {v2, v0, v3, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 488
    .line 489
    .line 490
    iget-object v0, v1, Lw3/p;->w:Landroid/graphics/Paint;

    .line 491
    .line 492
    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 493
    .line 494
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 495
    .line 496
    .line 497
    iget v3, v1, Lw3/p;->m:F

    .line 498
    .line 499
    iget v0, v1, Lw3/p;->n:F

    .line 500
    .line 501
    iget v4, v1, Lw3/p;->p:F

    .line 502
    .line 503
    const v5, 0x3e4ccccd    # 0.2f

    .line 504
    .line 505
    .line 506
    mul-float v5, v5, v4

    .line 507
    .line 508
    add-float/2addr v5, v0

    .line 509
    const v6, 0x3f666666    # 0.9f

    .line 510
    .line 511
    .line 512
    mul-float v4, v4, v6

    .line 513
    .line 514
    sub-float v6, v0, v4

    .line 515
    .line 516
    iget-object v7, v1, Lw3/p;->w:Landroid/graphics/Paint;

    .line 517
    .line 518
    move v4, v5

    .line 519
    move v5, v3

    .line 520
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    .line 524
    .line 525
    .line 526
    return-void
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
.end method

.method public final getOpacity()I
    .locals 1

    .line 1
    const/4 v0, -0x3

    .line 2
    return v0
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
.end method

.method public final setAlpha(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw3/p;->u:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw3/p;->v:Landroid/graphics/Paint;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lw3/p;->w:Landroid/graphics/Paint;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 14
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lw3/p;->u:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw3/p;->v:Landroid/graphics/Paint;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lw3/p;->w:Landroid/graphics/Paint;

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 14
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final setVisible(ZZ)Z
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    iget-object v0, p0, Lw3/p;->W:Lcom/google/android/gms/ads/internal/util/G;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    iget-boolean p1, p0, Lw3/p;->Q:Z

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lw3/p;->Q:Z

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/google/android/gms/ads/internal/util/G;->run()V

    .line 17
    .line 18
    .line 19
    :cond_0
    return p2

    .line 20
    :cond_1
    const/4 p1, 0x0

    .line 21
    iput-boolean p1, p0, Lw3/p;->Q:Z

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Landroid/graphics/drawable/Drawable;->unscheduleSelf(Ljava/lang/Runnable;)V

    .line 24
    .line 25
    .line 26
    return p2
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
