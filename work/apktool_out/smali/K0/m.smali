.class public final LK0/m;
.super Le5/b;
.source "SourceFile"


# static fields
.field public static t:LK0/m;

.field public static u:LK0/m;

.field public static final v:Ljava/lang/Object;


# instance fields
.field public final k:Landroid/content/Context;

.field public final l:LJ0/b;

.field public final m:Landroidx/work/impl/WorkDatabase;

.field public final n:Lg2/e;

.field public final o:Ljava/util/List;

.field public final p:LK0/b;

.field public final q:Lf5/h;

.field public r:Z

.field public s:Landroid/content/BroadcastReceiver$PendingResult;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "WorkManagerImpl"

    .line 2
    .line 3
    invoke-static {v0}, LJ0/n;->e(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    sput-object v0, LK0/m;->t:LK0/m;

    .line 8
    .line 9
    sput-object v0, LK0/m;->u:LK0/m;

    .line 10
    .line 11
    new-instance v0, Ljava/lang/Object;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    .line 15
    .line 16
    sput-object v0, LK0/m;->v:Ljava/lang/Object;

    .line 17
    .line 18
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
.end method

.method public constructor <init>(Landroid/content/Context;LJ0/b;Lg2/e;)V
    .locals 11

    .line 1
    const/4 v1, 0x2

    .line 2
    const/4 v2, 0x1

    .line 3
    const/4 v7, 0x0

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    const v5, 0x7f05000f

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v5}, Landroid/content/res/Resources;->getBoolean(I)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 16
    .line 17
    .line 18
    move-result-object v5

    .line 19
    iget-object v6, p3, Lg2/e;->l:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v6, LR0/j;

    .line 22
    .line 23
    sget v8, Landroidx/work/impl/WorkDatabase;->l:I

    .line 24
    .line 25
    const-class v8, Landroidx/work/impl/WorkDatabase;

    .line 26
    .line 27
    const/4 v9, 0x0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    const-string v0, "context"

    .line 31
    .line 32
    invoke-static {v5, v0}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    new-instance v0, Ls0/l;

    .line 36
    .line 37
    invoke-direct {v0, v5, v8, v9}, Ls0/l;-><init>(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)V

    .line 38
    .line 39
    .line 40
    iput-boolean v2, v0, Ls0/l;->j:Z

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object v0, LK0/k;->a:[Ljava/lang/String;

    .line 44
    .line 45
    const-string v0, "androidx.work.workdb"

    .line 46
    .line 47
    invoke-static {v5, v8, v0}, Le5/b;->p(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Ls0/l;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    new-instance v8, LK0/f;

    .line 52
    .line 53
    invoke-direct {v8, v5, v7}, LK0/f;-><init>(Landroid/content/Context;I)V

    .line 54
    .line 55
    .line 56
    iput-object v8, v0, Ls0/l;->i:LK0/f;

    .line 57
    .line 58
    :goto_0
    const-string v8, "executor"

    .line 59
    .line 60
    invoke-static {v6, v8}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    .line 62
    .line 63
    iput-object v6, v0, Ls0/l;->g:Ljava/util/concurrent/Executor;

    .line 64
    .line 65
    new-instance v6, LK0/g;

    .line 66
    .line 67
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 68
    .line 69
    .line 70
    iget-object v8, v0, Ls0/l;->d:Ljava/util/ArrayList;

    .line 71
    .line 72
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    new-array v6, v2, [Lt0/a;

    .line 76
    .line 77
    sget-object v8, LK0/j;->a:LK0/h;

    .line 78
    .line 79
    aput-object v8, v6, v7

    .line 80
    .line 81
    invoke-virtual {v0, v6}, Ls0/l;->a([Lt0/a;)V

    .line 82
    .line 83
    .line 84
    new-instance v6, LK0/i;

    .line 85
    .line 86
    const/4 v8, 0x3

    .line 87
    invoke-direct {v6, v5, v1, v8}, LK0/i;-><init>(Landroid/content/Context;II)V

    .line 88
    .line 89
    .line 90
    new-array v8, v2, [Lt0/a;

    .line 91
    .line 92
    aput-object v6, v8, v7

    .line 93
    .line 94
    invoke-virtual {v0, v8}, Ls0/l;->a([Lt0/a;)V

    .line 95
    .line 96
    .line 97
    new-array v6, v2, [Lt0/a;

    .line 98
    .line 99
    sget-object v8, LK0/j;->b:LK0/h;

    .line 100
    .line 101
    aput-object v8, v6, v7

    .line 102
    .line 103
    invoke-virtual {v0, v6}, Ls0/l;->a([Lt0/a;)V

    .line 104
    .line 105
    .line 106
    new-array v6, v2, [Lt0/a;

    .line 107
    .line 108
    sget-object v8, LK0/j;->c:LK0/h;

    .line 109
    .line 110
    aput-object v8, v6, v7

    .line 111
    .line 112
    invoke-virtual {v0, v6}, Ls0/l;->a([Lt0/a;)V

    .line 113
    .line 114
    .line 115
    new-instance v6, LK0/i;

    .line 116
    .line 117
    const/4 v8, 0x5

    .line 118
    const/4 v10, 0x6

    .line 119
    invoke-direct {v6, v5, v8, v10}, LK0/i;-><init>(Landroid/content/Context;II)V

    .line 120
    .line 121
    .line 122
    new-array v8, v2, [Lt0/a;

    .line 123
    .line 124
    aput-object v6, v8, v7

    .line 125
    .line 126
    invoke-virtual {v0, v8}, Ls0/l;->a([Lt0/a;)V

    .line 127
    .line 128
    .line 129
    new-array v6, v2, [Lt0/a;

    .line 130
    .line 131
    sget-object v8, LK0/j;->d:LK0/h;

    .line 132
    .line 133
    aput-object v8, v6, v7

    .line 134
    .line 135
    invoke-virtual {v0, v6}, Ls0/l;->a([Lt0/a;)V

    .line 136
    .line 137
    .line 138
    new-array v6, v2, [Lt0/a;

    .line 139
    .line 140
    sget-object v8, LK0/j;->e:LK0/h;

    .line 141
    .line 142
    aput-object v8, v6, v7

    .line 143
    .line 144
    invoke-virtual {v0, v6}, Ls0/l;->a([Lt0/a;)V

    .line 145
    .line 146
    .line 147
    new-array v6, v2, [Lt0/a;

    .line 148
    .line 149
    sget-object v8, LK0/j;->f:LK0/h;

    .line 150
    .line 151
    aput-object v8, v6, v7

    .line 152
    .line 153
    invoke-virtual {v0, v6}, Ls0/l;->a([Lt0/a;)V

    .line 154
    .line 155
    .line 156
    new-instance v6, LK0/i;

    .line 157
    .line 158
    invoke-direct {v6, v5}, LK0/i;-><init>(Landroid/content/Context;)V

    .line 159
    .line 160
    .line 161
    new-array v8, v2, [Lt0/a;

    .line 162
    .line 163
    aput-object v6, v8, v7

    .line 164
    .line 165
    invoke-virtual {v0, v8}, Ls0/l;->a([Lt0/a;)V

    .line 166
    .line 167
    .line 168
    new-instance v6, LK0/i;

    .line 169
    .line 170
    const/16 v8, 0xa

    .line 171
    .line 172
    const/16 v10, 0xb

    .line 173
    .line 174
    invoke-direct {v6, v5, v8, v10}, LK0/i;-><init>(Landroid/content/Context;II)V

    .line 175
    .line 176
    .line 177
    new-array v5, v2, [Lt0/a;

    .line 178
    .line 179
    aput-object v6, v5, v7

    .line 180
    .line 181
    invoke-virtual {v0, v5}, Ls0/l;->a([Lt0/a;)V

    .line 182
    .line 183
    .line 184
    new-array v5, v2, [Lt0/a;

    .line 185
    .line 186
    sget-object v6, LK0/j;->g:LK0/h;

    .line 187
    .line 188
    aput-object v6, v5, v7

    .line 189
    .line 190
    invoke-virtual {v0, v5}, Ls0/l;->a([Lt0/a;)V

    .line 191
    .line 192
    .line 193
    iput-boolean v7, v0, Ls0/l;->l:Z

    .line 194
    .line 195
    iput-boolean v2, v0, Ls0/l;->m:Z

    .line 196
    .line 197
    invoke-virtual {v0}, Ls0/l;->b()Ls0/m;

    .line 198
    .line 199
    .line 200
    move-result-object v0

    .line 201
    move-object v5, v0

    .line 202
    check-cast v5, Landroidx/work/impl/WorkDatabase;

    .line 203
    .line 204
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 205
    .line 206
    .line 207
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 208
    .line 209
    .line 210
    move-result-object v6

    .line 211
    new-instance v0, LJ0/n;

    .line 212
    .line 213
    iget v8, p2, LJ0/b;->f:I

    .line 214
    .line 215
    invoke-direct {v0, v8, v7}, LJ0/n;-><init>(II)V

    .line 216
    .line 217
    .line 218
    const-class v8, LJ0/n;

    .line 219
    .line 220
    monitor-enter v8

    .line 221
    :try_start_0
    sput-object v0, LJ0/n;->m:LJ0/n;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 222
    .line 223
    monitor-exit v8

    .line 224
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 225
    .line 226
    sget v8, LK0/d;->a:I

    .line 227
    .line 228
    const/16 v8, 0x17

    .line 229
    .line 230
    if-lt v0, v8, :cond_1

    .line 231
    .line 232
    new-instance v0, LM0/d;

    .line 233
    .line 234
    invoke-direct {v0, v6, p0}, LM0/d;-><init>(Landroid/content/Context;LK0/m;)V

    .line 235
    .line 236
    .line 237
    const-class v8, Landroidx/work/impl/background/systemjob/SystemJobService;

    .line 238
    .line 239
    invoke-static {v6, v8, v2}, LR0/g;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    .line 240
    .line 241
    .line 242
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 243
    .line 244
    .line 245
    move-result-object v8

    .line 246
    new-array v9, v7, [Ljava/lang/Throwable;

    .line 247
    .line 248
    invoke-virtual {v8, v9}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 249
    .line 250
    .line 251
    goto :goto_2

    .line 252
    :cond_1
    :try_start_1
    const-string v0, "androidx.work.impl.background.gcm.GcmScheduler"

    .line 253
    .line 254
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    new-array v8, v2, [Ljava/lang/Class;

    .line 259
    .line 260
    const-class v10, Landroid/content/Context;

    .line 261
    .line 262
    aput-object v10, v8, v7

    .line 263
    .line 264
    invoke-virtual {v0, v8}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    new-array v8, v2, [Ljava/lang/Object;

    .line 269
    .line 270
    aput-object v6, v8, v7

    .line 271
    .line 272
    invoke-virtual {v0, v8}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    move-result-object v0

    .line 276
    check-cast v0, LK0/c;

    .line 277
    .line 278
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 279
    .line 280
    .line 281
    move-result-object v8

    .line 282
    new-array v10, v7, [Ljava/lang/Throwable;

    .line 283
    .line 284
    invoke-virtual {v8, v10}, LJ0/n;->a([Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 285
    .line 286
    .line 287
    move-object v9, v0

    .line 288
    goto :goto_1

    .line 289
    :catchall_0
    move-exception v0

    .line 290
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 291
    .line 292
    .line 293
    move-result-object v8

    .line 294
    new-array v10, v2, [Ljava/lang/Throwable;

    .line 295
    .line 296
    aput-object v0, v10, v7

    .line 297
    .line 298
    invoke-virtual {v8, v10}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 299
    .line 300
    .line 301
    :goto_1
    if-nez v9, :cond_2

    .line 302
    .line 303
    new-instance v0, Landroidx/work/impl/background/systemalarm/h;

    .line 304
    .line 305
    invoke-direct {v0, v6}, Landroidx/work/impl/background/systemalarm/h;-><init>(Landroid/content/Context;)V

    .line 306
    .line 307
    .line 308
    const-class v8, Landroidx/work/impl/background/systemalarm/SystemAlarmService;

    .line 309
    .line 310
    invoke-static {v6, v8, v2}, LR0/g;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    .line 311
    .line 312
    .line 313
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 314
    .line 315
    .line 316
    move-result-object v8

    .line 317
    new-array v9, v7, [Ljava/lang/Throwable;

    .line 318
    .line 319
    invoke-virtual {v8, v9}, LJ0/n;->a([Ljava/lang/Throwable;)V

    .line 320
    .line 321
    .line 322
    goto :goto_2

    .line 323
    :cond_2
    move-object v0, v9

    .line 324
    :goto_2
    new-instance v8, LL0/b;

    .line 325
    .line 326
    invoke-direct {v8, v6, p2, p3, p0}, LL0/b;-><init>(Landroid/content/Context;LJ0/b;Lg2/e;LK0/m;)V

    .line 327
    .line 328
    .line 329
    new-array v1, v1, [LK0/c;

    .line 330
    .line 331
    aput-object v0, v1, v7

    .line 332
    .line 333
    aput-object v8, v1, v2

    .line 334
    .line 335
    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 336
    .line 337
    .line 338
    move-result-object v6

    .line 339
    new-instance v1, LK0/b;

    .line 340
    .line 341
    move-object v2, p1

    .line 342
    move-object v3, p2

    .line 343
    move-object v4, p3

    .line 344
    invoke-direct/range {v1 .. v6}, LK0/b;-><init>(Landroid/content/Context;LJ0/b;Lg2/e;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    iput-object v0, p0, LK0/m;->k:Landroid/content/Context;

    .line 352
    .line 353
    iput-object p2, p0, LK0/m;->l:LJ0/b;

    .line 354
    .line 355
    iput-object p3, p0, LK0/m;->n:Lg2/e;

    .line 356
    .line 357
    iput-object v5, p0, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 358
    .line 359
    iput-object v6, p0, LK0/m;->o:Ljava/util/List;

    .line 360
    .line 361
    iput-object v1, p0, LK0/m;->p:LK0/b;

    .line 362
    .line 363
    new-instance v1, Lf5/h;

    .line 364
    .line 365
    const/16 v2, 0x10

    .line 366
    .line 367
    invoke-direct {v1, v2, v5}, Lf5/h;-><init>(ILjava/lang/Object;)V

    .line 368
    .line 369
    .line 370
    iput-object v1, p0, LK0/m;->q:Lf5/h;

    .line 371
    .line 372
    iput-boolean v7, p0, LK0/m;->r:Z

    .line 373
    .line 374
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 375
    .line 376
    const/16 v2, 0x18

    .line 377
    .line 378
    if-lt v1, v2, :cond_4

    .line 379
    .line 380
    invoke-static {v0}, LB2/a;->w(Landroid/content/Context;)Z

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    if-nez v1, :cond_3

    .line 385
    .line 386
    goto :goto_3

    .line 387
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 388
    .line 389
    const-string v1, "Cannot initialize WorkManager in direct boot mode"

    .line 390
    .line 391
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 392
    .line 393
    .line 394
    throw v0

    .line 395
    :cond_4
    :goto_3
    iget-object v1, p0, LK0/m;->n:Lg2/e;

    .line 396
    .line 397
    new-instance v2, LR0/e;

    .line 398
    .line 399
    invoke-direct {v2, v0, p0}, LR0/e;-><init>(Landroid/content/Context;LK0/m;)V

    .line 400
    .line 401
    .line 402
    invoke-virtual {v1, v2}, Lg2/e;->o(Ljava/lang/Runnable;)V

    .line 403
    .line 404
    .line 405
    return-void

    .line 406
    :catchall_1
    move-exception v0

    .line 407
    :try_start_2
    monitor-exit v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 408
    throw v0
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

.method public static Y()LK0/m;
    .locals 2

    .line 1
    sget-object v0, LK0/m;->v:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LK0/m;->t:LK0/m;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    monitor-exit v0

    .line 9
    return-object v1

    .line 10
    :catchall_0
    move-exception v1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, LK0/m;->u:LK0/m;

    .line 13
    .line 14
    monitor-exit v0

    .line 15
    return-object v1

    .line 16
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    throw v1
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

.method public static Z(Landroid/content/Context;)LK0/m;
    .locals 2

    .line 1
    sget-object v0, LK0/m;->v:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {}, LK0/m;->Y()LK0/m;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    monitor-exit v0

    .line 11
    return-object v1

    .line 12
    :catchall_0
    move-exception p0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 15
    .line 16
    .line 17
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 18
    .line 19
    const-string v1, "WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider."

    .line 20
    .line 21
    invoke-direct {p0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0

    .line 25
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    throw p0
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

.method public static a0(Landroid/content/Context;LJ0/b;)V
    .locals 4

    .line 1
    sget-object v0, LK0/m;->v:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, LK0/m;->t:LK0/m;

    .line 5
    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    sget-object v2, LK0/m;->u:LK0/m;

    .line 9
    .line 10
    if-nez v2, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 14
    .line 15
    const-string p1, "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0

    .line 21
    :catchall_0
    move-exception p0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    :goto_0
    if-nez v1, :cond_3

    .line 24
    .line 25
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 26
    .line 27
    .line 28
    move-result-object p0

    .line 29
    sget-object v1, LK0/m;->u:LK0/m;

    .line 30
    .line 31
    if-nez v1, :cond_2

    .line 32
    .line 33
    new-instance v1, LK0/m;

    .line 34
    .line 35
    new-instance v2, Lg2/e;

    .line 36
    .line 37
    iget-object v3, p1, LJ0/b;->b:Ljava/util/concurrent/ExecutorService;

    .line 38
    .line 39
    invoke-direct {v2, v3}, Lg2/e;-><init>(Ljava/util/concurrent/ExecutorService;)V

    .line 40
    .line 41
    .line 42
    invoke-direct {v1, p0, p1, v2}, LK0/m;-><init>(Landroid/content/Context;LJ0/b;Lg2/e;)V

    .line 43
    .line 44
    .line 45
    sput-object v1, LK0/m;->u:LK0/m;

    .line 46
    .line 47
    :cond_2
    sget-object p0, LK0/m;->u:LK0/m;

    .line 48
    .line 49
    sput-object p0, LK0/m;->t:LK0/m;

    .line 50
    .line 51
    :cond_3
    monitor-exit v0

    .line 52
    return-void

    .line 53
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 54
    throw p0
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
.method public final b0()V
    .locals 2

    .line 1
    sget-object v0, LK0/m;->v:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    const/4 v1, 0x1

    .line 5
    :try_start_0
    iput-boolean v1, p0, LK0/m;->r:Z

    .line 6
    .line 7
    iget-object v1, p0, LK0/m;->s:Landroid/content/BroadcastReceiver$PendingResult;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/content/BroadcastReceiver$PendingResult;->finish()V

    .line 12
    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    iput-object v1, p0, LK0/m;->s:Landroid/content/BroadcastReceiver$PendingResult;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    :goto_0
    monitor-exit v0

    .line 21
    return-void

    .line 22
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 23
    throw v1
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

.method public final c0()V
    .locals 6

    .line 1
    iget-object v0, p0, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 2
    .line 3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 4
    .line 5
    const/16 v2, 0x17

    .line 6
    .line 7
    if-lt v1, v2, :cond_0

    .line 8
    .line 9
    iget-object v1, p0, LK0/m;->k:Landroid/content/Context;

    .line 10
    .line 11
    sget v2, LM0/d;->o:I

    .line 12
    .line 13
    const-string v2, "jobscheduler"

    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    check-cast v2, Landroid/app/job/JobScheduler;

    .line 20
    .line 21
    if-eqz v2, :cond_0

    .line 22
    .line 23
    invoke-static {v1, v2}, LM0/d;->e(Landroid/content/Context;Landroid/app/job/JobScheduler;)Ljava/util/ArrayList;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    if-eqz v1, :cond_0

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 30
    .line 31
    .line 32
    move-result v3

    .line 33
    if-nez v3, :cond_0

    .line 34
    .line 35
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    const/4 v4, 0x0

    .line 40
    :goto_0
    if-ge v4, v3, :cond_0

    .line 41
    .line 42
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    add-int/lit8 v4, v4, 0x1

    .line 47
    .line 48
    check-cast v5, Landroid/app/job/JobInfo;

    .line 49
    .line 50
    invoke-virtual {v5}, Landroid/app/job/JobInfo;->getId()I

    .line 51
    .line 52
    .line 53
    move-result v5

    .line 54
    invoke-static {v2, v5}, LM0/d;->a(Landroid/app/job/JobScheduler;I)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {v0}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    iget-object v2, v1, LQ0/j;->a:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast v2, Landroidx/work/impl/WorkDatabase_Impl;

    .line 65
    .line 66
    invoke-virtual {v2}, Ls0/m;->b()V

    .line 67
    .line 68
    .line 69
    iget-object v1, v1, LQ0/j;->i:Ljava/lang/Object;

    .line 70
    .line 71
    check-cast v1, LQ0/e;

    .line 72
    .line 73
    invoke-virtual {v1}, Ls0/p;->a()Lx0/j;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v2}, Ls0/m;->c()V

    .line 78
    .line 79
    .line 80
    :try_start_0
    invoke-virtual {v3}, Lx0/j;->c()I

    .line 81
    .line 82
    .line 83
    invoke-virtual {v2}, Ls0/m;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    .line 85
    .line 86
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v1, v3}, Ls0/p;->c(Lx0/j;)V

    .line 90
    .line 91
    .line 92
    iget-object v1, p0, LK0/m;->l:LJ0/b;

    .line 93
    .line 94
    iget-object v2, p0, LK0/m;->o:Ljava/util/List;

    .line 95
    .line 96
    invoke-static {v1, v0, v2}, LK0/d;->a(LJ0/b;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 97
    .line 98
    .line 99
    return-void

    .line 100
    :catchall_0
    move-exception v0

    .line 101
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v1, v3}, Ls0/p;->c(Lx0/j;)V

    .line 105
    .line 106
    .line 107
    throw v0
.end method

.method public final d0(Ljava/lang/String;Lg2/e;)V
    .locals 3

    .line 1
    iget-object v0, p0, LK0/m;->n:Lg2/e;

    .line 2
    .line 3
    new-instance v1, LB3/g;

    .line 4
    .line 5
    const/16 v2, 0xa

    .line 6
    .line 7
    invoke-direct {v1, v2}, LB3/g;-><init>(I)V

    .line 8
    .line 9
    .line 10
    iput-object p0, v1, LB3/g;->l:Ljava/lang/Object;

    .line 11
    .line 12
    iput-object p1, v1, LB3/g;->m:Ljava/lang/Object;

    .line 13
    .line 14
    iput-object p2, v1, LB3/g;->n:Ljava/lang/Object;

    .line 15
    .line 16
    invoke-virtual {v0, v1}, Lg2/e;->o(Ljava/lang/Runnable;)V

    .line 17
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

.method public final e0(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, LK0/m;->n:Lg2/e;

    .line 2
    .line 3
    new-instance v1, LR0/k;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v1, p0, p1, v2}, LR0/k;-><init>(LK0/m;Ljava/lang/String;Z)V

    .line 7
    .line 8
    .line 9
    invoke-virtual {v0, v1}, Lg2/e;->o(Ljava/lang/Runnable;)V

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
