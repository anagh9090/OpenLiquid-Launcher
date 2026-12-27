.class public final Lo3/d;
.super Landroidx/constraintlayout/widget/ConstraintLayout;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;
.implements Lo3/f;


# instance fields
.field public final A:Lp3/g;

.field public final B:Landroid/view/animation/PathInterpolator;

.field public C:Z

.field public D:I

.field public E:I

.field public final F:Landroidx/media/j;

.field public final k:Lcom/anagh/openliquid/internal/Launcher;

.field public final l:Lw3/k0;

.field public final m:I

.field public final n:Landroid/widget/FrameLayout;

.field public final o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

.field public final p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

.field public final q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

.field public r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

.field public s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

.field public t:Z

.field public u:Z

.field public v:Z

.field public volatile w:Z

.field public final x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

.field public final y:Ljava/util/ArrayList;

.field public final z:Lq3/b;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 8

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, p1, v2, v1}, Landroidx/constraintlayout/widget/ConstraintLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    .line 6
    .line 7
    iput-boolean v1, p0, Lo3/d;->t:Z

    .line 8
    .line 9
    iput-boolean v1, p0, Lo3/d;->u:Z

    .line 10
    .line 11
    iput-boolean v1, p0, Lo3/d;->v:Z

    .line 12
    .line 13
    iput-boolean v1, p0, Lo3/d;->w:Z

    .line 14
    .line 15
    new-instance v3, Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v3, p0, Lo3/d;->y:Ljava/util/ArrayList;

    .line 21
    .line 22
    new-instance v4, Landroid/view/animation/PathInterpolator;

    .line 23
    .line 24
    const/4 v5, 0x0

    .line 25
    const v6, 0x3f147ae1    # 0.58f

    .line 26
    .line 27
    .line 28
    const/high16 v7, 0x3f800000    # 1.0f

    .line 29
    .line 30
    invoke-direct {v4, v5, v5, v6, v7}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 31
    .line 32
    .line 33
    iput-object v4, p0, Lo3/d;->B:Landroid/view/animation/PathInterpolator;

    .line 34
    .line 35
    iput-boolean v1, p0, Lo3/d;->C:Z

    .line 36
    .line 37
    const/4 v4, -0x1

    .line 38
    iput v4, p0, Lo3/d;->D:I

    .line 39
    .line 40
    iput v4, p0, Lo3/d;->E:I

    .line 41
    .line 42
    new-instance v4, Landroidx/media/j;

    .line 43
    .line 44
    const/16 v6, 0x10

    .line 45
    .line 46
    invoke-direct {v4, v6, p0}, Landroidx/media/j;-><init>(ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iput-object v4, p0, Lo3/d;->F:Landroidx/media/j;

    .line 50
    .line 51
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 52
    .line 53
    .line 54
    move-result-object v4

    .line 55
    const v6, 0x7f0d008f

    .line 56
    .line 57
    .line 58
    invoke-virtual {v4, v6, p0, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 59
    .line 60
    .line 61
    instance-of v4, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 62
    .line 63
    if-eqz v4, :cond_0

    .line 64
    .line 65
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 66
    .line 67
    iput-object p1, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 68
    .line 69
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 70
    .line 71
    .line 72
    move-result-object p1

    .line 73
    iput-object p1, p0, Lo3/d;->l:Lw3/k0;

    .line 74
    .line 75
    :cond_0
    invoke-virtual {p0, v5}, Landroid/view/View;->setX(F)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p0, v5}, Landroid/view/View;->setY(F)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {p0, v5}, Landroid/view/View;->setTranslationX(F)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p0, v5}, Landroid/view/View;->setTranslationY(F)V

    .line 85
    .line 86
    .line 87
    iget-object p1, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 88
    .line 89
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 90
    .line 91
    .line 92
    move-result-object p1

    .line 93
    iget p1, p1, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 94
    .line 95
    iput p1, p0, Lo3/d;->m:I

    .line 96
    .line 97
    const p1, 0x7f0a035b

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    check-cast p1, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 105
    .line 106
    iput-object p1, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 107
    .line 108
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 109
    .line 110
    .line 111
    const p1, 0x7f0a025b

    .line 112
    .line 113
    .line 114
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object p1

    .line 118
    check-cast p1, Landroid/widget/FrameLayout;

    .line 119
    .line 120
    iput-object p1, p0, Lo3/d;->n:Landroid/widget/FrameLayout;

    .line 121
    .line 122
    const p1, 0x7f0a0357

    .line 123
    .line 124
    .line 125
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 126
    .line 127
    .line 128
    move-result-object p1

    .line 129
    check-cast p1, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 130
    .line 131
    iput-object p1, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 132
    .line 133
    const p1, 0x7f0a006d

    .line 134
    .line 135
    .line 136
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 141
    .line 142
    iput-object p1, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 143
    .line 144
    const p1, 0x7f0a006c

    .line 145
    .line 146
    .line 147
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object p1

    .line 151
    check-cast p1, Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 152
    .line 153
    iput-object p1, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 154
    .line 155
    if-eqz p1, :cond_1

    .line 156
    .line 157
    iget-object v4, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 158
    .line 159
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 160
    .line 161
    sget-boolean v5, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 162
    .line 163
    invoke-virtual {p1, v4, v5}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->k0(ZZ)V

    .line 164
    .line 165
    .line 166
    :cond_1
    iget-object p1, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 167
    .line 168
    if-eqz p1, :cond_2

    .line 169
    .line 170
    iget-object v4, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 171
    .line 172
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 173
    .line 174
    sget-boolean v5, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 175
    .line 176
    invoke-virtual {p1, v4, v5}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->k0(ZZ)V

    .line 177
    .line 178
    .line 179
    :cond_2
    iget-object p1, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 180
    .line 181
    iget-object v4, p0, Lo3/d;->n:Landroid/widget/FrameLayout;

    .line 182
    .line 183
    invoke-virtual {p1, v4}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBlurredView(Landroid/view/View;)V

    .line 184
    .line 185
    .line 186
    iget-object p1, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 187
    .line 188
    iget-object v4, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 189
    .line 190
    new-array v5, v0, [Landroid/view/View;

    .line 191
    .line 192
    aput-object v4, v5, v1

    .line 193
    .line 194
    iput-object v5, p1, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->A:[Landroid/view/View;

    .line 195
    .line 196
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->o(Z)Z

    .line 197
    .line 198
    .line 199
    iget-object p1, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 200
    .line 201
    new-instance v4, LB3/p;

    .line 202
    .line 203
    const/4 v5, 0x5

    .line 204
    invoke-direct {v4, v5, p0}, LB3/p;-><init>(ILjava/lang/Object;)V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p1, v4}, Landroidx/recyclerview/widget/RecyclerView;->m(Lr0/Q;)V

    .line 208
    .line 209
    .line 210
    iget-object p1, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 211
    .line 212
    new-instance v4, Ld1/b;

    .line 213
    .line 214
    const/16 v5, 0xd

    .line 215
    .line 216
    invoke-direct {v4, v5, p0}, Ld1/b;-><init>(ILjava/lang/Object;)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {p1, v4}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setOnOverPullListener(Lz3/b;)V

    .line 220
    .line 221
    .line 222
    iget-object p1, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 223
    .line 224
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 225
    .line 226
    .line 227
    move-result-object p1

    .line 228
    sget-object v4, Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;->k:Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;

    .line 229
    .line 230
    const/4 v5, 0x2

    .line 231
    if-nez v4, :cond_4

    .line 232
    .line 233
    const-class v6, Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;

    .line 234
    .line 235
    monitor-enter v6

    .line 236
    :try_start_0
    sget-object v4, Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;->k:Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;

    .line 237
    .line 238
    if-nez v4, :cond_3

    .line 239
    .line 240
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    const-class v4, Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;

    .line 245
    .line 246
    const-string v7, "Room-database"

    .line 247
    .line 248
    invoke-static {p1, v4, v7}, Le5/b;->p(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Ls0/l;

    .line 249
    .line 250
    .line 251
    move-result-object p1

    .line 252
    iput v5, p1, Ls0/l;->k:I

    .line 253
    .line 254
    iput-boolean v1, p1, Ls0/l;->l:Z

    .line 255
    .line 256
    iput-boolean v0, p1, Ls0/l;->m:Z

    .line 257
    .line 258
    invoke-virtual {p1}, Ls0/l;->b()Ls0/m;

    .line 259
    .line 260
    .line 261
    move-result-object p1

    .line 262
    check-cast p1, Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;

    .line 263
    .line 264
    sput-object p1, Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;->k:Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;

    .line 265
    .line 266
    move-object v4, p1

    .line 267
    goto :goto_0

    .line 268
    :catchall_0
    move-exception p1

    .line 269
    goto :goto_1

    .line 270
    :cond_3
    :goto_0
    monitor-exit v6

    .line 271
    goto :goto_2

    .line 272
    :goto_1
    monitor-exit v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 273
    throw p1

    .line 274
    :cond_4
    :goto_2
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/leftpage/database/LeftPageWidgetDatabase;->o()Lq3/b;

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    iput-object p1, p0, Lo3/d;->z:Lq3/b;

    .line 279
    .line 280
    invoke-virtual {p0}, Lo3/d;->F()V

    .line 281
    .line 282
    .line 283
    new-instance p1, Lp3/g;

    .line 284
    .line 285
    invoke-direct {p1, p0, v3}, Lp3/g;-><init>(Lo3/d;Ljava/util/ArrayList;)V

    .line 286
    .line 287
    .line 288
    iput-object p1, p0, Lo3/d;->A:Lp3/g;

    .line 289
    .line 290
    iput-object p0, p1, Lp3/g;->q:Lo3/d;

    .line 291
    .line 292
    new-instance p1, Lcom/anagh/openliquid/internal/leftpage/adapter/WrapStaggeredGridLayoutManager;

    .line 293
    .line 294
    invoke-direct {p1}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;-><init>()V

    .line 295
    .line 296
    .line 297
    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->c(Ljava/lang/String;)V

    .line 298
    .line 299
    .line 300
    iget v0, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->C:I

    .line 301
    .line 302
    if-ne v5, v0, :cond_5

    .line 303
    .line 304
    goto :goto_3

    .line 305
    :cond_5
    iput v5, p1, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->C:I

    .line 306
    .line 307
    invoke-virtual {p1}, Lr0/L;->o0()V

    .line 308
    .line 309
    .line 310
    :goto_3
    iget-object v0, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 311
    .line 312
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setLayoutManager(Lr0/L;)V

    .line 313
    .line 314
    .line 315
    iget-object p1, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 316
    .line 317
    invoke-virtual {p1, v2}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 318
    .line 319
    .line 320
    iget-object p1, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 321
    .line 322
    iget-object v0, p0, Lo3/d;->A:Lp3/g;

    .line 323
    .line 324
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setAdapter(Lr0/D;)V

    .line 325
    .line 326
    .line 327
    new-instance p1, Ljava/lang/Thread;

    .line 328
    .line 329
    new-instance v0, Lo3/a;

    .line 330
    .line 331
    invoke-direct {v0, p0, v1}, Lo3/a;-><init>(Lo3/d;I)V

    .line 332
    .line 333
    .line 334
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 335
    .line 336
    .line 337
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 338
    .line 339
    .line 340
    return-void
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

.method public static K(Landroid/view/View;F)V
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p0, LD3/d;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    check-cast p0, LD3/d;

    .line 9
    .line 10
    invoke-virtual {p0, p1}, LD3/d;->E0(F)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    instance-of v0, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    check-cast p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    :cond_2
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 31
    .line 32
    if-eqz v0, :cond_3

    .line 33
    .line 34
    check-cast p0, Landroid/view/ViewGroup;

    .line 35
    .line 36
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v1, 0x0

    .line 41
    :goto_0
    if-ge v1, v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-static {v2, p1}, Lo3/d;->K(Landroid/view/View;F)V

    .line 48
    .line 49
    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 51
    .line 52
    goto :goto_0

    .line 53
    :cond_3
    :goto_1
    return-void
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
.method public final A()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->setVisibility(I)V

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
.end method

.method public final D()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lo3/d;->w:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lo3/d;->w:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lo3/d;->w()V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lo3/d;->A()V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 17
    .line 18
    const/16 v1, 0x8

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->v()V

    .line 33
    .line 34
    .line 35
    :cond_1
    iget-object v0, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 36
    .line 37
    if-eqz v0, :cond_2

    .line 38
    .line 39
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 40
    .line 41
    .line 42
    iget-object v0, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 48
    .line 49
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->v()V

    .line 50
    .line 51
    .line 52
    :cond_2
    iget-object v0, p0, Lo3/d;->l:Lw3/k0;

    .line 53
    .line 54
    if-eqz v0, :cond_3

    .line 55
    .line 56
    iget-boolean v1, p0, Lo3/d;->v:Z

    .line 57
    .line 58
    if-eqz v1, :cond_3

    .line 59
    .line 60
    invoke-virtual {v0, p0}, Lw3/k0;->l(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 61
    .line 62
    .line 63
    const/4 v0, 0x0

    .line 64
    iput-boolean v0, p0, Lo3/d;->v:Z

    .line 65
    .line 66
    :cond_3
    iget-object v0, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 67
    .line 68
    const/4 v1, 0x0

    .line 69
    if-eqz v0, :cond_4

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 72
    .line 73
    .line 74
    :cond_4
    iget-object v0, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 75
    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 79
    .line 80
    .line 81
    :cond_5
    iget-object v0, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 82
    .line 83
    if-eqz v0, :cond_7

    .line 84
    .line 85
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->t0:Ljava/util/ArrayList;

    .line 86
    .line 87
    if-eqz v0, :cond_6

    .line 88
    .line 89
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 90
    .line 91
    .line 92
    :cond_6
    iget-object v0, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 93
    .line 94
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setOnOverPullListener(Lz3/b;)V

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 98
    .line 99
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setAdapter(Lr0/D;)V

    .line 100
    .line 101
    .line 102
    iget-object v0, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 103
    .line 104
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Lr0/T;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {v0}, Lr0/T;->a()V

    .line 109
    .line 110
    .line 111
    :cond_7
    iget-object v0, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 112
    .line 113
    if-eqz v0, :cond_8

    .line 114
    .line 115
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->l()V

    .line 116
    .line 117
    .line 118
    iget-object v0, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 119
    .line 120
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBitmapBackground(Landroid/graphics/Bitmap;)V

    .line 121
    .line 122
    .line 123
    :cond_8
    :goto_0
    return-void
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
.end method

.method public final F()V
    .locals 6

    .line 1
    iget-object v0, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_a

    .line 4
    .line 5
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_0

    .line 10
    .line 11
    :cond_0
    iget v0, v0, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 12
    .line 13
    iget v2, v1, Lcom/anagh/openliquid/internal/b0;->k:I

    .line 14
    .line 15
    if-gtz v0, :cond_1

    .line 16
    .line 17
    goto/16 :goto_0

    .line 18
    .line 19
    :cond_1
    iget v3, v1, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 20
    .line 21
    add-int/2addr v3, v2

    .line 22
    iget v4, v1, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 23
    .line 24
    sub-int/2addr v3, v4

    .line 25
    iget v1, v1, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 26
    .line 27
    sub-int/2addr v3, v1

    .line 28
    iget v1, p0, Lo3/d;->m:I

    .line 29
    .line 30
    sub-int/2addr v3, v1

    .line 31
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iget-object v3, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 36
    .line 37
    invoke-virtual {v3}, Landroid/view/View;->getPaddingBottom()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    iget-object v4, p0, Lo3/d;->n:Landroid/widget/FrameLayout;

    .line 42
    .line 43
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    check-cast v4, Landroidx/constraintlayout/widget/d;

    .line 48
    .line 49
    iget v5, v4, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 50
    .line 51
    if-eq v5, v0, :cond_2

    .line 52
    .line 53
    iput v0, v4, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 54
    .line 55
    iget-object v5, p0, Lo3/d;->n:Landroid/widget/FrameLayout;

    .line 56
    .line 57
    invoke-virtual {v5, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 58
    .line 59
    .line 60
    :cond_2
    iget-object v4, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 61
    .line 62
    if-eqz v4, :cond_3

    .line 63
    .line 64
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 65
    .line 66
    .line 67
    move-result-object v4

    .line 68
    check-cast v4, Landroidx/constraintlayout/widget/d;

    .line 69
    .line 70
    iget v5, v4, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 71
    .line 72
    if-eq v5, v0, :cond_3

    .line 73
    .line 74
    iput v0, v4, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 75
    .line 76
    iget-object v5, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 77
    .line 78
    invoke-virtual {v5, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 79
    .line 80
    .line 81
    :cond_3
    iget-object v4, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 82
    .line 83
    if-eqz v4, :cond_4

    .line 84
    .line 85
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 86
    .line 87
    .line 88
    move-result-object v4

    .line 89
    check-cast v4, Landroidx/constraintlayout/widget/d;

    .line 90
    .line 91
    iget v5, v4, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 92
    .line 93
    if-eq v5, v0, :cond_4

    .line 94
    .line 95
    iput v0, v4, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 96
    .line 97
    iget-object v5, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 98
    .line 99
    invoke-virtual {v5, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 100
    .line 101
    .line 102
    :cond_4
    iget-object v4, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 103
    .line 104
    invoke-virtual {v4}, Landroid/view/View;->getPaddingLeft()I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    iget v5, p0, Lo3/d;->m:I

    .line 109
    .line 110
    if-ne v4, v5, :cond_5

    .line 111
    .line 112
    iget-object v4, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 113
    .line 114
    invoke-virtual {v4}, Landroid/view/View;->getPaddingTop()I

    .line 115
    .line 116
    .line 117
    move-result v4

    .line 118
    if-ne v4, v1, :cond_5

    .line 119
    .line 120
    iget-object v4, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 121
    .line 122
    invoke-virtual {v4}, Landroid/view/View;->getPaddingRight()I

    .line 123
    .line 124
    .line 125
    move-result v4

    .line 126
    iget v5, p0, Lo3/d;->m:I

    .line 127
    .line 128
    if-ne v4, v5, :cond_5

    .line 129
    .line 130
    iget-object v4, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 131
    .line 132
    invoke-virtual {v4}, Landroid/view/View;->getPaddingBottom()I

    .line 133
    .line 134
    .line 135
    move-result v4

    .line 136
    if-eq v4, v3, :cond_6

    .line 137
    .line 138
    :cond_5
    iget-object v4, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 139
    .line 140
    iget v5, p0, Lo3/d;->m:I

    .line 141
    .line 142
    invoke-virtual {v4, v5, v1, v5, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 143
    .line 144
    .line 145
    :cond_6
    iget-object v3, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 146
    .line 147
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 148
    .line 149
    .line 150
    move-result-object v3

    .line 151
    check-cast v3, Landroidx/constraintlayout/widget/d;

    .line 152
    .line 153
    iget v4, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 154
    .line 155
    if-eq v4, v2, :cond_7

    .line 156
    .line 157
    iput v2, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 158
    .line 159
    iget-object v4, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 160
    .line 161
    invoke-virtual {v4, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 162
    .line 163
    .line 164
    :cond_7
    iget-object v3, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 165
    .line 166
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 167
    .line 168
    .line 169
    move-result-object v3

    .line 170
    check-cast v3, Landroidx/constraintlayout/widget/d;

    .line 171
    .line 172
    iget v4, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 173
    .line 174
    if-eq v4, v2, :cond_8

    .line 175
    .line 176
    iput v2, v3, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 177
    .line 178
    iget-object v4, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 179
    .line 180
    invoke-virtual {v4, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 181
    .line 182
    .line 183
    :cond_8
    add-int/lit8 v1, v1, -0x8

    .line 184
    .line 185
    const/4 v3, 0x0

    .line 186
    invoke-static {v3, v1}, Ljava/lang/Math;->max(II)I

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    iget-object v3, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 191
    .line 192
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 193
    .line 194
    .line 195
    move-result-object v3

    .line 196
    check-cast v3, Landroidx/constraintlayout/widget/d;

    .line 197
    .line 198
    iget v4, v3, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 199
    .line 200
    if-eq v4, v1, :cond_9

    .line 201
    .line 202
    iput v1, v3, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 203
    .line 204
    iget-object v1, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 205
    .line 206
    invoke-virtual {v1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 207
    .line 208
    .line 209
    :cond_9
    iput v0, p0, Lo3/d;->D:I

    .line 210
    .line 211
    iput v2, p0, Lo3/d;->E:I

    .line 212
    .line 213
    iget-object v0, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 214
    .line 215
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->j()V

    .line 216
    .line 217
    .line 218
    :cond_a
    :goto_0
    return-void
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

.method public final G()V
    .locals 4

    .line 1
    iget-object v0, p0, Lo3/d;->A:Lp3/g;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lo3/d;->C:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    iget-object v2, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    iget-object v3, p0, Lo3/d;->A:Lp3/g;

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    iget-object v3, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 30
    .line 31
    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView;->R(Landroid/view/View;)Lr0/e0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    instance-of v3, v2, Lp3/f;

    .line 36
    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    check-cast v2, Lp3/f;

    .line 40
    .line 41
    invoke-virtual {v2}, Lp3/f;->H()V

    .line 42
    .line 43
    .line 44
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iget-object v1, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setLongPressDragEnabled(Z)V

    .line 50
    .line 51
    .line 52
    :cond_2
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

.method public final H()V
    .locals 7

    .line 1
    iget-object v0, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 6
    .line 7
    if-eqz v0, :cond_2

    .line 8
    .line 9
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 22
    .line 23
    iget-object v1, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBitmapBackground(Landroid/graphics/Bitmap;)V

    .line 30
    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 34
    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 38
    .line 39
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    iget-object v0, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 46
    .line 47
    iget-object v1, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    iget-object v1, v1, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 54
    .line 55
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBitmapBackground(Landroid/graphics/Bitmap;)V

    .line 56
    .line 57
    .line 58
    :cond_1
    :goto_0
    iget-object v0, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->j()V

    .line 61
    .line 62
    .line 63
    :cond_2
    iget-object v0, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 64
    .line 65
    const/4 v1, 0x0

    .line 66
    if-eqz v0, :cond_3

    .line 67
    .line 68
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 69
    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    const/4 v0, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_3
    const/4 v0, 0x0

    .line 75
    :goto_1
    iget-object v2, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 76
    .line 77
    if-eqz v2, :cond_4

    .line 78
    .line 79
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 80
    .line 81
    invoke-virtual {v2, v0, v3}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->k0(ZZ)V

    .line 82
    .line 83
    .line 84
    :cond_4
    iget-object v2, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 85
    .line 86
    if-eqz v2, :cond_5

    .line 87
    .line 88
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 89
    .line 90
    invoke-virtual {v2, v0, v3}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->k0(ZZ)V

    .line 91
    .line 92
    .line 93
    :cond_5
    iget-object v0, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 94
    .line 95
    if-eqz v0, :cond_9

    .line 96
    .line 97
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    const/4 v2, 0x0

    .line 102
    :goto_2
    if-ge v2, v0, :cond_9

    .line 103
    .line 104
    iget-object v3, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 105
    .line 106
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 107
    .line 108
    .line 109
    move-result-object v3

    .line 110
    instance-of v4, v3, LD3/d;

    .line 111
    .line 112
    if-eqz v4, :cond_6

    .line 113
    .line 114
    check-cast v3, LD3/d;

    .line 115
    .line 116
    invoke-virtual {v3}, LD3/d;->C0()V

    .line 117
    .line 118
    .line 119
    goto :goto_4

    .line 120
    :cond_6
    instance-of v4, v3, Landroid/view/ViewGroup;

    .line 121
    .line 122
    if-eqz v4, :cond_8

    .line 123
    .line 124
    check-cast v3, Landroid/view/ViewGroup;

    .line 125
    .line 126
    const/4 v4, 0x0

    .line 127
    :goto_3
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 128
    .line 129
    .line 130
    move-result v5

    .line 131
    if-ge v4, v5, :cond_8

    .line 132
    .line 133
    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 134
    .line 135
    .line 136
    move-result-object v5

    .line 137
    instance-of v6, v5, LD3/d;

    .line 138
    .line 139
    if-eqz v6, :cond_7

    .line 140
    .line 141
    check-cast v5, LD3/d;

    .line 142
    .line 143
    invoke-virtual {v5}, LD3/d;->C0()V

    .line 144
    .line 145
    .line 146
    :cond_7
    add-int/lit8 v4, v4, 0x1

    .line 147
    .line 148
    goto :goto_3

    .line 149
    :cond_8
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_9
    return-void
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
.end method

.method public final I(I)V
    .locals 1

    .line 1
    const/16 v0, 0x14

    .line 2
    .line 3
    if-lt p1, v0, :cond_4

    .line 4
    .line 5
    iget-object p1, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 6
    .line 7
    if-eqz p1, :cond_1

    .line 8
    .line 9
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->l()V

    .line 10
    .line 11
    .line 12
    iget-object p1, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 13
    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->isOnCustomContent()Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p1, :cond_1

    .line 21
    .line 22
    :cond_0
    iget-object p1, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBitmapBackground(Landroid/graphics/Bitmap;)V

    .line 26
    .line 27
    .line 28
    :cond_1
    iget-object p1, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 29
    .line 30
    if-eqz p1, :cond_2

    .line 31
    .line 32
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iget-object p1, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 39
    .line 40
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->v()V

    .line 41
    .line 42
    .line 43
    :cond_2
    iget-object p1, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 44
    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_3

    .line 52
    .line 53
    iget-object p1, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->v()V

    .line 56
    .line 57
    .line 58
    :cond_3
    iget-object p1, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 59
    .line 60
    if-eqz p1, :cond_4

    .line 61
    .line 62
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Lr0/T;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {p1}, Lr0/T;->a()V

    .line 67
    .line 68
    .line 69
    :cond_4
    return-void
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

.method public final J(F)V
    .locals 3

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-boolean v0, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->j:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-static {}, Lw3/M;->K()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object v0, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 29
    .line 30
    .line 31
    :cond_1
    iget-object v0, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_2

    .line 40
    .line 41
    iget-object v0, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 44
    .line 45
    .line 46
    :cond_2
    iget-object v0, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 47
    .line 48
    if-nez v0, :cond_3

    .line 49
    .line 50
    goto :goto_1

    .line 51
    :cond_3
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    const/4 v1, 0x0

    .line 56
    :goto_0
    if-ge v1, v0, :cond_4

    .line 57
    .line 58
    iget-object v2, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 59
    .line 60
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v2, p1}, Lo3/d;->K(Landroid/view/View;F)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    :goto_1
    return-void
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

.method public getCallBack()Lcom/anagh/openliquid/internal/N1;
    .locals 1

    .line 1
    iget-object v0, p0, Lo3/d;->F:Landroidx/media/j;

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

.method public final onAttachedToWindow()V
    .locals 3

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lo3/d;->l:Lw3/k0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-boolean v1, p0, Lo3/d;->v:Z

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
    iput-boolean v0, p0, Lo3/d;->v:Z

    .line 17
    .line 18
    :cond_0
    iget-object v0, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 19
    .line 20
    new-instance v1, Lo3/c;

    .line 21
    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v1, p0, v2}, Lo3/c;-><init>(Lo3/d;I)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 30
    .line 31
    new-instance v1, Lo3/c;

    .line 32
    .line 33
    const/4 v2, 0x1

    .line 34
    invoke-direct {v1, p0, v2}, Lo3/c;-><init>(Lo3/d;I)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 38
    .line 39
    .line 40
    return-void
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

.method public onClick(Landroid/view/View;)V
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

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    iget-object v0, p0, Lo3/d;->l:Lw3/k0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v1, p0, Lo3/d;->v:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Lw3/k0;->l(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 10
    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    iput-boolean v0, p0, Lo3/d;->v:Z

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lo3/d;->o:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->l()V

    .line 20
    .line 21
    .line 22
    :cond_1
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 23
    .line 24
    .line 25
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/ViewGroup;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lo3/d;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-object p2, p1, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 9
    .line 10
    if-eqz p2, :cond_1

    .line 11
    .line 12
    iget p1, p1, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 13
    .line 14
    iget p3, p0, Lo3/d;->D:I

    .line 15
    .line 16
    if-ne p1, p3, :cond_0

    .line 17
    .line 18
    iget p1, p2, Lcom/anagh/openliquid/internal/b0;->k:I

    .line 19
    .line 20
    iget p2, p0, Lo3/d;->E:I

    .line 21
    .line 22
    if-eq p1, p2, :cond_1

    .line 23
    .line 24
    :cond_0
    invoke-virtual {p0}, Lo3/d;->F()V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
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

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/ViewGroup;->onVisibilityChanged(Landroid/view/View;I)V

    .line 2
    .line 3
    .line 4
    return-void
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

.method public setDarkMode(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lo3/d;->p:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 6
    .line 7
    invoke-virtual {v0, p1, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->k0(ZZ)V

    .line 8
    .line 9
    .line 10
    :cond_0
    iget-object v0, p0, Lo3/d;->q:Lcom/anagh/openliquid/internal/util/CustomZoomButton;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 15
    .line 16
    invoke-virtual {v0, p1, v1}, Lcom/anagh/openliquid/internal/util/CustomZoomButton;->k0(ZZ)V

    .line 17
    .line 18
    .line 19
    :cond_1
    iget-object v0, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 20
    .line 21
    if-eqz v0, :cond_2

    .line 22
    .line 23
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;->setDarkMode(Z)V

    .line 24
    .line 25
    .line 26
    :cond_2
    iget-object v0, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 27
    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;->setDarkMode(Z)V

    .line 31
    .line 32
    .line 33
    :cond_3
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final w()V
    .locals 4

    .line 1
    iget-object v0, p0, Lo3/d;->A:Lp3/g;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lo3/d;->C:Z

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    iget-object v2, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 10
    .line 11
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    if-ge v1, v2, :cond_1

    .line 16
    .line 17
    iget-object v2, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 18
    .line 19
    invoke-virtual {v2, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    if-eqz v2, :cond_0

    .line 24
    .line 25
    iget-object v3, p0, Lo3/d;->A:Lp3/g;

    .line 26
    .line 27
    if-eqz v3, :cond_0

    .line 28
    .line 29
    iget-object v3, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 30
    .line 31
    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView;->R(Landroid/view/View;)Lr0/e0;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    instance-of v3, v2, Lp3/f;

    .line 36
    .line 37
    if-eqz v3, :cond_0

    .line 38
    .line 39
    check-cast v2, Lp3/f;

    .line 40
    .line 41
    invoke-virtual {v2}, Lp3/f;->F()V

    .line 42
    .line 43
    .line 44
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_1
    iget-object v1, p0, Lo3/d;->x:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 48
    .line 49
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setLongPressDragEnabled(Z)V

    .line 50
    .line 51
    .line 52
    :cond_2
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

.method public final x()V
    .locals 3

    .line 1
    iget-object v0, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 12
    .line 13
    new-instance v1, Lo3/a;

    .line 14
    .line 15
    const/4 v2, 0x3

    .line 16
    invoke-direct {v1, p0, v2}, Lo3/a;-><init>(Lo3/d;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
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

.method public final y()V
    .locals 3

    .line 1
    iget-object v0, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 12
    .line 13
    new-instance v1, Lo3/a;

    .line 14
    .line 15
    const/4 v2, 0x2

    .line 16
    invoke-direct {v1, p0, v2}, Lo3/a;-><init>(Lo3/d;I)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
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
