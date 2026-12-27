.class public final Lcom/anagh/openliquid/internal/H0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:[F

.field public A0:F

.field public B:[F

.field public B0:Z

.field public C:[F

.field public C0:F

.field public D:[F

.field public D0:F

.field public E:[F

.field public E0:F

.field public F:I

.field public F0:F

.field public G:J

.field public G0:F

.field public H:Landroid/animation/ValueAnimator;

.field public H0:F

.field public I:Lcom/anagh/openliquid/internal/G0;

.field public I0:F

.field public J:Lcom/anagh/openliquid/internal/x1;

.field public J0:F

.field public K:Z

.field public K0:F

.field public L:Z

.field public L0:Z

.field public M:Z

.field public M0:Landroid/view/ViewOutlineProvider;

.field public N:Z

.field public final N0:LB2/c;

.field public O:Z

.field public final synthetic O0:Lcom/anagh/openliquid/internal/Folder;

.field public P:Z

.field public Q:Z

.field public R:Z

.field public S:Z

.field public T:Z

.field public U:Z

.field public V:F

.field public W:F

.field public X:F

.field public Y:Z

.field public Z:F

.field public final a:Landroid/view/animation/PathInterpolator;

.field public a0:F

.field public final b:Landroid/view/animation/PathInterpolator;

.field public b0:F

.field public final c:F

.field public c0:F

.field public final d:F

.field public d0:F

.field public final e:Landroid/graphics/Rect;

.field public e0:F

.field public final f:[I

.field public f0:F

.field public final g:[F

.field public g0:F

.field public final h:[Landroid/view/ViewGroup;

.field public h0:F

.field public final i:[Z

.field public i0:F

.field public final j:[Z

.field public j0:F

.field public k:I

.field public k0:F

.field public final l:[Landroid/view/ViewGroup;

.field public l0:F

.field public final m:[Z

.field public m0:F

.field public final n:[Z

.field public n0:F

.field public o:I

.field public o0:Z

.field public p:[Lcom/anagh/openliquid/internal/BubbleTextView;

.field public p0:F

.field public q:[Z

.field public q0:F

.field public r:[F

.field public r0:F

.field public s:[F

.field public s0:F

.field public t:[F

.field public t0:F

.field public u:[F

.field public u0:F

.field public v:[F

.field public v0:F

.field public w:[F

.field public w0:F

.field public x:[F

.field public x0:F

.field public y:[F

.field public y0:F

.field public z:[F

.field public z0:F


# direct methods
.method public constructor <init>(Lcom/anagh/openliquid/internal/Folder;FF)V
    .locals 6

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 5
    .line 6
    new-instance p1, Landroid/view/animation/PathInterpolator;

    .line 7
    .line 8
    const v0, 0x3eb851ec    # 0.36f

    .line 9
    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    const v2, 0x3e3851ec    # 0.18f

    .line 13
    .line 14
    .line 15
    const/high16 v3, 0x3f800000    # 1.0f

    .line 16
    .line 17
    invoke-direct {p1, v0, v1, v2, v3}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 18
    .line 19
    .line 20
    iput-object p1, p0, Lcom/anagh/openliquid/internal/H0;->a:Landroid/view/animation/PathInterpolator;

    .line 21
    .line 22
    new-instance p1, Landroid/view/animation/PathInterpolator;

    .line 23
    .line 24
    const v0, 0x3e75c28f    # 0.24f

    .line 25
    .line 26
    .line 27
    const v2, 0x3ea3d70a    # 0.32f

    .line 28
    .line 29
    .line 30
    invoke-direct {p1, v0, v1, v2, v3}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 31
    .line 32
    .line 33
    iput-object p1, p0, Lcom/anagh/openliquid/internal/H0;->b:Landroid/view/animation/PathInterpolator;

    .line 34
    .line 35
    new-instance p1, Landroid/graphics/Rect;

    .line 36
    .line 37
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 38
    .line 39
    .line 40
    iput-object p1, p0, Lcom/anagh/openliquid/internal/H0;->e:Landroid/graphics/Rect;

    .line 41
    .line 42
    const/4 p1, 0x2

    .line 43
    new-array p1, p1, [I

    .line 44
    .line 45
    iput-object p1, p0, Lcom/anagh/openliquid/internal/H0;->f:[I

    .line 46
    .line 47
    const/4 p1, 0x4

    .line 48
    new-array v0, p1, [F

    .line 49
    .line 50
    iput-object v0, p0, Lcom/anagh/openliquid/internal/H0;->g:[F

    .line 51
    .line 52
    new-array v0, p1, [Landroid/view/ViewGroup;

    .line 53
    .line 54
    iput-object v0, p0, Lcom/anagh/openliquid/internal/H0;->h:[Landroid/view/ViewGroup;

    .line 55
    .line 56
    new-array v0, p1, [Z

    .line 57
    .line 58
    iput-object v0, p0, Lcom/anagh/openliquid/internal/H0;->i:[Z

    .line 59
    .line 60
    new-array p1, p1, [Z

    .line 61
    .line 62
    iput-object p1, p0, Lcom/anagh/openliquid/internal/H0;->j:[Z

    .line 63
    .line 64
    const/4 p1, 0x0

    .line 65
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->k:I

    .line 66
    .line 67
    const/4 v0, 0x3

    .line 68
    new-array v2, v0, [Landroid/view/ViewGroup;

    .line 69
    .line 70
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->l:[Landroid/view/ViewGroup;

    .line 71
    .line 72
    new-array v2, v0, [Z

    .line 73
    .line 74
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->m:[Z

    .line 75
    .line 76
    new-array v0, v0, [Z

    .line 77
    .line 78
    iput-object v0, p0, Lcom/anagh/openliquid/internal/H0;->n:[Z

    .line 79
    .line 80
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->o:I

    .line 81
    .line 82
    const/16 v0, 0x19

    .line 83
    .line 84
    new-array v2, v0, [Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 85
    .line 86
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->p:[Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 87
    .line 88
    new-array v2, v0, [Z

    .line 89
    .line 90
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->q:[Z

    .line 91
    .line 92
    new-array v2, v0, [F

    .line 93
    .line 94
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->r:[F

    .line 95
    .line 96
    new-array v2, v0, [F

    .line 97
    .line 98
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->s:[F

    .line 99
    .line 100
    new-array v2, v0, [F

    .line 101
    .line 102
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->t:[F

    .line 103
    .line 104
    new-array v2, v0, [F

    .line 105
    .line 106
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->u:[F

    .line 107
    .line 108
    new-array v2, v0, [F

    .line 109
    .line 110
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->v:[F

    .line 111
    .line 112
    new-array v2, v0, [F

    .line 113
    .line 114
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->w:[F

    .line 115
    .line 116
    new-array v2, v0, [F

    .line 117
    .line 118
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->x:[F

    .line 119
    .line 120
    new-array v2, v0, [F

    .line 121
    .line 122
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->y:[F

    .line 123
    .line 124
    new-array v2, v0, [F

    .line 125
    .line 126
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->z:[F

    .line 127
    .line 128
    new-array v2, v0, [F

    .line 129
    .line 130
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->A:[F

    .line 131
    .line 132
    new-array v2, v0, [F

    .line 133
    .line 134
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->B:[F

    .line 135
    .line 136
    new-array v2, v0, [F

    .line 137
    .line 138
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->C:[F

    .line 139
    .line 140
    new-array v2, v0, [F

    .line 141
    .line 142
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->D:[F

    .line 143
    .line 144
    new-array v0, v0, [F

    .line 145
    .line 146
    iput-object v0, p0, Lcom/anagh/openliquid/internal/H0;->E:[F

    .line 147
    .line 148
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 149
    .line 150
    const-wide/16 v4, 0x0

    .line 151
    .line 152
    iput-wide v4, p0, Lcom/anagh/openliquid/internal/H0;->G:J

    .line 153
    .line 154
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->K:Z

    .line 155
    .line 156
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->L:Z

    .line 157
    .line 158
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->M:Z

    .line 159
    .line 160
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->N:Z

    .line 161
    .line 162
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->O:Z

    .line 163
    .line 164
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->P:Z

    .line 165
    .line 166
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->Q:Z

    .line 167
    .line 168
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->R:Z

    .line 169
    .line 170
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->S:Z

    .line 171
    .line 172
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->T:Z

    .line 173
    .line 174
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->U:Z

    .line 175
    .line 176
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->V:F

    .line 177
    .line 178
    const v0, 0x3de147ae    # 0.11f

    .line 179
    .line 180
    .line 181
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->W:F

    .line 182
    .line 183
    const/high16 v0, -0x40800000    # -1.0f

    .line 184
    .line 185
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->X:F

    .line 186
    .line 187
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->Y:Z

    .line 188
    .line 189
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 190
    .line 191
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->a0:F

    .line 192
    .line 193
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->b0:F

    .line 194
    .line 195
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->c0:F

    .line 196
    .line 197
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->d0:F

    .line 198
    .line 199
    const/high16 v2, 0x3f000000    # 0.5f

    .line 200
    .line 201
    iput v2, p0, Lcom/anagh/openliquid/internal/H0;->e0:F

    .line 202
    .line 203
    iput v2, p0, Lcom/anagh/openliquid/internal/H0;->f0:F

    .line 204
    .line 205
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->g0:F

    .line 206
    .line 207
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->h0:F

    .line 208
    .line 209
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->i0:F

    .line 210
    .line 211
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->j0:F

    .line 212
    .line 213
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->k0:F

    .line 214
    .line 215
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->l0:F

    .line 216
    .line 217
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 218
    .line 219
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 220
    .line 221
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->o0:Z

    .line 222
    .line 223
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->p0:F

    .line 224
    .line 225
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->q0:F

    .line 226
    .line 227
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->r0:F

    .line 228
    .line 229
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->s0:F

    .line 230
    .line 231
    const v2, 0x3e4ccccd    # 0.2f

    .line 232
    .line 233
    .line 234
    iput v2, p0, Lcom/anagh/openliquid/internal/H0;->t0:F

    .line 235
    .line 236
    iput v2, p0, Lcom/anagh/openliquid/internal/H0;->u0:F

    .line 237
    .line 238
    const v3, 0x4019999a    # 2.4f

    .line 239
    .line 240
    .line 241
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->v0:F

    .line 242
    .line 243
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->w0:F

    .line 244
    .line 245
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->x0:F

    .line 246
    .line 247
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->y0:F

    .line 248
    .line 249
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->z0:F

    .line 250
    .line 251
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->A0:F

    .line 252
    .line 253
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->B0:Z

    .line 254
    .line 255
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->C0:F

    .line 256
    .line 257
    iput v2, p0, Lcom/anagh/openliquid/internal/H0;->D0:F

    .line 258
    .line 259
    iput v2, p0, Lcom/anagh/openliquid/internal/H0;->E0:F

    .line 260
    .line 261
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->F0:F

    .line 262
    .line 263
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->G0:F

    .line 264
    .line 265
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->H0:F

    .line 266
    .line 267
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->I0:F

    .line 268
    .line 269
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->J0:F

    .line 270
    .line 271
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->K0:F

    .line 272
    .line 273
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->L0:Z

    .line 274
    .line 275
    new-instance p1, LB2/c;

    .line 276
    .line 277
    const/4 v0, 0x3

    .line 278
    invoke-direct {p1, v0, p0}, LB2/c;-><init>(ILjava/lang/Object;)V

    .line 279
    .line 280
    .line 281
    iput-object p1, p0, Lcom/anagh/openliquid/internal/H0;->N0:LB2/c;

    .line 282
    .line 283
    iput p2, p0, Lcom/anagh/openliquid/internal/H0;->c:F

    .line 284
    .line 285
    const/high16 p1, 0x42080000    # 34.0f

    .line 286
    .line 287
    mul-float p3, p3, p1

    .line 288
    .line 289
    iput p3, p0, Lcom/anagh/openliquid/internal/H0;->d:F

    .line 290
    .line 291
    return-void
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


# virtual methods
.method public final a(F)V
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static/range {p1 .. p1}, Lm3/n;->b(F)F

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    iput v1, v0, Lcom/anagh/openliquid/internal/H0;->V:F

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/H0;->s(FZ)V

    .line 11
    .line 12
    .line 13
    iget-object v3, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 14
    .line 15
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    instance-of v4, v3, Lcom/anagh/openliquid/internal/DragLayer;

    .line 20
    .line 21
    if-eqz v4, :cond_0

    .line 22
    .line 23
    check-cast v3, Lcom/anagh/openliquid/internal/DragLayer;

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v3, 0x0

    .line 27
    :goto_0
    iget v4, v0, Lcom/anagh/openliquid/internal/H0;->g0:F

    .line 28
    .line 29
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->k0:F

    .line 30
    .line 31
    invoke-static {v4, v6, v1}, Lm3/n;->n(FFF)F

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->h0:F

    .line 36
    .line 37
    iget v7, v0, Lcom/anagh/openliquid/internal/H0;->l0:F

    .line 38
    .line 39
    invoke-static {v6, v7, v1}, Lm3/n;->n(FFF)F

    .line 40
    .line 41
    .line 42
    move-result v6

    .line 43
    iget v7, v0, Lcom/anagh/openliquid/internal/H0;->i0:F

    .line 44
    .line 45
    iget v8, v0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 46
    .line 47
    invoke-static {v7, v8, v1}, Lm3/n;->n(FFF)F

    .line 48
    .line 49
    .line 50
    move-result v7

    .line 51
    iget v8, v0, Lcom/anagh/openliquid/internal/H0;->j0:F

    .line 52
    .line 53
    iget v9, v0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 54
    .line 55
    invoke-static {v8, v9, v1}, Lm3/n;->n(FFF)F

    .line 56
    .line 57
    .line 58
    move-result v8

    .line 59
    iget v9, v0, Lcom/anagh/openliquid/internal/H0;->w0:F

    .line 60
    .line 61
    iget v10, v0, Lcom/anagh/openliquid/internal/H0;->G0:F

    .line 62
    .line 63
    invoke-static {v9, v10, v1}, Lm3/n;->n(FFF)F

    .line 64
    .line 65
    .line 66
    move-result v9

    .line 67
    iget v10, v0, Lcom/anagh/openliquid/internal/H0;->x0:F

    .line 68
    .line 69
    iget v11, v0, Lcom/anagh/openliquid/internal/H0;->H0:F

    .line 70
    .line 71
    invoke-static {v10, v11, v1}, Lm3/n;->n(FFF)F

    .line 72
    .line 73
    .line 74
    move-result v10

    .line 75
    iget v11, v0, Lcom/anagh/openliquid/internal/H0;->t0:F

    .line 76
    .line 77
    iget v12, v0, Lcom/anagh/openliquid/internal/H0;->D0:F

    .line 78
    .line 79
    invoke-static {v11, v12, v1}, Lm3/n;->n(FFF)F

    .line 80
    .line 81
    .line 82
    move-result v11

    .line 83
    iget v12, v0, Lcom/anagh/openliquid/internal/H0;->u0:F

    .line 84
    .line 85
    iget v13, v0, Lcom/anagh/openliquid/internal/H0;->E0:F

    .line 86
    .line 87
    invoke-static {v12, v13, v1}, Lm3/n;->n(FFF)F

    .line 88
    .line 89
    .line 90
    move-result v12

    .line 91
    iget-object v13, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 92
    .line 93
    iget-object v13, v13, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 94
    .line 95
    const/4 v15, 0x0

    .line 96
    if-eqz v13, :cond_1

    .line 97
    .line 98
    iget v13, v0, Lcom/anagh/openliquid/internal/H0;->W:F

    .line 99
    .line 100
    cmpl-float v13, v13, v15

    .line 101
    .line 102
    if-lez v13, :cond_1

    .line 103
    .line 104
    const/4 v13, 0x1

    .line 105
    goto :goto_1

    .line 106
    :cond_1
    const/4 v13, 0x0

    .line 107
    :goto_1
    const v16, 0x3d1ba5e3    # 0.038f

    .line 108
    .line 109
    .line 110
    const v5, 0x3ca3d70a    # 0.02f

    .line 111
    .line 112
    .line 113
    if-eqz v13, :cond_2

    .line 114
    .line 115
    iget v15, v0, Lcom/anagh/openliquid/internal/H0;->W:F

    .line 116
    .line 117
    sub-float v15, v15, v16

    .line 118
    .line 119
    invoke-static {v5, v15}, Ljava/lang/Math;->max(FF)F

    .line 120
    .line 121
    .line 122
    move-result v15

    .line 123
    goto :goto_2

    .line 124
    :cond_2
    const/4 v15, 0x0

    .line 125
    :goto_2
    if-eqz v13, :cond_3

    .line 126
    .line 127
    iget v5, v0, Lcom/anagh/openliquid/internal/H0;->W:F

    .line 128
    .line 129
    add-float v5, v5, v16

    .line 130
    .line 131
    const v2, 0x3eb33333    # 0.35f

    .line 132
    .line 133
    .line 134
    invoke-static {v2, v5}, Ljava/lang/Math;->min(FF)F

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    goto :goto_3

    .line 139
    :cond_3
    const/4 v2, 0x0

    .line 140
    :goto_3
    if-nez v13, :cond_4

    .line 141
    .line 142
    :goto_4
    const/high16 v5, 0x3f800000    # 1.0f

    .line 143
    .line 144
    :goto_5
    const/high16 v20, 0x3f800000    # 1.0f

    .line 145
    .line 146
    goto :goto_6

    .line 147
    :cond_4
    cmpg-float v19, v1, v15

    .line 148
    .line 149
    if-gtz v19, :cond_5

    .line 150
    .line 151
    const/4 v5, 0x0

    .line 152
    goto :goto_5

    .line 153
    :cond_5
    cmpl-float v19, v1, v2

    .line 154
    .line 155
    if-ltz v19, :cond_6

    .line 156
    .line 157
    goto :goto_4

    .line 158
    :cond_6
    invoke-static {v15, v2, v1}, Lm3/n;->o(FFF)F

    .line 159
    .line 160
    .line 161
    move-result v19

    .line 162
    move/from16 v5, v19

    .line 163
    .line 164
    goto :goto_5

    .line 165
    :goto_6
    const v19, 0x3f7fbe77    # 0.999f

    .line 166
    .line 167
    .line 168
    if-eqz v13, :cond_7

    .line 169
    .line 170
    cmpg-float v13, v5, v19

    .line 171
    .line 172
    if-gez v13, :cond_7

    .line 173
    .line 174
    const/4 v13, 0x1

    .line 175
    goto :goto_7

    .line 176
    :cond_7
    const/4 v13, 0x0

    .line 177
    :goto_7
    iget-object v14, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 178
    .line 179
    iget-object v14, v14, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 180
    .line 181
    move/from16 v22, v2

    .line 182
    .line 183
    const v23, 0x3ba3d70a    # 0.005f

    .line 184
    .line 185
    .line 186
    const/high16 v24, 0x3e800000    # 0.25f

    .line 187
    .line 188
    const v25, 0x3b03126f    # 0.002f

    .line 189
    .line 190
    .line 191
    const/high16 v26, 0x3f000000    # 0.5f

    .line 192
    .line 193
    const v2, 0x3d4ccccd    # 0.05f

    .line 194
    .line 195
    .line 196
    if-eqz v14, :cond_12

    .line 197
    .line 198
    if-eqz v13, :cond_10

    .line 199
    .line 200
    const/4 v13, 0x1

    .line 201
    iput-boolean v13, v0, Lcom/anagh/openliquid/internal/H0;->Y:Z

    .line 202
    .line 203
    iget v13, v0, Lcom/anagh/openliquid/internal/H0;->i0:F

    .line 204
    .line 205
    div-float v13, v7, v13

    .line 206
    .line 207
    invoke-static {v2, v13}, Ljava/lang/Math;->max(FF)F

    .line 208
    .line 209
    .line 210
    move-result v13

    .line 211
    iget v14, v0, Lcom/anagh/openliquid/internal/H0;->j0:F

    .line 212
    .line 213
    div-float v14, v8, v14

    .line 214
    .line 215
    invoke-static {v2, v14}, Ljava/lang/Math;->max(FF)F

    .line 216
    .line 217
    .line 218
    move-result v14

    .line 219
    iget v2, v0, Lcom/anagh/openliquid/internal/H0;->g0:F

    .line 220
    .line 221
    sub-float v2, v4, v2

    .line 222
    .line 223
    move/from16 v27, v2

    .line 224
    .line 225
    iget v2, v0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 226
    .line 227
    move/from16 v28, v2

    .line 228
    .line 229
    div-float v2, v27, v28

    .line 230
    .line 231
    move-object/from16 v27, v3

    .line 232
    .line 233
    iget v3, v0, Lcom/anagh/openliquid/internal/H0;->h0:F

    .line 234
    .line 235
    sub-float v3, v6, v3

    .line 236
    .line 237
    div-float v3, v3, v28

    .line 238
    .line 239
    move/from16 v28, v4

    .line 240
    .line 241
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 242
    .line 243
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 244
    .line 245
    invoke-virtual {v4}, Landroid/view/View;->getVisibility()I

    .line 246
    .line 247
    .line 248
    move-result v4

    .line 249
    if-eqz v4, :cond_8

    .line 250
    .line 251
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 252
    .line 253
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 254
    .line 255
    move/from16 v29, v6

    .line 256
    .line 257
    const/4 v6, 0x0

    .line 258
    invoke-virtual {v4, v6}, Lcom/anagh/openliquid/internal/FolderIcon;->setVisibility(I)V

    .line 259
    .line 260
    .line 261
    goto :goto_8

    .line 262
    :cond_8
    move/from16 v29, v6

    .line 263
    .line 264
    :goto_8
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 265
    .line 266
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 267
    .line 268
    invoke-virtual {v4}, Landroid/view/View;->getAlpha()F

    .line 269
    .line 270
    .line 271
    move-result v4

    .line 272
    cmpl-float v4, v4, v20

    .line 273
    .line 274
    if-eqz v4, :cond_9

    .line 275
    .line 276
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 277
    .line 278
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 279
    .line 280
    const/high16 v6, 0x3f800000    # 1.0f

    .line 281
    .line 282
    invoke-virtual {v4, v6}, Landroid/view/View;->setAlpha(F)V

    .line 283
    .line 284
    .line 285
    :cond_9
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 286
    .line 287
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 288
    .line 289
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->e0:F

    .line 290
    .line 291
    invoke-virtual {v4, v6}, Landroid/view/View;->setPivotX(F)V

    .line 292
    .line 293
    .line 294
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 295
    .line 296
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 297
    .line 298
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->f0:F

    .line 299
    .line 300
    invoke-virtual {v4, v6}, Landroid/view/View;->setPivotY(F)V

    .line 301
    .line 302
    .line 303
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 304
    .line 305
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 306
    .line 307
    invoke-virtual {v4, v13}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 308
    .line 309
    .line 310
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 311
    .line 312
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 313
    .line 314
    invoke-virtual {v4, v14}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 315
    .line 316
    .line 317
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 318
    .line 319
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 320
    .line 321
    invoke-virtual {v4, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 322
    .line 323
    .line 324
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 325
    .line 326
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 327
    .line 328
    invoke-virtual {v2, v3}, Landroid/view/View;->setTranslationY(F)V

    .line 329
    .line 330
    .line 331
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 332
    .line 333
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 334
    .line 335
    iget-object v2, v2, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 336
    .line 337
    if-eqz v2, :cond_a

    .line 338
    .line 339
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 340
    .line 341
    .line 342
    move-result-object v2

    .line 343
    if-eqz v2, :cond_a

    .line 344
    .line 345
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 346
    .line 347
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 348
    .line 349
    iget-object v2, v2, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 350
    .line 351
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 352
    .line 353
    .line 354
    move-result-object v2

    .line 355
    const/high16 v3, 0x3f400000    # 0.75f

    .line 356
    .line 357
    mul-float v15, v15, v3

    .line 358
    .line 359
    const v3, 0x3ca3d70a    # 0.02f

    .line 360
    .line 361
    .line 362
    invoke-static {v3, v15}, Ljava/lang/Math;->max(FF)F

    .line 363
    .line 364
    .line 365
    move-result v3

    .line 366
    const/4 v4, 0x0

    .line 367
    invoke-static {v4, v3, v1}, Lm3/n;->o(FFF)F

    .line 368
    .line 369
    .line 370
    move-result v3

    .line 371
    const/high16 v20, 0x3f800000    # 1.0f

    .line 372
    .line 373
    sub-float v3, v20, v3

    .line 374
    .line 375
    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 376
    .line 377
    .line 378
    cmpg-float v3, v3, v25

    .line 379
    .line 380
    if-gtz v3, :cond_a

    .line 381
    .line 382
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/H0;->P:Z

    .line 383
    .line 384
    if-eqz v3, :cond_a

    .line 385
    .line 386
    const/4 v3, 0x0

    .line 387
    const/4 v6, 0x0

    .line 388
    invoke-virtual {v2, v6, v3}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 389
    .line 390
    .line 391
    iput-boolean v6, v0, Lcom/anagh/openliquid/internal/H0;->P:Z

    .line 392
    .line 393
    :cond_a
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 394
    .line 395
    iget-object v3, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 396
    .line 397
    if-eqz v3, :cond_c

    .line 398
    .line 399
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 400
    .line 401
    .line 402
    move-result v3

    .line 403
    if-nez v3, :cond_b

    .line 404
    .line 405
    goto :goto_9

    .line 406
    :cond_b
    iget v3, v0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 407
    .line 408
    mul-float v13, v13, v3

    .line 409
    .line 410
    mul-float v14, v14, v3

    .line 411
    .line 412
    iget v3, v0, Lcom/anagh/openliquid/internal/H0;->c0:F

    .line 413
    .line 414
    iget v4, v0, Lcom/anagh/openliquid/internal/H0;->d0:F

    .line 415
    .line 416
    invoke-static {v9, v13, v14, v3, v4}, Lm3/n;->c(FFFFF)F

    .line 417
    .line 418
    .line 419
    move-result v3

    .line 420
    add-float/2addr v13, v14

    .line 421
    mul-float v13, v13, v26

    .line 422
    .line 423
    const v4, 0x3d4ccccd    # 0.05f

    .line 424
    .line 425
    .line 426
    invoke-static {v4, v13}, Ljava/lang/Math;->max(FF)F

    .line 427
    .line 428
    .line 429
    move-result v6

    .line 430
    div-float v4, v10, v6

    .line 431
    .line 432
    const/high16 v6, 0x3f000000    # 0.5f

    .line 433
    .line 434
    invoke-static {v6, v4}, Ljava/lang/Math;->max(FF)F

    .line 435
    .line 436
    .line 437
    move-result v4

    .line 438
    iget v13, v0, Lcom/anagh/openliquid/internal/H0;->y0:F

    .line 439
    .line 440
    sub-float v13, v3, v13

    .line 441
    .line 442
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 443
    .line 444
    .line 445
    move-result v13

    .line 446
    cmpl-float v13, v13, v6

    .line 447
    .line 448
    if-gtz v13, :cond_d

    .line 449
    .line 450
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->z0:F

    .line 451
    .line 452
    sub-float v6, v4, v6

    .line 453
    .line 454
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 455
    .line 456
    .line 457
    move-result v6

    .line 458
    cmpl-float v6, v6, v24

    .line 459
    .line 460
    if-gtz v6, :cond_d

    .line 461
    .line 462
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->A0:F

    .line 463
    .line 464
    sub-float v6, v11, v6

    .line 465
    .line 466
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 467
    .line 468
    .line 469
    move-result v6

    .line 470
    cmpl-float v6, v6, v23

    .line 471
    .line 472
    if-lez v6, :cond_c

    .line 473
    .line 474
    goto :goto_a

    .line 475
    :cond_c
    :goto_9
    const/4 v2, 0x0

    .line 476
    goto :goto_b

    .line 477
    :cond_d
    :goto_a
    iput v3, v0, Lcom/anagh/openliquid/internal/H0;->y0:F

    .line 478
    .line 479
    iput v4, v0, Lcom/anagh/openliquid/internal/H0;->z0:F

    .line 480
    .line 481
    iput v11, v0, Lcom/anagh/openliquid/internal/H0;->A0:F

    .line 482
    .line 483
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 484
    .line 485
    invoke-virtual {v2, v3, v11, v12, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T(FFFF)V

    .line 486
    .line 487
    .line 488
    const/4 v2, 0x1

    .line 489
    :goto_b
    iget-object v3, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 490
    .line 491
    iget-object v3, v3, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 492
    .line 493
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 494
    .line 495
    .line 496
    move-result v3

    .line 497
    if-eqz v3, :cond_f

    .line 498
    .line 499
    iget-object v3, v0, Lcom/anagh/openliquid/internal/H0;->f:[I

    .line 500
    .line 501
    const/16 v16, 0x0

    .line 502
    .line 503
    aget v4, v3, v16

    .line 504
    .line 505
    int-to-float v4, v4

    .line 506
    add-float v4, v4, v28

    .line 507
    .line 508
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->c0:F

    .line 509
    .line 510
    const/high16 v26, 0x3f000000    # 0.5f

    .line 511
    .line 512
    mul-float v6, v6, v26

    .line 513
    .line 514
    sub-float/2addr v4, v6

    .line 515
    const/16 v21, 0x1

    .line 516
    .line 517
    aget v3, v3, v21

    .line 518
    .line 519
    int-to-float v3, v3

    .line 520
    add-float v3, v3, v29

    .line 521
    .line 522
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->d0:F

    .line 523
    .line 524
    mul-float v6, v6, v26

    .line 525
    .line 526
    sub-float/2addr v3, v6

    .line 527
    iget-object v6, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 528
    .line 529
    iget-object v6, v6, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 530
    .line 531
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeftPx()F

    .line 532
    .line 533
    .line 534
    move-result v6

    .line 535
    sub-float/2addr v4, v6

    .line 536
    iget-object v6, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 537
    .line 538
    iget-object v6, v6, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 539
    .line 540
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTopPx()F

    .line 541
    .line 542
    .line 543
    move-result v6

    .line 544
    sub-float/2addr v3, v6

    .line 545
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->c0:F

    .line 546
    .line 547
    div-float v6, v7, v6

    .line 548
    .line 549
    iget v13, v0, Lcom/anagh/openliquid/internal/H0;->d0:F

    .line 550
    .line 551
    div-float v13, v8, v13

    .line 552
    .line 553
    if-eqz v2, :cond_e

    .line 554
    .line 555
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 556
    .line 557
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 558
    .line 559
    invoke-virtual {v2, v4, v3, v6, v13}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->Y(FFFF)V

    .line 560
    .line 561
    .line 562
    goto :goto_c

    .line 563
    :cond_e
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 564
    .line 565
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 566
    .line 567
    invoke-virtual {v2, v4, v3, v6, v13}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->c0(FFFF)V

    .line 568
    .line 569
    .line 570
    goto :goto_c

    .line 571
    :cond_f
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 572
    .line 573
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 574
    .line 575
    const/4 v4, 0x0

    .line 576
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/FolderIcon;->q0(F)V

    .line 577
    .line 578
    .line 579
    :goto_c
    if-eqz v27, :cond_13

    .line 580
    .line 581
    invoke-virtual/range {v27 .. v27}, Lcom/anagh/openliquid/internal/DragLayer;->invalidateExcludedIconOverlay()V

    .line 582
    .line 583
    .line 584
    goto :goto_d

    .line 585
    :cond_10
    move-object/from16 v27, v3

    .line 586
    .line 587
    move/from16 v28, v4

    .line 588
    .line 589
    move/from16 v29, v6

    .line 590
    .line 591
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/H0;->Y:Z

    .line 592
    .line 593
    const/4 v3, 0x4

    .line 594
    if-nez v2, :cond_11

    .line 595
    .line 596
    invoke-virtual {v14}, Landroid/view/View;->getVisibility()I

    .line 597
    .line 598
    .line 599
    move-result v2

    .line 600
    if-eq v2, v3, :cond_13

    .line 601
    .line 602
    :cond_11
    const/4 v6, 0x0

    .line 603
    iput-boolean v6, v0, Lcom/anagh/openliquid/internal/H0;->Y:Z

    .line 604
    .line 605
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 606
    .line 607
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 608
    .line 609
    const/4 v4, 0x0

    .line 610
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 611
    .line 612
    .line 613
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 614
    .line 615
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 616
    .line 617
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/FolderIcon;->setVisibility(I)V

    .line 618
    .line 619
    .line 620
    if-eqz v27, :cond_13

    .line 621
    .line 622
    invoke-virtual/range {v27 .. v27}, Lcom/anagh/openliquid/internal/DragLayer;->invalidateExcludedIconOverlay()V

    .line 623
    .line 624
    .line 625
    goto :goto_d

    .line 626
    :cond_12
    move/from16 v28, v4

    .line 627
    .line 628
    move/from16 v29, v6

    .line 629
    .line 630
    :cond_13
    :goto_d
    const v2, 0x3a83126f    # 0.001f

    .line 631
    .line 632
    .line 633
    cmpg-float v3, v5, v2

    .line 634
    .line 635
    if-gtz v3, :cond_18

    .line 636
    .line 637
    const/4 v6, 0x0

    .line 638
    invoke-virtual {v0, v6}, Lcom/anagh/openliquid/internal/H0;->q(Z)V

    .line 639
    .line 640
    .line 641
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 642
    .line 643
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 644
    .line 645
    if-eqz v1, :cond_14

    .line 646
    .line 647
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 648
    .line 649
    .line 650
    move-result v1

    .line 651
    const/4 v4, 0x0

    .line 652
    cmpl-float v1, v1, v4

    .line 653
    .line 654
    if-eqz v1, :cond_15

    .line 655
    .line 656
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 657
    .line 658
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 659
    .line 660
    invoke-virtual {v1, v4}, Landroid/view/View;->setAlpha(F)V

    .line 661
    .line 662
    .line 663
    goto :goto_e

    .line 664
    :cond_14
    const/4 v4, 0x0

    .line 665
    :cond_15
    :goto_e
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 666
    .line 667
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 668
    .line 669
    if-eqz v1, :cond_16

    .line 670
    .line 671
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 672
    .line 673
    .line 674
    move-result v1

    .line 675
    cmpl-float v1, v1, v4

    .line 676
    .line 677
    if-eqz v1, :cond_16

    .line 678
    .line 679
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 680
    .line 681
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 682
    .line 683
    invoke-virtual {v1, v4}, Landroid/view/View;->setAlpha(F)V

    .line 684
    .line 685
    .line 686
    :cond_16
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 687
    .line 688
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 689
    .line 690
    if-eqz v1, :cond_17

    .line 691
    .line 692
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 693
    .line 694
    .line 695
    move-result v1

    .line 696
    cmpl-float v1, v1, v4

    .line 697
    .line 698
    if-eqz v1, :cond_17

    .line 699
    .line 700
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 701
    .line 702
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 703
    .line 704
    invoke-virtual {v1, v4}, Landroid/view/View;->setAlpha(F)V

    .line 705
    .line 706
    .line 707
    :cond_17
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 708
    .line 709
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->w:Landroid/view/View;

    .line 710
    .line 711
    if-eqz v1, :cond_3e

    .line 712
    .line 713
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 714
    .line 715
    .line 716
    move-result v1

    .line 717
    cmpl-float v1, v1, v4

    .line 718
    .line 719
    if-eqz v1, :cond_3e

    .line 720
    .line 721
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 722
    .line 723
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->w:Landroid/view/View;

    .line 724
    .line 725
    invoke-virtual {v1, v4}, Landroid/view/View;->setAlpha(F)V

    .line 726
    .line 727
    .line 728
    return-void

    .line 729
    :cond_18
    iget v3, v0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 730
    .line 731
    div-float v3, v7, v3

    .line 732
    .line 733
    const v4, 0x3d4ccccd    # 0.05f

    .line 734
    .line 735
    .line 736
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 737
    .line 738
    .line 739
    move-result v3

    .line 740
    iget v6, v0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 741
    .line 742
    div-float v6, v8, v6

    .line 743
    .line 744
    invoke-static {v4, v6}, Ljava/lang/Math;->max(FF)F

    .line 745
    .line 746
    .line 747
    move-result v6

    .line 748
    iget v4, v0, Lcom/anagh/openliquid/internal/H0;->k0:F

    .line 749
    .line 750
    sub-float v4, v28, v4

    .line 751
    .line 752
    iget v13, v0, Lcom/anagh/openliquid/internal/H0;->l0:F

    .line 753
    .line 754
    sub-float v13, v29, v13

    .line 755
    .line 756
    cmpl-float v2, v5, v2

    .line 757
    .line 758
    if-lez v2, :cond_19

    .line 759
    .line 760
    cmpg-float v2, v5, v19

    .line 761
    .line 762
    if-gez v2, :cond_19

    .line 763
    .line 764
    const/4 v2, 0x1

    .line 765
    goto :goto_f

    .line 766
    :cond_19
    const/4 v2, 0x0

    .line 767
    :goto_f
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/H0;->q(Z)V

    .line 768
    .line 769
    .line 770
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 771
    .line 772
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 773
    .line 774
    if-eqz v2, :cond_24

    .line 775
    .line 776
    iget v14, v0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 777
    .line 778
    const/high16 v26, 0x3f000000    # 0.5f

    .line 779
    .line 780
    mul-float v14, v14, v26

    .line 781
    .line 782
    invoke-virtual {v2, v14}, Landroid/view/View;->setPivotX(F)V

    .line 783
    .line 784
    .line 785
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 786
    .line 787
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 788
    .line 789
    iget v14, v0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 790
    .line 791
    mul-float v14, v14, v26

    .line 792
    .line 793
    invoke-virtual {v2, v14}, Landroid/view/View;->setPivotY(F)V

    .line 794
    .line 795
    .line 796
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 797
    .line 798
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 799
    .line 800
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 801
    .line 802
    .line 803
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 804
    .line 805
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 806
    .line 807
    invoke-virtual {v2, v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 808
    .line 809
    .line 810
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 811
    .line 812
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 813
    .line 814
    invoke-virtual {v2, v4}, Landroid/view/View;->setTranslationX(F)V

    .line 815
    .line 816
    .line 817
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 818
    .line 819
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 820
    .line 821
    invoke-virtual {v2, v13}, Landroid/view/View;->setTranslationY(F)V

    .line 822
    .line 823
    .line 824
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 825
    .line 826
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 827
    .line 828
    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    .line 829
    .line 830
    .line 831
    move-result v2

    .line 832
    cmpl-float v2, v2, v5

    .line 833
    .line 834
    if-eqz v2, :cond_1a

    .line 835
    .line 836
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 837
    .line 838
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 839
    .line 840
    invoke-virtual {v2, v5}, Landroid/view/View;->setAlpha(F)V

    .line 841
    .line 842
    .line 843
    :cond_1a
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 844
    .line 845
    iget-object v4, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 846
    .line 847
    if-eqz v4, :cond_1f

    .line 848
    .line 849
    iget-boolean v4, v0, Lcom/anagh/openliquid/internal/H0;->B0:Z

    .line 850
    .line 851
    if-nez v4, :cond_1b

    .line 852
    .line 853
    goto :goto_13

    .line 854
    :cond_1b
    iget v4, v0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 855
    .line 856
    iget v5, v0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 857
    .line 858
    invoke-static {v9, v3, v6, v4, v5}, Lm3/n;->c(FFFFF)F

    .line 859
    .line 860
    .line 861
    move-result v4

    .line 862
    const v5, 0x3fb9999a    # 1.45f

    .line 863
    .line 864
    .line 865
    invoke-static {v10, v3, v6, v5}, Lm3/n;->d(FFFF)F

    .line 866
    .line 867
    .line 868
    move-result v5

    .line 869
    iget v9, v0, Lcom/anagh/openliquid/internal/H0;->I0:F

    .line 870
    .line 871
    sub-float v9, v4, v9

    .line 872
    .line 873
    invoke-static {v9}, Ljava/lang/Math;->abs(F)F

    .line 874
    .line 875
    .line 876
    move-result v9

    .line 877
    const/high16 v26, 0x3f000000    # 0.5f

    .line 878
    .line 879
    cmpl-float v9, v9, v26

    .line 880
    .line 881
    if-lez v9, :cond_1c

    .line 882
    .line 883
    const/4 v9, 0x1

    .line 884
    goto :goto_10

    .line 885
    :cond_1c
    const/4 v9, 0x0

    .line 886
    :goto_10
    iget v10, v0, Lcom/anagh/openliquid/internal/H0;->J0:F

    .line 887
    .line 888
    sub-float v10, v5, v10

    .line 889
    .line 890
    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    .line 891
    .line 892
    .line 893
    move-result v10

    .line 894
    cmpl-float v10, v10, v24

    .line 895
    .line 896
    if-lez v10, :cond_1d

    .line 897
    .line 898
    const/4 v10, 0x1

    .line 899
    goto :goto_11

    .line 900
    :cond_1d
    const/4 v10, 0x0

    .line 901
    :goto_11
    iget v13, v0, Lcom/anagh/openliquid/internal/H0;->K0:F

    .line 902
    .line 903
    sub-float v13, v11, v13

    .line 904
    .line 905
    invoke-static {v13}, Ljava/lang/Math;->abs(F)F

    .line 906
    .line 907
    .line 908
    move-result v13

    .line 909
    cmpl-float v13, v13, v23

    .line 910
    .line 911
    if-lez v13, :cond_1e

    .line 912
    .line 913
    const/4 v13, 0x1

    .line 914
    goto :goto_12

    .line 915
    :cond_1e
    const/4 v13, 0x0

    .line 916
    :goto_12
    if-nez v9, :cond_20

    .line 917
    .line 918
    if-nez v10, :cond_20

    .line 919
    .line 920
    if-eqz v13, :cond_1f

    .line 921
    .line 922
    goto :goto_14

    .line 923
    :cond_1f
    :goto_13
    const/4 v4, 0x0

    .line 924
    goto :goto_16

    .line 925
    :cond_20
    :goto_14
    iput v4, v0, Lcom/anagh/openliquid/internal/H0;->I0:F

    .line 926
    .line 927
    iput v5, v0, Lcom/anagh/openliquid/internal/H0;->J0:F

    .line 928
    .line 929
    iput v11, v0, Lcom/anagh/openliquid/internal/H0;->K0:F

    .line 930
    .line 931
    iget-object v10, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 932
    .line 933
    invoke-virtual {v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 934
    .line 935
    .line 936
    move-result v10

    .line 937
    if-eqz v10, :cond_21

    .line 938
    .line 939
    iget-object v10, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 940
    .line 941
    invoke-virtual {v10, v4, v11, v12, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T(FFFF)V

    .line 942
    .line 943
    .line 944
    const/4 v4, 0x1

    .line 945
    goto :goto_15

    .line 946
    :cond_21
    const/4 v4, 0x0

    .line 947
    :goto_15
    if-eqz v9, :cond_22

    .line 948
    .line 949
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 950
    .line 951
    invoke-virtual {v2}, Landroid/view/View;->invalidateOutline()V

    .line 952
    .line 953
    .line 954
    :cond_22
    :goto_16
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 955
    .line 956
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 957
    .line 958
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 959
    .line 960
    .line 961
    move-result v2

    .line 962
    if-eqz v2, :cond_24

    .line 963
    .line 964
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->f:[I

    .line 965
    .line 966
    const/16 v16, 0x0

    .line 967
    .line 968
    aget v5, v2, v16

    .line 969
    .line 970
    int-to-float v5, v5

    .line 971
    add-float v5, v5, v28

    .line 972
    .line 973
    const/high16 v26, 0x3f000000    # 0.5f

    .line 974
    .line 975
    mul-float v7, v7, v26

    .line 976
    .line 977
    sub-float/2addr v5, v7

    .line 978
    const/16 v21, 0x1

    .line 979
    .line 980
    aget v2, v2, v21

    .line 981
    .line 982
    int-to-float v2, v2

    .line 983
    add-float v2, v2, v29

    .line 984
    .line 985
    mul-float v8, v8, v26

    .line 986
    .line 987
    sub-float/2addr v2, v8

    .line 988
    if-eqz v4, :cond_23

    .line 989
    .line 990
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 991
    .line 992
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 993
    .line 994
    invoke-virtual {v4, v5, v2, v3, v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->Y(FFFF)V

    .line 995
    .line 996
    .line 997
    goto :goto_17

    .line 998
    :cond_23
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 999
    .line 1000
    iget-object v4, v4, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1001
    .line 1002
    invoke-virtual {v4, v5, v2, v3, v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->c0(FFFF)V

    .line 1003
    .line 1004
    .line 1005
    :cond_24
    :goto_17
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 1006
    .line 1007
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 1008
    .line 1009
    if-eqz v2, :cond_3b

    .line 1010
    .line 1011
    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    .line 1012
    .line 1013
    .line 1014
    move-result v2

    .line 1015
    const/high16 v4, 0x3f800000    # 1.0f

    .line 1016
    .line 1017
    cmpl-float v2, v2, v4

    .line 1018
    .line 1019
    if-eqz v2, :cond_25

    .line 1020
    .line 1021
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 1022
    .line 1023
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 1024
    .line 1025
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 1026
    .line 1027
    .line 1028
    :cond_25
    sub-float v2, v1, v22

    .line 1029
    .line 1030
    sub-float v5, v4, v22

    .line 1031
    .line 1032
    const v7, 0x3c23d70a    # 0.01f

    .line 1033
    .line 1034
    .line 1035
    invoke-static {v7, v5}, Ljava/lang/Math;->max(FF)F

    .line 1036
    .line 1037
    .line 1038
    move-result v5

    .line 1039
    div-float/2addr v2, v5

    .line 1040
    invoke-static {v2}, Lm3/n;->b(F)F

    .line 1041
    .line 1042
    .line 1043
    move-result v2

    .line 1044
    iget v5, v0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 1045
    .line 1046
    if-gtz v5, :cond_26

    .line 1047
    .line 1048
    goto/16 :goto_27

    .line 1049
    .line 1050
    :cond_26
    sub-float v5, v4, v2

    .line 1051
    .line 1052
    const v4, 0x3e23d70a    # 0.16f

    .line 1053
    .line 1054
    .line 1055
    const v8, 0x3f147ae1    # 0.58f

    .line 1056
    .line 1057
    .line 1058
    invoke-static {v4, v8, v2}, Lm3/n;->o(FFF)F

    .line 1059
    .line 1060
    .line 1061
    move-result v4

    .line 1062
    const v8, 0x3d75c28f    # 0.06f

    .line 1063
    .line 1064
    .line 1065
    const v9, 0x3eb851ec    # 0.36f

    .line 1066
    .line 1067
    .line 1068
    invoke-static {v8, v9, v2}, Lm3/n;->o(FFF)F

    .line 1069
    .line 1070
    .line 1071
    move-result v8

    .line 1072
    iget-object v9, v0, Lcom/anagh/openliquid/internal/H0;->f:[I

    .line 1073
    .line 1074
    const/16 v16, 0x0

    .line 1075
    .line 1076
    aget v10, v9, v16

    .line 1077
    .line 1078
    int-to-float v10, v10

    .line 1079
    add-float v10, v10, v28

    .line 1080
    .line 1081
    const/16 v21, 0x1

    .line 1082
    .line 1083
    aget v9, v9, v21

    .line 1084
    .line 1085
    int-to-float v9, v9

    .line 1086
    add-float v9, v9, v29

    .line 1087
    .line 1088
    iget v11, v0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 1089
    .line 1090
    const/high16 v26, 0x3f000000    # 0.5f

    .line 1091
    .line 1092
    mul-float v11, v11, v26

    .line 1093
    .line 1094
    iget v12, v0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 1095
    .line 1096
    mul-float v12, v12, v26

    .line 1097
    .line 1098
    sget v13, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1099
    .line 1100
    const/16 v14, 0x21

    .line 1101
    .line 1102
    if-lt v13, v14, :cond_27

    .line 1103
    .line 1104
    sget-boolean v15, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 1105
    .line 1106
    if-eqz v15, :cond_27

    .line 1107
    .line 1108
    const/4 v15, 0x1

    .line 1109
    goto :goto_18

    .line 1110
    :cond_27
    const/4 v15, 0x0

    .line 1111
    :goto_18
    if-lt v13, v14, :cond_28

    .line 1112
    .line 1113
    move/from16 v18, v5

    .line 1114
    .line 1115
    move v7, v6

    .line 1116
    :goto_19
    const/4 v13, 0x1

    .line 1117
    goto :goto_1b

    .line 1118
    :cond_28
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 1119
    .line 1120
    .line 1121
    move-result-wide v13

    .line 1122
    cmpg-float v7, v2, v7

    .line 1123
    .line 1124
    if-lez v7, :cond_2a

    .line 1125
    .line 1126
    cmpl-float v7, v2, v19

    .line 1127
    .line 1128
    if-gez v7, :cond_2a

    .line 1129
    .line 1130
    move/from16 v18, v5

    .line 1131
    .line 1132
    move v7, v6

    .line 1133
    iget-wide v5, v0, Lcom/anagh/openliquid/internal/H0;->G:J

    .line 1134
    .line 1135
    sub-long v5, v13, v5

    .line 1136
    .line 1137
    const-wide/16 v22, 0x20

    .line 1138
    .line 1139
    cmp-long v19, v5, v22

    .line 1140
    .line 1141
    if-ltz v19, :cond_29

    .line 1142
    .line 1143
    goto :goto_1a

    .line 1144
    :cond_29
    const/4 v13, 0x0

    .line 1145
    goto :goto_1b

    .line 1146
    :cond_2a
    move/from16 v18, v5

    .line 1147
    .line 1148
    move v7, v6

    .line 1149
    :goto_1a
    iput-wide v13, v0, Lcom/anagh/openliquid/internal/H0;->G:J

    .line 1150
    .line 1151
    goto :goto_19

    .line 1152
    :goto_1b
    cmpl-float v5, v4, v25

    .line 1153
    .line 1154
    if-lez v5, :cond_2b

    .line 1155
    .line 1156
    const/4 v5, 0x1

    .line 1157
    goto :goto_1c

    .line 1158
    :cond_2b
    const/4 v5, 0x0

    .line 1159
    :goto_1c
    iget-boolean v6, v0, Lcom/anagh/openliquid/internal/H0;->Q:Z

    .line 1160
    .line 1161
    if-eq v5, v6, :cond_30

    .line 1162
    .line 1163
    iput-boolean v5, v0, Lcom/anagh/openliquid/internal/H0;->Q:Z

    .line 1164
    .line 1165
    if-eqz v5, :cond_2c

    .line 1166
    .line 1167
    const/4 v6, 0x2

    .line 1168
    goto :goto_1d

    .line 1169
    :cond_2c
    const/4 v6, 0x0

    .line 1170
    :goto_1d
    move/from16 v19, v5

    .line 1171
    .line 1172
    const/4 v14, 0x0

    .line 1173
    :goto_1e
    iget v5, v0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 1174
    .line 1175
    if-ge v14, v5, :cond_30

    .line 1176
    .line 1177
    iget-object v5, v0, Lcom/anagh/openliquid/internal/H0;->p:[Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 1178
    .line 1179
    aget-object v5, v5, v14

    .line 1180
    .line 1181
    if-nez v5, :cond_2e

    .line 1182
    .line 1183
    :cond_2d
    move/from16 v22, v7

    .line 1184
    .line 1185
    const/4 v7, 0x0

    .line 1186
    goto :goto_1f

    .line 1187
    :cond_2e
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 1188
    .line 1189
    .line 1190
    move-result-object v5

    .line 1191
    if-eqz v5, :cond_2d

    .line 1192
    .line 1193
    if-eqz v19, :cond_2f

    .line 1194
    .line 1195
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 1196
    .line 1197
    .line 1198
    move-result v22

    .line 1199
    if-nez v22, :cond_2d

    .line 1200
    .line 1201
    :cond_2f
    move/from16 v22, v7

    .line 1202
    .line 1203
    const/4 v7, 0x0

    .line 1204
    invoke-virtual {v5, v6, v7}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 1205
    .line 1206
    .line 1207
    :goto_1f
    add-int/lit8 v14, v14, 0x1

    .line 1208
    .line 1209
    move/from16 v7, v22

    .line 1210
    .line 1211
    goto :goto_1e

    .line 1212
    :cond_30
    move/from16 v22, v7

    .line 1213
    .line 1214
    const/4 v6, 0x0

    .line 1215
    :goto_20
    iget v5, v0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 1216
    .line 1217
    if-ge v6, v5, :cond_3b

    .line 1218
    .line 1219
    iget-object v5, v0, Lcom/anagh/openliquid/internal/H0;->p:[Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 1220
    .line 1221
    aget-object v5, v5, v6

    .line 1222
    .line 1223
    if-nez v5, :cond_31

    .line 1224
    .line 1225
    move/from16 p1, v2

    .line 1226
    .line 1227
    move/from16 v24, v4

    .line 1228
    .line 1229
    move/from16 v19, v6

    .line 1230
    .line 1231
    :goto_21
    move/from16 v14, v22

    .line 1232
    .line 1233
    const/16 v17, 0x0

    .line 1234
    .line 1235
    const/high16 v26, 0x3f000000    # 0.5f

    .line 1236
    .line 1237
    goto/16 :goto_26

    .line 1238
    .line 1239
    :cond_31
    iget-object v7, v0, Lcom/anagh/openliquid/internal/H0;->q:[Z

    .line 1240
    .line 1241
    aget-boolean v7, v7, v6

    .line 1242
    .line 1243
    if-eqz v7, :cond_33

    .line 1244
    .line 1245
    iget-object v7, v0, Lcom/anagh/openliquid/internal/H0;->x:[F

    .line 1246
    .line 1247
    aget v7, v7, v6

    .line 1248
    .line 1249
    mul-float v7, v7, v18

    .line 1250
    .line 1251
    iget-object v14, v0, Lcom/anagh/openliquid/internal/H0;->y:[F

    .line 1252
    .line 1253
    aget v14, v14, v6

    .line 1254
    .line 1255
    mul-float v14, v14, v18

    .line 1256
    .line 1257
    move/from16 v19, v6

    .line 1258
    .line 1259
    iget-object v6, v0, Lcom/anagh/openliquid/internal/H0;->z:[F

    .line 1260
    .line 1261
    aget v6, v6, v19

    .line 1262
    .line 1263
    move/from16 p1, v7

    .line 1264
    .line 1265
    const/high16 v7, 0x3f800000    # 1.0f

    .line 1266
    .line 1267
    invoke-static {v6, v7, v2}, Lm3/n;->n(FFF)F

    .line 1268
    .line 1269
    .line 1270
    move-result v6

    .line 1271
    move/from16 v23, v6

    .line 1272
    .line 1273
    iget-object v6, v0, Lcom/anagh/openliquid/internal/H0;->A:[F

    .line 1274
    .line 1275
    aget v6, v6, v19

    .line 1276
    .line 1277
    invoke-static {v6, v7, v2}, Lm3/n;->n(FFF)F

    .line 1278
    .line 1279
    .line 1280
    move-result v6

    .line 1281
    invoke-virtual {v5}, Landroid/view/View;->getAlpha()F

    .line 1282
    .line 1283
    .line 1284
    move-result v20

    .line 1285
    cmpl-float v20, v20, v7

    .line 1286
    .line 1287
    if-eqz v20, :cond_32

    .line 1288
    .line 1289
    invoke-virtual {v5, v7}, Landroid/view/View;->setAlpha(F)V

    .line 1290
    .line 1291
    .line 1292
    :cond_32
    move v7, v6

    .line 1293
    move/from16 v6, p1

    .line 1294
    .line 1295
    move/from16 p1, v2

    .line 1296
    .line 1297
    move v2, v7

    .line 1298
    move/from16 v7, v23

    .line 1299
    .line 1300
    goto :goto_22

    .line 1301
    :cond_33
    move/from16 v19, v6

    .line 1302
    .line 1303
    invoke-virtual {v5}, Landroid/view/View;->getAlpha()F

    .line 1304
    .line 1305
    .line 1306
    move-result v6

    .line 1307
    cmpl-float v6, v6, v8

    .line 1308
    .line 1309
    if-eqz v6, :cond_34

    .line 1310
    .line 1311
    invoke-virtual {v5, v8}, Landroid/view/View;->setAlpha(F)V

    .line 1312
    .line 1313
    .line 1314
    :cond_34
    move/from16 p1, v2

    .line 1315
    .line 1316
    const/high16 v2, 0x3f800000    # 1.0f

    .line 1317
    .line 1318
    const/4 v6, 0x0

    .line 1319
    const/high16 v7, 0x3f800000    # 1.0f

    .line 1320
    .line 1321
    const/4 v14, 0x0

    .line 1322
    :goto_22
    invoke-virtual {v5, v6}, Landroid/view/View;->setTranslationX(F)V

    .line 1323
    .line 1324
    .line 1325
    invoke-virtual {v5, v14}, Landroid/view/View;->setTranslationY(F)V

    .line 1326
    .line 1327
    .line 1328
    invoke-virtual {v5, v7}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 1329
    .line 1330
    .line 1331
    invoke-virtual {v5, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 1332
    .line 1333
    .line 1334
    move/from16 v23, v2

    .line 1335
    .line 1336
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 1337
    .line 1338
    .line 1339
    move-result-object v2

    .line 1340
    if-eqz v2, :cond_35

    .line 1341
    .line 1342
    invoke-virtual {v2}, Landroid/view/View;->getAlpha()F

    .line 1343
    .line 1344
    .line 1345
    move-result v24

    .line 1346
    cmpl-float v24, v24, v4

    .line 1347
    .line 1348
    if-eqz v24, :cond_35

    .line 1349
    .line 1350
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 1351
    .line 1352
    .line 1353
    :cond_35
    if-eqz v13, :cond_3a

    .line 1354
    .line 1355
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 1356
    .line 1357
    .line 1358
    move-result v2

    .line 1359
    if-eqz v2, :cond_3a

    .line 1360
    .line 1361
    mul-float v7, v7, v3

    .line 1362
    .line 1363
    const v2, 0x3d4ccccd    # 0.05f

    .line 1364
    .line 1365
    .line 1366
    invoke-static {v2, v7}, Ljava/lang/Math;->max(FF)F

    .line 1367
    .line 1368
    .line 1369
    move-result v7

    .line 1370
    move/from16 v24, v4

    .line 1371
    .line 1372
    mul-float v4, v22, v23

    .line 1373
    .line 1374
    invoke-static {v2, v4}, Ljava/lang/Math;->max(FF)F

    .line 1375
    .line 1376
    .line 1377
    move-result v4

    .line 1378
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->D:[F

    .line 1379
    .line 1380
    aget v2, v2, v19

    .line 1381
    .line 1382
    const/16 v17, 0x0

    .line 1383
    .line 1384
    cmpl-float v23, v2, v17

    .line 1385
    .line 1386
    if-lez v23, :cond_36

    .line 1387
    .line 1388
    move/from16 v23, v6

    .line 1389
    .line 1390
    iget-object v6, v0, Lcom/anagh/openliquid/internal/H0;->E:[F

    .line 1391
    .line 1392
    aget v25, v6, v19

    .line 1393
    .line 1394
    cmpl-float v25, v25, v2

    .line 1395
    .line 1396
    if-eqz v25, :cond_37

    .line 1397
    .line 1398
    aput v2, v6, v19

    .line 1399
    .line 1400
    invoke-virtual {v5, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setStrokeWidthPx(F)V

    .line 1401
    .line 1402
    .line 1403
    const/4 v2, 0x1

    .line 1404
    goto :goto_23

    .line 1405
    :cond_36
    move/from16 v23, v6

    .line 1406
    .line 1407
    :cond_37
    const/4 v2, 0x0

    .line 1408
    :goto_23
    iget-object v6, v0, Lcom/anagh/openliquid/internal/H0;->r:[F

    .line 1409
    .line 1410
    aget v6, v6, v19

    .line 1411
    .line 1412
    add-float v6, v6, v23

    .line 1413
    .line 1414
    move/from16 v23, v2

    .line 1415
    .line 1416
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->s:[F

    .line 1417
    .line 1418
    aget v2, v2, v19

    .line 1419
    .line 1420
    add-float/2addr v2, v14

    .line 1421
    invoke-static {v6, v11, v3, v10}, Lw3/a0;->a(FFFF)F

    .line 1422
    .line 1423
    .line 1424
    move-result v6

    .line 1425
    move/from16 v14, v22

    .line 1426
    .line 1427
    invoke-static {v2, v12, v14, v9}, Lw3/a0;->a(FFFF)F

    .line 1428
    .line 1429
    .line 1430
    move-result v2

    .line 1431
    if-eqz v15, :cond_38

    .line 1432
    .line 1433
    move/from16 v22, v2

    .line 1434
    .line 1435
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->t:[F

    .line 1436
    .line 1437
    aget v2, v2, v19

    .line 1438
    .line 1439
    mul-float v2, v2, v7

    .line 1440
    .line 1441
    const/high16 v26, 0x3f000000    # 0.5f

    .line 1442
    .line 1443
    mul-float v2, v2, v26

    .line 1444
    .line 1445
    sub-float/2addr v6, v2

    .line 1446
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->u:[F

    .line 1447
    .line 1448
    aget v2, v2, v19

    .line 1449
    .line 1450
    mul-float v2, v2, v4

    .line 1451
    .line 1452
    :goto_24
    mul-float v2, v2, v26

    .line 1453
    .line 1454
    sub-float v2, v22, v2

    .line 1455
    .line 1456
    move/from16 v22, v2

    .line 1457
    .line 1458
    goto :goto_25

    .line 1459
    :cond_38
    move/from16 v22, v2

    .line 1460
    .line 1461
    const/high16 v26, 0x3f000000    # 0.5f

    .line 1462
    .line 1463
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->t:[F

    .line 1464
    .line 1465
    aget v2, v2, v19

    .line 1466
    .line 1467
    mul-float v2, v2, v26

    .line 1468
    .line 1469
    sub-float/2addr v6, v2

    .line 1470
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->u:[F

    .line 1471
    .line 1472
    aget v2, v2, v19

    .line 1473
    .line 1474
    goto :goto_24

    .line 1475
    :goto_25
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->v:[F

    .line 1476
    .line 1477
    aget v2, v2, v19

    .line 1478
    .line 1479
    sub-float/2addr v6, v2

    .line 1480
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->w:[F

    .line 1481
    .line 1482
    aget v2, v2, v19

    .line 1483
    .line 1484
    sub-float v2, v22, v2

    .line 1485
    .line 1486
    if-eqz v23, :cond_39

    .line 1487
    .line 1488
    invoke-virtual {v5, v6, v2, v7, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->Y(FFFF)V

    .line 1489
    .line 1490
    .line 1491
    goto :goto_26

    .line 1492
    :cond_39
    invoke-virtual {v5, v6, v2, v7, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->c0(FFFF)V

    .line 1493
    .line 1494
    .line 1495
    goto :goto_26

    .line 1496
    :cond_3a
    move/from16 v24, v4

    .line 1497
    .line 1498
    goto/16 :goto_21

    .line 1499
    .line 1500
    :goto_26
    add-int/lit8 v6, v19, 0x1

    .line 1501
    .line 1502
    move/from16 v2, p1

    .line 1503
    .line 1504
    move/from16 v22, v14

    .line 1505
    .line 1506
    move/from16 v4, v24

    .line 1507
    .line 1508
    goto/16 :goto_20

    .line 1509
    .line 1510
    :cond_3b
    :goto_27
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/H0;->N:Z

    .line 1511
    .line 1512
    if-eqz v2, :cond_3c

    .line 1513
    .line 1514
    const v2, 0x3f0ccccd    # 0.55f

    .line 1515
    .line 1516
    .line 1517
    const v3, 0x3f733333    # 0.95f

    .line 1518
    .line 1519
    .line 1520
    invoke-static {v2, v3, v1}, Lm3/n;->o(FFF)F

    .line 1521
    .line 1522
    .line 1523
    move-result v1

    .line 1524
    goto :goto_28

    .line 1525
    :cond_3c
    const v2, 0x3ea3d70a    # 0.32f

    .line 1526
    .line 1527
    .line 1528
    const v3, 0x3f5c28f6    # 0.86f

    .line 1529
    .line 1530
    .line 1531
    invoke-static {v2, v3, v1}, Lm3/n;->o(FFF)F

    .line 1532
    .line 1533
    .line 1534
    move-result v1

    .line 1535
    :goto_28
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 1536
    .line 1537
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 1538
    .line 1539
    if-eqz v2, :cond_3d

    .line 1540
    .line 1541
    invoke-virtual {v2, v1}, Landroid/view/View;->setAlpha(F)V

    .line 1542
    .line 1543
    .line 1544
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 1545
    .line 1546
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 1547
    .line 1548
    const/high16 v20, 0x3f800000    # 1.0f

    .line 1549
    .line 1550
    sub-float v5, v20, v1

    .line 1551
    .line 1552
    iget v3, v0, Lcom/anagh/openliquid/internal/H0;->c:F

    .line 1553
    .line 1554
    mul-float v5, v5, v3

    .line 1555
    .line 1556
    invoke-virtual {v2, v5}, Landroid/view/View;->setTranslationY(F)V

    .line 1557
    .line 1558
    .line 1559
    :cond_3d
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 1560
    .line 1561
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Folder;->w:Landroid/view/View;

    .line 1562
    .line 1563
    if-eqz v2, :cond_3e

    .line 1564
    .line 1565
    invoke-virtual {v2, v1}, Landroid/view/View;->setAlpha(F)V

    .line 1566
    .line 1567
    .line 1568
    :cond_3e
    return-void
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
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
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
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    .line 2916
    .line 2917
    .line 2918
    .line 2919
    .line 2920
    .line 2921
    .line 2922
    .line 2923
    .line 2924
    .line 2925
    .line 2926
    .line 2927
    .line 2928
    .line 2929
    .line 2930
    .line 2931
    .line 2932
    .line 2933
    .line 2934
    .line 2935
    .line 2936
    .line 2937
    .line 2938
    .line 2939
    .line 2940
    .line 2941
    .line 2942
    .line 2943
    .line 2944
    .line 2945
    .line 2946
    .line 2947
    .line 2948
    .line 2949
    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    .line 2981
    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    .line 2991
    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
.end method

.method public final b(Lcom/anagh/openliquid/internal/DragLayer;)V
    .locals 7

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->f:[I

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 6
    .line 7
    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/H0;->f(Lcom/anagh/openliquid/internal/DragLayer;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/H0;->c()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/H0;->g(Lcom/anagh/openliquid/internal/DragLayer;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/H0;->h()V

    .line 18
    .line 19
    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/H0;->p(Z)V

    .line 22
    .line 23
    .line 24
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/H0;->S:Z

    .line 25
    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    if-eqz p1, :cond_1

    .line 29
    .line 30
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->S:Z

    .line 31
    .line 32
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderBackdropFrozen(Z)V

    .line 33
    .line 34
    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/H0;->a(F)V

    .line 37
    .line 38
    .line 39
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->K:Z

    .line 40
    .line 41
    if-nez p1, :cond_2

    .line 42
    .line 43
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->K:Z

    .line 44
    .line 45
    new-instance p1, Lcom/anagh/openliquid/internal/x1;

    .line 46
    .line 47
    const/4 v0, 0x2

    .line 48
    invoke-direct {p1, v0, p0}, Lcom/anagh/openliquid/internal/x1;-><init>(ILjava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    iput-object p1, p0, Lcom/anagh/openliquid/internal/H0;->J:Lcom/anagh/openliquid/internal/x1;

    .line 52
    .line 53
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    return-void

    .line 59
    :cond_2
    iget-object v6, p0, Lcom/anagh/openliquid/internal/H0;->a:Landroid/view/animation/PathInterpolator;

    .line 60
    .line 61
    const/high16 v3, 0x3f800000    # 1.0f

    .line 62
    .line 63
    const-wide/16 v4, 0x17c

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    move-object v1, p0

    .line 67
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/H0;->r(FFJLandroid/view/animation/PathInterpolator;)V

    .line 68
    .line 69
    .line 70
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

.method public final c()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 4
    .line 5
    if-eqz v1, :cond_1

    .line 6
    .line 7
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/H0;->B0:Z

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v2, 0x1

    .line 13
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/H0;->B0:Z

    .line 14
    .line 15
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadiusFraction()F

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->C0:F

    .line 20
    .line 21
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->G0:F

    .line 28
    .line 29
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getRefractionHeightFraction()F

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->D0:F

    .line 36
    .line 37
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 38
    .line 39
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getRefractionAmountFraction()F

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->E0:F

    .line 44
    .line 45
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getStrokeWidthPx()F

    .line 48
    .line 49
    .line 50
    move-result v1

    .line 51
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->F0:F

    .line 52
    .line 53
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 54
    .line 55
    invoke-virtual {v1}, Landroid/view/View;->getOutlineProvider()Landroid/view/ViewOutlineProvider;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iput-object v1, p0, Lcom/anagh/openliquid/internal/H0;->M0:Landroid/view/ViewOutlineProvider;

    .line 60
    .line 61
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 62
    .line 63
    invoke-virtual {v1}, Landroid/view/View;->getClipToOutline()Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/H0;->L0:Z

    .line 68
    .line 69
    const/high16 v1, -0x40800000    # -1.0f

    .line 70
    .line 71
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->I0:F

    .line 72
    .line 73
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->J0:F

    .line 74
    .line 75
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->K0:F

    .line 76
    .line 77
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 78
    .line 79
    iget-object v3, p0, Lcom/anagh/openliquid/internal/H0;->N0:LB2/c;

    .line 80
    .line 81
    invoke-virtual {v1, v3}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 82
    .line 83
    .line 84
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 85
    .line 86
    invoke-virtual {v1, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 87
    .line 88
    .line 89
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 90
    .line 91
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 92
    .line 93
    .line 94
    move-result v1

    .line 95
    if-eqz v1, :cond_1

    .line 96
    .line 97
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 98
    .line 99
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 100
    .line 101
    .line 102
    :cond_1
    :goto_0
    return-void
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->H:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->L:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->M:Z

    .line 15
    .line 16
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->H:Landroid/animation/ValueAnimator;

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 19
    .line 20
    .line 21
    :cond_0
    const/4 v0, 0x0

    .line 22
    iput-object v0, p0, Lcom/anagh/openliquid/internal/H0;->H:Landroid/animation/ValueAnimator;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->M:Z

    .line 26
    .line 27
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final e()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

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
.end method

.method public final f(Lcom/anagh/openliquid/internal/DragLayer;)V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 4
    .line 5
    if-eqz v1, :cond_3

    .line 6
    .line 7
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/H0;->o0:Z

    .line 8
    .line 9
    if-eqz v2, :cond_0

    .line 10
    .line 11
    goto/16 :goto_1

    .line 12
    .line 13
    :cond_0
    const/4 v2, 0x1

    .line 14
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/H0;->o0:Z

    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/view/View;->getPivotX()F

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->p0:F

    .line 21
    .line 22
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/view/View;->getPivotY()F

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->q0:F

    .line 29
    .line 30
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 31
    .line 32
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadiusFraction()F

    .line 33
    .line 34
    .line 35
    move-result v1

    .line 36
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->r0:F

    .line 37
    .line 38
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 39
    .line 40
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getCornerRadius()F

    .line 41
    .line 42
    .line 43
    move-result v1

    .line 44
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->s0:F

    .line 45
    .line 46
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getRefractionHeightFraction()F

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->t0:F

    .line 53
    .line 54
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 55
    .line 56
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getRefractionAmountFraction()F

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->u0:F

    .line 61
    .line 62
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 63
    .line 64
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getStrokeWidthPx()F

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->v0:F

    .line 69
    .line 70
    const/high16 v1, -0x40800000    # -1.0f

    .line 71
    .line 72
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->y0:F

    .line 73
    .line 74
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->z0:F

    .line 75
    .line 76
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->A0:F

    .line 77
    .line 78
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 79
    .line 80
    iget-object v1, v1, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 81
    .line 82
    if-eqz v1, :cond_1

    .line 83
    .line 84
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    if-eqz v1, :cond_1

    .line 89
    .line 90
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 91
    .line 92
    iget-object v1, v1, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 93
    .line 94
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 99
    .line 100
    .line 101
    move-result v3

    .line 102
    if-nez v3, :cond_1

    .line 103
    .line 104
    invoke-virtual {v1}, Landroid/view/View;->getAlpha()F

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    const v4, 0x3c23d70a    # 0.01f

    .line 109
    .line 110
    .line 111
    cmpl-float v3, v3, v4

    .line 112
    .line 113
    if-lez v3, :cond_1

    .line 114
    .line 115
    const/4 v3, 0x2

    .line 116
    const/4 v4, 0x0

    .line 117
    invoke-virtual {v1, v3, v4}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 118
    .line 119
    .line 120
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/H0;->P:Z

    .line 121
    .line 122
    :cond_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 123
    .line 124
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    if-eqz v1, :cond_2

    .line 129
    .line 130
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 131
    .line 132
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 133
    .line 134
    .line 135
    :cond_2
    const/4 v1, 0x0

    .line 136
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->k:I

    .line 137
    .line 138
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 139
    .line 140
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    :goto_0
    instance-of v3, v0, Landroid/view/ViewGroup;

    .line 145
    .line 146
    if-eqz v3, :cond_3

    .line 147
    .line 148
    move-object v3, v0

    .line 149
    check-cast v3, Landroid/view/ViewGroup;

    .line 150
    .line 151
    if-eq v0, p1, :cond_3

    .line 152
    .line 153
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->k:I

    .line 154
    .line 155
    const/4 v4, 0x4

    .line 156
    if-ge v0, v4, :cond_3

    .line 157
    .line 158
    iget-object v4, p0, Lcom/anagh/openliquid/internal/H0;->h:[Landroid/view/ViewGroup;

    .line 159
    .line 160
    aput-object v3, v4, v0

    .line 161
    .line 162
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getClipChildren()Z

    .line 163
    .line 164
    .line 165
    move-result v4

    .line 166
    iget-object v5, p0, Lcom/anagh/openliquid/internal/H0;->i:[Z

    .line 167
    .line 168
    aput-boolean v4, v5, v0

    .line 169
    .line 170
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->k:I

    .line 171
    .line 172
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getClipToPadding()Z

    .line 173
    .line 174
    .line 175
    move-result v4

    .line 176
    iget-object v5, p0, Lcom/anagh/openliquid/internal/H0;->j:[Z

    .line 177
    .line 178
    aput-boolean v4, v5, v0

    .line 179
    .line 180
    invoke-virtual {v3, v1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 181
    .line 182
    .line 183
    invoke-virtual {v3, v1}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 184
    .line 185
    .line 186
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->k:I

    .line 187
    .line 188
    add-int/2addr v0, v2

    .line 189
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->k:I

    .line 190
    .line 191
    invoke-virtual {v3}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    goto :goto_0

    .line 196
    :cond_3
    :goto_1
    return-void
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

.method public final g(Lcom/anagh/openliquid/internal/DragLayer;)V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-lez v1, :cond_0

    .line 14
    .line 15
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 16
    .line 17
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    if-lez v1, :cond_0

    .line 22
    .line 23
    const/4 v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const/4 v1, 0x0

    .line 26
    :goto_0
    if-eqz v1, :cond_1

    .line 27
    .line 28
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 29
    .line 30
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    :goto_1
    int-to-float v4, v4

    .line 35
    goto :goto_2

    .line 36
    :cond_1
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 37
    .line 38
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/FolderPagedView;->getDesiredWidth()I

    .line 39
    .line 40
    .line 41
    move-result v4

    .line 42
    goto :goto_1

    .line 43
    :goto_2
    const/high16 v5, 0x3f800000    # 1.0f

    .line 44
    .line 45
    invoke-static {v5, v4}, Ljava/lang/Math;->max(FF)F

    .line 46
    .line 47
    .line 48
    move-result v4

    .line 49
    iput v4, p0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 50
    .line 51
    if-eqz v1, :cond_2

    .line 52
    .line 53
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 54
    .line 55
    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    .line 56
    .line 57
    .line 58
    move-result v4

    .line 59
    :goto_3
    int-to-float v4, v4

    .line 60
    goto :goto_4

    .line 61
    :cond_2
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 62
    .line 63
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/FolderPagedView;->getDesiredHeight()I

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    goto :goto_3

    .line 68
    :goto_4
    invoke-static {v5, v4}, Ljava/lang/Math;->max(FF)F

    .line 69
    .line 70
    .line 71
    move-result v4

    .line 72
    iput v4, p0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 73
    .line 74
    const/4 v4, 0x0

    .line 75
    const/high16 v6, 0x3f000000    # 0.5f

    .line 76
    .line 77
    if-eqz v1, :cond_5

    .line 78
    .line 79
    invoke-virtual {v0}, Landroid/view/View;->isLaidOut()Z

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-eqz v1, :cond_5

    .line 84
    .line 85
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 86
    .line 87
    const/4 v7, 0x0

    .line 88
    const/4 v8, 0x0

    .line 89
    :goto_5
    if-eqz v1, :cond_4

    .line 90
    .line 91
    if-eq v1, p1, :cond_4

    .line 92
    .line 93
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 94
    .line 95
    .line 96
    move-result v9

    .line 97
    int-to-float v9, v9

    .line 98
    add-float/2addr v7, v9

    .line 99
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 100
    .line 101
    .line 102
    move-result v9

    .line 103
    int-to-float v9, v9

    .line 104
    add-float/2addr v8, v9

    .line 105
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    instance-of v9, v1, Landroid/view/View;

    .line 110
    .line 111
    if-eqz v9, :cond_3

    .line 112
    .line 113
    check-cast v1, Landroid/view/View;

    .line 114
    .line 115
    goto :goto_5

    .line 116
    :cond_3
    const/4 v1, 0x0

    .line 117
    goto :goto_5

    .line 118
    :cond_4
    iget v1, p0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 119
    .line 120
    mul-float v1, v1, v6

    .line 121
    .line 122
    add-float/2addr v1, v7

    .line 123
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->k0:F

    .line 124
    .line 125
    iget v1, p0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 126
    .line 127
    mul-float v1, v1, v6

    .line 128
    .line 129
    add-float/2addr v1, v8

    .line 130
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->l0:F

    .line 131
    .line 132
    goto :goto_9

    .line 133
    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 134
    .line 135
    .line 136
    move-result-object v1

    .line 137
    check-cast v1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;

    .line 138
    .line 139
    if-eqz v1, :cond_6

    .line 140
    .line 141
    iget v7, v1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->b:I

    .line 142
    .line 143
    goto :goto_6

    .line 144
    :cond_6
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 145
    .line 146
    .line 147
    move-result v7

    .line 148
    :goto_6
    if-eqz v1, :cond_7

    .line 149
    .line 150
    iget v1, v1, Lcom/anagh/openliquid/internal/DragLayer$LayoutParams;->c:I

    .line 151
    .line 152
    goto :goto_7

    .line 153
    :cond_7
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 154
    .line 155
    .line 156
    move-result v1

    .line 157
    :goto_7
    iget-object v8, v0, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 158
    .line 159
    invoke-virtual {v8}, Landroid/view/View;->getMeasuredHeight()I

    .line 160
    .line 161
    .line 162
    move-result v8

    .line 163
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 164
    .line 165
    .line 166
    move-result-object v9

    .line 167
    const v10, 0x7f070111

    .line 168
    .line 169
    .line 170
    invoke-virtual {v9, v10}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 171
    .line 172
    .line 173
    move-result v9

    .line 174
    add-int/2addr v9, v8

    .line 175
    invoke-virtual {v0}, Landroid/view/View;->getPaddingLeft()I

    .line 176
    .line 177
    .line 178
    move-result v8

    .line 179
    int-to-float v8, v8

    .line 180
    iget-object v10, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 181
    .line 182
    invoke-virtual {v0, v10}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 183
    .line 184
    .line 185
    move-result v10

    .line 186
    if-nez v10, :cond_8

    .line 187
    .line 188
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 189
    .line 190
    .line 191
    move-result v9

    .line 192
    int-to-float v9, v9

    .line 193
    goto :goto_8

    .line 194
    :cond_8
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 195
    .line 196
    .line 197
    move-result v10

    .line 198
    add-int/2addr v10, v9

    .line 199
    int-to-float v9, v10

    .line 200
    :goto_8
    int-to-float v7, v7

    .line 201
    add-float/2addr v7, v8

    .line 202
    iget v8, p0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 203
    .line 204
    mul-float v8, v8, v6

    .line 205
    .line 206
    add-float/2addr v8, v7

    .line 207
    iput v8, p0, Lcom/anagh/openliquid/internal/H0;->k0:F

    .line 208
    .line 209
    int-to-float v1, v1

    .line 210
    add-float/2addr v1, v9

    .line 211
    iget v7, p0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 212
    .line 213
    mul-float v7, v7, v6

    .line 214
    .line 215
    add-float/2addr v7, v1

    .line 216
    iput v7, p0, Lcom/anagh/openliquid/internal/H0;->l0:F

    .line 217
    .line 218
    :goto_9
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 219
    .line 220
    if-nez v1, :cond_9

    .line 221
    .line 222
    iput v5, p0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 223
    .line 224
    iget p1, p0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 225
    .line 226
    const v0, 0x3e4ccccd    # 0.2f

    .line 227
    .line 228
    .line 229
    mul-float p1, p1, v0

    .line 230
    .line 231
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->i0:F

    .line 232
    .line 233
    iget p1, p0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 234
    .line 235
    mul-float p1, p1, v0

    .line 236
    .line 237
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->j0:F

    .line 238
    .line 239
    iget p1, p0, Lcom/anagh/openliquid/internal/H0;->k0:F

    .line 240
    .line 241
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->g0:F

    .line 242
    .line 243
    iget p1, p0, Lcom/anagh/openliquid/internal/H0;->l0:F

    .line 244
    .line 245
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->h0:F

    .line 246
    .line 247
    iput v4, p0, Lcom/anagh/openliquid/internal/H0;->W:F

    .line 248
    .line 249
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/H0;->l()V

    .line 250
    .line 251
    .line 252
    return-void

    .line 253
    :cond_9
    invoke-virtual {v1}, Landroid/view/View;->getScaleX()F

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    iget-object v7, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 258
    .line 259
    invoke-virtual {v7}, Landroid/view/View;->getScaleY()F

    .line 260
    .line 261
    .line 262
    move-result v7

    .line 263
    iget-object v8, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 264
    .line 265
    invoke-virtual {v8}, Landroid/view/View;->getTranslationX()F

    .line 266
    .line 267
    .line 268
    move-result v8

    .line 269
    iget-object v9, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 270
    .line 271
    invoke-virtual {v9}, Landroid/view/View;->getTranslationY()F

    .line 272
    .line 273
    .line 274
    move-result v9

    .line 275
    cmpl-float v10, v1, v5

    .line 276
    .line 277
    if-nez v10, :cond_a

    .line 278
    .line 279
    cmpl-float v10, v7, v5

    .line 280
    .line 281
    if-nez v10, :cond_a

    .line 282
    .line 283
    cmpl-float v10, v8, v4

    .line 284
    .line 285
    if-nez v10, :cond_a

    .line 286
    .line 287
    cmpl-float v10, v9, v4

    .line 288
    .line 289
    if-eqz v10, :cond_b

    .line 290
    .line 291
    :cond_a
    const/4 v2, 0x1

    .line 292
    :cond_b
    if-eqz v2, :cond_c

    .line 293
    .line 294
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 295
    .line 296
    invoke-virtual {v3, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 297
    .line 298
    .line 299
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 300
    .line 301
    invoke-virtual {v3, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 302
    .line 303
    .line 304
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 305
    .line 306
    invoke-virtual {v3, v4}, Landroid/view/View;->setTranslationX(F)V

    .line 307
    .line 308
    .line 309
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 310
    .line 311
    invoke-virtual {v3, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 312
    .line 313
    .line 314
    :cond_c
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 315
    .line 316
    iget-object v4, p0, Lcom/anagh/openliquid/internal/H0;->e:Landroid/graphics/Rect;

    .line 317
    .line 318
    invoke-virtual {p1, v3, v4}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    const v3, 0x3d4ccccd    # 0.05f

    .line 323
    .line 324
    .line 325
    invoke-static {v3, p1}, Ljava/lang/Math;->max(FF)F

    .line 326
    .line 327
    .line 328
    move-result p1

    .line 329
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 330
    .line 331
    if-eqz v2, :cond_d

    .line 332
    .line 333
    iget-object p1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 334
    .line 335
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 336
    .line 337
    .line 338
    iget-object p1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 339
    .line 340
    invoke-virtual {p1, v7}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 341
    .line 342
    .line 343
    iget-object p1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 344
    .line 345
    invoke-virtual {p1, v8}, Landroid/view/View;->setTranslationX(F)V

    .line 346
    .line 347
    .line 348
    iget-object p1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 349
    .line 350
    invoke-virtual {p1, v9}, Landroid/view/View;->setTranslationY(F)V

    .line 351
    .line 352
    .line 353
    :cond_d
    iget-object p1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 354
    .line 355
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeftPx()F

    .line 356
    .line 357
    .line 358
    move-result p1

    .line 359
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 360
    .line 361
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTopPx()F

    .line 362
    .line 363
    .line 364
    move-result v1

    .line 365
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 366
    .line 367
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidthPx()I

    .line 368
    .line 369
    .line 370
    move-result v2

    .line 371
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 372
    .line 373
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeightPx()I

    .line 374
    .line 375
    .line 376
    move-result v3

    .line 377
    if-lez v2, :cond_e

    .line 378
    .line 379
    if-gtz v3, :cond_10

    .line 380
    .line 381
    :cond_e
    iget-object p1, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 382
    .line 383
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 384
    .line 385
    .line 386
    move-result-object p1

    .line 387
    iget v2, p1, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 388
    .line 389
    iget-object p1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 390
    .line 391
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 392
    .line 393
    .line 394
    move-result p1

    .line 395
    if-lez p1, :cond_f

    .line 396
    .line 397
    iget-object p1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 398
    .line 399
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 400
    .line 401
    .line 402
    move-result p1

    .line 403
    goto :goto_a

    .line 404
    :cond_f
    iget-object p1, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 405
    .line 406
    invoke-virtual {p1}, Landroid/view/View;->getMeasuredWidth()I

    .line 407
    .line 408
    .line 409
    move-result p1

    .line 410
    :goto_a
    sub-int/2addr p1, v2

    .line 411
    int-to-float p1, p1

    .line 412
    mul-float p1, p1, v6

    .line 413
    .line 414
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 415
    .line 416
    invoke-virtual {v0}, Landroid/view/View;->getPaddingTop()I

    .line 417
    .line 418
    .line 419
    move-result v0

    .line 420
    int-to-float v1, v0

    .line 421
    move v3, v2

    .line 422
    :cond_10
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->a0:F

    .line 423
    .line 424
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->b0:F

    .line 425
    .line 426
    int-to-float p1, v2

    .line 427
    invoke-static {v5, p1}, Ljava/lang/Math;->max(FF)F

    .line 428
    .line 429
    .line 430
    move-result p1

    .line 431
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->c0:F

    .line 432
    .line 433
    int-to-float p1, v3

    .line 434
    invoke-static {v5, p1}, Ljava/lang/Math;->max(FF)F

    .line 435
    .line 436
    .line 437
    move-result p1

    .line 438
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->d0:F

    .line 439
    .line 440
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->a0:F

    .line 441
    .line 442
    iget v1, p0, Lcom/anagh/openliquid/internal/H0;->c0:F

    .line 443
    .line 444
    mul-float v2, v1, v6

    .line 445
    .line 446
    add-float/2addr v2, v0

    .line 447
    iput v2, p0, Lcom/anagh/openliquid/internal/H0;->e0:F

    .line 448
    .line 449
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->b0:F

    .line 450
    .line 451
    mul-float p1, p1, v6

    .line 452
    .line 453
    add-float/2addr p1, v0

    .line 454
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->f0:F

    .line 455
    .line 456
    iget p1, p0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 457
    .line 458
    mul-float v1, v1, p1

    .line 459
    .line 460
    invoke-static {v5, v1}, Ljava/lang/Math;->max(FF)F

    .line 461
    .line 462
    .line 463
    move-result p1

    .line 464
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->i0:F

    .line 465
    .line 466
    iget p1, p0, Lcom/anagh/openliquid/internal/H0;->d0:F

    .line 467
    .line 468
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 469
    .line 470
    mul-float p1, p1, v0

    .line 471
    .line 472
    invoke-static {v5, p1}, Ljava/lang/Math;->max(FF)F

    .line 473
    .line 474
    .line 475
    move-result p1

    .line 476
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->j0:F

    .line 477
    .line 478
    iget v0, v4, Landroid/graphics/Rect;->left:I

    .line 479
    .line 480
    int-to-float v0, v0

    .line 481
    iget v1, p0, Lcom/anagh/openliquid/internal/H0;->a0:F

    .line 482
    .line 483
    iget v2, p0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 484
    .line 485
    mul-float v1, v1, v2

    .line 486
    .line 487
    add-float/2addr v1, v0

    .line 488
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->i0:F

    .line 489
    .line 490
    mul-float v3, v0, v6

    .line 491
    .line 492
    add-float/2addr v3, v1

    .line 493
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->g0:F

    .line 494
    .line 495
    iget v1, v4, Landroid/graphics/Rect;->top:I

    .line 496
    .line 497
    int-to-float v1, v1

    .line 498
    iget v3, p0, Lcom/anagh/openliquid/internal/H0;->b0:F

    .line 499
    .line 500
    mul-float v3, v3, v2

    .line 501
    .line 502
    add-float/2addr v3, v1

    .line 503
    mul-float p1, p1, v6

    .line 504
    .line 505
    add-float/2addr p1, v3

    .line 506
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->h0:F

    .line 507
    .line 508
    iget p1, p0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 509
    .line 510
    sub-float/2addr p1, v0

    .line 511
    invoke-static {v5, p1}, Ljava/lang/Math;->max(FF)F

    .line 512
    .line 513
    .line 514
    move-result p1

    .line 515
    const v1, 0x3eb851ec    # 0.36f

    .line 516
    .line 517
    .line 518
    mul-float v1, v1, v0

    .line 519
    .line 520
    div-float/2addr v1, p1

    .line 521
    const p1, 0x3db851ec    # 0.09f

    .line 522
    .line 523
    .line 524
    const v0, 0x3e19999a    # 0.15f

    .line 525
    .line 526
    .line 527
    invoke-static {v1, p1, v0}, Lm3/n;->a(FFF)F

    .line 528
    .line 529
    .line 530
    move-result p1

    .line 531
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->W:F

    .line 532
    .line 533
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/H0;->l()V

    .line 534
    .line 535
    .line 536
    return-void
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

.method public final h()V
    .locals 40

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-gtz v1, :cond_0

    .line 7
    .line 8
    iget v1, v0, Lcom/anagh/openliquid/internal/H0;->o:I

    .line 9
    .line 10
    if-lez v1, :cond_1

    .line 11
    .line 12
    :cond_0
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/H0;->j(Z)V

    .line 13
    .line 14
    .line 15
    :cond_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 16
    .line 17
    iget-object v3, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 18
    .line 19
    if-eqz v3, :cond_20

    .line 20
    .line 21
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 22
    .line 23
    if-eqz v4, :cond_20

    .line 24
    .line 25
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 26
    .line 27
    if-nez v4, :cond_2

    .line 28
    .line 29
    goto/16 :goto_18

    .line 30
    .line 31
    :cond_2
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    iget-object v5, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 40
    .line 41
    invoke-virtual {v5, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 42
    .line 43
    .line 44
    move-result-object v5

    .line 45
    check-cast v5, Lcom/anagh/openliquid/internal/CellLayout;

    .line 46
    .line 47
    if-eqz v5, :cond_20

    .line 48
    .line 49
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    if-nez v6, :cond_3

    .line 54
    .line 55
    goto/16 :goto_18

    .line 56
    .line 57
    :cond_3
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 58
    .line 59
    .line 60
    move-result-object v6

    .line 61
    iget-object v7, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 62
    .line 63
    invoke-virtual {v0, v7}, Lcom/anagh/openliquid/internal/H0;->o(Landroid/view/ViewGroup;)V

    .line 64
    .line 65
    .line 66
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/H0;->o(Landroid/view/ViewGroup;)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {v0, v6}, Lcom/anagh/openliquid/internal/H0;->o(Landroid/view/ViewGroup;)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 73
    .line 74
    .line 75
    move-result v7

    .line 76
    if-lez v7, :cond_4

    .line 77
    .line 78
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 79
    .line 80
    .line 81
    move-result v7

    .line 82
    if-lez v7, :cond_4

    .line 83
    .line 84
    move-object v7, v6

    .line 85
    const/4 v9, 0x0

    .line 86
    const/4 v10, 0x0

    .line 87
    :goto_0
    iget-object v11, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 88
    .line 89
    if-eq v7, v11, :cond_5

    .line 90
    .line 91
    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    .line 92
    .line 93
    .line 94
    move-result v11

    .line 95
    int-to-float v11, v11

    .line 96
    add-float/2addr v9, v11

    .line 97
    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    .line 98
    .line 99
    .line 100
    move-result v11

    .line 101
    int-to-float v11, v11

    .line 102
    add-float/2addr v10, v11

    .line 103
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 104
    .line 105
    .line 106
    move-result-object v7

    .line 107
    instance-of v11, v7, Landroid/view/View;

    .line 108
    .line 109
    if-eqz v11, :cond_5

    .line 110
    .line 111
    check-cast v7, Landroid/view/View;

    .line 112
    .line 113
    invoke-virtual {v7}, Landroid/view/View;->getScrollX()I

    .line 114
    .line 115
    .line 116
    move-result v11

    .line 117
    int-to-float v11, v11

    .line 118
    sub-float/2addr v9, v11

    .line 119
    invoke-virtual {v7}, Landroid/view/View;->getScrollY()I

    .line 120
    .line 121
    .line 122
    move-result v11

    .line 123
    int-to-float v11, v11

    .line 124
    sub-float/2addr v10, v11

    .line 125
    goto :goto_0

    .line 126
    :cond_4
    iget-object v7, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 127
    .line 128
    invoke-virtual {v7}, Landroid/view/View;->getPaddingLeft()I

    .line 129
    .line 130
    .line 131
    move-result v7

    .line 132
    iget-object v9, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 133
    .line 134
    invoke-virtual {v9}, Landroid/view/View;->getPaddingLeft()I

    .line 135
    .line 136
    .line 137
    move-result v9

    .line 138
    add-int/2addr v9, v7

    .line 139
    invoke-virtual {v5}, Landroid/view/View;->getPaddingLeft()I

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    add-int/2addr v7, v9

    .line 144
    int-to-float v9, v7

    .line 145
    iget-object v7, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 146
    .line 147
    invoke-virtual {v7}, Landroid/view/View;->getPaddingTop()I

    .line 148
    .line 149
    .line 150
    move-result v7

    .line 151
    iget-object v10, v1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 152
    .line 153
    invoke-virtual {v10}, Landroid/view/View;->getPaddingTop()I

    .line 154
    .line 155
    .line 156
    move-result v10

    .line 157
    add-int/2addr v10, v7

    .line 158
    invoke-virtual {v5}, Landroid/view/View;->getPaddingTop()I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    add-int/2addr v7, v10

    .line 163
    int-to-float v10, v7

    .line 164
    :cond_5
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/CellLayout;->getCellWidth()I

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    if-lez v7, :cond_6

    .line 173
    .line 174
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/CellLayout;->getCellWidth()I

    .line 175
    .line 176
    .line 177
    move-result v7

    .line 178
    goto :goto_1

    .line 179
    :cond_6
    iget v7, v4, Lcom/anagh/openliquid/internal/b0;->N:I

    .line 180
    .line 181
    :goto_1
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/CellLayout;->getCellHeight()I

    .line 182
    .line 183
    .line 184
    move-result v11

    .line 185
    if-lez v11, :cond_7

    .line 186
    .line 187
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/CellLayout;->getCellHeight()I

    .line 188
    .line 189
    .line 190
    move-result v11

    .line 191
    goto :goto_2

    .line 192
    :cond_7
    iget v11, v4, Lcom/anagh/openliquid/internal/b0;->O:I

    .line 193
    .line 194
    :goto_2
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/CellLayout;->getWidthGap()I

    .line 195
    .line 196
    .line 197
    move-result v12

    .line 198
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/CellLayout;->getHeightGap()I

    .line 199
    .line 200
    .line 201
    move-result v13

    .line 202
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/CellLayout;->getCountX()I

    .line 203
    .line 204
    .line 205
    move-result v5

    .line 206
    const/4 v14, 0x1

    .line 207
    invoke-static {v14, v5}, Ljava/lang/Math;->max(II)I

    .line 208
    .line 209
    .line 210
    move-result v5

    .line 211
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/V2;->f()Z

    .line 212
    .line 213
    .line 214
    move-result v15

    .line 215
    const/16 v16, 0x0

    .line 216
    .line 217
    if-nez v3, :cond_8

    .line 218
    .line 219
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Folder;->getItemsInReadingOrder()Ljava/util/ArrayList;

    .line 220
    .line 221
    .line 222
    move-result-object v3

    .line 223
    :goto_3
    const/16 v17, 0x0

    .line 224
    .line 225
    goto :goto_4

    .line 226
    :cond_8
    move-object/from16 v3, v16

    .line 227
    .line 228
    goto :goto_3

    .line 229
    :goto_4
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    .line 230
    .line 231
    .line 232
    move-result v2

    .line 233
    const/16 v18, 0x0

    .line 234
    .line 235
    iget-object v8, v0, Lcom/anagh/openliquid/internal/H0;->p:[Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 236
    .line 237
    array-length v8, v8

    .line 238
    if-gt v2, v8, :cond_9

    .line 239
    .line 240
    goto :goto_5

    .line 241
    :cond_9
    new-array v8, v2, [Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 242
    .line 243
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->p:[Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 244
    .line 245
    new-array v8, v2, [Z

    .line 246
    .line 247
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->q:[Z

    .line 248
    .line 249
    new-array v8, v2, [F

    .line 250
    .line 251
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->r:[F

    .line 252
    .line 253
    new-array v8, v2, [F

    .line 254
    .line 255
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->s:[F

    .line 256
    .line 257
    new-array v8, v2, [F

    .line 258
    .line 259
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->t:[F

    .line 260
    .line 261
    new-array v8, v2, [F

    .line 262
    .line 263
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->u:[F

    .line 264
    .line 265
    new-array v8, v2, [F

    .line 266
    .line 267
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->v:[F

    .line 268
    .line 269
    new-array v8, v2, [F

    .line 270
    .line 271
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->w:[F

    .line 272
    .line 273
    new-array v8, v2, [F

    .line 274
    .line 275
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->x:[F

    .line 276
    .line 277
    new-array v8, v2, [F

    .line 278
    .line 279
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->y:[F

    .line 280
    .line 281
    new-array v8, v2, [F

    .line 282
    .line 283
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->z:[F

    .line 284
    .line 285
    new-array v8, v2, [F

    .line 286
    .line 287
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->A:[F

    .line 288
    .line 289
    new-array v8, v2, [F

    .line 290
    .line 291
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->B:[F

    .line 292
    .line 293
    new-array v8, v2, [F

    .line 294
    .line 295
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->C:[F

    .line 296
    .line 297
    new-array v8, v2, [F

    .line 298
    .line 299
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->D:[F

    .line 300
    .line 301
    new-array v8, v2, [F

    .line 302
    .line 303
    iput-object v8, v0, Lcom/anagh/openliquid/internal/H0;->E:[F

    .line 304
    .line 305
    :goto_5
    const/4 v8, 0x0

    .line 306
    :goto_6
    if-ge v8, v2, :cond_20

    .line 307
    .line 308
    const/16 v19, 0x1

    .line 309
    .line 310
    invoke-virtual {v6, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 311
    .line 312
    .line 313
    move-result-object v14

    .line 314
    move/from16 v20, v2

    .line 315
    .line 316
    instance-of v2, v14, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 317
    .line 318
    if-eqz v2, :cond_1f

    .line 319
    .line 320
    check-cast v14, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 321
    .line 322
    invoke-virtual {v14}, Landroid/view/View;->getWidth()I

    .line 323
    .line 324
    .line 325
    move-result v2

    .line 326
    if-lez v2, :cond_a

    .line 327
    .line 328
    invoke-virtual {v14}, Landroid/view/View;->getHeight()I

    .line 329
    .line 330
    .line 331
    move-result v2

    .line 332
    if-lez v2, :cond_a

    .line 333
    .line 334
    invoke-virtual {v14}, Landroid/view/View;->getLeft()I

    .line 335
    .line 336
    .line 337
    move-result v2

    .line 338
    int-to-float v2, v2

    .line 339
    move/from16 v21, v2

    .line 340
    .line 341
    invoke-virtual {v14}, Landroid/view/View;->getTop()I

    .line 342
    .line 343
    .line 344
    move-result v2

    .line 345
    int-to-float v2, v2

    .line 346
    move/from16 v39, v5

    .line 347
    .line 348
    move v5, v2

    .line 349
    move/from16 v2, v21

    .line 350
    .line 351
    move/from16 v21, v39

    .line 352
    .line 353
    goto :goto_7

    .line 354
    :cond_a
    invoke-virtual {v14}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    move/from16 v21, v5

    .line 359
    .line 360
    instance-of v5, v2, Lcom/anagh/openliquid/internal/L;

    .line 361
    .line 362
    if-eqz v5, :cond_1e

    .line 363
    .line 364
    check-cast v2, Lcom/anagh/openliquid/internal/L;

    .line 365
    .line 366
    iget v5, v2, Lcom/anagh/openliquid/internal/L;->a:I

    .line 367
    .line 368
    if-eqz v15, :cond_b

    .line 369
    .line 370
    sub-int v5, v21, v5

    .line 371
    .line 372
    move/from16 v22, v5

    .line 373
    .line 374
    iget v5, v2, Lcom/anagh/openliquid/internal/L;->f:I

    .line 375
    .line 376
    sub-int v5, v22, v5

    .line 377
    .line 378
    :cond_b
    add-int v22, v7, v12

    .line 379
    .line 380
    mul-int v22, v22, v5

    .line 381
    .line 382
    iget v5, v2, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 383
    .line 384
    add-int v5, v22, v5

    .line 385
    .line 386
    int-to-float v5, v5

    .line 387
    move/from16 v22, v5

    .line 388
    .line 389
    iget v5, v2, Lcom/anagh/openliquid/internal/L;->b:I

    .line 390
    .line 391
    add-int v23, v11, v13

    .line 392
    .line 393
    mul-int v23, v23, v5

    .line 394
    .line 395
    iget v2, v2, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 396
    .line 397
    add-int v2, v23, v2

    .line 398
    .line 399
    int-to-float v2, v2

    .line 400
    move v5, v2

    .line 401
    move/from16 v2, v22

    .line 402
    .line 403
    :goto_7
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIconView()Lcom/anagh/openliquid/internal/util/CustomIconView;

    .line 404
    .line 405
    .line 406
    move-result-object v22

    .line 407
    if-eqz v22, :cond_e

    .line 408
    .line 409
    invoke-virtual/range {v22 .. v22}, Landroid/view/View;->getWidth()I

    .line 410
    .line 411
    .line 412
    move-result v23

    .line 413
    if-lez v23, :cond_e

    .line 414
    .line 415
    invoke-virtual/range {v22 .. v22}, Landroid/view/View;->getHeight()I

    .line 416
    .line 417
    .line 418
    move-result v23

    .line 419
    if-lez v23, :cond_e

    .line 420
    .line 421
    move/from16 v23, v2

    .line 422
    .line 423
    move-object/from16 v2, v22

    .line 424
    .line 425
    const/16 v24, 0x0

    .line 426
    .line 427
    const/16 v25, 0x0

    .line 428
    .line 429
    :goto_8
    if-eqz v2, :cond_d

    .line 430
    .line 431
    if-eq v2, v14, :cond_d

    .line 432
    .line 433
    move-object/from16 v26, v2

    .line 434
    .line 435
    invoke-virtual/range {v26 .. v26}, Landroid/view/View;->getLeft()I

    .line 436
    .line 437
    .line 438
    move-result v2

    .line 439
    int-to-float v2, v2

    .line 440
    add-float v24, v24, v2

    .line 441
    .line 442
    invoke-virtual/range {v26 .. v26}, Landroid/view/View;->getTop()I

    .line 443
    .line 444
    .line 445
    move-result v2

    .line 446
    int-to-float v2, v2

    .line 447
    add-float v25, v25, v2

    .line 448
    .line 449
    invoke-virtual/range {v26 .. v26}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 450
    .line 451
    .line 452
    move-result-object v2

    .line 453
    move/from16 v26, v5

    .line 454
    .line 455
    instance-of v5, v2, Landroid/view/View;

    .line 456
    .line 457
    if-eqz v5, :cond_c

    .line 458
    .line 459
    check-cast v2, Landroid/view/View;

    .line 460
    .line 461
    goto :goto_9

    .line 462
    :cond_c
    move-object/from16 v2, v16

    .line 463
    .line 464
    :goto_9
    move/from16 v5, v26

    .line 465
    .line 466
    goto :goto_8

    .line 467
    :cond_d
    move/from16 v26, v5

    .line 468
    .line 469
    invoke-virtual/range {v22 .. v22}, Landroid/view/View;->getWidth()I

    .line 470
    .line 471
    .line 472
    move-result v2

    .line 473
    int-to-float v2, v2

    .line 474
    invoke-virtual/range {v22 .. v22}, Landroid/view/View;->getHeight()I

    .line 475
    .line 476
    .line 477
    move-result v5

    .line 478
    int-to-float v5, v5

    .line 479
    goto :goto_a

    .line 480
    :cond_e
    move/from16 v23, v2

    .line 481
    .line 482
    move/from16 v26, v5

    .line 483
    .line 484
    const/4 v2, 0x0

    .line 485
    const/4 v5, 0x0

    .line 486
    const/16 v24, 0x0

    .line 487
    .line 488
    const/16 v25, 0x0

    .line 489
    .line 490
    :goto_a
    cmpg-float v22, v2, v18

    .line 491
    .line 492
    if-lez v22, :cond_10

    .line 493
    .line 494
    cmpg-float v22, v5, v18

    .line 495
    .line 496
    if-gtz v22, :cond_f

    .line 497
    .line 498
    goto :goto_c

    .line 499
    :cond_f
    :goto_b
    move/from16 v22, v2

    .line 500
    .line 501
    goto :goto_d

    .line 502
    :cond_10
    :goto_c
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeftPx()F

    .line 503
    .line 504
    .line 505
    move-result v24

    .line 506
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTopPx()F

    .line 507
    .line 508
    .line 509
    move-result v25

    .line 510
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidthPx()I

    .line 511
    .line 512
    .line 513
    move-result v2

    .line 514
    int-to-float v2, v2

    .line 515
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeightPx()I

    .line 516
    .line 517
    .line 518
    move-result v5

    .line 519
    int-to-float v5, v5

    .line 520
    goto :goto_b

    .line 521
    :goto_d
    const/high16 v2, 0x3f800000    # 1.0f

    .line 522
    .line 523
    const/high16 v27, 0x3f000000    # 0.5f

    .line 524
    .line 525
    cmpg-float v28, v22, v18

    .line 526
    .line 527
    if-lez v28, :cond_12

    .line 528
    .line 529
    cmpg-float v28, v5, v18

    .line 530
    .line 531
    if-gtz v28, :cond_11

    .line 532
    .line 533
    goto :goto_e

    .line 534
    :cond_11
    move/from16 v2, v22

    .line 535
    .line 536
    const/high16 v22, 0x3f800000    # 1.0f

    .line 537
    .line 538
    goto :goto_10

    .line 539
    :cond_12
    :goto_e
    iget v5, v4, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 540
    .line 541
    int-to-float v5, v5

    .line 542
    invoke-static {v2, v5}, Ljava/lang/Math;->max(FF)F

    .line 543
    .line 544
    .line 545
    move-result v5

    .line 546
    invoke-virtual {v14}, Landroid/view/View;->getWidth()I

    .line 547
    .line 548
    .line 549
    move-result v22

    .line 550
    if-lez v22, :cond_13

    .line 551
    .line 552
    const/high16 v22, 0x3f800000    # 1.0f

    .line 553
    .line 554
    invoke-virtual {v14}, Landroid/view/View;->getWidth()I

    .line 555
    .line 556
    .line 557
    move-result v2

    .line 558
    int-to-float v2, v2

    .line 559
    goto :goto_f

    .line 560
    :cond_13
    const/high16 v22, 0x3f800000    # 1.0f

    .line 561
    .line 562
    int-to-float v2, v7

    .line 563
    :goto_f
    sub-float/2addr v2, v5

    .line 564
    mul-float v24, v2, v27

    .line 565
    .line 566
    invoke-virtual {v14}, Landroid/view/View;->getPaddingTop()I

    .line 567
    .line 568
    .line 569
    move-result v2

    .line 570
    int-to-float v2, v2

    .line 571
    move/from16 v25, v2

    .line 572
    .line 573
    move v2, v5

    .line 574
    :goto_10
    add-float v23, v9, v23

    .line 575
    .line 576
    add-float v23, v23, v24

    .line 577
    .line 578
    mul-float v28, v2, v27

    .line 579
    .line 580
    add-float v23, v23, v28

    .line 581
    .line 582
    add-float v26, v10, v26

    .line 583
    .line 584
    add-float v26, v26, v25

    .line 585
    .line 586
    mul-float v29, v5, v27

    .line 587
    .line 588
    add-float v26, v26, v29

    .line 589
    .line 590
    move/from16 v30, v2

    .line 591
    .line 592
    iget v2, v0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 593
    .line 594
    move/from16 v31, v2

    .line 595
    .line 596
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->p:[Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 597
    .line 598
    aput-object v14, v2, v31

    .line 599
    .line 600
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->r:[F

    .line 601
    .line 602
    aput v23, v2, v31

    .line 603
    .line 604
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->s:[F

    .line 605
    .line 606
    aput v26, v2, v31

    .line 607
    .line 608
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->t:[F

    .line 609
    .line 610
    aput v30, v2, v31

    .line 611
    .line 612
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->u:[F

    .line 613
    .line 614
    aput v5, v2, v31

    .line 615
    .line 616
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->v:[F

    .line 617
    .line 618
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeftPx()F

    .line 619
    .line 620
    .line 621
    move-result v32

    .line 622
    aput v32, v2, v31

    .line 623
    .line 624
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->w:[F

    .line 625
    .line 626
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTopPx()F

    .line 627
    .line 628
    .line 629
    move-result v32

    .line 630
    aput v32, v2, v31

    .line 631
    .line 632
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->B:[F

    .line 633
    .line 634
    invoke-virtual {v14}, Landroid/view/View;->getPivotX()F

    .line 635
    .line 636
    .line 637
    move-result v32

    .line 638
    aput v32, v2, v31

    .line 639
    .line 640
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->C:[F

    .line 641
    .line 642
    invoke-virtual {v14}, Landroid/view/View;->getPivotY()F

    .line 643
    .line 644
    .line 645
    move-result v32

    .line 646
    aput v32, v2, v31

    .line 647
    .line 648
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->D:[F

    .line 649
    .line 650
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getStrokeWidthPx()F

    .line 651
    .line 652
    .line 653
    move-result v32

    .line 654
    aput v32, v2, v31

    .line 655
    .line 656
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->E:[F

    .line 657
    .line 658
    const/high16 v32, -0x40800000    # -1.0f

    .line 659
    .line 660
    aput v32, v2, v31

    .line 661
    .line 662
    if-eqz v3, :cond_14

    .line 663
    .line 664
    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 665
    .line 666
    .line 667
    move-result v2

    .line 668
    goto :goto_11

    .line 669
    :cond_14
    const/4 v2, -0x1

    .line 670
    :goto_11
    move-object/from16 v32, v3

    .line 671
    .line 672
    if-ltz v2, :cond_1a

    .line 673
    .line 674
    const/16 v3, 0x9

    .line 675
    .line 676
    if-ge v2, v3, :cond_1a

    .line 677
    .line 678
    iget-object v3, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 679
    .line 680
    if-eqz v3, :cond_1a

    .line 681
    .line 682
    if-ltz v2, :cond_1a

    .line 683
    .line 684
    move-object/from16 v34, v4

    .line 685
    .line 686
    const/16 v4, 0x9

    .line 687
    .line 688
    if-lt v2, v4, :cond_15

    .line 689
    .line 690
    goto/16 :goto_13

    .line 691
    .line 692
    :cond_15
    iget-object v4, v3, Lcom/anagh/openliquid/internal/FolderIcon;->V0:Landroid/graphics/RectF;

    .line 693
    .line 694
    invoke-virtual {v4}, Landroid/graphics/RectF;->isEmpty()Z

    .line 695
    .line 696
    .line 697
    move-result v4

    .line 698
    if-eqz v4, :cond_16

    .line 699
    .line 700
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/FolderIcon;->r0()V

    .line 701
    .line 702
    .line 703
    :cond_16
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/FolderIcon;->getGlassWidth()I

    .line 704
    .line 705
    .line 706
    move-result v4

    .line 707
    int-to-float v4, v4

    .line 708
    move/from16 v33, v2

    .line 709
    .line 710
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/FolderIcon;->getGlassHeight()I

    .line 711
    .line 712
    .line 713
    move-result v2

    .line 714
    int-to-float v2, v2

    .line 715
    cmpg-float v35, v4, v18

    .line 716
    .line 717
    if-lez v35, :cond_1b

    .line 718
    .line 719
    cmpg-float v35, v2, v18

    .line 720
    .line 721
    if-lez v35, :cond_1b

    .line 722
    .line 723
    sget v35, Lcom/anagh/openliquid/internal/M0;->k:I

    .line 724
    .line 725
    if-lez v35, :cond_1b

    .line 726
    .line 727
    sget v35, Lcom/anagh/openliquid/internal/M0;->m:I

    .line 728
    .line 729
    if-gtz v35, :cond_17

    .line 730
    .line 731
    goto/16 :goto_13

    .line 732
    .line 733
    :cond_17
    move/from16 v35, v2

    .line 734
    .line 735
    iget v2, v3, Lcom/anagh/openliquid/internal/FolderIcon;->Z0:I

    .line 736
    .line 737
    if-nez v2, :cond_18

    .line 738
    .line 739
    iget v2, v3, Lcom/anagh/openliquid/internal/FolderIcon;->a1:I

    .line 740
    .line 741
    if-nez v2, :cond_18

    .line 742
    .line 743
    sget v2, Lcom/anagh/openliquid/internal/FolderIcon;->p1:I

    .line 744
    .line 745
    if-lez v2, :cond_18

    .line 746
    .line 747
    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    .line 748
    .line 749
    .line 750
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/FolderIcon;->j0()V

    .line 751
    .line 752
    .line 753
    :cond_18
    sget v2, Lcom/anagh/openliquid/internal/M0;->m:I

    .line 754
    .line 755
    int-to-float v2, v2

    .line 756
    const/high16 v22, 0x40400000    # 3.0f

    .line 757
    .line 758
    div-float v2, v2, v22

    .line 759
    .line 760
    move/from16 v22, v2

    .line 761
    .line 762
    sget v2, Lcom/anagh/openliquid/internal/M0;->k:I

    .line 763
    .line 764
    int-to-float v2, v2

    .line 765
    div-float v2, v22, v2

    .line 766
    .line 767
    move/from16 v36, v2

    .line 768
    .line 769
    iget v2, v3, Lcom/anagh/openliquid/internal/FolderIcon;->Y0:I

    .line 770
    .line 771
    if-lez v2, :cond_19

    .line 772
    .line 773
    goto :goto_12

    .line 774
    :cond_19
    sget v2, Lcom/anagh/openliquid/internal/FolderIcon;->p1:I

    .line 775
    .line 776
    :goto_12
    int-to-float v2, v2

    .line 777
    mul-float v2, v2, v36

    .line 778
    .line 779
    move/from16 v36, v2

    .line 780
    .line 781
    sget v2, Lcom/anagh/openliquid/internal/FolderIcon;->o1:I

    .line 782
    .line 783
    int-to-float v2, v2

    .line 784
    move/from16 v37, v2

    .line 785
    .line 786
    rem-int/lit8 v2, v33, 0x3

    .line 787
    .line 788
    move/from16 v38, v4

    .line 789
    .line 790
    div-int/lit8 v4, v33, 0x3

    .line 791
    .line 792
    move/from16 v33, v5

    .line 793
    .line 794
    iget v5, v3, Lcom/anagh/openliquid/internal/FolderIcon;->Z0:I

    .line 795
    .line 796
    int-to-float v5, v5

    .line 797
    add-float v5, v5, v37

    .line 798
    .line 799
    add-float v22, v22, v37

    .line 800
    .line 801
    int-to-float v2, v2

    .line 802
    mul-float v2, v2, v22

    .line 803
    .line 804
    add-float/2addr v2, v5

    .line 805
    iget v5, v3, Lcom/anagh/openliquid/internal/FolderIcon;->a1:I

    .line 806
    .line 807
    int-to-float v5, v5

    .line 808
    add-float v5, v5, v37

    .line 809
    .line 810
    int-to-float v4, v4

    .line 811
    mul-float v22, v22, v4

    .line 812
    .line 813
    add-float v22, v22, v5

    .line 814
    .line 815
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/FolderIcon;->getGlassLeft()F

    .line 816
    .line 817
    .line 818
    move-result v4

    .line 819
    sub-float/2addr v2, v4

    .line 820
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/FolderIcon;->getGlassTop()F

    .line 821
    .line 822
    .line 823
    move-result v3

    .line 824
    sub-float v22, v22, v3

    .line 825
    .line 826
    mul-float v3, v36, v27

    .line 827
    .line 828
    add-float/2addr v2, v3

    .line 829
    div-float v2, v2, v38

    .line 830
    .line 831
    iget-object v4, v0, Lcom/anagh/openliquid/internal/H0;->g:[F

    .line 832
    .line 833
    aput v2, v4, v17

    .line 834
    .line 835
    add-float v22, v22, v3

    .line 836
    .line 837
    div-float v22, v22, v35

    .line 838
    .line 839
    aput v22, v4, v19

    .line 840
    .line 841
    div-float v3, v36, v38

    .line 842
    .line 843
    const/4 v5, 0x2

    .line 844
    aput v3, v4, v5

    .line 845
    .line 846
    div-float v5, v36, v35

    .line 847
    .line 848
    const/16 v27, 0x3

    .line 849
    .line 850
    aput v5, v4, v27

    .line 851
    .line 852
    iget v4, v0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 853
    .line 854
    mul-float v2, v2, v4

    .line 855
    .line 856
    move/from16 v27, v2

    .line 857
    .line 858
    iget v2, v0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 859
    .line 860
    mul-float v22, v22, v2

    .line 861
    .line 862
    mul-float v3, v3, v4

    .line 863
    .line 864
    mul-float v5, v5, v2

    .line 865
    .line 866
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->q:[Z

    .line 867
    .line 868
    aput-boolean v19, v2, v31

    .line 869
    .line 870
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->x:[F

    .line 871
    .line 872
    sub-float v4, v27, v23

    .line 873
    .line 874
    aput v4, v2, v31

    .line 875
    .line 876
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->y:[F

    .line 877
    .line 878
    sub-float v22, v22, v26

    .line 879
    .line 880
    aput v22, v2, v31

    .line 881
    .line 882
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->z:[F

    .line 883
    .line 884
    div-float v3, v3, v30

    .line 885
    .line 886
    const v4, 0x3e19999a    # 0.15f

    .line 887
    .line 888
    .line 889
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 890
    .line 891
    .line 892
    move-result v3

    .line 893
    aput v3, v2, v31

    .line 894
    .line 895
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->A:[F

    .line 896
    .line 897
    div-float v5, v5, v33

    .line 898
    .line 899
    invoke-static {v4, v5}, Ljava/lang/Math;->max(FF)F

    .line 900
    .line 901
    .line 902
    move-result v3

    .line 903
    aput v3, v2, v31

    .line 904
    .line 905
    goto :goto_14

    .line 906
    :cond_1a
    move-object/from16 v34, v4

    .line 907
    .line 908
    :cond_1b
    :goto_13
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->q:[Z

    .line 909
    .line 910
    aput-boolean v17, v2, v31

    .line 911
    .line 912
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->x:[F

    .line 913
    .line 914
    aput v18, v2, v31

    .line 915
    .line 916
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->y:[F

    .line 917
    .line 918
    aput v18, v2, v31

    .line 919
    .line 920
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->z:[F

    .line 921
    .line 922
    aput v22, v2, v31

    .line 923
    .line 924
    iget-object v2, v0, Lcom/anagh/openliquid/internal/H0;->A:[F

    .line 925
    .line 926
    aput v22, v2, v31

    .line 927
    .line 928
    :goto_14
    add-float v2, v24, v28

    .line 929
    .line 930
    invoke-virtual {v14, v2}, Landroid/view/View;->setPivotX(F)V

    .line 931
    .line 932
    .line 933
    add-float v2, v25, v29

    .line 934
    .line 935
    invoke-virtual {v14, v2}, Landroid/view/View;->setPivotY(F)V

    .line 936
    .line 937
    .line 938
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 939
    .line 940
    .line 941
    move-result v2

    .line 942
    if-eqz v2, :cond_1d

    .line 943
    .line 944
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 945
    .line 946
    const/16 v3, 0x21

    .line 947
    .line 948
    if-lt v2, v3, :cond_1c

    .line 949
    .line 950
    invoke-static {}, Lw3/P;->f()Z

    .line 951
    .line 952
    .line 953
    move-result v2

    .line 954
    if-eqz v2, :cond_1c

    .line 955
    .line 956
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->G:Lcom/anagh/openliquid/internal/C0;

    .line 957
    .line 958
    invoke-virtual {v14, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 959
    .line 960
    .line 961
    :cond_1c
    const/4 v2, 0x1

    .line 962
    invoke-virtual {v14, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 963
    .line 964
    .line 965
    goto :goto_15

    .line 966
    :cond_1d
    const/4 v2, 0x1

    .line 967
    :goto_15
    iget v3, v0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 968
    .line 969
    add-int/2addr v3, v2

    .line 970
    iput v3, v0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 971
    .line 972
    goto :goto_17

    .line 973
    :cond_1e
    move-object/from16 v32, v3

    .line 974
    .line 975
    move-object/from16 v34, v4

    .line 976
    .line 977
    :goto_16
    const/4 v2, 0x1

    .line 978
    goto :goto_17

    .line 979
    :cond_1f
    move-object/from16 v32, v3

    .line 980
    .line 981
    move-object/from16 v34, v4

    .line 982
    .line 983
    move/from16 v21, v5

    .line 984
    .line 985
    goto :goto_16

    .line 986
    :goto_17
    add-int/lit8 v8, v8, 0x1

    .line 987
    .line 988
    move/from16 v2, v20

    .line 989
    .line 990
    move/from16 v5, v21

    .line 991
    .line 992
    move-object/from16 v3, v32

    .line 993
    .line 994
    move-object/from16 v4, v34

    .line 995
    .line 996
    const/4 v14, 0x1

    .line 997
    goto/16 :goto_6

    .line 998
    .line 999
    :cond_20
    :goto_18
    return-void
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

.method public final i()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->S:Z

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->S:Z

    .line 7
    .line 8
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 9
    .line 10
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    instance-of v3, v2, Lcom/anagh/openliquid/internal/DragLayer;

    .line 15
    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    check-cast v2, Lcom/anagh/openliquid/internal/DragLayer;

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    if-eqz v1, :cond_1

    .line 24
    .line 25
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v2, 0x0

    .line 31
    :goto_0
    if-eqz v2, :cond_2

    .line 32
    .line 33
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/DragLayer;->setFolderBackdropFrozen(Z)V

    .line 34
    .line 35
    .line 36
    :cond_2
    return-void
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

.method public final j(Z)V
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/H0;->q(Z)V

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    iget v2, p0, Lcom/anagh/openliquid/internal/H0;->o:I

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    if-ge v1, v2, :cond_1

    .line 10
    .line 11
    iget-object v2, p0, Lcom/anagh/openliquid/internal/H0;->l:[Landroid/view/ViewGroup;

    .line 12
    .line 13
    aget-object v4, v2, v1

    .line 14
    .line 15
    if-eqz v4, :cond_0

    .line 16
    .line 17
    iget-object v5, p0, Lcom/anagh/openliquid/internal/H0;->m:[Z

    .line 18
    .line 19
    aget-boolean v5, v5, v1

    .line 20
    .line 21
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 22
    .line 23
    .line 24
    iget-object v5, p0, Lcom/anagh/openliquid/internal/H0;->n:[Z

    .line 25
    .line 26
    aget-boolean v5, v5, v1

    .line 27
    .line 28
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 29
    .line 30
    .line 31
    aput-object v3, v2, v1

    .line 32
    .line 33
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->o:I

    .line 37
    .line 38
    const/4 v1, 0x0

    .line 39
    :goto_1
    iget v2, p0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 40
    .line 41
    if-ge v1, v2, :cond_5

    .line 42
    .line 43
    iget-object v2, p0, Lcom/anagh/openliquid/internal/H0;->p:[Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 44
    .line 45
    aget-object v2, v2, v1

    .line 46
    .line 47
    if-eqz v2, :cond_4

    .line 48
    .line 49
    iget-object v4, p0, Lcom/anagh/openliquid/internal/H0;->B:[F

    .line 50
    .line 51
    aget v4, v4, v1

    .line 52
    .line 53
    invoke-virtual {v2, v4}, Landroid/view/View;->setPivotX(F)V

    .line 54
    .line 55
    .line 56
    iget-object v4, p0, Lcom/anagh/openliquid/internal/H0;->C:[F

    .line 57
    .line 58
    aget v4, v4, v1

    .line 59
    .line 60
    invoke-virtual {v2, v4}, Landroid/view/View;->setPivotY(F)V

    .line 61
    .line 62
    .line 63
    const/4 v4, 0x0

    .line 64
    invoke-virtual {v2, v4}, Landroid/view/View;->setTranslationX(F)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {v2, v4}, Landroid/view/View;->setTranslationY(F)V

    .line 68
    .line 69
    .line 70
    const/high16 v5, 0x3f800000    # 1.0f

    .line 71
    .line 72
    invoke-virtual {v2, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v2, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {v2, v5}, Landroid/view/View;->setAlpha(F)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 82
    .line 83
    .line 84
    move-result-object v6

    .line 85
    if-eqz v6, :cond_2

    .line 86
    .line 87
    invoke-virtual {v6, v0, v3}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v6, v5}, Landroid/view/View;->setAlpha(F)V

    .line 91
    .line 92
    .line 93
    :cond_2
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 94
    .line 95
    .line 96
    move-result v5

    .line 97
    if-eqz v5, :cond_4

    .line 98
    .line 99
    iget-object v5, p0, Lcom/anagh/openliquid/internal/H0;->D:[F

    .line 100
    .line 101
    aget v5, v5, v1

    .line 102
    .line 103
    cmpl-float v4, v5, v4

    .line 104
    .line 105
    if-lez v4, :cond_3

    .line 106
    .line 107
    invoke-virtual {v2, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setStrokeWidthPx(F)V

    .line 108
    .line 109
    .line 110
    :cond_3
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 114
    .line 115
    .line 116
    :cond_4
    iget-object v2, p0, Lcom/anagh/openliquid/internal/H0;->p:[Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 117
    .line 118
    aput-object v3, v2, v1

    .line 119
    .line 120
    add-int/lit8 v1, v1, 0x1

    .line 121
    .line 122
    goto :goto_1

    .line 123
    :cond_5
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 124
    .line 125
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->Q:Z

    .line 126
    .line 127
    if-eqz p1, :cond_a

    .line 128
    .line 129
    iget-object p1, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 130
    .line 131
    iget-object v1, p1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 132
    .line 133
    if-nez v1, :cond_6

    .line 134
    .line 135
    goto :goto_5

    .line 136
    :cond_6
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    const/4 v2, 0x0

    .line 141
    :goto_2
    if-ge v2, v1, :cond_a

    .line 142
    .line 143
    iget-object v3, p1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 144
    .line 145
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object v3

    .line 149
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 150
    .line 151
    if-eqz v3, :cond_9

    .line 152
    .line 153
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 154
    .line 155
    .line 156
    move-result-object v4

    .line 157
    if-nez v4, :cond_7

    .line 158
    .line 159
    goto :goto_4

    .line 160
    :cond_7
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    .line 165
    .line 166
    .line 167
    move-result v4

    .line 168
    const/4 v5, 0x0

    .line 169
    :goto_3
    if-ge v5, v4, :cond_9

    .line 170
    .line 171
    invoke-virtual {v3, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 172
    .line 173
    .line 174
    move-result-object v6

    .line 175
    instance-of v7, v6, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 176
    .line 177
    if-eqz v7, :cond_8

    .line 178
    .line 179
    check-cast v6, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 180
    .line 181
    invoke-virtual {v6, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 182
    .line 183
    .line 184
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 185
    .line 186
    .line 187
    :cond_8
    add-int/lit8 v5, v5, 0x1

    .line 188
    .line 189
    goto :goto_3

    .line 190
    :cond_9
    :goto_4
    add-int/lit8 v2, v2, 0x1

    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_a
    :goto_5
    return-void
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

.method public final k()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->I:Lcom/anagh/openliquid/internal/G0;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 17
    .line 18
    iget-object v3, p0, Lcom/anagh/openliquid/internal/H0;->I:Lcom/anagh/openliquid/internal/G0;

    .line 19
    .line 20
    invoke-virtual {v0, v3}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 21
    .line 22
    .line 23
    :cond_0
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->I:Lcom/anagh/openliquid/internal/G0;

    .line 24
    .line 25
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->J:Lcom/anagh/openliquid/internal/x1;

    .line 26
    .line 27
    if-eqz v0, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 30
    .line 31
    .line 32
    iput-object v2, p0, Lcom/anagh/openliquid/internal/H0;->J:Lcom/anagh/openliquid/internal/x1;

    .line 33
    .line 34
    :cond_2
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
.end method

.method public final l()V
    .locals 5

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->C0:F

    .line 2
    .line 3
    const/high16 v1, 0x3f000000    # 0.5f

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    cmpl-float v3, v0, v2

    .line 7
    .line 8
    if-ltz v3, :cond_0

    .line 9
    .line 10
    iget v3, p0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 11
    .line 12
    iget v4, p0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 13
    .line 14
    invoke-static {v3, v4}, Ljava/lang/Math;->min(FF)F

    .line 15
    .line 16
    .line 17
    move-result v3

    .line 18
    mul-float v3, v3, v1

    .line 19
    .line 20
    mul-float v3, v3, v0

    .line 21
    .line 22
    iput v3, p0, Lcom/anagh/openliquid/internal/H0;->G0:F

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->G0:F

    .line 26
    .line 27
    cmpg-float v0, v0, v2

    .line 28
    .line 29
    if-gtz v0, :cond_1

    .line 30
    .line 31
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->m0:F

    .line 32
    .line 33
    iget v3, p0, Lcom/anagh/openliquid/internal/H0;->n0:F

    .line 34
    .line 35
    invoke-static {v0, v3}, Ljava/lang/Math;->min(FF)F

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const v3, 0x3e0f5c29    # 0.14f

    .line 40
    .line 41
    .line 42
    mul-float v0, v0, v3

    .line 43
    .line 44
    iget v3, p0, Lcom/anagh/openliquid/internal/H0;->d:F

    .line 45
    .line 46
    invoke-static {v3, v0}, Ljava/lang/Math;->min(FF)F

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->G0:F

    .line 51
    .line 52
    :cond_1
    :goto_0
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->F0:F

    .line 53
    .line 54
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->H0:F

    .line 59
    .line 60
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 61
    .line 62
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 63
    .line 64
    if-eqz v0, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_3

    .line 71
    .line 72
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->r0:F

    .line 73
    .line 74
    cmpl-float v3, v0, v2

    .line 75
    .line 76
    if-ltz v3, :cond_2

    .line 77
    .line 78
    iget v2, p0, Lcom/anagh/openliquid/internal/H0;->i0:F

    .line 79
    .line 80
    iget v3, p0, Lcom/anagh/openliquid/internal/H0;->j0:F

    .line 81
    .line 82
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    mul-float v2, v2, v1

    .line 87
    .line 88
    mul-float v2, v2, v0

    .line 89
    .line 90
    iput v2, p0, Lcom/anagh/openliquid/internal/H0;->w0:F

    .line 91
    .line 92
    goto :goto_1

    .line 93
    :cond_2
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->s0:F

    .line 94
    .line 95
    invoke-static {v2, v0}, Ljava/lang/Math;->max(FF)F

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    iget v2, p0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 100
    .line 101
    mul-float v0, v0, v2

    .line 102
    .line 103
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->w0:F

    .line 104
    .line 105
    :goto_1
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->v0:F

    .line 106
    .line 107
    iget v2, p0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 108
    .line 109
    mul-float v0, v0, v2

    .line 110
    .line 111
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->x0:F

    .line 116
    .line 117
    return-void

    .line 118
    :cond_3
    sget v0, Lcom/anagh/openliquid/internal/M0;->j:F

    .line 119
    .line 120
    cmpl-float v1, v0, v2

    .line 121
    .line 122
    if-lez v1, :cond_4

    .line 123
    .line 124
    iget v1, p0, Lcom/anagh/openliquid/internal/H0;->Z:F

    .line 125
    .line 126
    :goto_2
    mul-float v0, v0, v1

    .line 127
    .line 128
    goto :goto_3

    .line 129
    :cond_4
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->i0:F

    .line 130
    .line 131
    iget v1, p0, Lcom/anagh/openliquid/internal/H0;->j0:F

    .line 132
    .line 133
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    const v1, 0x3e666666    # 0.225f

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :goto_3
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->w0:F

    .line 142
    .line 143
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->H0:F

    .line 144
    .line 145
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->x0:F

    .line 146
    .line 147
    return-void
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

.method public final m(Z)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    iget v2, p0, Lcom/anagh/openliquid/internal/H0;->k:I

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    if-ge v1, v2, :cond_1

    .line 7
    .line 8
    iget-object v2, p0, Lcom/anagh/openliquid/internal/H0;->h:[Landroid/view/ViewGroup;

    .line 9
    .line 10
    aget-object v4, v2, v1

    .line 11
    .line 12
    if-eqz v4, :cond_0

    .line 13
    .line 14
    iget-object v5, p0, Lcom/anagh/openliquid/internal/H0;->i:[Z

    .line 15
    .line 16
    aget-boolean v5, v5, v1

    .line 17
    .line 18
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 19
    .line 20
    .line 21
    iget-object v5, p0, Lcom/anagh/openliquid/internal/H0;->j:[Z

    .line 22
    .line 23
    aget-boolean v5, v5, v1

    .line 24
    .line 25
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 26
    .line 27
    .line 28
    aput-object v3, v2, v1

    .line 29
    .line 30
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    iput v0, p0, Lcom/anagh/openliquid/internal/H0;->k:I

    .line 34
    .line 35
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 36
    .line 37
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 38
    .line 39
    if-eqz v2, :cond_6

    .line 40
    .line 41
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/H0;->o0:Z

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    if-eqz v4, :cond_3

    .line 45
    .line 46
    iget v4, p0, Lcom/anagh/openliquid/internal/H0;->p0:F

    .line 47
    .line 48
    invoke-virtual {v2, v4}, Landroid/view/View;->setPivotX(F)V

    .line 49
    .line 50
    .line 51
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 52
    .line 53
    iget v4, p0, Lcom/anagh/openliquid/internal/H0;->q0:F

    .line 54
    .line 55
    invoke-virtual {v2, v4}, Landroid/view/View;->setPivotY(F)V

    .line 56
    .line 57
    .line 58
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 59
    .line 60
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_3

    .line 65
    .line 66
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 67
    .line 68
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 69
    .line 70
    .line 71
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 72
    .line 73
    iget v4, p0, Lcom/anagh/openliquid/internal/H0;->s0:F

    .line 74
    .line 75
    invoke-static {v5, v4}, Ljava/lang/Math;->max(FF)F

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    iget v6, p0, Lcom/anagh/openliquid/internal/H0;->t0:F

    .line 80
    .line 81
    iget v7, p0, Lcom/anagh/openliquid/internal/H0;->u0:F

    .line 82
    .line 83
    iget v8, p0, Lcom/anagh/openliquid/internal/H0;->v0:F

    .line 84
    .line 85
    invoke-virtual {v2, v4, v6, v7, v8}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T(FFFF)V

    .line 86
    .line 87
    .line 88
    iget v2, p0, Lcom/anagh/openliquid/internal/H0;->r0:F

    .line 89
    .line 90
    cmpl-float v4, v2, v5

    .line 91
    .line 92
    if-ltz v4, :cond_2

    .line 93
    .line 94
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 95
    .line 96
    invoke-virtual {v4, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadiusFraction(F)V

    .line 97
    .line 98
    .line 99
    :cond_2
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 100
    .line 101
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 102
    .line 103
    .line 104
    :cond_3
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 105
    .line 106
    const/high16 v4, 0x3f800000    # 1.0f

    .line 107
    .line 108
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 109
    .line 110
    .line 111
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 112
    .line 113
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 114
    .line 115
    .line 116
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 117
    .line 118
    invoke-virtual {v2, v5}, Landroid/view/View;->setTranslationX(F)V

    .line 119
    .line 120
    .line 121
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 122
    .line 123
    invoke-virtual {v2, v5}, Landroid/view/View;->setTranslationY(F)V

    .line 124
    .line 125
    .line 126
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 127
    .line 128
    iget-object v2, v2, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 129
    .line 130
    if-eqz v2, :cond_5

    .line 131
    .line 132
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 133
    .line 134
    .line 135
    move-result-object v2

    .line 136
    if-eqz v2, :cond_5

    .line 137
    .line 138
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 139
    .line 140
    iget-object v2, v2, Lcom/anagh/openliquid/internal/FolderIcon;->W0:Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 141
    .line 142
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->getName()Landroid/widget/TextView;

    .line 143
    .line 144
    .line 145
    move-result-object v2

    .line 146
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/H0;->P:Z

    .line 147
    .line 148
    if-eqz v5, :cond_4

    .line 149
    .line 150
    invoke-virtual {v2, v0, v3}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 151
    .line 152
    .line 153
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->P:Z

    .line 154
    .line 155
    :cond_4
    invoke-virtual {v2, v4}, Landroid/view/View;->setAlpha(F)V

    .line 156
    .line 157
    .line 158
    :cond_5
    if-eqz p1, :cond_6

    .line 159
    .line 160
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 161
    .line 162
    invoke-virtual {p1, v4}, Landroid/view/View;->setAlpha(F)V

    .line 163
    .line 164
    .line 165
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 166
    .line 167
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 168
    .line 169
    .line 170
    move-result p1

    .line 171
    if-eqz p1, :cond_6

    .line 172
    .line 173
    iget-object p1, v1, Lcom/anagh/openliquid/internal/Folder;->t:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 174
    .line 175
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/FolderIcon;->setVisibility(I)V

    .line 176
    .line 177
    .line 178
    :cond_6
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->o0:Z

    .line 179
    .line 180
    const/high16 p1, -0x40800000    # -1.0f

    .line 181
    .line 182
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->y0:F

    .line 183
    .line 184
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->z0:F

    .line 185
    .line 186
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->A0:F

    .line 187
    .line 188
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->Y:Z

    .line 189
    .line 190
    return-void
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

.method public final n()V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->B0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x0

    .line 7
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->B0:Z

    .line 8
    .line 9
    const/high16 v1, -0x40800000    # -1.0f

    .line 10
    .line 11
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->I0:F

    .line 12
    .line 13
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->J0:F

    .line 14
    .line 15
    iput v1, p0, Lcom/anagh/openliquid/internal/H0;->K0:F

    .line 16
    .line 17
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 18
    .line 19
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 20
    .line 21
    if-eqz v2, :cond_3

    .line 22
    .line 23
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 28
    .line 29
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 30
    .line 31
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 32
    .line 33
    .line 34
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 35
    .line 36
    iget v2, p0, Lcom/anagh/openliquid/internal/H0;->G0:F

    .line 37
    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    iget v4, p0, Lcom/anagh/openliquid/internal/H0;->D0:F

    .line 44
    .line 45
    iget v5, p0, Lcom/anagh/openliquid/internal/H0;->E0:F

    .line 46
    .line 47
    iget v6, p0, Lcom/anagh/openliquid/internal/H0;->F0:F

    .line 48
    .line 49
    invoke-virtual {v0, v2, v4, v5, v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->T(FFFF)V

    .line 50
    .line 51
    .line 52
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->C0:F

    .line 53
    .line 54
    cmpl-float v2, v0, v3

    .line 55
    .line 56
    if-ltz v2, :cond_1

    .line 57
    .line 58
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 59
    .line 60
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadiusFraction(F)V

    .line 61
    .line 62
    .line 63
    :cond_1
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 64
    .line 65
    iget-object v2, p0, Lcom/anagh/openliquid/internal/H0;->M0:Landroid/view/ViewOutlineProvider;

    .line 66
    .line 67
    if-eqz v2, :cond_2

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_2
    sget-object v2, Landroid/view/ViewOutlineProvider;->BACKGROUND:Landroid/view/ViewOutlineProvider;

    .line 71
    .line 72
    :goto_0
    invoke-virtual {v0, v2}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 73
    .line 74
    .line 75
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 76
    .line 77
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/H0;->L0:Z

    .line 78
    .line 79
    invoke-virtual {v0, v2}, Landroid/view/View;->setClipToOutline(Z)V

    .line 80
    .line 81
    .line 82
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 83
    .line 84
    invoke-virtual {v0}, Landroid/view/View;->invalidateOutline()V

    .line 85
    .line 86
    .line 87
    :cond_3
    const/4 v0, 0x0

    .line 88
    iput-object v0, p0, Lcom/anagh/openliquid/internal/H0;->M0:Landroid/view/ViewOutlineProvider;

    .line 89
    .line 90
    return-void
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

.method public final o(Landroid/view/ViewGroup;)V
    .locals 3

    .line 1
    if-eqz p1, :cond_1

    .line 2
    .line 3
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->o:I

    .line 4
    .line 5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H0;->l:[Landroid/view/ViewGroup;

    .line 6
    .line 7
    array-length v2, v1

    .line 8
    if-lt v0, v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    aput-object p1, v1, v0

    .line 12
    .line 13
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H0;->m:[Z

    .line 14
    .line 15
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getClipChildren()Z

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    aput-boolean v2, v1, v0

    .line 20
    .line 21
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->o:I

    .line 22
    .line 23
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getClipToPadding()Z

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    iget-object v2, p0, Lcom/anagh/openliquid/internal/H0;->n:[Z

    .line 28
    .line 29
    aput-boolean v1, v2, v0

    .line 30
    .line 31
    const/4 v0, 0x0

    .line 32
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 36
    .line 37
    .line 38
    iget p1, p0, Lcom/anagh/openliquid/internal/H0;->o:I

    .line 39
    .line 40
    add-int/lit8 p1, p1, 0x1

    .line 41
    .line 42
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->o:I

    .line 43
    .line 44
    :cond_1
    :goto_0
    return-void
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

.method public final p(Z)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->O:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->O:Z

    .line 7
    .line 8
    if-nez p1, :cond_3

    .line 9
    .line 10
    iget-object p1, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 11
    .line 12
    iget-object v0, p1, Lcom/anagh/openliquid/internal/Folder;->I:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p1, Lcom/anagh/openliquid/internal/Folder;->w:Landroid/view/View;

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-virtual {v0, v2, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 26
    .line 27
    .line 28
    :cond_2
    iget-object p1, p1, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 29
    .line 30
    if-eqz p1, :cond_3

    .line 31
    .line 32
    invoke-virtual {p1, v2, v1}, Landroid/view/View;->setLayerType(ILandroid/graphics/Paint;)V

    .line 33
    .line 34
    .line 35
    :cond_3
    :goto_0
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final q(Z)V
    .locals 3

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x18

    .line 4
    .line 5
    if-lt v0, v1, :cond_6

    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->R:Z

    .line 8
    .line 9
    if-ne v0, p1, :cond_0

    .line 10
    .line 11
    goto :goto_2

    .line 12
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/H0;->R:Z

    .line 13
    .line 14
    xor-int/lit8 p1, p1, 0x1

    .line 15
    .line 16
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 17
    .line 18
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/ads/Kp;->B(Lcom/anagh/openliquid/internal/core/LiquidGlassView;Z)V

    .line 23
    .line 24
    .line 25
    :cond_1
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 26
    .line 27
    const/4 v2, 0x0

    .line 28
    if-eqz v1, :cond_2

    .line 29
    .line 30
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/ads/Kp;->y(Lcom/anagh/openliquid/internal/FolderPagedView;Z)V

    .line 31
    .line 32
    .line 33
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->u:Lcom/anagh/openliquid/internal/FolderPagedView;

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 40
    .line 41
    .line 42
    move-result v1

    .line 43
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/Kp;->x(Lcom/anagh/openliquid/internal/CellLayout;Z)V

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    if-eqz v1, :cond_2

    .line 59
    .line 60
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/Kp;->A(Lcom/anagh/openliquid/internal/V2;Z)V

    .line 65
    .line 66
    .line 67
    :cond_2
    const/4 v0, 0x0

    .line 68
    :goto_0
    iget v1, p0, Lcom/anagh/openliquid/internal/H0;->o:I

    .line 69
    .line 70
    if-ge v0, v1, :cond_4

    .line 71
    .line 72
    iget-object v1, p0, Lcom/anagh/openliquid/internal/H0;->l:[Landroid/view/ViewGroup;

    .line 73
    .line 74
    aget-object v1, v1, v0

    .line 75
    .line 76
    if-eqz v1, :cond_3

    .line 77
    .line 78
    invoke-static {v1, p1}, Lcom/google/android/gms/internal/ads/Kp;->s(Landroid/view/ViewGroup;Z)V

    .line 79
    .line 80
    .line 81
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_4
    :goto_1
    iget v0, p0, Lcom/anagh/openliquid/internal/H0;->F:I

    .line 85
    .line 86
    if-ge v2, v0, :cond_6

    .line 87
    .line 88
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->p:[Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 89
    .line 90
    aget-object v0, v0, v2

    .line 91
    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    invoke-static {v0, p1}, Lcom/google/android/gms/internal/ads/Kp;->w(Lcom/anagh/openliquid/internal/BubbleTextView;Z)V

    .line 95
    .line 96
    .line 97
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_6
    :goto_2
    return-void
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final r(FFJLandroid/view/animation/PathInterpolator;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/H0;->d()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/H0;->L:Z

    .line 6
    .line 7
    sub-float/2addr p2, p1

    .line 8
    const/4 v0, 0x2

    .line 9
    new-array v0, v0, [F

    .line 10
    .line 11
    fill-array-data v0, :array_0

    .line 12
    .line 13
    .line 14
    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lcom/anagh/openliquid/internal/H0;->H:Landroid/animation/ValueAnimator;

    .line 19
    .line 20
    invoke-virtual {v0, p3, p4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0, p5}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 24
    .line 25
    .line 26
    new-instance p3, Lcom/anagh/openliquid/internal/q;

    .line 27
    .line 28
    const/4 p4, 0x1

    .line 29
    invoke-direct {p3, p0, p1, p2, p4}, Lcom/anagh/openliquid/internal/q;-><init>(Ljava/lang/Object;FFI)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 33
    .line 34
    .line 35
    new-instance p1, LB0/l;

    .line 36
    .line 37
    const/16 p2, 0x8

    .line 38
    .line 39
    invoke-direct {p1, p2, p0}, LB0/l;-><init>(ILjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    invoke-virtual {v0, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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

.method public final s(FZ)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/H0;->O0:Lcom/anagh/openliquid/internal/Folder;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Folder;->q:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p1}, Lm3/n;->b(F)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/4 v1, 0x0

    .line 13
    const v2, 0x3f6147ae    # 0.88f

    .line 14
    .line 15
    .line 16
    invoke-static {v1, v2, p1}, Lm3/n;->o(FFF)F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-nez p2, :cond_2

    .line 21
    .line 22
    iget p2, p0, Lcom/anagh/openliquid/internal/H0;->X:F

    .line 23
    .line 24
    sub-float p2, p1, p2

    .line 25
    .line 26
    invoke-static {p2}, Ljava/lang/Math;->abs(F)F

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    const v1, 0x3b03126f    # 0.002f

    .line 31
    .line 32
    .line 33
    cmpl-float p2, p2, v1

    .line 34
    .line 35
    if-lez p2, :cond_1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    :goto_0
    return-void

    .line 39
    :cond_2
    :goto_1
    iput p1, p0, Lcom/anagh/openliquid/internal/H0;->X:F

    .line 40
    .line 41
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->updateFolderBlurProgress(F)V

    .line 42
    .line 43
    .line 44
    return-void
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
