.class public final LP3/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public final b:Ljava/util/ArrayList;

.field public c:I


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    const/16 v1, 0xc

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LP3/d;->a:Ljava/util/ArrayList;

    .line 12
    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    .line 15
    const/4 v1, 0x4

    .line 16
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, LP3/d;->b:Ljava/util/ArrayList;

    .line 20
    .line 21
    const/4 v0, 0x3

    .line 22
    iput v0, p0, LP3/d;->c:I

    .line 23
    .line 24
    return-void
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

.method public static a(Landroid/content/Context;LP3/a;IILandroid/util/LongSparseArray;Landroid/database/sqlite/SQLiteDatabase;ZLjava/util/HashMap;)LP3/c;
    .locals 8

    .line 1
    iget v0, p1, LP3/a;->b:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_4

    .line 5
    .line 6
    iget-wide v0, p1, LP3/a;->a:J

    .line 7
    .line 8
    invoke-virtual {p4, v0, v1}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p4

    .line 12
    check-cast p4, Ljava/util/List;

    .line 13
    .line 14
    if-eqz p4, :cond_5

    .line 15
    .line 16
    invoke-interface {p4}, Ljava/util/List;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    new-instance v0, LD3/f;

    .line 24
    .line 25
    const/4 v1, 0x4

    .line 26
    invoke-direct {v0, v1}, LD3/f;-><init>(I)V

    .line 27
    .line 28
    .line 29
    invoke-static {p4, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 30
    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    invoke-interface {p4}, Ljava/util/List;->size()I

    .line 34
    .line 35
    .line 36
    move-result v1

    .line 37
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    new-array v7, v0, [Landroid/graphics/Bitmap;

    .line 42
    .line 43
    const/4 v1, 0x0

    .line 44
    const/4 v2, 0x0

    .line 45
    :goto_0
    if-ge v1, v0, :cond_2

    .line 46
    .line 47
    invoke-interface {p4, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    check-cast v3, LP3/a;

    .line 52
    .line 53
    invoke-static {p0, v3, p5, p6, p7}, LP3/d;->c(Landroid/content/Context;LP3/a;Landroid/database/sqlite/SQLiteDatabase;ZLjava/util/HashMap;)Lg2/g;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    if-eqz v3, :cond_1

    .line 58
    .line 59
    iget-object v3, v3, Lg2/g;->l:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v3, Landroid/graphics/Bitmap;

    .line 62
    .line 63
    aput-object v3, v7, v1

    .line 64
    .line 65
    add-int/lit8 v2, v2, 0x1

    .line 66
    .line 67
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    if-nez v2, :cond_3

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_3
    new-instance v1, LP3/c;

    .line 74
    .line 75
    const/4 v2, 0x1

    .line 76
    iget-object v5, p1, LP3/a;->g:Ljava/lang/String;

    .line 77
    .line 78
    const/4 v6, 0x0

    .line 79
    move v3, p2

    .line 80
    move v4, p3

    .line 81
    invoke-direct/range {v1 .. v7}, LP3/c;-><init>(IIILjava/lang/String;Landroid/graphics/Bitmap;[Landroid/graphics/Bitmap;)V

    .line 82
    .line 83
    .line 84
    return-object v1

    .line 85
    :cond_4
    invoke-static {p0, p1, p5, p6, p7}, LP3/d;->c(Landroid/content/Context;LP3/a;Landroid/database/sqlite/SQLiteDatabase;ZLjava/util/HashMap;)Lg2/g;

    .line 86
    .line 87
    .line 88
    move-result-object p0

    .line 89
    if-nez p0, :cond_6

    .line 90
    .line 91
    :cond_5
    :goto_1
    const/4 p0, 0x0

    .line 92
    return-object p0

    .line 93
    :cond_6
    iget-object p1, p1, LP3/a;->g:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result p4

    .line 99
    if-nez p4, :cond_7

    .line 100
    .line 101
    :goto_2
    move-object p4, p1

    .line 102
    move-object p1, p0

    .line 103
    goto :goto_3

    .line 104
    :cond_7
    iget-object p1, p0, Lg2/g;->m:Ljava/lang/Object;

    .line 105
    .line 106
    check-cast p1, Ljava/lang/String;

    .line 107
    .line 108
    if-eqz p1, :cond_8

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_8
    const-string p1, ""

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :goto_3
    new-instance p0, LP3/c;

    .line 115
    .line 116
    iget-object p1, p1, Lg2/g;->l:Ljava/lang/Object;

    .line 117
    .line 118
    move-object p5, p1

    .line 119
    check-cast p5, Landroid/graphics/Bitmap;

    .line 120
    .line 121
    const/4 p1, 0x0

    .line 122
    const/4 p6, 0x0

    .line 123
    invoke-direct/range {p0 .. p6}, LP3/c;-><init>(IIILjava/lang/String;Landroid/graphics/Bitmap;[Landroid/graphics/Bitmap;)V

    .line 124
    .line 125
    .line 126
    return-object p0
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
.end method

.method public static b(Landroid/content/Context;)LP3/d;
    .locals 39

    .line 1
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 2
    .line 3
    .line 4
    move-result-object v1

    .line 5
    invoke-static {v1}, Lw3/M;->l(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    invoke-static {v1}, Lcom/anagh/openliquid/internal/ioslauncher/j;->d(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "screenRank"

    .line 12
    .line 13
    const-string v2, "_id"

    .line 14
    .line 15
    const-string v3, "app_icons.db"

    .line 16
    .line 17
    invoke-virtual {v1, v3}, Landroid/content/Context;->getDatabasePath(Ljava/lang/String;)Ljava/io/File;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const/4 v11, 0x0

    .line 22
    if-eqz v3, :cond_0

    .line 23
    .line 24
    :try_start_0
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 25
    .line 26
    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 29
    .line 30
    invoke-virtual {v3}, Ljava/io/File;->getPath()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    const/16 v4, 0x11

    .line 35
    .line 36
    invoke-static {v3, v11, v4}, Landroid/database/sqlite/SQLiteDatabase;->openDatabase(Ljava/lang/String;Landroid/database/sqlite/SQLiteDatabase$CursorFactory;I)Landroid/database/sqlite/SQLiteDatabase;

    .line 37
    .line 38
    .line 39
    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    move-object v6, v3

    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    nop

    .line 43
    move-object v0, v11

    .line 44
    move-object v6, v0

    .line 45
    goto/16 :goto_1b

    .line 46
    .line 47
    :cond_0
    move-object v6, v11

    .line 48
    :goto_0
    :try_start_1
    new-instance v3, Landroid/util/LongSparseArray;

    .line 49
    .line 50
    invoke-direct {v3}, Landroid/util/LongSparseArray;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_d

    .line 51
    .line 52
    .line 53
    :try_start_2
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 54
    .line 55
    .line 56
    move-result-object v12

    .line 57
    sget-object v13, Lcom/anagh/openliquid/internal/B2;->a:Landroid/net/Uri;

    .line 58
    .line 59
    filled-new-array {v2, v0}, [Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v14

    .line 63
    const-string v17, "screenRank ASC"

    .line 64
    .line 65
    const/4 v15, 0x0

    .line 66
    const/16 v16, 0x0

    .line 67
    .line 68
    invoke-virtual/range {v12 .. v17}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 69
    .line 70
    .line 71
    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 72
    if-eqz v4, :cond_2

    .line 73
    .line 74
    :try_start_3
    invoke-interface {v4, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 75
    .line 76
    .line 77
    move-result v5

    .line 78
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 79
    .line 80
    .line 81
    move-result v0

    .line 82
    const/4 v7, 0x0

    .line 83
    :goto_1
    invoke-interface {v4}, Landroid/database/Cursor;->moveToNext()Z

    .line 84
    .line 85
    .line 86
    move-result v8

    .line 87
    if-eqz v8, :cond_2

    .line 88
    .line 89
    invoke-interface {v4, v5}, Landroid/database/Cursor;->getLong(I)J

    .line 90
    .line 91
    .line 92
    move-result-wide v12

    .line 93
    if-ltz v0, :cond_1

    .line 94
    .line 95
    invoke-interface {v4, v0}, Landroid/database/Cursor;->getInt(I)I

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    goto :goto_2

    .line 100
    :catchall_1
    move-exception v0

    .line 101
    move-object v5, v0

    .line 102
    goto :goto_3

    .line 103
    :cond_1
    move v8, v7

    .line 104
    :goto_2
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 105
    .line 106
    .line 107
    move-result-object v8

    .line 108
    invoke-virtual {v3, v12, v13, v8}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 109
    .line 110
    .line 111
    add-int/lit8 v7, v7, 0x1

    .line 112
    .line 113
    goto :goto_1

    .line 114
    :goto_3
    :try_start_4
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 115
    .line 116
    .line 117
    goto :goto_4

    .line 118
    :catchall_2
    move-exception v0

    .line 119
    :try_start_5
    invoke-virtual {v5, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 120
    .line 121
    .line 122
    :goto_4
    throw v5

    .line 123
    :cond_2
    if-eqz v4, :cond_3

    .line 124
    .line 125
    invoke-interface {v4}, Landroid/database/Cursor;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 126
    .line 127
    .line 128
    :catchall_3
    :cond_3
    :try_start_6
    const-string v12, "_id"

    .line 129
    .line 130
    const-string v13, "title"

    .line 131
    .line 132
    const-string v14, "intent"

    .line 133
    .line 134
    const-string v15, "container"

    .line 135
    .line 136
    const-string v16, "screen"

    .line 137
    .line 138
    const-string v17, "cellX"

    .line 139
    .line 140
    const-string v18, "cellY"

    .line 141
    .line 142
    const-string v19, "itemType"

    .line 143
    .line 144
    const-string v20, "rank"

    .line 145
    .line 146
    const-string v21, "icon"

    .line 147
    .line 148
    filled-new-array/range {v12 .. v21}, [Ljava/lang/String;

    .line 149
    .line 150
    .line 151
    move-result-object v24

    .line 152
    const-string v25, "itemType IN (0,1,2)"

    .line 153
    .line 154
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 155
    .line 156
    .line 157
    move-result-object v22

    .line 158
    sget-object v23, Lcom/anagh/openliquid/internal/z2;->a:Landroid/net/Uri;

    .line 159
    .line 160
    const/16 v26, 0x0

    .line 161
    .line 162
    const/16 v27, 0x0

    .line 163
    .line 164
    invoke-virtual/range {v22 .. v27}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 165
    .line 166
    .line 167
    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_d

    .line 168
    if-eqz v0, :cond_19

    .line 169
    .line 170
    :try_start_7
    invoke-interface {v0}, Landroid/database/Cursor;->getCount()I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    if-nez v4, :cond_4

    .line 175
    .line 176
    goto/16 :goto_19

    .line 177
    .line 178
    :cond_4
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 179
    .line 180
    .line 181
    move-result v2

    .line 182
    const-string v4, "title"

    .line 183
    .line 184
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 185
    .line 186
    .line 187
    move-result v4

    .line 188
    const-string v5, "intent"

    .line 189
    .line 190
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 191
    .line 192
    .line 193
    move-result v5

    .line 194
    const-string v7, "container"

    .line 195
    .line 196
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 197
    .line 198
    .line 199
    move-result v7

    .line 200
    const-string v8, "screen"

    .line 201
    .line 202
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 203
    .line 204
    .line 205
    move-result v8

    .line 206
    const-string v12, "cellX"

    .line 207
    .line 208
    invoke-interface {v0, v12}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 209
    .line 210
    .line 211
    move-result v12

    .line 212
    const-string v13, "cellY"

    .line 213
    .line 214
    invoke-interface {v0, v13}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 215
    .line 216
    .line 217
    move-result v13

    .line 218
    const-string v14, "itemType"

    .line 219
    .line 220
    invoke-interface {v0, v14}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 221
    .line 222
    .line 223
    move-result v14

    .line 224
    const-string v15, "rank"

    .line 225
    .line 226
    invoke-interface {v0, v15}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 227
    .line 228
    .line 229
    move-result v15

    .line 230
    const-string v10, "icon"

    .line 231
    .line 232
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 233
    .line 234
    .line 235
    move-result v10

    .line 236
    new-instance v11, Ljava/util/ArrayList;

    .line 237
    .line 238
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 239
    .line 240
    .line 241
    new-instance v9, Ljava/util/ArrayList;

    .line 242
    .line 243
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    .line 244
    .line 245
    .line 246
    move-object/from16 v18, v1

    .line 247
    .line 248
    :try_start_8
    new-instance v1, Landroid/util/LongSparseArray;

    .line 249
    .line 250
    invoke-direct {v1}, Landroid/util/LongSparseArray;-><init>()V

    .line 251
    .line 252
    .line 253
    :goto_5
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    .line 254
    .line 255
    .line 256
    move-result v19
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_b

    .line 257
    move-object/from16 v20, v6

    .line 258
    .line 259
    if-eqz v19, :cond_f

    .line 260
    .line 261
    :try_start_9
    invoke-interface {v0, v2}, Landroid/database/Cursor;->getLong(I)J

    .line 262
    .line 263
    .line 264
    move-result-wide v22

    .line 265
    invoke-interface {v0, v14}, Landroid/database/Cursor;->getInt(I)I

    .line 266
    .line 267
    .line 268
    move-result v24

    .line 269
    move-object/from16 v32, v1

    .line 270
    .line 271
    move/from16 v19, v2

    .line 272
    .line 273
    invoke-interface {v0, v7}, Landroid/database/Cursor;->getLong(I)J

    .line 274
    .line 275
    .line 276
    move-result-wide v1

    .line 277
    move/from16 v33, v7

    .line 278
    .line 279
    invoke-interface {v0, v8}, Landroid/database/Cursor;->getLong(I)J

    .line 280
    .line 281
    .line 282
    move-result-wide v6

    .line 283
    invoke-interface {v0, v12}, Landroid/database/Cursor;->getInt(I)I

    .line 284
    .line 285
    .line 286
    move-result v26

    .line 287
    invoke-interface {v0, v13}, Landroid/database/Cursor;->getInt(I)I

    .line 288
    .line 289
    .line 290
    move-result v27

    .line 291
    if-ltz v15, :cond_5

    .line 292
    .line 293
    invoke-interface {v0, v15}, Landroid/database/Cursor;->getInt(I)I

    .line 294
    .line 295
    .line 296
    move-result v21

    .line 297
    move/from16 v28, v21

    .line 298
    .line 299
    goto :goto_6

    .line 300
    :catchall_4
    nop

    .line 301
    move-object/from16 v1, v18

    .line 302
    .line 303
    move-object/from16 v6, v20

    .line 304
    .line 305
    goto/16 :goto_1b

    .line 306
    .line 307
    :cond_5
    move/from16 v28, v26

    .line 308
    .line 309
    :goto_6
    if-ltz v4, :cond_6

    .line 310
    .line 311
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 312
    .line 313
    .line 314
    move-result-object v21

    .line 315
    if-eqz v21, :cond_6

    .line 316
    .line 317
    invoke-interface {v0, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 318
    .line 319
    .line 320
    move-result-object v21

    .line 321
    :goto_7
    move-object/from16 v29, v21

    .line 322
    .line 323
    goto :goto_8

    .line 324
    :cond_6
    const-string v21, ""

    .line 325
    .line 326
    goto :goto_7

    .line 327
    :goto_8
    if-ltz v5, :cond_7

    .line 328
    .line 329
    invoke-interface {v0, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 330
    .line 331
    .line 332
    move-result-object v21

    .line 333
    move-object/from16 v30, v21

    .line 334
    .line 335
    goto :goto_9

    .line 336
    :cond_7
    const/16 v30, 0x0

    .line 337
    .line 338
    :goto_9
    if-ltz v10, :cond_8

    .line 339
    .line 340
    move/from16 v35, v4

    .line 341
    .line 342
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getType(I)I

    .line 343
    .line 344
    .line 345
    move-result v4

    .line 346
    move/from16 v36, v5

    .line 347
    .line 348
    const/4 v5, 0x4

    .line 349
    if-ne v4, v5, :cond_9

    .line 350
    .line 351
    invoke-interface {v0, v10}, Landroid/database/Cursor;->getBlob(I)[B

    .line 352
    .line 353
    .line 354
    move-result-object v4

    .line 355
    move-object/from16 v31, v4

    .line 356
    .line 357
    goto :goto_a

    .line 358
    :cond_8
    move/from16 v35, v4

    .line 359
    .line 360
    move/from16 v36, v5

    .line 361
    .line 362
    :cond_9
    const/16 v31, 0x0

    .line 363
    .line 364
    :goto_a
    invoke-virtual {v3, v6, v7}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 365
    .line 366
    .line 367
    move-result-object v4

    .line 368
    check-cast v4, Ljava/lang/Integer;

    .line 369
    .line 370
    move-object v5, v3

    .line 371
    move-object/from16 v21, v4

    .line 372
    .line 373
    const-wide/16 v3, 0x0

    .line 374
    .line 375
    if-eqz v21, :cond_a

    .line 376
    .line 377
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    .line 378
    .line 379
    .line 380
    move-result v6

    .line 381
    move-wide/from16 v37, v3

    .line 382
    .line 383
    :goto_b
    move/from16 v25, v6

    .line 384
    .line 385
    goto :goto_c

    .line 386
    :cond_a
    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->max(JJ)J

    .line 387
    .line 388
    .line 389
    move-result-wide v6

    .line 390
    move-wide/from16 v37, v3

    .line 391
    .line 392
    const-wide/32 v3, 0x7fffffff

    .line 393
    .line 394
    .line 395
    invoke-static {v3, v4, v6, v7}, Ljava/lang/Math;->min(JJ)J

    .line 396
    .line 397
    .line 398
    move-result-wide v3

    .line 399
    long-to-int v6, v3

    .line 400
    goto :goto_b

    .line 401
    :goto_c
    new-instance v21, LP3/a;

    .line 402
    .line 403
    invoke-direct/range {v21 .. v31}, LP3/a;-><init>(JIIIIILjava/lang/String;Ljava/lang/String;[B)V

    .line 404
    .line 405
    .line 406
    move-object/from16 v3, v21

    .line 407
    .line 408
    const-wide/16 v6, -0x64

    .line 409
    .line 410
    cmp-long v4, v1, v6

    .line 411
    .line 412
    if-nez v4, :cond_c

    .line 413
    .line 414
    invoke-virtual {v11, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 415
    .line 416
    .line 417
    :cond_b
    :goto_d
    move-object/from16 v4, v32

    .line 418
    .line 419
    goto :goto_e

    .line 420
    :cond_c
    const-wide/16 v6, -0x65

    .line 421
    .line 422
    cmp-long v4, v1, v6

    .line 423
    .line 424
    if-nez v4, :cond_d

    .line 425
    .line 426
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    goto :goto_d

    .line 430
    :cond_d
    cmp-long v4, v1, v37

    .line 431
    .line 432
    if-lez v4, :cond_b

    .line 433
    .line 434
    move-object/from16 v4, v32

    .line 435
    .line 436
    invoke-virtual {v4, v1, v2}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 437
    .line 438
    .line 439
    move-result-object v6

    .line 440
    check-cast v6, Ljava/util/List;

    .line 441
    .line 442
    if-nez v6, :cond_e

    .line 443
    .line 444
    new-instance v6, Ljava/util/ArrayList;

    .line 445
    .line 446
    const/4 v7, 0x4

    .line 447
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v4, v1, v2, v6}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    :cond_e
    invoke-interface {v6, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    .line 454
    .line 455
    .line 456
    :goto_e
    move-object v1, v4

    .line 457
    move-object v3, v5

    .line 458
    move/from16 v2, v19

    .line 459
    .line 460
    move-object/from16 v6, v20

    .line 461
    .line 462
    move/from16 v7, v33

    .line 463
    .line 464
    move/from16 v4, v35

    .line 465
    .line 466
    move/from16 v5, v36

    .line 467
    .line 468
    goto/16 :goto_5

    .line 469
    .line 470
    :cond_f
    move-object v4, v1

    .line 471
    move-object v5, v3

    .line 472
    const/4 v7, 0x4

    .line 473
    :try_start_a
    new-instance v1, LD3/f;

    .line 474
    .line 475
    const/4 v2, 0x2

    .line 476
    invoke-direct {v1, v2}, LD3/f;-><init>(I)V

    .line 477
    .line 478
    .line 479
    invoke-static {v11, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 480
    .line 481
    .line 482
    new-instance v1, LD3/f;

    .line 483
    .line 484
    const/4 v2, 0x3

    .line 485
    invoke-direct {v1, v2}, LD3/f;-><init>(I)V

    .line 486
    .line 487
    .line 488
    invoke-static {v9, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 489
    .line 490
    .line 491
    new-instance v10, LP3/d;

    .line 492
    .line 493
    invoke-direct {v10}, LP3/d;-><init>()V

    .line 494
    .line 495
    .line 496
    iget-object v12, v10, LP3/d;->a:Ljava/util/ArrayList;

    .line 497
    .line 498
    iget-object v13, v10, LP3/d;->b:Ljava/util/ArrayList;

    .line 499
    .line 500
    invoke-virtual {v5}, Landroid/util/LongSparseArray;->size()I

    .line 501
    .line 502
    .line 503
    move-result v1

    .line 504
    const/4 v14, 0x1

    .line 505
    invoke-static {v14, v1}, Ljava/lang/Math;->max(II)I

    .line 506
    .line 507
    .line 508
    move-result v1

    .line 509
    iput v1, v10, LP3/d;->c:I

    .line 510
    .line 511
    const/16 v34, 0x4

    .line 512
    .line 513
    invoke-static {}, Lw3/b;->q()Z

    .line 514
    .line 515
    .line 516
    move-result v7

    .line 517
    new-instance v8, Ljava/util/HashMap;

    .line 518
    .line 519
    const/16 v1, 0x18

    .line 520
    .line 521
    invoke-direct {v8, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 522
    .line 523
    .line 524
    const/4 v15, 0x0

    .line 525
    :goto_f
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 526
    .line 527
    .line 528
    move-result v1

    .line 529
    if-ge v15, v1, :cond_11

    .line 530
    .line 531
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 532
    .line 533
    .line 534
    move-result v1

    .line 535
    const/16 v2, 0xc

    .line 536
    .line 537
    if-ge v1, v2, :cond_11

    .line 538
    .line 539
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 540
    .line 541
    .line 542
    move-result-object v1

    .line 543
    move-object v2, v1

    .line 544
    check-cast v2, LP3/a;

    .line 545
    .line 546
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 547
    .line 548
    .line 549
    move-result v1

    .line 550
    rem-int/lit8 v3, v1, 0x4

    .line 551
    .line 552
    div-int/lit8 v1, v1, 0x4
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 553
    .line 554
    move-object v5, v4

    .line 555
    move-object/from16 v6, v20

    .line 556
    .line 557
    const/4 v14, 0x4

    .line 558
    move v4, v1

    .line 559
    move-object/from16 v1, v18

    .line 560
    .line 561
    :try_start_b
    invoke-static/range {v1 .. v8}, LP3/d;->a(Landroid/content/Context;LP3/a;IILandroid/util/LongSparseArray;Landroid/database/sqlite/SQLiteDatabase;ZLjava/util/HashMap;)LP3/c;

    .line 562
    .line 563
    .line 564
    move-result-object v2

    .line 565
    if-eqz v2, :cond_10

    .line 566
    .line 567
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 568
    .line 569
    .line 570
    goto :goto_11

    .line 571
    :catchall_5
    :goto_10
    nop

    .line 572
    goto/16 :goto_1b

    .line 573
    .line 574
    :cond_10
    :goto_11
    add-int/lit8 v15, v15, 0x1

    .line 575
    .line 576
    move-object/from16 v18, v1

    .line 577
    .line 578
    move-object v4, v5

    .line 579
    move-object/from16 v20, v6

    .line 580
    .line 581
    const/4 v14, 0x1

    .line 582
    const/16 v34, 0x4

    .line 583
    .line 584
    goto :goto_f

    .line 585
    :catchall_6
    move-object/from16 v1, v18

    .line 586
    .line 587
    move-object/from16 v6, v20

    .line 588
    .line 589
    goto :goto_10

    .line 590
    :cond_11
    move-object v5, v4

    .line 591
    move-object/from16 v1, v18

    .line 592
    .line 593
    move-object/from16 v6, v20

    .line 594
    .line 595
    const/4 v14, 0x4

    .line 596
    const/4 v11, 0x0

    .line 597
    :goto_12
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 598
    .line 599
    .line 600
    move-result v2

    .line 601
    if-ge v11, v2, :cond_14

    .line 602
    .line 603
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 604
    .line 605
    .line 606
    move-result v2

    .line 607
    if-ge v2, v14, :cond_14

    .line 608
    .line 609
    invoke-virtual {v9, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 610
    .line 611
    .line 612
    move-result-object v2

    .line 613
    check-cast v2, LP3/a;

    .line 614
    .line 615
    iget v3, v2, LP3/a;->f:I

    .line 616
    .line 617
    if-ltz v3, :cond_12

    .line 618
    .line 619
    goto :goto_13

    .line 620
    :cond_12
    iget v3, v2, LP3/a;->d:I

    .line 621
    .line 622
    :goto_13
    const/4 v4, 0x0

    .line 623
    invoke-static/range {v1 .. v8}, LP3/d;->a(Landroid/content/Context;LP3/a;IILandroid/util/LongSparseArray;Landroid/database/sqlite/SQLiteDatabase;ZLjava/util/HashMap;)LP3/c;

    .line 624
    .line 625
    .line 626
    move-result-object v2

    .line 627
    if-eqz v2, :cond_13

    .line 628
    .line 629
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 630
    .line 631
    .line 632
    :cond_13
    add-int/lit8 v11, v11, 0x1

    .line 633
    .line 634
    goto :goto_12

    .line 635
    :cond_14
    invoke-virtual {v12}, Ljava/util/ArrayList;->isEmpty()Z

    .line 636
    .line 637
    .line 638
    move-result v2

    .line 639
    if-eqz v2, :cond_16

    .line 640
    .line 641
    invoke-virtual {v13}, Ljava/util/ArrayList;->isEmpty()Z

    .line 642
    .line 643
    .line 644
    move-result v2

    .line 645
    if-nez v2, :cond_15

    .line 646
    .line 647
    goto :goto_14

    .line 648
    :cond_15
    const/16 v19, 0x0

    .line 649
    .line 650
    goto :goto_15

    .line 651
    :cond_16
    :goto_14
    const/16 v19, 0x1

    .line 652
    .line 653
    :goto_15
    if-nez v19, :cond_18

    .line 654
    .line 655
    invoke-virtual {v10}, LP3/d;->e()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    .line 656
    .line 657
    .line 658
    :try_start_c
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    .line 659
    .line 660
    .line 661
    goto :goto_16

    .line 662
    :catchall_7
    nop

    .line 663
    :goto_16
    if-eqz v6, :cond_17

    .line 664
    .line 665
    :try_start_d
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    .line 666
    .line 667
    .line 668
    goto :goto_17

    .line 669
    :catchall_8
    nop

    .line 670
    :cond_17
    :goto_17
    const/4 v10, 0x0

    .line 671
    goto :goto_1d

    .line 672
    :cond_18
    :try_start_e
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 673
    .line 674
    .line 675
    goto :goto_18

    .line 676
    :catchall_9
    nop

    .line 677
    :goto_18
    if-eqz v6, :cond_1c

    .line 678
    .line 679
    :try_start_f
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_a

    .line 680
    .line 681
    .line 682
    goto :goto_1d

    .line 683
    :catchall_a
    nop

    .line 684
    goto :goto_1d

    .line 685
    :catchall_b
    move-object/from16 v1, v18

    .line 686
    .line 687
    goto :goto_10

    .line 688
    :cond_19
    :goto_19
    if-eqz v0, :cond_1a

    .line 689
    .line 690
    :try_start_10
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_c

    .line 691
    .line 692
    .line 693
    goto :goto_1a

    .line 694
    :catchall_c
    nop

    .line 695
    :cond_1a
    :goto_1a
    if-eqz v6, :cond_17

    .line 696
    .line 697
    :try_start_11
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    .line 698
    .line 699
    .line 700
    goto :goto_17

    .line 701
    :catchall_d
    nop

    .line 702
    const/4 v0, 0x0

    .line 703
    :goto_1b
    if-eqz v0, :cond_1b

    .line 704
    .line 705
    :try_start_12
    invoke-interface {v0}, Landroid/database/Cursor;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_e

    .line 706
    .line 707
    .line 708
    goto :goto_1c

    .line 709
    :catchall_e
    nop

    .line 710
    :cond_1b
    :goto_1c
    if-eqz v6, :cond_17

    .line 711
    .line 712
    :try_start_13
    invoke-virtual {v6}, Landroid/database/sqlite/SQLiteClosable;->close()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    .line 713
    .line 714
    .line 715
    goto :goto_17

    .line 716
    :cond_1c
    :goto_1d
    if-eqz v10, :cond_1e

    .line 717
    .line 718
    iget-object v0, v10, LP3/d;->a:Ljava/util/ArrayList;

    .line 719
    .line 720
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 721
    .line 722
    .line 723
    move-result v0

    .line 724
    if-eqz v0, :cond_1d

    .line 725
    .line 726
    iget-object v0, v10, LP3/d;->b:Ljava/util/ArrayList;

    .line 727
    .line 728
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 729
    .line 730
    .line 731
    move-result v0

    .line 732
    if-nez v0, :cond_1e

    .line 733
    .line 734
    :cond_1d
    return-object v10

    .line 735
    :cond_1e
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 736
    .line 737
    .line 738
    move-result-object v0

    .line 739
    invoke-static {v0}, Lw3/M;->l(Landroid/content/Context;)V

    .line 740
    .line 741
    .line 742
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/j;->d(Landroid/content/Context;)V

    .line 743
    .line 744
    .line 745
    new-instance v1, LP3/d;

    .line 746
    .line 747
    invoke-direct {v1}, LP3/d;-><init>()V

    .line 748
    .line 749
    .line 750
    :try_start_14
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 751
    .line 752
    .line 753
    move-result-object v2

    .line 754
    new-instance v3, Landroid/content/Intent;

    .line 755
    .line 756
    const-string v4, "android.intent.action.MAIN"

    .line 757
    .line 758
    const/4 v5, 0x0

    .line 759
    invoke-direct {v3, v4, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    .line 760
    .line 761
    .line 762
    const-string v4, "android.intent.category.LAUNCHER"

    .line 763
    .line 764
    invoke-virtual {v3, v4}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    .line 765
    .line 766
    .line 767
    const/4 v4, 0x0

    .line 768
    invoke-virtual {v2, v3, v4}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    .line 769
    .line 770
    .line 771
    move-result-object v3

    .line 772
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 773
    .line 774
    .line 775
    move-result v4

    .line 776
    if-eqz v4, :cond_1f

    .line 777
    .line 778
    goto/16 :goto_22

    .line 779
    .line 780
    :cond_1f
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 781
    .line 782
    .line 783
    move-result-object v0

    .line 784
    invoke-static {}, Lw3/b;->q()Z

    .line 785
    .line 786
    .line 787
    move-result v4

    .line 788
    const/4 v5, 0x0

    .line 789
    const/4 v6, 0x0

    .line 790
    :goto_1e
    invoke-interface {v3}, Ljava/util/List;->size()I

    .line 791
    .line 792
    .line 793
    move-result v7

    .line 794
    if-ge v5, v7, :cond_25

    .line 795
    .line 796
    const/16 v7, 0x10

    .line 797
    .line 798
    if-ge v6, v7, :cond_25

    .line 799
    .line 800
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 801
    .line 802
    .line 803
    move-result-object v7

    .line 804
    check-cast v7, Landroid/content/pm/ResolveInfo;

    .line 805
    .line 806
    iget-object v8, v7, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 807
    .line 808
    if-eqz v8, :cond_20

    .line 809
    .line 810
    iget-object v8, v8, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 811
    .line 812
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    move-result v8

    .line 816
    if-eqz v8, :cond_21

    .line 817
    .line 818
    :cond_20
    :goto_1f
    const/16 v7, 0xc

    .line 819
    .line 820
    const/4 v12, 0x0

    .line 821
    goto/16 :goto_21

    .line 822
    .line 823
    :cond_21
    invoke-virtual {v7, v2}, Landroid/content/pm/ResolveInfo;->loadIcon(Landroid/content/pm/PackageManager;)Landroid/graphics/drawable/Drawable;

    .line 824
    .line 825
    .line 826
    move-result-object v8

    .line 827
    if-nez v8, :cond_22

    .line 828
    .line 829
    goto :goto_1f

    .line 830
    :cond_22
    sget-object v9, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 831
    .line 832
    const/16 v10, 0x60

    .line 833
    .line 834
    invoke-static {v10, v10, v9}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 835
    .line 836
    .line 837
    move-result-object v9

    .line 838
    new-instance v11, Landroid/graphics/Canvas;

    .line 839
    .line 840
    invoke-direct {v11, v9}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 841
    .line 842
    .line 843
    const/4 v12, 0x0

    .line 844
    invoke-virtual {v8, v12, v12, v10, v10}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 845
    .line 846
    .line 847
    invoke-virtual {v8, v11}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_10

    .line 848
    .line 849
    .line 850
    if-eqz v4, :cond_23

    .line 851
    .line 852
    :try_start_15
    new-instance v11, Landroid/content/ComponentName;

    .line 853
    .line 854
    iget-object v13, v7, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    .line 855
    .line 856
    iget-object v14, v13, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    .line 857
    .line 858
    iget-object v13, v13, Landroid/content/pm/ActivityInfo;->name:Ljava/lang/String;

    .line 859
    .line 860
    invoke-direct {v11, v14, v13}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 861
    .line 862
    .line 863
    invoke-static {v8, v9, v10}, Lw3/b;->h(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap;I)Lw3/a;

    .line 864
    .line 865
    .line 866
    move-result-object v8

    .line 867
    if-eqz v8, :cond_23

    .line 868
    .line 869
    invoke-static {v11}, Lw3/M;->J(Landroid/content/ComponentName;)Z

    .line 870
    .line 871
    .line 872
    move-result v10

    .line 873
    new-instance v11, Lw3/a;

    .line 874
    .line 875
    iget v13, v8, Lw3/a;->a:I

    .line 876
    .line 877
    iget-object v8, v8, Lw3/a;->b:Landroid/graphics/Bitmap;

    .line 878
    .line 879
    invoke-direct {v11, v8, v13, v10}, Lw3/a;-><init>(Landroid/graphics/Bitmap;IZ)V

    .line 880
    .line 881
    .line 882
    invoke-static {v9, v11}, Lw3/b;->r(Landroid/graphics/Bitmap;Lw3/a;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_f

    .line 883
    .line 884
    .line 885
    :catchall_f
    :cond_23
    :try_start_16
    invoke-virtual {v7, v2}, Landroid/content/pm/ResolveInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    .line 886
    .line 887
    .line 888
    move-result-object v7

    .line 889
    invoke-interface {v7}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 890
    .line 891
    .line 892
    move-result-object v22

    .line 893
    const/16 v7, 0xc

    .line 894
    .line 895
    if-ge v6, v7, :cond_24

    .line 896
    .line 897
    iget-object v8, v1, LP3/d;->a:Ljava/util/ArrayList;

    .line 898
    .line 899
    new-instance v18, LP3/c;

    .line 900
    .line 901
    rem-int/lit8 v20, v6, 0x4

    .line 902
    .line 903
    div-int/lit8 v21, v6, 0x4

    .line 904
    .line 905
    const/16 v19, 0x0

    .line 906
    .line 907
    const/16 v24, 0x0

    .line 908
    .line 909
    move-object/from16 v23, v9

    .line 910
    .line 911
    invoke-direct/range {v18 .. v24}, LP3/c;-><init>(IIILjava/lang/String;Landroid/graphics/Bitmap;[Landroid/graphics/Bitmap;)V

    .line 912
    .line 913
    .line 914
    move-object/from16 v9, v18

    .line 915
    .line 916
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 917
    .line 918
    .line 919
    goto :goto_20

    .line 920
    :cond_24
    move-object/from16 v23, v9

    .line 921
    .line 922
    iget-object v8, v1, LP3/d;->b:Ljava/util/ArrayList;

    .line 923
    .line 924
    new-instance v18, LP3/c;

    .line 925
    .line 926
    add-int/lit8 v20, v6, -0xc

    .line 927
    .line 928
    const/16 v21, 0x0

    .line 929
    .line 930
    const/16 v24, 0x0

    .line 931
    .line 932
    const/16 v19, 0x0

    .line 933
    .line 934
    invoke-direct/range {v18 .. v24}, LP3/c;-><init>(IIILjava/lang/String;Landroid/graphics/Bitmap;[Landroid/graphics/Bitmap;)V

    .line 935
    .line 936
    .line 937
    move-object/from16 v9, v18

    .line 938
    .line 939
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_10

    .line 940
    .line 941
    .line 942
    :goto_20
    add-int/lit8 v6, v6, 0x1

    .line 943
    .line 944
    :goto_21
    add-int/lit8 v5, v5, 0x1

    .line 945
    .line 946
    goto/16 :goto_1e

    .line 947
    .line 948
    :catchall_10
    :cond_25
    :goto_22
    return-object v1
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

.method public static c(Landroid/content/Context;LP3/a;Landroid/database/sqlite/SQLiteDatabase;ZLjava/util/HashMap;)Lg2/g;
    .locals 22

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p4

    .line 4
    .line 5
    iget-object v0, v1, LP3/a;->h:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 8
    .line 9
    .line 10
    move-result v3

    .line 11
    const/4 v4, 0x0

    .line 12
    const/4 v5, 0x0

    .line 13
    if-eqz v3, :cond_1

    .line 14
    .line 15
    :cond_0
    :goto_0
    move-object v3, v4

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :try_start_0
    invoke-static {v0, v5}, Landroid/content/Intent;->parseUri(Ljava/lang/String;I)Landroid/content/Intent;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-eqz v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    .line 24
    .line 25
    .line 26
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    move-object v3, v0

    .line 28
    goto :goto_1

    .line 29
    :catchall_0
    nop

    .line 30
    goto :goto_0

    .line 31
    :goto_1
    if-eqz v3, :cond_d

    .line 32
    .line 33
    if-eqz p2, :cond_d

    .line 34
    .line 35
    invoke-virtual {v3}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v6

    .line 39
    invoke-virtual {v2, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_2

    .line 44
    .line 45
    invoke-virtual {v2, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    check-cast v0, LP3/b;

    .line 50
    .line 51
    goto/16 :goto_f

    .line 52
    .line 53
    :cond_2
    const-string v7, "label"

    .line 54
    .line 55
    const-string v8, "icon"

    .line 56
    .line 57
    const/4 v0, 0x3

    .line 58
    const/4 v9, 0x2

    .line 59
    const/4 v10, 0x1

    .line 60
    const/4 v11, 0x4

    .line 61
    if-eqz p3, :cond_3

    .line 62
    .line 63
    new-array v12, v11, [Ljava/lang/String;

    .line 64
    .line 65
    aput-object v8, v12, v5

    .line 66
    .line 67
    aput-object v7, v12, v10

    .line 68
    .line 69
    const-string v13, "data3"

    .line 70
    .line 71
    aput-object v13, v12, v9

    .line 72
    .line 73
    const-string v13, "data4"

    .line 74
    .line 75
    aput-object v13, v12, v0

    .line 76
    .line 77
    :goto_2
    move-object v15, v12

    .line 78
    goto :goto_3

    .line 79
    :cond_3
    new-array v12, v9, [Ljava/lang/String;

    .line 80
    .line 81
    aput-object v8, v12, v5

    .line 82
    .line 83
    aput-object v7, v12, v10

    .line 84
    .line 85
    goto :goto_2

    .line 86
    :goto_3
    :try_start_1
    const-string v14, "icons"

    .line 87
    .line 88
    const-string v16, "componentName = ?"

    .line 89
    .line 90
    filled-new-array {v6}, [Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v17

    .line 94
    const-string v20, "profileId ASC"

    .line 95
    .line 96
    const-string v21, "1"

    .line 97
    .line 98
    const/16 v18, 0x0

    .line 99
    .line 100
    const/16 v19, 0x0

    .line 101
    .line 102
    move-object/from16 v13, p2

    .line 103
    .line 104
    invoke-virtual/range {v13 .. v21}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 105
    .line 106
    .line 107
    move-result-object v12
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 108
    :try_start_2
    invoke-interface {v12}, Landroid/database/Cursor;->moveToFirst()Z

    .line 109
    .line 110
    .line 111
    move-result v13

    .line 112
    if-eqz v13, :cond_7

    .line 113
    .line 114
    invoke-interface {v12, v5}, Landroid/database/Cursor;->getType(I)I

    .line 115
    .line 116
    .line 117
    move-result v13

    .line 118
    if-ne v13, v11, :cond_4

    .line 119
    .line 120
    invoke-interface {v12, v5}, Landroid/database/Cursor;->getBlob(I)[B

    .line 121
    .line 122
    .line 123
    move-result-object v13

    .line 124
    goto :goto_4

    .line 125
    :catchall_1
    move-exception v0

    .line 126
    move-object v9, v0

    .line 127
    goto :goto_7

    .line 128
    :cond_4
    move-object v13, v4

    .line 129
    :goto_4
    invoke-interface {v12, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v14

    .line 133
    if-eqz p3, :cond_5

    .line 134
    .line 135
    invoke-interface {v12}, Landroid/database/Cursor;->getColumnCount()I

    .line 136
    .line 137
    .line 138
    move-result v15

    .line 139
    if-le v15, v9, :cond_5

    .line 140
    .line 141
    invoke-interface {v12, v9}, Landroid/database/Cursor;->getInt(I)I

    .line 142
    .line 143
    .line 144
    move-result v9

    .line 145
    goto :goto_5

    .line 146
    :cond_5
    const/4 v9, 0x0

    .line 147
    :goto_5
    if-eqz p3, :cond_6

    .line 148
    .line 149
    invoke-interface {v12}, Landroid/database/Cursor;->getColumnCount()I

    .line 150
    .line 151
    .line 152
    move-result v15

    .line 153
    if-le v15, v0, :cond_6

    .line 154
    .line 155
    invoke-interface {v12, v0}, Landroid/database/Cursor;->getType(I)I

    .line 156
    .line 157
    .line 158
    move-result v15

    .line 159
    if-ne v15, v11, :cond_6

    .line 160
    .line 161
    invoke-interface {v12, v0}, Landroid/database/Cursor;->getBlob(I)[B

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    goto :goto_6

    .line 166
    :cond_6
    move-object v0, v4

    .line 167
    :goto_6
    new-instance v15, LP3/b;

    .line 168
    .line 169
    invoke-direct {v15, v13, v14, v9, v0}, LP3/b;-><init>([BLjava/lang/String;I[B)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 170
    .line 171
    .line 172
    :try_start_3
    invoke-interface {v12}, Landroid/database/Cursor;->close()V

    .line 173
    .line 174
    .line 175
    move-object v0, v15

    .line 176
    goto/16 :goto_e

    .line 177
    .line 178
    :catchall_2
    nop

    .line 179
    goto :goto_9

    .line 180
    :cond_7
    invoke-interface {v12}, Landroid/database/Cursor;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 181
    .line 182
    .line 183
    goto :goto_d

    .line 184
    :goto_7
    if-eqz v12, :cond_8

    .line 185
    .line 186
    :try_start_4
    invoke-interface {v12}, Landroid/database/Cursor;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 187
    .line 188
    .line 189
    goto :goto_8

    .line 190
    :catchall_3
    move-exception v0

    .line 191
    :try_start_5
    invoke-virtual {v9, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 192
    .line 193
    .line 194
    :cond_8
    :goto_8
    throw v9
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 195
    :goto_9
    if-eqz p3, :cond_c

    .line 196
    .line 197
    :try_start_6
    const-string v14, "icons"

    .line 198
    .line 199
    filled-new-array {v8, v7}, [Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v15

    .line 203
    const-string v16, "componentName = ?"

    .line 204
    .line 205
    filled-new-array {v6}, [Ljava/lang/String;

    .line 206
    .line 207
    .line 208
    move-result-object v17

    .line 209
    const-string v20, "profileId ASC"

    .line 210
    .line 211
    const-string v21, "1"

    .line 212
    .line 213
    const/16 v18, 0x0

    .line 214
    .line 215
    const/16 v19, 0x0

    .line 216
    .line 217
    move-object/from16 v13, p2

    .line 218
    .line 219
    invoke-virtual/range {v13 .. v21}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    .line 220
    .line 221
    .line 222
    move-result-object v7
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_6

    .line 223
    :try_start_7
    invoke-interface {v7}, Landroid/database/Cursor;->moveToFirst()Z

    .line 224
    .line 225
    .line 226
    move-result v0

    .line 227
    if-eqz v0, :cond_a

    .line 228
    .line 229
    invoke-interface {v7, v5}, Landroid/database/Cursor;->getType(I)I

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-ne v0, v11, :cond_9

    .line 234
    .line 235
    invoke-interface {v7, v5}, Landroid/database/Cursor;->getBlob(I)[B

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    goto :goto_a

    .line 240
    :catchall_4
    move-exception v0

    .line 241
    move-object v8, v0

    .line 242
    goto :goto_b

    .line 243
    :cond_9
    move-object v0, v4

    .line 244
    :goto_a
    invoke-interface {v7, v10}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v8

    .line 248
    new-instance v9, LP3/b;

    .line 249
    .line 250
    invoke-direct {v9, v0, v8, v5, v4}, LP3/b;-><init>([BLjava/lang/String;I[B)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    .line 251
    .line 252
    .line 253
    :try_start_8
    invoke-interface {v7}, Landroid/database/Cursor;->close()V

    .line 254
    .line 255
    .line 256
    move-object v0, v9

    .line 257
    goto :goto_e

    .line 258
    :cond_a
    invoke-interface {v7}, Landroid/database/Cursor;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 259
    .line 260
    .line 261
    goto :goto_d

    .line 262
    :goto_b
    if-eqz v7, :cond_b

    .line 263
    .line 264
    :try_start_9
    invoke-interface {v7}, Landroid/database/Cursor;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 265
    .line 266
    .line 267
    goto :goto_c

    .line 268
    :catchall_5
    move-exception v0

    .line 269
    :try_start_a
    invoke-virtual {v8, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 270
    .line 271
    .line 272
    :cond_b
    :goto_c
    throw v8
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    .line 273
    :catchall_6
    :cond_c
    :goto_d
    move-object v0, v4

    .line 274
    :goto_e
    invoke-virtual {v2, v6, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    goto :goto_f

    .line 278
    :cond_d
    move-object v0, v4

    .line 279
    :goto_f
    if-eqz v0, :cond_10

    .line 280
    .line 281
    iget-object v2, v0, LP3/b;->a:[B

    .line 282
    .line 283
    if-eqz v2, :cond_f

    .line 284
    .line 285
    array-length v6, v2

    .line 286
    if-nez v6, :cond_e

    .line 287
    .line 288
    goto :goto_10

    .line 289
    :cond_e
    :try_start_b
    array-length v6, v2

    .line 290
    invoke-static {v2, v5, v6}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 291
    .line 292
    .line 293
    move-result-object v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    .line 294
    goto :goto_11

    .line 295
    :catchall_7
    :cond_f
    :goto_10
    move-object v2, v4

    .line 296
    :goto_11
    iget-object v6, v0, LP3/b;->b:Ljava/lang/String;

    .line 297
    .line 298
    goto :goto_12

    .line 299
    :cond_10
    move-object v2, v4

    .line 300
    move-object v6, v2

    .line 301
    :goto_12
    if-nez v2, :cond_12

    .line 302
    .line 303
    iget-object v1, v1, LP3/a;->i:[B

    .line 304
    .line 305
    if-eqz v1, :cond_12

    .line 306
    .line 307
    array-length v7, v1

    .line 308
    if-lez v7, :cond_12

    .line 309
    .line 310
    array-length v2, v1

    .line 311
    if-nez v2, :cond_11

    .line 312
    .line 313
    :goto_13
    move-object v2, v4

    .line 314
    goto :goto_14

    .line 315
    :cond_11
    :try_start_c
    array-length v2, v1

    .line 316
    invoke-static {v1, v5, v2}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    .line 317
    .line 318
    .line 319
    move-result-object v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 320
    move-object v2, v1

    .line 321
    goto :goto_14

    .line 322
    :catchall_8
    nop

    .line 323
    goto :goto_13

    .line 324
    :cond_12
    :goto_14
    if-nez v2, :cond_13

    .line 325
    .line 326
    if-eqz v3, :cond_13

    .line 327
    .line 328
    :try_start_d
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 329
    .line 330
    .line 331
    move-result-object v1

    .line 332
    invoke-virtual {v1, v3}, Landroid/content/pm/PackageManager;->getActivityIcon(Landroid/content/ComponentName;)Landroid/graphics/drawable/Drawable;

    .line 333
    .line 334
    .line 335
    move-result-object v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_a

    .line 336
    :try_start_e
    sget-object v7, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 337
    .line 338
    const/16 v8, 0x60

    .line 339
    .line 340
    invoke-static {v8, v8, v7}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 341
    .line 342
    .line 343
    move-result-object v7

    .line 344
    new-instance v9, Landroid/graphics/Canvas;

    .line 345
    .line 346
    invoke-direct {v9, v7}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1, v5, v5, v8, v8}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v1, v9}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    .line 353
    .line 354
    .line 355
    move-object v2, v7

    .line 356
    goto :goto_15

    .line 357
    :catchall_9
    nop

    .line 358
    goto :goto_15

    .line 359
    :catchall_a
    nop

    .line 360
    :cond_13
    move-object v1, v4

    .line 361
    :goto_15
    if-nez v2, :cond_14

    .line 362
    .line 363
    return-object v4

    .line 364
    :cond_14
    if-eqz p3, :cond_18

    .line 365
    .line 366
    :try_start_f
    invoke-static {v3}, Lw3/M;->J(Landroid/content/ComponentName;)Z

    .line 367
    .line 368
    .line 369
    move-result v5

    .line 370
    if-eqz v0, :cond_16

    .line 371
    .line 372
    iget v7, v0, LP3/b;->c:I

    .line 373
    .line 374
    const/high16 v8, 0x1000000

    .line 375
    .line 376
    and-int/2addr v8, v7

    .line 377
    if-eqz v8, :cond_16

    .line 378
    .line 379
    const/high16 v1, 0x2000000

    .line 380
    .line 381
    and-int/2addr v1, v7

    .line 382
    if-eqz v1, :cond_15

    .line 383
    .line 384
    iget-object v0, v0, LP3/b;->d:[B

    .line 385
    .line 386
    if-eqz v0, :cond_15

    .line 387
    .line 388
    array-length v1, v0

    .line 389
    if-lez v1, :cond_15

    .line 390
    .line 391
    invoke-static {v0}, Lw3/b;->f([B)Landroid/graphics/Bitmap;

    .line 392
    .line 393
    .line 394
    move-result-object v4

    .line 395
    :cond_15
    new-instance v0, Lw3/a;

    .line 396
    .line 397
    invoke-direct {v0, v4, v7, v5}, Lw3/a;-><init>(Landroid/graphics/Bitmap;IZ)V

    .line 398
    .line 399
    .line 400
    invoke-static {v2, v0}, Lw3/b;->r(Landroid/graphics/Bitmap;Lw3/a;)V

    .line 401
    .line 402
    .line 403
    goto :goto_17

    .line 404
    :cond_16
    if-eqz v3, :cond_18

    .line 405
    .line 406
    if-eqz v1, :cond_17

    .line 407
    .line 408
    goto :goto_16

    .line 409
    :cond_17
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    invoke-virtual {v0, v3}, Landroid/content/pm/PackageManager;->getActivityIcon(Landroid/content/ComponentName;)Landroid/graphics/drawable/Drawable;

    .line 414
    .line 415
    .line 416
    move-result-object v1

    .line 417
    :goto_16
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 418
    .line 419
    .line 420
    move-result v0

    .line 421
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 422
    .line 423
    .line 424
    move-result v3

    .line 425
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 426
    .line 427
    .line 428
    move-result v0

    .line 429
    invoke-static {v1, v2, v0}, Lw3/b;->h(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap;I)Lw3/a;

    .line 430
    .line 431
    .line 432
    move-result-object v0

    .line 433
    if-eqz v0, :cond_18

    .line 434
    .line 435
    new-instance v1, Lw3/a;

    .line 436
    .line 437
    iget v3, v0, Lw3/a;->a:I

    .line 438
    .line 439
    iget-object v0, v0, Lw3/a;->b:Landroid/graphics/Bitmap;

    .line 440
    .line 441
    invoke-direct {v1, v0, v3, v5}, Lw3/a;-><init>(Landroid/graphics/Bitmap;IZ)V

    .line 442
    .line 443
    .line 444
    invoke-static {v2, v1}, Lw3/b;->r(Landroid/graphics/Bitmap;Lw3/a;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_b

    .line 445
    .line 446
    .line 447
    :catchall_b
    :cond_18
    :goto_17
    new-instance v0, Lg2/g;

    .line 448
    .line 449
    const/4 v1, 0x4

    .line 450
    invoke-direct {v0, v1, v2, v6}, Lg2/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 451
    .line 452
    .line 453
    return-object v0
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

.method public static d(Ljava/util/ArrayList;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_4

    .line 8
    .line 9
    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    check-cast v2, LP3/c;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    iget-object v3, v2, LP3/c;->e:Landroid/graphics/Bitmap;

    .line 19
    .line 20
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-static {}, Lw3/b;->q()Z

    .line 23
    .line 24
    .line 25
    move-result v4

    .line 26
    if-eqz v4, :cond_0

    .line 27
    .line 28
    sget-object v4, Lw3/b;->a:Ljava/lang/Object;

    .line 29
    .line 30
    monitor-enter v4

    .line 31
    :try_start_0
    sget-object v5, Lw3/b;->b:Ljava/util/WeakHashMap;

    .line 32
    .line 33
    invoke-virtual {v5, v3}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    monitor-exit v4

    .line 37
    goto :goto_1

    .line 38
    :catchall_0
    move-exception p0

    .line 39
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 40
    throw p0

    .line 41
    :cond_0
    :goto_1
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    if-nez v4, :cond_1

    .line 46
    .line 47
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    .line 48
    .line 49
    .line 50
    :cond_1
    iget-object v2, v2, LP3/c;->f:[Landroid/graphics/Bitmap;

    .line 51
    .line 52
    if-eqz v2, :cond_3

    .line 53
    .line 54
    array-length v3, v2

    .line 55
    const/4 v4, 0x0

    .line 56
    :goto_2
    if-ge v4, v3, :cond_3

    .line 57
    .line 58
    aget-object v5, v2, v4

    .line 59
    .line 60
    if-eqz v5, :cond_2

    .line 61
    .line 62
    invoke-static {v5}, Lw3/b;->v(Landroid/graphics/Bitmap;)V

    .line 63
    .line 64
    .line 65
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 66
    .line 67
    .line 68
    move-result v6

    .line 69
    if-nez v6, :cond_2

    .line 70
    .line 71
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    .line 72
    .line 73
    .line 74
    :cond_2
    add-int/lit8 v4, v4, 0x1

    .line 75
    .line 76
    goto :goto_2

    .line 77
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_4
    return-void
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


# virtual methods
.method public final e()V
    .locals 2

    .line 1
    iget-object v0, p0, LP3/d;->a:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-static {v0}, LP3/d;->d(Ljava/util/ArrayList;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, LP3/d;->b:Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-static {v1}, LP3/d;->d(Ljava/util/ArrayList;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 15
    .line 16
    .line 17
    return-void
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
