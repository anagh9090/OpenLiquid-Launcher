.class public final Lcom/google/android/gms/internal/ads/Ud;
.super Ljava/lang/Thread;
.source "SourceFile"

# interfaces
.implements Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;


# static fields
.field public static final L:[F


# instance fields
.field public A:I

.field public B:I

.field public final C:Ljava/nio/FloatBuffer;

.field public final D:Ljava/util/concurrent/CountDownLatch;

.field public final E:Ljava/lang/Object;

.field public F:Ljavax/microedition/khronos/egl/EGL10;

.field public G:Ljavax/microedition/khronos/egl/EGLDisplay;

.field public H:Ljavax/microedition/khronos/egl/EGLContext;

.field public I:Ljavax/microedition/khronos/egl/EGLSurface;

.field public volatile J:Z

.field public volatile K:Z

.field public final k:Lcom/google/android/gms/internal/ads/Td;

.field public final l:[F

.field public final m:[F

.field public final n:[F

.field public final o:[F

.field public final p:[F

.field public final q:[F

.field public final r:[F

.field public s:F

.field public t:F

.field public u:F

.field public v:I

.field public w:I

.field public x:Landroid/graphics/SurfaceTexture;

.field public y:Landroid/graphics/SurfaceTexture;

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0xc

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, Lcom/google/android/gms/internal/ads/Ud;->L:[F

    return-void

    :array_0
    .array-data 4
        -0x40800000    # -1.0f
        -0x40800000    # -1.0f
        -0x40800000    # -1.0f
        0x3f800000    # 1.0f
        -0x40800000    # -1.0f
        -0x40800000    # -1.0f
        -0x40800000    # -1.0f
        0x3f800000    # 1.0f
        -0x40800000    # -1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        -0x40800000    # -1.0f
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    const-string v0, "SphericalVideoProcessor"

    .line 2
    .line 3
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/16 v0, 0x30

    .line 7
    .line 8
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->asFloatBuffer()Ljava/nio/FloatBuffer;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->C:Ljava/nio/FloatBuffer;

    .line 25
    .line 26
    sget-object v1, Lcom/google/android/gms/internal/ads/Ud;->L:[F

    .line 27
    .line 28
    invoke-virtual {v0, v1}, Ljava/nio/FloatBuffer;->put([F)Ljava/nio/FloatBuffer;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    const/4 v1, 0x0

    .line 33
    invoke-virtual {v0, v1}, Ljava/nio/FloatBuffer;->position(I)Ljava/nio/Buffer;

    .line 34
    .line 35
    .line 36
    const/16 v0, 0x9

    .line 37
    .line 38
    new-array v1, v0, [F

    .line 39
    .line 40
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->l:[F

    .line 41
    .line 42
    new-array v1, v0, [F

    .line 43
    .line 44
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->m:[F

    .line 45
    .line 46
    new-array v1, v0, [F

    .line 47
    .line 48
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->n:[F

    .line 49
    .line 50
    new-array v1, v0, [F

    .line 51
    .line 52
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->o:[F

    .line 53
    .line 54
    new-array v1, v0, [F

    .line 55
    .line 56
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->p:[F

    .line 57
    .line 58
    new-array v1, v0, [F

    .line 59
    .line 60
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->q:[F

    .line 61
    .line 62
    new-array v0, v0, [F

    .line 63
    .line 64
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->r:[F

    .line 65
    .line 66
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 67
    .line 68
    iput v0, p0, Lcom/google/android/gms/internal/ads/Ud;->s:F

    .line 69
    .line 70
    new-instance v0, Lcom/google/android/gms/internal/ads/Td;

    .line 71
    .line 72
    invoke-direct {v0, p1}, Lcom/google/android/gms/internal/ads/Td;-><init>(Landroid/content/Context;)V

    .line 73
    .line 74
    .line 75
    iput-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->k:Lcom/google/android/gms/internal/ads/Td;

    .line 76
    .line 77
    iput-object p0, v0, Lcom/google/android/gms/internal/ads/Td;->h:Lcom/google/android/gms/internal/ads/Ud;

    .line 78
    .line 79
    new-instance p1, Ljava/util/concurrent/CountDownLatch;

    .line 80
    .line 81
    const/4 v0, 0x1

    .line 82
    invoke-direct {p1, v0}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 83
    .line 84
    .line 85
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Ud;->D:Ljava/util/concurrent/CountDownLatch;

    .line 86
    .line 87
    new-instance p1, Ljava/lang/Object;

    .line 88
    .line 89
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 90
    .line 91
    .line 92
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 93
    .line 94
    return-void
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

.method public static final f([F[F[F)V
    .locals 19

    .line 1
    const/4 v0, 0x0

    .line 2
    aget v1, p1, v0

    .line 3
    .line 4
    aget v2, p2, v0

    .line 5
    .line 6
    mul-float v1, v1, v2

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    aget v3, p1, v2

    .line 10
    .line 11
    const/4 v4, 0x3

    .line 12
    aget v5, p2, v4

    .line 13
    .line 14
    mul-float v6, v3, v5

    .line 15
    .line 16
    const/4 v7, 0x2

    .line 17
    aget v8, p1, v7

    .line 18
    .line 19
    const/4 v9, 0x6

    .line 20
    aget v10, p2, v9

    .line 21
    .line 22
    mul-float v11, v8, v10

    .line 23
    .line 24
    add-float/2addr v1, v6

    .line 25
    add-float/2addr v1, v11

    .line 26
    aput v1, p0, v0

    .line 27
    .line 28
    aget v1, p1, v0

    .line 29
    .line 30
    aget v6, p2, v2

    .line 31
    .line 32
    mul-float v6, v6, v1

    .line 33
    .line 34
    const/4 v11, 0x4

    .line 35
    aget v12, p2, v11

    .line 36
    .line 37
    mul-float v3, v3, v12

    .line 38
    .line 39
    const/4 v13, 0x7

    .line 40
    aget v14, p2, v13

    .line 41
    .line 42
    mul-float v15, v8, v14

    .line 43
    .line 44
    add-float/2addr v6, v3

    .line 45
    add-float/2addr v6, v15

    .line 46
    aput v6, p0, v2

    .line 47
    .line 48
    aget v3, p2, v7

    .line 49
    .line 50
    mul-float v1, v1, v3

    .line 51
    .line 52
    aget v3, p1, v2

    .line 53
    .line 54
    const/4 v6, 0x5

    .line 55
    aget v15, p2, v6

    .line 56
    .line 57
    mul-float v3, v3, v15

    .line 58
    .line 59
    const/16 v16, 0x8

    .line 60
    .line 61
    aget v17, p2, v16

    .line 62
    .line 63
    mul-float v8, v8, v17

    .line 64
    .line 65
    add-float/2addr v1, v3

    .line 66
    add-float/2addr v1, v8

    .line 67
    aput v1, p0, v7

    .line 68
    .line 69
    aget v1, p1, v4

    .line 70
    .line 71
    aget v0, p2, v0

    .line 72
    .line 73
    mul-float v1, v1, v0

    .line 74
    .line 75
    aget v3, p1, v11

    .line 76
    .line 77
    mul-float v5, v5, v3

    .line 78
    .line 79
    aget v8, p1, v6

    .line 80
    .line 81
    mul-float v18, v8, v10

    .line 82
    .line 83
    add-float/2addr v1, v5

    .line 84
    add-float v1, v1, v18

    .line 85
    .line 86
    aput v1, p0, v4

    .line 87
    .line 88
    aget v1, p1, v4

    .line 89
    .line 90
    aget v2, p2, v2

    .line 91
    .line 92
    mul-float v5, v1, v2

    .line 93
    .line 94
    mul-float v3, v3, v12

    .line 95
    .line 96
    mul-float v12, v8, v14

    .line 97
    .line 98
    add-float/2addr v5, v3

    .line 99
    add-float/2addr v5, v12

    .line 100
    aput v5, p0, v11

    .line 101
    .line 102
    aget v3, p2, v7

    .line 103
    .line 104
    mul-float v1, v1, v3

    .line 105
    .line 106
    aget v5, p1, v11

    .line 107
    .line 108
    mul-float v5, v5, v15

    .line 109
    .line 110
    mul-float v8, v8, v17

    .line 111
    .line 112
    add-float/2addr v1, v5

    .line 113
    add-float/2addr v1, v8

    .line 114
    aput v1, p0, v6

    .line 115
    .line 116
    aget v1, p1, v9

    .line 117
    .line 118
    mul-float v1, v1, v0

    .line 119
    .line 120
    aget v0, p1, v13

    .line 121
    .line 122
    aget v4, p2, v4

    .line 123
    .line 124
    mul-float v4, v4, v0

    .line 125
    .line 126
    aget v5, p1, v16

    .line 127
    .line 128
    mul-float v10, v10, v5

    .line 129
    .line 130
    add-float/2addr v1, v4

    .line 131
    add-float/2addr v1, v10

    .line 132
    aput v1, p0, v9

    .line 133
    .line 134
    aget v1, p1, v9

    .line 135
    .line 136
    mul-float v2, v2, v1

    .line 137
    .line 138
    aget v4, p2, v11

    .line 139
    .line 140
    mul-float v0, v0, v4

    .line 141
    .line 142
    add-float/2addr v0, v2

    .line 143
    mul-float v14, v14, v5

    .line 144
    .line 145
    add-float/2addr v14, v0

    .line 146
    aput v14, p0, v13

    .line 147
    .line 148
    mul-float v1, v1, v3

    .line 149
    .line 150
    aget v0, p1, v13

    .line 151
    .line 152
    aget v2, p2, v6

    .line 153
    .line 154
    mul-float v0, v0, v2

    .line 155
    .line 156
    mul-float v5, v5, v17

    .line 157
    .line 158
    add-float/2addr v1, v0

    .line 159
    add-float/2addr v1, v5

    .line 160
    aput v1, p0, v16

    .line 161
    .line 162
    return-void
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

.method public static final g(F[F)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    .line 4
    aput v1, p1, v0

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    const/4 v1, 0x0

    .line 8
    aput v1, p1, v0

    .line 9
    .line 10
    const/4 v0, 0x2

    .line 11
    aput v1, p1, v0

    .line 12
    .line 13
    const/4 v0, 0x3

    .line 14
    aput v1, p1, v0

    .line 15
    .line 16
    float-to-double v2, p0

    .line 17
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 18
    .line 19
    .line 20
    move-result-wide v4

    .line 21
    double-to-float p0, v4

    .line 22
    const/4 v0, 0x4

    .line 23
    aput p0, p1, v0

    .line 24
    .line 25
    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    .line 26
    .line 27
    .line 28
    move-result-wide v4

    .line 29
    neg-double v4, v4

    .line 30
    double-to-float p0, v4

    .line 31
    const/4 v0, 0x5

    .line 32
    aput p0, p1, v0

    .line 33
    .line 34
    const/4 p0, 0x6

    .line 35
    aput v1, p1, p0

    .line 36
    .line 37
    invoke-static {v2, v3}, Ljava/lang/Math;->sin(D)D

    .line 38
    .line 39
    .line 40
    move-result-wide v0

    .line 41
    double-to-float p0, v0

    .line 42
    const/4 v0, 0x7

    .line 43
    aput p0, p1, v0

    .line 44
    .line 45
    invoke-static {v2, v3}, Ljava/lang/Math;->cos(D)D

    .line 46
    .line 47
    .line 48
    move-result-wide v0

    .line 49
    double-to-float p0, v0

    .line 50
    const/16 v0, 0x8

    .line 51
    .line 52
    aput p0, p1, v0

    .line 53
    .line 54
    return-void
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

.method public static final h(F[F)V
    .locals 5

    .line 1
    float-to-double v0, p0

    .line 2
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 3
    .line 4
    .line 5
    move-result-wide v2

    .line 6
    double-to-float p0, v2

    .line 7
    const/4 v2, 0x0

    .line 8
    aput p0, p1, v2

    .line 9
    .line 10
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 11
    .line 12
    .line 13
    move-result-wide v2

    .line 14
    neg-double v2, v2

    .line 15
    double-to-float p0, v2

    .line 16
    const/4 v2, 0x1

    .line 17
    aput p0, p1, v2

    .line 18
    .line 19
    const/4 p0, 0x2

    .line 20
    const/4 v2, 0x0

    .line 21
    aput v2, p1, p0

    .line 22
    .line 23
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 24
    .line 25
    .line 26
    move-result-wide v3

    .line 27
    double-to-float p0, v3

    .line 28
    const/4 v3, 0x3

    .line 29
    aput p0, p1, v3

    .line 30
    .line 31
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 32
    .line 33
    .line 34
    move-result-wide v0

    .line 35
    double-to-float p0, v0

    .line 36
    const/4 v0, 0x4

    .line 37
    aput p0, p1, v0

    .line 38
    .line 39
    const/4 p0, 0x5

    .line 40
    aput v2, p1, p0

    .line 41
    .line 42
    const/4 p0, 0x6

    .line 43
    aput v2, p1, p0

    .line 44
    .line 45
    const/4 p0, 0x7

    .line 46
    aput v2, p1, p0

    .line 47
    .line 48
    const/16 p0, 0x8

    .line 49
    .line 50
    const/high16 v0, 0x3f800000    # 1.0f

    .line 51
    .line 52
    aput v0, p1, p0

    .line 53
    .line 54
    return-void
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

.method public static final i(ILjava/lang/String;)I
    .locals 2

    .line 1
    invoke-static {p0}, Landroid/opengl/GLES20;->glCreateShader(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 6
    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-static {p0, p1}, Landroid/opengl/GLES20;->glShaderSource(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 14
    .line 15
    .line 16
    invoke-static {p0}, Landroid/opengl/GLES20;->glCompileShader(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x1

    .line 23
    new-array p1, p1, [I

    .line 24
    .line 25
    const v0, 0x8b81

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x0

    .line 29
    invoke-static {p0, v0, p1, v1}, Landroid/opengl/GLES20;->glGetShaderiv(II[II)V

    .line 30
    .line 31
    .line 32
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 33
    .line 34
    .line 35
    aget p1, p1, v1

    .line 36
    .line 37
    if-nez p1, :cond_0

    .line 38
    .line 39
    invoke-static {p0}, Landroid/opengl/GLES20;->glGetShaderInfoLog(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    invoke-static {p0}, Landroid/opengl/GLES20;->glDeleteShader(I)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 46
    .line 47
    .line 48
    return v1

    .line 49
    :cond_0
    return p0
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
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 7
    .line 8
    .line 9
    monitor-exit v0

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception v1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    throw v1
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

.method public final b(II)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iput p1, p0, Lcom/google/android/gms/internal/ads/Ud;->w:I

    .line 5
    .line 6
    iput p2, p0, Lcom/google/android/gms/internal/ads/Ud;->v:I

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    iput-boolean p1, p0, Lcom/google/android/gms/internal/ads/Ud;->J:Z

    .line 10
    .line 11
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Object;->notifyAll()V

    .line 14
    .line 15
    .line 16
    monitor-exit v0

    .line 17
    return-void

    .line 18
    :catchall_0
    move-exception p1

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    throw p1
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

.method public final c()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, Lcom/google/android/gms/internal/ads/Ud;->K:Z

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->y:Landroid/graphics/SurfaceTexture;

    .line 9
    .line 10
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Object;->notifyAll()V

    .line 13
    .line 14
    .line 15
    monitor-exit v0

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v1

    .line 18
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v1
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

.method public final d(FF)V
    .locals 3

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/Ud;->w:I

    iget v1, p0, Lcom/google/android/gms/internal/ads/Ud;->v:I

    if-gt v0, v1, :cond_0

    move v0, v1

    :cond_0
    iget v1, p0, Lcom/google/android/gms/internal/ads/Ud;->t:F

    const v2, 0x3fdf66f3

    mul-float p1, p1, v2

    int-to-float v0, v0

    div-float/2addr p1, v0

    sub-float/2addr v1, p1

    iput v1, p0, Lcom/google/android/gms/internal/ads/Ud;->t:F

    iget p1, p0, Lcom/google/android/gms/internal/ads/Ud;->u:F

    mul-float p2, p2, v2

    div-float/2addr p2, v0

    sub-float/2addr p1, p2

    iput p1, p0, Lcom/google/android/gms/internal/ads/Ud;->u:F

    const p2, -0x4036f025

    cmpg-float v0, p1, p2

    if-gez v0, :cond_1

    iput p2, p0, Lcom/google/android/gms/internal/ads/Ud;->u:F

    const p1, -0x4036f025

    :cond_1
    const p2, 0x3fc90fdb

    cmpl-float p1, p1, p2

    if-lez p1, :cond_2

    iput p2, p0, Lcom/google/android/gms/internal/ads/Ud;->u:F

    :cond_2
    return-void
.end method

.method public final e()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->I:Ljavax/microedition/khronos/egl/EGLSurface;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    sget-object v2, Ljavax/microedition/khronos/egl/EGL10;->EGL_NO_SURFACE:Ljavax/microedition/khronos/egl/EGLSurface;

    .line 7
    .line 8
    if-eq v0, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 11
    .line 12
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 13
    .line 14
    sget-object v4, Ljavax/microedition/khronos/egl/EGL10;->EGL_NO_CONTEXT:Ljavax/microedition/khronos/egl/EGLContext;

    .line 15
    .line 16
    invoke-interface {v0, v3, v2, v2, v4}, Ljavax/microedition/khronos/egl/EGL10;->eglMakeCurrent(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLSurface;Ljavax/microedition/khronos/egl/EGLSurface;Ljavax/microedition/khronos/egl/EGLContext;)Z

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 20
    .line 21
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 22
    .line 23
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Ud;->I:Ljavax/microedition/khronos/egl/EGLSurface;

    .line 24
    .line 25
    invoke-interface {v0, v2, v3}, Ljavax/microedition/khronos/egl/EGL10;->eglDestroySurface(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLSurface;)Z

    .line 26
    .line 27
    .line 28
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->I:Ljavax/microedition/khronos/egl/EGLSurface;

    .line 29
    .line 30
    :cond_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->H:Ljavax/microedition/khronos/egl/EGLContext;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 35
    .line 36
    iget-object v3, p0, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 37
    .line 38
    invoke-interface {v2, v3, v0}, Ljavax/microedition/khronos/egl/EGL10;->eglDestroyContext(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLContext;)Z

    .line 39
    .line 40
    .line 41
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->H:Ljavax/microedition/khronos/egl/EGLContext;

    .line 42
    .line 43
    :cond_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 44
    .line 45
    if-eqz v0, :cond_2

    .line 46
    .line 47
    iget-object v2, p0, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 48
    .line 49
    invoke-interface {v2, v0}, Ljavax/microedition/khronos/egl/EGL10;->eglTerminate(Ljavax/microedition/khronos/egl/EGLDisplay;)Z

    .line 50
    .line 51
    .line 52
    iput-object v1, p0, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 53
    .line 54
    :cond_2
    return-void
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

.method public final onFrameAvailable(Landroid/graphics/SurfaceTexture;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/google/android/gms/internal/ads/Ud;->B:I

    .line 2
    .line 3
    add-int/lit8 p1, p1, 0x1

    .line 4
    .line 5
    iput p1, p0, Lcom/google/android/gms/internal/ads/Ud;->B:I

    .line 6
    .line 7
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter p1

    .line 10
    :try_start_0
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 13
    .line 14
    .line 15
    monitor-exit p1

    .line 16
    return-void

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    throw v0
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

.method public final run()V
    .locals 19

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/16 v0, 0xb

    .line 4
    .line 5
    const/16 v2, 0x3038

    .line 6
    .line 7
    const/4 v3, 0x4

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x2

    .line 10
    const/4 v6, 0x3

    .line 11
    const/4 v7, 0x0

    .line 12
    const/16 v8, 0x8

    .line 13
    .line 14
    const/4 v9, 0x0

    .line 15
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/Ud;->y:Landroid/graphics/SurfaceTexture;

    .line 16
    .line 17
    if-eqz v10, :cond_1b

    .line 18
    .line 19
    invoke-static {}, Ljavax/microedition/khronos/egl/EGLContext;->getEGL()Ljavax/microedition/khronos/egl/EGL;

    .line 20
    .line 21
    .line 22
    move-result-object v10

    .line 23
    check-cast v10, Ljavax/microedition/khronos/egl/EGL10;

    .line 24
    .line 25
    iput-object v10, v1, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 26
    .line 27
    sget-object v11, Ljavax/microedition/khronos/egl/EGL10;->EGL_DEFAULT_DISPLAY:Ljava/lang/Object;

    .line 28
    .line 29
    invoke-interface {v10, v11}, Ljavax/microedition/khronos/egl/EGL10;->eglGetDisplay(Ljava/lang/Object;)Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 30
    .line 31
    .line 32
    move-result-object v10

    .line 33
    iput-object v10, v1, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 34
    .line 35
    sget-object v11, Ljavax/microedition/khronos/egl/EGL10;->EGL_NO_DISPLAY:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 36
    .line 37
    const/4 v12, 0x0

    .line 38
    if-ne v10, v11, :cond_1

    .line 39
    .line 40
    :cond_0
    :goto_0
    const/4 v2, 0x0

    .line 41
    goto/16 :goto_2

    .line 42
    .line 43
    :cond_1
    new-array v11, v5, [I

    .line 44
    .line 45
    iget-object v13, v1, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 46
    .line 47
    invoke-interface {v13, v10, v11}, Ljavax/microedition/khronos/egl/EGL10;->eglInitialize(Ljavax/microedition/khronos/egl/EGLDisplay;[I)Z

    .line 48
    .line 49
    .line 50
    move-result v10

    .line 51
    if-nez v10, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    new-array v10, v4, [I

    .line 55
    .line 56
    new-array v11, v4, [Ljavax/microedition/khronos/egl/EGLConfig;

    .line 57
    .line 58
    new-array v15, v0, [I

    .line 59
    .line 60
    fill-array-data v15, :array_0

    .line 61
    .line 62
    .line 63
    iget-object v13, v1, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 64
    .line 65
    iget-object v14, v1, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 66
    .line 67
    const/16 v17, 0x1

    .line 68
    .line 69
    move-object/from16 v18, v10

    .line 70
    .line 71
    move-object/from16 v16, v11

    .line 72
    .line 73
    invoke-interface/range {v13 .. v18}, Ljavax/microedition/khronos/egl/EGL10;->eglChooseConfig(Ljavax/microedition/khronos/egl/EGLDisplay;[I[Ljavax/microedition/khronos/egl/EGLConfig;I[I)Z

    .line 74
    .line 75
    .line 76
    move-result v10

    .line 77
    if-nez v10, :cond_4

    .line 78
    .line 79
    :cond_3
    move-object v10, v12

    .line 80
    goto :goto_1

    .line 81
    :cond_4
    aget v10, v18, v7

    .line 82
    .line 83
    if-lez v10, :cond_3

    .line 84
    .line 85
    aget-object v10, v16, v7

    .line 86
    .line 87
    :goto_1
    if-nez v10, :cond_5

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_5
    const/16 v11, 0x3098

    .line 91
    .line 92
    filled-new-array {v11, v5, v2}, [I

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iget-object v11, v1, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 97
    .line 98
    iget-object v13, v1, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 99
    .line 100
    sget-object v14, Ljavax/microedition/khronos/egl/EGL10;->EGL_NO_CONTEXT:Ljavax/microedition/khronos/egl/EGLContext;

    .line 101
    .line 102
    invoke-interface {v11, v13, v10, v14, v2}, Ljavax/microedition/khronos/egl/EGL10;->eglCreateContext(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLConfig;Ljavax/microedition/khronos/egl/EGLContext;[I)Ljavax/microedition/khronos/egl/EGLContext;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->H:Ljavax/microedition/khronos/egl/EGLContext;

    .line 107
    .line 108
    if-eqz v2, :cond_0

    .line 109
    .line 110
    if-ne v2, v14, :cond_6

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_6
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 114
    .line 115
    iget-object v11, v1, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 116
    .line 117
    iget-object v13, v1, Lcom/google/android/gms/internal/ads/Ud;->y:Landroid/graphics/SurfaceTexture;

    .line 118
    .line 119
    invoke-interface {v2, v11, v10, v13, v12}, Ljavax/microedition/khronos/egl/EGL10;->eglCreateWindowSurface(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLConfig;Ljava/lang/Object;[I)Ljavax/microedition/khronos/egl/EGLSurface;

    .line 120
    .line 121
    .line 122
    move-result-object v2

    .line 123
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->I:Ljavax/microedition/khronos/egl/EGLSurface;

    .line 124
    .line 125
    if-eqz v2, :cond_0

    .line 126
    .line 127
    sget-object v10, Ljavax/microedition/khronos/egl/EGL10;->EGL_NO_SURFACE:Ljavax/microedition/khronos/egl/EGLSurface;

    .line 128
    .line 129
    if-ne v2, v10, :cond_7

    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_7
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 133
    .line 134
    iget-object v11, v1, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 135
    .line 136
    iget-object v13, v1, Lcom/google/android/gms/internal/ads/Ud;->H:Ljavax/microedition/khronos/egl/EGLContext;

    .line 137
    .line 138
    invoke-interface {v10, v11, v2, v2, v13}, Ljavax/microedition/khronos/egl/EGL10;->eglMakeCurrent(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLSurface;Ljavax/microedition/khronos/egl/EGLSurface;Ljavax/microedition/khronos/egl/EGLContext;)Z

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-nez v2, :cond_8

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_8
    const/4 v2, 0x1

    .line 146
    :goto_2
    sget-object v10, Lcom/google/android/gms/internal/ads/u7;->a1:Lcom/google/android/gms/internal/ads/r7;

    .line 147
    .line 148
    sget-object v11, LB1/r;->d:LB1/r;

    .line 149
    .line 150
    iget-object v13, v11, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 151
    .line 152
    invoke-virtual {v13, v10}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v13

    .line 156
    check-cast v13, Ljava/lang/String;

    .line 157
    .line 158
    invoke-virtual {v10}, Lcom/google/android/gms/internal/ads/r7;->h()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v14

    .line 162
    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v13

    .line 166
    if-nez v13, :cond_9

    .line 167
    .line 168
    iget-object v13, v11, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 169
    .line 170
    invoke-virtual {v13, v10}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 171
    .line 172
    .line 173
    move-result-object v10

    .line 174
    check-cast v10, Ljava/lang/String;

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_9
    const-string v10, "attribute highp vec3 aPosition;varying vec3 pos;void main() {  gl_Position = vec4(aPosition, 1.0);  pos = aPosition;}"

    .line 178
    .line 179
    :goto_3
    const v13, 0x8b31

    .line 180
    .line 181
    .line 182
    invoke-static {v13, v10}, Lcom/google/android/gms/internal/ads/Ud;->i(ILjava/lang/String;)I

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    if-nez v10, :cond_a

    .line 187
    .line 188
    :goto_4
    const/4 v13, 0x0

    .line 189
    goto :goto_6

    .line 190
    :cond_a
    sget-object v13, Lcom/google/android/gms/internal/ads/u7;->b1:Lcom/google/android/gms/internal/ads/r7;

    .line 191
    .line 192
    iget-object v14, v11, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 193
    .line 194
    invoke-virtual {v14, v13}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 195
    .line 196
    .line 197
    move-result-object v14

    .line 198
    check-cast v14, Ljava/lang/String;

    .line 199
    .line 200
    invoke-virtual {v13}, Lcom/google/android/gms/internal/ads/r7;->h()Ljava/lang/Object;

    .line 201
    .line 202
    .line 203
    move-result-object v15

    .line 204
    invoke-virtual {v14, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result v14

    .line 208
    if-nez v14, :cond_b

    .line 209
    .line 210
    iget-object v11, v11, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 211
    .line 212
    invoke-virtual {v11, v13}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 213
    .line 214
    .line 215
    move-result-object v11

    .line 216
    check-cast v11, Ljava/lang/String;

    .line 217
    .line 218
    goto :goto_5

    .line 219
    :cond_b
    const-string v11, "#extension GL_OES_EGL_image_external : require\n#define INV_PI 0.3183\nprecision highp float;varying vec3 pos;uniform samplerExternalOES uSplr;uniform mat3 uVMat;uniform float uFOVx;uniform float uFOVy;void main() {  vec3 ray = vec3(pos.x * tan(uFOVx), pos.y * tan(uFOVy), -1);  ray = (uVMat * ray).xyz;  ray = normalize(ray);  vec2 texCrd = vec2(    0.5 + atan(ray.x, - ray.z) * INV_PI * 0.5, acos(ray.y) * INV_PI);  gl_FragColor = vec4(texture2D(uSplr, texCrd).xyz, 1.0);}"

    .line 220
    .line 221
    :goto_5
    const v13, 0x8b30

    .line 222
    .line 223
    .line 224
    invoke-static {v13, v11}, Lcom/google/android/gms/internal/ads/Ud;->i(ILjava/lang/String;)I

    .line 225
    .line 226
    .line 227
    move-result v11

    .line 228
    if-nez v11, :cond_c

    .line 229
    .line 230
    goto :goto_4

    .line 231
    :cond_c
    invoke-static {}, Landroid/opengl/GLES20;->glCreateProgram()I

    .line 232
    .line 233
    .line 234
    move-result v13

    .line 235
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 236
    .line 237
    .line 238
    if-eqz v13, :cond_e

    .line 239
    .line 240
    invoke-static {v13, v10}, Landroid/opengl/GLES20;->glAttachShader(II)V

    .line 241
    .line 242
    .line 243
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 244
    .line 245
    .line 246
    invoke-static {v13, v11}, Landroid/opengl/GLES20;->glAttachShader(II)V

    .line 247
    .line 248
    .line 249
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 250
    .line 251
    .line 252
    invoke-static {v13}, Landroid/opengl/GLES20;->glLinkProgram(I)V

    .line 253
    .line 254
    .line 255
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 256
    .line 257
    .line 258
    new-array v10, v4, [I

    .line 259
    .line 260
    const v11, 0x8b82

    .line 261
    .line 262
    .line 263
    invoke-static {v13, v11, v10, v7}, Landroid/opengl/GLES20;->glGetProgramiv(II[II)V

    .line 264
    .line 265
    .line 266
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 267
    .line 268
    .line 269
    aget v10, v10, v7

    .line 270
    .line 271
    if-eq v10, v4, :cond_d

    .line 272
    .line 273
    invoke-static {v13}, Landroid/opengl/GLES20;->glGetProgramInfoLog(I)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    invoke-static {v13}, Landroid/opengl/GLES20;->glDeleteProgram(I)V

    .line 277
    .line 278
    .line 279
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 280
    .line 281
    .line 282
    goto :goto_4

    .line 283
    :cond_d
    invoke-static {v13}, Landroid/opengl/GLES20;->glValidateProgram(I)V

    .line 284
    .line 285
    .line 286
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 287
    .line 288
    .line 289
    :cond_e
    :goto_6
    iput v13, v1, Lcom/google/android/gms/internal/ads/Ud;->z:I

    .line 290
    .line 291
    invoke-static {v13}, Landroid/opengl/GLES20;->glUseProgram(I)V

    .line 292
    .line 293
    .line 294
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 295
    .line 296
    .line 297
    iget v10, v1, Lcom/google/android/gms/internal/ads/Ud;->z:I

    .line 298
    .line 299
    const-string v11, "aPosition"

    .line 300
    .line 301
    invoke-static {v10, v11}, Landroid/opengl/GLES20;->glGetAttribLocation(ILjava/lang/String;)I

    .line 302
    .line 303
    .line 304
    move-result v13

    .line 305
    iget-object v10, v1, Lcom/google/android/gms/internal/ads/Ud;->C:Ljava/nio/FloatBuffer;

    .line 306
    .line 307
    const/16 v15, 0x1406

    .line 308
    .line 309
    const/16 v16, 0x0

    .line 310
    .line 311
    const/4 v14, 0x3

    .line 312
    const/16 v17, 0xc

    .line 313
    .line 314
    move-object/from16 v18, v10

    .line 315
    .line 316
    invoke-static/range {v13 .. v18}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    .line 317
    .line 318
    .line 319
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 320
    .line 321
    .line 322
    invoke-static {v13}, Landroid/opengl/GLES20;->glEnableVertexAttribArray(I)V

    .line 323
    .line 324
    .line 325
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 326
    .line 327
    .line 328
    new-array v10, v4, [I

    .line 329
    .line 330
    invoke-static {v4, v10, v7}, Landroid/opengl/GLES20;->glGenTextures(I[II)V

    .line 331
    .line 332
    .line 333
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 334
    .line 335
    .line 336
    aget v10, v10, v7

    .line 337
    .line 338
    const v11, 0x8d65

    .line 339
    .line 340
    .line 341
    invoke-static {v11, v10}, Landroid/opengl/GLES20;->glBindTexture(II)V

    .line 342
    .line 343
    .line 344
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 345
    .line 346
    .line 347
    const/16 v13, 0x2800

    .line 348
    .line 349
    const/16 v14, 0x2601

    .line 350
    .line 351
    invoke-static {v11, v13, v14}, Landroid/opengl/GLES20;->glTexParameteri(III)V

    .line 352
    .line 353
    .line 354
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 355
    .line 356
    .line 357
    const/16 v13, 0x2801

    .line 358
    .line 359
    invoke-static {v11, v13, v14}, Landroid/opengl/GLES20;->glTexParameteri(III)V

    .line 360
    .line 361
    .line 362
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 363
    .line 364
    .line 365
    const/16 v13, 0x2802

    .line 366
    .line 367
    const v14, 0x812f

    .line 368
    .line 369
    .line 370
    invoke-static {v11, v13, v14}, Landroid/opengl/GLES20;->glTexParameteri(III)V

    .line 371
    .line 372
    .line 373
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 374
    .line 375
    .line 376
    const/16 v13, 0x2803

    .line 377
    .line 378
    invoke-static {v11, v13, v14}, Landroid/opengl/GLES20;->glTexParameteri(III)V

    .line 379
    .line 380
    .line 381
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 382
    .line 383
    .line 384
    iget v11, v1, Lcom/google/android/gms/internal/ads/Ud;->z:I

    .line 385
    .line 386
    const-string v13, "uVMat"

    .line 387
    .line 388
    invoke-static {v11, v13}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    .line 389
    .line 390
    .line 391
    move-result v11

    .line 392
    iput v11, v1, Lcom/google/android/gms/internal/ads/Ud;->A:I

    .line 393
    .line 394
    const/16 v13, 0x9

    .line 395
    .line 396
    new-array v13, v13, [F

    .line 397
    .line 398
    fill-array-data v13, :array_1

    .line 399
    .line 400
    .line 401
    invoke-static {v11, v4, v7, v13, v7}, Landroid/opengl/GLES20;->glUniformMatrix3fv(IIZ[FI)V

    .line 402
    .line 403
    .line 404
    iget v11, v1, Lcom/google/android/gms/internal/ads/Ud;->z:I

    .line 405
    .line 406
    if-eqz v2, :cond_1a

    .line 407
    .line 408
    if-nez v11, :cond_f

    .line 409
    .line 410
    goto/16 :goto_11

    .line 411
    .line 412
    :cond_f
    new-instance v2, Landroid/graphics/SurfaceTexture;

    .line 413
    .line 414
    invoke-direct {v2, v10}, Landroid/graphics/SurfaceTexture;-><init>(I)V

    .line 415
    .line 416
    .line 417
    iput-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->x:Landroid/graphics/SurfaceTexture;

    .line 418
    .line 419
    invoke-virtual {v2, v1}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V

    .line 420
    .line 421
    .line 422
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->D:Ljava/util/concurrent/CountDownLatch;

    .line 423
    .line 424
    invoke-virtual {v2}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 425
    .line 426
    .line 427
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->k:Lcom/google/android/gms/internal/ads/Td;

    .line 428
    .line 429
    iget-object v10, v2, Lcom/google/android/gms/internal/ads/Td;->g:Lcom/google/android/gms/internal/ads/Xs;

    .line 430
    .line 431
    if-eqz v10, :cond_10

    .line 432
    .line 433
    goto :goto_7

    .line 434
    :cond_10
    iget-object v10, v2, Lcom/google/android/gms/internal/ads/Td;->a:Landroid/hardware/SensorManager;

    .line 435
    .line 436
    invoke-virtual {v10, v0}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    .line 437
    .line 438
    .line 439
    move-result-object v0

    .line 440
    if-nez v0, :cond_11

    .line 441
    .line 442
    const-string v0, "No Sensor of TYPE_ROTATION_VECTOR"

    .line 443
    .line 444
    invoke-static {v0}, LE1/k;->e(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    goto :goto_7

    .line 448
    :cond_11
    new-instance v11, Landroid/os/HandlerThread;

    .line 449
    .line 450
    const-string v13, "OrientationMonitor"

    .line 451
    .line 452
    invoke-direct {v11, v13}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 453
    .line 454
    .line 455
    invoke-virtual {v11}, Ljava/lang/Thread;->start()V

    .line 456
    .line 457
    .line 458
    new-instance v13, Lcom/google/android/gms/internal/ads/Xs;

    .line 459
    .line 460
    invoke-virtual {v11}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 461
    .line 462
    .line 463
    move-result-object v11

    .line 464
    invoke-direct {v13, v11, v7}, Lcom/google/android/gms/internal/ads/Xs;-><init>(Landroid/os/Looper;I)V

    .line 465
    .line 466
    .line 467
    iput-object v13, v2, Lcom/google/android/gms/internal/ads/Td;->g:Lcom/google/android/gms/internal/ads/Xs;

    .line 468
    .line 469
    invoke-virtual {v10, v2, v0, v7, v13}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;ILandroid/os/Handler;)Z

    .line 470
    .line 471
    .line 472
    move-result v0

    .line 473
    if-nez v0, :cond_12

    .line 474
    .line 475
    const-string v0, "SensorManager.registerListener failed."

    .line 476
    .line 477
    invoke-static {v0}, LE1/k;->e(Ljava/lang/String;)V

    .line 478
    .line 479
    .line 480
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Td;->b()V

    .line 481
    .line 482
    .line 483
    :cond_12
    :goto_7
    :try_start_0
    iput-boolean v4, v1, Lcom/google/android/gms/internal/ads/Ud;->J:Z

    .line 484
    .line 485
    :goto_8
    iget-boolean v0, v1, Lcom/google/android/gms/internal/ads/Ud;->K:Z

    .line 486
    .line 487
    if-eqz v0, :cond_13

    .line 488
    .line 489
    goto/16 :goto_f

    .line 490
    .line 491
    :cond_13
    :goto_9
    iget v0, v1, Lcom/google/android/gms/internal/ads/Ud;->B:I

    .line 492
    .line 493
    if-lez v0, :cond_14

    .line 494
    .line 495
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->x:Landroid/graphics/SurfaceTexture;

    .line 496
    .line 497
    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->updateTexImage()V

    .line 498
    .line 499
    .line 500
    iget v0, v1, Lcom/google/android/gms/internal/ads/Ud;->B:I

    .line 501
    .line 502
    add-int/lit8 v0, v0, -0x1

    .line 503
    .line 504
    iput v0, v1, Lcom/google/android/gms/internal/ads/Ud;->B:I

    .line 505
    .line 506
    goto :goto_9

    .line 507
    :catchall_0
    move-exception v0

    .line 508
    goto/16 :goto_e

    .line 509
    .line 510
    :cond_14
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->k:Lcom/google/android/gms/internal/ads/Td;

    .line 511
    .line 512
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->l:[F

    .line 513
    .line 514
    invoke-virtual {v0, v2}, Lcom/google/android/gms/internal/ads/Td;->c([F)Z

    .line 515
    .line 516
    .line 517
    move-result v0

    .line 518
    const v2, -0x4036f025

    .line 519
    .line 520
    .line 521
    const/4 v10, 0x5

    .line 522
    if-eqz v0, :cond_16

    .line 523
    .line 524
    iget v0, v1, Lcom/google/android/gms/internal/ads/Ud;->s:F

    .line 525
    .line 526
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 527
    .line 528
    .line 529
    move-result v0

    .line 530
    if-eqz v0, :cond_15

    .line 531
    .line 532
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->l:[F

    .line 533
    .line 534
    new-array v11, v6, [F

    .line 535
    .line 536
    fill-array-data v11, :array_2

    .line 537
    .line 538
    .line 539
    aget v13, v0, v7

    .line 540
    .line 541
    aget v14, v11, v7

    .line 542
    .line 543
    mul-float v13, v13, v14

    .line 544
    .line 545
    aget v15, v0, v4

    .line 546
    .line 547
    aget v11, v11, v4

    .line 548
    .line 549
    mul-float v15, v15, v11

    .line 550
    .line 551
    add-float/2addr v13, v15

    .line 552
    aget v15, v0, v5

    .line 553
    .line 554
    mul-float v15, v15, v9

    .line 555
    .line 556
    add-float/2addr v15, v13

    .line 557
    aget v13, v0, v6

    .line 558
    .line 559
    mul-float v13, v13, v14

    .line 560
    .line 561
    aget v16, v0, v3

    .line 562
    .line 563
    mul-float v16, v16, v11

    .line 564
    .line 565
    add-float v13, v13, v16

    .line 566
    .line 567
    aget v16, v0, v10

    .line 568
    .line 569
    mul-float v16, v16, v9

    .line 570
    .line 571
    add-float v16, v16, v13

    .line 572
    .line 573
    const/4 v13, 0x6

    .line 574
    aget v13, v0, v13

    .line 575
    .line 576
    mul-float v13, v13, v14

    .line 577
    .line 578
    const/4 v14, 0x7

    .line 579
    aget v14, v0, v14

    .line 580
    .line 581
    mul-float v14, v14, v11

    .line 582
    .line 583
    add-float/2addr v13, v14

    .line 584
    aget v0, v0, v8

    .line 585
    .line 586
    mul-float v0, v0, v9

    .line 587
    .line 588
    add-float/2addr v0, v13

    .line 589
    new-array v11, v6, [F

    .line 590
    .line 591
    aput v15, v11, v7

    .line 592
    .line 593
    aput v16, v11, v4

    .line 594
    .line 595
    aput v0, v11, v5

    .line 596
    .line 597
    aget v0, v11, v4

    .line 598
    .line 599
    float-to-double v13, v0

    .line 600
    aget v0, v11, v7

    .line 601
    .line 602
    float-to-double v5, v0

    .line 603
    invoke-static {v13, v14, v5, v6}, Ljava/lang/Math;->atan2(DD)D

    .line 604
    .line 605
    .line 606
    move-result-wide v5

    .line 607
    double-to-float v0, v5

    .line 608
    add-float/2addr v0, v2

    .line 609
    neg-float v0, v0

    .line 610
    iput v0, v1, Lcom/google/android/gms/internal/ads/Ud;->s:F

    .line 611
    .line 612
    :cond_15
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->q:[F

    .line 613
    .line 614
    iget v2, v1, Lcom/google/android/gms/internal/ads/Ud;->s:F

    .line 615
    .line 616
    iget v5, v1, Lcom/google/android/gms/internal/ads/Ud;->t:F

    .line 617
    .line 618
    add-float/2addr v2, v5

    .line 619
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/ads/Ud;->h(F[F)V

    .line 620
    .line 621
    .line 622
    goto :goto_a

    .line 623
    :cond_16
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->l:[F

    .line 624
    .line 625
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/ads/Ud;->g(F[F)V

    .line 626
    .line 627
    .line 628
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->q:[F

    .line 629
    .line 630
    iget v2, v1, Lcom/google/android/gms/internal/ads/Ud;->t:F

    .line 631
    .line 632
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/ads/Ud;->h(F[F)V

    .line 633
    .line 634
    .line 635
    :goto_a
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->m:[F

    .line 636
    .line 637
    const v2, 0x3fc90fdb

    .line 638
    .line 639
    .line 640
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/ads/Ud;->g(F[F)V

    .line 641
    .line 642
    .line 643
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->n:[F

    .line 644
    .line 645
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->q:[F

    .line 646
    .line 647
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/Ud;->m:[F

    .line 648
    .line 649
    invoke-static {v0, v2, v5}, Lcom/google/android/gms/internal/ads/Ud;->f([F[F[F)V

    .line 650
    .line 651
    .line 652
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->o:[F

    .line 653
    .line 654
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->l:[F

    .line 655
    .line 656
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/Ud;->n:[F

    .line 657
    .line 658
    invoke-static {v0, v2, v5}, Lcom/google/android/gms/internal/ads/Ud;->f([F[F[F)V

    .line 659
    .line 660
    .line 661
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->p:[F

    .line 662
    .line 663
    iget v2, v1, Lcom/google/android/gms/internal/ads/Ud;->u:F

    .line 664
    .line 665
    invoke-static {v2, v0}, Lcom/google/android/gms/internal/ads/Ud;->g(F[F)V

    .line 666
    .line 667
    .line 668
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->r:[F

    .line 669
    .line 670
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->p:[F

    .line 671
    .line 672
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/Ud;->o:[F

    .line 673
    .line 674
    invoke-static {v0, v2, v5}, Lcom/google/android/gms/internal/ads/Ud;->f([F[F[F)V

    .line 675
    .line 676
    .line 677
    iget v0, v1, Lcom/google/android/gms/internal/ads/Ud;->A:I

    .line 678
    .line 679
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->r:[F

    .line 680
    .line 681
    invoke-static {v0, v4, v7, v2, v7}, Landroid/opengl/GLES20;->glUniformMatrix3fv(IIZ[FI)V

    .line 682
    .line 683
    .line 684
    invoke-static {v10, v7, v3}, Landroid/opengl/GLES20;->glDrawArrays(III)V

    .line 685
    .line 686
    .line 687
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 688
    .line 689
    .line 690
    invoke-static {}, Landroid/opengl/GLES20;->glFinish()V

    .line 691
    .line 692
    .line 693
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 694
    .line 695
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->G:Ljavax/microedition/khronos/egl/EGLDisplay;

    .line 696
    .line 697
    iget-object v5, v1, Lcom/google/android/gms/internal/ads/Ud;->I:Ljavax/microedition/khronos/egl/EGLSurface;

    .line 698
    .line 699
    invoke-interface {v0, v2, v5}, Ljavax/microedition/khronos/egl/EGL10;->eglSwapBuffers(Ljavax/microedition/khronos/egl/EGLDisplay;Ljavax/microedition/khronos/egl/EGLSurface;)Z

    .line 700
    .line 701
    .line 702
    iget-boolean v0, v1, Lcom/google/android/gms/internal/ads/Ud;->J:Z

    .line 703
    .line 704
    if-eqz v0, :cond_18

    .line 705
    .line 706
    iget v0, v1, Lcom/google/android/gms/internal/ads/Ud;->w:I

    .line 707
    .line 708
    iget v2, v1, Lcom/google/android/gms/internal/ads/Ud;->v:I

    .line 709
    .line 710
    invoke-static {v7, v7, v0, v2}, Landroid/opengl/GLES20;->glViewport(IIII)V

    .line 711
    .line 712
    .line 713
    invoke-static {}, Landroid/opengl/GLES20;->glGetError()I

    .line 714
    .line 715
    .line 716
    iget v0, v1, Lcom/google/android/gms/internal/ads/Ud;->z:I

    .line 717
    .line 718
    const-string v2, "uFOVx"

    .line 719
    .line 720
    invoke-static {v0, v2}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    .line 721
    .line 722
    .line 723
    move-result v0

    .line 724
    iget v2, v1, Lcom/google/android/gms/internal/ads/Ud;->z:I

    .line 725
    .line 726
    const-string v5, "uFOVy"

    .line 727
    .line 728
    invoke-static {v2, v5}, Landroid/opengl/GLES20;->glGetUniformLocation(ILjava/lang/String;)I

    .line 729
    .line 730
    .line 731
    move-result v2

    .line 732
    iget v5, v1, Lcom/google/android/gms/internal/ads/Ud;->w:I

    .line 733
    .line 734
    iget v6, v1, Lcom/google/android/gms/internal/ads/Ud;->v:I

    .line 735
    .line 736
    const v10, 0x3f5f66f3

    .line 737
    .line 738
    .line 739
    if-le v5, v6, :cond_17

    .line 740
    .line 741
    invoke-static {v0, v10}, Landroid/opengl/GLES20;->glUniform1f(IF)V

    .line 742
    .line 743
    .line 744
    iget v0, v1, Lcom/google/android/gms/internal/ads/Ud;->v:I

    .line 745
    .line 746
    int-to-float v0, v0

    .line 747
    mul-float v0, v0, v10

    .line 748
    .line 749
    iget v5, v1, Lcom/google/android/gms/internal/ads/Ud;->w:I

    .line 750
    .line 751
    int-to-float v5, v5

    .line 752
    div-float/2addr v0, v5

    .line 753
    invoke-static {v2, v0}, Landroid/opengl/GLES20;->glUniform1f(IF)V

    .line 754
    .line 755
    .line 756
    goto :goto_b

    .line 757
    :cond_17
    int-to-float v5, v5

    .line 758
    mul-float v5, v5, v10

    .line 759
    .line 760
    int-to-float v6, v6

    .line 761
    div-float/2addr v5, v6

    .line 762
    invoke-static {v0, v5}, Landroid/opengl/GLES20;->glUniform1f(IF)V

    .line 763
    .line 764
    .line 765
    invoke-static {v2, v10}, Landroid/opengl/GLES20;->glUniform1f(IF)V

    .line 766
    .line 767
    .line 768
    :goto_b
    iput-boolean v7, v1, Lcom/google/android/gms/internal/ads/Ud;->J:Z
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 769
    .line 770
    :cond_18
    :try_start_1
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 771
    .line 772
    monitor-enter v2
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 773
    :try_start_2
    iget-boolean v0, v1, Lcom/google/android/gms/internal/ads/Ud;->K:Z

    .line 774
    .line 775
    if-nez v0, :cond_19

    .line 776
    .line 777
    iget-boolean v0, v1, Lcom/google/android/gms/internal/ads/Ud;->J:Z

    .line 778
    .line 779
    if-nez v0, :cond_19

    .line 780
    .line 781
    iget v0, v1, Lcom/google/android/gms/internal/ads/Ud;->B:I

    .line 782
    .line 783
    if-nez v0, :cond_19

    .line 784
    .line 785
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->E:Ljava/lang/Object;

    .line 786
    .line 787
    invoke-virtual {v0}, Ljava/lang/Object;->wait()V

    .line 788
    .line 789
    .line 790
    goto :goto_c

    .line 791
    :catchall_1
    move-exception v0

    .line 792
    goto :goto_d

    .line 793
    :cond_19
    :goto_c
    monitor-exit v2

    .line 794
    :catch_0
    const/4 v5, 0x2

    .line 795
    const/4 v6, 0x3

    .line 796
    goto/16 :goto_8

    .line 797
    .line 798
    :goto_d
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 799
    :try_start_3
    throw v0
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 800
    :goto_e
    :try_start_4
    invoke-static {}, LE1/k;->f()V

    .line 801
    .line 802
    .line 803
    sget-object v2, LA1/r;->A:LA1/r;

    .line 804
    .line 805
    iget-object v2, v2, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 806
    .line 807
    const-string v3, "SphericalVideoProcessor.run.2"

    .line 808
    .line 809
    invoke-virtual {v2, v3, v0}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 810
    .line 811
    .line 812
    goto :goto_f

    .line 813
    :catchall_2
    move-exception v0

    .line 814
    goto :goto_10

    .line 815
    :catch_1
    const-string v0, "SphericalVideoProcessor halted unexpectedly."

    .line 816
    .line 817
    invoke-static {v0}, LE1/k;->h(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 818
    .line 819
    .line 820
    :goto_f
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->k:Lcom/google/android/gms/internal/ads/Td;

    .line 821
    .line 822
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/Td;->b()V

    .line 823
    .line 824
    .line 825
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->x:Landroid/graphics/SurfaceTexture;

    .line 826
    .line 827
    invoke-virtual {v0, v12}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V

    .line 828
    .line 829
    .line 830
    iput-object v12, v1, Lcom/google/android/gms/internal/ads/Ud;->x:Landroid/graphics/SurfaceTexture;

    .line 831
    .line 832
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Ud;->e()V

    .line 833
    .line 834
    .line 835
    return-void

    .line 836
    :goto_10
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->k:Lcom/google/android/gms/internal/ads/Td;

    .line 837
    .line 838
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Td;->b()V

    .line 839
    .line 840
    .line 841
    iget-object v2, v1, Lcom/google/android/gms/internal/ads/Ud;->x:Landroid/graphics/SurfaceTexture;

    .line 842
    .line 843
    invoke-virtual {v2, v12}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V

    .line 844
    .line 845
    .line 846
    iput-object v12, v1, Lcom/google/android/gms/internal/ads/Ud;->x:Landroid/graphics/SurfaceTexture;

    .line 847
    .line 848
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Ud;->e()V

    .line 849
    .line 850
    .line 851
    throw v0

    .line 852
    :cond_1a
    :goto_11
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->F:Ljavax/microedition/khronos/egl/EGL10;

    .line 853
    .line 854
    invoke-interface {v0}, Ljavax/microedition/khronos/egl/EGL10;->eglGetError()I

    .line 855
    .line 856
    .line 857
    move-result v0

    .line 858
    invoke-static {v0}, Landroid/opengl/GLUtils;->getEGLErrorString(I)Ljava/lang/String;

    .line 859
    .line 860
    .line 861
    move-result-object v0

    .line 862
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 863
    .line 864
    .line 865
    move-result-object v0

    .line 866
    const-string v2, "EGL initialization failed: "

    .line 867
    .line 868
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 869
    .line 870
    .line 871
    move-result-object v0

    .line 872
    invoke-static {v0}, LE1/k;->e(Ljava/lang/String;)V

    .line 873
    .line 874
    .line 875
    sget-object v2, LA1/r;->A:LA1/r;

    .line 876
    .line 877
    iget-object v2, v2, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 878
    .line 879
    new-instance v3, Ljava/lang/Throwable;

    .line 880
    .line 881
    invoke-direct {v3, v0}, Ljava/lang/Throwable;-><init>(Ljava/lang/String;)V

    .line 882
    .line 883
    .line 884
    const-string v0, "SphericalVideoProcessor.run.1"

    .line 885
    .line 886
    invoke-virtual {v2, v0, v3}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 887
    .line 888
    .line 889
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Ud;->e()V

    .line 890
    .line 891
    .line 892
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->D:Ljava/util/concurrent/CountDownLatch;

    .line 893
    .line 894
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 895
    .line 896
    .line 897
    return-void

    .line 898
    :cond_1b
    const-string v0, "SphericalVideoProcessor started with no output texture."

    .line 899
    .line 900
    invoke-static {v0}, LE1/k;->e(Ljava/lang/String;)V

    .line 901
    .line 902
    .line 903
    iget-object v0, v1, Lcom/google/android/gms/internal/ads/Ud;->D:Ljava/util/concurrent/CountDownLatch;

    .line 904
    .line 905
    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 906
    .line 907
    .line 908
    return-void

    .line 909
    :array_0
    .array-data 4
        0x3040
        0x4
        0x3024
        0x8
        0x3023
        0x8
        0x3022
        0x8
        0x3025
        0x10
        0x3038
    .end array-data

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
    :array_1
    .array-data 4
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
    .end array-data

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
    :array_2
    .array-data 4
        0x0
        0x3f800000    # 1.0f
        0x0
    .end array-data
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
.end method
