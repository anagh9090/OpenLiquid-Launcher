.class public final Lt3/e;
.super Lcom/anagh/openliquid/internal/core/LiquidGlassView;
.source "SourceFile"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;
.implements Lm3/i;


# static fields
.field public static final synthetic A1:I


# instance fields
.field public P0:Z

.field public final Q0:Lcom/anagh/openliquid/internal/Launcher;

.field public final R0:Lw3/k0;

.field public S0:Landroid/widget/FrameLayout;

.field public T0:I

.field public U0:I

.field public V0:I

.field public W0:I

.field public final X0:I

.field public Y0:F

.field public Z0:Z

.field public a1:Z

.field public final b1:Landroid/content/pm/LauncherApps;

.field public final c1:Landroid/widget/FrameLayout$LayoutParams;

.field public d1:Lt3/f;

.field public e1:Lt3/f;

.field public f1:Lt3/f;

.field public g1:Lt3/f;

.field public h1:Lt3/f;

.field public i1:Lt3/f;

.field public final j1:[Lt3/f;

.field public k1:I

.field public l1:I

.field public m1:Z

.field public n1:Z

.field public final o1:[I

.field public p1:Z

.field public q1:Landroid/graphics/drawable/GradientDrawable;

.field public r1:Landroid/graphics/Bitmap;

.field public final s1:Lt3/c;

.field public final t1:F

.field public final u1:Landroid/os/Handler;

.field public final v1:LB3/l;

.field public w1:I

.field public final x1:LB3/o;

.field public final y1:Lcom/anagh/openliquid/activity/u;

.field public z1:Lt3/d;


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;II)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-boolean v1, p0, Lt3/e;->P0:Z

    .line 7
    .line 8
    iput-boolean v1, p0, Lt3/e;->Z0:Z

    .line 9
    .line 10
    iput-boolean v1, p0, Lt3/e;->a1:Z

    .line 11
    .line 12
    iput-object v0, p0, Lt3/e;->b1:Landroid/content/pm/LauncherApps;

    .line 13
    .line 14
    const/4 v0, 0x4

    .line 15
    new-array v0, v0, [Lt3/f;

    .line 16
    .line 17
    iput-object v0, p0, Lt3/e;->j1:[Lt3/f;

    .line 18
    .line 19
    iput v1, p0, Lt3/e;->k1:I

    .line 20
    .line 21
    iput v1, p0, Lt3/e;->l1:I

    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    iput-boolean v0, p0, Lt3/e;->m1:Z

    .line 25
    .line 26
    iput-boolean v0, p0, Lt3/e;->n1:Z

    .line 27
    .line 28
    const/4 v2, 0x2

    .line 29
    new-array v2, v2, [I

    .line 30
    .line 31
    iput-object v2, p0, Lt3/e;->o1:[I

    .line 32
    .line 33
    iput-boolean v1, p0, Lt3/e;->p1:Z

    .line 34
    .line 35
    new-instance v2, Landroid/os/Handler;

    .line 36
    .line 37
    sget-object v3, Lcom/anagh/openliquid/internal/LauncherModel;->A:Landroid/os/HandlerThread;

    .line 38
    .line 39
    invoke-virtual {v3}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 44
    .line 45
    .line 46
    iput-object v2, p0, Lt3/e;->u1:Landroid/os/Handler;

    .line 47
    .line 48
    new-instance v2, LB3/l;

    .line 49
    .line 50
    const/16 v3, 0x1d

    .line 51
    .line 52
    invoke-direct {v2, v3, p0}, LB3/l;-><init>(ILjava/lang/Object;)V

    .line 53
    .line 54
    .line 55
    iput-object v2, p0, Lt3/e;->v1:LB3/l;

    .line 56
    .line 57
    iput v1, p0, Lt3/e;->w1:I

    .line 58
    .line 59
    new-instance v1, LB3/o;

    .line 60
    .line 61
    const/4 v2, 0x7

    .line 62
    invoke-direct {v1, p0, v2}, LB3/o;-><init>(Landroid/view/KeyEvent$Callback;I)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lt3/e;->x1:LB3/o;

    .line 66
    .line 67
    new-instance v1, Lcom/anagh/openliquid/activity/u;

    .line 68
    .line 69
    const/16 v2, 0x10

    .line 70
    .line 71
    invoke-direct {v1, v2, p0}, Lcom/anagh/openliquid/activity/u;-><init>(ILjava/lang/Object;)V

    .line 72
    .line 73
    .line 74
    iput-object v1, p0, Lt3/e;->y1:Lcom/anagh/openliquid/activity/u;

    .line 75
    .line 76
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    iget v1, v1, Landroid/util/DisplayMetrics;->density:F

    .line 85
    .line 86
    new-instance v2, Lt3/c;

    .line 87
    .line 88
    invoke-direct {v2, p0, v1}, Lt3/c;-><init>(Lt3/e;F)V

    .line 89
    .line 90
    .line 91
    iput-object v2, p0, Lt3/e;->s1:Lt3/c;

    .line 92
    .line 93
    const/high16 v2, 0x40b00000    # 5.5f

    .line 94
    .line 95
    mul-float v1, v1, v2

    .line 96
    .line 97
    iput v1, p0, Lt3/e;->t1:F

    .line 98
    .line 99
    const v1, 0x3ee66666    # 0.45f

    .line 100
    .line 101
    .line 102
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionHeightFraction(F)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionAmountFraction(F)V

    .line 106
    .line 107
    .line 108
    iput p2, p0, Lt3/e;->X0:I

    .line 109
    .line 110
    iput-object p1, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 111
    .line 112
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 113
    .line 114
    .line 115
    move-result-object v1

    .line 116
    iput-object v1, p0, Lt3/e;->R0:Lw3/k0;

    .line 117
    .line 118
    sget-boolean v1, Lcom/anagh/openliquid/internal/f3;->e:Z

    .line 119
    .line 120
    if-eqz v1, :cond_0

    .line 121
    .line 122
    const-string v1, "launcherapps"

    .line 123
    .line 124
    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v1

    .line 128
    check-cast v1, Landroid/content/pm/LauncherApps;

    .line 129
    .line 130
    iput-object v1, p0, Lt3/e;->b1:Landroid/content/pm/LauncherApps;

    .line 131
    .line 132
    :cond_0
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setFollowGlobalGlassStyleWhenIgnored(Z)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 145
    .line 146
    .line 147
    move-result-object v1

    .line 148
    if-eqz v1, :cond_1

    .line 149
    .line 150
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    iget v1, v1, Lcom/anagh/openliquid/internal/b0;->c:F

    .line 155
    .line 156
    goto :goto_0

    .line 157
    :cond_1
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 158
    .line 159
    .line 160
    move-result v1

    .line 161
    :goto_0
    iput v1, p0, Lt3/e;->Y0:F

    .line 162
    .line 163
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadius(F)V

    .line 164
    .line 165
    .line 166
    const v1, 0x3e75c28f    # 0.24f

    .line 167
    .line 168
    .line 169
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionHeightFraction(F)V

    .line 170
    .line 171
    .line 172
    const v1, 0x3e6147ae    # 0.22f

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionAmountFraction(F)V

    .line 176
    .line 177
    .line 178
    const v1, 0x3f666666    # 0.9f

    .line 179
    .line 180
    .line 181
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setDepthEffect(F)V

    .line 182
    .line 183
    .line 184
    const v1, 0x3eb33333    # 0.35f

    .line 185
    .line 186
    .line 187
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setChromaticAberration(F)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    const v1, 0x7f07012f

    .line 195
    .line 196
    .line 197
    invoke-virtual {p1, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 198
    .line 199
    .line 200
    move-result p1

    .line 201
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setStrokeWidthPx(F)V

    .line 202
    .line 203
    .line 204
    new-instance p1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 205
    .line 206
    invoke-direct {p1, p2, p3}, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;-><init>(II)V

    .line 207
    .line 208
    .line 209
    iput-boolean v0, p1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->d:Z

    .line 210
    .line 211
    const p2, 0x800033

    .line 212
    .line 213
    .line 214
    iput p2, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 215
    .line 216
    const/4 p2, -0x2

    .line 217
    iput p2, p1, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 218
    .line 219
    invoke-virtual {p0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 220
    .line 221
    .line 222
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 223
    .line 224
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 225
    .line 226
    .line 227
    move-result-object p2

    .line 228
    const p3, 0x7f070305

    .line 229
    .line 230
    .line 231
    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 232
    .line 233
    .line 234
    move-result p2

    .line 235
    const/4 p3, -0x1

    .line 236
    invoke-direct {p1, p3, p2}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 237
    .line 238
    .line 239
    iput-object p1, p0, Lt3/e;->c1:Landroid/widget/FrameLayout$LayoutParams;

    .line 240
    .line 241
    invoke-virtual {p0}, Lt3/e;->i0()V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p0}, Lt3/e;->j0()V

    .line 245
    .line 246
    .line 247
    return-void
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

.method public static o0(Ljava/util/List;)Ljava/util/ArrayList;
    .locals 10

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 5
    .line 6
    .line 7
    if-eqz p0, :cond_6

    .line 8
    .line 9
    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_6

    .line 14
    .line 15
    sget-boolean v2, Lcom/anagh/openliquid/internal/f3;->e:Z

    .line 16
    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    goto :goto_3

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-ge v3, v4, :cond_6

    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-ge v4, v1, :cond_6

    .line 33
    .line 34
    invoke-interface {p0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-static {v4}, LQ/a;->b(Ljava/lang/Object;)Landroid/content/pm/ShortcutInfo;

    .line 39
    .line 40
    .line 41
    move-result-object v4

    .line 42
    if-nez v4, :cond_1

    .line 43
    .line 44
    goto :goto_2

    .line 45
    :cond_1
    invoke-static {v4}, LQ/a;->d(Landroid/content/pm/ShortcutInfo;)Ljava/lang/CharSequence;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    if-eqz v5, :cond_5

    .line 50
    .line 51
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 52
    .line 53
    .line 54
    move-result v6

    .line 55
    if-nez v6, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-interface {v5}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v5

    .line 62
    invoke-static {v4}, LQ/a;->e(Landroid/content/pm/ShortcutInfo;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    const/4 v7, 0x0

    .line 67
    :goto_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-ge v7, v8, :cond_4

    .line 72
    .line 73
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v8

    .line 77
    invoke-static {v8}, LQ/a;->b(Ljava/lang/Object;)Landroid/content/pm/ShortcutInfo;

    .line 78
    .line 79
    .line 80
    move-result-object v8

    .line 81
    invoke-static {v8}, LQ/a;->d(Landroid/content/pm/ShortcutInfo;)Ljava/lang/CharSequence;

    .line 82
    .line 83
    .line 84
    move-result-object v9

    .line 85
    invoke-static {v8}, LQ/a;->e(Landroid/content/pm/ShortcutInfo;)Ljava/lang/String;

    .line 86
    .line 87
    .line 88
    move-result-object v8

    .line 89
    invoke-virtual {v6, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 90
    .line 91
    .line 92
    move-result v8

    .line 93
    if-nez v8, :cond_5

    .line 94
    .line 95
    if-eqz v9, :cond_3

    .line 96
    .line 97
    invoke-virtual {v5, v9}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    .line 98
    .line 99
    .line 100
    move-result v8

    .line 101
    if-eqz v8, :cond_3

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 105
    .line 106
    goto :goto_1

    .line 107
    :cond_4
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 108
    .line 109
    .line 110
    :cond_5
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_6
    :goto_3
    return-object v0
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
.end method


# virtual methods
.method public final E()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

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

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lt3/e;->n1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, Lt3/e;->s1:Lt3/c;

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-boolean v0, v0, Lt3/c;->n:Z

    .line 17
    .line 18
    if-nez v0, :cond_4

    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getSmoothPath()Landroid/graphics/Path;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_4

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/graphics/Path;->isEmpty()Z

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    if-nez v1, :cond_4

    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeft()F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTop()F

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 41
    .line 42
    .line 43
    move-result v3

    .line 44
    const/4 v4, 0x0

    .line 45
    cmpl-float v5, v1, v4

    .line 46
    .line 47
    if-nez v5, :cond_3

    .line 48
    .line 49
    cmpl-float v4, v2, v4

    .line 50
    .line 51
    if-eqz v4, :cond_2

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_2
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    :goto_0
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 62
    .line 63
    .line 64
    neg-float v0, v1

    .line 65
    neg-float v1, v2

    .line 66
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 67
    .line 68
    .line 69
    :goto_1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 73
    .line 74
    .line 75
    return-void

    .line 76
    :cond_4
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 77
    .line 78
    .line 79
    return-void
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

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lt3/e;->p1:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->draw(Landroid/graphics/Canvas;)V

    .line 7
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

.method public final hasOverlappingRendering()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lt3/e;->n1:Z

    .line 2
    .line 3
    return v0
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

.method public final i0()V
    .locals 8

    .line 1
    new-instance v0, Lt3/f;

    .line 2
    .line 3
    iget-boolean v1, p0, Lt3/e;->Z0:Z

    .line 4
    .line 5
    iget-object v2, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v2, v1, v3}, Lt3/f;-><init>(Landroid/content/Context;ZZ)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, Lt3/e;->g1:Lt3/f;

    .line 12
    .line 13
    const v1, 0x7f0a0019

    .line 14
    .line 15
    .line 16
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 17
    .line 18
    .line 19
    iget-object v0, p0, Lt3/e;->g1:Lt3/f;

    .line 20
    .line 21
    const v4, 0x7f1200f1

    .line 22
    .line 23
    .line 24
    invoke-virtual {v0, v4}, Lt3/f;->setText(I)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lt3/e;->g1:Lt3/f;

    .line 28
    .line 29
    const v4, 0x7f0800b2

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v4}, Lt3/f;->setIcon(I)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lt3/e;->g1:Lt3/f;

    .line 36
    .line 37
    new-instance v4, Lt3/a;

    .line 38
    .line 39
    const/4 v5, 0x0

    .line 40
    invoke-direct {v4, p0, v5}, Lt3/a;-><init>(Lt3/e;I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 44
    .line 45
    .line 46
    iget-object v0, p0, Lt3/e;->g1:Lt3/f;

    .line 47
    .line 48
    iget-object v4, p0, Lt3/e;->c1:Landroid/widget/FrameLayout$LayoutParams;

    .line 49
    .line 50
    invoke-virtual {p0, v0, v3, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 51
    .line 52
    .line 53
    new-instance v0, Lt3/f;

    .line 54
    .line 55
    iget-boolean v5, p0, Lt3/e;->Z0:Z

    .line 56
    .line 57
    invoke-direct {v0, v2, v5, v3}, Lt3/f;-><init>(Landroid/content/Context;ZZ)V

    .line 58
    .line 59
    .line 60
    iput-object v0, p0, Lt3/e;->e1:Lt3/f;

    .line 61
    .line 62
    const v5, 0x7f0a020c

    .line 63
    .line 64
    .line 65
    invoke-virtual {v0, v5}, Landroid/view/View;->setId(I)V

    .line 66
    .line 67
    .line 68
    iget-object v0, p0, Lt3/e;->e1:Lt3/f;

    .line 69
    .line 70
    const v5, 0x7f1200d5

    .line 71
    .line 72
    .line 73
    invoke-virtual {v0, v5}, Lt3/f;->setText(I)V

    .line 74
    .line 75
    .line 76
    iget-object v0, p0, Lt3/e;->e1:Lt3/f;

    .line 77
    .line 78
    const v5, 0x7f0800e9

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v5}, Lt3/f;->setIcon(I)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, Lt3/e;->e1:Lt3/f;

    .line 85
    .line 86
    new-instance v5, Lt3/a;

    .line 87
    .line 88
    const/4 v6, 0x1

    .line 89
    invoke-direct {v5, p0, v6}, Lt3/a;-><init>(Lt3/e;I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {v0, v5}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 93
    .line 94
    .line 95
    iget-object v0, p0, Lt3/e;->e1:Lt3/f;

    .line 96
    .line 97
    const/4 v5, 0x1

    .line 98
    invoke-virtual {p0, v0, v5, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 99
    .line 100
    .line 101
    new-instance v0, Lt3/f;

    .line 102
    .line 103
    iget-boolean v6, p0, Lt3/e;->Z0:Z

    .line 104
    .line 105
    invoke-direct {v0, v2, v6, v3}, Lt3/f;-><init>(Landroid/content/Context;ZZ)V

    .line 106
    .line 107
    .line 108
    iput-object v0, p0, Lt3/e;->d1:Lt3/f;

    .line 109
    .line 110
    const v6, 0x7f0a01b9

    .line 111
    .line 112
    .line 113
    invoke-virtual {v0, v6}, Landroid/view/View;->setId(I)V

    .line 114
    .line 115
    .line 116
    iget-object v0, p0, Lt3/e;->d1:Lt3/f;

    .line 117
    .line 118
    const v6, 0x7f1200a8

    .line 119
    .line 120
    .line 121
    invoke-virtual {v0, v6}, Lt3/f;->setText(I)V

    .line 122
    .line 123
    .line 124
    iget-object v0, p0, Lt3/e;->d1:Lt3/f;

    .line 125
    .line 126
    const v6, 0x7f080114

    .line 127
    .line 128
    .line 129
    invoke-virtual {v0, v6}, Lt3/f;->setIcon(I)V

    .line 130
    .line 131
    .line 132
    iget-object v0, p0, Lt3/e;->d1:Lt3/f;

    .line 133
    .line 134
    new-instance v6, Lt3/a;

    .line 135
    .line 136
    const/4 v7, 0x2

    .line 137
    invoke-direct {v6, p0, v7}, Lt3/a;-><init>(Lt3/e;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0, v6}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Lt3/e;->d1:Lt3/f;

    .line 144
    .line 145
    const/4 v6, 0x2

    .line 146
    invoke-virtual {p0, v0, v6, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 147
    .line 148
    .line 149
    new-instance v0, Lt3/f;

    .line 150
    .line 151
    iget-boolean v6, p0, Lt3/e;->Z0:Z

    .line 152
    .line 153
    invoke-direct {v0, v2, v6, v3}, Lt3/f;-><init>(Landroid/content/Context;ZZ)V

    .line 154
    .line 155
    .line 156
    iput-object v0, p0, Lt3/e;->f1:Lt3/f;

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, Lt3/e;->f1:Lt3/f;

    .line 162
    .line 163
    const v1, 0x7f12019e

    .line 164
    .line 165
    .line 166
    invoke-virtual {v0, v1}, Lt3/f;->setText(I)V

    .line 167
    .line 168
    .line 169
    iget-object v0, p0, Lt3/e;->f1:Lt3/f;

    .line 170
    .line 171
    const v1, 0x7f0800fa

    .line 172
    .line 173
    .line 174
    invoke-virtual {v0, v1}, Lt3/f;->setIcon(I)V

    .line 175
    .line 176
    .line 177
    iget-object v0, p0, Lt3/e;->f1:Lt3/f;

    .line 178
    .line 179
    new-instance v1, Lt3/a;

    .line 180
    .line 181
    const/4 v3, 0x3

    .line 182
    invoke-direct {v1, p0, v3}, Lt3/a;-><init>(Lt3/e;I)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 186
    .line 187
    .line 188
    iget-object v0, p0, Lt3/e;->f1:Lt3/f;

    .line 189
    .line 190
    const/4 v1, 0x3

    .line 191
    invoke-virtual {p0, v0, v1, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 192
    .line 193
    .line 194
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 195
    .line 196
    .line 197
    move-result-object v0

    .line 198
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/b0;->f()I

    .line 199
    .line 200
    .line 201
    move-result v0

    .line 202
    iput v0, p0, Lt3/e;->V0:I

    .line 203
    .line 204
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/b0;->e()I

    .line 209
    .line 210
    .line 211
    move-result v0

    .line 212
    iput v0, p0, Lt3/e;->W0:I

    .line 213
    .line 214
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 215
    .line 216
    .line 217
    move-result-object v0

    .line 218
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 219
    .line 220
    iput v0, p0, Lt3/e;->T0:I

    .line 221
    .line 222
    div-int/lit8 v0, v0, 0x6

    .line 223
    .line 224
    iput v0, p0, Lt3/e;->U0:I

    .line 225
    .line 226
    new-instance v0, Lt3/f;

    .line 227
    .line 228
    iget-boolean v1, p0, Lt3/e;->Z0:Z

    .line 229
    .line 230
    invoke-direct {v0, v2, v1, v5}, Lt3/f;-><init>(Landroid/content/Context;ZZ)V

    .line 231
    .line 232
    .line 233
    iput-object v0, p0, Lt3/e;->h1:Lt3/f;

    .line 234
    .line 235
    const v1, 0x7f0a0160

    .line 236
    .line 237
    .line 238
    invoke-virtual {v0, v1}, Landroid/view/View;->setId(I)V

    .line 239
    .line 240
    .line 241
    iget-object v0, p0, Lt3/e;->h1:Lt3/f;

    .line 242
    .line 243
    const v1, 0x7f120099

    .line 244
    .line 245
    .line 246
    invoke-virtual {v0, v1}, Lt3/f;->setText(I)V

    .line 247
    .line 248
    .line 249
    iget-object v0, p0, Lt3/e;->h1:Lt3/f;

    .line 250
    .line 251
    const v1, 0x7f080132

    .line 252
    .line 253
    .line 254
    invoke-virtual {v0, v1}, Lt3/f;->setIcon(I)V

    .line 255
    .line 256
    .line 257
    iget-object v0, p0, Lt3/e;->h1:Lt3/f;

    .line 258
    .line 259
    new-instance v1, Lt3/a;

    .line 260
    .line 261
    const/4 v2, 0x4

    .line 262
    invoke-direct {v1, p0, v2}, Lt3/a;-><init>(Lt3/e;I)V

    .line 263
    .line 264
    .line 265
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 266
    .line 267
    .line 268
    iget-object v0, p0, Lt3/e;->h1:Lt3/f;

    .line 269
    .line 270
    const/4 v1, 0x4

    .line 271
    invoke-virtual {p0, v0, v1, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 272
    .line 273
    .line 274
    return-void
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

.method public final j0()V
    .locals 6

    .line 1
    iget-object v0, p0, Lt3/e;->R0:Lw3/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const-string v1, "dark_mode"

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Lw3/k0;->b(Ljava/lang/String;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    iput-boolean v0, p0, Lt3/e;->Z0:Z

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 19
    .line 20
    iput-boolean v0, p0, Lt3/e;->Z0:Z

    .line 21
    .line 22
    :cond_1
    :goto_0
    iget-object v0, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 23
    .line 24
    if-eqz v0, :cond_2

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    iget-object v0, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 33
    .line 34
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->c:F

    .line 39
    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-static {v0}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    :goto_1
    iput v0, p0, Lt3/e;->Y0:F

    .line 50
    .line 51
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 52
    .line 53
    const/4 v1, 0x0

    .line 54
    const/4 v2, 0x1

    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setFollowGlobalGlassStyleWhenIgnored(Z)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 61
    .line 62
    .line 63
    iget v0, p0, Lt3/e;->Y0:F

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadius(F)V

    .line 66
    .line 67
    .line 68
    const/4 v0, 0x0

    .line 69
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v1}, Landroid/view/View;->setElevation(F)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L()V

    .line 79
    .line 80
    .line 81
    goto :goto_4

    .line 82
    :cond_3
    const/4 v0, 0x0

    .line 83
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 84
    .line 85
    .line 86
    iget v3, p0, Lt3/e;->Y0:F

    .line 87
    .line 88
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadius(F)V

    .line 89
    .line 90
    .line 91
    iget-object v3, p0, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 92
    .line 93
    if-nez v3, :cond_4

    .line 94
    .line 95
    new-instance v3, Landroid/graphics/drawable/GradientDrawable;

    .line 96
    .line 97
    invoke-direct {v3}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 98
    .line 99
    .line 100
    iput-object v3, p0, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 101
    .line 102
    invoke-virtual {v3, v0}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 103
    .line 104
    .line 105
    :cond_4
    iget-object v0, p0, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 106
    .line 107
    iget v3, p0, Lt3/e;->Y0:F

    .line 108
    .line 109
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/GradientDrawable;->setCornerRadius(F)V

    .line 110
    .line 111
    .line 112
    iget-object v0, p0, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 113
    .line 114
    iget-boolean v3, p0, Lt3/e;->Z0:Z

    .line 115
    .line 116
    if-eqz v3, :cond_5

    .line 117
    .line 118
    const v3, -0x66e3e3e4

    .line 119
    .line 120
    .line 121
    goto :goto_2

    .line 122
    :cond_5
    const v3, -0x66212122

    .line 123
    .line 124
    .line 125
    :goto_2
    invoke-virtual {v0, v3}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 126
    .line 127
    .line 128
    iget-boolean v0, p0, Lt3/e;->Z0:Z

    .line 129
    .line 130
    if-eqz v0, :cond_6

    .line 131
    .line 132
    const v0, 0x26ffffff

    .line 133
    .line 134
    .line 135
    goto :goto_3

    .line 136
    :cond_6
    const/high16 v0, 0x16000000

    .line 137
    .line 138
    :goto_3
    iget-object v3, p0, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 139
    .line 140
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 141
    .line 142
    .line 143
    move-result-object v4

    .line 144
    invoke-virtual {v4}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    iget v4, v4, Landroid/util/DisplayMetrics;->density:F

    .line 149
    .line 150
    const/high16 v5, 0x3f000000    # 0.5f

    .line 151
    .line 152
    mul-float v4, v4, v5

    .line 153
    .line 154
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 155
    .line 156
    .line 157
    move-result v4

    .line 158
    invoke-static {v2, v4}, Ljava/lang/Math;->max(II)I

    .line 159
    .line 160
    .line 161
    move-result v2

    .line 162
    invoke-virtual {v3, v2, v0}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 163
    .line 164
    .line 165
    iget-object v0, p0, Lt3/e;->q1:Landroid/graphics/drawable/GradientDrawable;

    .line 166
    .line 167
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p0, v1}, Landroid/view/View;->setElevation(F)V

    .line 171
    .line 172
    .line 173
    :goto_4
    iget-object v0, p0, Lt3/e;->g1:Lt3/f;

    .line 174
    .line 175
    if-eqz v0, :cond_7

    .line 176
    .line 177
    iget-boolean v1, p0, Lt3/e;->Z0:Z

    .line 178
    .line 179
    invoke-virtual {v0, v1}, Lt3/f;->setDarkMode(Z)V

    .line 180
    .line 181
    .line 182
    :cond_7
    iget-object v0, p0, Lt3/e;->e1:Lt3/f;

    .line 183
    .line 184
    if-eqz v0, :cond_8

    .line 185
    .line 186
    iget-boolean v1, p0, Lt3/e;->Z0:Z

    .line 187
    .line 188
    invoke-virtual {v0, v1}, Lt3/f;->setDarkMode(Z)V

    .line 189
    .line 190
    .line 191
    :cond_8
    iget-object v0, p0, Lt3/e;->f1:Lt3/f;

    .line 192
    .line 193
    if-eqz v0, :cond_9

    .line 194
    .line 195
    iget-boolean v1, p0, Lt3/e;->Z0:Z

    .line 196
    .line 197
    invoke-virtual {v0, v1}, Lt3/f;->setDarkMode(Z)V

    .line 198
    .line 199
    .line 200
    :cond_9
    iget-object v0, p0, Lt3/e;->d1:Lt3/f;

    .line 201
    .line 202
    if-eqz v0, :cond_a

    .line 203
    .line 204
    iget-boolean v1, p0, Lt3/e;->Z0:Z

    .line 205
    .line 206
    invoke-virtual {v0, v1}, Lt3/f;->setDarkMode(Z)V

    .line 207
    .line 208
    .line 209
    :cond_a
    iget-object v0, p0, Lt3/e;->h1:Lt3/f;

    .line 210
    .line 211
    if-eqz v0, :cond_b

    .line 212
    .line 213
    iget-boolean v1, p0, Lt3/e;->Z0:Z

    .line 214
    .line 215
    invoke-virtual {v0, v1}, Lt3/f;->setDarkMode(Z)V

    .line 216
    .line 217
    .line 218
    :cond_b
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 219
    .line 220
    .line 221
    return-void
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

.method public final k0()V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget-object v1, p0, Lt3/e;->r1:Landroid/graphics/Bitmap;

    .line 18
    .line 19
    iput-object v0, p0, Lt3/e;->r1:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropBitmap(Landroid/graphics/Bitmap;)V

    .line 22
    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_1

    .line 31
    .line 32
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->recycle()V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object v1, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 36
    .line 37
    if-eqz v1, :cond_4

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    if-eqz v2, :cond_4

    .line 44
    .line 45
    invoke-virtual {v2, p0}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_4

    .line 50
    .line 51
    const/4 v3, 0x0

    .line 52
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderBackdropFrozen(Z)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 56
    .line 57
    .line 58
    move-result-object v3

    .line 59
    if-eqz v3, :cond_2

    .line 60
    .line 61
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    :cond_2
    if-eqz v0, :cond_3

    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_3

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Folder;->a0()V

    .line 78
    .line 79
    .line 80
    :cond_3
    invoke-virtual {v2, p0}, Lcom/anagh/openliquid/internal/DragLayer;->isBackdropTarget(Landroid/view/View;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    const/4 v6, 0x0

    .line 87
    const/4 v7, 0x0

    .line 88
    const/4 v4, 0x0

    .line 89
    const/4 v5, 0x1

    .line 90
    move-object v3, p0

    .line 91
    invoke-virtual/range {v2 .. v7}, Lcom/anagh/openliquid/internal/DragLayer;->setOverlayBackdropCapture(Landroid/view/View;Landroid/view/View;ZZLcom/anagh/openliquid/internal/j0;)V

    .line 92
    .line 93
    .line 94
    :cond_4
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
.end method

.method public final l0()V
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, Lt3/e;->v1:LB3/l;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lt3/e;->w1:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    add-int/2addr v0, v1

    .line 10
    iput v0, p0, Lt3/e;->w1:I

    .line 11
    .line 12
    iget-object v0, p0, Lt3/e;->u1:Landroid/os/Handler;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lt3/e;->s1:Lt3/c;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lt3/c;->e()V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    :goto_0
    invoke-virtual {p0}, Lt3/e;->k0()V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lt3/e;->S0:Landroid/widget/FrameLayout;

    .line 32
    .line 33
    iput-object v2, p0, Lt3/e;->S0:Landroid/widget/FrameLayout;

    .line 34
    .line 35
    instance-of v2, v0, Lcom/anagh/openliquid/internal/a2;

    .line 36
    .line 37
    if-eqz v2, :cond_1

    .line 38
    .line 39
    check-cast v0, Lcom/anagh/openliquid/internal/a2;

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/a2;->h(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0}, Lt3/e;->r0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    :try_start_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 52
    .line 53
    .line 54
    move-result-object v1

    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 58
    .line 59
    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    if-ne v1, v2, :cond_2

    .line 66
    .line 67
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v1, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 72
    .line 73
    .line 74
    :cond_2
    const/4 v1, 0x0

    .line 75
    iput-boolean v1, p0, Lt3/e;->P0:Z

    .line 76
    .line 77
    if-eqz v0, :cond_3

    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->onFloatingMenuClosed()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    :cond_3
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
.end method

.method public final m0()V
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lt3/e;->v1:LB3/l;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    iget-boolean v0, p0, Lt3/e;->P0:Z

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 11
    .line 12
    .line 13
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    if-nez v0, :cond_0

    .line 15
    .line 16
    goto :goto_1

    .line 17
    :catchall_0
    move-exception v0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget-object v0, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 20
    .line 21
    if-eqz v0, :cond_1

    .line 22
    .line 23
    :try_start_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_1

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    iget-object v1, p0, Lt3/e;->o1:[I

    .line 34
    .line 35
    invoke-virtual {v0, v1}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 36
    .line 37
    .line 38
    :cond_1
    iget-object v0, p0, Lt3/e;->z1:Lt3/d;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    .line 40
    iget-object v1, p0, Lt3/e;->s1:Lt3/c;

    .line 41
    .line 42
    if-eqz v0, :cond_2

    .line 43
    .line 44
    :try_start_2
    iget-object v2, p0, Lt3/e;->S0:Landroid/widget/FrameLayout;

    .line 45
    .line 46
    if-eqz v2, :cond_2

    .line 47
    .line 48
    iget-boolean v3, v1, Lt3/c;->l:Z

    .line 49
    .line 50
    if-nez v3, :cond_2

    .line 51
    .line 52
    invoke-interface {v0, v2}, Lt3/d;->onCloseFloatingMenu(Landroid/view/View;)V

    .line 53
    .line 54
    .line 55
    :cond_2
    invoke-virtual {v1}, Lt3/c;->a()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :goto_0
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    :goto_1
    return-void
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

.method public final n0(IILandroid/widget/FrameLayout;)V
    .locals 10

    .line 1
    iput p1, p0, Lt3/e;->k1:I

    .line 2
    .line 3
    iput p2, p0, Lt3/e;->l1:I

    .line 4
    .line 5
    invoke-virtual {p0}, Lt3/e;->j0()V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    goto/16 :goto_6

    .line 13
    .line 14
    :cond_0
    invoke-static {}, Lw3/P;->f()Z

    .line 15
    .line 16
    .line 17
    move-result v6

    .line 18
    iget-object v1, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 19
    .line 20
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 25
    .line 26
    const/16 v2, 0x1f

    .line 27
    .line 28
    const/16 v8, 0x21

    .line 29
    .line 30
    const/4 v9, 0x0

    .line 31
    if-lt v7, v2, :cond_2

    .line 32
    .line 33
    if-eqz v1, :cond_2

    .line 34
    .line 35
    if-lt v7, v8, :cond_1

    .line 36
    .line 37
    if-eqz v6, :cond_1

    .line 38
    .line 39
    iget-object v2, p0, Lt3/e;->x1:LB3/o;

    .line 40
    .line 41
    move-object v5, v2

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move-object v5, v9

    .line 44
    :goto_0
    const/4 v3, 0x0

    .line 45
    const/4 v4, 0x1

    .line 46
    move-object v2, p3

    .line 47
    move-object v0, v1

    .line 48
    move-object v1, p0

    .line 49
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/DragLayer;->setOverlayBackdropCapture(Landroid/view/View;Landroid/view/View;ZZLcom/anagh/openliquid/internal/j0;)V

    .line 50
    .line 51
    .line 52
    move-object v1, v0

    .line 53
    iget-object v2, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 54
    .line 55
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->syncFloatingBlurWithDragLayer()V

    .line 56
    .line 57
    .line 58
    :cond_2
    sget-boolean v2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 59
    .line 60
    if-eqz v2, :cond_12

    .line 61
    .line 62
    if-nez v6, :cond_3

    .line 63
    .line 64
    invoke-virtual {p0, v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 65
    .line 66
    .line 67
    iget-object v1, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 68
    .line 69
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    if-eqz v1, :cond_12

    .line 74
    .line 75
    iget-object v1, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 76
    .line 77
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 82
    .line 83
    .line 84
    return-void

    .line 85
    :cond_3
    if-eqz v1, :cond_4

    .line 86
    .line 87
    iget-object v2, p0, Lt3/e;->o1:[I

    .line 88
    .line 89
    invoke-virtual {v1, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 90
    .line 91
    .line 92
    :cond_4
    invoke-virtual {p0, v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 93
    .line 94
    .line 95
    iget-object v2, p0, Lt3/e;->r1:Landroid/graphics/Bitmap;

    .line 96
    .line 97
    if-nez v2, :cond_11

    .line 98
    .line 99
    iget-object v2, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 100
    .line 101
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 102
    .line 103
    .line 104
    move-result-object v2

    .line 105
    if-eqz v2, :cond_5

    .line 106
    .line 107
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_7

    .line 112
    .line 113
    :cond_5
    iget-object v2, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 114
    .line 115
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 116
    .line 117
    .line 118
    move-result-object v2

    .line 119
    if-eqz v2, :cond_6

    .line 120
    .line 121
    iget-object v2, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 122
    .line 123
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    iget-object v9, v2, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 128
    .line 129
    :cond_6
    move-object v2, v9

    .line 130
    :cond_7
    if-eqz v2, :cond_11

    .line 131
    .line 132
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 133
    .line 134
    .line 135
    move-result v3

    .line 136
    if-nez v3, :cond_11

    .line 137
    .line 138
    const/4 v3, 0x1

    .line 139
    const/4 v4, 0x0

    .line 140
    if-eqz v1, :cond_8

    .line 141
    .line 142
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 143
    .line 144
    .line 145
    move-result v5

    .line 146
    if-lez v5, :cond_8

    .line 147
    .line 148
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    if-lez v5, :cond_8

    .line 153
    .line 154
    const/4 v5, 0x1

    .line 155
    goto :goto_1

    .line 156
    :cond_8
    const/4 v5, 0x0

    .line 157
    :goto_1
    if-eqz v5, :cond_9

    .line 158
    .line 159
    iget-object v6, p0, Lt3/e;->o1:[I

    .line 160
    .line 161
    aget v6, v6, v4

    .line 162
    .line 163
    goto :goto_2

    .line 164
    :cond_9
    iget-object v6, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 165
    .line 166
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 167
    .line 168
    .line 169
    move-result-object v6

    .line 170
    if-eqz v6, :cond_a

    .line 171
    .line 172
    iget-object v6, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 173
    .line 174
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 175
    .line 176
    .line 177
    move-result-object v6

    .line 178
    iget v6, v6, Ll3/f;->l:I

    .line 179
    .line 180
    goto :goto_2

    .line 181
    :cond_a
    const/4 v6, 0x0

    .line 182
    :goto_2
    if-eqz v5, :cond_b

    .line 183
    .line 184
    iget-object v9, p0, Lt3/e;->o1:[I

    .line 185
    .line 186
    aget v3, v9, v3

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_b
    iget-object v3, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 190
    .line 191
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    if-eqz v3, :cond_c

    .line 196
    .line 197
    iget-object v3, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 198
    .line 199
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 200
    .line 201
    .line 202
    move-result-object v3

    .line 203
    iget v3, v3, Ll3/f;->m:I

    .line 204
    .line 205
    goto :goto_3

    .line 206
    :cond_c
    const/4 v3, 0x0

    .line 207
    :goto_3
    if-eqz v5, :cond_d

    .line 208
    .line 209
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 210
    .line 211
    .line 212
    move-result v9

    .line 213
    goto :goto_4

    .line 214
    :cond_d
    iget-object v9, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 215
    .line 216
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 217
    .line 218
    .line 219
    move-result-object v9

    .line 220
    if-eqz v9, :cond_e

    .line 221
    .line 222
    iget-object v9, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 223
    .line 224
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 225
    .line 226
    .line 227
    move-result-object v9

    .line 228
    invoke-virtual {v9}, Ll3/f;->m()I

    .line 229
    .line 230
    .line 231
    move-result v9

    .line 232
    goto :goto_4

    .line 233
    :cond_e
    const/4 v9, 0x0

    .line 234
    :goto_4
    if-eqz v5, :cond_f

    .line 235
    .line 236
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 237
    .line 238
    .line 239
    move-result v4

    .line 240
    goto :goto_5

    .line 241
    :cond_f
    iget-object v1, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 242
    .line 243
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    if-eqz v1, :cond_10

    .line 248
    .line 249
    iget-object v1, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 250
    .line 251
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    invoke-virtual {v1}, Ll3/f;->l()I

    .line 256
    .line 257
    .line 258
    move-result v4

    .line 259
    :cond_10
    :goto_5
    const/4 v1, 0x0

    .line 260
    move-object v0, p0

    .line 261
    move-object v1, v2

    .line 262
    move v2, v6

    .line 263
    move v5, v9

    .line 264
    move v6, v4

    .line 265
    const/4 v4, 0x0

    .line 266
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 267
    .line 268
    .line 269
    :cond_11
    if-lt v7, v8, :cond_12

    .line 270
    .line 271
    iget-object v1, p0, Lt3/e;->y1:Lcom/anagh/openliquid/activity/u;

    .line 272
    .line 273
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 274
    .line 275
    .line 276
    :cond_12
    :goto_6
    return-void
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

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lt3/e;->R0:Lw3/k0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-boolean v1, p0, Lt3/e;->a1:Z

    .line 9
    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0, p0}, Lw3/k0;->k(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 13
    .line 14
    .line 15
    const/4 v0, 0x1

    .line 16
    iput-boolean v0, p0, Lt3/e;->a1:Z

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Lt3/e;->j0()V

    .line 19
    .line 20
    .line 21
    return-void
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

.method public final onDetachedFromWindow()V
    .locals 3

    .line 1
    iget-object v0, p0, Lt3/e;->v1:LB3/l;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lt3/e;->w1:I

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    iput v0, p0, Lt3/e;->w1:I

    .line 11
    .line 12
    iget-object v0, p0, Lt3/e;->u1:Landroid/os/Handler;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iget-object v1, p0, Lt3/e;->s1:Lt3/c;

    .line 20
    .line 21
    if-eqz v1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v1}, Lt3/c;->h()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1}, Lt3/c;->f()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Lt3/c;->j(Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Lt3/c;->i()V

    .line 33
    .line 34
    .line 35
    :cond_0
    invoke-virtual {p0}, Lt3/e;->k0()V

    .line 36
    .line 37
    .line 38
    iget-object v1, p0, Lt3/e;->R0:Lw3/k0;

    .line 39
    .line 40
    if-eqz v1, :cond_1

    .line 41
    .line 42
    iget-boolean v2, p0, Lt3/e;->a1:Z

    .line 43
    .line 44
    if-eqz v2, :cond_1

    .line 45
    .line 46
    invoke-virtual {v1, p0}, Lw3/k0;->l(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 47
    .line 48
    .line 49
    iput-boolean v0, p0, Lt3/e;->a1:Z

    .line 50
    .line 51
    :cond_1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onDetachedFromWindow()V

    .line 52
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

.method public final onLayout(ZIIII)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 6
    .line 7
    .line 8
    move-result p3

    .line 9
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result p4

    .line 13
    const/4 p5, 0x0

    .line 14
    :goto_0
    if-ge p5, p4, :cond_1

    .line 15
    .line 16
    invoke-virtual {p0, p5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    const/16 v2, 0x8

    .line 25
    .line 26
    if-ne v1, v2, :cond_0

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    add-int/2addr v1, p3

    .line 38
    add-int/2addr v2, p2

    .line 39
    invoke-virtual {v0, p3, p2, v1, v2}, Landroid/view/View;->layout(IIII)V

    .line 40
    .line 41
    .line 42
    move p2, v2

    .line 43
    :goto_1
    add-int/lit8 p5, p5, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->Z(Z)V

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

.method public final onMeasure(II)V
    .locals 13

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 30
    .line 31
    .line 32
    move-result v7

    .line 33
    sub-int v4, v0, v4

    .line 34
    .line 35
    sub-int/2addr v4, v5

    .line 36
    const/4 v5, 0x0

    .line 37
    invoke-static {v5, v4}, Ljava/lang/Math;->max(II)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    const/high16 v8, 0x40000000    # 2.0f

    .line 42
    .line 43
    invoke-static {v4, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    add-int/2addr v6, v7

    .line 48
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 49
    .line 50
    .line 51
    move-result v7

    .line 52
    const/4 v9, 0x0

    .line 53
    :goto_0
    if-ge v9, v7, :cond_3

    .line 54
    .line 55
    invoke-virtual {p0, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 56
    .line 57
    .line 58
    move-result-object v10

    .line 59
    invoke-virtual {v10}, Landroid/view/View;->getVisibility()I

    .line 60
    .line 61
    .line 62
    move-result v11

    .line 63
    const/16 v12, 0x8

    .line 64
    .line 65
    if-ne v11, v12, :cond_0

    .line 66
    .line 67
    goto :goto_3

    .line 68
    :cond_0
    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 69
    .line 70
    .line 71
    move-result-object v11

    .line 72
    if-eqz v11, :cond_1

    .line 73
    .line 74
    iget v11, v11, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 75
    .line 76
    if-lez v11, :cond_1

    .line 77
    .line 78
    goto :goto_1

    .line 79
    :cond_1
    const/4 v11, 0x0

    .line 80
    :goto_1
    if-lez v11, :cond_2

    .line 81
    .line 82
    invoke-static {v11, v8}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    sub-int v11, v2, v6

    .line 88
    .line 89
    invoke-static {v5, v11}, Ljava/lang/Math;->max(II)I

    .line 90
    .line 91
    .line 92
    move-result v11

    .line 93
    const/high16 v12, -0x80000000

    .line 94
    .line 95
    invoke-static {v11, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 96
    .line 97
    .line 98
    move-result v11

    .line 99
    :goto_2
    invoke-virtual {v10, v4, v11}, Landroid/view/View;->measure(II)V

    .line 100
    .line 101
    .line 102
    invoke-virtual {v10}, Landroid/view/View;->getMeasuredHeight()I

    .line 103
    .line 104
    .line 105
    move-result v10

    .line 106
    add-int/2addr v10, v6

    .line 107
    move v6, v10

    .line 108
    :goto_3
    add-int/lit8 v9, v9, 0x1

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    if-ne v1, v8, :cond_4

    .line 112
    .line 113
    goto :goto_4

    .line 114
    :cond_4
    invoke-static {v0, p1}, Landroid/view/View;->resolveSize(II)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    :goto_4
    if-ne v3, v8, :cond_5

    .line 119
    .line 120
    goto :goto_5

    .line 121
    :cond_5
    invoke-static {v6, p2}, Landroid/view/View;->resolveSize(II)I

    .line 122
    .line 123
    .line 124
    move-result v2

    .line 125
    :goto_5
    invoke-virtual {p0, v0, v2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 126
    .line 127
    .line 128
    return-void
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

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p2, :cond_0

    .line 2
    .line 3
    const-string p1, "dark_mode"

    .line 4
    .line 5
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    if-eqz p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lt3/e;->R0:Lw3/k0;

    .line 12
    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    invoke-virtual {p0}, Lt3/e;->j0()V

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
.end method

.method public final p0(Landroid/widget/FrameLayout;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lt3/e;->v1:LB3/l;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lt3/e;->w1:I

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    add-int/2addr v0, v1

    .line 10
    iput v0, p0, Lt3/e;->w1:I

    .line 11
    .line 12
    iget-object v0, p0, Lt3/e;->u1:Landroid/os/Handler;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, Lt3/e;->s1:Lt3/c;

    .line 19
    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    invoke-virtual {v0}, Lt3/c;->e()V

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    iget-object v0, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    if-eqz v2, :cond_1

    .line 40
    .line 41
    :try_start_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    goto :goto_0

    .line 49
    :catchall_0
    move-exception v0

    .line 50
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 54
    iput-boolean v0, p0, Lt3/e;->P0:Z

    .line 55
    .line 56
    iget-object v0, p0, Lt3/e;->S0:Landroid/widget/FrameLayout;

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    if-eq v0, p1, :cond_3

    .line 61
    .line 62
    instance-of p1, v0, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 63
    .line 64
    if-eqz p1, :cond_2

    .line 65
    .line 66
    check-cast v0, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 67
    .line 68
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/BubbleTextView;->p0()V

    .line 69
    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_2
    instance-of p1, v0, Lcom/anagh/openliquid/internal/a2;

    .line 73
    .line 74
    if-eqz p1, :cond_3

    .line 75
    .line 76
    check-cast v0, Lcom/anagh/openliquid/internal/a2;

    .line 77
    .line 78
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/a2;->a()V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/a2;->h(Z)V

    .line 82
    .line 83
    .line 84
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lt3/e;->r0()V

    .line 85
    .line 86
    .line 87
    return-void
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

.method public final q0(Lt3/f;I)V
    .locals 1

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 8
    .line 9
    .line 10
    iget-boolean v0, p0, Lt3/e;->Z0:Z

    .line 11
    .line 12
    invoke-virtual {p1, v0}, Lt3/f;->setDarkMode(Z)V

    .line 13
    .line 14
    .line 15
    iget-object v0, p0, Lt3/e;->c1:Landroid/widget/FrameLayout$LayoutParams;

    .line 16
    .line 17
    invoke-virtual {p0, p1, p2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 18
    .line 19
    .line 20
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

.method public final r0()V
    .locals 6

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lt3/e;->i1:Lt3/f;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    goto :goto_3

    .line 15
    :cond_0
    :goto_0
    iget-object v0, p0, Lt3/e;->j1:[Lt3/f;

    .line 16
    .line 17
    array-length v2, v0

    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v4, 0x0

    .line 20
    :goto_1
    if-ge v4, v2, :cond_2

    .line 21
    .line 22
    aget-object v5, v0, v4

    .line 23
    .line 24
    if-eqz v5, :cond_1

    .line 25
    .line 26
    invoke-virtual {v5, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    iget-object v5, v5, Lt3/f;->k:Landroidx/appcompat/widget/AppCompatImageView;

    .line 30
    .line 31
    invoke-virtual {v5, v1}, Landroidx/appcompat/widget/AppCompatImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    iget-object v0, p0, Lt3/e;->g1:Lt3/f;

    .line 38
    .line 39
    if-eqz v0, :cond_4

    .line 40
    .line 41
    iget-object v1, p0, Lt3/e;->e1:Lt3/f;

    .line 42
    .line 43
    if-eqz v1, :cond_4

    .line 44
    .line 45
    iget-object v1, p0, Lt3/e;->d1:Lt3/f;

    .line 46
    .line 47
    if-eqz v1, :cond_4

    .line 48
    .line 49
    iget-object v1, p0, Lt3/e;->f1:Lt3/f;

    .line 50
    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    iget-object v1, p0, Lt3/e;->h1:Lt3/f;

    .line 54
    .line 55
    if-nez v1, :cond_3

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_3
    invoke-virtual {p0, v0, v3}, Lt3/e;->q0(Lt3/f;I)V

    .line 59
    .line 60
    .line 61
    iget-object v0, p0, Lt3/e;->e1:Lt3/f;

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    invoke-virtual {p0, v0, v1}, Lt3/e;->q0(Lt3/f;I)V

    .line 65
    .line 66
    .line 67
    iget-object v0, p0, Lt3/e;->d1:Lt3/f;

    .line 68
    .line 69
    const/4 v1, 0x2

    .line 70
    invoke-virtual {p0, v0, v1}, Lt3/e;->q0(Lt3/f;I)V

    .line 71
    .line 72
    .line 73
    iget-object v0, p0, Lt3/e;->f1:Lt3/f;

    .line 74
    .line 75
    const/4 v1, 0x3

    .line 76
    invoke-virtual {p0, v0, v1}, Lt3/e;->q0(Lt3/f;I)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, Lt3/e;->h1:Lt3/f;

    .line 80
    .line 81
    const/4 v1, 0x4

    .line 82
    invoke-virtual {p0, v0, v1}, Lt3/e;->q0(Lt3/f;I)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_4
    :goto_2
    invoke-virtual {p0}, Lt3/e;->i0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    return-void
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

.method public final s0(Lcom/anagh/openliquid/internal/BubbleTextView;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v6, p1

    .line 4
    .line 5
    iget-object v7, v1, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    if-eqz v7, :cond_9

    .line 8
    .line 9
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_8

    .line 16
    .line 17
    :cond_0
    :try_start_0
    invoke-virtual/range {p0 .. p1}, Lt3/e;->p0(Landroid/widget/FrameLayout;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/BubbleTextView;->getShortcutInfoList()Ljava/util/List;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lt3/e;->o0(Ljava/util/List;)Ljava/util/ArrayList;

    .line 25
    .line 26
    .line 27
    move-result-object v8

    .line 28
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    move-object v9, v0

    .line 33
    check-cast v9, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 34
    .line 35
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 36
    .line 37
    .line 38
    move-result v2

    .line 39
    const/4 v0, 0x5

    .line 40
    if-nez v2, :cond_1

    .line 41
    .line 42
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    add-int/2addr v0, v3

    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    goto/16 :goto_7

    .line 50
    .line 51
    :cond_1
    :goto_0
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 52
    .line 53
    .line 54
    move-result-object v3

    .line 55
    const v4, 0x7f070305

    .line 56
    .line 57
    .line 58
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 59
    .line 60
    .line 61
    move-result v3

    .line 62
    mul-int v0, v0, v3

    .line 63
    .line 64
    const/4 v3, 0x1

    .line 65
    sub-int/2addr v0, v3

    .line 66
    iput v0, v9, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 67
    .line 68
    invoke-virtual {v1, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 69
    .line 70
    .line 71
    iput-object v6, v1, Lt3/e;->S0:Landroid/widget/FrameLayout;

    .line 72
    .line 73
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/BubbleTextView;->getLocationIcon()[I

    .line 74
    .line 75
    .line 76
    move-result-object v4

    .line 77
    const/4 v10, 0x0

    .line 78
    aget v5, v4, v10

    .line 79
    .line 80
    aget v4, v4, v3

    .line 81
    .line 82
    iget v11, v1, Lt3/e;->V0:I

    .line 83
    .line 84
    div-int/lit8 v11, v11, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 85
    .line 86
    iget v12, v1, Lt3/e;->X0:I

    .line 87
    .line 88
    const/4 v13, 0x0

    .line 89
    const/high16 v14, 0x40000000    # 2.0f

    .line 90
    .line 91
    if-ge v5, v11, :cond_3

    .line 92
    .line 93
    :try_start_1
    iget v11, v1, Lt3/e;->W0:I

    .line 94
    .line 95
    div-int/lit8 v11, v11, 0x2

    .line 96
    .line 97
    if-ge v4, v11, :cond_2

    .line 98
    .line 99
    iget v11, v1, Lt3/e;->T0:I

    .line 100
    .line 101
    add-int/2addr v4, v11

    .line 102
    iget v15, v1, Lt3/e;->U0:I

    .line 103
    .line 104
    add-int/2addr v4, v15

    .line 105
    int-to-float v11, v11

    .line 106
    div-float/2addr v11, v14

    .line 107
    invoke-virtual {v1, v11}, Landroid/view/View;->setPivotX(F)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {v1, v13}, Landroid/view/View;->setPivotY(F)V

    .line 111
    .line 112
    .line 113
    move v11, v5

    .line 114
    const/4 v13, 0x1

    .line 115
    :goto_1
    const/high16 v16, 0x40000000    # 2.0f

    .line 116
    .line 117
    goto :goto_2

    .line 118
    :cond_2
    sub-int/2addr v4, v0

    .line 119
    iget v11, v1, Lt3/e;->U0:I

    .line 120
    .line 121
    sub-int/2addr v4, v11

    .line 122
    iget v11, v1, Lt3/e;->T0:I

    .line 123
    .line 124
    int-to-float v11, v11

    .line 125
    div-float/2addr v11, v14

    .line 126
    invoke-virtual {v1, v11}, Landroid/view/View;->setPivotX(F)V

    .line 127
    .line 128
    .line 129
    int-to-float v11, v0

    .line 130
    invoke-virtual {v1, v11}, Landroid/view/View;->setPivotY(F)V

    .line 131
    .line 132
    .line 133
    move v11, v5

    .line 134
    const/4 v13, 0x0

    .line 135
    goto :goto_1

    .line 136
    :cond_3
    sub-int v11, v5, v12

    .line 137
    .line 138
    iget v15, v1, Lt3/e;->T0:I

    .line 139
    .line 140
    add-int/2addr v11, v15

    .line 141
    const/high16 v16, 0x40000000    # 2.0f

    .line 142
    .line 143
    iget v14, v1, Lt3/e;->W0:I

    .line 144
    .line 145
    div-int/lit8 v14, v14, 0x2

    .line 146
    .line 147
    if-ge v4, v14, :cond_4

    .line 148
    .line 149
    add-int/2addr v4, v15

    .line 150
    iget v14, v1, Lt3/e;->U0:I

    .line 151
    .line 152
    add-int/2addr v4, v14

    .line 153
    int-to-float v14, v12

    .line 154
    int-to-float v15, v15

    .line 155
    div-float v15, v15, v16

    .line 156
    .line 157
    sub-float/2addr v14, v15

    .line 158
    invoke-virtual {v1, v14}, Landroid/view/View;->setPivotX(F)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v1, v13}, Landroid/view/View;->setPivotY(F)V

    .line 162
    .line 163
    .line 164
    const/4 v13, 0x1

    .line 165
    goto :goto_2

    .line 166
    :cond_4
    sub-int/2addr v4, v0

    .line 167
    iget v13, v1, Lt3/e;->U0:I

    .line 168
    .line 169
    sub-int/2addr v4, v13

    .line 170
    int-to-float v13, v12

    .line 171
    int-to-float v14, v15

    .line 172
    div-float v14, v14, v16

    .line 173
    .line 174
    sub-float/2addr v13, v14

    .line 175
    invoke-virtual {v1, v13}, Landroid/view/View;->setPivotX(F)V

    .line 176
    .line 177
    .line 178
    int-to-float v13, v0

    .line 179
    invoke-virtual {v1, v13}, Landroid/view/View;->setPivotY(F)V

    .line 180
    .line 181
    .line 182
    const/4 v13, 0x0

    .line 183
    :goto_2
    iput-boolean v13, v1, Lt3/e;->m1:Z

    .line 184
    .line 185
    iget v14, v1, Lt3/e;->T0:I

    .line 186
    .line 187
    div-int/lit8 v14, v14, 0x2

    .line 188
    .line 189
    add-int/2addr v5, v14

    .line 190
    iget v14, v1, Lt3/e;->V0:I

    .line 191
    .line 192
    div-int/lit8 v14, v14, 0x2

    .line 193
    .line 194
    sub-int/2addr v5, v14

    .line 195
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 196
    .line 197
    .line 198
    move-result v5

    .line 199
    const/4 v14, 0x3

    .line 200
    if-ge v5, v14, :cond_5

    .line 201
    .line 202
    iget v5, v1, Lt3/e;->V0:I

    .line 203
    .line 204
    sub-int/2addr v5, v12

    .line 205
    div-int/lit8 v11, v5, 0x2

    .line 206
    .line 207
    int-to-float v5, v12

    .line 208
    div-float v5, v5, v16

    .line 209
    .line 210
    invoke-virtual {v1, v5}, Landroid/view/View;->setPivotX(F)V

    .line 211
    .line 212
    .line 213
    :cond_5
    iget v5, v1, Lt3/e;->W0:I

    .line 214
    .line 215
    sub-int/2addr v5, v0

    .line 216
    iget v0, v1, Lt3/e;->U0:I

    .line 217
    .line 218
    sub-int/2addr v5, v0

    .line 219
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 220
    .line 221
    .line 222
    move-result v0

    .line 223
    iget v5, v1, Lt3/e;->V0:I

    .line 224
    .line 225
    sub-int/2addr v5, v12

    .line 226
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 227
    .line 228
    .line 229
    move-result v5

    .line 230
    invoke-static {v11, v5}, Ljava/lang/Math;->min(II)I

    .line 231
    .line 232
    .line 233
    move-result v5

    .line 234
    invoke-static {v10, v5}, Ljava/lang/Math;->max(II)I

    .line 235
    .line 236
    .line 237
    move-result v5

    .line 238
    iput v5, v9, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->b:I

    .line 239
    .line 240
    invoke-static {v4, v0}, Ljava/lang/Math;->min(II)I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    invoke-static {v10, v0}, Ljava/lang/Math;->max(II)I

    .line 245
    .line 246
    .line 247
    move-result v0

    .line 248
    iput v0, v9, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 249
    .line 250
    invoke-virtual {v1, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 251
    .line 252
    .line 253
    :try_start_2
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 254
    .line 255
    .line 256
    move-result-object v0

    .line 257
    invoke-virtual {v0, v1, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 258
    .line 259
    .line 260
    iput-boolean v3, v1, Lt3/e;->P0:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 261
    .line 262
    goto :goto_3

    .line 263
    :catchall_1
    move-exception v0

    .line 264
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    :goto_3
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->e:Z

    .line 268
    .line 269
    if-eqz v0, :cond_8

    .line 270
    .line 271
    if-nez v2, :cond_8

    .line 272
    .line 273
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 274
    .line 275
    .line 276
    iget v0, v1, Lt3/e;->w1:I

    .line 277
    .line 278
    add-int/lit8 v2, v0, 0x1

    .line 279
    .line 280
    iput v2, v1, Lt3/e;->w1:I

    .line 281
    .line 282
    const/4 v11, 0x0

    .line 283
    :goto_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-ge v11, v0, :cond_8

    .line 288
    .line 289
    invoke-virtual {v8, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    invoke-static {v0}, LQ/a;->b(Ljava/lang/Object;)Landroid/content/pm/ShortcutInfo;

    .line 294
    .line 295
    .line 296
    move-result-object v3

    .line 297
    iget-object v0, v1, Lt3/e;->j1:[Lt3/f;

    .line 298
    .line 299
    aget-object v4, v0, v11

    .line 300
    .line 301
    if-nez v4, :cond_6

    .line 302
    .line 303
    new-instance v4, Lt3/f;

    .line 304
    .line 305
    iget-boolean v5, v1, Lt3/e;->Z0:Z

    .line 306
    .line 307
    invoke-direct {v4, v7, v5, v10}, Lt3/f;-><init>(Landroid/content/Context;ZZ)V

    .line 308
    .line 309
    .line 310
    aput-object v4, v0, v11

    .line 311
    .line 312
    goto :goto_5

    .line 313
    :cond_6
    iget-boolean v0, v1, Lt3/e;->Z0:Z

    .line 314
    .line 315
    invoke-virtual {v4, v0}, Lt3/f;->a(Z)V

    .line 316
    .line 317
    .line 318
    :goto_5
    invoke-static {v3}, LQ/a;->d(Landroid/content/pm/ShortcutInfo;)Ljava/lang/CharSequence;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    invoke-virtual {v4, v0}, Lt3/f;->setText(Ljava/lang/CharSequence;)V

    .line 323
    .line 324
    .line 325
    new-instance v0, LB3/w;

    .line 326
    .line 327
    const/16 v5, 0x10

    .line 328
    .line 329
    invoke-direct {v0, v5, v1, v3}, LB3/w;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {v4, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 333
    .line 334
    .line 335
    iget-object v0, v1, Lt3/e;->c1:Landroid/widget/FrameLayout$LayoutParams;

    .line 336
    .line 337
    if-eqz v13, :cond_7

    .line 338
    .line 339
    :try_start_4
    invoke-virtual {v1, v4, v10, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 340
    .line 341
    .line 342
    goto :goto_6

    .line 343
    :cond_7
    invoke-virtual {v1, v4, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 344
    .line 345
    .line 346
    :goto_6
    iget-object v12, v1, Lt3/e;->u1:Landroid/os/Handler;

    .line 347
    .line 348
    new-instance v0, LD3/i;

    .line 349
    .line 350
    const/4 v5, 0x2

    .line 351
    invoke-direct/range {v0 .. v5}, LD3/i;-><init>(Landroid/widget/FrameLayout;ILjava/lang/Object;Ljava/lang/Object;I)V

    .line 352
    .line 353
    .line 354
    invoke-virtual {v12, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 355
    .line 356
    .line 357
    add-int/lit8 v11, v11, 0x1

    .line 358
    .line 359
    goto :goto_4

    .line 360
    :cond_8
    iget v0, v9, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->b:I

    .line 361
    .line 362
    iget v2, v9, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 363
    .line 364
    invoke-virtual {v1, v0, v2, v6}, Lt3/e;->n0(IILandroid/widget/FrameLayout;)V

    .line 365
    .line 366
    .line 367
    iget-object v0, v1, Lt3/e;->s1:Lt3/c;

    .line 368
    .line 369
    iget-boolean v2, v1, Lt3/e;->m1:Z

    .line 370
    .line 371
    invoke-virtual {v0, v2}, Lt3/c;->b(Z)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 372
    .line 373
    .line 374
    goto :goto_8

    .line 375
    :goto_7
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 376
    .line 377
    .line 378
    :cond_9
    :goto_8
    return-void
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

.method public setOnListenerFloatingMenu(Lt3/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt3/e;->z1:Lt3/d;

    .line 2
    .line 3
    return-void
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

.method public setSuppressDrawForCapture(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lt3/e;->p1:Z

    .line 2
    .line 3
    return-void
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

.method public final t0(Lcom/anagh/openliquid/internal/a2;)V
    .locals 13

    .line 1
    iget-object v0, p0, Lt3/e;->Q0:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_5

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto/16 :goto_4

    .line 12
    .line 13
    :cond_0
    :try_start_0
    invoke-virtual {p0, p1}, Lt3/e;->p0(Landroid/widget/FrameLayout;)V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lt3/e;->g1:Lt3/f;

    .line 17
    .line 18
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lt3/e;->e1:Lt3/f;

    .line 22
    .line 23
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 24
    .line 25
    .line 26
    iget-object v1, p0, Lt3/e;->f1:Lt3/f;

    .line 27
    .line 28
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lt3/e;->i1:Lt3/f;

    .line 32
    .line 33
    const/4 v2, 0x0

    .line 34
    const/4 v3, 0x0

    .line 35
    if-nez v1, :cond_1

    .line 36
    .line 37
    new-instance v1, Lt3/f;

    .line 38
    .line 39
    iget-boolean v4, p0, Lt3/e;->Z0:Z

    .line 40
    .line 41
    invoke-direct {v1, v0, v4, v3}, Lt3/f;-><init>(Landroid/content/Context;ZZ)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lt3/e;->i1:Lt3/f;

    .line 45
    .line 46
    const v4, 0x7f1200a7

    .line 47
    .line 48
    .line 49
    invoke-virtual {v1, v4}, Lt3/f;->setText(I)V

    .line 50
    .line 51
    .line 52
    iget-object v1, p0, Lt3/e;->i1:Lt3/f;

    .line 53
    .line 54
    const v4, 0x7f080156

    .line 55
    .line 56
    .line 57
    invoke-virtual {v1, v4}, Lt3/f;->setIcon(I)V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :catchall_0
    move-exception p1

    .line 62
    goto/16 :goto_3

    .line 63
    .line 64
    :cond_1
    const/high16 v4, 0x3f800000    # 1.0f

    .line 65
    .line 66
    invoke-virtual {v1, v4}, Landroid/view/View;->setAlpha(F)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lt3/e;->i1:Lt3/f;

    .line 70
    .line 71
    invoke-virtual {v1, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 72
    .line 73
    .line 74
    iget-object v1, p0, Lt3/e;->i1:Lt3/f;

    .line 75
    .line 76
    iget-boolean v4, p0, Lt3/e;->Z0:Z

    .line 77
    .line 78
    invoke-virtual {v1, v4}, Lt3/f;->setDarkMode(Z)V

    .line 79
    .line 80
    .line 81
    :goto_0
    iget-object v1, p0, Lt3/e;->i1:Lt3/f;

    .line 82
    .line 83
    new-instance v4, LB3/w;

    .line 84
    .line 85
    const/16 v5, 0xf

    .line 86
    .line 87
    invoke-direct {v4, v5, p0, p1}, LB3/w;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v1, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 91
    .line 92
    .line 93
    iget-object v1, p0, Lt3/e;->i1:Lt3/f;

    .line 94
    .line 95
    iget-object v4, p0, Lt3/e;->c1:Landroid/widget/FrameLayout$LayoutParams;

    .line 96
    .line 97
    invoke-virtual {p0, v1, v3, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p1, v3}, Lcom/anagh/openliquid/internal/a2;->h(Z)V

    .line 101
    .line 102
    .line 103
    iput-object p1, p0, Lt3/e;->S0:Landroid/widget/FrameLayout;

    .line 104
    .line 105
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    const v4, 0x7f070305

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    mul-int/lit8 v1, v1, 0x3

    .line 117
    .line 118
    const/4 v4, 0x1

    .line 119
    sub-int/2addr v1, v4

    .line 120
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 121
    .line 122
    .line 123
    move-result-object v5

    .line 124
    check-cast v5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 125
    .line 126
    iput v1, v5, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 127
    .line 128
    invoke-virtual {p0, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a2;->getLocationWidget()[I

    .line 132
    .line 133
    .line 134
    move-result-object v6

    .line 135
    aget v7, v6, v3

    .line 136
    .line 137
    aget v6, v6, v4

    .line 138
    .line 139
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 140
    .line 141
    .line 142
    move-result v8

    .line 143
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    iget v10, p1, Lcom/anagh/openliquid/internal/a2;->u:I

    .line 148
    .line 149
    sub-int/2addr v9, v10

    .line 150
    iget v10, p0, Lt3/e;->V0:I

    .line 151
    .line 152
    div-int/lit8 v10, v10, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    .line 154
    iget v11, p0, Lt3/e;->X0:I

    .line 155
    .line 156
    const/high16 v12, 0x40000000    # 2.0f

    .line 157
    .line 158
    if-ge v7, v10, :cond_3

    .line 159
    .line 160
    :try_start_1
    iget v10, p0, Lt3/e;->W0:I

    .line 161
    .line 162
    div-int/lit8 v10, v10, 0x2

    .line 163
    .line 164
    if-ge v6, v10, :cond_2

    .line 165
    .line 166
    add-int/2addr v6, v9

    .line 167
    iget v9, p0, Lt3/e;->U0:I

    .line 168
    .line 169
    add-int/2addr v6, v9

    .line 170
    int-to-float v8, v8

    .line 171
    div-float/2addr v8, v12

    .line 172
    invoke-virtual {p0, v8}, Landroid/view/View;->setPivotX(F)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0, v2}, Landroid/view/View;->setPivotY(F)V

    .line 176
    .line 177
    .line 178
    iput-boolean v4, p0, Lt3/e;->m1:Z

    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_2
    sub-int/2addr v6, v1

    .line 182
    iget v2, p0, Lt3/e;->U0:I

    .line 183
    .line 184
    sub-int/2addr v6, v2

    .line 185
    int-to-float v2, v8

    .line 186
    div-float/2addr v2, v12

    .line 187
    invoke-virtual {p0, v2}, Landroid/view/View;->setPivotX(F)V

    .line 188
    .line 189
    .line 190
    int-to-float v2, v1

    .line 191
    invoke-virtual {p0, v2}, Landroid/view/View;->setPivotY(F)V

    .line 192
    .line 193
    .line 194
    iput-boolean v3, p0, Lt3/e;->m1:Z

    .line 195
    .line 196
    goto :goto_1

    .line 197
    :cond_3
    sub-int/2addr v7, v11

    .line 198
    add-int/2addr v7, v8

    .line 199
    iget v10, p0, Lt3/e;->W0:I

    .line 200
    .line 201
    div-int/lit8 v10, v10, 0x2

    .line 202
    .line 203
    if-ge v6, v10, :cond_4

    .line 204
    .line 205
    add-int/2addr v6, v9

    .line 206
    iget v9, p0, Lt3/e;->U0:I

    .line 207
    .line 208
    add-int/2addr v6, v9

    .line 209
    int-to-float v9, v11

    .line 210
    int-to-float v8, v8

    .line 211
    div-float/2addr v8, v12

    .line 212
    sub-float/2addr v9, v8

    .line 213
    invoke-virtual {p0, v9}, Landroid/view/View;->setPivotX(F)V

    .line 214
    .line 215
    .line 216
    invoke-virtual {p0, v2}, Landroid/view/View;->setPivotY(F)V

    .line 217
    .line 218
    .line 219
    iput-boolean v4, p0, Lt3/e;->m1:Z

    .line 220
    .line 221
    goto :goto_1

    .line 222
    :cond_4
    sub-int/2addr v6, v1

    .line 223
    iget v2, p0, Lt3/e;->U0:I

    .line 224
    .line 225
    sub-int/2addr v6, v2

    .line 226
    int-to-float v2, v11

    .line 227
    int-to-float v8, v8

    .line 228
    div-float/2addr v8, v12

    .line 229
    sub-float/2addr v2, v8

    .line 230
    invoke-virtual {p0, v2}, Landroid/view/View;->setPivotX(F)V

    .line 231
    .line 232
    .line 233
    int-to-float v2, v1

    .line 234
    invoke-virtual {p0, v2}, Landroid/view/View;->setPivotY(F)V

    .line 235
    .line 236
    .line 237
    iput-boolean v3, p0, Lt3/e;->m1:Z

    .line 238
    .line 239
    :goto_1
    iget v2, p0, Lt3/e;->W0:I

    .line 240
    .line 241
    sub-int/2addr v2, v1

    .line 242
    iget v1, p0, Lt3/e;->U0:I

    .line 243
    .line 244
    sub-int/2addr v2, v1

    .line 245
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 246
    .line 247
    .line 248
    move-result v1

    .line 249
    iget v2, p0, Lt3/e;->V0:I

    .line 250
    .line 251
    sub-int/2addr v2, v11

    .line 252
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 253
    .line 254
    .line 255
    move-result v2

    .line 256
    invoke-static {v7, v2}, Ljava/lang/Math;->min(II)I

    .line 257
    .line 258
    .line 259
    move-result v2

    .line 260
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 261
    .line 262
    .line 263
    move-result v2

    .line 264
    iput v2, v5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->b:I

    .line 265
    .line 266
    invoke-static {v6, v1}, Ljava/lang/Math;->min(II)I

    .line 267
    .line 268
    .line 269
    move-result v1

    .line 270
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 271
    .line 272
    .line 273
    move-result v1

    .line 274
    iput v1, v5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 275
    .line 276
    invoke-virtual {p0, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 277
    .line 278
    .line 279
    :try_start_2
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 280
    .line 281
    .line 282
    move-result-object v0

    .line 283
    invoke-virtual {v0, p0, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 284
    .line 285
    .line 286
    iput-boolean v4, p0, Lt3/e;->P0:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 287
    .line 288
    goto :goto_2

    .line 289
    :catchall_1
    move-exception v0

    .line 290
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 291
    .line 292
    .line 293
    :goto_2
    iget v0, v5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->b:I

    .line 294
    .line 295
    iget v1, v5, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 296
    .line 297
    invoke-virtual {p0, v0, v1, p1}, Lt3/e;->n0(IILandroid/widget/FrameLayout;)V

    .line 298
    .line 299
    .line 300
    iget-object p1, p0, Lt3/e;->s1:Lt3/c;

    .line 301
    .line 302
    iget-boolean v0, p0, Lt3/e;->m1:Z

    .line 303
    .line 304
    invoke-virtual {p1, v0}, Lt3/c;->b(Z)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 305
    .line 306
    .line 307
    goto :goto_4

    .line 308
    :goto_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 309
    .line 310
    .line 311
    :cond_5
    :goto_4
    return-void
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

.method public final z()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    xor-int/lit8 v0, v0, 0x1

    .line 6
    .line 7
    return v0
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
