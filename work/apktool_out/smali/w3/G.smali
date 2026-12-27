.class public abstract Lw3/G;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:I

.field public static final b:I

.field public static final c:Landroid/util/LruCache;

.field public static final d:[Landroid/graphics/Bitmap;

.field public static final e:Ljava/lang/Object;

.field public static final f:LJ4/b;

.field public static final g:LJ4/b;

.field public static final h:[[[F

.field public static final i:[[[F

.field public static final j:[[[F

.field public static final k:[[[F

.field public static final l:[[I


# direct methods
.method static constructor <clinit>()V
    .locals 21

    .line 1
    const/4 v0, 0x7

    .line 2
    const/4 v1, 0x5

    .line 3
    const/4 v2, 0x1

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x6

    .line 6
    const/4 v5, 0x4

    .line 7
    const/4 v6, 0x2

    .line 8
    const/high16 v7, 0x43190000    # 153.0f

    .line 9
    .line 10
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 11
    .line 12
    .line 13
    move-result v7

    .line 14
    sput v7, Lw3/G;->a:I

    .line 15
    .line 16
    const v7, 0x43658000    # 229.5f

    .line 17
    .line 18
    .line 19
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 20
    .line 21
    .line 22
    move-result v7

    .line 23
    sput v7, Lw3/G;->b:I

    .line 24
    .line 25
    new-instance v7, Landroid/util/LruCache;

    .line 26
    .line 27
    const/16 v8, 0x30

    .line 28
    .line 29
    invoke-direct {v7, v8}, Landroid/util/LruCache;-><init>(I)V

    .line 30
    .line 31
    .line 32
    sput-object v7, Lw3/G;->c:Landroid/util/LruCache;

    .line 33
    .line 34
    const/4 v7, 0x3

    .line 35
    new-array v8, v7, [Landroid/graphics/Bitmap;

    .line 36
    .line 37
    sput-object v8, Lw3/G;->d:[Landroid/graphics/Bitmap;

    .line 38
    .line 39
    new-instance v8, Ljava/lang/Object;

    .line 40
    .line 41
    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    .line 42
    .line 43
    .line 44
    sput-object v8, Lw3/G;->e:Ljava/lang/Object;

    .line 45
    .line 46
    new-instance v8, LJ4/b;

    .line 47
    .line 48
    const/16 v9, 0x11

    .line 49
    .line 50
    invoke-direct {v8, v9}, LJ4/b;-><init>(I)V

    .line 51
    .line 52
    .line 53
    sput-object v8, Lw3/G;->f:LJ4/b;

    .line 54
    .line 55
    new-instance v8, LJ4/b;

    .line 56
    .line 57
    const/16 v9, 0x12

    .line 58
    .line 59
    invoke-direct {v8, v9}, LJ4/b;-><init>(I)V

    .line 60
    .line 61
    .line 62
    sput-object v8, Lw3/G;->g:LJ4/b;

    .line 63
    .line 64
    new-array v8, v6, [F

    .line 65
    .line 66
    fill-array-data v8, :array_0

    .line 67
    .line 68
    .line 69
    new-array v9, v6, [F

    .line 70
    .line 71
    fill-array-data v9, :array_1

    .line 72
    .line 73
    .line 74
    new-array v10, v6, [F

    .line 75
    .line 76
    fill-array-data v10, :array_2

    .line 77
    .line 78
    .line 79
    new-array v11, v6, [F

    .line 80
    .line 81
    fill-array-data v11, :array_3

    .line 82
    .line 83
    .line 84
    new-array v12, v6, [F

    .line 85
    .line 86
    fill-array-data v12, :array_4

    .line 87
    .line 88
    .line 89
    new-array v13, v6, [F

    .line 90
    .line 91
    fill-array-data v13, :array_5

    .line 92
    .line 93
    .line 94
    new-array v14, v6, [F

    .line 95
    .line 96
    fill-array-data v14, :array_6

    .line 97
    .line 98
    .line 99
    new-array v15, v0, [[F

    .line 100
    .line 101
    aput-object v8, v15, v3

    .line 102
    .line 103
    aput-object v9, v15, v2

    .line 104
    .line 105
    aput-object v10, v15, v6

    .line 106
    .line 107
    aput-object v11, v15, v7

    .line 108
    .line 109
    aput-object v12, v15, v5

    .line 110
    .line 111
    aput-object v13, v15, v1

    .line 112
    .line 113
    aput-object v14, v15, v4

    .line 114
    .line 115
    new-array v8, v6, [F

    .line 116
    .line 117
    fill-array-data v8, :array_7

    .line 118
    .line 119
    .line 120
    new-array v9, v6, [F

    .line 121
    .line 122
    fill-array-data v9, :array_8

    .line 123
    .line 124
    .line 125
    new-array v10, v6, [F

    .line 126
    .line 127
    fill-array-data v10, :array_9

    .line 128
    .line 129
    .line 130
    new-array v11, v6, [F

    .line 131
    .line 132
    fill-array-data v11, :array_a

    .line 133
    .line 134
    .line 135
    new-array v12, v6, [F

    .line 136
    .line 137
    fill-array-data v12, :array_b

    .line 138
    .line 139
    .line 140
    new-array v13, v6, [F

    .line 141
    .line 142
    fill-array-data v13, :array_c

    .line 143
    .line 144
    .line 145
    new-array v14, v6, [F

    .line 146
    .line 147
    fill-array-data v14, :array_d

    .line 148
    .line 149
    .line 150
    const/16 v16, 0x1

    .line 151
    .line 152
    new-array v2, v0, [[F

    .line 153
    .line 154
    aput-object v8, v2, v3

    .line 155
    .line 156
    aput-object v9, v2, v16

    .line 157
    .line 158
    aput-object v10, v2, v6

    .line 159
    .line 160
    aput-object v11, v2, v7

    .line 161
    .line 162
    aput-object v12, v2, v5

    .line 163
    .line 164
    aput-object v13, v2, v1

    .line 165
    .line 166
    aput-object v14, v2, v4

    .line 167
    .line 168
    new-array v8, v6, [F

    .line 169
    .line 170
    fill-array-data v8, :array_e

    .line 171
    .line 172
    .line 173
    new-array v9, v6, [F

    .line 174
    .line 175
    fill-array-data v9, :array_f

    .line 176
    .line 177
    .line 178
    new-array v10, v6, [F

    .line 179
    .line 180
    fill-array-data v10, :array_10

    .line 181
    .line 182
    .line 183
    new-array v11, v6, [F

    .line 184
    .line 185
    fill-array-data v11, :array_11

    .line 186
    .line 187
    .line 188
    new-array v12, v6, [F

    .line 189
    .line 190
    fill-array-data v12, :array_12

    .line 191
    .line 192
    .line 193
    new-array v13, v6, [F

    .line 194
    .line 195
    fill-array-data v13, :array_13

    .line 196
    .line 197
    .line 198
    new-array v14, v6, [F

    .line 199
    .line 200
    fill-array-data v14, :array_14

    .line 201
    .line 202
    .line 203
    const/16 v17, 0x0

    .line 204
    .line 205
    new-array v3, v0, [[F

    .line 206
    .line 207
    aput-object v8, v3, v17

    .line 208
    .line 209
    aput-object v9, v3, v16

    .line 210
    .line 211
    aput-object v10, v3, v6

    .line 212
    .line 213
    aput-object v11, v3, v7

    .line 214
    .line 215
    aput-object v12, v3, v5

    .line 216
    .line 217
    aput-object v13, v3, v1

    .line 218
    .line 219
    aput-object v14, v3, v4

    .line 220
    .line 221
    new-array v8, v6, [F

    .line 222
    .line 223
    fill-array-data v8, :array_15

    .line 224
    .line 225
    .line 226
    new-array v9, v6, [F

    .line 227
    .line 228
    fill-array-data v9, :array_16

    .line 229
    .line 230
    .line 231
    new-array v10, v6, [F

    .line 232
    .line 233
    fill-array-data v10, :array_17

    .line 234
    .line 235
    .line 236
    new-array v11, v6, [F

    .line 237
    .line 238
    fill-array-data v11, :array_18

    .line 239
    .line 240
    .line 241
    new-array v12, v6, [F

    .line 242
    .line 243
    fill-array-data v12, :array_19

    .line 244
    .line 245
    .line 246
    new-array v13, v6, [F

    .line 247
    .line 248
    fill-array-data v13, :array_1a

    .line 249
    .line 250
    .line 251
    new-array v14, v6, [F

    .line 252
    .line 253
    fill-array-data v14, :array_1b

    .line 254
    .line 255
    .line 256
    const/16 v18, 0x5

    .line 257
    .line 258
    new-array v1, v0, [[F

    .line 259
    .line 260
    aput-object v8, v1, v17

    .line 261
    .line 262
    aput-object v9, v1, v16

    .line 263
    .line 264
    aput-object v10, v1, v6

    .line 265
    .line 266
    aput-object v11, v1, v7

    .line 267
    .line 268
    aput-object v12, v1, v5

    .line 269
    .line 270
    aput-object v13, v1, v18

    .line 271
    .line 272
    aput-object v14, v1, v4

    .line 273
    .line 274
    new-array v8, v6, [F

    .line 275
    .line 276
    fill-array-data v8, :array_1c

    .line 277
    .line 278
    .line 279
    new-array v9, v6, [F

    .line 280
    .line 281
    fill-array-data v9, :array_1d

    .line 282
    .line 283
    .line 284
    new-array v10, v6, [F

    .line 285
    .line 286
    fill-array-data v10, :array_1e

    .line 287
    .line 288
    .line 289
    new-array v11, v6, [F

    .line 290
    .line 291
    fill-array-data v11, :array_1f

    .line 292
    .line 293
    .line 294
    new-array v12, v6, [F

    .line 295
    .line 296
    fill-array-data v12, :array_20

    .line 297
    .line 298
    .line 299
    new-array v13, v6, [F

    .line 300
    .line 301
    fill-array-data v13, :array_21

    .line 302
    .line 303
    .line 304
    new-array v14, v6, [F

    .line 305
    .line 306
    fill-array-data v14, :array_22

    .line 307
    .line 308
    .line 309
    const/16 v19, 0x4

    .line 310
    .line 311
    new-array v5, v0, [[F

    .line 312
    .line 313
    aput-object v8, v5, v17

    .line 314
    .line 315
    aput-object v9, v5, v16

    .line 316
    .line 317
    aput-object v10, v5, v6

    .line 318
    .line 319
    aput-object v11, v5, v7

    .line 320
    .line 321
    aput-object v12, v5, v19

    .line 322
    .line 323
    aput-object v13, v5, v18

    .line 324
    .line 325
    aput-object v14, v5, v4

    .line 326
    .line 327
    new-array v8, v6, [F

    .line 328
    .line 329
    fill-array-data v8, :array_23

    .line 330
    .line 331
    .line 332
    new-array v9, v6, [F

    .line 333
    .line 334
    fill-array-data v9, :array_24

    .line 335
    .line 336
    .line 337
    new-array v10, v6, [F

    .line 338
    .line 339
    fill-array-data v10, :array_25

    .line 340
    .line 341
    .line 342
    new-array v11, v6, [F

    .line 343
    .line 344
    fill-array-data v11, :array_26

    .line 345
    .line 346
    .line 347
    new-array v12, v6, [F

    .line 348
    .line 349
    fill-array-data v12, :array_27

    .line 350
    .line 351
    .line 352
    new-array v13, v6, [F

    .line 353
    .line 354
    fill-array-data v13, :array_28

    .line 355
    .line 356
    .line 357
    new-array v14, v6, [F

    .line 358
    .line 359
    fill-array-data v14, :array_29

    .line 360
    .line 361
    .line 362
    const/16 v20, 0x2

    .line 363
    .line 364
    new-array v6, v0, [[F

    .line 365
    .line 366
    aput-object v8, v6, v17

    .line 367
    .line 368
    aput-object v9, v6, v16

    .line 369
    .line 370
    aput-object v10, v6, v20

    .line 371
    .line 372
    aput-object v11, v6, v7

    .line 373
    .line 374
    aput-object v12, v6, v19

    .line 375
    .line 376
    aput-object v13, v6, v18

    .line 377
    .line 378
    aput-object v14, v6, v4

    .line 379
    .line 380
    new-array v8, v4, [[[F

    .line 381
    .line 382
    aput-object v15, v8, v17

    .line 383
    .line 384
    aput-object v2, v8, v16

    .line 385
    .line 386
    aput-object v3, v8, v20

    .line 387
    .line 388
    aput-object v1, v8, v7

    .line 389
    .line 390
    aput-object v5, v8, v19

    .line 391
    .line 392
    aput-object v6, v8, v18

    .line 393
    .line 394
    sput-object v8, Lw3/G;->h:[[[F

    .line 395
    .line 396
    new-array v1, v7, [F

    .line 397
    .line 398
    fill-array-data v1, :array_2a

    .line 399
    .line 400
    .line 401
    new-array v2, v7, [F

    .line 402
    .line 403
    fill-array-data v2, :array_2b

    .line 404
    .line 405
    .line 406
    new-array v3, v7, [F

    .line 407
    .line 408
    fill-array-data v3, :array_2c

    .line 409
    .line 410
    .line 411
    new-array v5, v7, [F

    .line 412
    .line 413
    fill-array-data v5, :array_2d

    .line 414
    .line 415
    .line 416
    new-array v6, v7, [F

    .line 417
    .line 418
    fill-array-data v6, :array_2e

    .line 419
    .line 420
    .line 421
    new-array v8, v7, [F

    .line 422
    .line 423
    fill-array-data v8, :array_2f

    .line 424
    .line 425
    .line 426
    new-array v9, v4, [[F

    .line 427
    .line 428
    aput-object v1, v9, v17

    .line 429
    .line 430
    aput-object v2, v9, v16

    .line 431
    .line 432
    aput-object v3, v9, v20

    .line 433
    .line 434
    aput-object v5, v9, v7

    .line 435
    .line 436
    aput-object v6, v9, v19

    .line 437
    .line 438
    aput-object v8, v9, v18

    .line 439
    .line 440
    new-array v1, v7, [F

    .line 441
    .line 442
    fill-array-data v1, :array_30

    .line 443
    .line 444
    .line 445
    new-array v2, v7, [F

    .line 446
    .line 447
    fill-array-data v2, :array_31

    .line 448
    .line 449
    .line 450
    new-array v3, v7, [F

    .line 451
    .line 452
    fill-array-data v3, :array_32

    .line 453
    .line 454
    .line 455
    new-array v5, v7, [F

    .line 456
    .line 457
    fill-array-data v5, :array_33

    .line 458
    .line 459
    .line 460
    new-array v6, v7, [F

    .line 461
    .line 462
    fill-array-data v6, :array_34

    .line 463
    .line 464
    .line 465
    new-array v8, v7, [F

    .line 466
    .line 467
    fill-array-data v8, :array_35

    .line 468
    .line 469
    .line 470
    new-array v10, v4, [[F

    .line 471
    .line 472
    aput-object v1, v10, v17

    .line 473
    .line 474
    aput-object v2, v10, v16

    .line 475
    .line 476
    aput-object v3, v10, v20

    .line 477
    .line 478
    aput-object v5, v10, v7

    .line 479
    .line 480
    aput-object v6, v10, v19

    .line 481
    .line 482
    aput-object v8, v10, v18

    .line 483
    .line 484
    new-array v1, v7, [F

    .line 485
    .line 486
    fill-array-data v1, :array_36

    .line 487
    .line 488
    .line 489
    new-array v2, v7, [F

    .line 490
    .line 491
    fill-array-data v2, :array_37

    .line 492
    .line 493
    .line 494
    new-array v3, v7, [F

    .line 495
    .line 496
    fill-array-data v3, :array_38

    .line 497
    .line 498
    .line 499
    new-array v5, v7, [F

    .line 500
    .line 501
    fill-array-data v5, :array_39

    .line 502
    .line 503
    .line 504
    new-array v6, v7, [F

    .line 505
    .line 506
    fill-array-data v6, :array_3a

    .line 507
    .line 508
    .line 509
    new-array v8, v7, [F

    .line 510
    .line 511
    fill-array-data v8, :array_3b

    .line 512
    .line 513
    .line 514
    new-array v11, v4, [[F

    .line 515
    .line 516
    aput-object v1, v11, v17

    .line 517
    .line 518
    aput-object v2, v11, v16

    .line 519
    .line 520
    aput-object v3, v11, v20

    .line 521
    .line 522
    aput-object v5, v11, v7

    .line 523
    .line 524
    aput-object v6, v11, v19

    .line 525
    .line 526
    aput-object v8, v11, v18

    .line 527
    .line 528
    new-array v1, v7, [F

    .line 529
    .line 530
    fill-array-data v1, :array_3c

    .line 531
    .line 532
    .line 533
    new-array v2, v7, [F

    .line 534
    .line 535
    fill-array-data v2, :array_3d

    .line 536
    .line 537
    .line 538
    new-array v3, v7, [F

    .line 539
    .line 540
    fill-array-data v3, :array_3e

    .line 541
    .line 542
    .line 543
    new-array v5, v7, [F

    .line 544
    .line 545
    fill-array-data v5, :array_3f

    .line 546
    .line 547
    .line 548
    new-array v6, v7, [F

    .line 549
    .line 550
    fill-array-data v6, :array_40

    .line 551
    .line 552
    .line 553
    new-array v8, v7, [F

    .line 554
    .line 555
    fill-array-data v8, :array_41

    .line 556
    .line 557
    .line 558
    new-array v12, v4, [[F

    .line 559
    .line 560
    aput-object v1, v12, v17

    .line 561
    .line 562
    aput-object v2, v12, v16

    .line 563
    .line 564
    aput-object v3, v12, v20

    .line 565
    .line 566
    aput-object v5, v12, v7

    .line 567
    .line 568
    aput-object v6, v12, v19

    .line 569
    .line 570
    aput-object v8, v12, v18

    .line 571
    .line 572
    new-array v1, v7, [F

    .line 573
    .line 574
    fill-array-data v1, :array_42

    .line 575
    .line 576
    .line 577
    new-array v2, v7, [F

    .line 578
    .line 579
    fill-array-data v2, :array_43

    .line 580
    .line 581
    .line 582
    new-array v3, v7, [F

    .line 583
    .line 584
    fill-array-data v3, :array_44

    .line 585
    .line 586
    .line 587
    new-array v5, v7, [F

    .line 588
    .line 589
    fill-array-data v5, :array_45

    .line 590
    .line 591
    .line 592
    new-array v6, v7, [F

    .line 593
    .line 594
    fill-array-data v6, :array_46

    .line 595
    .line 596
    .line 597
    new-array v8, v7, [F

    .line 598
    .line 599
    fill-array-data v8, :array_47

    .line 600
    .line 601
    .line 602
    new-array v13, v4, [[F

    .line 603
    .line 604
    aput-object v1, v13, v17

    .line 605
    .line 606
    aput-object v2, v13, v16

    .line 607
    .line 608
    aput-object v3, v13, v20

    .line 609
    .line 610
    aput-object v5, v13, v7

    .line 611
    .line 612
    aput-object v6, v13, v19

    .line 613
    .line 614
    aput-object v8, v13, v18

    .line 615
    .line 616
    new-array v1, v7, [F

    .line 617
    .line 618
    fill-array-data v1, :array_48

    .line 619
    .line 620
    .line 621
    new-array v2, v7, [F

    .line 622
    .line 623
    fill-array-data v2, :array_49

    .line 624
    .line 625
    .line 626
    new-array v3, v7, [F

    .line 627
    .line 628
    fill-array-data v3, :array_4a

    .line 629
    .line 630
    .line 631
    new-array v5, v7, [F

    .line 632
    .line 633
    fill-array-data v5, :array_4b

    .line 634
    .line 635
    .line 636
    new-array v6, v7, [F

    .line 637
    .line 638
    fill-array-data v6, :array_4c

    .line 639
    .line 640
    .line 641
    new-array v8, v7, [F

    .line 642
    .line 643
    fill-array-data v8, :array_4d

    .line 644
    .line 645
    .line 646
    new-array v14, v4, [[F

    .line 647
    .line 648
    aput-object v1, v14, v17

    .line 649
    .line 650
    aput-object v2, v14, v16

    .line 651
    .line 652
    aput-object v3, v14, v20

    .line 653
    .line 654
    aput-object v5, v14, v7

    .line 655
    .line 656
    aput-object v6, v14, v19

    .line 657
    .line 658
    aput-object v8, v14, v18

    .line 659
    .line 660
    new-array v1, v4, [[[F

    .line 661
    .line 662
    aput-object v9, v1, v17

    .line 663
    .line 664
    aput-object v10, v1, v16

    .line 665
    .line 666
    aput-object v11, v1, v20

    .line 667
    .line 668
    aput-object v12, v1, v7

    .line 669
    .line 670
    aput-object v13, v1, v19

    .line 671
    .line 672
    aput-object v14, v1, v18

    .line 673
    .line 674
    sput-object v1, Lw3/G;->i:[[[F

    .line 675
    .line 676
    const/4 v1, 0x4

    .line 677
    new-array v2, v1, [F

    .line 678
    .line 679
    fill-array-data v2, :array_4e

    .line 680
    .line 681
    .line 682
    new-array v3, v1, [F

    .line 683
    .line 684
    fill-array-data v3, :array_4f

    .line 685
    .line 686
    .line 687
    new-array v5, v1, [F

    .line 688
    .line 689
    fill-array-data v5, :array_50

    .line 690
    .line 691
    .line 692
    new-array v6, v1, [F

    .line 693
    .line 694
    fill-array-data v6, :array_51

    .line 695
    .line 696
    .line 697
    new-array v8, v1, [F

    .line 698
    .line 699
    fill-array-data v8, :array_52

    .line 700
    .line 701
    .line 702
    new-array v9, v1, [F

    .line 703
    .line 704
    fill-array-data v9, :array_53

    .line 705
    .line 706
    .line 707
    new-array v10, v1, [F

    .line 708
    .line 709
    fill-array-data v10, :array_54

    .line 710
    .line 711
    .line 712
    new-array v11, v1, [F

    .line 713
    .line 714
    fill-array-data v11, :array_55

    .line 715
    .line 716
    .line 717
    new-array v12, v1, [F

    .line 718
    .line 719
    fill-array-data v12, :array_56

    .line 720
    .line 721
    .line 722
    new-array v13, v1, [F

    .line 723
    .line 724
    fill-array-data v13, :array_57

    .line 725
    .line 726
    .line 727
    const/16 v14, 0xa

    .line 728
    .line 729
    new-array v14, v14, [[F

    .line 730
    .line 731
    aput-object v2, v14, v17

    .line 732
    .line 733
    aput-object v3, v14, v16

    .line 734
    .line 735
    aput-object v5, v14, v20

    .line 736
    .line 737
    aput-object v6, v14, v7

    .line 738
    .line 739
    aput-object v8, v14, v1

    .line 740
    .line 741
    aput-object v9, v14, v18

    .line 742
    .line 743
    aput-object v10, v14, v4

    .line 744
    .line 745
    aput-object v11, v14, v0

    .line 746
    .line 747
    const/16 v2, 0x8

    .line 748
    .line 749
    aput-object v12, v14, v2

    .line 750
    .line 751
    const/16 v2, 0x9

    .line 752
    .line 753
    aput-object v13, v14, v2

    .line 754
    .line 755
    new-array v2, v1, [F

    .line 756
    .line 757
    fill-array-data v2, :array_58

    .line 758
    .line 759
    .line 760
    new-array v3, v1, [F

    .line 761
    .line 762
    fill-array-data v3, :array_59

    .line 763
    .line 764
    .line 765
    new-array v5, v1, [F

    .line 766
    .line 767
    fill-array-data v5, :array_5a

    .line 768
    .line 769
    .line 770
    new-array v6, v1, [F

    .line 771
    .line 772
    fill-array-data v6, :array_5b

    .line 773
    .line 774
    .line 775
    new-array v8, v1, [F

    .line 776
    .line 777
    fill-array-data v8, :array_5c

    .line 778
    .line 779
    .line 780
    new-array v9, v1, [F

    .line 781
    .line 782
    fill-array-data v9, :array_5d

    .line 783
    .line 784
    .line 785
    new-array v10, v1, [F

    .line 786
    .line 787
    fill-array-data v10, :array_5e

    .line 788
    .line 789
    .line 790
    new-array v11, v1, [F

    .line 791
    .line 792
    fill-array-data v11, :array_5f

    .line 793
    .line 794
    .line 795
    new-array v12, v1, [F

    .line 796
    .line 797
    fill-array-data v12, :array_60

    .line 798
    .line 799
    .line 800
    const/16 v13, 0x9

    .line 801
    .line 802
    new-array v13, v13, [[F

    .line 803
    .line 804
    aput-object v2, v13, v17

    .line 805
    .line 806
    aput-object v3, v13, v16

    .line 807
    .line 808
    aput-object v5, v13, v20

    .line 809
    .line 810
    aput-object v6, v13, v7

    .line 811
    .line 812
    aput-object v8, v13, v1

    .line 813
    .line 814
    aput-object v9, v13, v18

    .line 815
    .line 816
    aput-object v10, v13, v4

    .line 817
    .line 818
    aput-object v11, v13, v0

    .line 819
    .line 820
    const/16 v2, 0x8

    .line 821
    .line 822
    aput-object v12, v13, v2

    .line 823
    .line 824
    new-array v2, v1, [F

    .line 825
    .line 826
    fill-array-data v2, :array_61

    .line 827
    .line 828
    .line 829
    new-array v3, v1, [F

    .line 830
    .line 831
    fill-array-data v3, :array_62

    .line 832
    .line 833
    .line 834
    new-array v5, v1, [F

    .line 835
    .line 836
    fill-array-data v5, :array_63

    .line 837
    .line 838
    .line 839
    new-array v6, v1, [F

    .line 840
    .line 841
    fill-array-data v6, :array_64

    .line 842
    .line 843
    .line 844
    new-array v8, v1, [F

    .line 845
    .line 846
    fill-array-data v8, :array_65

    .line 847
    .line 848
    .line 849
    new-array v9, v1, [F

    .line 850
    .line 851
    fill-array-data v9, :array_66

    .line 852
    .line 853
    .line 854
    new-array v10, v1, [F

    .line 855
    .line 856
    fill-array-data v10, :array_67

    .line 857
    .line 858
    .line 859
    new-array v11, v1, [F

    .line 860
    .line 861
    fill-array-data v11, :array_68

    .line 862
    .line 863
    .line 864
    new-array v12, v1, [F

    .line 865
    .line 866
    fill-array-data v12, :array_69

    .line 867
    .line 868
    .line 869
    const/16 v15, 0x9

    .line 870
    .line 871
    new-array v15, v15, [[F

    .line 872
    .line 873
    aput-object v2, v15, v17

    .line 874
    .line 875
    aput-object v3, v15, v16

    .line 876
    .line 877
    aput-object v5, v15, v20

    .line 878
    .line 879
    aput-object v6, v15, v7

    .line 880
    .line 881
    aput-object v8, v15, v1

    .line 882
    .line 883
    aput-object v9, v15, v18

    .line 884
    .line 885
    aput-object v10, v15, v4

    .line 886
    .line 887
    aput-object v11, v15, v0

    .line 888
    .line 889
    const/16 v0, 0x8

    .line 890
    .line 891
    aput-object v12, v15, v0

    .line 892
    .line 893
    new-array v0, v7, [[[F

    .line 894
    .line 895
    aput-object v14, v0, v17

    .line 896
    .line 897
    aput-object v13, v0, v16

    .line 898
    .line 899
    aput-object v15, v0, v20

    .line 900
    .line 901
    sput-object v0, Lw3/G;->j:[[[F

    .line 902
    .line 903
    new-array v0, v4, [F

    .line 904
    .line 905
    fill-array-data v0, :array_6a

    .line 906
    .line 907
    .line 908
    new-array v1, v4, [F

    .line 909
    .line 910
    fill-array-data v1, :array_6b

    .line 911
    .line 912
    .line 913
    new-array v2, v4, [F

    .line 914
    .line 915
    fill-array-data v2, :array_6c

    .line 916
    .line 917
    .line 918
    new-array v3, v4, [F

    .line 919
    .line 920
    fill-array-data v3, :array_6d

    .line 921
    .line 922
    .line 923
    const/4 v5, 0x4

    .line 924
    new-array v6, v5, [[F

    .line 925
    .line 926
    aput-object v0, v6, v17

    .line 927
    .line 928
    aput-object v1, v6, v16

    .line 929
    .line 930
    aput-object v2, v6, v20

    .line 931
    .line 932
    aput-object v3, v6, v7

    .line 933
    .line 934
    new-array v0, v4, [F

    .line 935
    .line 936
    fill-array-data v0, :array_6e

    .line 937
    .line 938
    .line 939
    new-array v1, v4, [F

    .line 940
    .line 941
    fill-array-data v1, :array_6f

    .line 942
    .line 943
    .line 944
    new-array v2, v4, [F

    .line 945
    .line 946
    fill-array-data v2, :array_70

    .line 947
    .line 948
    .line 949
    new-array v3, v4, [F

    .line 950
    .line 951
    fill-array-data v3, :array_71

    .line 952
    .line 953
    .line 954
    const/4 v5, 0x4

    .line 955
    new-array v8, v5, [[F

    .line 956
    .line 957
    aput-object v0, v8, v17

    .line 958
    .line 959
    aput-object v1, v8, v16

    .line 960
    .line 961
    aput-object v2, v8, v20

    .line 962
    .line 963
    aput-object v3, v8, v7

    .line 964
    .line 965
    new-array v0, v4, [F

    .line 966
    .line 967
    fill-array-data v0, :array_72

    .line 968
    .line 969
    .line 970
    new-array v1, v4, [F

    .line 971
    .line 972
    fill-array-data v1, :array_73

    .line 973
    .line 974
    .line 975
    new-array v2, v4, [F

    .line 976
    .line 977
    fill-array-data v2, :array_74

    .line 978
    .line 979
    .line 980
    new-array v3, v4, [F

    .line 981
    .line 982
    fill-array-data v3, :array_75

    .line 983
    .line 984
    .line 985
    const/4 v5, 0x4

    .line 986
    new-array v9, v5, [[F

    .line 987
    .line 988
    aput-object v0, v9, v17

    .line 989
    .line 990
    aput-object v1, v9, v16

    .line 991
    .line 992
    aput-object v2, v9, v20

    .line 993
    .line 994
    aput-object v3, v9, v7

    .line 995
    .line 996
    new-array v0, v4, [F

    .line 997
    .line 998
    fill-array-data v0, :array_76

    .line 999
    .line 1000
    .line 1001
    new-array v1, v4, [F

    .line 1002
    .line 1003
    fill-array-data v1, :array_77

    .line 1004
    .line 1005
    .line 1006
    new-array v2, v4, [F

    .line 1007
    .line 1008
    fill-array-data v2, :array_78

    .line 1009
    .line 1010
    .line 1011
    new-array v3, v4, [F

    .line 1012
    .line 1013
    fill-array-data v3, :array_79

    .line 1014
    .line 1015
    .line 1016
    const/4 v5, 0x4

    .line 1017
    new-array v10, v5, [[F

    .line 1018
    .line 1019
    aput-object v0, v10, v17

    .line 1020
    .line 1021
    aput-object v1, v10, v16

    .line 1022
    .line 1023
    aput-object v2, v10, v20

    .line 1024
    .line 1025
    aput-object v3, v10, v7

    .line 1026
    .line 1027
    new-array v0, v4, [F

    .line 1028
    .line 1029
    fill-array-data v0, :array_7a

    .line 1030
    .line 1031
    .line 1032
    new-array v1, v4, [F

    .line 1033
    .line 1034
    fill-array-data v1, :array_7b

    .line 1035
    .line 1036
    .line 1037
    new-array v2, v4, [F

    .line 1038
    .line 1039
    fill-array-data v2, :array_7c

    .line 1040
    .line 1041
    .line 1042
    new-array v3, v4, [F

    .line 1043
    .line 1044
    fill-array-data v3, :array_7d

    .line 1045
    .line 1046
    .line 1047
    const/4 v5, 0x4

    .line 1048
    new-array v11, v5, [[F

    .line 1049
    .line 1050
    aput-object v0, v11, v17

    .line 1051
    .line 1052
    aput-object v1, v11, v16

    .line 1053
    .line 1054
    aput-object v2, v11, v20

    .line 1055
    .line 1056
    aput-object v3, v11, v7

    .line 1057
    .line 1058
    new-array v0, v4, [F

    .line 1059
    .line 1060
    fill-array-data v0, :array_7e

    .line 1061
    .line 1062
    .line 1063
    new-array v1, v4, [F

    .line 1064
    .line 1065
    fill-array-data v1, :array_7f

    .line 1066
    .line 1067
    .line 1068
    new-array v2, v4, [F

    .line 1069
    .line 1070
    fill-array-data v2, :array_80

    .line 1071
    .line 1072
    .line 1073
    new-array v3, v4, [F

    .line 1074
    .line 1075
    fill-array-data v3, :array_81

    .line 1076
    .line 1077
    .line 1078
    const/4 v5, 0x4

    .line 1079
    new-array v12, v5, [[F

    .line 1080
    .line 1081
    aput-object v0, v12, v17

    .line 1082
    .line 1083
    aput-object v1, v12, v16

    .line 1084
    .line 1085
    aput-object v2, v12, v20

    .line 1086
    .line 1087
    aput-object v3, v12, v7

    .line 1088
    .line 1089
    new-array v0, v4, [[[F

    .line 1090
    .line 1091
    aput-object v6, v0, v17

    .line 1092
    .line 1093
    aput-object v8, v0, v16

    .line 1094
    .line 1095
    aput-object v9, v0, v20

    .line 1096
    .line 1097
    aput-object v10, v0, v7

    .line 1098
    .line 1099
    aput-object v11, v0, v5

    .line 1100
    .line 1101
    aput-object v12, v0, v18

    .line 1102
    .line 1103
    sput-object v0, Lw3/G;->k:[[[F

    .line 1104
    .line 1105
    const/4 v0, 0x5

    .line 1106
    new-array v0, v0, [[I

    .line 1107
    .line 1108
    const v1, -0x92c5

    .line 1109
    .line 1110
    .line 1111
    const v2, -0x26d9da

    .line 1112
    .line 1113
    .line 1114
    const v3, -0x73ebec

    .line 1115
    .line 1116
    .line 1117
    const v4, -0x77002e80

    .line 1118
    .line 1119
    .line 1120
    filled-new-array {v1, v2, v3, v4}, [I

    .line 1121
    .line 1122
    .line 1123
    move-result-object v1

    .line 1124
    aput-object v1, v0, v17

    .line 1125
    .line 1126
    const/16 v1, -0x48b3

    .line 1127
    .line 1128
    const v2, -0xbaee2

    .line 1129
    .line 1130
    .line 1131
    const v3, -0x52d1f6

    .line 1132
    .line 1133
    .line 1134
    const v4, -0x77001f7e    # -1.5400036E-33f

    .line 1135
    .line 1136
    .line 1137
    filled-new-array {v1, v2, v3, v4}, [I

    .line 1138
    .line 1139
    .line 1140
    move-result-object v1

    .line 1141
    aput-object v1, v0, v16

    .line 1142
    .line 1143
    const/16 v1, -0x1a81

    .line 1144
    .line 1145
    const/16 v2, -0x6800

    .line 1146
    .line 1147
    const v3, -0x27bceb

    .line 1148
    .line 1149
    .line 1150
    const v4, -0x77000a63

    .line 1151
    .line 1152
    .line 1153
    filled-new-array {v1, v2, v3, v4}, [I

    .line 1154
    .line 1155
    .line 1156
    move-result-object v1

    .line 1157
    aput-object v1, v0, v20

    .line 1158
    .line 1159
    const v1, -0x8fbd

    .line 1160
    .line 1161
    .line 1162
    const v2, -0x48e3e4

    .line 1163
    .line 1164
    .line 1165
    const v3, -0x94f0e6

    .line 1166
    .line 1167
    .line 1168
    const v4, -0x77003380

    .line 1169
    .line 1170
    .line 1171
    filled-new-array {v1, v2, v3, v4}, [I

    .line 1172
    .line 1173
    .line 1174
    move-result-object v1

    .line 1175
    aput-object v1, v0, v7

    .line 1176
    .line 1177
    const/16 v1, -0xe8a

    .line 1178
    .line 1179
    const/16 v2, -0x4d00

    .line 1180
    .line 1181
    const v3, -0x19af00

    .line 1182
    .line 1183
    .line 1184
    const v4, -0x7700063c

    .line 1185
    .line 1186
    .line 1187
    filled-new-array {v1, v2, v3, v4}, [I

    .line 1188
    .line 1189
    .line 1190
    move-result-object v1

    .line 1191
    const/16 v19, 0x4

    .line 1192
    .line 1193
    aput-object v1, v0, v19

    .line 1194
    .line 1195
    sput-object v0, Lw3/G;->l:[[I

    .line 1196
    .line 1197
    return-void

    .line 1198
    nop

    .line 1199
    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3e0f5c29    # 0.14f
    .end array-data

    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    :array_1
    .array-data 4
        0x3f570a3d    # 0.84f
        0x3e6b851f    # 0.23f
    .end array-data

    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    :array_2
    .array-data 4
        0x3f2b851f    # 0.67f
        0x3e051eb8    # 0.13f
    .end array-data

    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    :array_3
    .array-data 4
        0x3f000000    # 0.5f
        0x3e428f5c    # 0.19f
    .end array-data

    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    :array_4
    .array-data 4
        0x3ea8f5c3    # 0.33f
        0x3df5c28f    # 0.12f
    .end array-data

    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    :array_5
    .array-data 4
        0x3e2e147b    # 0.17f
        0x3e800000    # 0.25f
    .end array-data

    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    :array_6
    .array-data 4
        0x0
        0x3e19999a    # 0.15f
    .end array-data

    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    :array_7
    .array-data 4
        0x3f800000    # 1.0f
        0x3e23d70a    # 0.16f
    .end array-data

    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    :array_8
    .array-data 4
        0x3f51eb85    # 0.82f
        0x3e051eb8    # 0.13f
    .end array-data

    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    :array_9
    .array-data 4
        0x3f1eb852    # 0.62f
        0x3e851eb8    # 0.26f
    .end array-data

    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    :array_a
    .array-data 4
        0x3ed70a3d    # 0.42f
        0x3e051eb8    # 0.13f
    .end array-data

    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    :array_b
    .array-data 4
        0x3e75c28f    # 0.24f
        0x3e4ccccd    # 0.2f
    .end array-data

    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    :array_c
    .array-data 4
        0x3db851ec    # 0.09f
        0x3e0f5c29    # 0.14f
    .end array-data

    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    :array_d
    .array-data 4
        0x0
        0x3e3851ec    # 0.18f
    .end array-data

    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    :array_e
    .array-data 4
        0x3f800000    # 1.0f
        0x3e570a3d    # 0.21f
    .end array-data

    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    :array_f
    .array-data 4
        0x3f59999a    # 0.85f
        0x3e800000    # 0.25f
    .end array-data

    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    :array_10
    .array-data 4
        0x3f28f5c3    # 0.66f
        0x3df5c28f    # 0.12f
    .end array-data

    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    :array_11
    .array-data 4
        0x3ef5c28f    # 0.48f
        0x3de147ae    # 0.11f
    .end array-data

    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    :array_12
    .array-data 4
        0x3e99999a    # 0.3f
        0x3e0f5c29    # 0.14f
    .end array-data

    :array_13
    .array-data 4
        0x3e0f5c29    # 0.14f
        0x3e851eb8    # 0.26f
    .end array-data

    :array_14
    .array-data 4
        0x0
        0x3e428f5c    # 0.19f
    .end array-data

    :array_15
    .array-data 4
        0x3f800000    # 1.0f
        0x3e2e147b    # 0.17f
    .end array-data

    :array_16
    .array-data 4
        0x3f4ccccd    # 0.8f
        0x3e75c28f    # 0.24f
    .end array-data

    :array_17
    .array-data 4
        0x3f1c28f6    # 0.61f
        0x3e19999a    # 0.15f
    .end array-data

    :array_18
    .array-data 4
        0x3ed70a3d    # 0.42f
        0x3e800000    # 0.25f
    .end array-data

    :array_19
    .array-data 4
        0x3e6b851f    # 0.23f
        0x3e051eb8    # 0.13f
    .end array-data

    :array_1a
    .array-data 4
        0x3dcccccd    # 0.1f
        0x3e428f5c    # 0.19f
    .end array-data

    :array_1b
    .array-data 4
        0x0
        0x3e051eb8    # 0.13f
    .end array-data

    :array_1c
    .array-data 4
        0x3f800000    # 1.0f
        0x3df5c28f    # 0.12f
    .end array-data

    :array_1d
    .array-data 4
        0x3f547ae1    # 0.83f
        0x3e428f5c    # 0.19f
    .end array-data

    :array_1e
    .array-data 4
        0x3f266666    # 0.65f
        0x3e051eb8    # 0.13f
    .end array-data

    :array_1f
    .array-data 4
        0x3ef0a3d7    # 0.47f
        0x3e570a3d    # 0.21f
    .end array-data

    :array_20
    .array-data 4
        0x3e947ae1    # 0.29f
        0x3e0f5c29    # 0.14f
    .end array-data

    :array_21
    .array-data 4
        0x3e19999a    # 0.15f
        0x3e8a3d71    # 0.27f
    .end array-data

    :array_22
    .array-data 4
        0x0
        0x3e570a3d    # 0.21f
    .end array-data

    :array_23
    .array-data 4
        0x3f800000    # 1.0f
        0x3e19999a    # 0.15f
    .end array-data

    :array_24
    .array-data 4
        0x3f570a3d    # 0.84f
        0x3e75c28f    # 0.24f
    .end array-data

    :array_25
    .array-data 4
        0x3f28f5c3    # 0.66f
        0x3df5c28f    # 0.12f
    .end array-data

    :array_26
    .array-data 4
        0x3efae148    # 0.49f
        0x3e6b851f    # 0.23f
    .end array-data

    :array_27
    .array-data 4
        0x3e9eb852    # 0.31f
        0x3e051eb8    # 0.13f
    .end array-data

    :array_28
    .array-data 4
        0x3e19999a    # 0.15f
        0x3e6b851f    # 0.23f
    .end array-data

    :array_29
    .array-data 4
        0x0
        0x3e19999a    # 0.15f
    .end array-data

    :array_2a
    .array-data 4
        0x3e23d70a    # 0.16f
        0x3eeb851f    # 0.46f
        0x3d449ba6    # 0.048f
    .end array-data

    :array_2b
    .array-data 4
        0x3f51eb85    # 0.82f
        0x3ec7ae14    # 0.39f
        0x3d5d2f1b    # 0.054f
    .end array-data

    :array_2c
    .array-data 4
        0x3e051eb8    # 0.13f
        0x3f3d70a4    # 0.74f
        0x3d2c0831    # 0.042f
    .end array-data

    :array_2d
    .array-data 4
        0x3f59999a    # 0.85f
        0x3f30a3d7    # 0.69f
        0x3d3c6a7f    # 0.046f
    .end array-data

    :array_2e
    .array-data 4
        0x3e6147ae    # 0.22f
        0x3f5c28f6    # 0.86f
        0x3d449ba6    # 0.048f
    .end array-data

    :array_2f
    .array-data 4
        0x3f400000    # 0.75f
        0x3f59999a    # 0.85f
        0x3d23d70a    # 0.04f
    .end array-data

    :array_30
    .array-data 4
        0x3e570a3d    # 0.21f
        0x3ed70a3d    # 0.42f
        0x3d4ccccd    # 0.05f
    .end array-data

    :array_31
    .array-data 4
        0x3f570a3d    # 0.84f
        0x3eeb851f    # 0.46f
        0x3d343958    # 0.044f
    .end array-data

    :array_32
    .array-data 4
        0x3e19999a    # 0.15f
        0x3f2b851f    # 0.67f
        0x3d449ba6    # 0.048f
    .end array-data

    :array_33
    .array-data 4
        0x3f4a3d71    # 0.79f
        0x3f428f5c    # 0.76f
        0x3d54fdf4    # 0.052f
    .end array-data

    :array_34
    .array-data 4
        0x3e947ae1    # 0.29f
        0x3f59999a    # 0.85f
        0x3d1ba5e3    # 0.038f
    .end array-data

    :array_35
    .array-data 4
        0x3f5eb852    # 0.87f
        0x3f19999a    # 0.6f
        0x3d1374bc    # 0.036f
    .end array-data

    :array_36
    .array-data 4
        0x3e19999a    # 0.15f
        0x3f051eb8    # 0.52f
        0x3d343958    # 0.044f
    .end array-data

    :array_37
    .array-data 4
        0x3f47ae14    # 0.78f
        0x3eb851ec    # 0.36f
        0x3d4ccccd    # 0.05f
    .end array-data

    :array_38
    .array-data 4
        0x3e75c28f    # 0.24f
        0x3f47ae14    # 0.78f
        0x3d4ccccd    # 0.05f
    .end array-data

    :array_39
    .array-data 4
        0x3f5c28f6    # 0.86f
        0x3f266666    # 0.65f
        0x3d2c0831    # 0.042f
    .end array-data

    :array_3a
    .array-data 4
        0x3f35c28f    # 0.71f
        0x3f5c28f6    # 0.86f
        0x3d3c6a7f    # 0.046f
    .end array-data

    :array_3b
    .array-data 4
        0x3e0f5c29    # 0.14f
        0x3ec28f5c    # 0.38f
        0x3d1ba5e3    # 0.038f
    .end array-data

    :array_3c
    .array-data 4
        0x3e3851ec    # 0.18f
        0x3ee147ae    # 0.44f
        0x3d3c6a7f    # 0.046f
    .end array-data

    :array_3d
    .array-data 4
        0x3f59999a    # 0.85f
        0x3ed70a3d    # 0.42f
        0x3d4ccccd    # 0.05f
    .end array-data

    :array_3e
    .array-data 4
        0x3e0f5c29    # 0.14f
        0x3f35c28f    # 0.71f
        0x3d449ba6    # 0.048f
    .end array-data

    :array_3f
    .array-data 4
        0x3f51eb85    # 0.82f
        0x3f4a3d71    # 0.79f
        0x3d343958    # 0.044f
    .end array-data

    :array_40
    .array-data 4
        0x3e9eb852    # 0.31f
        0x3f5eb852    # 0.87f
        0x3d23d70a    # 0.04f
    .end array-data

    :array_41
    .array-data 4
        0x3f428f5c    # 0.76f
        0x3f147ae1    # 0.58f
        0x3d1374bc    # 0.036f
    .end array-data

    :array_42
    .array-data 4
        0x3e0f5c29    # 0.14f
        0x3efae148    # 0.49f
        0x3d4ccccd    # 0.05f
    .end array-data

    :array_43
    .array-data 4
        0x3f4ccccd    # 0.8f
        0x3ed1eb85    # 0.41f
        0x3d2c0831    # 0.042f
    .end array-data

    :array_44
    .array-data 4
        0x3e570a3d    # 0.21f
        0x3f428f5c    # 0.76f
        0x3d343958    # 0.044f
    .end array-data

    :array_45
    .array-data 4
        0x3f5c28f6    # 0.86f
        0x3f3851ec    # 0.72f
        0x3d449ba6    # 0.048f
    .end array-data

    :array_46
    .array-data 4
        0x3f2e147b    # 0.68f
        0x3f5c28f6    # 0.86f
        0x3d2c0831    # 0.042f
    .end array-data

    :array_47
    .array-data 4
        0x3e3851ec    # 0.18f
        0x3f5eb852    # 0.87f
        0x3d1ba5e3    # 0.038f
    .end array-data

    :array_48
    .array-data 4
        0x3e4ccccd    # 0.2f
        0x3ef5c28f    # 0.48f
        0x3d2c0831    # 0.042f
    .end array-data

    :array_49
    .array-data 4
        0x3f547ae1    # 0.83f
        0x3ec28f5c    # 0.38f
        0x3d4ccccd    # 0.05f
    .end array-data

    :array_4a
    .array-data 4
        0x3e0f5c29    # 0.14f
        0x3f30a3d7    # 0.69f
        0x3d3c6a7f    # 0.046f
    .end array-data

    :array_4b
    .array-data 4
        0x3f4a3d71    # 0.79f
        0x3f3ae148    # 0.73f
        0x3d449ba6    # 0.048f
    .end array-data

    :array_4c
    .array-data 4
        0x3e800000    # 0.25f
        0x3f59999a    # 0.85f
        0x3d449ba6    # 0.048f
    .end array-data

    :array_4d
    .array-data 4
        0x3f5c28f6    # 0.86f
        0x3f0ccccd    # 0.55f
        0x3d1ba5e3    # 0.038f
    .end array-data

    :array_4e
    .array-data 4
        0x3e23d70a    # 0.16f
        0x3e6147ae    # 0.22f
        0x3d4ccccd    # 0.05f
        0x3d8b4396    # 0.068f
    .end array-data

    :array_4f
    .array-data 4
        0x3eb33333    # 0.35f
        0x3e0f5c29    # 0.14f
        0x3cf5c28f    # 0.03f
        0x3d1374bc    # 0.036f
    .end array-data

    :array_50
    .array-data 4
        0x3f47ae14    # 0.78f
        0x3e428f5c    # 0.19f
        0x3d3c6a7f    # 0.046f
        0x3d6d9168    # 0.058f
    .end array-data

    :array_51
    .array-data 4
        0x3f59999a    # 0.85f
        0x3ee147ae    # 0.44f
        0x3d1ba5e3    # 0.038f
        0x3d4ccccd    # 0.05f
    .end array-data

    :array_52
    .array-data 4
        0x3e19999a    # 0.15f
        0x3f19999a    # 0.6f
        0x3d2c0831    # 0.042f
        0x3d656042    # 0.056f
    .end array-data

    :array_53
    .array-data 4
        0x3e8f5c29    # 0.28f
        0x3f51eb85    # 0.82f
        0x3d54fdf4    # 0.052f
        0x3d83126f    # 0.064f
    .end array-data

    :array_54
    .array-data 4
        0x3f428f5c    # 0.76f
        0x3f47ae14    # 0.78f
        0x3d449ba6    # 0.048f
        0x3d7df3b6    # 0.062f
    .end array-data

    :array_55
    .array-data 4
        0x3f0a3d71    # 0.54f
        0x3f6147ae    # 0.88f
        0x3d03126f    # 0.032f
        0x3d1ba5e3    # 0.038f
    .end array-data

    :array_56
    .array-data 4
        0x3f1eb852    # 0.62f
        0x3e8f5c29    # 0.28f
        0x3ce56042    # 0.028f
        0x3d0b4396    # 0.034f
    .end array-data

    :array_57
    .array-data 4
        0x3e428f5c    # 0.19f
        0x3ec7ae14    # 0.39f
        0x3cd4fdf4    # 0.026f
        0x3cf5c28f    # 0.03f
    .end array-data

    :array_58
    .array-data 4
        0x3e6147ae    # 0.22f
        0x3e3851ec    # 0.18f
        0x3d343958    # 0.044f
        0x3d6d9168    # 0.058f
    .end array-data

    :array_59
    .array-data 4
        0x3f3851ec    # 0.72f
        0x3e19999a    # 0.15f
        0x3d54fdf4    # 0.052f
        0x3d872b02    # 0.066f
    .end array-data

    :array_5a
    .array-data 4
        0x3f5c28f6    # 0.86f
        0x3ea8f5c3    # 0.33f
        0x3d0b4396    # 0.034f
        0x3d343958    # 0.044f
    .end array-data

    :array_5b
    .array-data 4
        0x3e0f5c29    # 0.14f
        0x3ef5c28f    # 0.48f
        0x3d449ba6    # 0.048f
        0x3d7df3b6    # 0.062f
    .end array-data

    :array_5c
    .array-data 4
        0x3f51eb85    # 0.82f
        0x3f266666    # 0.65f
        0x3d3c6a7f    # 0.046f
        0x3d75c28f    # 0.06f
    .end array-data

    :array_5d
    .array-data 4
        0x3e4ccccd    # 0.2f
        0x3f47ae14    # 0.78f
        0x3d1374bc    # 0.036f
        0x3d3c6a7f    # 0.046f
    .end array-data

    :array_5e
    .array-data 4
        0x3f23d70a    # 0.64f
        0x3f59999a    # 0.85f
        0x3d2c0831    # 0.042f
        0x3d54fdf4    # 0.052f
    .end array-data

    :array_5f
    .array-data 4
        0x3ed70a3d    # 0.42f
        0x3e6147ae    # 0.22f
        0x3ce56042    # 0.028f
        0x3d0b4396    # 0.034f
    .end array-data

    :array_60
    .array-data 4
        0x3f5eb852    # 0.87f
        0x3f51eb85    # 0.82f
        0x3ce56042    # 0.028f
        0x3d0b4396    # 0.034f
    .end array-data

    :array_61
    .array-data 4
        0x3e19999a    # 0.15f
        0x3e8f5c29    # 0.28f
        0x3d3c6a7f    # 0.046f
        0x3d7df3b6    # 0.062f
    .end array-data

    :array_62
    .array-data 4
        0x3ef5c28f    # 0.48f
        0x3e19999a    # 0.15f
        0x3d23d70a    # 0.04f
        0x3d54fdf4    # 0.052f
    .end array-data

    :array_63
    .array-data 4
        0x3f51eb85    # 0.82f
        0x3e75c28f    # 0.24f
        0x3d449ba6    # 0.048f
        0x3d83126f    # 0.064f
    .end array-data

    :array_64
    .array-data 4
        0x3e4ccccd    # 0.2f
        0x3f2e147b    # 0.68f
        0x3d4ccccd    # 0.05f
        0x3d83126f    # 0.064f
    .end array-data

    :array_65
    .array-data 4
        0x3f59999a    # 0.85f
        0x3f0a3d71    # 0.54f
        0x3d1374bc    # 0.036f
        0x3d449ba6    # 0.048f
    .end array-data

    :array_66
    .array-data 4
        0x3f3d70a4    # 0.74f
        0x3f570a3d    # 0.84f
        0x3d3c6a7f    # 0.046f
        0x3d6d9168    # 0.058f
    .end array-data

    :array_67
    .array-data 4
        0x3ec28f5c    # 0.38f
        0x3f5c28f6    # 0.86f
        0x3d0b4396    # 0.034f
        0x3d2c0831    # 0.042f
    .end array-data

    :array_68
    .array-data 4
        0x3f2e147b    # 0.68f
        0x3ec28f5c    # 0.38f
        0x3cd4fdf4    # 0.026f
        0x3d03126f    # 0.032f
    .end array-data

    :array_69
    .array-data 4
        0x3e0f5c29    # 0.14f
        0x3e0f5c29    # 0.14f
        0x3cd4fdf4    # 0.026f
        0x3d03126f    # 0.032f
    .end array-data

    :array_6a
    .array-data 4
        0x3e19999a    # 0.15f
        0x3e19999a    # 0.15f
        0x3e3d70a4    # 0.185f
        -0x3e000000    # -32.0f
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_6b
    .array-data 4
        0x3eae147b    # 0.34f
        0x3da3d70a    # 0.08f
        0x3e000000    # 0.125f
        0x41b00000    # 22.0f
        0x3f800000    # 1.0f
        0x40000000    # 2.0f
    .end array-data

    :array_6c
    .array-data 4
        0x3f5c28f6    # 0.86f
        0x3e23d70a    # 0.16f
        0x3e28f5c3    # 0.165f
        0x42180000    # 38.0f
        0x0
        0x0
    .end array-data

    :array_6d
    .array-data 4
        0x3f570a3d    # 0.84f
        0x3f6147ae    # 0.88f
        0x3deb851f    # 0.115f
        0x43000000    # 128.0f
        0x3f800000    # 1.0f
        0x40800000    # 4.0f
    .end array-data

    :array_6e
    .array-data 4
        0x3f547ae1    # 0.83f
        0x3e0f5c29    # 0.14f
        0x3e47ae14    # 0.195f
        0x42280000    # 42.0f
        0x0
        0x0
    .end array-data

    :array_6f
    .array-data 4
        0x3f28f5c3    # 0.66f
        0x3da3d70a    # 0.08f
        0x3df5c28f    # 0.12f
        -0x3e700000    # -18.0f
        0x3f800000    # 1.0f
        0x40800000    # 4.0f
    .end array-data

    :array_70
    .array-data 4
        0x3f68f5c3    # 0.91f
        0x3ea8f5c3    # 0.33f
        0x3deb851f    # 0.115f
        0x42980000    # 76.0f
        0x3f800000    # 1.0f
        0x40000000    # 2.0f
    .end array-data

    :array_71
    .array-data 4
        0x3e0f5c29    # 0.14f
        0x3f59999a    # 0.85f
        0x3e19999a    # 0.15f
        -0x3cf90000    # -135.0f
        0x0
        0x40400000    # 3.0f
    .end array-data

    :array_72
    .array-data 4
        0x3e0f5c29    # 0.14f
        0x3e3851ec    # 0.18f
        0x3e333333    # 0.175f
        -0x3dcc0000    # -45.0f
        0x0
        0x40000000    # 2.0f
    .end array-data

    :array_73
    .array-data 4
        0x3db851ec    # 0.09f
        0x3ebd70a4    # 0.37f
        0x3df5c28f    # 0.12f
        -0x3d700000    # -72.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    :array_74
    .array-data 4
        0x3f59999a    # 0.85f
        0x3df5c28f    # 0.12f
        0x3e0a3d71    # 0.135f
        0x41e00000    # 28.0f
        0x0
        0x40400000    # 3.0f
    .end array-data

    :array_75
    .array-data 4
        0x3f3851ec    # 0.72f
        0x3f666666    # 0.9f
        0x3e000000    # 0.125f
        0x43180000    # 152.0f
        0x0
        0x0
    .end array-data

    :array_76
    .array-data 4
        0x3e75c28f    # 0.24f
        0x3dcccccd    # 0.1f
        0x3e1eb852    # 0.155f
        -0x3e800000    # -16.0f
        0x0
        0x0
    .end array-data

    :array_77
    .array-data 4
        0x3f428f5c    # 0.76f
        0x3de147ae    # 0.11f
        0x3e28f5c3    # 0.165f
        0x41c00000    # 24.0f
        0x0
        0x40000000    # 2.0f
    .end array-data

    :array_78
    .array-data 4
        0x3f666666    # 0.9f
        0x3e800000    # 0.25f
        0x3de147ae    # 0.11f
        0x42800000    # 64.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data

    :array_79
    .array-data 4
        0x3e23d70a    # 0.16f
        0x3f6147ae    # 0.88f
        0x3deb851f    # 0.115f
        -0x3d200000    # -112.0f
        0x3f800000    # 1.0f
        0x40800000    # 4.0f
    .end array-data

    :array_7a
    .array-data 4
        0x3e23d70a    # 0.16f
        0x3e0f5c29    # 0.14f
        0x3e3851ec    # 0.18f
        -0x3e400000    # -24.0f
        0x0
        0x40000000    # 2.0f
    .end array-data

    :array_7b
    .array-data 4
        0x3de147ae    # 0.11f
        0x3f47ae14    # 0.78f
        0x3e051eb8    # 0.13f
        -0x3cec0000    # -148.0f
        0x3f800000    # 1.0f
        0x0
    .end array-data

    :array_7c
    .array-data 4
        0x3f5c28f6    # 0.86f
        0x3f570a3d    # 0.84f
        0x3e333333    # 0.175f
        0x430e0000    # 142.0f
        0x0
        0x40400000    # 3.0f
    .end array-data

    :array_7d
    .array-data 4
        0x3f3851ec    # 0.72f
        0x3f68f5c3    # 0.91f
        0x3deb851f    # 0.115f
        0x43250000    # 165.0f
        0x3f800000    # 1.0f
        0x40800000    # 4.0f
    .end array-data

    :array_7e
    .array-data 4
        0x3f59999a    # 0.85f
        0x3e428f5c    # 0.19f
        0x3e3851ec    # 0.18f
        0x42080000    # 34.0f
        0x0
        0x3f800000    # 1.0f
    .end array-data

    :array_7f
    .array-data 4
        0x3f666666    # 0.9f
        0x3ed70a3d    # 0.42f
        0x3e000000    # 0.125f
        0x42a80000    # 84.0f
        0x3f800000    # 1.0f
        0x40000000    # 2.0f
    .end array-data

    :array_80
    .array-data 4
        0x3f51eb85    # 0.82f
        0x3f59999a    # 0.85f
        0x3e0f5c29    # 0.14f
        0x43060000    # 134.0f
        0x0
        0x0
    .end array-data

    :array_81
    .array-data 4
        0x3e19999a    # 0.15f
        0x3df5c28f    # 0.12f
        0x3e0a3d71    # 0.135f
        -0x3de80000    # -38.0f
        0x3f800000    # 1.0f
        0x40800000    # 4.0f
    .end array-data
.end method

.method public static a(Landroid/graphics/Canvas;Landroid/graphics/Path;FFI)V
    .locals 52

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v6, 0x3

    .line 4
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 5
    .line 6
    .line 7
    invoke-virtual/range {p0 .. p1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 8
    .line 9
    .line 10
    sget-object v1, Lw3/G;->k:[[[F

    .line 11
    .line 12
    array-length v2, v1

    .line 13
    const/4 v7, 0x1

    .line 14
    sub-int/2addr v2, v7

    .line 15
    move/from16 v3, p4

    .line 16
    .line 17
    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    const/4 v8, 0x0

    .line 22
    invoke-static {v8, v2}, Ljava/lang/Math;->max(II)I

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    aget-object v9, v1, v2

    .line 27
    .line 28
    array-length v10, v9

    .line 29
    const/4 v11, 0x0

    .line 30
    :goto_0
    if-ge v11, v10, :cond_2

    .line 31
    .line 32
    aget-object v1, v9, v11

    .line 33
    .line 34
    aget v2, v1, v8

    .line 35
    .line 36
    mul-float v2, v2, p3

    .line 37
    .line 38
    add-float v2, v2, p2

    .line 39
    .line 40
    aget v3, v1, v7

    .line 41
    .line 42
    mul-float v3, v3, p3

    .line 43
    .line 44
    add-float v3, v3, p2

    .line 45
    .line 46
    const/4 v12, 0x2

    .line 47
    aget v4, v1, v12

    .line 48
    .line 49
    mul-float v13, v4, p3

    .line 50
    .line 51
    aget v4, v1, v6

    .line 52
    .line 53
    const/4 v5, 0x4

    .line 54
    aget v5, v1, v5

    .line 55
    .line 56
    const/high16 v14, 0x3f000000    # 0.5f

    .line 57
    .line 58
    cmpl-float v5, v5, v14

    .line 59
    .line 60
    if-lez v5, :cond_0

    .line 61
    .line 62
    const/4 v5, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_0
    const/4 v5, 0x0

    .line 65
    :goto_1
    sget-object v15, Lw3/G;->l:[[I

    .line 66
    .line 67
    const/16 p1, 0x2

    .line 68
    .line 69
    array-length v12, v15

    .line 70
    sub-int/2addr v12, v7

    .line 71
    const/16 v16, 0x5

    .line 72
    .line 73
    aget v1, v1, v16

    .line 74
    .line 75
    float-to-int v1, v1

    .line 76
    invoke-static {v12, v1}, Ljava/lang/Math;->min(II)I

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    invoke-static {v8, v1}, Ljava/lang/Math;->max(II)I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    aget-object v12, v15, v1

    .line 85
    .line 86
    const v16, 0x3eb851ec    # 0.36f

    .line 87
    .line 88
    .line 89
    const v17, 0x3e75c28f    # 0.24f

    .line 90
    .line 91
    .line 92
    const v18, 0x3e0f5c29    # 0.14f

    .line 93
    .line 94
    .line 95
    const v19, 0x3e8f5c29    # 0.28f

    .line 96
    .line 97
    .line 98
    const v20, 0x3e99999a    # 0.3f

    .line 99
    .line 100
    .line 101
    const v21, 0x3f47ae14    # 0.78f

    .line 102
    .line 103
    .line 104
    const/16 p4, 0x0

    .line 105
    .line 106
    const v22, 0x3eae147b    # 0.34f

    .line 107
    .line 108
    .line 109
    const v15, 0x3f666666    # 0.9f

    .line 110
    .line 111
    .line 112
    const v23, 0x3eeb851f    # 0.46f

    .line 113
    .line 114
    .line 115
    const v24, 0x3e4ccccd    # 0.2f

    .line 116
    .line 117
    .line 118
    const v25, 0x3f0f5c29    # 0.56f

    .line 119
    .line 120
    .line 121
    const v26, 0x3f0a3d71    # 0.54f

    .line 122
    .line 123
    .line 124
    const v27, 0x3ee147ae    # 0.44f

    .line 125
    .line 126
    .line 127
    const v28, 0x3d23d70a    # 0.04f

    .line 128
    .line 129
    .line 130
    const v29, 0x3da3d70a    # 0.08f

    .line 131
    .line 132
    .line 133
    const v30, 0x3f051eb8    # 0.52f

    .line 134
    .line 135
    .line 136
    const v31, 0x3e3851ec    # 0.18f

    .line 137
    .line 138
    .line 139
    if-eqz v5, :cond_1

    .line 140
    .line 141
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 142
    .line 143
    .line 144
    invoke-virtual {v0, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v4}, Landroid/graphics/Canvas;->rotate(F)V

    .line 148
    .line 149
    .line 150
    new-instance v5, Landroid/graphics/Paint;

    .line 151
    .line 152
    invoke-direct {v5, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 153
    .line 154
    .line 155
    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 156
    .line 157
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 158
    .line 159
    .line 160
    sget-object v2, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 161
    .line 162
    invoke-virtual {v5, v2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 163
    .line 164
    .line 165
    const v3, 0x3d851eb8    # 0.065f

    .line 166
    .line 167
    .line 168
    mul-float v3, v3, v13

    .line 169
    .line 170
    const v4, 0x3f4ccccd    # 0.8f

    .line 171
    .line 172
    .line 173
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 174
    .line 175
    .line 176
    move-result v3

    .line 177
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 178
    .line 179
    .line 180
    aget v3, v12, p1

    .line 181
    .line 182
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 183
    .line 184
    .line 185
    move-object v3, v2

    .line 186
    mul-float v2, v13, v30

    .line 187
    .line 188
    mul-float v29, v29, v13

    .line 189
    .line 190
    const v4, 0x3f6147ae    # 0.88f

    .line 191
    .line 192
    .line 193
    mul-float v4, v4, v13

    .line 194
    .line 195
    move-object/from16 v32, v1

    .line 196
    .line 197
    const/4 v1, 0x0

    .line 198
    move-object/from16 v34, v3

    .line 199
    .line 200
    move/from16 v3, v29

    .line 201
    .line 202
    move-object/from16 v8, v32

    .line 203
    .line 204
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 205
    .line 206
    .line 207
    new-instance v1, Landroid/graphics/Path;

    .line 208
    .line 209
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 210
    .line 211
    .line 212
    neg-float v4, v13

    .line 213
    mul-float v5, v4, v28

    .line 214
    .line 215
    const v29, 0x3f75c28f    # 0.96f

    .line 216
    .line 217
    .line 218
    mul-float v6, v4, v29

    .line 219
    .line 220
    invoke-virtual {v1, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 221
    .line 222
    .line 223
    mul-float v36, v13, v27

    .line 224
    .line 225
    mul-float v37, v4, v26

    .line 226
    .line 227
    mul-float v38, v13, v25

    .line 228
    .line 229
    const v25, 0x3e23d70a    # 0.16f

    .line 230
    .line 231
    .line 232
    mul-float v39, v13, v25

    .line 233
    .line 234
    const/16 v40, 0x0

    .line 235
    .line 236
    move/from16 v41, v38

    .line 237
    .line 238
    move-object/from16 v35, v1

    .line 239
    .line 240
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 241
    .line 242
    .line 243
    mul-float v36, v4, v30

    .line 244
    .line 245
    mul-float v37, v13, v24

    .line 246
    .line 247
    mul-float v38, v4, v23

    .line 248
    .line 249
    mul-float v39, v4, v14

    .line 250
    .line 251
    move/from16 v40, v5

    .line 252
    .line 253
    move/from16 v41, v6

    .line 254
    .line 255
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 256
    .line 257
    .line 258
    move v5, v4

    .line 259
    move/from16 v4, v40

    .line 260
    .line 261
    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    .line 262
    .line 263
    .line 264
    new-instance v6, Landroid/graphics/Paint;

    .line 265
    .line 266
    invoke-direct {v6, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 267
    .line 268
    .line 269
    const/high16 v7, 0x42000000    # 32.0f

    .line 270
    .line 271
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 275
    .line 276
    .line 277
    mul-float v7, v13, v28

    .line 278
    .line 279
    invoke-static {v14, v7}, Ljava/lang/Math;->max(FF)F

    .line 280
    .line 281
    .line 282
    move-result v14

    .line 283
    invoke-static {v15, v3}, Ljava/lang/Math;->max(FF)F

    .line 284
    .line 285
    .line 286
    move-result v3

    .line 287
    invoke-virtual {v0, v14, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v0, v1, v6}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 294
    .line 295
    .line 296
    new-instance v3, Landroid/graphics/Paint;

    .line 297
    .line 298
    const/4 v6, 0x1

    .line 299
    invoke-direct {v3, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 300
    .line 301
    .line 302
    move/from16 v40, v37

    .line 303
    .line 304
    new-instance v37, Landroid/graphics/LinearGradient;

    .line 305
    .line 306
    mul-float v38, v5, v24

    .line 307
    .line 308
    const v14, 0x3f733333    # 0.95f

    .line 309
    .line 310
    .line 311
    mul-float v39, v5, v14

    .line 312
    .line 313
    const v14, 0x3f0ccccd    # 0.55f

    .line 314
    .line 315
    .line 316
    mul-float v41, v13, v14

    .line 317
    .line 318
    aget v15, v12, p4

    .line 319
    .line 320
    aget v14, v12, v6

    .line 321
    .line 322
    aget v6, v12, p1

    .line 323
    .line 324
    filled-new-array {v15, v14, v6}, [I

    .line 325
    .line 326
    .line 327
    move-result-object v42

    .line 328
    const/4 v6, 0x3

    .line 329
    new-array v14, v6, [F

    .line 330
    .line 331
    fill-array-data v14, :array_0

    .line 332
    .line 333
    .line 334
    sget-object v44, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 335
    .line 336
    move-object/from16 v43, v14

    .line 337
    .line 338
    invoke-direct/range {v37 .. v44}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 339
    .line 340
    .line 341
    move-object/from16 v6, v37

    .line 342
    .line 343
    invoke-virtual {v3, v6}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 344
    .line 345
    .line 346
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 347
    .line 348
    .line 349
    new-instance v3, Landroid/graphics/Paint;

    .line 350
    .line 351
    const/4 v6, 0x1

    .line 352
    invoke-direct {v3, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 353
    .line 354
    .line 355
    invoke-virtual {v3, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 356
    .line 357
    .line 358
    const v14, 0x3cf5c28f    # 0.03f

    .line 359
    .line 360
    .line 361
    mul-float v15, v13, v14

    .line 362
    .line 363
    const p1, 0x3cf5c28f    # 0.03f

    .line 364
    .line 365
    .line 366
    const v14, 0x3f0ccccd    # 0.55f

    .line 367
    .line 368
    .line 369
    invoke-static {v14, v15}, Ljava/lang/Math;->max(FF)F

    .line 370
    .line 371
    .line 372
    move-result v14

    .line 373
    invoke-virtual {v3, v14}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 374
    .line 375
    .line 376
    const v14, 0x3c3e1000

    .line 377
    .line 378
    .line 379
    invoke-virtual {v3, v14}, Landroid/graphics/Paint;->setColor(I)V

    .line 380
    .line 381
    .line 382
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 383
    .line 384
    .line 385
    move v1, v5

    .line 386
    new-instance v5, Landroid/graphics/Paint;

    .line 387
    .line 388
    invoke-direct {v5, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v5, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 392
    .line 393
    .line 394
    move-object/from16 v3, v34

    .line 395
    .line 396
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 397
    .line 398
    .line 399
    const v3, 0x3f19999a    # 0.6f

    .line 400
    .line 401
    .line 402
    invoke-static {v3, v7}, Ljava/lang/Math;->max(FF)F

    .line 403
    .line 404
    .line 405
    move-result v3

    .line 406
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 407
    .line 408
    .line 409
    const/16 v32, 0x3

    .line 410
    .line 411
    aget v3, v12, v32

    .line 412
    .line 413
    invoke-virtual {v5, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 414
    .line 415
    .line 416
    new-instance v3, Landroid/graphics/Path;

    .line 417
    .line 418
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 419
    .line 420
    .line 421
    const/4 v6, 0x0

    .line 422
    invoke-virtual {v3, v6, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 423
    .line 424
    .line 425
    const v2, 0x3e19999a    # 0.15f

    .line 426
    .line 427
    .line 428
    mul-float v2, v2, v1

    .line 429
    .line 430
    mul-float v6, v1, p1

    .line 431
    .line 432
    mul-float v8, v1, v21

    .line 433
    .line 434
    invoke-virtual {v3, v7, v2, v6, v8}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 435
    .line 436
    .line 437
    invoke-virtual {v0, v3, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 438
    .line 439
    .line 440
    const v2, 0x3ccccccd    # 0.025f

    .line 441
    .line 442
    .line 443
    mul-float v2, v2, v13

    .line 444
    .line 445
    const v6, 0x3ee66666    # 0.45f

    .line 446
    .line 447
    .line 448
    invoke-static {v6, v2}, Ljava/lang/Math;->max(FF)F

    .line 449
    .line 450
    .line 451
    move-result v2

    .line 452
    invoke-virtual {v5, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 453
    .line 454
    .line 455
    const v2, 0x3c23d70a    # 0.01f

    .line 456
    .line 457
    .line 458
    mul-float v2, v2, v13

    .line 459
    .line 460
    mul-float v31, v31, v13

    .line 461
    .line 462
    mul-float v3, v13, v20

    .line 463
    .line 464
    move v6, v1

    .line 465
    move v1, v2

    .line 466
    move/from16 v2, v31

    .line 467
    .line 468
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 469
    .line 470
    .line 471
    mul-float v3, v6, v19

    .line 472
    .line 473
    const v7, 0x3ca3d70a    # 0.02f

    .line 474
    .line 475
    .line 476
    mul-float v4, v6, v7

    .line 477
    .line 478
    move-object/from16 v0, p0

    .line 479
    .line 480
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 481
    .line 482
    .line 483
    mul-float v1, v13, v7

    .line 484
    .line 485
    mul-float v2, v6, v18

    .line 486
    .line 487
    mul-float v3, v13, v17

    .line 488
    .line 489
    mul-float v4, v6, v16

    .line 490
    .line 491
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 492
    .line 493
    .line 494
    mul-float v3, v6, v17

    .line 495
    .line 496
    mul-float v4, v6, v22

    .line 497
    .line 498
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 502
    .line 503
    .line 504
    move-object/from16 v45, v9

    .line 505
    .line 506
    move/from16 v47, v10

    .line 507
    .line 508
    move/from16 v48, v11

    .line 509
    .line 510
    const/16 v32, 0x3

    .line 511
    .line 512
    :goto_2
    const/16 v35, 0x1

    .line 513
    .line 514
    goto/16 :goto_3

    .line 515
    .line 516
    :cond_1
    const v6, 0x3ee66666    # 0.45f

    .line 517
    .line 518
    .line 519
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 520
    .line 521
    .line 522
    invoke-virtual {v0, v2, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v0, v4}, Landroid/graphics/Canvas;->rotate(F)V

    .line 526
    .line 527
    .line 528
    new-instance v2, Landroid/graphics/Paint;

    .line 529
    .line 530
    const/4 v3, 0x1

    .line 531
    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 532
    .line 533
    .line 534
    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 535
    .line 536
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 537
    .line 538
    .line 539
    sget-object v4, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 540
    .line 541
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 542
    .line 543
    .line 544
    const v5, 0x3d99999a    # 0.075f

    .line 545
    .line 546
    .line 547
    mul-float v5, v5, v13

    .line 548
    .line 549
    invoke-static {v15, v5}, Ljava/lang/Math;->max(FF)F

    .line 550
    .line 551
    .line 552
    move-result v5

    .line 553
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 554
    .line 555
    .line 556
    aget v5, v12, p1

    .line 557
    .line 558
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 559
    .line 560
    .line 561
    new-instance v5, Landroid/graphics/Path;

    .line 562
    .line 563
    invoke-direct {v5}, Landroid/graphics/Path;-><init>()V

    .line 564
    .line 565
    .line 566
    const v7, 0x3ecccccd    # 0.4f

    .line 567
    .line 568
    .line 569
    mul-float v7, v7, v13

    .line 570
    .line 571
    const/4 v8, 0x0

    .line 572
    invoke-virtual {v5, v8, v7}, Landroid/graphics/Path;->moveTo(FF)V

    .line 573
    .line 574
    .line 575
    const v7, 0x3d75c28f    # 0.06f

    .line 576
    .line 577
    .line 578
    mul-float v7, v7, v13

    .line 579
    .line 580
    const v8, 0x3f2e147b    # 0.68f

    .line 581
    .line 582
    .line 583
    mul-float v15, v13, v8

    .line 584
    .line 585
    const v33, 0x3ee66666    # 0.45f

    .line 586
    .line 587
    .line 588
    neg-float v6, v13

    .line 589
    const v34, 0x3d4ccccd    # 0.05f

    .line 590
    .line 591
    .line 592
    const v44, 0x3f2e147b    # 0.68f

    .line 593
    .line 594
    .line 595
    mul-float v8, v6, v34

    .line 596
    .line 597
    const v34, 0x3f6b851f    # 0.92f

    .line 598
    .line 599
    .line 600
    mul-float v14, v13, v34

    .line 601
    .line 602
    invoke-virtual {v5, v7, v15, v8, v14}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 603
    .line 604
    .line 605
    invoke-virtual {v0, v5, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 606
    .line 607
    .line 608
    new-instance v2, Landroid/graphics/Path;

    .line 609
    .line 610
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 611
    .line 612
    .line 613
    const/4 v8, 0x0

    .line 614
    invoke-virtual {v2, v8, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 615
    .line 616
    .line 617
    mul-float v5, v13, v18

    .line 618
    .line 619
    const v7, 0x3f3851ec    # 0.72f

    .line 620
    .line 621
    .line 622
    mul-float v7, v7, v6

    .line 623
    .line 624
    invoke-virtual {v2, v5, v7}, Landroid/graphics/Path;->lineTo(FF)V

    .line 625
    .line 626
    .line 627
    const/high16 v5, 0x3e800000    # 0.25f

    .line 628
    .line 629
    mul-float v8, v13, v5

    .line 630
    .line 631
    const v36, 0x3f451eb8    # 0.77f

    .line 632
    .line 633
    .line 634
    const/high16 v37, 0x3e800000    # 0.25f

    .line 635
    .line 636
    mul-float v5, v6, v36

    .line 637
    .line 638
    invoke-virtual {v2, v8, v5}, Landroid/graphics/Path;->lineTo(FF)V

    .line 639
    .line 640
    .line 641
    mul-float v1, v13, v17

    .line 642
    .line 643
    move/from16 v38, v6

    .line 644
    .line 645
    mul-float v6, v38, v26

    .line 646
    .line 647
    const v26, 0x3e6147ae    # 0.22f

    .line 648
    .line 649
    .line 650
    move/from16 v39, v8

    .line 651
    .line 652
    mul-float v8, v13, v26

    .line 653
    .line 654
    move-object/from16 v45, v9

    .line 655
    .line 656
    mul-float v9, v38, v16

    .line 657
    .line 658
    invoke-virtual {v2, v1, v6, v8, v9}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 659
    .line 660
    .line 661
    const v16, 0x3f147ae1    # 0.58f

    .line 662
    .line 663
    .line 664
    move/from16 v46, v1

    .line 665
    .line 666
    mul-float v1, v13, v16

    .line 667
    .line 668
    const v40, 0x3f1eb852    # 0.62f

    .line 669
    .line 670
    .line 671
    move/from16 v47, v10

    .line 672
    .line 673
    mul-float v10, v38, v40

    .line 674
    .line 675
    invoke-virtual {v2, v1, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 676
    .line 677
    .line 678
    mul-float v1, v13, v25

    .line 679
    .line 680
    move/from16 v48, v11

    .line 681
    .line 682
    mul-float v11, v38, v23

    .line 683
    .line 684
    invoke-virtual {v2, v1, v11}, Landroid/graphics/Path;->lineTo(FF)V

    .line 685
    .line 686
    .line 687
    const v23, 0x3ec28f5c    # 0.38f

    .line 688
    .line 689
    .line 690
    mul-float v1, v38, v23

    .line 691
    .line 692
    invoke-virtual {v2, v14, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 693
    .line 694
    .line 695
    const v40, 0x3f333333    # 0.7f

    .line 696
    .line 697
    .line 698
    mul-float v14, v13, v40

    .line 699
    .line 700
    move-object/from16 v49, v12

    .line 701
    .line 702
    mul-float v12, v38, v18

    .line 703
    .line 704
    invoke-virtual {v2, v14, v12}, Landroid/graphics/Path;->lineTo(FF)V

    .line 705
    .line 706
    .line 707
    mul-float v14, v13, v21

    .line 708
    .line 709
    move/from16 v18, v13

    .line 710
    .line 711
    mul-float v13, v38, v28

    .line 712
    .line 713
    invoke-virtual {v2, v14, v13}, Landroid/graphics/Path;->lineTo(FF)V

    .line 714
    .line 715
    .line 716
    mul-float v14, v18, v30

    .line 717
    .line 718
    move/from16 v50, v15

    .line 719
    .line 720
    mul-float v15, v18, v28

    .line 721
    .line 722
    move-object/from16 v28, v4

    .line 723
    .line 724
    mul-float v4, v18, v23

    .line 725
    .line 726
    move-object/from16 v23, v3

    .line 727
    .line 728
    mul-float v3, v18, v29

    .line 729
    .line 730
    invoke-virtual {v2, v14, v15, v4, v3}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 731
    .line 732
    .line 733
    const v29, 0x3f28f5c3    # 0.66f

    .line 734
    .line 735
    .line 736
    mul-float v14, v18, v29

    .line 737
    .line 738
    move/from16 v51, v4

    .line 739
    .line 740
    mul-float v4, v18, v19

    .line 741
    .line 742
    invoke-virtual {v2, v14, v4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 743
    .line 744
    .line 745
    const v41, 0x3ed70a3d    # 0.42f

    .line 746
    .line 747
    .line 748
    mul-float v14, v18, v41

    .line 749
    .line 750
    mul-float v0, v18, v22

    .line 751
    .line 752
    invoke-virtual {v2, v14, v0}, Landroid/graphics/Path;->lineTo(FF)V

    .line 753
    .line 754
    .line 755
    move/from16 v22, v7

    .line 756
    .line 757
    mul-float v7, v18, v27

    .line 758
    .line 759
    move/from16 v27, v5

    .line 760
    .line 761
    const/4 v5, 0x0

    .line 762
    invoke-virtual {v2, v8, v7, v5, v14}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 763
    .line 764
    .line 765
    mul-float v8, v38, v26

    .line 766
    .line 767
    mul-float v5, v38, v41

    .line 768
    .line 769
    invoke-virtual {v2, v8, v7, v5, v0}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 770
    .line 771
    .line 772
    mul-float v0, v38, v29

    .line 773
    .line 774
    invoke-virtual {v2, v0, v4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 775
    .line 776
    .line 777
    mul-float v0, v38, v30

    .line 778
    .line 779
    invoke-virtual {v2, v0, v15, v1, v3}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 780
    .line 781
    .line 782
    mul-float v4, v38, v21

    .line 783
    .line 784
    invoke-virtual {v2, v4, v13}, Landroid/graphics/Path;->lineTo(FF)V

    .line 785
    .line 786
    .line 787
    mul-float v0, v38, v40

    .line 788
    .line 789
    invoke-virtual {v2, v0, v12}, Landroid/graphics/Path;->lineTo(FF)V

    .line 790
    .line 791
    .line 792
    mul-float v0, v38, v34

    .line 793
    .line 794
    invoke-virtual {v2, v0, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 795
    .line 796
    .line 797
    mul-float v0, v38, v25

    .line 798
    .line 799
    invoke-virtual {v2, v0, v11}, Landroid/graphics/Path;->lineTo(FF)V

    .line 800
    .line 801
    .line 802
    mul-float v0, v38, v16

    .line 803
    .line 804
    invoke-virtual {v2, v0, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 805
    .line 806
    .line 807
    mul-float v0, v38, v17

    .line 808
    .line 809
    invoke-virtual {v2, v0, v6, v8, v9}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 810
    .line 811
    .line 812
    mul-float v6, v38, v37

    .line 813
    .line 814
    move/from16 v0, v27

    .line 815
    .line 816
    invoke-virtual {v2, v6, v0}, Landroid/graphics/Path;->lineTo(FF)V

    .line 817
    .line 818
    .line 819
    move/from16 v6, v22

    .line 820
    .line 821
    invoke-virtual {v2, v12, v6}, Landroid/graphics/Path;->lineTo(FF)V

    .line 822
    .line 823
    .line 824
    invoke-virtual {v2}, Landroid/graphics/Path;->close()V

    .line 825
    .line 826
    .line 827
    new-instance v0, Landroid/graphics/Paint;

    .line 828
    .line 829
    const/4 v6, 0x1

    .line 830
    invoke-direct {v0, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 831
    .line 832
    .line 833
    const/high16 v1, 0x46000000    # 8192.0f

    .line 834
    .line 835
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 836
    .line 837
    .line 838
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Canvas;->save()I

    .line 839
    .line 840
    .line 841
    const v3, 0x3f19999a    # 0.6f

    .line 842
    .line 843
    .line 844
    invoke-static {v3, v15}, Ljava/lang/Math;->max(FF)F

    .line 845
    .line 846
    .line 847
    move-result v1

    .line 848
    const v3, 0x3db851ec    # 0.09f

    .line 849
    .line 850
    .line 851
    mul-float v13, v18, v3

    .line 852
    .line 853
    const/high16 v3, 0x3f800000    # 1.0f

    .line 854
    .line 855
    invoke-static {v3, v13}, Ljava/lang/Math;->max(FF)F

    .line 856
    .line 857
    .line 858
    move-result v3

    .line 859
    move-object/from16 v5, p0

    .line 860
    .line 861
    invoke-virtual {v5, v1, v3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 862
    .line 863
    .line 864
    invoke-virtual {v5, v2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 865
    .line 866
    .line 867
    invoke-virtual {v5}, Landroid/graphics/Canvas;->restore()V

    .line 868
    .line 869
    .line 870
    new-instance v0, Landroid/graphics/Paint;

    .line 871
    .line 872
    const/4 v6, 0x1

    .line 873
    invoke-direct {v0, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 874
    .line 875
    .line 876
    new-instance v36, Landroid/graphics/LinearGradient;

    .line 877
    .line 878
    const v1, 0x3eb33333    # 0.35f

    .line 879
    .line 880
    .line 881
    mul-float v37, v38, v1

    .line 882
    .line 883
    mul-float v40, v18, v33

    .line 884
    .line 885
    aget v1, v49, p4

    .line 886
    .line 887
    aget v3, v49, v6

    .line 888
    .line 889
    aget v7, v49, p1

    .line 890
    .line 891
    filled-new-array {v1, v3, v7}, [I

    .line 892
    .line 893
    .line 894
    move-result-object v41

    .line 895
    const/4 v1, 0x3

    .line 896
    new-array v3, v1, [F

    .line 897
    .line 898
    fill-array-data v3, :array_1

    .line 899
    .line 900
    .line 901
    sget-object v43, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 902
    .line 903
    move-object/from16 v42, v3

    .line 904
    .line 905
    invoke-direct/range {v36 .. v43}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 906
    .line 907
    .line 908
    move-object/from16 v1, v36

    .line 909
    .line 910
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 911
    .line 912
    .line 913
    invoke-virtual {v5, v2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 914
    .line 915
    .line 916
    new-instance v0, Landroid/graphics/Paint;

    .line 917
    .line 918
    invoke-direct {v0, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 919
    .line 920
    .line 921
    move-object/from16 v1, v23

    .line 922
    .line 923
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 924
    .line 925
    .line 926
    const v3, 0x3d03126f    # 0.032f

    .line 927
    .line 928
    .line 929
    mul-float v13, v18, v3

    .line 930
    .line 931
    const v3, 0x3f19999a    # 0.6f

    .line 932
    .line 933
    .line 934
    invoke-static {v3, v13}, Ljava/lang/Math;->max(FF)F

    .line 935
    .line 936
    .line 937
    move-result v3

    .line 938
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 939
    .line 940
    .line 941
    const v3, 0x423e1000    # 47.515625f

    .line 942
    .line 943
    .line 944
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 945
    .line 946
    .line 947
    invoke-virtual {v5, v2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 948
    .line 949
    .line 950
    new-instance v5, Landroid/graphics/Paint;

    .line 951
    .line 952
    invoke-direct {v5, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 953
    .line 954
    .line 955
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 956
    .line 957
    .line 958
    move-object/from16 v0, v28

    .line 959
    .line 960
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 961
    .line 962
    .line 963
    const v0, 0x3d2c0831    # 0.042f

    .line 964
    .line 965
    .line 966
    mul-float v13, v18, v0

    .line 967
    .line 968
    const v0, 0x3f266666    # 0.65f

    .line 969
    .line 970
    .line 971
    invoke-static {v0, v13}, Ljava/lang/Math;->max(FF)F

    .line 972
    .line 973
    .line 974
    move-result v0

    .line 975
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 976
    .line 977
    .line 978
    const/16 v32, 0x3

    .line 979
    .line 980
    aget v0, v49, v32

    .line 981
    .line 982
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 983
    .line 984
    .line 985
    const/4 v1, 0x0

    .line 986
    const/4 v3, 0x0

    .line 987
    move-object/from16 v0, p0

    .line 988
    .line 989
    move/from16 v2, v51

    .line 990
    .line 991
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 992
    .line 993
    .line 994
    mul-float v2, v18, v24

    .line 995
    .line 996
    mul-float v4, v38, v19

    .line 997
    .line 998
    move/from16 v3, v50

    .line 999
    .line 1000
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1001
    .line 1002
    .line 1003
    mul-float v3, v38, v44

    .line 1004
    .line 1005
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1006
    .line 1007
    .line 1008
    const v0, 0x3ce56042    # 0.028f

    .line 1009
    .line 1010
    .line 1011
    mul-float v13, v18, v0

    .line 1012
    .line 1013
    const/high16 v6, 0x3f000000    # 0.5f

    .line 1014
    .line 1015
    invoke-static {v6, v13}, Ljava/lang/Math;->max(FF)F

    .line 1016
    .line 1017
    .line 1018
    move-result v0

    .line 1019
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 1020
    .line 1021
    .line 1022
    mul-float v2, v18, v20

    .line 1023
    .line 1024
    const v7, 0x3ef5c28f    # 0.48f

    .line 1025
    .line 1026
    .line 1027
    mul-float v3, v18, v7

    .line 1028
    .line 1029
    move-object/from16 v0, p0

    .line 1030
    .line 1031
    move/from16 v4, v46

    .line 1032
    .line 1033
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1034
    .line 1035
    .line 1036
    mul-float v3, v38, v7

    .line 1037
    .line 1038
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1039
    .line 1040
    .line 1041
    mul-float v3, v18, v31

    .line 1042
    .line 1043
    mul-float v4, v38, v6

    .line 1044
    .line 1045
    move v2, v8

    .line 1046
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1047
    .line 1048
    .line 1049
    mul-float v3, v38, v31

    .line 1050
    .line 1051
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1052
    .line 1053
    .line 1054
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Canvas;->restore()V

    .line 1055
    .line 1056
    .line 1057
    goto/16 :goto_2

    .line 1058
    .line 1059
    :goto_3
    add-int/lit8 v11, v48, 0x1

    .line 1060
    .line 1061
    move-object/from16 v9, v45

    .line 1062
    .line 1063
    move/from16 v10, v47

    .line 1064
    .line 1065
    const/4 v6, 0x3

    .line 1066
    const/4 v7, 0x1

    .line 1067
    const/4 v8, 0x0

    .line 1068
    move-object/from16 v0, p0

    .line 1069
    .line 1070
    goto/16 :goto_0

    .line 1071
    .line 1072
    :cond_2
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Canvas;->restore()V

    .line 1073
    .line 1074
    .line 1075
    return-void

    .line 1076
    nop

    .line 1077
    :array_0
    .array-data 4
        0x0
        0x3f0ccccd    # 0.55f
        0x3f800000    # 1.0f
    .end array-data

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
    :array_1
    .array-data 4
        0x0
        0x3f0a3d71    # 0.54f
        0x3f800000    # 1.0f
    .end array-data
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
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
.end method

.method public static b(Landroid/graphics/Canvas;FFI)V
    .locals 77

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v6, 0x1

    .line 4
    const/high16 v7, 0x3f800000    # 1.0f

    .line 5
    .line 6
    move/from16 v1, p2

    .line 7
    .line 8
    invoke-static {v7, v1}, Ljava/lang/Math;->min(FF)F

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v8, 0x0

    .line 13
    invoke-static {v8, v1}, Ljava/lang/Math;->max(FF)F

    .line 14
    .line 15
    .line 16
    move-result v9

    .line 17
    const v1, 0x3cd4fdf4    # 0.026f

    .line 18
    .line 19
    .line 20
    mul-float v1, v1, p1

    .line 21
    .line 22
    const/high16 v2, 0x3fc00000    # 1.5f

    .line 23
    .line 24
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 25
    .line 26
    .line 27
    move-result v11

    .line 28
    const/high16 v1, 0x40000000    # 2.0f

    .line 29
    .line 30
    mul-float v1, v1, v11

    .line 31
    .line 32
    sub-float v1, p1, v1

    .line 33
    .line 34
    invoke-static {v7, v1}, Ljava/lang/Math;->max(FF)F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/high16 v17, 0x3f000000    # 0.5f

    .line 39
    .line 40
    mul-float v2, p1, v17

    .line 41
    .line 42
    mul-float v2, v2, v9

    .line 43
    .line 44
    sub-float/2addr v2, v11

    .line 45
    invoke-static {v8, v2}, Ljava/lang/Math;->max(FF)F

    .line 46
    .line 47
    .line 48
    move-result v2

    .line 49
    new-instance v10, Landroid/graphics/Path;

    .line 50
    .line 51
    invoke-direct {v10}, Landroid/graphics/Path;-><init>()V

    .line 52
    .line 53
    .line 54
    cmpg-float v3, v2, v17

    .line 55
    .line 56
    if-gtz v3, :cond_0

    .line 57
    .line 58
    sub-float v13, p1, v11

    .line 59
    .line 60
    sget-object v15, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 61
    .line 62
    move v12, v11

    .line 63
    move v14, v13

    .line 64
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 65
    .line 66
    .line 67
    move v15, v2

    .line 68
    goto :goto_0

    .line 69
    :cond_0
    sub-float v13, p1, v11

    .line 70
    .line 71
    move v12, v11

    .line 72
    move v14, v13

    .line 73
    move/from16 v16, v2

    .line 74
    .line 75
    move v15, v2

    .line 76
    invoke-static/range {v10 .. v16}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 77
    .line 78
    .line 79
    :goto_0
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0, v10}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 83
    .line 84
    .line 85
    new-instance v4, Landroid/graphics/Paint;

    .line 86
    .line 87
    invoke-direct {v4, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 88
    .line 89
    .line 90
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 91
    .line 92
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 93
    .line 94
    .line 95
    sget-object v2, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 96
    .line 97
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 98
    .line 99
    .line 100
    const v2, -0x21000001

    .line 101
    .line 102
    .line 103
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 104
    .line 105
    .line 106
    new-instance v5, Landroid/graphics/Paint;

    .line 107
    .line 108
    invoke-direct {v5, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 109
    .line 110
    .line 111
    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 112
    .line 113
    invoke-virtual {v5, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 114
    .line 115
    .line 116
    const v2, -0x2d000001

    .line 117
    .line 118
    .line 119
    invoke-virtual {v5, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 120
    .line 121
    .line 122
    sget-object v2, Lw3/G;->i:[[[F

    .line 123
    .line 124
    array-length v3, v2

    .line 125
    sub-int/2addr v3, v6

    .line 126
    move/from16 v10, p3

    .line 127
    .line 128
    invoke-static {v3, v10}, Ljava/lang/Math;->min(II)I

    .line 129
    .line 130
    .line 131
    move-result v3

    .line 132
    const/4 v10, 0x0

    .line 133
    invoke-static {v10, v3}, Ljava/lang/Math;->max(II)I

    .line 134
    .line 135
    .line 136
    move-result v3

    .line 137
    aget-object v12, v2, v3

    .line 138
    .line 139
    array-length v13, v12

    .line 140
    const/4 v14, 0x0

    .line 141
    :goto_1
    const v2, 0x3fe66666    # 1.8f

    .line 142
    .line 143
    .line 144
    const v16, 0x3f3851ec    # 0.72f

    .line 145
    .line 146
    .line 147
    const v3, 0x3f2e147b    # 0.68f

    .line 148
    .line 149
    .line 150
    if-ge v14, v13, :cond_3

    .line 151
    .line 152
    aget-object v18, v12, v14

    .line 153
    .line 154
    aget v19, v18, v10

    .line 155
    .line 156
    const v20, 0x3eb851ec    # 0.36f

    .line 157
    .line 158
    .line 159
    cmpl-float v20, v19, v20

    .line 160
    .line 161
    if-lez v20, :cond_1

    .line 162
    .line 163
    aget v20, v18, v6

    .line 164
    .line 165
    const v21, 0x3f147ae1    # 0.58f

    .line 166
    .line 167
    .line 168
    cmpg-float v20, v20, v21

    .line 169
    .line 170
    if-gez v20, :cond_1

    .line 171
    .line 172
    :goto_2
    move v10, v1

    .line 173
    goto :goto_3

    .line 174
    :cond_1
    cmpl-float v3, v19, v3

    .line 175
    .line 176
    if-lez v3, :cond_2

    .line 177
    .line 178
    aget v3, v18, v6

    .line 179
    .line 180
    cmpl-float v3, v3, v16

    .line 181
    .line 182
    if-lez v3, :cond_2

    .line 183
    .line 184
    goto :goto_2

    .line 185
    :cond_2
    mul-float v19, v19, v1

    .line 186
    .line 187
    add-float v19, v19, v11

    .line 188
    .line 189
    aget v3, v18, v6

    .line 190
    .line 191
    mul-float v3, v3, v1

    .line 192
    .line 193
    add-float/2addr v3, v11

    .line 194
    const/16 v16, 0x2

    .line 195
    .line 196
    aget v16, v18, v16

    .line 197
    .line 198
    mul-float v10, v16, v1

    .line 199
    .line 200
    invoke-static {v2, v10}, Ljava/lang/Math;->max(FF)F

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    move v10, v3

    .line 205
    move v3, v2

    .line 206
    move v2, v10

    .line 207
    move v10, v1

    .line 208
    move/from16 v1, v19

    .line 209
    .line 210
    invoke-static/range {v0 .. v5}, Lw3/G;->p(Landroid/graphics/Canvas;FFFLandroid/graphics/Paint;Landroid/graphics/Paint;)V

    .line 211
    .line 212
    .line 213
    :goto_3
    add-int/2addr v14, v6

    .line 214
    move v1, v10

    .line 215
    const/4 v10, 0x0

    .line 216
    goto :goto_1

    .line 217
    :cond_3
    move v10, v1

    .line 218
    sub-float v12, p1, v11

    .line 219
    .line 220
    const/high16 v13, 0x3e800000    # 0.25f

    .line 221
    .line 222
    mul-float v1, v15, v13

    .line 223
    .line 224
    sub-float v1, v12, v1

    .line 225
    .line 226
    const v4, 0x3dbc6a7f    # 0.092f

    .line 227
    .line 228
    .line 229
    mul-float v4, v4, v10

    .line 230
    .line 231
    sub-float v14, v1, v4

    .line 232
    .line 233
    const v15, 0x3db43958    # 0.088f

    .line 234
    .line 235
    .line 236
    mul-float v4, v10, v15

    .line 237
    .line 238
    sub-float v18, v1, v4

    .line 239
    .line 240
    const v1, 0x3e0a3d71    # 0.135f

    .line 241
    .line 242
    .line 243
    mul-float v1, v1, v10

    .line 244
    .line 245
    new-instance v5, Landroid/graphics/Paint;

    .line 246
    .line 247
    invoke-direct {v5, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 248
    .line 249
    .line 250
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 251
    .line 252
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 253
    .line 254
    .line 255
    const/high16 v2, 0x3c000000    # 0.0078125f

    .line 256
    .line 257
    invoke-virtual {v5, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 261
    .line 262
    .line 263
    const v2, 0x3c656042    # 0.014f

    .line 264
    .line 265
    .line 266
    mul-float v2, v2, v10

    .line 267
    .line 268
    const/high16 p3, 0x3e800000    # 0.25f

    .line 269
    .line 270
    const v13, 0x3f4ccccd    # 0.8f

    .line 271
    .line 272
    .line 273
    invoke-static {v13, v2}, Ljava/lang/Math;->max(FF)F

    .line 274
    .line 275
    .line 276
    move-result v2

    .line 277
    invoke-virtual {v0, v8, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 278
    .line 279
    .line 280
    const v2, 0x3d9374bc    # 0.072f

    .line 281
    .line 282
    .line 283
    mul-float v19, v10, v2

    .line 284
    .line 285
    sub-float v19, v14, v19

    .line 286
    .line 287
    const v20, 0x3cb43958    # 0.022f

    .line 288
    .line 289
    .line 290
    mul-float v21, v10, v20

    .line 291
    .line 292
    add-float v21, v21, v18

    .line 293
    .line 294
    move-object/from16 v22, v4

    .line 295
    .line 296
    const/high16 v4, -0x3ea00000    # -14.0f

    .line 297
    .line 298
    move v3, v1

    .line 299
    move/from16 v1, v19

    .line 300
    .line 301
    move/from16 v2, v21

    .line 302
    .line 303
    move-object/from16 v15, v22

    .line 304
    .line 305
    const p2, 0x3db43958    # 0.088f

    .line 306
    .line 307
    .line 308
    const v13, 0x3fe66666    # 1.8f

    .line 309
    .line 310
    .line 311
    const v23, 0x3f4ccccd    # 0.8f

    .line 312
    .line 313
    .line 314
    invoke-static/range {v0 .. v5}, Lw3/G;->j(Landroid/graphics/Canvas;FFFFLandroid/graphics/Paint;)V

    .line 315
    .line 316
    .line 317
    move/from16 v21, v1

    .line 318
    .line 319
    move/from16 v22, v2

    .line 320
    .line 321
    const v0, 0x3ce56042    # 0.028f

    .line 322
    .line 323
    .line 324
    mul-float v1, v10, v0

    .line 325
    .line 326
    add-float/2addr v1, v14

    .line 327
    const v0, 0x3d8f5c29    # 0.07f

    .line 328
    .line 329
    .line 330
    mul-float v0, v0, v10

    .line 331
    .line 332
    sub-float v2, v18, v0

    .line 333
    .line 334
    const/high16 v4, 0x42980000    # 76.0f

    .line 335
    .line 336
    move-object/from16 v0, p0

    .line 337
    .line 338
    invoke-static/range {v0 .. v5}, Lw3/G;->j(Landroid/graphics/Canvas;FFFFLandroid/graphics/Paint;)V

    .line 339
    .line 340
    .line 341
    move/from16 v25, v1

    .line 342
    .line 343
    move/from16 v26, v2

    .line 344
    .line 345
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Canvas;->restore()V

    .line 346
    .line 347
    .line 348
    new-instance v5, Landroid/graphics/Paint;

    .line 349
    .line 350
    invoke-direct {v5, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v5, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 354
    .line 355
    .line 356
    new-instance v27, Landroid/graphics/LinearGradient;

    .line 357
    .line 358
    sub-float v28, v14, v3

    .line 359
    .line 360
    sub-float v29, v18, v3

    .line 361
    .line 362
    const v0, 0x3f19999a    # 0.6f

    .line 363
    .line 364
    .line 365
    mul-float v1, v3, v0

    .line 366
    .line 367
    add-float v30, v14, v1

    .line 368
    .line 369
    add-float v31, v18, v1

    .line 370
    .line 371
    const v1, -0xcc5ca3

    .line 372
    .line 373
    .line 374
    const v2, -0xea9cca

    .line 375
    .line 376
    .line 377
    filled-new-array {v1, v2}, [I

    .line 378
    .line 379
    .line 380
    move-result-object v32

    .line 381
    sget-object v34, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 382
    .line 383
    const/16 v33, 0x0

    .line 384
    .line 385
    invoke-direct/range {v27 .. v34}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 386
    .line 387
    .line 388
    move-object/from16 v1, v27

    .line 389
    .line 390
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 391
    .line 392
    .line 393
    const/high16 v4, -0x3ea00000    # -14.0f

    .line 394
    .line 395
    move-object/from16 v0, p0

    .line 396
    .line 397
    move/from16 v1, v21

    .line 398
    .line 399
    move/from16 v2, v22

    .line 400
    .line 401
    invoke-static/range {v0 .. v5}, Lw3/G;->j(Landroid/graphics/Canvas;FFFFLandroid/graphics/Paint;)V

    .line 402
    .line 403
    .line 404
    const/high16 v4, 0x42980000    # 76.0f

    .line 405
    .line 406
    move/from16 v1, v25

    .line 407
    .line 408
    move/from16 v2, v26

    .line 409
    .line 410
    invoke-static/range {v0 .. v5}, Lw3/G;->j(Landroid/graphics/Canvas;FFFFLandroid/graphics/Paint;)V

    .line 411
    .line 412
    .line 413
    new-instance v1, Landroid/graphics/Paint;

    .line 414
    .line 415
    invoke-direct {v1, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 416
    .line 417
    .line 418
    invoke-virtual {v1, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 419
    .line 420
    .line 421
    const v2, 0x3d1374bc    # 0.036f

    .line 422
    .line 423
    .line 424
    mul-float v2, v2, v10

    .line 425
    .line 426
    invoke-static {v13, v2}, Ljava/lang/Math;->max(FF)F

    .line 427
    .line 428
    .line 429
    move-result v2

    .line 430
    const v3, 0x3f47ae14    # 0.78f

    .line 431
    .line 432
    .line 433
    mul-float v4, v2, v3

    .line 434
    .line 435
    sub-float v4, v14, v4

    .line 436
    .line 437
    const v5, 0x3eae147b    # 0.34f

    .line 438
    .line 439
    .line 440
    mul-float v5, v5, v2

    .line 441
    .line 442
    add-float v5, v5, v18

    .line 443
    .line 444
    mul-float v16, v16, v2

    .line 445
    .line 446
    add-float v13, v16, v14

    .line 447
    .line 448
    const v16, 0x3ed70a3d    # 0.42f

    .line 449
    .line 450
    .line 451
    mul-float v21, v2, v16

    .line 452
    .line 453
    add-float v6, v21, v18

    .line 454
    .line 455
    const v21, 0x3ca3d70a    # 0.02f

    .line 456
    .line 457
    .line 458
    mul-float v21, v21, v2

    .line 459
    .line 460
    add-float v14, v21, v14

    .line 461
    .line 462
    const v21, 0x3f051eb8    # 0.52f

    .line 463
    .line 464
    .line 465
    mul-float v21, v21, v2

    .line 466
    .line 467
    sub-float v3, v18, v21

    .line 468
    .line 469
    const/high16 v8, 0x40000000    # 2.0f

    .line 470
    .line 471
    invoke-virtual {v1, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 472
    .line 473
    .line 474
    mul-float v8, v2, p3

    .line 475
    .line 476
    const/high16 v21, 0x3f800000    # 1.0f

    .line 477
    .line 478
    add-float v7, v5, v8

    .line 479
    .line 480
    invoke-virtual {v0, v4, v7, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 481
    .line 482
    .line 483
    add-float v7, v6, v8

    .line 484
    .line 485
    invoke-virtual {v0, v13, v7, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 486
    .line 487
    .line 488
    add-float/2addr v8, v3

    .line 489
    invoke-virtual {v0, v14, v8, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 490
    .line 491
    .line 492
    const v7, -0x1fe4dc

    .line 493
    .line 494
    .line 495
    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 496
    .line 497
    .line 498
    invoke-virtual {v0, v4, v5, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 499
    .line 500
    .line 501
    invoke-virtual {v0, v13, v6, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 502
    .line 503
    .line 504
    invoke-virtual {v0, v14, v3, v2, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 505
    .line 506
    .line 507
    const v7, -0x37000001

    .line 508
    .line 509
    .line 510
    invoke-virtual {v1, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 511
    .line 512
    .line 513
    const v7, 0x3e99999a    # 0.3f

    .line 514
    .line 515
    .line 516
    mul-float v7, v7, v2

    .line 517
    .line 518
    const v8, 0x3f333333    # 0.7f

    .line 519
    .line 520
    .line 521
    invoke-static {v8, v7}, Ljava/lang/Math;->max(FF)F

    .line 522
    .line 523
    .line 524
    move-result v7

    .line 525
    const v8, 0x3e8f5c29    # 0.28f

    .line 526
    .line 527
    .line 528
    mul-float v2, v2, v8

    .line 529
    .line 530
    sub-float/2addr v4, v2

    .line 531
    sub-float/2addr v5, v2

    .line 532
    invoke-virtual {v0, v4, v5, v7, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 533
    .line 534
    .line 535
    sub-float/2addr v13, v2

    .line 536
    sub-float/2addr v6, v2

    .line 537
    invoke-virtual {v0, v13, v6, v7, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 538
    .line 539
    .line 540
    sub-float/2addr v14, v2

    .line 541
    sub-float/2addr v3, v2

    .line 542
    invoke-virtual {v0, v14, v3, v7, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 543
    .line 544
    .line 545
    sub-float v7, v21, v9

    .line 546
    .line 547
    const/high16 v1, 0x3f800000    # 1.0f

    .line 548
    .line 549
    invoke-static {v1, v7}, Ljava/lang/Math;->min(FF)F

    .line 550
    .line 551
    .line 552
    move-result v1

    .line 553
    const/4 v2, 0x0

    .line 554
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 555
    .line 556
    .line 557
    move-result v1

    .line 558
    mul-float v9, v9, v9

    .line 559
    .line 560
    const v2, 0x3dc28f5c    # 0.095f

    .line 561
    .line 562
    .line 563
    mul-float v2, v2, v9

    .line 564
    .line 565
    const v3, 0x3e0f5c29    # 0.14f

    .line 566
    .line 567
    .line 568
    const v4, 0x3f47ae14    # 0.78f

    .line 569
    .line 570
    .line 571
    invoke-static {v9, v3, v4, v10}, Lk0/a;->j(FFFF)F

    .line 572
    .line 573
    .line 574
    move-result v5

    .line 575
    const v4, 0x3de147ae    # 0.11f

    .line 576
    .line 577
    .line 578
    const v6, 0x3f2e147b    # 0.68f

    .line 579
    .line 580
    .line 581
    invoke-static {v9, v4, v6, v10}, Lk0/a;->j(FFFF)F

    .line 582
    .line 583
    .line 584
    move-result v4

    .line 585
    const v6, 0x3f67ae14    # 0.905f

    .line 586
    .line 587
    .line 588
    mul-float v6, v6, v5

    .line 589
    .line 590
    sub-float/2addr v12, v6

    .line 591
    mul-float v6, v10, v2

    .line 592
    .line 593
    sub-float/2addr v12, v6

    .line 594
    const v6, 0x3d03126f    # 0.032f

    .line 595
    .line 596
    .line 597
    mul-float v7, v4, v6

    .line 598
    .line 599
    sub-float/2addr v11, v7

    .line 600
    const v7, 0x3f19999a    # 0.6f

    .line 601
    .line 602
    .line 603
    mul-float v2, v2, v7

    .line 604
    .line 605
    mul-float v2, v2, v10

    .line 606
    .line 607
    add-float/2addr v2, v11

    .line 608
    const v8, 0x3d23d70a    # 0.04f

    .line 609
    .line 610
    .line 611
    mul-float v1, v1, v8

    .line 612
    .line 613
    new-instance v8, Landroid/graphics/Path;

    .line 614
    .line 615
    invoke-direct {v8}, Landroid/graphics/Path;-><init>()V

    .line 616
    .line 617
    .line 618
    const v9, 0x3e91eb85    # 0.285f

    .line 619
    .line 620
    .line 621
    mul-float v10, v5, v9

    .line 622
    .line 623
    add-float/2addr v10, v12

    .line 624
    const v11, 0x3e90624e    # 0.282f

    .line 625
    .line 626
    .line 627
    mul-float v11, v11, v4

    .line 628
    .line 629
    add-float/2addr v11, v2

    .line 630
    invoke-virtual {v8, v10, v11}, Landroid/graphics/Path;->moveTo(FF)V

    .line 631
    .line 632
    .line 633
    const v13, 0x3ec39581    # 0.382f

    .line 634
    .line 635
    .line 636
    mul-float v13, v13, v5

    .line 637
    .line 638
    add-float v27, v13, v12

    .line 639
    .line 640
    mul-float v13, v1, v17

    .line 641
    .line 642
    invoke-static {v3, v13, v4, v2}, Lw3/a0;->a(FFFF)F

    .line 643
    .line 644
    .line 645
    move-result v28

    .line 646
    const v3, 0x3f0fdf3b    # 0.562f

    .line 647
    .line 648
    .line 649
    mul-float v14, v5, v3

    .line 650
    .line 651
    add-float v29, v14, v12

    .line 652
    .line 653
    const v14, 0x3d7df3b6    # 0.062f

    .line 654
    .line 655
    .line 656
    invoke-static {v14, v1, v4, v2}, Lw3/a0;->a(FFFF)F

    .line 657
    .line 658
    .line 659
    move-result v30

    .line 660
    const v14, 0x3f2c0831    # 0.672f

    .line 661
    .line 662
    .line 663
    mul-float v14, v14, v5

    .line 664
    .line 665
    add-float v31, v14, v12

    .line 666
    .line 667
    const v14, 0x3d872b02    # 0.066f

    .line 668
    .line 669
    .line 670
    invoke-static {v14, v1, v4, v2}, Lw3/a0;->a(FFFF)F

    .line 671
    .line 672
    .line 673
    move-result v32

    .line 674
    move-object/from16 v26, v8

    .line 675
    .line 676
    invoke-virtual/range {v26 .. v32}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 677
    .line 678
    .line 679
    const v8, 0x3f483127    # 0.782f

    .line 680
    .line 681
    .line 682
    mul-float v8, v8, v5

    .line 683
    .line 684
    add-float v30, v8, v12

    .line 685
    .line 686
    const v8, 0x3d9374bc    # 0.072f

    .line 687
    .line 688
    .line 689
    invoke-static {v8, v13, v4, v2}, Lw3/a0;->a(FFFF)F

    .line 690
    .line 691
    .line 692
    move-result v28

    .line 693
    const v8, 0x3f645a1d    # 0.892f

    .line 694
    .line 695
    .line 696
    mul-float v8, v8, v5

    .line 697
    .line 698
    add-float v29, v8, v12

    .line 699
    .line 700
    const v8, 0x3e428f5c    # 0.19f

    .line 701
    .line 702
    .line 703
    mul-float v8, v8, v4

    .line 704
    .line 705
    add-float/2addr v8, v2

    .line 706
    const v13, 0x3f6353f8    # 0.888f

    .line 707
    .line 708
    .line 709
    mul-float v13, v13, v5

    .line 710
    .line 711
    add-float v31, v13, v12

    .line 712
    .line 713
    const v13, 0x3eaf1aa0    # 0.342f

    .line 714
    .line 715
    .line 716
    mul-float v14, v4, v13

    .line 717
    .line 718
    add-float v32, v14, v2

    .line 719
    .line 720
    move/from16 v27, v30

    .line 721
    .line 722
    move/from16 v30, v8

    .line 723
    .line 724
    invoke-virtual/range {v26 .. v32}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 725
    .line 726
    .line 727
    move/from16 v8, v27

    .line 728
    .line 729
    move/from16 v14, v32

    .line 730
    .line 731
    const v18, 0x3f6147ae    # 0.88f

    .line 732
    .line 733
    .line 734
    mul-float v18, v18, v5

    .line 735
    .line 736
    add-float v27, v18, v12

    .line 737
    .line 738
    const v18, 0x3ee8f5c3    # 0.455f

    .line 739
    .line 740
    .line 741
    mul-float v19, v4, v18

    .line 742
    .line 743
    add-float v28, v19, v2

    .line 744
    .line 745
    const v19, 0x3f56872b    # 0.838f

    .line 746
    .line 747
    .line 748
    mul-float v19, v19, v5

    .line 749
    .line 750
    add-float v29, v19, v12

    .line 751
    .line 752
    const v19, 0x3f0ac083    # 0.542f

    .line 753
    .line 754
    .line 755
    mul-float v21, v4, v19

    .line 756
    .line 757
    add-float v30, v21, v2

    .line 758
    .line 759
    const v21, 0x3f2b020c    # 0.668f

    .line 760
    .line 761
    .line 762
    mul-float v21, v21, v4

    .line 763
    .line 764
    add-float v32, v21, v2

    .line 765
    .line 766
    move/from16 v31, v29

    .line 767
    .line 768
    invoke-virtual/range {v26 .. v32}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 769
    .line 770
    .line 771
    move/from16 v39, v30

    .line 772
    .line 773
    move/from16 v21, v32

    .line 774
    .line 775
    const v24, 0x3f3eb852    # 0.745f

    .line 776
    .line 777
    .line 778
    mul-float v24, v24, v4

    .line 779
    .line 780
    add-float v28, v24, v2

    .line 781
    .line 782
    const v24, 0x3f581062    # 0.844f

    .line 783
    .line 784
    .line 785
    mul-float v24, v24, v5

    .line 786
    .line 787
    add-float v24, v24, v12

    .line 788
    .line 789
    mul-float v27, v4, v23

    .line 790
    .line 791
    add-float v30, v27, v2

    .line 792
    .line 793
    const v27, 0x3f50e560    # 0.816f

    .line 794
    .line 795
    .line 796
    mul-float v27, v27, v5

    .line 797
    .line 798
    add-float v31, v27, v12

    .line 799
    .line 800
    const v27, 0x3f4e147b    # 0.805f

    .line 801
    .line 802
    .line 803
    mul-float v27, v27, v4

    .line 804
    .line 805
    add-float v32, v27, v2

    .line 806
    .line 807
    move/from16 v27, v29

    .line 808
    .line 809
    move/from16 v29, v24

    .line 810
    .line 811
    invoke-virtual/range {v26 .. v32}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 812
    .line 813
    .line 814
    move/from16 v24, v27

    .line 815
    .line 816
    move/from16 v28, v32

    .line 817
    .line 818
    const v27, 0x3f4a3d71    # 0.79f

    .line 819
    .line 820
    .line 821
    mul-float v27, v27, v5

    .line 822
    .line 823
    add-float v45, v27, v12

    .line 824
    .line 825
    const v27, 0x3f4ac083    # 0.792f

    .line 826
    .line 827
    .line 828
    mul-float v27, v27, v5

    .line 829
    .line 830
    add-float v29, v27, v12

    .line 831
    .line 832
    const v27, 0x3f408312    # 0.752f

    .line 833
    .line 834
    .line 835
    mul-float v27, v27, v4

    .line 836
    .line 837
    add-float v30, v27, v2

    .line 838
    .line 839
    const v27, 0x3f49ba5e    # 0.788f

    .line 840
    .line 841
    .line 842
    mul-float v27, v27, v5

    .line 843
    .line 844
    add-float v31, v27, v12

    .line 845
    .line 846
    const v27, 0x3f2d9168    # 0.678f

    .line 847
    .line 848
    .line 849
    mul-float v27, v27, v4

    .line 850
    .line 851
    add-float v32, v27, v2

    .line 852
    .line 853
    move/from16 v27, v45

    .line 854
    .line 855
    invoke-virtual/range {v26 .. v32}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 856
    .line 857
    .line 858
    move/from16 v50, v32

    .line 859
    .line 860
    const v27, 0x3f48b439    # 0.784f

    .line 861
    .line 862
    .line 863
    mul-float v27, v27, v5

    .line 864
    .line 865
    add-float v27, v27, v12

    .line 866
    .line 867
    const v53, 0x3f1a1cac    # 0.602f

    .line 868
    .line 869
    .line 870
    mul-float v28, v4, v53

    .line 871
    .line 872
    add-float v28, v28, v2

    .line 873
    .line 874
    const v29, 0x3f46a7f0    # 0.776f

    .line 875
    .line 876
    .line 877
    mul-float v29, v29, v5

    .line 878
    .line 879
    add-float v29, v29, v12

    .line 880
    .line 881
    const v54, 0x3f0ccccd    # 0.55f

    .line 882
    .line 883
    .line 884
    mul-float v30, v4, v54

    .line 885
    .line 886
    add-float v30, v30, v2

    .line 887
    .line 888
    const v31, 0x3f3ef9db    # 0.746f

    .line 889
    .line 890
    .line 891
    mul-float v31, v31, v5

    .line 892
    .line 893
    add-float v31, v31, v12

    .line 894
    .line 895
    const v32, 0x3f028f5c    # 0.51f

    .line 896
    .line 897
    .line 898
    mul-float v32, v32, v4

    .line 899
    .line 900
    add-float v61, v32, v2

    .line 901
    .line 902
    move/from16 v32, v61

    .line 903
    .line 904
    invoke-virtual/range {v26 .. v32}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 905
    .line 906
    .line 907
    const v27, 0x3f25e354    # 0.648f

    .line 908
    .line 909
    .line 910
    mul-float v27, v27, v5

    .line 911
    .line 912
    add-float v27, v27, v12

    .line 913
    .line 914
    const v28, 0x3ecf5c29    # 0.405f

    .line 915
    .line 916
    .line 917
    mul-float v28, v28, v4

    .line 918
    .line 919
    add-float v28, v28, v2

    .line 920
    .line 921
    mul-float v18, v18, v5

    .line 922
    .line 923
    add-float v29, v18, v12

    .line 924
    .line 925
    const v18, 0x3e9db22d    # 0.308f

    .line 926
    .line 927
    .line 928
    mul-float v18, v18, v4

    .line 929
    .line 930
    add-float v30, v18, v2

    .line 931
    .line 932
    move/from16 v31, v10

    .line 933
    .line 934
    move/from16 v32, v11

    .line 935
    .line 936
    invoke-virtual/range {v26 .. v32}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 937
    .line 938
    .line 939
    move-object/from16 v10, v26

    .line 940
    .line 941
    move/from16 v11, v31

    .line 942
    .line 943
    invoke-virtual {v10}, Landroid/graphics/Path;->close()V

    .line 944
    .line 945
    .line 946
    const p3, 0x3f0fdf3b    # 0.562f

    .line 947
    .line 948
    .line 949
    new-instance v3, Landroid/graphics/Path;

    .line 950
    .line 951
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 952
    .line 953
    .line 954
    const v18, 0x3e8c49ba    # 0.274f

    .line 955
    .line 956
    .line 957
    mul-float v18, v18, v4

    .line 958
    .line 959
    const v26, 0x3d03126f    # 0.032f

    .line 960
    .line 961
    .line 962
    add-float v6, v18, v2

    .line 963
    .line 964
    invoke-virtual {v3, v11, v6}, Landroid/graphics/Path;->moveTo(FF)V

    .line 965
    .line 966
    .line 967
    const v18, 0x3e23d70a    # 0.16f

    .line 968
    .line 969
    .line 970
    mul-float v27, v5, v18

    .line 971
    .line 972
    add-float v63, v27, v12

    .line 973
    .line 974
    const v27, 0x3e8d4fdf    # 0.276f

    .line 975
    .line 976
    .line 977
    mul-float v27, v27, v4

    .line 978
    .line 979
    add-float v64, v27, v2

    .line 980
    .line 981
    mul-float v26, v26, v5

    .line 982
    .line 983
    add-float v65, v26, v12

    .line 984
    .line 985
    const v26, 0x3ec6a7f0    # 0.388f

    .line 986
    .line 987
    .line 988
    mul-float v26, v26, v4

    .line 989
    .line 990
    add-float v66, v26, v2

    .line 991
    .line 992
    const v26, 0x3d1ba5e3    # 0.038f

    .line 993
    .line 994
    .line 995
    mul-float v26, v26, v5

    .line 996
    .line 997
    add-float v67, v26, v12

    .line 998
    .line 999
    const v26, 0x3efd70a4    # 0.495f

    .line 1000
    .line 1001
    .line 1002
    mul-float v26, v26, v4

    .line 1003
    .line 1004
    add-float v68, v26, v2

    .line 1005
    .line 1006
    move-object/from16 v62, v3

    .line 1007
    .line 1008
    invoke-virtual/range {v62 .. v68}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1009
    .line 1010
    .line 1011
    move/from16 v3, v66

    .line 1012
    .line 1013
    const v26, 0x3d343958    # 0.044f

    .line 1014
    .line 1015
    .line 1016
    mul-float v26, v26, v5

    .line 1017
    .line 1018
    add-float v36, v26, v12

    .line 1019
    .line 1020
    const v26, 0x3f0e5604    # 0.556f

    .line 1021
    .line 1022
    .line 1023
    mul-float v26, v26, v4

    .line 1024
    .line 1025
    add-float v37, v26, v2

    .line 1026
    .line 1027
    const v26, 0x3df1a9fc    # 0.118f

    .line 1028
    .line 1029
    .line 1030
    mul-float v26, v26, v5

    .line 1031
    .line 1032
    add-float v38, v26, v12

    .line 1033
    .line 1034
    const v26, 0x3f0a3d71    # 0.54f

    .line 1035
    .line 1036
    .line 1037
    mul-float v26, v26, v4

    .line 1038
    .line 1039
    add-float v26, v26, v2

    .line 1040
    .line 1041
    const v27, 0x3e3851ec    # 0.18f

    .line 1042
    .line 1043
    .line 1044
    mul-float v27, v27, v5

    .line 1045
    .line 1046
    add-float v40, v27, v12

    .line 1047
    .line 1048
    move/from16 v41, v39

    .line 1049
    .line 1050
    move-object/from16 v35, v62

    .line 1051
    .line 1052
    move/from16 v39, v26

    .line 1053
    .line 1054
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1055
    .line 1056
    .line 1057
    move/from16 v69, v41

    .line 1058
    .line 1059
    const v26, 0x3eb43958    # 0.352f

    .line 1060
    .line 1061
    .line 1062
    mul-float v26, v26, v5

    .line 1063
    .line 1064
    add-float v47, v26, v12

    .line 1065
    .line 1066
    mul-float v26, v4, p3

    .line 1067
    .line 1068
    add-float v48, v26, v2

    .line 1069
    .line 1070
    const v26, 0x3f0b851f    # 0.545f

    .line 1071
    .line 1072
    .line 1073
    mul-float v26, v26, v5

    .line 1074
    .line 1075
    add-float v49, v26, v12

    .line 1076
    .line 1077
    const v26, 0x3f1b22d1    # 0.606f

    .line 1078
    .line 1079
    .line 1080
    mul-float v26, v26, v5

    .line 1081
    .line 1082
    add-float v51, v26, v12

    .line 1083
    .line 1084
    const v26, 0x3f4c49ba    # 0.798f

    .line 1085
    .line 1086
    .line 1087
    mul-float v26, v26, v4

    .line 1088
    .line 1089
    add-float v52, v26, v2

    .line 1090
    .line 1091
    move-object/from16 v46, v62

    .line 1092
    .line 1093
    invoke-virtual/range {v46 .. v52}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1094
    .line 1095
    .line 1096
    const v26, 0x3f1f3b64    # 0.622f

    .line 1097
    .line 1098
    .line 1099
    mul-float v26, v26, v5

    .line 1100
    .line 1101
    add-float v63, v26, v12

    .line 1102
    .line 1103
    const v26, 0x3f570a3d    # 0.84f

    .line 1104
    .line 1105
    .line 1106
    mul-float v26, v26, v4

    .line 1107
    .line 1108
    add-float v64, v26, v2

    .line 1109
    .line 1110
    const v26, 0x3f2147ae    # 0.63f

    .line 1111
    .line 1112
    .line 1113
    mul-float v26, v26, v5

    .line 1114
    .line 1115
    add-float v65, v26, v12

    .line 1116
    .line 1117
    const v26, 0x3f604189    # 0.876f

    .line 1118
    .line 1119
    .line 1120
    mul-float v26, v26, v4

    .line 1121
    .line 1122
    add-float v66, v26, v2

    .line 1123
    .line 1124
    const v26, 0x3f2c8b44    # 0.674f

    .line 1125
    .line 1126
    .line 1127
    mul-float v26, v26, v5

    .line 1128
    .line 1129
    add-float v67, v26, v12

    .line 1130
    .line 1131
    const v26, 0x3f5f3b64    # 0.872f

    .line 1132
    .line 1133
    .line 1134
    mul-float v26, v26, v4

    .line 1135
    .line 1136
    add-float v68, v26, v2

    .line 1137
    .line 1138
    invoke-virtual/range {v62 .. v68}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1139
    .line 1140
    .line 1141
    const v48, 0x3f3df3b6    # 0.742f

    .line 1142
    .line 1143
    .line 1144
    mul-float v26, v5, v48

    .line 1145
    .line 1146
    add-float v67, v26, v12

    .line 1147
    .line 1148
    const v26, 0x3f5cac08    # 0.862f

    .line 1149
    .line 1150
    .line 1151
    mul-float v26, v26, v4

    .line 1152
    .line 1153
    add-float v42, v26, v2

    .line 1154
    .line 1155
    const v26, 0x3f4bc6a8    # 0.796f

    .line 1156
    .line 1157
    .line 1158
    mul-float v26, v26, v5

    .line 1159
    .line 1160
    add-float v43, v26, v12

    .line 1161
    .line 1162
    const v49, 0x3f3a5e35    # 0.728f

    .line 1163
    .line 1164
    .line 1165
    mul-float v26, v4, v49

    .line 1166
    .line 1167
    add-float v44, v26, v2

    .line 1168
    .line 1169
    const v26, 0x3f1fbe77    # 0.624f

    .line 1170
    .line 1171
    .line 1172
    mul-float v26, v26, v4

    .line 1173
    .line 1174
    add-float v46, v26, v2

    .line 1175
    .line 1176
    move-object/from16 v40, v62

    .line 1177
    .line 1178
    move/from16 v41, v67

    .line 1179
    .line 1180
    invoke-virtual/range {v40 .. v46}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1181
    .line 1182
    .line 1183
    const v26, 0x3f49374c    # 0.786f

    .line 1184
    .line 1185
    .line 1186
    mul-float v26, v26, v5

    .line 1187
    .line 1188
    add-float v63, v26, v12

    .line 1189
    .line 1190
    const v26, 0x3f11eb85    # 0.57f

    .line 1191
    .line 1192
    .line 1193
    mul-float v26, v26, v4

    .line 1194
    .line 1195
    add-float v64, v26, v2

    .line 1196
    .line 1197
    const v26, 0x3f451eb8    # 0.77f

    .line 1198
    .line 1199
    .line 1200
    mul-float v26, v26, v5

    .line 1201
    .line 1202
    add-float v32, v26, v12

    .line 1203
    .line 1204
    const v26, 0x3f083127    # 0.532f

    .line 1205
    .line 1206
    .line 1207
    mul-float v26, v26, v4

    .line 1208
    .line 1209
    add-float v66, v26, v2

    .line 1210
    .line 1211
    const v26, 0x3f008312    # 0.502f

    .line 1212
    .line 1213
    .line 1214
    mul-float v26, v26, v4

    .line 1215
    .line 1216
    add-float v68, v26, v2

    .line 1217
    .line 1218
    move/from16 v65, v32

    .line 1219
    .line 1220
    invoke-virtual/range {v62 .. v68}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1221
    .line 1222
    .line 1223
    move/from16 v42, v65

    .line 1224
    .line 1225
    const v26, 0x3f245a1d    # 0.642f

    .line 1226
    .line 1227
    .line 1228
    mul-float v26, v26, v5

    .line 1229
    .line 1230
    add-float v40, v26, v12

    .line 1231
    .line 1232
    const v26, 0x3ecac083    # 0.396f

    .line 1233
    .line 1234
    .line 1235
    mul-float v26, v26, v4

    .line 1236
    .line 1237
    add-float v28, v26, v2

    .line 1238
    .line 1239
    const v26, 0x3e978d50    # 0.296f

    .line 1240
    .line 1241
    .line 1242
    mul-float v26, v26, v4

    .line 1243
    .line 1244
    add-float v30, v26, v2

    .line 1245
    .line 1246
    move/from16 v32, v6

    .line 1247
    .line 1248
    move/from16 v27, v40

    .line 1249
    .line 1250
    move-object/from16 v26, v62

    .line 1251
    .line 1252
    invoke-virtual/range {v26 .. v32}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1253
    .line 1254
    .line 1255
    move-object/from16 v6, v26

    .line 1256
    .line 1257
    move/from16 v11, v32

    .line 1258
    .line 1259
    invoke-virtual {v6}, Landroid/graphics/Path;->close()V

    .line 1260
    .line 1261
    .line 1262
    const v26, 0x3f5374bc    # 0.826f

    .line 1263
    .line 1264
    .line 1265
    mul-float v26, v26, v5

    .line 1266
    .line 1267
    const p3, 0x3e91eb85    # 0.285f

    .line 1268
    .line 1269
    .line 1270
    add-float v9, v26, v12

    .line 1271
    .line 1272
    const v26, 0x3f578d50    # 0.842f

    .line 1273
    .line 1274
    .line 1275
    mul-float v26, v26, v4

    .line 1276
    .line 1277
    const v28, 0x3eaf1aa0    # 0.342f

    .line 1278
    .line 1279
    .line 1280
    add-float v13, v26, v2

    .line 1281
    .line 1282
    invoke-static {v5, v4}, Ljava/lang/Math;->min(FF)F

    .line 1283
    .line 1284
    .line 1285
    move-result v26

    .line 1286
    const v31, 0x3dac0831    # 0.084f

    .line 1287
    .line 1288
    .line 1289
    mul-float v7, v26, v31

    .line 1290
    .line 1291
    move/from16 v26, v1

    .line 1292
    .line 1293
    const v1, 0x40266666    # 2.6f

    .line 1294
    .line 1295
    .line 1296
    invoke-static {v1, v7}, Ljava/lang/Math;->max(FF)F

    .line 1297
    .line 1298
    .line 1299
    move-result v1

    .line 1300
    new-instance v7, Landroid/graphics/Paint;

    .line 1301
    .line 1302
    move/from16 v31, v3

    .line 1303
    .line 1304
    const/4 v3, 0x1

    .line 1305
    invoke-direct {v7, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 1306
    .line 1307
    .line 1308
    invoke-virtual {v7, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 1309
    .line 1310
    .line 1311
    const/high16 v3, 0x42000000    # 32.0f

    .line 1312
    .line 1313
    invoke-virtual {v7, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 1314
    .line 1315
    .line 1316
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 1317
    .line 1318
    .line 1319
    const v3, 0x3c03126f    # 0.008f

    .line 1320
    .line 1321
    .line 1322
    mul-float v3, v3, p1

    .line 1323
    .line 1324
    move/from16 v43, v5

    .line 1325
    .line 1326
    const v5, 0x3f19999a    # 0.6f

    .line 1327
    .line 1328
    .line 1329
    invoke-static {v5, v3}, Ljava/lang/Math;->max(FF)F

    .line 1330
    .line 1331
    .line 1332
    move-result v3

    .line 1333
    neg-float v3, v3

    .line 1334
    const v5, 0x3f99999a    # 1.2f

    .line 1335
    .line 1336
    .line 1337
    move/from16 v32, v8

    .line 1338
    .line 1339
    mul-float v8, p1, v20

    .line 1340
    .line 1341
    invoke-static {v5, v8}, Ljava/lang/Math;->max(FF)F

    .line 1342
    .line 1343
    .line 1344
    move-result v5

    .line 1345
    invoke-virtual {v0, v3, v5}, Landroid/graphics/Canvas;->translate(FF)V

    .line 1346
    .line 1347
    .line 1348
    invoke-virtual {v0, v9, v13, v1, v7}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 1349
    .line 1350
    .line 1351
    invoke-virtual {v0, v10, v7}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 1352
    .line 1353
    .line 1354
    invoke-virtual {v0, v6, v7}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 1355
    .line 1356
    .line 1357
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 1358
    .line 1359
    .line 1360
    new-instance v3, Landroid/graphics/Paint;

    .line 1361
    .line 1362
    const/4 v5, 0x1

    .line 1363
    invoke-direct {v3, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 1364
    .line 1365
    .line 1366
    invoke-virtual {v3, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 1367
    .line 1368
    .line 1369
    const v7, -0x4a4339

    .line 1370
    .line 1371
    .line 1372
    invoke-virtual {v3, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 1373
    .line 1374
    .line 1375
    invoke-virtual {v0, v9, v13, v1, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 1376
    .line 1377
    .line 1378
    new-instance v3, Landroid/graphics/Paint;

    .line 1379
    .line 1380
    invoke-direct {v3, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 1381
    .line 1382
    .line 1383
    invoke-virtual {v3, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 1384
    .line 1385
    .line 1386
    const/4 v8, -0x1

    .line 1387
    invoke-virtual {v3, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 1388
    .line 1389
    .line 1390
    mul-float v18, v18, v1

    .line 1391
    .line 1392
    sub-float v13, v13, v18

    .line 1393
    .line 1394
    const v25, 0x3f47ae14    # 0.78f

    .line 1395
    .line 1396
    .line 1397
    mul-float v1, v1, v25

    .line 1398
    .line 1399
    invoke-virtual {v0, v9, v13, v1, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 1400
    .line 1401
    .line 1402
    new-instance v1, Landroid/graphics/Paint;

    .line 1403
    .line 1404
    invoke-direct {v1, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 1405
    .line 1406
    .line 1407
    invoke-virtual {v1, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 1408
    .line 1409
    .line 1410
    new-instance v33, Landroid/graphics/LinearGradient;

    .line 1411
    .line 1412
    mul-float v5, v43, v17

    .line 1413
    .line 1414
    add-float v40, v5, v12

    .line 1415
    .line 1416
    const v3, 0x3da3d70a    # 0.08f

    .line 1417
    .line 1418
    .line 1419
    mul-float v5, v4, v3

    .line 1420
    .line 1421
    add-float v35, v5, v2

    .line 1422
    .line 1423
    const v5, 0x3f51eb85    # 0.82f

    .line 1424
    .line 1425
    .line 1426
    mul-float v5, v5, v43

    .line 1427
    .line 1428
    add-float v36, v5, v12

    .line 1429
    .line 1430
    const v25, 0x3f47ae14    # 0.78f

    .line 1431
    .line 1432
    .line 1433
    mul-float v5, v4, v25

    .line 1434
    .line 1435
    add-float v37, v5, v2

    .line 1436
    .line 1437
    const/high16 v5, -0x3c0000

    .line 1438
    .line 1439
    const/high16 v9, -0x150000

    .line 1440
    .line 1441
    const/high16 v13, -0x270000

    .line 1442
    .line 1443
    filled-new-array {v9, v13, v5}, [I

    .line 1444
    .line 1445
    .line 1446
    move-result-object v38

    .line 1447
    const/4 v5, 0x3

    .line 1448
    new-array v5, v5, [F

    .line 1449
    .line 1450
    fill-array-data v5, :array_0

    .line 1451
    .line 1452
    .line 1453
    move/from16 v39, v40

    .line 1454
    .line 1455
    move-object/from16 v40, v34

    .line 1456
    .line 1457
    move/from16 v34, v39

    .line 1458
    .line 1459
    move-object/from16 v39, v5

    .line 1460
    .line 1461
    invoke-direct/range {v33 .. v40}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 1462
    .line 1463
    .line 1464
    move-object/from16 v5, v33

    .line 1465
    .line 1466
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 1467
    .line 1468
    .line 1469
    invoke-virtual {v0, v10, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 1470
    .line 1471
    .line 1472
    new-instance v1, Landroid/graphics/Path;

    .line 1473
    .line 1474
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 1475
    .line 1476
    .line 1477
    mul-float v5, v43, v28

    .line 1478
    .line 1479
    add-float/2addr v5, v12

    .line 1480
    const v9, 0x3e828f5c    # 0.255f

    .line 1481
    .line 1482
    .line 1483
    mul-float v9, v9, v4

    .line 1484
    .line 1485
    add-float/2addr v9, v2

    .line 1486
    invoke-virtual {v1, v5, v9}, Landroid/graphics/Path;->moveTo(FF)V

    .line 1487
    .line 1488
    .line 1489
    mul-float v10, v43, v16

    .line 1490
    .line 1491
    add-float v36, v10, v12

    .line 1492
    .line 1493
    const v10, 0x3ecccccd    # 0.4f

    .line 1494
    .line 1495
    .line 1496
    mul-float v10, v10, v26

    .line 1497
    .line 1498
    const v13, 0x3e28f5c3    # 0.165f

    .line 1499
    .line 1500
    .line 1501
    invoke-static {v13, v10, v4, v2}, Lw3/a0;->a(FFFF)F

    .line 1502
    .line 1503
    .line 1504
    move-result v37

    .line 1505
    const v16, 0x3f0f5c29    # 0.56f

    .line 1506
    .line 1507
    .line 1508
    mul-float v16, v16, v43

    .line 1509
    .line 1510
    add-float v38, v16, v12

    .line 1511
    .line 1512
    const v16, 0x3dd70a3d    # 0.105f

    .line 1513
    .line 1514
    .line 1515
    mul-float v17, v26, v23

    .line 1516
    .line 1517
    sub-float v16, v16, v17

    .line 1518
    .line 1519
    mul-float v16, v16, v4

    .line 1520
    .line 1521
    add-float v39, v16, v2

    .line 1522
    .line 1523
    const v16, 0x3f370a3d    # 0.715f

    .line 1524
    .line 1525
    .line 1526
    mul-float v16, v16, v43

    .line 1527
    .line 1528
    add-float v40, v16, v12

    .line 1529
    .line 1530
    const p1, 0x3da3d70a    # 0.08f

    .line 1531
    .line 1532
    .line 1533
    const/high16 v3, 0x3e000000    # 0.125f

    .line 1534
    .line 1535
    invoke-static {v3, v10, v4, v2}, Lw3/a0;->a(FFFF)F

    .line 1536
    .line 1537
    .line 1538
    move-result v41

    .line 1539
    move-object/from16 v35, v1

    .line 1540
    .line 1541
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1542
    .line 1543
    .line 1544
    const v1, 0x3f3b645a    # 0.732f

    .line 1545
    .line 1546
    .line 1547
    mul-float v1, v1, v43

    .line 1548
    .line 1549
    add-float v36, v1, v12

    .line 1550
    .line 1551
    const v1, 0x3e21cac1    # 0.158f

    .line 1552
    .line 1553
    .line 1554
    mul-float v1, v1, v4

    .line 1555
    .line 1556
    add-float v37, v1, v2

    .line 1557
    .line 1558
    const v1, 0x3f3126e9    # 0.692f

    .line 1559
    .line 1560
    .line 1561
    mul-float v1, v1, v43

    .line 1562
    .line 1563
    add-float v38, v1, v12

    .line 1564
    .line 1565
    const v1, 0x3e25e354    # 0.162f

    .line 1566
    .line 1567
    .line 1568
    mul-float v1, v1, v4

    .line 1569
    .line 1570
    add-float v39, v1, v2

    .line 1571
    .line 1572
    const v1, 0x3e333333    # 0.175f

    .line 1573
    .line 1574
    .line 1575
    mul-float v1, v1, v4

    .line 1576
    .line 1577
    add-float v41, v1, v2

    .line 1578
    .line 1579
    move/from16 v40, v27

    .line 1580
    .line 1581
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1582
    .line 1583
    .line 1584
    const v1, 0x3f0ed917    # 0.558f

    .line 1585
    .line 1586
    .line 1587
    mul-float v1, v1, v43

    .line 1588
    .line 1589
    add-float v36, v1, v12

    .line 1590
    .line 1591
    const v1, 0x3e51eb85    # 0.205f

    .line 1592
    .line 1593
    .line 1594
    mul-float v1, v1, v4

    .line 1595
    .line 1596
    add-float v37, v1, v2

    .line 1597
    .line 1598
    mul-float v1, v43, v19

    .line 1599
    .line 1600
    add-float v38, v1, v12

    .line 1601
    .line 1602
    const v1, 0x3e9fbe77    # 0.312f

    .line 1603
    .line 1604
    .line 1605
    mul-float v3, v4, v1

    .line 1606
    .line 1607
    add-float v39, v3, v2

    .line 1608
    .line 1609
    const v3, 0x3efef9db    # 0.498f

    .line 1610
    .line 1611
    .line 1612
    mul-float v3, v3, v43

    .line 1613
    .line 1614
    add-float v40, v3, v12

    .line 1615
    .line 1616
    const v3, 0x3ea6e979    # 0.326f

    .line 1617
    .line 1618
    .line 1619
    mul-float v3, v3, v4

    .line 1620
    .line 1621
    add-float v41, v3, v2

    .line 1622
    .line 1623
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1624
    .line 1625
    .line 1626
    move/from16 v37, v39

    .line 1627
    .line 1628
    const v3, 0x3edeb852    # 0.435f

    .line 1629
    .line 1630
    .line 1631
    mul-float v3, v3, v43

    .line 1632
    .line 1633
    add-float v36, v3, v12

    .line 1634
    .line 1635
    const v3, 0x3e8e5604    # 0.278f

    .line 1636
    .line 1637
    .line 1638
    mul-float v10, v4, v3

    .line 1639
    .line 1640
    add-float v39, v10, v2

    .line 1641
    .line 1642
    move/from16 v40, v5

    .line 1643
    .line 1644
    move/from16 v41, v9

    .line 1645
    .line 1646
    move/from16 v38, v47

    .line 1647
    .line 1648
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1649
    .line 1650
    .line 1651
    move-object/from16 v5, v35

    .line 1652
    .line 1653
    move/from16 v9, v37

    .line 1654
    .line 1655
    move/from16 v10, v39

    .line 1656
    .line 1657
    invoke-virtual {v5}, Landroid/graphics/Path;->close()V

    .line 1658
    .line 1659
    .line 1660
    const v16, 0x3e9fbe77    # 0.312f

    .line 1661
    .line 1662
    .line 1663
    new-instance v1, Landroid/graphics/Paint;

    .line 1664
    .line 1665
    const/4 v3, 0x1

    .line 1666
    const v17, 0x3e8e5604    # 0.278f

    .line 1667
    .line 1668
    .line 1669
    invoke-direct {v1, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 1670
    .line 1671
    .line 1672
    invoke-virtual {v1, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 1673
    .line 1674
    .line 1675
    const v3, -0xdbdc

    .line 1676
    .line 1677
    .line 1678
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 1679
    .line 1680
    .line 1681
    invoke-virtual {v0, v5, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 1682
    .line 1683
    .line 1684
    new-instance v1, Landroid/graphics/Path;

    .line 1685
    .line 1686
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 1687
    .line 1688
    .line 1689
    const v3, 0x3ed47ae1    # 0.415f

    .line 1690
    .line 1691
    .line 1692
    mul-float v5, v43, v3

    .line 1693
    .line 1694
    add-float/2addr v5, v12

    .line 1695
    const v3, 0x3e77ced9    # 0.242f

    .line 1696
    .line 1697
    .line 1698
    mul-float v3, v3, v4

    .line 1699
    .line 1700
    add-float/2addr v3, v2

    .line 1701
    invoke-virtual {v1, v5, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 1702
    .line 1703
    .line 1704
    const v18, 0x3eb33333    # 0.35f

    .line 1705
    .line 1706
    .line 1707
    mul-float v18, v18, v26

    .line 1708
    .line 1709
    const v19, 0x3e3645a2    # 0.178f

    .line 1710
    .line 1711
    .line 1712
    sub-float v19, v19, v18

    .line 1713
    .line 1714
    mul-float v19, v19, v4

    .line 1715
    .line 1716
    add-float v64, v19, v2

    .line 1717
    .line 1718
    const v18, 0x3f0c49ba    # 0.548f

    .line 1719
    .line 1720
    .line 1721
    mul-float v18, v18, v43

    .line 1722
    .line 1723
    add-float v65, v18, v12

    .line 1724
    .line 1725
    mul-float v18, v26, v54

    .line 1726
    .line 1727
    const v19, 0x3e147ae1    # 0.145f

    .line 1728
    .line 1729
    .line 1730
    sub-float v19, v19, v18

    .line 1731
    .line 1732
    mul-float v19, v19, v4

    .line 1733
    .line 1734
    add-float v66, v19, v2

    .line 1735
    .line 1736
    mul-float v18, v43, v53

    .line 1737
    .line 1738
    add-float v67, v18, v12

    .line 1739
    .line 1740
    const v18, 0x3ee66666    # 0.45f

    .line 1741
    .line 1742
    .line 1743
    mul-float v18, v18, v26

    .line 1744
    .line 1745
    const v19, 0x3e178d50    # 0.148f

    .line 1746
    .line 1747
    .line 1748
    sub-float v19, v19, v18

    .line 1749
    .line 1750
    mul-float v19, v19, v4

    .line 1751
    .line 1752
    add-float v68, v19, v2

    .line 1753
    .line 1754
    move-object/from16 v62, v1

    .line 1755
    .line 1756
    move/from16 v63, v29

    .line 1757
    .line 1758
    invoke-virtual/range {v62 .. v68}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1759
    .line 1760
    .line 1761
    const v1, 0x3f1d2f1b    # 0.614f

    .line 1762
    .line 1763
    .line 1764
    mul-float v1, v1, v43

    .line 1765
    .line 1766
    add-float v36, v1, v12

    .line 1767
    .line 1768
    const v1, 0x3e2c0831    # 0.168f

    .line 1769
    .line 1770
    .line 1771
    mul-float v1, v1, v4

    .line 1772
    .line 1773
    add-float v37, v1, v2

    .line 1774
    .line 1775
    const v1, 0x3f0d4fdf    # 0.552f

    .line 1776
    .line 1777
    .line 1778
    mul-float v1, v1, v43

    .line 1779
    .line 1780
    add-float v38, v1, v12

    .line 1781
    .line 1782
    const v1, 0x3e54fdf4    # 0.208f

    .line 1783
    .line 1784
    .line 1785
    mul-float v1, v1, v4

    .line 1786
    .line 1787
    add-float v39, v1, v2

    .line 1788
    .line 1789
    const v1, 0x3e89374c    # 0.268f

    .line 1790
    .line 1791
    .line 1792
    mul-float v1, v1, v4

    .line 1793
    .line 1794
    add-float v41, v1, v2

    .line 1795
    .line 1796
    move/from16 v40, v34

    .line 1797
    .line 1798
    move-object/from16 v35, v62

    .line 1799
    .line 1800
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1801
    .line 1802
    .line 1803
    const v1, 0x3eef9db2    # 0.468f

    .line 1804
    .line 1805
    .line 1806
    mul-float v1, v1, v43

    .line 1807
    .line 1808
    add-float v71, v1, v12

    .line 1809
    .line 1810
    const v1, 0x3ed81062    # 0.422f

    .line 1811
    .line 1812
    .line 1813
    mul-float v1, v1, v43

    .line 1814
    .line 1815
    add-float v73, v1, v12

    .line 1816
    .line 1817
    const v1, 0x3e8ccccd    # 0.275f

    .line 1818
    .line 1819
    .line 1820
    mul-float v1, v1, v4

    .line 1821
    .line 1822
    add-float v74, v1, v2

    .line 1823
    .line 1824
    move/from16 v76, v3

    .line 1825
    .line 1826
    move/from16 v75, v5

    .line 1827
    .line 1828
    move/from16 v72, v30

    .line 1829
    .line 1830
    move-object/from16 v70, v62

    .line 1831
    .line 1832
    invoke-virtual/range {v70 .. v76}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1833
    .line 1834
    .line 1835
    move-object/from16 v1, v70

    .line 1836
    .line 1837
    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    .line 1838
    .line 1839
    .line 1840
    new-instance v3, Landroid/graphics/Paint;

    .line 1841
    .line 1842
    const/4 v5, 0x1

    .line 1843
    invoke-direct {v3, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 1844
    .line 1845
    .line 1846
    invoke-virtual {v3, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 1847
    .line 1848
    .line 1849
    const v5, -0xadae

    .line 1850
    .line 1851
    .line 1852
    invoke-virtual {v3, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 1853
    .line 1854
    .line 1855
    invoke-virtual {v0, v1, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 1856
    .line 1857
    .line 1858
    new-instance v1, Landroid/graphics/Path;

    .line 1859
    .line 1860
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 1861
    .line 1862
    .line 1863
    mul-float v5, v43, v49

    .line 1864
    .line 1865
    add-float/2addr v5, v12

    .line 1866
    const v3, 0x3e810625    # 0.252f

    .line 1867
    .line 1868
    .line 1869
    mul-float v3, v3, v4

    .line 1870
    .line 1871
    add-float/2addr v3, v2

    .line 1872
    invoke-virtual {v1, v5, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 1873
    .line 1874
    .line 1875
    const v18, 0x3f472b02    # 0.778f

    .line 1876
    .line 1877
    .line 1878
    mul-float v18, v18, v43

    .line 1879
    .line 1880
    add-float v36, v18, v12

    .line 1881
    .line 1882
    const v18, 0x3f516873    # 0.818f

    .line 1883
    .line 1884
    .line 1885
    mul-float v18, v18, v43

    .line 1886
    .line 1887
    add-float v40, v18, v12

    .line 1888
    .line 1889
    const v18, 0x3f03d70a    # 0.515f

    .line 1890
    .line 1891
    .line 1892
    mul-float v18, v18, v4

    .line 1893
    .line 1894
    add-float v41, v18, v2

    .line 1895
    .line 1896
    move-object/from16 v35, v1

    .line 1897
    .line 1898
    move/from16 v37, v9

    .line 1899
    .line 1900
    move/from16 v38, v24

    .line 1901
    .line 1902
    move/from16 v39, v31

    .line 1903
    .line 1904
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1905
    .line 1906
    .line 1907
    move-object/from16 v33, v35

    .line 1908
    .line 1909
    const v1, 0x3f4e5604    # 0.806f

    .line 1910
    .line 1911
    .line 1912
    mul-float v1, v1, v43

    .line 1913
    .line 1914
    add-float v34, v1, v12

    .line 1915
    .line 1916
    const v1, 0x3f178d50    # 0.592f

    .line 1917
    .line 1918
    .line 1919
    mul-float v1, v1, v4

    .line 1920
    .line 1921
    add-float v28, v1, v2

    .line 1922
    .line 1923
    const v1, 0x3f2978d5    # 0.662f

    .line 1924
    .line 1925
    .line 1926
    mul-float v1, v1, v4

    .line 1927
    .line 1928
    add-float v37, v1, v2

    .line 1929
    .line 1930
    mul-float v1, v43, v23

    .line 1931
    .line 1932
    add-float v38, v1, v12

    .line 1933
    .line 1934
    const v1, 0x3f353f7d    # 0.708f

    .line 1935
    .line 1936
    .line 1937
    mul-float v1, v1, v4

    .line 1938
    .line 1939
    add-float v39, v1, v2

    .line 1940
    .line 1941
    move/from16 v36, v34

    .line 1942
    .line 1943
    move/from16 v35, v28

    .line 1944
    .line 1945
    invoke-virtual/range {v33 .. v39}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1946
    .line 1947
    .line 1948
    move/from16 v1, v35

    .line 1949
    .line 1950
    const v9, 0x3f48f5c3    # 0.785f

    .line 1951
    .line 1952
    .line 1953
    mul-float v9, v9, v43

    .line 1954
    .line 1955
    add-float v28, v9, v12

    .line 1956
    .line 1957
    const v9, 0x3f1d70a4    # 0.615f

    .line 1958
    .line 1959
    .line 1960
    mul-float v9, v9, v4

    .line 1961
    .line 1962
    add-float v29, v9, v2

    .line 1963
    .line 1964
    const v9, 0x3ef851ec    # 0.485f

    .line 1965
    .line 1966
    .line 1967
    mul-float v9, v9, v4

    .line 1968
    .line 1969
    add-float v31, v9, v2

    .line 1970
    .line 1971
    const v9, 0x3ecbc6a8    # 0.398f

    .line 1972
    .line 1973
    .line 1974
    mul-float v9, v9, v4

    .line 1975
    .line 1976
    add-float v64, v9, v2

    .line 1977
    .line 1978
    move/from16 v30, v32

    .line 1979
    .line 1980
    move-object/from16 v27, v33

    .line 1981
    .line 1982
    move/from16 v32, v42

    .line 1983
    .line 1984
    move/from16 v33, v64

    .line 1985
    .line 1986
    invoke-virtual/range {v27 .. v33}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 1987
    .line 1988
    .line 1989
    move-object/from16 v33, v27

    .line 1990
    .line 1991
    const v9, 0x3f420c4a    # 0.758f

    .line 1992
    .line 1993
    .line 1994
    mul-float v9, v9, v43

    .line 1995
    .line 1996
    add-float v34, v9, v12

    .line 1997
    .line 1998
    const v9, 0x3ea66666    # 0.325f

    .line 1999
    .line 2000
    .line 2001
    mul-float v9, v9, v4

    .line 2002
    .line 2003
    add-float v35, v9, v2

    .line 2004
    .line 2005
    const v9, 0x3f3ced91    # 0.738f

    .line 2006
    .line 2007
    .line 2008
    mul-float v9, v9, v43

    .line 2009
    .line 2010
    add-float v36, v9, v12

    .line 2011
    .line 2012
    mul-float v9, v4, p3

    .line 2013
    .line 2014
    add-float v37, v9, v2

    .line 2015
    .line 2016
    move/from16 v39, v3

    .line 2017
    .line 2018
    move/from16 v38, v5

    .line 2019
    .line 2020
    invoke-virtual/range {v33 .. v39}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 2021
    .line 2022
    .line 2023
    move-object/from16 v3, v33

    .line 2024
    .line 2025
    move/from16 v9, v36

    .line 2026
    .line 2027
    invoke-virtual {v3}, Landroid/graphics/Path;->close()V

    .line 2028
    .line 2029
    .line 2030
    new-instance v5, Landroid/graphics/Paint;

    .line 2031
    .line 2032
    const p3, 0x3e28f5c3    # 0.165f

    .line 2033
    .line 2034
    .line 2035
    const/4 v13, 0x1

    .line 2036
    invoke-direct {v5, v13}, Landroid/graphics/Paint;-><init>(I)V

    .line 2037
    .line 2038
    .line 2039
    invoke-virtual {v5, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 2040
    .line 2041
    .line 2042
    const/high16 v8, -0x4d0000

    .line 2043
    .line 2044
    invoke-virtual {v5, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 2045
    .line 2046
    .line 2047
    invoke-virtual {v0, v3, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 2048
    .line 2049
    .line 2050
    new-instance v3, Landroid/graphics/Paint;

    .line 2051
    .line 2052
    invoke-direct {v3, v13}, Landroid/graphics/Paint;-><init>(I)V

    .line 2053
    .line 2054
    .line 2055
    invoke-virtual {v3, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 2056
    .line 2057
    .line 2058
    invoke-virtual {v3, v7}, Landroid/graphics/Paint;->setColor(I)V

    .line 2059
    .line 2060
    .line 2061
    invoke-virtual {v0, v6, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 2062
    .line 2063
    .line 2064
    new-instance v3, Landroid/graphics/Path;

    .line 2065
    .line 2066
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 2067
    .line 2068
    .line 2069
    mul-float v5, v43, v17

    .line 2070
    .line 2071
    add-float/2addr v5, v12

    .line 2072
    invoke-virtual {v3, v5, v10}, Landroid/graphics/Path;->moveTo(FF)V

    .line 2073
    .line 2074
    .line 2075
    const v6, 0x3e3020c5    # 0.172f

    .line 2076
    .line 2077
    .line 2078
    mul-float v6, v6, v43

    .line 2079
    .line 2080
    add-float v24, v6, v12

    .line 2081
    .line 2082
    const v6, 0x3e970a3d    # 0.295f

    .line 2083
    .line 2084
    .line 2085
    mul-float v6, v6, v4

    .line 2086
    .line 2087
    add-float v25, v6, v2

    .line 2088
    .line 2089
    mul-float v6, v43, p1

    .line 2090
    .line 2091
    add-float v26, v6, v12

    .line 2092
    .line 2093
    const v6, 0x3ec7ae14    # 0.39f

    .line 2094
    .line 2095
    .line 2096
    mul-float v6, v6, v4

    .line 2097
    .line 2098
    add-float v27, v6, v2

    .line 2099
    .line 2100
    mul-float v6, v43, p2

    .line 2101
    .line 2102
    add-float v28, v6, v12

    .line 2103
    .line 2104
    const v6, 0x3ef0a3d7    # 0.47f

    .line 2105
    .line 2106
    .line 2107
    mul-float v6, v6, v4

    .line 2108
    .line 2109
    add-float v29, v6, v2

    .line 2110
    .line 2111
    move-object/from16 v23, v3

    .line 2112
    .line 2113
    invoke-virtual/range {v23 .. v29}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 2114
    .line 2115
    .line 2116
    const v3, 0x3dc49ba6    # 0.096f

    .line 2117
    .line 2118
    .line 2119
    mul-float v3, v3, v43

    .line 2120
    .line 2121
    add-float v56, v3, v12

    .line 2122
    .line 2123
    const v3, 0x3f03126f    # 0.512f

    .line 2124
    .line 2125
    .line 2126
    mul-float v3, v3, v4

    .line 2127
    .line 2128
    add-float v57, v3, v2

    .line 2129
    .line 2130
    mul-float v3, v43, p3

    .line 2131
    .line 2132
    add-float v58, v3, v12

    .line 2133
    .line 2134
    const v3, 0x3f049ba6    # 0.518f

    .line 2135
    .line 2136
    .line 2137
    mul-float v3, v3, v4

    .line 2138
    .line 2139
    add-float v59, v3, v2

    .line 2140
    .line 2141
    const v3, 0x3e7df3b6    # 0.248f

    .line 2142
    .line 2143
    .line 2144
    mul-float v3, v3, v43

    .line 2145
    .line 2146
    add-float v60, v3, v12

    .line 2147
    .line 2148
    move-object/from16 v55, v23

    .line 2149
    .line 2150
    invoke-virtual/range {v55 .. v61}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 2151
    .line 2152
    .line 2153
    move-object/from16 v3, v55

    .line 2154
    .line 2155
    invoke-virtual {v3, v5, v10}, Landroid/graphics/Path;->lineTo(FF)V

    .line 2156
    .line 2157
    .line 2158
    invoke-virtual {v3}, Landroid/graphics/Path;->close()V

    .line 2159
    .line 2160
    .line 2161
    new-instance v5, Landroid/graphics/Paint;

    .line 2162
    .line 2163
    const/4 v13, 0x1

    .line 2164
    invoke-direct {v5, v13}, Landroid/graphics/Paint;-><init>(I)V

    .line 2165
    .line 2166
    .line 2167
    invoke-virtual {v5, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 2168
    .line 2169
    .line 2170
    const v6, -0x2a241d

    .line 2171
    .line 2172
    .line 2173
    invoke-virtual {v5, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 2174
    .line 2175
    .line 2176
    invoke-virtual {v0, v3, v5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 2177
    .line 2178
    .line 2179
    new-instance v3, Landroid/graphics/Path;

    .line 2180
    .line 2181
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 2182
    .line 2183
    .line 2184
    const v5, 0x3e926e98    # 0.286f

    .line 2185
    .line 2186
    .line 2187
    mul-float v5, v5, v43

    .line 2188
    .line 2189
    add-float/2addr v5, v12

    .line 2190
    invoke-virtual {v3, v5, v11}, Landroid/graphics/Path;->moveTo(FF)V

    .line 2191
    .line 2192
    .line 2193
    const v6, 0x3e47ae14    # 0.195f

    .line 2194
    .line 2195
    .line 2196
    mul-float v6, v6, v43

    .line 2197
    .line 2198
    add-float v36, v6, v12

    .line 2199
    .line 2200
    const v6, 0x3e29fbe7    # 0.166f

    .line 2201
    .line 2202
    .line 2203
    mul-float v6, v6, v43

    .line 2204
    .line 2205
    add-float v38, v6, v12

    .line 2206
    .line 2207
    const v6, 0x3ee147ae    # 0.44f

    .line 2208
    .line 2209
    .line 2210
    mul-float v6, v6, v4

    .line 2211
    .line 2212
    add-float v39, v6, v2

    .line 2213
    .line 2214
    const v6, 0x3e570a3d    # 0.21f

    .line 2215
    .line 2216
    .line 2217
    mul-float v6, v6, v43

    .line 2218
    .line 2219
    add-float v40, v6, v12

    .line 2220
    .line 2221
    const v6, 0x3ef9db23    # 0.488f

    .line 2222
    .line 2223
    .line 2224
    mul-float v6, v6, v4

    .line 2225
    .line 2226
    add-float v41, v6, v2

    .line 2227
    .line 2228
    move-object/from16 v35, v3

    .line 2229
    .line 2230
    move/from16 v37, v14

    .line 2231
    .line 2232
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 2233
    .line 2234
    .line 2235
    mul-float v3, v43, v16

    .line 2236
    .line 2237
    add-float v25, v3, v12

    .line 2238
    .line 2239
    const v3, 0x3f07ae14    # 0.53f

    .line 2240
    .line 2241
    .line 2242
    mul-float v3, v3, v4

    .line 2243
    .line 2244
    add-float v26, v3, v2

    .line 2245
    .line 2246
    const v3, 0x3efbe76d    # 0.492f

    .line 2247
    .line 2248
    .line 2249
    mul-float v3, v3, v43

    .line 2250
    .line 2251
    add-float v27, v3, v12

    .line 2252
    .line 2253
    const v3, 0x3f1e353f    # 0.618f

    .line 2254
    .line 2255
    .line 2256
    mul-float v3, v3, v43

    .line 2257
    .line 2258
    add-float v29, v3, v12

    .line 2259
    .line 2260
    const v3, 0x3f38d4fe    # 0.722f

    .line 2261
    .line 2262
    .line 2263
    mul-float v3, v3, v4

    .line 2264
    .line 2265
    add-float v30, v3, v2

    .line 2266
    .line 2267
    move/from16 v28, v1

    .line 2268
    .line 2269
    move-object/from16 v24, v35

    .line 2270
    .line 2271
    invoke-virtual/range {v24 .. v30}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 2272
    .line 2273
    .line 2274
    const v1, 0x3f2a7efa    # 0.666f

    .line 2275
    .line 2276
    .line 2277
    mul-float v1, v1, v43

    .line 2278
    .line 2279
    add-float v36, v1, v12

    .line 2280
    .line 2281
    const v1, 0x3f439581    # 0.764f

    .line 2282
    .line 2283
    .line 2284
    mul-float v1, v1, v4

    .line 2285
    .line 2286
    add-float v37, v1, v2

    .line 2287
    .line 2288
    const v1, 0x3f39db23    # 0.726f

    .line 2289
    .line 2290
    .line 2291
    mul-float v1, v1, v43

    .line 2292
    .line 2293
    add-float v38, v1, v12

    .line 2294
    .line 2295
    mul-float v48, v48, v4

    .line 2296
    .line 2297
    add-float v39, v48, v2

    .line 2298
    .line 2299
    const v1, 0x3f3e76c9    # 0.744f

    .line 2300
    .line 2301
    .line 2302
    mul-float v1, v1, v43

    .line 2303
    .line 2304
    add-float v40, v1, v12

    .line 2305
    .line 2306
    move/from16 v41, v21

    .line 2307
    .line 2308
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 2309
    .line 2310
    .line 2311
    const v1, 0x3f1cac08    # 0.612f

    .line 2312
    .line 2313
    .line 2314
    mul-float v1, v1, v4

    .line 2315
    .line 2316
    add-float v37, v1, v2

    .line 2317
    .line 2318
    const v1, 0x3f418937    # 0.756f

    .line 2319
    .line 2320
    .line 2321
    mul-float v1, v1, v43

    .line 2322
    .line 2323
    add-float v38, v1, v12

    .line 2324
    .line 2325
    const v1, 0x3f010625    # 0.504f

    .line 2326
    .line 2327
    .line 2328
    mul-float v1, v1, v4

    .line 2329
    .line 2330
    add-float v41, v1, v2

    .line 2331
    .line 2332
    move/from16 v40, v9

    .line 2333
    .line 2334
    move/from16 v36, v34

    .line 2335
    .line 2336
    move/from16 v39, v69

    .line 2337
    .line 2338
    invoke-virtual/range {v35 .. v41}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 2339
    .line 2340
    .line 2341
    const v1, 0x3f2353f8    # 0.638f

    .line 2342
    .line 2343
    .line 2344
    mul-float v1, v1, v43

    .line 2345
    .line 2346
    add-float v63, v1, v12

    .line 2347
    .line 2348
    const v1, 0x3ee76c8b    # 0.452f

    .line 2349
    .line 2350
    .line 2351
    mul-float v1, v1, v43

    .line 2352
    .line 2353
    add-float v65, v1, v12

    .line 2354
    .line 2355
    const v1, 0x3e989375    # 0.298f

    .line 2356
    .line 2357
    .line 2358
    mul-float v4, v4, v1

    .line 2359
    .line 2360
    add-float v66, v4, v2

    .line 2361
    .line 2362
    move/from16 v67, v5

    .line 2363
    .line 2364
    move/from16 v68, v11

    .line 2365
    .line 2366
    move-object/from16 v62, v35

    .line 2367
    .line 2368
    invoke-virtual/range {v62 .. v68}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 2369
    .line 2370
    .line 2371
    move-object/from16 v1, v62

    .line 2372
    .line 2373
    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    .line 2374
    .line 2375
    .line 2376
    new-instance v2, Landroid/graphics/Paint;

    .line 2377
    .line 2378
    const/4 v13, 0x1

    .line 2379
    invoke-direct {v2, v13}, Landroid/graphics/Paint;-><init>(I)V

    .line 2380
    .line 2381
    .line 2382
    invoke-virtual {v2, v15}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 2383
    .line 2384
    .line 2385
    const/4 v3, -0x1

    .line 2386
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 2387
    .line 2388
    .line 2389
    invoke-virtual {v0, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 2390
    .line 2391
    .line 2392
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 2393
    .line 2394
    .line 2395
    return-void

    .line 2396
    nop

    .line 2397
    :array_0
    .array-data 4
        0x0
        0x3f1eb852    # 0.62f
        0x3f800000    # 1.0f
    .end array-data
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
.end method

.method public static c(Landroid/graphics/Canvas;FFFFFLandroid/graphics/Paint;)V
    .locals 17

    .line 1
    sub-float v0, p5, p4

    .line 2
    .line 3
    const/4 v1, 0x4

    .line 4
    int-to-float v2, v1

    .line 5
    div-float/2addr v0, v2

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    :goto_0
    const/4 v5, 0x5

    .line 9
    if-ge v4, v5, :cond_0

    .line 10
    .line 11
    int-to-float v5, v4

    .line 12
    mul-float v5, v5, v0

    .line 13
    .line 14
    add-float v5, v5, p4

    .line 15
    .line 16
    float-to-double v5, v5

    .line 17
    invoke-static {v5, v6}, Ljava/lang/Math;->toRadians(D)D

    .line 18
    .line 19
    .line 20
    move-result-wide v5

    .line 21
    invoke-static {v5, v6}, Ljava/lang/Math;->cos(D)D

    .line 22
    .line 23
    .line 24
    move-result-wide v7

    .line 25
    double-to-float v7, v7

    .line 26
    mul-float v7, v7, p3

    .line 27
    .line 28
    add-float v11, v7, p1

    .line 29
    .line 30
    invoke-static {v5, v6}, Ljava/lang/Math;->sin(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide v5

    .line 34
    double-to-float v5, v5

    .line 35
    mul-float v5, v5, p3

    .line 36
    .line 37
    add-float v12, v5, p2

    .line 38
    .line 39
    move-object/from16 v8, p0

    .line 40
    .line 41
    move/from16 v9, p1

    .line 42
    .line 43
    move/from16 v10, p2

    .line 44
    .line 45
    move-object/from16 v13, p6

    .line 46
    .line 47
    invoke-virtual/range {v8 .. v13}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v4, v4, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_0
    const/4 v4, 0x1

    .line 54
    :goto_1
    if-gt v4, v1, :cond_3

    .line 55
    .line 56
    int-to-float v5, v4

    .line 57
    div-float/2addr v5, v2

    .line 58
    mul-float v5, v5, p3

    .line 59
    .line 60
    new-instance v6, Landroid/graphics/Path;

    .line 61
    .line 62
    invoke-direct {v6}, Landroid/graphics/Path;-><init>()V

    .line 63
    .line 64
    .line 65
    const/4 v7, 0x0

    .line 66
    :goto_2
    if-ge v7, v1, :cond_2

    .line 67
    .line 68
    int-to-float v8, v7

    .line 69
    mul-float v8, v8, v0

    .line 70
    .line 71
    add-float v8, v8, p4

    .line 72
    .line 73
    float-to-double v8, v8

    .line 74
    invoke-static {v8, v9}, Ljava/lang/Math;->toRadians(D)D

    .line 75
    .line 76
    .line 77
    move-result-wide v8

    .line 78
    add-int/lit8 v10, v7, 0x1

    .line 79
    .line 80
    int-to-float v11, v10

    .line 81
    mul-float v11, v11, v0

    .line 82
    .line 83
    add-float v11, v11, p4

    .line 84
    .line 85
    float-to-double v11, v11

    .line 86
    invoke-static {v11, v12}, Ljava/lang/Math;->toRadians(D)D

    .line 87
    .line 88
    .line 89
    move-result-wide v11

    .line 90
    add-double v13, v8, v11

    .line 91
    .line 92
    const-wide/high16 v15, 0x3fe0000000000000L    # 0.5

    .line 93
    .line 94
    mul-double v13, v13, v15

    .line 95
    .line 96
    move v15, v2

    .line 97
    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    .line 98
    .line 99
    .line 100
    move-result-wide v1

    .line 101
    double-to-float v1, v1

    .line 102
    mul-float v1, v1, v5

    .line 103
    .line 104
    add-float v1, v1, p1

    .line 105
    .line 106
    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    .line 107
    .line 108
    .line 109
    move-result-wide v8

    .line 110
    double-to-float v2, v8

    .line 111
    mul-float v2, v2, v5

    .line 112
    .line 113
    add-float v2, v2, p2

    .line 114
    .line 115
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 116
    .line 117
    .line 118
    move-result-wide v8

    .line 119
    double-to-float v8, v8

    .line 120
    mul-float v8, v8, v5

    .line 121
    .line 122
    add-float v8, v8, p1

    .line 123
    .line 124
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 125
    .line 126
    .line 127
    move-result-wide v11

    .line 128
    double-to-float v9, v11

    .line 129
    mul-float v9, v9, v5

    .line 130
    .line 131
    add-float v9, v9, p2

    .line 132
    .line 133
    invoke-static {v13, v14}, Ljava/lang/Math;->cos(D)D

    .line 134
    .line 135
    .line 136
    move-result-wide v11

    .line 137
    double-to-float v11, v11

    .line 138
    const v12, 0x3f570a3d    # 0.84f

    .line 139
    .line 140
    .line 141
    mul-float v12, v12, v5

    .line 142
    .line 143
    mul-float v11, v11, v12

    .line 144
    .line 145
    add-float v11, v11, p1

    .line 146
    .line 147
    invoke-static {v13, v14}, Ljava/lang/Math;->sin(D)D

    .line 148
    .line 149
    .line 150
    move-result-wide v13

    .line 151
    double-to-float v13, v13

    .line 152
    mul-float v13, v13, v12

    .line 153
    .line 154
    add-float v13, v13, p2

    .line 155
    .line 156
    if-nez v7, :cond_1

    .line 157
    .line 158
    invoke-virtual {v6, v1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 159
    .line 160
    .line 161
    :cond_1
    invoke-virtual {v6, v11, v13, v8, v9}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 162
    .line 163
    .line 164
    move v7, v10

    .line 165
    move v2, v15

    .line 166
    const/4 v1, 0x4

    .line 167
    goto :goto_2

    .line 168
    :cond_2
    move-object/from16 v8, p0

    .line 169
    .line 170
    move-object/from16 v13, p6

    .line 171
    .line 172
    move v15, v2

    .line 173
    invoke-virtual {v8, v6, v13}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 174
    .line 175
    .line 176
    add-int/lit8 v4, v4, 0x1

    .line 177
    .line 178
    const/4 v1, 0x4

    .line 179
    goto :goto_1

    .line 180
    :cond_3
    return-void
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
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
.end method

.method public static d(Landroid/graphics/Canvas;Landroid/graphics/RectF;IFII)V
    .locals 4

    .line 1
    if-lez p2, :cond_9

    .line 2
    .line 3
    const/16 v0, 0x8

    .line 4
    .line 5
    if-le p2, v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_2

    .line 8
    .line 9
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/RectF;->width()F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p1}, Landroid/graphics/RectF;->height()F

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    const/high16 v2, 0x40800000    # 4.0f

    .line 18
    .line 19
    cmpg-float v3, v0, v2

    .line 20
    .line 21
    if-lez v3, :cond_9

    .line 22
    .line 23
    cmpg-float v2, v1, v2

    .line 24
    .line 25
    if-gtz v2, :cond_1

    .line 26
    .line 27
    goto :goto_2

    .line 28
    :cond_1
    if-ltz p4, :cond_2

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/16 p4, 0xff

    .line 32
    .line 33
    :goto_0
    if-gtz p4, :cond_3

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_3
    invoke-static {v0, v1}, Ljava/lang/Math;->max(FF)F

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    const/16 v1, 0x30

    .line 45
    .line 46
    if-gt v0, v1, :cond_4

    .line 47
    .line 48
    const/16 v0, 0x40

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_4
    const/16 v1, 0x60

    .line 52
    .line 53
    if-gt v0, v1, :cond_5

    .line 54
    .line 55
    const/16 v0, 0x60

    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_5
    const/16 v1, 0x90

    .line 59
    .line 60
    if-gt v0, v1, :cond_6

    .line 61
    .line 62
    const/16 v0, 0x90

    .line 63
    .line 64
    goto :goto_1

    .line 65
    :cond_6
    const/16 v0, 0xc0

    .line 66
    .line 67
    :goto_1
    const/high16 v1, 0x3f800000    # 1.0f

    .line 68
    .line 69
    invoke-static {v1, p3}, Ljava/lang/Math;->min(FF)F

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    const/4 v2, 0x0

    .line 74
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    const/high16 v2, 0x42c80000    # 100.0f

    .line 79
    .line 80
    mul-float v1, v1, v2

    .line 81
    .line 82
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    add-int/lit16 v1, v1, 0x3e8

    .line 87
    .line 88
    neg-int v1, v1

    .line 89
    invoke-static {p2, p5}, Lw3/G;->t(II)I

    .line 90
    .line 91
    .line 92
    move-result p5

    .line 93
    invoke-static {p2, v0, v1, p3, p5}, Lw3/G;->s(IIIFI)Landroid/graphics/Bitmap;

    .line 94
    .line 95
    .line 96
    move-result-object p2

    .line 97
    if-eqz p2, :cond_9

    .line 98
    .line 99
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 100
    .line 101
    .line 102
    move-result p3

    .line 103
    if-eqz p3, :cond_7

    .line 104
    .line 105
    goto :goto_2

    .line 106
    :cond_7
    sget-object p3, Lw3/G;->f:LJ4/b;

    .line 107
    .line 108
    invoke-virtual {p3}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p3

    .line 112
    check-cast p3, Landroid/graphics/Paint;

    .line 113
    .line 114
    if-nez p3, :cond_8

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_8
    invoke-virtual {p3, p4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 118
    .line 119
    .line 120
    const/4 p4, 0x0

    .line 121
    invoke-virtual {p0, p2, p4, p1, p3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 122
    .line 123
    .line 124
    :cond_9
    :goto_2
    return-void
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
.end method

.method public static e(Landroid/graphics/Canvas;Landroid/graphics/Rect;III)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/graphics/Rect;->width()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroid/graphics/Rect;->height()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {}, Lw3/M;->u()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    invoke-static {p2, v2}, Lw3/G;->r(II)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x4

    .line 18
    if-le v0, v3, :cond_7

    .line 19
    .line 20
    if-le v1, v3, :cond_7

    .line 21
    .line 22
    if-lez p3, :cond_7

    .line 23
    .line 24
    if-gtz v2, :cond_0

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v1, 0x30

    .line 32
    .line 33
    if-gt v0, v1, :cond_1

    .line 34
    .line 35
    const/16 v0, 0x40

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/16 v1, 0x60

    .line 39
    .line 40
    if-gt v0, v1, :cond_2

    .line 41
    .line 42
    const/16 v0, 0x60

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const/16 v1, 0x90

    .line 46
    .line 47
    if-gt v0, v1, :cond_3

    .line 48
    .line 49
    const/16 v0, 0x90

    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_3
    const/16 v0, 0xc0

    .line 53
    .line 54
    :goto_0
    sget v1, Lcom/anagh/openliquid/internal/ioslauncher/j;->e:I

    .line 55
    .line 56
    invoke-static {p2, p4}, Lw3/G;->t(II)I

    .line 57
    .line 58
    .line 59
    move-result p4

    .line 60
    sget v3, Lcom/anagh/openliquid/internal/ioslauncher/j;->c:F

    .line 61
    .line 62
    invoke-static {p2, v0, v1, v3, p4}, Lw3/G;->s(IIIFI)Landroid/graphics/Bitmap;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    if-eqz p2, :cond_7

    .line 67
    .line 68
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 69
    .line 70
    .line 71
    move-result p4

    .line 72
    if-eqz p4, :cond_4

    .line 73
    .line 74
    goto :goto_1

    .line 75
    :cond_4
    sget-object p4, Lw3/G;->f:LJ4/b;

    .line 76
    .line 77
    invoke-virtual {p4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p4

    .line 81
    check-cast p4, Landroid/graphics/Paint;

    .line 82
    .line 83
    if-nez p4, :cond_5

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    mul-int v2, v2, p3

    .line 87
    .line 88
    div-int/lit16 v2, v2, 0xff

    .line 89
    .line 90
    if-gtz v2, :cond_6

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_6
    invoke-virtual {p4, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 94
    .line 95
    .line 96
    const/4 p3, 0x0

    .line 97
    invoke-virtual {p0, p2, p3, p1, p4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 98
    .line 99
    .line 100
    :cond_7
    :goto_1
    return-void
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

.method public static f(Landroid/graphics/Canvas;Landroid/graphics/Path;IIFIIF)V
    .locals 53

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    move/from16 v2, p3

    .line 6
    .line 7
    move/from16 v3, p6

    .line 8
    .line 9
    move/from16 v4, p7

    .line 10
    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v6, 0x1

    .line 13
    if-eq v3, v6, :cond_1

    .line 14
    .line 15
    if-ne v3, v5, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void

    .line 19
    :cond_1
    :goto_0
    if-lez v1, :cond_2a

    .line 20
    .line 21
    if-lez v2, :cond_2a

    .line 22
    .line 23
    const v7, 0x3c23d70a    # 0.01f

    .line 24
    .line 25
    .line 26
    cmpg-float v7, v4, v7

    .line 27
    .line 28
    if-gtz v7, :cond_2

    .line 29
    .line 30
    goto/16 :goto_1d

    .line 31
    .line 32
    :cond_2
    const/high16 v7, 0x3f400000    # 0.75f

    .line 33
    .line 34
    move/from16 v8, p4

    .line 35
    .line 36
    invoke-static {v7, v8}, Ljava/lang/Math;->max(FF)F

    .line 37
    .line 38
    .line 39
    move-result v7

    .line 40
    int-to-float v8, v1

    .line 41
    div-float v9, v8, v7

    .line 42
    .line 43
    int-to-float v10, v2

    .line 44
    div-float v11, v10, v7

    .line 45
    .line 46
    const/high16 v12, 0x42100000    # 36.0f

    .line 47
    .line 48
    cmpg-float v12, v9, v12

    .line 49
    .line 50
    if-ltz v12, :cond_2a

    .line 51
    .line 52
    const/high16 v12, 0x41a00000    # 20.0f

    .line 53
    .line 54
    cmpg-float v12, v11, v12

    .line 55
    .line 56
    if-gez v12, :cond_3

    .line 57
    .line 58
    goto/16 :goto_1d

    .line 59
    .line 60
    :cond_3
    invoke-static {}, Lw3/M;->u()I

    .line 61
    .line 62
    .line 63
    move-result v12

    .line 64
    invoke-static {v3, v12}, Lw3/G;->r(II)I

    .line 65
    .line 66
    .line 67
    move-result v12

    .line 68
    int-to-float v12, v12

    .line 69
    const/high16 v13, 0x437f0000    # 255.0f

    .line 70
    .line 71
    div-float/2addr v12, v13

    .line 72
    const v14, 0x3f51eb85    # 0.82f

    .line 73
    .line 74
    .line 75
    mul-float v12, v12, v14

    .line 76
    .line 77
    const/high16 v14, 0x3f800000    # 1.0f

    .line 78
    .line 79
    invoke-static {v14, v4}, Ljava/lang/Math;->min(FF)F

    .line 80
    .line 81
    .line 82
    move-result v4

    .line 83
    const/4 v15, 0x0

    .line 84
    invoke-static {v15, v4}, Ljava/lang/Math;->max(FF)F

    .line 85
    .line 86
    .line 87
    move-result v4

    .line 88
    mul-float v4, v4, v12

    .line 89
    .line 90
    const v12, 0x3ca3d70a    # 0.02f

    .line 91
    .line 92
    .line 93
    cmpg-float v12, v4, v12

    .line 94
    .line 95
    if-gtz v12, :cond_4

    .line 96
    .line 97
    goto/16 :goto_1d

    .line 98
    .line 99
    :cond_4
    mul-float v9, v9, v11

    .line 100
    .line 101
    const/high16 p4, 0x437f0000    # 255.0f

    .line 102
    .line 103
    const/high16 v12, 0x3f800000    # 1.0f

    .line 104
    .line 105
    float-to-double v13, v9

    .line 106
    invoke-static {v13, v14}, Ljava/lang/Math;->sqrt(D)D

    .line 107
    .line 108
    .line 109
    move-result-wide v13

    .line 110
    const-wide/high16 v16, 0x403c000000000000L    # 28.0

    .line 111
    .line 112
    div-double v13, v13, v16

    .line 113
    .line 114
    invoke-static {v13, v14}, Ljava/lang/Math;->round(D)J

    .line 115
    .line 116
    .line 117
    move-result-wide v13

    .line 118
    long-to-int v9, v13

    .line 119
    add-int/2addr v9, v5

    .line 120
    const/16 v13, 0xf

    .line 121
    .line 122
    invoke-static {v13, v9}, Ljava/lang/Math;->min(II)I

    .line 123
    .line 124
    .line 125
    move-result v9

    .line 126
    invoke-static {v5, v9}, Ljava/lang/Math;->max(II)I

    .line 127
    .line 128
    .line 129
    move-result v9

    .line 130
    invoke-static/range {p2 .. p3}, Ljava/lang/Math;->min(II)I

    .line 131
    .line 132
    .line 133
    move-result v13

    .line 134
    int-to-float v13, v13

    .line 135
    const v14, 0x3e3851ec    # 0.18f

    .line 136
    .line 137
    .line 138
    const/high16 p7, 0x3f800000    # 1.0f

    .line 139
    .line 140
    mul-float v12, v13, v14

    .line 141
    .line 142
    const/high16 v16, 0x40e00000    # 7.0f

    .line 143
    .line 144
    const v17, 0x3e3851ec    # 0.18f

    .line 145
    .line 146
    .line 147
    mul-float v14, v7, v16

    .line 148
    .line 149
    const/high16 v15, 0x40b00000    # 5.5f

    .line 150
    .line 151
    invoke-static {v15, v14}, Ljava/lang/Math;->max(FF)F

    .line 152
    .line 153
    .line 154
    move-result v14

    .line 155
    invoke-static {v12, v14}, Ljava/lang/Math;->min(FF)F

    .line 156
    .line 157
    .line 158
    move-result v12

    .line 159
    const/high16 v14, 0x40000000    # 2.0f

    .line 160
    .line 161
    mul-float v14, v14, v12

    .line 162
    .line 163
    sub-float v15, v8, v14

    .line 164
    .line 165
    const/high16 v5, 0x40800000    # 4.0f

    .line 166
    .line 167
    invoke-static {v5, v15}, Ljava/lang/Math;->max(FF)F

    .line 168
    .line 169
    .line 170
    move-result v15

    .line 171
    sub-float v14, v10, v14

    .line 172
    .line 173
    invoke-static {v5, v14}, Ljava/lang/Math;->max(FF)F

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    const/high16 v14, 0x429c0000    # 78.0f

    .line 178
    .line 179
    const/16 v19, 0x0

    .line 180
    .line 181
    cmpl-float v11, v11, v14

    .line 182
    .line 183
    if-ltz v11, :cond_5

    .line 184
    .line 185
    const/4 v11, 0x1

    .line 186
    goto :goto_1

    .line 187
    :cond_5
    const/4 v11, 0x0

    .line 188
    :goto_1
    const v14, 0x3ee147ae    # 0.44f

    .line 189
    .line 190
    .line 191
    mul-float v14, v14, v13

    .line 192
    .line 193
    sub-float/2addr v14, v12

    .line 194
    const v20, 0x3f970a3d    # 1.18f

    .line 195
    .line 196
    .line 197
    div-float v14, v14, v20

    .line 198
    .line 199
    const v6, 0x40266666    # 2.6f

    .line 200
    .line 201
    .line 202
    invoke-static {v6, v14}, Ljava/lang/Math;->max(FF)F

    .line 203
    .line 204
    .line 205
    move-result v6

    .line 206
    const v14, 0x3f266666    # 0.65f

    .line 207
    .line 208
    .line 209
    mul-float v14, v14, v6

    .line 210
    .line 211
    const v22, 0x40666666    # 3.6f

    .line 212
    .line 213
    .line 214
    mul-float v1, v7, v22

    .line 215
    .line 216
    invoke-static {v14, v1}, Ljava/lang/Math;->min(FF)F

    .line 217
    .line 218
    .line 219
    move-result v1

    .line 220
    const v14, 0x4019999a    # 2.4f

    .line 221
    .line 222
    .line 223
    invoke-static {v14, v1}, Ljava/lang/Math;->max(FF)F

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    add-float v14, v1, p7

    .line 228
    .line 229
    const v22, 0x3e6b851f    # 0.23f

    .line 230
    .line 231
    .line 232
    mul-float v2, v13, v22

    .line 233
    .line 234
    const v22, 0x41433333    # 12.2f

    .line 235
    .line 236
    .line 237
    mul-float v3, v7, v22

    .line 238
    .line 239
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    invoke-static {v6, v2}, Ljava/lang/Math;->min(FF)F

    .line 244
    .line 245
    .line 246
    move-result v2

    .line 247
    invoke-static {v14, v2}, Ljava/lang/Math;->max(FF)F

    .line 248
    .line 249
    .line 250
    move-result v2

    .line 251
    const v3, 0x3eae147b    # 0.34f

    .line 252
    .line 253
    .line 254
    mul-float v13, v13, v3

    .line 255
    .line 256
    const/high16 v3, 0x41c00000    # 24.0f

    .line 257
    .line 258
    mul-float v7, v7, v3

    .line 259
    .line 260
    invoke-static {v13, v7}, Ljava/lang/Math;->min(FF)F

    .line 261
    .line 262
    .line 263
    move-result v3

    .line 264
    sget-object v6, Lw3/G;->f:LJ4/b;

    .line 265
    .line 266
    invoke-virtual {v6}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v6

    .line 270
    check-cast v6, Landroid/graphics/Paint;

    .line 271
    .line 272
    sget-object v7, Lw3/G;->g:LJ4/b;

    .line 273
    .line 274
    invoke-virtual {v7}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    move-result-object v7

    .line 278
    check-cast v7, Landroid/graphics/RectF;

    .line 279
    .line 280
    if-eqz v6, :cond_2a

    .line 281
    .line 282
    if-nez v7, :cond_6

    .line 283
    .line 284
    goto/16 :goto_1d

    .line 285
    .line 286
    :cond_6
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 287
    .line 288
    .line 289
    move-result v13

    .line 290
    if-eqz p1, :cond_7

    .line 291
    .line 292
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Path;->isEmpty()Z

    .line 293
    .line 294
    .line 295
    move-result v14

    .line 296
    if-nez v14, :cond_7

    .line 297
    .line 298
    invoke-virtual/range {p0 .. p1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 299
    .line 300
    .line 301
    :cond_7
    const v14, 0x466f45d

    .line 302
    .line 303
    .line 304
    mul-int v14, v14, p2

    .line 305
    .line 306
    xor-int v14, p5, v14

    .line 307
    .line 308
    const v22, 0x127409f

    .line 309
    .line 310
    .line 311
    mul-int v22, v22, p3

    .line 312
    .line 313
    xor-int v14, v14, v22

    .line 314
    .line 315
    const v22, 0x4f9ffb7

    .line 316
    .line 317
    .line 318
    mul-int v22, v22, p6

    .line 319
    .line 320
    xor-int v14, v14, v22

    .line 321
    .line 322
    if-nez v14, :cond_8

    .line 323
    .line 324
    const v14, 0x5f3759df

    .line 325
    .line 326
    .line 327
    :cond_8
    move/from16 v22, v3

    .line 328
    .line 329
    int-to-float v3, v9

    .line 330
    div-float/2addr v15, v3

    .line 331
    move/from16 v23, v4

    .line 332
    .line 333
    const/4 v3, 0x0

    .line 334
    :goto_2
    if-ge v3, v9, :cond_29

    .line 335
    .line 336
    const v24, 0x19660d

    .line 337
    .line 338
    .line 339
    mul-int v14, v14, v24

    .line 340
    .line 341
    const v25, 0x3c6ef35f

    .line 342
    .line 343
    .line 344
    add-int v14, v14, v25

    .line 345
    .line 346
    ushr-int/lit8 v4, v14, 0x10

    .line 347
    .line 348
    and-int/lit16 v4, v4, 0x7fff

    .line 349
    .line 350
    int-to-float v4, v4

    .line 351
    const v26, 0x46fffe00    # 32767.0f

    .line 352
    .line 353
    .line 354
    div-float v4, v4, v26

    .line 355
    .line 356
    mul-int v14, v14, v24

    .line 357
    .line 358
    add-int v14, v14, v25

    .line 359
    .line 360
    move/from16 p2, v4

    .line 361
    .line 362
    ushr-int/lit8 v4, v14, 0x10

    .line 363
    .line 364
    and-int/lit16 v4, v4, 0x7fff

    .line 365
    .line 366
    int-to-float v4, v4

    .line 367
    div-float v4, v4, v26

    .line 368
    .line 369
    mul-int v14, v14, v24

    .line 370
    .line 371
    add-int v14, v14, v25

    .line 372
    .line 373
    move/from16 p3, v4

    .line 374
    .line 375
    ushr-int/lit8 v4, v14, 0x10

    .line 376
    .line 377
    and-int/lit16 v4, v4, 0x7fff

    .line 378
    .line 379
    int-to-float v4, v4

    .line 380
    div-float v4, v4, v26

    .line 381
    .line 382
    mul-int v14, v14, v24

    .line 383
    .line 384
    add-int v14, v14, v25

    .line 385
    .line 386
    move/from16 p5, v4

    .line 387
    .line 388
    ushr-int/lit8 v4, v14, 0x10

    .line 389
    .line 390
    and-int/lit16 v4, v4, 0x7fff

    .line 391
    .line 392
    int-to-float v4, v4

    .line 393
    div-float v4, v4, v26

    .line 394
    .line 395
    mul-int v14, v14, v24

    .line 396
    .line 397
    add-int v14, v14, v25

    .line 398
    .line 399
    move/from16 p6, v4

    .line 400
    .line 401
    ushr-int/lit8 v4, v14, 0x18

    .line 402
    .line 403
    move/from16 v24, v5

    .line 404
    .line 405
    const/16 v5, 0xff

    .line 406
    .line 407
    and-int/2addr v4, v5

    .line 408
    mul-float v5, p5, p5

    .line 409
    .line 410
    invoke-static {v2, v1, v5, v1}, Lw3/a0;->a(FFFF)F

    .line 411
    .line 412
    .line 413
    move-result v25

    .line 414
    const v26, 0x3f1eb852    # 0.62f

    .line 415
    .line 416
    .line 417
    move/from16 v27, v1

    .line 418
    .line 419
    cmpl-float v26, v5, v26

    .line 420
    .line 421
    if-lez v26, :cond_b

    .line 422
    .line 423
    rem-int/lit8 v4, v4, 0x3

    .line 424
    .line 425
    if-nez v4, :cond_a

    .line 426
    .line 427
    :cond_9
    const/4 v4, 0x0

    .line 428
    goto :goto_4

    .line 429
    :cond_a
    :goto_3
    const/4 v4, 0x1

    .line 430
    goto :goto_4

    .line 431
    :cond_b
    const/high16 v26, 0x3e800000    # 0.25f

    .line 432
    .line 433
    cmpg-float v26, v5, v26

    .line 434
    .line 435
    if-gez v26, :cond_c

    .line 436
    .line 437
    rem-int/lit8 v4, v4, 0x2

    .line 438
    .line 439
    if-nez v4, :cond_9

    .line 440
    .line 441
    const/4 v4, 0x2

    .line 442
    goto :goto_4

    .line 443
    :cond_c
    rem-int/lit8 v4, v4, 0x5

    .line 444
    .line 445
    if-nez v4, :cond_9

    .line 446
    .line 447
    goto :goto_3

    .line 448
    :goto_4
    sget-object v1, Lw3/G;->d:[Landroid/graphics/Bitmap;

    .line 449
    .line 450
    move/from16 v26, v2

    .line 451
    .line 452
    array-length v2, v1

    .line 453
    rem-int/2addr v4, v2

    .line 454
    array-length v2, v1

    .line 455
    add-int/2addr v4, v2

    .line 456
    array-length v2, v1

    .line 457
    rem-int/2addr v4, v2

    .line 458
    sget-object v2, Lw3/G;->e:Ljava/lang/Object;

    .line 459
    .line 460
    monitor-enter v2

    .line 461
    :try_start_0
    aget-object v1, v1, v4

    .line 462
    .line 463
    move-object/from16 p5, v1

    .line 464
    .line 465
    const v28, 0x3f23d70a    # 0.64f

    .line 466
    .line 467
    .line 468
    const v29, 0x3e8f5c29    # 0.28f

    .line 469
    .line 470
    .line 471
    if-eqz p5, :cond_d

    .line 472
    .line 473
    invoke-virtual/range {p5 .. p5}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 474
    .line 475
    .line 476
    move-result v30

    .line 477
    if-nez v30, :cond_d

    .line 478
    .line 479
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 480
    move-object/from16 v1, p5

    .line 481
    .line 482
    move/from16 v52, v3

    .line 483
    .line 484
    move/from16 v30, v5

    .line 485
    .line 486
    move/from16 v41, v8

    .line 487
    .line 488
    move/from16 v44, v9

    .line 489
    .line 490
    move/from16 v45, v10

    .line 491
    .line 492
    goto/16 :goto_f

    .line 493
    .line 494
    :catchall_0
    move-exception v0

    .line 495
    move-object/from16 v43, v2

    .line 496
    .line 497
    goto/16 :goto_1c

    .line 498
    .line 499
    :cond_d
    :try_start_1
    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;
    :try_end_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 500
    .line 501
    move/from16 v30, v5

    .line 502
    .line 503
    const/16 v5, 0x30

    .line 504
    .line 505
    :try_start_2
    invoke-static {v5, v5, v1}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 506
    .line 507
    .line 508
    move-result-object v1
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 509
    :try_start_3
    new-instance v5, Landroid/graphics/Canvas;

    .line 510
    .line 511
    invoke-direct {v5, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 512
    .line 513
    .line 514
    move-object/from16 v37, v1

    .line 515
    .line 516
    new-instance v1, Landroid/graphics/Paint;

    .line 517
    .line 518
    move-object/from16 v31, v5

    .line 519
    .line 520
    const/4 v5, 0x1

    .line 521
    invoke-direct {v1, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 522
    .line 523
    .line 524
    sget-object v5, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 525
    .line 526
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 527
    .line 528
    .line 529
    sget-object v5, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 530
    .line 531
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 532
    .line 533
    .line 534
    sget-object v5, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 535
    .line 536
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 537
    .line 538
    .line 539
    const v5, -0xd000001

    .line 540
    .line 541
    .line 542
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setColor(I)V

    .line 543
    .line 544
    .line 545
    new-instance v5, Landroid/graphics/Paint;

    .line 546
    .line 547
    move-object/from16 v35, v1

    .line 548
    .line 549
    const/4 v1, 0x1

    .line 550
    invoke-direct {v5, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 551
    .line 552
    .line 553
    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 554
    .line 555
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 556
    .line 557
    .line 558
    const v1, -0x17000001

    .line 559
    .line 560
    .line 561
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 562
    .line 563
    .line 564
    const/high16 v32, 0x41c00000    # 24.0f

    .line 565
    .line 566
    const v34, 0x41a147ae    # 20.16f

    .line 567
    .line 568
    .line 569
    if-nez v4, :cond_e

    .line 570
    .line 571
    move/from16 v33, v32

    .line 572
    .line 573
    move-object/from16 v36, v5

    .line 574
    .line 575
    invoke-static/range {v31 .. v36}, Lw3/G;->p(Landroid/graphics/Canvas;FFFLandroid/graphics/Paint;Landroid/graphics/Paint;)V

    .line 576
    .line 577
    .line 578
    move-object/from16 v43, v2

    .line 579
    .line 580
    move/from16 v52, v3

    .line 581
    .line 582
    move/from16 v42, v4

    .line 583
    .line 584
    move/from16 v41, v8

    .line 585
    .line 586
    move/from16 v44, v9

    .line 587
    .line 588
    move/from16 v45, v10

    .line 589
    .line 590
    goto/16 :goto_c

    .line 591
    .line 592
    :cond_e
    move-object/from16 v1, v35

    .line 593
    .line 594
    const v38, 0x41a147ae    # 20.16f

    .line 595
    .line 596
    .line 597
    const-wide/high16 v39, 0x404e000000000000L    # 60.0

    .line 598
    .line 599
    move/from16 v41, v8

    .line 600
    .line 601
    const/4 v8, 0x1

    .line 602
    if-ne v4, v8, :cond_15

    .line 603
    .line 604
    const/high16 v8, 0x3fc00000    # 1.5f

    .line 605
    .line 606
    move/from16 v42, v4

    .line 607
    .line 608
    const v4, 0x4034a234    # 2.8224f

    .line 609
    .line 610
    .line 611
    invoke-static {v8, v4}, Ljava/lang/Math;->max(FF)F

    .line 612
    .line 613
    .line 614
    move-result v4

    .line 615
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 616
    .line 617
    .line 618
    const/4 v4, 0x0

    .line 619
    :goto_5
    const/4 v8, 0x6

    .line 620
    if-ge v4, v8, :cond_12

    .line 621
    .line 622
    move-object/from16 v35, v1

    .line 623
    .line 624
    move-object/from16 v43, v2

    .line 625
    .line 626
    int-to-double v1, v4

    .line 627
    mul-double v1, v1, v39

    .line 628
    .line 629
    :try_start_4
    invoke-static {v1, v2}, Ljava/lang/Math;->toRadians(D)D

    .line 630
    .line 631
    .line 632
    move-result-wide v1

    .line 633
    move-wide/from16 v44, v1

    .line 634
    .line 635
    invoke-static/range {v44 .. v45}, Ljava/lang/Math;->cos(D)D

    .line 636
    .line 637
    .line 638
    move-result-wide v1

    .line 639
    double-to-float v1, v1

    .line 640
    move v8, v1

    .line 641
    invoke-static/range {v44 .. v45}, Ljava/lang/Math;->sin(D)D

    .line 642
    .line 643
    .line 644
    move-result-wide v1

    .line 645
    double-to-float v1, v1

    .line 646
    mul-float v2, v8, v38

    .line 647
    .line 648
    add-float v34, v2, v32

    .line 649
    .line 650
    mul-float v2, v1, v38

    .line 651
    .line 652
    add-float v2, v2, v32

    .line 653
    .line 654
    move/from16 v33, v32

    .line 655
    .line 656
    move-object/from16 v36, v35

    .line 657
    .line 658
    move/from16 v35, v2

    .line 659
    .line 660
    invoke-virtual/range {v31 .. v36}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 661
    .line 662
    .line 663
    const/high16 v2, 0x41c00000    # 24.0f

    .line 664
    .line 665
    move/from16 p1, v1

    .line 666
    .line 667
    const/4 v1, 0x0

    .line 668
    const/high16 v46, 0x41c00000    # 24.0f

    .line 669
    .line 670
    :goto_6
    const/4 v2, 0x2

    .line 671
    if-ge v1, v2, :cond_11

    .line 672
    .line 673
    if-nez v1, :cond_f

    .line 674
    .line 675
    const v32, 0x3f051eb8    # 0.52f

    .line 676
    .line 677
    .line 678
    goto :goto_7

    .line 679
    :cond_f
    const v32, 0x3f428f5c    # 0.76f

    .line 680
    .line 681
    .line 682
    :goto_7
    if-nez v1, :cond_10

    .line 683
    .line 684
    const v33, 0x3e8f5c29    # 0.28f

    .line 685
    .line 686
    .line 687
    goto :goto_8

    .line 688
    :cond_10
    const v33, 0x3e428f5c    # 0.19f

    .line 689
    .line 690
    .line 691
    :goto_8
    mul-float v47, v38, v33

    .line 692
    .line 693
    mul-float v34, v38, v32

    .line 694
    .line 695
    mul-float v32, v8, v34

    .line 696
    .line 697
    add-float v32, v32, v46

    .line 698
    .line 699
    mul-float v33, p1, v34

    .line 700
    .line 701
    add-float v33, v33, v46

    .line 702
    .line 703
    const-wide/high16 v34, 0x4048000000000000L    # 48.0

    .line 704
    .line 705
    invoke-static/range {v34 .. v35}, Ljava/lang/Math;->toRadians(D)D

    .line 706
    .line 707
    .line 708
    move-result-wide v48

    .line 709
    add-double v48, v44, v48

    .line 710
    .line 711
    invoke-static/range {v34 .. v35}, Ljava/lang/Math;->toRadians(D)D

    .line 712
    .line 713
    .line 714
    move-result-wide v34

    .line 715
    sub-double v50, v44, v34

    .line 716
    .line 717
    move/from16 v52, v3

    .line 718
    .line 719
    invoke-static/range {v48 .. v49}, Ljava/lang/Math;->cos(D)D

    .line 720
    .line 721
    .line 722
    move-result-wide v2

    .line 723
    double-to-float v2, v2

    .line 724
    mul-float v2, v2, v47

    .line 725
    .line 726
    add-float v34, v2, v32

    .line 727
    .line 728
    invoke-static/range {v48 .. v49}, Ljava/lang/Math;->sin(D)D

    .line 729
    .line 730
    .line 731
    move-result-wide v2

    .line 732
    double-to-float v2, v2

    .line 733
    mul-float v2, v2, v47

    .line 734
    .line 735
    add-float v35, v2, v33

    .line 736
    .line 737
    invoke-virtual/range {v31 .. v36}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 738
    .line 739
    .line 740
    invoke-static/range {v50 .. v51}, Ljava/lang/Math;->cos(D)D

    .line 741
    .line 742
    .line 743
    move-result-wide v2

    .line 744
    double-to-float v2, v2

    .line 745
    mul-float v2, v2, v47

    .line 746
    .line 747
    add-float v34, v2, v32

    .line 748
    .line 749
    invoke-static/range {v50 .. v51}, Ljava/lang/Math;->sin(D)D

    .line 750
    .line 751
    .line 752
    move-result-wide v2

    .line 753
    double-to-float v2, v2

    .line 754
    mul-float v2, v2, v47

    .line 755
    .line 756
    add-float v35, v2, v33

    .line 757
    .line 758
    invoke-virtual/range {v31 .. v36}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 759
    .line 760
    .line 761
    move-object/from16 v2, v31

    .line 762
    .line 763
    move-object/from16 v3, v36

    .line 764
    .line 765
    add-int/lit8 v1, v1, 0x1

    .line 766
    .line 767
    move-object/from16 v31, v2

    .line 768
    .line 769
    move-object/from16 v36, v3

    .line 770
    .line 771
    move/from16 v3, v52

    .line 772
    .line 773
    goto :goto_6

    .line 774
    :catchall_1
    move-exception v0

    .line 775
    goto/16 :goto_1c

    .line 776
    .line 777
    :cond_11
    move/from16 v52, v3

    .line 778
    .line 779
    move-object/from16 v2, v31

    .line 780
    .line 781
    move-object/from16 v3, v36

    .line 782
    .line 783
    add-int/lit8 v4, v4, 0x1

    .line 784
    .line 785
    move-object v1, v3

    .line 786
    move-object/from16 v2, v43

    .line 787
    .line 788
    move/from16 v3, v52

    .line 789
    .line 790
    const/high16 v32, 0x41c00000    # 24.0f

    .line 791
    .line 792
    goto/16 :goto_5

    .line 793
    .line 794
    :cond_12
    move-object/from16 v43, v2

    .line 795
    .line 796
    move/from16 v52, v3

    .line 797
    .line 798
    move-object/from16 v2, v31

    .line 799
    .line 800
    const/high16 v46, 0x41c00000    # 24.0f

    .line 801
    .line 802
    move-object v3, v1

    .line 803
    new-instance v1, Landroid/graphics/Path;

    .line 804
    .line 805
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 806
    .line 807
    .line 808
    const/4 v4, 0x0

    .line 809
    :goto_9
    if-ge v4, v8, :cond_14

    .line 810
    .line 811
    move/from16 v44, v9

    .line 812
    .line 813
    int-to-double v8, v4

    .line 814
    mul-double v8, v8, v39

    .line 815
    .line 816
    invoke-static {v8, v9}, Ljava/lang/Math;->toRadians(D)D

    .line 817
    .line 818
    .line 819
    move-result-wide v8

    .line 820
    move-wide/from16 v31, v8

    .line 821
    .line 822
    invoke-static/range {v31 .. v32}, Ljava/lang/Math;->cos(D)D

    .line 823
    .line 824
    .line 825
    move-result-wide v8

    .line 826
    double-to-float v8, v8

    .line 827
    const v9, 0x40c18938    # 6.0480003f

    .line 828
    .line 829
    .line 830
    mul-float v8, v8, v9

    .line 831
    .line 832
    add-float v8, v8, v46

    .line 833
    .line 834
    move/from16 v45, v10

    .line 835
    .line 836
    const v33, 0x40c18938    # 6.0480003f

    .line 837
    .line 838
    .line 839
    invoke-static/range {v31 .. v32}, Ljava/lang/Math;->sin(D)D

    .line 840
    .line 841
    .line 842
    move-result-wide v9

    .line 843
    double-to-float v9, v9

    .line 844
    mul-float v9, v9, v33

    .line 845
    .line 846
    add-float v9, v9, v46

    .line 847
    .line 848
    if-nez v4, :cond_13

    .line 849
    .line 850
    invoke-virtual {v1, v8, v9}, Landroid/graphics/Path;->moveTo(FF)V

    .line 851
    .line 852
    .line 853
    goto :goto_a

    .line 854
    :cond_13
    invoke-virtual {v1, v8, v9}, Landroid/graphics/Path;->lineTo(FF)V

    .line 855
    .line 856
    .line 857
    :goto_a
    add-int/lit8 v4, v4, 0x1

    .line 858
    .line 859
    move/from16 v9, v44

    .line 860
    .line 861
    move/from16 v10, v45

    .line 862
    .line 863
    const/4 v8, 0x6

    .line 864
    goto :goto_9

    .line 865
    :cond_14
    move/from16 v44, v9

    .line 866
    .line 867
    move/from16 v45, v10

    .line 868
    .line 869
    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    .line 870
    .line 871
    .line 872
    const v4, 0x3f99999a    # 1.2f

    .line 873
    .line 874
    .line 875
    const v8, 0x40010625    # 2.016f

    .line 876
    .line 877
    .line 878
    invoke-static {v4, v8}, Ljava/lang/Math;->max(FF)F

    .line 879
    .line 880
    .line 881
    move-result v4

    .line 882
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 883
    .line 884
    .line 885
    const v4, -0x37000001

    .line 886
    .line 887
    .line 888
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 889
    .line 890
    .line 891
    invoke-virtual {v2, v1, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 892
    .line 893
    .line 894
    const v1, 0x4027bb2f

    .line 895
    .line 896
    .line 897
    const/high16 v3, 0x41c00000    # 24.0f

    .line 898
    .line 899
    invoke-virtual {v2, v3, v3, v1, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 900
    .line 901
    .line 902
    goto/16 :goto_c

    .line 903
    .line 904
    :cond_15
    move-object/from16 v43, v2

    .line 905
    .line 906
    move/from16 v52, v3

    .line 907
    .line 908
    move/from16 v42, v4

    .line 909
    .line 910
    move/from16 v44, v9

    .line 911
    .line 912
    move/from16 v45, v10

    .line 913
    .line 914
    move-object/from16 v2, v31

    .line 915
    .line 916
    move-object v3, v1

    .line 917
    const v1, 0x3fcccccd    # 1.6f

    .line 918
    .line 919
    .line 920
    const v4, 0x404e703b    # 3.2256f

    .line 921
    .line 922
    .line 923
    invoke-static {v1, v4}, Ljava/lang/Math;->max(FF)F

    .line 924
    .line 925
    .line 926
    move-result v1

    .line 927
    invoke-virtual {v3, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 928
    .line 929
    .line 930
    const/4 v4, 0x0

    .line 931
    :goto_b
    const/4 v1, 0x3

    .line 932
    if-ge v4, v1, :cond_16

    .line 933
    .line 934
    int-to-double v8, v4

    .line 935
    mul-double v8, v8, v39

    .line 936
    .line 937
    invoke-static {v8, v9}, Ljava/lang/Math;->toRadians(D)D

    .line 938
    .line 939
    .line 940
    move-result-wide v8

    .line 941
    move-object/from16 v31, v2

    .line 942
    .line 943
    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    .line 944
    .line 945
    .line 946
    move-result-wide v1

    .line 947
    double-to-float v1, v1

    .line 948
    mul-float v1, v1, v38

    .line 949
    .line 950
    move/from16 p1, v1

    .line 951
    .line 952
    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    .line 953
    .line 954
    .line 955
    move-result-wide v1

    .line 956
    double-to-float v1, v1

    .line 957
    mul-float v1, v1, v38

    .line 958
    .line 959
    const/high16 v46, 0x41c00000    # 24.0f

    .line 960
    .line 961
    sub-float v32, v46, p1

    .line 962
    .line 963
    sub-float v33, v46, v1

    .line 964
    .line 965
    add-float v34, v46, p1

    .line 966
    .line 967
    add-float v35, v46, v1

    .line 968
    .line 969
    move-object/from16 v36, v3

    .line 970
    .line 971
    invoke-virtual/range {v31 .. v36}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 972
    .line 973
    .line 974
    const-wide/high16 v2, 0x404a000000000000L    # 52.0

    .line 975
    .line 976
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 977
    .line 978
    .line 979
    move-result-wide v32

    .line 980
    add-double v47, v8, v32

    .line 981
    .line 982
    invoke-static {v2, v3}, Ljava/lang/Math;->toRadians(D)D

    .line 983
    .line 984
    .line 985
    move-result-wide v2

    .line 986
    sub-double/2addr v8, v2

    .line 987
    mul-float v2, p1, v28

    .line 988
    .line 989
    mul-float v1, v1, v28

    .line 990
    .line 991
    const/high16 v46, 0x41c00000    # 24.0f

    .line 992
    .line 993
    add-float v32, v46, v2

    .line 994
    .line 995
    add-float v33, v46, v1

    .line 996
    .line 997
    move v3, v1

    .line 998
    move/from16 p1, v2

    .line 999
    .line 1000
    invoke-static/range {v47 .. v48}, Ljava/lang/Math;->cos(D)D

    .line 1001
    .line 1002
    .line 1003
    move-result-wide v1

    .line 1004
    double-to-float v1, v1

    .line 1005
    const v2, 0x408ded28

    .line 1006
    .line 1007
    .line 1008
    mul-float v1, v1, v2

    .line 1009
    .line 1010
    add-float v34, v1, v32

    .line 1011
    .line 1012
    move v1, v3

    .line 1013
    const v10, 0x408ded28

    .line 1014
    .line 1015
    .line 1016
    invoke-static/range {v47 .. v48}, Ljava/lang/Math;->sin(D)D

    .line 1017
    .line 1018
    .line 1019
    move-result-wide v2

    .line 1020
    double-to-float v2, v2

    .line 1021
    mul-float v2, v2, v10

    .line 1022
    .line 1023
    add-float v35, v2, v33

    .line 1024
    .line 1025
    invoke-virtual/range {v31 .. v36}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1026
    .line 1027
    .line 1028
    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    .line 1029
    .line 1030
    .line 1031
    move-result-wide v2

    .line 1032
    double-to-float v2, v2

    .line 1033
    mul-float v2, v2, v10

    .line 1034
    .line 1035
    add-float v34, v2, v32

    .line 1036
    .line 1037
    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    .line 1038
    .line 1039
    .line 1040
    move-result-wide v2

    .line 1041
    double-to-float v2, v2

    .line 1042
    mul-float v2, v2, v10

    .line 1043
    .line 1044
    add-float v35, v2, v33

    .line 1045
    .line 1046
    invoke-virtual/range {v31 .. v36}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1047
    .line 1048
    .line 1049
    const/high16 v46, 0x41c00000    # 24.0f

    .line 1050
    .line 1051
    sub-float v32, v46, p1

    .line 1052
    .line 1053
    sub-float v33, v46, v1

    .line 1054
    .line 1055
    invoke-static/range {v47 .. v48}, Ljava/lang/Math;->cos(D)D

    .line 1056
    .line 1057
    .line 1058
    move-result-wide v1

    .line 1059
    double-to-float v1, v1

    .line 1060
    mul-float v1, v1, v10

    .line 1061
    .line 1062
    sub-float v34, v32, v1

    .line 1063
    .line 1064
    invoke-static/range {v47 .. v48}, Ljava/lang/Math;->sin(D)D

    .line 1065
    .line 1066
    .line 1067
    move-result-wide v1

    .line 1068
    double-to-float v1, v1

    .line 1069
    mul-float v1, v1, v10

    .line 1070
    .line 1071
    sub-float v35, v33, v1

    .line 1072
    .line 1073
    invoke-virtual/range {v31 .. v36}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1074
    .line 1075
    .line 1076
    invoke-static {v8, v9}, Ljava/lang/Math;->cos(D)D

    .line 1077
    .line 1078
    .line 1079
    move-result-wide v1

    .line 1080
    double-to-float v1, v1

    .line 1081
    mul-float v1, v1, v10

    .line 1082
    .line 1083
    sub-float v34, v32, v1

    .line 1084
    .line 1085
    invoke-static {v8, v9}, Ljava/lang/Math;->sin(D)D

    .line 1086
    .line 1087
    .line 1088
    move-result-wide v1

    .line 1089
    double-to-float v1, v1

    .line 1090
    mul-float v1, v1, v10

    .line 1091
    .line 1092
    sub-float v35, v33, v1

    .line 1093
    .line 1094
    invoke-virtual/range {v31 .. v36}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 1095
    .line 1096
    .line 1097
    move-object/from16 v2, v31

    .line 1098
    .line 1099
    add-int/lit8 v4, v4, 0x1

    .line 1100
    .line 1101
    move-object/from16 v3, v36

    .line 1102
    .line 1103
    goto/16 :goto_b

    .line 1104
    .line 1105
    :cond_16
    const v1, 0x40810625    # 4.032f

    .line 1106
    .line 1107
    .line 1108
    const/high16 v3, 0x41c00000    # 24.0f

    .line 1109
    .line 1110
    invoke-virtual {v2, v3, v3, v1, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 1111
    .line 1112
    .line 1113
    :goto_c
    sget-object v1, Lw3/G;->d:[Landroid/graphics/Bitmap;

    .line 1114
    .line 1115
    aput-object v37, v1, v42

    .line 1116
    .line 1117
    monitor-exit v43

    .line 1118
    move-object/from16 v1, v37

    .line 1119
    .line 1120
    goto :goto_f

    .line 1121
    :catch_0
    :goto_d
    move-object/from16 v43, v2

    .line 1122
    .line 1123
    move/from16 v52, v3

    .line 1124
    .line 1125
    move/from16 v41, v8

    .line 1126
    .line 1127
    move/from16 v44, v9

    .line 1128
    .line 1129
    move/from16 v45, v10

    .line 1130
    .line 1131
    goto :goto_e

    .line 1132
    :catch_1
    move/from16 v30, v5

    .line 1133
    .line 1134
    goto :goto_d

    .line 1135
    :goto_e
    monitor-exit v43
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 1136
    const/4 v1, 0x0

    .line 1137
    :goto_f
    if-nez v1, :cond_17

    .line 1138
    .line 1139
    move/from16 v5, v52

    .line 1140
    .line 1141
    const/16 v18, 0x3

    .line 1142
    .line 1143
    goto/16 :goto_1b

    .line 1144
    .line 1145
    :cond_17
    mul-float v2, v25, v20

    .line 1146
    .line 1147
    add-float/2addr v2, v12

    .line 1148
    const v3, 0x3ee66666    # 0.45f

    .line 1149
    .line 1150
    .line 1151
    mul-float v8, v41, v3

    .line 1152
    .line 1153
    invoke-static {v8, v2}, Ljava/lang/Math;->min(FF)F

    .line 1154
    .line 1155
    .line 1156
    move-result v4

    .line 1157
    mul-float v10, v45, v3

    .line 1158
    .line 1159
    invoke-static {v10, v2}, Ljava/lang/Math;->min(FF)F

    .line 1160
    .line 1161
    .line 1162
    move-result v3

    .line 1163
    move/from16 v5, v52

    .line 1164
    .line 1165
    int-to-float v8, v5

    .line 1166
    add-float v8, v8, v17

    .line 1167
    .line 1168
    mul-float v9, p2, v28

    .line 1169
    .line 1170
    add-float/2addr v9, v8

    .line 1171
    mul-float v9, v9, v15

    .line 1172
    .line 1173
    add-float/2addr v9, v12

    .line 1174
    sub-float v8, v41, v4

    .line 1175
    .line 1176
    invoke-static {v8, v9}, Ljava/lang/Math;->min(FF)F

    .line 1177
    .line 1178
    .line 1179
    move-result v8

    .line 1180
    invoke-static {v4, v8}, Ljava/lang/Math;->max(FF)F

    .line 1181
    .line 1182
    .line 1183
    move-result v4

    .line 1184
    if-eqz v11, :cond_1c

    .line 1185
    .line 1186
    rem-int/lit8 v9, v5, 0x3

    .line 1187
    .line 1188
    const v10, 0x3e75c28f    # 0.24f

    .line 1189
    .line 1190
    .line 1191
    if-nez v9, :cond_18

    .line 1192
    .line 1193
    const v9, 0x3dcccccd    # 0.1f

    .line 1194
    .line 1195
    .line 1196
    mul-float v10, v10, p3

    .line 1197
    .line 1198
    add-float/2addr v10, v9

    .line 1199
    const/high16 p1, 0x3f000000    # 0.5f

    .line 1200
    .line 1201
    const/4 v8, 0x1

    .line 1202
    :goto_10
    const/16 v18, 0x3

    .line 1203
    .line 1204
    goto :goto_14

    .line 1205
    :cond_18
    const/high16 p1, 0x3f000000    # 0.5f

    .line 1206
    .line 1207
    const/4 v8, 0x1

    .line 1208
    if-ne v9, v8, :cond_19

    .line 1209
    .line 1210
    const v9, 0x3f28f5c3    # 0.66f

    .line 1211
    .line 1212
    .line 1213
    mul-float v10, v10, p3

    .line 1214
    .line 1215
    add-float/2addr v10, v9

    .line 1216
    goto :goto_10

    .line 1217
    :cond_19
    div-int/lit8 v9, v44, 0x3

    .line 1218
    .line 1219
    if-lt v5, v9, :cond_1b

    .line 1220
    .line 1221
    mul-int/lit8 v9, v44, 0x2

    .line 1222
    .line 1223
    const/16 v18, 0x3

    .line 1224
    .line 1225
    div-int/lit8 v9, v9, 0x3

    .line 1226
    .line 1227
    if-lt v5, v9, :cond_1a

    .line 1228
    .line 1229
    goto :goto_12

    .line 1230
    :cond_1a
    const v9, 0x3df5c28f    # 0.12f

    .line 1231
    .line 1232
    .line 1233
    mul-float v10, p3, v17

    .line 1234
    .line 1235
    :goto_11
    add-float/2addr v10, v9

    .line 1236
    goto :goto_14

    .line 1237
    :cond_1b
    const/16 v18, 0x3

    .line 1238
    .line 1239
    :goto_12
    const v9, 0x3eb851ec    # 0.36f

    .line 1240
    .line 1241
    .line 1242
    mul-float v9, v9, p3

    .line 1243
    .line 1244
    const v10, 0x3ea3d70a    # 0.32f

    .line 1245
    .line 1246
    .line 1247
    add-float/2addr v9, v10

    .line 1248
    :goto_13
    move v10, v9

    .line 1249
    goto :goto_14

    .line 1250
    :cond_1c
    const/high16 p1, 0x3f000000    # 0.5f

    .line 1251
    .line 1252
    const/4 v8, 0x1

    .line 1253
    const/16 v18, 0x3

    .line 1254
    .line 1255
    and-int/lit8 v9, v5, 0x1

    .line 1256
    .line 1257
    if-nez v9, :cond_1d

    .line 1258
    .line 1259
    const v9, 0x3e4ccccd    # 0.2f

    .line 1260
    .line 1261
    .line 1262
    mul-float v10, p3, v29

    .line 1263
    .line 1264
    goto :goto_11

    .line 1265
    :cond_1d
    mul-float v9, p3, v29

    .line 1266
    .line 1267
    add-float v9, v9, p1

    .line 1268
    .line 1269
    goto :goto_13

    .line 1270
    :goto_14
    mul-float v10, v10, v24

    .line 1271
    .line 1272
    add-float/2addr v10, v12

    .line 1273
    sub-float v9, v45, v3

    .line 1274
    .line 1275
    invoke-static {v9, v10}, Ljava/lang/Math;->min(FF)F

    .line 1276
    .line 1277
    .line 1278
    move-result v9

    .line 1279
    invoke-static {v3, v9}, Ljava/lang/Math;->max(FF)F

    .line 1280
    .line 1281
    .line 1282
    move-result v3

    .line 1283
    mul-float v9, v2, p1

    .line 1284
    .line 1285
    cmpl-float v9, v22, v9

    .line 1286
    .line 1287
    if-lez v9, :cond_28

    .line 1288
    .line 1289
    cmpg-float v9, v4, v22

    .line 1290
    .line 1291
    if-gez v9, :cond_1e

    .line 1292
    .line 1293
    const/4 v9, 0x1

    .line 1294
    goto :goto_15

    .line 1295
    :cond_1e
    const/4 v9, 0x0

    .line 1296
    :goto_15
    sub-float v10, v41, v22

    .line 1297
    .line 1298
    cmpl-float v21, v4, v10

    .line 1299
    .line 1300
    if-lez v21, :cond_1f

    .line 1301
    .line 1302
    const/16 v21, 0x1

    .line 1303
    .line 1304
    goto :goto_16

    .line 1305
    :cond_1f
    const/16 v21, 0x0

    .line 1306
    .line 1307
    :goto_16
    cmpg-float v28, v3, v22

    .line 1308
    .line 1309
    if-gez v28, :cond_20

    .line 1310
    .line 1311
    const/16 v28, 0x1

    .line 1312
    .line 1313
    goto :goto_17

    .line 1314
    :cond_20
    const/16 v28, 0x0

    .line 1315
    .line 1316
    :goto_17
    sub-float v31, v45, v22

    .line 1317
    .line 1318
    cmpl-float v32, v3, v31

    .line 1319
    .line 1320
    if-lez v32, :cond_21

    .line 1321
    .line 1322
    const/16 v32, 0x1

    .line 1323
    .line 1324
    goto :goto_18

    .line 1325
    :cond_21
    const/16 v32, 0x0

    .line 1326
    .line 1327
    :goto_18
    if-nez v9, :cond_22

    .line 1328
    .line 1329
    if-eqz v21, :cond_28

    .line 1330
    .line 1331
    :cond_22
    if-nez v28, :cond_23

    .line 1332
    .line 1333
    if-eqz v32, :cond_28

    .line 1334
    .line 1335
    :cond_23
    if-eqz v9, :cond_24

    .line 1336
    .line 1337
    move/from16 v10, v22

    .line 1338
    .line 1339
    :cond_24
    if-eqz v28, :cond_25

    .line 1340
    .line 1341
    move/from16 v31, v22

    .line 1342
    .line 1343
    :cond_25
    sub-float v9, v4, v10

    .line 1344
    .line 1345
    sub-float v21, v3, v31

    .line 1346
    .line 1347
    sub-float v2, v22, v2

    .line 1348
    .line 1349
    const/4 v8, 0x0

    .line 1350
    invoke-static {v8, v2}, Ljava/lang/Math;->max(FF)F

    .line 1351
    .line 1352
    .line 1353
    move-result v2

    .line 1354
    mul-float v16, v9, v9

    .line 1355
    .line 1356
    mul-float v32, v21, v21

    .line 1357
    .line 1358
    add-float v8, v32, v16

    .line 1359
    .line 1360
    mul-float v16, v2, v2

    .line 1361
    .line 1362
    cmpl-float v16, v8, v16

    .line 1363
    .line 1364
    if-lez v16, :cond_28

    .line 1365
    .line 1366
    cmpg-float v3, v2, p1

    .line 1367
    .line 1368
    if-lez v3, :cond_27

    .line 1369
    .line 1370
    const v3, 0x38d1b717    # 1.0E-4f

    .line 1371
    .line 1372
    .line 1373
    cmpg-float v3, v8, v3

    .line 1374
    .line 1375
    if-gtz v3, :cond_26

    .line 1376
    .line 1377
    goto :goto_19

    .line 1378
    :cond_26
    float-to-double v3, v8

    .line 1379
    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    .line 1380
    .line 1381
    .line 1382
    move-result-wide v3

    .line 1383
    double-to-float v3, v3

    .line 1384
    div-float/2addr v2, v3

    .line 1385
    mul-float v9, v9, v2

    .line 1386
    .line 1387
    add-float v4, v9, v10

    .line 1388
    .line 1389
    mul-float v21, v21, v2

    .line 1390
    .line 1391
    add-float v3, v21, v31

    .line 1392
    .line 1393
    goto :goto_1a

    .line 1394
    :cond_27
    :goto_19
    move v4, v10

    .line 1395
    move/from16 v3, v31

    .line 1396
    .line 1397
    :cond_28
    :goto_1a
    mul-float v2, v30, v29

    .line 1398
    .line 1399
    sub-float v2, p7, v2

    .line 1400
    .line 1401
    const v8, 0x3ec28f5c    # 0.38f

    .line 1402
    .line 1403
    .line 1404
    mul-float v2, v2, v8

    .line 1405
    .line 1406
    const v8, 0x3f0f5c29    # 0.56f

    .line 1407
    .line 1408
    .line 1409
    add-float/2addr v2, v8

    .line 1410
    mul-float v2, v2, v23

    .line 1411
    .line 1412
    mul-float v2, v2, p4

    .line 1413
    .line 1414
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 1415
    .line 1416
    .line 1417
    move-result v2

    .line 1418
    const/16 v8, 0xeb

    .line 1419
    .line 1420
    invoke-static {v8, v2}, Ljava/lang/Math;->min(II)I

    .line 1421
    .line 1422
    .line 1423
    move-result v2

    .line 1424
    const/16 v8, 0x24

    .line 1425
    .line 1426
    invoke-static {v8, v2}, Ljava/lang/Math;->max(II)I

    .line 1427
    .line 1428
    .line 1429
    move-result v2

    .line 1430
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 1431
    .line 1432
    .line 1433
    sub-float v2, v4, v25

    .line 1434
    .line 1435
    sub-float v8, v3, v25

    .line 1436
    .line 1437
    add-float v9, v4, v25

    .line 1438
    .line 1439
    add-float v10, v3, v25

    .line 1440
    .line 1441
    invoke-virtual {v7, v2, v8, v9, v10}, Landroid/graphics/RectF;->set(FFFF)V

    .line 1442
    .line 1443
    .line 1444
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 1445
    .line 1446
    .line 1447
    const/high16 v2, 0x42700000    # 60.0f

    .line 1448
    .line 1449
    mul-float v2, v2, p6

    .line 1450
    .line 1451
    invoke-virtual {v0, v2, v4, v3}, Landroid/graphics/Canvas;->rotate(FFF)V

    .line 1452
    .line 1453
    .line 1454
    const/4 v2, 0x0

    .line 1455
    invoke-virtual {v0, v1, v2, v7, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 1456
    .line 1457
    .line 1458
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 1459
    .line 1460
    .line 1461
    :goto_1b
    add-int/lit8 v3, v5, 0x1

    .line 1462
    .line 1463
    move/from16 v5, v24

    .line 1464
    .line 1465
    move/from16 v2, v26

    .line 1466
    .line 1467
    move/from16 v1, v27

    .line 1468
    .line 1469
    move/from16 v8, v41

    .line 1470
    .line 1471
    move/from16 v9, v44

    .line 1472
    .line 1473
    move/from16 v10, v45

    .line 1474
    .line 1475
    goto/16 :goto_2

    .line 1476
    .line 1477
    :goto_1c
    :try_start_5
    monitor-exit v43
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 1478
    throw v0

    .line 1479
    :cond_29
    const/16 v5, 0xff

    .line 1480
    .line 1481
    invoke-virtual {v6, v5}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 1482
    .line 1483
    .line 1484
    invoke-virtual {v0, v13}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 1485
    .line 1486
    .line 1487
    :cond_2a
    :goto_1d
    return-void
.end method

.method public static g(Landroid/graphics/Canvas;Landroid/graphics/Path;FFF)V
    .locals 12

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    invoke-virtual/range {p0 .. p1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 5
    .line 6
    .line 7
    new-instance p1, Landroid/graphics/Path;

    .line 8
    .line 9
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1, p3, p3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 13
    .line 14
    .line 15
    sub-float v3, p2, p3

    .line 16
    .line 17
    invoke-virtual {p1, v3, p3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 18
    .line 19
    .line 20
    const v0, 0x3eb851ec    # 0.36f

    .line 21
    .line 22
    .line 23
    mul-float v0, v0, p4

    .line 24
    .line 25
    add-float/2addr v0, p3

    .line 26
    invoke-virtual {p1, v3, v0}, Landroid/graphics/Path;->lineTo(FF)V

    .line 27
    .line 28
    .line 29
    const/high16 v1, 0x3f000000    # 0.5f

    .line 30
    .line 31
    mul-float p2, p2, v1

    .line 32
    .line 33
    const v1, 0x3f051eb8    # 0.52f

    .line 34
    .line 35
    .line 36
    mul-float v1, v1, p4

    .line 37
    .line 38
    add-float/2addr v1, p3

    .line 39
    invoke-virtual {p1, p2, v1, p3, v0}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    .line 43
    .line 44
    .line 45
    new-instance p2, Landroid/graphics/Paint;

    .line 46
    .line 47
    const/4 v0, 0x1

    .line 48
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 49
    .line 50
    .line 51
    new-instance v4, Landroid/graphics/LinearGradient;

    .line 52
    .line 53
    const v1, 0x3ef5c28f    # 0.48f

    .line 54
    .line 55
    .line 56
    mul-float v1, v1, p4

    .line 57
    .line 58
    add-float v8, v1, p3

    .line 59
    .line 60
    const v1, 0x12ffffff

    .line 61
    .line 62
    .line 63
    const v2, -0x43000001    # -0.031249998f

    .line 64
    .line 65
    .line 66
    const v5, 0x58ffffff

    .line 67
    .line 68
    .line 69
    filled-new-array {v2, v5, v1}, [I

    .line 70
    .line 71
    .line 72
    move-result-object v9

    .line 73
    const/4 v1, 0x3

    .line 74
    new-array v10, v1, [F

    .line 75
    .line 76
    fill-array-data v10, :array_0

    .line 77
    .line 78
    .line 79
    sget-object v11, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 80
    .line 81
    const/4 v5, 0x0

    .line 82
    const/4 v7, 0x0

    .line 83
    move v6, p3

    .line 84
    invoke-direct/range {v4 .. v11}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {p2, v4}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 88
    .line 89
    .line 90
    invoke-virtual {p0, p1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 91
    .line 92
    .line 93
    new-instance p1, Landroid/graphics/Paint;

    .line 94
    .line 95
    invoke-direct {p1, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 96
    .line 97
    .line 98
    new-instance v0, Landroid/graphics/LinearGradient;

    .line 99
    .line 100
    const p2, 0x3e75c28f    # 0.24f

    .line 101
    .line 102
    .line 103
    mul-float p2, p2, p4

    .line 104
    .line 105
    sub-float v2, v3, p2

    .line 106
    .line 107
    const p2, 0xffffff

    .line 108
    .line 109
    .line 110
    const v1, 0x5cffffff

    .line 111
    .line 112
    .line 113
    filled-new-array {p2, v1}, [I

    .line 114
    .line 115
    .line 116
    move-result-object v5

    .line 117
    const/4 v1, 0x0

    .line 118
    move v4, v3

    .line 119
    const/4 v3, 0x0

    .line 120
    const/4 v6, 0x0

    .line 121
    move-object v7, v11

    .line 122
    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 126
    .line 127
    .line 128
    move v3, v4

    .line 129
    move-object v0, p0

    .line 130
    move-object v5, p1

    .line 131
    move v1, p3

    .line 132
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Landroid/graphics/Canvas;->restore()V

    .line 136
    .line 137
    .line 138
    return-void

    .line 139
    :array_0
    .array-data 4
        0x0
        0x3f0ccccd    # 0.55f
        0x3f800000    # 1.0f
    .end array-data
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

.method public static h(Landroid/graphics/Canvas;FFF)V
    .locals 10

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 8
    .line 9
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 10
    .line 11
    .line 12
    new-instance v3, Landroid/graphics/RadialGradient;

    .line 13
    .line 14
    const/high16 v2, 0x3f800000    # 1.0f

    .line 15
    .line 16
    invoke-static {v2, p3}, Ljava/lang/Math;->max(FF)F

    .line 17
    .line 18
    .line 19
    move-result v6

    .line 20
    const v2, -0xa80e9

    .line 21
    .line 22
    .line 23
    const/16 v4, -0xa63

    .line 24
    .line 25
    const/16 v5, -0x35d8

    .line 26
    .line 27
    filled-new-array {v4, v5, v2}, [I

    .line 28
    .line 29
    .line 30
    move-result-object v7

    .line 31
    const/4 v2, 0x3

    .line 32
    new-array v8, v2, [F

    .line 33
    .line 34
    fill-array-data v8, :array_0

    .line 35
    .line 36
    .line 37
    sget-object v9, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 38
    .line 39
    move v4, p1

    .line 40
    move v5, p2

    .line 41
    invoke-direct/range {v3 .. v9}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 45
    .line 46
    .line 47
    const p1, 0x3ef5c28f    # 0.48f

    .line 48
    .line 49
    .line 50
    mul-float p1, p1, p3

    .line 51
    .line 52
    const p2, 0x3f051eb8    # 0.52f

    .line 53
    .line 54
    .line 55
    mul-float p2, p2, p3

    .line 56
    .line 57
    const/4 v2, 0x0

    .line 58
    :goto_0
    const/4 v3, 0x5

    .line 59
    if-ge v2, v3, :cond_0

    .line 60
    .line 61
    int-to-double v6, v2

    .line 62
    const-wide/high16 v8, 0x4052000000000000L    # 72.0

    .line 63
    .line 64
    mul-double v6, v6, v8

    .line 65
    .line 66
    const-wide v8, 0x4056800000000000L    # 90.0

    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
    sub-double/2addr v6, v8

    .line 72
    invoke-static {v6, v7}, Ljava/lang/Math;->toRadians(D)D

    .line 73
    .line 74
    .line 75
    move-result-wide v6

    .line 76
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 77
    .line 78
    .line 79
    move-result-wide v8

    .line 80
    double-to-float v3, v8

    .line 81
    mul-float v3, v3, p2

    .line 82
    .line 83
    add-float/2addr v3, v4

    .line 84
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 85
    .line 86
    .line 87
    move-result-wide v6

    .line 88
    double-to-float v6, v6

    .line 89
    mul-float v6, v6, p2

    .line 90
    .line 91
    add-float/2addr v6, v5

    .line 92
    invoke-virtual {p0, v3, v6, p1, v0}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 93
    .line 94
    .line 95
    add-int/2addr v2, v1

    .line 96
    goto :goto_0

    .line 97
    :cond_0
    new-instance p1, Landroid/graphics/Paint;

    .line 98
    .line 99
    invoke-direct {p1, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 100
    .line 101
    .line 102
    const p2, -0x27bceb

    .line 103
    .line 104
    .line 105
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 106
    .line 107
    .line 108
    const p2, 0x3e6147ae    # 0.22f

    .line 109
    .line 110
    .line 111
    mul-float p3, p3, p2

    .line 112
    .line 113
    invoke-virtual {p0, v4, v5, p3, p1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :array_0
    .array-data 4
        0x0
        0x3f19999a    # 0.6f
        0x3f800000    # 1.0f
    .end array-data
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

.method public static i(Landroid/graphics/Canvas;Landroid/graphics/Path;FFF)V
    .locals 20

    .line 1
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    invoke-virtual/range {p0 .. p1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 5
    .line 6
    .line 7
    new-instance v6, Landroid/graphics/Paint;

    .line 8
    .line 9
    const/4 v7, 0x1

    .line 10
    invoke-direct {v6, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 11
    .line 12
    .line 13
    sget-object v8, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 14
    .line 15
    invoke-virtual {v6, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 16
    .line 17
    .line 18
    const v0, 0x3c343958    # 0.011f

    .line 19
    .line 20
    .line 21
    mul-float v0, v0, p2

    .line 22
    .line 23
    const v9, 0x3f4ccccd    # 0.8f

    .line 24
    .line 25
    .line 26
    invoke-static {v9, v0}, Ljava/lang/Math;->max(FF)F

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 31
    .line 32
    .line 33
    const v0, -0x47000001

    .line 34
    .line 35
    .line 36
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 37
    .line 38
    .line 39
    const v0, 0x3ee147ae    # 0.44f

    .line 40
    .line 41
    .line 42
    mul-float v3, p4, v0

    .line 43
    .line 44
    const/4 v4, 0x0

    .line 45
    const/high16 v5, 0x42b40000    # 90.0f

    .line 46
    .line 47
    move/from16 v2, p3

    .line 48
    .line 49
    move-object/from16 v0, p0

    .line 50
    .line 51
    move/from16 v1, p3

    .line 52
    .line 53
    invoke-static/range {v0 .. v6}, Lw3/G;->c(Landroid/graphics/Canvas;FFFFFLandroid/graphics/Paint;)V

    .line 54
    .line 55
    .line 56
    sub-float v1, p2, p3

    .line 57
    .line 58
    const v10, 0x3eb851ec    # 0.36f

    .line 59
    .line 60
    .line 61
    mul-float v3, p4, v10

    .line 62
    .line 63
    const/high16 v4, 0x43340000    # 180.0f

    .line 64
    .line 65
    const/high16 v5, 0x43870000    # 270.0f

    .line 66
    .line 67
    move v2, v1

    .line 68
    invoke-static/range {v0 .. v6}, Lw3/G;->c(Landroid/graphics/Canvas;FFFFFLandroid/graphics/Paint;)V

    .line 69
    .line 70
    .line 71
    new-instance v1, Landroid/graphics/Paint;

    .line 72
    .line 73
    invoke-direct {v1, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 74
    .line 75
    .line 76
    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 77
    .line 78
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 79
    .line 80
    .line 81
    const v2, -0x17ebebe4

    .line 82
    .line 83
    .line 84
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 85
    .line 86
    .line 87
    const v2, 0x3f47ae14    # 0.78f

    .line 88
    .line 89
    .line 90
    mul-float v2, v2, p4

    .line 91
    .line 92
    add-float v2, v2, p3

    .line 93
    .line 94
    const v3, 0x3e428f5c    # 0.19f

    .line 95
    .line 96
    .line 97
    mul-float v3, v3, p4

    .line 98
    .line 99
    add-float v3, v3, p3

    .line 100
    .line 101
    const v4, 0x3de147ae    # 0.11f

    .line 102
    .line 103
    .line 104
    mul-float v4, v4, p4

    .line 105
    .line 106
    invoke-static {v0, v2, v3, v4, v1}, Lw3/G;->q(Landroid/graphics/Canvas;FFFLandroid/graphics/Paint;)V

    .line 107
    .line 108
    .line 109
    const v3, 0x3f5eb852    # 0.87f

    .line 110
    .line 111
    .line 112
    mul-float v3, v3, p4

    .line 113
    .line 114
    add-float v3, v3, p3

    .line 115
    .line 116
    const v4, 0x3e9eb852    # 0.31f

    .line 117
    .line 118
    .line 119
    mul-float v4, v4, p4

    .line 120
    .line 121
    add-float v4, v4, p3

    .line 122
    .line 123
    const v5, 0x3d8f5c29    # 0.07f

    .line 124
    .line 125
    .line 126
    mul-float v5, v5, p4

    .line 127
    .line 128
    invoke-static {v0, v3, v4, v5, v1}, Lw3/G;->q(Landroid/graphics/Canvas;FFFLandroid/graphics/Paint;)V

    .line 129
    .line 130
    .line 131
    const v1, 0x3f570a3d    # 0.84f

    .line 132
    .line 133
    .line 134
    mul-float v1, v1, p4

    .line 135
    .line 136
    add-float v6, v1, p3

    .line 137
    .line 138
    const v1, 0x3dc28f5c    # 0.095f

    .line 139
    .line 140
    .line 141
    mul-float v1, v1, p4

    .line 142
    .line 143
    const/high16 v3, 0x40400000    # 3.0f

    .line 144
    .line 145
    invoke-static {v3, v1}, Ljava/lang/Math;->max(FF)F

    .line 146
    .line 147
    .line 148
    move-result v11

    .line 149
    new-instance v1, Landroid/graphics/Paint;

    .line 150
    .line 151
    invoke-direct {v1, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 152
    .line 153
    .line 154
    new-instance v12, Landroid/graphics/RadialGradient;

    .line 155
    .line 156
    const v3, 0x3e4ccccd    # 0.2f

    .line 157
    .line 158
    .line 159
    mul-float v3, v3, v11

    .line 160
    .line 161
    sub-float v13, v2, v3

    .line 162
    .line 163
    sub-float v14, v6, v3

    .line 164
    .line 165
    const v3, 0x3f99999a    # 1.2f

    .line 166
    .line 167
    .line 168
    mul-float v15, v11, v3

    .line 169
    .line 170
    const v3, -0x27bceb

    .line 171
    .line 172
    .line 173
    const/16 v4, -0x48b3

    .line 174
    .line 175
    const v5, -0x9300

    .line 176
    .line 177
    .line 178
    filled-new-array {v4, v5, v3}, [I

    .line 179
    .line 180
    .line 181
    move-result-object v16

    .line 182
    const/16 v17, 0x0

    .line 183
    .line 184
    sget-object v18, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 185
    .line 186
    invoke-direct/range {v12 .. v18}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1, v12}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 190
    .line 191
    .line 192
    new-instance v3, Landroid/graphics/RectF;

    .line 193
    .line 194
    const v4, 0x3f933333    # 1.15f

    .line 195
    .line 196
    .line 197
    mul-float v4, v4, v11

    .line 198
    .line 199
    sub-float v5, v2, v4

    .line 200
    .line 201
    const v12, 0x3f59999a    # 0.85f

    .line 202
    .line 203
    .line 204
    mul-float v12, v12, v11

    .line 205
    .line 206
    sub-float v13, v6, v12

    .line 207
    .line 208
    add-float/2addr v4, v2

    .line 209
    add-float/2addr v12, v6

    .line 210
    invoke-direct {v3, v5, v13, v4, v12}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v3, v1}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 214
    .line 215
    .line 216
    new-instance v5, Landroid/graphics/Paint;

    .line 217
    .line 218
    invoke-direct {v5, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 219
    .line 220
    .line 221
    const v1, -0xd182ce

    .line 222
    .line 223
    .line 224
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 225
    .line 226
    .line 227
    const v1, 0x3e75c28f    # 0.24f

    .line 228
    .line 229
    .line 230
    mul-float v1, v1, v11

    .line 231
    .line 232
    const/high16 v3, 0x3f800000    # 1.0f

    .line 233
    .line 234
    invoke-static {v3, v1}, Ljava/lang/Math;->max(FF)F

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 239
    .line 240
    .line 241
    sget-object v1, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 242
    .line 243
    invoke-virtual {v5, v1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 244
    .line 245
    .line 246
    mul-float v1, v11, v9

    .line 247
    .line 248
    sub-float v1, v6, v1

    .line 249
    .line 250
    const v3, 0x3e19999a    # 0.15f

    .line 251
    .line 252
    .line 253
    mul-float v12, v11, v3

    .line 254
    .line 255
    add-float v3, v2, v12

    .line 256
    .line 257
    sub-float v4, v6, v15

    .line 258
    .line 259
    move/from16 v19, v2

    .line 260
    .line 261
    move v2, v1

    .line 262
    move/from16 v1, v19

    .line 263
    .line 264
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 265
    .line 266
    .line 267
    new-instance v5, Landroid/graphics/Paint;

    .line 268
    .line 269
    invoke-direct {v5, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 270
    .line 271
    .line 272
    const v2, -0xe5f100

    .line 273
    .line 274
    .line 275
    invoke-virtual {v5, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 276
    .line 277
    .line 278
    mul-float v10, v10, v11

    .line 279
    .line 280
    sub-float v2, v1, v10

    .line 281
    .line 282
    const v3, 0x3e0f5c29    # 0.14f

    .line 283
    .line 284
    .line 285
    mul-float v3, v3, v11

    .line 286
    .line 287
    sub-float v3, v6, v3

    .line 288
    .line 289
    const v4, 0x3e2e147b    # 0.17f

    .line 290
    .line 291
    .line 292
    mul-float v4, v4, v11

    .line 293
    .line 294
    const v7, 0x3f666666    # 0.9f

    .line 295
    .line 296
    .line 297
    invoke-static {v7, v4}, Ljava/lang/Math;->max(FF)F

    .line 298
    .line 299
    .line 300
    move-result v13

    .line 301
    invoke-virtual {v0, v2, v3, v13, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 302
    .line 303
    .line 304
    add-float v2, v1, v10

    .line 305
    .line 306
    invoke-static {v7, v4}, Ljava/lang/Math;->max(FF)F

    .line 307
    .line 308
    .line 309
    move-result v4

    .line 310
    invoke-virtual {v0, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v5, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 314
    .line 315
    .line 316
    const v2, 0x3e23d70a    # 0.16f

    .line 317
    .line 318
    .line 319
    mul-float v2, v2, v11

    .line 320
    .line 321
    invoke-static {v9, v2}, Ljava/lang/Math;->max(FF)F

    .line 322
    .line 323
    .line 324
    move-result v2

    .line 325
    invoke-virtual {v5, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 326
    .line 327
    .line 328
    move v2, v1

    .line 329
    new-instance v1, Landroid/graphics/RectF;

    .line 330
    .line 331
    const/high16 v3, 0x3f000000    # 0.5f

    .line 332
    .line 333
    mul-float v3, v3, v11

    .line 334
    .line 335
    sub-float v4, v2, v3

    .line 336
    .line 337
    sub-float v7, v6, v12

    .line 338
    .line 339
    add-float/2addr v2, v3

    .line 340
    const v3, 0x3ef5c28f    # 0.48f

    .line 341
    .line 342
    .line 343
    mul-float v11, v11, v3

    .line 344
    .line 345
    add-float/2addr v11, v6

    .line 346
    invoke-direct {v1, v4, v7, v2, v11}, Landroid/graphics/RectF;-><init>(FFFF)V

    .line 347
    .line 348
    .line 349
    const/4 v4, 0x0

    .line 350
    const/high16 v2, 0x41700000    # 15.0f

    .line 351
    .line 352
    const/high16 v3, 0x43160000    # 150.0f

    .line 353
    .line 354
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Canvas;->restore()V

    .line 358
    .line 359
    .line 360
    return-void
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

.method public static j(Landroid/graphics/Canvas;FFFFLandroid/graphics/Paint;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/graphics/Canvas;->save()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, p4}, Landroid/graphics/Canvas;->rotate(F)V

    .line 8
    .line 9
    .line 10
    new-instance p1, Landroid/graphics/Path;

    .line 11
    .line 12
    invoke-direct {p1}, Landroid/graphics/Path;-><init>()V

    .line 13
    .line 14
    .line 15
    neg-float p2, p3

    .line 16
    const/high16 p4, 0x3f000000    # 0.5f

    .line 17
    .line 18
    mul-float v0, p2, p4

    .line 19
    .line 20
    const/4 v1, 0x0

    .line 21
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 22
    .line 23
    .line 24
    const v2, 0x3ed70a3d    # 0.42f

    .line 25
    .line 26
    .line 27
    mul-float p2, p2, v2

    .line 28
    .line 29
    mul-float p4, p4, p3

    .line 30
    .line 31
    invoke-virtual {p1, v1, p2, p4, v1}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 32
    .line 33
    .line 34
    mul-float p3, p3, v2

    .line 35
    .line 36
    invoke-virtual {p1, v1, p3, v0, v1}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/graphics/Path;->close()V

    .line 40
    .line 41
    .line 42
    invoke-virtual {p0, p1, p5}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0}, Landroid/graphics/Canvas;->restore()V

    .line 46
    .line 47
    .line 48
    return-void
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
.end method

.method public static k(Landroid/graphics/Canvas;Landroid/graphics/Rect;II)V
    .locals 2

    .line 1
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 2
    .line 3
    iget v0, v0, Lw3/O;->q:I

    .line 4
    .line 5
    if-lez v0, :cond_1

    .line 6
    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    if-le v0, v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-static {p0, p1, v0, p2, p3}, Lw3/G;->e(Landroid/graphics/Canvas;Landroid/graphics/Rect;III)V

    .line 13
    .line 14
    .line 15
    :cond_1
    :goto_0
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
.end method

.method public static l(Landroid/graphics/Canvas;Landroid/graphics/Path;FFFF)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 4
    .line 5
    .line 6
    invoke-virtual/range {p0 .. p1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 7
    .line 8
    .line 9
    const v1, 0x3ce56042    # 0.028f

    .line 10
    .line 11
    .line 12
    mul-float v1, v1, p2

    .line 13
    .line 14
    const/high16 v2, 0x3fc00000    # 1.5f

    .line 15
    .line 16
    invoke-static {v2, v1}, Ljava/lang/Math;->max(FF)F

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-float v3, v1, p3

    .line 21
    .line 22
    const v1, 0x3ccccccd    # 0.025f

    .line 23
    .line 24
    .line 25
    mul-float v1, v1, p2

    .line 26
    .line 27
    sub-float v1, p5, v1

    .line 28
    .line 29
    const/4 v9, 0x0

    .line 30
    invoke-static {v9, v1}, Ljava/lang/Math;->max(FF)F

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    new-instance v2, Landroid/graphics/Path;

    .line 35
    .line 36
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 37
    .line 38
    .line 39
    const/high16 v10, 0x3f000000    # 0.5f

    .line 40
    .line 41
    cmpg-float v4, v1, v10

    .line 42
    .line 43
    if-gtz v4, :cond_0

    .line 44
    .line 45
    sub-float v5, p2, v3

    .line 46
    .line 47
    sget-object v7, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 48
    .line 49
    move v4, v3

    .line 50
    move v6, v5

    .line 51
    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 52
    .line 53
    .line 54
    move v7, v1

    .line 55
    goto :goto_0

    .line 56
    :cond_0
    sub-float v5, p2, v3

    .line 57
    .line 58
    move v4, v3

    .line 59
    move v6, v5

    .line 60
    move v8, v1

    .line 61
    move v7, v1

    .line 62
    invoke-static/range {v2 .. v8}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 63
    .line 64
    .line 65
    :goto_0
    new-instance v1, Landroid/graphics/Paint;

    .line 66
    .line 67
    const/4 v4, 0x1

    .line 68
    invoke-direct {v1, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 69
    .line 70
    .line 71
    sget-object v5, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 72
    .line 73
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 74
    .line 75
    .line 76
    const v6, 0x3d8b4396    # 0.068f

    .line 77
    .line 78
    .line 79
    mul-float v6, v6, p2

    .line 80
    .line 81
    const/high16 v8, 0x40200000    # 2.5f

    .line 82
    .line 83
    invoke-static {v8, v6}, Ljava/lang/Math;->max(FF)F

    .line 84
    .line 85
    .line 86
    move-result v6

    .line 87
    invoke-virtual {v1, v6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 88
    .line 89
    .line 90
    const v6, -0x1757e7e8

    .line 91
    .line 92
    .line 93
    invoke-virtual {v1, v6}, Landroid/graphics/Paint;->setColor(I)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 97
    .line 98
    .line 99
    new-instance v1, Landroid/graphics/Paint;

    .line 100
    .line 101
    invoke-direct {v1, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 105
    .line 106
    .line 107
    const v5, 0x3cd4fdf4    # 0.026f

    .line 108
    .line 109
    .line 110
    mul-float v5, v5, p2

    .line 111
    .line 112
    const v6, 0x3f99999a    # 1.2f

    .line 113
    .line 114
    .line 115
    invoke-static {v6, v5}, Ljava/lang/Math;->max(FF)F

    .line 116
    .line 117
    .line 118
    move-result v5

    .line 119
    invoke-virtual {v1, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 120
    .line 121
    .line 122
    new-instance v11, Landroid/graphics/LinearGradient;

    .line 123
    .line 124
    const/16 v5, -0x1a81

    .line 125
    .line 126
    const/16 v6, -0x4d00

    .line 127
    .line 128
    const/16 v8, -0xa63

    .line 129
    .line 130
    const v12, -0x197600

    .line 131
    .line 132
    .line 133
    filled-new-array {v5, v6, v8, v12}, [I

    .line 134
    .line 135
    .line 136
    move-result-object v16

    .line 137
    sget-object v18, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 138
    .line 139
    const/4 v12, 0x0

    .line 140
    const/4 v13, 0x0

    .line 141
    const/16 v17, 0x0

    .line 142
    .line 143
    move/from16 v15, p2

    .line 144
    .line 145
    move/from16 v14, p2

    .line 146
    .line 147
    invoke-direct/range {v11 .. v18}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 148
    .line 149
    .line 150
    invoke-virtual {v1, v11}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 151
    .line 152
    .line 153
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 154
    .line 155
    .line 156
    const v2, 0x3d343958    # 0.044f

    .line 157
    .line 158
    .line 159
    mul-float v2, v2, p2

    .line 160
    .line 161
    const/high16 v5, 0x40000000    # 2.0f

    .line 162
    .line 163
    invoke-static {v5, v2}, Ljava/lang/Math;->max(FF)F

    .line 164
    .line 165
    .line 166
    move-result v2

    .line 167
    add-float v12, v2, v3

    .line 168
    .line 169
    const v2, 0x3d23d70a    # 0.04f

    .line 170
    .line 171
    .line 172
    mul-float v2, v2, p2

    .line 173
    .line 174
    sub-float v2, v7, v2

    .line 175
    .line 176
    invoke-static {v9, v2}, Ljava/lang/Math;->max(FF)F

    .line 177
    .line 178
    .line 179
    move-result v16

    .line 180
    new-instance v11, Landroid/graphics/Path;

    .line 181
    .line 182
    invoke-direct {v11}, Landroid/graphics/Path;-><init>()V

    .line 183
    .line 184
    .line 185
    cmpg-float v2, v16, v10

    .line 186
    .line 187
    if-gtz v2, :cond_1

    .line 188
    .line 189
    sub-float v14, p2, v12

    .line 190
    .line 191
    sget-object v16, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 192
    .line 193
    move v13, v12

    .line 194
    move v15, v14

    .line 195
    invoke-virtual/range {v11 .. v16}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 196
    .line 197
    .line 198
    goto :goto_1

    .line 199
    :cond_1
    sub-float v14, p2, v12

    .line 200
    .line 201
    move v13, v12

    .line 202
    move v15, v14

    .line 203
    move/from16 v17, v16

    .line 204
    .line 205
    invoke-static/range {v11 .. v17}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 206
    .line 207
    .line 208
    :goto_1
    const v2, 0x3c449ba6    # 0.012f

    .line 209
    .line 210
    .line 211
    mul-float v2, v2, p2

    .line 212
    .line 213
    const v3, 0x3f4ccccd    # 0.8f

    .line 214
    .line 215
    .line 216
    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    .line 217
    .line 218
    .line 219
    move-result v2

    .line 220
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v11, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 224
    .line 225
    .line 226
    const v2, 0x3e23d70a    # 0.16f

    .line 227
    .line 228
    .line 229
    mul-float v2, v2, p4

    .line 230
    .line 231
    add-float v2, v2, p3

    .line 232
    .line 233
    const v3, 0x3dc28f5c    # 0.095f

    .line 234
    .line 235
    .line 236
    mul-float v3, v3, p4

    .line 237
    .line 238
    const/high16 v5, 0x40400000    # 3.0f

    .line 239
    .line 240
    invoke-static {v5, v3}, Ljava/lang/Math;->max(FF)F

    .line 241
    .line 242
    .line 243
    move-result v3

    .line 244
    new-instance v5, Landroid/graphics/Paint;

    .line 245
    .line 246
    invoke-direct {v5, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 247
    .line 248
    .line 249
    const v4, -0x48e3e4

    .line 250
    .line 251
    .line 252
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {v0, v2, v2, v3, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 256
    .line 257
    .line 258
    const v4, 0x3c83126f    # 0.016f

    .line 259
    .line 260
    .line 261
    mul-float v4, v4, p2

    .line 262
    .line 263
    const/high16 v5, 0x3f800000    # 1.0f

    .line 264
    .line 265
    invoke-static {v5, v4}, Ljava/lang/Math;->max(FF)F

    .line 266
    .line 267
    .line 268
    move-result v4

    .line 269
    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v0, v2, v2, v3, v1}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 273
    .line 274
    .line 275
    const v4, 0x3f266666    # 0.65f

    .line 276
    .line 277
    .line 278
    mul-float v3, v3, v4

    .line 279
    .line 280
    move-object v5, v1

    .line 281
    sub-float v1, v2, v3

    .line 282
    .line 283
    add-float/2addr v3, v2

    .line 284
    move v4, v2

    .line 285
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 286
    .line 287
    .line 288
    move/from16 v19, v2

    .line 289
    .line 290
    move v2, v1

    .line 291
    move/from16 v1, v19

    .line 292
    .line 293
    move v0, v1

    .line 294
    move v4, v3

    .line 295
    move v3, v0

    .line 296
    move-object/from16 v0, p0

    .line 297
    .line 298
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 299
    .line 300
    .line 301
    const v2, 0x3f547ae1    # 0.83f

    .line 302
    .line 303
    .line 304
    mul-float v2, v2, p4

    .line 305
    .line 306
    add-float v2, v2, p3

    .line 307
    .line 308
    const v3, 0x3e2e147b    # 0.17f

    .line 309
    .line 310
    .line 311
    mul-float v3, v3, p4

    .line 312
    .line 313
    add-float v3, v3, p3

    .line 314
    .line 315
    const v4, 0x3db43958    # 0.088f

    .line 316
    .line 317
    .line 318
    mul-float v4, v4, p4

    .line 319
    .line 320
    invoke-static {v0, v2, v3, v4}, Lw3/G;->h(Landroid/graphics/Canvas;FFF)V

    .line 321
    .line 322
    .line 323
    const v3, 0x3f333333    # 0.7f

    .line 324
    .line 325
    .line 326
    mul-float v3, v3, p4

    .line 327
    .line 328
    add-float v3, v3, p3

    .line 329
    .line 330
    const v4, 0x3dcccccd    # 0.1f

    .line 331
    .line 332
    .line 333
    mul-float v4, v4, p4

    .line 334
    .line 335
    add-float v4, v4, p3

    .line 336
    .line 337
    const v5, 0x3d656042    # 0.056f

    .line 338
    .line 339
    .line 340
    mul-float v5, v5, p4

    .line 341
    .line 342
    invoke-static {v0, v3, v4, v5}, Lw3/G;->h(Landroid/graphics/Canvas;FFF)V

    .line 343
    .line 344
    .line 345
    const v3, 0x3f666666    # 0.9f

    .line 346
    .line 347
    .line 348
    mul-float v3, v3, p4

    .line 349
    .line 350
    add-float v3, v3, p3

    .line 351
    .line 352
    const v4, 0x3e99999a    # 0.3f

    .line 353
    .line 354
    .line 355
    mul-float v4, v4, p4

    .line 356
    .line 357
    add-float v4, v4, p3

    .line 358
    .line 359
    const v5, 0x3d54fdf4    # 0.052f

    .line 360
    .line 361
    .line 362
    mul-float v5, v5, p4

    .line 363
    .line 364
    invoke-static {v0, v3, v4, v5}, Lw3/G;->h(Landroid/graphics/Canvas;FFF)V

    .line 365
    .line 366
    .line 367
    const v4, 0x3da7ef9e    # 0.082f

    .line 368
    .line 369
    .line 370
    mul-float v4, v4, p4

    .line 371
    .line 372
    invoke-static {v0, v1, v2, v4}, Lw3/G;->h(Landroid/graphics/Canvas;FFF)V

    .line 373
    .line 374
    .line 375
    const v1, 0x3e8f5c29    # 0.28f

    .line 376
    .line 377
    .line 378
    mul-float v1, v1, p4

    .line 379
    .line 380
    add-float v1, v1, p3

    .line 381
    .line 382
    invoke-static {v0, v1, v3, v5}, Lw3/G;->h(Landroid/graphics/Canvas;FFF)V

    .line 383
    .line 384
    .line 385
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 386
    .line 387
    .line 388
    return-void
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
.end method

.method public static m(Landroid/graphics/Canvas;FFF)V
    .locals 8

    .line 1
    const v0, 0x3d03126f    # 0.032f

    .line 2
    .line 3
    .line 4
    mul-float v0, v0, p1

    .line 5
    .line 6
    const v1, 0x3fe66666    # 1.8f

    .line 7
    .line 8
    .line 9
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    add-float v2, v0, p2

    .line 14
    .line 15
    const p2, 0x3ccccccd    # 0.025f

    .line 16
    .line 17
    .line 18
    mul-float p2, p2, p1

    .line 19
    .line 20
    sub-float/2addr p3, p2

    .line 21
    const/4 p2, 0x0

    .line 22
    invoke-static {p2, p3}, Ljava/lang/Math;->max(FF)F

    .line 23
    .line 24
    .line 25
    move-result v6

    .line 26
    new-instance v1, Landroid/graphics/Path;

    .line 27
    .line 28
    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    .line 29
    .line 30
    .line 31
    const/high16 p2, 0x3f000000    # 0.5f

    .line 32
    .line 33
    cmpg-float p3, v6, p2

    .line 34
    .line 35
    if-gtz p3, :cond_0

    .line 36
    .line 37
    sub-float v4, p1, v2

    .line 38
    .line 39
    sget-object v6, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 40
    .line 41
    move v3, v2

    .line 42
    move v5, v4

    .line 43
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    sub-float v4, p1, v2

    .line 48
    .line 49
    move v3, v2

    .line 50
    move v5, v4

    .line 51
    move v7, v6

    .line 52
    invoke-static/range {v1 .. v7}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 53
    .line 54
    .line 55
    :goto_0
    new-instance p3, Landroid/graphics/SweepGradient;

    .line 56
    .line 57
    mul-float p2, p2, p1

    .line 58
    .line 59
    const v0, -0xff0a01

    .line 60
    .line 61
    .line 62
    const v2, -0x849e01

    .line 63
    .line 64
    .line 65
    const v3, -0xd13c

    .line 66
    .line 67
    .line 68
    const v4, -0xff1a01

    .line 69
    .line 70
    .line 71
    filled-new-array {v0, v2, v3, v4, v0}, [I

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const/4 v2, 0x5

    .line 76
    new-array v2, v2, [F

    .line 77
    .line 78
    fill-array-data v2, :array_0

    .line 79
    .line 80
    .line 81
    invoke-direct {p3, p2, p2, v0, v2}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 82
    .line 83
    .line 84
    new-instance p2, Landroid/graphics/Paint;

    .line 85
    .line 86
    const/4 v0, 0x1

    .line 87
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 88
    .line 89
    .line 90
    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 91
    .line 92
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 96
    .line 97
    .line 98
    const/16 p3, 0x48

    .line 99
    .line 100
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 101
    .line 102
    .line 103
    const p3, 0x3db43958    # 0.088f

    .line 104
    .line 105
    .line 106
    mul-float p3, p3, p1

    .line 107
    .line 108
    const/high16 v3, 0x40800000    # 4.0f

    .line 109
    .line 110
    invoke-static {v3, p3}, Ljava/lang/Math;->max(FF)F

    .line 111
    .line 112
    .line 113
    move-result p3

    .line 114
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 118
    .line 119
    .line 120
    const/16 p3, 0x8c

    .line 121
    .line 122
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 123
    .line 124
    .line 125
    const p3, 0x3d4ccccd    # 0.05f

    .line 126
    .line 127
    .line 128
    mul-float p3, p3, p1

    .line 129
    .line 130
    const v3, 0x4019999a    # 2.4f

    .line 131
    .line 132
    .line 133
    invoke-static {v3, p3}, Ljava/lang/Math;->max(FF)F

    .line 134
    .line 135
    .line 136
    move-result p3

    .line 137
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 141
    .line 142
    .line 143
    const/16 p3, 0xff

    .line 144
    .line 145
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 146
    .line 147
    .line 148
    const p3, 0x3cc49ba6    # 0.024f

    .line 149
    .line 150
    .line 151
    mul-float p3, p3, p1

    .line 152
    .line 153
    const v3, 0x3fa66666    # 1.3f

    .line 154
    .line 155
    .line 156
    invoke-static {v3, p3}, Ljava/lang/Math;->max(FF)F

    .line 157
    .line 158
    .line 159
    move-result p3

    .line 160
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p0, v1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 164
    .line 165
    .line 166
    new-instance p2, Landroid/graphics/Paint;

    .line 167
    .line 168
    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p2, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 172
    .line 173
    .line 174
    const p3, -0x33000001    # -1.3421772E8f

    .line 175
    .line 176
    .line 177
    invoke-virtual {p2, p3}, Landroid/graphics/Paint;->setColor(I)V

    .line 178
    .line 179
    .line 180
    const p3, 0x3c23d70a    # 0.01f

    .line 181
    .line 182
    .line 183
    mul-float p1, p1, p3

    .line 184
    .line 185
    const p3, 0x3f333333    # 0.7f

    .line 186
    .line 187
    .line 188
    invoke-static {p3, p1}, Ljava/lang/Math;->max(FF)F

    .line 189
    .line 190
    .line 191
    move-result p1

    .line 192
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 193
    .line 194
    .line 195
    invoke-virtual {p0, v1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 196
    .line 197
    .line 198
    return-void

    .line 199
    :array_0
    .array-data 4
        0x0
        0x3e8f5c29    # 0.28f
        0x3f0f5c29    # 0.56f
        0x3f570a3d    # 0.84f
        0x3f800000    # 1.0f
    .end array-data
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

.method public static n(Landroid/graphics/Canvas;Landroid/graphics/Path;FFI)V
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0}, Landroid/graphics/Canvas;->save()I

    .line 5
    .line 6
    .line 7
    invoke-virtual/range {p0 .. p1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 8
    .line 9
    .line 10
    new-instance v2, Landroid/graphics/Paint;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-direct {v2, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 14
    .line 15
    .line 16
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 17
    .line 18
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 19
    .line 20
    .line 21
    new-instance v5, Landroid/graphics/Paint;

    .line 22
    .line 23
    invoke-direct {v5, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 27
    .line 28
    .line 29
    new-instance v6, Landroid/graphics/Paint;

    .line 30
    .line 31
    invoke-direct {v6, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 32
    .line 33
    .line 34
    sget-object v7, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 35
    .line 36
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 37
    .line 38
    .line 39
    new-instance v7, Landroid/graphics/Paint;

    .line 40
    .line 41
    invoke-direct {v7, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v7, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 45
    .line 46
    .line 47
    const v4, -0xf000001

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 51
    .line 52
    .line 53
    sget-object v4, Lw3/G;->j:[[[F

    .line 54
    .line 55
    array-length v8, v4

    .line 56
    sub-int/2addr v8, v3

    .line 57
    move/from16 v9, p4

    .line 58
    .line 59
    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    .line 60
    .line 61
    .line 62
    move-result v8

    .line 63
    const/4 v9, 0x0

    .line 64
    invoke-static {v9, v8}, Ljava/lang/Math;->max(II)I

    .line 65
    .line 66
    .line 67
    move-result v8

    .line 68
    aget-object v4, v4, v8

    .line 69
    .line 70
    new-instance v8, Landroid/graphics/RectF;

    .line 71
    .line 72
    invoke-direct {v8}, Landroid/graphics/RectF;-><init>()V

    .line 73
    .line 74
    .line 75
    array-length v10, v4

    .line 76
    const/4 v11, 0x0

    .line 77
    :goto_0
    if-ge v11, v10, :cond_0

    .line 78
    .line 79
    aget-object v12, v4, v11

    .line 80
    .line 81
    aget v13, v12, v9

    .line 82
    .line 83
    mul-float v13, v13, p3

    .line 84
    .line 85
    add-float v13, v13, p2

    .line 86
    .line 87
    aget v14, v12, v3

    .line 88
    .line 89
    mul-float v14, v14, p3

    .line 90
    .line 91
    add-float v14, v14, p2

    .line 92
    .line 93
    const/4 v15, 0x2

    .line 94
    aget v15, v12, v15

    .line 95
    .line 96
    mul-float v15, v15, p3

    .line 97
    .line 98
    const/16 p1, 0x1

    .line 99
    .line 100
    const v3, 0x3fe66666    # 1.8f

    .line 101
    .line 102
    .line 103
    invoke-static {v3, v15}, Ljava/lang/Math;->max(FF)F

    .line 104
    .line 105
    .line 106
    move-result v3

    .line 107
    aget v12, v12, v1

    .line 108
    .line 109
    mul-float v12, v12, p3

    .line 110
    .line 111
    const/high16 v15, 0x40000000    # 2.0f

    .line 112
    .line 113
    invoke-static {v15, v12}, Ljava/lang/Math;->max(FF)F

    .line 114
    .line 115
    .line 116
    move-result v12

    .line 117
    const/high16 v15, 0x45000000    # 2048.0f

    .line 118
    .line 119
    invoke-virtual {v2, v15}, Landroid/graphics/Paint;->setColor(I)V

    .line 120
    .line 121
    .line 122
    const v15, 0x3f6b851f    # 0.92f

    .line 123
    .line 124
    .line 125
    mul-float v15, v15, v3

    .line 126
    .line 127
    sub-float v9, v13, v15

    .line 128
    .line 129
    const v16, 0x3f266666    # 0.65f

    .line 130
    .line 131
    .line 132
    mul-float v16, v16, v12

    .line 133
    .line 134
    sub-float v16, v14, v16

    .line 135
    .line 136
    const v17, 0x3eb851ec    # 0.36f

    .line 137
    .line 138
    .line 139
    mul-float v17, v17, v12

    .line 140
    .line 141
    add-float v1, v17, v16

    .line 142
    .line 143
    add-float/2addr v15, v13

    .line 144
    const v16, 0x3f933333    # 1.15f

    .line 145
    .line 146
    .line 147
    mul-float v17, v12, v16

    .line 148
    .line 149
    move-object/from16 v18, v4

    .line 150
    .line 151
    add-float v4, v17, v14

    .line 152
    .line 153
    invoke-virtual {v8, v9, v1, v15, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v0, v8, v2}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 157
    .line 158
    .line 159
    sub-float v1, v13, v3

    .line 160
    .line 161
    sub-float v4, v14, v12

    .line 162
    .line 163
    add-float v9, v13, v3

    .line 164
    .line 165
    add-float v15, v14, v12

    .line 166
    .line 167
    invoke-virtual {v8, v1, v4, v9, v15}, Landroid/graphics/RectF;->set(FFFF)V

    .line 168
    .line 169
    .line 170
    new-instance v19, Landroid/graphics/RadialGradient;

    .line 171
    .line 172
    const v1, 0x3e4ccccd    # 0.2f

    .line 173
    .line 174
    .line 175
    mul-float v1, v1, v3

    .line 176
    .line 177
    add-float v20, v1, v13

    .line 178
    .line 179
    const v1, 0x3ea3d70a    # 0.32f

    .line 180
    .line 181
    .line 182
    mul-float v4, v12, v1

    .line 183
    .line 184
    add-float v21, v14, v4

    .line 185
    .line 186
    invoke-static {v3, v12}, Ljava/lang/Math;->max(FF)F

    .line 187
    .line 188
    .line 189
    move-result v9

    .line 190
    mul-float v22, v9, v16

    .line 191
    .line 192
    const v9, 0x26102840

    .line 193
    .line 194
    .line 195
    const v12, -0x69000001

    .line 196
    .line 197
    .line 198
    const v15, 0x38d8f0ff

    .line 199
    .line 200
    .line 201
    filled-new-array {v12, v15, v9}, [I

    .line 202
    .line 203
    .line 204
    move-result-object v23

    .line 205
    const/4 v9, 0x3

    .line 206
    new-array v12, v9, [F

    .line 207
    .line 208
    fill-array-data v12, :array_0

    .line 209
    .line 210
    .line 211
    sget-object v25, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 212
    .line 213
    move-object/from16 v24, v12

    .line 214
    .line 215
    invoke-direct/range {v19 .. v25}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 216
    .line 217
    .line 218
    move-object/from16 v12, v19

    .line 219
    .line 220
    invoke-virtual {v5, v12}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v0, v8, v5}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 224
    .line 225
    .line 226
    const v12, 0x3e0f5c29    # 0.14f

    .line 227
    .line 228
    .line 229
    mul-float v12, v12, v3

    .line 230
    .line 231
    const v15, 0x3f333333    # 0.7f

    .line 232
    .line 233
    .line 234
    invoke-static {v15, v12}, Ljava/lang/Math;->max(FF)F

    .line 235
    .line 236
    .line 237
    move-result v12

    .line 238
    invoke-virtual {v6, v12}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 239
    .line 240
    .line 241
    const v12, 0x66ffffff

    .line 242
    .line 243
    .line 244
    invoke-virtual {v6, v12}, Landroid/graphics/Paint;->setColor(I)V

    .line 245
    .line 246
    .line 247
    invoke-virtual {v0, v8, v6}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 248
    .line 249
    .line 250
    mul-float v1, v1, v3

    .line 251
    .line 252
    sub-float/2addr v13, v1

    .line 253
    sub-float/2addr v14, v4

    .line 254
    const v1, 0x3e8f5c29    # 0.28f

    .line 255
    .line 256
    .line 257
    mul-float v3, v3, v1

    .line 258
    .line 259
    const v1, 0x3f4ccccd    # 0.8f

    .line 260
    .line 261
    .line 262
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 263
    .line 264
    .line 265
    move-result v1

    .line 266
    invoke-virtual {v0, v13, v14, v1, v7}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 267
    .line 268
    .line 269
    add-int/lit8 v11, v11, 0x1

    .line 270
    .line 271
    move-object/from16 v4, v18

    .line 272
    .line 273
    const/4 v1, 0x3

    .line 274
    const/4 v3, 0x1

    .line 275
    const/4 v9, 0x0

    .line 276
    goto/16 :goto_0

    .line 277
    .line 278
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    .line 279
    .line 280
    .line 281
    return-void

    .line 282
    nop

    .line 283
    :array_0
    .array-data 4
        0x0
        0x3f0ccccd    # 0.55f
        0x3f800000    # 1.0f
    .end array-data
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

.method public static o(Landroid/graphics/Canvas;Landroid/graphics/Path;FFFI)V
    .locals 19

    .line 1
    move/from16 v8, p5

    .line 2
    .line 3
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Canvas;->save()I

    .line 4
    .line 5
    .line 6
    invoke-virtual/range {p0 .. p1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 7
    .line 8
    .line 9
    new-instance v7, Landroid/graphics/Paint;

    .line 10
    .line 11
    const/4 v9, 0x1

    .line 12
    invoke-direct {v7, v9}, Landroid/graphics/Paint;-><init>(I)V

    .line 13
    .line 14
    .line 15
    new-instance v0, Landroid/graphics/RadialGradient;

    .line 16
    .line 17
    sub-float v3, p2, p3

    .line 18
    .line 19
    const v1, 0x3ee66666    # 0.45f

    .line 20
    .line 21
    .line 22
    mul-float v13, p4, v1

    .line 23
    .line 24
    const v10, 0x58e3f4ff

    .line 25
    .line 26
    .line 27
    const v11, 0xe3f4ff

    .line 28
    .line 29
    .line 30
    filled-new-array {v10, v11}, [I

    .line 31
    .line 32
    .line 33
    move-result-object v4

    .line 34
    sget-object v16, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 35
    .line 36
    const/4 v5, 0x0

    .line 37
    move/from16 v1, p3

    .line 38
    .line 39
    move v2, v3

    .line 40
    move v3, v13

    .line 41
    move-object/from16 v6, v16

    .line 42
    .line 43
    invoke-direct/range {v0 .. v6}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 44
    .line 45
    .line 46
    move v3, v2

    .line 47
    invoke-virtual {v7, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 48
    .line 49
    .line 50
    move/from16 v2, p3

    .line 51
    .line 52
    move v4, v3

    .line 53
    move-object/from16 v0, p0

    .line 54
    .line 55
    move-object v5, v7

    .line 56
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 57
    .line 58
    .line 59
    new-instance v0, Landroid/graphics/RadialGradient;

    .line 60
    .line 61
    filled-new-array {v10, v11}, [I

    .line 62
    .line 63
    .line 64
    move-result-object v14

    .line 65
    const/4 v15, 0x0

    .line 66
    move v12, v3

    .line 67
    move-object v10, v0

    .line 68
    move v11, v3

    .line 69
    invoke-direct/range {v10 .. v16}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5, v10}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 73
    .line 74
    .line 75
    move-object/from16 v0, p0

    .line 76
    .line 77
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 78
    .line 79
    .line 80
    move-object v10, v0

    .line 81
    sget-object v0, Lw3/G;->h:[[[F

    .line 82
    .line 83
    array-length v2, v0

    .line 84
    sub-int/2addr v2, v9

    .line 85
    invoke-static {v2, v8}, Ljava/lang/Math;->min(II)I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    const/4 v11, 0x0

    .line 90
    invoke-static {v11, v2}, Ljava/lang/Math;->max(II)I

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    aget-object v0, v0, v2

    .line 95
    .line 96
    new-instance v12, Landroid/graphics/Path;

    .line 97
    .line 98
    invoke-direct {v12}, Landroid/graphics/Path;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-virtual {v12, v1, v1}, Landroid/graphics/Path;->moveTo(FF)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v12, v3, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 105
    .line 106
    .line 107
    aget-object v2, v0, v11

    .line 108
    .line 109
    aget v3, v2, v11

    .line 110
    .line 111
    mul-float v3, v3, p4

    .line 112
    .line 113
    add-float/2addr v3, v1

    .line 114
    aget v2, v2, v9

    .line 115
    .line 116
    mul-float v2, v2, p4

    .line 117
    .line 118
    add-float/2addr v2, v1

    .line 119
    invoke-virtual {v12, v3, v2}, Landroid/graphics/Path;->lineTo(FF)V

    .line 120
    .line 121
    .line 122
    const/4 v2, 0x0

    .line 123
    :goto_0
    array-length v3, v0

    .line 124
    sub-int/2addr v3, v9

    .line 125
    if-ge v2, v3, :cond_0

    .line 126
    .line 127
    aget-object v3, v0, v2

    .line 128
    .line 129
    aget v4, v3, v11

    .line 130
    .line 131
    mul-float v4, v4, p4

    .line 132
    .line 133
    add-float/2addr v4, v1

    .line 134
    aget v3, v3, v9

    .line 135
    .line 136
    mul-float v3, v3, p4

    .line 137
    .line 138
    add-float v14, v3, v1

    .line 139
    .line 140
    add-int/2addr v2, v9

    .line 141
    aget-object v3, v0, v2

    .line 142
    .line 143
    aget v5, v3, v11

    .line 144
    .line 145
    mul-float v5, v5, p4

    .line 146
    .line 147
    add-float v17, v5, v1

    .line 148
    .line 149
    aget v3, v3, v9

    .line 150
    .line 151
    mul-float v3, v3, p4

    .line 152
    .line 153
    add-float v16, v3, v1

    .line 154
    .line 155
    sub-float v3, v4, v17

    .line 156
    .line 157
    const v5, 0x3ef5c28f    # 0.48f

    .line 158
    .line 159
    .line 160
    mul-float v3, v3, v5

    .line 161
    .line 162
    sub-float v13, v4, v3

    .line 163
    .line 164
    add-float v15, v17, v3

    .line 165
    .line 166
    move/from16 v18, v16

    .line 167
    .line 168
    invoke-virtual/range {v12 .. v18}, Landroid/graphics/Path;->cubicTo(FFFFFF)V

    .line 169
    .line 170
    .line 171
    goto :goto_0

    .line 172
    :cond_0
    invoke-virtual {v12}, Landroid/graphics/Path;->close()V

    .line 173
    .line 174
    .line 175
    new-instance v0, Landroid/graphics/Paint;

    .line 176
    .line 177
    invoke-direct {v0, v9}, Landroid/graphics/Paint;-><init>(I)V

    .line 178
    .line 179
    .line 180
    sget-object v13, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 181
    .line 182
    invoke-virtual {v0, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 183
    .line 184
    .line 185
    const v2, 0x4080b0d4

    .line 186
    .line 187
    .line 188
    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v10}, Landroid/graphics/Canvas;->save()I

    .line 192
    .line 193
    .line 194
    const v2, 0x3c75c28f    # 0.015f

    .line 195
    .line 196
    .line 197
    mul-float v2, v2, p2

    .line 198
    .line 199
    const/high16 v3, 0x3f800000    # 1.0f

    .line 200
    .line 201
    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    const/4 v3, 0x0

    .line 206
    invoke-virtual {v10, v3, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {v10, v12, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {v10}, Landroid/graphics/Canvas;->restore()V

    .line 213
    .line 214
    .line 215
    new-instance v14, Landroid/graphics/Paint;

    .line 216
    .line 217
    invoke-direct {v14, v9}, Landroid/graphics/Paint;-><init>(I)V

    .line 218
    .line 219
    .line 220
    invoke-virtual {v14, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 221
    .line 222
    .line 223
    new-instance v0, Landroid/graphics/LinearGradient;

    .line 224
    .line 225
    const v2, 0x3e8f5c29    # 0.28f

    .line 226
    .line 227
    .line 228
    mul-float v2, v2, p4

    .line 229
    .line 230
    add-float v4, v2, v1

    .line 231
    .line 232
    const v2, -0x170b04

    .line 233
    .line 234
    .line 235
    const/4 v3, -0x1

    .line 236
    const v5, -0x70301

    .line 237
    .line 238
    .line 239
    filled-new-array {v3, v5, v2}, [I

    .line 240
    .line 241
    .line 242
    move-result-object v5

    .line 243
    const/4 v2, 0x3

    .line 244
    new-array v6, v2, [F

    .line 245
    .line 246
    fill-array-data v6, :array_0

    .line 247
    .line 248
    .line 249
    sget-object v7, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 250
    .line 251
    const/4 v1, 0x0

    .line 252
    const/4 v3, 0x0

    .line 253
    move/from16 v2, p3

    .line 254
    .line 255
    invoke-direct/range {v0 .. v7}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v14, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 259
    .line 260
    .line 261
    invoke-virtual {v10, v12, v14}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 262
    .line 263
    .line 264
    new-instance v4, Landroid/graphics/Paint;

    .line 265
    .line 266
    invoke-direct {v4, v9}, Landroid/graphics/Paint;-><init>(I)V

    .line 267
    .line 268
    .line 269
    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 270
    .line 271
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 272
    .line 273
    .line 274
    sget-object v0, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 275
    .line 276
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 277
    .line 278
    .line 279
    const v0, -0x11000001

    .line 280
    .line 281
    .line 282
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 283
    .line 284
    .line 285
    new-instance v5, Landroid/graphics/Paint;

    .line 286
    .line 287
    invoke-direct {v5, v9}, Landroid/graphics/Paint;-><init>(I)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v5, v13}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 291
    .line 292
    .line 293
    const v0, -0x1f000001

    .line 294
    .line 295
    .line 296
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 297
    .line 298
    .line 299
    sget-object v0, Lw3/G;->i:[[[F

    .line 300
    .line 301
    array-length v1, v0

    .line 302
    sub-int/2addr v1, v9

    .line 303
    invoke-static {v1, v8}, Ljava/lang/Math;->min(II)I

    .line 304
    .line 305
    .line 306
    move-result v1

    .line 307
    invoke-static {v11, v1}, Ljava/lang/Math;->max(II)I

    .line 308
    .line 309
    .line 310
    move-result v1

    .line 311
    aget-object v6, v0, v1

    .line 312
    .line 313
    array-length v7, v6

    .line 314
    const/4 v8, 0x0

    .line 315
    :goto_1
    if-ge v8, v7, :cond_1

    .line 316
    .line 317
    aget-object v0, v6, v8

    .line 318
    .line 319
    aget v1, v0, v11

    .line 320
    .line 321
    mul-float v1, v1, p4

    .line 322
    .line 323
    add-float v1, v1, p3

    .line 324
    .line 325
    aget v2, v0, v9

    .line 326
    .line 327
    mul-float v2, v2, p4

    .line 328
    .line 329
    add-float v2, v2, p3

    .line 330
    .line 331
    const/4 v3, 0x2

    .line 332
    aget v0, v0, v3

    .line 333
    .line 334
    mul-float v0, v0, p4

    .line 335
    .line 336
    const v3, 0x3fe66666    # 1.8f

    .line 337
    .line 338
    .line 339
    invoke-static {v3, v0}, Ljava/lang/Math;->max(FF)F

    .line 340
    .line 341
    .line 342
    move-result v3

    .line 343
    move-object v0, v10

    .line 344
    invoke-static/range {v0 .. v5}, Lw3/G;->p(Landroid/graphics/Canvas;FFFLandroid/graphics/Paint;Landroid/graphics/Paint;)V

    .line 345
    .line 346
    .line 347
    add-int/2addr v8, v9

    .line 348
    move-object/from16 v10, p0

    .line 349
    .line 350
    goto :goto_1

    .line 351
    :cond_1
    invoke-virtual/range {p0 .. p0}, Landroid/graphics/Canvas;->restore()V

    .line 352
    .line 353
    .line 354
    return-void

    .line 355
    :array_0
    .array-data 4
        0x0
        0x3f1eb852    # 0.62f
        0x3f800000    # 1.0f
    .end array-data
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
.end method

.method public static p(Landroid/graphics/Canvas;FFFLandroid/graphics/Paint;Landroid/graphics/Paint;)V
    .locals 16

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p2

    .line 4
    .line 5
    const v2, 0x3e3851ec    # 0.18f

    .line 6
    .line 7
    .line 8
    mul-float v2, v2, p3

    .line 9
    .line 10
    const/high16 v3, 0x3f800000    # 1.0f

    .line 11
    .line 12
    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    move-object/from16 v8, p4

    .line 17
    .line 18
    invoke-virtual {v8, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 19
    .line 20
    .line 21
    const/4 v2, 0x0

    .line 22
    :goto_0
    const/4 v3, 0x3

    .line 23
    if-ge v2, v3, :cond_1

    .line 24
    .line 25
    int-to-double v3, v2

    .line 26
    const-wide/high16 v5, 0x404e000000000000L    # 60.0

    .line 27
    .line 28
    mul-double v3, v3, v5

    .line 29
    .line 30
    invoke-static {v3, v4}, Ljava/lang/Math;->toRadians(D)D

    .line 31
    .line 32
    .line 33
    move-result-wide v9

    .line 34
    invoke-static {v9, v10}, Ljava/lang/Math;->cos(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide v3

    .line 38
    double-to-float v3, v3

    .line 39
    mul-float v11, v3, p3

    .line 40
    .line 41
    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    .line 42
    .line 43
    .line 44
    move-result-wide v3

    .line 45
    double-to-float v3, v3

    .line 46
    mul-float v12, v3, p3

    .line 47
    .line 48
    sub-float v4, v0, v11

    .line 49
    .line 50
    sub-float v5, v1, v12

    .line 51
    .line 52
    add-float v6, v0, v11

    .line 53
    .line 54
    add-float v7, v1, v12

    .line 55
    .line 56
    move-object/from16 v3, p0

    .line 57
    .line 58
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 59
    .line 60
    .line 61
    const/high16 v3, 0x40a00000    # 5.0f

    .line 62
    .line 63
    cmpl-float v3, p3, v3

    .line 64
    .line 65
    if-ltz v3, :cond_0

    .line 66
    .line 67
    const v3, 0x3f147ae1    # 0.58f

    .line 68
    .line 69
    .line 70
    mul-float v11, v11, v3

    .line 71
    .line 72
    mul-float v12, v12, v3

    .line 73
    .line 74
    const v3, 0x3e8f5c29    # 0.28f

    .line 75
    .line 76
    .line 77
    mul-float v3, v3, p3

    .line 78
    .line 79
    const-wide v4, 0x4046800000000000L    # 45.0

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 85
    .line 86
    .line 87
    move-result-wide v6

    .line 88
    add-double/2addr v6, v9

    .line 89
    invoke-static {v4, v5}, Ljava/lang/Math;->toRadians(D)D

    .line 90
    .line 91
    .line 92
    move-result-wide v4

    .line 93
    sub-double/2addr v9, v4

    .line 94
    invoke-static {v6, v7}, Ljava/lang/Math;->cos(D)D

    .line 95
    .line 96
    .line 97
    move-result-wide v4

    .line 98
    double-to-float v4, v4

    .line 99
    mul-float v13, v4, v3

    .line 100
    .line 101
    invoke-static {v6, v7}, Ljava/lang/Math;->sin(D)D

    .line 102
    .line 103
    .line 104
    move-result-wide v4

    .line 105
    double-to-float v4, v4

    .line 106
    mul-float v14, v4, v3

    .line 107
    .line 108
    invoke-static {v9, v10}, Ljava/lang/Math;->cos(D)D

    .line 109
    .line 110
    .line 111
    move-result-wide v4

    .line 112
    double-to-float v4, v4

    .line 113
    mul-float v15, v4, v3

    .line 114
    .line 115
    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    .line 116
    .line 117
    .line 118
    move-result-wide v4

    .line 119
    double-to-float v4, v4

    .line 120
    mul-float v9, v4, v3

    .line 121
    .line 122
    add-float v4, v0, v11

    .line 123
    .line 124
    add-float v5, v1, v12

    .line 125
    .line 126
    add-float v6, v4, v13

    .line 127
    .line 128
    add-float v7, v5, v14

    .line 129
    .line 130
    move-object/from16 v3, p0

    .line 131
    .line 132
    move-object/from16 v8, p4

    .line 133
    .line 134
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 135
    .line 136
    .line 137
    add-float v6, v4, v15

    .line 138
    .line 139
    add-float v7, v5, v9

    .line 140
    .line 141
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 142
    .line 143
    .line 144
    sub-float v4, v0, v11

    .line 145
    .line 146
    sub-float v5, v1, v12

    .line 147
    .line 148
    sub-float v6, v4, v13

    .line 149
    .line 150
    sub-float v7, v5, v14

    .line 151
    .line 152
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 153
    .line 154
    .line 155
    sub-float v6, v4, v15

    .line 156
    .line 157
    sub-float v7, v5, v9

    .line 158
    .line 159
    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawLine(FFFFLandroid/graphics/Paint;)V

    .line 160
    .line 161
    .line 162
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 163
    .line 164
    move-object/from16 v8, p4

    .line 165
    .line 166
    goto/16 :goto_0

    .line 167
    .line 168
    :cond_1
    const v2, 0x3e2e147b    # 0.17f

    .line 169
    .line 170
    .line 171
    mul-float v2, v2, p3

    .line 172
    .line 173
    const v3, 0x3f4ccccd    # 0.8f

    .line 174
    .line 175
    .line 176
    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    .line 177
    .line 178
    .line 179
    move-result v2

    .line 180
    move-object/from16 v3, p0

    .line 181
    .line 182
    move-object/from16 v4, p5

    .line 183
    .line 184
    invoke-virtual {v3, v0, v1, v2, v4}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 185
    .line 186
    .line 187
    return-void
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
.end method

.method public static q(Landroid/graphics/Canvas;FFFLandroid/graphics/Paint;)V
    .locals 11

    .line 1
    new-instance v0, Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    .line 4
    .line 5
    .line 6
    const/high16 v1, 0x3e800000    # 0.25f

    .line 7
    .line 8
    mul-float v1, v1, p3

    .line 9
    .line 10
    sub-float v2, p2, v1

    .line 11
    .line 12
    invoke-virtual {v0, p1, v2}, Landroid/graphics/Path;->moveTo(FF)V

    .line 13
    .line 14
    .line 15
    const v3, 0x3ee66666    # 0.45f

    .line 16
    .line 17
    .line 18
    mul-float v3, v3, p3

    .line 19
    .line 20
    add-float v4, p1, v3

    .line 21
    .line 22
    const v5, 0x3f0ccccd    # 0.55f

    .line 23
    .line 24
    .line 25
    mul-float v5, v5, p3

    .line 26
    .line 27
    sub-float v6, p2, v5

    .line 28
    .line 29
    add-float v7, p1, p3

    .line 30
    .line 31
    const v8, 0x3d4ccccd    # 0.05f

    .line 32
    .line 33
    .line 34
    mul-float v8, v8, p3

    .line 35
    .line 36
    sub-float v8, p2, v8

    .line 37
    .line 38
    invoke-virtual {v0, v4, v6, v7, v8}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 39
    .line 40
    .line 41
    add-float v4, p1, v5

    .line 42
    .line 43
    const v7, 0x3e19999a    # 0.15f

    .line 44
    .line 45
    .line 46
    mul-float v7, v7, p3

    .line 47
    .line 48
    add-float/2addr v7, p2

    .line 49
    const v9, 0x3e6147ae    # 0.22f

    .line 50
    .line 51
    .line 52
    mul-float v9, v9, p3

    .line 53
    .line 54
    add-float v10, p1, v9

    .line 55
    .line 56
    add-float/2addr v1, p2

    .line 57
    invoke-virtual {v0, v4, v7, v10, v1}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 58
    .line 59
    .line 60
    const v4, 0x3df5c28f    # 0.12f

    .line 61
    .line 62
    .line 63
    mul-float v4, v4, p3

    .line 64
    .line 65
    add-float/2addr v4, p2

    .line 66
    invoke-virtual {v0, p1, v4}, Landroid/graphics/Path;->lineTo(FF)V

    .line 67
    .line 68
    .line 69
    sub-float p2, p1, v9

    .line 70
    .line 71
    invoke-virtual {v0, p2, v1}, Landroid/graphics/Path;->lineTo(FF)V

    .line 72
    .line 73
    .line 74
    sub-float p2, p1, v5

    .line 75
    .line 76
    sub-float p3, p1, p3

    .line 77
    .line 78
    invoke-virtual {v0, p2, v7, p3, v8}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 79
    .line 80
    .line 81
    sub-float p2, p1, v3

    .line 82
    .line 83
    invoke-virtual {v0, p2, v6, p1, v2}, Landroid/graphics/Path;->quadTo(FFFF)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v0}, Landroid/graphics/Path;->close()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, v0, p4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 90
    .line 91
    .line 92
    return-void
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

.method public static r(II)I
    .locals 2

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x2

    .line 3
    if-eq p1, v0, :cond_1

    .line 4
    .line 5
    if-ne p1, v1, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/16 p0, 0xff

    .line 9
    .line 10
    return p0

    .line 11
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 12
    if-ne p0, p1, :cond_2

    .line 13
    .line 14
    sget p0, Lw3/G;->a:I

    .line 15
    .line 16
    return p0

    .line 17
    :cond_2
    if-ne p0, v1, :cond_3

    .line 18
    .line 19
    const p0, 0x436fb333    # 239.7f

    .line 20
    .line 21
    .line 22
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0

    .line 27
    :cond_3
    const/4 p1, 0x6

    .line 28
    if-ne p0, p1, :cond_4

    .line 29
    .line 30
    const p0, 0x4358c000    # 216.75f

    .line 31
    .line 32
    .line 33
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_4
    sget p0, Lw3/G;->b:I

    .line 39
    .line 40
    return p0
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

.method public static s(IIIFI)Landroid/graphics/Bitmap;
    .locals 18

    .line 1
    move/from16 v0, p1

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    move/from16 v5, p4

    .line 6
    .line 7
    and-int/lit8 v2, p0, 0xf

    .line 8
    .line 9
    int-to-long v2, v2

    .line 10
    const/16 v4, 0x38

    .line 11
    .line 12
    shl-long/2addr v2, v4

    .line 13
    const v4, 0xffffff

    .line 14
    .line 15
    .line 16
    and-int v4, p2, v4

    .line 17
    .line 18
    int-to-long v6, v4

    .line 19
    const/16 v4, 0x20

    .line 20
    .line 21
    shl-long/2addr v6, v4

    .line 22
    or-long/2addr v2, v6

    .line 23
    and-int/lit16 v4, v5, 0xff

    .line 24
    .line 25
    int-to-long v6, v4

    .line 26
    const/16 v4, 0x10

    .line 27
    .line 28
    shl-long/2addr v6, v4

    .line 29
    or-long/2addr v2, v6

    .line 30
    int-to-long v6, v0

    .line 31
    const-wide/32 v8, 0xffff

    .line 32
    .line 33
    .line 34
    and-long/2addr v6, v8

    .line 35
    or-long/2addr v6, v2

    .line 36
    sget-object v2, Lw3/G;->c:Landroid/util/LruCache;

    .line 37
    .line 38
    monitor-enter v2

    .line 39
    :try_start_0
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    invoke-virtual {v2, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    check-cast v3, Landroid/graphics/Bitmap;

    .line 48
    .line 49
    if-eqz v3, :cond_0

    .line 50
    .line 51
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 52
    .line 53
    .line 54
    move-result v4

    .line 55
    if-nez v4, :cond_0

    .line 56
    .line 57
    monitor-exit v2

    .line 58
    return-object v3

    .line 59
    :catchall_0
    move-exception v0

    .line 60
    goto/16 :goto_5

    .line 61
    .line 62
    :cond_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 63
    const/4 v8, 0x0

    .line 64
    :try_start_1
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 65
    .line 66
    invoke-static {v0, v0, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 67
    .line 68
    .line 69
    move-result-object v9

    .line 70
    new-instance v2, Landroid/graphics/Canvas;

    .line 71
    .line 72
    invoke-direct {v2, v9}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 73
    .line 74
    .line 75
    int-to-float v0, v0

    .line 76
    const v3, 0x3c656042    # 0.014f

    .line 77
    .line 78
    .line 79
    mul-float v3, v3, v0

    .line 80
    .line 81
    const/high16 v4, 0x3f800000    # 1.0f

    .line 82
    .line 83
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 84
    .line 85
    .line 86
    move-result v11

    .line 87
    const/high16 v3, 0x40000000    # 2.0f

    .line 88
    .line 89
    mul-float v3, v3, v11

    .line 90
    .line 91
    sub-float v3, v0, v3

    .line 92
    .line 93
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 94
    .line 95
    .line 96
    move-result v3

    .line 97
    invoke-static {v4, v1}, Ljava/lang/Math;->min(FF)F

    .line 98
    .line 99
    .line 100
    move-result v4

    .line 101
    const/4 v10, 0x0

    .line 102
    invoke-static {v10, v4}, Ljava/lang/Math;->max(FF)F

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    const/high16 v12, 0x3f000000    # 0.5f

    .line 107
    .line 108
    mul-float v13, v0, v12

    .line 109
    .line 110
    mul-float v13, v13, v4

    .line 111
    .line 112
    sub-float/2addr v13, v11

    .line 113
    invoke-static {v10, v13}, Ljava/lang/Math;->max(FF)F

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    new-instance v10, Landroid/graphics/Path;

    .line 118
    .line 119
    invoke-direct {v10}, Landroid/graphics/Path;-><init>()V

    .line 120
    .line 121
    .line 122
    cmpg-float v12, v4, v12

    .line 123
    .line 124
    if-gtz v12, :cond_1

    .line 125
    .line 126
    sub-float v13, v0, v11

    .line 127
    .line 128
    sget-object v15, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 129
    .line 130
    move v12, v11

    .line 131
    move v14, v13

    .line 132
    invoke-virtual/range {v10 .. v15}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 133
    .line 134
    .line 135
    move v15, v4

    .line 136
    goto :goto_0

    .line 137
    :catchall_1
    nop

    .line 138
    goto/16 :goto_3

    .line 139
    .line 140
    :cond_1
    sub-float v13, v0, v11

    .line 141
    .line 142
    move v12, v11

    .line 143
    move v14, v13

    .line 144
    move/from16 v16, v4

    .line 145
    .line 146
    move v15, v4

    .line 147
    invoke-static/range {v10 .. v16}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 148
    .line 149
    .line 150
    :goto_0
    packed-switch p0, :pswitch_data_0

    .line 151
    .line 152
    .line 153
    :goto_1
    move-object v0, v2

    .line 154
    goto :goto_2

    .line 155
    :pswitch_0
    invoke-static {v2, v10, v0, v11, v3}, Lw3/G;->i(Landroid/graphics/Canvas;Landroid/graphics/Path;FFF)V

    .line 156
    .line 157
    .line 158
    goto :goto_1

    .line 159
    :pswitch_1
    invoke-static {v2, v0, v11, v15}, Lw3/G;->m(Landroid/graphics/Canvas;FFF)V

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :pswitch_2
    invoke-static {v2, v10, v11, v3, v5}, Lw3/G;->n(Landroid/graphics/Canvas;Landroid/graphics/Path;FFI)V

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :pswitch_3
    invoke-static {v2, v10, v11, v3, v5}, Lw3/G;->a(Landroid/graphics/Canvas;Landroid/graphics/Path;FFI)V

    .line 168
    .line 169
    .line 170
    goto :goto_1

    .line 171
    :pswitch_4
    move-object v1, v2

    .line 172
    move v2, v0

    .line 173
    move-object v0, v1

    .line 174
    move v4, v3

    .line 175
    move-object v1, v10

    .line 176
    move v3, v11

    .line 177
    move v5, v15

    .line 178
    invoke-static/range {v0 .. v5}, Lw3/G;->l(Landroid/graphics/Canvas;Landroid/graphics/Path;FFFF)V

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :pswitch_5
    move-object/from16 v17, v2

    .line 183
    .line 184
    move v2, v0

    .line 185
    move-object/from16 v0, v17

    .line 186
    .line 187
    invoke-static {v0, v2, v1, v5}, Lw3/G;->b(Landroid/graphics/Canvas;FFI)V

    .line 188
    .line 189
    .line 190
    goto :goto_2

    .line 191
    :pswitch_6
    move-object v4, v2

    .line 192
    move v2, v0

    .line 193
    move-object v0, v4

    .line 194
    move v4, v3

    .line 195
    invoke-static {v0, v10, v2, v11, v4}, Lw3/G;->g(Landroid/graphics/Canvas;Landroid/graphics/Path;FFF)V

    .line 196
    .line 197
    .line 198
    goto :goto_2

    .line 199
    :pswitch_7
    move-object v1, v2

    .line 200
    move v2, v0

    .line 201
    move-object v0, v1

    .line 202
    move v4, v3

    .line 203
    move-object v1, v10

    .line 204
    move v3, v11

    .line 205
    invoke-static/range {v0 .. v5}, Lw3/G;->o(Landroid/graphics/Canvas;Landroid/graphics/Path;FFFI)V

    .line 206
    .line 207
    .line 208
    :goto_2
    invoke-virtual {v0, v8}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 209
    .line 210
    .line 211
    move-object v8, v9

    .line 212
    :goto_3
    if-eqz v8, :cond_2

    .line 213
    .line 214
    sget-object v1, Lw3/G;->c:Landroid/util/LruCache;

    .line 215
    .line 216
    monitor-enter v1

    .line 217
    :try_start_2
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 218
    .line 219
    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v1, v0, v8}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    .line 223
    .line 224
    monitor-exit v1

    .line 225
    goto :goto_4

    .line 226
    :catchall_2
    move-exception v0

    .line 227
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 228
    throw v0

    .line 229
    :cond_2
    :goto_4
    return-object v8

    .line 230
    :goto_5
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 231
    throw v0

    .line 232
    nop

    .line 233
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public static t(II)I
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x6

    .line 3
    const v2, 0x7fffffff

    .line 4
    .line 5
    .line 6
    const v3, -0x61c8864f

    .line 7
    .line 8
    .line 9
    if-eq p0, v0, :cond_3

    .line 10
    .line 11
    const/4 v0, 0x3

    .line 12
    if-ne p0, v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v0, 0x5

    .line 16
    if-ne p0, v0, :cond_1

    .line 17
    .line 18
    mul-int v3, v3, p1

    .line 19
    .line 20
    ushr-int/lit8 p0, p1, 0x10

    .line 21
    .line 22
    xor-int/2addr p0, v3

    .line 23
    and-int/2addr p0, v2

    .line 24
    rem-int/2addr p0, v1

    .line 25
    return p0

    .line 26
    :cond_1
    if-ne p0, v1, :cond_2

    .line 27
    .line 28
    mul-int v3, v3, p1

    .line 29
    .line 30
    ushr-int/lit8 p0, p1, 0x10

    .line 31
    .line 32
    xor-int/2addr p0, v3

    .line 33
    and-int/2addr p0, v2

    .line 34
    sget-object p1, Lw3/G;->j:[[[F

    .line 35
    .line 36
    array-length p1, p1

    .line 37
    rem-int/2addr p0, p1

    .line 38
    return p0

    .line 39
    :cond_2
    const/4 p0, 0x0

    .line 40
    return p0

    .line 41
    :cond_3
    :goto_0
    mul-int v3, v3, p1

    .line 42
    .line 43
    ushr-int/lit8 p0, p1, 0x10

    .line 44
    .line 45
    xor-int/2addr p0, v3

    .line 46
    and-int/2addr p0, v2

    .line 47
    rem-int/2addr p0, v1

    .line 48
    return p0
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

.method public static u()V
    .locals 5

    .line 1
    sget-object v0, Lw3/G;->c:Landroid/util/LruCache;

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
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 8
    sget-object v1, Lw3/G;->e:Ljava/lang/Object;

    .line 9
    .line 10
    monitor-enter v1

    .line 11
    const/4 v0, 0x0

    .line 12
    :goto_0
    :try_start_1
    sget-object v2, Lw3/G;->d:[Landroid/graphics/Bitmap;

    .line 13
    .line 14
    array-length v3, v2

    .line 15
    if-ge v0, v3, :cond_1

    .line 16
    .line 17
    aget-object v3, v2, v0

    .line 18
    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 22
    .line 23
    .line 24
    move-result v4

    .line 25
    if-nez v4, :cond_0

    .line 26
    .line 27
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V

    .line 28
    .line 29
    .line 30
    goto :goto_1

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto :goto_2

    .line 33
    :cond_0
    :goto_1
    const/4 v3, 0x0

    .line 34
    aput-object v3, v2, v0

    .line 35
    .line 36
    add-int/lit8 v0, v0, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    monitor-exit v1

    .line 40
    return-void

    .line 41
    :goto_2
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw v0

    .line 43
    :catchall_1
    move-exception v1

    .line 44
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 45
    throw v1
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
