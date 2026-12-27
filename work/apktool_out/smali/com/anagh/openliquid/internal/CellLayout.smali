.class public Lcom/anagh/openliquid/internal/CellLayout;
.super Landroid/view/ViewGroup;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/J2;


# static fields
.field public static final synthetic e0:I


# instance fields
.field public final A:Ljava/util/ArrayList;

.field public final B:[I

.field public C:F

.field public final D:Landroid/graphics/drawable/TransitionDrawable;

.field public final E:I

.field public final F:I

.field public G:Z

.field public final H:Ljava/util/HashMap;

.field public final I:Ljava/util/HashMap;

.field public J:Z

.field public final K:[I

.field public L:Z

.field public final M:Lcom/anagh/openliquid/internal/V2;

.field public N:Z

.field public O:Z

.field public final P:F

.field public final Q:F

.field public final R:Ljava/util/ArrayList;

.field public final S:Landroid/graphics/Rect;

.field public final T:[I

.field public final U:[I

.field public final V:Landroid/graphics/Rect;

.field public W:Lg3/a;

.field public a0:Z

.field public final b0:Lcom/anagh/openliquid/internal/b0;

.field public final c0:Ljava/util/Stack;

.field public d0:I

.field public final k:Lcom/anagh/openliquid/internal/Launcher;

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public r:Z

.field public s:Z

.field public t:Z

.field public final u:[I

.field public final v:[I

.field public w:[[Z

.field public x:[[Z

.field public y:Landroid/view/View$OnTouchListener;

.field public final z:Lcom/anagh/openliquid/internal/Z2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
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

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->r:Z

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->s:Z

    .line 9
    .line 10
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->t:Z

    .line 11
    .line 12
    const/4 v1, 0x2

    .line 13
    new-array v2, v1, [I

    .line 14
    .line 15
    iput-object v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->u:[I

    .line 16
    .line 17
    new-array v2, v1, [I

    .line 18
    .line 19
    iput-object v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->v:[I

    .line 20
    .line 21
    new-instance v2, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->A:Ljava/util/ArrayList;

    .line 27
    .line 28
    const/4 v2, -0x1

    .line 29
    filled-new-array {v2, v2}, [I

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    iput-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->B:[I

    .line 34
    .line 35
    iput v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->E:I

    .line 36
    .line 37
    iput v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->F:I

    .line 38
    .line 39
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->G:Z

    .line 40
    .line 41
    new-instance v3, Ljava/util/HashMap;

    .line 42
    .line 43
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 44
    .line 45
    .line 46
    iput-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->H:Ljava/util/HashMap;

    .line 47
    .line 48
    new-instance v3, Ljava/util/HashMap;

    .line 49
    .line 50
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 51
    .line 52
    .line 53
    iput-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->I:Ljava/util/HashMap;

    .line 54
    .line 55
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->J:Z

    .line 56
    .line 57
    new-array v3, v1, [I

    .line 58
    .line 59
    iput-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->K:[I

    .line 60
    .line 61
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->L:Z

    .line 62
    .line 63
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->N:Z

    .line 64
    .line 65
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->O:Z

    .line 66
    .line 67
    const/high16 v3, 0x3f800000    # 1.0f

    .line 68
    .line 69
    iput v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->P:F

    .line 70
    .line 71
    new-instance v3, Ljava/util/ArrayList;

    .line 72
    .line 73
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 74
    .line 75
    .line 76
    iput-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->R:Ljava/util/ArrayList;

    .line 77
    .line 78
    new-instance v3, Landroid/graphics/Rect;

    .line 79
    .line 80
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 81
    .line 82
    .line 83
    iput-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->S:Landroid/graphics/Rect;

    .line 84
    .line 85
    new-array v3, v1, [I

    .line 86
    .line 87
    iput-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->T:[I

    .line 88
    .line 89
    new-array v3, v1, [I

    .line 90
    .line 91
    iput-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->U:[I

    .line 92
    .line 93
    new-instance v4, Landroid/graphics/Rect;

    .line 94
    .line 95
    invoke-direct {v4}, Landroid/graphics/Rect;-><init>()V

    .line 96
    .line 97
    .line 98
    iput-object v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->V:Landroid/graphics/Rect;

    .line 99
    .line 100
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->a0:Z

    .line 101
    .line 102
    new-instance v4, Ljava/util/Stack;

    .line 103
    .line 104
    invoke-direct {v4}, Ljava/util/Stack;-><init>()V

    .line 105
    .line 106
    .line 107
    iput-object v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->c0:Ljava/util/Stack;

    .line 108
    .line 109
    iput v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->d0:I

    .line 110
    .line 111
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 118
    .line 119
    .line 120
    move-object v4, p1

    .line 121
    check-cast v4, Lcom/anagh/openliquid/internal/Launcher;

    .line 122
    .line 123
    iput-object v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 124
    .line 125
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 126
    .line 127
    .line 128
    move-result-object v4

    .line 129
    iput-object v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->b0:Lcom/anagh/openliquid/internal/b0;

    .line 130
    .line 131
    iput v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 132
    .line 133
    iput v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 134
    .line 135
    iput v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->o:I

    .line 136
    .line 137
    iput v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->n:I

    .line 138
    .line 139
    iget-object v2, v4, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 140
    .line 141
    iget v5, v2, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 142
    .line 143
    iput v5, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 144
    .line 145
    iget v2, v2, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 146
    .line 147
    iput v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 148
    .line 149
    new-array v6, v1, [I

    .line 150
    .line 151
    aput v2, v6, p2

    .line 152
    .line 153
    aput v5, v6, v0

    .line 154
    .line 155
    sget-object v2, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 156
    .line 157
    invoke-static {v2, v6}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    check-cast v5, [[Z

    .line 162
    .line 163
    iput-object v5, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 164
    .line 165
    iget v5, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 166
    .line 167
    iget v6, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 168
    .line 169
    new-array v1, v1, [I

    .line 170
    .line 171
    aput v6, v1, p2

    .line 172
    .line 173
    aput v5, v1, v0

    .line 174
    .line 175
    invoke-static {v2, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    check-cast v1, [[Z

    .line 180
    .line 181
    iput-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 182
    .line 183
    const/16 v1, -0x64

    .line 184
    .line 185
    aput v1, v3, v0

    .line 186
    .line 187
    aput v1, v3, p2

    .line 188
    .line 189
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setAlwaysDrawnWithCacheEnabled(Z)V

    .line 190
    .line 191
    .line 192
    iget p2, v4, Lcom/anagh/openliquid/internal/b0;->U:I

    .line 193
    .line 194
    int-to-float p2, p2

    .line 195
    iget v0, v4, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 196
    .line 197
    int-to-float v0, v0

    .line 198
    div-float/2addr p2, v0

    .line 199
    iput p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->P:F

    .line 200
    .line 201
    const p2, 0x7f080062

    .line 202
    .line 203
    .line 204
    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    .line 205
    .line 206
    .line 207
    move-result-object p2

    .line 208
    check-cast p2, Landroid/graphics/drawable/TransitionDrawable;

    .line 209
    .line 210
    iput-object p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->D:Landroid/graphics/drawable/TransitionDrawable;

    .line 211
    .line 212
    if-eqz p2, :cond_0

    .line 213
    .line 214
    invoke-virtual {p2, p0}, Landroid/graphics/drawable/Drawable;->setCallback(Landroid/graphics/drawable/Drawable$Callback;)V

    .line 215
    .line 216
    .line 217
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->C:F

    .line 218
    .line 219
    const/high16 v1, 0x437f0000    # 255.0f

    .line 220
    .line 221
    mul-float v0, v0, v1

    .line 222
    .line 223
    float-to-int v0, v0

    .line 224
    invoke-virtual {p2, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 225
    .line 226
    .line 227
    :cond_0
    iget p2, v4, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 228
    .line 229
    int-to-float p2, p2

    .line 230
    const v0, 0x3df5c28f    # 0.12f

    .line 231
    .line 232
    .line 233
    mul-float p2, p2, v0

    .line 234
    .line 235
    iput p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->Q:F

    .line 236
    .line 237
    new-instance p2, Lcom/anagh/openliquid/internal/V2;

    .line 238
    .line 239
    invoke-direct {p2, p1}, Lcom/anagh/openliquid/internal/V2;-><init>(Landroid/content/Context;)V

    .line 240
    .line 241
    .line 242
    iput-object p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 243
    .line 244
    iget p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 245
    .line 246
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 247
    .line 248
    iget v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 249
    .line 250
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 251
    .line 252
    invoke-virtual {p2, p1, v0, v1, v2}, Lcom/anagh/openliquid/internal/V2;->o(IIII)V

    .line 253
    .line 254
    .line 255
    new-instance p1, Lcom/anagh/openliquid/internal/Z2;

    .line 256
    .line 257
    invoke-direct {p1, p0}, Lcom/anagh/openliquid/internal/Z2;-><init>(Landroid/view/ViewGroup;)V

    .line 258
    .line 259
    .line 260
    iput-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->z:Lcom/anagh/openliquid/internal/Z2;

    .line 261
    .line 262
    sget-object p1, Lw3/P;->b:Lw3/O;

    .line 263
    .line 264
    iget-boolean p1, p1, Lw3/O;->b:Z

    .line 265
    .line 266
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->O:Z

    .line 267
    .line 268
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 269
    .line 270
    .line 271
    return-void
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

.method public static j(FF[I)V
    .locals 9

    .line 1
    div-float v0, p1, p0

    .line 2
    .line 3
    float-to-double v0, v0

    .line 4
    invoke-static {v0, v1}, Ljava/lang/Math;->atan(D)D

    .line 5
    .line 6
    .line 7
    move-result-wide v0

    .line 8
    const/4 v2, 0x0

    .line 9
    aput v2, p2, v2

    .line 10
    .line 11
    const/4 v3, 0x1

    .line 12
    aput v2, p2, v3

    .line 13
    .line 14
    invoke-static {v0, v1}, Ljava/lang/Math;->cos(D)D

    .line 15
    .line 16
    .line 17
    move-result-wide v4

    .line 18
    invoke-static {v4, v5}, Ljava/lang/Math;->abs(D)D

    .line 19
    .line 20
    .line 21
    move-result-wide v4

    .line 22
    const-wide/high16 v6, 0x3fe0000000000000L    # 0.5

    .line 23
    .line 24
    cmpl-double v8, v4, v6

    .line 25
    .line 26
    if-lez v8, :cond_0

    .line 27
    .line 28
    invoke-static {p0}, Ljava/lang/Math;->signum(F)F

    .line 29
    .line 30
    .line 31
    move-result p0

    .line 32
    float-to-int p0, p0

    .line 33
    aput p0, p2, v2

    .line 34
    .line 35
    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Math;->sin(D)D

    .line 36
    .line 37
    .line 38
    move-result-wide v0

    .line 39
    invoke-static {v0, v1}, Ljava/lang/Math;->abs(D)D

    .line 40
    .line 41
    .line 42
    move-result-wide v0

    .line 43
    cmpl-double p0, v0, v6

    .line 44
    .line 45
    if-lez p0, :cond_1

    .line 46
    .line 47
    invoke-static {p1}, Ljava/lang/Math;->signum(F)F

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    float-to-int p0, p0

    .line 52
    aput p0, p2, v3

    .line 53
    .line 54
    :cond_1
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

.method private setUseTempCoords(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    check-cast v3, Lcom/anagh/openliquid/internal/L;

    .line 19
    .line 20
    iput-boolean p1, v3, Lcom/anagh/openliquid/internal/L;->e:Z

    .line 21
    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return-void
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
.method public final A(Z)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->d0:I

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_3

    .line 6
    :cond_0
    iput p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->d0:I

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-ge v2, v0, :cond_5

    .line 17
    .line 18
    iget-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 19
    .line 20
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    instance-of v4, v3, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 25
    .line 26
    if-eqz v4, :cond_1

    .line 27
    .line 28
    check-cast v3, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 29
    .line 30
    iput-boolean p1, v3, Lcom/anagh/openliquid/internal/FolderIcon;->e1:Z

    .line 31
    .line 32
    sget-boolean v4, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 33
    .line 34
    if-eqz v4, :cond_4

    .line 35
    .line 36
    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    .line 37
    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_1
    instance-of v4, v3, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 41
    .line 42
    if-eqz v4, :cond_4

    .line 43
    .line 44
    check-cast v3, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 45
    .line 46
    iget-object v4, v3, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 47
    .line 48
    if-eqz v4, :cond_4

    .line 49
    .line 50
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/util/CustomIconView;->o:Z

    .line 51
    .line 52
    if-eqz v4, :cond_4

    .line 53
    .line 54
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconView()Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 55
    .line 56
    .line 57
    move-result-object v3

    .line 58
    if-eqz p1, :cond_2

    .line 59
    .line 60
    iget-boolean v4, v3, Lcom/anagh/openliquid/internal/util/CustomIconView;->o:Z

    .line 61
    .line 62
    if-eqz v4, :cond_2

    .line 63
    .line 64
    iget-boolean v4, v3, Lcom/anagh/openliquid/internal/util/CustomIconView;->p:Z

    .line 65
    .line 66
    if-eqz v4, :cond_2

    .line 67
    .line 68
    invoke-virtual {v3}, Landroid/view/View;->isShown()Z

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    if-eqz v4, :cond_2

    .line 73
    .line 74
    const/4 v4, 0x1

    .line 75
    goto :goto_1

    .line 76
    :cond_2
    const/4 v4, 0x0

    .line 77
    :goto_1
    iget-boolean v5, v3, Lcom/anagh/openliquid/internal/util/CustomIconView;->A:Z

    .line 78
    .line 79
    if-ne v5, v4, :cond_3

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_3
    iput-boolean v4, v3, Lcom/anagh/openliquid/internal/util/CustomIconView;->A:Z

    .line 83
    .line 84
    iget-object v4, v3, Lcom/anagh/openliquid/internal/util/CustomIconView;->B:Lcom/google/android/gms/ads/internal/util/G;

    .line 85
    .line 86
    invoke-virtual {v3, v4}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 87
    .line 88
    .line 89
    iget-boolean v5, v3, Lcom/anagh/openliquid/internal/util/CustomIconView;->A:Z

    .line 90
    .line 91
    if-eqz v5, :cond_4

    .line 92
    .line 93
    const-wide/16 v5, 0x3e8

    .line 94
    .line 95
    invoke-virtual {v3, v4, v5, v6}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 96
    .line 97
    .line 98
    :cond_4
    :goto_2
    add-int/lit8 v2, v2, 0x1

    .line 99
    .line 100
    goto :goto_0

    .line 101
    :cond_5
    :goto_3
    return-void
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final B(IIIIIILandroid/view/View;[I[II)[I
    .locals 17

    .line 1
    move/from16 v11, p10

    .line 2
    .line 3
    invoke-static/range {p7 .. p7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const/4 v7, 0x0

    .line 7
    const/4 v9, 0x0

    .line 8
    move/from16 v5, p5

    .line 9
    .line 10
    move/from16 v6, p6

    .line 11
    .line 12
    move-object/from16 v0, p0

    .line 13
    .line 14
    move/from16 v1, p1

    .line 15
    .line 16
    move/from16 v2, p2

    .line 17
    .line 18
    move/from16 v3, p5

    .line 19
    .line 20
    move/from16 v4, p6

    .line 21
    .line 22
    move-object/from16 v8, p8

    .line 23
    .line 24
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/CellLayout;->r(IIIIIIZ[I[I)[I

    .line 25
    .line 26
    .line 27
    move-result-object v12

    .line 28
    const/4 v13, 0x2

    .line 29
    if-nez p9, :cond_0

    .line 30
    .line 31
    new-array v1, v13, [I

    .line 32
    .line 33
    move-object v14, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    move-object/from16 v14, p9

    .line 36
    .line 37
    :goto_0
    iget-object v10, v0, Lcom/anagh/openliquid/internal/CellLayout;->U:[I

    .line 38
    .line 39
    iget-object v15, v0, Lcom/anagh/openliquid/internal/CellLayout;->T:[I

    .line 40
    .line 41
    const/4 v1, 0x3

    .line 42
    const/4 v2, 0x1

    .line 43
    const/4 v3, 0x0

    .line 44
    if-eq v11, v13, :cond_1

    .line 45
    .line 46
    if-eq v11, v1, :cond_1

    .line 47
    .line 48
    const/4 v4, 0x4

    .line 49
    if-ne v11, v4, :cond_4

    .line 50
    .line 51
    :cond_1
    aget v4, v10, v3

    .line 52
    .line 53
    const/16 v5, -0x64

    .line 54
    .line 55
    if-eq v4, v5, :cond_4

    .line 56
    .line 57
    aput v4, v15, v3

    .line 58
    .line 59
    aget v4, v10, v2

    .line 60
    .line 61
    aput v4, v15, v2

    .line 62
    .line 63
    if-eq v11, v13, :cond_3

    .line 64
    .line 65
    if-ne v11, v1, :cond_2

    .line 66
    .line 67
    goto :goto_2

    .line 68
    :cond_2
    :goto_1
    move/from16 v6, p5

    .line 69
    .line 70
    move/from16 v7, p6

    .line 71
    .line 72
    const/16 p9, 0x1

    .line 73
    .line 74
    const/4 v13, 0x0

    .line 75
    goto/16 :goto_4

    .line 76
    .line 77
    :cond_3
    :goto_2
    aput v5, v10, v3

    .line 78
    .line 79
    aput v5, v10, v2

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    invoke-static/range {p7 .. p7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    new-array v8, v13, [I

    .line 86
    .line 87
    const/4 v7, 0x0

    .line 88
    const/4 v9, 0x0

    .line 89
    move/from16 v5, p5

    .line 90
    .line 91
    move/from16 v6, p6

    .line 92
    .line 93
    move/from16 v1, p1

    .line 94
    .line 95
    move/from16 v2, p2

    .line 96
    .line 97
    move/from16 v3, p5

    .line 98
    .line 99
    move/from16 v4, p6

    .line 100
    .line 101
    const/16 p9, 0x1

    .line 102
    .line 103
    const/4 v13, 0x0

    .line 104
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/CellLayout;->r(IIIIIIZ[I[I)[I

    .line 105
    .line 106
    .line 107
    new-instance v5, Landroid/graphics/Rect;

    .line 108
    .line 109
    invoke-direct {v5}, Landroid/graphics/Rect;-><init>()V

    .line 110
    .line 111
    .line 112
    aget v1, v8, v13

    .line 113
    .line 114
    aget v2, v8, p9

    .line 115
    .line 116
    move-object/from16 v0, p0

    .line 117
    .line 118
    move/from16 v3, p5

    .line 119
    .line 120
    move/from16 v4, p6

    .line 121
    .line 122
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->F(IIIILandroid/graphics/Rect;)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v5}, Landroid/graphics/Rect;->centerX()I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    sub-int v1, p1, v1

    .line 130
    .line 131
    invoke-virtual {v5}, Landroid/graphics/Rect;->centerY()I

    .line 132
    .line 133
    .line 134
    move-result v2

    .line 135
    sub-int v2, p2, v2

    .line 136
    .line 137
    invoke-virtual {v5, v1, v2}, Landroid/graphics/Rect;->offset(II)V

    .line 138
    .line 139
    .line 140
    new-instance v5, Landroid/graphics/Rect;

    .line 141
    .line 142
    invoke-direct {v5}, Landroid/graphics/Rect;-><init>()V

    .line 143
    .line 144
    .line 145
    aget v1, v8, v13

    .line 146
    .line 147
    aget v2, v8, p9

    .line 148
    .line 149
    iget-object v7, v0, Lcom/anagh/openliquid/internal/CellLayout;->R:Ljava/util/ArrayList;

    .line 150
    .line 151
    move-object v6, v5

    .line 152
    move-object/from16 v5, p7

    .line 153
    .line 154
    invoke-virtual/range {v0 .. v7}, Lcom/anagh/openliquid/internal/CellLayout;->u(IIIILandroid/view/View;Landroid/graphics/Rect;Ljava/util/ArrayList;)V

    .line 155
    .line 156
    .line 157
    move v7, v4

    .line 158
    move-object v5, v6

    .line 159
    move v6, v3

    .line 160
    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    .line 161
    .line 162
    .line 163
    move-result v8

    .line 164
    invoke-virtual {v5}, Landroid/graphics/Rect;->height()I

    .line 165
    .line 166
    .line 167
    move-result v9

    .line 168
    iget v1, v5, Landroid/graphics/Rect;->left:I

    .line 169
    .line 170
    iget v2, v5, Landroid/graphics/Rect;->top:I

    .line 171
    .line 172
    invoke-virtual {v5}, Landroid/graphics/Rect;->width()I

    .line 173
    .line 174
    .line 175
    move-result v3

    .line 176
    invoke-virtual {v5}, Landroid/graphics/Rect;->height()I

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->F(IIIILandroid/graphics/Rect;)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v5}, Landroid/graphics/Rect;->centerX()I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    sub-int v1, v1, p1

    .line 188
    .line 189
    div-int v3, v1, v6

    .line 190
    .line 191
    invoke-virtual {v5}, Landroid/graphics/Rect;->centerY()I

    .line 192
    .line 193
    .line 194
    move-result v1

    .line 195
    sub-int v1, v1, p2

    .line 196
    .line 197
    div-int/2addr v1, v7

    .line 198
    iget v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 199
    .line 200
    if-eq v8, v2, :cond_5

    .line 201
    .line 202
    if-ne v6, v2, :cond_6

    .line 203
    .line 204
    :cond_5
    const/4 v3, 0x0

    .line 205
    :cond_6
    iget v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 206
    .line 207
    if-eq v9, v2, :cond_7

    .line 208
    .line 209
    if-ne v7, v2, :cond_8

    .line 210
    .line 211
    :cond_7
    const/4 v1, 0x0

    .line 212
    :cond_8
    if-nez v3, :cond_9

    .line 213
    .line 214
    if-nez v1, :cond_9

    .line 215
    .line 216
    aput p9, v15, v13

    .line 217
    .line 218
    aput v13, v15, p9

    .line 219
    .line 220
    goto :goto_3

    .line 221
    :cond_9
    int-to-float v2, v3

    .line 222
    int-to-float v1, v1

    .line 223
    invoke-static {v2, v1, v15}, Lcom/anagh/openliquid/internal/CellLayout;->j(FF[I)V

    .line 224
    .line 225
    .line 226
    :goto_3
    aget v1, v15, v13

    .line 227
    .line 228
    aput v1, v10, v13

    .line 229
    .line 230
    aget v1, v15, p9

    .line 231
    .line 232
    aput v1, v10, p9

    .line 233
    .line 234
    :goto_4
    new-instance v10, Lcom/anagh/openliquid/internal/K;

    .line 235
    .line 236
    invoke-direct {v10, v0}, Lcom/anagh/openliquid/internal/K;-><init>(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 237
    .line 238
    .line 239
    iget-object v7, v0, Lcom/anagh/openliquid/internal/CellLayout;->T:[I

    .line 240
    .line 241
    const/4 v9, 0x1

    .line 242
    move/from16 v1, p1

    .line 243
    .line 244
    move/from16 v2, p2

    .line 245
    .line 246
    move/from16 v3, p3

    .line 247
    .line 248
    move/from16 v4, p4

    .line 249
    .line 250
    move-object/from16 v8, p7

    .line 251
    .line 252
    move v5, v6

    .line 253
    move/from16 v6, p6

    .line 254
    .line 255
    invoke-virtual/range {v0 .. v10}, Lcom/anagh/openliquid/internal/CellLayout;->s(IIIIII[ILandroid/view/View;ZLcom/anagh/openliquid/internal/K;)Lcom/anagh/openliquid/internal/K;

    .line 256
    .line 257
    .line 258
    move-result-object v10

    .line 259
    move-object v15, v8

    .line 260
    new-instance v1, Lcom/anagh/openliquid/internal/K;

    .line 261
    .line 262
    invoke-direct {v1, v0}, Lcom/anagh/openliquid/internal/K;-><init>(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 263
    .line 264
    .line 265
    invoke-static {v15}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    const/4 v2, 0x2

    .line 272
    new-array v8, v2, [I

    .line 273
    .line 274
    new-array v9, v2, [I

    .line 275
    .line 276
    const/4 v7, 0x1

    .line 277
    move/from16 v2, p2

    .line 278
    .line 279
    move/from16 v3, p3

    .line 280
    .line 281
    move/from16 v4, p4

    .line 282
    .line 283
    move/from16 v5, p5

    .line 284
    .line 285
    move/from16 v6, p6

    .line 286
    .line 287
    move-object v13, v1

    .line 288
    const/16 v16, 0x0

    .line 289
    .line 290
    move/from16 v1, p1

    .line 291
    .line 292
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/CellLayout;->r(IIIIIIZ[I[I)[I

    .line 293
    .line 294
    .line 295
    aget v1, v8, v16

    .line 296
    .line 297
    if-ltz v1, :cond_a

    .line 298
    .line 299
    aget v1, v8, p9

    .line 300
    .line 301
    if-ltz v1, :cond_a

    .line 302
    .line 303
    invoke-virtual {v0, v13}, Lcom/anagh/openliquid/internal/CellLayout;->k(Lcom/anagh/openliquid/internal/K;)V

    .line 304
    .line 305
    .line 306
    aget v1, v8, v16

    .line 307
    .line 308
    iput v1, v13, Lcom/anagh/openliquid/internal/K;->f:I

    .line 309
    .line 310
    aget v1, v8, p9

    .line 311
    .line 312
    iput v1, v13, Lcom/anagh/openliquid/internal/K;->g:I

    .line 313
    .line 314
    aget v1, v9, v16

    .line 315
    .line 316
    iput v1, v13, Lcom/anagh/openliquid/internal/K;->h:I

    .line 317
    .line 318
    aget v1, v9, p9

    .line 319
    .line 320
    iput v1, v13, Lcom/anagh/openliquid/internal/K;->i:I

    .line 321
    .line 322
    const/4 v1, 0x1

    .line 323
    iput-boolean v1, v13, Lcom/anagh/openliquid/internal/K;->e:Z

    .line 324
    .line 325
    goto :goto_5

    .line 326
    :cond_a
    const/4 v1, 0x0

    .line 327
    iput-boolean v1, v13, Lcom/anagh/openliquid/internal/K;->e:Z

    .line 328
    .line 329
    :goto_5
    iget-boolean v1, v10, Lcom/anagh/openliquid/internal/K;->e:Z

    .line 330
    .line 331
    if-eqz v1, :cond_b

    .line 332
    .line 333
    iget v1, v10, Lcom/anagh/openliquid/internal/K;->h:I

    .line 334
    .line 335
    iget v2, v10, Lcom/anagh/openliquid/internal/K;->i:I

    .line 336
    .line 337
    mul-int v1, v1, v2

    .line 338
    .line 339
    iget v2, v13, Lcom/anagh/openliquid/internal/K;->h:I

    .line 340
    .line 341
    iget v3, v13, Lcom/anagh/openliquid/internal/K;->i:I

    .line 342
    .line 343
    mul-int v2, v2, v3

    .line 344
    .line 345
    if-lt v1, v2, :cond_b

    .line 346
    .line 347
    goto :goto_6

    .line 348
    :cond_b
    iget-boolean v1, v13, Lcom/anagh/openliquid/internal/K;->e:Z

    .line 349
    .line 350
    if-eqz v1, :cond_c

    .line 351
    .line 352
    move-object v10, v13

    .line 353
    goto :goto_6

    .line 354
    :cond_c
    const/4 v10, 0x0

    .line 355
    :goto_6
    const/4 v1, -0x1

    .line 356
    if-nez v11, :cond_e

    .line 357
    .line 358
    if-eqz v10, :cond_d

    .line 359
    .line 360
    const/4 v13, 0x0

    .line 361
    invoke-virtual {v0, v10, v15, v13}, Lcom/anagh/openliquid/internal/CellLayout;->f(Lcom/anagh/openliquid/internal/K;Landroid/view/View;I)V

    .line 362
    .line 363
    .line 364
    iget v1, v10, Lcom/anagh/openliquid/internal/K;->f:I

    .line 365
    .line 366
    aput v1, v12, v13

    .line 367
    .line 368
    iget v1, v10, Lcom/anagh/openliquid/internal/K;->g:I

    .line 369
    .line 370
    const/4 v2, 0x1

    .line 371
    aput v1, v12, v2

    .line 372
    .line 373
    iget v1, v10, Lcom/anagh/openliquid/internal/K;->h:I

    .line 374
    .line 375
    aput v1, v14, v13

    .line 376
    .line 377
    iget v1, v10, Lcom/anagh/openliquid/internal/K;->i:I

    .line 378
    .line 379
    aput v1, v14, v2

    .line 380
    .line 381
    return-object v12

    .line 382
    :cond_d
    const/4 v2, 0x1

    .line 383
    const/4 v13, 0x0

    .line 384
    aput v1, v14, v2

    .line 385
    .line 386
    aput v1, v14, v13

    .line 387
    .line 388
    aput v1, v12, v2

    .line 389
    .line 390
    aput v1, v12, v13

    .line 391
    .line 392
    return-object v12

    .line 393
    :cond_e
    const/4 v2, 0x1

    .line 394
    const/4 v13, 0x0

    .line 395
    invoke-direct {v0, v2}, Lcom/anagh/openliquid/internal/CellLayout;->setUseTempCoords(Z)V

    .line 396
    .line 397
    .line 398
    if-eqz v10, :cond_14

    .line 399
    .line 400
    iget v1, v10, Lcom/anagh/openliquid/internal/K;->f:I

    .line 401
    .line 402
    aput v1, v12, v13

    .line 403
    .line 404
    iget v1, v10, Lcom/anagh/openliquid/internal/K;->g:I

    .line 405
    .line 406
    aput v1, v12, v2

    .line 407
    .line 408
    iget v1, v10, Lcom/anagh/openliquid/internal/K;->h:I

    .line 409
    .line 410
    aput v1, v14, v13

    .line 411
    .line 412
    iget v1, v10, Lcom/anagh/openliquid/internal/K;->i:I

    .line 413
    .line 414
    aput v1, v14, v2

    .line 415
    .line 416
    const/4 v1, 0x2

    .line 417
    const/4 v3, 0x3

    .line 418
    if-eq v11, v2, :cond_10

    .line 419
    .line 420
    if-eq v11, v1, :cond_10

    .line 421
    .line 422
    if-ne v11, v3, :cond_f

    .line 423
    .line 424
    goto :goto_8

    .line 425
    :cond_f
    :goto_7
    const/4 v13, 0x0

    .line 426
    goto :goto_b

    .line 427
    :cond_10
    :goto_8
    invoke-virtual {v0, v10, v15}, Lcom/anagh/openliquid/internal/CellLayout;->l(Lcom/anagh/openliquid/internal/K;Landroid/view/View;)V

    .line 428
    .line 429
    .line 430
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/CellLayout;->setItemPlacementDirty(Z)V

    .line 431
    .line 432
    .line 433
    if-ne v11, v1, :cond_11

    .line 434
    .line 435
    const/4 v4, 0x1

    .line 436
    goto :goto_9

    .line 437
    :cond_11
    const/4 v4, 0x0

    .line 438
    :goto_9
    invoke-virtual {v0, v10, v15, v4}, Lcom/anagh/openliquid/internal/CellLayout;->d(Lcom/anagh/openliquid/internal/K;Landroid/view/View;Z)V

    .line 439
    .line 440
    .line 441
    if-eq v11, v1, :cond_13

    .line 442
    .line 443
    if-ne v11, v3, :cond_12

    .line 444
    .line 445
    goto :goto_a

    .line 446
    :cond_12
    invoke-virtual {v0, v10, v15, v2}, Lcom/anagh/openliquid/internal/CellLayout;->f(Lcom/anagh/openliquid/internal/K;Landroid/view/View;I)V

    .line 447
    .line 448
    .line 449
    goto :goto_7

    .line 450
    :cond_13
    :goto_a
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->h()V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->i()V

    .line 454
    .line 455
    .line 456
    const/4 v13, 0x0

    .line 457
    invoke-virtual {v0, v13}, Lcom/anagh/openliquid/internal/CellLayout;->setItemPlacementDirty(Z)V

    .line 458
    .line 459
    .line 460
    :goto_b
    const/4 v1, 0x2

    .line 461
    goto :goto_c

    .line 462
    :cond_14
    aput v1, v14, v2

    .line 463
    .line 464
    aput v1, v14, v13

    .line 465
    .line 466
    aput v1, v12, v2

    .line 467
    .line 468
    aput v1, v12, v13

    .line 469
    .line 470
    const/4 v2, 0x0

    .line 471
    goto :goto_b

    .line 472
    :goto_c
    if-eq v11, v1, :cond_15

    .line 473
    .line 474
    if-nez v2, :cond_16

    .line 475
    .line 476
    :cond_15
    invoke-direct {v0, v13}, Lcom/anagh/openliquid/internal/CellLayout;->setUseTempCoords(Z)V

    .line 477
    .line 478
    .line 479
    :cond_16
    iget-object v1, v0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 480
    .line 481
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 482
    .line 483
    .line 484
    return-object v12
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
.end method

.method public final C(II[I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr p1, v0

    .line 10
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 11
    .line 12
    div-int/2addr p1, v0

    .line 13
    const/4 v0, 0x0

    .line 14
    aput p1, p3, v0

    .line 15
    .line 16
    sub-int/2addr p2, v1

    .line 17
    iget v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 18
    .line 19
    div-int/2addr p2, v1

    .line 20
    const/4 v1, 0x1

    .line 21
    aput p2, p3, v1

    .line 22
    .line 23
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 24
    .line 25
    iget v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 26
    .line 27
    if-gez p1, :cond_0

    .line 28
    .line 29
    aput v0, p3, v0

    .line 30
    .line 31
    :cond_0
    aget p1, p3, v0

    .line 32
    .line 33
    if-lt p1, v2, :cond_1

    .line 34
    .line 35
    sub-int/2addr v2, v1

    .line 36
    aput v2, p3, v0

    .line 37
    .line 38
    :cond_1
    if-gez p2, :cond_2

    .line 39
    .line 40
    aput v0, p3, v1

    .line 41
    .line 42
    :cond_2
    aget p1, p3, v1

    .line 43
    .line 44
    if-lt p1, v3, :cond_3

    .line 45
    .line 46
    sub-int/2addr v3, v1

    .line 47
    aput v3, p3, v1

    .line 48
    .line 49
    :cond_3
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
.end method

.method public final D(Ljava/util/ArrayList;Landroid/graphics/Rect;[ILandroid/view/View;Lcom/anagh/openliquid/internal/K;)Z
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v7, p1

    .line 4
    .line 5
    move-object/from16 v1, p2

    .line 6
    .line 7
    move-object/from16 v8, p5

    .line 8
    .line 9
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-static/range {p4 .. p4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    new-instance v9, Lcom/anagh/openliquid/internal/O;

    .line 22
    .line 23
    invoke-direct {v9, v0, v7, v8}, Lcom/anagh/openliquid/internal/O;-><init>(Lcom/anagh/openliquid/internal/CellLayout;Ljava/util/ArrayList;Lcom/anagh/openliquid/internal/K;)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/O;->b()Landroid/graphics/Rect;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    const/4 v10, 0x0

    .line 31
    aget v3, p3, v10

    .line 32
    .line 33
    const/4 v11, 0x3

    .line 34
    const/4 v12, 0x2

    .line 35
    const/4 v13, 0x1

    .line 36
    if-gez v3, :cond_0

    .line 37
    .line 38
    iget v2, v2, Landroid/graphics/Rect;->right:I

    .line 39
    .line 40
    iget v1, v1, Landroid/graphics/Rect;->left:I

    .line 41
    .line 42
    sub-int/2addr v2, v1

    .line 43
    move v14, v2

    .line 44
    const/4 v15, 0x0

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    if-lez v3, :cond_1

    .line 47
    .line 48
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 49
    .line 50
    iget v2, v2, Landroid/graphics/Rect;->left:I

    .line 51
    .line 52
    sub-int v2, v1, v2

    .line 53
    .line 54
    move v14, v2

    .line 55
    const/4 v15, 0x2

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    aget v3, p3, v13

    .line 58
    .line 59
    if-gez v3, :cond_2

    .line 60
    .line 61
    iget v2, v2, Landroid/graphics/Rect;->bottom:I

    .line 62
    .line 63
    iget v1, v1, Landroid/graphics/Rect;->top:I

    .line 64
    .line 65
    sub-int/2addr v2, v1

    .line 66
    move v14, v2

    .line 67
    const/4 v15, 0x1

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 70
    .line 71
    iget v2, v2, Landroid/graphics/Rect;->top:I

    .line 72
    .line 73
    sub-int v2, v1, v2

    .line 74
    .line 75
    move v14, v2

    .line 76
    const/4 v15, 0x3

    .line 77
    :goto_0
    if-gtz v14, :cond_3

    .line 78
    .line 79
    return v10

    .line 80
    :cond_3
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    const/4 v2, 0x0

    .line 85
    :goto_1
    if-ge v2, v1, :cond_4

    .line 86
    .line 87
    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    add-int/lit8 v16, v2, 0x1

    .line 92
    .line 93
    check-cast v3, Landroid/view/View;

    .line 94
    .line 95
    iget-object v2, v8, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 96
    .line 97
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    .line 99
    .line 100
    move-result-object v2

    .line 101
    check-cast v2, Lcom/anagh/openliquid/internal/I;

    .line 102
    .line 103
    move v3, v1

    .line 104
    iget v1, v2, Lcom/anagh/openliquid/internal/I;->a:I

    .line 105
    .line 106
    iget v4, v2, Lcom/anagh/openliquid/internal/I;->b:I

    .line 107
    .line 108
    move v5, v3

    .line 109
    iget v3, v2, Lcom/anagh/openliquid/internal/I;->c:I

    .line 110
    .line 111
    iget v2, v2, Lcom/anagh/openliquid/internal/I;->d:I

    .line 112
    .line 113
    move v6, v5

    .line 114
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 115
    .line 116
    move/from16 v17, v6

    .line 117
    .line 118
    const/4 v6, 0x0

    .line 119
    move/from16 v18, v4

    .line 120
    .line 121
    move v4, v2

    .line 122
    move/from16 v2, v18

    .line 123
    .line 124
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 125
    .line 126
    .line 127
    move/from16 v2, v16

    .line 128
    .line 129
    move/from16 v1, v17

    .line 130
    .line 131
    goto :goto_1

    .line 132
    :cond_4
    iget-object v1, v8, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 133
    .line 134
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 139
    .line 140
    .line 141
    move-result-object v2

    .line 142
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 143
    .line 144
    .line 145
    move-result v3

    .line 146
    iget-object v7, v8, Lcom/anagh/openliquid/internal/K;->b:Ljava/util/HashMap;

    .line 147
    .line 148
    if-eqz v3, :cond_5

    .line 149
    .line 150
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 151
    .line 152
    .line 153
    move-result-object v3

    .line 154
    check-cast v3, Landroid/view/View;

    .line 155
    .line 156
    invoke-virtual {v1, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v4

    .line 160
    check-cast v4, Lcom/anagh/openliquid/internal/I;

    .line 161
    .line 162
    invoke-virtual {v7, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 163
    .line 164
    .line 165
    move-result-object v3

    .line 166
    check-cast v3, Lcom/anagh/openliquid/internal/I;

    .line 167
    .line 168
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 169
    .line 170
    .line 171
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 172
    .line 173
    .line 174
    iget v5, v4, Lcom/anagh/openliquid/internal/I;->a:I

    .line 175
    .line 176
    iput v5, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 177
    .line 178
    iget v5, v4, Lcom/anagh/openliquid/internal/I;->b:I

    .line 179
    .line 180
    iput v5, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 181
    .line 182
    iget v5, v4, Lcom/anagh/openliquid/internal/I;->c:I

    .line 183
    .line 184
    iput v5, v3, Lcom/anagh/openliquid/internal/I;->c:I

    .line 185
    .line 186
    iget v4, v4, Lcom/anagh/openliquid/internal/I;->d:I

    .line 187
    .line 188
    iput v4, v3, Lcom/anagh/openliquid/internal/I;->d:I

    .line 189
    .line 190
    goto :goto_2

    .line 191
    :cond_5
    iget-object v1, v9, Lcom/anagh/openliquid/internal/O;->m:Lcom/anagh/openliquid/internal/N;

    .line 192
    .line 193
    iput v15, v1, Lcom/anagh/openliquid/internal/N;->k:I

    .line 194
    .line 195
    iget-object v2, v9, Lcom/anagh/openliquid/internal/O;->b:Lcom/anagh/openliquid/internal/K;

    .line 196
    .line 197
    iget-object v2, v2, Lcom/anagh/openliquid/internal/K;->c:Ljava/util/ArrayList;

    .line 198
    .line 199
    invoke-static {v2, v1}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 200
    .line 201
    .line 202
    const/16 v16, 0x0

    .line 203
    .line 204
    :goto_3
    iget-object v1, v8, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 205
    .line 206
    if-lez v14, :cond_1c

    .line 207
    .line 208
    if-nez v16, :cond_1c

    .line 209
    .line 210
    iget-object v2, v8, Lcom/anagh/openliquid/internal/K;->c:Ljava/util/ArrayList;

    .line 211
    .line 212
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 213
    .line 214
    .line 215
    move-result v3

    .line 216
    const/4 v4, 0x0

    .line 217
    :goto_4
    if-ge v4, v3, :cond_17

    .line 218
    .line 219
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 220
    .line 221
    .line 222
    move-result-object v5

    .line 223
    add-int/lit8 v17, v4, 0x1

    .line 224
    .line 225
    check-cast v5, Landroid/view/View;

    .line 226
    .line 227
    iget-object v4, v9, Lcom/anagh/openliquid/internal/O;->a:Ljava/util/ArrayList;

    .line 228
    .line 229
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 230
    .line 231
    .line 232
    move-result v4

    .line 233
    if-nez v4, :cond_16

    .line 234
    .line 235
    move-object/from16 v4, p4

    .line 236
    .line 237
    if-eq v5, v4, :cond_16

    .line 238
    .line 239
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 240
    .line 241
    .line 242
    iget-object v6, v9, Lcom/anagh/openliquid/internal/O;->b:Lcom/anagh/openliquid/internal/K;

    .line 243
    .line 244
    iget-object v6, v6, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 245
    .line 246
    invoke-virtual {v6, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v6

    .line 250
    check-cast v6, Lcom/anagh/openliquid/internal/I;

    .line 251
    .line 252
    if-eqz v15, :cond_b

    .line 253
    .line 254
    if-eq v15, v13, :cond_9

    .line 255
    .line 256
    if-eq v15, v12, :cond_8

    .line 257
    .line 258
    iget-boolean v10, v9, Lcom/anagh/openliquid/internal/O;->k:Z

    .line 259
    .line 260
    iget-object v13, v9, Lcom/anagh/openliquid/internal/O;->g:[I

    .line 261
    .line 262
    if-eqz v10, :cond_6

    .line 263
    .line 264
    invoke-virtual {v9, v13, v11}, Lcom/anagh/openliquid/internal/O;->a([II)V

    .line 265
    .line 266
    .line 267
    :cond_6
    :goto_5
    move-object v11, v13

    .line 268
    const/4 v10, 0x1

    .line 269
    :cond_7
    :goto_6
    const/4 v13, 0x0

    .line 270
    goto :goto_8

    .line 271
    :cond_8
    iget-boolean v10, v9, Lcom/anagh/openliquid/internal/O;->i:Z

    .line 272
    .line 273
    iget-object v13, v9, Lcom/anagh/openliquid/internal/O;->e:[I

    .line 274
    .line 275
    if-eqz v10, :cond_6

    .line 276
    .line 277
    invoke-virtual {v9, v13, v12}, Lcom/anagh/openliquid/internal/O;->a([II)V

    .line 278
    .line 279
    .line 280
    goto :goto_5

    .line 281
    :cond_9
    iget-boolean v10, v9, Lcom/anagh/openliquid/internal/O;->j:Z

    .line 282
    .line 283
    iget-object v13, v9, Lcom/anagh/openliquid/internal/O;->f:[I

    .line 284
    .line 285
    if-eqz v10, :cond_a

    .line 286
    .line 287
    const/4 v10, 0x1

    .line 288
    invoke-virtual {v9, v13, v10}, Lcom/anagh/openliquid/internal/O;->a([II)V

    .line 289
    .line 290
    .line 291
    :goto_7
    move-object v11, v13

    .line 292
    goto :goto_6

    .line 293
    :cond_a
    const/4 v10, 0x1

    .line 294
    goto :goto_7

    .line 295
    :cond_b
    const/4 v10, 0x1

    .line 296
    iget-boolean v13, v9, Lcom/anagh/openliquid/internal/O;->h:Z

    .line 297
    .line 298
    iget-object v11, v9, Lcom/anagh/openliquid/internal/O;->d:[I

    .line 299
    .line 300
    if-eqz v13, :cond_7

    .line 301
    .line 302
    const/4 v13, 0x0

    .line 303
    invoke-virtual {v9, v11, v13}, Lcom/anagh/openliquid/internal/O;->a([II)V

    .line 304
    .line 305
    .line 306
    :goto_8
    if-eqz v15, :cond_12

    .line 307
    .line 308
    if-eq v15, v10, :cond_10

    .line 309
    .line 310
    if-eq v15, v12, :cond_e

    .line 311
    .line 312
    const/4 v10, 0x3

    .line 313
    if-eq v15, v10, :cond_c

    .line 314
    .line 315
    goto/16 :goto_f

    .line 316
    .line 317
    :cond_c
    iget v10, v6, Lcom/anagh/openliquid/internal/I;->a:I

    .line 318
    .line 319
    :goto_9
    iget v13, v6, Lcom/anagh/openliquid/internal/I;->a:I

    .line 320
    .line 321
    iget v12, v6, Lcom/anagh/openliquid/internal/I;->c:I

    .line 322
    .line 323
    add-int/2addr v13, v12

    .line 324
    if-ge v10, v13, :cond_16

    .line 325
    .line 326
    aget v12, v11, v10

    .line 327
    .line 328
    iget v13, v6, Lcom/anagh/openliquid/internal/I;->b:I

    .line 329
    .line 330
    if-ne v12, v13, :cond_d

    .line 331
    .line 332
    :goto_a
    move-object/from16 p1, v2

    .line 333
    .line 334
    goto :goto_e

    .line 335
    :cond_d
    add-int/lit8 v10, v10, 0x1

    .line 336
    .line 337
    const/4 v12, 0x2

    .line 338
    goto :goto_9

    .line 339
    :cond_e
    iget v10, v6, Lcom/anagh/openliquid/internal/I;->b:I

    .line 340
    .line 341
    :goto_b
    iget v12, v6, Lcom/anagh/openliquid/internal/I;->b:I

    .line 342
    .line 343
    iget v13, v6, Lcom/anagh/openliquid/internal/I;->d:I

    .line 344
    .line 345
    add-int/2addr v12, v13

    .line 346
    if-ge v10, v12, :cond_16

    .line 347
    .line 348
    aget v12, v11, v10

    .line 349
    .line 350
    iget v13, v6, Lcom/anagh/openliquid/internal/I;->a:I

    .line 351
    .line 352
    if-ne v12, v13, :cond_f

    .line 353
    .line 354
    goto :goto_a

    .line 355
    :cond_f
    add-int/lit8 v10, v10, 0x1

    .line 356
    .line 357
    goto :goto_b

    .line 358
    :cond_10
    iget v10, v6, Lcom/anagh/openliquid/internal/I;->a:I

    .line 359
    .line 360
    :goto_c
    iget v12, v6, Lcom/anagh/openliquid/internal/I;->a:I

    .line 361
    .line 362
    iget v13, v6, Lcom/anagh/openliquid/internal/I;->c:I

    .line 363
    .line 364
    add-int/2addr v12, v13

    .line 365
    if-ge v10, v12, :cond_16

    .line 366
    .line 367
    aget v12, v11, v10

    .line 368
    .line 369
    iget v13, v6, Lcom/anagh/openliquid/internal/I;->b:I

    .line 370
    .line 371
    move-object/from16 p1, v2

    .line 372
    .line 373
    iget v2, v6, Lcom/anagh/openliquid/internal/I;->d:I

    .line 374
    .line 375
    add-int/2addr v13, v2

    .line 376
    if-ne v12, v13, :cond_11

    .line 377
    .line 378
    goto :goto_e

    .line 379
    :cond_11
    add-int/lit8 v10, v10, 0x1

    .line 380
    .line 381
    move-object/from16 v2, p1

    .line 382
    .line 383
    goto :goto_c

    .line 384
    :cond_12
    move-object/from16 p1, v2

    .line 385
    .line 386
    iget v2, v6, Lcom/anagh/openliquid/internal/I;->b:I

    .line 387
    .line 388
    :goto_d
    iget v10, v6, Lcom/anagh/openliquid/internal/I;->b:I

    .line 389
    .line 390
    iget v12, v6, Lcom/anagh/openliquid/internal/I;->d:I

    .line 391
    .line 392
    add-int/2addr v10, v12

    .line 393
    if-ge v2, v10, :cond_15

    .line 394
    .line 395
    aget v10, v11, v2

    .line 396
    .line 397
    iget v12, v6, Lcom/anagh/openliquid/internal/I;->a:I

    .line 398
    .line 399
    iget v13, v6, Lcom/anagh/openliquid/internal/I;->c:I

    .line 400
    .line 401
    add-int/2addr v12, v13

    .line 402
    if-ne v10, v12, :cond_14

    .line 403
    .line 404
    :goto_e
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 405
    .line 406
    .line 407
    move-result-object v2

    .line 408
    check-cast v2, Lcom/anagh/openliquid/internal/L;

    .line 409
    .line 410
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/L;->j:Z

    .line 411
    .line 412
    if-nez v2, :cond_13

    .line 413
    .line 414
    const/16 v16, 0x1

    .line 415
    .line 416
    goto :goto_12

    .line 417
    :cond_13
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 418
    .line 419
    .line 420
    iget-object v2, v9, Lcom/anagh/openliquid/internal/O;->a:Ljava/util/ArrayList;

    .line 421
    .line 422
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/O;->c()V

    .line 426
    .line 427
    .line 428
    invoke-virtual {v1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 429
    .line 430
    .line 431
    move-result-object v2

    .line 432
    check-cast v2, Lcom/anagh/openliquid/internal/I;

    .line 433
    .line 434
    move-object v5, v1

    .line 435
    iget v1, v2, Lcom/anagh/openliquid/internal/I;->a:I

    .line 436
    .line 437
    iget v6, v2, Lcom/anagh/openliquid/internal/I;->b:I

    .line 438
    .line 439
    move v10, v3

    .line 440
    iget v3, v2, Lcom/anagh/openliquid/internal/I;->c:I

    .line 441
    .line 442
    iget v2, v2, Lcom/anagh/openliquid/internal/I;->d:I

    .line 443
    .line 444
    move-object v11, v5

    .line 445
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 446
    .line 447
    move v4, v2

    .line 448
    move v2, v6

    .line 449
    const/4 v6, 0x0

    .line 450
    move-object/from16 v12, p1

    .line 451
    .line 452
    move v13, v10

    .line 453
    move-object v10, v11

    .line 454
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 455
    .line 456
    .line 457
    goto :goto_11

    .line 458
    :cond_14
    move-object/from16 v12, p1

    .line 459
    .line 460
    move-object v10, v1

    .line 461
    move v13, v3

    .line 462
    add-int/lit8 v2, v2, 0x1

    .line 463
    .line 464
    move-object/from16 v4, p4

    .line 465
    .line 466
    goto :goto_d

    .line 467
    :cond_15
    move-object/from16 v12, p1

    .line 468
    .line 469
    move-object v10, v1

    .line 470
    goto :goto_10

    .line 471
    :cond_16
    :goto_f
    move-object v10, v1

    .line 472
    move-object v12, v2

    .line 473
    :goto_10
    move v13, v3

    .line 474
    :goto_11
    move-object v1, v10

    .line 475
    move-object v2, v12

    .line 476
    move v3, v13

    .line 477
    move/from16 v4, v17

    .line 478
    .line 479
    const/4 v10, 0x0

    .line 480
    const/4 v11, 0x3

    .line 481
    const/4 v12, 0x2

    .line 482
    const/4 v13, 0x1

    .line 483
    goto/16 :goto_4

    .line 484
    .line 485
    :cond_17
    :goto_12
    add-int/lit8 v14, v14, -0x1

    .line 486
    .line 487
    iget-object v1, v9, Lcom/anagh/openliquid/internal/O;->a:Ljava/util/ArrayList;

    .line 488
    .line 489
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 490
    .line 491
    .line 492
    move-result v2

    .line 493
    const/4 v3, 0x0

    .line 494
    :goto_13
    if-ge v3, v2, :cond_1b

    .line 495
    .line 496
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 497
    .line 498
    .line 499
    move-result-object v4

    .line 500
    add-int/lit8 v3, v3, 0x1

    .line 501
    .line 502
    check-cast v4, Landroid/view/View;

    .line 503
    .line 504
    iget-object v5, v9, Lcom/anagh/openliquid/internal/O;->b:Lcom/anagh/openliquid/internal/K;

    .line 505
    .line 506
    iget-object v5, v5, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 507
    .line 508
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 509
    .line 510
    .line 511
    move-result-object v4

    .line 512
    check-cast v4, Lcom/anagh/openliquid/internal/I;

    .line 513
    .line 514
    if-eqz v15, :cond_1a

    .line 515
    .line 516
    const/4 v5, 0x1

    .line 517
    if-eq v15, v5, :cond_19

    .line 518
    .line 519
    const/4 v6, 0x2

    .line 520
    if-eq v15, v6, :cond_18

    .line 521
    .line 522
    iget v10, v4, Lcom/anagh/openliquid/internal/I;->b:I

    .line 523
    .line 524
    add-int/2addr v10, v5

    .line 525
    iput v10, v4, Lcom/anagh/openliquid/internal/I;->b:I

    .line 526
    .line 527
    goto :goto_13

    .line 528
    :cond_18
    iget v10, v4, Lcom/anagh/openliquid/internal/I;->a:I

    .line 529
    .line 530
    add-int/2addr v10, v5

    .line 531
    iput v10, v4, Lcom/anagh/openliquid/internal/I;->a:I

    .line 532
    .line 533
    goto :goto_13

    .line 534
    :cond_19
    const/4 v6, 0x2

    .line 535
    iget v10, v4, Lcom/anagh/openliquid/internal/I;->b:I

    .line 536
    .line 537
    sub-int/2addr v10, v5

    .line 538
    iput v10, v4, Lcom/anagh/openliquid/internal/I;->b:I

    .line 539
    .line 540
    goto :goto_13

    .line 541
    :cond_1a
    const/4 v5, 0x1

    .line 542
    const/4 v6, 0x2

    .line 543
    iget v10, v4, Lcom/anagh/openliquid/internal/I;->a:I

    .line 544
    .line 545
    sub-int/2addr v10, v5

    .line 546
    iput v10, v4, Lcom/anagh/openliquid/internal/I;->a:I

    .line 547
    .line 548
    goto :goto_13

    .line 549
    :cond_1b
    const/4 v5, 0x1

    .line 550
    const/4 v6, 0x2

    .line 551
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/O;->c()V

    .line 552
    .line 553
    .line 554
    const/4 v10, 0x0

    .line 555
    const/4 v11, 0x3

    .line 556
    const/4 v12, 0x2

    .line 557
    const/4 v13, 0x1

    .line 558
    goto/16 :goto_3

    .line 559
    .line 560
    :cond_1c
    move-object v10, v1

    .line 561
    const/4 v5, 0x1

    .line 562
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/O;->b()Landroid/graphics/Rect;

    .line 563
    .line 564
    .line 565
    move-result-object v1

    .line 566
    if-nez v16, :cond_1d

    .line 567
    .line 568
    iget v2, v1, Landroid/graphics/Rect;->left:I

    .line 569
    .line 570
    if-ltz v2, :cond_1d

    .line 571
    .line 572
    iget v2, v1, Landroid/graphics/Rect;->right:I

    .line 573
    .line 574
    iget v3, v0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 575
    .line 576
    if-gt v2, v3, :cond_1d

    .line 577
    .line 578
    iget v2, v1, Landroid/graphics/Rect;->top:I

    .line 579
    .line 580
    if-ltz v2, :cond_1d

    .line 581
    .line 582
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 583
    .line 584
    iget v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 585
    .line 586
    if-gt v1, v2, :cond_1d

    .line 587
    .line 588
    const/4 v13, 0x1

    .line 589
    goto :goto_15

    .line 590
    :cond_1d
    invoke-virtual {v7}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 591
    .line 592
    .line 593
    move-result-object v1

    .line 594
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 595
    .line 596
    .line 597
    move-result-object v1

    .line 598
    :goto_14
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 599
    .line 600
    .line 601
    move-result v2

    .line 602
    if-eqz v2, :cond_1e

    .line 603
    .line 604
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 605
    .line 606
    .line 607
    move-result-object v2

    .line 608
    check-cast v2, Landroid/view/View;

    .line 609
    .line 610
    invoke-virtual {v7, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 611
    .line 612
    .line 613
    move-result-object v3

    .line 614
    check-cast v3, Lcom/anagh/openliquid/internal/I;

    .line 615
    .line 616
    invoke-virtual {v10, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 617
    .line 618
    .line 619
    move-result-object v2

    .line 620
    check-cast v2, Lcom/anagh/openliquid/internal/I;

    .line 621
    .line 622
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 623
    .line 624
    .line 625
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 626
    .line 627
    .line 628
    iget v4, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 629
    .line 630
    iput v4, v2, Lcom/anagh/openliquid/internal/I;->a:I

    .line 631
    .line 632
    iget v4, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 633
    .line 634
    iput v4, v2, Lcom/anagh/openliquid/internal/I;->b:I

    .line 635
    .line 636
    iget v4, v3, Lcom/anagh/openliquid/internal/I;->c:I

    .line 637
    .line 638
    iput v4, v2, Lcom/anagh/openliquid/internal/I;->c:I

    .line 639
    .line 640
    iget v3, v3, Lcom/anagh/openliquid/internal/I;->d:I

    .line 641
    .line 642
    iput v3, v2, Lcom/anagh/openliquid/internal/I;->d:I

    .line 643
    .line 644
    goto :goto_14

    .line 645
    :cond_1e
    const/4 v13, 0x0

    .line 646
    :goto_15
    iget-object v7, v9, Lcom/anagh/openliquid/internal/O;->a:Ljava/util/ArrayList;

    .line 647
    .line 648
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 649
    .line 650
    .line 651
    move-result v8

    .line 652
    const/4 v1, 0x0

    .line 653
    :goto_16
    if-ge v1, v8, :cond_1f

    .line 654
    .line 655
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 656
    .line 657
    .line 658
    move-result-object v2

    .line 659
    add-int/lit8 v9, v1, 0x1

    .line 660
    .line 661
    check-cast v2, Landroid/view/View;

    .line 662
    .line 663
    invoke-virtual {v10, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v1

    .line 667
    check-cast v1, Lcom/anagh/openliquid/internal/I;

    .line 668
    .line 669
    iget v2, v1, Lcom/anagh/openliquid/internal/I;->a:I

    .line 670
    .line 671
    move v3, v2

    .line 672
    iget v2, v1, Lcom/anagh/openliquid/internal/I;->b:I

    .line 673
    .line 674
    move v4, v3

    .line 675
    iget v3, v1, Lcom/anagh/openliquid/internal/I;->c:I

    .line 676
    .line 677
    iget v1, v1, Lcom/anagh/openliquid/internal/I;->d:I

    .line 678
    .line 679
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 680
    .line 681
    const/4 v6, 0x1

    .line 682
    move/from16 v18, v4

    .line 683
    .line 684
    move v4, v1

    .line 685
    move/from16 v1, v18

    .line 686
    .line 687
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 688
    .line 689
    .line 690
    move-object/from16 v0, p0

    .line 691
    .line 692
    move v1, v9

    .line 693
    goto :goto_16

    .line 694
    :cond_1f
    return v13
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

.method public final E(IIII[I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 10
    .line 11
    mul-int p1, p1, v2

    .line 12
    .line 13
    add-int/2addr p1, v0

    .line 14
    mul-int p3, p3, v2

    .line 15
    .line 16
    div-int/lit8 p3, p3, 0x2

    .line 17
    .line 18
    add-int/2addr p3, p1

    .line 19
    const/4 p1, 0x0

    .line 20
    aput p3, p5, p1

    .line 21
    .line 22
    iget p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 23
    .line 24
    mul-int p2, p2, p1

    .line 25
    .line 26
    add-int/2addr p2, v1

    .line 27
    mul-int p4, p4, p1

    .line 28
    .line 29
    div-int/lit8 p4, p4, 0x2

    .line 30
    .line 31
    add-int/2addr p4, p2

    .line 32
    div-int/lit8 p1, p1, 0x4

    .line 33
    .line 34
    sub-int/2addr p4, p1

    .line 35
    const/4 p1, 0x1

    .line 36
    aput p4, p5, p1

    .line 37
    .line 38
    return-void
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

.method public final F(IIIILandroid/graphics/Rect;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 10
    .line 11
    mul-int p1, p1, v2

    .line 12
    .line 13
    add-int/2addr p1, v0

    .line 14
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 15
    .line 16
    mul-int p2, p2, v0

    .line 17
    .line 18
    add-int/2addr p2, v1

    .line 19
    mul-int p3, p3, v2

    .line 20
    .line 21
    add-int/2addr p3, p1

    .line 22
    mul-int p4, p4, v0

    .line 23
    .line 24
    add-int/2addr p4, p2

    .line 25
    invoke-virtual {p5, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final G()V
    .locals 12

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->i()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->J:Z

    .line 5
    .line 6
    if-eqz v0, :cond_3

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v1, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v5

    .line 22
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    check-cast v4, Lcom/anagh/openliquid/internal/L;

    .line 27
    .line 28
    iget v6, v4, Lcom/anagh/openliquid/internal/L;->c:I

    .line 29
    .line 30
    move v7, v6

    .line 31
    iget v6, v4, Lcom/anagh/openliquid/internal/L;->a:I

    .line 32
    .line 33
    if-ne v7, v6, :cond_1

    .line 34
    .line 35
    iget v7, v4, Lcom/anagh/openliquid/internal/L;->d:I

    .line 36
    .line 37
    iget v8, v4, Lcom/anagh/openliquid/internal/L;->b:I

    .line 38
    .line 39
    if-eq v7, v8, :cond_0

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    move-object v4, p0

    .line 43
    goto :goto_2

    .line 44
    :cond_1
    :goto_1
    iput v6, v4, Lcom/anagh/openliquid/internal/L;->c:I

    .line 45
    .line 46
    iget v7, v4, Lcom/anagh/openliquid/internal/L;->b:I

    .line 47
    .line 48
    iput v7, v4, Lcom/anagh/openliquid/internal/L;->d:I

    .line 49
    .line 50
    const/4 v10, 0x0

    .line 51
    const/4 v11, 0x0

    .line 52
    const/16 v8, 0x96

    .line 53
    .line 54
    const/4 v9, 0x0

    .line 55
    move-object v4, p0

    .line 56
    invoke-virtual/range {v4 .. v11}, Lcom/anagh/openliquid/internal/CellLayout;->c(Landroid/view/View;IIIIZZ)Z

    .line 57
    .line 58
    .line 59
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    move-object v4, p0

    .line 63
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/CellLayout;->setItemPlacementDirty(Z)V

    .line 64
    .line 65
    .line 66
    return-void

    .line 67
    :cond_3
    move-object v4, p0

    .line 68
    return-void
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

.method public final H(II)V
    .locals 4

    .line 1
    iput p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 2
    .line 3
    iput p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 4
    .line 5
    const/4 v0, 0x2

    .line 6
    new-array v1, v0, [I

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    aput p2, v1, v2

    .line 10
    .line 11
    const/4 p2, 0x0

    .line 12
    aput p1, v1, p2

    .line 13
    .line 14
    sget-object p1, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 15
    .line 16
    invoke-static {p1, v1}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, [[Z

    .line 21
    .line 22
    iput-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 23
    .line 24
    iget v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 25
    .line 26
    iget v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 27
    .line 28
    new-array v0, v0, [I

    .line 29
    .line 30
    aput v3, v0, v2

    .line 31
    .line 32
    aput v1, v0, p2

    .line 33
    .line 34
    invoke-static {p1, v0}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, [[Z

    .line 39
    .line 40
    iput-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 41
    .line 42
    iget-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->c0:Ljava/util/Stack;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/util/AbstractCollection;->clear()V

    .line 45
    .line 46
    .line 47
    iget p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 48
    .line 49
    iget p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 50
    .line 51
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 52
    .line 53
    iget v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 54
    .line 55
    iget-object v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 56
    .line 57
    invoke-virtual {v2, p1, p2, v0, v1}, Lcom/anagh/openliquid/internal/V2;->o(IIII)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 61
    .line 62
    .line 63
    return-void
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

.method public final I(Lcom/anagh/openliquid/internal/M0;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->A:Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget v0, p1, Lcom/anagh/openliquid/internal/M0;->a:I

    .line 20
    .line 21
    iget p1, p1, Lcom/anagh/openliquid/internal/M0;->b:I

    .line 22
    .line 23
    iget-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 24
    .line 25
    invoke-virtual {v1, v0, p1}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    if-eqz p1, :cond_0

    .line 30
    .line 31
    invoke-virtual {p1}, Landroid/view/View;->clearAnimation()V

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final a(Landroid/view/View;IILcom/anagh/openliquid/internal/L;Z)Z
    .locals 6

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_f

    .line 9
    .line 10
    :try_start_0
    instance-of v1, p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 11
    .line 12
    const/4 v2, 0x1

    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    move-object v1, p1

    .line 16
    check-cast v1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 17
    .line 18
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->N:Z

    .line 19
    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->O:Z

    .line 23
    .line 24
    if-eqz v3, :cond_0

    .line 25
    .line 26
    const/4 v3, 0x1

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x0

    .line 29
    :goto_0
    invoke-virtual {v1, v3}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTextVisibility(Z)V

    .line 30
    .line 31
    .line 32
    goto :goto_2

    .line 33
    :cond_1
    instance-of v1, p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 34
    .line 35
    if-eqz v1, :cond_3

    .line 36
    .line 37
    move-object v1, p1

    .line 38
    check-cast v1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 39
    .line 40
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->N:Z

    .line 41
    .line 42
    if-nez v3, :cond_2

    .line 43
    .line 44
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->O:Z

    .line 45
    .line 46
    if-eqz v3, :cond_2

    .line 47
    .line 48
    const/4 v3, 0x1

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    const/4 v3, 0x0

    .line 51
    :goto_1
    invoke-virtual {v1, v3}, Lcom/anagh/openliquid/internal/FolderIcon;->setTextVisible(Z)V

    .line 52
    .line 53
    .line 54
    :cond_3
    :goto_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->getChildrenScale()F

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    invoke-virtual {p1, v1}, Landroid/view/View;->setScaleX(F)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->getChildrenScale()F

    .line 62
    .line 63
    .line 64
    move-result v1

    .line 65
    invoke-virtual {p1, v1}, Landroid/view/View;->setScaleY(F)V

    .line 66
    .line 67
    .line 68
    iget v1, p4, Lcom/anagh/openliquid/internal/L;->a:I

    .line 69
    .line 70
    if-ltz v1, :cond_f

    .line 71
    .line 72
    iget v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 73
    .line 74
    add-int/lit8 v4, v3, -0x1

    .line 75
    .line 76
    if-gt v1, v4, :cond_f

    .line 77
    .line 78
    iget v1, p4, Lcom/anagh/openliquid/internal/L;->b:I

    .line 79
    .line 80
    if-ltz v1, :cond_f

    .line 81
    .line 82
    iget v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 83
    .line 84
    add-int/lit8 v5, v4, -0x1

    .line 85
    .line 86
    if-gt v1, v5, :cond_f

    .line 87
    .line 88
    iget v1, p4, Lcom/anagh/openliquid/internal/L;->f:I

    .line 89
    .line 90
    if-gez v1, :cond_4

    .line 91
    .line 92
    iput v3, p4, Lcom/anagh/openliquid/internal/L;->f:I

    .line 93
    .line 94
    :cond_4
    iget v1, p4, Lcom/anagh/openliquid/internal/L;->g:I

    .line 95
    .line 96
    if-gez v1, :cond_5

    .line 97
    .line 98
    iput v4, p4, Lcom/anagh/openliquid/internal/L;->g:I

    .line 99
    .line 100
    :cond_5
    invoke-virtual {p1, p3}, Landroid/view/View;->setId(I)V

    .line 101
    .line 102
    .line 103
    instance-of p3, p1, Lcom/anagh/openliquid/internal/a2;

    .line 104
    .line 105
    if-eqz p3, :cond_a

    .line 106
    .line 107
    move-object p3, p1

    .line 108
    check-cast p3, Lcom/anagh/openliquid/internal/a2;

    .line 109
    .line 110
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/a2;->getLauncherAppWidgetProviderInfo()Lcom/anagh/openliquid/internal/c2;

    .line 111
    .line 112
    .line 113
    move-result-object p3

    .line 114
    if-eqz p3, :cond_6

    .line 115
    .line 116
    move-object p3, p1

    .line 117
    check-cast p3, Lcom/anagh/openliquid/internal/a2;

    .line 118
    .line 119
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/a2;->getLauncherAppWidgetProviderInfo()Lcom/anagh/openliquid/internal/c2;

    .line 120
    .line 121
    .line 122
    move-result-object p3

    .line 123
    iget p3, p3, Lcom/anagh/openliquid/internal/c2;->l:I

    .line 124
    .line 125
    if-le p3, v2, :cond_6

    .line 126
    .line 127
    move-object p3, p1

    .line 128
    check-cast p3, Lcom/anagh/openliquid/internal/a2;

    .line 129
    .line 130
    invoke-virtual {p3}, Lcom/anagh/openliquid/internal/a2;->getLauncherAppWidgetProviderInfo()Lcom/anagh/openliquid/internal/c2;

    .line 131
    .line 132
    .line 133
    move-result-object p3

    .line 134
    iget p3, p3, Lcom/anagh/openliquid/internal/c2;->m:I

    .line 135
    .line 136
    if-le p3, v2, :cond_6

    .line 137
    .line 138
    const p3, 0x3f28f5c3    # 0.66f

    .line 139
    .line 140
    .line 141
    goto :goto_3

    .line 142
    :cond_6
    const/high16 p3, 0x3f800000    # 1.0f

    .line 143
    .line 144
    :goto_3
    iget v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 145
    .line 146
    iget-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->b0:Lcom/anagh/openliquid/internal/b0;

    .line 147
    .line 148
    if-lez v1, :cond_7

    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_7
    :try_start_1
    iget v1, v3, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 152
    .line 153
    :goto_4
    iget v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 154
    .line 155
    if-lez v4, :cond_8

    .line 156
    .line 157
    goto :goto_5

    .line 158
    :cond_8
    iget v4, v3, Lcom/anagh/openliquid/internal/b0;->K:I

    .line 159
    .line 160
    :goto_5
    iget v5, v3, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 161
    .line 162
    int-to-float v5, v5

    .line 163
    mul-float v5, v5, p3

    .line 164
    .line 165
    float-to-int p3, v5

    .line 166
    if-lez v4, :cond_9

    .line 167
    .line 168
    div-int/lit8 v4, v4, 0x4

    .line 169
    .line 170
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 171
    .line 172
    .line 173
    move-result v4

    .line 174
    goto :goto_6

    .line 175
    :cond_9
    move v4, p3

    .line 176
    :goto_6
    invoke-static {p3, v4}, Ljava/lang/Math;->min(II)I

    .line 177
    .line 178
    .line 179
    move-result p3

    .line 180
    iput p3, p4, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 181
    .line 182
    iput p3, p4, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 183
    .line 184
    iget p3, v3, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 185
    .line 186
    sub-int/2addr v1, p3

    .line 187
    iget p3, v3, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 188
    .line 189
    sub-int/2addr v1, p3

    .line 190
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 191
    .line 192
    .line 193
    move-result p3

    .line 194
    iput p3, p4, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 195
    .line 196
    iput v0, p4, Landroid/view/ViewGroup$MarginLayoutParams;->bottomMargin:I

    .line 197
    .line 198
    :cond_a
    iget-object p3, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 199
    .line 200
    invoke-virtual {p3, p1, p2, p4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 201
    .line 202
    .line 203
    instance-of p2, p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 204
    .line 205
    if-nez p2, :cond_c

    .line 206
    .line 207
    instance-of p2, p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 208
    .line 209
    if-eqz p2, :cond_d

    .line 210
    .line 211
    move-object p2, p1

    .line 212
    check-cast p2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 213
    .line 214
    iget-object p2, p2, Lcom/anagh/openliquid/internal/BubbleTextView;->g1:Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 215
    .line 216
    if-eqz p2, :cond_b

    .line 217
    .line 218
    iget-boolean p2, p2, Lcom/anagh/openliquid/internal/util/CustomIconView;->o:Z

    .line 219
    .line 220
    if-eqz p2, :cond_b

    .line 221
    .line 222
    const/4 p2, 0x1

    .line 223
    goto :goto_7

    .line 224
    :cond_b
    const/4 p2, 0x0

    .line 225
    :goto_7
    if-eqz p2, :cond_d

    .line 226
    .line 227
    :cond_c
    const/4 p2, -0x1

    .line 228
    iput p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->d0:I

    .line 229
    .line 230
    :cond_d
    if-eqz p5, :cond_e

    .line 231
    .line 232
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/CellLayout;->w(Landroid/view/View;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 233
    .line 234
    .line 235
    :cond_e
    return v2

    .line 236
    :catchall_0
    new-instance p1, LD3/j;

    .line 237
    .line 238
    const/4 p2, 0x1

    .line 239
    invoke-direct {p1, p2}, LD3/j;-><init>(I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 243
    .line 244
    .line 245
    :cond_f
    return v0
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

.method public final b(Landroid/view/View;IIII)Z
    .locals 14

    .line 1
    move-object v6, p1

    .line 2
    move/from16 v0, p2

    .line 3
    .line 4
    move/from16 v1, p3

    .line 5
    .line 6
    const/4 v8, 0x1

    .line 7
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 15
    .line 16
    invoke-virtual {v2, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 17
    .line 18
    .line 19
    move-result v4

    .line 20
    const/4 v5, -0x1

    .line 21
    const/4 v7, 0x0

    .line 22
    if-eq v4, v5, :cond_2

    .line 23
    .line 24
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/anagh/openliquid/internal/L;

    .line 29
    .line 30
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    check-cast v5, Lcom/anagh/openliquid/internal/i1;

    .line 35
    .line 36
    iget-object v9, p0, Lcom/anagh/openliquid/internal/CellLayout;->H:Ljava/util/HashMap;

    .line 37
    .line 38
    invoke-virtual {v9, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v10

    .line 42
    if-eqz v10, :cond_0

    .line 43
    .line 44
    invoke-virtual {v9, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object v10

    .line 48
    check-cast v10, Landroid/animation/Animator;

    .line 49
    .line 50
    invoke-virtual {v10}, Landroid/animation/Animator;->cancel()V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v9, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    :cond_0
    iget v10, v4, Lcom/anagh/openliquid/internal/L;->k:I

    .line 57
    .line 58
    iget v11, v4, Lcom/anagh/openliquid/internal/L;->l:I

    .line 59
    .line 60
    iget v12, v4, Lcom/anagh/openliquid/internal/L;->a:I

    .line 61
    .line 62
    aget-object v12, v3, v12

    .line 63
    .line 64
    iget v13, v4, Lcom/anagh/openliquid/internal/L;->b:I

    .line 65
    .line 66
    aput-boolean v7, v12, v13

    .line 67
    .line 68
    aget-object v3, v3, v0

    .line 69
    .line 70
    aput-boolean v8, v3, v1

    .line 71
    .line 72
    iput-boolean v8, v4, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 73
    .line 74
    iput-boolean v7, v4, Lcom/anagh/openliquid/internal/L;->e:Z

    .line 75
    .line 76
    iput v0, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 77
    .line 78
    iput v0, v4, Lcom/anagh/openliquid/internal/L;->a:I

    .line 79
    .line 80
    iput v1, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 81
    .line 82
    iput v1, v4, Lcom/anagh/openliquid/internal/L;->b:I

    .line 83
    .line 84
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/V2;->setupLp(Lcom/anagh/openliquid/internal/L;)V

    .line 85
    .line 86
    .line 87
    iput-boolean v7, v4, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 88
    .line 89
    iget v3, v4, Lcom/anagh/openliquid/internal/L;->k:I

    .line 90
    .line 91
    iget v5, v4, Lcom/anagh/openliquid/internal/L;->l:I

    .line 92
    .line 93
    iput v10, v4, Lcom/anagh/openliquid/internal/L;->k:I

    .line 94
    .line 95
    iput v11, v4, Lcom/anagh/openliquid/internal/L;->l:I

    .line 96
    .line 97
    if-ne v10, v3, :cond_1

    .line 98
    .line 99
    if-ne v11, v5, :cond_1

    .line 100
    .line 101
    iput-boolean v8, v4, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 102
    .line 103
    return v8

    .line 104
    :cond_1
    const/4 v0, 0x2

    .line 105
    new-array v0, v0, [F

    .line 106
    .line 107
    fill-array-data v0, :array_0

    .line 108
    .line 109
    .line 110
    invoke-static {v0}, Lcom/anagh/openliquid/internal/S1;->b([F)Landroid/animation/ValueAnimator;

    .line 111
    .line 112
    .line 113
    move-result-object v12

    .line 114
    move/from16 v0, p4

    .line 115
    .line 116
    int-to-long v0, v0

    .line 117
    invoke-virtual {v12, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 118
    .line 119
    .line 120
    invoke-virtual {v9, v4, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    new-instance v0, Lcom/anagh/openliquid/internal/G;

    .line 124
    .line 125
    const/4 v7, 0x1

    .line 126
    move-object v1, v4

    .line 127
    move v2, v10

    .line 128
    move v4, v11

    .line 129
    invoke-direct/range {v0 .. v7}, Lcom/anagh/openliquid/internal/G;-><init>(Lcom/anagh/openliquid/internal/L;IIIILandroid/view/View;I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v12, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 133
    .line 134
    .line 135
    new-instance v0, Lcom/anagh/openliquid/internal/H;

    .line 136
    .line 137
    invoke-direct {v0, p0, v1, p1, v8}, Lcom/anagh/openliquid/internal/H;-><init>(Lcom/anagh/openliquid/internal/CellLayout;Lcom/anagh/openliquid/internal/L;Landroid/view/View;I)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v12, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 141
    .line 142
    .line 143
    move/from16 v0, p5

    .line 144
    .line 145
    int-to-long v0, v0

    .line 146
    invoke-virtual {v12, v0, v1}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v12}, Landroid/animation/ValueAnimator;->start()V

    .line 150
    .line 151
    .line 152
    return v8

    .line 153
    :cond_2
    return v7

    .line 154
    nop

    .line 155
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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

.method public final c(Landroid/view/View;IIIIZZ)Z
    .locals 14

    .line 1
    move-object v6, p1

    .line 2
    move/from16 v0, p2

    .line 3
    .line 4
    move/from16 v1, p3

    .line 5
    .line 6
    const/4 v8, 0x0

    .line 7
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    iget-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 15
    .line 16
    if-nez p6, :cond_0

    .line 17
    .line 18
    iget-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 19
    .line 20
    :cond_0
    invoke-virtual {v2, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    const/4 v5, -0x1

    .line 25
    if-eq v4, v5, :cond_5

    .line 26
    .line 27
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    check-cast v4, Lcom/anagh/openliquid/internal/L;

    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Lcom/anagh/openliquid/internal/i1;

    .line 38
    .line 39
    iget-object v7, p0, Lcom/anagh/openliquid/internal/CellLayout;->H:Ljava/util/HashMap;

    .line 40
    .line 41
    invoke-virtual {v7, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result v9

    .line 45
    if-eqz v9, :cond_1

    .line 46
    .line 47
    invoke-virtual {v7, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v9

    .line 51
    check-cast v9, Landroid/animation/Animator;

    .line 52
    .line 53
    invoke-virtual {v9}, Landroid/animation/Animator;->cancel()V

    .line 54
    .line 55
    .line 56
    invoke-virtual {v7, v4}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    :cond_1
    iget v9, v4, Lcom/anagh/openliquid/internal/L;->k:I

    .line 60
    .line 61
    iget v10, v4, Lcom/anagh/openliquid/internal/L;->l:I

    .line 62
    .line 63
    const/4 v11, 0x1

    .line 64
    if-eqz p7, :cond_2

    .line 65
    .line 66
    iget v12, v4, Lcom/anagh/openliquid/internal/L;->a:I

    .line 67
    .line 68
    aget-object v12, v3, v12

    .line 69
    .line 70
    iget v13, v4, Lcom/anagh/openliquid/internal/L;->b:I

    .line 71
    .line 72
    aput-boolean v8, v12, v13

    .line 73
    .line 74
    aget-object v3, v3, v0

    .line 75
    .line 76
    aput-boolean v11, v3, v1

    .line 77
    .line 78
    :cond_2
    iput-boolean v11, v4, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 79
    .line 80
    if-eqz p6, :cond_3

    .line 81
    .line 82
    iput v0, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 83
    .line 84
    iput v0, v4, Lcom/anagh/openliquid/internal/L;->a:I

    .line 85
    .line 86
    iput v1, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 87
    .line 88
    iput v1, v4, Lcom/anagh/openliquid/internal/L;->b:I

    .line 89
    .line 90
    goto :goto_0

    .line 91
    :cond_3
    iput v0, v4, Lcom/anagh/openliquid/internal/L;->c:I

    .line 92
    .line 93
    iput v1, v4, Lcom/anagh/openliquid/internal/L;->d:I

    .line 94
    .line 95
    :goto_0
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/V2;->setupLp(Lcom/anagh/openliquid/internal/L;)V

    .line 96
    .line 97
    .line 98
    iput-boolean v8, v4, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 99
    .line 100
    iget v3, v4, Lcom/anagh/openliquid/internal/L;->k:I

    .line 101
    .line 102
    iget v5, v4, Lcom/anagh/openliquid/internal/L;->l:I

    .line 103
    .line 104
    iput v9, v4, Lcom/anagh/openliquid/internal/L;->k:I

    .line 105
    .line 106
    iput v10, v4, Lcom/anagh/openliquid/internal/L;->l:I

    .line 107
    .line 108
    if-ne v9, v3, :cond_4

    .line 109
    .line 110
    if-ne v10, v5, :cond_4

    .line 111
    .line 112
    iput-boolean v11, v4, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 113
    .line 114
    return v11

    .line 115
    :cond_4
    const/4 v0, 0x2

    .line 116
    new-array v0, v0, [F

    .line 117
    .line 118
    fill-array-data v0, :array_0

    .line 119
    .line 120
    .line 121
    invoke-static {v0}, Lcom/anagh/openliquid/internal/S1;->b([F)Landroid/animation/ValueAnimator;

    .line 122
    .line 123
    .line 124
    move-result-object v12

    .line 125
    move/from16 v0, p4

    .line 126
    .line 127
    int-to-long v0, v0

    .line 128
    invoke-virtual {v12, v0, v1}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 129
    .line 130
    .line 131
    invoke-virtual {v7, v4, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    new-instance v0, Lcom/anagh/openliquid/internal/G;

    .line 135
    .line 136
    const/4 v7, 0x0

    .line 137
    move-object v1, v4

    .line 138
    move v2, v9

    .line 139
    move v4, v10

    .line 140
    invoke-direct/range {v0 .. v7}, Lcom/anagh/openliquid/internal/G;-><init>(Lcom/anagh/openliquid/internal/L;IIIILandroid/view/View;I)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {v12, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 144
    .line 145
    .line 146
    new-instance v0, Lcom/anagh/openliquid/internal/H;

    .line 147
    .line 148
    invoke-direct {v0, p0, v1, p1, v8}, Lcom/anagh/openliquid/internal/H;-><init>(Lcom/anagh/openliquid/internal/CellLayout;Lcom/anagh/openliquid/internal/L;Landroid/view/View;I)V

    .line 149
    .line 150
    .line 151
    invoke-virtual {v12, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 152
    .line 153
    .line 154
    move/from16 v0, p5

    .line 155
    .line 156
    int-to-long v0, v0

    .line 157
    invoke-virtual {v12, v0, v1}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {v12}, Landroid/animation/ValueAnimator;->start()V

    .line 161
    .line 162
    .line 163
    return v11

    .line 164
    :cond_5
    return v8

    .line 165
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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

.method public final cancelLongPress()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->cancelLongPress()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroid/view/View;->cancelLongPress()V

    .line 16
    .line 17
    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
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

.method public final checkLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    instance-of p1, p1, Lcom/anagh/openliquid/internal/L;

    .line 5
    .line 6
    return p1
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

.method public final d(Lcom/anagh/openliquid/internal/K;Landroid/view/View;Z)V
    .locals 15

    .line 1
    move-object/from16 v8, p1

    .line 2
    .line 3
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    iget-object v9, p0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    iget v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 14
    .line 15
    if-ge v2, v3, :cond_1

    .line 16
    .line 17
    const/4 v3, 0x0

    .line 18
    :goto_1
    iget v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 19
    .line 20
    if-ge v3, v4, :cond_0

    .line 21
    .line 22
    aget-object v4, v9, v2

    .line 23
    .line 24
    aput-boolean v1, v4, v3

    .line 25
    .line 26
    add-int/lit8 v3, v3, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v10, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 33
    .line 34
    invoke-virtual {v10}, Landroid/view/ViewGroup;->getChildCount()I

    .line 35
    .line 36
    .line 37
    move-result v11

    .line 38
    const/4 v12, 0x0

    .line 39
    :goto_2
    if-ge v12, v11, :cond_4

    .line 40
    .line 41
    invoke-virtual {v10, v12}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    move-object/from16 v13, p2

    .line 46
    .line 47
    if-ne v1, v13, :cond_3

    .line 48
    .line 49
    :cond_2
    move-object v5, v9

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    iget-object v2, v8, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 52
    .line 53
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v2

    .line 57
    move-object v14, v2

    .line 58
    check-cast v14, Lcom/anagh/openliquid/internal/I;

    .line 59
    .line 60
    if-eqz v14, :cond_2

    .line 61
    .line 62
    iget v2, v14, Lcom/anagh/openliquid/internal/I;->a:I

    .line 63
    .line 64
    iget v3, v14, Lcom/anagh/openliquid/internal/I;->b:I

    .line 65
    .line 66
    const/16 v4, 0x96

    .line 67
    .line 68
    const/4 v5, 0x0

    .line 69
    const/4 v6, 0x0

    .line 70
    const/4 v7, 0x0

    .line 71
    move-object v0, p0

    .line 72
    invoke-virtual/range {v0 .. v7}, Lcom/anagh/openliquid/internal/CellLayout;->c(Landroid/view/View;IIIIZZ)Z

    .line 73
    .line 74
    .line 75
    iget v1, v14, Lcom/anagh/openliquid/internal/I;->a:I

    .line 76
    .line 77
    iget v2, v14, Lcom/anagh/openliquid/internal/I;->b:I

    .line 78
    .line 79
    iget v3, v14, Lcom/anagh/openliquid/internal/I;->c:I

    .line 80
    .line 81
    iget v4, v14, Lcom/anagh/openliquid/internal/I;->d:I

    .line 82
    .line 83
    const/4 v6, 0x1

    .line 84
    move-object v5, v9

    .line 85
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 86
    .line 87
    .line 88
    :goto_3
    add-int/lit8 v12, v12, 0x1

    .line 89
    .line 90
    move-object v9, v5

    .line 91
    goto :goto_2

    .line 92
    :cond_4
    move-object v5, v9

    .line 93
    if-eqz p3, :cond_5

    .line 94
    .line 95
    iget v1, v8, Lcom/anagh/openliquid/internal/K;->f:I

    .line 96
    .line 97
    iget v2, v8, Lcom/anagh/openliquid/internal/K;->g:I

    .line 98
    .line 99
    iget v3, v8, Lcom/anagh/openliquid/internal/K;->h:I

    .line 100
    .line 101
    iget v4, v8, Lcom/anagh/openliquid/internal/K;->i:I

    .line 102
    .line 103
    const/4 v6, 0x1

    .line 104
    move-object v0, p0

    .line 105
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 106
    .line 107
    .line 108
    :cond_5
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
.end method

.method public final dispatchHoverEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->a0:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->W:Lg3/a;

    .line 9
    .line 10
    invoke-virtual {v0, p1}, LV/b;->v(Landroid/view/MotionEvent;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchHoverEvent(Landroid/view/MotionEvent;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_2

    .line 21
    .line 22
    :cond_1
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_2
    const/4 p1, 0x0

    .line 25
    return p1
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

.method public final dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    :try_start_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->t:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    const v0, 0x7f0a00ed

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    check-cast p1, Landroid/os/Parcelable;

    .line 19
    .line 20
    instance-of v0, p1, Lw3/Z;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    check-cast p1, Lw3/Z;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance p1, Lw3/Z;

    .line 28
    .line 29
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 33
    .line 34
    .line 35
    :catchall_0
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final dispatchSaveInstanceState(Landroid/util/SparseArray;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->t:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    const v0, 0x7f0a00ed

    .line 12
    .line 13
    .line 14
    invoke-virtual {p1, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    check-cast v1, Landroid/os/Parcelable;

    .line 19
    .line 20
    instance-of v2, v1, Lw3/Z;

    .line 21
    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    check-cast v1, Lw3/Z;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    new-instance v1, Lw3/Z;

    .line 28
    .line 29
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-super {p0, v1}, Landroid/view/ViewGroup;->dispatchSaveInstanceState(Landroid/util/SparseArray;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :cond_1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchSaveInstanceState(Landroid/util/SparseArray;)V

    .line 40
    .line 41
    .line 42
    return-void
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
.end method

.method public final e(Lcom/anagh/openliquid/internal/g1;Z)V
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    if-eqz v2, :cond_18

    .line 13
    .line 14
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 15
    .line 16
    .line 17
    new-instance v6, Ljava/util/HashMap;

    .line 18
    .line 19
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    new-instance v7, Ljava/util/HashMap;

    .line 23
    .line 24
    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 25
    .line 26
    .line 27
    iget v2, v1, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 28
    .line 29
    const/4 v3, 0x2

    .line 30
    new-array v3, v3, [I

    .line 31
    .line 32
    iget v8, v1, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 33
    .line 34
    const/4 v4, 0x1

    .line 35
    aput v8, v3, v4

    .line 36
    .line 37
    const/4 v9, 0x0

    .line 38
    aput v2, v3, v9

    .line 39
    .line 40
    sget-object v2, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 41
    .line 42
    invoke-static {v2, v3}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, [[I

    .line 47
    .line 48
    const/4 v3, 0x0

    .line 49
    const/4 v5, 0x0

    .line 50
    const/4 v10, 0x0

    .line 51
    :goto_0
    iget v11, v1, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 52
    .line 53
    iget-object v12, v0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 54
    .line 55
    if-ge v3, v11, :cond_3

    .line 56
    .line 57
    const/4 v11, 0x0

    .line 58
    :goto_1
    if-ge v11, v8, :cond_2

    .line 59
    .line 60
    invoke-virtual {v12, v11, v3}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v13

    .line 64
    if-eqz v13, :cond_1

    .line 65
    .line 66
    aget-object v14, v2, v3

    .line 67
    .line 68
    aput v4, v14, v11

    .line 69
    .line 70
    invoke-virtual {v13}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v14

    .line 74
    instance-of v14, v14, Lcom/anagh/openliquid/internal/i1;

    .line 75
    .line 76
    if-eqz v14, :cond_1

    .line 77
    .line 78
    instance-of v14, v13, Lcom/anagh/openliquid/internal/a2;

    .line 79
    .line 80
    if-eqz v14, :cond_0

    .line 81
    .line 82
    invoke-virtual {v7, v13}, Ljava/util/HashMap;->containsValue(Ljava/lang/Object;)Z

    .line 83
    .line 84
    .line 85
    move-result v14

    .line 86
    if-nez v14, :cond_1

    .line 87
    .line 88
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 89
    .line 90
    .line 91
    move-result-object v14

    .line 92
    invoke-virtual {v7, v14, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    add-int/lit8 v10, v10, 0x1

    .line 96
    .line 97
    goto :goto_2

    .line 98
    :cond_0
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 99
    .line 100
    .line 101
    move-result-object v14

    .line 102
    invoke-virtual {v6, v14, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    add-int/lit8 v5, v5, 0x1

    .line 106
    .line 107
    :cond_1
    :goto_2
    add-int/lit8 v11, v11, 0x1

    .line 108
    .line 109
    goto :goto_1

    .line 110
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_3
    const/high16 v1, 0x41f00000    # 30.0f

    .line 114
    .line 115
    const/4 v2, 0x0

    .line 116
    const/4 v3, 0x0

    .line 117
    const/4 v4, 0x0

    .line 118
    :goto_3
    const/16 v10, -0x64

    .line 119
    .line 120
    iget-object v13, v0, Lcom/anagh/openliquid/internal/CellLayout;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 121
    .line 122
    if-ge v3, v11, :cond_d

    .line 123
    .line 124
    move/from16 v16, v1

    .line 125
    .line 126
    move v1, v2

    .line 127
    move v5, v4

    .line 128
    const/4 v2, 0x0

    .line 129
    :goto_4
    if-ge v2, v8, :cond_c

    .line 130
    .line 131
    invoke-virtual {v6}, Ljava/util/HashMap;->size()I

    .line 132
    .line 133
    .line 134
    move-result v4

    .line 135
    if-ge v1, v4, :cond_b

    .line 136
    .line 137
    invoke-virtual {v12, v2, v3}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 138
    .line 139
    .line 140
    move-result-object v4

    .line 141
    if-nez v4, :cond_a

    .line 142
    .line 143
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 144
    .line 145
    .line 146
    move-result-object v4

    .line 147
    invoke-virtual {v6, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    check-cast v4, Landroid/view/View;

    .line 152
    .line 153
    invoke-virtual {v4}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v9

    .line 157
    const p1, 0x3f666666    # 0.9f

    .line 158
    .line 159
    .line 160
    instance-of v14, v9, Lcom/anagh/openliquid/internal/i1;

    .line 161
    .line 162
    if-eqz v14, :cond_4

    .line 163
    .line 164
    check-cast v9, Lcom/anagh/openliquid/internal/i1;

    .line 165
    .line 166
    iget v14, v9, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 167
    .line 168
    if-ne v2, v14, :cond_6

    .line 169
    .line 170
    iget v14, v9, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 171
    .line 172
    if-eq v3, v14, :cond_4

    .line 173
    .line 174
    goto :goto_5

    .line 175
    :cond_4
    move v14, v1

    .line 176
    :cond_5
    move/from16 v27, v2

    .line 177
    .line 178
    goto :goto_7

    .line 179
    :cond_6
    :goto_5
    move v14, v1

    .line 180
    move-object v1, v4

    .line 181
    if-eqz p2, :cond_7

    .line 182
    .line 183
    const/16 v4, 0x96

    .line 184
    .line 185
    goto :goto_6

    .line 186
    :cond_7
    const/4 v4, 0x0

    .line 187
    :goto_6
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->b(Landroid/view/View;IIII)Z

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    if-eqz v1, :cond_5

    .line 192
    .line 193
    if-eqz p2, :cond_8

    .line 194
    .line 195
    int-to-float v1, v5

    .line 196
    add-float v1, v1, v16

    .line 197
    .line 198
    float-to-int v5, v1

    .line 199
    mul-float v16, v16, p1

    .line 200
    .line 201
    :cond_8
    invoke-virtual {v13}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 202
    .line 203
    .line 204
    move-result-object v1

    .line 205
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/Workspace;->R0(Lcom/anagh/openliquid/internal/CellLayout;)J

    .line 206
    .line 207
    .line 208
    move-result-wide v21

    .line 209
    move/from16 v27, v2

    .line 210
    .line 211
    int-to-long v1, v10

    .line 212
    iget v4, v9, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 213
    .line 214
    iget v15, v9, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 215
    .line 216
    iget v10, v9, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 217
    .line 218
    move-wide/from16 v19, v1

    .line 219
    .line 220
    iget v1, v9, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 221
    .line 222
    iget-object v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 223
    .line 224
    move/from16 v26, v1

    .line 225
    .line 226
    move-object/from16 v17, v2

    .line 227
    .line 228
    move/from16 v23, v4

    .line 229
    .line 230
    move-object/from16 v18, v9

    .line 231
    .line 232
    move/from16 v25, v10

    .line 233
    .line 234
    move/from16 v24, v15

    .line 235
    .line 236
    invoke-static/range {v17 .. v26}, Lcom/anagh/openliquid/internal/LauncherModel;->t(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJIIII)V

    .line 237
    .line 238
    .line 239
    :cond_9
    :goto_7
    add-int/lit8 v1, v14, 0x1

    .line 240
    .line 241
    goto :goto_9

    .line 242
    :cond_a
    move v14, v1

    .line 243
    move/from16 v27, v2

    .line 244
    .line 245
    const p1, 0x3f666666    # 0.9f

    .line 246
    .line 247
    .line 248
    instance-of v1, v4, Lcom/anagh/openliquid/internal/a2;

    .line 249
    .line 250
    if-eqz v1, :cond_9

    .line 251
    .line 252
    goto :goto_8

    .line 253
    :cond_b
    move v14, v1

    .line 254
    move/from16 v27, v2

    .line 255
    .line 256
    const p1, 0x3f666666    # 0.9f

    .line 257
    .line 258
    .line 259
    :goto_8
    move v1, v14

    .line 260
    :goto_9
    add-int/lit8 v2, v27, 0x1

    .line 261
    .line 262
    const/4 v9, 0x0

    .line 263
    const/16 v10, -0x64

    .line 264
    .line 265
    goto/16 :goto_4

    .line 266
    .line 267
    :cond_c
    move v14, v1

    .line 268
    add-int/lit8 v3, v3, 0x1

    .line 269
    .line 270
    move v4, v5

    .line 271
    move v2, v14

    .line 272
    move/from16 v1, v16

    .line 273
    .line 274
    const/4 v9, 0x0

    .line 275
    goto/16 :goto_3

    .line 276
    .line 277
    :cond_d
    const p1, 0x3f666666    # 0.9f

    .line 278
    .line 279
    .line 280
    move v6, v1

    .line 281
    move v5, v4

    .line 282
    const/4 v8, 0x0

    .line 283
    :goto_a
    invoke-virtual {v7}, Ljava/util/HashMap;->size()I

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-ge v8, v1, :cond_18

    .line 288
    .line 289
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 290
    .line 291
    .line 292
    move-result-object v1

    .line 293
    invoke-virtual {v7, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v1

    .line 297
    check-cast v1, Landroid/view/View;

    .line 298
    .line 299
    if-eqz v1, :cond_14

    .line 300
    .line 301
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 302
    .line 303
    .line 304
    move-result-object v2

    .line 305
    instance-of v3, v2, Lcom/anagh/openliquid/internal/i1;

    .line 306
    .line 307
    if-eqz v3, :cond_14

    .line 308
    .line 309
    move-object v9, v2

    .line 310
    check-cast v9, Lcom/anagh/openliquid/internal/i1;

    .line 311
    .line 312
    iget v2, v9, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 313
    .line 314
    iget v3, v9, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 315
    .line 316
    const/4 v4, 0x0

    .line 317
    :goto_b
    iget v10, v9, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 318
    .line 319
    if-ge v4, v10, :cond_10

    .line 320
    .line 321
    iget v10, v9, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 322
    .line 323
    move v11, v3

    .line 324
    :goto_c
    add-int v14, v3, v10

    .line 325
    .line 326
    if-ge v11, v14, :cond_f

    .line 327
    .line 328
    invoke-virtual {v12, v4, v11}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 329
    .line 330
    .line 331
    move-result-object v14

    .line 332
    if-eqz v14, :cond_e

    .line 333
    .line 334
    add-int/lit8 v4, v4, 0x1

    .line 335
    .line 336
    goto :goto_b

    .line 337
    :cond_e
    add-int/lit8 v11, v11, 0x1

    .line 338
    .line 339
    goto :goto_c

    .line 340
    :cond_f
    move v2, v4

    .line 341
    :cond_10
    const/4 v4, 0x0

    .line 342
    :goto_d
    iget v10, v9, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 343
    .line 344
    if-ge v4, v10, :cond_13

    .line 345
    .line 346
    iget v10, v9, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 347
    .line 348
    move v11, v2

    .line 349
    :goto_e
    add-int v14, v2, v10

    .line 350
    .line 351
    if-ge v11, v14, :cond_12

    .line 352
    .line 353
    invoke-virtual {v12, v11, v4}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 354
    .line 355
    .line 356
    move-result-object v14

    .line 357
    if-eqz v14, :cond_11

    .line 358
    .line 359
    add-int/lit8 v4, v4, 0x1

    .line 360
    .line 361
    goto :goto_d

    .line 362
    :cond_11
    add-int/lit8 v11, v11, 0x1

    .line 363
    .line 364
    goto :goto_e

    .line 365
    :cond_12
    move v3, v4

    .line 366
    :cond_13
    iget v4, v9, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 367
    .line 368
    if-ne v2, v4, :cond_15

    .line 369
    .line 370
    iget v4, v9, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 371
    .line 372
    if-eq v3, v4, :cond_14

    .line 373
    .line 374
    goto :goto_f

    .line 375
    :cond_14
    const/16 v1, -0x64

    .line 376
    .line 377
    goto :goto_11

    .line 378
    :cond_15
    :goto_f
    if-eqz p2, :cond_16

    .line 379
    .line 380
    const/16 v4, 0x96

    .line 381
    .line 382
    goto :goto_10

    .line 383
    :cond_16
    const/4 v4, 0x0

    .line 384
    :goto_10
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->b(Landroid/view/View;IIII)Z

    .line 385
    .line 386
    .line 387
    move-result v1

    .line 388
    if-eqz v1, :cond_14

    .line 389
    .line 390
    if-eqz p2, :cond_17

    .line 391
    .line 392
    int-to-float v1, v5

    .line 393
    add-float/2addr v1, v6

    .line 394
    float-to-int v5, v1

    .line 395
    mul-float v6, v6, p1

    .line 396
    .line 397
    :cond_17
    invoke-virtual {v13}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 398
    .line 399
    .line 400
    move-result-object v1

    .line 401
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/Workspace;->R0(Lcom/anagh/openliquid/internal/CellLayout;)J

    .line 402
    .line 403
    .line 404
    move-result-wide v21

    .line 405
    const/16 v1, -0x64

    .line 406
    .line 407
    int-to-long v2, v1

    .line 408
    iget v4, v9, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 409
    .line 410
    iget v10, v9, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 411
    .line 412
    iget v11, v9, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 413
    .line 414
    iget v14, v9, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 415
    .line 416
    iget-object v15, v0, Lcom/anagh/openliquid/internal/CellLayout;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 417
    .line 418
    move-wide/from16 v19, v2

    .line 419
    .line 420
    move/from16 v23, v4

    .line 421
    .line 422
    move-object/from16 v18, v9

    .line 423
    .line 424
    move/from16 v24, v10

    .line 425
    .line 426
    move/from16 v25, v11

    .line 427
    .line 428
    move/from16 v26, v14

    .line 429
    .line 430
    move-object/from16 v17, v15

    .line 431
    .line 432
    invoke-static/range {v17 .. v26}, Lcom/anagh/openliquid/internal/LauncherModel;->t(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJIIII)V

    .line 433
    .line 434
    .line 435
    :goto_11
    add-int/lit8 v8, v8, 0x1

    .line 436
    .line 437
    goto/16 :goto_a

    .line 438
    .line 439
    :cond_18
    return-void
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

.method public final f(Lcom/anagh/openliquid/internal/K;Landroid/view/View;I)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    const/4 v11, 0x2

    .line 6
    const/4 v12, 0x1

    .line 7
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    iget-object v13, v1, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 14
    .line 15
    invoke-virtual {v13}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v14

    .line 19
    const/4 v15, 0x0

    .line 20
    const/4 v0, 0x0

    .line 21
    :goto_0
    if-ge v0, v14, :cond_8

    .line 22
    .line 23
    invoke-virtual {v13, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    move-object/from16 v3, p2

    .line 28
    .line 29
    if-ne v2, v3, :cond_1

    .line 30
    .line 31
    :cond_0
    move/from16 v16, v0

    .line 32
    .line 33
    goto/16 :goto_4

    .line 34
    .line 35
    :cond_1
    iget-object v4, v10, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 36
    .line 37
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lcom/anagh/openliquid/internal/I;

    .line 42
    .line 43
    if-nez p3, :cond_2

    .line 44
    .line 45
    iget-object v5, v10, Lcom/anagh/openliquid/internal/K;->d:Ljava/util/ArrayList;

    .line 46
    .line 47
    if-eqz v5, :cond_2

    .line 48
    .line 49
    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-nez v5, :cond_2

    .line 54
    .line 55
    const/4 v5, 0x1

    .line 56
    goto :goto_1

    .line 57
    :cond_2
    const/4 v5, 0x0

    .line 58
    :goto_1
    invoke-virtual {v2}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    check-cast v6, Lcom/anagh/openliquid/internal/L;

    .line 63
    .line 64
    if-eqz v4, :cond_0

    .line 65
    .line 66
    if-nez v5, :cond_0

    .line 67
    .line 68
    move v5, v0

    .line 69
    new-instance v0, Lcom/anagh/openliquid/internal/M;

    .line 70
    .line 71
    iget v7, v6, Lcom/anagh/openliquid/internal/L;->a:I

    .line 72
    .line 73
    iget v6, v6, Lcom/anagh/openliquid/internal/L;->b:I

    .line 74
    .line 75
    move v8, v5

    .line 76
    move v5, v6

    .line 77
    iget v6, v4, Lcom/anagh/openliquid/internal/I;->a:I

    .line 78
    .line 79
    move v9, v7

    .line 80
    iget v7, v4, Lcom/anagh/openliquid/internal/I;->b:I

    .line 81
    .line 82
    move/from16 v16, v8

    .line 83
    .line 84
    iget v8, v4, Lcom/anagh/openliquid/internal/I;->c:I

    .line 85
    .line 86
    iget v4, v4, Lcom/anagh/openliquid/internal/I;->d:I

    .line 87
    .line 88
    move v3, v9

    .line 89
    move v9, v4

    .line 90
    move v4, v3

    .line 91
    move/from16 v3, p3

    .line 92
    .line 93
    invoke-direct/range {v0 .. v9}, Lcom/anagh/openliquid/internal/M;-><init>(Lcom/anagh/openliquid/internal/CellLayout;Landroid/view/View;IIIIIII)V

    .line 94
    .line 95
    .line 96
    iget-object v2, v1, Lcom/anagh/openliquid/internal/CellLayout;->I:Ljava/util/HashMap;

    .line 97
    .line 98
    iget-object v3, v0, Lcom/anagh/openliquid/internal/M;->a:Landroid/view/View;

    .line 99
    .line 100
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 101
    .line 102
    .line 103
    move-result v4

    .line 104
    iget v5, v0, Lcom/anagh/openliquid/internal/M;->c:F

    .line 105
    .line 106
    iget v6, v0, Lcom/anagh/openliquid/internal/M;->b:F

    .line 107
    .line 108
    const/4 v7, 0x0

    .line 109
    if-eqz v4, :cond_4

    .line 110
    .line 111
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    check-cast v4, Lcom/anagh/openliquid/internal/M;

    .line 116
    .line 117
    iget-object v4, v4, Lcom/anagh/openliquid/internal/M;->j:Landroid/animation/Animator;

    .line 118
    .line 119
    if-eqz v4, :cond_3

    .line 120
    .line 121
    invoke-virtual {v4}, Landroid/animation/Animator;->cancel()V

    .line 122
    .line 123
    .line 124
    :cond_3
    invoke-virtual {v2, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    cmpl-float v4, v6, v7

    .line 128
    .line 129
    if-nez v4, :cond_4

    .line 130
    .line 131
    cmpl-float v4, v5, v7

    .line 132
    .line 133
    if-nez v4, :cond_4

    .line 134
    .line 135
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/M;->a()V

    .line 136
    .line 137
    .line 138
    goto :goto_4

    .line 139
    :cond_4
    cmpl-float v4, v6, v7

    .line 140
    .line 141
    if-nez v4, :cond_5

    .line 142
    .line 143
    cmpl-float v4, v5, v7

    .line 144
    .line 145
    if-nez v4, :cond_5

    .line 146
    .line 147
    goto :goto_4

    .line 148
    :cond_5
    new-array v4, v11, [F

    .line 149
    .line 150
    fill-array-data v4, :array_0

    .line 151
    .line 152
    .line 153
    invoke-static {v4}, Lcom/anagh/openliquid/internal/S1;->b([F)Landroid/animation/ValueAnimator;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    iput-object v4, v0, Lcom/anagh/openliquid/internal/M;->j:Landroid/animation/Animator;

    .line 158
    .line 159
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    sget-object v6, Lcom/anagh/openliquid/internal/f3;->a:Landroid/graphics/Rect;

    .line 164
    .line 165
    const-string v6, "power"

    .line 166
    .line 167
    invoke-virtual {v5, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v5

    .line 171
    check-cast v5, Landroid/os/PowerManager;

    .line 172
    .line 173
    if-eqz v5, :cond_6

    .line 174
    .line 175
    sget-boolean v6, Lcom/anagh/openliquid/internal/f3;->k:Z

    .line 176
    .line 177
    if-eqz v6, :cond_6

    .line 178
    .line 179
    invoke-virtual {v5}, Landroid/os/PowerManager;->isPowerSaveMode()Z

    .line 180
    .line 181
    .line 182
    move-result v5

    .line 183
    if-eqz v5, :cond_6

    .line 184
    .line 185
    goto :goto_2

    .line 186
    :cond_6
    invoke-virtual {v4, v11}, Landroid/animation/ValueAnimator;->setRepeatMode(I)V

    .line 187
    .line 188
    .line 189
    const/4 v5, -0x1

    .line 190
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    .line 191
    .line 192
    .line 193
    :goto_2
    iget v5, v0, Lcom/anagh/openliquid/internal/M;->h:I

    .line 194
    .line 195
    if-nez v5, :cond_7

    .line 196
    .line 197
    const-wide/16 v5, 0x15e

    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_7
    const-wide/16 v5, 0x12c

    .line 201
    .line 202
    :goto_3
    invoke-virtual {v4, v5, v6}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 203
    .line 204
    .line 205
    invoke-static {}, Ljava/lang/Math;->random()D

    .line 206
    .line 207
    .line 208
    move-result-wide v5

    .line 209
    const-wide/high16 v7, 0x404e000000000000L    # 60.0

    .line 210
    .line 211
    mul-double v5, v5, v7

    .line 212
    .line 213
    double-to-int v5, v5

    .line 214
    int-to-long v5, v5

    .line 215
    invoke-virtual {v4, v5, v6}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 216
    .line 217
    .line 218
    new-instance v5, Lcom/anagh/openliquid/internal/e;

    .line 219
    .line 220
    const/4 v6, 0x3

    .line 221
    invoke-direct {v5, v6, v0}, Lcom/anagh/openliquid/internal/e;-><init>(ILjava/lang/Object;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v4, v5}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 225
    .line 226
    .line 227
    new-instance v5, LB0/l;

    .line 228
    .line 229
    const/4 v6, 0x7

    .line 230
    invoke-direct {v5, v6, v0}, LB0/l;-><init>(ILjava/lang/Object;)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4, v5}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 234
    .line 235
    .line 236
    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->start()V

    .line 240
    .line 241
    .line 242
    :goto_4
    add-int/lit8 v0, v16, 0x1

    .line 243
    .line 244
    goto/16 :goto_0

    .line 245
    .line 246
    :cond_8
    return-void

    .line 247
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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

.method public final g(IIIILandroid/graphics/Rect;)V
    .locals 4

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 10
    .line 11
    .line 12
    move-result v3

    .line 13
    mul-int p3, p3, v0

    .line 14
    .line 15
    mul-int p4, p4, v1

    .line 16
    .line 17
    mul-int v0, v0, p1

    .line 18
    .line 19
    add-int/2addr v0, v2

    .line 20
    mul-int v1, v1, p2

    .line 21
    .line 22
    add-int/2addr v1, v3

    .line 23
    add-int/2addr p3, v0

    .line 24
    add-int/2addr p4, v1

    .line 25
    invoke-virtual {p5, v0, v1, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 26
    .line 27
    .line 28
    return-void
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

.method public final generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    new-instance v0, Lcom/anagh/openliquid/internal/L;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    .line 3
    invoke-direct {v0, v1, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/L;->h:Z

    const/4 v1, 0x0

    .line 5
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/L;->i:Z

    .line 6
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/L;->j:Z

    .line 7
    iput p1, v0, Lcom/anagh/openliquid/internal/L;->f:I

    .line 8
    iput p1, v0, Lcom/anagh/openliquid/internal/L;->g:I

    return-object v0
.end method

.method public final generateLayoutParams(Landroid/view/ViewGroup$LayoutParams;)Landroid/view/ViewGroup$LayoutParams;
    .locals 2

    .line 9
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    new-instance v0, Lcom/anagh/openliquid/internal/L;

    .line 11
    invoke-direct {v0, p1}, Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    const/4 p1, 0x1

    .line 12
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/L;->h:Z

    const/4 v1, 0x0

    .line 13
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/L;->i:Z

    .line 14
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/L;->j:Z

    .line 15
    iput p1, v0, Lcom/anagh/openliquid/internal/L;->f:I

    .line 16
    iput p1, v0, Lcom/anagh/openliquid/internal/L;->g:I

    return-object v0
.end method

.method public getBackgroundAlpha()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->C:F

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

.method public getCellHeight()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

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

.method public getCellWidth()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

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

.method public getChildrenScale()F
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->N:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->P:F

    .line 6
    .line 7
    return v0

    .line 8
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 9
    .line 10
    return v0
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

.method public getCountX()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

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

.method public getCountY()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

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

.method public getDesiredHeight()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 11
    .line 12
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 13
    .line 14
    mul-int v2, v2, v0

    .line 15
    .line 16
    add-int/2addr v2, v1

    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 21
    .line 22
    .line 23
    return v2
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

.method public getDesiredWidth()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 11
    .line 12
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 13
    .line 14
    mul-int v2, v2, v0

    .line 15
    .line 16
    add-int/2addr v2, v1

    .line 17
    add-int/lit8 v0, v0, -0x1

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 21
    .line 22
    .line 23
    return v2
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

.method public getHeightGap()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getIsDragOverlapping()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->G:Z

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

.method public getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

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

.method public getUnusedHorizontalSpace()I
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    sub-int/2addr v0, v1

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    iget v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 16
    .line 17
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 18
    .line 19
    mul-int v1, v1, v2

    .line 20
    .line 21
    sub-int/2addr v0, v1

    .line 22
    return v0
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

.method public getWidthGap()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final h()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    iget v3, v0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 6
    .line 7
    if-ge v2, v3, :cond_1

    .line 8
    .line 9
    iget v3, v0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 10
    .line 11
    if-ltz v3, :cond_0

    .line 12
    .line 13
    iget-object v4, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 14
    .line 15
    aget-object v4, v4, v2

    .line 16
    .line 17
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 18
    .line 19
    aget-object v5, v5, v2

    .line 20
    .line 21
    invoke-static {v4, v1, v5, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 22
    .line 23
    .line 24
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    iget-object v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 28
    .line 29
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    const/4 v4, 0x0

    .line 34
    :goto_1
    if-ge v4, v3, :cond_5

    .line 35
    .line 36
    invoke-virtual {v2, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v5

    .line 40
    invoke-virtual {v5}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 41
    .line 42
    .line 43
    move-result-object v6

    .line 44
    check-cast v6, Lcom/anagh/openliquid/internal/L;

    .line 45
    .line 46
    invoke-virtual {v5}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    check-cast v5, Lcom/anagh/openliquid/internal/i1;

    .line 51
    .line 52
    if-eqz v5, :cond_4

    .line 53
    .line 54
    iget v7, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 55
    .line 56
    iget v8, v6, Lcom/anagh/openliquid/internal/L;->c:I

    .line 57
    .line 58
    if-ne v7, v8, :cond_2

    .line 59
    .line 60
    iget v7, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 61
    .line 62
    iget v9, v6, Lcom/anagh/openliquid/internal/L;->d:I

    .line 63
    .line 64
    if-ne v7, v9, :cond_2

    .line 65
    .line 66
    iget v7, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 67
    .line 68
    iget v9, v6, Lcom/anagh/openliquid/internal/L;->f:I

    .line 69
    .line 70
    if-ne v7, v9, :cond_2

    .line 71
    .line 72
    iget v7, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 73
    .line 74
    iget v9, v6, Lcom/anagh/openliquid/internal/L;->g:I

    .line 75
    .line 76
    if-eq v7, v9, :cond_3

    .line 77
    .line 78
    :cond_2
    const/4 v7, 0x1

    .line 79
    iput-boolean v7, v5, Lcom/anagh/openliquid/internal/i1;->x:Z

    .line 80
    .line 81
    :cond_3
    iput v8, v6, Lcom/anagh/openliquid/internal/L;->a:I

    .line 82
    .line 83
    iput v8, v5, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 84
    .line 85
    iget v7, v6, Lcom/anagh/openliquid/internal/L;->d:I

    .line 86
    .line 87
    iput v7, v6, Lcom/anagh/openliquid/internal/L;->b:I

    .line 88
    .line 89
    iput v7, v5, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 90
    .line 91
    iget v7, v6, Lcom/anagh/openliquid/internal/L;->f:I

    .line 92
    .line 93
    iput v7, v5, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 94
    .line 95
    iget v6, v6, Lcom/anagh/openliquid/internal/L;->g:I

    .line 96
    .line 97
    iput v6, v5, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 98
    .line 99
    :cond_4
    add-int/lit8 v4, v4, 0x1

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_5
    iget-object v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 103
    .line 104
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 109
    .line 110
    .line 111
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 115
    .line 116
    .line 117
    move-result-object v3

    .line 118
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 119
    .line 120
    .line 121
    move-result v3

    .line 122
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/Workspace;->R0(Lcom/anagh/openliquid/internal/CellLayout;)J

    .line 123
    .line 124
    .line 125
    move-result-wide v4

    .line 126
    iget-object v6, v2, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 127
    .line 128
    invoke-virtual {v6, v0}, Lcom/anagh/openliquid/internal/Launcher;->isHotseatLayout(Landroid/view/View;)Z

    .line 129
    .line 130
    .line 131
    move-result v6

    .line 132
    if-eqz v6, :cond_6

    .line 133
    .line 134
    const-wide/16 v4, -0x1

    .line 135
    .line 136
    const/16 v6, -0x65

    .line 137
    .line 138
    :goto_2
    move-wide v11, v4

    .line 139
    goto :goto_3

    .line 140
    :cond_6
    const/16 v6, -0x64

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :goto_3
    const/4 v4, 0x0

    .line 144
    :goto_4
    if-ge v4, v3, :cond_8

    .line 145
    .line 146
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 147
    .line 148
    .line 149
    move-result-object v5

    .line 150
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v5

    .line 154
    invoke-virtual {v5}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v5

    .line 158
    move-object v8, v5

    .line 159
    check-cast v8, Lcom/anagh/openliquid/internal/i1;

    .line 160
    .line 161
    if-eqz v8, :cond_7

    .line 162
    .line 163
    iget-boolean v5, v8, Lcom/anagh/openliquid/internal/i1;->x:Z

    .line 164
    .line 165
    if-eqz v5, :cond_7

    .line 166
    .line 167
    iput-boolean v1, v8, Lcom/anagh/openliquid/internal/i1;->x:Z

    .line 168
    .line 169
    int-to-long v9, v6

    .line 170
    iget v13, v8, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 171
    .line 172
    iget v14, v8, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 173
    .line 174
    iget v15, v8, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 175
    .line 176
    iget v5, v8, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 177
    .line 178
    iget-object v7, v2, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 179
    .line 180
    move/from16 v16, v5

    .line 181
    .line 182
    invoke-static/range {v7 .. v16}, Lcom/anagh/openliquid/internal/LauncherModel;->t(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJIIII)V

    .line 183
    .line 184
    .line 185
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 186
    .line 187
    goto :goto_4

    .line 188
    :cond_8
    return-void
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

.method public final i()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->I:Ljava/util/HashMap;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-eqz v2, :cond_0

    .line 16
    .line 17
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    check-cast v2, Lcom/anagh/openliquid/internal/M;

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/M;->a()V

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 28
    .line 29
    .line 30
    return-void
    .line 31
    .line 32
    .line 33
.end method

.method public final k(Lcom/anagh/openliquid/internal/K;)V
    .locals 9

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 18
    .line 19
    .line 20
    move-result-object v4

    .line 21
    check-cast v4, Lcom/anagh/openliquid/internal/L;

    .line 22
    .line 23
    new-instance v5, Lcom/anagh/openliquid/internal/I;

    .line 24
    .line 25
    iget v6, v4, Lcom/anagh/openliquid/internal/L;->a:I

    .line 26
    .line 27
    iget v7, v4, Lcom/anagh/openliquid/internal/L;->b:I

    .line 28
    .line 29
    iget v8, v4, Lcom/anagh/openliquid/internal/L;->f:I

    .line 30
    .line 31
    iget v4, v4, Lcom/anagh/openliquid/internal/L;->g:I

    .line 32
    .line 33
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 34
    .line 35
    .line 36
    iput v6, v5, Lcom/anagh/openliquid/internal/I;->a:I

    .line 37
    .line 38
    iput v7, v5, Lcom/anagh/openliquid/internal/I;->b:I

    .line 39
    .line 40
    iput v8, v5, Lcom/anagh/openliquid/internal/I;->c:I

    .line 41
    .line 42
    iput v4, v5, Lcom/anagh/openliquid/internal/I;->d:I

    .line 43
    .line 44
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    iget-object v4, p1, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 51
    .line 52
    invoke-virtual {v4, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    iget-object v4, p1, Lcom/anagh/openliquid/internal/K;->b:Ljava/util/HashMap;

    .line 56
    .line 57
    new-instance v5, Lcom/anagh/openliquid/internal/I;

    .line 58
    .line 59
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {v4, v3, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    .line 64
    .line 65
    iget-object v4, p1, Lcom/anagh/openliquid/internal/K;->c:Ljava/util/ArrayList;

    .line 66
    .line 67
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    add-int/lit8 v2, v2, 0x1

    .line 71
    .line 72
    goto :goto_0

    .line 73
    :cond_0
    return-void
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

.method public final l(Lcom/anagh/openliquid/internal/K;Landroid/view/View;)V
    .locals 10

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    :goto_0
    iget v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 10
    .line 11
    if-ge v2, v3, :cond_1

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_1
    iget v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 15
    .line 16
    if-ge v3, v4, :cond_0

    .line 17
    .line 18
    iget-object v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 19
    .line 20
    aget-object v4, v4, v2

    .line 21
    .line 22
    aput-boolean v1, v4, v3

    .line 23
    .line 24
    add-int/lit8 v3, v3, 0x1

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object v7, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 31
    .line 32
    invoke-virtual {v7}, Landroid/view/ViewGroup;->getChildCount()I

    .line 33
    .line 34
    .line 35
    move-result v8

    .line 36
    const/4 v9, 0x0

    .line 37
    :goto_2
    if-ge v9, v8, :cond_4

    .line 38
    .line 39
    invoke-virtual {v7, v9}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    if-ne v1, p2, :cond_2

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_2
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    check-cast v2, Lcom/anagh/openliquid/internal/L;

    .line 51
    .line 52
    iget-object v3, p1, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 53
    .line 54
    invoke-virtual {v3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    check-cast v1, Lcom/anagh/openliquid/internal/I;

    .line 59
    .line 60
    if-eqz v1, :cond_3

    .line 61
    .line 62
    iget v3, v1, Lcom/anagh/openliquid/internal/I;->a:I

    .line 63
    .line 64
    iput v3, v2, Lcom/anagh/openliquid/internal/L;->c:I

    .line 65
    .line 66
    iget v4, v1, Lcom/anagh/openliquid/internal/I;->b:I

    .line 67
    .line 68
    iput v4, v2, Lcom/anagh/openliquid/internal/L;->d:I

    .line 69
    .line 70
    move v5, v3

    .line 71
    iget v3, v1, Lcom/anagh/openliquid/internal/I;->c:I

    .line 72
    .line 73
    iput v3, v2, Lcom/anagh/openliquid/internal/L;->f:I

    .line 74
    .line 75
    iget v1, v1, Lcom/anagh/openliquid/internal/I;->d:I

    .line 76
    .line 77
    iput v1, v2, Lcom/anagh/openliquid/internal/L;->g:I

    .line 78
    .line 79
    move v2, v4

    .line 80
    move v4, v1

    .line 81
    move v1, v5

    .line 82
    iget-object v5, p0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 83
    .line 84
    const/4 v6, 0x1

    .line 85
    move-object v0, p0

    .line 86
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 87
    .line 88
    .line 89
    :cond_3
    :goto_3
    add-int/lit8 v9, v9, 0x1

    .line 90
    .line 91
    goto :goto_2

    .line 92
    :cond_4
    iget v1, p1, Lcom/anagh/openliquid/internal/K;->f:I

    .line 93
    .line 94
    iget v2, p1, Lcom/anagh/openliquid/internal/K;->g:I

    .line 95
    .line 96
    iget v3, p1, Lcom/anagh/openliquid/internal/K;->h:I

    .line 97
    .line 98
    iget v4, p1, Lcom/anagh/openliquid/internal/K;->i:I

    .line 99
    .line 100
    iget-object v5, p0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 101
    .line 102
    const/4 v6, 0x1

    .line 103
    move-object v0, p0

    .line 104
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 105
    .line 106
    .line 107
    return-void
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

.method public final m(IIIILandroid/view/View;[IZ)Z
    .locals 13

    .line 1
    move/from16 v11, p7

    .line 2
    .line 3
    invoke-static/range {p5 .. p5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x2

    .line 7
    new-array v6, v0, [I

    .line 8
    .line 9
    move-object v1, p0

    .line 10
    move v2, p1

    .line 11
    move v3, p2

    .line 12
    move/from16 v4, p3

    .line 13
    .line 14
    move/from16 v5, p4

    .line 15
    .line 16
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->E(IIII[I)V

    .line 17
    .line 18
    .line 19
    const/4 p1, 0x0

    .line 20
    aget v1, v6, p1

    .line 21
    .line 22
    const/4 v12, 0x1

    .line 23
    aget v2, v6, v12

    .line 24
    .line 25
    new-instance v10, Lcom/anagh/openliquid/internal/K;

    .line 26
    .line 27
    invoke-direct {v10, p0}, Lcom/anagh/openliquid/internal/K;-><init>(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 28
    .line 29
    .line 30
    const/4 v9, 0x1

    .line 31
    move/from16 v5, p3

    .line 32
    .line 33
    move/from16 v6, p4

    .line 34
    .line 35
    move-object v0, p0

    .line 36
    move/from16 v3, p3

    .line 37
    .line 38
    move/from16 v4, p4

    .line 39
    .line 40
    move-object/from16 v8, p5

    .line 41
    .line 42
    move-object/from16 v7, p6

    .line 43
    .line 44
    invoke-virtual/range {v0 .. v10}, Lcom/anagh/openliquid/internal/CellLayout;->s(IIIIII[ILandroid/view/View;ZLcom/anagh/openliquid/internal/K;)Lcom/anagh/openliquid/internal/K;

    .line 45
    .line 46
    .line 47
    move-result-object v1

    .line 48
    invoke-direct {p0, v12}, Lcom/anagh/openliquid/internal/CellLayout;->setUseTempCoords(Z)V

    .line 49
    .line 50
    .line 51
    if-eqz v1, :cond_1

    .line 52
    .line 53
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/K;->e:Z

    .line 54
    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-virtual {p0, v1, v8}, Lcom/anagh/openliquid/internal/CellLayout;->l(Lcom/anagh/openliquid/internal/K;Landroid/view/View;)V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v12}, Lcom/anagh/openliquid/internal/CellLayout;->setItemPlacementDirty(Z)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v1, v8, v11}, Lcom/anagh/openliquid/internal/CellLayout;->d(Lcom/anagh/openliquid/internal/K;Landroid/view/View;Z)V

    .line 64
    .line 65
    .line 66
    if-eqz v11, :cond_0

    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->h()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->i()V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/CellLayout;->setItemPlacementDirty(Z)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_0
    invoke-virtual {p0, v1, v8, v12}, Lcom/anagh/openliquid/internal/CellLayout;->f(Lcom/anagh/openliquid/internal/K;Landroid/view/View;I)V

    .line 79
    .line 80
    .line 81
    :goto_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 82
    .line 83
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 84
    .line 85
    .line 86
    :cond_1
    iget-boolean p1, v1, Lcom/anagh/openliquid/internal/K;->e:Z

    .line 87
    .line 88
    return p1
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

.method public final n(IZ)V
    .locals 2

    .line 1
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->a0:Z

    .line 2
    .line 3
    const/4 v0, 0x2

    .line 4
    const/4 v1, 0x1

    .line 5
    if-nez p2, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-static {p0, p1}, LO/S;->p(Landroid/view/View;LO/b;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1, v0}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 19
    .line 20
    .line 21
    iget-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 24
    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_0
    if-ne p1, v0, :cond_1

    .line 28
    .line 29
    iget-object p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->W:Lg3/a;

    .line 30
    .line 31
    instance-of p2, p2, Lg3/f;

    .line 32
    .line 33
    if-nez p2, :cond_1

    .line 34
    .line 35
    new-instance p1, Lg3/f;

    .line 36
    .line 37
    invoke-direct {p1, p0}, Lg3/a;-><init>(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->W:Lg3/a;

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    if-ne p1, v1, :cond_2

    .line 44
    .line 45
    iget-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->W:Lg3/a;

    .line 46
    .line 47
    instance-of p1, p1, Lg3/b;

    .line 48
    .line 49
    if-nez p1, :cond_2

    .line 50
    .line 51
    new-instance p1, Lg3/b;

    .line 52
    .line 53
    invoke-direct {p1, p0}, Lg3/b;-><init>(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 54
    .line 55
    .line 56
    iput-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->W:Lg3/a;

    .line 57
    .line 58
    :cond_2
    :goto_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->W:Lg3/a;

    .line 59
    .line 60
    invoke-static {p0, p1}, LO/S;->p(Landroid/view/View;LO/b;)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p1, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 71
    .line 72
    .line 73
    iget-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->W:Lg3/a;

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 76
    .line 77
    .line 78
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 79
    .line 80
    .line 81
    move-result-object p1

    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 85
    .line 86
    .line 87
    move-result-object p1

    .line 88
    invoke-interface {p1, p0, p0, v1}, Landroid/view/ViewParent;->notifySubtreeAccessibilityStateChanged(Landroid/view/View;Landroid/view/View;I)V

    .line 89
    .line 90
    .line 91
    :cond_3
    return-void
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

.method public final o(Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    sget-boolean p1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 4
    .line 5
    if-nez p1, :cond_1

    .line 6
    .line 7
    invoke-static {}, Lw3/M;->K()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_1

    .line 12
    .line 13
    sget-boolean p1, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->j:Z

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    iget-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 18
    .line 19
    iget p1, p1, Lcom/anagh/openliquid/internal/V2;->J:I

    .line 20
    .line 21
    if-lez p1, :cond_0

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x2

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 27
    :goto_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getLayerType()I

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eq v1, p1, :cond_2

    .line 34
    .line 35
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/S1;->e(ILandroid/view/View;)V

    .line 36
    .line 37
    .line 38
    :cond_2
    return-void
    .line 39
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 11

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->s:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->C:F

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    cmpl-float v0, v0, v1

    .line 11
    .line 12
    if-lez v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->D:Landroid/graphics/drawable/TransitionDrawable;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/TransitionDrawable;->draw(Landroid/graphics/Canvas;)V

    .line 17
    .line 18
    .line 19
    :cond_1
    const/4 v0, 0x0

    .line 20
    const/4 v2, 0x0

    .line 21
    :goto_0
    iget-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->A:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 24
    .line 25
    .line 26
    move-result v4

    .line 27
    if-ge v2, v4, :cond_6

    .line 28
    .line 29
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, Lcom/anagh/openliquid/internal/M0;

    .line 34
    .line 35
    iget v4, v3, Lcom/anagh/openliquid/internal/M0;->d:F

    .line 36
    .line 37
    iget v4, v3, Lcom/anagh/openliquid/internal/M0;->a:I

    .line 38
    .line 39
    iget v5, v3, Lcom/anagh/openliquid/internal/M0;->b:I

    .line 40
    .line 41
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 42
    .line 43
    .line 44
    move-result v6

    .line 45
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 46
    .line 47
    .line 48
    move-result v7

    .line 49
    iget v8, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 50
    .line 51
    mul-int v8, v8, v4

    .line 52
    .line 53
    add-int/2addr v8, v6

    .line 54
    iget-object v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->v:[I

    .line 55
    .line 56
    aput v8, v4, v0

    .line 57
    .line 58
    iget v6, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 59
    .line 60
    mul-int v6, v6, v5

    .line 61
    .line 62
    add-int/2addr v6, v7

    .line 63
    const/4 v5, 0x1

    .line 64
    aput v6, v4, v5

    .line 65
    .line 66
    iget v6, v3, Lcom/anagh/openliquid/internal/M0;->a:I

    .line 67
    .line 68
    iget v7, v3, Lcom/anagh/openliquid/internal/M0;->b:I

    .line 69
    .line 70
    iget-object v8, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 71
    .line 72
    invoke-virtual {v8, v6, v7}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v6

    .line 76
    if-eqz v6, :cond_5

    .line 77
    .line 78
    aget v7, v4, v0

    .line 79
    .line 80
    iget v8, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 81
    .line 82
    div-int/lit8 v8, v8, 0x2

    .line 83
    .line 84
    add-int/2addr v8, v7

    .line 85
    aget v7, v4, v5

    .line 86
    .line 87
    iget v9, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 88
    .line 89
    add-int/2addr v7, v9

    .line 90
    iget-object v9, p0, Lcom/anagh/openliquid/internal/CellLayout;->b0:Lcom/anagh/openliquid/internal/b0;

    .line 91
    .line 92
    iget v10, v9, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 93
    .line 94
    div-int/lit8 v10, v10, 0x2

    .line 95
    .line 96
    sub-int/2addr v7, v10

    .line 97
    iget v10, v9, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 98
    .line 99
    sub-int/2addr v7, v10

    .line 100
    instance-of v10, v6, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 101
    .line 102
    if-eqz v10, :cond_2

    .line 103
    .line 104
    check-cast v6, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 105
    .line 106
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconView()Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    goto :goto_1

    .line 111
    :cond_2
    instance-of v10, v6, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 112
    .line 113
    if-eqz v10, :cond_3

    .line 114
    .line 115
    check-cast v6, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 116
    .line 117
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/FolderIcon;->getIconView()Landroid/view/View;

    .line 118
    .line 119
    .line 120
    move-result-object v6

    .line 121
    goto :goto_1

    .line 122
    :cond_3
    const/4 v6, 0x0

    .line 123
    :goto_1
    if-eqz v6, :cond_4

    .line 124
    .line 125
    aget v7, v4, v0

    .line 126
    .line 127
    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    .line 128
    .line 129
    .line 130
    move-result v8

    .line 131
    add-int/2addr v8, v7

    .line 132
    iget v7, v9, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 133
    .line 134
    div-int/lit8 v7, v7, 0x2

    .line 135
    .line 136
    add-int/2addr v8, v7

    .line 137
    aget v4, v4, v5

    .line 138
    .line 139
    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    .line 140
    .line 141
    .line 142
    move-result v5

    .line 143
    add-int/2addr v5, v4

    .line 144
    iget v4, v9, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 145
    .line 146
    div-int/lit8 v4, v4, 0x2

    .line 147
    .line 148
    add-int v7, v4, v5

    .line 149
    .line 150
    :cond_4
    iget v3, v3, Lcom/anagh/openliquid/internal/M0;->d:F

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->getChildrenScale()F

    .line 153
    .line 154
    .line 155
    move-result v4

    .line 156
    mul-float v4, v4, v3

    .line 157
    .line 158
    float-to-int v3, v4

    .line 159
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 160
    .line 161
    .line 162
    int-to-float v4, v8

    .line 163
    int-to-float v3, v3

    .line 164
    const/high16 v5, 0x40000000    # 2.0f

    .line 165
    .line 166
    div-float v5, v3, v5

    .line 167
    .line 168
    sub-float/2addr v4, v5

    .line 169
    int-to-float v6, v7

    .line 170
    sub-float/2addr v6, v5

    .line 171
    invoke-virtual {p1, v4, v6}, Landroid/graphics/Canvas;->translate(FF)V

    .line 172
    .line 173
    .line 174
    sget-object v4, Lcom/anagh/openliquid/internal/M0;->h:Landroid/graphics/RectF;

    .line 175
    .line 176
    invoke-virtual {v4, v1, v1, v3, v3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 177
    .line 178
    .line 179
    invoke-static {v3, v3}, Lcom/anagh/openliquid/internal/ioslauncher/j;->e(FF)Landroid/graphics/Path;

    .line 180
    .line 181
    .line 182
    move-result-object v3

    .line 183
    sget-object v4, Lcom/anagh/openliquid/internal/M0;->i:Landroid/graphics/Paint;

    .line 184
    .line 185
    invoke-virtual {p1, v3, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 189
    .line 190
    .line 191
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 192
    .line 193
    goto/16 :goto_0

    .line 194
    .line 195
    :cond_6
    :goto_2
    return-void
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

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->a0:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->y:Landroid/view/View$OnTouchListener;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-interface {v0, p0, p1}, Landroid/view/View$OnTouchListener;->onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    if-eqz p1, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    return p1

    .line 18
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 19
    return p1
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

.method public final onLayout(ZIIII)V
    .locals 11

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-lez v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lcom/anagh/openliquid/internal/L;

    .line 19
    .line 20
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/L;->i:Z

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    const/4 v0, 0x1

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v0, 0x0

    .line 27
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    if-eqz v0, :cond_1

    .line 32
    .line 33
    sub-int p2, p4, p2

    .line 34
    .line 35
    sub-int p3, p5, p3

    .line 36
    .line 37
    invoke-virtual {p1, v1, v1, p2, p3}, Landroid/view/View;->layout(IIII)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/CellLayout;->getUnusedHorizontalSpace()I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    int-to-float v0, v0

    .line 46
    const/high16 v1, 0x40000000    # 2.0f

    .line 47
    .line 48
    div-float/2addr v0, v1

    .line 49
    float-to-double v0, v0

    .line 50
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 51
    .line 52
    .line 53
    move-result-wide v0

    .line 54
    double-to-int v0, v0

    .line 55
    add-int/2addr v2, v0

    .line 56
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 57
    .line 58
    .line 59
    move-result v0

    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    instance-of v1, v1, Lcom/anagh/openliquid/internal/Workspace;

    .line 65
    .line 66
    if-eqz v1, :cond_3

    .line 67
    .line 68
    iget-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->b0:Lcom/anagh/openliquid/internal/b0;

    .line 69
    .line 70
    iget-boolean v3, v1, Lcom/anagh/openliquid/internal/b0;->h:Z

    .line 71
    .line 72
    if-eqz v3, :cond_2

    .line 73
    .line 74
    iget v3, v1, Lcom/anagh/openliquid/internal/b0;->D:I

    .line 75
    .line 76
    int-to-double v3, v3

    .line 77
    iget v5, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 78
    .line 79
    iget v6, v1, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 80
    .line 81
    sub-int/2addr v5, v6

    .line 82
    iget v6, v1, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 83
    .line 84
    sub-int/2addr v5, v6

    .line 85
    int-to-double v5, v5

    .line 86
    iget v1, v1, Lcom/anagh/openliquid/internal/b0;->B:I

    .line 87
    .line 88
    int-to-double v7, v1

    .line 89
    const-wide v9, 0x3fe5c28f5c28f5c3L    # 0.68

    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    mul-double v7, v7, v9

    .line 95
    .line 96
    sub-double/2addr v5, v7

    .line 97
    sub-double/2addr v3, v5

    .line 98
    double-to-int v1, v3

    .line 99
    if-le v1, v0, :cond_2

    .line 100
    .line 101
    move v0, v1

    .line 102
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 103
    .line 104
    .line 105
    move-result v1

    .line 106
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 107
    .line 108
    .line 109
    move-result v3

    .line 110
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 111
    .line 112
    .line 113
    move-result v4

    .line 114
    invoke-virtual {p0, v1, v0, v3, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 115
    .line 116
    .line 117
    :cond_3
    add-int v1, v2, p4

    .line 118
    .line 119
    sub-int/2addr v1, p2

    .line 120
    add-int p2, v0, p5

    .line 121
    .line 122
    sub-int/2addr p2, p3

    .line 123
    invoke-virtual {p1, v2, v0, v1, p2}, Landroid/view/View;->layout(IIII)V

    .line 124
    .line 125
    .line 126
    return-void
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
    .locals 10

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    add-int/2addr v3, v2

    .line 26
    sub-int v2, p1, v3

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    add-int/2addr v4, v3

    .line 37
    sub-int v3, p2, v4

    .line 38
    .line 39
    iget v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->n:I

    .line 40
    .line 41
    iget-object v5, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 42
    .line 43
    if-ltz v4, :cond_0

    .line 44
    .line 45
    iget v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->o:I

    .line 46
    .line 47
    if-gez v4, :cond_2

    .line 48
    .line 49
    :cond_0
    iget v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 50
    .line 51
    div-int v6, v2, v4

    .line 52
    .line 53
    iget v7, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 54
    .line 55
    div-int v8, v3, v7

    .line 56
    .line 57
    iget v9, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 58
    .line 59
    if-ne v6, v9, :cond_1

    .line 60
    .line 61
    iget v9, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 62
    .line 63
    if-eq v8, v9, :cond_2

    .line 64
    .line 65
    :cond_1
    iput v6, p0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 66
    .line 67
    iput v8, p0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 68
    .line 69
    invoke-virtual {v5, v6, v8, v4, v7}, Lcom/anagh/openliquid/internal/V2;->o(IIII)V

    .line 70
    .line 71
    .line 72
    :cond_2
    iget v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->F:I

    .line 73
    .line 74
    iget v6, p0, Lcom/anagh/openliquid/internal/CellLayout;->E:I

    .line 75
    .line 76
    if-lez v6, :cond_3

    .line 77
    .line 78
    if-lez v4, :cond_3

    .line 79
    .line 80
    move v3, v4

    .line 81
    move v2, v6

    .line 82
    goto :goto_0

    .line 83
    :cond_3
    if-eqz v0, :cond_8

    .line 84
    .line 85
    if-eqz v1, :cond_8

    .line 86
    .line 87
    :goto_0
    invoke-virtual {v5}, Landroid/view/ViewGroup;->getChildCount()I

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    const/4 v1, 0x0

    .line 92
    if-lez v0, :cond_4

    .line 93
    .line 94
    invoke-virtual {v5, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    check-cast v0, Lcom/anagh/openliquid/internal/L;

    .line 103
    .line 104
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/L;->i:Z

    .line 105
    .line 106
    if-eqz v0, :cond_4

    .line 107
    .line 108
    const/4 v1, 0x1

    .line 109
    :cond_4
    if-eqz v1, :cond_5

    .line 110
    .line 111
    move v2, p1

    .line 112
    :cond_5
    const/high16 v0, 0x40000000    # 2.0f

    .line 113
    .line 114
    invoke-static {v2, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 115
    .line 116
    .line 117
    move-result v2

    .line 118
    if-eqz v1, :cond_6

    .line 119
    .line 120
    move v3, p2

    .line 121
    :cond_6
    invoke-static {v3, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    invoke-virtual {v5, v2, v0}, Landroid/view/View;->measure(II)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredWidth()I

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 133
    .line 134
    .line 135
    move-result v1

    .line 136
    if-lez v6, :cond_7

    .line 137
    .line 138
    if-lez v4, :cond_7

    .line 139
    .line 140
    invoke-virtual {p0, v0, v1}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 141
    .line 142
    .line 143
    return-void

    .line 144
    :cond_7
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 145
    .line 146
    .line 147
    return-void

    .line 148
    :cond_8
    new-instance p1, Ljava/lang/RuntimeException;

    .line 149
    .line 150
    const-string p2, "CellLayout cannot have UNSPECIFIED dimensions"

    .line 151
    .line 152
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 153
    .line 154
    .line 155
    throw p1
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

.method public final onSizeChanged(IIII)V
    .locals 3

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/anagh/openliquid/internal/CellLayout;->D:Landroid/graphics/drawable/TransitionDrawable;

    .line 5
    .line 6
    iget-object p4, p0, Lcom/anagh/openliquid/internal/CellLayout;->V:Landroid/graphics/Rect;

    .line 7
    .line 8
    invoke-virtual {p3, p4}, Landroid/graphics/drawable/Drawable;->getPadding(Landroid/graphics/Rect;)Z

    .line 9
    .line 10
    .line 11
    iget v0, p4, Landroid/graphics/Rect;->left:I

    .line 12
    .line 13
    neg-int v0, v0

    .line 14
    iget v1, p4, Landroid/graphics/Rect;->top:I

    .line 15
    .line 16
    neg-int v1, v1

    .line 17
    iget v2, p4, Landroid/graphics/Rect;->right:I

    .line 18
    .line 19
    add-int/2addr p1, v2

    .line 20
    iget p4, p4, Landroid/graphics/Rect;->bottom:I

    .line 21
    .line 22
    add-int/2addr p2, p4

    .line 23
    invoke-virtual {p3, v0, v1, p1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 6
    .line 7
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Launcher;->mWorkspace:Lcom/anagh/openliquid/internal/Workspace;

    .line 8
    .line 9
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Workspace;->d1()Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    iget-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->z:Lcom/anagh/openliquid/internal/Z2;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Lcom/anagh/openliquid/internal/Z2;->a(Landroid/view/MotionEvent;)Z

    .line 18
    .line 19
    .line 20
    move-result p1

    .line 21
    if-nez p1, :cond_1

    .line 22
    .line 23
    :cond_0
    if-eqz v0, :cond_2

    .line 24
    .line 25
    :cond_1
    const/4 p1, 0x1

    .line 26
    return p1

    .line 27
    :cond_2
    const/4 p1, 0x0

    .line 28
    return p1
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

.method public final p(II[I)Z
    .locals 11

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 2
    .line 3
    add-int/lit8 v1, p1, -0x1

    .line 4
    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 7
    .line 8
    add-int/lit8 v2, p2, -0x1

    .line 9
    .line 10
    sub-int/2addr v1, v2

    .line 11
    const/4 v2, 0x0

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    :goto_0
    if-ge v3, v1, :cond_4

    .line 15
    .line 16
    if-nez v4, :cond_4

    .line 17
    .line 18
    const/4 v5, 0x0

    .line 19
    :goto_1
    if-ge v5, v0, :cond_3

    .line 20
    .line 21
    const/4 v6, 0x0

    .line 22
    :goto_2
    if-ge v6, p1, :cond_2

    .line 23
    .line 24
    const/4 v7, 0x0

    .line 25
    :goto_3
    if-ge v7, p2, :cond_1

    .line 26
    .line 27
    iget-object v8, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 28
    .line 29
    add-int v9, v5, v6

    .line 30
    .line 31
    aget-object v8, v8, v9

    .line 32
    .line 33
    add-int v10, v3, v7

    .line 34
    .line 35
    aget-boolean v8, v8, v10

    .line 36
    .line 37
    if-eqz v8, :cond_0

    .line 38
    .line 39
    add-int/lit8 v5, v9, 0x1

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_0
    add-int/lit8 v7, v7, 0x1

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 46
    .line 47
    goto :goto_2

    .line 48
    :cond_2
    const/4 v4, 0x1

    .line 49
    if-eqz p3, :cond_3

    .line 50
    .line 51
    aput v5, p3, v2

    .line 52
    .line 53
    aput v3, p3, v4

    .line 54
    .line 55
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_4
    return v4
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

.method public final q(IIII[I[[Z[[Z[I)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p3

    .line 4
    .line 5
    move/from16 v2, p4

    .line 6
    .line 7
    if-eqz p8, :cond_0

    .line 8
    .line 9
    move-object/from16 v3, p8

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v3, 0x2

    .line 13
    new-array v3, v3, [I

    .line 14
    .line 15
    :goto_0
    iget v4, v0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 16
    .line 17
    iget v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 18
    .line 19
    const/high16 v8, -0x80000000

    .line 20
    .line 21
    const/4 v9, 0x0

    .line 22
    const v10, 0x7f7fffff    # Float.MAX_VALUE

    .line 23
    .line 24
    .line 25
    :goto_1
    add-int/lit8 v11, v2, -0x1

    .line 26
    .line 27
    sub-int v11, v5, v11

    .line 28
    .line 29
    const/4 v12, 0x1

    .line 30
    if-ge v9, v11, :cond_8

    .line 31
    .line 32
    const/4 v11, 0x0

    .line 33
    :goto_2
    add-int/lit8 v13, v1, -0x1

    .line 34
    .line 35
    sub-int v13, v4, v13

    .line 36
    .line 37
    if-ge v11, v13, :cond_7

    .line 38
    .line 39
    const/4 v13, 0x0

    .line 40
    :goto_3
    if-ge v13, v1, :cond_4

    .line 41
    .line 42
    const/4 v14, 0x0

    .line 43
    :goto_4
    if-ge v14, v2, :cond_3

    .line 44
    .line 45
    add-int v15, v11, v13

    .line 46
    .line 47
    aget-object v15, p6, v15

    .line 48
    .line 49
    add-int v16, v9, v14

    .line 50
    .line 51
    aget-boolean v15, v15, v16

    .line 52
    .line 53
    if-eqz v15, :cond_2

    .line 54
    .line 55
    if-eqz p7, :cond_1

    .line 56
    .line 57
    aget-object v15, p7, v13

    .line 58
    .line 59
    aget-boolean v15, v15, v14

    .line 60
    .line 61
    if-eqz v15, :cond_2

    .line 62
    .line 63
    :cond_1
    const p8, 0x7f7fffff    # Float.MAX_VALUE

    .line 64
    .line 65
    .line 66
    const/16 v16, 0x0

    .line 67
    .line 68
    goto :goto_5

    .line 69
    :cond_2
    add-int/lit8 v14, v14, 0x1

    .line 70
    .line 71
    goto :goto_4

    .line 72
    :cond_3
    add-int/lit8 v13, v13, 0x1

    .line 73
    .line 74
    goto :goto_3

    .line 75
    :cond_4
    sub-int v13, v11, p1

    .line 76
    .line 77
    int-to-double v14, v13

    .line 78
    const p8, 0x7f7fffff    # Float.MAX_VALUE

    .line 79
    .line 80
    .line 81
    sub-int v6, v9, p2

    .line 82
    .line 83
    move/from16 v17, v8

    .line 84
    .line 85
    const/16 v16, 0x0

    .line 86
    .line 87
    int-to-double v7, v6

    .line 88
    invoke-static {v14, v15, v7, v8}, Ljava/lang/Math;->hypot(DD)D

    .line 89
    .line 90
    .line 91
    move-result-wide v7

    .line 92
    double-to-float v7, v7

    .line 93
    int-to-float v8, v13

    .line 94
    int-to-float v6, v6

    .line 95
    iget-object v13, v0, Lcom/anagh/openliquid/internal/CellLayout;->u:[I

    .line 96
    .line 97
    invoke-static {v8, v6, v13}, Lcom/anagh/openliquid/internal/CellLayout;->j(FF[I)V

    .line 98
    .line 99
    .line 100
    aget v6, p5, v16

    .line 101
    .line 102
    aget v8, v13, v16

    .line 103
    .line 104
    mul-int v14, v6, v8

    .line 105
    .line 106
    aget v15, p5, v12

    .line 107
    .line 108
    aget v13, v13, v12

    .line 109
    .line 110
    mul-int v15, v15, v13

    .line 111
    .line 112
    add-int/2addr v15, v14

    .line 113
    invoke-static {v7, v10}, Ljava/lang/Float;->compare(FF)I

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    if-ltz v6, :cond_5

    .line 118
    .line 119
    invoke-static {v7, v10}, Ljava/lang/Float;->compare(FF)I

    .line 120
    .line 121
    .line 122
    move-result v6

    .line 123
    move/from16 v8, v17

    .line 124
    .line 125
    if-nez v6, :cond_6

    .line 126
    .line 127
    if-le v15, v8, :cond_6

    .line 128
    .line 129
    :cond_5
    aput v11, v3, v16

    .line 130
    .line 131
    aput v9, v3, v12

    .line 132
    .line 133
    move v10, v7

    .line 134
    move v8, v15

    .line 135
    :cond_6
    :goto_5
    add-int/lit8 v11, v11, 0x1

    .line 136
    .line 137
    goto :goto_2

    .line 138
    :cond_7
    const p8, 0x7f7fffff    # Float.MAX_VALUE

    .line 139
    .line 140
    .line 141
    const/16 v16, 0x0

    .line 142
    .line 143
    add-int/lit8 v9, v9, 0x1

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_8
    const p8, 0x7f7fffff    # Float.MAX_VALUE

    .line 147
    .line 148
    .line 149
    const/16 v16, 0x0

    .line 150
    .line 151
    cmpl-float v1, v10, p8

    .line 152
    .line 153
    if-nez v1, :cond_9

    .line 154
    .line 155
    const/4 v1, -0x1

    .line 156
    aput v1, v3, v16

    .line 157
    .line 158
    aput v1, v3, v12

    .line 159
    .line 160
    :cond_9
    return-void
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

.method public final r(IIIIIIZ[I[I)[I
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v6, p3

    .line 4
    .line 5
    move/from16 v7, p4

    .line 6
    .line 7
    move/from16 v8, p5

    .line 8
    .line 9
    move/from16 v9, p6

    .line 10
    .line 11
    iget-object v10, v0, Lcom/anagh/openliquid/internal/CellLayout;->c0:Ljava/util/Stack;

    .line 12
    .line 13
    invoke-virtual {v10}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    :goto_0
    iget v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 21
    .line 22
    iget v3, v0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 23
    .line 24
    mul-int v2, v2, v3

    .line 25
    .line 26
    if-ge v1, v2, :cond_0

    .line 27
    .line 28
    new-instance v2, Landroid/graphics/Rect;

    .line 29
    .line 30
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v10, v2}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    add-int/lit8 v1, v1, 0x1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_0
    move/from16 v1, p1

    .line 40
    .line 41
    int-to-float v1, v1

    .line 42
    iget v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->l:I

    .line 43
    .line 44
    add-int/lit8 v3, v8, -0x1

    .line 45
    .line 46
    mul-int v3, v3, v2

    .line 47
    .line 48
    int-to-float v2, v3

    .line 49
    const/high16 v3, 0x40000000    # 2.0f

    .line 50
    .line 51
    div-float/2addr v2, v3

    .line 52
    sub-float/2addr v1, v2

    .line 53
    float-to-int v12, v1

    .line 54
    move/from16 v1, p2

    .line 55
    .line 56
    int-to-float v1, v1

    .line 57
    iget v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->m:I

    .line 58
    .line 59
    add-int/lit8 v4, v9, -0x1

    .line 60
    .line 61
    mul-int v4, v4, v2

    .line 62
    .line 63
    int-to-float v2, v4

    .line 64
    div-float/2addr v2, v3

    .line 65
    sub-float/2addr v1, v2

    .line 66
    float-to-int v13, v1

    .line 67
    if-eqz p8, :cond_1

    .line 68
    .line 69
    move-object/from16 v14, p8

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_1
    const/4 v1, 0x2

    .line 73
    new-array v1, v1, [I

    .line 74
    .line 75
    move-object v14, v1

    .line 76
    :goto_1
    new-instance v15, Landroid/graphics/Rect;

    .line 77
    .line 78
    const/4 v1, -0x1

    .line 79
    invoke-direct {v15, v1, v1, v1, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 80
    .line 81
    .line 82
    new-instance v2, Ljava/util/Stack;

    .line 83
    .line 84
    invoke-direct {v2}, Ljava/util/Stack;-><init>()V

    .line 85
    .line 86
    .line 87
    iget v3, v0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 88
    .line 89
    iget v4, v0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 90
    .line 91
    if-lez v6, :cond_20

    .line 92
    .line 93
    if-lez v7, :cond_20

    .line 94
    .line 95
    if-lez v8, :cond_20

    .line 96
    .line 97
    if-lez v9, :cond_20

    .line 98
    .line 99
    if-lt v8, v6, :cond_20

    .line 100
    .line 101
    if-ge v9, v7, :cond_2

    .line 102
    .line 103
    goto/16 :goto_19

    .line 104
    .line 105
    :cond_2
    const-wide v16, 0x7fefffffffffffffL    # Double.MAX_VALUE

    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    move-object v5, v2

    .line 111
    move-wide/from16 v18, v16

    .line 112
    .line 113
    const/4 v2, 0x0

    .line 114
    :goto_2
    add-int/lit8 v20, v7, -0x1

    .line 115
    .line 116
    sub-int v1, v4, v20

    .line 117
    .line 118
    const/16 v20, 0x1

    .line 119
    .line 120
    if-ge v2, v1, :cond_1d

    .line 121
    .line 122
    const/4 v1, 0x0

    .line 123
    :goto_3
    add-int/lit8 v21, v6, -0x1

    .line 124
    .line 125
    const/16 v22, 0x0

    .line 126
    .line 127
    sub-int v11, v3, v21

    .line 128
    .line 129
    if-ge v1, v11, :cond_1c

    .line 130
    .line 131
    if-eqz p7, :cond_15

    .line 132
    .line 133
    const/4 v11, 0x0

    .line 134
    :goto_4
    if-ge v11, v6, :cond_5

    .line 135
    .line 136
    move/from16 v21, v1

    .line 137
    .line 138
    const/4 v1, 0x0

    .line 139
    :goto_5
    if-ge v1, v7, :cond_4

    .line 140
    .line 141
    move/from16 p2, v1

    .line 142
    .line 143
    iget-object v1, v0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 144
    .line 145
    add-int v23, v21, v11

    .line 146
    .line 147
    aget-object v1, v1, v23

    .line 148
    .line 149
    add-int v23, v2, p2

    .line 150
    .line 151
    aget-boolean v1, v1, v23

    .line 152
    .line 153
    if-eqz v1, :cond_3

    .line 154
    .line 155
    move/from16 p2, v2

    .line 156
    .line 157
    move/from16 v23, v3

    .line 158
    .line 159
    move/from16 v25, v4

    .line 160
    .line 161
    move-object/from16 v26, v5

    .line 162
    .line 163
    move/from16 p1, v21

    .line 164
    .line 165
    const/16 v21, -0x1

    .line 166
    .line 167
    goto/16 :goto_17

    .line 168
    .line 169
    :cond_3
    add-int/lit8 v1, p2, 0x1

    .line 170
    .line 171
    goto :goto_5

    .line 172
    :cond_4
    add-int/lit8 v11, v11, 0x1

    .line 173
    .line 174
    move/from16 v1, v21

    .line 175
    .line 176
    goto :goto_4

    .line 177
    :cond_5
    move/from16 v21, v1

    .line 178
    .line 179
    if-lt v6, v8, :cond_6

    .line 180
    .line 181
    const/4 v1, 0x1

    .line 182
    goto :goto_6

    .line 183
    :cond_6
    const/4 v1, 0x0

    .line 184
    :goto_6
    if-lt v7, v9, :cond_7

    .line 185
    .line 186
    const/4 v11, 0x1

    .line 187
    goto :goto_7

    .line 188
    :cond_7
    const/4 v11, 0x0

    .line 189
    :goto_7
    move/from16 p2, v1

    .line 190
    .line 191
    move/from16 v23, v2

    .line 192
    .line 193
    move v2, v6

    .line 194
    move v1, v7

    .line 195
    const/16 v24, 0x1

    .line 196
    .line 197
    :goto_8
    if-eqz p2, :cond_9

    .line 198
    .line 199
    if-nez v11, :cond_8

    .line 200
    .line 201
    goto :goto_a

    .line 202
    :cond_8
    move v11, v1

    .line 203
    move/from16 v24, v2

    .line 204
    .line 205
    :goto_9
    move/from16 p8, v3

    .line 206
    .line 207
    goto/16 :goto_14

    .line 208
    .line 209
    :cond_9
    :goto_a
    if-eqz v24, :cond_e

    .line 210
    .line 211
    if-nez p2, :cond_e

    .line 212
    .line 213
    move/from16 p8, v3

    .line 214
    .line 215
    const/4 v3, 0x0

    .line 216
    :goto_b
    move/from16 v25, v1

    .line 217
    .line 218
    if-ge v3, v1, :cond_c

    .line 219
    .line 220
    add-int v1, v21, v2

    .line 221
    .line 222
    move/from16 v26, v3

    .line 223
    .line 224
    add-int/lit8 v3, p8, -0x1

    .line 225
    .line 226
    if-gt v1, v3, :cond_b

    .line 227
    .line 228
    iget-object v3, v0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 229
    .line 230
    aget-object v1, v3, v1

    .line 231
    .line 232
    add-int v3, v23, v26

    .line 233
    .line 234
    aget-boolean v1, v1, v3

    .line 235
    .line 236
    if-eqz v1, :cond_a

    .line 237
    .line 238
    goto :goto_c

    .line 239
    :cond_a
    add-int/lit8 v3, v26, 0x1

    .line 240
    .line 241
    move/from16 v1, v25

    .line 242
    .line 243
    goto :goto_b

    .line 244
    :cond_b
    :goto_c
    const/4 v1, 0x1

    .line 245
    goto :goto_d

    .line 246
    :cond_c
    move/from16 v1, p2

    .line 247
    .line 248
    :goto_d
    if-nez v1, :cond_d

    .line 249
    .line 250
    add-int/lit8 v2, v2, 0x1

    .line 251
    .line 252
    :cond_d
    :goto_e
    move v3, v2

    .line 253
    move/from16 v2, v25

    .line 254
    .line 255
    goto :goto_11

    .line 256
    :cond_e
    move/from16 v25, v1

    .line 257
    .line 258
    move/from16 p8, v3

    .line 259
    .line 260
    if-nez v11, :cond_12

    .line 261
    .line 262
    const/4 v1, 0x0

    .line 263
    :goto_f
    if-ge v1, v2, :cond_11

    .line 264
    .line 265
    add-int v3, v23, v25

    .line 266
    .line 267
    move/from16 v26, v1

    .line 268
    .line 269
    add-int/lit8 v1, v4, -0x1

    .line 270
    .line 271
    if-gt v3, v1, :cond_10

    .line 272
    .line 273
    iget-object v1, v0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 274
    .line 275
    add-int v27, v21, v26

    .line 276
    .line 277
    aget-object v1, v1, v27

    .line 278
    .line 279
    aget-boolean v1, v1, v3

    .line 280
    .line 281
    if-eqz v1, :cond_f

    .line 282
    .line 283
    goto :goto_10

    .line 284
    :cond_f
    add-int/lit8 v1, v26, 0x1

    .line 285
    .line 286
    goto :goto_f

    .line 287
    :cond_10
    :goto_10
    const/4 v11, 0x1

    .line 288
    :cond_11
    if-nez v11, :cond_12

    .line 289
    .line 290
    add-int/lit8 v1, v25, 0x1

    .line 291
    .line 292
    move v3, v2

    .line 293
    move v2, v1

    .line 294
    move/from16 v1, p2

    .line 295
    .line 296
    goto :goto_11

    .line 297
    :cond_12
    move/from16 v1, p2

    .line 298
    .line 299
    goto :goto_e

    .line 300
    :goto_11
    if-lt v3, v8, :cond_13

    .line 301
    .line 302
    const/16 v25, 0x1

    .line 303
    .line 304
    goto :goto_12

    .line 305
    :cond_13
    const/16 v25, 0x0

    .line 306
    .line 307
    :goto_12
    or-int v1, v1, v25

    .line 308
    .line 309
    if-lt v2, v9, :cond_14

    .line 310
    .line 311
    const/16 v25, 0x1

    .line 312
    .line 313
    goto :goto_13

    .line 314
    :cond_14
    const/16 v25, 0x0

    .line 315
    .line 316
    :goto_13
    or-int v11, v11, v25

    .line 317
    .line 318
    xor-int/lit8 v24, v24, 0x1

    .line 319
    .line 320
    move/from16 p2, v1

    .line 321
    .line 322
    move v1, v2

    .line 323
    move v2, v3

    .line 324
    move/from16 v3, p8

    .line 325
    .line 326
    goto/16 :goto_8

    .line 327
    .line 328
    :cond_15
    move/from16 v21, v1

    .line 329
    .line 330
    move/from16 v23, v2

    .line 331
    .line 332
    const/4 v11, -0x1

    .line 333
    const/16 v24, -0x1

    .line 334
    .line 335
    goto/16 :goto_9

    .line 336
    .line 337
    :goto_14
    const/4 v3, 0x1

    .line 338
    move v1, v4

    .line 339
    const/4 v4, 0x1

    .line 340
    move-object v2, v5

    .line 341
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->u:[I

    .line 342
    .line 343
    move/from16 v25, v1

    .line 344
    .line 345
    move-object/from16 p1, v2

    .line 346
    .line 347
    move/from16 v1, v21

    .line 348
    .line 349
    move/from16 v2, v23

    .line 350
    .line 351
    const/16 v21, -0x1

    .line 352
    .line 353
    move/from16 v23, p8

    .line 354
    .line 355
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->E(IIII[I)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v10}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 359
    .line 360
    .line 361
    move-result-object v0

    .line 362
    check-cast v0, Landroid/graphics/Rect;

    .line 363
    .line 364
    add-int v3, v1, v24

    .line 365
    .line 366
    add-int v4, v2, v11

    .line 367
    .line 368
    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/graphics/Rect;->set(IIII)V

    .line 369
    .line 370
    .line 371
    invoke-virtual/range {p1 .. p1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    .line 372
    .line 373
    .line 374
    move-result-object v3

    .line 375
    :cond_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 376
    .line 377
    .line 378
    move-result v4

    .line 379
    if-eqz v4, :cond_17

    .line 380
    .line 381
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 382
    .line 383
    .line 384
    move-result-object v4

    .line 385
    check-cast v4, Landroid/graphics/Rect;

    .line 386
    .line 387
    invoke-virtual {v4, v0}, Landroid/graphics/Rect;->contains(Landroid/graphics/Rect;)Z

    .line 388
    .line 389
    .line 390
    move-result v4

    .line 391
    if-eqz v4, :cond_16

    .line 392
    .line 393
    const/4 v4, 0x1

    .line 394
    :goto_15
    move-object/from16 v3, p1

    .line 395
    .line 396
    goto :goto_16

    .line 397
    :cond_17
    const/4 v4, 0x0

    .line 398
    goto :goto_15

    .line 399
    :goto_16
    invoke-virtual {v3, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 400
    .line 401
    .line 402
    aget v26, v5, v22

    .line 403
    .line 404
    move/from16 p1, v1

    .line 405
    .line 406
    sub-int v1, v26, v12

    .line 407
    .line 408
    move/from16 p2, v2

    .line 409
    .line 410
    int-to-double v1, v1

    .line 411
    aget v5, v5, v20

    .line 412
    .line 413
    sub-int/2addr v5, v13

    .line 414
    move-object/from16 v26, v3

    .line 415
    .line 416
    move/from16 p8, v4

    .line 417
    .line 418
    int-to-double v3, v5

    .line 419
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->hypot(DD)D

    .line 420
    .line 421
    .line 422
    move-result-wide v1

    .line 423
    cmpg-double v3, v1, v18

    .line 424
    .line 425
    if-gtz v3, :cond_18

    .line 426
    .line 427
    if-eqz p8, :cond_19

    .line 428
    .line 429
    :cond_18
    invoke-virtual {v0, v15}, Landroid/graphics/Rect;->contains(Landroid/graphics/Rect;)Z

    .line 430
    .line 431
    .line 432
    move-result v3

    .line 433
    if-eqz v3, :cond_1b

    .line 434
    .line 435
    :cond_19
    aput p1, v14, v22

    .line 436
    .line 437
    aput p2, v14, v20

    .line 438
    .line 439
    if-eqz p9, :cond_1a

    .line 440
    .line 441
    aput v24, p9, v22

    .line 442
    .line 443
    aput v11, p9, v20

    .line 444
    .line 445
    :cond_1a
    invoke-virtual {v15, v0}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 446
    .line 447
    .line 448
    move-wide/from16 v18, v1

    .line 449
    .line 450
    :cond_1b
    :goto_17
    add-int/lit8 v1, p1, 0x1

    .line 451
    .line 452
    move-object/from16 v0, p0

    .line 453
    .line 454
    move/from16 v2, p2

    .line 455
    .line 456
    move/from16 v3, v23

    .line 457
    .line 458
    move/from16 v4, v25

    .line 459
    .line 460
    move-object/from16 v5, v26

    .line 461
    .line 462
    goto/16 :goto_3

    .line 463
    .line 464
    :cond_1c
    move/from16 p2, v2

    .line 465
    .line 466
    move/from16 v23, v3

    .line 467
    .line 468
    move/from16 v25, v4

    .line 469
    .line 470
    move-object/from16 v26, v5

    .line 471
    .line 472
    const/16 v21, -0x1

    .line 473
    .line 474
    add-int/lit8 v2, p2, 0x1

    .line 475
    .line 476
    move-object/from16 v0, p0

    .line 477
    .line 478
    const/4 v1, -0x1

    .line 479
    goto/16 :goto_2

    .line 480
    .line 481
    :cond_1d
    move-object/from16 v26, v5

    .line 482
    .line 483
    const/16 v21, -0x1

    .line 484
    .line 485
    const/16 v22, 0x0

    .line 486
    .line 487
    cmpl-double v0, v18, v16

    .line 488
    .line 489
    if-nez v0, :cond_1e

    .line 490
    .line 491
    aput v21, v14, v22

    .line 492
    .line 493
    aput v21, v14, v20

    .line 494
    .line 495
    :cond_1e
    invoke-static/range {v26 .. v26}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    :goto_18
    invoke-virtual/range {v26 .. v26}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 499
    .line 500
    .line 501
    move-result v0

    .line 502
    if-nez v0, :cond_1f

    .line 503
    .line 504
    invoke-virtual/range {v26 .. v26}, Ljava/util/Stack;->pop()Ljava/lang/Object;

    .line 505
    .line 506
    .line 507
    move-result-object v0

    .line 508
    check-cast v0, Landroid/graphics/Rect;

    .line 509
    .line 510
    invoke-virtual {v10, v0}, Ljava/util/Stack;->push(Ljava/lang/Object;)Ljava/lang/Object;

    .line 511
    .line 512
    .line 513
    goto :goto_18

    .line 514
    :cond_1f
    aget v0, v14, v22

    .line 515
    .line 516
    aget v0, v14, v20

    .line 517
    .line 518
    :cond_20
    :goto_19
    return-object v14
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
.end method

.method public final removeAllViews()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 4
    .line 5
    if-ge v1, v2, :cond_1

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_1
    iget v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 9
    .line 10
    if-ge v2, v3, :cond_0

    .line 11
    .line 12
    iget-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 13
    .line 14
    aget-object v3, v3, v1

    .line 15
    .line 16
    aput-boolean v0, v3, v2

    .line 17
    .line 18
    add-int/lit8 v2, v2, 0x1

    .line 19
    .line 20
    goto :goto_1

    .line 21
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 27
    .line 28
    .line 29
    return-void
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final removeAllViewsInLayout()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-lez v1, :cond_2

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    iget v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 12
    .line 13
    if-ge v2, v3, :cond_1

    .line 14
    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_1
    iget v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 17
    .line 18
    if-ge v3, v4, :cond_0

    .line 19
    .line 20
    iget-object v4, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 21
    .line 22
    aget-object v4, v4, v2

    .line 23
    .line 24
    aput-boolean v1, v4, v3

    .line 25
    .line 26
    add-int/lit8 v3, v3, 0x1

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_1
    invoke-virtual {v0}, Landroid/view/ViewGroup;->removeAllViewsInLayout()V

    .line 33
    .line 34
    .line 35
    :cond_2
    return-void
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
.end method

.method public final removeView(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/CellLayout;->x(Landroid/view/View;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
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

.method public final removeViewAt(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/CellLayout;->x(Landroid/view/View;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeViewAt(I)V

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final removeViewInLayout(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/CellLayout;->x(Landroid/view/View;)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/view/ViewGroup;->removeViewInLayout(Landroid/view/View;)V

    .line 10
    .line 11
    .line 12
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

.method public final removeViews(II)V
    .locals 3

    .line 1
    move v0, p1

    .line 2
    :goto_0
    add-int v1, p1, p2

    .line 3
    .line 4
    iget-object v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 5
    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/CellLayout;->x(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v2, p1, p2}, Landroid/view/ViewGroup;->removeViews(II)V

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

.method public final removeViewsInLayout(II)V
    .locals 3

    .line 1
    move v0, p1

    .line 2
    :goto_0
    add-int v1, p1, p2

    .line 3
    .line 4
    iget-object v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 5
    .line 6
    if-ge v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/CellLayout;->x(Landroid/view/View;)V

    .line 13
    .line 14
    .line 15
    add-int/lit8 v0, v0, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v2, p1, p2}, Landroid/view/ViewGroup;->removeViewsInLayout(II)V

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

.method public final s(IIIIII[ILandroid/view/View;ZLcom/anagh/openliquid/internal/K;)Lcom/anagh/openliquid/internal/K;
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v10, p4

    .line 4
    .line 5
    move-object/from16 v11, p8

    .line 6
    .line 7
    move-object/from16 v12, p10

    .line 8
    .line 9
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-virtual {v0, v12}, Lcom/anagh/openliquid/internal/CellLayout;->k(Lcom/anagh/openliquid/internal/K;)V

    .line 16
    .line 17
    .line 18
    iget-object v1, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 19
    .line 20
    const/4 v13, 0x0

    .line 21
    const/4 v2, 0x0

    .line 22
    :goto_0
    iget v3, v0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 23
    .line 24
    if-ge v2, v3, :cond_1

    .line 25
    .line 26
    iget v3, v0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 27
    .line 28
    if-ltz v3, :cond_0

    .line 29
    .line 30
    iget-object v4, v0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 31
    .line 32
    aget-object v4, v4, v2

    .line 33
    .line 34
    aget-object v5, v1, v2

    .line 35
    .line 36
    invoke-static {v4, v13, v5, v13, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 37
    .line 38
    .line 39
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    const/4 v14, 0x2

    .line 43
    new-array v8, v14, [I

    .line 44
    .line 45
    const/4 v7, 0x0

    .line 46
    const/4 v9, 0x0

    .line 47
    move/from16 v5, p5

    .line 48
    .line 49
    move/from16 v6, p6

    .line 50
    .line 51
    move/from16 v1, p1

    .line 52
    .line 53
    move/from16 v2, p2

    .line 54
    .line 55
    move/from16 v3, p5

    .line 56
    .line 57
    move/from16 v4, p6

    .line 58
    .line 59
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/CellLayout;->r(IIIIIIZ[I[I)[I

    .line 60
    .line 61
    .line 62
    move-result-object v9

    .line 63
    move v15, v3

    .line 64
    aget v1, v9, v13

    .line 65
    .line 66
    const/4 v7, 0x1

    .line 67
    aget v2, v9, v7

    .line 68
    .line 69
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    if-ltz v1, :cond_2

    .line 76
    .line 77
    if-gez v2, :cond_3

    .line 78
    .line 79
    :cond_2
    move-object/from16 v16, v9

    .line 80
    .line 81
    const/16 v17, 0x0

    .line 82
    .line 83
    const/16 v18, 0x1

    .line 84
    .line 85
    move/from16 v9, p6

    .line 86
    .line 87
    goto/16 :goto_f

    .line 88
    .line 89
    :cond_3
    iget-object v3, v0, Lcom/anagh/openliquid/internal/CellLayout;->R:Ljava/util/ArrayList;

    .line 90
    .line 91
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 92
    .line 93
    .line 94
    add-int v4, v1, v15

    .line 95
    .line 96
    add-int v5, v2, p6

    .line 97
    .line 98
    iget-object v8, v0, Lcom/anagh/openliquid/internal/CellLayout;->S:Landroid/graphics/Rect;

    .line 99
    .line 100
    invoke-virtual {v8, v1, v2, v4, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 101
    .line 102
    .line 103
    if-eqz v11, :cond_4

    .line 104
    .line 105
    iget-object v6, v12, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 106
    .line 107
    invoke-virtual {v6, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    check-cast v6, Lcom/anagh/openliquid/internal/I;

    .line 112
    .line 113
    if-eqz v6, :cond_4

    .line 114
    .line 115
    iput v1, v6, Lcom/anagh/openliquid/internal/I;->a:I

    .line 116
    .line 117
    iput v2, v6, Lcom/anagh/openliquid/internal/I;->b:I

    .line 118
    .line 119
    :cond_4
    new-instance v6, Landroid/graphics/Rect;

    .line 120
    .line 121
    invoke-direct {v6, v1, v2, v4, v5}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 122
    .line 123
    .line 124
    new-instance v1, Landroid/graphics/Rect;

    .line 125
    .line 126
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 127
    .line 128
    .line 129
    iget-object v2, v12, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 130
    .line 131
    invoke-virtual {v2}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 132
    .line 133
    .line 134
    move-result-object v2

    .line 135
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 136
    .line 137
    .line 138
    move-result-object v2

    .line 139
    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    iget-object v5, v12, Lcom/anagh/openliquid/internal/K;->a:Ljava/util/HashMap;

    .line 144
    .line 145
    if-eqz v4, :cond_8

    .line 146
    .line 147
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v4

    .line 151
    check-cast v4, Landroid/view/View;

    .line 152
    .line 153
    if-ne v4, v11, :cond_5

    .line 154
    .line 155
    goto :goto_1

    .line 156
    :cond_5
    invoke-virtual {v5, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    .line 158
    .line 159
    move-result-object v5

    .line 160
    check-cast v5, Lcom/anagh/openliquid/internal/I;

    .line 161
    .line 162
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 163
    .line 164
    .line 165
    move-result-object v16

    .line 166
    const/16 v17, 0x0

    .line 167
    .line 168
    move-object/from16 v13, v16

    .line 169
    .line 170
    check-cast v13, Lcom/anagh/openliquid/internal/L;

    .line 171
    .line 172
    iget v14, v5, Lcom/anagh/openliquid/internal/I;->a:I

    .line 173
    .line 174
    const/16 v18, 0x1

    .line 175
    .line 176
    iget v7, v5, Lcom/anagh/openliquid/internal/I;->b:I

    .line 177
    .line 178
    move-object/from16 v19, v2

    .line 179
    .line 180
    iget v2, v5, Lcom/anagh/openliquid/internal/I;->c:I

    .line 181
    .line 182
    add-int/2addr v2, v14

    .line 183
    iget v5, v5, Lcom/anagh/openliquid/internal/I;->d:I

    .line 184
    .line 185
    add-int/2addr v5, v7

    .line 186
    invoke-virtual {v1, v14, v7, v2, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 187
    .line 188
    .line 189
    invoke-static {v6, v1}, Landroid/graphics/Rect;->intersects(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z

    .line 190
    .line 191
    .line 192
    move-result v2

    .line 193
    if-eqz v2, :cond_7

    .line 194
    .line 195
    iget-boolean v2, v13, Lcom/anagh/openliquid/internal/L;->j:Z

    .line 196
    .line 197
    if-nez v2, :cond_6

    .line 198
    .line 199
    move-object/from16 v16, v9

    .line 200
    .line 201
    const/4 v7, 0x0

    .line 202
    :goto_2
    move/from16 v9, p6

    .line 203
    .line 204
    goto/16 :goto_10

    .line 205
    .line 206
    :cond_6
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 207
    .line 208
    .line 209
    :cond_7
    move-object/from16 v2, v19

    .line 210
    .line 211
    const/4 v7, 0x1

    .line 212
    const/4 v13, 0x0

    .line 213
    const/4 v14, 0x2

    .line 214
    goto :goto_1

    .line 215
    :cond_8
    const/16 v17, 0x0

    .line 216
    .line 217
    const/16 v18, 0x1

    .line 218
    .line 219
    new-instance v1, Ljava/util/ArrayList;

    .line 220
    .line 221
    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 222
    .line 223
    .line 224
    iput-object v1, v12, Lcom/anagh/openliquid/internal/K;->d:Ljava/util/ArrayList;

    .line 225
    .line 226
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    iget-object v2, v0, Lcom/anagh/openliquid/internal/CellLayout;->S:Landroid/graphics/Rect;

    .line 230
    .line 231
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    aget v1, p7, v17

    .line 241
    .line 242
    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    aget v4, p7, v18

    .line 247
    .line 248
    invoke-static {v4}, Ljava/lang/Math;->abs(I)I

    .line 249
    .line 250
    .line 251
    move-result v4

    .line 252
    add-int/2addr v4, v1

    .line 253
    const/4 v6, 0x1

    .line 254
    if-le v4, v6, :cond_d

    .line 255
    .line 256
    aget v7, p7, v6

    .line 257
    .line 258
    aput v17, p7, v6

    .line 259
    .line 260
    move-object v1, v3

    .line 261
    move-object v4, v11

    .line 262
    move-object/from16 v3, p7

    .line 263
    .line 264
    move-object v11, v5

    .line 265
    move-object v5, v12

    .line 266
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->D(Ljava/util/ArrayList;Landroid/graphics/Rect;[ILandroid/view/View;Lcom/anagh/openliquid/internal/K;)Z

    .line 267
    .line 268
    .line 269
    move-result v12

    .line 270
    if-eqz v12, :cond_9

    .line 271
    .line 272
    :goto_3
    move-object/from16 v0, p0

    .line 273
    .line 274
    goto/16 :goto_4

    .line 275
    .line 276
    :cond_9
    aput v7, p7, v6

    .line 277
    .line 278
    aget v7, p7, v17

    .line 279
    .line 280
    aput v17, p7, v17

    .line 281
    .line 282
    move-object/from16 v0, p0

    .line 283
    .line 284
    move-object/from16 v3, p7

    .line 285
    .line 286
    move-object/from16 v4, p8

    .line 287
    .line 288
    move-object/from16 v5, p10

    .line 289
    .line 290
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->D(Ljava/util/ArrayList;Landroid/graphics/Rect;[ILandroid/view/View;Lcom/anagh/openliquid/internal/K;)Z

    .line 291
    .line 292
    .line 293
    move-result v12

    .line 294
    if-eqz v12, :cond_a

    .line 295
    .line 296
    goto :goto_3

    .line 297
    :cond_a
    aput v7, p7, v17

    .line 298
    .line 299
    mul-int/lit8 v7, v7, -0x1

    .line 300
    .line 301
    aput v7, p7, v17

    .line 302
    .line 303
    aget v0, p7, v6

    .line 304
    .line 305
    mul-int/lit8 v7, v0, -0x1

    .line 306
    .line 307
    aput v7, p7, v6

    .line 308
    .line 309
    aput v17, p7, v6

    .line 310
    .line 311
    move-object/from16 v0, p0

    .line 312
    .line 313
    move-object/from16 v3, p7

    .line 314
    .line 315
    move-object/from16 v4, p8

    .line 316
    .line 317
    move-object/from16 v5, p10

    .line 318
    .line 319
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->D(Ljava/util/ArrayList;Landroid/graphics/Rect;[ILandroid/view/View;Lcom/anagh/openliquid/internal/K;)Z

    .line 320
    .line 321
    .line 322
    move-result v12

    .line 323
    if-eqz v12, :cond_b

    .line 324
    .line 325
    goto :goto_3

    .line 326
    :cond_b
    aput v7, p7, v6

    .line 327
    .line 328
    aget v7, p7, v17

    .line 329
    .line 330
    aput v17, p7, v17

    .line 331
    .line 332
    move-object/from16 v0, p0

    .line 333
    .line 334
    move-object/from16 v3, p7

    .line 335
    .line 336
    move-object/from16 v4, p8

    .line 337
    .line 338
    move-object/from16 v5, p10

    .line 339
    .line 340
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->D(Ljava/util/ArrayList;Landroid/graphics/Rect;[ILandroid/view/View;Lcom/anagh/openliquid/internal/K;)Z

    .line 341
    .line 342
    .line 343
    move-result v2

    .line 344
    if-eqz v2, :cond_c

    .line 345
    .line 346
    goto :goto_3

    .line 347
    :cond_c
    aput v7, p7, v17

    .line 348
    .line 349
    mul-int/lit8 v7, v7, -0x1

    .line 350
    .line 351
    aput v7, p7, v17

    .line 352
    .line 353
    aget v0, p7, v6

    .line 354
    .line 355
    mul-int/lit8 v0, v0, -0x1

    .line 356
    .line 357
    aput v0, p7, v6

    .line 358
    .line 359
    move-object/from16 v0, p0

    .line 360
    .line 361
    move-object v12, v1

    .line 362
    goto/16 :goto_5

    .line 363
    .line 364
    :cond_d
    move-object v1, v3

    .line 365
    move-object v4, v11

    .line 366
    move-object/from16 v3, p7

    .line 367
    .line 368
    move-object v11, v5

    .line 369
    move-object v5, v12

    .line 370
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->D(Ljava/util/ArrayList;Landroid/graphics/Rect;[ILandroid/view/View;Lcom/anagh/openliquid/internal/K;)Z

    .line 371
    .line 372
    .line 373
    move-result v7

    .line 374
    if-eqz v7, :cond_e

    .line 375
    .line 376
    goto :goto_3

    .line 377
    :cond_e
    aget v0, p7, v17

    .line 378
    .line 379
    mul-int/lit8 v0, v0, -0x1

    .line 380
    .line 381
    aput v0, p7, v17

    .line 382
    .line 383
    aget v0, p7, v6

    .line 384
    .line 385
    mul-int/lit8 v0, v0, -0x1

    .line 386
    .line 387
    aput v0, p7, v6

    .line 388
    .line 389
    move-object/from16 v0, p0

    .line 390
    .line 391
    move-object/from16 v3, p7

    .line 392
    .line 393
    move-object/from16 v4, p8

    .line 394
    .line 395
    move-object/from16 v5, p10

    .line 396
    .line 397
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->D(Ljava/util/ArrayList;Landroid/graphics/Rect;[ILandroid/view/View;Lcom/anagh/openliquid/internal/K;)Z

    .line 398
    .line 399
    .line 400
    move-result v7

    .line 401
    if-eqz v7, :cond_f

    .line 402
    .line 403
    goto/16 :goto_3

    .line 404
    .line 405
    :cond_f
    aget v0, p7, v17

    .line 406
    .line 407
    mul-int/lit8 v0, v0, -0x1

    .line 408
    .line 409
    aput v0, p7, v17

    .line 410
    .line 411
    aget v3, p7, v6

    .line 412
    .line 413
    mul-int/lit8 v3, v3, -0x1

    .line 414
    .line 415
    aput v3, p7, v6

    .line 416
    .line 417
    aput v0, p7, v6

    .line 418
    .line 419
    aput v3, p7, v17

    .line 420
    .line 421
    move-object/from16 v0, p0

    .line 422
    .line 423
    move-object/from16 v3, p7

    .line 424
    .line 425
    move-object/from16 v4, p8

    .line 426
    .line 427
    move-object/from16 v5, p10

    .line 428
    .line 429
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->D(Ljava/util/ArrayList;Landroid/graphics/Rect;[ILandroid/view/View;Lcom/anagh/openliquid/internal/K;)Z

    .line 430
    .line 431
    .line 432
    move-result v7

    .line 433
    if-eqz v7, :cond_10

    .line 434
    .line 435
    goto/16 :goto_3

    .line 436
    .line 437
    :cond_10
    aget v0, p7, v17

    .line 438
    .line 439
    mul-int/lit8 v0, v0, -0x1

    .line 440
    .line 441
    aput v0, p7, v17

    .line 442
    .line 443
    aget v0, p7, v6

    .line 444
    .line 445
    mul-int/lit8 v0, v0, -0x1

    .line 446
    .line 447
    aput v0, p7, v6

    .line 448
    .line 449
    move-object/from16 v0, p0

    .line 450
    .line 451
    move-object/from16 v3, p7

    .line 452
    .line 453
    move-object/from16 v4, p8

    .line 454
    .line 455
    move-object/from16 v5, p10

    .line 456
    .line 457
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/CellLayout;->D(Ljava/util/ArrayList;Landroid/graphics/Rect;[ILandroid/view/View;Lcom/anagh/openliquid/internal/K;)Z

    .line 458
    .line 459
    .line 460
    move-result v2

    .line 461
    move-object v12, v1

    .line 462
    if-eqz v2, :cond_11

    .line 463
    .line 464
    :goto_4
    move-object/from16 v16, v9

    .line 465
    .line 466
    const/4 v7, 0x1

    .line 467
    const/16 v18, 0x1

    .line 468
    .line 469
    goto/16 :goto_2

    .line 470
    .line 471
    :cond_11
    aget v1, p7, v17

    .line 472
    .line 473
    mul-int/lit8 v1, v1, -0x1

    .line 474
    .line 475
    aput v1, p7, v17

    .line 476
    .line 477
    aget v2, p7, v6

    .line 478
    .line 479
    mul-int/lit8 v2, v2, -0x1

    .line 480
    .line 481
    aput v2, p7, v6

    .line 482
    .line 483
    aput v1, p7, v6

    .line 484
    .line 485
    aput v2, p7, v17

    .line 486
    .line 487
    :goto_5
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 488
    .line 489
    .line 490
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 491
    .line 492
    .line 493
    invoke-static/range {p8 .. p8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 494
    .line 495
    .line 496
    invoke-static/range {p10 .. p10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 497
    .line 498
    .line 499
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 500
    .line 501
    .line 502
    move-result v1

    .line 503
    iget-object v13, v0, Lcom/anagh/openliquid/internal/CellLayout;->v:[I

    .line 504
    .line 505
    if-nez v1, :cond_12

    .line 506
    .line 507
    move-object/from16 v19, v8

    .line 508
    .line 509
    move-object/from16 v16, v9

    .line 510
    .line 511
    const/4 v7, 0x1

    .line 512
    const/16 v18, 0x1

    .line 513
    .line 514
    move/from16 v9, p6

    .line 515
    .line 516
    goto/16 :goto_c

    .line 517
    .line 518
    :cond_12
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 519
    .line 520
    .line 521
    move-result v1

    .line 522
    const/4 v2, 0x0

    .line 523
    move-object v14, v2

    .line 524
    const/4 v2, 0x0

    .line 525
    :goto_6
    if-ge v2, v1, :cond_14

    .line 526
    .line 527
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 528
    .line 529
    .line 530
    move-result-object v3

    .line 531
    add-int/lit8 v2, v2, 0x1

    .line 532
    .line 533
    check-cast v3, Landroid/view/View;

    .line 534
    .line 535
    invoke-virtual {v11, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 536
    .line 537
    .line 538
    move-result-object v3

    .line 539
    check-cast v3, Lcom/anagh/openliquid/internal/I;

    .line 540
    .line 541
    if-nez v14, :cond_13

    .line 542
    .line 543
    new-instance v4, Landroid/graphics/Rect;

    .line 544
    .line 545
    iget v5, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 546
    .line 547
    iget v6, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 548
    .line 549
    iget v7, v3, Lcom/anagh/openliquid/internal/I;->c:I

    .line 550
    .line 551
    add-int/2addr v7, v5

    .line 552
    iget v3, v3, Lcom/anagh/openliquid/internal/I;->d:I

    .line 553
    .line 554
    add-int/2addr v3, v6

    .line 555
    invoke-direct {v4, v5, v6, v7, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 556
    .line 557
    .line 558
    move-object v14, v4

    .line 559
    goto :goto_6

    .line 560
    :cond_13
    iget v4, v3, Lcom/anagh/openliquid/internal/I;->a:I

    .line 561
    .line 562
    iget v5, v3, Lcom/anagh/openliquid/internal/I;->b:I

    .line 563
    .line 564
    iget v6, v3, Lcom/anagh/openliquid/internal/I;->c:I

    .line 565
    .line 566
    add-int/2addr v6, v4

    .line 567
    iget v3, v3, Lcom/anagh/openliquid/internal/I;->d:I

    .line 568
    .line 569
    add-int/2addr v3, v5

    .line 570
    invoke-virtual {v14, v4, v5, v6, v3}, Landroid/graphics/Rect;->union(IIII)V

    .line 571
    .line 572
    .line 573
    goto :goto_6

    .line 574
    :cond_14
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 575
    .line 576
    .line 577
    move-result v7

    .line 578
    const/4 v1, 0x0

    .line 579
    :goto_7
    if-ge v1, v7, :cond_15

    .line 580
    .line 581
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object v2

    .line 585
    add-int/lit8 v19, v1, 0x1

    .line 586
    .line 587
    check-cast v2, Landroid/view/View;

    .line 588
    .line 589
    invoke-virtual {v11, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 590
    .line 591
    .line 592
    move-result-object v1

    .line 593
    check-cast v1, Lcom/anagh/openliquid/internal/I;

    .line 594
    .line 595
    iget v2, v1, Lcom/anagh/openliquid/internal/I;->a:I

    .line 596
    .line 597
    move v3, v2

    .line 598
    iget v2, v1, Lcom/anagh/openliquid/internal/I;->b:I

    .line 599
    .line 600
    move v4, v3

    .line 601
    iget v3, v1, Lcom/anagh/openliquid/internal/I;->c:I

    .line 602
    .line 603
    iget v1, v1, Lcom/anagh/openliquid/internal/I;->d:I

    .line 604
    .line 605
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 606
    .line 607
    const/4 v6, 0x0

    .line 608
    move/from16 v22, v4

    .line 609
    .line 610
    move v4, v1

    .line 611
    move/from16 v1, v22

    .line 612
    .line 613
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 614
    .line 615
    .line 616
    move-object/from16 v0, p0

    .line 617
    .line 618
    move/from16 v1, v19

    .line 619
    .line 620
    goto :goto_7

    .line 621
    :cond_15
    invoke-virtual {v14}, Landroid/graphics/Rect;->width()I

    .line 622
    .line 623
    .line 624
    move-result v0

    .line 625
    invoke-virtual {v14}, Landroid/graphics/Rect;->height()I

    .line 626
    .line 627
    .line 628
    move-result v1

    .line 629
    const/4 v2, 0x2

    .line 630
    new-array v2, v2, [I

    .line 631
    .line 632
    const/16 v18, 0x1

    .line 633
    .line 634
    aput v1, v2, v18

    .line 635
    .line 636
    aput v0, v2, v17

    .line 637
    .line 638
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 639
    .line 640
    invoke-static {v0, v2}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 641
    .line 642
    .line 643
    move-result-object v0

    .line 644
    move-object v5, v0

    .line 645
    check-cast v5, [[Z

    .line 646
    .line 647
    iget v7, v14, Landroid/graphics/Rect;->top:I

    .line 648
    .line 649
    iget v0, v14, Landroid/graphics/Rect;->left:I

    .line 650
    .line 651
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 652
    .line 653
    .line 654
    move-result v1

    .line 655
    const/4 v2, 0x0

    .line 656
    :goto_8
    if-ge v2, v1, :cond_16

    .line 657
    .line 658
    invoke-virtual {v12, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    move-result-object v3

    .line 662
    add-int/lit8 v16, v2, 0x1

    .line 663
    .line 664
    check-cast v3, Landroid/view/View;

    .line 665
    .line 666
    invoke-virtual {v11, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 667
    .line 668
    .line 669
    move-result-object v2

    .line 670
    check-cast v2, Lcom/anagh/openliquid/internal/I;

    .line 671
    .line 672
    iget v3, v2, Lcom/anagh/openliquid/internal/I;->a:I

    .line 673
    .line 674
    sub-int/2addr v3, v0

    .line 675
    iget v4, v2, Lcom/anagh/openliquid/internal/I;->b:I

    .line 676
    .line 677
    sub-int/2addr v4, v7

    .line 678
    move v6, v1

    .line 679
    move v1, v3

    .line 680
    iget v3, v2, Lcom/anagh/openliquid/internal/I;->c:I

    .line 681
    .line 682
    iget v2, v2, Lcom/anagh/openliquid/internal/I;->d:I

    .line 683
    .line 684
    move/from16 v19, v6

    .line 685
    .line 686
    const/4 v6, 0x1

    .line 687
    move/from16 v20, v4

    .line 688
    .line 689
    move v4, v2

    .line 690
    move/from16 v2, v20

    .line 691
    .line 692
    move/from16 v20, v19

    .line 693
    .line 694
    move/from16 v19, v0

    .line 695
    .line 696
    move-object/from16 v0, p0

    .line 697
    .line 698
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 699
    .line 700
    .line 701
    move/from16 v2, v16

    .line 702
    .line 703
    move/from16 v0, v19

    .line 704
    .line 705
    move/from16 v1, v20

    .line 706
    .line 707
    goto :goto_8

    .line 708
    :cond_16
    move-object/from16 v0, p0

    .line 709
    .line 710
    move-object v7, v5

    .line 711
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 712
    .line 713
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    iget v1, v8, Landroid/graphics/Rect;->left:I

    .line 717
    .line 718
    iget v2, v8, Landroid/graphics/Rect;->top:I

    .line 719
    .line 720
    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    .line 721
    .line 722
    .line 723
    move-result v3

    .line 724
    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    .line 725
    .line 726
    .line 727
    move-result v4

    .line 728
    const/4 v6, 0x1

    .line 729
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 730
    .line 731
    .line 732
    iget v1, v14, Landroid/graphics/Rect;->left:I

    .line 733
    .line 734
    iget v2, v14, Landroid/graphics/Rect;->top:I

    .line 735
    .line 736
    invoke-virtual {v14}, Landroid/graphics/Rect;->width()I

    .line 737
    .line 738
    .line 739
    move-result v3

    .line 740
    invoke-virtual {v14}, Landroid/graphics/Rect;->height()I

    .line 741
    .line 742
    .line 743
    move-result v4

    .line 744
    iget-object v6, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 745
    .line 746
    move-object v5, v8

    .line 747
    iget-object v8, v0, Lcom/anagh/openliquid/internal/CellLayout;->v:[I

    .line 748
    .line 749
    move-object/from16 v19, v5

    .line 750
    .line 751
    move-object/from16 v16, v9

    .line 752
    .line 753
    move/from16 v9, p6

    .line 754
    .line 755
    move-object/from16 v5, p7

    .line 756
    .line 757
    invoke-virtual/range {v0 .. v8}, Lcom/anagh/openliquid/internal/CellLayout;->q(IIII[I[[Z[[Z[I)V

    .line 758
    .line 759
    .line 760
    aget v1, v13, v17

    .line 761
    .line 762
    if-ltz v1, :cond_18

    .line 763
    .line 764
    aget v2, v13, v18

    .line 765
    .line 766
    if-ltz v2, :cond_18

    .line 767
    .line 768
    iget v3, v14, Landroid/graphics/Rect;->left:I

    .line 769
    .line 770
    sub-int/2addr v1, v3

    .line 771
    iget v3, v14, Landroid/graphics/Rect;->top:I

    .line 772
    .line 773
    sub-int/2addr v2, v3

    .line 774
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 775
    .line 776
    .line 777
    move-result v3

    .line 778
    const/4 v4, 0x0

    .line 779
    :goto_9
    if-ge v4, v3, :cond_17

    .line 780
    .line 781
    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 782
    .line 783
    .line 784
    move-result-object v5

    .line 785
    add-int/lit8 v4, v4, 0x1

    .line 786
    .line 787
    check-cast v5, Landroid/view/View;

    .line 788
    .line 789
    invoke-virtual {v11, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 790
    .line 791
    .line 792
    move-result-object v5

    .line 793
    check-cast v5, Lcom/anagh/openliquid/internal/I;

    .line 794
    .line 795
    iget v6, v5, Lcom/anagh/openliquid/internal/I;->a:I

    .line 796
    .line 797
    add-int/2addr v6, v1

    .line 798
    iput v6, v5, Lcom/anagh/openliquid/internal/I;->a:I

    .line 799
    .line 800
    iget v6, v5, Lcom/anagh/openliquid/internal/I;->b:I

    .line 801
    .line 802
    add-int/2addr v6, v2

    .line 803
    iput v6, v5, Lcom/anagh/openliquid/internal/I;->b:I

    .line 804
    .line 805
    goto :goto_9

    .line 806
    :cond_17
    const/4 v7, 0x1

    .line 807
    goto :goto_a

    .line 808
    :cond_18
    const/4 v7, 0x0

    .line 809
    :goto_a
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 810
    .line 811
    .line 812
    move-result v8

    .line 813
    const/4 v1, 0x0

    .line 814
    :goto_b
    if-ge v1, v8, :cond_19

    .line 815
    .line 816
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 817
    .line 818
    .line 819
    move-result-object v2

    .line 820
    add-int/lit8 v14, v1, 0x1

    .line 821
    .line 822
    check-cast v2, Landroid/view/View;

    .line 823
    .line 824
    invoke-virtual {v11, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 825
    .line 826
    .line 827
    move-result-object v1

    .line 828
    check-cast v1, Lcom/anagh/openliquid/internal/I;

    .line 829
    .line 830
    iget v2, v1, Lcom/anagh/openliquid/internal/I;->a:I

    .line 831
    .line 832
    move v3, v2

    .line 833
    iget v2, v1, Lcom/anagh/openliquid/internal/I;->b:I

    .line 834
    .line 835
    move v4, v3

    .line 836
    iget v3, v1, Lcom/anagh/openliquid/internal/I;->c:I

    .line 837
    .line 838
    iget v1, v1, Lcom/anagh/openliquid/internal/I;->d:I

    .line 839
    .line 840
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 841
    .line 842
    const/4 v6, 0x1

    .line 843
    move/from16 v22, v4

    .line 844
    .line 845
    move v4, v1

    .line 846
    move/from16 v1, v22

    .line 847
    .line 848
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 849
    .line 850
    .line 851
    move v1, v14

    .line 852
    goto :goto_b

    .line 853
    :cond_19
    :goto_c
    if-eqz v7, :cond_1b

    .line 854
    .line 855
    :cond_1a
    const/4 v7, 0x1

    .line 856
    goto/16 :goto_10

    .line 857
    .line 858
    :cond_1b
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 859
    .line 860
    .line 861
    move-result v14

    .line 862
    const/4 v1, 0x0

    .line 863
    :goto_d
    if-ge v1, v14, :cond_1a

    .line 864
    .line 865
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v2

    .line 869
    add-int/lit8 v20, v1, 0x1

    .line 870
    .line 871
    check-cast v2, Landroid/view/View;

    .line 872
    .line 873
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 874
    .line 875
    .line 876
    invoke-static/range {v19 .. v19}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 877
    .line 878
    .line 879
    invoke-static/range {p10 .. p10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 880
    .line 881
    .line 882
    invoke-virtual {v11, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 883
    .line 884
    .line 885
    move-result-object v1

    .line 886
    move-object v7, v1

    .line 887
    check-cast v7, Lcom/anagh/openliquid/internal/I;

    .line 888
    .line 889
    iget v1, v7, Lcom/anagh/openliquid/internal/I;->a:I

    .line 890
    .line 891
    iget v2, v7, Lcom/anagh/openliquid/internal/I;->b:I

    .line 892
    .line 893
    iget v3, v7, Lcom/anagh/openliquid/internal/I;->c:I

    .line 894
    .line 895
    iget v4, v7, Lcom/anagh/openliquid/internal/I;->d:I

    .line 896
    .line 897
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 898
    .line 899
    const/4 v6, 0x0

    .line 900
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 901
    .line 902
    .line 903
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 904
    .line 905
    invoke-static/range {v19 .. v19}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 906
    .line 907
    .line 908
    move-object/from16 v8, v19

    .line 909
    .line 910
    iget v1, v8, Landroid/graphics/Rect;->left:I

    .line 911
    .line 912
    iget v2, v8, Landroid/graphics/Rect;->top:I

    .line 913
    .line 914
    invoke-virtual {v8}, Landroid/graphics/Rect;->width()I

    .line 915
    .line 916
    .line 917
    move-result v3

    .line 918
    invoke-virtual {v8}, Landroid/graphics/Rect;->height()I

    .line 919
    .line 920
    .line 921
    move-result v4

    .line 922
    const/4 v6, 0x1

    .line 923
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 924
    .line 925
    .line 926
    iget v1, v7, Lcom/anagh/openliquid/internal/I;->a:I

    .line 927
    .line 928
    iget v2, v7, Lcom/anagh/openliquid/internal/I;->b:I

    .line 929
    .line 930
    iget v3, v7, Lcom/anagh/openliquid/internal/I;->c:I

    .line 931
    .line 932
    iget v4, v7, Lcom/anagh/openliquid/internal/I;->d:I

    .line 933
    .line 934
    iget-object v6, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 935
    .line 936
    move-object v5, v7

    .line 937
    const/4 v7, 0x0

    .line 938
    move-object/from16 v19, v8

    .line 939
    .line 940
    iget-object v8, v0, Lcom/anagh/openliquid/internal/CellLayout;->v:[I

    .line 941
    .line 942
    move-object/from16 v21, v11

    .line 943
    .line 944
    move-object v11, v5

    .line 945
    move-object/from16 v5, p7

    .line 946
    .line 947
    invoke-virtual/range {v0 .. v8}, Lcom/anagh/openliquid/internal/CellLayout;->q(IIII[I[[Z[[Z[I)V

    .line 948
    .line 949
    .line 950
    aget v1, v13, v17

    .line 951
    .line 952
    if-ltz v1, :cond_1c

    .line 953
    .line 954
    aget v2, v13, v18

    .line 955
    .line 956
    if-ltz v2, :cond_1c

    .line 957
    .line 958
    iput v1, v11, Lcom/anagh/openliquid/internal/I;->a:I

    .line 959
    .line 960
    iput v2, v11, Lcom/anagh/openliquid/internal/I;->b:I

    .line 961
    .line 962
    const/4 v7, 0x1

    .line 963
    goto :goto_e

    .line 964
    :cond_1c
    const/4 v7, 0x0

    .line 965
    :goto_e
    iget v1, v11, Lcom/anagh/openliquid/internal/I;->a:I

    .line 966
    .line 967
    iget v2, v11, Lcom/anagh/openliquid/internal/I;->b:I

    .line 968
    .line 969
    iget v3, v11, Lcom/anagh/openliquid/internal/I;->c:I

    .line 970
    .line 971
    iget v4, v11, Lcom/anagh/openliquid/internal/I;->d:I

    .line 972
    .line 973
    iget-object v5, v0, Lcom/anagh/openliquid/internal/CellLayout;->x:[[Z

    .line 974
    .line 975
    const/4 v6, 0x1

    .line 976
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 977
    .line 978
    .line 979
    if-nez v7, :cond_1d

    .line 980
    .line 981
    :goto_f
    const/4 v7, 0x0

    .line 982
    goto :goto_10

    .line 983
    :cond_1d
    move-object/from16 v0, p0

    .line 984
    .line 985
    move/from16 v1, v20

    .line 986
    .line 987
    move-object/from16 v11, v21

    .line 988
    .line 989
    goto :goto_d

    .line 990
    :goto_10
    if-nez v7, :cond_21

    .line 991
    .line 992
    move/from16 v3, p3

    .line 993
    .line 994
    if-le v15, v3, :cond_1e

    .line 995
    .line 996
    if-eq v10, v9, :cond_1f

    .line 997
    .line 998
    if-eqz p9, :cond_1e

    .line 999
    .line 1000
    goto :goto_11

    .line 1001
    :cond_1e
    move v6, v9

    .line 1002
    move v4, v10

    .line 1003
    goto :goto_12

    .line 1004
    :cond_1f
    :goto_11
    add-int/lit8 v5, v15, -0x1

    .line 1005
    .line 1006
    const/4 v9, 0x0

    .line 1007
    move-object/from16 v0, p0

    .line 1008
    .line 1009
    move/from16 v1, p1

    .line 1010
    .line 1011
    move/from16 v2, p2

    .line 1012
    .line 1013
    move/from16 v6, p6

    .line 1014
    .line 1015
    move-object/from16 v7, p7

    .line 1016
    .line 1017
    move-object/from16 v8, p8

    .line 1018
    .line 1019
    move v4, v10

    .line 1020
    move-object/from16 v10, p10

    .line 1021
    .line 1022
    invoke-virtual/range {v0 .. v10}, Lcom/anagh/openliquid/internal/CellLayout;->s(IIIIII[ILandroid/view/View;ZLcom/anagh/openliquid/internal/K;)Lcom/anagh/openliquid/internal/K;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v1

    .line 1026
    return-object v1

    .line 1027
    :goto_12
    if-le v6, v4, :cond_20

    .line 1028
    .line 1029
    add-int/lit8 v6, v6, -0x1

    .line 1030
    .line 1031
    const/4 v9, 0x1

    .line 1032
    move-object/from16 v0, p0

    .line 1033
    .line 1034
    move/from16 v1, p1

    .line 1035
    .line 1036
    move/from16 v2, p2

    .line 1037
    .line 1038
    move/from16 v3, p3

    .line 1039
    .line 1040
    move-object/from16 v7, p7

    .line 1041
    .line 1042
    move-object/from16 v8, p8

    .line 1043
    .line 1044
    move-object/from16 v10, p10

    .line 1045
    .line 1046
    move v5, v15

    .line 1047
    invoke-virtual/range {v0 .. v10}, Lcom/anagh/openliquid/internal/CellLayout;->s(IIIIII[ILandroid/view/View;ZLcom/anagh/openliquid/internal/K;)Lcom/anagh/openliquid/internal/K;

    .line 1048
    .line 1049
    .line 1050
    move-result-object v1

    .line 1051
    return-object v1

    .line 1052
    :cond_20
    move-object/from16 v5, p10

    .line 1053
    .line 1054
    const/4 v0, 0x0

    .line 1055
    iput-boolean v0, v5, Lcom/anagh/openliquid/internal/K;->e:Z

    .line 1056
    .line 1057
    return-object v5

    .line 1058
    :cond_21
    move-object/from16 v5, p10

    .line 1059
    .line 1060
    move v6, v9

    .line 1061
    const/4 v0, 0x0

    .line 1062
    const/4 v1, 0x1

    .line 1063
    iput-boolean v1, v5, Lcom/anagh/openliquid/internal/K;->e:Z

    .line 1064
    .line 1065
    aget v0, v16, v0

    .line 1066
    .line 1067
    iput v0, v5, Lcom/anagh/openliquid/internal/K;->f:I

    .line 1068
    .line 1069
    aget v0, v16, v1

    .line 1070
    .line 1071
    iput v0, v5, Lcom/anagh/openliquid/internal/K;->g:I

    .line 1072
    .line 1073
    iput v15, v5, Lcom/anagh/openliquid/internal/K;->h:I

    .line 1074
    .line 1075
    iput v6, v5, Lcom/anagh/openliquid/internal/K;->i:I

    .line 1076
    .line 1077
    return-object v5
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
.end method

.method public setBackgroundAlpha(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->C:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->C:F

    .line 8
    .line 9
    const/high16 v0, 0x437f0000    # 255.0f

    .line 10
    .line 11
    mul-float p1, p1, v0

    .line 12
    .line 13
    float-to-int p1, p1

    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->D:Landroid/graphics/drawable/TransitionDrawable;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    .line 17
    .line 18
    .line 19
    :cond_0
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setChildrenDrawingCacheEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/V2;->setChildrenDrawingCacheEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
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

.method public setChildrenDrawnWithCacheEnabled(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/V2;->setChildrenDrawnWithCacheEnabled(Z)V

    .line 4
    .line 5
    .line 6
    return-void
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

.method public setDropPending(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->r:Z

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

.method public setInvertIfRtl(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/V2;->setInvertIfRtl(Z)V

    .line 4
    .line 5
    .line 6
    return-void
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

.method public setIsDragOverlapping(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->G:Z

    .line 2
    .line 3
    if-eq v0, p1, :cond_2

    .line 4
    .line 5
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->G:Z

    .line 6
    .line 7
    const/16 v0, 0x78

    .line 8
    .line 9
    iget-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->D:Landroid/graphics/drawable/TransitionDrawable;

    .line 10
    .line 11
    if-eqz p1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/TransitionDrawable;->startTransition(I)V

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iget p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->C:F

    .line 18
    .line 19
    const/4 v2, 0x0

    .line 20
    cmpl-float p1, p1, v2

    .line 21
    .line 22
    if-lez p1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1, v0}, Landroid/graphics/drawable/TransitionDrawable;->reverseTransition(I)V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-virtual {v1}, Landroid/graphics/drawable/TransitionDrawable;->resetTransition()V

    .line 29
    .line 30
    .line 31
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 32
    .line 33
    .line 34
    :cond_2
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setIsHotseat(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->N:Z

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/V2;->setIsHotseat(Z)V

    .line 6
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

.method public setIsShaking(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/V2;->setIsShaking(Z)V

    .line 4
    .line 5
    .line 6
    return-void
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

.method public setItemPlacementDirty(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->J:Z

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

.method public setOnInterceptTouchListener(Landroid/view/View$OnTouchListener;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->y:Landroid/view/View$OnTouchListener;

    .line 5
    .line 6
    return-void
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

.method public setShortcutAndWidgetAlpha(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    .line 4
    .line 5
    .line 6
    return-void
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

.method public setShowIconLabels(Z)V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->O:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/CellLayout;->O:Z

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->N:Z

    .line 9
    .line 10
    if-nez v0, :cond_4

    .line 11
    .line 12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 13
    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    goto :goto_2

    .line 17
    :cond_1
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    :goto_0
    if-ge v2, v1, :cond_4

    .line 23
    .line 24
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    instance-of v4, v3, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 29
    .line 30
    if-eqz v4, :cond_2

    .line 31
    .line 32
    check-cast v3, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 33
    .line 34
    invoke-virtual {v3, p1}, Lcom/anagh/openliquid/internal/BubbleTextView;->setTextVisibility(Z)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_2
    instance-of v4, v3, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 39
    .line 40
    if-eqz v4, :cond_3

    .line 41
    .line 42
    check-cast v3, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 43
    .line 44
    invoke-virtual {v3, p1}, Lcom/anagh/openliquid/internal/FolderIcon;->setTextVisible(Z)V

    .line 45
    .line 46
    .line 47
    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_4
    :goto_2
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

.method public final shouldDelayChildPressedState()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final t(FF[I)F
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    aget v2, p3, v0

    .line 3
    .line 4
    const/4 v7, 0x1

    .line 5
    aget v3, p3, v7

    .line 6
    .line 7
    const/4 v4, 0x1

    .line 8
    const/4 v5, 0x1

    .line 9
    iget-object v6, p0, Lcom/anagh/openliquid/internal/CellLayout;->u:[I

    .line 10
    .line 11
    move-object v1, p0

    .line 12
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->E(IIII[I)V

    .line 13
    .line 14
    .line 15
    aget p3, v6, v0

    .line 16
    .line 17
    int-to-float p3, p3

    .line 18
    sub-float/2addr p1, p3

    .line 19
    float-to-double v0, p1

    .line 20
    aget p1, v6, v7

    .line 21
    .line 22
    int-to-float p1, p1

    .line 23
    sub-float/2addr p2, p1

    .line 24
    float-to-double p1, p2

    .line 25
    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->hypot(DD)D

    .line 26
    .line 27
    .line 28
    move-result-wide p1

    .line 29
    double-to-float p1, p1

    .line 30
    return p1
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

.method public final u(IIIILandroid/view/View;Landroid/graphics/Rect;Ljava/util/ArrayList;)V
    .locals 5

    .line 1
    invoke-static {p5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-static {p7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    if-eqz p6, :cond_0

    .line 11
    .line 12
    add-int v0, p1, p3

    .line 13
    .line 14
    add-int v1, p2, p4

    .line 15
    .line 16
    invoke-virtual {p6, p1, p2, v0, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 17
    .line 18
    .line 19
    :cond_0
    invoke-virtual {p7}, Ljava/util/ArrayList;->clear()V

    .line 20
    .line 21
    .line 22
    new-instance p7, Landroid/graphics/Rect;

    .line 23
    .line 24
    add-int/2addr p3, p1

    .line 25
    add-int/2addr p4, p2

    .line 26
    invoke-direct {p7, p1, p2, p3, p4}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 27
    .line 28
    .line 29
    new-instance p1, Landroid/graphics/Rect;

    .line 30
    .line 31
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 32
    .line 33
    .line 34
    iget-object p2, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 35
    .line 36
    invoke-virtual {p2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 37
    .line 38
    .line 39
    move-result p3

    .line 40
    const/4 p4, 0x0

    .line 41
    :goto_0
    if-ge p4, p3, :cond_3

    .line 42
    .line 43
    invoke-virtual {p2, p4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-ne v0, p5, :cond_1

    .line 48
    .line 49
    goto :goto_1

    .line 50
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 51
    .line 52
    .line 53
    move-result-object v1

    .line 54
    check-cast v1, Lcom/anagh/openliquid/internal/L;

    .line 55
    .line 56
    iget v2, v1, Lcom/anagh/openliquid/internal/L;->a:I

    .line 57
    .line 58
    iget v3, v1, Lcom/anagh/openliquid/internal/L;->b:I

    .line 59
    .line 60
    iget v4, v1, Lcom/anagh/openliquid/internal/L;->f:I

    .line 61
    .line 62
    add-int/2addr v4, v2

    .line 63
    iget v1, v1, Lcom/anagh/openliquid/internal/L;->g:I

    .line 64
    .line 65
    add-int/2addr v1, v3

    .line 66
    invoke-virtual {p1, v2, v3, v4, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 67
    .line 68
    .line 69
    invoke-static {p7, p1}, Landroid/graphics/Rect;->intersects(Landroid/graphics/Rect;Landroid/graphics/Rect;)Z

    .line 70
    .line 71
    .line 72
    move-result v1

    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    iget-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->R:Ljava/util/ArrayList;

    .line 76
    .line 77
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    if-eqz p6, :cond_2

    .line 81
    .line 82
    invoke-virtual {p6, p1}, Landroid/graphics/Rect;->union(Landroid/graphics/Rect;)V

    .line 83
    .line 84
    .line 85
    :cond_2
    :goto_1
    add-int/lit8 p4, p4, 0x1

    .line 86
    .line 87
    goto :goto_0

    .line 88
    :cond_3
    return-void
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

.method public final v(IIII)Z
    .locals 4

    .line 1
    add-int/2addr p3, p1

    .line 2
    const/4 v0, 0x1

    .line 3
    sub-int/2addr p3, v0

    .line 4
    add-int/2addr p4, p2

    .line 5
    sub-int/2addr p4, v0

    .line 6
    const/4 v1, 0x0

    .line 7
    if-ltz p1, :cond_4

    .line 8
    .line 9
    if-ltz p2, :cond_4

    .line 10
    .line 11
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 12
    .line 13
    if-ge p3, v2, :cond_4

    .line 14
    .line 15
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 16
    .line 17
    if-lt p4, v2, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    :goto_0
    if-gt p1, p3, :cond_3

    .line 21
    .line 22
    move v2, p2

    .line 23
    :goto_1
    if-gt v2, p4, :cond_2

    .line 24
    .line 25
    iget-object v3, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 26
    .line 27
    aget-object v3, v3, p1

    .line 28
    .line 29
    aget-boolean v3, v3, v2

    .line 30
    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    return v1

    .line 34
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    add-int/lit8 p1, p1, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_3
    return v0

    .line 41
    :cond_4
    :goto_2
    return v1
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

.method public final verifyDrawable(Landroid/graphics/drawable/Drawable;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->verifyDrawable(Landroid/graphics/drawable/Drawable;)Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_1

    .line 9
    .line 10
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->s:Z

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->D:Landroid/graphics/drawable/TransitionDrawable;

    .line 15
    .line 16
    if-ne p1, v0, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1

    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 22
    return p1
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

.method public final w(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/anagh/openliquid/internal/L;

    .line 20
    .line 21
    iget v1, p1, Lcom/anagh/openliquid/internal/L;->a:I

    .line 22
    .line 23
    iget v2, p1, Lcom/anagh/openliquid/internal/L;->b:I

    .line 24
    .line 25
    iget v3, p1, Lcom/anagh/openliquid/internal/L;->f:I

    .line 26
    .line 27
    iget v4, p1, Lcom/anagh/openliquid/internal/L;->g:I

    .line 28
    .line 29
    iget-object v5, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 30
    .line 31
    const/4 v6, 0x1

    .line 32
    move-object v0, p0

    .line 33
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
    .line 37
    .line 38
    .line 39
.end method

.method public final x(Landroid/view/View;)V
    .locals 7

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_1

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    iget-object v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 11
    .line 12
    if-eq v0, v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    check-cast p1, Lcom/anagh/openliquid/internal/L;

    .line 20
    .line 21
    iget v1, p1, Lcom/anagh/openliquid/internal/L;->a:I

    .line 22
    .line 23
    iget v2, p1, Lcom/anagh/openliquid/internal/L;->b:I

    .line 24
    .line 25
    iget v3, p1, Lcom/anagh/openliquid/internal/L;->f:I

    .line 26
    .line 27
    iget v4, p1, Lcom/anagh/openliquid/internal/L;->g:I

    .line 28
    .line 29
    iget-object v5, p0, Lcom/anagh/openliquid/internal/CellLayout;->w:[[Z

    .line 30
    .line 31
    const/4 v6, 0x0

    .line 32
    move-object v0, p0

    .line 33
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->y(IIII[[ZZ)V

    .line 34
    .line 35
    .line 36
    :cond_1
    :goto_0
    return-void
    .line 37
    .line 38
    .line 39
.end method

.method public final y(IIII[[ZZ)V
    .locals 3

    .line 1
    if-ltz p1, :cond_2

    .line 2
    .line 3
    if-gez p2, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    move v0, p1

    .line 7
    :goto_0
    add-int v1, p1, p3

    .line 8
    .line 9
    if-ge v0, v1, :cond_2

    .line 10
    .line 11
    iget v1, p0, Lcom/anagh/openliquid/internal/CellLayout;->p:I

    .line 12
    .line 13
    if-ge v0, v1, :cond_2

    .line 14
    .line 15
    move v1, p2

    .line 16
    :goto_1
    add-int v2, p2, p4

    .line 17
    .line 18
    if-ge v1, v2, :cond_1

    .line 19
    .line 20
    iget v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->q:I

    .line 21
    .line 22
    if-ge v1, v2, :cond_1

    .line 23
    .line 24
    aget-object v2, p5, v0

    .line 25
    .line 26
    aput-boolean p6, v2, v1

    .line 27
    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 29
    .line 30
    goto :goto_1

    .line 31
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_2
    :goto_2
    return-void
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

.method public final z(Landroid/view/View;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_4

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Lcom/anagh/openliquid/internal/L;

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/L;->m:Z

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/View;->requestLayout()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/CellLayout;->w(Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    instance-of v0, p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    move-object v0, p1

    .line 26
    check-cast v0, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 27
    .line 28
    sget-boolean v2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 29
    .line 30
    if-eqz v2, :cond_1

    .line 31
    .line 32
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/CellLayout;->N:Z

    .line 33
    .line 34
    if-nez v2, :cond_0

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v1, 0x0

    .line 38
    :cond_1
    :goto_0
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/FolderIcon;->setVisibilityGlassBackground(Z)V

    .line 39
    .line 40
    .line 41
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/CellLayout;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_4

    .line 48
    .line 49
    instance-of v0, p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 50
    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    check-cast p1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/BubbleTextView;->s0()V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_3
    instance-of v0, p1, Lcom/anagh/openliquid/internal/a2;

    .line 60
    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    check-cast p1, Lcom/anagh/openliquid/internal/a2;

    .line 64
    .line 65
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a2;->f()V

    .line 66
    .line 67
    .line 68
    :cond_4
    return-void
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
