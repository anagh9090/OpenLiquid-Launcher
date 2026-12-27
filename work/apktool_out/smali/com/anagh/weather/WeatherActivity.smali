.class public Lcom/anagh/weather/WeatherActivity;
.super Lcom/anagh/openliquid/activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# static fields
.field public static final synthetic g0:I


# instance fields
.field public K:Landroid/content/Context;

.field public L:Landroidx/viewpager/widget/ViewPager;

.field public M:Landroid/widget/ImageView;

.field public N:Lcom/anagh/weather/ConstraintWeatherLayout;

.field public O:Lcom/anagh/openliquid/internal/widget/IndicatorView;

.field public P:Ljava/util/ArrayList;

.field public Q:Lcom/anagh/weather/WeatherFragment;

.field public final R:Ljava/util/ArrayList;

.field public S:LY3/b;

.field public T:LY3/b;

.field public U:LY3/b;

.field public V:LZ3/b;

.field public W:Landroid/animation/ValueAnimator;

.field public final X:Ljava/util/ArrayList;

.field public Y:I

.field public Z:I

.field public final a0:[I

.field public final b0:[I

.field public final c0:[I

.field public final d0:[I

.field public final e0:Ljava/util/Random;

.field public f0:LF1/a;


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/activity/BaseActivity;-><init>()V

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
    iput-object v0, p0, Lcom/anagh/weather/WeatherActivity;->P:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    new-instance v0, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lcom/anagh/weather/WeatherActivity;->R:Ljava/util/ArrayList;

    .line 22
    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v0, p0, Lcom/anagh/weather/WeatherActivity;->X:Ljava/util/ArrayList;

    .line 29
    .line 30
    const v0, 0x7f08007b

    .line 31
    .line 32
    .line 33
    const v1, 0x7f080088

    .line 34
    .line 35
    .line 36
    const v2, 0x7f08007c

    .line 37
    .line 38
    .line 39
    const/16 v3, 0xe

    .line 40
    .line 41
    new-array v3, v3, [I

    .line 42
    .line 43
    fill-array-data v3, :array_0

    .line 44
    .line 45
    .line 46
    iput-object v3, p0, Lcom/anagh/weather/WeatherActivity;->a0:[I

    .line 47
    .line 48
    filled-new-array {v0, v1, v2}, [I

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    iput-object v0, p0, Lcom/anagh/weather/WeatherActivity;->b0:[I

    .line 53
    .line 54
    const/4 v0, 0x6

    .line 55
    new-array v1, v0, [I

    .line 56
    .line 57
    fill-array-data v1, :array_1

    .line 58
    .line 59
    .line 60
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->c0:[I

    .line 61
    .line 62
    new-array v0, v0, [I

    .line 63
    .line 64
    fill-array-data v0, :array_2

    .line 65
    .line 66
    .line 67
    iput-object v0, p0, Lcom/anagh/weather/WeatherActivity;->d0:[I

    .line 68
    .line 69
    new-instance v0, Ljava/util/Random;

    .line 70
    .line 71
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 72
    .line 73
    .line 74
    iput-object v0, p0, Lcom/anagh/weather/WeatherActivity;->e0:Ljava/util/Random;

    .line 75
    .line 76
    return-void

    .line 77
    :array_0
    .array-data 4
        0x7f08007b
        0x7f080081
        0x7f080082
        0x7f080083
        0x7f080084
        0x7f080085
        0x7f080086
        0x7f080087
        0x7f080088
        0x7f08007c
        0x7f08007d
        0x7f08007e
        0x7f08007f
        0x7f080080
    .end array-data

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
    :array_1
    .array-data 4
        0x7f080086
        0x7f080087
        0x7f08007d
        0x7f08007e
        0x7f08007f
        0x7f080080
    .end array-data

    :array_2
    .array-data 4
        0x7f08020a
        0x7f08020b
        0x7f08020c
        0x7f08020d
        0x7f08020e
        0x7f08020f
    .end array-data
.end method


# virtual methods
.method public final L(IZ[I)V
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p3

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    move/from16 v3, p1

    .line 7
    .line 8
    :goto_0
    if-ge v2, v3, :cond_2

    .line 9
    .line 10
    new-instance v4, Landroidx/constraintlayout/utils/widget/ImageFilterView;

    .line 11
    .line 12
    invoke-direct {v4, v0}, Landroidx/constraintlayout/utils/widget/ImageFilterView;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    invoke-static {}, Landroid/view/View;->generateViewId()I

    .line 16
    .line 17
    .line 18
    move-result v5

    .line 19
    invoke-virtual {v4, v5}, Landroid/view/View;->setId(I)V

    .line 20
    .line 21
    .line 22
    iget-object v6, v0, Lcom/anagh/weather/WeatherActivity;->e0:Ljava/util/Random;

    .line 23
    .line 24
    array-length v7, v1

    .line 25
    invoke-virtual {v6, v7}, Ljava/util/Random;->nextInt(I)I

    .line 26
    .line 27
    .line 28
    move-result v7

    .line 29
    aget v7, v1, v7

    .line 30
    .line 31
    invoke-virtual {v4, v7}, Landroidx/constraintlayout/utils/widget/ImageFilterView;->setImageResource(I)V

    .line 32
    .line 33
    .line 34
    if-eqz p2, :cond_0

    .line 35
    .line 36
    const v7, 0x3f19999a    # 0.6f

    .line 37
    .line 38
    .line 39
    invoke-virtual {v4, v7}, Landroid/view/View;->setAlpha(F)V

    .line 40
    .line 41
    .line 42
    const v8, 0x3f666666    # 0.9f

    .line 43
    .line 44
    .line 45
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/utils/widget/ImageFilterView;->setContrast(F)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v7}, Landroidx/constraintlayout/utils/widget/ImageFilterView;->setBrightness(F)V

    .line 49
    .line 50
    .line 51
    const/high16 v7, 0x3f800000    # 1.0f

    .line 52
    .line 53
    invoke-virtual {v4, v7}, Landroidx/constraintlayout/utils/widget/ImageFilterView;->setWarmth(F)V

    .line 54
    .line 55
    .line 56
    :cond_0
    new-instance v8, Landroid/view/animation/TranslateAnimation;

    .line 57
    .line 58
    invoke-virtual {v6}, Ljava/util/Random;->nextFloat()F

    .line 59
    .line 60
    .line 61
    move-result v7

    .line 62
    const v9, 0x3f4ccccd    # 0.8f

    .line 63
    .line 64
    .line 65
    sub-float/2addr v7, v9

    .line 66
    const/high16 v17, 0x40400000    # 3.0f

    .line 67
    .line 68
    div-float v14, v7, v17

    .line 69
    .line 70
    invoke-virtual {v6}, Ljava/util/Random;->nextFloat()F

    .line 71
    .line 72
    .line 73
    move-result v7

    .line 74
    sub-float/2addr v7, v9

    .line 75
    div-float v16, v7, v17

    .line 76
    .line 77
    const/4 v13, 0x2

    .line 78
    const/4 v15, 0x2

    .line 79
    const v7, 0x3f4ccccd    # 0.8f

    .line 80
    .line 81
    .line 82
    const/4 v9, 0x2

    .line 83
    const v10, 0x3f8ccccd    # 1.1f

    .line 84
    .line 85
    .line 86
    const/4 v11, 0x2

    .line 87
    const v12, -0x40733333    # -1.1f

    .line 88
    .line 89
    .line 90
    invoke-direct/range {v8 .. v16}, Landroid/view/animation/TranslateAnimation;-><init>(IFIFIFIF)V

    .line 91
    .line 92
    .line 93
    const/4 v9, 0x1

    .line 94
    invoke-virtual {v8, v9}, Landroid/view/animation/Animation;->setFillEnabled(Z)V

    .line 95
    .line 96
    .line 97
    invoke-virtual {v8, v9}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 98
    .line 99
    .line 100
    const-wide/16 v10, 0x1388

    .line 101
    .line 102
    int-to-long v12, v2

    .line 103
    mul-long v12, v12, v10

    .line 104
    .line 105
    invoke-virtual {v8, v12, v13}, Landroid/view/animation/Animation;->setStartOffset(J)V

    .line 106
    .line 107
    .line 108
    const/4 v10, 0x5

    .line 109
    invoke-virtual {v6, v10}, Ljava/util/Random;->nextInt(I)I

    .line 110
    .line 111
    .line 112
    move-result v11

    .line 113
    add-int/2addr v11, v9

    .line 114
    const v12, 0x8ca0

    .line 115
    .line 116
    .line 117
    mul-int v11, v11, v12

    .line 118
    .line 119
    int-to-long v13, v11

    .line 120
    invoke-virtual {v8, v13, v14}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 121
    .line 122
    .line 123
    new-instance v11, Landroid/view/animation/PathInterpolator;

    .line 124
    .line 125
    const v13, 0x3e19999a    # 0.15f

    .line 126
    .line 127
    .line 128
    const/high16 v14, 0x3f000000    # 0.5f

    .line 129
    .line 130
    invoke-direct {v11, v13, v14, v7, v14}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {v8, v11}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    .line 134
    .line 135
    .line 136
    const/4 v11, -0x1

    .line 137
    invoke-virtual {v8, v11}, Landroid/view/animation/Animation;->setRepeatCount(I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v6}, Ljava/util/Random;->nextBoolean()Z

    .line 141
    .line 142
    .line 143
    move-result v11

    .line 144
    if-eqz v11, :cond_1

    .line 145
    .line 146
    new-instance v18, Landroid/view/animation/TranslateAnimation;

    .line 147
    .line 148
    invoke-virtual {v6}, Ljava/util/Random;->nextFloat()F

    .line 149
    .line 150
    .line 151
    move-result v11

    .line 152
    sub-float/2addr v11, v7

    .line 153
    div-float v24, v11, v17

    .line 154
    .line 155
    invoke-virtual {v6}, Ljava/util/Random;->nextFloat()F

    .line 156
    .line 157
    .line 158
    move-result v11

    .line 159
    sub-float/2addr v11, v7

    .line 160
    div-float v26, v11, v17

    .line 161
    .line 162
    const/16 v23, 0x2

    .line 163
    .line 164
    const/16 v25, 0x2

    .line 165
    .line 166
    const/16 v19, 0x2

    .line 167
    .line 168
    const/16 v20, 0x0

    .line 169
    .line 170
    const/16 v21, 0x2

    .line 171
    .line 172
    const v22, -0x40733333    # -1.1f

    .line 173
    .line 174
    .line 175
    invoke-direct/range {v18 .. v26}, Landroid/view/animation/TranslateAnimation;-><init>(IFIFIFIF)V

    .line 176
    .line 177
    .line 178
    move-object/from16 v11, v18

    .line 179
    .line 180
    invoke-virtual {v6, v10}, Ljava/util/Random;->nextInt(I)I

    .line 181
    .line 182
    .line 183
    move-result v6

    .line 184
    add-int/2addr v6, v9

    .line 185
    mul-int v6, v6, v12

    .line 186
    .line 187
    int-to-long v9, v6

    .line 188
    invoke-virtual {v11, v9, v10}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 189
    .line 190
    .line 191
    new-instance v6, Landroid/view/animation/PathInterpolator;

    .line 192
    .line 193
    invoke-direct {v6, v13, v14, v7, v14}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v11, v6}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    .line 197
    .line 198
    .line 199
    new-instance v6, Lcom/anagh/weather/e;

    .line 200
    .line 201
    invoke-direct {v6, v4, v8}, Lcom/anagh/weather/e;-><init>(Landroidx/constraintlayout/utils/widget/ImageFilterView;Landroid/view/animation/TranslateAnimation;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v11, v6}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {v4, v11}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 208
    .line 209
    .line 210
    goto :goto_1

    .line 211
    :cond_1
    invoke-virtual {v4, v8}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 212
    .line 213
    .line 214
    :goto_1
    iget-object v6, v0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 215
    .line 216
    const/4 v12, 0x1

    .line 217
    invoke-virtual {v6, v4, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 218
    .line 219
    .line 220
    iget-object v4, v0, Lcom/anagh/weather/WeatherActivity;->R:Ljava/util/ArrayList;

    .line 221
    .line 222
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 223
    .line 224
    .line 225
    move-result-object v5

    .line 226
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 230
    .line 231
    .line 232
    add-int/lit8 v2, v2, 0x1

    .line 233
    .line 234
    goto/16 :goto_0

    .line 235
    .line 236
    :cond_2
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

.method public final M(I)V
    .locals 3

    .line 1
    const v0, 0x7f0a04cb

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, LY3/b;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->S:LY3/b;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, LY3/b;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LY3/b;-><init>(Lcom/anagh/weather/WeatherActivity;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->S:LY3/b;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/view/View;->setId(I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/anagh/weather/WeatherActivity;->S:LY3/b;

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->S:LY3/b;

    .line 39
    .line 40
    new-instance v1, LG0/n;

    .line 41
    .line 42
    const/16 v2, 0xc

    .line 43
    .line 44
    invoke-direct {v1, p1, v2, p0}, LG0/n;-><init>(IILjava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 48
    .line 49
    .line 50
    return-void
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

.method public final N(I)V
    .locals 3

    .line 1
    const v0, 0x7f0a04d2

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, LY3/b;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->T:LY3/b;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, LY3/b;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LY3/b;-><init>(Lcom/anagh/weather/WeatherActivity;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->T:LY3/b;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/view/View;->setId(I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/anagh/weather/WeatherActivity;->T:LY3/b;

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->T:LY3/b;

    .line 39
    .line 40
    new-instance v1, Lcom/anagh/weather/c;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    invoke-direct {v1, p0, p1, v2}, Lcom/anagh/weather/c;-><init>(Lcom/anagh/weather/WeatherActivity;II)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 47
    .line 48
    .line 49
    return-void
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

.method public final O(I)V
    .locals 3

    .line 1
    const v0, 0x7f0a04d4

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, LY3/b;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, LY3/b;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LY3/b;-><init>(Lcom/anagh/weather/WeatherActivity;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/view/View;->setId(I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 31
    .line 32
    iget-object v1, p0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 36
    .line 37
    .line 38
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 39
    .line 40
    new-instance v1, Lcom/anagh/weather/c;

    .line 41
    .line 42
    const/4 v2, 0x2

    .line 43
    invoke-direct {v1, p0, p1, v2}, Lcom/anagh/weather/c;-><init>(Lcom/anagh/weather/WeatherActivity;II)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 47
    .line 48
    .line 49
    return-void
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

.method public final P(I)V
    .locals 3

    .line 1
    const v0, 0x7f0a04d5

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, LZ3/b;

    .line 9
    .line 10
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->V:LZ3/b;

    .line 11
    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v1, LZ3/b;

    .line 21
    .line 22
    invoke-direct {v1, p0}, LZ3/b;-><init>(Lcom/anagh/weather/WeatherActivity;)V

    .line 23
    .line 24
    .line 25
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->V:LZ3/b;

    .line 26
    .line 27
    invoke-virtual {v1, v0}, Landroid/view/View;->setId(I)V

    .line 28
    .line 29
    .line 30
    :goto_0
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->V:LZ3/b;

    .line 31
    .line 32
    new-instance v1, Lcom/anagh/weather/c;

    .line 33
    .line 34
    const/4 v2, 0x1

    .line 35
    invoke-direct {v1, p0, p1, v2}, Lcom/anagh/weather/c;-><init>(Lcom/anagh/weather/WeatherActivity;II)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 42
    .line 43
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->V:LZ3/b;

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    invoke-virtual {p1, v0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 47
    .line 48
    .line 49
    return-void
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

.method public final R()V
    .locals 7

    .line 1
    const v0, 0x7f0a04d6

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    check-cast v1, La4/b;

    .line 9
    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 15
    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    new-instance v1, La4/b;

    .line 19
    .line 20
    invoke-direct {v1, p0}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Ljava/util/ArrayList;

    .line 24
    .line 25
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object v2, v1, La4/b;->k:Ljava/util/ArrayList;

    .line 29
    .line 30
    new-instance v2, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    iput-object v2, v1, La4/b;->k:Ljava/util/ArrayList;

    .line 36
    .line 37
    const/4 v2, 0x0

    .line 38
    :goto_0
    const/16 v3, 0x64

    .line 39
    .line 40
    if-ge v2, v3, :cond_1

    .line 41
    .line 42
    iget-object v3, v1, La4/b;->k:Ljava/util/ArrayList;

    .line 43
    .line 44
    new-instance v4, La4/a;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    invoke-direct {v4, v5, v6}, La4/a;-><init>(II)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    add-int/lit8 v2, v2, 0x1

    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_1
    invoke-virtual {v1, v0}, Landroid/view/View;->setId(I)V

    .line 64
    .line 65
    .line 66
    :goto_1
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 67
    .line 68
    const/4 v2, 0x1

    .line 69
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 70
    .line 71
    .line 72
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

.method public final S(F)V
    .locals 5

    .line 1
    new-instance v0, Landroidx/constraintlayout/utils/widget/ImageFilterView;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Landroidx/constraintlayout/utils/widget/ImageFilterView;-><init>(Landroid/content/Context;)V

    .line 4
    .line 5
    .line 6
    const v1, 0x7f0a04d8

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 10
    .line 11
    .line 12
    const v1, 0x7f0801ec

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/utils/widget/ImageFilterView;->setImageResource(I)V

    .line 16
    .line 17
    .line 18
    new-instance v1, Landroidx/constraintlayout/widget/d;

    .line 19
    .line 20
    iget v2, p0, Lcom/anagh/weather/WeatherActivity;->Y:I

    .line 21
    .line 22
    invoke-direct {v1, v2, v2}, Landroidx/constraintlayout/widget/d;-><init>(II)V

    .line 23
    .line 24
    .line 25
    iget-object v2, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-virtual {v2, v0, v3, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 29
    .line 30
    .line 31
    new-instance v2, Landroidx/constraintlayout/widget/p;

    .line 32
    .line 33
    invoke-direct {v2}, Landroidx/constraintlayout/widget/p;-><init>()V

    .line 34
    .line 35
    .line 36
    iget-object v3, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 37
    .line 38
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/widget/p;->e(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    const/4 v4, 0x3

    .line 46
    invoke-virtual {v2, v3, v4, v4}, Landroidx/constraintlayout/widget/p;->g(III)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/view/View;->getId()I

    .line 50
    .line 51
    .line 52
    move-result v3

    .line 53
    const/4 v4, 0x2

    .line 54
    invoke-virtual {v2, v3, v4, v4}, Landroidx/constraintlayout/widget/p;->g(III)V

    .line 55
    .line 56
    .line 57
    iget-object v3, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 58
    .line 59
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/widget/p;->b(Landroidx/constraintlayout/widget/ConstraintLayout;)V

    .line 60
    .line 61
    .line 62
    const/high16 v2, 0x3f000000    # 0.5f

    .line 63
    .line 64
    sub-float v3, v2, p1

    .line 65
    .line 66
    cmpg-float v2, p1, v2

    .line 67
    .line 68
    if-gtz v2, :cond_0

    .line 69
    .line 70
    goto :goto_0

    .line 71
    :cond_0
    const/high16 v2, 0x3f800000    # 1.0f

    .line 72
    .line 73
    sub-float p1, v2, p1

    .line 74
    .line 75
    :goto_0
    neg-float p1, p1

    .line 76
    iget v2, p0, Lcom/anagh/weather/WeatherActivity;->Y:I

    .line 77
    .line 78
    int-to-float v2, v2

    .line 79
    mul-float p1, p1, v2

    .line 80
    .line 81
    float-to-int p1, p1

    .line 82
    iput p1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 83
    .line 84
    mul-float v3, v3, v2

    .line 85
    .line 86
    float-to-int p1, v3

    .line 87
    iput p1, v1, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 88
    .line 89
    iget-object p1, p0, Lcom/anagh/weather/WeatherActivity;->K:Landroid/content/Context;

    .line 90
    .line 91
    const v1, 0x7f01002f

    .line 92
    .line 93
    .line 94
    invoke-static {p1, v1}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-virtual {v0, p1}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 99
    .line 100
    .line 101
    return-void
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final T(IZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->W:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/anagh/weather/WeatherActivity;->W:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    const/16 v1, 0x64

    .line 13
    .line 14
    filled-new-array {v0, v1}, [I

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    const-wide/16 v1, 0x1388

    .line 23
    .line 24
    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 25
    .line 26
    .line 27
    const/4 v1, -0x1

    .line 28
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 29
    .line 30
    .line 31
    new-instance v1, Landroid/view/animation/LinearInterpolator;

    .line 32
    .line 33
    invoke-direct {v1}, Landroid/view/animation/LinearInterpolator;-><init>()V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 37
    .line 38
    .line 39
    new-instance v1, Lcom/anagh/weather/d;

    .line 40
    .line 41
    invoke-direct {v1, p0, p1, p2}, Lcom/anagh/weather/d;-><init>(Lcom/anagh/weather/WeatherActivity;IZ)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 45
    .line 46
    .line 47
    iput-object v0, p0, Lcom/anagh/weather/WeatherActivity;->W:Landroid/animation/ValueAnimator;

    .line 48
    .line 49
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 50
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
.end method

.method public final U(Z)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_2

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->K:Landroid/content/Context;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    :goto_0
    new-instance v1, Landroidx/media/j;

    .line 24
    .line 25
    const/16 v2, 0x16

    .line 26
    .line 27
    invoke-direct {v1, v2}, Landroidx/media/j;-><init>(I)V

    .line 28
    .line 29
    .line 30
    new-instance v2, Lu1/d;

    .line 31
    .line 32
    invoke-direct {v2, v1}, Lu1/d;-><init>(Landroidx/media/j;)V

    .line 33
    .line 34
    .line 35
    const v1, 0x7f120031

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    new-instance v3, Lcom/anagh/weather/f;

    .line 43
    .line 44
    invoke-direct {v3, p0, p1}, Lcom/anagh/weather/f;-><init>(Lcom/anagh/weather/WeatherActivity;Z)V

    .line 45
    .line 46
    .line 47
    invoke-static {v0, v1, v2, v3}, LF1/a;->a(Landroid/content/Context;Ljava/lang/String;Lu1/d;LF1/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    .line 49
    .line 50
    return-void

    .line 51
    :catchall_0
    move-exception p1

    .line 52
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    :cond_2
    :goto_1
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
    .line 108
.end method

.method public final V()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->W:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 6
    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput-object v0, p0, Lcom/anagh/weather/WeatherActivity;->W:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->X:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/4 v2, 0x0

    .line 18
    if-nez v1, :cond_2

    .line 19
    .line 20
    new-instance v1, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    const/4 v4, 0x0

    .line 30
    :goto_0
    if-ge v4, v3, :cond_1

    .line 31
    .line 32
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    add-int/lit8 v4, v4, 0x1

    .line 37
    .line 38
    check-cast v5, Landroid/animation/ValueAnimator;

    .line 39
    .line 40
    invoke-virtual {v5}, Landroid/animation/ValueAnimator;->cancel()V

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 45
    .line 46
    .line 47
    :cond_2
    const v0, 0x7f0a01e8

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    check-cast v0, Landroid/widget/ImageView;

    .line 55
    .line 56
    if-eqz v0, :cond_3

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 63
    .line 64
    .line 65
    const/16 v1, 0x8

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 68
    .line 69
    .line 70
    :cond_3
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 71
    .line 72
    iget-object v1, p0, Lcom/anagh/weather/WeatherActivity;->R:Ljava/util/ArrayList;

    .line 73
    .line 74
    if-nez v0, :cond_4

    .line 75
    .line 76
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :cond_4
    const v0, 0x7f0a04d8

    .line 81
    .line 82
    .line 83
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    if-eqz v0, :cond_5

    .line 88
    .line 89
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 90
    .line 91
    .line 92
    iget-object v3, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 93
    .line 94
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 95
    .line 96
    .line 97
    :cond_5
    const v0, 0x7f0a04d2

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 107
    .line 108
    .line 109
    iget-object v3, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 110
    .line 111
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 112
    .line 113
    .line 114
    :cond_6
    const v0, 0x7f0a04cb

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    if-eqz v0, :cond_7

    .line 122
    .line 123
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 124
    .line 125
    .line 126
    iget-object v3, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 127
    .line 128
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 129
    .line 130
    .line 131
    :cond_7
    const v0, 0x7f0a04d4

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v0

    .line 138
    if-eqz v0, :cond_8

    .line 139
    .line 140
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 141
    .line 142
    .line 143
    iget-object v3, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 144
    .line 145
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 146
    .line 147
    .line 148
    :cond_8
    const v0, 0x7f0a04d5

    .line 149
    .line 150
    .line 151
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_9

    .line 156
    .line 157
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 158
    .line 159
    .line 160
    iget-object v3, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 161
    .line 162
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 163
    .line 164
    .line 165
    :cond_9
    const v0, 0x7f0a04d6

    .line 166
    .line 167
    .line 168
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    if-eqz v0, :cond_a

    .line 173
    .line 174
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 175
    .line 176
    .line 177
    iget-object v3, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 178
    .line 179
    invoke-virtual {v3, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 180
    .line 181
    .line 182
    :cond_a
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 183
    .line 184
    .line 185
    move-result v0

    .line 186
    :cond_b
    :goto_1
    if-ge v2, v0, :cond_c

    .line 187
    .line 188
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 189
    .line 190
    .line 191
    move-result-object v3

    .line 192
    add-int/lit8 v2, v2, 0x1

    .line 193
    .line 194
    check-cast v3, Ljava/lang/Integer;

    .line 195
    .line 196
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 197
    .line 198
    .line 199
    move-result v3

    .line 200
    invoke-virtual {p0, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 201
    .line 202
    .line 203
    move-result-object v3

    .line 204
    if-eqz v3, :cond_b

    .line 205
    .line 206
    invoke-virtual {v3}, Landroid/view/View;->clearAnimation()V

    .line 207
    .line 208
    .line 209
    iget-object v4, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 210
    .line 211
    invoke-virtual {v4, v3}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 212
    .line 213
    .line 214
    goto :goto_1

    .line 215
    :cond_c
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 216
    .line 217
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 221
    .line 222
    .line 223
    return-void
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

.method public final W(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 10
    .line 11
    const v1, 0x7f080207

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Lcom/anagh/weather/ConstraintWeatherLayout;->setBackground(I)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 18
    .line 19
    invoke-virtual {v0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setLevel(I)Z

    .line 24
    .line 25
    .line 26
    return-void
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

.method public final X()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->f0:LF1/a;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    :try_start_0
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->f0:LF1/a;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/app/Activity;->isDestroyed()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-nez v0, :cond_1

    .line 26
    .line 27
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->f0:LF1/a;

    .line 28
    .line 29
    invoke-virtual {v0, p0}, LF1/a;->c(Landroid/app/Activity;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    :cond_1
    return-void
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
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/FragmentActivity;->onActivityResult(IILandroid/content/Intent;)V

    .line 2
    .line 3
    .line 4
    const/16 p3, 0x21

    .line 5
    .line 6
    if-ne p1, p3, :cond_0

    .line 7
    .line 8
    const/4 p1, -0x1

    .line 9
    if-ne p2, p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/anagh/weather/WeatherActivity;->Q:Lcom/anagh/weather/WeatherFragment;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/anagh/weather/WeatherFragment;->i0()V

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

.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const v0, 0x7f0a0107

    .line 6
    .line 7
    .line 8
    if-ne p1, v0, :cond_0

    .line 9
    .line 10
    new-instance p1, Landroid/content/Intent;

    .line 11
    .line 12
    const-class v0, Lcom/anagh/weather/WeatherCitiesActivity;

    .line 13
    .line 14
    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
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

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/anagh/weather/WeatherActivity;->K:Landroid/content/Context;

    .line 9
    .line 10
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 11
    .line 12
    invoke-direct {v0, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    new-instance v1, Ljava/lang/Thread;

    .line 16
    .line 17
    new-instance v2, LB3/t;

    .line 18
    .line 19
    const/16 v3, 0x14

    .line 20
    .line 21
    invoke-direct {v2, v3, p1, v0}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    const-string p1, "WeatherAdsInit"

    .line 25
    .line 26
    invoke-direct {v1, v2, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    .line 30
    .line 31
    .line 32
    const p1, 0x7f0d002c

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    new-instance v0, Landroid/graphics/Point;

    .line 47
    .line 48
    invoke-direct {v0}, Landroid/graphics/Point;-><init>()V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p1, v0}, Landroid/view/Display;->getRealSize(Landroid/graphics/Point;)V

    .line 52
    .line 53
    .line 54
    iget p1, v0, Landroid/graphics/Point;->x:I

    .line 55
    .line 56
    iput p1, p0, Lcom/anagh/weather/WeatherActivity;->Y:I

    .line 57
    .line 58
    iget p1, v0, Landroid/graphics/Point;->y:I

    .line 59
    .line 60
    iput p1, p0, Lcom/anagh/weather/WeatherActivity;->Z:I

    .line 61
    .line 62
    const p1, 0x7f0a04c6

    .line 63
    .line 64
    .line 65
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    check-cast p1, Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 70
    .line 71
    iput-object p1, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 72
    .line 73
    const p1, 0x7f0a0106

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    check-cast p1, Landroidx/viewpager/widget/ViewPager;

    .line 81
    .line 82
    iput-object p1, p0, Lcom/anagh/weather/WeatherActivity;->L:Landroidx/viewpager/widget/ViewPager;

    .line 83
    .line 84
    const p1, 0x7f0a0107

    .line 85
    .line 86
    .line 87
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Landroid/widget/ImageView;

    .line 92
    .line 93
    iput-object p1, p0, Lcom/anagh/weather/WeatherActivity;->M:Landroid/widget/ImageView;

    .line 94
    .line 95
    const p1, 0x7f0a0230

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object p1

    .line 102
    check-cast p1, Lcom/anagh/openliquid/internal/widget/IndicatorView;

    .line 103
    .line 104
    iput-object p1, p0, Lcom/anagh/weather/WeatherActivity;->O:Lcom/anagh/openliquid/internal/widget/IndicatorView;

    .line 105
    .line 106
    iget-object p1, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 107
    .line 108
    const/4 v0, 0x0

    .line 109
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/activity/BaseActivity;->H(Landroid/view/View;Z)V

    .line 110
    .line 111
    .line 112
    new-instance p1, Lcom/anagh/weather/WeatherFragment;

    .line 113
    .line 114
    invoke-direct {p1}, Lcom/anagh/weather/WeatherFragment;-><init>()V

    .line 115
    .line 116
    .line 117
    iput-object p1, p0, Lcom/anagh/weather/WeatherActivity;->Q:Lcom/anagh/weather/WeatherFragment;

    .line 118
    .line 119
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->P:Ljava/util/ArrayList;

    .line 120
    .line 121
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 122
    .line 123
    .line 124
    new-instance p1, LX3/f;

    .line 125
    .line 126
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentActivity;->B()Landroidx/fragment/app/B;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    iget-object v1, p0, Lcom/anagh/weather/WeatherActivity;->P:Ljava/util/ArrayList;

    .line 131
    .line 132
    invoke-direct {p1, v0}, Landroidx/fragment/app/F;-><init>(Landroidx/fragment/app/B;)V

    .line 133
    .line 134
    .line 135
    iput-object v1, p1, LX3/f;->g:Ljava/util/ArrayList;

    .line 136
    .line 137
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->L:Landroidx/viewpager/widget/ViewPager;

    .line 138
    .line 139
    invoke-virtual {v0, p1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(LE0/a;)V

    .line 140
    .line 141
    .line 142
    iget-object p1, p0, Lcom/anagh/weather/WeatherActivity;->L:Landroidx/viewpager/widget/ViewPager;

    .line 143
    .line 144
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->P:Ljava/util/ArrayList;

    .line 145
    .line 146
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    invoke-virtual {p1, v0}, Landroidx/viewpager/widget/ViewPager;->setOffscreenPageLimit(I)V

    .line 151
    .line 152
    .line 153
    iget-object p1, p0, Lcom/anagh/weather/WeatherActivity;->O:Lcom/anagh/openliquid/internal/widget/IndicatorView;

    .line 154
    .line 155
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->L:Landroidx/viewpager/widget/ViewPager;

    .line 156
    .line 157
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/widget/IndicatorView;->setUpWithViewPager(Landroidx/viewpager/widget/ViewPager;)V

    .line 158
    .line 159
    .line 160
    iget-object p1, p0, Lcom/anagh/weather/WeatherActivity;->M:Landroid/widget/ImageView;

    .line 161
    .line 162
    invoke-virtual {p1, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 163
    .line 164
    .line 165
    iget-object p1, p0, Lcom/anagh/weather/WeatherActivity;->R:Ljava/util/ArrayList;

    .line 166
    .line 167
    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    .line 168
    .line 169
    .line 170
    return-void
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

.method public final onDestroy()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->f0:LF1/a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0, v1}, LF1/a;->b(Lu1/p;)V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->f0:LF1/a;

    .line 10
    .line 11
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherActivity;->V()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    goto :goto_0

    .line 15
    :catchall_0
    nop

    .line 16
    :goto_0
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->S:LY3/b;

    .line 17
    .line 18
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->T:LY3/b;

    .line 19
    .line 20
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->U:LY3/b;

    .line 21
    .line 22
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->V:LZ3/b;

    .line 23
    .line 24
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->Q:Lcom/anagh/weather/WeatherFragment;

    .line 25
    .line 26
    iget-object v0, p0, Lcom/anagh/weather/WeatherActivity;->L:Landroidx/viewpager/widget/ViewPager;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Landroidx/viewpager/widget/ViewPager;->setAdapter(LE0/a;)V

    .line 31
    .line 32
    .line 33
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->L:Landroidx/viewpager/widget/ViewPager;

    .line 34
    .line 35
    :cond_1
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->O:Lcom/anagh/openliquid/internal/widget/IndicatorView;

    .line 36
    .line 37
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->N:Lcom/anagh/weather/ConstraintWeatherLayout;

    .line 38
    .line 39
    iput-object v1, p0, Lcom/anagh/weather/WeatherActivity;->P:Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    .line 42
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
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroidx/fragment/app/FragmentActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x44

    .line 5
    .line 6
    if-ne p1, v0, :cond_2

    .line 7
    .line 8
    const p1, 0x7f120293

    .line 9
    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    :try_start_0
    new-instance v1, Ljava/util/HashMap;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 15
    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    const/4 v3, 0x0

    .line 19
    :goto_0
    array-length v4, p2

    .line 20
    if-ge v3, v4, :cond_0

    .line 21
    .line 22
    aget-object v4, p2, v3

    .line 23
    .line 24
    aget v5, p3, v3

    .line 25
    .line 26
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 27
    .line 28
    .line 29
    move-result-object v5

    .line 30
    invoke-virtual {v1, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    add-int/lit8 v3, v3, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object p2

    .line 40
    const-string p3, "android.permission.ACCESS_FINE_LOCATION"

    .line 41
    .line 42
    invoke-virtual {v1, p3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    invoke-virtual {p2, p3}, Ljava/lang/Integer;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_1

    .line 51
    .line 52
    iget-object p2, p0, Lcom/anagh/weather/WeatherActivity;->Q:Lcom/anagh/weather/WeatherFragment;

    .line 53
    .line 54
    if-eqz p2, :cond_2

    .line 55
    .line 56
    invoke-virtual {p2}, Lcom/anagh/weather/WeatherFragment;->i0()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p2}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :catchall_0
    invoke-static {p0, p1, v0}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 73
    .line 74
    .line 75
    :cond_2
    return-void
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

.method public final onStart()V
    .locals 0

    .line 1
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onStart()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/weather/WeatherActivity;->X()V

    .line 5
    .line 6
    .line 7
    return-void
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
