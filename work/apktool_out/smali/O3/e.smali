.class public final LO3/e;
.super Lr0/D;
.source "SourceFile"


# static fields
.field public static final H:Ljava/lang/Object;


# instance fields
.field public final A:I

.field public final B:I

.field public final C:I

.field public final D:I

.field public final E:F

.field public final F:Ljava/lang/String;

.field public G:Z

.field public final n:Landroid/content/Context;

.field public final o:Ljava/util/ArrayList;

.field public volatile p:LP3/d;

.field public final q:Ljava/util/concurrent/ExecutorService;

.field public final r:Landroid/os/Handler;

.field public final s:LB3/o;

.field public final t:Landroid/util/LruCache;

.field public final u:Ljava/util/HashSet;

.field public v:I

.field public final w:F

.field public final x:F

.field public final y:F

.field public final z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/lang/Object;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LO3/e;->H:Ljava/lang/Object;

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
.end method

.method public constructor <init>(Lcom/anagh/openliquid/themestudio/PopularThemesActivity;Ljava/util/ArrayList;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;LB3/o;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Lr0/D;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    const/16 v1, 0x10

    .line 7
    .line 8
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object v0, p0, LO3/e;->o:Ljava/util/ArrayList;

    .line 12
    .line 13
    new-instance v2, Landroid/os/Handler;

    .line 14
    .line 15
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    invoke-direct {v2, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 20
    .line 21
    .line 22
    iput-object v2, p0, LO3/e;->r:Landroid/os/Handler;

    .line 23
    .line 24
    new-instance v2, Landroid/util/LruCache;

    .line 25
    .line 26
    invoke-direct {v2, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 27
    .line 28
    .line 29
    iput-object v2, p0, LO3/e;->t:Landroid/util/LruCache;

    .line 30
    .line 31
    new-instance v1, Ljava/util/HashSet;

    .line 32
    .line 33
    const/16 v2, 0x8

    .line 34
    .line 35
    invoke-direct {v1, v2}, Ljava/util/HashSet;-><init>(I)V

    .line 36
    .line 37
    .line 38
    iput-object v1, p0, LO3/e;->u:Ljava/util/HashSet;

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    iput v1, p0, LO3/e;->v:I

    .line 42
    .line 43
    iput-boolean v1, p0, LO3/e;->G:Z

    .line 44
    .line 45
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iput-object v1, p0, LO3/e;->n:Landroid/content/Context;

    .line 50
    .line 51
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 52
    .line 53
    .line 54
    iput-object p3, p0, LO3/e;->F:Ljava/lang/String;

    .line 55
    .line 56
    iput-object p4, p0, LO3/e;->q:Ljava/util/concurrent/ExecutorService;

    .line 57
    .line 58
    iput-object p5, p0, LO3/e;->s:LB3/o;

    .line 59
    .line 60
    invoke-virtual {p1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object p2

    .line 64
    invoke-virtual {p2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 65
    .line 66
    .line 67
    move-result-object p2

    .line 68
    iget p2, p2, Landroid/util/DisplayMetrics;->density:F

    .line 69
    .line 70
    iput p2, p0, LO3/e;->E:F

    .line 71
    .line 72
    const/high16 p3, 0x41900000    # 18.0f

    .line 73
    .line 74
    mul-float p3, p3, p2

    .line 75
    .line 76
    iput p3, p0, LO3/e;->w:F

    .line 77
    .line 78
    const p3, 0x3f8ccccd    # 1.1f

    .line 79
    .line 80
    .line 81
    mul-float p3, p3, p2

    .line 82
    .line 83
    const/high16 p4, 0x3f800000    # 1.0f

    .line 84
    .line 85
    invoke-static {p4, p3}, Ljava/lang/Math;->max(FF)F

    .line 86
    .line 87
    .line 88
    move-result p3

    .line 89
    iput p3, p0, LO3/e;->x:F

    .line 90
    .line 91
    const p3, 0x3fe66666    # 1.8f

    .line 92
    .line 93
    .line 94
    mul-float p2, p2, p3

    .line 95
    .line 96
    const/high16 p3, 0x40000000    # 2.0f

    .line 97
    .line 98
    invoke-static {p3, p2}, Ljava/lang/Math;->max(FF)F

    .line 99
    .line 100
    .line 101
    move-result p2

    .line 102
    iput p2, p0, LO3/e;->y:F

    .line 103
    .line 104
    const p2, 0x66ffffff

    .line 105
    .line 106
    .line 107
    iput p2, p0, LO3/e;->z:I

    .line 108
    .line 109
    const p2, 0x7f0602ef

    .line 110
    .line 111
    .line 112
    invoke-static {p1, p2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    iput p2, p0, LO3/e;->A:I

    .line 117
    .line 118
    const p2, 0x7f0602a8

    .line 119
    .line 120
    .line 121
    invoke-static {p1, p2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 122
    .line 123
    .line 124
    move-result p2

    .line 125
    iput p2, p0, LO3/e;->B:I

    .line 126
    .line 127
    const p2, 0x7f0602ad

    .line 128
    .line 129
    .line 130
    invoke-static {p1, p2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 131
    .line 132
    .line 133
    move-result p2

    .line 134
    iput p2, p0, LO3/e;->C:I

    .line 135
    .line 136
    const p2, 0x7f0602ae

    .line 137
    .line 138
    .line 139
    invoke-static {p1, p2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    iput p1, p0, LO3/e;->D:I

    .line 144
    .line 145
    invoke-virtual {p0}, Lr0/D;->r()V

    .line 146
    .line 147
    .line 148
    return-void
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


# virtual methods
.method public final c()I
    .locals 1

    .line 1
    iget-object v0, p0, LO3/e;->o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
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

.method public final d(I)J
    .locals 2

    .line 1
    iget-object v0, p0, LO3/e;->o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, LP3/l;

    .line 8
    .line 9
    iget-object p1, p1, LP3/l;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-virtual {p1}, Ljava/lang/String;->hashCode()I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    int-to-long v0, p1

    .line 16
    return-wide v0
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

.method public final bridge synthetic j(Lr0/e0;I)V
    .locals 0

    .line 1
    check-cast p1, LO3/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LO3/e;->s(LO3/d;I)V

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

.method public final k(Lr0/e0;ILjava/util/List;)V
    .locals 1

    .line 1
    check-cast p1, LO3/d;

    .line 2
    .line 3
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 8
    .line 9
    sget-object v0, LO3/e;->H:Ljava/lang/Object;

    .line 10
    .line 11
    invoke-interface {p3, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result p3

    .line 15
    if-eqz p3, :cond_1

    .line 16
    .line 17
    iget-object p3, p0, LO3/e;->o:Ljava/util/ArrayList;

    .line 18
    .line 19
    invoke-virtual {p3, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object p2

    .line 23
    check-cast p2, LP3/l;

    .line 24
    .line 25
    iget-object p3, p0, LO3/e;->t:Landroid/util/LruCache;

    .line 26
    .line 27
    iget-object p2, p2, LP3/l;->a:Ljava/lang/String;

    .line 28
    .line 29
    invoke-virtual {p3, p2}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object p2

    .line 33
    check-cast p2, Landroid/graphics/Bitmap;

    .line 34
    .line 35
    if-eqz p2, :cond_0

    .line 36
    .line 37
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 38
    .line 39
    .line 40
    move-result p3

    .line 41
    if-nez p3, :cond_0

    .line 42
    .line 43
    iget-object p1, p1, LO3/d;->F:Landroid/widget/ImageView;

    .line 44
    .line 45
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 46
    .line 47
    .line 48
    :cond_0
    return-void

    .line 49
    :cond_1
    invoke-virtual {p0, p1, p2}, LO3/e;->s(LO3/d;I)V

    .line 50
    .line 51
    .line 52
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

.method public final l(Landroid/view/ViewGroup;I)Lr0/e0;
    .locals 8

    .line 1
    const p2, 0x7f0d0088

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-static {p1, p2, p1, v0}, Lcom/google/android/gms/internal/ads/Up;->g(Landroid/view/ViewGroup;ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    new-instance v1, LO3/d;

    .line 10
    .line 11
    iget v6, p0, LO3/e;->D:I

    .line 12
    .line 13
    iget v7, p0, LO3/e;->E:F

    .line 14
    .line 15
    iget v3, p0, LO3/e;->w:F

    .line 16
    .line 17
    iget v4, p0, LO3/e;->B:I

    .line 18
    .line 19
    iget v5, p0, LO3/e;->C:I

    .line 20
    .line 21
    invoke-direct/range {v1 .. v7}, LO3/d;-><init>(Landroid/view/View;FIIIF)V

    .line 22
    .line 23
    .line 24
    return-object v1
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

.method public final q(Lr0/e0;)V
    .locals 1

    .line 1
    check-cast p1, LO3/d;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    iput-object v0, p1, LO3/d;->J:Ljava/lang/String;

    .line 5
    .line 6
    iget-object p1, p1, LO3/d;->F:Landroid/widget/ImageView;

    .line 7
    .line 8
    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 9
    .line 10
    .line 11
    return-void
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

.method public final s(LO3/d;I)V
    .locals 7

    .line 1
    iget-object v0, p0, LO3/e;->o:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    move-object v4, p2

    .line 8
    check-cast v4, LP3/l;

    .line 9
    .line 10
    iget-object p2, p1, LO3/d;->J:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v0, v4, LP3/l;->a:Ljava/lang/String;

    .line 13
    .line 14
    iput-object v0, p1, LO3/d;->J:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v1, p0, LO3/e;->F:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    iget-object v1, p1, LO3/d;->E:Lcom/anagh/openliquid/themestudio/ui/SmoothClipFrameLayout;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget v2, p0, LO3/e;->y:F

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget v2, p0, LO3/e;->x:F

    .line 30
    .line 31
    :goto_0
    if-eqz v0, :cond_1

    .line 32
    .line 33
    iget v3, p0, LO3/e;->A:I

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_1
    iget v3, p0, LO3/e;->z:I

    .line 37
    .line 38
    :goto_1
    invoke-virtual {v1, v3, v2}, Lcom/anagh/openliquid/themestudio/ui/SmoothClipFrameLayout;->b(IF)V

    .line 39
    .line 40
    .line 41
    iget-object v1, p1, LO3/d;->G:Landroid/widget/TextView;

    .line 42
    .line 43
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    iget-object v3, v4, LP3/l;->c:Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-nez v5, :cond_2

    .line 54
    .line 55
    goto :goto_2

    .line 56
    :cond_2
    iget v3, v4, LP3/l;->b:I

    .line 57
    .line 58
    if-eqz v3, :cond_3

    .line 59
    .line 60
    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    goto :goto_2

    .line 65
    :cond_3
    invoke-virtual {v4}, LP3/l;->a()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    invoke-static {v2}, LP3/i;->c(Ljava/lang/String;)LP3/h;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    iget-object v2, v2, LP3/h;->b:Ljava/io/Serializable;

    .line 74
    .line 75
    move-object v3, v2

    .line 76
    check-cast v3, Ljava/lang/String;

    .line 77
    .line 78
    :goto_2
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 79
    .line 80
    .line 81
    iget-object v1, p1, LO3/d;->H:Landroid/view/View;

    .line 82
    .line 83
    if-eqz v0, :cond_4

    .line 84
    .line 85
    const/4 v2, 0x0

    .line 86
    goto :goto_3

    .line 87
    :cond_4
    const/16 v2, 0x8

    .line 88
    .line 89
    :goto_3
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 90
    .line 91
    .line 92
    iget-object v1, p1, LO3/d;->I:Landroid/widget/TextView;

    .line 93
    .line 94
    if-eqz v0, :cond_5

    .line 95
    .line 96
    const v0, 0x7f120188

    .line 97
    .line 98
    .line 99
    goto :goto_4

    .line 100
    :cond_5
    const v0, 0x7f120193

    .line 101
    .line 102
    .line 103
    :goto_4
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(I)V

    .line 104
    .line 105
    .line 106
    iget-object v0, p0, LO3/e;->t:Landroid/util/LruCache;

    .line 107
    .line 108
    iget-object v1, v4, LP3/l;->a:Ljava/lang/String;

    .line 109
    .line 110
    invoke-virtual {v0, v1}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Landroid/graphics/Bitmap;

    .line 115
    .line 116
    if-eqz v0, :cond_7

    .line 117
    .line 118
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 119
    .line 120
    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_7

    .line 123
    .line 124
    iget-object p2, p1, LO3/d;->F:Landroid/widget/ImageView;

    .line 125
    .line 126
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 127
    .line 128
    .line 129
    :cond_6
    move-object v1, p0

    .line 130
    move-object v6, p1

    .line 131
    goto :goto_5

    .line 132
    :cond_7
    iget-object v0, v4, LP3/l;->a:Ljava/lang/String;

    .line 133
    .line 134
    invoke-static {p2, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 135
    .line 136
    .line 137
    move-result p2

    .line 138
    if-nez p2, :cond_8

    .line 139
    .line 140
    iget-object p2, p1, LO3/d;->F:Landroid/widget/ImageView;

    .line 141
    .line 142
    const/4 v0, 0x0

    .line 143
    invoke-virtual {p2, v0}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 144
    .line 145
    .line 146
    :cond_8
    iget-object v3, v4, LP3/l;->a:Ljava/lang/String;

    .line 147
    .line 148
    iget-boolean p2, p0, LO3/e;->G:Z

    .line 149
    .line 150
    if-nez p2, :cond_6

    .line 151
    .line 152
    iget-object p2, p0, LO3/e;->q:Ljava/util/concurrent/ExecutorService;

    .line 153
    .line 154
    invoke-interface {p2}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    .line 155
    .line 156
    .line 157
    move-result p2

    .line 158
    if-nez p2, :cond_6

    .line 159
    .line 160
    iget-object p2, p0, LO3/e;->u:Ljava/util/HashSet;

    .line 161
    .line 162
    invoke-virtual {p2, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result p2

    .line 166
    if-eqz p2, :cond_6

    .line 167
    .line 168
    iget v2, p0, LO3/e;->v:I

    .line 169
    .line 170
    iget-object v5, p0, LO3/e;->p:LP3/d;

    .line 171
    .line 172
    :try_start_0
    iget-object p2, p0, LO3/e;->q:Ljava/util/concurrent/ExecutorService;

    .line 173
    .line 174
    new-instance v0, LO3/c;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 175
    .line 176
    move-object v1, p0

    .line 177
    move-object v6, p1

    .line 178
    :try_start_1
    invoke-direct/range {v0 .. v6}, LO3/c;-><init>(LO3/e;ILjava/lang/String;LP3/l;LP3/d;LO3/d;)V

    .line 179
    .line 180
    .line 181
    invoke-interface {p2, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 182
    .line 183
    .line 184
    goto :goto_5

    .line 185
    :catchall_0
    move-object v1, p0

    .line 186
    move-object v6, p1

    .line 187
    :catchall_1
    iget-object p1, v1, LO3/e;->u:Ljava/util/HashSet;

    .line 188
    .line 189
    invoke-virtual {p1, v3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    :goto_5
    iget-object p1, v6, Lr0/e0;->k:Landroid/view/View;

    .line 193
    .line 194
    new-instance p2, LB3/w;

    .line 195
    .line 196
    const/16 v0, 0x8

    .line 197
    .line 198
    invoke-direct {p2, v0, p0, v4}, LB3/w;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 202
    .line 203
    .line 204
    return-void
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
