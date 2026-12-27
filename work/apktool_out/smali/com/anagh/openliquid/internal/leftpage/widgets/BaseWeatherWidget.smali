.class public abstract Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;
.super LD3/d;
.source "SourceFile"

# interfaces
.implements Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;
.implements Landroid/view/View$OnClickListener;
.implements Lcom/anagh/weather/network/o;


# static fields
.field public static final synthetic y1:I


# instance fields
.field public final b1:Landroid/content/Context;

.field public final c1:Landroid/view/View;

.field public final d1:Landroid/widget/TextView;

.field public final e1:Landroid/widget/TextView;

.field public final f1:Landroid/widget/TextView;

.field public final g1:Landroid/widget/TextView;

.field public final h1:Landroid/widget/ImageView;

.field public final i1:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public final j1:Landroid/view/ViewStub;

.field public k1:Landroid/widget/LinearLayout;

.field public l1:Z

.field public final m1:Lw3/k0;

.field public final n1:Lcom/anagh/weather/network/OpenWeather;

.field public o1:J

.field public p1:Z

.field public final q1:I

.field public r1:Landroid/view/View$OnClickListener;

.field public s1:Lcom/anagh/openliquid/internal/leftpage/widgets/a;

.field public t1:I

.field public u1:Z

.field public v1:Z

.field public w1:Z

.field public final x1:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;III)V
    .locals 3

    .line 1
    invoke-direct {p0, p1, p2, p3}, LD3/d;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 2
    .line 3
    .line 4
    const/4 p2, 0x0

    .line 5
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->l1:Z

    .line 6
    .line 7
    const/16 p3, 0x1388

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    invoke-static {p3, v0}, Lcom/anagh/weather/network/OpenWeather;->getInstance(IZ)Lcom/anagh/weather/network/OpenWeather;

    .line 11
    .line 12
    .line 13
    move-result-object p3

    .line 14
    iput-object p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->n1:Lcom/anagh/weather/network/OpenWeather;

    .line 15
    .line 16
    const-wide/16 v1, -0x1

    .line 17
    .line 18
    iput-wide v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->o1:J

    .line 19
    .line 20
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 21
    .line 22
    const/4 p3, -0x1

    .line 23
    iput p3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->t1:I

    .line 24
    .line 25
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->u1:Z

    .line 26
    .line 27
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->v1:Z

    .line 28
    .line 29
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->w1:Z

    .line 30
    .line 31
    iput p4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->x1:I

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setIgnoreGlobalToggle(Z)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 37
    .line 38
    .line 39
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 40
    .line 41
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 42
    .line 43
    .line 44
    move-result-object p2

    .line 45
    invoke-virtual {p2, p5, p0, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->c1:Landroid/view/View;

    .line 50
    .line 51
    invoke-static {p1}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    if-eqz p2, :cond_0

    .line 56
    .line 57
    iput-object p2, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 58
    .line 59
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    instance-of p2, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 67
    .line 68
    if-eqz p2, :cond_1

    .line 69
    .line 70
    move-object p2, p1

    .line 71
    check-cast p2, Lcom/anagh/openliquid/internal/Launcher;

    .line 72
    .line 73
    iput-object p2, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 74
    .line 75
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 76
    .line 77
    .line 78
    move-result-object p2

    .line 79
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 80
    .line 81
    :cond_1
    :goto_0
    iget-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 82
    .line 83
    if-nez p2, :cond_2

    .line 84
    .line 85
    new-instance p2, Lw3/k0;

    .line 86
    .line 87
    invoke-direct {p2, p1}, Lw3/k0;-><init>(Landroid/content/Context;)V

    .line 88
    .line 89
    .line 90
    iput-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 91
    .line 92
    :cond_2
    invoke-virtual {p0}, LD3/d;->getDefaultWidgetPadding()I

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    iput p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->q1:I

    .line 97
    .line 98
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 99
    .line 100
    invoke-static {p1}, Lcom/anagh/weather/network/n;->v(Landroid/content/Context;)Z

    .line 101
    .line 102
    .line 103
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 104
    .line 105
    invoke-static {p1}, Lcom/anagh/weather/network/n;->p(Landroid/content/Context;)J

    .line 106
    .line 107
    .line 108
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 109
    .line 110
    const-string p2, "location"

    .line 111
    .line 112
    invoke-virtual {p1, p2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    move-result-object p1

    .line 116
    check-cast p1, Landroid/location/LocationManager;

    .line 117
    .line 118
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->c1:Landroid/view/View;

    .line 119
    .line 120
    const p2, 0x7f0a0144

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Landroid/widget/TextView;

    .line 128
    .line 129
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->d1:Landroid/widget/TextView;

    .line 130
    .line 131
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->c1:Landroid/view/View;

    .line 132
    .line 133
    const p2, 0x7f0a040e

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Landroid/widget/TextView;

    .line 141
    .line 142
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->e1:Landroid/widget/TextView;

    .line 143
    .line 144
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->c1:Landroid/view/View;

    .line 145
    .line 146
    const p2, 0x7f0a0105

    .line 147
    .line 148
    .line 149
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    check-cast p1, Landroid/widget/TextView;

    .line 154
    .line 155
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->f1:Landroid/widget/TextView;

    .line 156
    .line 157
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->c1:Landroid/view/View;

    .line 158
    .line 159
    const p2, 0x7f0a04d7

    .line 160
    .line 161
    .line 162
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    check-cast p1, Landroid/widget/TextView;

    .line 167
    .line 168
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->g1:Landroid/widget/TextView;

    .line 169
    .line 170
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->c1:Landroid/view/View;

    .line 171
    .line 172
    const p2, 0x7f0a04ce

    .line 173
    .line 174
    .line 175
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 176
    .line 177
    .line 178
    move-result-object p1

    .line 179
    check-cast p1, Landroid/widget/ImageView;

    .line 180
    .line 181
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->h1:Landroid/widget/ImageView;

    .line 182
    .line 183
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->c1:Landroid/view/View;

    .line 184
    .line 185
    const p2, 0x7f0a04cf

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    check-cast p1, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 193
    .line 194
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 195
    .line 196
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->c1:Landroid/view/View;

    .line 197
    .line 198
    const p2, 0x7f0a03e3

    .line 199
    .line 200
    .line 201
    invoke-virtual {p1, p2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 202
    .line 203
    .line 204
    move-result-object p1

    .line 205
    check-cast p1, Landroid/view/ViewStub;

    .line 206
    .line 207
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->j1:Landroid/view/ViewStub;

    .line 208
    .line 209
    invoke-virtual {p0, p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 210
    .line 211
    .line 212
    return-void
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
.method public final C0()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v1, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 14
    .line 15
    const/4 v4, 0x2

    .line 16
    new-array v4, v4, [Landroid/view/View;

    .line 17
    .line 18
    aput-object v2, v4, v0

    .line 19
    .line 20
    const/4 v2, 0x1

    .line 21
    aput-object v3, v4, v2

    .line 22
    .line 23
    invoke-static {p0, v1, v0, v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k(Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;Lcom/anagh/openliquid/internal/Launcher;Z[Landroid/view/View;)Z

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->L()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->L0()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 39
    .line 40
    .line 41
    :cond_1
    :goto_0
    return-void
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

.method public final I0()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/anagh/weather/network/n;->f(Landroid/content/Context;)J

    .line 4
    .line 5
    .line 6
    move-result-wide v0

    .line 7
    iget-wide v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->o1:J

    .line 8
    .line 9
    cmp-long v4, v0, v2

    .line 10
    .line 11
    if-eqz v4, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->K0()V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const/4 v2, 0x1

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-nez v0, :cond_1

    .line 27
    .line 28
    const/4 v0, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v0, 0x0

    .line 31
    :goto_0
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {v3}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-eqz v3, :cond_5

    .line 38
    .line 39
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    if-eqz v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    const/16 v3, 0x8

    .line 48
    .line 49
    if-eq v2, v3, :cond_2

    .line 50
    .line 51
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 52
    .line 53
    invoke-virtual {v2, v3}, Landroid/view/View;->setVisibility(I)V

    .line 54
    .line 55
    .line 56
    :cond_2
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 57
    .line 58
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 59
    .line 60
    .line 61
    move-result v2

    .line 62
    if-eqz v2, :cond_3

    .line 63
    .line 64
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 65
    .line 66
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 67
    .line 68
    .line 69
    :cond_3
    if-eqz v0, :cond_4

    .line 70
    .line 71
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    if-eqz v0, :cond_4

    .line 76
    .line 77
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 78
    .line 79
    .line 80
    :cond_4
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_12

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->getOpenWeather()V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :cond_5
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 91
    .line 92
    if-nez v3, :cond_6

    .line 93
    .line 94
    const/4 v4, 0x1

    .line 95
    goto :goto_1

    .line 96
    :cond_6
    const/4 v4, 0x0

    .line 97
    :goto_1
    iget-object v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->j1:Landroid/view/ViewStub;

    .line 98
    .line 99
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->s1:Lcom/anagh/openliquid/internal/leftpage/widgets/a;

    .line 100
    .line 101
    if-eqz v3, :cond_7

    .line 102
    .line 103
    goto :goto_2

    .line 104
    :cond_7
    const/4 v3, 0x0

    .line 105
    if-eqz v5, :cond_9

    .line 106
    .line 107
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 108
    .line 109
    .line 110
    move-result-object v7

    .line 111
    if-nez v7, :cond_8

    .line 112
    .line 113
    goto :goto_2

    .line 114
    :cond_8
    invoke-virtual {v5}, Landroid/view/ViewStub;->inflate()Landroid/view/View;

    .line 115
    .line 116
    .line 117
    move-result-object v5

    .line 118
    instance-of v7, v5, Landroid/widget/LinearLayout;

    .line 119
    .line 120
    if-eqz v7, :cond_9

    .line 121
    .line 122
    move-object v3, v5

    .line 123
    check-cast v3, Landroid/widget/LinearLayout;

    .line 124
    .line 125
    const v5, 0x7f0a00d1

    .line 126
    .line 127
    .line 128
    invoke-virtual {v3, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 129
    .line 130
    .line 131
    move-result-object v5

    .line 132
    if-eqz v5, :cond_9

    .line 133
    .line 134
    invoke-virtual {v5, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 135
    .line 136
    .line 137
    if-eqz v6, :cond_9

    .line 138
    .line 139
    invoke-virtual {v5, v6}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 140
    .line 141
    .line 142
    :cond_9
    :goto_2
    iput-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 143
    .line 144
    if-eqz v3, :cond_10

    .line 145
    .line 146
    if-eqz v4, :cond_f

    .line 147
    .line 148
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->x1:I

    .line 149
    .line 150
    iget v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->q1:I

    .line 151
    .line 152
    invoke-virtual {p0, v4, v3, v1, v5}, LD3/d;->x0(ILandroid/view/View;ZI)F

    .line 153
    .line 154
    .line 155
    move-result v3

    .line 156
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 157
    .line 158
    .line 159
    move-result v4

    .line 160
    iget-object v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 161
    .line 162
    sget-boolean v6, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 163
    .line 164
    if-eqz v6, :cond_a

    .line 165
    .line 166
    if-nez v4, :cond_a

    .line 167
    .line 168
    invoke-static {v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->f(Landroid/content/Context;)Z

    .line 169
    .line 170
    .line 171
    move-result v5

    .line 172
    if-nez v5, :cond_a

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_a
    const/4 v2, 0x0

    .line 176
    :goto_3
    if-eqz v4, :cond_b

    .line 177
    .line 178
    const/4 v5, 0x0

    .line 179
    goto :goto_5

    .line 180
    :cond_b
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 181
    .line 182
    .line 183
    move-result-object v5

    .line 184
    const/16 v6, 0xb

    .line 185
    .line 186
    invoke-virtual {v5, v6}, Ljava/util/Calendar;->get(I)I

    .line 187
    .line 188
    .line 189
    move-result v5

    .line 190
    const/4 v6, 0x6

    .line 191
    if-le v5, v6, :cond_d

    .line 192
    .line 193
    const/16 v6, 0x12

    .line 194
    .line 195
    if-lt v5, v6, :cond_c

    .line 196
    .line 197
    goto :goto_4

    .line 198
    :cond_c
    const v5, 0x7f0801fd

    .line 199
    .line 200
    .line 201
    goto :goto_5

    .line 202
    :cond_d
    :goto_4
    const v5, 0x7f0801f9

    .line 203
    .line 204
    .line 205
    :goto_5
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 206
    .line 207
    if-eqz v4, :cond_e

    .line 208
    .line 209
    const/4 v3, 0x0

    .line 210
    :cond_e
    invoke-static {v6, v4, v2, v5, v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->b(Landroid/view/View;ZZIF)V

    .line 211
    .line 212
    .line 213
    :cond_f
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 214
    .line 215
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 216
    .line 217
    .line 218
    move-result v2

    .line 219
    if-eqz v2, :cond_10

    .line 220
    .line 221
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 222
    .line 223
    invoke-virtual {v2, v1}, Landroid/view/View;->setVisibility(I)V

    .line 224
    .line 225
    .line 226
    :cond_10
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 227
    .line 228
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 229
    .line 230
    .line 231
    move-result v1

    .line 232
    const/4 v2, 0x4

    .line 233
    if-eq v1, v2, :cond_11

    .line 234
    .line 235
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 236
    .line 237
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 238
    .line 239
    .line 240
    :cond_11
    if-nez v0, :cond_12

    .line 241
    .line 242
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_12

    .line 247
    .line 248
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 249
    .line 250
    .line 251
    :cond_12
    return-void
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

.method public J0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final K0()V
    .locals 8

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 7
    .line 8
    invoke-static {v0}, Lcom/anagh/weather/network/n;->f(Landroid/content/Context;)J

    .line 9
    .line 10
    .line 11
    move-result-wide v0

    .line 12
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->o1:J

    .line 13
    .line 14
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 15
    .line 16
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->g1:Landroid/widget/TextView;

    .line 17
    .line 18
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->h1:Landroid/widget/ImageView;

    .line 19
    .line 20
    iget-object v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->d1:Landroid/widget/TextView;

    .line 21
    .line 22
    iget-object v6, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->f1:Landroid/widget/TextView;

    .line 23
    .line 24
    iget-object v7, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->e1:Landroid/widget/TextView;

    .line 25
    .line 26
    invoke-static/range {v2 .. v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->i(Lw3/k0;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->J0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :catchall_0
    move-exception v0

    .line 34
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 35
    .line 36
    .line 37
    :goto_0
    return-void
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

.method public final L0()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_3

    .line 6
    .line 7
    :cond_0
    iget v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->q1:I

    .line 8
    .line 9
    iget v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->x1:I

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {p0, v2, v0, v3, v1}, LD3/d;->x0(ILandroid/view/View;ZI)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    if-eqz v1, :cond_1

    .line 19
    .line 20
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->q1:I

    .line 21
    .line 22
    invoke-virtual {p0, v2, v1, v3, v4}, LD3/d;->x0(ILandroid/view/View;ZI)F

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 30
    .line 31
    sget-boolean v4, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 32
    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v4, :cond_2

    .line 35
    .line 36
    if-nez v1, :cond_2

    .line 37
    .line 38
    invoke-static {v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->f(Landroid/content/Context;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_2

    .line 43
    .line 44
    const/4 v2, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    const/4 v2, 0x0

    .line 47
    :goto_0
    if-eqz v1, :cond_3

    .line 48
    .line 49
    goto :goto_2

    .line 50
    :cond_3
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    const/16 v4, 0xb

    .line 55
    .line 56
    invoke-virtual {v3, v4}, Ljava/util/Calendar;->get(I)I

    .line 57
    .line 58
    .line 59
    move-result v3

    .line 60
    const/4 v4, 0x6

    .line 61
    if-le v3, v4, :cond_5

    .line 62
    .line 63
    const/16 v4, 0x12

    .line 64
    .line 65
    if-lt v3, v4, :cond_4

    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_4
    const v3, 0x7f0801fd

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_5
    :goto_1
    const v3, 0x7f0801f9

    .line 73
    .line 74
    .line 75
    :goto_2
    if-eqz v1, :cond_6

    .line 76
    .line 77
    const/4 v0, 0x0

    .line 78
    :cond_6
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->u1:Z

    .line 79
    .line 80
    if-eqz v4, :cond_7

    .line 81
    .line 82
    iget v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->t1:I

    .line 83
    .line 84
    if-ne v4, v3, :cond_7

    .line 85
    .line 86
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->v1:Z

    .line 87
    .line 88
    if-ne v4, v1, :cond_7

    .line 89
    .line 90
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->w1:Z

    .line 91
    .line 92
    if-eq v4, v2, :cond_8

    .line 93
    .line 94
    :cond_7
    iput-boolean v5, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->u1:Z

    .line 95
    .line 96
    iput v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->t1:I

    .line 97
    .line 98
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->v1:Z

    .line 99
    .line 100
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->w1:Z

    .line 101
    .line 102
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 103
    .line 104
    invoke-static {v4, v1, v2, v3, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->b(Landroid/view/View;ZZIF)V

    .line 105
    .line 106
    .line 107
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 108
    .line 109
    if-eqz v4, :cond_8

    .line 110
    .line 111
    invoke-static {v4, v1, v2, v3, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->b(Landroid/view/View;ZZIF)V

    .line 112
    .line 113
    .line 114
    :cond_8
    :goto_3
    return-void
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
.end method

.method public final S(II)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->getGlassLeft()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    sub-int/2addr p1, v0

    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->getGlassTop()F

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    sub-int/2addr p2, v0

    .line 19
    invoke-super {p0, p1, p2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S(II)V

    .line 20
    .line 21
    .line 22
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

.method public e(Lcom/anagh/weather/model/openweathermodel/HourlyResponse;)V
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

.method public final f(Ljava/lang/String;Lcom/anagh/weather/model/openweathermodel/CurrentResponse;Ljava/lang/Throwable;)V
    .locals 7

    .line 1
    :try_start_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    move-object v2, p0

    .line 6
    goto :goto_2

    .line 7
    :cond_0
    new-instance v1, Lcom/anagh/openliquid/internal/z;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 8
    .line 9
    const/4 v6, 0x3

    .line 10
    move-object v2, p0

    .line 11
    move-object v5, p1

    .line 12
    move-object v3, p2

    .line 13
    move-object v4, p3

    .line 14
    :try_start_1
    invoke-direct/range {v1 .. v6}, Lcom/anagh/openliquid/internal/z;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :catchall_0
    move-exception v0

    .line 22
    :goto_0
    move-object p1, v0

    .line 23
    goto :goto_1

    .line 24
    :catchall_1
    move-exception v0

    .line 25
    move-object v2, p0

    .line 26
    goto :goto_0

    .line 27
    :goto_1
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    :goto_2
    return-void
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

.method public getGlassHeight()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    invoke-super {p0}, LD3/d;->getGlassHeight()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    move-object v0, v1

    .line 18
    :cond_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-lez v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    return v0

    .line 31
    :cond_1
    return v2
    .line 32
    .line 33
.end method

.method public getGlassLeft()F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    move-object v0, v1

    .line 14
    :cond_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getLeft()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    int-to-float v0, v0

    .line 21
    return v0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return v0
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

.method public getGlassTop()F
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    move-object v0, v1

    .line 14
    :cond_0
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->getTop()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    int-to-float v0, v0

    .line 21
    return v0

    .line 22
    :cond_1
    const/4 v0, 0x0

    .line 23
    return v0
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

.method public getGlassWidth()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 4
    .line 5
    invoke-super {p0}, LD3/d;->getGlassWidth()I

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_0

    .line 16
    .line 17
    move-object v0, v1

    .line 18
    :cond_0
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-lez v1, :cond_1

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    return v0

    .line 31
    :cond_1
    return v2
    .line 32
    .line 33
.end method

.method public getOpenWeather()V
    .locals 3

    .line 1
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {v0}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_2

    .line 15
    .line 16
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/anagh/weather/network/n;->v(Landroid/content/Context;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    sget-object v0, Lcom/anagh/weather/network/d;->l:Lcom/anagh/weather/network/d;

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    sget-object v0, Lcom/anagh/weather/network/d;->k:Lcom/anagh/weather/network/d;

    .line 28
    .line 29
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->n1:Lcom/anagh/weather/network/OpenWeather;

    .line 30
    .line 31
    invoke-virtual {v1, v0}, Lcom/anagh/weather/network/OpenWeather;->setUnit(Lcom/anagh/weather/network/d;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    invoke-virtual {v1, v0, v2, p0}, Lcom/anagh/weather/network/OpenWeather;->requestWeather(Landroid/content/Context;ZLcom/anagh/weather/network/o;)V

    .line 38
    .line 39
    .line 40
    :cond_2
    :goto_1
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

.method public final h(Lcom/anagh/weather/model/openweathermodel/DailyResponse;)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v0, LB3/t;

    .line 7
    .line 8
    const/16 v1, 0x8

    .line 9
    .line 10
    invoke-direct {v0, v1, p0, p1}, LB3/t;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0, v0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    .line 14
    .line 15
    .line 16
    return-void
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

.method public final j0(Z)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    if-nez p1, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_2

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_1
    iget-object p1, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    iget-object v1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 24
    .line 25
    iget-object v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 26
    .line 27
    const/4 v3, 0x2

    .line 28
    new-array v3, v3, [Landroid/view/View;

    .line 29
    .line 30
    aput-object v1, v3, v0

    .line 31
    .line 32
    const/4 v1, 0x1

    .line 33
    aput-object v2, v3, v1

    .line 34
    .line 35
    invoke-static {p0, p1, v0, v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k(Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;Lcom/anagh/openliquid/internal/Launcher;Z[Landroid/view/View;)Z

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->L0()V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->I0()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 45
    .line 46
    .line 47
    move-result p1

    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 51
    .line 52
    .line 53
    :cond_2
    :goto_0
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

.method public final onAttachedToWindow()V
    .locals 7

    .line 1
    invoke-super {p0}, LD3/d;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 6
    .line 7
    invoke-virtual {p0}, LD3/d;->F0()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 11
    .line 12
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    iget-object v3, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 17
    .line 18
    iget-object v4, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 19
    .line 20
    const/4 v5, 0x2

    .line 21
    new-array v5, v5, [Landroid/view/View;

    .line 22
    .line 23
    const/4 v6, 0x0

    .line 24
    aput-object v3, v5, v6

    .line 25
    .line 26
    aput-object v4, v5, v0

    .line 27
    .line 28
    invoke-static {p0, v1, v2, v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k(Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;Lcom/anagh/openliquid/internal/Launcher;Z[Landroid/view/View;)Z

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-nez v0, :cond_1

    .line 36
    .line 37
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 38
    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    invoke-virtual {v0, p0}, Lw3/k0;->k(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->n1:Lcom/anagh/weather/network/OpenWeather;

    .line 45
    .line 46
    invoke-virtual {v0, p0}, Lcom/anagh/weather/network/OpenWeather;->registerListener(Lcom/anagh/weather/network/o;)V

    .line 47
    .line 48
    .line 49
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->L0()V

    .line 50
    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->I0()V

    .line 53
    .line 54
    .line 55
    return-void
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
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    const v0, 0x7f0a00d1

    .line 9
    .line 10
    .line 11
    if-ne p1, v0, :cond_2

    .line 12
    .line 13
    iget-object p1, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {p1}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    :goto_0
    if-nez p1, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 27
    .line 28
    instance-of v1, v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 29
    .line 30
    if-eqz v1, :cond_1

    .line 31
    .line 32
    move-object p1, v0

    .line 33
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 34
    .line 35
    :cond_1
    if-eqz p1, :cond_5

    .line 36
    .line 37
    invoke-static {p1}, Lw3/j0;->C(Landroid/app/Activity;)V

    .line 38
    .line 39
    .line 40
    return-void

    .line 41
    :cond_2
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    if-eqz p1, :cond_3

    .line 46
    .line 47
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->r1:Landroid/view/View$OnClickListener;

    .line 48
    .line 49
    if-eqz p1, :cond_5

    .line 50
    .line 51
    if-eq p1, p0, :cond_5

    .line 52
    .line 53
    invoke-interface {p1, p0}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    return-void

    .line 57
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 58
    .line 59
    .line 60
    move-result-object p1

    .line 61
    invoke-static {p1}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    if-eqz p1, :cond_5

    .line 66
    .line 67
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 68
    .line 69
    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_5

    .line 72
    .line 73
    new-instance p1, Landroid/content/Intent;

    .line 74
    .line 75
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 76
    .line 77
    const-class v1, Lcom/anagh/weather/WeatherActivity;

    .line 78
    .line 79
    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 80
    .line 81
    .line 82
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->l1:Z

    .line 83
    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    const-string v0, "have_history"

    .line 87
    .line 88
    const/4 v1, 0x1

    .line 89
    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 90
    .line 91
    .line 92
    :cond_4
    const/high16 v0, 0x10000000

    .line 93
    .line 94
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 95
    .line 96
    .line 97
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 98
    .line 99
    invoke-virtual {v0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 100
    .line 101
    .line 102
    :cond_5
    return-void
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->m1:Lw3/k0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0, p0}, Lw3/k0;->l(Landroid/content/SharedPreferences$OnSharedPreferenceChangeListener;)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->n1:Lcom/anagh/weather/network/OpenWeather;

    .line 12
    .line 13
    invoke-virtual {v0, p0}, Lcom/anagh/weather/network/OpenWeather;->unregisterListener(Lcom/anagh/weather/network/o;)V

    .line 14
    .line 15
    .line 16
    invoke-super {p0}, LD3/d;->onDetachedFromWindow()V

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
.end method

.method public final onLayout(ZIIII)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-super/range {p0 .. p5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onLayout(ZIIII)V

    .line 3
    .line 4
    .line 5
    move-object p1, p0

    .line 6
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 7
    .line 8
    .line 9
    move-result p2

    .line 10
    if-nez p2, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    if-nez p2, :cond_1

    .line 23
    .line 24
    :cond_0
    iget-object p2, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 25
    .line 26
    invoke-static {p2}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->f(Landroid/content/Context;)Z

    .line 27
    .line 28
    .line 29
    move-result p2

    .line 30
    if-eqz p2, :cond_1

    .line 31
    .line 32
    iget-object p2, p1, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 33
    .line 34
    iget-object p3, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 35
    .line 36
    iget-object p4, p1, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 37
    .line 38
    const/4 p5, 0x2

    .line 39
    new-array p5, p5, [Landroid/view/View;

    .line 40
    .line 41
    aput-object p3, p5, v0

    .line 42
    .line 43
    const/4 p3, 0x1

    .line 44
    aput-object p4, p5, p3

    .line 45
    .line 46
    invoke-static {p0, p2, v0, p5}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k(Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;Lcom/anagh/openliquid/internal/Launcher;Z[Landroid/view/View;)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-eqz p2, :cond_1

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->L0()V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 56
    .line 57
    .line 58
    :cond_1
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

.method public final onMeasure(II)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->x1:I

    .line 2
    .line 3
    invoke-virtual {p0, v0, p1, p2}, LD3/d;->s0(III)V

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

.method public final onSharedPreferenceChanged(Landroid/content/SharedPreferences;Ljava/lang/String;)V
    .locals 7

    .line 1
    const-string v0, "preference_liquid_glass"

    .line 2
    .line 3
    const-string v1, "preference_weather_widget_liquid_glass"

    .line 4
    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x0

    .line 8
    if-eqz p2, :cond_6

    .line 9
    .line 10
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    if-eqz v5, :cond_0

    .line 15
    .line 16
    goto/16 :goto_1

    .line 17
    .line 18
    :cond_0
    const/4 v5, -0x1

    .line 19
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 20
    .line 21
    .line 22
    move-result v6

    .line 23
    sparse-switch v6, :sswitch_data_0

    .line 24
    .line 25
    .line 26
    goto :goto_0

    .line 27
    :sswitch_0
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 v5, 0x3

    .line 35
    goto :goto_0

    .line 36
    :sswitch_1
    const-string v6, "preference_auto_refresh"

    .line 37
    .line 38
    invoke-virtual {p2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result p2

    .line 42
    if-nez p2, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    const/4 v5, 0x2

    .line 46
    goto :goto_0

    .line 47
    :sswitch_2
    invoke-virtual {p2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    if-nez p2, :cond_3

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const/4 v5, 0x1

    .line 55
    goto :goto_0

    .line 56
    :sswitch_3
    const-string v6, "preference_unit"

    .line 57
    .line 58
    invoke-virtual {p2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-nez p2, :cond_4

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_4
    const/4 v5, 0x0

    .line 66
    :goto_0
    packed-switch v5, :pswitch_data_0

    .line 67
    .line 68
    .line 69
    goto :goto_1

    .line 70
    :pswitch_0
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    invoke-static {p2}, Lcom/bumptech/glide/e;->L(Landroid/content/Context;)Z

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    invoke-interface {p1, v0, p2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 79
    .line 80
    .line 81
    move-result p1

    .line 82
    sput-boolean p1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 83
    .line 84
    if-nez p1, :cond_5

    .line 85
    .line 86
    invoke-static {v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->j(Z)V

    .line 87
    .line 88
    .line 89
    :cond_5
    iget-object p1, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 90
    .line 91
    iget-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 92
    .line 93
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 94
    .line 95
    new-array v1, v2, [Landroid/view/View;

    .line 96
    .line 97
    aput-object p2, v1, v4

    .line 98
    .line 99
    aput-object v0, v1, v3

    .line 100
    .line 101
    invoke-static {p0, p1, v4, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k(Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;Lcom/anagh/openliquid/internal/Launcher;Z[Landroid/view/View;)Z

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->L0()V

    .line 105
    .line 106
    .line 107
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 108
    .line 109
    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_6

    .line 112
    .line 113
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 114
    .line 115
    .line 116
    return-void

    .line 117
    :pswitch_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 118
    .line 119
    invoke-static {p1}, Lcom/anagh/weather/network/n;->p(Landroid/content/Context;)J

    .line 120
    .line 121
    .line 122
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 123
    .line 124
    if-eqz p1, :cond_6

    .line 125
    .line 126
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->getOpenWeather()V

    .line 127
    .line 128
    .line 129
    return-void

    .line 130
    :pswitch_2
    invoke-interface {p1, v1, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 131
    .line 132
    .line 133
    move-result p1

    .line 134
    invoke-static {p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->j(Z)V

    .line 135
    .line 136
    .line 137
    iget-object p1, p0, LD3/d;->P0:Lcom/anagh/openliquid/internal/Launcher;

    .line 138
    .line 139
    iget-object p2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->i1:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 140
    .line 141
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 142
    .line 143
    new-array v1, v2, [Landroid/view/View;

    .line 144
    .line 145
    aput-object p2, v1, v4

    .line 146
    .line 147
    aput-object v0, v1, v3

    .line 148
    .line 149
    invoke-static {p0, p1, v4, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k(Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;Lcom/anagh/openliquid/internal/Launcher;Z[Landroid/view/View;)Z

    .line 150
    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->L0()V

    .line 153
    .line 154
    .line 155
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-eqz p1, :cond_6

    .line 160
    .line 161
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 162
    .line 163
    .line 164
    return-void

    .line 165
    :pswitch_3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 166
    .line 167
    invoke-static {p1}, Lcom/anagh/weather/network/n;->v(Landroid/content/Context;)Z

    .line 168
    .line 169
    .line 170
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 171
    .line 172
    if-eqz p1, :cond_6

    .line 173
    .line 174
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->getOpenWeather()V

    .line 175
    .line 176
    .line 177
    :cond_6
    :goto_1
    return-void

    .line 178
    nop

    .line 179
    :sswitch_data_0
    .sparse-switch
        -0x21405998 -> :sswitch_3
        0x8b1caa5 -> :sswitch_2
        0x2afaa12f -> :sswitch_1
        0x41a55f9d -> :sswitch_0
    .end sparse-switch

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
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public final onWindowVisibilityChanged(I)V
    .locals 4

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onWindowVisibilityChanged(I)V

    .line 2
    .line 3
    .line 4
    if-nez p1, :cond_2

    .line 5
    .line 6
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->p1:Z

    .line 7
    .line 8
    if-eqz p1, :cond_2

    .line 9
    .line 10
    invoke-virtual {p0}, LD3/d;->q0()Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    if-nez p1, :cond_2

    .line 15
    .line 16
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 17
    .line 18
    invoke-static {p1}, Lcom/anagh/weather/network/n;->f(Landroid/content/Context;)J

    .line 19
    .line 20
    .line 21
    move-result-wide v0

    .line 22
    iget-wide v2, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->o1:J

    .line 23
    .line 24
    cmp-long p1, v0, v2

    .line 25
    .line 26
    if-eqz p1, :cond_0

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->K0()V

    .line 29
    .line 30
    .line 31
    :cond_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->b1:Landroid/content/Context;

    .line 32
    .line 33
    invoke-static {p1}, Lw3/j0;->y(Landroid/content/Context;)Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 38
    .line 39
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 40
    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-nez p1, :cond_1

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->I0()V

    .line 50
    .line 51
    .line 52
    return-void

    .line 53
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->getOpenWeather()V

    .line 54
    .line 55
    .line 56
    :cond_2
    return-void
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

.method public setOnClickListener(Landroid/view/View$OnClickListener;)V
    .locals 0

    .line 1
    if-eq p1, p0, :cond_0

    .line 2
    .line 3
    iput-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->r1:Landroid/view/View$OnClickListener;

    .line 4
    .line 5
    :cond_0
    invoke-super {p0, p0}, Landroid/widget/FrameLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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

.method public setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    new-instance v0, Lcom/anagh/openliquid/internal/leftpage/widgets/a;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p0, p1, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/a;-><init>(LD3/d;Landroid/view/View$OnLongClickListener;I)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    :goto_0
    iput-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->s1:Lcom/anagh/openliquid/internal/leftpage/widgets/a;

    .line 15
    .line 16
    iget-object p1, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->k1:Landroid/widget/LinearLayout;

    .line 17
    .line 18
    if-eqz p1, :cond_1

    .line 19
    .line 20
    const v0, 0x7f0a00d1

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    if-eqz p1, :cond_1

    .line 28
    .line 29
    iget-object v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/BaseWeatherWidget;->s1:Lcom/anagh/openliquid/internal/leftpage/widgets/a;

    .line 30
    .line 31
    invoke-virtual {p1, v0}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
