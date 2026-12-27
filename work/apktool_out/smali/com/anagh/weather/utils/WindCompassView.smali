.class public Lcom/anagh/weather/utils/WindCompassView;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public final A:Landroid/graphics/Paint;

.field public final B:Landroid/graphics/Paint;

.field public C:D

.field public D:I

.field public k:Landroid/graphics/Canvas;

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:F

.field public final q:Landroid/graphics/Paint;

.field public final r:Landroid/graphics/Paint;

.field public final s:Landroid/graphics/Paint;

.field public final t:Landroid/graphics/Paint;

.field public final u:Landroid/graphics/Path;

.field public final v:Landroid/graphics/Paint;

.field public final w:Landroid/graphics/Paint;

.field public final x:Landroid/graphics/Rect;

.field public final y:Landroid/graphics/Rect;

.field public final z:Landroid/graphics/Rect;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    const-wide/16 v1, 0x0

    .line 6
    .line 7
    iput-wide v1, p0, Lcom/anagh/weather/utils/WindCompassView;->C:D

    .line 8
    .line 9
    iput v0, p0, Lcom/anagh/weather/utils/WindCompassView;->D:I

    .line 10
    .line 11
    new-instance p2, Landroid/graphics/Paint;

    .line 12
    .line 13
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->q:Landroid/graphics/Paint;

    .line 17
    .line 18
    sget-object v0, Landroid/graphics/Paint$Style;->FILL_AND_STROKE:Landroid/graphics/Paint$Style;

    .line 19
    .line 20
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 21
    .line 22
    .line 23
    const/4 v0, 0x1

    .line 24
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    const v2, 0x7f060338

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 39
    .line 40
    .line 41
    new-instance p2, Landroid/graphics/Paint;

    .line 42
    .line 43
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->r:Landroid/graphics/Paint;

    .line 47
    .line 48
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 49
    .line 50
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    const v4, 0x7f0600ba

    .line 61
    .line 62
    .line 63
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 64
    .line 65
    .line 66
    move-result v3

    .line 67
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 68
    .line 69
    .line 70
    new-instance p2, Landroid/graphics/Paint;

    .line 71
    .line 72
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 73
    .line 74
    .line 75
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->s:Landroid/graphics/Paint;

    .line 76
    .line 77
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 84
    .line 85
    .line 86
    move-result-object v3

    .line 87
    const v4, 0x7f0600a3

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 91
    .line 92
    .line 93
    move-result v3

    .line 94
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 95
    .line 96
    .line 97
    new-instance p2, Landroid/graphics/Paint;

    .line 98
    .line 99
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 100
    .line 101
    .line 102
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->t:Landroid/graphics/Paint;

    .line 103
    .line 104
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 111
    .line 112
    .line 113
    move-result-object v3

    .line 114
    const v4, 0x7f0602b3

    .line 115
    .line 116
    .line 117
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 122
    .line 123
    .line 124
    new-instance p2, Landroid/graphics/Path;

    .line 125
    .line 126
    invoke-direct {p2}, Landroid/graphics/Path;-><init>()V

    .line 127
    .line 128
    .line 129
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->u:Landroid/graphics/Path;

    .line 130
    .line 131
    new-instance p2, Landroid/graphics/Paint;

    .line 132
    .line 133
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 134
    .line 135
    .line 136
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->v:Landroid/graphics/Paint;

    .line 137
    .line 138
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 142
    .line 143
    .line 144
    const/high16 v3, 0x42200000    # 40.0f

    .line 145
    .line 146
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 150
    .line 151
    .line 152
    move-result-object v5

    .line 153
    invoke-virtual {v5, v4}, Landroid/content/res/Resources;->getColor(I)I

    .line 154
    .line 155
    .line 156
    move-result v4

    .line 157
    invoke-virtual {p2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 158
    .line 159
    .line 160
    new-instance p2, Landroid/graphics/Paint;

    .line 161
    .line 162
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 163
    .line 164
    .line 165
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->w:Landroid/graphics/Paint;

    .line 166
    .line 167
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 168
    .line 169
    .line 170
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 174
    .line 175
    .line 176
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 177
    .line 178
    .line 179
    move-result-object v3

    .line 180
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 185
    .line 186
    .line 187
    new-instance p2, Landroid/graphics/Rect;

    .line 188
    .line 189
    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    .line 190
    .line 191
    .line 192
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->x:Landroid/graphics/Rect;

    .line 193
    .line 194
    new-instance p2, Landroid/graphics/Rect;

    .line 195
    .line 196
    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    .line 197
    .line 198
    .line 199
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->y:Landroid/graphics/Rect;

    .line 200
    .line 201
    new-instance p2, Landroid/graphics/Rect;

    .line 202
    .line 203
    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    .line 204
    .line 205
    .line 206
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->z:Landroid/graphics/Rect;

    .line 207
    .line 208
    new-instance p2, Landroid/graphics/Paint;

    .line 209
    .line 210
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 211
    .line 212
    .line 213
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->A:Landroid/graphics/Paint;

    .line 214
    .line 215
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 219
    .line 220
    .line 221
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 222
    .line 223
    .line 224
    move-result-object v3

    .line 225
    invoke-virtual {v3, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 226
    .line 227
    .line 228
    move-result v3

    .line 229
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 230
    .line 231
    .line 232
    new-instance p2, Landroid/graphics/Paint;

    .line 233
    .line 234
    invoke-direct {p2}, Landroid/graphics/Paint;-><init>()V

    .line 235
    .line 236
    .line 237
    iput-object p2, p0, Lcom/anagh/weather/utils/WindCompassView;->B:Landroid/graphics/Paint;

    .line 238
    .line 239
    invoke-virtual {p2, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p2, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 246
    .line 247
    .line 248
    move-result-object p1

    .line 249
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getColor(I)I

    .line 250
    .line 251
    .line 252
    move-result p1

    .line 253
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 254
    .line 255
    .line 256
    return-void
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
.end method


# virtual methods
.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-super/range {p0 .. p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    .line 4
    .line 5
    .line 6
    move-object/from16 v1, p1

    .line 7
    .line 8
    iput-object v1, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 11
    .line 12
    .line 13
    iget v1, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 14
    .line 15
    div-int/lit8 v2, v1, 0x8

    .line 16
    .line 17
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 18
    .line 19
    iget v4, v0, Lcom/anagh/weather/utils/WindCompassView;->D:I

    .line 20
    .line 21
    int-to-float v4, v4

    .line 22
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 23
    .line 24
    int-to-float v5, v5

    .line 25
    int-to-float v1, v1

    .line 26
    invoke-virtual {v3, v4, v5, v1}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 27
    .line 28
    .line 29
    iget-object v1, v0, Lcom/anagh/weather/utils/WindCompassView;->u:Landroid/graphics/Path;

    .line 30
    .line 31
    iget v3, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 32
    .line 33
    int-to-float v3, v3

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-virtual {v1, v3, v4}, Landroid/graphics/Path;->moveTo(FF)V

    .line 36
    .line 37
    .line 38
    int-to-double v3, v2

    .line 39
    const-wide/high16 v5, 0x4008000000000000L    # 3.0

    .line 40
    .line 41
    invoke-static {v5, v6}, Ljava/lang/Math;->sqrt(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide v5

    .line 45
    div-double/2addr v3, v5

    .line 46
    const-wide/high16 v5, 0x4000000000000000L    # 2.0

    .line 47
    .line 48
    mul-double v3, v3, v5

    .line 49
    .line 50
    double-to-float v3, v3

    .line 51
    iget v4, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 52
    .line 53
    int-to-float v4, v4

    .line 54
    const/high16 v5, 0x40000000    # 2.0f

    .line 55
    .line 56
    div-float/2addr v3, v5

    .line 57
    sub-float/2addr v4, v3

    .line 58
    int-to-float v2, v2

    .line 59
    invoke-virtual {v1, v4, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 60
    .line 61
    .line 62
    iget v4, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 63
    .line 64
    int-to-float v4, v4

    .line 65
    add-float/2addr v4, v3

    .line 66
    invoke-virtual {v1, v4, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    .line 70
    .line 71
    .line 72
    iget-object v2, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 73
    .line 74
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->t:Landroid/graphics/Paint;

    .line 75
    .line 76
    invoke-virtual {v2, v1, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 77
    .line 78
    .line 79
    iget-object v1, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 80
    .line 81
    iget v2, v0, Lcom/anagh/weather/utils/WindCompassView;->D:I

    .line 82
    .line 83
    neg-int v2, v2

    .line 84
    int-to-float v2, v2

    .line 85
    iget v3, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 86
    .line 87
    int-to-float v3, v3

    .line 88
    iget v4, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 89
    .line 90
    int-to-float v4, v4

    .line 91
    invoke-virtual {v1, v2, v3, v4}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 92
    .line 93
    .line 94
    iget-object v1, v0, Lcom/anagh/weather/utils/WindCompassView;->v:Landroid/graphics/Paint;

    .line 95
    .line 96
    iget v2, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 97
    .line 98
    int-to-float v2, v2

    .line 99
    const/high16 v3, 0x40a00000    # 5.0f

    .line 100
    .line 101
    div-float/2addr v2, v3

    .line 102
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 103
    .line 104
    .line 105
    iget-object v2, v0, Lcom/anagh/weather/utils/WindCompassView;->w:Landroid/graphics/Paint;

    .line 106
    .line 107
    iget v4, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 108
    .line 109
    int-to-float v4, v4

    .line 110
    div-float/2addr v4, v3

    .line 111
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 112
    .line 113
    .line 114
    const-string v4, "N"

    .line 115
    .line 116
    const/4 v6, 0x0

    .line 117
    const/4 v7, 0x1

    .line 118
    iget-object v8, v0, Lcom/anagh/weather/utils/WindCompassView;->x:Landroid/graphics/Rect;

    .line 119
    .line 120
    invoke-virtual {v1, v4, v6, v7, v8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    .line 124
    .line 125
    .line 126
    move-result v9

    .line 127
    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    .line 128
    .line 129
    .line 130
    move-result v10

    .line 131
    const-string v11, "W"

    .line 132
    .line 133
    invoke-virtual {v1, v11, v6, v7, v8}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    .line 137
    .line 138
    .line 139
    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    iget v8, v0, Lcom/anagh/weather/utils/WindCompassView;->p:F

    .line 144
    .line 145
    div-float/2addr v8, v5

    .line 146
    const/4 v12, 0x0

    .line 147
    :goto_0
    const/16 v13, 0xb4

    .line 148
    .line 149
    if-ge v12, v13, :cond_7

    .line 150
    .line 151
    const/16 v13, 0x87

    .line 152
    .line 153
    const/16 v14, 0x5a

    .line 154
    .line 155
    const/16 v15, 0x2d

    .line 156
    .line 157
    if-eqz v12, :cond_0

    .line 158
    .line 159
    if-eq v12, v15, :cond_0

    .line 160
    .line 161
    if-eq v12, v14, :cond_0

    .line 162
    .line 163
    if-ne v12, v13, :cond_1

    .line 164
    .line 165
    :cond_0
    const/high16 p1, 0x40a00000    # 5.0f

    .line 166
    .line 167
    const/high16 v23, 0x40000000    # 2.0f

    .line 168
    .line 169
    goto :goto_1

    .line 170
    :cond_1
    rem-int/lit8 v16, v12, 0xf

    .line 171
    .line 172
    if-nez v16, :cond_2

    .line 173
    .line 174
    const/high16 p1, 0x40a00000    # 5.0f

    .line 175
    .line 176
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 177
    .line 178
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 179
    .line 180
    .line 181
    move-result v6

    .line 182
    int-to-float v6, v6

    .line 183
    div-float v18, v6, v5

    .line 184
    .line 185
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 186
    .line 187
    .line 188
    move-result v6

    .line 189
    int-to-float v6, v6

    .line 190
    div-float v20, v6, v5

    .line 191
    .line 192
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->p:F

    .line 193
    .line 194
    const/high16 v23, 0x40000000    # 2.0f

    .line 195
    .line 196
    iget-object v5, v0, Lcom/anagh/weather/utils/WindCompassView;->r:Landroid/graphics/Paint;

    .line 197
    .line 198
    const/16 v19, 0x0

    .line 199
    .line 200
    move-object/from16 v17, v3

    .line 201
    .line 202
    move-object/from16 v22, v5

    .line 203
    .line 204
    move/from16 v21, v6

    .line 205
    .line 206
    invoke-virtual/range {v17 .. v22}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 207
    .line 208
    .line 209
    goto :goto_2

    .line 210
    :cond_2
    const/high16 p1, 0x40a00000    # 5.0f

    .line 211
    .line 212
    const/high16 v23, 0x40000000    # 2.0f

    .line 213
    .line 214
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 215
    .line 216
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 217
    .line 218
    .line 219
    move-result v5

    .line 220
    int-to-float v5, v5

    .line 221
    div-float v25, v5, v23

    .line 222
    .line 223
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 224
    .line 225
    .line 226
    move-result v5

    .line 227
    int-to-float v5, v5

    .line 228
    div-float v27, v5, v23

    .line 229
    .line 230
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->p:F

    .line 231
    .line 232
    iget-object v6, v0, Lcom/anagh/weather/utils/WindCompassView;->s:Landroid/graphics/Paint;

    .line 233
    .line 234
    const/16 v26, 0x0

    .line 235
    .line 236
    move-object/from16 v24, v3

    .line 237
    .line 238
    move/from16 v28, v5

    .line 239
    .line 240
    move-object/from16 v29, v6

    .line 241
    .line 242
    invoke-virtual/range {v24 .. v29}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 243
    .line 244
    .line 245
    goto :goto_2

    .line 246
    :goto_1
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 247
    .line 248
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 249
    .line 250
    .line 251
    move-result v5

    .line 252
    int-to-float v5, v5

    .line 253
    div-float v18, v5, v23

    .line 254
    .line 255
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 256
    .line 257
    .line 258
    move-result v5

    .line 259
    int-to-float v5, v5

    .line 260
    div-float v20, v5, v23

    .line 261
    .line 262
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->p:F

    .line 263
    .line 264
    iget-object v6, v0, Lcom/anagh/weather/utils/WindCompassView;->q:Landroid/graphics/Paint;

    .line 265
    .line 266
    const/16 v19, 0x0

    .line 267
    .line 268
    move-object/from16 v17, v3

    .line 269
    .line 270
    move/from16 v21, v5

    .line 271
    .line 272
    move-object/from16 v22, v6

    .line 273
    .line 274
    invoke-virtual/range {v17 .. v22}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 275
    .line 276
    .line 277
    :goto_2
    if-nez v12, :cond_3

    .line 278
    .line 279
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 280
    .line 281
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 282
    .line 283
    int-to-float v5, v5

    .line 284
    int-to-float v6, v9

    .line 285
    div-float v6, v6, v23

    .line 286
    .line 287
    sub-float/2addr v5, v6

    .line 288
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->n:I

    .line 289
    .line 290
    iget v13, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 291
    .line 292
    sub-int/2addr v6, v13

    .line 293
    int-to-float v6, v6

    .line 294
    add-float/2addr v6, v8

    .line 295
    int-to-float v13, v10

    .line 296
    add-float/2addr v6, v13

    .line 297
    iget v13, v0, Lcom/anagh/weather/utils/WindCompassView;->p:F

    .line 298
    .line 299
    add-float/2addr v6, v13

    .line 300
    invoke-virtual {v3, v4, v5, v6, v1}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 301
    .line 302
    .line 303
    goto/16 :goto_3

    .line 304
    .line 305
    :cond_3
    if-ne v12, v15, :cond_4

    .line 306
    .line 307
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 308
    .line 309
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 310
    .line 311
    int-to-float v5, v5

    .line 312
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 313
    .line 314
    int-to-float v6, v6

    .line 315
    const/high16 v13, -0x3d4c0000    # -90.0f

    .line 316
    .line 317
    invoke-virtual {v3, v13, v5, v6}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 318
    .line 319
    .line 320
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 321
    .line 322
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 323
    .line 324
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 325
    .line 326
    add-int/2addr v5, v6

    .line 327
    sub-int/2addr v5, v9

    .line 328
    int-to-float v5, v5

    .line 329
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->p:F

    .line 330
    .line 331
    sub-float/2addr v5, v6

    .line 332
    sub-float/2addr v5, v8

    .line 333
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->n:I

    .line 334
    .line 335
    int-to-float v6, v6

    .line 336
    int-to-float v13, v10

    .line 337
    div-float v13, v13, v23

    .line 338
    .line 339
    add-float/2addr v13, v6

    .line 340
    const-string v6, "E"

    .line 341
    .line 342
    invoke-virtual {v3, v6, v5, v13, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 343
    .line 344
    .line 345
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 346
    .line 347
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 348
    .line 349
    int-to-float v5, v5

    .line 350
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 351
    .line 352
    int-to-float v6, v6

    .line 353
    const/high16 v13, 0x42b40000    # 90.0f

    .line 354
    .line 355
    invoke-virtual {v3, v13, v5, v6}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 356
    .line 357
    .line 358
    goto :goto_3

    .line 359
    :cond_4
    if-ne v12, v14, :cond_5

    .line 360
    .line 361
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 362
    .line 363
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 364
    .line 365
    int-to-float v5, v5

    .line 366
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 367
    .line 368
    int-to-float v6, v6

    .line 369
    const/high16 v13, -0x3ccc0000    # -180.0f

    .line 370
    .line 371
    invoke-virtual {v3, v13, v5, v6}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 372
    .line 373
    .line 374
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 375
    .line 376
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 377
    .line 378
    int-to-float v5, v5

    .line 379
    int-to-float v6, v9

    .line 380
    div-float v6, v6, v23

    .line 381
    .line 382
    sub-float/2addr v5, v6

    .line 383
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->n:I

    .line 384
    .line 385
    iget v13, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 386
    .line 387
    add-int/2addr v6, v13

    .line 388
    int-to-float v6, v6

    .line 389
    sub-float/2addr v6, v8

    .line 390
    iget v13, v0, Lcom/anagh/weather/utils/WindCompassView;->p:F

    .line 391
    .line 392
    sub-float/2addr v6, v13

    .line 393
    const-string v13, "S"

    .line 394
    .line 395
    invoke-virtual {v3, v13, v5, v6, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 396
    .line 397
    .line 398
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 399
    .line 400
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 401
    .line 402
    int-to-float v5, v5

    .line 403
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 404
    .line 405
    int-to-float v6, v6

    .line 406
    const/high16 v13, 0x43340000    # 180.0f

    .line 407
    .line 408
    invoke-virtual {v3, v13, v5, v6}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 409
    .line 410
    .line 411
    goto :goto_3

    .line 412
    :cond_5
    if-ne v12, v13, :cond_6

    .line 413
    .line 414
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 415
    .line 416
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 417
    .line 418
    int-to-float v5, v5

    .line 419
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 420
    .line 421
    int-to-float v6, v6

    .line 422
    const/high16 v13, -0x3c790000    # -270.0f

    .line 423
    .line 424
    invoke-virtual {v3, v13, v5, v6}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 425
    .line 426
    .line 427
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 428
    .line 429
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 430
    .line 431
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 432
    .line 433
    sub-int/2addr v5, v6

    .line 434
    int-to-float v5, v5

    .line 435
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->p:F

    .line 436
    .line 437
    add-float/2addr v5, v6

    .line 438
    add-float/2addr v5, v8

    .line 439
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->n:I

    .line 440
    .line 441
    int-to-float v6, v6

    .line 442
    int-to-float v13, v7

    .line 443
    div-float v13, v13, v23

    .line 444
    .line 445
    add-float/2addr v13, v6

    .line 446
    invoke-virtual {v3, v11, v5, v13, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 447
    .line 448
    .line 449
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 450
    .line 451
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 452
    .line 453
    int-to-float v5, v5

    .line 454
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 455
    .line 456
    int-to-float v6, v6

    .line 457
    const/high16 v13, 0x43870000    # 270.0f

    .line 458
    .line 459
    invoke-virtual {v3, v13, v5, v6}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 460
    .line 461
    .line 462
    :cond_6
    :goto_3
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 463
    .line 464
    iget v5, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 465
    .line 466
    int-to-float v5, v5

    .line 467
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 468
    .line 469
    int-to-float v6, v6

    .line 470
    const/high16 v13, 0x40000000    # 2.0f

    .line 471
    .line 472
    invoke-virtual {v3, v13, v5, v6}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 473
    .line 474
    .line 475
    add-int/lit8 v12, v12, 0x1

    .line 476
    .line 477
    const/high16 v3, 0x40a00000    # 5.0f

    .line 478
    .line 479
    const/high16 v5, 0x40000000    # 2.0f

    .line 480
    .line 481
    const/4 v6, 0x0

    .line 482
    goto/16 :goto_0

    .line 483
    .line 484
    :cond_7
    const/high16 p1, 0x40a00000    # 5.0f

    .line 485
    .line 486
    iget-object v1, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 487
    .line 488
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 489
    .line 490
    .line 491
    iget-wide v1, v0, Lcom/anagh/weather/utils/WindCompassView;->C:D

    .line 492
    .line 493
    double-to-int v1, v1

    .line 494
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 495
    .line 496
    .line 497
    move-result-object v1

    .line 498
    iget-object v2, v0, Lcom/anagh/weather/utils/WindCompassView;->A:Landroid/graphics/Paint;

    .line 499
    .line 500
    iget v3, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 501
    .line 502
    int-to-float v3, v3

    .line 503
    const/high16 v4, 0x40400000    # 3.0f

    .line 504
    .line 505
    div-float/2addr v3, v4

    .line 506
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 507
    .line 508
    .line 509
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 510
    .line 511
    .line 512
    move-result v3

    .line 513
    iget-object v5, v0, Lcom/anagh/weather/utils/WindCompassView;->y:Landroid/graphics/Rect;

    .line 514
    .line 515
    const/4 v6, 0x0

    .line 516
    invoke-virtual {v2, v1, v6, v3, v5}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 517
    .line 518
    .line 519
    iget-object v3, v0, Lcom/anagh/weather/utils/WindCompassView;->B:Landroid/graphics/Paint;

    .line 520
    .line 521
    iget v7, v0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 522
    .line 523
    int-to-float v7, v7

    .line 524
    div-float v7, v7, p1

    .line 525
    .line 526
    invoke-virtual {v3, v7}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 527
    .line 528
    .line 529
    const-string v7, "km/h"

    .line 530
    .line 531
    const/4 v8, 0x4

    .line 532
    iget-object v9, v0, Lcom/anagh/weather/utils/WindCompassView;->z:Landroid/graphics/Rect;

    .line 533
    .line 534
    invoke-virtual {v3, v7, v6, v8, v9}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    .line 535
    .line 536
    .line 537
    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    .line 538
    .line 539
    .line 540
    move-result v6

    .line 541
    invoke-virtual {v5}, Landroid/graphics/Rect;->height()I

    .line 542
    .line 543
    .line 544
    move-result v5

    .line 545
    invoke-virtual {v9}, Landroid/graphics/Rect;->width()I

    .line 546
    .line 547
    .line 548
    move-result v8

    .line 549
    invoke-virtual {v9}, Landroid/graphics/Rect;->height()I

    .line 550
    .line 551
    .line 552
    move-result v9

    .line 553
    iget-object v10, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 554
    .line 555
    iget v11, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 556
    .line 557
    int-to-float v11, v11

    .line 558
    int-to-float v6, v6

    .line 559
    const/high16 v23, 0x40000000    # 2.0f

    .line 560
    .line 561
    div-float v6, v6, v23

    .line 562
    .line 563
    sub-float/2addr v11, v6

    .line 564
    iget v6, v0, Lcom/anagh/weather/utils/WindCompassView;->n:I

    .line 565
    .line 566
    add-int/2addr v6, v5

    .line 567
    sub-int/2addr v6, v9

    .line 568
    int-to-float v6, v6

    .line 569
    int-to-float v5, v5

    .line 570
    div-float/2addr v5, v4

    .line 571
    sub-float/2addr v6, v5

    .line 572
    invoke-virtual {v10, v1, v11, v6, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 573
    .line 574
    .line 575
    iget-object v1, v0, Lcom/anagh/weather/utils/WindCompassView;->k:Landroid/graphics/Canvas;

    .line 576
    .line 577
    iget v2, v0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 578
    .line 579
    int-to-float v2, v2

    .line 580
    int-to-float v4, v8

    .line 581
    const/high16 v23, 0x40000000    # 2.0f

    .line 582
    .line 583
    div-float v4, v4, v23

    .line 584
    .line 585
    sub-float/2addr v2, v4

    .line 586
    iget v4, v0, Lcom/anagh/weather/utils/WindCompassView;->n:I

    .line 587
    .line 588
    add-int/2addr v4, v9

    .line 589
    int-to-float v4, v4

    .line 590
    add-float/2addr v4, v5

    .line 591
    invoke-virtual {v1, v7, v2, v4, v3}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 592
    .line 593
    .line 594
    return-void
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

.method public final onMeasure(II)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    .line 5
    .line 6
    .line 7
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 20
    .line 21
    .line 22
    move-result p2

    .line 23
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    iput v2, p0, Lcom/anagh/weather/utils/WindCompassView;->l:I

    .line 28
    .line 29
    if-nez p1, :cond_0

    .line 30
    .line 31
    iput v1, p0, Lcom/anagh/weather/utils/WindCompassView;->l:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    if-nez p2, :cond_1

    .line 35
    .line 36
    iput v0, p0, Lcom/anagh/weather/utils/WindCompassView;->l:I

    .line 37
    .line 38
    :cond_1
    :goto_0
    div-int/lit8 v0, v0, 0x2

    .line 39
    .line 40
    iput v0, p0, Lcom/anagh/weather/utils/WindCompassView;->m:I

    .line 41
    .line 42
    iget p1, p0, Lcom/anagh/weather/utils/WindCompassView;->l:I

    .line 43
    .line 44
    div-int/lit8 p2, p1, 0x2

    .line 45
    .line 46
    iput p2, p0, Lcom/anagh/weather/utils/WindCompassView;->n:I

    .line 47
    .line 48
    div-int/lit8 p1, p1, 0x2

    .line 49
    .line 50
    iput p1, p0, Lcom/anagh/weather/utils/WindCompassView;->o:I

    .line 51
    .line 52
    int-to-float p1, p1

    .line 53
    const/high16 p2, 0x41100000    # 9.0f

    .line 54
    .line 55
    div-float/2addr p1, p2

    .line 56
    iput p1, p0, Lcom/anagh/weather/utils/WindCompassView;->p:F

    .line 57
    .line 58
    return-void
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
