.class public Lcom/anagh/weather/utils/RangeSeekBar;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public A:Landroid/graphics/Point;

.field public B:Landroid/graphics/Point;

.field public C:I

.field public D:I

.field public E:I

.field public F:I

.field public final k:Landroid/graphics/Rect;

.field public final l:Landroid/graphics/Rect;

.field public m:Ljava/lang/String;

.field public n:Ljava/lang/String;

.field public o:I

.field public p:I

.field public final q:Landroid/graphics/Paint;

.field public final r:Landroid/graphics/Paint;

.field public s:Landroid/graphics/Paint;

.field public t:I

.field public u:I

.field public v:I

.field public w:I

.field public x:I

.field public y:Z

.field public z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 9

    .line 1
    const-string v0, "context"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, p2, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 8
    .line 9
    .line 10
    new-instance v1, Landroid/graphics/Rect;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->k:Landroid/graphics/Rect;

    .line 16
    .line 17
    new-instance v1, Landroid/graphics/Rect;

    .line 18
    .line 19
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->l:Landroid/graphics/Rect;

    .line 23
    .line 24
    const-string v1, ""

    .line 25
    .line 26
    iput-object v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->m:Ljava/lang/String;

    .line 27
    .line 28
    iput-object v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->n:Ljava/lang/String;

    .line 29
    .line 30
    const v1, -0xffff01

    .line 31
    .line 32
    .line 33
    iput v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->o:I

    .line 34
    .line 35
    const/high16 v1, -0x10000

    .line 36
    .line 37
    iput v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->p:I

    .line 38
    .line 39
    new-instance v1, Landroid/graphics/Paint;

    .line 40
    .line 41
    const/4 v2, 0x1

    .line 42
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 43
    .line 44
    .line 45
    const/4 v3, -0x1

    .line 46
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 47
    .line 48
    .line 49
    sget-object v4, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 50
    .line 51
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 55
    .line 56
    .line 57
    move-result-object v4

    .line 58
    const v5, 0x7f0702fa

    .line 59
    .line 60
    .line 61
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    int-to-float v4, v4

    .line 66
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 67
    .line 68
    .line 69
    iput-object v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->q:Landroid/graphics/Paint;

    .line 70
    .line 71
    new-instance v1, Landroid/graphics/Paint;

    .line 72
    .line 73
    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 74
    .line 75
    .line 76
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 77
    .line 78
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 79
    .line 80
    .line 81
    iput-object v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->r:Landroid/graphics/Paint;

    .line 82
    .line 83
    new-instance v1, Landroid/graphics/RectF;

    .line 84
    .line 85
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 86
    .line 87
    .line 88
    iput v2, p0, Lcom/anagh/weather/utils/RangeSeekBar;->C:I

    .line 89
    .line 90
    const/16 v1, 0x64

    .line 91
    .line 92
    iput v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->D:I

    .line 93
    .line 94
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    const v5, 0x7f0702fc

    .line 99
    .line 100
    .line 101
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    const v6, 0x7f0702fb

    .line 106
    .line 107
    .line 108
    invoke-virtual {v4, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 109
    .line 110
    .line 111
    move-result v4

    .line 112
    const v6, 0x7f0602b6

    .line 113
    .line 114
    .line 115
    invoke-static {p1, v6}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 116
    .line 117
    .line 118
    move-result v6

    .line 119
    const v7, 0x7f0602b7

    .line 120
    .line 121
    .line 122
    invoke-static {p1, v7}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    .line 127
    .line 128
    .line 129
    move-result-object p1

    .line 130
    sget-object v8, Lcom/anagh/openliquid/g;->u:[I

    .line 131
    .line 132
    invoke-virtual {p1, p2, v8, v0, v0}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 133
    .line 134
    .line 135
    move-result-object p1

    .line 136
    const-string p2, "obtainStyledAttributes(...)"

    .line 137
    .line 138
    invoke-static {p1, p2}, LI4/d;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 139
    .line 140
    .line 141
    const/4 p2, 0x2

    .line 142
    :try_start_0
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 143
    .line 144
    .line 145
    move-result v1

    .line 146
    invoke-virtual {p0, v1}, Lcom/anagh/weather/utils/RangeSeekBar;->setMax(I)V

    .line 147
    .line 148
    .line 149
    const/4 v1, 0x6

    .line 150
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 151
    .line 152
    .line 153
    move-result v1

    .line 154
    invoke-virtual {p0, v1}, Lcom/anagh/weather/utils/RangeSeekBar;->setMinRange(I)V

    .line 155
    .line 156
    .line 157
    const/16 v1, 0xa

    .line 158
    .line 159
    invoke-virtual {p1, v1, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    iput v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->x:I

    .line 164
    .line 165
    const/16 v1, 0x10

    .line 166
    .line 167
    invoke-virtual {p1, v1, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 168
    .line 169
    .line 170
    move-result v1

    .line 171
    iput v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->t:I

    .line 172
    .line 173
    const/16 v1, 0xf

    .line 174
    .line 175
    invoke-virtual {p1, v1, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 176
    .line 177
    .line 178
    move-result v1

    .line 179
    iput v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->u:I

    .line 180
    .line 181
    const/16 v1, 0xb

    .line 182
    .line 183
    invoke-virtual {p1, v1, v6}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    iput v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->v:I

    .line 188
    .line 189
    const/16 v1, 0xd

    .line 190
    .line 191
    invoke-virtual {p1, v1, v7}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    iput v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->w:I

    .line 196
    .line 197
    const/16 v1, 0x8

    .line 198
    .line 199
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    const/16 v4, 0x9

    .line 204
    .line 205
    invoke-virtual {p1, v4, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 206
    .line 207
    .line 208
    move-result v4

    .line 209
    new-instance v5, Landroid/graphics/Point;

    .line 210
    .line 211
    invoke-direct {v5, v1, v4}, Landroid/graphics/Point;-><init>(II)V

    .line 212
    .line 213
    .line 214
    iput-object v5, p0, Lcom/anagh/weather/utils/RangeSeekBar;->A:Landroid/graphics/Point;

    .line 215
    .line 216
    const/4 v1, 0x4

    .line 217
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 218
    .line 219
    .line 220
    move-result v1

    .line 221
    const/4 v4, 0x5

    .line 222
    invoke-virtual {p1, v4, v0}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 223
    .line 224
    .line 225
    move-result v4

    .line 226
    new-instance v5, Landroid/graphics/Point;

    .line 227
    .line 228
    invoke-direct {v5, v1, v4}, Landroid/graphics/Point;-><init>(II)V

    .line 229
    .line 230
    .line 231
    iput-object v5, p0, Lcom/anagh/weather/utils/RangeSeekBar;->B:Landroid/graphics/Point;

    .line 232
    .line 233
    const/16 v1, 0xc

    .line 234
    .line 235
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 236
    .line 237
    .line 238
    move-result v1

    .line 239
    iput-boolean v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->y:Z

    .line 240
    .line 241
    const/16 v1, 0xe

    .line 242
    .line 243
    invoke-virtual {p1, v1, v2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 244
    .line 245
    .line 246
    move-result v1

    .line 247
    iput-boolean v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->z:Z

    .line 248
    .line 249
    invoke-virtual {p1, v2, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    invoke-virtual {p1, v0, v3}, Landroid/content/res/TypedArray;->getInteger(II)I

    .line 254
    .line 255
    .line 256
    move-result v4

    .line 257
    if-eq v1, v3, :cond_0

    .line 258
    .line 259
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 260
    .line 261
    .line 262
    move-result v0

    .line 263
    iput v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->E:I

    .line 264
    .line 265
    invoke-virtual {p0, v2}, Lcom/anagh/weather/utils/RangeSeekBar;->b(I)V

    .line 266
    .line 267
    .line 268
    goto :goto_0

    .line 269
    :catchall_0
    move-exception p2

    .line 270
    goto :goto_1

    .line 271
    :cond_0
    :goto_0
    if-eq v4, v3, :cond_1

    .line 272
    .line 273
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->D:I

    .line 274
    .line 275
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    iput v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->F:I

    .line 280
    .line 281
    invoke-virtual {p0, p2}, Lcom/anagh/weather/utils/RangeSeekBar;->b(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 282
    .line 283
    .line 284
    :cond_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 285
    .line 286
    .line 287
    return-void

    .line 288
    :goto_1
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 289
    .line 290
    .line 291
    throw p2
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
.end method

.method public static a(IFI)I
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    new-array v1, v0, [F

    .line 3
    .line 4
    new-array v2, v0, [F

    .line 5
    .line 6
    invoke-static {p0, v1}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v2}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 10
    .line 11
    .line 12
    const/4 p0, 0x0

    .line 13
    :goto_0
    if-ge p0, v0, :cond_0

    .line 14
    .line 15
    aget p2, v1, p0

    .line 16
    .line 17
    aget v3, v2, p0

    .line 18
    .line 19
    invoke-static {v3, p2, p1, p2}, Lw3/a0;->a(FFFF)F

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    aput p2, v2, p0

    .line 24
    .line 25
    add-int/lit8 p0, p0, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-static {v2}, Landroid/graphics/Color;->HSVToColor([F)I

    .line 29
    .line 30
    .line 31
    move-result p0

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
.end method

.method private final setMaxThumbValue(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->D:I

    .line 2
    .line 3
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->F:I

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-virtual {p0, p1}, Lcom/anagh/weather/utils/RangeSeekBar;->b(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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

.method private final setMinThumbValue(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->E:I

    .line 7
    .line 8
    const/4 p1, 0x1

    .line 9
    invoke-virtual {p0, p1}, Lcom/anagh/weather/utils/RangeSeekBar;->b(I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 13
    .line 14
    .line 15
    return-void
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


# virtual methods
.method public final b(I)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    if-eq p1, v0, :cond_1

    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    if-eq p1, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->F:I

    .line 9
    .line 10
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->E:I

    .line 11
    .line 12
    iget v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->C:I

    .line 13
    .line 14
    add-int/2addr v0, v1

    .line 15
    if-gt p1, v0, :cond_2

    .line 16
    .line 17
    sub-int/2addr p1, v1

    .line 18
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->E:I

    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->E:I

    .line 22
    .line 23
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->F:I

    .line 24
    .line 25
    iget v1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->C:I

    .line 26
    .line 27
    sub-int/2addr v0, v1

    .line 28
    if-le p1, v0, :cond_2

    .line 29
    .line 30
    add-int/2addr p1, v1

    .line 31
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->F:I

    .line 32
    .line 33
    :cond_2
    :goto_0
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final c(IIII)V
    .locals 7

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/16 v1, 0xb0

    .line 6
    .line 7
    invoke-static {v1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    const/4 v2, 0x2

    .line 12
    new-array v3, v2, [Ljava/lang/Object;

    .line 13
    .line 14
    const/4 v4, 0x0

    .line 15
    aput-object v0, v3, v4

    .line 16
    .line 17
    const/4 v0, 0x1

    .line 18
    aput-object v1, v3, v0

    .line 19
    .line 20
    invoke-static {v3, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    const-string v5, "%s%s"

    .line 25
    .line 26
    invoke-static {v5, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    iput-object v3, p0, Lcom/anagh/weather/utils/RangeSeekBar;->m:Ljava/lang/String;

    .line 31
    .line 32
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    new-array v6, v2, [Ljava/lang/Object;

    .line 37
    .line 38
    aput-object v3, v6, v4

    .line 39
    .line 40
    aput-object v1, v6, v0

    .line 41
    .line 42
    invoke-static {v6, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    invoke-static {v5, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->n:Ljava/lang/String;

    .line 51
    .line 52
    sub-int/2addr p4, p3

    .line 53
    invoke-virtual {p0, p4}, Lcom/anagh/weather/utils/RangeSeekBar;->setMax(I)V

    .line 54
    .line 55
    .line 56
    sub-int p4, p1, p3

    .line 57
    .line 58
    invoke-direct {p0, p4}, Lcom/anagh/weather/utils/RangeSeekBar;->setMinThumbValue(I)V

    .line 59
    .line 60
    .line 61
    sub-int p3, p2, p3

    .line 62
    .line 63
    invoke-direct {p0, p3}, Lcom/anagh/weather/utils/RangeSeekBar;->setMaxThumbValue(I)V

    .line 64
    .line 65
    .line 66
    const-string p3, "#7BD2FF"

    .line 67
    .line 68
    invoke-static {p3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    const-string v0, "#FF0000"

    .line 73
    .line 74
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    add-int/lit8 p1, p1, 0x32

    .line 79
    .line 80
    int-to-float p1, p1

    .line 81
    const/high16 v2, 0x42c80000    # 100.0f

    .line 82
    .line 83
    div-float/2addr p1, v2

    .line 84
    invoke-static {p4, p1, v1}, Lcom/anagh/weather/utils/RangeSeekBar;->a(IFI)I

    .line 85
    .line 86
    .line 87
    move-result p1

    .line 88
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->o:I

    .line 89
    .line 90
    invoke-static {p3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result p3

    .line 98
    add-int/lit8 p2, p2, 0x32

    .line 99
    .line 100
    int-to-float p2, p2

    .line 101
    div-float/2addr p2, v2

    .line 102
    invoke-static {p1, p2, p3}, Lcom/anagh/weather/utils/RangeSeekBar;->a(IFI)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->p:I

    .line 107
    .line 108
    return-void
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
.end method

.method public final getMax()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->D:I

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

.method public final getMaxThumbOffset()Landroid/graphics/Point;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->B:Landroid/graphics/Point;

    .line 2
    .line 3
    return-object v0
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

.method public final getMaxThumbValue()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->F:I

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

.method public final getMinRange()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->C:I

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

.method public final getMinThumbOffset()Landroid/graphics/Point;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->A:Landroid/graphics/Point;

    .line 2
    .line 3
    return-object v0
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

.method public final getMinThumbValue()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->E:I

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

.method public final getTouchRadius()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->x:I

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

.method public final getTrackColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->v:I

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

.method public final getTrackRoundedCaps()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->y:Z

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

.method public final getTrackSelectedColor()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->w:I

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

.method public final getTrackSelectedRoundedCaps()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->z:Z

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

.method public final getTrackSelectedThickness()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->u:I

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

.method public final getTrackThickness()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->t:I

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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const-string v2, "canvas"

    .line 6
    .line 7
    invoke-static {v1, v2}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getPaddingRight()I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    int-to-float v4, v4

    .line 26
    const/high16 v5, 0x40000000    # 2.0f

    .line 27
    .line 28
    div-float v9, v4, v5

    .line 29
    .line 30
    iget-object v4, v0, Lcom/anagh/weather/utils/RangeSeekBar;->q:Landroid/graphics/Paint;

    .line 31
    .line 32
    iget-object v6, v0, Lcom/anagh/weather/utils/RangeSeekBar;->m:Ljava/lang/String;

    .line 33
    .line 34
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    const/4 v8, 0x0

    .line 39
    iget-object v10, v0, Lcom/anagh/weather/utils/RangeSeekBar;->k:Landroid/graphics/Rect;

    .line 40
    .line 41
    invoke-virtual {v4, v6, v8, v7, v10}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v10}, Landroid/graphics/Rect;->width()I

    .line 45
    .line 46
    .line 47
    move-result v6

    .line 48
    int-to-float v6, v6

    .line 49
    const/high16 v7, 0x40400000    # 3.0f

    .line 50
    .line 51
    div-float/2addr v6, v7

    .line 52
    invoke-virtual {v10}, Landroid/graphics/Rect;->width()I

    .line 53
    .line 54
    .line 55
    move-result v7

    .line 56
    add-int/2addr v7, v2

    .line 57
    int-to-float v7, v7

    .line 58
    add-float v12, v7, v6

    .line 59
    .line 60
    iget-object v7, v0, Lcom/anagh/weather/utils/RangeSeekBar;->n:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 63
    .line 64
    .line 65
    move-result v11

    .line 66
    iget-object v13, v0, Lcom/anagh/weather/utils/RangeSeekBar;->l:Landroid/graphics/Rect;

    .line 67
    .line 68
    invoke-virtual {v4, v7, v8, v11, v13}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 72
    .line 73
    .line 74
    move-result v7

    .line 75
    sub-int/2addr v7, v3

    .line 76
    invoke-virtual {v13}, Landroid/graphics/Rect;->width()I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    sub-int/2addr v7, v3

    .line 81
    int-to-float v3, v7

    .line 82
    sub-float v14, v3, v6

    .line 83
    .line 84
    sub-float v3, v14, v12

    .line 85
    .line 86
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 87
    .line 88
    .line 89
    move-result v3

    .line 90
    iget v7, v0, Lcom/anagh/weather/utils/RangeSeekBar;->E:I

    .line 91
    .line 92
    int-to-float v7, v7

    .line 93
    iget v8, v0, Lcom/anagh/weather/utils/RangeSeekBar;->D:I

    .line 94
    .line 95
    int-to-float v11, v8

    .line 96
    div-float/2addr v7, v11

    .line 97
    mul-float v7, v7, v3

    .line 98
    .line 99
    add-float v19, v7, v12

    .line 100
    .line 101
    iget v7, v0, Lcom/anagh/weather/utils/RangeSeekBar;->F:I

    .line 102
    .line 103
    int-to-float v7, v7

    .line 104
    int-to-float v8, v8

    .line 105
    div-float/2addr v7, v8

    .line 106
    mul-float v7, v7, v3

    .line 107
    .line 108
    add-float v20, v7, v12

    .line 109
    .line 110
    iget-object v3, v0, Lcom/anagh/weather/utils/RangeSeekBar;->m:Ljava/lang/String;

    .line 111
    .line 112
    int-to-float v2, v2

    .line 113
    invoke-virtual {v10}, Landroid/graphics/Rect;->width()I

    .line 114
    .line 115
    .line 116
    move-result v7

    .line 117
    int-to-float v7, v7

    .line 118
    div-float/2addr v7, v5

    .line 119
    add-float/2addr v7, v2

    .line 120
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 121
    .line 122
    .line 123
    move-result v2

    .line 124
    int-to-float v2, v2

    .line 125
    div-float/2addr v2, v5

    .line 126
    invoke-virtual {v4}, Landroid/graphics/Paint;->descent()F

    .line 127
    .line 128
    .line 129
    move-result v8

    .line 130
    invoke-virtual {v4}, Landroid/graphics/Paint;->ascent()F

    .line 131
    .line 132
    .line 133
    move-result v10

    .line 134
    add-float/2addr v10, v8

    .line 135
    const/4 v8, 0x2

    .line 136
    int-to-float v11, v8

    .line 137
    div-float/2addr v10, v11

    .line 138
    sub-float/2addr v2, v10

    .line 139
    invoke-virtual {v1, v3, v7, v2, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 140
    .line 141
    .line 142
    iget-object v2, v0, Lcom/anagh/weather/utils/RangeSeekBar;->n:Ljava/lang/String;

    .line 143
    .line 144
    add-float/2addr v6, v14

    .line 145
    invoke-virtual {v13}, Landroid/graphics/Rect;->width()I

    .line 146
    .line 147
    .line 148
    move-result v3

    .line 149
    int-to-float v3, v3

    .line 150
    div-float/2addr v3, v5

    .line 151
    add-float/2addr v3, v6

    .line 152
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 153
    .line 154
    .line 155
    move-result v6

    .line 156
    int-to-float v6, v6

    .line 157
    div-float/2addr v6, v5

    .line 158
    invoke-virtual {v4}, Landroid/graphics/Paint;->descent()F

    .line 159
    .line 160
    .line 161
    move-result v5

    .line 162
    invoke-virtual {v4}, Landroid/graphics/Paint;->ascent()F

    .line 163
    .line 164
    .line 165
    move-result v7

    .line 166
    add-float/2addr v7, v5

    .line 167
    div-float/2addr v7, v11

    .line 168
    sub-float/2addr v6, v7

    .line 169
    invoke-virtual {v1, v2, v3, v6, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 170
    .line 171
    .line 172
    iget-object v6, v0, Lcom/anagh/weather/utils/RangeSeekBar;->r:Landroid/graphics/Paint;

    .line 173
    .line 174
    iget v2, v0, Lcom/anagh/weather/utils/RangeSeekBar;->v:I

    .line 175
    .line 176
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 177
    .line 178
    .line 179
    iget v2, v0, Lcom/anagh/weather/utils/RangeSeekBar;->t:I

    .line 180
    .line 181
    int-to-float v2, v2

    .line 182
    iget-boolean v3, v0, Lcom/anagh/weather/utils/RangeSeekBar;->y:Z

    .line 183
    .line 184
    div-float v4, v2, v11

    .line 185
    .line 186
    move v5, v3

    .line 187
    sub-float v3, v9, v4

    .line 188
    .line 189
    move v7, v5

    .line 190
    add-float v5, v9, v4

    .line 191
    .line 192
    if-eqz v7, :cond_0

    .line 193
    .line 194
    move-object v8, v6

    .line 195
    move v6, v2

    .line 196
    sub-float v2, v12, v4

    .line 197
    .line 198
    add-float/2addr v4, v14

    .line 199
    move v7, v6

    .line 200
    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 201
    .line 202
    .line 203
    move v2, v12

    .line 204
    goto :goto_0

    .line 205
    :cond_0
    move v2, v12

    .line 206
    move v4, v14

    .line 207
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 208
    .line 209
    .line 210
    :goto_0
    iget-object v1, v0, Lcom/anagh/weather/utils/RangeSeekBar;->s:Landroid/graphics/Paint;

    .line 211
    .line 212
    if-nez v1, :cond_1

    .line 213
    .line 214
    new-instance v1, Landroid/graphics/Paint;

    .line 215
    .line 216
    const/4 v3, 0x1

    .line 217
    invoke-direct {v1, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 218
    .line 219
    .line 220
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 221
    .line 222
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 223
    .line 224
    .line 225
    move v3, v11

    .line 226
    new-instance v11, Landroid/graphics/LinearGradient;

    .line 227
    .line 228
    iget v4, v0, Lcom/anagh/weather/utils/RangeSeekBar;->o:I

    .line 229
    .line 230
    iget v5, v0, Lcom/anagh/weather/utils/RangeSeekBar;->p:I

    .line 231
    .line 232
    sget-object v18, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 233
    .line 234
    const/4 v13, 0x0

    .line 235
    const/4 v15, 0x0

    .line 236
    move v12, v2

    .line 237
    move/from16 v16, v4

    .line 238
    .line 239
    move/from16 v17, v5

    .line 240
    .line 241
    invoke-direct/range {v11 .. v18}, Landroid/graphics/LinearGradient;-><init>(FFFFIILandroid/graphics/Shader$TileMode;)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {v1, v11}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 245
    .line 246
    .line 247
    iput-object v1, v0, Lcom/anagh/weather/utils/RangeSeekBar;->s:Landroid/graphics/Paint;

    .line 248
    .line 249
    goto :goto_1

    .line 250
    :cond_1
    move v3, v11

    .line 251
    :goto_1
    iget v1, v0, Lcom/anagh/weather/utils/RangeSeekBar;->u:I

    .line 252
    .line 253
    int-to-float v6, v1

    .line 254
    iget-object v8, v0, Lcom/anagh/weather/utils/RangeSeekBar;->s:Landroid/graphics/Paint;

    .line 255
    .line 256
    invoke-static {v8}, LI4/d;->b(Ljava/lang/Object;)V

    .line 257
    .line 258
    .line 259
    iget-boolean v1, v0, Lcom/anagh/weather/utils/RangeSeekBar;->z:Z

    .line 260
    .line 261
    div-float v2, v6, v3

    .line 262
    .line 263
    sub-float v3, v9, v2

    .line 264
    .line 265
    add-float v5, v9, v2

    .line 266
    .line 267
    if-eqz v1, :cond_2

    .line 268
    .line 269
    sub-float v19, v19, v2

    .line 270
    .line 271
    add-float v4, v20, v2

    .line 272
    .line 273
    move v7, v6

    .line 274
    move-object/from16 v1, p1

    .line 275
    .line 276
    move/from16 v2, v19

    .line 277
    .line 278
    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Canvas;->drawRoundRect(FFFFFFLandroid/graphics/Paint;)V

    .line 279
    .line 280
    .line 281
    return-void

    .line 282
    :cond_2
    move-object/from16 v1, p1

    .line 283
    .line 284
    move-object v6, v8

    .line 285
    move/from16 v2, v19

    .line 286
    .line 287
    move/from16 v4, v20

    .line 288
    .line 289
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 290
    .line 291
    .line 292
    return-void
.end method

.method public final setMax(I)V
    .locals 1

    .line 1
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->D:I

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/anagh/weather/utils/RangeSeekBar;->E:I

    .line 5
    .line 6
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->F:I

    .line 7
    .line 8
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

.method public final setMaxThumbOffset(Landroid/graphics/Point;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->B:Landroid/graphics/Point;

    .line 7
    .line 8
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

.method public final setMinRange(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->C:I

    .line 7
    .line 8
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

.method public final setMinThumbOffset(Landroid/graphics/Point;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->A:Landroid/graphics/Point;

    .line 7
    .line 8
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

.method public final setTouchRadius(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->x:I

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

.method public final setTrackColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->v:I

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

.method public final setTrackRoundedCaps(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->y:Z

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

.method public final setTrackSelectedColor(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->w:I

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

.method public final setTrackSelectedRoundedCaps(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->z:Z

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

.method public final setTrackSelectedThickness(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->u:I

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

.method public final setTrackThickness(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/anagh/weather/utils/RangeSeekBar;->t:I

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
