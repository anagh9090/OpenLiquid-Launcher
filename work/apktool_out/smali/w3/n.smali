.class public final Lw3/n;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"

# interfaces
.implements Lw3/X;


# static fields
.field public static final R:Landroid/graphics/PorterDuffXfermode;

.field public static final S:[I

.field public static final T:[I

.field public static final U:[F


# instance fields
.field public A:Ljava/util/Locale;

.field public B:I

.field public C:I

.field public D:Ljava/lang/String;

.field public E:Ljava/lang/String;

.field public final F:Landroid/content/Context;

.field public G:Z

.field public H:Z

.field public I:Z

.field public final J:Landroid/graphics/Paint;

.field public K:Z

.field public L:Z

.field public M:I

.field public N:I

.field public O:I

.field public P:I

.field public Q:Z

.field public final k:F

.field public final l:F

.field public final m:Landroid/graphics/Rect;

.field public n:Z

.field public o:Landroid/graphics/Path;

.field public final p:Landroid/graphics/Path;

.field public q:I

.field public final r:Landroid/graphics/Matrix;

.field public final s:Landroid/graphics/Paint;

.field public final t:Landroid/graphics/Paint;

.field public final u:Landroid/graphics/Paint;

.field public final v:Landroid/graphics/Paint;

.field public final w:Landroid/graphics/Paint;

.field public final x:Ljava/util/Calendar;

.field public final y:Ljava/util/Date;

.field public z:Ljava/text/SimpleDateFormat;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Landroid/graphics/PorterDuffXfermode;

    .line 2
    .line 3
    sget-object v1, Landroid/graphics/PorterDuff$Mode;->OVERLAY:Landroid/graphics/PorterDuff$Mode;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lw3/n;->R:Landroid/graphics/PorterDuffXfermode;

    .line 9
    .line 10
    const/16 v0, 0x9

    .line 11
    .line 12
    new-array v1, v0, [I

    .line 13
    .line 14
    fill-array-data v1, :array_0

    .line 15
    .line 16
    .line 17
    sput-object v1, Lw3/n;->S:[I

    .line 18
    .line 19
    new-array v1, v0, [I

    .line 20
    .line 21
    fill-array-data v1, :array_1

    .line 22
    .line 23
    .line 24
    sput-object v1, Lw3/n;->T:[I

    .line 25
    .line 26
    new-array v0, v0, [F

    .line 27
    .line 28
    fill-array-data v0, :array_2

    .line 29
    .line 30
    .line 31
    sput-object v0, Lw3/n;->U:[F

    .line 32
    .line 33
    return-void

    .line 34
    nop

    .line 35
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

.method public constructor <init>(Landroid/content/Context;FF)V
    .locals 7

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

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
    iput-object v0, p0, Lw3/n;->m:Landroid/graphics/Rect;

    .line 10
    .line 11
    new-instance v0, Landroid/graphics/Matrix;

    .line 12
    .line 13
    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lw3/n;->r:Landroid/graphics/Matrix;

    .line 17
    .line 18
    new-instance v1, Landroid/graphics/Paint;

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 22
    .line 23
    .line 24
    iput-object v1, p0, Lw3/n;->s:Landroid/graphics/Paint;

    .line 25
    .line 26
    new-instance v1, Landroid/graphics/Paint;

    .line 27
    .line 28
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iput-object v1, p0, Lw3/n;->t:Landroid/graphics/Paint;

    .line 32
    .line 33
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    iput-object v1, p0, Lw3/n;->x:Ljava/util/Calendar;

    .line 38
    .line 39
    new-instance v1, Ljava/util/Date;

    .line 40
    .line 41
    invoke-direct {v1}, Ljava/util/Date;-><init>()V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lw3/n;->y:Ljava/util/Date;

    .line 45
    .line 46
    const/4 v1, 0x0

    .line 47
    iput-object v1, p0, Lw3/n;->z:Ljava/text/SimpleDateFormat;

    .line 48
    .line 49
    iput-object v1, p0, Lw3/n;->A:Ljava/util/Locale;

    .line 50
    .line 51
    const/4 v1, -0x1

    .line 52
    iput v1, p0, Lw3/n;->B:I

    .line 53
    .line 54
    iput v1, p0, Lw3/n;->C:I

    .line 55
    .line 56
    const-string v1, ""

    .line 57
    .line 58
    iput-object v1, p0, Lw3/n;->D:Ljava/lang/String;

    .line 59
    .line 60
    iput-object v1, p0, Lw3/n;->E:Ljava/lang/String;

    .line 61
    .line 62
    const/4 v1, 0x0

    .line 63
    iput-boolean v1, p0, Lw3/n;->G:Z

    .line 64
    .line 65
    iput-boolean v1, p0, Lw3/n;->H:Z

    .line 66
    .line 67
    iput-boolean v1, p0, Lw3/n;->I:Z

    .line 68
    .line 69
    new-instance v3, Landroid/graphics/Paint;

    .line 70
    .line 71
    invoke-direct {v3, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 72
    .line 73
    .line 74
    iput-object v3, p0, Lw3/n;->J:Landroid/graphics/Paint;

    .line 75
    .line 76
    iput-boolean v1, p0, Lw3/n;->K:Z

    .line 77
    .line 78
    iput-boolean v1, p0, Lw3/n;->L:Z

    .line 79
    .line 80
    iput-object p1, p0, Lw3/n;->F:Landroid/content/Context;

    .line 81
    .line 82
    iput p2, p0, Lw3/n;->k:F

    .line 83
    .line 84
    iput p3, p0, Lw3/n;->l:F

    .line 85
    .line 86
    invoke-static {p2, p3}, Lcom/anagh/openliquid/internal/ioslauncher/j;->e(FF)Landroid/graphics/Path;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    iput-object v3, p0, Lw3/n;->o:Landroid/graphics/Path;

    .line 91
    .line 92
    new-instance v3, Landroid/graphics/Path;

    .line 93
    .line 94
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 95
    .line 96
    .line 97
    iput-object v3, p0, Lw3/n;->p:Landroid/graphics/Path;

    .line 98
    .line 99
    const/high16 v4, 0x40400000    # 3.0f

    .line 100
    .line 101
    sub-float v5, p2, v4

    .line 102
    .line 103
    div-float/2addr v5, p2

    .line 104
    const v6, 0x3c23d70a    # 0.01f

    .line 105
    .line 106
    .line 107
    invoke-static {v6, v5}, Ljava/lang/Math;->max(FF)F

    .line 108
    .line 109
    .line 110
    move-result v5

    .line 111
    sub-float v4, p3, v4

    .line 112
    .line 113
    div-float/2addr v4, p3

    .line 114
    invoke-static {v6, v4}, Ljava/lang/Math;->max(FF)F

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    const/high16 v6, 0x3f000000    # 0.5f

    .line 119
    .line 120
    mul-float p2, p2, v6

    .line 121
    .line 122
    mul-float v6, v6, p3

    .line 123
    .line 124
    invoke-virtual {v0, v5, v4, p2, v6}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 125
    .line 126
    .line 127
    iget-object p2, p0, Lw3/n;->o:Landroid/graphics/Path;

    .line 128
    .line 129
    invoke-virtual {p2, v0, v3}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 130
    .line 131
    .line 132
    sget p2, Lcom/anagh/openliquid/internal/ioslauncher/j;->e:I

    .line 133
    .line 134
    iput p2, p0, Lw3/n;->q:I

    .line 135
    .line 136
    new-instance p2, Landroid/graphics/Paint;

    .line 137
    .line 138
    invoke-direct {p2, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 139
    .line 140
    .line 141
    iput-object p2, p0, Lw3/n;->u:Landroid/graphics/Paint;

    .line 142
    .line 143
    const v0, -0x262627

    .line 144
    .line 145
    .line 146
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 147
    .line 148
    .line 149
    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 150
    .line 151
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 152
    .line 153
    .line 154
    new-instance p2, Landroid/graphics/Paint;

    .line 155
    .line 156
    invoke-direct {p2, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 157
    .line 158
    .line 159
    iput-object p2, p0, Lw3/n;->v:Landroid/graphics/Paint;

    .line 160
    .line 161
    const/high16 v3, -0x10000

    .line 162
    .line 163
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 167
    .line 168
    .line 169
    const-string v3, "fonts/TextMedium.otf"

    .line 170
    .line 171
    invoke-static {p1, v3}, Lw3/m0;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 172
    .line 173
    .line 174
    move-result-object v3

    .line 175
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 176
    .line 177
    .line 178
    sget-object v3, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 179
    .line 180
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 181
    .line 182
    .line 183
    new-instance p2, Landroid/graphics/Paint;

    .line 184
    .line 185
    invoke-direct {p2, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 186
    .line 187
    .line 188
    iput-object p2, p0, Lw3/n;->w:Landroid/graphics/Paint;

    .line 189
    .line 190
    const/high16 v4, -0x1000000

    .line 191
    .line 192
    invoke-virtual {p2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 196
    .line 197
    .line 198
    const-string v0, "fonts/TextLight.otf"

    .line 199
    .line 200
    invoke-static {p1, v0}, Lw3/m0;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/graphics/Typeface;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 205
    .line 206
    .line 207
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 208
    .line 209
    .line 210
    const/high16 v0, 0x3fc00000    # 1.5f

    .line 211
    .line 212
    div-float/2addr p3, v0

    .line 213
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 214
    .line 215
    .line 216
    invoke-static {p1}, Lw3/M;->l(Landroid/content/Context;)V

    .line 217
    .line 218
    .line 219
    instance-of p2, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 220
    .line 221
    if-eqz p2, :cond_3

    .line 222
    .line 223
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 224
    .line 225
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 226
    .line 227
    iput-boolean p2, p0, Lw3/n;->G:Z

    .line 228
    .line 229
    sget-boolean p2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 230
    .line 231
    if-nez p2, :cond_1

    .line 232
    .line 233
    invoke-static {}, Lw3/M;->K()Z

    .line 234
    .line 235
    .line 236
    move-result p2

    .line 237
    if-eqz p2, :cond_0

    .line 238
    .line 239
    goto :goto_0

    .line 240
    :cond_0
    const/4 v2, 0x0

    .line 241
    :cond_1
    :goto_0
    iput-boolean v2, p0, Lw3/n;->n:Z

    .line 242
    .line 243
    if-eqz v2, :cond_2

    .line 244
    .line 245
    invoke-virtual {p0}, Lw3/n;->c()V

    .line 246
    .line 247
    .line 248
    :cond_2
    invoke-virtual {p1, p0}, Lcom/anagh/openliquid/internal/Launcher;->setOnTinyDBChangeListener(Lw3/X;)V

    .line 249
    .line 250
    .line 251
    :cond_3
    invoke-virtual {p0}, Lw3/n;->a()Z

    .line 252
    .line 253
    .line 254
    return-void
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
    iput-boolean v0, p0, Lw3/n;->G:Z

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
    const/4 v2, 0x1

    .line 18
    const/4 v3, 0x0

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
    iput-boolean v1, p0, Lw3/n;->n:Z

    .line 32
    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    invoke-virtual {p0}, Lw3/n;->c()V

    .line 36
    .line 37
    .line 38
    :cond_3
    const/4 v4, 0x2

    .line 39
    if-ne v0, v4, :cond_6

    .line 40
    .line 41
    sget v5, Lw3/M;->u:I

    .line 42
    .line 43
    iget-boolean v6, p0, Lw3/n;->I:Z

    .line 44
    .line 45
    if-eqz v6, :cond_4

    .line 46
    .line 47
    invoke-static {}, Lw3/b;->q()Z

    .line 48
    .line 49
    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_4

    .line 52
    .line 53
    const/4 v6, 0x1

    .line 54
    goto :goto_2

    .line 55
    :cond_4
    const/4 v6, 0x0

    .line 56
    :goto_2
    if-eqz v6, :cond_5

    .line 57
    .line 58
    sget v7, Lw3/M;->u:I

    .line 59
    .line 60
    invoke-static {v7}, Lw3/M;->G(I)I

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    goto :goto_3

    .line 65
    :cond_5
    sget v7, Lw3/M;->u:I

    .line 66
    .line 67
    invoke-static {v7}, Lw3/M;->s(I)I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    :goto_3
    invoke-static {v5}, Landroid/graphics/Color;->red(I)I

    .line 72
    .line 73
    .line 74
    move-result v8

    .line 75
    invoke-static {v5}, Landroid/graphics/Color;->green(I)I

    .line 76
    .line 77
    .line 78
    move-result v9

    .line 79
    invoke-static {v5}, Landroid/graphics/Color;->blue(I)I

    .line 80
    .line 81
    .line 82
    move-result v10

    .line 83
    const/16 v11, 0xe1

    .line 84
    .line 85
    invoke-static {v11, v8, v9, v10}, Landroid/graphics/Color;->argb(IIII)I

    .line 86
    .line 87
    .line 88
    move-result v8

    .line 89
    if-eqz v6, :cond_a

    .line 90
    .line 91
    move v6, v7

    .line 92
    goto :goto_9

    .line 93
    :cond_6
    const/4 v5, 0x3

    .line 94
    const v8, -0xbac6

    .line 95
    .line 96
    .line 97
    const/4 v6, -0x1

    .line 98
    if-ne v0, v5, :cond_9

    .line 99
    .line 100
    invoke-static {}, Lw3/b;->q()Z

    .line 101
    .line 102
    .line 103
    move-result v5

    .line 104
    if-eqz v5, :cond_9

    .line 105
    .line 106
    iget-boolean v5, p0, Lw3/n;->I:Z

    .line 107
    .line 108
    if-eqz v5, :cond_7

    .line 109
    .line 110
    const/4 v7, 0x0

    .line 111
    goto :goto_5

    .line 112
    :cond_7
    iget-boolean v5, p0, Lw3/n;->G:Z

    .line 113
    .line 114
    if-eqz v5, :cond_8

    .line 115
    .line 116
    sget v5, Lw3/M;->a0:I

    .line 117
    .line 118
    :goto_4
    move v7, v5

    .line 119
    goto :goto_5

    .line 120
    :cond_8
    sget v5, Lw3/M;->b0:I

    .line 121
    .line 122
    goto :goto_4

    .line 123
    :goto_5
    move v6, v7

    .line 124
    const/4 v5, -0x1

    .line 125
    goto :goto_9

    .line 126
    :cond_9
    if-nez v0, :cond_b

    .line 127
    .line 128
    sget v7, Lw3/M;->S:I

    .line 129
    .line 130
    const v5, -0xd0d09

    .line 131
    .line 132
    .line 133
    :cond_a
    :goto_6
    const/4 v6, 0x0

    .line 134
    goto :goto_9

    .line 135
    :cond_b
    iget-boolean v5, p0, Lw3/n;->G:Z

    .line 136
    .line 137
    if-eqz v5, :cond_c

    .line 138
    .line 139
    const v7, -0xe7e7e8

    .line 140
    .line 141
    .line 142
    goto :goto_7

    .line 143
    :cond_c
    const v7, -0x262627

    .line 144
    .line 145
    .line 146
    :goto_7
    if-eqz v5, :cond_d

    .line 147
    .line 148
    const/4 v5, -0x1

    .line 149
    goto :goto_8

    .line 150
    :cond_d
    const/high16 v5, -0x1000000

    .line 151
    .line 152
    :goto_8
    const v8, -0xc4d0

    .line 153
    .line 154
    .line 155
    goto :goto_6

    .line 156
    :goto_9
    if-eqz v0, :cond_f

    .line 157
    .line 158
    if-eq v0, v4, :cond_f

    .line 159
    .line 160
    if-ne v0, v2, :cond_e

    .line 161
    .line 162
    iget-boolean v0, p0, Lw3/n;->G:Z

    .line 163
    .line 164
    if-eqz v0, :cond_e

    .line 165
    .line 166
    goto :goto_a

    .line 167
    :cond_e
    const/4 v0, 0x0

    .line 168
    goto :goto_b

    .line 169
    :cond_f
    :goto_a
    const/4 v0, 0x1

    .line 170
    :goto_b
    iget-boolean v4, p0, Lw3/n;->L:Z

    .line 171
    .line 172
    if-eqz v4, :cond_10

    .line 173
    .line 174
    iget v4, p0, Lw3/n;->M:I

    .line 175
    .line 176
    if-ne v4, v7, :cond_10

    .line 177
    .line 178
    iget v4, p0, Lw3/n;->N:I

    .line 179
    .line 180
    if-ne v4, v5, :cond_10

    .line 181
    .line 182
    iget v4, p0, Lw3/n;->O:I

    .line 183
    .line 184
    if-ne v4, v8, :cond_10

    .line 185
    .line 186
    iget v4, p0, Lw3/n;->P:I

    .line 187
    .line 188
    if-ne v4, v6, :cond_10

    .line 189
    .line 190
    iget-boolean v4, p0, Lw3/n;->Q:Z

    .line 191
    .line 192
    if-ne v4, v1, :cond_10

    .line 193
    .line 194
    iget-boolean v4, p0, Lw3/n;->H:Z

    .line 195
    .line 196
    if-ne v4, v0, :cond_10

    .line 197
    .line 198
    return v3

    .line 199
    :cond_10
    iput-boolean v2, p0, Lw3/n;->L:Z

    .line 200
    .line 201
    iput v7, p0, Lw3/n;->M:I

    .line 202
    .line 203
    iput v5, p0, Lw3/n;->N:I

    .line 204
    .line 205
    iput v8, p0, Lw3/n;->O:I

    .line 206
    .line 207
    iput v6, p0, Lw3/n;->P:I

    .line 208
    .line 209
    iput-boolean v1, p0, Lw3/n;->Q:Z

    .line 210
    .line 211
    iput-boolean v0, p0, Lw3/n;->H:Z

    .line 212
    .line 213
    iget-object v0, p0, Lw3/n;->u:Landroid/graphics/Paint;

    .line 214
    .line 215
    invoke-virtual {v0, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 216
    .line 217
    .line 218
    iget-object v0, p0, Lw3/n;->w:Landroid/graphics/Paint;

    .line 219
    .line 220
    invoke-virtual {v0, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 221
    .line 222
    .line 223
    iget-object v0, p0, Lw3/n;->v:Landroid/graphics/Paint;

    .line 224
    .line 225
    invoke-virtual {v0, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 226
    .line 227
    .line 228
    iget-object v0, p0, Lw3/n;->J:Landroid/graphics/Paint;

    .line 229
    .line 230
    invoke-virtual {v0, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 231
    .line 232
    .line 233
    return v2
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
.end method

.method public final b(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lw3/n;->G:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Lw3/n;->a()Z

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

.method public final c()V
    .locals 10

    .line 1
    iget-boolean v0, p0, Lw3/n;->K:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lw3/n;->k:F

    .line 7
    .line 8
    iget v1, p0, Lw3/n;->l:F

    .line 9
    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 11
    .line 12
    .line 13
    move-result v2

    .line 14
    const v3, 0x3b2a64c3    # 0.0026f

    .line 15
    .line 16
    .line 17
    mul-float v2, v2, v3

    .line 18
    .line 19
    const/high16 v3, 0x40000000    # 2.0f

    .line 20
    .line 21
    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 26
    .line 27
    iget-object v4, p0, Lw3/n;->s:Landroid/graphics/Paint;

    .line 28
    .line 29
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 30
    .line 31
    .line 32
    sget-object v5, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 33
    .line 34
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 35
    .line 36
    .line 37
    sget-object v6, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 38
    .line 39
    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 43
    .line 44
    .line 45
    new-instance v7, Landroid/graphics/SweepGradient;

    .line 46
    .line 47
    const/high16 v8, 0x3f000000    # 0.5f

    .line 48
    .line 49
    mul-float v0, v0, v8

    .line 50
    .line 51
    mul-float v1, v1, v8

    .line 52
    .line 53
    sget-object v8, Lw3/n;->S:[I

    .line 54
    .line 55
    sget-object v9, Lw3/n;->U:[F

    .line 56
    .line 57
    invoke-direct {v7, v0, v1, v8, v9}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {v4, v7}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 61
    .line 62
    .line 63
    sget-object v7, Lw3/n;->R:Landroid/graphics/PorterDuffXfermode;

    .line 64
    .line 65
    invoke-virtual {v4, v7}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 66
    .line 67
    .line 68
    iget-object v4, p0, Lw3/n;->t:Landroid/graphics/Paint;

    .line 69
    .line 70
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 80
    .line 81
    .line 82
    new-instance v2, Landroid/graphics/SweepGradient;

    .line 83
    .line 84
    sget-object v3, Lw3/n;->T:[I

    .line 85
    .line 86
    invoke-direct {v2, v0, v1, v3, v9}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 90
    .line 91
    .line 92
    const/4 v0, 0x1

    .line 93
    iput-boolean v0, p0, Lw3/n;->K:Z

    .line 94
    .line 95
    return-void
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

.method public final d()V
    .locals 9

    .line 1
    const-string v0, "EEE"

    .line 2
    .line 3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    .line 5
    .line 6
    move-result-wide v1

    .line 7
    iget-object v3, p0, Lw3/n;->x:Ljava/util/Calendar;

    .line 8
    .line 9
    invoke-virtual {v3, v1, v2}, Ljava/util/Calendar;->setTimeInMillis(J)V

    .line 10
    .line 11
    .line 12
    const/4 v4, 0x6

    .line 13
    invoke-virtual {v3, v4}, Ljava/util/Calendar;->get(I)I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    const/4 v5, 0x1

    .line 18
    invoke-virtual {v3, v5}, Ljava/util/Calendar;->get(I)I

    .line 19
    .line 20
    .line 21
    move-result v5

    .line 22
    :try_start_0
    iget-object v6, p0, Lw3/n;->F:Landroid/content/Context;

    .line 23
    .line 24
    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 29
    .line 30
    .line 31
    move-result-object v6

    .line 32
    invoke-static {v6}, Lc2/a;->s(Landroid/content/res/Configuration;)LK/e;

    .line 33
    .line 34
    .line 35
    move-result-object v6

    .line 36
    iget-object v6, v6, LK/e;->a:LK/g;

    .line 37
    .line 38
    invoke-interface {v6}, LK/g;->get()Ljava/util/Locale;

    .line 39
    .line 40
    .line 41
    move-result-object v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 42
    goto :goto_0

    .line 43
    :catchall_0
    const/4 v6, 0x0

    .line 44
    :goto_0
    if-nez v6, :cond_0

    .line 45
    .line 46
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    :cond_0
    iget-object v7, p0, Lw3/n;->z:Ljava/text/SimpleDateFormat;

    .line 51
    .line 52
    if-eqz v7, :cond_1

    .line 53
    .line 54
    iget-object v7, p0, Lw3/n;->A:Ljava/util/Locale;

    .line 55
    .line 56
    invoke-virtual {v6, v7}, Ljava/util/Locale;->equals(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v7

    .line 60
    if-nez v7, :cond_2

    .line 61
    .line 62
    :cond_1
    iput-object v6, p0, Lw3/n;->A:Ljava/util/Locale;

    .line 63
    .line 64
    :try_start_1
    new-instance v7, Ljava/text/SimpleDateFormat;

    .line 65
    .line 66
    invoke-direct {v7, v0, v6}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 67
    .line 68
    .line 69
    iput-object v7, p0, Lw3/n;->z:Ljava/text/SimpleDateFormat;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :catchall_1
    move-exception v7

    .line 73
    invoke-virtual {v7}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    new-instance v7, Ljava/text/SimpleDateFormat;

    .line 77
    .line 78
    sget-object v8, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    .line 79
    .line 80
    invoke-direct {v7, v0, v8}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 81
    .line 82
    .line 83
    iput-object v7, p0, Lw3/n;->z:Ljava/text/SimpleDateFormat;

    .line 84
    .line 85
    :goto_1
    const/4 v0, -0x1

    .line 86
    iput v0, p0, Lw3/n;->B:I

    .line 87
    .line 88
    :cond_2
    iget v0, p0, Lw3/n;->B:I

    .line 89
    .line 90
    if-ne v4, v0, :cond_3

    .line 91
    .line 92
    iget v0, p0, Lw3/n;->C:I

    .line 93
    .line 94
    if-eq v5, v0, :cond_4

    .line 95
    .line 96
    :cond_3
    iput v4, p0, Lw3/n;->B:I

    .line 97
    .line 98
    iput v5, p0, Lw3/n;->C:I

    .line 99
    .line 100
    iget-object v0, p0, Lw3/n;->y:Ljava/util/Date;

    .line 101
    .line 102
    invoke-virtual {v0, v1, v2}, Ljava/util/Date;->setTime(J)V

    .line 103
    .line 104
    .line 105
    iget-object v1, p0, Lw3/n;->z:Ljava/text/SimpleDateFormat;

    .line 106
    .line 107
    invoke-virtual {v1, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    invoke-virtual {v0, v6}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    iput-object v0, p0, Lw3/n;->D:Ljava/lang/String;

    .line 116
    .line 117
    const/4 v0, 0x5

    .line 118
    invoke-virtual {v3, v0}, Ljava/util/Calendar;->get(I)I

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iput-object v0, p0, Lw3/n;->E:Ljava/lang/String;

    .line 127
    .line 128
    iget-object v0, p0, Lw3/n;->m:Landroid/graphics/Rect;

    .line 129
    .line 130
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 131
    .line 132
    .line 133
    iget v1, p0, Lw3/n;->l:F

    .line 134
    .line 135
    const/high16 v2, 0x40c00000    # 6.0f

    .line 136
    .line 137
    div-float/2addr v1, v2

    .line 138
    iget-object v2, p0, Lw3/n;->v:Landroid/graphics/Paint;

    .line 139
    .line 140
    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 141
    .line 142
    .line 143
    iget-object v3, p0, Lw3/n;->D:Ljava/lang/String;

    .line 144
    .line 145
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 146
    .line 147
    .line 148
    move-result v4

    .line 149
    const/4 v5, 0x0

    .line 150
    invoke-virtual {v2, v3, v5, v4, v0}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 154
    .line 155
    .line 156
    move-result v3

    .line 157
    if-lez v3, :cond_4

    .line 158
    .line 159
    iget v3, p0, Lw3/n;->k:F

    .line 160
    .line 161
    const v4, 0x3f666666    # 0.9f

    .line 162
    .line 163
    .line 164
    mul-float v3, v3, v4

    .line 165
    .line 166
    mul-float v3, v3, v1

    .line 167
    .line 168
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    int-to-float v0, v0

    .line 173
    div-float/2addr v3, v0

    .line 174
    invoke-static {v3, v1}, Ljava/lang/Math;->min(FF)F

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 179
    .line 180
    .line 181
    :cond_4
    return-void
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
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    :try_start_0
    sget v0, Lcom/anagh/openliquid/internal/ioslauncher/j;->e:I

    .line 2
    .line 3
    iget v1, p0, Lw3/n;->q:I

    .line 4
    .line 5
    if-eq v1, v0, :cond_0

    .line 6
    .line 7
    iput v0, p0, Lw3/n;->q:I

    .line 8
    .line 9
    iget v0, p0, Lw3/n;->k:F

    .line 10
    .line 11
    iget v1, p0, Lw3/n;->l:F

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/ioslauncher/j;->e(FF)Landroid/graphics/Path;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    iput-object v0, p0, Lw3/n;->o:Landroid/graphics/Path;

    .line 18
    .line 19
    iget-object v0, p0, Lw3/n;->r:Landroid/graphics/Matrix;

    .line 20
    .line 21
    iget v1, p0, Lw3/n;->k:F

    .line 22
    .line 23
    const/high16 v2, 0x40400000    # 3.0f

    .line 24
    .line 25
    sub-float v3, v1, v2

    .line 26
    .line 27
    div-float/2addr v3, v1

    .line 28
    const v1, 0x3c23d70a    # 0.01f

    .line 29
    .line 30
    .line 31
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    iget v4, p0, Lw3/n;->l:F

    .line 36
    .line 37
    sub-float v2, v4, v2

    .line 38
    .line 39
    div-float/2addr v2, v4

    .line 40
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iget v2, p0, Lw3/n;->k:F

    .line 45
    .line 46
    const/high16 v4, 0x3f000000    # 0.5f

    .line 47
    .line 48
    mul-float v2, v2, v4

    .line 49
    .line 50
    iget v5, p0, Lw3/n;->l:F

    .line 51
    .line 52
    mul-float v5, v5, v4

    .line 53
    .line 54
    invoke-virtual {v0, v3, v1, v2, v5}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lw3/n;->p:Landroid/graphics/Path;

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 60
    .line 61
    .line 62
    iget-object v0, p0, Lw3/n;->o:Landroid/graphics/Path;

    .line 63
    .line 64
    iget-object v1, p0, Lw3/n;->r:Landroid/graphics/Matrix;

    .line 65
    .line 66
    iget-object v2, p0, Lw3/n;->p:Landroid/graphics/Path;

    .line 67
    .line 68
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :catchall_0
    move-exception p1

    .line 73
    goto/16 :goto_5

    .line 74
    .line 75
    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    iget v1, p0, Lw3/n;->k:F

    .line 80
    .line 81
    const/high16 v2, 0x40000000    # 2.0f

    .line 82
    .line 83
    div-float/2addr v1, v2

    .line 84
    iget-boolean v2, p0, Lw3/n;->I:Z

    .line 85
    .line 86
    if-eqz v2, :cond_3

    .line 87
    .line 88
    iget-object v2, p0, Lw3/n;->J:Landroid/graphics/Paint;

    .line 89
    .line 90
    invoke-virtual {v2}, Landroid/graphics/Paint;->getAlpha()I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-lez v2, :cond_5

    .line 95
    .line 96
    iget v2, p0, Lw3/n;->k:F

    .line 97
    .line 98
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    iget v3, p0, Lw3/n;->l:F

    .line 103
    .line 104
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    invoke-static {v2, v3}, Lw3/M;->z(II)Lw3/K;

    .line 109
    .line 110
    .line 111
    move-result-object v2

    .line 112
    if-eqz v2, :cond_1

    .line 113
    .line 114
    iget-object v2, v2, Lw3/K;->a:Landroid/graphics/Path;

    .line 115
    .line 116
    goto :goto_1

    .line 117
    :cond_1
    const/4 v2, 0x0

    .line 118
    :goto_1
    if-eqz v2, :cond_2

    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_2
    iget-object v2, p0, Lw3/n;->o:Landroid/graphics/Path;

    .line 122
    .line 123
    :goto_2
    iget-object v3, p0, Lw3/n;->J:Landroid/graphics/Paint;

    .line 124
    .line 125
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 126
    .line 127
    .line 128
    goto :goto_4

    .line 129
    :cond_3
    iget-object v2, p0, Lw3/n;->o:Landroid/graphics/Path;

    .line 130
    .line 131
    iget-object v3, p0, Lw3/n;->u:Landroid/graphics/Paint;

    .line 132
    .line 133
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 134
    .line 135
    .line 136
    iget-boolean v2, p0, Lw3/n;->n:Z

    .line 137
    .line 138
    if-eqz v2, :cond_5

    .line 139
    .line 140
    iget-object v2, p0, Lw3/n;->p:Landroid/graphics/Path;

    .line 141
    .line 142
    iget-boolean v3, p0, Lw3/n;->H:Z

    .line 143
    .line 144
    if-eqz v3, :cond_4

    .line 145
    .line 146
    iget-object v3, p0, Lw3/n;->t:Landroid/graphics/Paint;

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_4
    iget-object v3, p0, Lw3/n;->s:Landroid/graphics/Paint;

    .line 150
    .line 151
    :goto_3
    invoke-virtual {p1, v2, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 152
    .line 153
    .line 154
    :cond_5
    :goto_4
    invoke-virtual {p0}, Lw3/n;->d()V

    .line 155
    .line 156
    .line 157
    iget-object v2, p0, Lw3/n;->E:Ljava/lang/String;

    .line 158
    .line 159
    iget v3, p0, Lw3/n;->l:F

    .line 160
    .line 161
    const v4, 0x3e19999a    # 0.15f

    .line 162
    .line 163
    .line 164
    mul-float v4, v4, v3

    .line 165
    .line 166
    sub-float/2addr v3, v4

    .line 167
    iget-object v4, p0, Lw3/n;->w:Landroid/graphics/Paint;

    .line 168
    .line 169
    invoke-virtual {p1, v2, v1, v3, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 170
    .line 171
    .line 172
    iget-object v2, p0, Lw3/n;->D:Ljava/lang/String;

    .line 173
    .line 174
    iget v3, p0, Lw3/n;->l:F

    .line 175
    .line 176
    const v4, 0x3e851eb8    # 0.26f

    .line 177
    .line 178
    .line 179
    mul-float v3, v3, v4

    .line 180
    .line 181
    iget-object v4, p0, Lw3/n;->v:Landroid/graphics/Paint;

    .line 182
    .line 183
    invoke-virtual {p1, v2, v1, v3, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 187
    .line 188
    .line 189
    return-void

    .line 190
    :goto_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    return-void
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
    iget-object v0, p0, Lw3/n;->u:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw3/n;->w:Landroid/graphics/Paint;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lw3/n;->v:Landroid/graphics/Paint;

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
    iget-object v0, p0, Lw3/n;->u:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lw3/n;->w:Landroid/graphics/Paint;

    .line 7
    .line 8
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lw3/n;->v:Landroid/graphics/Paint;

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
