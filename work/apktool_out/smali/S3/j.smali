.class public final LS3/j;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final v:Ljava/util/regex/Pattern;

.field public static final w:[I

.field public static final x:[Ljava/lang/String;


# instance fields
.field public final a:Lw3/k0;

.field public final b:Ljava/util/Random;

.field public final c:Ljava/util/ArrayList;

.field public volatile d:Z

.field public final e:Ljava/util/ArrayList;

.field public final f:Ljava/util/LinkedHashSet;

.field public final g:Ljava/util/HashMap;

.field public final h:Ljava/util/HashMap;

.field public final i:Ljava/util/HashMap;

.field public final j:Ljava/util/HashMap;

.field public k:Z

.field public l:Ljava/lang/String;

.field public m:Ljava/lang/String;

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:I

.field public u:Z


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .line 1
    const-string v0, "id=\"entry-([a-zA-Z0-9_-]{20,})\".*?<div class=\"flip-entry-title\">([^<]+)</div>"

    .line 2
    .line 3
    const/16 v1, 0x20

    .line 4
    .line 5
    invoke-static {v0, v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sput-object v0, LS3/j;->v:Ljava/util/regex/Pattern;

    .line 10
    .line 11
    const/4 v0, 0x2

    .line 12
    const/4 v2, 0x4

    .line 13
    const/4 v3, 0x5

    .line 14
    const/4 v4, 0x6

    .line 15
    const/4 v5, 0x7

    .line 16
    const/16 v6, 0xb

    .line 17
    .line 18
    const/16 v7, 0xb3

    .line 19
    .line 20
    const/16 v8, 0xa

    .line 21
    .line 22
    new-array v9, v8, [I

    .line 23
    .line 24
    fill-array-data v9, :array_0

    .line 25
    .line 26
    .line 27
    sput-object v9, LS3/j;->w:[I

    .line 28
    .line 29
    const/16 v9, 0xd6

    .line 30
    .line 31
    new-array v9, v9, [Ljava/lang/String;

    .line 32
    .line 33
    const-string v10, "art"

    .line 34
    .line 35
    const/4 v11, 0x0

    .line 36
    aput-object v10, v9, v11

    .line 37
    .line 38
    const-string v10, "artwork"

    .line 39
    .line 40
    const/4 v11, 0x1

    .line 41
    aput-object v10, v9, v11

    .line 42
    .line 43
    const-string v10, "paint"

    .line 44
    .line 45
    aput-object v10, v9, v0

    .line 46
    .line 47
    const-string v0, "painted"

    .line 48
    .line 49
    const/4 v10, 0x3

    .line 50
    aput-object v0, v9, v10

    .line 51
    .line 52
    const-string v0, "painting"

    .line 53
    .line 54
    aput-object v0, v9, v2

    .line 55
    .line 56
    const-string v0, "paintings"

    .line 57
    .line 58
    aput-object v0, v9, v3

    .line 59
    .line 60
    const-string v0, "painter"

    .line 61
    .line 62
    aput-object v0, v9, v4

    .line 63
    .line 64
    const-string v0, "watercolor"

    .line 65
    .line 66
    aput-object v0, v9, v5

    .line 67
    .line 68
    const-string v0, "watercolour"

    .line 69
    .line 70
    const/16 v2, 0x8

    .line 71
    .line 72
    aput-object v0, v9, v2

    .line 73
    .line 74
    const-string v0, "oil"

    .line 75
    .line 76
    const/16 v2, 0x9

    .line 77
    .line 78
    aput-object v0, v9, v2

    .line 79
    .line 80
    const-string v0, "acrylic"

    .line 81
    .line 82
    aput-object v0, v9, v8

    .line 83
    .line 84
    const-string v0, "pastel"

    .line 85
    .line 86
    aput-object v0, v9, v6

    .line 87
    .line 88
    const-string v0, "charcoal"

    .line 89
    .line 90
    const/16 v2, 0xc

    .line 91
    .line 92
    aput-object v0, v9, v2

    .line 93
    .line 94
    const-string v0, "ink"

    .line 95
    .line 96
    const/16 v2, 0xd

    .line 97
    .line 98
    aput-object v0, v9, v2

    .line 99
    .line 100
    const-string v0, "canvas"

    .line 101
    .line 102
    const/16 v2, 0xe

    .line 103
    .line 104
    aput-object v0, v9, v2

    .line 105
    .line 106
    const-string v0, "fresco"

    .line 107
    .line 108
    const/16 v2, 0xf

    .line 109
    .line 110
    aput-object v0, v9, v2

    .line 111
    .line 112
    const-string v0, "mural"

    .line 113
    .line 114
    const/16 v2, 0x10

    .line 115
    .line 116
    aput-object v0, v9, v2

    .line 117
    .line 118
    const-string v0, "mosaic"

    .line 119
    .line 120
    const/16 v2, 0x11

    .line 121
    .line 122
    aput-object v0, v9, v2

    .line 123
    .line 124
    const-string v0, "tapestry"

    .line 125
    .line 126
    const/16 v2, 0x12

    .line 127
    .line 128
    aput-object v0, v9, v2

    .line 129
    .line 130
    const-string v0, "lithograph"

    .line 131
    .line 132
    const/16 v2, 0x13

    .line 133
    .line 134
    aput-object v0, v9, v2

    .line 135
    .line 136
    const-string v0, "engraving"

    .line 137
    .line 138
    const/16 v2, 0x14

    .line 139
    .line 140
    aput-object v0, v9, v2

    .line 141
    .line 142
    const-string v0, "drawing"

    .line 143
    .line 144
    const/16 v2, 0x15

    .line 145
    .line 146
    aput-object v0, v9, v2

    .line 147
    .line 148
    const-string v0, "drawings"

    .line 149
    .line 150
    const/16 v2, 0x16

    .line 151
    .line 152
    aput-object v0, v9, v2

    .line 153
    .line 154
    const-string v0, "sketch"

    .line 155
    .line 156
    const/16 v2, 0x17

    .line 157
    .line 158
    aput-object v0, v9, v2

    .line 159
    .line 160
    const-string v0, "illustration"

    .line 161
    .line 162
    const/16 v2, 0x18

    .line 163
    .line 164
    aput-object v0, v9, v2

    .line 165
    .line 166
    const-string v0, "cartoon"

    .line 167
    .line 168
    const/16 v2, 0x19

    .line 169
    .line 170
    aput-object v0, v9, v2

    .line 171
    .line 172
    const-string v0, "anime"

    .line 173
    .line 174
    const/16 v2, 0x1a

    .line 175
    .line 176
    aput-object v0, v9, v2

    .line 177
    .line 178
    const-string v0, "comic"

    .line 179
    .line 180
    const/16 v2, 0x1b

    .line 181
    .line 182
    aput-object v0, v9, v2

    .line 183
    .line 184
    const-string v0, "vector"

    .line 185
    .line 186
    const/16 v2, 0x1c

    .line 187
    .line 188
    aput-object v0, v9, v2

    .line 189
    .line 190
    const-string v0, "clipart"

    .line 191
    .line 192
    const/16 v2, 0x1d

    .line 193
    .line 194
    aput-object v0, v9, v2

    .line 195
    .line 196
    const-string v0, "render"

    .line 197
    .line 198
    const/16 v2, 0x1e

    .line 199
    .line 200
    aput-object v0, v9, v2

    .line 201
    .line 202
    const-string v0, "cgi"

    .line 203
    .line 204
    const/16 v2, 0x1f

    .line 205
    .line 206
    aput-object v0, v9, v2

    .line 207
    .line 208
    const-string v0, "abstract"

    .line 209
    .line 210
    aput-object v0, v9, v1

    .line 211
    .line 212
    const-string v0, "collage"

    .line 213
    .line 214
    const/16 v1, 0x21

    .line 215
    .line 216
    aput-object v0, v9, v1

    .line 217
    .line 218
    const-string v0, "statue"

    .line 219
    .line 220
    const/16 v1, 0x22

    .line 221
    .line 222
    aput-object v0, v9, v1

    .line 223
    .line 224
    const-string v0, "sculpture"

    .line 225
    .line 226
    const/16 v1, 0x23

    .line 227
    .line 228
    aput-object v0, v9, v1

    .line 229
    .line 230
    const-string v0, "monument"

    .line 231
    .line 232
    const/16 v1, 0x24

    .line 233
    .line 234
    aput-object v0, v9, v1

    .line 235
    .line 236
    const-string v0, "museum"

    .line 237
    .line 238
    const/16 v1, 0x25

    .line 239
    .line 240
    aput-object v0, v9, v1

    .line 241
    .line 242
    const-string v0, "gallery"

    .line 243
    .line 244
    const/16 v1, 0x26

    .line 245
    .line 246
    aput-object v0, v9, v1

    .line 247
    .line 248
    const-string v0, "poster"

    .line 249
    .line 250
    const/16 v1, 0x27

    .line 251
    .line 252
    aput-object v0, v9, v1

    .line 253
    .line 254
    const-string v0, "map"

    .line 255
    .line 256
    const/16 v1, 0x28

    .line 257
    .line 258
    aput-object v0, v9, v1

    .line 259
    .line 260
    const-string v0, "chart"

    .line 261
    .line 262
    const/16 v1, 0x29

    .line 263
    .line 264
    aput-object v0, v9, v1

    .line 265
    .line 266
    const-string v0, "diagram"

    .line 267
    .line 268
    const/16 v1, 0x2a

    .line 269
    .line 270
    aput-object v0, v9, v1

    .line 271
    .line 272
    const-string v0, "screenshot"

    .line 273
    .line 274
    const/16 v1, 0x2b

    .line 275
    .line 276
    aput-object v0, v9, v1

    .line 277
    .line 278
    const-string v0, "graffiti"

    .line 279
    .line 280
    const/16 v1, 0x2c

    .line 281
    .line 282
    aput-object v0, v9, v1

    .line 283
    .line 284
    const-string v0, "sign"

    .line 285
    .line 286
    const/16 v1, 0x2d

    .line 287
    .line 288
    aput-object v0, v9, v1

    .line 289
    .line 290
    const-string v0, "signboard"

    .line 291
    .line 292
    const/16 v1, 0x2e

    .line 293
    .line 294
    aput-object v0, v9, v1

    .line 295
    .line 296
    const-string v0, "logo"

    .line 297
    .line 298
    const/16 v1, 0x2f

    .line 299
    .line 300
    aput-object v0, v9, v1

    .line 301
    .line 302
    const-string v0, "flag"

    .line 303
    .line 304
    const/16 v1, 0x30

    .line 305
    .line 306
    aput-object v0, v9, v1

    .line 307
    .line 308
    const-string v0, "text"

    .line 309
    .line 310
    const/16 v1, 0x31

    .line 311
    .line 312
    aput-object v0, v9, v1

    .line 313
    .line 314
    const-string v0, "book"

    .line 315
    .line 316
    const/16 v1, 0x32

    .line 317
    .line 318
    aput-object v0, v9, v1

    .line 319
    .line 320
    const-string v0, "postcard"

    .line 321
    .line 322
    const/16 v1, 0x33

    .line 323
    .line 324
    aput-object v0, v9, v1

    .line 325
    .line 326
    const-string v0, "person"

    .line 327
    .line 328
    const/16 v1, 0x34

    .line 329
    .line 330
    aput-object v0, v9, v1

    .line 331
    .line 332
    const-string v0, "people"

    .line 333
    .line 334
    const/16 v1, 0x35

    .line 335
    .line 336
    aput-object v0, v9, v1

    .line 337
    .line 338
    const-string v0, "human"

    .line 339
    .line 340
    const/16 v1, 0x36

    .line 341
    .line 342
    aput-object v0, v9, v1

    .line 343
    .line 344
    const-string v0, "man"

    .line 345
    .line 346
    const/16 v1, 0x37

    .line 347
    .line 348
    aput-object v0, v9, v1

    .line 349
    .line 350
    const-string v0, "men"

    .line 351
    .line 352
    const/16 v1, 0x38

    .line 353
    .line 354
    aput-object v0, v9, v1

    .line 355
    .line 356
    const-string v0, "woman"

    .line 357
    .line 358
    const/16 v1, 0x39

    .line 359
    .line 360
    aput-object v0, v9, v1

    .line 361
    .line 362
    const-string v0, "women"

    .line 363
    .line 364
    const/16 v1, 0x3a

    .line 365
    .line 366
    aput-object v0, v9, v1

    .line 367
    .line 368
    const-string v0, "girl"

    .line 369
    .line 370
    const/16 v1, 0x3b

    .line 371
    .line 372
    aput-object v0, v9, v1

    .line 373
    .line 374
    const-string v0, "boy"

    .line 375
    .line 376
    const/16 v1, 0x3c

    .line 377
    .line 378
    aput-object v0, v9, v1

    .line 379
    .line 380
    const-string v0, "child"

    .line 381
    .line 382
    const/16 v1, 0x3d

    .line 383
    .line 384
    aput-object v0, v9, v1

    .line 385
    .line 386
    const-string v0, "children"

    .line 387
    .line 388
    const/16 v1, 0x3e

    .line 389
    .line 390
    aput-object v0, v9, v1

    .line 391
    .line 392
    const-string v0, "kid"

    .line 393
    .line 394
    const/16 v1, 0x3f

    .line 395
    .line 396
    aput-object v0, v9, v1

    .line 397
    .line 398
    const-string v0, "kids"

    .line 399
    .line 400
    const/16 v1, 0x40

    .line 401
    .line 402
    aput-object v0, v9, v1

    .line 403
    .line 404
    const-string v0, "baby"

    .line 405
    .line 406
    const/16 v1, 0x41

    .line 407
    .line 408
    aput-object v0, v9, v1

    .line 409
    .line 410
    const-string v0, "infant"

    .line 411
    .line 412
    const/16 v1, 0x42

    .line 413
    .line 414
    aput-object v0, v9, v1

    .line 415
    .line 416
    const-string v0, "family"

    .line 417
    .line 418
    const/16 v1, 0x43

    .line 419
    .line 420
    aput-object v0, v9, v1

    .line 421
    .line 422
    const-string v0, "portrait"

    .line 423
    .line 424
    const/16 v1, 0x44

    .line 425
    .line 426
    aput-object v0, v9, v1

    .line 427
    .line 428
    const-string v0, "selfie"

    .line 429
    .line 430
    const/16 v1, 0x45

    .line 431
    .line 432
    aput-object v0, v9, v1

    .line 433
    .line 434
    const-string v0, "face"

    .line 435
    .line 436
    const/16 v1, 0x46

    .line 437
    .line 438
    aput-object v0, v9, v1

    .line 439
    .line 440
    const-string v0, "hand"

    .line 441
    .line 442
    const/16 v1, 0x47

    .line 443
    .line 444
    aput-object v0, v9, v1

    .line 445
    .line 446
    const-string v0, "hands"

    .line 447
    .line 448
    const/16 v1, 0x48

    .line 449
    .line 450
    aput-object v0, v9, v1

    .line 451
    .line 452
    const-string v0, "foot"

    .line 453
    .line 454
    const/16 v1, 0x49

    .line 455
    .line 456
    aput-object v0, v9, v1

    .line 457
    .line 458
    const-string v0, "feet"

    .line 459
    .line 460
    const/16 v1, 0x4a

    .line 461
    .line 462
    aput-object v0, v9, v1

    .line 463
    .line 464
    const-string v0, "couple"

    .line 465
    .line 466
    const/16 v1, 0x4b

    .line 467
    .line 468
    aput-object v0, v9, v1

    .line 469
    .line 470
    const-string v0, "wedding"

    .line 471
    .line 472
    const/16 v1, 0x4c

    .line 473
    .line 474
    aput-object v0, v9, v1

    .line 475
    .line 476
    const-string v0, "bride"

    .line 477
    .line 478
    const/16 v1, 0x4d

    .line 479
    .line 480
    aput-object v0, v9, v1

    .line 481
    .line 482
    const-string v0, "groom"

    .line 483
    .line 484
    const/16 v1, 0x4e

    .line 485
    .line 486
    aput-object v0, v9, v1

    .line 487
    .line 488
    const-string v0, "mother"

    .line 489
    .line 490
    const/16 v1, 0x4f

    .line 491
    .line 492
    aput-object v0, v9, v1

    .line 493
    .line 494
    const-string v0, "father"

    .line 495
    .line 496
    const/16 v1, 0x50

    .line 497
    .line 498
    aput-object v0, v9, v1

    .line 499
    .line 500
    const-string v0, "friend"

    .line 501
    .line 502
    const/16 v1, 0x51

    .line 503
    .line 504
    aput-object v0, v9, v1

    .line 505
    .line 506
    const-string v0, "friends"

    .line 507
    .line 508
    const/16 v1, 0x52

    .line 509
    .line 510
    aput-object v0, v9, v1

    .line 511
    .line 512
    const-string v0, "group"

    .line 513
    .line 514
    const/16 v1, 0x53

    .line 515
    .line 516
    aput-object v0, v9, v1

    .line 517
    .line 518
    const-string v0, "crowd"

    .line 519
    .line 520
    const/16 v1, 0x54

    .line 521
    .line 522
    aput-object v0, v9, v1

    .line 523
    .line 524
    const-string v0, "tourist"

    .line 525
    .line 526
    const/16 v1, 0x55

    .line 527
    .line 528
    aput-object v0, v9, v1

    .line 529
    .line 530
    const-string v0, "hiker"

    .line 531
    .line 532
    const/16 v1, 0x56

    .line 533
    .line 534
    aput-object v0, v9, v1

    .line 535
    .line 536
    const-string v0, "walker"

    .line 537
    .line 538
    const/16 v1, 0x57

    .line 539
    .line 540
    aput-object v0, v9, v1

    .line 541
    .line 542
    const-string v0, "runner"

    .line 543
    .line 544
    const/16 v1, 0x58

    .line 545
    .line 546
    aput-object v0, v9, v1

    .line 547
    .line 548
    const-string v0, "cyclist"

    .line 549
    .line 550
    const/16 v1, 0x59

    .line 551
    .line 552
    aput-object v0, v9, v1

    .line 553
    .line 554
    const-string v0, "skier"

    .line 555
    .line 556
    const/16 v1, 0x5a

    .line 557
    .line 558
    aput-object v0, v9, v1

    .line 559
    .line 560
    const-string v0, "surfer"

    .line 561
    .line 562
    const/16 v1, 0x5b

    .line 563
    .line 564
    aput-object v0, v9, v1

    .line 565
    .line 566
    const-string v0, "swimmer"

    .line 567
    .line 568
    const/16 v1, 0x5c

    .line 569
    .line 570
    aput-object v0, v9, v1

    .line 571
    .line 572
    const-string v0, "worker"

    .line 573
    .line 574
    const/16 v1, 0x5d

    .line 575
    .line 576
    aput-object v0, v9, v1

    .line 577
    .line 578
    const-string v0, "singer"

    .line 579
    .line 580
    const/16 v1, 0x5e

    .line 581
    .line 582
    aput-object v0, v9, v1

    .line 583
    .line 584
    const-string v0, "actor"

    .line 585
    .line 586
    const/16 v1, 0x5f

    .line 587
    .line 588
    aput-object v0, v9, v1

    .line 589
    .line 590
    const-string v0, "dancer"

    .line 591
    .line 592
    const/16 v1, 0x60

    .line 593
    .line 594
    aput-object v0, v9, v1

    .line 595
    .line 596
    const-string v0, "model"

    .line 597
    .line 598
    const/16 v1, 0x61

    .line 599
    .line 600
    aput-object v0, v9, v1

    .line 601
    .line 602
    const-string v0, "santa"

    .line 603
    .line 604
    const/16 v1, 0x62

    .line 605
    .line 606
    aput-object v0, v9, v1

    .line 607
    .line 608
    const-string v0, "parade"

    .line 609
    .line 610
    const/16 v1, 0x63

    .line 611
    .line 612
    aput-object v0, v9, v1

    .line 613
    .line 614
    const-string v0, "party"

    .line 615
    .line 616
    const/16 v1, 0x64

    .line 617
    .line 618
    aput-object v0, v9, v1

    .line 619
    .line 620
    const-string v0, "concert"

    .line 621
    .line 622
    const/16 v1, 0x65

    .line 623
    .line 624
    aput-object v0, v9, v1

    .line 625
    .line 626
    const-string v0, "grave"

    .line 627
    .line 628
    const/16 v1, 0x66

    .line 629
    .line 630
    aput-object v0, v9, v1

    .line 631
    .line 632
    const-string v0, "cemetery"

    .line 633
    .line 634
    const/16 v1, 0x67

    .line 635
    .line 636
    aput-object v0, v9, v1

    .line 637
    .line 638
    const-string v0, "graveyard"

    .line 639
    .line 640
    const/16 v1, 0x68

    .line 641
    .line 642
    aput-object v0, v9, v1

    .line 643
    .line 644
    const-string v0, "memorial"

    .line 645
    .line 646
    const/16 v1, 0x69

    .line 647
    .line 648
    aput-object v0, v9, v1

    .line 649
    .line 650
    const-string v0, "animal"

    .line 651
    .line 652
    const/16 v1, 0x6a

    .line 653
    .line 654
    aput-object v0, v9, v1

    .line 655
    .line 656
    const-string v0, "animals"

    .line 657
    .line 658
    const/16 v1, 0x6b

    .line 659
    .line 660
    aput-object v0, v9, v1

    .line 661
    .line 662
    const-string v0, "dog"

    .line 663
    .line 664
    const/16 v1, 0x6c

    .line 665
    .line 666
    aput-object v0, v9, v1

    .line 667
    .line 668
    const-string v0, "dogs"

    .line 669
    .line 670
    const/16 v1, 0x6d

    .line 671
    .line 672
    aput-object v0, v9, v1

    .line 673
    .line 674
    const-string v0, "puppy"

    .line 675
    .line 676
    const/16 v1, 0x6e

    .line 677
    .line 678
    aput-object v0, v9, v1

    .line 679
    .line 680
    const-string v0, "cat"

    .line 681
    .line 682
    const/16 v1, 0x6f

    .line 683
    .line 684
    aput-object v0, v9, v1

    .line 685
    .line 686
    const-string v0, "cats"

    .line 687
    .line 688
    const/16 v1, 0x70

    .line 689
    .line 690
    aput-object v0, v9, v1

    .line 691
    .line 692
    const-string v0, "kitten"

    .line 693
    .line 694
    const/16 v1, 0x71

    .line 695
    .line 696
    aput-object v0, v9, v1

    .line 697
    .line 698
    const-string v0, "pet"

    .line 699
    .line 700
    const/16 v1, 0x72

    .line 701
    .line 702
    aput-object v0, v9, v1

    .line 703
    .line 704
    const-string v0, "bird"

    .line 705
    .line 706
    const/16 v1, 0x73

    .line 707
    .line 708
    aput-object v0, v9, v1

    .line 709
    .line 710
    const-string v0, "birds"

    .line 711
    .line 712
    const/16 v1, 0x74

    .line 713
    .line 714
    aput-object v0, v9, v1

    .line 715
    .line 716
    const-string v0, "eagle"

    .line 717
    .line 718
    const/16 v1, 0x75

    .line 719
    .line 720
    aput-object v0, v9, v1

    .line 721
    .line 722
    const-string v0, "owl"

    .line 723
    .line 724
    const/16 v1, 0x76

    .line 725
    .line 726
    aput-object v0, v9, v1

    .line 727
    .line 728
    const-string v0, "duck"

    .line 729
    .line 730
    const/16 v1, 0x77

    .line 731
    .line 732
    aput-object v0, v9, v1

    .line 733
    .line 734
    const-string v0, "swan"

    .line 735
    .line 736
    const/16 v1, 0x78

    .line 737
    .line 738
    aput-object v0, v9, v1

    .line 739
    .line 740
    const-string v0, "goose"

    .line 741
    .line 742
    const/16 v1, 0x79

    .line 743
    .line 744
    aput-object v0, v9, v1

    .line 745
    .line 746
    const-string v0, "pigeon"

    .line 747
    .line 748
    const/16 v1, 0x7a

    .line 749
    .line 750
    aput-object v0, v9, v1

    .line 751
    .line 752
    const-string v0, "seagull"

    .line 753
    .line 754
    const/16 v1, 0x7b

    .line 755
    .line 756
    aput-object v0, v9, v1

    .line 757
    .line 758
    const-string v0, "heron"

    .line 759
    .line 760
    const/16 v1, 0x7c

    .line 761
    .line 762
    aput-object v0, v9, v1

    .line 763
    .line 764
    const-string v0, "flamingo"

    .line 765
    .line 766
    const/16 v1, 0x7d

    .line 767
    .line 768
    aput-object v0, v9, v1

    .line 769
    .line 770
    const-string v0, "parrot"

    .line 771
    .line 772
    const/16 v1, 0x7e

    .line 773
    .line 774
    aput-object v0, v9, v1

    .line 775
    .line 776
    const-string v0, "robin"

    .line 777
    .line 778
    const/16 v1, 0x7f

    .line 779
    .line 780
    aput-object v0, v9, v1

    .line 781
    .line 782
    const-string v0, "sparrow"

    .line 783
    .line 784
    const/16 v1, 0x80

    .line 785
    .line 786
    aput-object v0, v9, v1

    .line 787
    .line 788
    const-string v0, "crow"

    .line 789
    .line 790
    const/16 v1, 0x81

    .line 791
    .line 792
    aput-object v0, v9, v1

    .line 793
    .line 794
    const-string v0, "hawk"

    .line 795
    .line 796
    const/16 v1, 0x82

    .line 797
    .line 798
    aput-object v0, v9, v1

    .line 799
    .line 800
    const-string v0, "penguin"

    .line 801
    .line 802
    const/16 v1, 0x83

    .line 803
    .line 804
    aput-object v0, v9, v1

    .line 805
    .line 806
    const-string v0, "horse"

    .line 807
    .line 808
    const/16 v1, 0x84

    .line 809
    .line 810
    aput-object v0, v9, v1

    .line 811
    .line 812
    const-string v0, "horses"

    .line 813
    .line 814
    const/16 v1, 0x85

    .line 815
    .line 816
    aput-object v0, v9, v1

    .line 817
    .line 818
    const-string v0, "pony"

    .line 819
    .line 820
    const/16 v1, 0x86

    .line 821
    .line 822
    aput-object v0, v9, v1

    .line 823
    .line 824
    const-string v0, "cow"

    .line 825
    .line 826
    const/16 v1, 0x87

    .line 827
    .line 828
    aput-object v0, v9, v1

    .line 829
    .line 830
    const-string v0, "cows"

    .line 831
    .line 832
    const/16 v1, 0x88

    .line 833
    .line 834
    aput-object v0, v9, v1

    .line 835
    .line 836
    const-string v0, "cattle"

    .line 837
    .line 838
    const/16 v1, 0x89

    .line 839
    .line 840
    aput-object v0, v9, v1

    .line 841
    .line 842
    const-string v0, "bull"

    .line 843
    .line 844
    const/16 v1, 0x8a

    .line 845
    .line 846
    aput-object v0, v9, v1

    .line 847
    .line 848
    const-string v0, "sheep"

    .line 849
    .line 850
    const/16 v1, 0x8b

    .line 851
    .line 852
    aput-object v0, v9, v1

    .line 853
    .line 854
    const-string v0, "lamb"

    .line 855
    .line 856
    const/16 v1, 0x8c

    .line 857
    .line 858
    aput-object v0, v9, v1

    .line 859
    .line 860
    const-string v0, "goat"

    .line 861
    .line 862
    const/16 v1, 0x8d

    .line 863
    .line 864
    aput-object v0, v9, v1

    .line 865
    .line 866
    const-string v0, "pig"

    .line 867
    .line 868
    const/16 v1, 0x8e

    .line 869
    .line 870
    aput-object v0, v9, v1

    .line 871
    .line 872
    const-string v0, "deer"

    .line 873
    .line 874
    const/16 v1, 0x8f

    .line 875
    .line 876
    aput-object v0, v9, v1

    .line 877
    .line 878
    const-string v0, "elk"

    .line 879
    .line 880
    const/16 v1, 0x90

    .line 881
    .line 882
    aput-object v0, v9, v1

    .line 883
    .line 884
    const-string v0, "moose"

    .line 885
    .line 886
    const/16 v1, 0x91

    .line 887
    .line 888
    aput-object v0, v9, v1

    .line 889
    .line 890
    const-string v0, "reindeer"

    .line 891
    .line 892
    const/16 v1, 0x92

    .line 893
    .line 894
    aput-object v0, v9, v1

    .line 895
    .line 896
    const-string v0, "fox"

    .line 897
    .line 898
    const/16 v1, 0x93

    .line 899
    .line 900
    aput-object v0, v9, v1

    .line 901
    .line 902
    const-string v0, "wolf"

    .line 903
    .line 904
    const/16 v1, 0x94

    .line 905
    .line 906
    aput-object v0, v9, v1

    .line 907
    .line 908
    const-string v0, "bear"

    .line 909
    .line 910
    const/16 v1, 0x95

    .line 911
    .line 912
    aput-object v0, v9, v1

    .line 913
    .line 914
    const-string v0, "lion"

    .line 915
    .line 916
    const/16 v1, 0x96

    .line 917
    .line 918
    aput-object v0, v9, v1

    .line 919
    .line 920
    const-string v0, "tiger"

    .line 921
    .line 922
    const/16 v1, 0x97

    .line 923
    .line 924
    aput-object v0, v9, v1

    .line 925
    .line 926
    const-string v0, "elephant"

    .line 927
    .line 928
    const/16 v1, 0x98

    .line 929
    .line 930
    aput-object v0, v9, v1

    .line 931
    .line 932
    const-string v0, "giraffe"

    .line 933
    .line 934
    const/16 v1, 0x99

    .line 935
    .line 936
    aput-object v0, v9, v1

    .line 937
    .line 938
    const-string v0, "zebra"

    .line 939
    .line 940
    const/16 v1, 0x9a

    .line 941
    .line 942
    aput-object v0, v9, v1

    .line 943
    .line 944
    const-string v0, "monkey"

    .line 945
    .line 946
    const/16 v1, 0x9b

    .line 947
    .line 948
    aput-object v0, v9, v1

    .line 949
    .line 950
    const-string v0, "rabbit"

    .line 951
    .line 952
    const/16 v1, 0x9c

    .line 953
    .line 954
    aput-object v0, v9, v1

    .line 955
    .line 956
    const-string v0, "hare"

    .line 957
    .line 958
    const/16 v1, 0x9d

    .line 959
    .line 960
    aput-object v0, v9, v1

    .line 961
    .line 962
    const-string v0, "squirrel"

    .line 963
    .line 964
    const/16 v1, 0x9e

    .line 965
    .line 966
    aput-object v0, v9, v1

    .line 967
    .line 968
    const-string v0, "mouse"

    .line 969
    .line 970
    const/16 v1, 0x9f

    .line 971
    .line 972
    aput-object v0, v9, v1

    .line 973
    .line 974
    const-string v0, "hedgehog"

    .line 975
    .line 976
    const/16 v1, 0xa0

    .line 977
    .line 978
    aput-object v0, v9, v1

    .line 979
    .line 980
    const-string v0, "otter"

    .line 981
    .line 982
    const/16 v1, 0xa1

    .line 983
    .line 984
    aput-object v0, v9, v1

    .line 985
    .line 986
    const-string v0, "seal"

    .line 987
    .line 988
    const/16 v1, 0xa2

    .line 989
    .line 990
    aput-object v0, v9, v1

    .line 991
    .line 992
    const-string v0, "whale"

    .line 993
    .line 994
    const/16 v1, 0xa3

    .line 995
    .line 996
    aput-object v0, v9, v1

    .line 997
    .line 998
    const-string v0, "dolphin"

    .line 999
    .line 1000
    const/16 v1, 0xa4

    .line 1001
    .line 1002
    aput-object v0, v9, v1

    .line 1003
    .line 1004
    const-string v0, "shark"

    .line 1005
    .line 1006
    const/16 v1, 0xa5

    .line 1007
    .line 1008
    aput-object v0, v9, v1

    .line 1009
    .line 1010
    const-string v0, "fish"

    .line 1011
    .line 1012
    const/16 v1, 0xa6

    .line 1013
    .line 1014
    aput-object v0, v9, v1

    .line 1015
    .line 1016
    const-string v0, "turtle"

    .line 1017
    .line 1018
    const/16 v1, 0xa7

    .line 1019
    .line 1020
    aput-object v0, v9, v1

    .line 1021
    .line 1022
    const-string v0, "frog"

    .line 1023
    .line 1024
    const/16 v1, 0xa8

    .line 1025
    .line 1026
    aput-object v0, v9, v1

    .line 1027
    .line 1028
    const-string v0, "snake"

    .line 1029
    .line 1030
    const/16 v1, 0xa9

    .line 1031
    .line 1032
    aput-object v0, v9, v1

    .line 1033
    .line 1034
    const-string v0, "lizard"

    .line 1035
    .line 1036
    const/16 v1, 0xaa

    .line 1037
    .line 1038
    aput-object v0, v9, v1

    .line 1039
    .line 1040
    const-string v0, "insect"

    .line 1041
    .line 1042
    const/16 v1, 0xab

    .line 1043
    .line 1044
    aput-object v0, v9, v1

    .line 1045
    .line 1046
    const-string v0, "insects"

    .line 1047
    .line 1048
    const/16 v1, 0xac

    .line 1049
    .line 1050
    aput-object v0, v9, v1

    .line 1051
    .line 1052
    const-string v0, "bee"

    .line 1053
    .line 1054
    const/16 v1, 0xad

    .line 1055
    .line 1056
    aput-object v0, v9, v1

    .line 1057
    .line 1058
    const-string v0, "bees"

    .line 1059
    .line 1060
    const/16 v1, 0xae

    .line 1061
    .line 1062
    aput-object v0, v9, v1

    .line 1063
    .line 1064
    const-string v0, "wasp"

    .line 1065
    .line 1066
    const/16 v1, 0xaf

    .line 1067
    .line 1068
    aput-object v0, v9, v1

    .line 1069
    .line 1070
    const-string v0, "butterfly"

    .line 1071
    .line 1072
    const/16 v1, 0xb0

    .line 1073
    .line 1074
    aput-object v0, v9, v1

    .line 1075
    .line 1076
    const-string v0, "butterflies"

    .line 1077
    .line 1078
    const/16 v1, 0xb1

    .line 1079
    .line 1080
    aput-object v0, v9, v1

    .line 1081
    .line 1082
    const-string v0, "moth"

    .line 1083
    .line 1084
    const/16 v1, 0xb2

    .line 1085
    .line 1086
    aput-object v0, v9, v1

    .line 1087
    .line 1088
    const-string v0, "dragonfly"

    .line 1089
    .line 1090
    aput-object v0, v9, v7

    .line 1091
    .line 1092
    const-string v0, "beetle"

    .line 1093
    .line 1094
    const/16 v1, 0xb4

    .line 1095
    .line 1096
    aput-object v0, v9, v1

    .line 1097
    .line 1098
    const-string v0, "spider"

    .line 1099
    .line 1100
    const/16 v1, 0xb5

    .line 1101
    .line 1102
    aput-object v0, v9, v1

    .line 1103
    .line 1104
    const-string v0, "ant"

    .line 1105
    .line 1106
    const/16 v1, 0xb6

    .line 1107
    .line 1108
    aput-object v0, v9, v1

    .line 1109
    .line 1110
    const-string v0, "ladybug"

    .line 1111
    .line 1112
    const/16 v1, 0xb7

    .line 1113
    .line 1114
    aput-object v0, v9, v1

    .line 1115
    .line 1116
    const-string v0, "snail"

    .line 1117
    .line 1118
    const/16 v1, 0xb8

    .line 1119
    .line 1120
    aput-object v0, v9, v1

    .line 1121
    .line 1122
    const-string v0, "worm"

    .line 1123
    .line 1124
    const/16 v1, 0xb9

    .line 1125
    .line 1126
    aput-object v0, v9, v1

    .line 1127
    .line 1128
    const-string v0, "wildlife"

    .line 1129
    .line 1130
    const/16 v1, 0xba

    .line 1131
    .line 1132
    aput-object v0, v9, v1

    .line 1133
    .line 1134
    const-string v0, "fauna"

    .line 1135
    .line 1136
    const/16 v1, 0xbb

    .line 1137
    .line 1138
    aput-object v0, v9, v1

    .line 1139
    .line 1140
    const-string v0, "zoo"

    .line 1141
    .line 1142
    const/16 v1, 0xbc

    .line 1143
    .line 1144
    aput-object v0, v9, v1

    .line 1145
    .line 1146
    const-string v0, "flock"

    .line 1147
    .line 1148
    const/16 v1, 0xbd

    .line 1149
    .line 1150
    aput-object v0, v9, v1

    .line 1151
    .line 1152
    const-string v0, "herd"

    .line 1153
    .line 1154
    const/16 v1, 0xbe

    .line 1155
    .line 1156
    aput-object v0, v9, v1

    .line 1157
    .line 1158
    const-string v0, "indoor"

    .line 1159
    .line 1160
    const/16 v1, 0xbf

    .line 1161
    .line 1162
    aput-object v0, v9, v1

    .line 1163
    .line 1164
    const-string v0, "interior"

    .line 1165
    .line 1166
    const/16 v1, 0xc0

    .line 1167
    .line 1168
    aput-object v0, v9, v1

    .line 1169
    .line 1170
    const-string v0, "living room"

    .line 1171
    .line 1172
    const/16 v1, 0xc1

    .line 1173
    .line 1174
    aput-object v0, v9, v1

    .line 1175
    .line 1176
    const-string v0, "bedroom"

    .line 1177
    .line 1178
    const/16 v1, 0xc2

    .line 1179
    .line 1180
    aput-object v0, v9, v1

    .line 1181
    .line 1182
    const-string v0, "kitchen"

    .line 1183
    .line 1184
    const/16 v1, 0xc3

    .line 1185
    .line 1186
    aput-object v0, v9, v1

    .line 1187
    .line 1188
    const-string v0, "office"

    .line 1189
    .line 1190
    const/16 v1, 0xc4

    .line 1191
    .line 1192
    aput-object v0, v9, v1

    .line 1193
    .line 1194
    const-string v0, "classroom"

    .line 1195
    .line 1196
    const/16 v1, 0xc5

    .line 1197
    .line 1198
    aput-object v0, v9, v1

    .line 1199
    .line 1200
    const-string v0, "church"

    .line 1201
    .line 1202
    const/16 v1, 0xc6

    .line 1203
    .line 1204
    aput-object v0, v9, v1

    .line 1205
    .line 1206
    const-string v0, "cathedral"

    .line 1207
    .line 1208
    const/16 v1, 0xc7

    .line 1209
    .line 1210
    aput-object v0, v9, v1

    .line 1211
    .line 1212
    const-string v0, "shop"

    .line 1213
    .line 1214
    const/16 v1, 0xc8

    .line 1215
    .line 1216
    aput-object v0, v9, v1

    .line 1217
    .line 1218
    const-string v0, "store"

    .line 1219
    .line 1220
    const/16 v1, 0xc9

    .line 1221
    .line 1222
    aput-object v0, v9, v1

    .line 1223
    .line 1224
    const-string v0, "market"

    .line 1225
    .line 1226
    const/16 v1, 0xca

    .line 1227
    .line 1228
    aput-object v0, v9, v1

    .line 1229
    .line 1230
    const-string v0, "restaurant"

    .line 1231
    .line 1232
    const/16 v1, 0xcb

    .line 1233
    .line 1234
    aput-object v0, v9, v1

    .line 1235
    .line 1236
    const-string v0, "cafe"

    .line 1237
    .line 1238
    const/16 v1, 0xcc

    .line 1239
    .line 1240
    aput-object v0, v9, v1

    .line 1241
    .line 1242
    const-string v0, "car"

    .line 1243
    .line 1244
    const/16 v1, 0xcd

    .line 1245
    .line 1246
    aput-object v0, v9, v1

    .line 1247
    .line 1248
    const-string v0, "cars"

    .line 1249
    .line 1250
    const/16 v1, 0xce

    .line 1251
    .line 1252
    aput-object v0, v9, v1

    .line 1253
    .line 1254
    const-string v0, "truck"

    .line 1255
    .line 1256
    const/16 v1, 0xcf

    .line 1257
    .line 1258
    aput-object v0, v9, v1

    .line 1259
    .line 1260
    const-string v0, "bus"

    .line 1261
    .line 1262
    const/16 v1, 0xd0

    .line 1263
    .line 1264
    aput-object v0, v9, v1

    .line 1265
    .line 1266
    const-string v0, "train"

    .line 1267
    .line 1268
    const/16 v1, 0xd1

    .line 1269
    .line 1270
    aput-object v0, v9, v1

    .line 1271
    .line 1272
    const-string v0, "airplane"

    .line 1273
    .line 1274
    const/16 v1, 0xd2

    .line 1275
    .line 1276
    aput-object v0, v9, v1

    .line 1277
    .line 1278
    const-string v0, "aircraft"

    .line 1279
    .line 1280
    const/16 v1, 0xd3

    .line 1281
    .line 1282
    aput-object v0, v9, v1

    .line 1283
    .line 1284
    const-string v0, "boat"

    .line 1285
    .line 1286
    const/16 v1, 0xd4

    .line 1287
    .line 1288
    aput-object v0, v9, v1

    .line 1289
    .line 1290
    const-string v0, "ship"

    .line 1291
    .line 1292
    const/16 v1, 0xd5

    .line 1293
    .line 1294
    aput-object v0, v9, v1

    .line 1295
    .line 1296
    sput-object v9, LS3/j;->x:[Ljava/lang/String;

    .line 1297
    .line 1298
    return-void

    .line 1299
    :array_0
    .array-data 4
        0x2
        0x4
        0x5
        0x6
        0x7
        0xb
        0xb3
        0xe0
        0x1c1
        0xe7c
    .end array-data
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

.method public constructor <init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V
    .locals 8

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/Random;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/Random;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LS3/j;->b:Ljava/util/Random;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LS3/j;->c:Ljava/util/ArrayList;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    iput-boolean v1, p0, LS3/j;->d:Z

    .line 20
    .line 21
    new-instance v2, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v2, p0, LS3/j;->e:Ljava/util/ArrayList;

    .line 27
    .line 28
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 29
    .line 30
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 31
    .line 32
    .line 33
    iput-object v2, p0, LS3/j;->f:Ljava/util/LinkedHashSet;

    .line 34
    .line 35
    new-instance v2, Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object v2, p0, LS3/j;->g:Ljava/util/HashMap;

    .line 41
    .line 42
    new-instance v2, Ljava/util/HashMap;

    .line 43
    .line 44
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v2, p0, LS3/j;->h:Ljava/util/HashMap;

    .line 48
    .line 49
    new-instance v2, Ljava/util/HashMap;

    .line 50
    .line 51
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 52
    .line 53
    .line 54
    iput-object v2, p0, LS3/j;->i:Ljava/util/HashMap;

    .line 55
    .line 56
    new-instance v2, Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 59
    .line 60
    .line 61
    iput-object v2, p0, LS3/j;->j:Ljava/util/HashMap;

    .line 62
    .line 63
    const-string v2, "all"

    .line 64
    .line 65
    iput-object v2, p0, LS3/j;->l:Ljava/lang/String;

    .line 66
    .line 67
    const-string v3, ""

    .line 68
    .line 69
    iput-object v3, p0, LS3/j;->m:Ljava/lang/String;

    .line 70
    .line 71
    iput v1, p0, LS3/j;->n:I

    .line 72
    .line 73
    iput v1, p0, LS3/j;->o:I

    .line 74
    .line 75
    const/4 v4, 0x4

    .line 76
    iput v4, p0, LS3/j;->p:I

    .line 77
    .line 78
    const/4 v4, 0x1

    .line 79
    iput v4, p0, LS3/j;->q:I

    .line 80
    .line 81
    const v5, 0x7fffffff

    .line 82
    .line 83
    .line 84
    iput v5, p0, LS3/j;->r:I

    .line 85
    .line 86
    iput v4, p0, LS3/j;->s:I

    .line 87
    .line 88
    iput v5, p0, LS3/j;->t:I

    .line 89
    .line 90
    iput-boolean v1, p0, LS3/j;->u:Z

    .line 91
    .line 92
    new-instance v4, Lw3/k0;

    .line 93
    .line 94
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    invoke-direct {v4, v5}, Lw3/k0;-><init>(Landroid/content/Context;)V

    .line 99
    .line 100
    .line 101
    iput-object v4, p0, LS3/j;->a:Lw3/k0;

    .line 102
    .line 103
    invoke-static {p1}, LS3/j;->i(Landroid/content/Context;)Z

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    iput-boolean p1, p0, LS3/j;->k:Z

    .line 108
    .line 109
    const-string p1, "wallpaper_theme_drive_cache_v1"

    .line 110
    .line 111
    invoke-virtual {v4, p1}, Lw3/k0;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    if-eqz p1, :cond_4

    .line 116
    .line 117
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result v4

    .line 121
    if-eqz v4, :cond_0

    .line 122
    .line 123
    goto :goto_3

    .line 124
    :cond_0
    :try_start_0
    new-instance v4, Lorg/json/JSONArray;

    .line 125
    .line 126
    invoke-direct {v4, p1}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 127
    .line 128
    .line 129
    new-instance p1, Ljava/util/ArrayList;

    .line 130
    .line 131
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    invoke-direct {p1, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 136
    .line 137
    .line 138
    :goto_0
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    .line 139
    .line 140
    .line 141
    move-result v5

    .line 142
    if-ge v1, v5, :cond_3

    .line 143
    .line 144
    invoke-virtual {v4, v1}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 145
    .line 146
    .line 147
    move-result-object v5

    .line 148
    if-nez v5, :cond_1

    .line 149
    .line 150
    goto :goto_1

    .line 151
    :cond_1
    const-string v6, "id"

    .line 152
    .line 153
    invoke-virtual {v5, v6, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 154
    .line 155
    .line 156
    move-result-object v6

    .line 157
    const-string v7, "name"

    .line 158
    .line 159
    invoke-virtual {v5, v7, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-nez v7, :cond_2

    .line 168
    .line 169
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    if-nez v7, :cond_2

    .line 174
    .line 175
    invoke-static {v6, v5}, LS3/j;->c(Ljava/lang/String;Ljava/lang/String;)LS3/f;

    .line 176
    .line 177
    .line 178
    move-result-object v5

    .line 179
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    goto :goto_1

    .line 183
    :catchall_0
    move-exception p1

    .line 184
    goto :goto_2

    .line 185
    :cond_2
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 186
    .line 187
    goto :goto_0

    .line 188
    :cond_3
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    if-nez v1, :cond_4

    .line 193
    .line 194
    invoke-static {p1}, LS3/j;->B(Ljava/util/ArrayList;)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 201
    .line 202
    .line 203
    goto :goto_3

    .line 204
    :goto_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 205
    .line 206
    .line 207
    :cond_4
    :goto_3
    invoke-virtual {p0, v2}, LS3/j;->g(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    return-void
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

.method public static B(Ljava/util/ArrayList;)V
    .locals 4

    .line 1
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-virtual {v0, v1}, Ljava/util/Calendar;->get(I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x5

    .line 11
    invoke-virtual {v0, v2}, Ljava/util/Calendar;->get(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-static {v0}, LS3/j;->z(Ljava/util/Calendar;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    const/16 v3, 0xb

    .line 20
    .line 21
    if-eq v1, v3, :cond_3

    .line 22
    .line 23
    const/16 v3, 0xa

    .line 24
    .line 25
    if-ne v1, v3, :cond_0

    .line 26
    .line 27
    const/16 v3, 0xf

    .line 28
    .line 29
    if-lt v2, v3, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    if-eqz v1, :cond_2

    .line 33
    .line 34
    const/4 v3, 0x1

    .line 35
    if-ne v1, v3, :cond_1

    .line 36
    .line 37
    const/16 v1, 0x14

    .line 38
    .line 39
    if-gt v2, v1, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    move-object v1, v0

    .line 43
    goto :goto_2

    .line 44
    :cond_2
    :goto_0
    const-string v1, "lunar_new_year"

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :cond_3
    :goto_1
    const-string v1, "christmas"

    .line 48
    .line 49
    :goto_2
    new-instance v2, LS3/d;

    .line 50
    .line 51
    invoke-direct {v2, v1, v0}, LS3/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 52
    .line 53
    .line 54
    invoke-static {p0, v2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 55
    .line 56
    .line 57
    return-void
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

.method public static a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    new-instance p1, LS3/g;

    .line 8
    .line 9
    invoke-direct {p1, p2, p3}, LS3/g;-><init>(Ljava/lang/String;I)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 13
    .line 14
    .line 15
    :cond_0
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

.method public static c(Ljava/lang/String;Ljava/lang/String;)LS3/f;
    .locals 24

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, LP3/i;->c(Ljava/lang/String;)LP3/h;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 8
    .line 9
    move-object/from16 v3, p1

    .line 10
    .line 11
    invoke-virtual {v3, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v4

    .line 15
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 16
    .line 17
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v6, "featured"

    .line 21
    .line 22
    invoke-virtual {v5, v6}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    const-string v6, "christmas"

    .line 26
    .line 27
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 28
    .line 29
    .line 30
    move-result v7

    .line 31
    const-string v8, "pine"

    .line 32
    .line 33
    const-string v9, "winter"

    .line 34
    .line 35
    const-string v10, "forest"

    .line 36
    .line 37
    const-string v11, "nature"

    .line 38
    .line 39
    if-nez v7, :cond_1

    .line 40
    .line 41
    const-string v7, "xmas"

    .line 42
    .line 43
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v7

    .line 47
    if-nez v7, :cond_1

    .line 48
    .line 49
    const-string v7, "noel"

    .line 50
    .line 51
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v7

    .line 55
    if-nez v7, :cond_1

    .line 56
    .line 57
    const-string v7, "santa"

    .line 58
    .line 59
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v7

    .line 63
    if-nez v7, :cond_1

    .line 64
    .line 65
    const-string v7, "sleigh"

    .line 66
    .line 67
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    if-nez v7, :cond_1

    .line 72
    .line 73
    const-string v7, "bauble"

    .line 74
    .line 75
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 76
    .line 77
    .line 78
    move-result v7

    .line 79
    if-nez v7, :cond_1

    .line 80
    .line 81
    const-string v7, "ornament"

    .line 82
    .line 83
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 84
    .line 85
    .line 86
    move-result v7

    .line 87
    if-nez v7, :cond_1

    .line 88
    .line 89
    const-string v7, "hearth"

    .line 90
    .line 91
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-nez v7, :cond_1

    .line 96
    .line 97
    const-string v7, "cocoa"

    .line 98
    .line 99
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 100
    .line 101
    .line 102
    move-result v7

    .line 103
    if-nez v7, :cond_1

    .line 104
    .line 105
    const-string v7, "gifts"

    .line 106
    .line 107
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 108
    .line 109
    .line 110
    move-result v7

    .line 111
    if-nez v7, :cond_1

    .line 112
    .line 113
    const-string v7, "presents"

    .line 114
    .line 115
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 116
    .line 117
    .line 118
    move-result v7

    .line 119
    if-nez v7, :cond_1

    .line 120
    .line 121
    const-string v7, "spices"

    .line 122
    .line 123
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 124
    .line 125
    .line 126
    move-result v7

    .line 127
    if-eqz v7, :cond_0

    .line 128
    .line 129
    goto :goto_0

    .line 130
    :cond_0
    move-object v6, v11

    .line 131
    goto :goto_1

    .line 132
    :cond_1
    :goto_0
    invoke-virtual {v5, v6}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    invoke-virtual {v5, v9}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    invoke-virtual {v4, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 139
    .line 140
    .line 141
    move-result v7

    .line 142
    if-nez v7, :cond_2

    .line 143
    .line 144
    const-string v7, "trail"

    .line 145
    .line 146
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    if-nez v7, :cond_2

    .line 151
    .line 152
    invoke-virtual {v4, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 153
    .line 154
    .line 155
    move-result v7

    .line 156
    if-eqz v7, :cond_3

    .line 157
    .line 158
    :cond_2
    invoke-virtual {v5, v10}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 159
    .line 160
    .line 161
    invoke-virtual {v5, v11}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 162
    .line 163
    .line 164
    :cond_3
    :goto_1
    const-string v7, "tet"

    .line 165
    .line 166
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 167
    .line 168
    .line 169
    move-result v7

    .line 170
    const-string v12, "spring"

    .line 171
    .line 172
    if-nez v7, :cond_4

    .line 173
    .line 174
    const-string v7, "lunar"

    .line 175
    .line 176
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 177
    .line 178
    .line 179
    move-result v7

    .line 180
    if-eqz v7, :cond_5

    .line 181
    .line 182
    :cond_4
    const-string v6, "lunar_new_year"

    .line 183
    .line 184
    invoke-virtual {v5, v6}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    invoke-virtual {v5, v12}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    :cond_5
    const-string v7, "valentine"

    .line 191
    .line 192
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 193
    .line 194
    .line 195
    move-result v7

    .line 196
    const-string v13, "sakura"

    .line 197
    .line 198
    if-nez v7, :cond_6

    .line 199
    .line 200
    const-string v7, "rose"

    .line 201
    .line 202
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 203
    .line 204
    .line 205
    move-result v7

    .line 206
    if-nez v7, :cond_6

    .line 207
    .line 208
    invoke-virtual {v4, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 209
    .line 210
    .line 211
    move-result v7

    .line 212
    if-nez v7, :cond_6

    .line 213
    .line 214
    const-string v7, "lotus"

    .line 215
    .line 216
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 217
    .line 218
    .line 219
    move-result v7

    .line 220
    if-nez v7, :cond_6

    .line 221
    .line 222
    const-string v7, "blossom"

    .line 223
    .line 224
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 225
    .line 226
    .line 227
    move-result v7

    .line 228
    if-nez v7, :cond_6

    .line 229
    .line 230
    const-string v7, "flower"

    .line 231
    .line 232
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 233
    .line 234
    .line 235
    move-result v7

    .line 236
    if-nez v7, :cond_6

    .line 237
    .line 238
    const-string v7, "tulip"

    .line 239
    .line 240
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 241
    .line 242
    .line 243
    move-result v7

    .line 244
    if-eqz v7, :cond_7

    .line 245
    .line 246
    :cond_6
    const-string v7, "flowers"

    .line 247
    .line 248
    invoke-virtual {v5, v7}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v14

    .line 255
    if-eqz v14, :cond_7

    .line 256
    .line 257
    move-object v6, v7

    .line 258
    :cond_7
    const-string v7, "alpine"

    .line 259
    .line 260
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 261
    .line 262
    .line 263
    move-result v7

    .line 264
    if-nez v7, :cond_8

    .line 265
    .line 266
    const-string v7, "peak"

    .line 267
    .line 268
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 269
    .line 270
    .line 271
    move-result v7

    .line 272
    if-nez v7, :cond_8

    .line 273
    .line 274
    const-string v7, "mountain"

    .line 275
    .line 276
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 277
    .line 278
    .line 279
    move-result v7

    .line 280
    if-eqz v7, :cond_9

    .line 281
    .line 282
    :cond_8
    const-string v7, "mountains"

    .line 283
    .line 284
    invoke-virtual {v5, v7}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 285
    .line 286
    .line 287
    invoke-virtual {v5, v11}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 288
    .line 289
    .line 290
    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 291
    .line 292
    .line 293
    move-result v14

    .line 294
    if-eqz v14, :cond_9

    .line 295
    .line 296
    move-object v6, v7

    .line 297
    :cond_9
    const-string v7, "coast"

    .line 298
    .line 299
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 300
    .line 301
    .line 302
    move-result v14

    .line 303
    const-string v15, "ocean"

    .line 304
    .line 305
    if-nez v14, :cond_a

    .line 306
    .line 307
    invoke-virtual {v4, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 308
    .line 309
    .line 310
    move-result v14

    .line 311
    if-nez v14, :cond_a

    .line 312
    .line 313
    const-string v14, "beach"

    .line 314
    .line 315
    invoke-virtual {v4, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 316
    .line 317
    .line 318
    move-result v14

    .line 319
    if-nez v14, :cond_a

    .line 320
    .line 321
    const-string v14, "sea"

    .line 322
    .line 323
    invoke-virtual {v4, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 324
    .line 325
    .line 326
    move-result v14

    .line 327
    if-eqz v14, :cond_b

    .line 328
    .line 329
    :cond_a
    invoke-virtual {v5, v15}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 330
    .line 331
    .line 332
    invoke-virtual {v5, v11}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 333
    .line 334
    .line 335
    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 336
    .line 337
    .line 338
    move-result v14

    .line 339
    if-eqz v14, :cond_b

    .line 340
    .line 341
    move-object v6, v15

    .line 342
    :cond_b
    const-string v14, "leaf"

    .line 343
    .line 344
    invoke-virtual {v4, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 345
    .line 346
    .line 347
    move-result v14

    .line 348
    const-string v15, "maple"

    .line 349
    .line 350
    if-nez v14, :cond_c

    .line 351
    .line 352
    const-string v14, "emerald"

    .line 353
    .line 354
    invoke-virtual {v4, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 355
    .line 356
    .line 357
    move-result v14

    .line 358
    if-nez v14, :cond_c

    .line 359
    .line 360
    invoke-virtual {v4, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 361
    .line 362
    .line 363
    move-result v14

    .line 364
    if-nez v14, :cond_c

    .line 365
    .line 366
    const-string v14, "woods"

    .line 367
    .line 368
    invoke-virtual {v4, v14}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 369
    .line 370
    .line 371
    move-result v14

    .line 372
    if-nez v14, :cond_c

    .line 373
    .line 374
    invoke-virtual {v4, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 375
    .line 376
    .line 377
    move-result v14

    .line 378
    if-nez v14, :cond_c

    .line 379
    .line 380
    invoke-virtual {v4, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 381
    .line 382
    .line 383
    move-result v8

    .line 384
    if-eqz v8, :cond_d

    .line 385
    .line 386
    :cond_c
    invoke-virtual {v5, v10}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 387
    .line 388
    .line 389
    invoke-virtual {v5, v11}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    invoke-virtual {v6, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v8

    .line 396
    if-eqz v8, :cond_d

    .line 397
    .line 398
    goto :goto_2

    .line 399
    :cond_d
    move-object v10, v6

    .line 400
    :goto_2
    const-string v6, "milky"

    .line 401
    .line 402
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 403
    .line 404
    .line 405
    move-result v6

    .line 406
    const-string v8, "sky"

    .line 407
    .line 408
    if-nez v6, :cond_e

    .line 409
    .line 410
    const-string v6, "aurora"

    .line 411
    .line 412
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 413
    .line 414
    .line 415
    move-result v6

    .line 416
    if-nez v6, :cond_e

    .line 417
    .line 418
    invoke-virtual {v4, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 419
    .line 420
    .line 421
    move-result v6

    .line 422
    if-nez v6, :cond_e

    .line 423
    .line 424
    const-string v6, "sunset"

    .line 425
    .line 426
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 427
    .line 428
    .line 429
    move-result v6

    .line 430
    if-nez v6, :cond_e

    .line 431
    .line 432
    const-string v6, "solar"

    .line 433
    .line 434
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 435
    .line 436
    .line 437
    move-result v6

    .line 438
    if-nez v6, :cond_e

    .line 439
    .line 440
    const-string v6, "amber"

    .line 441
    .line 442
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 443
    .line 444
    .line 445
    move-result v6

    .line 446
    if-nez v6, :cond_e

    .line 447
    .line 448
    const-string v6, "star"

    .line 449
    .line 450
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 451
    .line 452
    .line 453
    move-result v6

    .line 454
    if-eqz v6, :cond_f

    .line 455
    .line 456
    :cond_e
    invoke-virtual {v5, v8}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 457
    .line 458
    .line 459
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    move-result v6

    .line 463
    if-eqz v6, :cond_f

    .line 464
    .line 465
    move-object v10, v8

    .line 466
    :cond_f
    const-string v6, "waterfall"

    .line 467
    .line 468
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 469
    .line 470
    .line 471
    move-result v6

    .line 472
    if-nez v6, :cond_10

    .line 473
    .line 474
    const-string v6, "lake"

    .line 475
    .line 476
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 477
    .line 478
    .line 479
    move-result v6

    .line 480
    if-nez v6, :cond_10

    .line 481
    .line 482
    const-string v6, "river"

    .line 483
    .line 484
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 485
    .line 486
    .line 487
    move-result v6

    .line 488
    if-eqz v6, :cond_11

    .line 489
    .line 490
    :cond_10
    const-string v6, "waterfalls"

    .line 491
    .line 492
    invoke-virtual {v5, v6}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 493
    .line 494
    .line 495
    invoke-virtual {v5, v11}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 496
    .line 497
    .line 498
    :cond_11
    const-string v6, "desert"

    .line 499
    .line 500
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 501
    .line 502
    .line 503
    move-result v8

    .line 504
    if-nez v8, :cond_12

    .line 505
    .line 506
    const-string v8, "dune"

    .line 507
    .line 508
    invoke-virtual {v4, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 509
    .line 510
    .line 511
    move-result v8

    .line 512
    if-nez v8, :cond_12

    .line 513
    .line 514
    const-string v8, "canyon"

    .line 515
    .line 516
    invoke-virtual {v4, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 517
    .line 518
    .line 519
    move-result v8

    .line 520
    if-eqz v8, :cond_13

    .line 521
    .line 522
    :cond_12
    invoke-virtual {v5, v6}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    invoke-virtual {v5, v11}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 526
    .line 527
    .line 528
    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 529
    .line 530
    .line 531
    move-result v8

    .line 532
    if-eqz v8, :cond_13

    .line 533
    .line 534
    move-object/from16 v22, v6

    .line 535
    .line 536
    goto :goto_3

    .line 537
    :cond_13
    move-object/from16 v22, v10

    .line 538
    .line 539
    :goto_3
    invoke-virtual {v4, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 540
    .line 541
    .line 542
    move-result v6

    .line 543
    if-nez v6, :cond_14

    .line 544
    .line 545
    const-string v6, "snow"

    .line 546
    .line 547
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 548
    .line 549
    .line 550
    move-result v6

    .line 551
    if-nez v6, :cond_14

    .line 552
    .line 553
    const-string v6, "cabin"

    .line 554
    .line 555
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 556
    .line 557
    .line 558
    move-result v6

    .line 559
    if-eqz v6, :cond_15

    .line 560
    .line 561
    :cond_14
    invoke-virtual {v5, v9}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 562
    .line 563
    .line 564
    :cond_15
    invoke-virtual {v4, v12}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 565
    .line 566
    .line 567
    move-result v6

    .line 568
    if-nez v6, :cond_16

    .line 569
    .line 570
    invoke-virtual {v4, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 571
    .line 572
    .line 573
    move-result v6

    .line 574
    if-eqz v6, :cond_17

    .line 575
    .line 576
    :cond_16
    invoke-virtual {v5, v12}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 577
    .line 578
    .line 579
    :cond_17
    const-string v6, "summer"

    .line 580
    .line 581
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 582
    .line 583
    .line 584
    move-result v8

    .line 585
    if-nez v8, :cond_18

    .line 586
    .line 587
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 588
    .line 589
    .line 590
    move-result v7

    .line 591
    if-eqz v7, :cond_19

    .line 592
    .line 593
    :cond_18
    invoke-virtual {v5, v6}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 594
    .line 595
    .line 596
    :cond_19
    const-string v6, "autumn"

    .line 597
    .line 598
    invoke-virtual {v4, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 599
    .line 600
    .line 601
    move-result v7

    .line 602
    if-nez v7, :cond_1a

    .line 603
    .line 604
    invoke-virtual {v4, v15}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 605
    .line 606
    .line 607
    move-result v7

    .line 608
    if-nez v7, :cond_1a

    .line 609
    .line 610
    const-string v7, "fall"

    .line 611
    .line 612
    invoke-virtual {v4, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 613
    .line 614
    .line 615
    move-result v7

    .line 616
    if-eqz v7, :cond_1b

    .line 617
    .line 618
    :cond_1a
    invoke-virtual {v5, v6}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 619
    .line 620
    .line 621
    :cond_1b
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->size()I

    .line 622
    .line 623
    .line 624
    move-result v6

    .line 625
    const/4 v7, 0x1

    .line 626
    if-ne v6, v7, :cond_1c

    .line 627
    .line 628
    invoke-virtual {v5, v11}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 629
    .line 630
    .line 631
    :cond_1c
    new-instance v6, Ljava/lang/StringBuilder;

    .line 632
    .line 633
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 634
    .line 635
    .line 636
    iget-object v7, v0, LP3/h;->b:Ljava/io/Serializable;

    .line 637
    .line 638
    check-cast v7, Ljava/lang/String;

    .line 639
    .line 640
    invoke-virtual {v7, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 641
    .line 642
    .line 643
    move-result-object v2

    .line 644
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 645
    .line 646
    .line 647
    const/16 v2, 0x20

    .line 648
    .line 649
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 650
    .line 651
    .line 652
    const/16 v7, 0x5f

    .line 653
    .line 654
    invoke-virtual {v4, v7, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v4

    .line 658
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 659
    .line 660
    .line 661
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 662
    .line 663
    .line 664
    move-result-object v4

    .line 665
    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 666
    .line 667
    .line 668
    move-result v8

    .line 669
    if-eqz v8, :cond_1d

    .line 670
    .line 671
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 672
    .line 673
    .line 674
    move-result-object v8

    .line 675
    check-cast v8, Ljava/lang/String;

    .line 676
    .line 677
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 678
    .line 679
    .line 680
    invoke-virtual {v8, v7, v2}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 681
    .line 682
    .line 683
    move-result-object v8

    .line 684
    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 685
    .line 686
    .line 687
    goto :goto_4

    .line 688
    :cond_1d
    const-string v2, "https://lh3.googleusercontent.com/d/"

    .line 689
    .line 690
    const-string v4, "=s520"

    .line 691
    .line 692
    invoke-static {v2, v1, v4}, Lk0/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 693
    .line 694
    .line 695
    move-result-object v19

    .line 696
    const-string v4, "=s0"

    .line 697
    .line 698
    invoke-static {v2, v1, v4}, Lk0/a;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 699
    .line 700
    .line 701
    move-result-object v20

    .line 702
    const-string v2, "drive_"

    .line 703
    .line 704
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 705
    .line 706
    .line 707
    move-result-object v18

    .line 708
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v23

    .line 712
    new-instance v16, LS3/c;

    .line 713
    .line 714
    const/16 v17, 0x2

    .line 715
    .line 716
    move-object/from16 v21, v20

    .line 717
    .line 718
    invoke-direct/range {v16 .. v23}, LS3/c;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 719
    .line 720
    .line 721
    new-instance v2, LS3/f;

    .line 722
    .line 723
    iget-wide v6, v0, LP3/h;->a:J

    .line 724
    .line 725
    move-object v0, v2

    .line 726
    move-object v2, v3

    .line 727
    move-wide v3, v6

    .line 728
    move-object/from16 v6, v16

    .line 729
    .line 730
    invoke-direct/range {v0 .. v6}, LS3/f;-><init>(Ljava/lang/String;Ljava/lang/String;JLjava/util/LinkedHashSet;LS3/c;)V

    .line 731
    .line 732
    .line 733
    return-object v0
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

.method public static d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    new-instance v1, Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    const-string v3, "lunar_new_year"

    .line 13
    .line 14
    const-string v4, "nature"

    .line 15
    .line 16
    const-string v5, "christmas"

    .line 17
    .line 18
    const-string v6, "waterfalls"

    .line 19
    .line 20
    const-string v7, "autumn"

    .line 21
    .line 22
    const-string v8, "desert"

    .line 23
    .line 24
    const-string v9, "spring"

    .line 25
    .line 26
    const-string v10, "summer"

    .line 27
    .line 28
    const-string v11, "flowers"

    .line 29
    .line 30
    const-string v12, "mountains"

    .line 31
    .line 32
    const-string v13, "forest"

    .line 33
    .line 34
    const-string v14, "winter"

    .line 35
    .line 36
    const-string v15, "ocean"

    .line 37
    .line 38
    move/from16 v16, v2

    .line 39
    .line 40
    const-string v2, "sky"

    .line 41
    .line 42
    sparse-switch v16, :sswitch_data_0

    .line 43
    .line 44
    .line 45
    goto/16 :goto_0

    .line 46
    .line 47
    :sswitch_0
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_0

    .line 52
    .line 53
    const/4 v0, 0x7

    .line 54
    const/16 p0, 0x7

    .line 55
    .line 56
    goto/16 :goto_1

    .line 57
    .line 58
    :sswitch_1
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    if-eqz v0, :cond_0

    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    const/16 p0, 0x1

    .line 66
    .line 67
    goto/16 :goto_1

    .line 68
    .line 69
    :sswitch_2
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-eqz v0, :cond_0

    .line 74
    .line 75
    const/4 v0, 0x2

    .line 76
    const/16 p0, 0x2

    .line 77
    .line 78
    goto/16 :goto_1

    .line 79
    .line 80
    :sswitch_3
    invoke-virtual {v0, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_0

    .line 85
    .line 86
    const/4 v0, 0x3

    .line 87
    const/16 p0, 0x3

    .line 88
    .line 89
    goto/16 :goto_1

    .line 90
    .line 91
    :sswitch_4
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_0

    .line 96
    .line 97
    const/4 v0, 0x6

    .line 98
    const/16 p0, 0x6

    .line 99
    .line 100
    goto/16 :goto_1

    .line 101
    .line 102
    :sswitch_5
    invoke-virtual {v0, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 103
    .line 104
    .line 105
    move-result v0

    .line 106
    if-eqz v0, :cond_0

    .line 107
    .line 108
    const/4 v0, 0x5

    .line 109
    const/16 p0, 0x5

    .line 110
    .line 111
    goto :goto_1

    .line 112
    :sswitch_6
    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-eqz v0, :cond_0

    .line 117
    .line 118
    const/4 v0, 0x0

    .line 119
    const/16 p0, 0x0

    .line 120
    .line 121
    goto :goto_1

    .line 122
    :sswitch_7
    invoke-virtual {v0, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_0

    .line 127
    .line 128
    const/16 v0, 0x9

    .line 129
    .line 130
    const/16 p0, 0x9

    .line 131
    .line 132
    goto :goto_1

    .line 133
    :sswitch_8
    invoke-virtual {v0, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_0

    .line 138
    .line 139
    const/16 v0, 0xb

    .line 140
    .line 141
    const/16 p0, 0xb

    .line 142
    .line 143
    goto :goto_1

    .line 144
    :sswitch_9
    invoke-virtual {v0, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    if-eqz v0, :cond_0

    .line 149
    .line 150
    const/16 v0, 0xa

    .line 151
    .line 152
    const/16 p0, 0xa

    .line 153
    .line 154
    goto :goto_1

    .line 155
    :sswitch_a
    invoke-virtual {v0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    if-eqz v0, :cond_0

    .line 160
    .line 161
    const/16 v0, 0xd

    .line 162
    .line 163
    const/16 p0, 0xd

    .line 164
    .line 165
    goto :goto_1

    .line 166
    :sswitch_b
    invoke-virtual {v0, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    move-result v0

    .line 170
    if-eqz v0, :cond_0

    .line 171
    .line 172
    const/4 v0, 0x4

    .line 173
    const/16 p0, 0x4

    .line 174
    .line 175
    goto :goto_1

    .line 176
    :sswitch_c
    invoke-virtual {v0, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 177
    .line 178
    .line 179
    move-result v0

    .line 180
    if-eqz v0, :cond_0

    .line 181
    .line 182
    const/16 v0, 0x8

    .line 183
    .line 184
    const/16 p0, 0x8

    .line 185
    .line 186
    goto :goto_1

    .line 187
    :sswitch_d
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_0

    .line 192
    .line 193
    const/16 v0, 0xc

    .line 194
    .line 195
    const/16 p0, 0xc

    .line 196
    .line 197
    goto :goto_1

    .line 198
    :cond_0
    :goto_0
    const/4 v0, -0x1

    .line 199
    const/16 p0, -0x1

    .line 200
    .line 201
    :goto_1
    const-string v0, "blossom"

    .line 202
    .line 203
    move-object/from16 v16, v5

    .line 204
    .line 205
    const-string v5, "frost"

    .line 206
    .line 207
    move-object/from16 v17, v3

    .line 208
    .line 209
    const-string v3, "snow"

    .line 210
    .line 211
    move-object/from16 v18, v12

    .line 212
    .line 213
    const-string v12, "cherry blossom"

    .line 214
    .line 215
    move-object/from16 v19, v15

    .line 216
    .line 217
    const-string v15, "meadow"

    .line 218
    .line 219
    move-object/from16 v20, v13

    .line 220
    .line 221
    const-string v13, "lake"

    .line 222
    .line 223
    packed-switch p0, :pswitch_data_0

    .line 224
    .line 225
    .line 226
    new-instance v0, LS3/h;

    .line 227
    .line 228
    const-string v2, "landscape"

    .line 229
    .line 230
    invoke-direct {v0, v2, v4}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 234
    .line 235
    .line 236
    new-instance v0, LS3/h;

    .line 237
    .line 238
    invoke-direct {v0, v13, v4}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 242
    .line 243
    .line 244
    new-instance v0, LS3/h;

    .line 245
    .line 246
    invoke-direct {v0, v15, v4}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    new-instance v0, LS3/h;

    .line 253
    .line 254
    const-string v2, ""

    .line 255
    .line 256
    invoke-direct {v0, v2, v4}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 260
    .line 261
    .line 262
    :goto_2
    move-object/from16 v0, p1

    .line 263
    .line 264
    goto/16 :goto_3

    .line 265
    .line 266
    :pswitch_0
    new-instance v0, LS3/h;

    .line 267
    .line 268
    invoke-direct {v0, v7, v7}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 272
    .line 273
    .line 274
    new-instance v0, LS3/h;

    .line 275
    .line 276
    const-string v2, "fall leaves"

    .line 277
    .line 278
    invoke-direct {v0, v2, v7}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 282
    .line 283
    .line 284
    new-instance v0, LS3/h;

    .line 285
    .line 286
    const-string v2, "maple"

    .line 287
    .line 288
    invoke-direct {v0, v2, v7}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 289
    .line 290
    .line 291
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 292
    .line 293
    .line 294
    new-instance v0, LS3/h;

    .line 295
    .line 296
    const-string v2, "fog"

    .line 297
    .line 298
    invoke-direct {v0, v2, v7}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 302
    .line 303
    .line 304
    goto :goto_2

    .line 305
    :pswitch_1
    new-instance v0, LS3/h;

    .line 306
    .line 307
    invoke-direct {v0, v10, v10}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 311
    .line 312
    .line 313
    new-instance v0, LS3/h;

    .line 314
    .line 315
    const-string v2, "tropical"

    .line 316
    .line 317
    invoke-direct {v0, v2, v10}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    new-instance v0, LS3/h;

    .line 324
    .line 325
    const-string v2, "palm"

    .line 326
    .line 327
    invoke-direct {v0, v2, v10}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 328
    .line 329
    .line 330
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 331
    .line 332
    .line 333
    new-instance v0, LS3/h;

    .line 334
    .line 335
    const-string v2, "sunshine"

    .line 336
    .line 337
    invoke-direct {v0, v2, v10}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 341
    .line 342
    .line 343
    goto :goto_2

    .line 344
    :pswitch_2
    new-instance v0, LS3/h;

    .line 345
    .line 346
    invoke-direct {v0, v9, v9}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 350
    .line 351
    .line 352
    new-instance v0, LS3/h;

    .line 353
    .line 354
    invoke-direct {v0, v12, v9}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 358
    .line 359
    .line 360
    new-instance v0, LS3/h;

    .line 361
    .line 362
    invoke-direct {v0, v15, v9}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 366
    .line 367
    .line 368
    new-instance v0, LS3/h;

    .line 369
    .line 370
    const-string v2, "bloom"

    .line 371
    .line 372
    invoke-direct {v0, v2, v9}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 376
    .line 377
    .line 378
    goto :goto_2

    .line 379
    :pswitch_3
    new-instance v0, LS3/h;

    .line 380
    .line 381
    invoke-direct {v0, v14, v14}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 382
    .line 383
    .line 384
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    new-instance v0, LS3/h;

    .line 388
    .line 389
    invoke-direct {v0, v3, v14}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    new-instance v0, LS3/h;

    .line 396
    .line 397
    invoke-direct {v0, v5, v14}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 398
    .line 399
    .line 400
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 401
    .line 402
    .line 403
    new-instance v0, LS3/h;

    .line 404
    .line 405
    const-string v2, "ice"

    .line 406
    .line 407
    invoke-direct {v0, v2, v14}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    new-instance v0, LS3/h;

    .line 414
    .line 415
    const-string v2, "glacier"

    .line 416
    .line 417
    invoke-direct {v0, v2, v14}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 418
    .line 419
    .line 420
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    goto/16 :goto_2

    .line 424
    .line 425
    :pswitch_4
    new-instance v0, LS3/h;

    .line 426
    .line 427
    invoke-direct {v0, v8, v8}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 431
    .line 432
    .line 433
    new-instance v0, LS3/h;

    .line 434
    .line 435
    const-string v2, "dunes"

    .line 436
    .line 437
    invoke-direct {v0, v2, v8}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 438
    .line 439
    .line 440
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 441
    .line 442
    .line 443
    new-instance v0, LS3/h;

    .line 444
    .line 445
    const-string v2, "canyon"

    .line 446
    .line 447
    invoke-direct {v0, v2, v8}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 448
    .line 449
    .line 450
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    new-instance v0, LS3/h;

    .line 454
    .line 455
    const-string v2, "sand"

    .line 456
    .line 457
    invoke-direct {v0, v2, v8}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 458
    .line 459
    .line 460
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    goto/16 :goto_2

    .line 464
    .line 465
    :pswitch_5
    new-instance v0, LS3/h;

    .line 466
    .line 467
    const-string v2, "waterfall"

    .line 468
    .line 469
    invoke-direct {v0, v2, v6}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 470
    .line 471
    .line 472
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 473
    .line 474
    .line 475
    new-instance v0, LS3/h;

    .line 476
    .line 477
    const-string v2, "river"

    .line 478
    .line 479
    invoke-direct {v0, v2, v6}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 480
    .line 481
    .line 482
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 483
    .line 484
    .line 485
    new-instance v0, LS3/h;

    .line 486
    .line 487
    invoke-direct {v0, v13, v6}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 488
    .line 489
    .line 490
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 491
    .line 492
    .line 493
    new-instance v0, LS3/h;

    .line 494
    .line 495
    const-string v2, "stream"

    .line 496
    .line 497
    invoke-direct {v0, v2, v6}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 501
    .line 502
    .line 503
    goto/16 :goto_2

    .line 504
    .line 505
    :pswitch_6
    new-instance v0, LS3/h;

    .line 506
    .line 507
    const-string v3, "sunset"

    .line 508
    .line 509
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 513
    .line 514
    .line 515
    new-instance v0, LS3/h;

    .line 516
    .line 517
    const-string v3, "sunrise"

    .line 518
    .line 519
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 520
    .line 521
    .line 522
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    new-instance v0, LS3/h;

    .line 526
    .line 527
    invoke-direct {v0, v2, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 528
    .line 529
    .line 530
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 531
    .line 532
    .line 533
    new-instance v0, LS3/h;

    .line 534
    .line 535
    const-string v3, "clouds"

    .line 536
    .line 537
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 538
    .line 539
    .line 540
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 541
    .line 542
    .line 543
    new-instance v0, LS3/h;

    .line 544
    .line 545
    const-string v3, "aurora"

    .line 546
    .line 547
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 548
    .line 549
    .line 550
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 551
    .line 552
    .line 553
    new-instance v0, LS3/h;

    .line 554
    .line 555
    const-string v3, "stars"

    .line 556
    .line 557
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 561
    .line 562
    .line 563
    goto/16 :goto_2

    .line 564
    .line 565
    :pswitch_7
    new-instance v2, LS3/h;

    .line 566
    .line 567
    const-string v3, "flower"

    .line 568
    .line 569
    invoke-direct {v2, v3, v11}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 570
    .line 571
    .line 572
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 573
    .line 574
    .line 575
    new-instance v2, LS3/h;

    .line 576
    .line 577
    invoke-direct {v2, v0, v11}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 578
    .line 579
    .line 580
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 581
    .line 582
    .line 583
    new-instance v0, LS3/h;

    .line 584
    .line 585
    const-string v2, "tulip"

    .line 586
    .line 587
    invoke-direct {v0, v2, v11}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 588
    .line 589
    .line 590
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 591
    .line 592
    .line 593
    new-instance v0, LS3/h;

    .line 594
    .line 595
    const-string v2, "lavender"

    .line 596
    .line 597
    invoke-direct {v0, v2, v11}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 598
    .line 599
    .line 600
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 601
    .line 602
    .line 603
    new-instance v0, LS3/h;

    .line 604
    .line 605
    const-string v2, "rose"

    .line 606
    .line 607
    invoke-direct {v0, v2, v11}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 608
    .line 609
    .line 610
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 611
    .line 612
    .line 613
    goto/16 :goto_2

    .line 614
    .line 615
    :pswitch_8
    new-instance v0, LS3/h;

    .line 616
    .line 617
    move-object/from16 v2, v20

    .line 618
    .line 619
    invoke-direct {v0, v2, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    new-instance v0, LS3/h;

    .line 626
    .line 627
    const-string v3, "trees"

    .line 628
    .line 629
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 630
    .line 631
    .line 632
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 633
    .line 634
    .line 635
    new-instance v0, LS3/h;

    .line 636
    .line 637
    const-string v3, "woods"

    .line 638
    .line 639
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 640
    .line 641
    .line 642
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 643
    .line 644
    .line 645
    new-instance v0, LS3/h;

    .line 646
    .line 647
    const-string v3, "pine"

    .line 648
    .line 649
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 650
    .line 651
    .line 652
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 653
    .line 654
    .line 655
    new-instance v0, LS3/h;

    .line 656
    .line 657
    const-string v3, "leaves"

    .line 658
    .line 659
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 660
    .line 661
    .line 662
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 663
    .line 664
    .line 665
    goto/16 :goto_2

    .line 666
    .line 667
    :pswitch_9
    new-instance v0, LS3/h;

    .line 668
    .line 669
    move-object/from16 v2, v19

    .line 670
    .line 671
    invoke-direct {v0, v2, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 672
    .line 673
    .line 674
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 675
    .line 676
    .line 677
    new-instance v0, LS3/h;

    .line 678
    .line 679
    const-string v3, "beach"

    .line 680
    .line 681
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 682
    .line 683
    .line 684
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 685
    .line 686
    .line 687
    new-instance v0, LS3/h;

    .line 688
    .line 689
    const-string v3, "coast"

    .line 690
    .line 691
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 692
    .line 693
    .line 694
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 695
    .line 696
    .line 697
    new-instance v0, LS3/h;

    .line 698
    .line 699
    const-string v3, "sea"

    .line 700
    .line 701
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 702
    .line 703
    .line 704
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 705
    .line 706
    .line 707
    new-instance v0, LS3/h;

    .line 708
    .line 709
    const-string v3, "waves"

    .line 710
    .line 711
    invoke-direct {v0, v3, v2}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 712
    .line 713
    .line 714
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 715
    .line 716
    .line 717
    goto/16 :goto_2

    .line 718
    .line 719
    :pswitch_a
    new-instance v0, LS3/h;

    .line 720
    .line 721
    const-string v2, "mountain"

    .line 722
    .line 723
    move-object/from16 v3, v18

    .line 724
    .line 725
    invoke-direct {v0, v2, v3}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 726
    .line 727
    .line 728
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 729
    .line 730
    .line 731
    new-instance v0, LS3/h;

    .line 732
    .line 733
    const-string v2, "peak"

    .line 734
    .line 735
    invoke-direct {v0, v2, v3}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 736
    .line 737
    .line 738
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 739
    .line 740
    .line 741
    new-instance v0, LS3/h;

    .line 742
    .line 743
    const-string v2, "valley"

    .line 744
    .line 745
    invoke-direct {v0, v2, v3}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 746
    .line 747
    .line 748
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 749
    .line 750
    .line 751
    new-instance v0, LS3/h;

    .line 752
    .line 753
    const-string v2, "hill"

    .line 754
    .line 755
    invoke-direct {v0, v2, v3}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 756
    .line 757
    .line 758
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 759
    .line 760
    .line 761
    new-instance v0, LS3/h;

    .line 762
    .line 763
    const-string v2, "cliff"

    .line 764
    .line 765
    invoke-direct {v0, v2, v3}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 766
    .line 767
    .line 768
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 769
    .line 770
    .line 771
    goto/16 :goto_2

    .line 772
    .line 773
    :pswitch_b
    new-instance v2, LS3/h;

    .line 774
    .line 775
    move-object/from16 v3, v17

    .line 776
    .line 777
    invoke-direct {v2, v12, v3}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 778
    .line 779
    .line 780
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 781
    .line 782
    .line 783
    new-instance v2, LS3/h;

    .line 784
    .line 785
    invoke-direct {v2, v0, v3}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 786
    .line 787
    .line 788
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 789
    .line 790
    .line 791
    new-instance v0, LS3/h;

    .line 792
    .line 793
    const-string v2, "red flower"

    .line 794
    .line 795
    invoke-direct {v0, v2, v3}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 796
    .line 797
    .line 798
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 799
    .line 800
    .line 801
    goto/16 :goto_2

    .line 802
    .line 803
    :pswitch_c
    new-instance v0, LS3/h;

    .line 804
    .line 805
    const-string v2, "winter pine"

    .line 806
    .line 807
    move-object/from16 v4, v16

    .line 808
    .line 809
    invoke-direct {v0, v2, v4}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 810
    .line 811
    .line 812
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 813
    .line 814
    .line 815
    new-instance v0, LS3/h;

    .line 816
    .line 817
    const-string v2, "snow forest"

    .line 818
    .line 819
    invoke-direct {v0, v2, v4}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 820
    .line 821
    .line 822
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 823
    .line 824
    .line 825
    new-instance v0, LS3/h;

    .line 826
    .line 827
    invoke-direct {v0, v3, v4}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 828
    .line 829
    .line 830
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 831
    .line 832
    .line 833
    new-instance v0, LS3/h;

    .line 834
    .line 835
    invoke-direct {v0, v5, v4}, LS3/h;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 836
    .line 837
    .line 838
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 839
    .line 840
    .line 841
    goto/16 :goto_2

    .line 842
    .line 843
    :goto_3
    invoke-static {v1, v0}, Ljava/util/Collections;->shuffle(Ljava/util/List;Ljava/util/Random;)V

    .line 844
    .line 845
    .line 846
    return-object v1

    :sswitch_data_0
    .sparse-switch
        -0x53d2adea -> :sswitch_d
        -0x4f964beb -> :sswitch_c
        -0x4ba023e3 -> :sswitch_b
        -0x3ebd8359 -> :sswitch_a
        -0x3562fdf3 -> :sswitch_9
        -0x351ec051 -> :sswitch_8
        -0x2ef3e93b -> :sswitch_7
        -0x2dd0ac7e -> :sswitch_6
        -0x2da52e88 -> :sswitch_5
        0x1bd21 -> :sswitch_4
        0x64ab8fe -> :sswitch_3
        0x1b443786 -> :sswitch_2
        0x24a3fea5 -> :sswitch_1
        0x7542e9a1 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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
.end method

.method public static h(Ljava/lang/String;)Z
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_2

    .line 3
    .line 4
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_1

    .line 11
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 12
    .line 13
    const-string v2, " "

    .line 14
    .line 15
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 19
    .line 20
    invoke-virtual {p0, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    const-string v3, "[^a-z]+"

    .line 25
    .line 26
    invoke-virtual {p0, v3, v2}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    .line 35
    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    sget-object v1, LS3/j;->x:[Ljava/lang/String;

    .line 41
    .line 42
    array-length v3, v1

    .line 43
    const/4 v4, 0x0

    .line 44
    :goto_0
    if-ge v4, v3, :cond_2

    .line 45
    .line 46
    aget-object v5, v1, v4

    .line 47
    .line 48
    new-instance v6, Ljava/lang/StringBuilder;

    .line 49
    .line 50
    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    invoke-virtual {p0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-eqz v5, :cond_1

    .line 68
    .line 69
    const/4 p0, 0x1

    .line 70
    return p0

    .line 71
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 72
    .line 73
    goto :goto_0

    .line 74
    :cond_2
    :goto_1
    return v0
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

.method public static i(Landroid/content/Context;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget v1, v0, Landroid/content/res/Configuration;->smallestScreenWidthDp:I

    .line 10
    .line 11
    const/16 v2, 0x258

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-lt v1, v2, :cond_1

    .line 15
    .line 16
    iget v0, v0, Landroid/content/res/Configuration;->orientation:I

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    const/4 v2, 0x1

    .line 20
    if-ne v0, v1, :cond_0

    .line 21
    .line 22
    return v2

    .line 23
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    iget v0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 32
    .line 33
    iget p0, p0, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 34
    .line 35
    if-le v0, p0, :cond_1

    .line 36
    .line 37
    return v2

    .line 38
    :cond_1
    return v3
    .line 39
.end method

.method public static j(Ljava/lang/String;Ljava/lang/String;IIII)LS3/i;
    .locals 26

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "source_url"

    .line 4
    .line 5
    const-string v2, "https://wordpress.org/photos/wp-json/wp/v2/photos"

    .line 6
    .line 7
    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v2}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const/16 v3, 0x8

    .line 16
    .line 17
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    const-string v4, "photo-categories"

    .line 22
    .line 23
    invoke-virtual {v2, v4, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    const-string v3, "photo-orientations"

    .line 28
    .line 29
    invoke-static/range {p2 .. p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    invoke-virtual {v2, v3, v5}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 34
    .line 35
    .line 36
    move-result-object v2

    .line 37
    const/16 v3, 0x1e

    .line 38
    .line 39
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v3

    .line 43
    const-string v5, "per_page"

    .line 44
    .line 45
    invoke-virtual {v2, v5, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    const/4 v3, 0x1

    .line 50
    move/from16 v5, p3

    .line 51
    .line 52
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    const-string v5, "page"

    .line 61
    .line 62
    invoke-virtual {v2, v5, v3}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    const-string v3, "_embed"

    .line 67
    .line 68
    const-string v5, "wp:featuredmedia"

    .line 69
    .line 70
    invoke-virtual {v2, v3, v5}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    if-eqz v0, :cond_0

    .line 75
    .line 76
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    if-nez v3, :cond_0

    .line 81
    .line 82
    const-string v3, "search"

    .line 83
    .line 84
    invoke-virtual {v2, v3, v0}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 85
    .line 86
    .line 87
    :cond_0
    invoke-virtual {v2}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object v0

    .line 95
    invoke-static {v0}, LS3/j;->t(Ljava/lang/String;)LH0/b;

    .line 96
    .line 97
    .line 98
    move-result-object v0

    .line 99
    if-eqz v0, :cond_1

    .line 100
    .line 101
    iget-object v3, v0, LH0/b;->a:Ljava/lang/String;

    .line 102
    .line 103
    if-eqz v3, :cond_1

    .line 104
    .line 105
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 106
    .line 107
    .line 108
    move-result v6

    .line 109
    if-eqz v6, :cond_2

    .line 110
    .line 111
    :cond_1
    const/16 p0, 0x0

    .line 112
    .line 113
    goto/16 :goto_14

    .line 114
    .line 115
    :cond_2
    new-instance v6, Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 118
    .line 119
    .line 120
    const/4 v7, 0x0

    .line 121
    :try_start_0
    new-instance v8, Lorg/json/JSONArray;

    .line 122
    .line 123
    invoke-direct {v8, v3}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 124
    .line 125
    .line 126
    const/4 v3, 0x0

    .line 127
    :goto_0
    invoke-virtual {v8}, Lorg/json/JSONArray;->length()I

    .line 128
    .line 129
    .line 130
    move-result v9

    .line 131
    if-ge v3, v9, :cond_1f

    .line 132
    .line 133
    invoke-virtual {v8, v3}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 134
    .line 135
    .line 136
    move-result-object v9

    .line 137
    if-nez v9, :cond_3

    .line 138
    .line 139
    move/from16 v15, p4

    .line 140
    .line 141
    move/from16 v7, p5

    .line 142
    .line 143
    move-object v14, v1

    .line 144
    move/from16 v25, v3

    .line 145
    .line 146
    move-object/from16 v24, v4

    .line 147
    .line 148
    const/16 p0, 0x0

    .line 149
    .line 150
    goto/16 :goto_12

    .line 151
    .line 152
    :cond_3
    invoke-virtual {v9, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 153
    .line 154
    .line 155
    move-result-object v10

    .line 156
    if-nez v10, :cond_5

    .line 157
    .line 158
    :cond_4
    const/16 p0, 0x0

    .line 159
    .line 160
    goto :goto_5

    .line 161
    :cond_5
    const/4 v11, 0x0

    .line 162
    :goto_1
    invoke-virtual {v10}, Lorg/json/JSONArray;->length()I

    .line 163
    .line 164
    .line 165
    move-result v12

    .line 166
    if-ge v11, v12, :cond_4

    .line 167
    .line 168
    const/4 v12, -0x1

    .line 169
    invoke-virtual {v10, v11, v12}, Lorg/json/JSONArray;->optInt(II)I

    .line 170
    .line 171
    .line 172
    move-result v12

    .line 173
    sget-object v13, LS3/j;->w:[I

    .line 174
    .line 175
    array-length v14, v13

    .line 176
    const/4 v15, 0x0

    .line 177
    :goto_2
    if-ge v15, v14, :cond_9

    .line 178
    .line 179
    const/16 p0, 0x0

    .line 180
    .line 181
    aget v2, v13, v15

    .line 182
    .line 183
    if-ne v12, v2, :cond_8

    .line 184
    .line 185
    :cond_6
    :goto_3
    move/from16 v15, p4

    .line 186
    .line 187
    move/from16 v7, p5

    .line 188
    .line 189
    :cond_7
    :goto_4
    move-object v14, v1

    .line 190
    move/from16 v25, v3

    .line 191
    .line 192
    move-object/from16 v24, v4

    .line 193
    .line 194
    goto/16 :goto_12

    .line 195
    .line 196
    :cond_8
    add-int/lit8 v15, v15, 0x1

    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_9
    const/16 p0, 0x0

    .line 200
    .line 201
    add-int/lit8 v11, v11, 0x1

    .line 202
    .line 203
    goto :goto_1

    .line 204
    :goto_5
    const-string v2, "title"

    .line 205
    .line 206
    invoke-virtual {v9, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 207
    .line 208
    .line 209
    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 210
    const-string v10, ""

    .line 211
    .line 212
    if-eqz v2, :cond_a

    .line 213
    .line 214
    :try_start_1
    const-string v11, "rendered"

    .line 215
    .line 216
    invoke-virtual {v2, v11, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v2

    .line 220
    goto :goto_6

    .line 221
    :catchall_0
    move-exception v0

    .line 222
    goto/16 :goto_13

    .line 223
    .line 224
    :cond_a
    move-object v2, v10

    .line 225
    :goto_6
    invoke-static {v2}, LS3/j;->h(Ljava/lang/String;)Z

    .line 226
    .line 227
    .line 228
    move-result v11

    .line 229
    if-eqz v11, :cond_b

    .line 230
    .line 231
    goto :goto_3

    .line 232
    :cond_b
    const-string v11, "_embedded"

    .line 233
    .line 234
    invoke-virtual {v9, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 235
    .line 236
    .line 237
    move-result-object v11

    .line 238
    if-eqz v11, :cond_c

    .line 239
    .line 240
    invoke-virtual {v11, v5}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 241
    .line 242
    .line 243
    move-result-object v11

    .line 244
    goto :goto_7

    .line 245
    :cond_c
    move-object/from16 v11, p0

    .line 246
    .line 247
    :goto_7
    if-eqz v11, :cond_6

    .line 248
    .line 249
    invoke-virtual {v11}, Lorg/json/JSONArray;->length()I

    .line 250
    .line 251
    .line 252
    move-result v12

    .line 253
    if-nez v12, :cond_d

    .line 254
    .line 255
    goto :goto_3

    .line 256
    :cond_d
    invoke-virtual {v11, v7}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 257
    .line 258
    .line 259
    move-result-object v11

    .line 260
    if-nez v11, :cond_e

    .line 261
    .line 262
    goto :goto_3

    .line 263
    :cond_e
    const-string v12, "mime_type"

    .line 264
    .line 265
    invoke-virtual {v11, v12, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v12

    .line 269
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 270
    .line 271
    invoke-virtual {v12, v13}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 272
    .line 273
    .line 274
    move-result-object v12

    .line 275
    const-string v13, "image/jpeg"

    .line 276
    .line 277
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 278
    .line 279
    .line 280
    move-result v13

    .line 281
    if-nez v13, :cond_f

    .line 282
    .line 283
    const-string v13, "image/jpg"

    .line 284
    .line 285
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v13

    .line 289
    if-nez v13, :cond_f

    .line 290
    .line 291
    const-string v13, "image/webp"

    .line 292
    .line 293
    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 294
    .line 295
    .line 296
    move-result v12

    .line 297
    if-eqz v12, :cond_6

    .line 298
    .line 299
    :cond_f
    const-string v12, "media_details"

    .line 300
    .line 301
    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 302
    .line 303
    .line 304
    move-result-object v12

    .line 305
    if-nez v12, :cond_10

    .line 306
    .line 307
    goto :goto_3

    .line 308
    :cond_10
    const-string v13, "width"

    .line 309
    .line 310
    invoke-virtual {v12, v13, v7}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 311
    .line 312
    .line 313
    move-result v13

    .line 314
    const-string v14, "height"

    .line 315
    .line 316
    invoke-virtual {v12, v14, v7}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    .line 317
    .line 318
    .line 319
    move-result v14

    .line 320
    move/from16 v15, p4

    .line 321
    .line 322
    move/from16 v7, p5

    .line 323
    .line 324
    if-lt v13, v15, :cond_7

    .line 325
    .line 326
    if-ge v14, v7, :cond_11

    .line 327
    .line 328
    :goto_8
    goto/16 :goto_4

    .line 329
    .line 330
    :cond_11
    int-to-float v13, v13

    .line 331
    int-to-float v14, v14

    .line 332
    div-float/2addr v13, v14

    .line 333
    const v14, 0x400ccccd    # 2.2f

    .line 334
    .line 335
    .line 336
    cmpl-float v14, v13, v14

    .line 337
    .line 338
    if-gtz v14, :cond_7

    .line 339
    .line 340
    const v14, 0x3eb33333    # 0.35f

    .line 341
    .line 342
    .line 343
    cmpg-float v13, v13, v14

    .line 344
    .line 345
    if-gez v13, :cond_12

    .line 346
    .line 347
    :goto_9
    goto :goto_8

    .line 348
    :cond_12
    invoke-virtual {v11, v1, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 349
    .line 350
    .line 351
    move-result-object v20

    .line 352
    invoke-virtual/range {v20 .. v20}, Ljava/lang/String;->isEmpty()Z

    .line 353
    .line 354
    .line 355
    move-result v11

    .line 356
    if-eqz v11, :cond_13

    .line 357
    .line 358
    goto :goto_9

    .line 359
    :cond_13
    const-string v11, "sizes"

    .line 360
    .line 361
    invoke-virtual {v12, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 362
    .line 363
    .line 364
    move-result-object v11

    .line 365
    const-string v12, "medium_large"

    .line 366
    .line 367
    if-nez v11, :cond_14

    .line 368
    .line 369
    goto :goto_a

    .line 370
    :cond_14
    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 371
    .line 372
    .line 373
    move-result-object v12

    .line 374
    if-eqz v12, :cond_15

    .line 375
    .line 376
    invoke-virtual {v12, v1, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 377
    .line 378
    .line 379
    move-result-object v12

    .line 380
    goto :goto_b

    .line 381
    :cond_15
    :goto_a
    move-object v12, v10

    .line 382
    :goto_b
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    .line 383
    .line 384
    .line 385
    move-result v13

    .line 386
    if-eqz v13, :cond_18

    .line 387
    .line 388
    const-string v12, "large"

    .line 389
    .line 390
    if-nez v11, :cond_16

    .line 391
    .line 392
    goto :goto_c

    .line 393
    :cond_16
    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 394
    .line 395
    .line 396
    move-result-object v12

    .line 397
    if-eqz v12, :cond_17

    .line 398
    .line 399
    invoke-virtual {v12, v1, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 400
    .line 401
    .line 402
    move-result-object v12

    .line 403
    goto :goto_d

    .line 404
    :cond_17
    :goto_c
    move-object v12, v10

    .line 405
    :cond_18
    :goto_d
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    .line 406
    .line 407
    .line 408
    move-result v13

    .line 409
    if-eqz v13, :cond_1b

    .line 410
    .line 411
    const-string v12, "medium"

    .line 412
    .line 413
    if-nez v11, :cond_19

    .line 414
    .line 415
    goto :goto_e

    .line 416
    :cond_19
    invoke-virtual {v11, v12}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 417
    .line 418
    .line 419
    move-result-object v11

    .line 420
    if-eqz v11, :cond_1a

    .line 421
    .line 422
    invoke-virtual {v11, v1, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v11

    .line 426
    move-object v12, v11

    .line 427
    goto :goto_f

    .line 428
    :cond_1a
    :goto_e
    move-object v12, v10

    .line 429
    :cond_1b
    :goto_f
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    .line 430
    .line 431
    .line 432
    move-result v11

    .line 433
    if-eqz v11, :cond_1c

    .line 434
    .line 435
    move-object/from16 v19, v20

    .line 436
    .line 437
    goto :goto_10

    .line 438
    :cond_1c
    move-object/from16 v19, v12

    .line 439
    .line 440
    :goto_10
    const-string v11, "id"

    .line 441
    .line 442
    invoke-virtual/range {v20 .. v20}, Ljava/lang/String;->hashCode()I

    .line 443
    .line 444
    .line 445
    move-result v12

    .line 446
    int-to-long v12, v12

    .line 447
    invoke-virtual {v9, v11, v12, v13}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 448
    .line 449
    .line 450
    move-result-wide v11

    .line 451
    const-string v13, "author"

    .line 452
    .line 453
    move-object v14, v1

    .line 454
    move-object/from16 p3, v2

    .line 455
    .line 456
    const-wide/16 v1, 0x0

    .line 457
    .line 458
    move/from16 v25, v3

    .line 459
    .line 460
    move-object/from16 v24, v4

    .line 461
    .line 462
    invoke-virtual {v9, v13, v1, v2}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    .line 463
    .line 464
    .line 465
    move-result-wide v3

    .line 466
    const-string v13, "date"

    .line 467
    .line 468
    invoke-virtual {v9, v13, v10}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 469
    .line 470
    .line 471
    move-result-object v9

    .line 472
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 473
    .line 474
    .line 475
    move-result v13

    .line 476
    move-wide/from16 v16, v1

    .line 477
    .line 478
    const/4 v1, 0x7

    .line 479
    if-lt v13, v1, :cond_1d

    .line 480
    .line 481
    const/4 v2, 0x0

    .line 482
    invoke-virtual {v9, v2, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 483
    .line 484
    .line 485
    move-result-object v1

    .line 486
    goto :goto_11

    .line 487
    :cond_1d
    move-object v1, v10

    .line 488
    :goto_11
    cmp-long v2, v3, v16

    .line 489
    .line 490
    if-lez v2, :cond_1e

    .line 491
    .line 492
    new-instance v2, Ljava/lang/StringBuilder;

    .line 493
    .line 494
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 495
    .line 496
    .line 497
    const-string v9, "wp_auth_"

    .line 498
    .line 499
    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 500
    .line 501
    .line 502
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 503
    .line 504
    .line 505
    const-string v3, "_"

    .line 506
    .line 507
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 508
    .line 509
    .line 510
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 511
    .line 512
    .line 513
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 514
    .line 515
    .line 516
    move-result-object v10

    .line 517
    :cond_1e
    invoke-static/range {p3 .. p3}, LS3/j;->k(Ljava/lang/String;)Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v1

    .line 521
    new-instance v2, Ljava/lang/StringBuilder;

    .line 522
    .line 523
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 524
    .line 525
    .line 526
    const-string v3, "wp_"

    .line 527
    .line 528
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 529
    .line 530
    .line 531
    invoke-virtual {v2, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 532
    .line 533
    .line 534
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 535
    .line 536
    .line 537
    move-result-object v18

    .line 538
    new-instance v16, LS3/c;

    .line 539
    .line 540
    const-string v23, ""

    .line 541
    .line 542
    const/16 v17, 0x1

    .line 543
    .line 544
    move-object/from16 v21, v20

    .line 545
    .line 546
    move-object/from16 v22, p1

    .line 547
    .line 548
    invoke-direct/range {v16 .. v23}, LS3/c;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 549
    .line 550
    .line 551
    move-object/from16 v2, v16

    .line 552
    .line 553
    new-instance v3, LS3/e;

    .line 554
    .line 555
    invoke-direct {v3, v2, v10, v1}, LS3/e;-><init>(LS3/c;Ljava/lang/String;Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 559
    .line 560
    .line 561
    :goto_12
    add-int/lit8 v3, v25, 0x1

    .line 562
    .line 563
    move-object v1, v14

    .line 564
    move-object/from16 v4, v24

    .line 565
    .line 566
    const/4 v7, 0x0

    .line 567
    goto/16 :goto_0

    .line 568
    .line 569
    :cond_1f
    new-instance v1, LS3/i;

    .line 570
    .line 571
    iget v0, v0, LH0/b;->b:I

    .line 572
    .line 573
    invoke-direct {v1, v0, v6}, LS3/i;-><init>(ILjava/util/ArrayList;)V

    .line 574
    .line 575
    .line 576
    return-object v1

    .line 577
    :goto_13
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 578
    .line 579
    .line 580
    new-instance v0, LS3/i;

    .line 581
    .line 582
    const/4 v2, 0x0

    .line 583
    invoke-direct {v0, v2, v6}, LS3/i;-><init>(ILjava/util/ArrayList;)V

    .line 584
    .line 585
    .line 586
    return-object v0

    .line 587
    :goto_14
    return-object p0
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

.method public static k(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    .line 1
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "[^a-z]+"

    .line 8
    .line 9
    const-string v1, " "

    .line 10
    .line 11
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 24
    .line 25
    const-string p0, ""

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_0
    const-string v0, "\\s+"

    .line 29
    .line 30
    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance v0, Ljava/lang/StringBuilder;

    .line 35
    .line 36
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 37
    .line 38
    .line 39
    array-length v1, p0

    .line 40
    const/4 v2, 0x0

    .line 41
    const/4 v3, 0x0

    .line 42
    :goto_0
    if-ge v2, v1, :cond_4

    .line 43
    .line 44
    aget-object v4, p0, v2

    .line 45
    .line 46
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 47
    .line 48
    .line 49
    move-result v5

    .line 50
    const/4 v6, 0x2

    .line 51
    if-le v5, v6, :cond_3

    .line 52
    .line 53
    const-string v5, "the"

    .line 54
    .line 55
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    .line 57
    .line 58
    move-result v5

    .line 59
    if-nez v5, :cond_3

    .line 60
    .line 61
    const-string v5, "and"

    .line 62
    .line 63
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    if-nez v5, :cond_3

    .line 68
    .line 69
    const-string v5, "with"

    .line 70
    .line 71
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    if-nez v5, :cond_3

    .line 76
    .line 77
    const-string v5, "from"

    .line 78
    .line 79
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    .line 81
    .line 82
    move-result v5

    .line 83
    if-nez v5, :cond_3

    .line 84
    .line 85
    const-string v5, "over"

    .line 86
    .line 87
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    .line 89
    .line 90
    move-result v5

    .line 91
    if-nez v5, :cond_3

    .line 92
    .line 93
    const-string v5, "near"

    .line 94
    .line 95
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    if-nez v5, :cond_3

    .line 100
    .line 101
    const-string v5, "view"

    .line 102
    .line 103
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    if-nez v5, :cond_3

    .line 108
    .line 109
    const-string v5, "photo"

    .line 110
    .line 111
    invoke-virtual {v5, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result v5

    .line 115
    if-eqz v5, :cond_1

    .line 116
    .line 117
    goto :goto_1

    .line 118
    :cond_1
    if-lez v3, :cond_2

    .line 119
    .line 120
    const/16 v5, 0x5f

    .line 121
    .line 122
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    :cond_2
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 126
    .line 127
    .line 128
    add-int/lit8 v3, v3, 0x1

    .line 129
    .line 130
    const/4 v4, 0x3

    .line 131
    if-lt v3, v4, :cond_3

    .line 132
    .line 133
    goto :goto_2

    .line 134
    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 135
    .line 136
    goto :goto_0

    .line 137
    :cond_4
    :goto_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    .line 139
    .line 140
    move-result-object p0

    .line 141
    return-object p0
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

.method public static t(Ljava/lang/String;)LH0/b;
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Ljava/net/URL;

    .line 3
    .line 4
    invoke-direct {v1, p0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    invoke-virtual {v1}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Ljava/net/HttpURLConnection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    .line 12
    .line 13
    :try_start_1
    const-string v1, "GET"

    .line 14
    .line 15
    invoke-virtual {p0, v1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    const/16 v1, 0x1b58

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 21
    .line 22
    .line 23
    const/16 v1, 0x2328

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Ljava/net/URLConnection;->setReadTimeout(I)V

    .line 26
    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    invoke-virtual {p0, v1}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    .line 30
    .line 31
    .line 32
    const-string v2, "User-Agent"

    .line 33
    .line 34
    const-string v3, "LauncherWallpaperPicker/1.0 (Android; CC0 Scenic Client)"

    .line 35
    .line 36
    invoke-virtual {p0, v2, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    const-string v2, "Accept"

    .line 40
    .line 41
    const-string v3, "application/json, text/html"

    .line 42
    .line 43
    invoke-virtual {p0, v2, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    .line 47
    .line 48
    .line 49
    move-result v2

    .line 50
    const/16 v3, 0xc8

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    if-ne v2, v3, :cond_5

    .line 54
    .line 55
    const-string v2, "X-WP-TotalPages"

    .line 56
    .line 57
    invoke-virtual {p0, v2}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    .line 58
    .line 59
    .line 60
    move-result-object v2

    .line 61
    if-eqz v2, :cond_0

    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    if-nez v3, :cond_0

    .line 68
    .line 69
    :try_start_2
    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    invoke-static {v4, v2}, Ljava/lang/Math;->max(II)I

    .line 78
    .line 79
    .line 80
    move-result v1
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 81
    goto :goto_0

    .line 82
    :catchall_0
    move-exception v1

    .line 83
    goto/16 :goto_7

    .line 84
    .line 85
    :catch_0
    :cond_0
    :goto_0
    :try_start_3
    invoke-virtual {p0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    .line 86
    .line 87
    .line 88
    move-result-object v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 89
    :try_start_4
    new-instance v3, LH0/b;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 90
    .line 91
    if-nez v2, :cond_1

    .line 92
    .line 93
    :catch_1
    move-object v4, v0

    .line 94
    goto :goto_4

    .line 95
    :cond_1
    :try_start_5
    new-instance v5, Ljava/io/ByteArrayOutputStream;

    .line 96
    .line 97
    const/16 v6, 0x2000

    .line 98
    .line 99
    invoke-direct {v5, v6}, Ljava/io/ByteArrayOutputStream;-><init>(I)V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 100
    .line 101
    .line 102
    const/16 v6, 0x1000

    .line 103
    .line 104
    :try_start_6
    new-array v6, v6, [B

    .line 105
    .line 106
    :goto_1
    invoke-virtual {v2, v6}, Ljava/io/InputStream;->read([B)I

    .line 107
    .line 108
    .line 109
    move-result v7

    .line 110
    const/4 v8, -0x1

    .line 111
    if-eq v7, v8, :cond_2

    .line 112
    .line 113
    invoke-virtual {v5, v6, v4, v7}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    .line 114
    .line 115
    .line 116
    goto :goto_1

    .line 117
    :catchall_1
    move-exception v4

    .line 118
    goto :goto_2

    .line 119
    :cond_2
    sget-object v4, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 120
    .line 121
    invoke-virtual {v4}, Ljava/nio/charset/Charset;->name()Ljava/lang/String;

    .line 122
    .line 123
    .line 124
    move-result-object v4

    .line 125
    invoke-virtual {v5, v4}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 129
    :try_start_7
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 130
    .line 131
    .line 132
    goto :goto_4

    .line 133
    :goto_2
    :try_start_8
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 134
    .line 135
    .line 136
    goto :goto_3

    .line 137
    :catchall_2
    move-exception v5

    .line 138
    :try_start_9
    invoke-virtual {v4, v5}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 139
    .line 140
    .line 141
    :goto_3
    throw v4
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 142
    :goto_4
    :try_start_a
    invoke-direct {v3, v4, v1}, LH0/b;-><init>(Ljava/lang/String;I)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    .line 143
    .line 144
    .line 145
    if-eqz v2, :cond_3

    .line 146
    .line 147
    :try_start_b
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 148
    .line 149
    .line 150
    :cond_3
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 151
    .line 152
    .line 153
    return-object v3

    .line 154
    :catchall_3
    move-exception v1

    .line 155
    if-eqz v2, :cond_4

    .line 156
    .line 157
    :try_start_c
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 158
    .line 159
    .line 160
    goto :goto_5

    .line 161
    :catchall_4
    move-exception v2

    .line 162
    :try_start_d
    invoke-virtual {v1, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 163
    .line 164
    .line 165
    :cond_4
    :goto_5
    throw v1

    .line 166
    :cond_5
    const/16 v1, 0x190

    .line 167
    .line 168
    if-ne v2, v1, :cond_6

    .line 169
    .line 170
    new-instance v1, LH0/b;

    .line 171
    .line 172
    const-string v2, "[]"

    .line 173
    .line 174
    invoke-direct {v1, v2, v4}, LH0/b;-><init>(Ljava/lang/String;I)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 175
    .line 176
    .line 177
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 178
    .line 179
    .line 180
    return-object v1

    .line 181
    :cond_6
    :goto_6
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 182
    .line 183
    .line 184
    goto :goto_8

    .line 185
    :catchall_5
    move-exception v1

    .line 186
    move-object p0, v0

    .line 187
    :goto_7
    :try_start_e
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 188
    .line 189
    .line 190
    if-eqz p0, :cond_7

    .line 191
    .line 192
    goto :goto_6

    .line 193
    :cond_7
    :goto_8
    return-object v0

    .line 194
    :catchall_6
    move-exception v0

    .line 195
    if-eqz p0, :cond_8

    .line 196
    .line 197
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 198
    .line 199
    .line 200
    :cond_8
    throw v0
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

.method public static u(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    const-string v0, "christmas"

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_16

    .line 14
    .line 15
    const-string v1, "noel"

    .line 16
    .line 17
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_16

    .line 22
    .line 23
    const-string v1, "xmas"

    .line 24
    .line 25
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_0

    .line 30
    .line 31
    goto/16 :goto_8

    .line 32
    .line 33
    :cond_0
    const-string v0, "tet"

    .line 34
    .line 35
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_15

    .line 40
    .line 41
    const-string v0, "lunar"

    .line 42
    .line 43
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    goto/16 :goto_7

    .line 50
    .line 51
    :cond_1
    const-string v0, "winter"

    .line 52
    .line 53
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v1

    .line 57
    if-nez v1, :cond_14

    .line 58
    .line 59
    const-string v1, "snow"

    .line 60
    .line 61
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    if-nez v1, :cond_14

    .line 66
    .line 67
    const-string v1, "ice"

    .line 68
    .line 69
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-nez v1, :cond_14

    .line 74
    .line 75
    const-string v1, "glacier"

    .line 76
    .line 77
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 78
    .line 79
    .line 80
    move-result v1

    .line 81
    if-eqz v1, :cond_2

    .line 82
    .line 83
    goto/16 :goto_6

    .line 84
    .line 85
    :cond_2
    const-string v0, "spring"

    .line 86
    .line 87
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-nez v1, :cond_14

    .line 92
    .line 93
    const-string v1, "sakura"

    .line 94
    .line 95
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-nez v1, :cond_14

    .line 100
    .line 101
    const-string v1, "cherry"

    .line 102
    .line 103
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    if-nez v1, :cond_14

    .line 108
    .line 109
    const-string v1, "blossom"

    .line 110
    .line 111
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_14

    .line 116
    .line 117
    const-string v1, "tulip"

    .line 118
    .line 119
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 120
    .line 121
    .line 122
    move-result v1

    .line 123
    if-eqz v1, :cond_3

    .line 124
    .line 125
    goto/16 :goto_6

    .line 126
    .line 127
    :cond_3
    const-string v0, "summer"

    .line 128
    .line 129
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 130
    .line 131
    .line 132
    move-result v1

    .line 133
    if-nez v1, :cond_14

    .line 134
    .line 135
    const-string v1, "tropical"

    .line 136
    .line 137
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 138
    .line 139
    .line 140
    move-result v1

    .line 141
    if-nez v1, :cond_14

    .line 142
    .line 143
    const-string v1, "palm"

    .line 144
    .line 145
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_4

    .line 150
    .line 151
    goto/16 :goto_6

    .line 152
    .line 153
    :cond_4
    const-string v0, "autumn"

    .line 154
    .line 155
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 156
    .line 157
    .line 158
    move-result v1

    .line 159
    if-nez v1, :cond_14

    .line 160
    .line 161
    const-string v1, "fall"

    .line 162
    .line 163
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    if-nez v1, :cond_14

    .line 168
    .line 169
    const-string v1, "maple"

    .line 170
    .line 171
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    if-eqz v1, :cond_5

    .line 176
    .line 177
    goto/16 :goto_6

    .line 178
    .line 179
    :cond_5
    const-string v0, "mountain"

    .line 180
    .line 181
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    if-nez v0, :cond_13

    .line 186
    .line 187
    const-string v0, "alp"

    .line 188
    .line 189
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_13

    .line 194
    .line 195
    const-string v0, "peak"

    .line 196
    .line 197
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-nez v0, :cond_13

    .line 202
    .line 203
    const-string v0, "volcano"

    .line 204
    .line 205
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-nez v0, :cond_13

    .line 210
    .line 211
    const-string v0, "fjord"

    .line 212
    .line 213
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    if-eqz v0, :cond_6

    .line 218
    .line 219
    goto/16 :goto_5

    .line 220
    .line 221
    :cond_6
    const-string v0, "ocean"

    .line 222
    .line 223
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-nez v1, :cond_12

    .line 228
    .line 229
    const-string v1, "sea"

    .line 230
    .line 231
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 232
    .line 233
    .line 234
    move-result v1

    .line 235
    if-nez v1, :cond_12

    .line 236
    .line 237
    const-string v1, "beach"

    .line 238
    .line 239
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 240
    .line 241
    .line 242
    move-result v1

    .line 243
    if-nez v1, :cond_12

    .line 244
    .line 245
    const-string v1, "wave"

    .line 246
    .line 247
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 248
    .line 249
    .line 250
    move-result v1

    .line 251
    if-nez v1, :cond_12

    .line 252
    .line 253
    const-string v1, "coast"

    .line 254
    .line 255
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 256
    .line 257
    .line 258
    move-result v1

    .line 259
    if-eqz v1, :cond_7

    .line 260
    .line 261
    goto/16 :goto_4

    .line 262
    .line 263
    :cond_7
    const-string v0, "forest"

    .line 264
    .line 265
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 266
    .line 267
    .line 268
    move-result v1

    .line 269
    if-nez v1, :cond_12

    .line 270
    .line 271
    const-string v1, "tree"

    .line 272
    .line 273
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 274
    .line 275
    .line 276
    move-result v1

    .line 277
    if-nez v1, :cond_12

    .line 278
    .line 279
    const-string v1, "wood"

    .line 280
    .line 281
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-nez v1, :cond_12

    .line 286
    .line 287
    const-string v1, "bamboo"

    .line 288
    .line 289
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    if-nez v1, :cond_12

    .line 294
    .line 295
    const-string v1, "jungle"

    .line 296
    .line 297
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    if-nez v1, :cond_12

    .line 302
    .line 303
    const-string v1, "leaf"

    .line 304
    .line 305
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    if-eqz v1, :cond_8

    .line 310
    .line 311
    goto/16 :goto_4

    .line 312
    .line 313
    :cond_8
    const-string v0, "flower"

    .line 314
    .line 315
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 316
    .line 317
    .line 318
    move-result v0

    .line 319
    if-nez v0, :cond_11

    .line 320
    .line 321
    const-string v0, "rose"

    .line 322
    .line 323
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 324
    .line 325
    .line 326
    move-result v0

    .line 327
    if-nez v0, :cond_11

    .line 328
    .line 329
    const-string v0, "orchid"

    .line 330
    .line 331
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 332
    .line 333
    .line 334
    move-result v0

    .line 335
    if-nez v0, :cond_11

    .line 336
    .line 337
    const-string v0, "lavender"

    .line 338
    .line 339
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 340
    .line 341
    .line 342
    move-result v0

    .line 343
    if-nez v0, :cond_11

    .line 344
    .line 345
    const-string v0, "lotus"

    .line 346
    .line 347
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    if-eqz v0, :cond_9

    .line 352
    .line 353
    goto/16 :goto_3

    .line 354
    .line 355
    :cond_9
    const-string v0, "sky"

    .line 356
    .line 357
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 358
    .line 359
    .line 360
    move-result v1

    .line 361
    if-nez v1, :cond_10

    .line 362
    .line 363
    const-string v1, "sunset"

    .line 364
    .line 365
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 366
    .line 367
    .line 368
    move-result v1

    .line 369
    if-nez v1, :cond_10

    .line 370
    .line 371
    const-string v1, "sunrise"

    .line 372
    .line 373
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 374
    .line 375
    .line 376
    move-result v1

    .line 377
    if-nez v1, :cond_10

    .line 378
    .line 379
    const-string v1, "night"

    .line 380
    .line 381
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 382
    .line 383
    .line 384
    move-result v1

    .line 385
    if-nez v1, :cond_10

    .line 386
    .line 387
    const-string v1, "star"

    .line 388
    .line 389
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 390
    .line 391
    .line 392
    move-result v1

    .line 393
    if-nez v1, :cond_10

    .line 394
    .line 395
    const-string v1, "milky"

    .line 396
    .line 397
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 398
    .line 399
    .line 400
    move-result v1

    .line 401
    if-nez v1, :cond_10

    .line 402
    .line 403
    const-string v1, "aurora"

    .line 404
    .line 405
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 406
    .line 407
    .line 408
    move-result v1

    .line 409
    if-nez v1, :cond_10

    .line 410
    .line 411
    const-string v1, "cloud"

    .line 412
    .line 413
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 414
    .line 415
    .line 416
    move-result v1

    .line 417
    if-eqz v1, :cond_a

    .line 418
    .line 419
    goto :goto_2

    .line 420
    :cond_a
    const-string v0, "waterfall"

    .line 421
    .line 422
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 423
    .line 424
    .line 425
    move-result v0

    .line 426
    if-nez v0, :cond_f

    .line 427
    .line 428
    const-string v0, "cascade"

    .line 429
    .line 430
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 431
    .line 432
    .line 433
    move-result v0

    .line 434
    if-eqz v0, :cond_b

    .line 435
    .line 436
    goto :goto_1

    .line 437
    :cond_b
    const-string v0, "desert"

    .line 438
    .line 439
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 440
    .line 441
    .line 442
    move-result v1

    .line 443
    if-nez v1, :cond_e

    .line 444
    .line 445
    const-string v1, "dune"

    .line 446
    .line 447
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 448
    .line 449
    .line 450
    move-result v1

    .line 451
    if-nez v1, :cond_e

    .line 452
    .line 453
    const-string v1, "canyon"

    .line 454
    .line 455
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 456
    .line 457
    .line 458
    move-result v1

    .line 459
    if-eqz v1, :cond_c

    .line 460
    .line 461
    goto :goto_0

    .line 462
    :cond_c
    const-string v0, "nature"

    .line 463
    .line 464
    invoke-virtual {p0, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 465
    .line 466
    .line 467
    move-result v1

    .line 468
    if-nez v1, :cond_e

    .line 469
    .line 470
    const-string v1, "landscape"

    .line 471
    .line 472
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 473
    .line 474
    .line 475
    move-result v1

    .line 476
    if-nez v1, :cond_e

    .line 477
    .line 478
    const-string v1, "lake"

    .line 479
    .line 480
    invoke-virtual {p0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 481
    .line 482
    .line 483
    move-result p0

    .line 484
    if-eqz p0, :cond_d

    .line 485
    .line 486
    goto :goto_0

    .line 487
    :cond_d
    const/4 p0, 0x0

    .line 488
    return-object p0

    .line 489
    :cond_e
    :goto_0
    return-object v0

    .line 490
    :cond_f
    :goto_1
    const-string p0, "waterfalls"

    .line 491
    .line 492
    return-object p0

    .line 493
    :cond_10
    :goto_2
    return-object v0

    .line 494
    :cond_11
    :goto_3
    const-string p0, "flowers"

    .line 495
    .line 496
    return-object p0

    .line 497
    :cond_12
    :goto_4
    return-object v0

    .line 498
    :cond_13
    :goto_5
    const-string p0, "mountains"

    .line 499
    .line 500
    return-object p0

    .line 501
    :cond_14
    :goto_6
    return-object v0

    .line 502
    :cond_15
    :goto_7
    const-string p0, "lunar_new_year"

    .line 503
    .line 504
    return-object p0

    .line 505
    :cond_16
    :goto_8
    return-object v0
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

.method public static z(Ljava/util/Calendar;)Ljava/lang/String;
    .locals 3

    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Ljava/util/Calendar;->get(I)I

    .line 3
    .line 4
    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x5

    .line 7
    invoke-virtual {p0, v1}, Ljava/util/Calendar;->get(I)I

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    const/16 v1, 0xb

    .line 12
    .line 13
    if-eq v0, v1, :cond_4

    .line 14
    .line 15
    const/16 v1, 0xa

    .line 16
    .line 17
    const/16 v2, 0xf

    .line 18
    .line 19
    if-ne v0, v1, :cond_0

    .line 20
    .line 21
    if-ge p0, v2, :cond_4

    .line 22
    .line 23
    :cond_0
    if-eqz v0, :cond_4

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    if-ne v0, v1, :cond_1

    .line 27
    .line 28
    if-gt p0, v2, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p0, 0x4

    .line 32
    if-gt v0, p0, :cond_2

    .line 33
    .line 34
    const-string p0, "spring"

    .line 35
    .line 36
    return-object p0

    .line 37
    :cond_2
    const/4 p0, 0x7

    .line 38
    if-gt v0, p0, :cond_3

    .line 39
    .line 40
    const-string p0, "summer"

    .line 41
    .line 42
    return-object p0

    .line 43
    :cond_3
    const-string p0, "autumn"

    .line 44
    .line 45
    return-object p0

    .line 46
    :cond_4
    :goto_0
    const-string p0, "winter"

    .line 47
    .line 48
    return-object p0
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
.end method


# virtual methods
.method public final declared-synchronized A(Landroid/content/Context;Ljava/lang/String;)Ljava/util/ArrayList;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p1}, LS3/j;->i(Landroid/content/Context;)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget-boolean v0, p0, LS3/j;->k:Z

    .line 7
    .line 8
    if-eq p1, v0, :cond_0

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
    iput-boolean p1, p0, LS3/j;->k:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, LS3/j;->j:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_3

    .line 25
    :cond_1
    :goto_1
    invoke-virtual {p0, p2}, LS3/j;->g(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    new-instance p1, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    const-string v0, ""

    .line 34
    .line 35
    invoke-virtual {p0, p2, v0, p1}, LS3/j;->f(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 36
    .line 37
    .line 38
    const-string v0, "featured"

    .line 39
    .line 40
    invoke-virtual {v0, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_2

    .line 45
    .line 46
    iget-object v0, p0, LS3/j;->j:Ljava/util/HashMap;

    .line 47
    .line 48
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object p2

    .line 52
    check-cast p2, Ljava/util/List;

    .line 53
    .line 54
    if-eqz p2, :cond_2

    .line 55
    .line 56
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    if-nez v0, :cond_2

    .line 61
    .line 62
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 63
    .line 64
    .line 65
    move-result-object p2

    .line 66
    :goto_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_2

    .line 71
    .line 72
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    check-cast v0, LS3/c;

    .line 77
    .line 78
    invoke-virtual {p0, p1, v0}, LS3/j;->b(Ljava/util/ArrayList;LS3/c;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 79
    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_2
    monitor-exit p0

    .line 83
    return-object p1

    .line 84
    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 85
    throw p1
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
.end method

.method public final C(Z)Ljava/util/List;
    .locals 8

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    iget-boolean p1, p0, LS3/j;->d:Z

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, LS3/j;->c:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-nez p1, :cond_0

    .line 14
    .line 15
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 16
    .line 17
    return-object p1

    .line 18
    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    const-string v0, "https://drive.google.com/embeddedfolderview?id=1-wMiDms88RtIwUodjZTPiRGW_CZbq-vl"

    .line 24
    .line 25
    invoke-static {v0}, LS3/j;->t(Ljava/lang/String;)LH0/b;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x1

    .line 30
    if-eqz v0, :cond_7

    .line 31
    .line 32
    iget-object v0, v0, LH0/b;->a:Ljava/lang/String;

    .line 33
    .line 34
    if-eqz v0, :cond_7

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 37
    .line 38
    .line 39
    move-result v2

    .line 40
    if-eqz v2, :cond_1

    .line 41
    .line 42
    goto/16 :goto_1

    .line 43
    .line 44
    :cond_1
    new-instance v2, Ljava/util/LinkedHashSet;

    .line 45
    .line 46
    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    .line 47
    .line 48
    .line 49
    sget-object v3, LS3/j;->v:Ljava/util/regex/Pattern;

    .line 50
    .line 51
    invoke-virtual {v3, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    :cond_2
    :goto_0
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_7

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v3

    .line 65
    const/4 v4, 0x2

    .line 66
    invoke-virtual {v0, v4}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v4

    .line 70
    if-eqz v3, :cond_2

    .line 71
    .line 72
    if-nez v4, :cond_3

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_3
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 84
    .line 85
    .line 86
    move-result v5

    .line 87
    if-nez v5, :cond_2

    .line 88
    .line 89
    const-string v5, "1-wMiDms88RtIwUodjZTPiRGW_CZbq-vl"

    .line 90
    .line 91
    invoke-virtual {v3, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v5

    .line 95
    if-eqz v5, :cond_4

    .line 96
    .line 97
    goto :goto_0

    .line 98
    :cond_4
    sget-object v5, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 99
    .line 100
    invoke-virtual {v4, v5}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    const-string v6, ".md"

    .line 105
    .line 106
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 107
    .line 108
    .line 109
    move-result v6

    .line 110
    if-nez v6, :cond_2

    .line 111
    .line 112
    const-string v6, ".txt"

    .line 113
    .line 114
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 115
    .line 116
    .line 117
    move-result v6

    .line 118
    if-nez v6, :cond_2

    .line 119
    .line 120
    const-string v6, ".json"

    .line 121
    .line 122
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 123
    .line 124
    .line 125
    move-result v6

    .line 126
    if-nez v6, :cond_2

    .line 127
    .line 128
    const-string v6, ".pdf"

    .line 129
    .line 130
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 131
    .line 132
    .line 133
    move-result v6

    .line 134
    if-nez v6, :cond_2

    .line 135
    .line 136
    const-string v6, ".zip"

    .line 137
    .line 138
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 139
    .line 140
    .line 141
    move-result v6

    .line 142
    if-eqz v6, :cond_5

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_5
    const-string v6, ".webp"

    .line 146
    .line 147
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    if-nez v6, :cond_6

    .line 152
    .line 153
    const-string v6, ".jpg"

    .line 154
    .line 155
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 156
    .line 157
    .line 158
    move-result v6

    .line 159
    if-nez v6, :cond_6

    .line 160
    .line 161
    const-string v6, ".jpeg"

    .line 162
    .line 163
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result v6

    .line 167
    if-nez v6, :cond_6

    .line 168
    .line 169
    const-string v6, ".png"

    .line 170
    .line 171
    invoke-virtual {v5, v6}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 172
    .line 173
    .line 174
    move-result v6

    .line 175
    if-nez v6, :cond_6

    .line 176
    .line 177
    const-string v6, "."

    .line 178
    .line 179
    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    if-nez v5, :cond_2

    .line 184
    .line 185
    :cond_6
    invoke-virtual {v2, v3}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v5

    .line 189
    if-eqz v5, :cond_2

    .line 190
    .line 191
    invoke-static {v3, v4}, LS3/j;->c(Ljava/lang/String;Ljava/lang/String;)LS3/f;

    .line 192
    .line 193
    .line 194
    move-result-object v3

    .line 195
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    goto/16 :goto_0

    .line 199
    .line 200
    :cond_7
    :goto_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_8

    .line 205
    .line 206
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 207
    .line 208
    return-object p1

    .line 209
    :cond_8
    invoke-static {p1}, LS3/j;->B(Ljava/util/ArrayList;)V

    .line 210
    .line 211
    .line 212
    :try_start_0
    new-instance v0, Lorg/json/JSONArray;

    .line 213
    .line 214
    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 215
    .line 216
    .line 217
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 218
    .line 219
    .line 220
    move-result v2

    .line 221
    const/4 v3, 0x0

    .line 222
    :goto_2
    if-ge v3, v2, :cond_9

    .line 223
    .line 224
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v4

    .line 228
    add-int/lit8 v3, v3, 0x1

    .line 229
    .line 230
    check-cast v4, LS3/f;

    .line 231
    .line 232
    new-instance v5, Lorg/json/JSONObject;

    .line 233
    .line 234
    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    .line 235
    .line 236
    .line 237
    const-string v6, "id"

    .line 238
    .line 239
    iget-object v7, v4, LS3/f;->a:Ljava/lang/String;

    .line 240
    .line 241
    invoke-virtual {v5, v6, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 242
    .line 243
    .line 244
    const-string v6, "name"

    .line 245
    .line 246
    iget-object v4, v4, LS3/f;->b:Ljava/lang/String;

    .line 247
    .line 248
    invoke-virtual {v5, v6, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v0, v5}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 252
    .line 253
    .line 254
    goto :goto_2

    .line 255
    :catchall_0
    move-exception v0

    .line 256
    goto :goto_3

    .line 257
    :cond_9
    iget-object v2, p0, LS3/j;->a:Lw3/k0;

    .line 258
    .line 259
    const-string v3, "wallpaper_theme_drive_cache_v1"

    .line 260
    .line 261
    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    invoke-virtual {v2, v3, v0}, Lw3/k0;->i(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 266
    .line 267
    .line 268
    goto :goto_4

    .line 269
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 270
    .line 271
    .line 272
    :goto_4
    monitor-enter p0

    .line 273
    :try_start_1
    iget-object v0, p0, LS3/j;->c:Ljava/util/ArrayList;

    .line 274
    .line 275
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 276
    .line 277
    .line 278
    iget-object v0, p0, LS3/j;->c:Ljava/util/ArrayList;

    .line 279
    .line 280
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 281
    .line 282
    .line 283
    iput-boolean v1, p0, LS3/j;->d:Z

    .line 284
    .line 285
    new-instance p1, Ljava/util/ArrayList;

    .line 286
    .line 287
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 288
    .line 289
    .line 290
    iget-object v0, p0, LS3/j;->l:Ljava/lang/String;

    .line 291
    .line 292
    iget-object v1, p0, LS3/j;->m:Ljava/lang/String;

    .line 293
    .line 294
    invoke-virtual {p0, v0, v1, p1}, LS3/j;->f(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 295
    .line 296
    .line 297
    monitor-exit p0

    .line 298
    return-object p1

    .line 299
    :catchall_1
    move-exception p1

    .line 300
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 301
    throw p1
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
.end method

.method public final b(Ljava/util/ArrayList;LS3/c;)V
    .locals 2

    .line 1
    iget-object v0, p0, LS3/j;->f:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    iget-object v1, p2, LS3/c;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    :cond_0
    return-void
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

.method public final e(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, LS3/j;->i:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 15
    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    .line 20
    .line 21
    move-result p2

    .line 22
    if-lt p2, v1, :cond_0

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result p2

    .line 29
    if-nez p2, :cond_3

    .line 30
    .line 31
    iget-object p2, p0, LS3/j;->h:Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Ljava/lang/Integer;

    .line 38
    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    iget-object v0, p0, LS3/j;->b:Ljava/util/Random;

    .line 42
    .line 43
    const/4 v2, 0x3

    .line 44
    invoke-virtual {v0, v2}, Ljava/util/Random;->nextInt(I)I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    add-int/2addr v0, v2

    .line 49
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    :cond_1
    iget-object p2, p0, LS3/j;->g:Ljava/util/HashMap;

    .line 57
    .line 58
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    move-result-object p1

    .line 62
    check-cast p1, Ljava/lang/Integer;

    .line 63
    .line 64
    if-eqz p1, :cond_3

    .line 65
    .line 66
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    if-ge p1, p2, :cond_2

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_2
    :goto_0
    const/4 p1, 0x0

    .line 78
    return p1

    .line 79
    :cond_3
    :goto_1
    return v1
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
.end method

.method public final f(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V
    .locals 10

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p2

    .line 5
    sget-object v0, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-virtual {p2, v0}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 p2, 0x0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const-string v0, "\\s+"

    .line 20
    .line 21
    invoke-virtual {p2, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p2

    .line 25
    :goto_0
    iget-object v0, p0, LS3/j;->c:Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x0

    .line 33
    :goto_1
    if-ge v3, v1, :cond_4

    .line 34
    .line 35
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v4

    .line 39
    add-int/lit8 v3, v3, 0x1

    .line 40
    .line 41
    check-cast v4, LS3/f;

    .line 42
    .line 43
    if-eqz p2, :cond_2

    .line 44
    .line 45
    iget-object v5, v4, LS3/f;->e:LS3/c;

    .line 46
    .line 47
    array-length v6, p2

    .line 48
    const/4 v7, 0x0

    .line 49
    :goto_2
    if-ge v7, v6, :cond_3

    .line 50
    .line 51
    aget-object v8, p2, v7

    .line 52
    .line 53
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    if-nez v9, :cond_1

    .line 58
    .line 59
    iget-object v9, v5, LS3/c;->g:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v9, v8}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 62
    .line 63
    .line 64
    move-result v8

    .line 65
    if-nez v8, :cond_1

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 69
    .line 70
    goto :goto_2

    .line 71
    :cond_2
    const-string v5, "all"

    .line 72
    .line 73
    invoke-virtual {v5, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    move-result v5

    .line 77
    if-nez v5, :cond_3

    .line 78
    .line 79
    iget-object v5, v4, LS3/f;->d:Ljava/util/LinkedHashSet;

    .line 80
    .line 81
    invoke-interface {v5, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 82
    .line 83
    .line 84
    move-result v5

    .line 85
    if-nez v5, :cond_3

    .line 86
    .line 87
    goto :goto_1

    .line 88
    :cond_3
    iget-object v4, v4, LS3/f;->e:LS3/c;

    .line 89
    .line 90
    invoke-virtual {p0, p3, v4}, LS3/j;->b(Ljava/util/ArrayList;LS3/c;)V

    .line 91
    .line 92
    .line 93
    goto :goto_1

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

.method public final g(Ljava/lang/String;)V
    .locals 9

    .line 1
    iput-object p1, p0, LS3/j;->l:Ljava/lang/String;

    .line 2
    .line 3
    const-string v0, ""

    .line 4
    .line 5
    iput-object v0, p0, LS3/j;->m:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, p0, LS3/j;->e:Ljava/util/ArrayList;

    .line 8
    .line 9
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 10
    .line 11
    .line 12
    const-string v1, "all"

    .line 13
    .line 14
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    iget-object v2, p0, LS3/j;->b:Ljava/util/Random;

    .line 19
    .line 20
    if-eqz v1, :cond_4

    .line 21
    .line 22
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-static {p1}, LS3/j;->z(Ljava/util/Calendar;)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v1, Ljava/util/ArrayList;

    .line 31
    .line 32
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 33
    .line 34
    .line 35
    new-instance v3, Ljava/util/LinkedHashSet;

    .line 36
    .line 37
    invoke-direct {v3}, Ljava/util/LinkedHashSet;-><init>()V

    .line 38
    .line 39
    .line 40
    invoke-static {p1, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 45
    .line 46
    .line 47
    move-result v4

    .line 48
    const/4 v5, 0x0

    .line 49
    const/4 v6, 0x0

    .line 50
    :cond_0
    :goto_0
    if-ge v6, v4, :cond_1

    .line 51
    .line 52
    invoke-virtual {p1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    add-int/lit8 v6, v6, 0x1

    .line 57
    .line 58
    check-cast v7, LS3/h;

    .line 59
    .line 60
    iget-object v8, v7, LS3/h;->a:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v3, v8}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-eqz v8, :cond_0

    .line 67
    .line 68
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    new-instance p1, Ljava/util/ArrayList;

    .line 73
    .line 74
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 75
    .line 76
    .line 77
    const-string v4, "mountains"

    .line 78
    .line 79
    invoke-static {v4, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 80
    .line 81
    .line 82
    move-result-object v4

    .line 83
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 84
    .line 85
    .line 86
    const-string v4, "ocean"

    .line 87
    .line 88
    invoke-static {v4, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 89
    .line 90
    .line 91
    move-result-object v4

    .line 92
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 93
    .line 94
    .line 95
    const-string v4, "forest"

    .line 96
    .line 97
    invoke-static {v4, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 102
    .line 103
    .line 104
    const-string v4, "sky"

    .line 105
    .line 106
    invoke-static {v4, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 107
    .line 108
    .line 109
    move-result-object v4

    .line 110
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 111
    .line 112
    .line 113
    const-string v4, "flowers"

    .line 114
    .line 115
    invoke-static {v4, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 116
    .line 117
    .line 118
    move-result-object v4

    .line 119
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 120
    .line 121
    .line 122
    const-string v4, "waterfalls"

    .line 123
    .line 124
    invoke-static {v4, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 125
    .line 126
    .line 127
    move-result-object v4

    .line 128
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 129
    .line 130
    .line 131
    const-string v4, "desert"

    .line 132
    .line 133
    invoke-static {v4, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 134
    .line 135
    .line 136
    move-result-object v4

    .line 137
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 138
    .line 139
    .line 140
    const-string v4, "nature"

    .line 141
    .line 142
    invoke-static {v4, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 143
    .line 144
    .line 145
    move-result-object v4

    .line 146
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 147
    .line 148
    .line 149
    invoke-static {p1, v2}, Ljava/util/Collections;->shuffle(Ljava/util/List;Ljava/util/Random;)V

    .line 150
    .line 151
    .line 152
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 153
    .line 154
    .line 155
    move-result v2

    .line 156
    :cond_2
    :goto_1
    if-ge v5, v2, :cond_3

    .line 157
    .line 158
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v4

    .line 162
    add-int/lit8 v5, v5, 0x1

    .line 163
    .line 164
    check-cast v4, LS3/h;

    .line 165
    .line 166
    iget-object v6, v4, LS3/h;->a:Ljava/lang/String;

    .line 167
    .line 168
    invoke-virtual {v3, v6}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 169
    .line 170
    .line 171
    move-result v6

    .line 172
    if-eqz v6, :cond_2

    .line 173
    .line 174
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    goto :goto_1

    .line 178
    :cond_3
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 179
    .line 180
    .line 181
    goto :goto_2

    .line 182
    :cond_4
    const-string v1, "featured"

    .line 183
    .line 184
    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 185
    .line 186
    .line 187
    move-result v1

    .line 188
    if-nez v1, :cond_5

    .line 189
    .line 190
    invoke-static {p1, v2}, LS3/j;->d(Ljava/lang/String;Ljava/util/Random;)Ljava/util/ArrayList;

    .line 191
    .line 192
    .line 193
    move-result-object p1

    .line 194
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 195
    .line 196
    .line 197
    :cond_5
    :goto_2
    invoke-virtual {p0}, LS3/j;->y()V

    .line 198
    .line 199
    .line 200
    return-void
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

.method public final l()Ljava/util/List;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const/16 v0, 0x12

    .line 4
    .line 5
    const/16 v2, 0x9

    .line 6
    .line 7
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    new-instance v7, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v7, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    monitor-enter p0

    .line 17
    :try_start_0
    invoke-virtual {v1}, LS3/j;->r()I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    invoke-virtual {v1}, LS3/j;->q()I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    iget-boolean v0, v1, LS3/j;->k:Z

    .line 26
    .line 27
    iget-object v2, v1, LS3/j;->m:Ljava/lang/String;

    .line 28
    .line 29
    iget-object v14, v1, LS3/j;->l:Ljava/lang/String;

    .line 30
    .line 31
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 32
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result v3

    .line 36
    const/4 v15, 0x1

    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    const-string v3, "featured"

    .line 40
    .line 41
    invoke-virtual {v3, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    if-eqz v3, :cond_0

    .line 46
    .line 47
    monitor-enter p0

    .line 48
    :try_start_1
    iput-boolean v15, v1, LS3/j;->u:Z

    .line 49
    .line 50
    monitor-exit p0

    .line 51
    return-object v7

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 54
    throw v0

    .line 55
    :cond_0
    if-eqz v0, :cond_1

    .line 56
    .line 57
    const/16 v0, 0x17

    .line 58
    .line 59
    const/16 v3, 0x17

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_1
    const/16 v0, 0x18

    .line 63
    .line 64
    const/16 v3, 0x18

    .line 65
    .line 66
    :goto_0
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-nez v0, :cond_2

    .line 71
    .line 72
    invoke-virtual/range {v1 .. v7}, LS3/j;->m(Ljava/lang/String;IIIILjava/util/ArrayList;)V

    .line 73
    .line 74
    .line 75
    return-object v7

    .line 76
    :cond_2
    const/4 v0, 0x0

    .line 77
    const/4 v2, 0x0

    .line 78
    :goto_1
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-ge v8, v4, :cond_15

    .line 83
    .line 84
    const/4 v8, 0x5

    .line 85
    if-ge v2, v8, :cond_15

    .line 86
    .line 87
    monitor-enter p0

    .line 88
    :try_start_2
    iget-object v8, v1, LS3/j;->m:Ljava/lang/String;

    .line 89
    .line 90
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-eqz v8, :cond_14

    .line 95
    .line 96
    iget-object v8, v1, LS3/j;->l:Ljava/lang/String;

    .line 97
    .line 98
    invoke-virtual {v14, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 99
    .line 100
    .line 101
    move-result v8

    .line 102
    if-nez v8, :cond_3

    .line 103
    .line 104
    goto/16 :goto_f

    .line 105
    .line 106
    :cond_3
    iget v8, v1, LS3/j;->n:I

    .line 107
    .line 108
    iget-object v9, v1, LS3/j;->e:Ljava/util/ArrayList;

    .line 109
    .line 110
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 111
    .line 112
    .line 113
    move-result v9

    .line 114
    if-lt v8, v9, :cond_4

    .line 115
    .line 116
    iput-boolean v15, v1, LS3/j;->u:Z

    .line 117
    .line 118
    monitor-exit p0

    .line 119
    goto/16 :goto_11

    .line 120
    .line 121
    :catchall_1
    move-exception v0

    .line 122
    goto/16 :goto_10

    .line 123
    .line 124
    :cond_4
    iget-object v8, v1, LS3/j;->e:Ljava/util/ArrayList;

    .line 125
    .line 126
    iget v9, v1, LS3/j;->n:I

    .line 127
    .line 128
    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v8

    .line 132
    check-cast v8, LS3/h;

    .line 133
    .line 134
    iget v11, v1, LS3/j;->q:I

    .line 135
    .line 136
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 137
    add-int/lit8 v2, v2, 0x1

    .line 138
    .line 139
    iget-object v9, v8, LS3/h;->a:Ljava/lang/String;

    .line 140
    .line 141
    iget-object v8, v8, LS3/h;->b:Ljava/lang/String;

    .line 142
    .line 143
    move-object v10, v9

    .line 144
    move-object v9, v8

    .line 145
    move-object v8, v10

    .line 146
    move v10, v3

    .line 147
    move v12, v5

    .line 148
    move v13, v6

    .line 149
    invoke-static/range {v8 .. v13}, LS3/j;->j(Ljava/lang/String;Ljava/lang/String;IIII)LS3/i;

    .line 150
    .line 151
    .line 152
    move-result-object v3

    .line 153
    if-nez v3, :cond_5

    .line 154
    .line 155
    goto/16 :goto_11

    .line 156
    .line 157
    :cond_5
    iget-object v8, v3, LS3/i;->a:Ljava/util/ArrayList;

    .line 158
    .line 159
    iget-object v9, v1, LS3/j;->b:Ljava/util/Random;

    .line 160
    .line 161
    invoke-static {v8, v9}, Ljava/util/Collections;->shuffle(Ljava/util/List;Ljava/util/Random;)V

    .line 162
    .line 163
    .line 164
    monitor-enter p0

    .line 165
    :try_start_3
    iget-object v9, v1, LS3/j;->m:Ljava/lang/String;

    .line 166
    .line 167
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    .line 168
    .line 169
    .line 170
    move-result v9

    .line 171
    if-eqz v9, :cond_13

    .line 172
    .line 173
    iget-object v9, v1, LS3/j;->l:Ljava/lang/String;

    .line 174
    .line 175
    invoke-virtual {v14, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 176
    .line 177
    .line 178
    move-result v9

    .line 179
    if-nez v9, :cond_6

    .line 180
    .line 181
    goto/16 :goto_d

    .line 182
    .line 183
    :cond_6
    iget v3, v3, LS3/i;->b:I

    .line 184
    .line 185
    invoke-static {v15, v3}, Ljava/lang/Math;->max(II)I

    .line 186
    .line 187
    .line 188
    move-result v3

    .line 189
    iput v3, v1, LS3/j;->r:I

    .line 190
    .line 191
    const-string v3, "all"

    .line 192
    .line 193
    invoke-virtual {v3, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    .line 195
    .line 196
    move-result v3

    .line 197
    if-nez v3, :cond_8

    .line 198
    .line 199
    iget-object v3, v1, LS3/j;->e:Ljava/util/ArrayList;

    .line 200
    .line 201
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 202
    .line 203
    .line 204
    move-result v3

    .line 205
    if-le v3, v15, :cond_7

    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_7
    const/4 v3, 0x0

    .line 209
    goto :goto_3

    .line 210
    :catchall_2
    move-exception v0

    .line 211
    goto/16 :goto_e

    .line 212
    .line 213
    :cond_8
    :goto_2
    const/4 v3, 0x1

    .line 214
    :goto_3
    if-eqz v3, :cond_9

    .line 215
    .line 216
    iget v9, v1, LS3/j;->p:I

    .line 217
    .line 218
    iget v12, v1, LS3/j;->o:I

    .line 219
    .line 220
    sub-int/2addr v9, v12

    .line 221
    invoke-static {v0, v9}, Ljava/lang/Math;->max(II)I

    .line 222
    .line 223
    .line 224
    move-result v9

    .line 225
    goto :goto_4

    .line 226
    :cond_9
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 227
    .line 228
    .line 229
    move-result v9

    .line 230
    sub-int v9, v4, v9

    .line 231
    .line 232
    :goto_4
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 233
    .line 234
    .line 235
    move-result v12

    .line 236
    const/4 v13, 0x0

    .line 237
    :goto_5
    if-ge v13, v12, :cond_d

    .line 238
    .line 239
    invoke-virtual {v8, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 240
    .line 241
    .line 242
    move-result-object v16

    .line 243
    add-int/lit8 v13, v13, 0x1

    .line 244
    .line 245
    move-object/from16 v0, v16

    .line 246
    .line 247
    check-cast v0, LS3/e;

    .line 248
    .line 249
    if-lez v9, :cond_d

    .line 250
    .line 251
    const/16 v16, 0x1

    .line 252
    .line 253
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 254
    .line 255
    .line 256
    move-result v15

    .line 257
    if-lt v15, v4, :cond_a

    .line 258
    .line 259
    move/from16 v17, v2

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_a
    iget-object v15, v0, LS3/e;->b:Ljava/lang/String;

    .line 263
    .line 264
    move/from16 v17, v2

    .line 265
    .line 266
    iget-object v2, v0, LS3/e;->c:Ljava/lang/String;

    .line 267
    .line 268
    invoke-virtual {v1, v15, v2}, LS3/j;->e(Ljava/lang/String;Ljava/lang/String;)Z

    .line 269
    .line 270
    .line 271
    move-result v2

    .line 272
    if-nez v2, :cond_c

    .line 273
    .line 274
    :cond_b
    :goto_6
    move/from16 v2, v17

    .line 275
    .line 276
    const/4 v0, 0x0

    .line 277
    const/4 v15, 0x1

    .line 278
    goto :goto_5

    .line 279
    :cond_c
    iget-object v2, v1, LS3/j;->f:Ljava/util/LinkedHashSet;

    .line 280
    .line 281
    iget-object v15, v0, LS3/e;->a:LS3/c;

    .line 282
    .line 283
    iget-object v15, v15, LS3/c;->b:Ljava/lang/String;

    .line 284
    .line 285
    invoke-virtual {v2, v15}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 286
    .line 287
    .line 288
    move-result v2

    .line 289
    if-eqz v2, :cond_b

    .line 290
    .line 291
    iget-object v2, v0, LS3/e;->b:Ljava/lang/String;

    .line 292
    .line 293
    iget-object v15, v0, LS3/e;->c:Ljava/lang/String;

    .line 294
    .line 295
    invoke-virtual {v1, v2, v15}, LS3/j;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    iget-object v2, v0, LS3/e;->a:LS3/c;

    .line 299
    .line 300
    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 301
    .line 302
    .line 303
    iget-object v2, v0, LS3/e;->a:LS3/c;

    .line 304
    .line 305
    invoke-virtual {v1, v14, v2}, LS3/j;->w(Ljava/lang/String;LS3/c;)V

    .line 306
    .line 307
    .line 308
    iget-object v0, v0, LS3/e;->a:LS3/c;

    .line 309
    .line 310
    iget-object v2, v0, LS3/c;->f:Ljava/lang/String;

    .line 311
    .line 312
    invoke-virtual {v1, v2, v0}, LS3/j;->w(Ljava/lang/String;LS3/c;)V

    .line 313
    .line 314
    .line 315
    iget v0, v1, LS3/j;->o:I

    .line 316
    .line 317
    add-int/lit8 v0, v0, 0x1

    .line 318
    .line 319
    iput v0, v1, LS3/j;->o:I

    .line 320
    .line 321
    add-int/lit8 v9, v9, -0x1

    .line 322
    .line 323
    goto :goto_6

    .line 324
    :cond_d
    move/from16 v17, v2

    .line 325
    .line 326
    const/16 v16, 0x1

    .line 327
    .line 328
    :goto_7
    if-eqz v3, :cond_e

    .line 329
    .line 330
    iget v0, v1, LS3/j;->o:I

    .line 331
    .line 332
    iget v2, v1, LS3/j;->p:I

    .line 333
    .line 334
    if-lt v0, v2, :cond_e

    .line 335
    .line 336
    const/4 v0, 0x1

    .line 337
    goto :goto_8

    .line 338
    :cond_e
    const/4 v0, 0x0

    .line 339
    :goto_8
    iget v2, v1, LS3/j;->r:I

    .line 340
    .line 341
    if-ge v11, v2, :cond_f

    .line 342
    .line 343
    const/4 v2, 0x1

    .line 344
    goto :goto_9

    .line 345
    :cond_f
    const/4 v2, 0x0

    .line 346
    :goto_9
    if-nez v0, :cond_11

    .line 347
    .line 348
    if-nez v2, :cond_10

    .line 349
    .line 350
    goto :goto_b

    .line 351
    :cond_10
    add-int/lit8 v11, v11, 0x1

    .line 352
    .line 353
    iput v11, v1, LS3/j;->q:I

    .line 354
    .line 355
    :goto_a
    const/4 v0, 0x0

    .line 356
    goto :goto_c

    .line 357
    :cond_11
    :goto_b
    iget v0, v1, LS3/j;->n:I

    .line 358
    .line 359
    add-int/lit8 v0, v0, 0x1

    .line 360
    .line 361
    iput v0, v1, LS3/j;->n:I

    .line 362
    .line 363
    iget-object v2, v1, LS3/j;->e:Ljava/util/ArrayList;

    .line 364
    .line 365
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 366
    .line 367
    .line 368
    move-result v2

    .line 369
    if-lt v0, v2, :cond_12

    .line 370
    .line 371
    const/4 v0, 0x1

    .line 372
    iput-boolean v0, v1, LS3/j;->u:Z

    .line 373
    .line 374
    goto :goto_a

    .line 375
    :cond_12
    const/4 v0, 0x0

    .line 376
    iput v0, v1, LS3/j;->o:I

    .line 377
    .line 378
    iget-object v2, v1, LS3/j;->b:Ljava/util/Random;

    .line 379
    .line 380
    const/4 v3, 0x3

    .line 381
    invoke-virtual {v2, v3}, Ljava/util/Random;->nextInt(I)I

    .line 382
    .line 383
    .line 384
    move-result v2

    .line 385
    add-int/2addr v2, v3

    .line 386
    iput v2, v1, LS3/j;->p:I

    .line 387
    .line 388
    const/4 v2, 0x1

    .line 389
    iput v2, v1, LS3/j;->q:I

    .line 390
    .line 391
    const v2, 0x7fffffff

    .line 392
    .line 393
    .line 394
    iput v2, v1, LS3/j;->r:I

    .line 395
    .line 396
    :goto_c
    monitor-exit p0

    .line 397
    move v3, v10

    .line 398
    move/from16 v2, v17

    .line 399
    .line 400
    const/4 v15, 0x1

    .line 401
    goto/16 :goto_1

    .line 402
    .line 403
    :cond_13
    :goto_d
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 404
    .line 405
    monitor-exit p0

    .line 406
    return-object v0

    .line 407
    :goto_e
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 408
    throw v0

    .line 409
    :cond_14
    :goto_f
    :try_start_4
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 410
    .line 411
    monitor-exit p0

    .line 412
    return-object v0

    .line 413
    :goto_10
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 414
    throw v0

    .line 415
    :cond_15
    :goto_11
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 416
    .line 417
    .line 418
    move-result v2

    .line 419
    const/4 v3, 0x1

    .line 420
    if-le v2, v3, :cond_16

    .line 421
    .line 422
    iget-object v2, v1, LS3/j;->b:Ljava/util/Random;

    .line 423
    .line 424
    invoke-static {v7, v2}, Ljava/util/Collections;->shuffle(Ljava/util/List;Ljava/util/Random;)V

    .line 425
    .line 426
    .line 427
    :cond_16
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 428
    .line 429
    .line 430
    move-result v2

    .line 431
    if-nez v2, :cond_22

    .line 432
    .line 433
    const-string v2, "all"

    .line 434
    .line 435
    invoke-virtual {v2, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 436
    .line 437
    .line 438
    move-result v2

    .line 439
    if-eqz v2, :cond_22

    .line 440
    .line 441
    :try_start_5
    iget-boolean v2, v1, LS3/j;->k:Z

    .line 442
    .line 443
    if-eqz v2, :cond_17

    .line 444
    .line 445
    const-string v2, "tablet_land"

    .line 446
    .line 447
    goto :goto_12

    .line 448
    :cond_17
    const-string v2, "phone_port"

    .line 449
    .line 450
    :goto_12
    const-string v3, "wallpaper_cc0_scenic_v5_"

    .line 451
    .line 452
    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v2

    .line 456
    new-instance v3, Ljava/util/ArrayList;

    .line 457
    .line 458
    const/16 v4, 0x30

    .line 459
    .line 460
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 461
    .line 462
    .line 463
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 464
    .line 465
    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    .line 466
    .line 467
    .line 468
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 469
    .line 470
    .line 471
    move-result-object v6

    .line 472
    :cond_18
    :goto_13
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 473
    .line 474
    .line 475
    move-result v8
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 476
    const-string v9, "k"

    .line 477
    .line 478
    if-eqz v8, :cond_1d

    .line 479
    .line 480
    :try_start_6
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 481
    .line 482
    .line 483
    move-result-object v8

    .line 484
    check-cast v8, LS3/c;

    .line 485
    .line 486
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 487
    .line 488
    .line 489
    iget-object v10, v8, LS3/c;->b:Ljava/lang/String;

    .line 490
    .line 491
    :try_start_7
    iget v11, v8, LS3/c;->a:I
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 492
    .line 493
    const/4 v12, 0x2

    .line 494
    if-ne v11, v12, :cond_19

    .line 495
    .line 496
    goto :goto_13

    .line 497
    :cond_19
    iget-object v11, v8, LS3/c;->c:Ljava/lang/String;

    .line 498
    .line 499
    if-eqz v11, :cond_18

    .line 500
    .line 501
    iget-object v12, v8, LS3/c;->d:Ljava/lang/String;

    .line 502
    .line 503
    if-nez v12, :cond_1a

    .line 504
    .line 505
    goto :goto_13

    .line 506
    :cond_1a
    :try_start_8
    invoke-virtual {v5, v10}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 507
    .line 508
    .line 509
    move-result v13

    .line 510
    if-eqz v13, :cond_1c

    .line 511
    .line 512
    new-instance v13, Lorg/json/JSONObject;

    .line 513
    .line 514
    invoke-direct {v13}, Lorg/json/JSONObject;-><init>()V

    .line 515
    .line 516
    .line 517
    invoke-virtual {v13, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 518
    .line 519
    .line 520
    const-string v10, "t"

    .line 521
    .line 522
    invoke-virtual {v13, v10, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 523
    .line 524
    .line 525
    const-string v10, "p"

    .line 526
    .line 527
    invoke-virtual {v13, v10, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 528
    .line 529
    .line 530
    const-string v10, "f"

    .line 531
    .line 532
    iget-object v11, v8, LS3/c;->e:Ljava/lang/String;

    .line 533
    .line 534
    if-eqz v11, :cond_1b

    .line 535
    .line 536
    move-object v12, v11

    .line 537
    :cond_1b
    invoke-virtual {v13, v10, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 538
    .line 539
    .line 540
    const-string v10, "c"

    .line 541
    .line 542
    iget-object v8, v8, LS3/c;->f:Ljava/lang/String;

    .line 543
    .line 544
    invoke-virtual {v13, v10, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 545
    .line 546
    .line 547
    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 548
    .line 549
    .line 550
    goto :goto_14

    .line 551
    :catchall_3
    move-exception v0

    .line 552
    goto :goto_18

    .line 553
    :cond_1c
    :goto_14
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 554
    .line 555
    .line 556
    move-result v8

    .line 557
    if-lt v8, v4, :cond_18

    .line 558
    .line 559
    :cond_1d
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 560
    .line 561
    .line 562
    move-result v6
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 563
    iget-object v8, v1, LS3/j;->a:Lw3/k0;

    .line 564
    .line 565
    if-ge v6, v4, :cond_20

    .line 566
    .line 567
    :try_start_9
    invoke-virtual {v8, v2}, Lw3/k0;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 568
    .line 569
    .line 570
    move-result-object v6

    .line 571
    if-eqz v6, :cond_20

    .line 572
    .line 573
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 574
    .line 575
    .line 576
    move-result v10

    .line 577
    if-nez v10, :cond_20

    .line 578
    .line 579
    new-instance v10, Lorg/json/JSONArray;

    .line 580
    .line 581
    invoke-direct {v10, v6}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    .line 582
    .line 583
    .line 584
    const/4 v6, 0x0

    .line 585
    :goto_15
    invoke-virtual {v10}, Lorg/json/JSONArray;->length()I

    .line 586
    .line 587
    .line 588
    move-result v11

    .line 589
    if-ge v6, v11, :cond_20

    .line 590
    .line 591
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 592
    .line 593
    .line 594
    move-result v11

    .line 595
    if-ge v11, v4, :cond_20

    .line 596
    .line 597
    invoke-virtual {v10, v6}, Lorg/json/JSONArray;->optJSONObject(I)Lorg/json/JSONObject;

    .line 598
    .line 599
    .line 600
    move-result-object v11

    .line 601
    if-nez v11, :cond_1e

    .line 602
    .line 603
    goto :goto_16

    .line 604
    :cond_1e
    const-string v12, ""

    .line 605
    .line 606
    invoke-virtual {v11, v9, v12}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 607
    .line 608
    .line 609
    move-result-object v12

    .line 610
    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    .line 611
    .line 612
    .line 613
    move-result v13

    .line 614
    if-nez v13, :cond_1f

    .line 615
    .line 616
    invoke-virtual {v5, v12}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 617
    .line 618
    .line 619
    move-result v12

    .line 620
    if-eqz v12, :cond_1f

    .line 621
    .line 622
    invoke-virtual {v3, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 623
    .line 624
    .line 625
    :cond_1f
    :goto_16
    add-int/lit8 v6, v6, 0x1

    .line 626
    .line 627
    goto :goto_15

    .line 628
    :cond_20
    new-instance v4, Lorg/json/JSONArray;

    .line 629
    .line 630
    invoke-direct {v4}, Lorg/json/JSONArray;-><init>()V

    .line 631
    .line 632
    .line 633
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 634
    .line 635
    .line 636
    move-result v5

    .line 637
    :goto_17
    if-ge v0, v5, :cond_21

    .line 638
    .line 639
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 640
    .line 641
    .line 642
    move-result-object v6

    .line 643
    add-int/lit8 v0, v0, 0x1

    .line 644
    .line 645
    check-cast v6, Lorg/json/JSONObject;

    .line 646
    .line 647
    invoke-virtual {v4, v6}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 648
    .line 649
    .line 650
    goto :goto_17

    .line 651
    :cond_21
    invoke-virtual {v4}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    invoke-virtual {v8, v2, v0}, Lw3/k0;->i(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    .line 656
    .line 657
    .line 658
    return-object v7

    .line 659
    :goto_18
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 660
    .line 661
    .line 662
    :cond_22
    return-object v7

    .line 663
    :catchall_4
    move-exception v0

    .line 664
    :try_start_a
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    .line 665
    throw v0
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

.method public final m(Ljava/lang/String;IIIILjava/util/ArrayList;)V
    .locals 14

    .line 1
    move/from16 v0, p3

    .line 2
    .line 3
    move-object/from16 v1, p6

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 8
    .line 9
    .line 10
    move-result v4

    .line 11
    const/4 v5, 0x1

    .line 12
    if-ge v4, v0, :cond_b

    .line 13
    .line 14
    const/4 v4, 0x3

    .line 15
    if-ge v3, v4, :cond_b

    .line 16
    .line 17
    monitor-enter p0

    .line 18
    :try_start_0
    iget-object v4, p0, LS3/j;->m:Ljava/lang/String;

    .line 19
    .line 20
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    if-nez v4, :cond_0

    .line 25
    .line 26
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 27
    .line 28
    .line 29
    monitor-exit p0

    .line 30
    return-void

    .line 31
    :catchall_0
    move-exception v0

    .line 32
    move-object p1, v0

    .line 33
    goto/16 :goto_7

    .line 34
    .line 35
    :cond_0
    iget-boolean v4, p0, LS3/j;->u:Z

    .line 36
    .line 37
    if-nez v4, :cond_a

    .line 38
    .line 39
    iget v9, p0, LS3/j;->s:I

    .line 40
    .line 41
    iget v4, p0, LS3/j;->t:I

    .line 42
    .line 43
    if-le v9, v4, :cond_1

    .line 44
    .line 45
    goto/16 :goto_6

    .line 46
    .line 47
    :cond_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 48
    add-int/lit8 v3, v3, 0x1

    .line 49
    .line 50
    const-string v7, "nature"

    .line 51
    .line 52
    move-object v6, p1

    .line 53
    move/from16 v8, p2

    .line 54
    .line 55
    move/from16 v10, p4

    .line 56
    .line 57
    move/from16 v11, p5

    .line 58
    .line 59
    invoke-static/range {v6 .. v11}, LS3/j;->j(Ljava/lang/String;Ljava/lang/String;IIII)LS3/i;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    if-nez v4, :cond_2

    .line 64
    .line 65
    goto/16 :goto_8

    .line 66
    .line 67
    :cond_2
    iget-object v7, v4, LS3/i;->a:Ljava/util/ArrayList;

    .line 68
    .line 69
    iget-object v8, p0, LS3/j;->b:Ljava/util/Random;

    .line 70
    .line 71
    invoke-static {v7, v8}, Ljava/util/Collections;->shuffle(Ljava/util/List;Ljava/util/Random;)V

    .line 72
    .line 73
    .line 74
    monitor-enter p0

    .line 75
    :try_start_1
    iget-object v8, p0, LS3/j;->m:Ljava/lang/String;

    .line 76
    .line 77
    invoke-virtual {p1, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    move-result v8

    .line 81
    if-nez v8, :cond_3

    .line 82
    .line 83
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 84
    .line 85
    .line 86
    monitor-exit p0

    .line 87
    return-void

    .line 88
    :catchall_1
    move-exception v0

    .line 89
    move-object p1, v0

    .line 90
    goto :goto_5

    .line 91
    :cond_3
    iget v8, v4, LS3/i;->b:I

    .line 92
    .line 93
    iput v8, p0, LS3/j;->t:I

    .line 94
    .line 95
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 96
    .line 97
    .line 98
    move-result v8

    .line 99
    const/4 v10, 0x0

    .line 100
    :cond_4
    :goto_1
    if-ge v10, v8, :cond_7

    .line 101
    .line 102
    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v11

    .line 106
    add-int/lit8 v10, v10, 0x1

    .line 107
    .line 108
    check-cast v11, LS3/e;

    .line 109
    .line 110
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 111
    .line 112
    .line 113
    move-result v12

    .line 114
    if-lt v12, v0, :cond_5

    .line 115
    .line 116
    goto :goto_2

    .line 117
    :cond_5
    iget-object v12, v11, LS3/e;->b:Ljava/lang/String;

    .line 118
    .line 119
    iget-object v13, v11, LS3/e;->c:Ljava/lang/String;

    .line 120
    .line 121
    invoke-virtual {p0, v12, v13}, LS3/j;->e(Ljava/lang/String;Ljava/lang/String;)Z

    .line 122
    .line 123
    .line 124
    move-result v12

    .line 125
    if-nez v12, :cond_6

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_6
    iget-object v12, p0, LS3/j;->f:Ljava/util/LinkedHashSet;

    .line 129
    .line 130
    iget-object v13, v11, LS3/e;->a:LS3/c;

    .line 131
    .line 132
    iget-object v13, v13, LS3/c;->b:Ljava/lang/String;

    .line 133
    .line 134
    invoke-virtual {v12, v13}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v12

    .line 138
    if-eqz v12, :cond_4

    .line 139
    .line 140
    iget-object v12, v11, LS3/e;->b:Ljava/lang/String;

    .line 141
    .line 142
    iget-object v13, v11, LS3/e;->c:Ljava/lang/String;

    .line 143
    .line 144
    invoke-virtual {p0, v12, v13}, LS3/j;->v(Ljava/lang/String;Ljava/lang/String;)V

    .line 145
    .line 146
    .line 147
    iget-object v11, v11, LS3/e;->a:LS3/c;

    .line 148
    .line 149
    invoke-virtual {v1, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 150
    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_7
    :goto_2
    iget v7, p0, LS3/j;->t:I

    .line 154
    .line 155
    if-ge v9, v7, :cond_9

    .line 156
    .line 157
    iget v4, v4, LS3/i;->b:I

    .line 158
    .line 159
    if-gtz v4, :cond_8

    .line 160
    .line 161
    goto :goto_3

    .line 162
    :cond_8
    add-int/lit8 v9, v9, 0x1

    .line 163
    .line 164
    iput v9, p0, LS3/j;->s:I

    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_9
    :goto_3
    iput-boolean v5, p0, LS3/j;->u:Z

    .line 168
    .line 169
    :goto_4
    monitor-exit p0

    .line 170
    goto/16 :goto_0

    .line 171
    .line 172
    :goto_5
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 173
    throw p1

    .line 174
    :cond_a
    :goto_6
    :try_start_2
    iput-boolean v5, p0, LS3/j;->u:Z

    .line 175
    .line 176
    monitor-exit p0

    .line 177
    goto :goto_8

    .line 178
    :goto_7
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 179
    throw p1

    .line 180
    :cond_b
    :goto_8
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 181
    .line 182
    .line 183
    move-result p1

    .line 184
    if-le p1, v5, :cond_c

    .line 185
    .line 186
    iget-object p1, p0, LS3/j;->b:Ljava/util/Random;

    .line 187
    .line 188
    invoke-static {v1, p1}, Ljava/util/Collections;->shuffle(Ljava/util/List;Ljava/util/Random;)V

    .line 189
    .line 190
    .line 191
    :cond_c
    return-void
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

.method public final declared-synchronized n()Ljava/lang/String;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LS3/j;->m:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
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

.method public final declared-synchronized o()Ljava/lang/String;
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, LS3/j;->l:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    monitor-exit p0

    .line 5
    return-object v0

    .line 6
    :catchall_0
    move-exception v0

    .line 7
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    throw v0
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

.method public final declared-synchronized p()Ljava/util/ArrayList;
    .locals 3

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    .line 4
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 5
    .line 6
    .line 7
    iget-object v1, p0, LS3/j;->l:Ljava/lang/String;

    .line 8
    .line 9
    iget-object v2, p0, LS3/j;->m:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p0, v1, v2, v0}, LS3/j;->f(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return-object v0

    .line 16
    :catchall_0
    move-exception v0

    .line 17
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    throw v0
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

.method public final declared-synchronized q()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LS3/j;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/16 v0, 0x5a0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 v0, 0xa00

    .line 10
    .line 11
    :goto_0
    monitor-exit p0

    .line 12
    return v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw v0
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

.method public final declared-synchronized r()I
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LS3/j;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    const/16 v0, 0xa00

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/16 v0, 0x5a0

    .line 10
    .line 11
    :goto_0
    monitor-exit p0

    .line 12
    return v0

    .line 13
    :catchall_0
    move-exception v0

    .line 14
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 15
    throw v0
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

.method public final declared-synchronized s()Z
    .locals 4

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-boolean v0, p0, LS3/j;->u:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    .line 4
    const/4 v1, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    monitor-exit p0

    .line 8
    return v1

    .line 9
    :cond_0
    :try_start_1
    iget-object v0, p0, LS3/j;->m:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v2, 0x1

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    iget v0, p0, LS3/j;->s:I

    .line 19
    .line 20
    iget v3, p0, LS3/j;->t:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    .line 22
    if-gt v0, v3, :cond_1

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    :cond_1
    monitor-exit p0

    .line 26
    return v1

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    :try_start_2
    const-string v0, "featured"

    .line 30
    .line 31
    iget-object v3, p0, LS3/j;->l:Ljava/lang/String;

    .line 32
    .line 33
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 38
    .line 39
    iget-boolean v0, p0, LS3/j;->d:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 40
    .line 41
    xor-int/2addr v0, v2

    .line 42
    monitor-exit p0

    .line 43
    return v0

    .line 44
    :cond_3
    :try_start_3
    iget v0, p0, LS3/j;->n:I

    .line 45
    .line 46
    iget-object v3, p0, LS3/j;->e:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 52
    if-ge v0, v3, :cond_4

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    :cond_4
    monitor-exit p0

    .line 56
    return v1

    .line 57
    :goto_0
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 58
    throw v0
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

.method public final v(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 1
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_1

    .line 7
    .line 8
    iget-object v0, p0, LS3/j;->i:Ljava/util/HashMap;

    .line 9
    .line 10
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    check-cast v2, Ljava/lang/Integer;

    .line 15
    .line 16
    if-nez v2, :cond_0

    .line 17
    .line 18
    const/4 v2, 0x1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    add-int/2addr v2, v1

    .line 25
    :goto_0
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-virtual {v0, p2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    if-nez p2, :cond_3

    .line 37
    .line 38
    iget-object p2, p0, LS3/j;->g:Ljava/util/HashMap;

    .line 39
    .line 40
    invoke-virtual {p2, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Ljava/lang/Integer;

    .line 45
    .line 46
    if-nez v0, :cond_2

    .line 47
    .line 48
    goto :goto_1

    .line 49
    :cond_2
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    add-int/2addr v1, v0

    .line 54
    :goto_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 55
    .line 56
    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p2, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 59
    .line 60
    .line 61
    :cond_3
    return-void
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

.method public final w(Ljava/lang/String;LS3/c;)V
    .locals 3

    .line 1
    const-string v0, "all"

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_5

    .line 8
    .line 9
    const-string v0, "featured"

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object v0, p0, LS3/j;->j:Ljava/util/HashMap;

    .line 19
    .line 20
    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/util/List;

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    new-instance v1, Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, p1, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    const/16 v0, 0x24

    .line 41
    .line 42
    if-lt p1, v0, :cond_2

    .line 43
    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 p1, 0x0

    .line 46
    :goto_0
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-ge p1, v0, :cond_4

    .line 51
    .line 52
    invoke-interface {v1, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    check-cast v0, LS3/c;

    .line 57
    .line 58
    iget-object v0, v0, LS3/c;->b:Ljava/lang/String;

    .line 59
    .line 60
    iget-object v2, p2, LS3/c;->b:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    add-int/lit8 p1, p1, 0x1

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_4
    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    :cond_5
    :goto_1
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

.method public final declared-synchronized x(Landroid/content/Context;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    invoke-static {p1}, LS3/j;->i(Landroid/content/Context;)Z

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget-boolean v0, p0, LS3/j;->k:Z

    .line 7
    .line 8
    if-eq p1, v0, :cond_0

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
    iput-boolean p1, p0, LS3/j;->k:Z

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, LS3/j;->j:Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-virtual {p1}, Ljava/util/HashMap;->clear()V

    .line 20
    .line 21
    .line 22
    goto :goto_1

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_3

    .line 25
    :cond_1
    :goto_1
    iget-object p1, p0, LS3/j;->m:Ljava/lang/String;

    .line 26
    .line 27
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_2

    .line 32
    .line 33
    iget-object p1, p0, LS3/j;->j:Ljava/util/HashMap;

    .line 34
    .line 35
    iget-object v0, p0, LS3/j;->l:Ljava/lang/String;

    .line 36
    .line 37
    invoke-virtual {p1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    iget-object p1, p0, LS3/j;->l:Ljava/lang/String;

    .line 41
    .line 42
    invoke-virtual {p0, p1}, LS3/j;->g(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    invoke-virtual {p0}, LS3/j;->y()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    :goto_2
    monitor-exit p0

    .line 50
    return-void

    .line 51
    :goto_3
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 52
    throw p1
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

.method public final y()V
    .locals 4

    .line 1
    iget-object v0, p0, LS3/j;->f:Ljava/util/LinkedHashSet;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->clear()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS3/j;->g:Ljava/util/HashMap;

    .line 7
    .line 8
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, LS3/j;->h:Ljava/util/HashMap;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, LS3/j;->i:Ljava/util/HashMap;

    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 19
    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    iput v0, p0, LS3/j;->n:I

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    iput v1, p0, LS3/j;->s:I

    .line 26
    .line 27
    const v2, 0x7fffffff

    .line 28
    .line 29
    .line 30
    iput v2, p0, LS3/j;->t:I

    .line 31
    .line 32
    iput-boolean v0, p0, LS3/j;->u:Z

    .line 33
    .line 34
    iput v0, p0, LS3/j;->o:I

    .line 35
    .line 36
    iget-object v0, p0, LS3/j;->b:Ljava/util/Random;

    .line 37
    .line 38
    const/4 v3, 0x3

    .line 39
    invoke-virtual {v0, v3}, Ljava/util/Random;->nextInt(I)I

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    add-int/2addr v0, v3

    .line 44
    iput v0, p0, LS3/j;->p:I

    .line 45
    .line 46
    iput v1, p0, LS3/j;->q:I

    .line 47
    .line 48
    iput v2, p0, LS3/j;->r:I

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
.end method
