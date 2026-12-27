.class public abstract Ly/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LQ0/j;

.field public b:Ljava/lang/String;

.field public c:I

.field public d:Ljava/lang/String;

.field public e:I

.field public final f:Ljava/util/ArrayList;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ly/f;->c:I

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Ly/f;->d:Ljava/lang/String;

    .line 9
    .line 10
    iput v0, p0, Ly/f;->e:I

    .line 11
    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object v0, p0, Ly/f;->f:Ljava/util/ArrayList;

    .line 18
    .line 19
    return-void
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

.method public static c(Ljava/lang/String;)Ly/f;
    .locals 12

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    const/4 v3, 0x6

    .line 7
    const/4 v4, 0x5

    .line 8
    const/4 v5, 0x4

    .line 9
    const/4 v6, 0x3

    .line 10
    const/4 v7, 0x2

    .line 11
    const/4 v8, 0x1

    .line 12
    const/4 v9, 0x0

    .line 13
    const-string v10, "CUSTOM"

    .line 14
    .line 15
    invoke-virtual {p0, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 16
    .line 17
    .line 18
    move-result v10

    .line 19
    if-eqz v10, :cond_0

    .line 20
    .line 21
    new-instance p0, Ly/c;

    .line 22
    .line 23
    invoke-direct {p0}, Ly/f;-><init>()V

    .line 24
    .line 25
    .line 26
    new-array v0, v8, [F

    .line 27
    .line 28
    iput-object v0, p0, Ly/c;->g:[F

    .line 29
    .line 30
    return-object p0

    .line 31
    :cond_0
    const/4 v10, -0x1

    .line 32
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 33
    .line 34
    .line 35
    move-result v11

    .line 36
    sparse-switch v11, :sswitch_data_0

    .line 37
    .line 38
    .line 39
    goto/16 :goto_0

    .line 40
    .line 41
    :sswitch_0
    const-string v11, "waveOffset"

    .line 42
    .line 43
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    if-nez p0, :cond_1

    .line 48
    .line 49
    goto/16 :goto_0

    .line 50
    .line 51
    :cond_1
    const/16 v10, 0xd

    .line 52
    .line 53
    goto/16 :goto_0

    .line 54
    .line 55
    :sswitch_1
    const-string v11, "alpha"

    .line 56
    .line 57
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result p0

    .line 61
    if-nez p0, :cond_2

    .line 62
    .line 63
    goto/16 :goto_0

    .line 64
    .line 65
    :cond_2
    const/16 v10, 0xc

    .line 66
    .line 67
    goto/16 :goto_0

    .line 68
    .line 69
    :sswitch_2
    const-string v11, "transitionPathRotate"

    .line 70
    .line 71
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-nez p0, :cond_3

    .line 76
    .line 77
    goto/16 :goto_0

    .line 78
    .line 79
    :cond_3
    const/16 v10, 0xb

    .line 80
    .line 81
    goto/16 :goto_0

    .line 82
    .line 83
    :sswitch_3
    const-string v11, "elevation"

    .line 84
    .line 85
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    if-nez p0, :cond_4

    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :cond_4
    const/16 v10, 0xa

    .line 94
    .line 95
    goto/16 :goto_0

    .line 96
    .line 97
    :sswitch_4
    const-string v11, "rotation"

    .line 98
    .line 99
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 100
    .line 101
    .line 102
    move-result p0

    .line 103
    if-nez p0, :cond_5

    .line 104
    .line 105
    goto/16 :goto_0

    .line 106
    .line 107
    :cond_5
    const/16 v10, 0x9

    .line 108
    .line 109
    goto/16 :goto_0

    .line 110
    .line 111
    :sswitch_5
    const-string v11, "waveVariesBy"

    .line 112
    .line 113
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result p0

    .line 117
    if-nez p0, :cond_6

    .line 118
    .line 119
    goto/16 :goto_0

    .line 120
    .line 121
    :cond_6
    const/16 v10, 0x8

    .line 122
    .line 123
    goto/16 :goto_0

    .line 124
    .line 125
    :sswitch_6
    const-string v11, "scaleY"

    .line 126
    .line 127
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 128
    .line 129
    .line 130
    move-result p0

    .line 131
    if-nez p0, :cond_7

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :cond_7
    const/4 v10, 0x7

    .line 135
    goto :goto_0

    .line 136
    :sswitch_7
    const-string v11, "scaleX"

    .line 137
    .line 138
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    .line 140
    .line 141
    move-result p0

    .line 142
    if-nez p0, :cond_8

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_8
    const/4 v10, 0x6

    .line 146
    goto :goto_0

    .line 147
    :sswitch_8
    const-string v11, "progress"

    .line 148
    .line 149
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    move-result p0

    .line 153
    if-nez p0, :cond_9

    .line 154
    .line 155
    goto :goto_0

    .line 156
    :cond_9
    const/4 v10, 0x5

    .line 157
    goto :goto_0

    .line 158
    :sswitch_9
    const-string v11, "translationZ"

    .line 159
    .line 160
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 161
    .line 162
    .line 163
    move-result p0

    .line 164
    if-nez p0, :cond_a

    .line 165
    .line 166
    goto :goto_0

    .line 167
    :cond_a
    const/4 v10, 0x4

    .line 168
    goto :goto_0

    .line 169
    :sswitch_a
    const-string v11, "translationY"

    .line 170
    .line 171
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 172
    .line 173
    .line 174
    move-result p0

    .line 175
    if-nez p0, :cond_b

    .line 176
    .line 177
    goto :goto_0

    .line 178
    :cond_b
    const/4 v10, 0x3

    .line 179
    goto :goto_0

    .line 180
    :sswitch_b
    const-string v11, "translationX"

    .line 181
    .line 182
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 183
    .line 184
    .line 185
    move-result p0

    .line 186
    if-nez p0, :cond_c

    .line 187
    .line 188
    goto :goto_0

    .line 189
    :cond_c
    const/4 v10, 0x2

    .line 190
    goto :goto_0

    .line 191
    :sswitch_c
    const-string v11, "rotationY"

    .line 192
    .line 193
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result p0

    .line 197
    if-nez p0, :cond_d

    .line 198
    .line 199
    goto :goto_0

    .line 200
    :cond_d
    const/4 v10, 0x1

    .line 201
    goto :goto_0

    .line 202
    :sswitch_d
    const-string v11, "rotationX"

    .line 203
    .line 204
    invoke-virtual {p0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    .line 206
    .line 207
    move-result p0

    .line 208
    if-nez p0, :cond_e

    .line 209
    .line 210
    goto :goto_0

    .line 211
    :cond_e
    const/4 v10, 0x0

    .line 212
    :goto_0
    packed-switch v10, :pswitch_data_0

    .line 213
    .line 214
    .line 215
    const/4 p0, 0x0

    .line 216
    return-object p0

    .line 217
    :pswitch_0
    new-instance p0, Ly/b;

    .line 218
    .line 219
    invoke-direct {p0, v9}, Ly/b;-><init>(I)V

    .line 220
    .line 221
    .line 222
    return-object p0

    .line 223
    :pswitch_1
    new-instance p0, Ly/b;

    .line 224
    .line 225
    invoke-direct {p0, v9}, Ly/b;-><init>(I)V

    .line 226
    .line 227
    .line 228
    return-object p0

    .line 229
    :pswitch_2
    new-instance p0, Ly/d;

    .line 230
    .line 231
    invoke-direct {p0}, Ly/f;-><init>()V

    .line 232
    .line 233
    .line 234
    return-object p0

    .line 235
    :pswitch_3
    new-instance p0, Ly/b;

    .line 236
    .line 237
    invoke-direct {p0, v8}, Ly/b;-><init>(I)V

    .line 238
    .line 239
    .line 240
    return-object p0

    .line 241
    :pswitch_4
    new-instance p0, Ly/b;

    .line 242
    .line 243
    invoke-direct {p0, v7}, Ly/b;-><init>(I)V

    .line 244
    .line 245
    .line 246
    return-object p0

    .line 247
    :pswitch_5
    new-instance p0, Ly/b;

    .line 248
    .line 249
    invoke-direct {p0, v9}, Ly/b;-><init>(I)V

    .line 250
    .line 251
    .line 252
    return-object p0

    .line 253
    :pswitch_6
    new-instance p0, Ly/b;

    .line 254
    .line 255
    invoke-direct {p0, v3}, Ly/b;-><init>(I)V

    .line 256
    .line 257
    .line 258
    return-object p0

    .line 259
    :pswitch_7
    new-instance p0, Ly/b;

    .line 260
    .line 261
    invoke-direct {p0, v4}, Ly/b;-><init>(I)V

    .line 262
    .line 263
    .line 264
    return-object p0

    .line 265
    :pswitch_8
    new-instance p0, Ly/e;

    .line 266
    .line 267
    invoke-direct {p0}, Ly/f;-><init>()V

    .line 268
    .line 269
    .line 270
    iput-boolean v9, p0, Ly/e;->g:Z

    .line 271
    .line 272
    return-object p0

    .line 273
    :pswitch_9
    new-instance p0, Ly/b;

    .line 274
    .line 275
    invoke-direct {p0, v0}, Ly/b;-><init>(I)V

    .line 276
    .line 277
    .line 278
    return-object p0

    .line 279
    :pswitch_a
    new-instance p0, Ly/b;

    .line 280
    .line 281
    invoke-direct {p0, v1}, Ly/b;-><init>(I)V

    .line 282
    .line 283
    .line 284
    return-object p0

    .line 285
    :pswitch_b
    new-instance p0, Ly/b;

    .line 286
    .line 287
    invoke-direct {p0, v2}, Ly/b;-><init>(I)V

    .line 288
    .line 289
    .line 290
    return-object p0

    .line 291
    :pswitch_c
    new-instance p0, Ly/b;

    .line 292
    .line 293
    invoke-direct {p0, v5}, Ly/b;-><init>(I)V

    .line 294
    .line 295
    .line 296
    return-object p0

    .line 297
    :pswitch_d
    new-instance p0, Ly/b;

    .line 298
    .line 299
    invoke-direct {p0, v6}, Ly/b;-><init>(I)V

    .line 300
    .line 301
    .line 302
    return-object p0

    .line 303
    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_d
        -0x4a771f65 -> :sswitch_c
        -0x490b9c39 -> :sswitch_b
        -0x490b9c38 -> :sswitch_a
        -0x490b9c37 -> :sswitch_9
        -0x3bab3dd3 -> :sswitch_8
        -0x3621dfb2 -> :sswitch_7
        -0x3621dfb1 -> :sswitch_6
        -0x2f893320 -> :sswitch_5
        -0x266f082 -> :sswitch_4
        -0x42d1a3 -> :sswitch_3
        0x2382115 -> :sswitch_2
        0x589b15e -> :sswitch_1
        0x94e04ec -> :sswitch_0
    .end sparse-switch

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
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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


# virtual methods
.method public final a(F)F
    .locals 10

    .line 1
    iget-object v0, p0, Ly/f;->a:LQ0/j;

    .line 2
    .line 3
    iget-object v1, v0, LQ0/j;->g:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v1, Lc2/a;

    .line 6
    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    const/4 v4, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    float-to-double v5, p1

    .line 13
    iget-object v7, v0, LQ0/j;->h:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v7, [D

    .line 16
    .line 17
    invoke-virtual {v1, v5, v6, v7}, Lc2/a;->x(D[D)V

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v1, v0, LQ0/j;->h:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v1, [D

    .line 24
    .line 25
    iget-object v5, v0, LQ0/j;->e:Ljava/lang/Object;

    .line 26
    .line 27
    check-cast v5, [F

    .line 28
    .line 29
    aget v5, v5, v4

    .line 30
    .line 31
    float-to-double v5, v5

    .line 32
    aput-wide v5, v1, v4

    .line 33
    .line 34
    iget-object v5, v0, LQ0/j;->f:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v5, [F

    .line 37
    .line 38
    aget v5, v5, v4

    .line 39
    .line 40
    float-to-double v5, v5

    .line 41
    aput-wide v5, v1, v3

    .line 42
    .line 43
    iget-object v5, v0, LQ0/j;->b:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v5, [F

    .line 46
    .line 47
    aget v5, v5, v4

    .line 48
    .line 49
    float-to-double v5, v5

    .line 50
    aput-wide v5, v1, v2

    .line 51
    .line 52
    :goto_0
    iget-object v1, v0, LQ0/j;->h:Ljava/lang/Object;

    .line 53
    .line 54
    check-cast v1, [D

    .line 55
    .line 56
    aget-wide v4, v1, v4

    .line 57
    .line 58
    aget-wide v6, v1, v3

    .line 59
    .line 60
    iget-object v1, v0, LQ0/j;->a:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v1, Lcom/google/android/gms/ads/internal/util/p;

    .line 63
    .line 64
    float-to-double v8, p1

    .line 65
    invoke-virtual {v1, v8, v9, v6, v7}, Lcom/google/android/gms/ads/internal/util/p;->l(DD)D

    .line 66
    .line 67
    .line 68
    move-result-wide v6

    .line 69
    iget-object p1, v0, LQ0/j;->h:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast p1, [D

    .line 72
    .line 73
    aget-wide v0, p1, v2

    .line 74
    .line 75
    mul-double v6, v6, v0

    .line 76
    .line 77
    add-double/2addr v6, v4

    .line 78
    double-to-float p1, v6

    .line 79
    return p1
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

.method public final b(F)F
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    iget-object v2, v0, Ly/f;->a:LQ0/j;

    .line 6
    .line 7
    iget-object v3, v2, LQ0/j;->g:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v3, Lc2/a;

    .line 10
    .line 11
    const/4 v4, 0x1

    .line 12
    const/4 v5, 0x2

    .line 13
    const/4 v6, 0x0

    .line 14
    const-wide/16 v7, 0x0

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    float-to-double v9, v1

    .line 19
    iget-object v11, v2, LQ0/j;->i:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v11, [D

    .line 22
    .line 23
    invoke-virtual {v3, v9, v10, v11}, Lc2/a;->A(D[D)V

    .line 24
    .line 25
    .line 26
    iget-object v3, v2, LQ0/j;->g:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v3, Lc2/a;

    .line 29
    .line 30
    iget-object v11, v2, LQ0/j;->h:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v11, [D

    .line 33
    .line 34
    invoke-virtual {v3, v9, v10, v11}, Lc2/a;->x(D[D)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v3, v2, LQ0/j;->i:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v3, [D

    .line 41
    .line 42
    aput-wide v7, v3, v6

    .line 43
    .line 44
    aput-wide v7, v3, v4

    .line 45
    .line 46
    aput-wide v7, v3, v5

    .line 47
    .line 48
    :goto_0
    float-to-double v9, v1

    .line 49
    iget-object v1, v2, LQ0/j;->h:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast v1, [D

    .line 52
    .line 53
    aget-wide v11, v1, v4

    .line 54
    .line 55
    iget-object v1, v2, LQ0/j;->a:Ljava/lang/Object;

    .line 56
    .line 57
    check-cast v1, Lcom/google/android/gms/ads/internal/util/p;

    .line 58
    .line 59
    invoke-virtual {v1, v9, v10, v11, v12}, Lcom/google/android/gms/ads/internal/util/p;->l(DD)D

    .line 60
    .line 61
    .line 62
    move-result-wide v11

    .line 63
    iget-object v3, v2, LQ0/j;->h:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v3, [D

    .line 66
    .line 67
    aget-wide v13, v3, v4

    .line 68
    .line 69
    iget-object v3, v2, LQ0/j;->i:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v3, [D

    .line 72
    .line 73
    aget-wide v15, v3, v4

    .line 74
    .line 75
    invoke-virtual {v1, v9, v10}, Lcom/google/android/gms/ads/internal/util/p;->i(D)D

    .line 76
    .line 77
    .line 78
    move-result-wide v17

    .line 79
    add-double v17, v17, v13

    .line 80
    .line 81
    const-wide/high16 v13, 0x3ff0000000000000L    # 1.0

    .line 82
    .line 83
    cmpg-double v3, v9, v7

    .line 84
    .line 85
    if-gtz v3, :cond_1

    .line 86
    .line 87
    move-wide v3, v7

    .line 88
    :goto_1
    const/16 v19, 0x0

    .line 89
    .line 90
    const/16 v21, 0x2

    .line 91
    .line 92
    goto :goto_2

    .line 93
    :cond_1
    cmpl-double v3, v9, v13

    .line 94
    .line 95
    if-ltz v3, :cond_2

    .line 96
    .line 97
    move-wide v3, v13

    .line 98
    goto :goto_1

    .line 99
    :cond_2
    iget-object v3, v1, Lcom/google/android/gms/ads/internal/util/p;->d:Ljava/lang/Object;

    .line 100
    .line 101
    check-cast v3, [D

    .line 102
    .line 103
    invoke-static {v3, v9, v10}, Ljava/util/Arrays;->binarySearch([DD)I

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    if-gez v3, :cond_3

    .line 108
    .line 109
    neg-int v3, v3

    .line 110
    sub-int/2addr v3, v4

    .line 111
    :cond_3
    iget-object v4, v1, Lcom/google/android/gms/ads/internal/util/p;->c:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast v4, [F

    .line 114
    .line 115
    aget v19, v4, v3

    .line 116
    .line 117
    add-int/lit8 v20, v3, -0x1

    .line 118
    .line 119
    aget v4, v4, v20

    .line 120
    .line 121
    const/16 v21, 0x2

    .line 122
    .line 123
    sub-float v5, v19, v4

    .line 124
    .line 125
    const/16 v19, 0x0

    .line 126
    .line 127
    float-to-double v6, v5

    .line 128
    iget-object v5, v1, Lcom/google/android/gms/ads/internal/util/p;->d:Ljava/lang/Object;

    .line 129
    .line 130
    check-cast v5, [D

    .line 131
    .line 132
    aget-wide v22, v5, v3

    .line 133
    .line 134
    aget-wide v24, v5, v20

    .line 135
    .line 136
    sub-double v22, v22, v24

    .line 137
    .line 138
    div-double v6, v6, v22

    .line 139
    .line 140
    mul-double v9, v9, v6

    .line 141
    .line 142
    float-to-double v3, v4

    .line 143
    mul-double v6, v6, v24

    .line 144
    .line 145
    sub-double/2addr v3, v6

    .line 146
    add-double/2addr v3, v9

    .line 147
    :goto_2
    add-double/2addr v3, v15

    .line 148
    iget v5, v1, Lcom/google/android/gms/ads/internal/util/p;->b:I

    .line 149
    .line 150
    const-wide v6, 0x401921fb54442d18L    # 6.283185307179586

    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    const-wide/high16 v8, 0x4000000000000000L    # 2.0

    .line 156
    .line 157
    const-wide/high16 v15, 0x4010000000000000L    # 4.0

    .line 158
    .line 159
    packed-switch v5, :pswitch_data_0

    .line 160
    .line 161
    .line 162
    mul-double v3, v3, v6

    .line 163
    .line 164
    mul-double v6, v6, v17

    .line 165
    .line 166
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 167
    .line 168
    .line 169
    move-result-wide v5

    .line 170
    :goto_3
    mul-double v7, v5, v3

    .line 171
    .line 172
    goto :goto_5

    .line 173
    :pswitch_0
    iget-object v1, v1, Lcom/google/android/gms/ads/internal/util/p;->f:Ljava/lang/Object;

    .line 174
    .line 175
    check-cast v1, Lv/i;

    .line 176
    .line 177
    rem-double v3, v17, v13

    .line 178
    .line 179
    invoke-virtual {v1, v3, v4}, Lv/i;->z(D)D

    .line 180
    .line 181
    .line 182
    move-result-wide v7

    .line 183
    goto :goto_5

    .line 184
    :pswitch_1
    mul-double v3, v3, v15

    .line 185
    .line 186
    mul-double v17, v17, v15

    .line 187
    .line 188
    add-double v17, v17, v8

    .line 189
    .line 190
    rem-double v17, v17, v15

    .line 191
    .line 192
    sub-double v17, v17, v8

    .line 193
    .line 194
    mul-double v7, v17, v3

    .line 195
    .line 196
    goto :goto_5

    .line 197
    :pswitch_2
    const-wide v8, -0x3fe6de04abbbd2e8L    # -6.283185307179586

    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    mul-double v8, v8, v3

    .line 203
    .line 204
    mul-double v6, v6, v17

    .line 205
    .line 206
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 207
    .line 208
    .line 209
    move-result-wide v3

    .line 210
    :goto_4
    :pswitch_3
    mul-double v7, v3, v8

    .line 211
    .line 212
    goto :goto_5

    .line 213
    :pswitch_4
    neg-double v3, v3

    .line 214
    goto :goto_4

    .line 215
    :pswitch_5
    mul-double v3, v3, v15

    .line 216
    .line 217
    mul-double v17, v17, v15

    .line 218
    .line 219
    const-wide/high16 v5, 0x4008000000000000L    # 3.0

    .line 220
    .line 221
    add-double v17, v17, v5

    .line 222
    .line 223
    rem-double v17, v17, v15

    .line 224
    .line 225
    sub-double v17, v17, v8

    .line 226
    .line 227
    invoke-static/range {v17 .. v18}, Ljava/lang/Math;->signum(D)D

    .line 228
    .line 229
    .line 230
    move-result-wide v5

    .line 231
    goto :goto_3

    .line 232
    :pswitch_6
    const-wide/16 v7, 0x0

    .line 233
    .line 234
    :goto_5
    iget-object v1, v2, LQ0/j;->i:Ljava/lang/Object;

    .line 235
    .line 236
    check-cast v1, [D

    .line 237
    .line 238
    aget-wide v3, v1, v19

    .line 239
    .line 240
    aget-wide v5, v1, v21

    .line 241
    .line 242
    mul-double v11, v11, v5

    .line 243
    .line 244
    add-double/2addr v11, v3

    .line 245
    iget-object v1, v2, LQ0/j;->h:Ljava/lang/Object;

    .line 246
    .line 247
    check-cast v1, [D

    .line 248
    .line 249
    aget-wide v2, v1, v21

    .line 250
    .line 251
    mul-double v7, v7, v2

    .line 252
    .line 253
    add-double/2addr v7, v11

    .line 254
    double-to-float v1, v7

    .line 255
    return v1

    .line 256
    nop

    .line 257
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_3
        :pswitch_4
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public d(Landroidx/constraintlayout/widget/a;)V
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

.method public abstract e(Landroid/view/View;F)V
.end method

.method public final f()V
    .locals 29

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Ly/f;->f:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_0

    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    new-instance v3, LB/j;

    .line 13
    .line 14
    const/16 v4, 0xb

    .line 15
    .line 16
    invoke-direct {v3, v4}, LB/j;-><init>(I)V

    .line 17
    .line 18
    .line 19
    invoke-static {v1, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 20
    .line 21
    .line 22
    new-array v3, v2, [D

    .line 23
    .line 24
    const/4 v4, 0x2

    .line 25
    new-array v5, v4, [I

    .line 26
    .line 27
    const/4 v6, 0x1

    .line 28
    const/4 v7, 0x3

    .line 29
    aput v7, v5, v6

    .line 30
    .line 31
    const/4 v8, 0x0

    .line 32
    aput v2, v5, v8

    .line 33
    .line 34
    sget-object v9, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 35
    .line 36
    invoke-static {v9, v5}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    check-cast v5, [[D

    .line 41
    .line 42
    new-instance v10, LQ0/j;

    .line 43
    .line 44
    iget v11, v0, Ly/f;->c:I

    .line 45
    .line 46
    iget-object v12, v0, Ly/f;->d:Ljava/lang/String;

    .line 47
    .line 48
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 49
    .line 50
    .line 51
    new-instance v13, Lcom/google/android/gms/ads/internal/util/p;

    .line 52
    .line 53
    invoke-direct {v13}, Lcom/google/android/gms/ads/internal/util/p;-><init>()V

    .line 54
    .line 55
    .line 56
    new-array v14, v8, [F

    .line 57
    .line 58
    iput-object v14, v13, Lcom/google/android/gms/ads/internal/util/p;->c:Ljava/lang/Object;

    .line 59
    .line 60
    new-array v14, v8, [D

    .line 61
    .line 62
    iput-object v14, v13, Lcom/google/android/gms/ads/internal/util/p;->d:Ljava/lang/Object;

    .line 63
    .line 64
    iput-object v13, v10, LQ0/j;->a:Ljava/lang/Object;

    .line 65
    .line 66
    iput v11, v13, Lcom/google/android/gms/ads/internal/util/p;->b:I

    .line 67
    .line 68
    if-eqz v12, :cond_4

    .line 69
    .line 70
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 71
    .line 72
    .line 73
    move-result v11

    .line 74
    div-int/2addr v11, v4

    .line 75
    new-array v11, v11, [D

    .line 76
    .line 77
    const/16 v16, 0x3

    .line 78
    .line 79
    const/16 v7, 0x28

    .line 80
    .line 81
    invoke-virtual {v12, v7}, Ljava/lang/String;->indexOf(I)I

    .line 82
    .line 83
    .line 84
    move-result v7

    .line 85
    add-int/2addr v7, v6

    .line 86
    const/16 v17, 0x0

    .line 87
    .line 88
    const/16 v8, 0x2c

    .line 89
    .line 90
    invoke-virtual {v12, v8, v7}, Ljava/lang/String;->indexOf(II)I

    .line 91
    .line 92
    .line 93
    move-result v18

    .line 94
    move/from16 v6, v18

    .line 95
    .line 96
    const/16 v18, 0x1

    .line 97
    .line 98
    const/16 v19, 0x0

    .line 99
    .line 100
    const-wide/high16 v20, 0x3ff0000000000000L    # 1.0

    .line 101
    .line 102
    :goto_0
    const/4 v14, -0x1

    .line 103
    if-eq v6, v14, :cond_1

    .line 104
    .line 105
    invoke-virtual {v12, v7, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    invoke-virtual {v7}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 110
    .line 111
    .line 112
    move-result-object v7

    .line 113
    add-int/lit8 v14, v19, 0x1

    .line 114
    .line 115
    invoke-static {v7}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 116
    .line 117
    .line 118
    move-result-wide v22

    .line 119
    aput-wide v22, v11, v19

    .line 120
    .line 121
    add-int/lit8 v7, v6, 0x1

    .line 122
    .line 123
    invoke-virtual {v12, v8, v7}, Ljava/lang/String;->indexOf(II)I

    .line 124
    .line 125
    .line 126
    move-result v6

    .line 127
    move/from16 v19, v14

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_1
    const/16 v6, 0x29

    .line 131
    .line 132
    invoke-virtual {v12, v6, v7}, Ljava/lang/String;->indexOf(II)I

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    invoke-virtual {v12, v7, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v6

    .line 140
    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 141
    .line 142
    .line 143
    move-result-object v6

    .line 144
    add-int/lit8 v7, v19, 0x1

    .line 145
    .line 146
    invoke-static {v6}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 147
    .line 148
    .line 149
    move-result-wide v14

    .line 150
    aput-wide v14, v11, v19

    .line 151
    .line 152
    invoke-static {v11, v7}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 153
    .line 154
    .line 155
    move-result-object v6

    .line 156
    array-length v7, v6

    .line 157
    mul-int/lit8 v7, v7, 0x3

    .line 158
    .line 159
    sub-int/2addr v7, v4

    .line 160
    array-length v8, v6

    .line 161
    add-int/lit8 v8, v8, -0x1

    .line 162
    .line 163
    int-to-double v11, v8

    .line 164
    div-double v14, v20, v11

    .line 165
    .line 166
    new-array v11, v4, [I

    .line 167
    .line 168
    aput v18, v11, v18

    .line 169
    .line 170
    aput v7, v11, v17

    .line 171
    .line 172
    invoke-static {v9, v11}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 173
    .line 174
    .line 175
    move-result-object v11

    .line 176
    check-cast v11, [[D

    .line 177
    .line 178
    new-array v7, v7, [D

    .line 179
    .line 180
    const/4 v12, 0x0

    .line 181
    const/16 v19, 0x2

    .line 182
    .line 183
    :goto_1
    array-length v4, v6

    .line 184
    if-ge v12, v4, :cond_3

    .line 185
    .line 186
    aget-wide v22, v6, v12

    .line 187
    .line 188
    add-int v4, v12, v8

    .line 189
    .line 190
    aget-object v24, v11, v4

    .line 191
    .line 192
    aput-wide v22, v24, v17

    .line 193
    .line 194
    move-wide/from16 v24, v14

    .line 195
    .line 196
    int-to-double v14, v12

    .line 197
    mul-double v14, v14, v24

    .line 198
    .line 199
    aput-wide v14, v7, v4

    .line 200
    .line 201
    if-lez v12, :cond_2

    .line 202
    .line 203
    mul-int/lit8 v4, v8, 0x2

    .line 204
    .line 205
    add-int/2addr v4, v12

    .line 206
    aget-object v26, v11, v4

    .line 207
    .line 208
    add-double v27, v22, v20

    .line 209
    .line 210
    aput-wide v27, v26, v17

    .line 211
    .line 212
    add-double v26, v14, v20

    .line 213
    .line 214
    aput-wide v26, v7, v4

    .line 215
    .line 216
    add-int/lit8 v4, v12, -0x1

    .line 217
    .line 218
    aget-object v26, v11, v4

    .line 219
    .line 220
    sub-double v22, v22, v20

    .line 221
    .line 222
    sub-double v22, v22, v24

    .line 223
    .line 224
    aput-wide v22, v26, v17

    .line 225
    .line 226
    const-wide/high16 v22, -0x4010000000000000L    # -1.0

    .line 227
    .line 228
    add-double v14, v14, v22

    .line 229
    .line 230
    sub-double v14, v14, v24

    .line 231
    .line 232
    aput-wide v14, v7, v4

    .line 233
    .line 234
    :cond_2
    add-int/lit8 v12, v12, 0x1

    .line 235
    .line 236
    move-wide/from16 v14, v24

    .line 237
    .line 238
    goto :goto_1

    .line 239
    :cond_3
    new-instance v4, Lv/i;

    .line 240
    .line 241
    invoke-direct {v4, v7, v11}, Lv/i;-><init>([D[[D)V

    .line 242
    .line 243
    .line 244
    iput-object v4, v13, Lcom/google/android/gms/ads/internal/util/p;->f:Ljava/lang/Object;

    .line 245
    .line 246
    goto :goto_2

    .line 247
    :cond_4
    const/16 v16, 0x3

    .line 248
    .line 249
    const/16 v17, 0x0

    .line 250
    .line 251
    const/16 v18, 0x1

    .line 252
    .line 253
    const/16 v19, 0x2

    .line 254
    .line 255
    const-wide/high16 v20, 0x3ff0000000000000L    # 1.0

    .line 256
    .line 257
    :goto_2
    new-array v4, v2, [F

    .line 258
    .line 259
    iput-object v4, v10, LQ0/j;->b:Ljava/lang/Object;

    .line 260
    .line 261
    new-array v4, v2, [D

    .line 262
    .line 263
    iput-object v4, v10, LQ0/j;->c:Ljava/lang/Object;

    .line 264
    .line 265
    new-array v4, v2, [F

    .line 266
    .line 267
    iput-object v4, v10, LQ0/j;->d:Ljava/lang/Object;

    .line 268
    .line 269
    new-array v4, v2, [F

    .line 270
    .line 271
    iput-object v4, v10, LQ0/j;->e:Ljava/lang/Object;

    .line 272
    .line 273
    new-array v4, v2, [F

    .line 274
    .line 275
    iput-object v4, v10, LQ0/j;->f:Ljava/lang/Object;

    .line 276
    .line 277
    new-array v2, v2, [F

    .line 278
    .line 279
    iput-object v10, v0, Ly/f;->a:LQ0/j;

    .line 280
    .line 281
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    const/4 v4, 0x0

    .line 286
    const/4 v6, 0x0

    .line 287
    :goto_3
    if-ge v6, v2, :cond_5

    .line 288
    .line 289
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v7

    .line 293
    add-int/lit8 v6, v6, 0x1

    .line 294
    .line 295
    check-cast v7, Lv/g;

    .line 296
    .line 297
    iget v8, v7, Lv/g;->d:F

    .line 298
    .line 299
    float-to-double v10, v8

    .line 300
    const-wide v12, 0x3f847ae147ae147bL    # 0.01

    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    mul-double v10, v10, v12

    .line 306
    .line 307
    aput-wide v10, v3, v4

    .line 308
    .line 309
    aget-object v10, v5, v4

    .line 310
    .line 311
    iget v11, v7, Lv/g;->b:F

    .line 312
    .line 313
    float-to-double v12, v11

    .line 314
    aput-wide v12, v10, v17

    .line 315
    .line 316
    iget v12, v7, Lv/g;->c:F

    .line 317
    .line 318
    float-to-double v13, v12

    .line 319
    aput-wide v13, v10, v18

    .line 320
    .line 321
    iget v13, v7, Lv/g;->e:F

    .line 322
    .line 323
    float-to-double v14, v13

    .line 324
    aput-wide v14, v10, v19

    .line 325
    .line 326
    iget-object v10, v0, Ly/f;->a:LQ0/j;

    .line 327
    .line 328
    iget v7, v7, Lv/g;->a:I

    .line 329
    .line 330
    int-to-double v14, v7

    .line 331
    const-wide/high16 v22, 0x4059000000000000L    # 100.0

    .line 332
    .line 333
    div-double v14, v14, v22

    .line 334
    .line 335
    iget-object v7, v10, LQ0/j;->c:Ljava/lang/Object;

    .line 336
    .line 337
    check-cast v7, [D

    .line 338
    .line 339
    aput-wide v14, v7, v4

    .line 340
    .line 341
    iget-object v7, v10, LQ0/j;->d:Ljava/lang/Object;

    .line 342
    .line 343
    check-cast v7, [F

    .line 344
    .line 345
    aput v8, v7, v4

    .line 346
    .line 347
    iget-object v7, v10, LQ0/j;->e:Ljava/lang/Object;

    .line 348
    .line 349
    check-cast v7, [F

    .line 350
    .line 351
    aput v12, v7, v4

    .line 352
    .line 353
    iget-object v7, v10, LQ0/j;->f:Ljava/lang/Object;

    .line 354
    .line 355
    check-cast v7, [F

    .line 356
    .line 357
    aput v13, v7, v4

    .line 358
    .line 359
    iget-object v7, v10, LQ0/j;->b:Ljava/lang/Object;

    .line 360
    .line 361
    check-cast v7, [F

    .line 362
    .line 363
    aput v11, v7, v4

    .line 364
    .line 365
    add-int/lit8 v4, v4, 0x1

    .line 366
    .line 367
    goto :goto_3

    .line 368
    :cond_5
    iget-object v1, v0, Ly/f;->a:LQ0/j;

    .line 369
    .line 370
    iget-object v2, v1, LQ0/j;->c:Ljava/lang/Object;

    .line 371
    .line 372
    check-cast v2, [D

    .line 373
    .line 374
    array-length v4, v2

    .line 375
    const/4 v6, 0x2

    .line 376
    new-array v7, v6, [I

    .line 377
    .line 378
    aput v16, v7, v18

    .line 379
    .line 380
    aput v4, v7, v17

    .line 381
    .line 382
    invoke-static {v9, v7}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 383
    .line 384
    .line 385
    move-result-object v4

    .line 386
    check-cast v4, [[D

    .line 387
    .line 388
    iget-object v7, v1, LQ0/j;->b:Ljava/lang/Object;

    .line 389
    .line 390
    check-cast v7, [F

    .line 391
    .line 392
    array-length v8, v7

    .line 393
    add-int/2addr v8, v6

    .line 394
    new-array v8, v8, [D

    .line 395
    .line 396
    iput-object v8, v1, LQ0/j;->h:Ljava/lang/Object;

    .line 397
    .line 398
    array-length v8, v7

    .line 399
    add-int/2addr v8, v6

    .line 400
    new-array v6, v8, [D

    .line 401
    .line 402
    iput-object v6, v1, LQ0/j;->i:Ljava/lang/Object;

    .line 403
    .line 404
    aget-wide v8, v2, v17

    .line 405
    .line 406
    iget-object v6, v1, LQ0/j;->d:Ljava/lang/Object;

    .line 407
    .line 408
    check-cast v6, [F

    .line 409
    .line 410
    iget-object v10, v1, LQ0/j;->a:Ljava/lang/Object;

    .line 411
    .line 412
    check-cast v10, Lcom/google/android/gms/ads/internal/util/p;

    .line 413
    .line 414
    const-wide/16 v11, 0x0

    .line 415
    .line 416
    cmpl-double v13, v8, v11

    .line 417
    .line 418
    if-lez v13, :cond_6

    .line 419
    .line 420
    aget v8, v6, v17

    .line 421
    .line 422
    invoke-virtual {v10, v11, v12, v8}, Lcom/google/android/gms/ads/internal/util/p;->a(DF)V

    .line 423
    .line 424
    .line 425
    :cond_6
    array-length v8, v2

    .line 426
    add-int/lit8 v8, v8, -0x1

    .line 427
    .line 428
    aget-wide v13, v2, v8

    .line 429
    .line 430
    cmpg-double v9, v13, v20

    .line 431
    .line 432
    if-gez v9, :cond_7

    .line 433
    .line 434
    aget v8, v6, v8

    .line 435
    .line 436
    move-wide/from16 v13, v20

    .line 437
    .line 438
    invoke-virtual {v10, v13, v14, v8}, Lcom/google/android/gms/ads/internal/util/p;->a(DF)V

    .line 439
    .line 440
    .line 441
    :cond_7
    const/4 v8, 0x0

    .line 442
    :goto_4
    array-length v9, v4

    .line 443
    if-ge v8, v9, :cond_8

    .line 444
    .line 445
    aget-object v9, v4, v8

    .line 446
    .line 447
    iget-object v13, v1, LQ0/j;->e:Ljava/lang/Object;

    .line 448
    .line 449
    check-cast v13, [F

    .line 450
    .line 451
    aget v13, v13, v8

    .line 452
    .line 453
    float-to-double v13, v13

    .line 454
    aput-wide v13, v9, v17

    .line 455
    .line 456
    iget-object v13, v1, LQ0/j;->f:Ljava/lang/Object;

    .line 457
    .line 458
    check-cast v13, [F

    .line 459
    .line 460
    aget v13, v13, v8

    .line 461
    .line 462
    float-to-double v13, v13

    .line 463
    aput-wide v13, v9, v18

    .line 464
    .line 465
    aget v13, v7, v8

    .line 466
    .line 467
    float-to-double v13, v13

    .line 468
    const/16 v19, 0x2

    .line 469
    .line 470
    aput-wide v13, v9, v19

    .line 471
    .line 472
    aget-wide v13, v2, v8

    .line 473
    .line 474
    aget v9, v6, v8

    .line 475
    .line 476
    invoke-virtual {v10, v13, v14, v9}, Lcom/google/android/gms/ads/internal/util/p;->a(DF)V

    .line 477
    .line 478
    .line 479
    add-int/lit8 v8, v8, 0x1

    .line 480
    .line 481
    goto :goto_4

    .line 482
    :cond_8
    move-wide v7, v11

    .line 483
    const/4 v6, 0x0

    .line 484
    :goto_5
    iget-object v9, v10, Lcom/google/android/gms/ads/internal/util/p;->c:Ljava/lang/Object;

    .line 485
    .line 486
    check-cast v9, [F

    .line 487
    .line 488
    array-length v13, v9

    .line 489
    if-ge v6, v13, :cond_9

    .line 490
    .line 491
    aget v9, v9, v6

    .line 492
    .line 493
    float-to-double v13, v9

    .line 494
    add-double/2addr v7, v13

    .line 495
    add-int/lit8 v6, v6, 0x1

    .line 496
    .line 497
    goto :goto_5

    .line 498
    :cond_9
    move-wide v13, v11

    .line 499
    const/4 v6, 0x1

    .line 500
    :goto_6
    iget-object v9, v10, Lcom/google/android/gms/ads/internal/util/p;->c:Ljava/lang/Object;

    .line 501
    .line 502
    check-cast v9, [F

    .line 503
    .line 504
    array-length v15, v9

    .line 505
    const/high16 v16, 0x40000000    # 2.0f

    .line 506
    .line 507
    if-ge v6, v15, :cond_a

    .line 508
    .line 509
    add-int/lit8 v15, v6, -0x1

    .line 510
    .line 511
    aget v19, v9, v15

    .line 512
    .line 513
    aget v9, v9, v6

    .line 514
    .line 515
    add-float v19, v19, v9

    .line 516
    .line 517
    div-float v9, v19, v16

    .line 518
    .line 519
    move-wide/from16 v19, v11

    .line 520
    .line 521
    iget-object v11, v10, Lcom/google/android/gms/ads/internal/util/p;->d:Ljava/lang/Object;

    .line 522
    .line 523
    check-cast v11, [D

    .line 524
    .line 525
    aget-wide v21, v11, v6

    .line 526
    .line 527
    aget-wide v15, v11, v15

    .line 528
    .line 529
    sub-double v21, v21, v15

    .line 530
    .line 531
    float-to-double v11, v9

    .line 532
    mul-double v21, v21, v11

    .line 533
    .line 534
    add-double v13, v21, v13

    .line 535
    .line 536
    add-int/lit8 v6, v6, 0x1

    .line 537
    .line 538
    move-wide/from16 v11, v19

    .line 539
    .line 540
    goto :goto_6

    .line 541
    :cond_a
    move-wide/from16 v19, v11

    .line 542
    .line 543
    const/4 v6, 0x0

    .line 544
    :goto_7
    iget-object v9, v10, Lcom/google/android/gms/ads/internal/util/p;->c:Ljava/lang/Object;

    .line 545
    .line 546
    check-cast v9, [F

    .line 547
    .line 548
    array-length v11, v9

    .line 549
    if-ge v6, v11, :cond_b

    .line 550
    .line 551
    aget v11, v9, v6

    .line 552
    .line 553
    move-wide/from16 v21, v7

    .line 554
    .line 555
    move v8, v6

    .line 556
    div-double v6, v21, v13

    .line 557
    .line 558
    double-to-float v6, v6

    .line 559
    mul-float v11, v11, v6

    .line 560
    .line 561
    aput v11, v9, v8

    .line 562
    .line 563
    add-int/lit8 v6, v8, 0x1

    .line 564
    .line 565
    move-wide/from16 v7, v21

    .line 566
    .line 567
    goto :goto_7

    .line 568
    :cond_b
    iget-object v6, v10, Lcom/google/android/gms/ads/internal/util/p;->e:Ljava/io/Serializable;

    .line 569
    .line 570
    check-cast v6, [D

    .line 571
    .line 572
    aput-wide v19, v6, v17

    .line 573
    .line 574
    const/4 v6, 0x1

    .line 575
    :goto_8
    iget-object v7, v10, Lcom/google/android/gms/ads/internal/util/p;->c:Ljava/lang/Object;

    .line 576
    .line 577
    check-cast v7, [F

    .line 578
    .line 579
    array-length v8, v7

    .line 580
    if-ge v6, v8, :cond_c

    .line 581
    .line 582
    add-int/lit8 v8, v6, -0x1

    .line 583
    .line 584
    aget v9, v7, v8

    .line 585
    .line 586
    aget v7, v7, v6

    .line 587
    .line 588
    add-float/2addr v9, v7

    .line 589
    div-float v9, v9, v16

    .line 590
    .line 591
    iget-object v7, v10, Lcom/google/android/gms/ads/internal/util/p;->d:Ljava/lang/Object;

    .line 592
    .line 593
    check-cast v7, [D

    .line 594
    .line 595
    aget-wide v11, v7, v6

    .line 596
    .line 597
    aget-wide v13, v7, v8

    .line 598
    .line 599
    sub-double/2addr v11, v13

    .line 600
    iget-object v7, v10, Lcom/google/android/gms/ads/internal/util/p;->e:Ljava/io/Serializable;

    .line 601
    .line 602
    check-cast v7, [D

    .line 603
    .line 604
    aget-wide v13, v7, v8

    .line 605
    .line 606
    float-to-double v8, v9

    .line 607
    mul-double v11, v11, v8

    .line 608
    .line 609
    add-double/2addr v11, v13

    .line 610
    aput-wide v11, v7, v6

    .line 611
    .line 612
    add-int/lit8 v6, v6, 0x1

    .line 613
    .line 614
    goto :goto_8

    .line 615
    :cond_c
    array-length v6, v2

    .line 616
    const/4 v7, 0x1

    .line 617
    if-le v6, v7, :cond_d

    .line 618
    .line 619
    const/4 v6, 0x0

    .line 620
    invoke-static {v6, v2, v4}, Lc2/a;->o(I[D[[D)Lc2/a;

    .line 621
    .line 622
    .line 623
    move-result-object v2

    .line 624
    iput-object v2, v1, LQ0/j;->g:Ljava/lang/Object;

    .line 625
    .line 626
    goto :goto_9

    .line 627
    :cond_d
    const/4 v6, 0x0

    .line 628
    const/4 v2, 0x0

    .line 629
    iput-object v2, v1, LQ0/j;->g:Ljava/lang/Object;

    .line 630
    .line 631
    :goto_9
    invoke-static {v6, v3, v5}, Lc2/a;->o(I[D[[D)Lc2/a;

    .line 632
    .line 633
    .line 634
    return-void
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
.end method

.method public final toString()Ljava/lang/String;
    .locals 9

    .line 1
    iget-object v0, p0, Ly/f;->b:Ljava/lang/String;

    .line 2
    .line 3
    new-instance v1, Ljava/text/DecimalFormat;

    .line 4
    .line 5
    const-string v2, "##.##"

    .line 6
    .line 7
    invoke-direct {v1, v2}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, Ly/f;->f:Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    const/4 v4, 0x0

    .line 17
    :goto_0
    if-ge v4, v3, :cond_0

    .line 18
    .line 19
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v5

    .line 23
    add-int/lit8 v4, v4, 0x1

    .line 24
    .line 25
    check-cast v5, Lv/g;

    .line 26
    .line 27
    new-instance v6, Ljava/lang/StringBuilder;

    .line 28
    .line 29
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 33
    .line 34
    .line 35
    const-string v0, "["

    .line 36
    .line 37
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v0, v5, Lv/g;->a:I

    .line 41
    .line 42
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    const-string v0, " , "

    .line 46
    .line 47
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    iget v0, v5, Lv/g;->b:F

    .line 51
    .line 52
    float-to-double v7, v0

    .line 53
    invoke-virtual {v1, v7, v8}, Ljava/text/NumberFormat;->format(D)Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v0, "] "

    .line 61
    .line 62
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    return-object v0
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
