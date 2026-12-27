.class public abstract Lw3/M;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final A:Ljava/lang/Object;

.field public static final B:Ljava/util/WeakHashMap;

.field public static final C:Ljava/lang/ThreadLocal;

.field public static final D:Landroid/util/LruCache;

.field public static final E:LJ4/b;

.field public static final F:LJ4/b;

.field public static final G:LJ4/b;

.field public static final H:Landroid/util/LruCache;

.field public static final I:Ljava/lang/Object;

.field public static final J:Ljava/util/WeakHashMap;

.field public static final K:Landroid/graphics/Paint;

.field public static final L:Ljava/lang/Object;

.field public static final M:Ljava/util/WeakHashMap;

.field public static final N:Ljava/lang/Object;

.field public static final O:Ljava/util/WeakHashMap;

.field public static final P:[I

.field public static final Q:[F

.field public static final R:Landroid/util/LruCache;

.field public static volatile S:I

.field public static volatile T:F

.field public static volatile U:F

.field public static volatile V:F

.field public static volatile W:I

.field public static volatile X:Landroid/graphics/ColorMatrixColorFilter;

.field public static volatile Y:I

.field public static volatile Z:Landroid/graphics/PorterDuffColorFilter;

.field public static final a:Ljava/util/HashSet;

.field public static volatile a0:I

.field public static final b:Ljava/util/HashSet;

.field public static volatile b0:I

.field public static final c:F

.field public static volatile c0:I

.field public static final d:F

.field public static volatile d0:I

.field public static final e:F

.field public static volatile e0:I

.field public static final f:F

.field public static volatile f0:I

.field public static final g:F

.field public static final g0:LJ4/b;

.field public static final h:F

.field public static final h0:Landroid/os/Handler;

.field public static final i:F

.field public static final i0:Ljava/util/concurrent/ExecutorService;

.field public static final j:F

.field public static final j0:Ljava/lang/Object;

.field public static final k:F

.field public static k0:I

.field public static final l:F

.field public static l0:Z

.field public static final m:F

.field public static m0:Landroid/graphics/ColorMatrixColorFilter;

.field public static volatile n:Z

.field public static n0:Landroid/graphics/ColorMatrixColorFilter;

.field public static volatile o:I

.field public static o0:Landroid/graphics/ColorMatrixColorFilter;

.field public static volatile p:Z

.field public static p0:Landroid/graphics/ColorMatrixColorFilter;

.field public static volatile q:Z

.field public static final q0:Ljava/lang/Object;

.field public static volatile r:I

.field public static r0:I

.field public static final s:LJ4/b;

.field public static s0:Landroid/graphics/PorterDuffColorFilter;

.field public static final t:LJ4/b;

.field public static final t0:LJ4/b;

.field public static volatile u:I

.field public static volatile v:I

.field public static volatile w:I

.field public static volatile x:I

.field public static final y:Ljava/lang/Object;

.field public static final z:Ljava/util/WeakHashMap;


# direct methods
.method static constructor <clinit>()V
    .locals 56

    .line 1
    const/16 v0, 0x8

    .line 2
    .line 3
    const/16 v1, 0x9

    .line 4
    .line 5
    new-instance v2, Ljava/util/HashSet;

    .line 6
    .line 7
    const-string v52, "com.android.deskclock"

    .line 8
    .line 9
    const-string v53, "com.samsung.android.calendar"

    .line 10
    .line 11
    const-string v3, "com.android.settings"

    .line 12
    .line 13
    const-string v4, "com.samsung.android.settings"

    .line 14
    .line 15
    const-string v5, "com.sec.android.app.camera"

    .line 16
    .line 17
    const-string v6, "com.android.camera"

    .line 18
    .line 19
    const-string v7, "com.android.camera2"

    .line 20
    .line 21
    const-string v8, "com.google.android.GoogleCamera"

    .line 22
    .line 23
    const-string v9, "com.google.android.camera"

    .line 24
    .line 25
    const-string v10, "com.miui.camera"

    .line 26
    .line 27
    const-string v11, "com.oppo.camera"

    .line 28
    .line 29
    const-string v12, "com.oplus.camera"

    .line 30
    .line 31
    const-string v13, "com.oneplus.camera"

    .line 32
    .line 33
    const-string v14, "com.huawei.camera"

    .line 34
    .line 35
    const-string v15, "com.hihonor.camera"

    .line 36
    .line 37
    const-string v16, "com.android.hwcamera"

    .line 38
    .line 39
    const-string v17, "com.vivo.camera"

    .line 40
    .line 41
    const-string v18, "com.android.bbkcamera"

    .line 42
    .line 43
    const-string v19, "com.motorola.camera"

    .line 44
    .line 45
    const-string v20, "com.motorola.camera2"

    .line 46
    .line 47
    const-string v21, "com.motorola.camera3"

    .line 48
    .line 49
    const-string v22, "com.motorola.cameraone"

    .line 50
    .line 51
    const-string v23, "com.sonyericsson.android.camera"

    .line 52
    .line 53
    const-string v24, "com.lge.camera"

    .line 54
    .line 55
    const-string v25, "com.android.lgecamera"

    .line 56
    .line 57
    const-string v26, "com.asus.camera"

    .line 58
    .line 59
    const-string v27, "com.htc.camera"

    .line 60
    .line 61
    const-string v28, "com.mediatek.camera"

    .line 62
    .line 63
    const-string v29, "com.meizu.media.camera"

    .line 64
    .line 65
    const-string v30, "com.tcl.mid.android.camera"

    .line 66
    .line 67
    const-string v31, "com.jrdcom.camera"

    .line 68
    .line 69
    const-string v32, "com.sec.android.daemonapp"

    .line 70
    .line 71
    const-string v33, "com.google.android.apps.weather"

    .line 72
    .line 73
    const-string v34, "com.miui.weather2"

    .line 74
    .line 75
    const-string v35, "com.coloros.weather2"

    .line 76
    .line 77
    const-string v36, "com.oppo.weather"

    .line 78
    .line 79
    const-string v37, "com.huawei.android.totemweather"

    .line 80
    .line 81
    const-string v38, "com.vivo.weather"

    .line 82
    .line 83
    const-string v39, "com.oneplus.weather"

    .line 84
    .line 85
    const-string v40, "com.android.contacts"

    .line 86
    .line 87
    const-string v41, "com.google.android.contacts"

    .line 88
    .line 89
    const-string v42, "com.samsung.android.app.contacts"

    .line 90
    .line 91
    const-string v43, "com.android.calculator2"

    .line 92
    .line 93
    const-string v44, "com.google.android.calculator"

    .line 94
    .line 95
    const-string v45, "com.sec.android.app.popupcalculator"

    .line 96
    .line 97
    const-string v46, "com.sec.android.app.calculator"

    .line 98
    .line 99
    const-string v47, "com.samsung.android.app.notes"

    .line 100
    .line 101
    const-string v48, "com.samsung.android.email.provider"

    .line 102
    .line 103
    const-string v49, "com.android.email"

    .line 104
    .line 105
    const-string v50, "com.sec.android.app.clockpackage"

    .line 106
    .line 107
    const-string v51, "com.google.android.deskclock"

    .line 108
    .line 109
    const-string v54, "com.google.android.calendar"

    .line 110
    .line 111
    const-string v55, "com.android.calendar"

    .line 112
    .line 113
    filled-new-array/range {v3 .. v55}, [Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object v3

    .line 117
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 122
    .line 123
    .line 124
    sput-object v2, Lw3/M;->a:Ljava/util/HashSet;

    .line 125
    .line 126
    new-instance v2, Ljava/util/HashSet;

    .line 127
    .line 128
    const-string v6, "com.sec.android.app.camera.Camera"

    .line 129
    .line 130
    const-string v7, "com.android.camera.Camera"

    .line 131
    .line 132
    const-string v3, "com.anagh.weather.WeatherActivity"

    .line 133
    .line 134
    const-string v4, "com.android.settings.Settings"

    .line 135
    .line 136
    const-string v5, "com.android.settings.MiuiSettings"

    .line 137
    .line 138
    const-string v8, "com.android.camera.CameraActivity"

    .line 139
    .line 140
    const-string v9, "com.android.camera.CameraLauncher"

    .line 141
    .line 142
    filled-new-array/range {v3 .. v9}, [Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v3

    .line 146
    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v3

    .line 150
    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    .line 151
    .line 152
    .line 153
    sput-object v2, Lw3/M;->b:Ljava/util/HashSet;

    .line 154
    .line 155
    const v2, 0x3d4ccccd    # 0.05f

    .line 156
    .line 157
    .line 158
    sput v2, Lw3/M;->c:F

    .line 159
    .line 160
    const v2, 0x3d75c28f    # 0.06f

    .line 161
    .line 162
    .line 163
    sput v2, Lw3/M;->d:F

    .line 164
    .line 165
    const v2, 0x3f733333    # 0.95f

    .line 166
    .line 167
    .line 168
    sput v2, Lw3/M;->e:F

    .line 169
    .line 170
    const/high16 v2, 0x3f800000    # 1.0f

    .line 171
    .line 172
    sput v2, Lw3/M;->f:F

    .line 173
    .line 174
    const v3, 0x3f3851ec    # 0.72f

    .line 175
    .line 176
    .line 177
    sput v3, Lw3/M;->g:F

    .line 178
    .line 179
    sput v2, Lw3/M;->h:F

    .line 180
    .line 181
    const/high16 v2, 0x41800000    # 16.0f

    .line 182
    .line 183
    sput v2, Lw3/M;->i:F

    .line 184
    .line 185
    const v2, 0x3e4ccccd    # 0.2f

    .line 186
    .line 187
    .line 188
    sput v2, Lw3/M;->j:F

    .line 189
    .line 190
    const v2, 0x3ff33333    # 1.9f

    .line 191
    .line 192
    .line 193
    sput v2, Lw3/M;->k:F

    .line 194
    .line 195
    const v2, 0x3fd70a3d    # 1.68f

    .line 196
    .line 197
    .line 198
    sput v2, Lw3/M;->l:F

    .line 199
    .line 200
    const v2, 0x3ec28f5c    # 0.38f

    .line 201
    .line 202
    .line 203
    sput v2, Lw3/M;->m:F

    .line 204
    .line 205
    const/4 v2, 0x0

    .line 206
    sput-boolean v2, Lw3/M;->n:Z

    .line 207
    .line 208
    const/4 v3, 0x1

    .line 209
    sput v3, Lw3/M;->o:I

    .line 210
    .line 211
    sput-boolean v2, Lw3/M;->p:Z

    .line 212
    .line 213
    sput-boolean v2, Lw3/M;->q:Z

    .line 214
    .line 215
    const v4, -0xa05718

    .line 216
    .line 217
    .line 218
    sput v4, Lw3/M;->r:I

    .line 219
    .line 220
    new-instance v5, LJ4/b;

    .line 221
    .line 222
    const/16 v6, 0x13

    .line 223
    .line 224
    invoke-direct {v5, v6}, LJ4/b;-><init>(I)V

    .line 225
    .line 226
    .line 227
    sput-object v5, Lw3/M;->s:LJ4/b;

    .line 228
    .line 229
    new-instance v5, LJ4/b;

    .line 230
    .line 231
    const/16 v6, 0x14

    .line 232
    .line 233
    invoke-direct {v5, v6}, LJ4/b;-><init>(I)V

    .line 234
    .line 235
    .line 236
    sput-object v5, Lw3/M;->t:LJ4/b;

    .line 237
    .line 238
    invoke-static {v4}, Lw3/M;->H(I)I

    .line 239
    .line 240
    .line 241
    move-result v4

    .line 242
    sput v4, Lw3/M;->u:I

    .line 243
    .line 244
    const/16 v4, 0x94

    .line 245
    .line 246
    sput v4, Lw3/M;->v:I

    .line 247
    .line 248
    const/16 v4, 0x58

    .line 249
    .line 250
    sput v4, Lw3/M;->w:I

    .line 251
    .line 252
    sput v3, Lw3/M;->x:I

    .line 253
    .line 254
    new-instance v3, Ljava/lang/Object;

    .line 255
    .line 256
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 257
    .line 258
    .line 259
    sput-object v3, Lw3/M;->y:Ljava/lang/Object;

    .line 260
    .line 261
    new-instance v3, Ljava/util/WeakHashMap;

    .line 262
    .line 263
    invoke-direct {v3}, Ljava/util/WeakHashMap;-><init>()V

    .line 264
    .line 265
    .line 266
    sput-object v3, Lw3/M;->z:Ljava/util/WeakHashMap;

    .line 267
    .line 268
    new-instance v3, Ljava/lang/Object;

    .line 269
    .line 270
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 271
    .line 272
    .line 273
    sput-object v3, Lw3/M;->A:Ljava/lang/Object;

    .line 274
    .line 275
    new-instance v3, Ljava/util/WeakHashMap;

    .line 276
    .line 277
    invoke-direct {v3}, Ljava/util/WeakHashMap;-><init>()V

    .line 278
    .line 279
    .line 280
    sput-object v3, Lw3/M;->B:Ljava/util/WeakHashMap;

    .line 281
    .line 282
    new-instance v3, Ljava/lang/ThreadLocal;

    .line 283
    .line 284
    invoke-direct {v3}, Ljava/lang/ThreadLocal;-><init>()V

    .line 285
    .line 286
    .line 287
    sput-object v3, Lw3/M;->C:Ljava/lang/ThreadLocal;

    .line 288
    .line 289
    new-instance v3, Landroid/util/LruCache;

    .line 290
    .line 291
    const/4 v4, 0x4

    .line 292
    invoke-direct {v3, v4}, Landroid/util/LruCache;-><init>(I)V

    .line 293
    .line 294
    .line 295
    sput-object v3, Lw3/M;->D:Landroid/util/LruCache;

    .line 296
    .line 297
    new-instance v3, LJ4/b;

    .line 298
    .line 299
    const/16 v5, 0x15

    .line 300
    .line 301
    invoke-direct {v3, v5}, LJ4/b;-><init>(I)V

    .line 302
    .line 303
    .line 304
    sput-object v3, Lw3/M;->E:LJ4/b;

    .line 305
    .line 306
    new-instance v3, LJ4/b;

    .line 307
    .line 308
    const/16 v5, 0x16

    .line 309
    .line 310
    invoke-direct {v3, v5}, LJ4/b;-><init>(I)V

    .line 311
    .line 312
    .line 313
    sput-object v3, Lw3/M;->F:LJ4/b;

    .line 314
    .line 315
    new-instance v3, LJ4/b;

    .line 316
    .line 317
    const/16 v5, 0x17

    .line 318
    .line 319
    invoke-direct {v3, v5}, LJ4/b;-><init>(I)V

    .line 320
    .line 321
    .line 322
    sput-object v3, Lw3/M;->G:LJ4/b;

    .line 323
    .line 324
    new-instance v3, Landroid/util/LruCache;

    .line 325
    .line 326
    invoke-direct {v3, v4}, Landroid/util/LruCache;-><init>(I)V

    .line 327
    .line 328
    .line 329
    sput-object v3, Lw3/M;->H:Landroid/util/LruCache;

    .line 330
    .line 331
    new-instance v3, Ljava/lang/Object;

    .line 332
    .line 333
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 334
    .line 335
    .line 336
    sput-object v3, Lw3/M;->I:Ljava/lang/Object;

    .line 337
    .line 338
    new-instance v3, Ljava/util/WeakHashMap;

    .line 339
    .line 340
    invoke-direct {v3}, Ljava/util/WeakHashMap;-><init>()V

    .line 341
    .line 342
    .line 343
    sput-object v3, Lw3/M;->J:Ljava/util/WeakHashMap;

    .line 344
    .line 345
    new-instance v3, Landroid/graphics/Paint;

    .line 346
    .line 347
    const/4 v4, 0x3

    .line 348
    invoke-direct {v3, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 349
    .line 350
    .line 351
    new-instance v4, Landroid/graphics/PorterDuffXfermode;

    .line 352
    .line 353
    sget-object v5, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    .line 354
    .line 355
    invoke-direct {v4, v5}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 356
    .line 357
    .line 358
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 359
    .line 360
    .line 361
    sput-object v3, Lw3/M;->K:Landroid/graphics/Paint;

    .line 362
    .line 363
    new-instance v3, Ljava/lang/Object;

    .line 364
    .line 365
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 366
    .line 367
    .line 368
    sput-object v3, Lw3/M;->L:Ljava/lang/Object;

    .line 369
    .line 370
    new-instance v3, Ljava/util/WeakHashMap;

    .line 371
    .line 372
    invoke-direct {v3}, Ljava/util/WeakHashMap;-><init>()V

    .line 373
    .line 374
    .line 375
    sput-object v3, Lw3/M;->M:Ljava/util/WeakHashMap;

    .line 376
    .line 377
    new-instance v3, Ljava/lang/Object;

    .line 378
    .line 379
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 380
    .line 381
    .line 382
    sput-object v3, Lw3/M;->N:Ljava/lang/Object;

    .line 383
    .line 384
    new-instance v3, Ljava/util/WeakHashMap;

    .line 385
    .line 386
    invoke-direct {v3}, Ljava/util/WeakHashMap;-><init>()V

    .line 387
    .line 388
    .line 389
    sput-object v3, Lw3/M;->O:Ljava/util/WeakHashMap;

    .line 390
    .line 391
    new-array v3, v1, [I

    .line 392
    .line 393
    fill-array-data v3, :array_0

    .line 394
    .line 395
    .line 396
    sput-object v3, Lw3/M;->P:[I

    .line 397
    .line 398
    new-array v1, v1, [F

    .line 399
    .line 400
    fill-array-data v1, :array_1

    .line 401
    .line 402
    .line 403
    sput-object v1, Lw3/M;->Q:[F

    .line 404
    .line 405
    new-instance v1, Landroid/util/LruCache;

    .line 406
    .line 407
    invoke-direct {v1, v0}, Landroid/util/LruCache;-><init>(I)V

    .line 408
    .line 409
    .line 410
    sput-object v1, Lw3/M;->R:Landroid/util/LruCache;

    .line 411
    .line 412
    const v1, -0xe3e3e2

    .line 413
    .line 414
    .line 415
    sput v1, Lw3/M;->S:I

    .line 416
    .line 417
    const v1, 0x3ee66666    # 0.45f

    .line 418
    .line 419
    .line 420
    sput v1, Lw3/M;->T:F

    .line 421
    .line 422
    const v1, 0x4019999a    # 2.4f

    .line 423
    .line 424
    .line 425
    sput v1, Lw3/M;->U:F

    .line 426
    .line 427
    const/high16 v1, 0x40400000    # 3.0f

    .line 428
    .line 429
    sput v1, Lw3/M;->V:F

    .line 430
    .line 431
    const v1, -0xd0d09

    .line 432
    .line 433
    .line 434
    sput v1, Lw3/M;->W:I

    .line 435
    .line 436
    invoke-static {v1}, Lw3/M;->b(I)Landroid/graphics/ColorMatrixColorFilter;

    .line 437
    .line 438
    .line 439
    move-result-object v1

    .line 440
    sput-object v1, Lw3/M;->X:Landroid/graphics/ColorMatrixColorFilter;

    .line 441
    .line 442
    const/high16 v1, 0x38000000

    .line 443
    .line 444
    sput v1, Lw3/M;->Y:I

    .line 445
    .line 446
    new-instance v3, Landroid/graphics/PorterDuffColorFilter;

    .line 447
    .line 448
    sget-object v4, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 449
    .line 450
    invoke-direct {v3, v1, v4}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 451
    .line 452
    .line 453
    sput-object v3, Lw3/M;->Z:Landroid/graphics/PorterDuffColorFilter;

    .line 454
    .line 455
    const v1, 0x38141416

    .line 456
    .line 457
    .line 458
    sput v1, Lw3/M;->a0:I

    .line 459
    .line 460
    const v1, 0x26ffffff

    .line 461
    .line 462
    .line 463
    sput v1, Lw3/M;->b0:I

    .line 464
    .line 465
    const v1, 0x7affffff

    .line 466
    .line 467
    .line 468
    sput v1, Lw3/M;->c0:I

    .line 469
    .line 470
    const v1, 0x45d6dce6

    .line 471
    .line 472
    .line 473
    sput v1, Lw3/M;->d0:I

    .line 474
    .line 475
    const v1, 0x7a38383c

    .line 476
    .line 477
    .line 478
    sput v1, Lw3/M;->e0:I

    .line 479
    .line 480
    const v1, 0x5c141416

    .line 481
    .line 482
    .line 483
    sput v1, Lw3/M;->f0:I

    .line 484
    .line 485
    new-instance v1, LJ4/b;

    .line 486
    .line 487
    const/16 v3, 0x18

    .line 488
    .line 489
    invoke-direct {v1, v3}, LJ4/b;-><init>(I)V

    .line 490
    .line 491
    .line 492
    sput-object v1, Lw3/M;->g0:LJ4/b;

    .line 493
    .line 494
    new-instance v1, Landroid/os/Handler;

    .line 495
    .line 496
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    invoke-direct {v1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 501
    .line 502
    .line 503
    sput-object v1, Lw3/M;->h0:Landroid/os/Handler;

    .line 504
    .line 505
    new-instance v1, Lcom/anagh/openliquid/internal/appslibrary/b;

    .line 506
    .line 507
    invoke-direct {v1, v0}, Lcom/anagh/openliquid/internal/appslibrary/b;-><init>(I)V

    .line 508
    .line 509
    .line 510
    invoke-static {v1}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    .line 511
    .line 512
    .line 513
    move-result-object v0

    .line 514
    sput-object v0, Lw3/M;->i0:Ljava/util/concurrent/ExecutorService;

    .line 515
    .line 516
    new-instance v0, Ljava/lang/Object;

    .line 517
    .line 518
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 519
    .line 520
    .line 521
    sput-object v0, Lw3/M;->j0:Ljava/lang/Object;

    .line 522
    .line 523
    sput v2, Lw3/M;->k0:I

    .line 524
    .line 525
    sput-boolean v2, Lw3/M;->l0:Z

    .line 526
    .line 527
    new-instance v0, Ljava/lang/Object;

    .line 528
    .line 529
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 530
    .line 531
    .line 532
    sput-object v0, Lw3/M;->q0:Ljava/lang/Object;

    .line 533
    .line 534
    sput v2, Lw3/M;->r0:I

    .line 535
    .line 536
    const/4 v0, 0x0

    .line 537
    sput-object v0, Lw3/M;->s0:Landroid/graphics/PorterDuffColorFilter;

    .line 538
    .line 539
    new-instance v0, LJ4/b;

    .line 540
    .line 541
    const/16 v1, 0x19

    .line 542
    .line 543
    invoke-direct {v0, v1}, LJ4/b;-><init>(I)V

    .line 544
    .line 545
    .line 546
    sput-object v0, Lw3/M;->t0:LJ4/b;

    .line 547
    .line 548
    return-void

    .line 549
    :array_0
    .array-data 4
        0x24ffffff
        0x60ffffff
        -0x27000001
        0x55ffffff    # 3.518437E13f
        0x20ffffff
        0x55ffffff    # 3.518437E13f
        -0x33000001    # -1.3421772E8f
        0x55ffffff    # 3.518437E13f
        0x24ffffff
    .end array-data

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
    :array_1
    .array-data 4
        0x0
        0x3dcccccd    # 0.1f
        0x3e75c28f    # 0.24f
        0x3ecccccd    # 0.4f
        0x3f000000    # 0.5f
        0x3f19999a    # 0.6f
        0x3f428f5c    # 0.76f
        0x3f666666    # 0.9f
        0x3f800000    # 1.0f
    .end array-data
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
.end method

.method public static A(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 12

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_9

    .line 7
    .line 8
    if-eqz p0, :cond_9

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_5

    .line 17
    .line 18
    :cond_0
    invoke-static {p0}, Lw3/b;->l(Landroid/graphics/Bitmap;)Lw3/a;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-eqz v0, :cond_9

    .line 23
    .line 24
    invoke-virtual {v0}, Lw3/a;->a()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    goto/16 :goto_5

    .line 31
    .line 32
    :cond_1
    iget-object v3, v0, Lw3/a;->b:Landroid/graphics/Bitmap;

    .line 33
    .line 34
    if-eqz v3, :cond_9

    .line 35
    .line 36
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    goto/16 :goto_5

    .line 43
    .line 44
    :cond_2
    sget-object v2, Lw3/M;->I:Ljava/lang/Object;

    .line 45
    .line 46
    monitor-enter v2

    .line 47
    :try_start_0
    sget-object v0, Lw3/M;->J:Ljava/util/WeakHashMap;

    .line 48
    .line 49
    invoke-virtual {v0, p0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Landroid/graphics/Bitmap;

    .line 54
    .line 55
    if-eqz v0, :cond_3

    .line 56
    .line 57
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 58
    .line 59
    .line 60
    move-result v4

    .line 61
    if-nez v4, :cond_3

    .line 62
    .line 63
    monitor-exit v2

    .line 64
    return-object v0

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    move-object p0, v0

    .line 67
    goto/16 :goto_4

    .line 68
    .line 69
    :cond_3
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    .line 75
    .line 76
    .line 77
    move-result v10

    .line 78
    invoke-static {v6, v10}, Lw3/M;->z(II)Lw3/K;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-nez v0, :cond_4

    .line 83
    .line 84
    return-object v3

    .line 85
    :cond_4
    mul-int v2, v6, v10

    .line 86
    .line 87
    :try_start_1
    iget-object v11, v0, Lw3/K;->c:[B

    .line 88
    .line 89
    array-length v4, v11

    .line 90
    if-ne v4, v2, :cond_8

    .line 91
    .line 92
    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 93
    .line 94
    const/16 v5, 0x1a

    .line 95
    .line 96
    if-lt v4, v5, :cond_5

    .line 97
    .line 98
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 99
    .line 100
    .line 101
    move-result-object v4

    .line 102
    invoke-static {}, LD/l;->g()Landroid/graphics/Bitmap$Config;

    .line 103
    .line 104
    .line 105
    move-result-object v5

    .line 106
    if-eq v4, v5, :cond_8

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :catchall_1
    move-exception v0

    .line 110
    goto :goto_2

    .line 111
    :cond_5
    :goto_0
    invoke-static {v2}, Lw3/M;->M(I)[I

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    const/4 v8, 0x0

    .line 116
    const/4 v5, 0x0

    .line 117
    const/4 v7, 0x0

    .line 118
    move v9, v6

    .line 119
    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    .line 120
    .line 121
    .line 122
    const/4 v5, 0x0

    .line 123
    :goto_1
    if-ge v5, v2, :cond_8

    .line 124
    .line 125
    aget-byte v7, v11, v5

    .line 126
    .line 127
    and-int/lit16 v7, v7, 0xff

    .line 128
    .line 129
    const/16 v8, 0xf0

    .line 130
    .line 131
    if-ge v7, v8, :cond_7

    .line 132
    .line 133
    aget v7, v4, v5

    .line 134
    .line 135
    ushr-int/lit8 v7, v7, 0x18

    .line 136
    .line 137
    const/16 v8, 0x8

    .line 138
    .line 139
    if-le v7, v8, :cond_7

    .line 140
    .line 141
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 142
    .line 143
    invoke-static {v6, v10, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 144
    .line 145
    .line 146
    move-result-object v2

    .line 147
    new-instance v4, Landroid/graphics/Canvas;

    .line 148
    .line 149
    invoke-direct {v4, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 150
    .line 151
    .line 152
    sget-object v5, Lw3/M;->F:LJ4/b;

    .line 153
    .line 154
    invoke-virtual {v5}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v6

    .line 158
    check-cast v6, Landroid/graphics/Paint;

    .line 159
    .line 160
    if-nez v6, :cond_6

    .line 161
    .line 162
    new-instance v6, Landroid/graphics/Paint;

    .line 163
    .line 164
    const/4 v7, 0x3

    .line 165
    invoke-direct {v6, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v5, v6}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    :cond_6
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 172
    .line 173
    .line 174
    const/4 v5, 0x0

    .line 175
    invoke-virtual {v4, v3, v5, v5, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 176
    .line 177
    .line 178
    iget-object v0, v0, Lw3/K;->b:Landroid/graphics/Bitmap;

    .line 179
    .line 180
    sget-object v6, Lw3/M;->K:Landroid/graphics/Paint;

    .line 181
    .line 182
    invoke-virtual {v4, v0, v5, v5, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 183
    .line 184
    .line 185
    invoke-virtual {v4, v1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 186
    .line 187
    .line 188
    move-object v3, v2

    .line 189
    goto :goto_3

    .line 190
    :cond_7
    add-int/lit8 v5, v5, 0x1

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :goto_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 194
    .line 195
    .line 196
    :cond_8
    :goto_3
    sget-object v1, Lw3/M;->I:Ljava/lang/Object;

    .line 197
    .line 198
    monitor-enter v1

    .line 199
    :try_start_2
    sget-object v0, Lw3/M;->J:Ljava/util/WeakHashMap;

    .line 200
    .line 201
    invoke-virtual {v0, p0, v3}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    monitor-exit v1

    .line 205
    return-object v3

    .line 206
    :catchall_2
    move-exception v0

    .line 207
    move-object p0, v0

    .line 208
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 209
    throw p0

    .line 210
    :goto_4
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 211
    throw p0

    .line 212
    :cond_9
    :goto_5
    return-object v1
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

.method public static B(II)Landroid/graphics/ColorMatrixColorFilter;
    .locals 2

    .line 1
    sget-object v0, Lw3/M;->j0:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p1}, Lw3/M;->n(I)V

    .line 5
    .line 6
    .line 7
    sget v1, Lw3/M;->k0:I

    .line 8
    .line 9
    if-ne v1, p1, :cond_1

    .line 10
    .line 11
    sget-boolean v1, Lw3/M;->l0:Z

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    sget-object p0, Lw3/M;->m0:Landroid/graphics/ColorMatrixColorFilter;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    sget-object p0, Lw3/M;->n0:Landroid/graphics/ColorMatrixColorFilter;

    .line 23
    .line 24
    :goto_0
    monitor-exit v0

    .line 25
    return-object p0

    .line 26
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    if-nez p0, :cond_2

    .line 28
    .line 29
    invoke-static {p1}, Lw3/M;->e(I)Landroid/graphics/ColorMatrixColorFilter;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0

    .line 34
    :cond_2
    invoke-static {p1}, Lw3/M;->c(I)Landroid/graphics/ColorMatrixColorFilter;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    return-object p0

    .line 39
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 40
    throw p0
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

.method public static C(IZ)Landroid/graphics/ColorMatrixColorFilter;
    .locals 1

    .line 1
    sget v0, Lw3/M;->u:I

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    sget p0, Lw3/M;->u:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p0}, Lw3/M;->H(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    :goto_0
    invoke-static {p0, p1}, Lw3/M;->E(IZ)Landroid/graphics/ColorMatrixColorFilter;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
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

.method public static D(Landroid/graphics/Bitmap;)Landroid/graphics/ColorMatrixColorFilter;
    .locals 1

    .line 1
    invoke-static {p0}, Lw3/b;->l(Landroid/graphics/Bitmap;)Lw3/a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lw3/a;->b()Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    if-eqz p0, :cond_0

    .line 12
    .line 13
    const/4 p0, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p0, 0x0

    .line 16
    :goto_0
    sget v0, Lw3/M;->u:I

    .line 17
    .line 18
    invoke-static {v0, p0}, Lw3/M;->E(IZ)Landroid/graphics/ColorMatrixColorFilter;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0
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

.method public static E(IZ)Landroid/graphics/ColorMatrixColorFilter;
    .locals 2

    .line 1
    sget-object v0, Lw3/M;->j0:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Lw3/M;->n(I)V

    .line 5
    .line 6
    .line 7
    sget v1, Lw3/M;->k0:I

    .line 8
    .line 9
    if-ne v1, p0, :cond_1

    .line 10
    .line 11
    sget-boolean v1, Lw3/M;->l0:Z

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    sget-object p0, Lw3/M;->p0:Landroid/graphics/ColorMatrixColorFilter;

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :catchall_0
    move-exception p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    sget-object p0, Lw3/M;->o0:Landroid/graphics/ColorMatrixColorFilter;

    .line 23
    .line 24
    :goto_0
    monitor-exit v0

    .line 25
    return-object p0

    .line 26
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-static {p0, p1}, Lw3/M;->d(IZ)Landroid/graphics/ColorMatrixColorFilter;

    .line 28
    .line 29
    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    throw p0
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

.method public static F(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-static {}, Lw3/b;->q()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_a

    .line 8
    .line 9
    if-eqz v1, :cond_a

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    goto/16 :goto_8

    .line 18
    .line 19
    :cond_0
    sget v0, Lw3/M;->u:I

    .line 20
    .line 21
    move/from16 v2, p1

    .line 22
    .line 23
    if-ne v2, v0, :cond_1

    .line 24
    .line 25
    sget v0, Lw3/M;->u:I

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {v2}, Lw3/M;->H(I)I

    .line 29
    .line 30
    .line 31
    move-result v0

    .line 32
    :goto_0
    sget-object v2, Lw3/M;->N:Ljava/lang/Object;

    .line 33
    .line 34
    monitor-enter v2

    .line 35
    :try_start_0
    sget-object v3, Lw3/M;->O:Ljava/util/WeakHashMap;

    .line 36
    .line 37
    invoke-virtual {v3, v1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    check-cast v4, Lw3/J;

    .line 42
    .line 43
    const/4 v5, 0x2

    .line 44
    if-eqz v4, :cond_2

    .line 45
    .line 46
    iget v6, v4, Lw3/J;->a:I

    .line 47
    .line 48
    if-ne v6, v5, :cond_2

    .line 49
    .line 50
    iget v6, v4, Lw3/J;->b:I

    .line 51
    .line 52
    if-ne v6, v0, :cond_2

    .line 53
    .line 54
    iget-object v6, v4, Lw3/J;->c:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    if-eqz v6, :cond_2

    .line 57
    .line 58
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 59
    .line 60
    .line 61
    move-result v6

    .line 62
    if-nez v6, :cond_2

    .line 63
    .line 64
    iget-object v0, v4, Lw3/J;->c:Landroid/graphics/Bitmap;

    .line 65
    .line 66
    monitor-exit v2

    .line 67
    return-object v0

    .line 68
    :catchall_0
    move-exception v0

    .line 69
    goto/16 :goto_7

    .line 70
    .line 71
    :cond_2
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 72
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    if-lez v4, :cond_9

    .line 81
    .line 82
    if-gtz v6, :cond_3

    .line 83
    .line 84
    goto/16 :goto_6

    .line 85
    .line 86
    :cond_3
    :try_start_1
    invoke-static {v1}, Lw3/b;->l(Landroid/graphics/Bitmap;)Lw3/a;

    .line 87
    .line 88
    .line 89
    move-result-object v7

    .line 90
    invoke-static {v1}, Lw3/M;->A(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 91
    .line 92
    .line 93
    move-result-object v8

    .line 94
    sget-object v9, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 95
    .line 96
    invoke-static {v4, v6, v9}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 97
    .line 98
    .line 99
    move-result-object v9

    .line 100
    new-instance v10, Landroid/graphics/Canvas;

    .line 101
    .line 102
    invoke-direct {v10, v9}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 103
    .line 104
    .line 105
    invoke-static {v4, v6}, Ljava/lang/Math;->min(II)I

    .line 106
    .line 107
    .line 108
    move-result v11

    .line 109
    sget-object v12, Lw3/M;->F:LJ4/b;

    .line 110
    .line 111
    invoke-virtual {v12}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v13

    .line 115
    check-cast v13, Landroid/graphics/Paint;

    .line 116
    .line 117
    if-nez v13, :cond_4

    .line 118
    .line 119
    new-instance v13, Landroid/graphics/Paint;

    .line 120
    .line 121
    const/4 v14, 0x3

    .line 122
    invoke-direct {v13, v14}, Landroid/graphics/Paint;-><init>(I)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v12, v13}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    goto :goto_1

    .line 129
    :catchall_1
    move-exception v0

    .line 130
    goto/16 :goto_5

    .line 131
    .line 132
    :cond_4
    :goto_1
    const/4 v12, 0x1

    .line 133
    const/4 v14, 0x0

    .line 134
    if-eqz v7, :cond_6

    .line 135
    .line 136
    invoke-virtual {v7}, Lw3/a;->a()Z

    .line 137
    .line 138
    .line 139
    move-result v15

    .line 140
    if-eqz v15, :cond_6

    .line 141
    .line 142
    if-eqz v8, :cond_6

    .line 143
    .line 144
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 145
    .line 146
    .line 147
    move-result v15

    .line 148
    if-nez v15, :cond_6

    .line 149
    .line 150
    invoke-static {v10, v11, v12}, Lw3/M;->j(Landroid/graphics/Canvas;IZ)V

    .line 151
    .line 152
    .line 153
    sget-object v11, Lw3/M;->G:LJ4/b;

    .line 154
    .line 155
    invoke-virtual {v11}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 156
    .line 157
    .line 158
    move-result-object v12

    .line 159
    check-cast v12, Landroid/graphics/Rect;

    .line 160
    .line 161
    if-nez v12, :cond_5

    .line 162
    .line 163
    new-instance v12, Landroid/graphics/Rect;

    .line 164
    .line 165
    invoke-direct {v12}, Landroid/graphics/Rect;-><init>()V

    .line 166
    .line 167
    .line 168
    invoke-virtual {v11, v12}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    :cond_5
    const/4 v11, 0x0

    .line 172
    invoke-virtual {v12, v11, v11, v4, v6}, Landroid/graphics/Rect;->set(IIII)V

    .line 173
    .line 174
    .line 175
    invoke-static {v0}, Lw3/M;->G(I)I

    .line 176
    .line 177
    .line 178
    move-result v4

    .line 179
    invoke-static {v10, v12, v4}, Lw3/M;->k(Landroid/graphics/Canvas;Landroid/graphics/Rect;I)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v7}, Lw3/a;->b()Z

    .line 183
    .line 184
    .line 185
    move-result v4

    .line 186
    invoke-static {v0, v4}, Lw3/M;->C(IZ)Landroid/graphics/ColorMatrixColorFilter;

    .line 187
    .line 188
    .line 189
    move-result-object v4

    .line 190
    invoke-virtual {v13, v4}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 191
    .line 192
    .line 193
    invoke-virtual {v10, v8, v14, v12, v13}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 194
    .line 195
    .line 196
    invoke-virtual {v13, v14}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 197
    .line 198
    .line 199
    goto :goto_3

    .line 200
    :cond_6
    invoke-static {v1}, Lw3/M;->f(Landroid/graphics/Bitmap;)I

    .line 201
    .line 202
    .line 203
    move-result v4

    .line 204
    invoke-static {v4, v0}, Lw3/M;->B(II)Landroid/graphics/ColorMatrixColorFilter;

    .line 205
    .line 206
    .line 207
    move-result-object v4

    .line 208
    invoke-virtual {v13, v4}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 209
    .line 210
    .line 211
    const/4 v4, 0x0

    .line 212
    invoke-virtual {v10, v1, v4, v4, v13}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v13, v14}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 216
    .line 217
    .line 218
    int-to-long v6, v11

    .line 219
    shl-long/2addr v6, v12

    .line 220
    const-wide/16 v15, 0x1

    .line 221
    .line 222
    or-long/2addr v6, v15

    .line 223
    sget-object v4, Lw3/M;->R:Landroid/util/LruCache;

    .line 224
    .line 225
    monitor-enter v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 226
    :try_start_2
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 227
    .line 228
    .line 229
    move-result-object v8

    .line 230
    invoke-virtual {v4, v8}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v8

    .line 234
    check-cast v8, Lw3/L;

    .line 235
    .line 236
    if-nez v8, :cond_7

    .line 237
    .line 238
    new-instance v8, Lw3/L;

    .line 239
    .line 240
    invoke-direct {v8, v11, v12}, Lw3/L;-><init>(IZ)V

    .line 241
    .line 242
    .line 243
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    invoke-virtual {v4, v6, v8}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    goto :goto_2

    .line 251
    :catchall_2
    move-exception v0

    .line 252
    goto :goto_4

    .line 253
    :cond_7
    :goto_2
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 254
    :try_start_3
    iget-object v4, v8, Lw3/L;->a:Landroid/graphics/Path;

    .line 255
    .line 256
    if-eqz v4, :cond_8

    .line 257
    .line 258
    iget-object v4, v8, Lw3/L;->b:Landroid/graphics/Path;

    .line 259
    .line 260
    iget-object v6, v8, Lw3/L;->d:Landroid/graphics/Paint;

    .line 261
    .line 262
    invoke-virtual {v10, v4, v6}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 263
    .line 264
    .line 265
    :cond_8
    :goto_3
    invoke-virtual {v10, v14}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 266
    .line 267
    .line 268
    monitor-enter v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 269
    :try_start_4
    new-instance v4, Lw3/J;

    .line 270
    .line 271
    invoke-direct {v4, v9, v5, v0}, Lw3/J;-><init>(Landroid/graphics/Bitmap;II)V

    .line 272
    .line 273
    .line 274
    invoke-virtual {v3, v1, v4}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 275
    .line 276
    .line 277
    monitor-exit v2

    .line 278
    return-object v9

    .line 279
    :catchall_3
    move-exception v0

    .line 280
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 281
    :try_start_5
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 282
    :goto_4
    :try_start_6
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 283
    :try_start_7
    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 284
    :goto_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 285
    .line 286
    .line 287
    :cond_9
    :goto_6
    return-object v1

    .line 288
    :goto_7
    :try_start_8
    monitor-exit v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 289
    throw v0

    .line 290
    :cond_a
    :goto_8
    return-object v1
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

.method public static G(I)I
    .locals 7

    .line 1
    sget v0, Lw3/M;->u:I

    .line 2
    .line 3
    if-ne p0, v0, :cond_0

    .line 4
    .line 5
    sget p0, Lw3/M;->u:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    invoke-static {p0}, Lw3/M;->H(I)I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    :goto_0
    invoke-static {p0}, Lw3/M;->s(I)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    invoke-static {v0}, Landroid/graphics/Color;->red(I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    int-to-float v1, v1

    .line 21
    const v2, 0x3f428f5c    # 0.76f

    .line 22
    .line 23
    .line 24
    mul-float v1, v1, v2

    .line 25
    .line 26
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    int-to-float v3, v3

    .line 31
    const v4, 0x3e75c28f    # 0.24f

    .line 32
    .line 33
    .line 34
    mul-float v3, v3, v4

    .line 35
    .line 36
    add-float/2addr v3, v1

    .line 37
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    const/16 v3, 0xff

    .line 42
    .line 43
    invoke-static {v3, v1}, Ljava/lang/Math;->min(II)I

    .line 44
    .line 45
    .line 46
    move-result v1

    .line 47
    invoke-static {v0}, Landroid/graphics/Color;->green(I)I

    .line 48
    .line 49
    .line 50
    move-result v5

    .line 51
    int-to-float v5, v5

    .line 52
    mul-float v5, v5, v2

    .line 53
    .line 54
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    int-to-float v6, v6

    .line 59
    mul-float v6, v6, v4

    .line 60
    .line 61
    add-float/2addr v6, v5

    .line 62
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 63
    .line 64
    .line 65
    move-result v5

    .line 66
    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    .line 67
    .line 68
    .line 69
    move-result v5

    .line 70
    invoke-static {v0}, Landroid/graphics/Color;->blue(I)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    int-to-float v0, v0

    .line 75
    mul-float v0, v0, v2

    .line 76
    .line 77
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 78
    .line 79
    .line 80
    move-result p0

    .line 81
    int-to-float p0, p0

    .line 82
    mul-float p0, p0, v4

    .line 83
    .line 84
    add-float/2addr p0, v0

    .line 85
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 86
    .line 87
    .line 88
    move-result p0

    .line 89
    invoke-static {v3, p0}, Ljava/lang/Math;->min(II)I

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    invoke-static {v1, v5, p0}, Landroid/graphics/Color;->rgb(III)I

    .line 94
    .line 95
    .line 96
    move-result p0

    .line 97
    const v0, 0xffffff

    .line 98
    .line 99
    .line 100
    and-int/2addr p0, v0

    .line 101
    const/high16 v0, 0x58000000

    .line 102
    .line 103
    or-int/2addr p0, v0

    .line 104
    return p0
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public static H(I)I
    .locals 7

    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p0, v0, :cond_1

    .line 3
    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/high16 v0, -0x1000000

    .line 8
    .line 9
    or-int/2addr p0, v0

    .line 10
    goto :goto_1

    .line 11
    :cond_1
    :goto_0
    const p0, -0xa05718

    .line 12
    .line 13
    .line 14
    :goto_1
    sget-object v0, Lw3/M;->s:LJ4/b;

    .line 15
    .line 16
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, [F

    .line 21
    .line 22
    if-nez v1, :cond_2

    .line 23
    .line 24
    const/4 v1, 0x3

    .line 25
    new-array v1, v1, [F

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    :cond_2
    invoke-static {p0, v1}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 31
    .line 32
    .line 33
    const/4 p0, 0x0

    .line 34
    aget p0, v1, p0

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    aget v2, v1, v0

    .line 38
    .line 39
    const/4 v3, 0x2

    .line 40
    aget v4, v1, v3

    .line 41
    .line 42
    sget v5, Lw3/M;->c:F

    .line 43
    .line 44
    cmpl-float v5, v2, v5

    .line 45
    .line 46
    if-lez v5, :cond_3

    .line 47
    .line 48
    sget v5, Lw3/M;->e:F

    .line 49
    .line 50
    mul-float v2, v2, v5

    .line 51
    .line 52
    sget v5, Lw3/M;->d:F

    .line 53
    .line 54
    add-float/2addr v2, v5

    .line 55
    sget v5, Lw3/M;->f:F

    .line 56
    .line 57
    invoke-static {v5, v2}, Ljava/lang/Math;->min(FF)F

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    :cond_3
    sget v5, Lw3/M;->h:F

    .line 62
    .line 63
    const/high16 v6, 0x42280000    # 42.0f

    .line 64
    .line 65
    cmpl-float v6, p0, v6

    .line 66
    .line 67
    if-ltz v6, :cond_4

    .line 68
    .line 69
    const/high16 v6, 0x43430000    # 195.0f

    .line 70
    .line 71
    cmpg-float v6, p0, v6

    .line 72
    .line 73
    if-gtz v6, :cond_4

    .line 74
    .line 75
    const/high16 v6, 0x42e60000    # 115.0f

    .line 76
    .line 77
    sub-float/2addr p0, v6

    .line 78
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 79
    .line 80
    .line 81
    move-result p0

    .line 82
    const/high16 v6, 0x429a0000    # 77.0f

    .line 83
    .line 84
    div-float/2addr p0, v6

    .line 85
    const/high16 v6, 0x3f800000    # 1.0f

    .line 86
    .line 87
    sub-float/2addr v6, p0

    .line 88
    const/4 p0, 0x0

    .line 89
    invoke-static {p0, v6}, Ljava/lang/Math;->max(FF)F

    .line 90
    .line 91
    .line 92
    move-result p0

    .line 93
    const v6, 0x3d8f5c29    # 0.07f

    .line 94
    .line 95
    .line 96
    mul-float p0, p0, v6

    .line 97
    .line 98
    sub-float/2addr v5, p0

    .line 99
    :cond_4
    sget p0, Lw3/M;->g:F

    .line 100
    .line 101
    invoke-static {v5, v4}, Ljava/lang/Math;->min(FF)F

    .line 102
    .line 103
    .line 104
    move-result v4

    .line 105
    invoke-static {p0, v4}, Ljava/lang/Math;->max(FF)F

    .line 106
    .line 107
    .line 108
    move-result p0

    .line 109
    aput v2, v1, v0

    .line 110
    .line 111
    aput p0, v1, v3

    .line 112
    .line 113
    const/16 p0, 0xff

    .line 114
    .line 115
    invoke-static {p0, v1}, Landroid/graphics/Color;->HSVToColor(I[F)I

    .line 116
    .line 117
    .line 118
    move-result p0

    .line 119
    return p0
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
.end method

.method public static I(Landroid/content/Context;)V
    .locals 8

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto/16 :goto_1

    .line 4
    .line 5
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "color_icon_style"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    const/4 v3, 0x3

    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    if-eq v1, v2, :cond_1

    .line 24
    .line 25
    const/4 v4, 0x2

    .line 26
    if-eq v1, v4, :cond_1

    .line 27
    .line 28
    if-eq v1, v3, :cond_1

    .line 29
    .line 30
    const/4 v1, 0x1

    .line 31
    :cond_1
    if-ne v1, v3, :cond_2

    .line 32
    .line 33
    invoke-static {}, Lw3/b;->q()Z

    .line 34
    .line 35
    .line 36
    move-result v3

    .line 37
    if-nez v3, :cond_2

    .line 38
    .line 39
    const/4 v1, 0x1

    .line 40
    :cond_2
    const-string v3, "color_tinted_app"

    .line 41
    .line 42
    const v4, -0xa05718

    .line 43
    .line 44
    .line 45
    invoke-interface {v0, v3, v4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 46
    .line 47
    .line 48
    move-result v3

    .line 49
    const/4 v5, -0x1

    .line 50
    if-eq v3, v5, :cond_4

    .line 51
    .line 52
    if-nez v3, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    move v4, v3

    .line 56
    :cond_4
    :goto_0
    const-string v3, "color_tinted_hue_pos"

    .line 57
    .line 58
    const/16 v5, 0x94

    .line 59
    .line 60
    invoke-interface {v0, v3, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    const-string v5, "color_tinted_sat_pos"

    .line 65
    .line 66
    const/16 v6, 0x58

    .line 67
    .line 68
    invoke-interface {v0, v5, v6}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    const-string v6, "dark_mode_auto"

    .line 73
    .line 74
    const/4 v7, 0x0

    .line 75
    invoke-interface {v0, v6, v7}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    sput v1, Lw3/M;->o:I

    .line 80
    .line 81
    sput-boolean v0, Lw3/M;->p:Z

    .line 82
    .line 83
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-static {v0}, Lw3/M;->o(Landroid/content/Context;)Z

    .line 88
    .line 89
    .line 90
    move-result v0

    .line 91
    sput-boolean v0, Lw3/M;->q:Z

    .line 92
    .line 93
    const/high16 v0, -0x1000000

    .line 94
    .line 95
    or-int/2addr v0, v4

    .line 96
    sput v0, Lw3/M;->r:I

    .line 97
    .line 98
    sget v0, Lw3/M;->r:I

    .line 99
    .line 100
    invoke-static {v0}, Lw3/M;->H(I)I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    sput v0, Lw3/M;->u:I

    .line 105
    .line 106
    const/16 v0, 0x100

    .line 107
    .line 108
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 109
    .line 110
    .line 111
    move-result v0

    .line 112
    invoke-static {v7, v0}, Ljava/lang/Math;->max(II)I

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    sput v0, Lw3/M;->v:I

    .line 117
    .line 118
    const/16 v0, 0xff

    .line 119
    .line 120
    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    invoke-static {v7, v0}, Ljava/lang/Math;->max(II)I

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    sput v0, Lw3/M;->w:I

    .line 129
    .line 130
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 131
    .line 132
    .line 133
    move-result-object p0

    .line 134
    invoke-static {p0}, Lcom/anagh/openliquid/internal/ioslauncher/j;->d(Landroid/content/Context;)V

    .line 135
    .line 136
    .line 137
    const v0, 0x7f0600ac

    .line 138
    .line 139
    .line 140
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    sput v0, Lw3/M;->S:I

    .line 145
    .line 146
    sget v0, Lcom/anagh/openliquid/internal/ioslauncher/j;->c:F

    .line 147
    .line 148
    sput v0, Lw3/M;->T:F

    .line 149
    .line 150
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 151
    .line 152
    .line 153
    move-result-object v0

    .line 154
    const v1, 0x7f07012f

    .line 155
    .line 156
    .line 157
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    sput v0, Lw3/M;->U:F

    .line 162
    .line 163
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 168
    .line 169
    .line 170
    move-result-object v0

    .line 171
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 172
    .line 173
    sput v0, Lw3/M;->V:F

    .line 174
    .line 175
    sget-object v0, Lw3/M;->H:Landroid/util/LruCache;

    .line 176
    .line 177
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 178
    :try_start_1
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 179
    .line 180
    .line 181
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 182
    :try_start_2
    sget-object v0, Lw3/M;->I:Ljava/lang/Object;

    .line 183
    .line 184
    monitor-enter v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 185
    :try_start_3
    sget-object v1, Lw3/M;->J:Ljava/util/WeakHashMap;

    .line 186
    .line 187
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->clear()V

    .line 188
    .line 189
    .line 190
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 191
    const v0, 0x7f0600ad

    .line 192
    .line 193
    .line 194
    :try_start_4
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    sput v0, Lw3/M;->W:I

    .line 199
    .line 200
    sget v0, Lw3/M;->W:I

    .line 201
    .line 202
    invoke-static {v0}, Lw3/M;->b(I)Landroid/graphics/ColorMatrixColorFilter;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    sput-object v0, Lw3/M;->X:Landroid/graphics/ColorMatrixColorFilter;

    .line 207
    .line 208
    const v0, 0x7f0600b1

    .line 209
    .line 210
    .line 211
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    sput v0, Lw3/M;->Y:I

    .line 216
    .line 217
    new-instance v0, Landroid/graphics/PorterDuffColorFilter;

    .line 218
    .line 219
    sget v1, Lw3/M;->Y:I

    .line 220
    .line 221
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 222
    .line 223
    invoke-direct {v0, v1, v3}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 224
    .line 225
    .line 226
    sput-object v0, Lw3/M;->Z:Landroid/graphics/PorterDuffColorFilter;

    .line 227
    .line 228
    const v0, 0x7f0600ae

    .line 229
    .line 230
    .line 231
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    sput v0, Lw3/M;->a0:I

    .line 236
    .line 237
    const v0, 0x7f0600b2

    .line 238
    .line 239
    .line 240
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    sput v0, Lw3/M;->b0:I

    .line 245
    .line 246
    const v0, 0x7f0600b6

    .line 247
    .line 248
    .line 249
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 250
    .line 251
    .line 252
    move-result v0

    .line 253
    sput v0, Lw3/M;->c0:I

    .line 254
    .line 255
    const v0, 0x7f0600b5

    .line 256
    .line 257
    .line 258
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 259
    .line 260
    .line 261
    move-result v0

    .line 262
    sput v0, Lw3/M;->d0:I

    .line 263
    .line 264
    const v0, 0x7f0600b4

    .line 265
    .line 266
    .line 267
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 268
    .line 269
    .line 270
    move-result v0

    .line 271
    sput v0, Lw3/M;->e0:I

    .line 272
    .line 273
    const v0, 0x7f0600b3

    .line 274
    .line 275
    .line 276
    invoke-static {p0, v0}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 277
    .line 278
    .line 279
    move-result p0

    .line 280
    sput p0, Lw3/M;->f0:I

    .line 281
    .line 282
    sput-boolean v2, Lw3/M;->n:Z

    .line 283
    .line 284
    sget p0, Lw3/M;->x:I

    .line 285
    .line 286
    add-int/2addr p0, v2

    .line 287
    sput p0, Lw3/M;->x:I

    .line 288
    .line 289
    sget p0, Lw3/M;->u:I

    .line 290
    .line 291
    invoke-static {p0}, Lw3/M;->m(I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 292
    .line 293
    .line 294
    return-void

    .line 295
    :catchall_0
    move-exception p0

    .line 296
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 297
    :try_start_6
    throw p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 298
    :catchall_1
    move-exception p0

    .line 299
    :try_start_7
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 300
    :try_start_8
    throw p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    .line 301
    :catchall_2
    move-exception p0

    .line 302
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 303
    .line 304
    .line 305
    :goto_1
    return-void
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

.method public static J(Landroid/content/ComponentName;)Z
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    if-nez p0, :cond_0

    .line 3
    .line 4
    return v0

    .line 5
    :cond_0
    sget-object v1, Lw3/M;->a:Ljava/util/HashSet;

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_2

    .line 16
    .line 17
    sget-object v1, Lw3/M;->b:Ljava/util/HashSet;

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-virtual {v1, p0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    return v0

    .line 31
    :cond_2
    :goto_0
    const/4 p0, 0x1

    .line 32
    return p0
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static K()Z
    .locals 3

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    return v1

    .line 9
    :cond_0
    invoke-static {}, Lw3/M;->u()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x3

    .line 14
    if-eq v0, v2, :cond_2

    .line 15
    .line 16
    const/4 v2, 0x2

    .line 17
    if-ne v0, v2, :cond_1

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_1
    return v1

    .line 21
    :cond_2
    :goto_0
    const/4 v0, 0x1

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

.method public static L()Z
    .locals 2

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-static {}, Lw3/M;->u()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x2

    .line 12
    if-ne v0, v1, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    return v0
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

.method public static M(I)[I
    .locals 3

    .line 1
    const/high16 v0, 0x40000

    .line 2
    .line 3
    if-gt p0, v0, :cond_2

    .line 4
    .line 5
    sget-object v0, Lw3/M;->C:Ljava/lang/ThreadLocal;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Ljava/lang/ref/SoftReference;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Ljava/lang/ref/SoftReference;->get()Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, [I

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 v1, 0x0

    .line 23
    :goto_0
    if-eqz v1, :cond_1

    .line 24
    .line 25
    array-length v2, v1

    .line 26
    if-lt v2, p0, :cond_1

    .line 27
    .line 28
    return-object v1

    .line 29
    :cond_1
    new-array p0, p0, [I

    .line 30
    .line 31
    new-instance v1, Ljava/lang/ref/SoftReference;

    .line 32
    .line 33
    invoke-direct {v1, p0}, Ljava/lang/ref/SoftReference;-><init>(Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-object p0

    .line 40
    :cond_2
    new-array p0, p0, [I

    .line 41
    .line 42
    return-object p0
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

.method public static N()V
    .locals 2

    .line 1
    sget v0, Lcom/anagh/openliquid/internal/ioslauncher/j;->c:F

    .line 2
    .line 3
    sput v0, Lw3/M;->T:F

    .line 4
    .line 5
    sget-object v0, Lw3/M;->D:Landroid/util/LruCache;

    .line 6
    .line 7
    monitor-enter v0

    .line 8
    :try_start_0
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 9
    .line 10
    .line 11
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 12
    sget-object v1, Lw3/M;->H:Landroid/util/LruCache;

    .line 13
    .line 14
    monitor-enter v1

    .line 15
    :try_start_1
    invoke-virtual {v1}, Landroid/util/LruCache;->evictAll()V

    .line 16
    .line 17
    .line 18
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 19
    sget-object v0, Lw3/M;->R:Landroid/util/LruCache;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_2
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 23
    .line 24
    .line 25
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 26
    sget-object v1, Lw3/M;->I:Ljava/lang/Object;

    .line 27
    .line 28
    monitor-enter v1

    .line 29
    :try_start_3
    sget-object v0, Lw3/M;->J:Ljava/util/WeakHashMap;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->clear()V

    .line 32
    .line 33
    .line 34
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 35
    sget v0, Lw3/M;->x:I

    .line 36
    .line 37
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    sput v0, Lw3/M;->x:I

    .line 40
    .line 41
    return-void

    .line 42
    :catchall_0
    move-exception v0

    .line 43
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 44
    throw v0

    .line 45
    :catchall_1
    move-exception v1

    .line 46
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 47
    throw v1

    .line 48
    :catchall_2
    move-exception v0

    .line 49
    :try_start_6
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 50
    throw v0

    .line 51
    :catchall_3
    move-exception v1

    .line 52
    :try_start_7
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    .line 53
    throw v1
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

.method public static O(Landroid/content/Context;IIII)V
    .locals 0

    .line 1
    invoke-static {p1, p2, p3, p4}, Lw3/M;->S(IIII)V

    .line 2
    .line 3
    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-static {p0}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    const-string p1, "color_icon_style"

    .line 20
    .line 21
    sget p2, Lw3/M;->o:I

    .line 22
    .line 23
    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    const-string p1, "color_tinted_app"

    .line 28
    .line 29
    sget p2, Lw3/M;->r:I

    .line 30
    .line 31
    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    const-string p1, "color_tinted_hue_pos"

    .line 36
    .line 37
    sget p2, Lw3/M;->v:I

    .line 38
    .line 39
    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 40
    .line 41
    .line 42
    move-result-object p0

    .line 43
    const-string p1, "color_tinted_sat_pos"

    .line 44
    .line 45
    sget p2, Lw3/M;->w:I

    .line 46
    .line 47
    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    .line 53
    .line 54
    return-void

    .line 55
    :catchall_0
    move-exception p0

    .line 56
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    :goto_0
    return-void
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

.method public static P(ILcom/anagh/openliquid/internal/r1;Ljava/util/ArrayList;Z)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-eqz p1, :cond_0

    .line 8
    .line 9
    sget-object p2, Lw3/M;->h0:Landroid/os/Handler;

    .line 10
    .line 11
    new-instance p3, Lw3/H;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p3, p0, p1, v0}, Lw3/H;-><init>(ILcom/anagh/openliquid/internal/r1;I)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p2, p3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void

    .line 21
    :cond_1
    new-instance v0, Lcom/anagh/openliquid/internal/ioslauncher/b;

    .line 22
    .line 23
    invoke-direct {v0, p0, p1, p2, p3}, Lcom/anagh/openliquid/internal/ioslauncher/b;-><init>(ILcom/anagh/openliquid/internal/r1;Ljava/util/ArrayList;Z)V

    .line 24
    .line 25
    .line 26
    sget-object p0, Lw3/M;->i0:Ljava/util/concurrent/ExecutorService;

    .line 27
    .line 28
    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 29
    .line 30
    .line 31
    return-void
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

.method public static Q(Landroid/content/Context;)Z
    .locals 1

    .line 1
    sget-boolean v0, Lw3/M;->q:Z

    .line 2
    .line 3
    invoke-static {p0}, Lw3/M;->o(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    sput-boolean p0, Lw3/M;->q:Z

    .line 8
    .line 9
    if-eq v0, p0, :cond_0

    .line 10
    .line 11
    sget p0, Lw3/M;->o:I

    .line 12
    .line 13
    if-nez p0, :cond_0

    .line 14
    .line 15
    sget-boolean p0, Lw3/M;->p:Z

    .line 16
    .line 17
    if-eqz p0, :cond_0

    .line 18
    .line 19
    sget p0, Lw3/M;->x:I

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    add-int/2addr p0, v0

    .line 23
    sput p0, Lw3/M;->x:I

    .line 24
    .line 25
    return v0

    .line 26
    :cond_0
    const/4 p0, 0x0

    .line 27
    return p0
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

.method public static R(Landroid/content/Context;Z)V
    .locals 2

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-static {p0}, Lw3/M;->o(Landroid/content/Context;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    sput-boolean v0, Lw3/M;->q:Z

    .line 8
    .line 9
    :cond_0
    sget-boolean v0, Lw3/M;->p:Z

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq v0, p1, :cond_1

    .line 13
    .line 14
    const/4 v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/4 v0, 0x0

    .line 17
    :goto_0
    sput-boolean p1, Lw3/M;->p:Z

    .line 18
    .line 19
    if-eqz v0, :cond_2

    .line 20
    .line 21
    sget v0, Lw3/M;->x:I

    .line 22
    .line 23
    add-int/2addr v0, v1

    .line 24
    sput v0, Lw3/M;->x:I

    .line 25
    .line 26
    :cond_2
    if-eqz p0, :cond_3

    .line 27
    .line 28
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    invoke-static {p0}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    .line 37
    .line 38
    .line 39
    move-result-object p0

    .line 40
    const-string v0, "dark_mode_auto"

    .line 41
    .line 42
    invoke-interface {p0, v0, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :catchall_0
    move-exception p0

    .line 51
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 52
    .line 53
    .line 54
    :cond_3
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
.end method

.method public static S(IIII)V
    .locals 4

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    if-eqz p0, :cond_2

    .line 4
    .line 5
    if-ne p0, v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v2, 0x3

    .line 9
    if-ne p0, v2, :cond_1

    .line 10
    .line 11
    invoke-static {}, Lw3/b;->q()Z

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_1

    .line 16
    .line 17
    const/4 p0, 0x3

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    const/4 p0, 0x1

    .line 20
    :cond_2
    :goto_0
    const/4 v2, -0x1

    .line 21
    if-eq p1, v2, :cond_4

    .line 22
    .line 23
    if-nez p1, :cond_3

    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_3
    const/high16 v2, -0x1000000

    .line 27
    .line 28
    or-int/2addr p1, v2

    .line 29
    goto :goto_2

    .line 30
    :cond_4
    :goto_1
    sget p1, Lw3/M;->r:I

    .line 31
    .line 32
    :goto_2
    invoke-static {p1}, Lw3/M;->H(I)I

    .line 33
    .line 34
    .line 35
    move-result v2

    .line 36
    sput p0, Lw3/M;->o:I

    .line 37
    .line 38
    sput p1, Lw3/M;->r:I

    .line 39
    .line 40
    sput v2, Lw3/M;->u:I

    .line 41
    .line 42
    const/4 p1, 0x0

    .line 43
    if-ltz p2, :cond_5

    .line 44
    .line 45
    const/16 v3, 0x100

    .line 46
    .line 47
    invoke-static {v3, p2}, Ljava/lang/Math;->min(II)I

    .line 48
    .line 49
    .line 50
    move-result p2

    .line 51
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    sput p2, Lw3/M;->v:I

    .line 56
    .line 57
    :cond_5
    if-ltz p3, :cond_6

    .line 58
    .line 59
    const/16 p2, 0xff

    .line 60
    .line 61
    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    .line 62
    .line 63
    .line 64
    move-result p2

    .line 65
    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    sput p1, Lw3/M;->w:I

    .line 70
    .line 71
    :cond_6
    sput-boolean v1, Lw3/M;->n:Z

    .line 72
    .line 73
    sget p1, Lw3/M;->x:I

    .line 74
    .line 75
    add-int/2addr p1, v1

    .line 76
    sput p1, Lw3/M;->x:I

    .line 77
    .line 78
    if-ne p0, v0, :cond_7

    .line 79
    .line 80
    invoke-static {v2}, Lw3/M;->m(I)V

    .line 81
    .line 82
    .line 83
    :cond_7
    return-void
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

.method public static T()Z
    .locals 1

    .line 1
    sget v0, Lw3/M;->o:I

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    sget-boolean v0, Lw3/M;->p:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-boolean v0, Lw3/M;->q:Z

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    :cond_0
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_1
    const/4 v0, 0x0

    .line 16
    return v0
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

.method public static U()V
    .locals 2

    .line 1
    sget-object v0, Lw3/M;->y:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lw3/M;->z:Ljava/util/WeakHashMap;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->clear()V

    .line 7
    .line 8
    .line 9
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_7

    .line 10
    sget-object v1, Lw3/M;->A:Ljava/lang/Object;

    .line 11
    .line 12
    monitor-enter v1

    .line 13
    :try_start_1
    sget-object v0, Lw3/M;->B:Ljava/util/WeakHashMap;

    .line 14
    .line 15
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->clear()V

    .line 16
    .line 17
    .line 18
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_6

    .line 19
    sget-object v0, Lw3/M;->D:Landroid/util/LruCache;

    .line 20
    .line 21
    monitor-enter v0

    .line 22
    :try_start_2
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 23
    .line 24
    .line 25
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    .line 26
    sget-object v1, Lw3/M;->L:Ljava/lang/Object;

    .line 27
    .line 28
    monitor-enter v1

    .line 29
    :try_start_3
    sget-object v0, Lw3/M;->M:Ljava/util/WeakHashMap;

    .line 30
    .line 31
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->clear()V

    .line 32
    .line 33
    .line 34
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    .line 35
    sget-object v0, Lw3/M;->I:Ljava/lang/Object;

    .line 36
    .line 37
    monitor-enter v0

    .line 38
    :try_start_4
    sget-object v1, Lw3/M;->J:Ljava/util/WeakHashMap;

    .line 39
    .line 40
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->clear()V

    .line 41
    .line 42
    .line 43
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 44
    sget-object v1, Lw3/M;->N:Ljava/lang/Object;

    .line 45
    .line 46
    monitor-enter v1

    .line 47
    :try_start_5
    sget-object v0, Lw3/M;->O:Ljava/util/WeakHashMap;

    .line 48
    .line 49
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->clear()V

    .line 50
    .line 51
    .line 52
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    .line 53
    sget-object v0, Lw3/M;->R:Landroid/util/LruCache;

    .line 54
    .line 55
    monitor-enter v0

    .line 56
    :try_start_6
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 57
    .line 58
    .line 59
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 60
    sget-object v1, Lw3/M;->H:Landroid/util/LruCache;

    .line 61
    .line 62
    monitor-enter v1

    .line 63
    :try_start_7
    invoke-virtual {v1}, Landroid/util/LruCache;->evictAll()V

    .line 64
    .line 65
    .line 66
    monitor-exit v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 67
    sget-object v0, Lw3/M;->C:Ljava/lang/ThreadLocal;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->remove()V

    .line 70
    .line 71
    .line 72
    return-void

    .line 73
    :catchall_0
    move-exception v0

    .line 74
    :try_start_8
    monitor-exit v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 75
    throw v0

    .line 76
    :catchall_1
    move-exception v1

    .line 77
    :try_start_9
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 78
    throw v1

    .line 79
    :catchall_2
    move-exception v0

    .line 80
    :try_start_a
    monitor-exit v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    .line 81
    throw v0

    .line 82
    :catchall_3
    move-exception v1

    .line 83
    :try_start_b
    monitor-exit v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 84
    throw v1

    .line 85
    :catchall_4
    move-exception v0

    .line 86
    :try_start_c
    monitor-exit v1
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    .line 87
    throw v0

    .line 88
    :catchall_5
    move-exception v1

    .line 89
    :try_start_d
    monitor-exit v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_5

    .line 90
    throw v1

    .line 91
    :catchall_6
    move-exception v0

    .line 92
    :try_start_e
    monitor-exit v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_6

    .line 93
    throw v0

    .line 94
    :catchall_7
    move-exception v1

    .line 95
    :try_start_f
    monitor-exit v0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    .line 96
    throw v1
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

.method public static a(I)I
    .locals 3

    .line 1
    sget-object v0, Lw3/M;->s:LJ4/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v1, [F

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x3

    .line 12
    new-array v1, v1, [F

    .line 13
    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    const/high16 v0, -0x1000000

    .line 18
    .line 19
    or-int/2addr p0, v0

    .line 20
    invoke-static {p0, v1}, Landroid/graphics/Color;->colorToHSV(I[F)V

    .line 21
    .line 22
    .line 23
    const/4 p0, 0x1

    .line 24
    aget v0, v1, p0

    .line 25
    .line 26
    const v2, 0x3df5c28f    # 0.12f

    .line 27
    .line 28
    .line 29
    cmpl-float v2, v0, v2

    .line 30
    .line 31
    if-lez v2, :cond_1

    .line 32
    .line 33
    const v2, 0x3f8f5c29    # 1.12f

    .line 34
    .line 35
    .line 36
    mul-float v0, v0, v2

    .line 37
    .line 38
    const v2, 0x3f733333    # 0.95f

    .line 39
    .line 40
    .line 41
    invoke-static {v2, v0}, Ljava/lang/Math;->min(FF)F

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    const v2, 0x3f0ccccd    # 0.55f

    .line 46
    .line 47
    .line 48
    invoke-static {v2, v0}, Ljava/lang/Math;->max(FF)F

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    aput v0, v1, p0

    .line 53
    .line 54
    :cond_1
    const/4 p0, 0x2

    .line 55
    aget v0, v1, p0

    .line 56
    .line 57
    const v2, 0x3f933333    # 1.15f

    .line 58
    .line 59
    .line 60
    mul-float v0, v0, v2

    .line 61
    .line 62
    const/high16 v2, 0x3f800000    # 1.0f

    .line 63
    .line 64
    invoke-static {v2, v0}, Ljava/lang/Math;->min(FF)F

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    const v2, 0x3f51eb85    # 0.82f

    .line 69
    .line 70
    .line 71
    invoke-static {v2, v0}, Ljava/lang/Math;->max(FF)F

    .line 72
    .line 73
    .line 74
    move-result v0

    .line 75
    aput v0, v1, p0

    .line 76
    .line 77
    const/16 p0, 0xff

    .line 78
    .line 79
    invoke-static {p0, v1}, Landroid/graphics/Color;->HSVToColor(I[F)I

    .line 80
    .line 81
    .line 82
    move-result p0

    .line 83
    return p0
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

.method public static b(I)Landroid/graphics/ColorMatrixColorFilter;
    .locals 14

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    int-to-float p0, p0

    .line 16
    const/high16 v2, 0x41e00000    # 28.0f

    .line 17
    .line 18
    sub-float v3, v0, v2

    .line 19
    .line 20
    neg-float v3, v3

    .line 21
    const/high16 v4, 0x437f0000    # 255.0f

    .line 22
    .line 23
    div-float/2addr v3, v4

    .line 24
    sub-float v5, v1, v2

    .line 25
    .line 26
    neg-float v5, v5

    .line 27
    div-float/2addr v5, v4

    .line 28
    sub-float v2, p0, v2

    .line 29
    .line 30
    neg-float v2, v2

    .line 31
    div-float/2addr v2, v4

    .line 32
    new-instance v4, Landroid/graphics/ColorMatrixColorFilter;

    .line 33
    .line 34
    const v6, 0x3e59b3d0    # 0.2126f

    .line 35
    .line 36
    .line 37
    mul-float v7, v3, v6

    .line 38
    .line 39
    const v8, 0x3f371759    # 0.7152f

    .line 40
    .line 41
    .line 42
    mul-float v9, v3, v8

    .line 43
    .line 44
    const v10, 0x3d93dd98    # 0.0722f

    .line 45
    .line 46
    .line 47
    mul-float v3, v3, v10

    .line 48
    .line 49
    mul-float v11, v5, v6

    .line 50
    .line 51
    mul-float v12, v5, v8

    .line 52
    .line 53
    mul-float v5, v5, v10

    .line 54
    .line 55
    mul-float v6, v6, v2

    .line 56
    .line 57
    mul-float v8, v8, v2

    .line 58
    .line 59
    mul-float v2, v2, v10

    .line 60
    .line 61
    const/16 v10, 0x14

    .line 62
    .line 63
    new-array v10, v10, [F

    .line 64
    .line 65
    const/4 v13, 0x0

    .line 66
    aput v7, v10, v13

    .line 67
    .line 68
    const/4 v7, 0x1

    .line 69
    aput v9, v10, v7

    .line 70
    .line 71
    const/4 v7, 0x2

    .line 72
    aput v3, v10, v7

    .line 73
    .line 74
    const/4 v3, 0x0

    .line 75
    const/4 v7, 0x3

    .line 76
    aput v3, v10, v7

    .line 77
    .line 78
    const/4 v7, 0x4

    .line 79
    aput v0, v10, v7

    .line 80
    .line 81
    const/4 v0, 0x5

    .line 82
    aput v11, v10, v0

    .line 83
    .line 84
    const/4 v0, 0x6

    .line 85
    aput v12, v10, v0

    .line 86
    .line 87
    const/4 v0, 0x7

    .line 88
    aput v5, v10, v0

    .line 89
    .line 90
    const/16 v0, 0x8

    .line 91
    .line 92
    aput v3, v10, v0

    .line 93
    .line 94
    const/16 v0, 0x9

    .line 95
    .line 96
    aput v1, v10, v0

    .line 97
    .line 98
    const/16 v0, 0xa

    .line 99
    .line 100
    aput v6, v10, v0

    .line 101
    .line 102
    const/16 v0, 0xb

    .line 103
    .line 104
    aput v8, v10, v0

    .line 105
    .line 106
    const/16 v0, 0xc

    .line 107
    .line 108
    aput v2, v10, v0

    .line 109
    .line 110
    const/16 v0, 0xd

    .line 111
    .line 112
    aput v3, v10, v0

    .line 113
    .line 114
    const/16 v0, 0xe

    .line 115
    .line 116
    aput p0, v10, v0

    .line 117
    .line 118
    const/16 p0, 0xf

    .line 119
    .line 120
    aput v3, v10, p0

    .line 121
    .line 122
    const/16 p0, 0x10

    .line 123
    .line 124
    aput v3, v10, p0

    .line 125
    .line 126
    const/16 p0, 0x11

    .line 127
    .line 128
    aput v3, v10, p0

    .line 129
    .line 130
    const/high16 p0, 0x3f800000    # 1.0f

    .line 131
    .line 132
    const/16 v0, 0x12

    .line 133
    .line 134
    aput p0, v10, v0

    .line 135
    .line 136
    const/16 p0, 0x13

    .line 137
    .line 138
    aput v3, v10, p0

    .line 139
    .line 140
    invoke-direct {v4, v10}, Landroid/graphics/ColorMatrixColorFilter;-><init>([F)V

    .line 141
    .line 142
    .line 143
    return-object v4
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

.method public static c(I)Landroid/graphics/ColorMatrixColorFilter;
    .locals 14

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    int-to-float p0, p0

    .line 16
    sget v2, Lw3/M;->j:F

    .line 17
    .line 18
    mul-float v3, v0, v2

    .line 19
    .line 20
    sget v4, Lw3/M;->i:F

    .line 21
    .line 22
    add-float/2addr v3, v4

    .line 23
    mul-float v5, v1, v2

    .line 24
    .line 25
    add-float/2addr v5, v4

    .line 26
    mul-float v2, v2, p0

    .line 27
    .line 28
    add-float/2addr v2, v4

    .line 29
    sub-float/2addr v0, v3

    .line 30
    sget v4, Lw3/M;->l:F

    .line 31
    .line 32
    mul-float v6, v0, v4

    .line 33
    .line 34
    const/high16 v7, 0x437f0000    # 255.0f

    .line 35
    .line 36
    div-float/2addr v6, v7

    .line 37
    sub-float/2addr v1, v5

    .line 38
    mul-float v8, v1, v4

    .line 39
    .line 40
    div-float/2addr v8, v7

    .line 41
    sub-float/2addr p0, v2

    .line 42
    mul-float v4, v4, p0

    .line 43
    .line 44
    div-float/2addr v4, v7

    .line 45
    sget v7, Lw3/M;->m:F

    .line 46
    .line 47
    mul-float v0, v0, v7

    .line 48
    .line 49
    sub-float/2addr v3, v0

    .line 50
    mul-float v1, v1, v7

    .line 51
    .line 52
    sub-float/2addr v5, v1

    .line 53
    mul-float p0, p0, v7

    .line 54
    .line 55
    sub-float/2addr v2, p0

    .line 56
    new-instance p0, Landroid/graphics/ColorMatrixColorFilter;

    .line 57
    .line 58
    const v0, 0x3e59b3d0    # 0.2126f

    .line 59
    .line 60
    .line 61
    mul-float v1, v6, v0

    .line 62
    .line 63
    const v7, 0x3f371759    # 0.7152f

    .line 64
    .line 65
    .line 66
    mul-float v9, v6, v7

    .line 67
    .line 68
    const v10, 0x3d93dd98    # 0.0722f

    .line 69
    .line 70
    .line 71
    mul-float v6, v6, v10

    .line 72
    .line 73
    mul-float v11, v8, v0

    .line 74
    .line 75
    mul-float v12, v8, v7

    .line 76
    .line 77
    mul-float v8, v8, v10

    .line 78
    .line 79
    mul-float v0, v0, v4

    .line 80
    .line 81
    mul-float v7, v7, v4

    .line 82
    .line 83
    mul-float v4, v4, v10

    .line 84
    .line 85
    const/16 v10, 0x14

    .line 86
    .line 87
    new-array v10, v10, [F

    .line 88
    .line 89
    const/4 v13, 0x0

    .line 90
    aput v1, v10, v13

    .line 91
    .line 92
    const/4 v1, 0x1

    .line 93
    aput v9, v10, v1

    .line 94
    .line 95
    const/4 v1, 0x2

    .line 96
    aput v6, v10, v1

    .line 97
    .line 98
    const/4 v1, 0x0

    .line 99
    const/4 v6, 0x3

    .line 100
    aput v1, v10, v6

    .line 101
    .line 102
    const/4 v6, 0x4

    .line 103
    aput v3, v10, v6

    .line 104
    .line 105
    const/4 v3, 0x5

    .line 106
    aput v11, v10, v3

    .line 107
    .line 108
    const/4 v3, 0x6

    .line 109
    aput v12, v10, v3

    .line 110
    .line 111
    const/4 v3, 0x7

    .line 112
    aput v8, v10, v3

    .line 113
    .line 114
    const/16 v3, 0x8

    .line 115
    .line 116
    aput v1, v10, v3

    .line 117
    .line 118
    const/16 v3, 0x9

    .line 119
    .line 120
    aput v5, v10, v3

    .line 121
    .line 122
    const/16 v3, 0xa

    .line 123
    .line 124
    aput v0, v10, v3

    .line 125
    .line 126
    const/16 v0, 0xb

    .line 127
    .line 128
    aput v7, v10, v0

    .line 129
    .line 130
    const/16 v0, 0xc

    .line 131
    .line 132
    aput v4, v10, v0

    .line 133
    .line 134
    const/16 v0, 0xd

    .line 135
    .line 136
    aput v1, v10, v0

    .line 137
    .line 138
    const/16 v0, 0xe

    .line 139
    .line 140
    aput v2, v10, v0

    .line 141
    .line 142
    const/16 v0, 0xf

    .line 143
    .line 144
    aput v1, v10, v0

    .line 145
    .line 146
    const/16 v0, 0x10

    .line 147
    .line 148
    aput v1, v10, v0

    .line 149
    .line 150
    const/16 v0, 0x11

    .line 151
    .line 152
    aput v1, v10, v0

    .line 153
    .line 154
    const/high16 v0, 0x3f800000    # 1.0f

    .line 155
    .line 156
    const/16 v2, 0x12

    .line 157
    .line 158
    aput v0, v10, v2

    .line 159
    .line 160
    const/16 v0, 0x13

    .line 161
    .line 162
    aput v1, v10, v0

    .line 163
    .line 164
    invoke-direct {p0, v10}, Landroid/graphics/ColorMatrixColorFilter;-><init>([F)V

    .line 165
    .line 166
    .line 167
    return-object p0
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

.method public static d(IZ)Landroid/graphics/ColorMatrixColorFilter;
    .locals 14

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    int-to-float v1, v1

    .line 7
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 8
    .line 9
    .line 10
    move-result v2

    .line 11
    int-to-float v2, v2

    .line 12
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    int-to-float p0, p0

    .line 17
    const v3, 0x3f87ae14    # 1.06f

    .line 18
    .line 19
    .line 20
    mul-float v4, v1, v3

    .line 21
    .line 22
    const/high16 v5, 0x41d00000    # 26.0f

    .line 23
    .line 24
    add-float/2addr v4, v5

    .line 25
    const/high16 v6, 0x437f0000    # 255.0f

    .line 26
    .line 27
    invoke-static {v6, v4}, Ljava/lang/Math;->min(FF)F

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    mul-float v7, v2, v3

    .line 32
    .line 33
    add-float/2addr v7, v5

    .line 34
    invoke-static {v6, v7}, Ljava/lang/Math;->min(FF)F

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    mul-float v3, v3, p0

    .line 39
    .line 40
    add-float/2addr v3, v5

    .line 41
    invoke-static {v6, v3}, Ljava/lang/Math;->min(FF)F

    .line 42
    .line 43
    .line 44
    move-result v3

    .line 45
    const v5, 0x3eb851ec    # 0.36f

    .line 46
    .line 47
    .line 48
    const v8, 0x3ed70a3d    # 0.42f

    .line 49
    .line 50
    .line 51
    if-eqz p1, :cond_0

    .line 52
    .line 53
    const v9, 0x3ed70a3d    # 0.42f

    .line 54
    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const v9, 0x3eb851ec    # 0.36f

    .line 58
    .line 59
    .line 60
    :goto_0
    mul-float v1, v1, v9

    .line 61
    .line 62
    if-eqz p1, :cond_1

    .line 63
    .line 64
    const v9, 0x3ed70a3d    # 0.42f

    .line 65
    .line 66
    .line 67
    goto :goto_1

    .line 68
    :cond_1
    const v9, 0x3eb851ec    # 0.36f

    .line 69
    .line 70
    .line 71
    :goto_1
    mul-float v2, v2, v9

    .line 72
    .line 73
    if-eqz p1, :cond_2

    .line 74
    .line 75
    const v5, 0x3ed70a3d    # 0.42f

    .line 76
    .line 77
    .line 78
    :cond_2
    mul-float p0, p0, v5

    .line 79
    .line 80
    if-eqz p1, :cond_3

    .line 81
    .line 82
    sub-float p1, v4, v1

    .line 83
    .line 84
    neg-float p1, p1

    .line 85
    div-float/2addr p1, v6

    .line 86
    sub-float v1, v7, v2

    .line 87
    .line 88
    neg-float v1, v1

    .line 89
    div-float/2addr v1, v6

    .line 90
    sub-float p0, v3, p0

    .line 91
    .line 92
    neg-float p0, p0

    .line 93
    div-float/2addr p0, v6

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    sub-float/2addr v4, v1

    .line 96
    div-float p1, v4, v6

    .line 97
    .line 98
    sub-float/2addr v7, v2

    .line 99
    div-float v4, v7, v6

    .line 100
    .line 101
    sub-float/2addr v3, p0

    .line 102
    div-float/2addr v3, v6

    .line 103
    move v7, v3

    .line 104
    move v3, p0

    .line 105
    move p0, v7

    .line 106
    move v7, v4

    .line 107
    move v4, v1

    .line 108
    move v1, v7

    .line 109
    move v7, v2

    .line 110
    :goto_2
    new-instance v2, Landroid/graphics/ColorMatrixColorFilter;

    .line 111
    .line 112
    const v5, 0x3e59b3d0    # 0.2126f

    .line 113
    .line 114
    .line 115
    mul-float v6, p1, v5

    .line 116
    .line 117
    const v8, 0x3f371759    # 0.7152f

    .line 118
    .line 119
    .line 120
    mul-float v9, p1, v8

    .line 121
    .line 122
    const v10, 0x3d93dd98    # 0.0722f

    .line 123
    .line 124
    .line 125
    mul-float p1, p1, v10

    .line 126
    .line 127
    mul-float v11, v1, v5

    .line 128
    .line 129
    mul-float v12, v1, v8

    .line 130
    .line 131
    mul-float v1, v1, v10

    .line 132
    .line 133
    mul-float v5, v5, p0

    .line 134
    .line 135
    mul-float v8, v8, p0

    .line 136
    .line 137
    mul-float p0, p0, v10

    .line 138
    .line 139
    const/16 v10, 0x14

    .line 140
    .line 141
    new-array v10, v10, [F

    .line 142
    .line 143
    const/4 v13, 0x0

    .line 144
    aput v6, v10, v13

    .line 145
    .line 146
    const/4 v6, 0x1

    .line 147
    aput v9, v10, v6

    .line 148
    .line 149
    const/4 v6, 0x2

    .line 150
    aput p1, v10, v6

    .line 151
    .line 152
    const/4 p1, 0x3

    .line 153
    aput v0, v10, p1

    .line 154
    .line 155
    const/4 p1, 0x4

    .line 156
    aput v4, v10, p1

    .line 157
    .line 158
    const/4 p1, 0x5

    .line 159
    aput v11, v10, p1

    .line 160
    .line 161
    const/4 p1, 0x6

    .line 162
    aput v12, v10, p1

    .line 163
    .line 164
    const/4 p1, 0x7

    .line 165
    aput v1, v10, p1

    .line 166
    .line 167
    const/16 p1, 0x8

    .line 168
    .line 169
    aput v0, v10, p1

    .line 170
    .line 171
    const/16 p1, 0x9

    .line 172
    .line 173
    aput v7, v10, p1

    .line 174
    .line 175
    const/16 p1, 0xa

    .line 176
    .line 177
    aput v5, v10, p1

    .line 178
    .line 179
    const/16 p1, 0xb

    .line 180
    .line 181
    aput v8, v10, p1

    .line 182
    .line 183
    const/16 p1, 0xc

    .line 184
    .line 185
    aput p0, v10, p1

    .line 186
    .line 187
    const/16 p0, 0xd

    .line 188
    .line 189
    aput v0, v10, p0

    .line 190
    .line 191
    const/16 p0, 0xe

    .line 192
    .line 193
    aput v3, v10, p0

    .line 194
    .line 195
    const/16 p0, 0xf

    .line 196
    .line 197
    aput v0, v10, p0

    .line 198
    .line 199
    const/16 p0, 0x10

    .line 200
    .line 201
    aput v0, v10, p0

    .line 202
    .line 203
    const/16 p0, 0x11

    .line 204
    .line 205
    aput v0, v10, p0

    .line 206
    .line 207
    const/high16 p0, 0x3f800000    # 1.0f

    .line 208
    .line 209
    const/16 p1, 0x12

    .line 210
    .line 211
    aput p0, v10, p1

    .line 212
    .line 213
    const/16 p0, 0x13

    .line 214
    .line 215
    aput v0, v10, p0

    .line 216
    .line 217
    invoke-direct {v2, v10}, Landroid/graphics/ColorMatrixColorFilter;-><init>([F)V

    .line 218
    .line 219
    .line 220
    return-object v2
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

.method public static e(I)Landroid/graphics/ColorMatrixColorFilter;
    .locals 14

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    int-to-float v0, v0

    .line 6
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    int-to-float v1, v1

    .line 11
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 12
    .line 13
    .line 14
    move-result p0

    .line 15
    int-to-float p0, p0

    .line 16
    sget v2, Lw3/M;->j:F

    .line 17
    .line 18
    mul-float v3, v0, v2

    .line 19
    .line 20
    sget v4, Lw3/M;->i:F

    .line 21
    .line 22
    add-float/2addr v3, v4

    .line 23
    mul-float v5, v1, v2

    .line 24
    .line 25
    add-float/2addr v5, v4

    .line 26
    mul-float v2, v2, p0

    .line 27
    .line 28
    add-float/2addr v2, v4

    .line 29
    sub-float/2addr v0, v3

    .line 30
    sget v4, Lw3/M;->k:F

    .line 31
    .line 32
    mul-float v0, v0, v4

    .line 33
    .line 34
    sub-float/2addr v1, v5

    .line 35
    mul-float v1, v1, v4

    .line 36
    .line 37
    sub-float/2addr p0, v2

    .line 38
    mul-float p0, p0, v4

    .line 39
    .line 40
    neg-float v4, v0

    .line 41
    const/high16 v6, 0x437f0000    # 255.0f

    .line 42
    .line 43
    div-float/2addr v4, v6

    .line 44
    neg-float v7, v1

    .line 45
    div-float/2addr v7, v6

    .line 46
    neg-float v8, p0

    .line 47
    div-float/2addr v8, v6

    .line 48
    add-float/2addr v3, v0

    .line 49
    add-float/2addr v5, v1

    .line 50
    add-float/2addr v2, p0

    .line 51
    new-instance p0, Landroid/graphics/ColorMatrixColorFilter;

    .line 52
    .line 53
    const v0, 0x3e59b3d0    # 0.2126f

    .line 54
    .line 55
    .line 56
    mul-float v1, v4, v0

    .line 57
    .line 58
    const v6, 0x3f371759    # 0.7152f

    .line 59
    .line 60
    .line 61
    mul-float v9, v4, v6

    .line 62
    .line 63
    const v10, 0x3d93dd98    # 0.0722f

    .line 64
    .line 65
    .line 66
    mul-float v4, v4, v10

    .line 67
    .line 68
    mul-float v11, v7, v0

    .line 69
    .line 70
    mul-float v12, v7, v6

    .line 71
    .line 72
    mul-float v7, v7, v10

    .line 73
    .line 74
    mul-float v0, v0, v8

    .line 75
    .line 76
    mul-float v6, v6, v8

    .line 77
    .line 78
    mul-float v8, v8, v10

    .line 79
    .line 80
    const/16 v10, 0x14

    .line 81
    .line 82
    new-array v10, v10, [F

    .line 83
    .line 84
    const/4 v13, 0x0

    .line 85
    aput v1, v10, v13

    .line 86
    .line 87
    const/4 v1, 0x1

    .line 88
    aput v9, v10, v1

    .line 89
    .line 90
    const/4 v1, 0x2

    .line 91
    aput v4, v10, v1

    .line 92
    .line 93
    const/4 v1, 0x0

    .line 94
    const/4 v4, 0x3

    .line 95
    aput v1, v10, v4

    .line 96
    .line 97
    const/4 v4, 0x4

    .line 98
    aput v3, v10, v4

    .line 99
    .line 100
    const/4 v3, 0x5

    .line 101
    aput v11, v10, v3

    .line 102
    .line 103
    const/4 v3, 0x6

    .line 104
    aput v12, v10, v3

    .line 105
    .line 106
    const/4 v3, 0x7

    .line 107
    aput v7, v10, v3

    .line 108
    .line 109
    const/16 v3, 0x8

    .line 110
    .line 111
    aput v1, v10, v3

    .line 112
    .line 113
    const/16 v3, 0x9

    .line 114
    .line 115
    aput v5, v10, v3

    .line 116
    .line 117
    const/16 v3, 0xa

    .line 118
    .line 119
    aput v0, v10, v3

    .line 120
    .line 121
    const/16 v0, 0xb

    .line 122
    .line 123
    aput v6, v10, v0

    .line 124
    .line 125
    const/16 v0, 0xc

    .line 126
    .line 127
    aput v8, v10, v0

    .line 128
    .line 129
    const/16 v0, 0xd

    .line 130
    .line 131
    aput v1, v10, v0

    .line 132
    .line 133
    const/16 v0, 0xe

    .line 134
    .line 135
    aput v2, v10, v0

    .line 136
    .line 137
    const/16 v0, 0xf

    .line 138
    .line 139
    aput v1, v10, v0

    .line 140
    .line 141
    const/16 v0, 0x10

    .line 142
    .line 143
    aput v1, v10, v0

    .line 144
    .line 145
    const/16 v0, 0x11

    .line 146
    .line 147
    aput v1, v10, v0

    .line 148
    .line 149
    const/high16 v0, 0x3f800000    # 1.0f

    .line 150
    .line 151
    const/16 v2, 0x12

    .line 152
    .line 153
    aput v0, v10, v2

    .line 154
    .line 155
    const/16 v0, 0x13

    .line 156
    .line 157
    aput v1, v10, v0

    .line 158
    .line 159
    invoke-direct {p0, v10}, Landroid/graphics/ColorMatrixColorFilter;-><init>([F)V

    .line 160
    .line 161
    .line 162
    return-object p0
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

.method public static f(Landroid/graphics/Bitmap;)I
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_1

    .line 11
    .line 12
    :cond_0
    :goto_0
    const/16 v16, 0x1

    .line 13
    .line 14
    goto/16 :goto_10

    .line 15
    .line 16
    :cond_1
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 17
    .line 18
    const/16 v3, 0x1a

    .line 19
    .line 20
    if-lt v2, v3, :cond_2

    .line 21
    .line 22
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {}, LD/l;->g()Landroid/graphics/Bitmap$Config;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    if-ne v2, v3, :cond_2

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_2
    sget-object v2, Lw3/M;->y:Ljava/lang/Object;

    .line 34
    .line 35
    monitor-enter v2

    .line 36
    :try_start_0
    sget-object v3, Lw3/M;->z:Ljava/util/WeakHashMap;

    .line 37
    .line 38
    invoke-virtual {v3, v0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v3

    .line 42
    check-cast v3, Ljava/lang/Integer;

    .line 43
    .line 44
    if-eqz v3, :cond_3

    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    monitor-exit v2

    .line 51
    return v0

    .line 52
    :catchall_0
    move-exception v0

    .line 53
    goto/16 :goto_f

    .line 54
    .line 55
    :cond_3
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 56
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    const/4 v4, 0x2

    .line 65
    if-le v2, v4, :cond_0

    .line 66
    .line 67
    if-gt v3, v4, :cond_4

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    int-to-float v5, v2

    .line 71
    const v6, 0x3e23d70a    # 0.16f

    .line 72
    .line 73
    .line 74
    const/4 v7, 0x0

    .line 75
    invoke-static {v7, v5, v6}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    sub-int/2addr v2, v1

    .line 80
    const v9, 0x3f570a3d    # 0.84f

    .line 81
    .line 82
    .line 83
    mul-float v10, v5, v9

    .line 84
    .line 85
    invoke-static {v10}, Ljava/lang/Math;->round(F)I

    .line 86
    .line 87
    .line 88
    move-result v10

    .line 89
    invoke-static {v2, v10}, Ljava/lang/Math;->min(II)I

    .line 90
    .line 91
    .line 92
    move-result v10

    .line 93
    int-to-float v11, v3

    .line 94
    invoke-static {v7, v11, v6}, Lcom/google/android/gms/internal/ads/Up;->d(IFF)I

    .line 95
    .line 96
    .line 97
    move-result v6

    .line 98
    sub-int/2addr v3, v1

    .line 99
    mul-float v9, v9, v11

    .line 100
    .line 101
    invoke-static {v9}, Ljava/lang/Math;->round(F)I

    .line 102
    .line 103
    .line 104
    move-result v9

    .line 105
    invoke-static {v3, v9}, Ljava/lang/Math;->min(II)I

    .line 106
    .line 107
    .line 108
    move-result v9

    .line 109
    const/4 v12, 0x0

    .line 110
    const/4 v13, 0x0

    .line 111
    const/4 v14, 0x0

    .line 112
    const/4 v15, 0x0

    .line 113
    const/16 v16, 0x1

    .line 114
    .line 115
    :goto_1
    const/4 v1, 0x6

    .line 116
    if-gt v12, v1, :cond_e

    .line 117
    .line 118
    int-to-float v7, v12

    .line 119
    int-to-float v4, v1

    .line 120
    div-float/2addr v7, v4

    .line 121
    int-to-float v4, v8

    .line 122
    sub-int v1, v10, v8

    .line 123
    .line 124
    int-to-float v1, v1

    .line 125
    mul-float v1, v1, v7

    .line 126
    .line 127
    add-float/2addr v1, v4

    .line 128
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    int-to-float v4, v6

    .line 133
    move/from16 v18, v4

    .line 134
    .line 135
    sub-int v4, v9, v6

    .line 136
    .line 137
    int-to-float v4, v4

    .line 138
    mul-float v4, v4, v7

    .line 139
    .line 140
    add-float v4, v4, v18

    .line 141
    .line 142
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    invoke-virtual {v0, v1, v6}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    invoke-static {v7}, Lw3/M;->g(I)I

    .line 151
    .line 152
    .line 153
    move-result v7

    .line 154
    if-ltz v7, :cond_5

    .line 155
    .line 156
    add-int/lit8 v13, v13, 0x1

    .line 157
    .line 158
    if-nez v7, :cond_6

    .line 159
    .line 160
    add-int/lit8 v14, v14, 0x1

    .line 161
    .line 162
    :cond_5
    move/from16 v18, v5

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_6
    move/from16 v18, v5

    .line 166
    .line 167
    const/4 v5, 0x2

    .line 168
    if-ne v7, v5, :cond_7

    .line 169
    .line 170
    add-int/lit8 v15, v15, 0x1

    .line 171
    .line 172
    :cond_7
    :goto_2
    invoke-virtual {v0, v1, v9}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    invoke-static {v1}, Lw3/M;->g(I)I

    .line 177
    .line 178
    .line 179
    move-result v1

    .line 180
    if-ltz v1, :cond_9

    .line 181
    .line 182
    add-int/lit8 v13, v13, 0x1

    .line 183
    .line 184
    if-nez v1, :cond_8

    .line 185
    .line 186
    add-int/lit8 v14, v14, 0x1

    .line 187
    .line 188
    goto :goto_3

    .line 189
    :cond_8
    const/4 v5, 0x2

    .line 190
    if-ne v1, v5, :cond_9

    .line 191
    .line 192
    add-int/lit8 v15, v15, 0x1

    .line 193
    .line 194
    :cond_9
    :goto_3
    if-lez v12, :cond_d

    .line 195
    .line 196
    const/4 v1, 0x6

    .line 197
    if-ge v12, v1, :cond_d

    .line 198
    .line 199
    invoke-virtual {v0, v8, v4}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 200
    .line 201
    .line 202
    move-result v1

    .line 203
    invoke-static {v1}, Lw3/M;->g(I)I

    .line 204
    .line 205
    .line 206
    move-result v1

    .line 207
    if-ltz v1, :cond_b

    .line 208
    .line 209
    add-int/lit8 v13, v13, 0x1

    .line 210
    .line 211
    if-nez v1, :cond_a

    .line 212
    .line 213
    add-int/lit8 v14, v14, 0x1

    .line 214
    .line 215
    goto :goto_4

    .line 216
    :cond_a
    const/4 v5, 0x2

    .line 217
    if-ne v1, v5, :cond_b

    .line 218
    .line 219
    add-int/lit8 v15, v15, 0x1

    .line 220
    .line 221
    :cond_b
    :goto_4
    invoke-virtual {v0, v10, v4}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 222
    .line 223
    .line 224
    move-result v1

    .line 225
    invoke-static {v1}, Lw3/M;->g(I)I

    .line 226
    .line 227
    .line 228
    move-result v1

    .line 229
    if-ltz v1, :cond_d

    .line 230
    .line 231
    add-int/lit8 v13, v13, 0x1

    .line 232
    .line 233
    if-nez v1, :cond_c

    .line 234
    .line 235
    add-int/lit8 v14, v14, 0x1

    .line 236
    .line 237
    goto :goto_5

    .line 238
    :cond_c
    const/4 v5, 0x2

    .line 239
    if-ne v1, v5, :cond_d

    .line 240
    .line 241
    add-int/lit8 v15, v15, 0x1

    .line 242
    .line 243
    :cond_d
    :goto_5
    add-int/lit8 v12, v12, 0x1

    .line 244
    .line 245
    move/from16 v5, v18

    .line 246
    .line 247
    const/4 v4, 0x2

    .line 248
    const/4 v7, 0x0

    .line 249
    goto/16 :goto_1

    .line 250
    .line 251
    :cond_e
    move/from16 v18, v5

    .line 252
    .line 253
    const/4 v4, 0x0

    .line 254
    const/4 v5, 0x0

    .line 255
    const/4 v6, 0x0

    .line 256
    const/4 v7, 0x0

    .line 257
    :goto_6
    if-ge v4, v1, :cond_13

    .line 258
    .line 259
    int-to-float v8, v4

    .line 260
    const v9, 0x3f3851ec    # 0.72f

    .line 261
    .line 262
    .line 263
    mul-float v8, v8, v9

    .line 264
    .line 265
    int-to-float v10, v1

    .line 266
    const/high16 v12, 0x3f800000    # 1.0f

    .line 267
    .line 268
    sub-float/2addr v10, v12

    .line 269
    div-float/2addr v8, v10

    .line 270
    const v12, 0x3e0f5c29    # 0.14f

    .line 271
    .line 272
    .line 273
    add-float/2addr v8, v12

    .line 274
    mul-float v8, v8, v11

    .line 275
    .line 276
    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    .line 277
    .line 278
    .line 279
    move-result v8

    .line 280
    invoke-static {v3, v8}, Ljava/lang/Math;->min(II)I

    .line 281
    .line 282
    .line 283
    move-result v8

    .line 284
    const/4 v9, 0x0

    .line 285
    const v17, 0x3f3851ec    # 0.72f

    .line 286
    .line 287
    .line 288
    :goto_7
    if-ge v9, v1, :cond_12

    .line 289
    .line 290
    int-to-float v1, v9

    .line 291
    mul-float v1, v1, v17

    .line 292
    .line 293
    div-float/2addr v1, v10

    .line 294
    add-float/2addr v1, v12

    .line 295
    mul-float v1, v1, v18

    .line 296
    .line 297
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 298
    .line 299
    .line 300
    move-result v1

    .line 301
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    invoke-virtual {v0, v1, v8}, Landroid/graphics/Bitmap;->getPixel(II)I

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    invoke-static {v1}, Lw3/M;->g(I)I

    .line 310
    .line 311
    .line 312
    move-result v1

    .line 313
    if-ltz v1, :cond_f

    .line 314
    .line 315
    add-int/lit8 v5, v5, 0x1

    .line 316
    .line 317
    if-nez v1, :cond_10

    .line 318
    .line 319
    add-int/lit8 v6, v6, 0x1

    .line 320
    .line 321
    :cond_f
    const/4 v12, 0x2

    .line 322
    goto :goto_8

    .line 323
    :cond_10
    const/4 v12, 0x2

    .line 324
    if-ne v1, v12, :cond_11

    .line 325
    .line 326
    add-int/lit8 v7, v7, 0x1

    .line 327
    .line 328
    :cond_11
    :goto_8
    add-int/lit8 v9, v9, 0x1

    .line 329
    .line 330
    const/4 v1, 0x6

    .line 331
    const v12, 0x3e0f5c29    # 0.14f

    .line 332
    .line 333
    .line 334
    goto :goto_7

    .line 335
    :cond_12
    const/4 v12, 0x2

    .line 336
    add-int/lit8 v4, v4, 0x1

    .line 337
    .line 338
    const/4 v1, 0x6

    .line 339
    goto :goto_6

    .line 340
    :cond_13
    const/4 v12, 0x2

    .line 341
    const/4 v1, 0x0

    .line 342
    if-lez v13, :cond_14

    .line 343
    .line 344
    int-to-float v2, v14

    .line 345
    int-to-float v3, v13

    .line 346
    div-float/2addr v2, v3

    .line 347
    goto :goto_9

    .line 348
    :cond_14
    const/4 v2, 0x0

    .line 349
    :goto_9
    if-lez v13, :cond_15

    .line 350
    .line 351
    int-to-float v3, v15

    .line 352
    int-to-float v4, v13

    .line 353
    div-float/2addr v3, v4

    .line 354
    goto :goto_a

    .line 355
    :cond_15
    const/4 v3, 0x0

    .line 356
    :goto_a
    if-lez v5, :cond_16

    .line 357
    .line 358
    int-to-float v4, v6

    .line 359
    int-to-float v6, v5

    .line 360
    div-float/2addr v4, v6

    .line 361
    goto :goto_b

    .line 362
    :cond_16
    const/4 v4, 0x0

    .line 363
    :goto_b
    if-lez v5, :cond_17

    .line 364
    .line 365
    int-to-float v1, v7

    .line 366
    int-to-float v5, v5

    .line 367
    div-float/2addr v1, v5

    .line 368
    :cond_17
    const v5, 0x3ed70a3d    # 0.42f

    .line 369
    .line 370
    .line 371
    cmpl-float v2, v2, v5

    .line 372
    .line 373
    if-gez v2, :cond_1b

    .line 374
    .line 375
    const v2, 0x3eb851ec    # 0.36f

    .line 376
    .line 377
    .line 378
    cmpl-float v2, v4, v2

    .line 379
    .line 380
    if-ltz v2, :cond_18

    .line 381
    .line 382
    goto :goto_d

    .line 383
    :cond_18
    const v2, 0x3ef5c28f    # 0.48f

    .line 384
    .line 385
    .line 386
    cmpl-float v2, v3, v2

    .line 387
    .line 388
    if-gez v2, :cond_1a

    .line 389
    .line 390
    const/high16 v2, 0x3f000000    # 0.5f

    .line 391
    .line 392
    cmpl-float v1, v1, v2

    .line 393
    .line 394
    if-ltz v1, :cond_19

    .line 395
    .line 396
    goto :goto_c

    .line 397
    :cond_19
    const/4 v1, 0x1

    .line 398
    goto :goto_e

    .line 399
    :cond_1a
    :goto_c
    const/4 v1, 0x2

    .line 400
    goto :goto_e

    .line 401
    :cond_1b
    :goto_d
    const/4 v1, 0x0

    .line 402
    :goto_e
    sget-object v2, Lw3/M;->y:Ljava/lang/Object;

    .line 403
    .line 404
    monitor-enter v2

    .line 405
    :try_start_1
    sget-object v3, Lw3/M;->z:Ljava/util/WeakHashMap;

    .line 406
    .line 407
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 408
    .line 409
    .line 410
    move-result-object v4

    .line 411
    invoke-virtual {v3, v0, v4}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 412
    .line 413
    .line 414
    monitor-exit v2

    .line 415
    return v1

    .line 416
    :catchall_1
    move-exception v0

    .line 417
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 418
    throw v0

    .line 419
    :goto_f
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 420
    throw v0

    .line 421
    :goto_10
    return v16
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

.method public static g(I)I
    .locals 4

    .line 1
    invoke-static {p0}, Landroid/graphics/Color;->alpha(I)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xa0

    .line 6
    .line 7
    if-ge v0, v1, :cond_0

    .line 8
    .line 9
    const/4 p0, -0x1

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    invoke-static {v1, p0}, Ljava/lang/Math;->max(II)I

    .line 24
    .line 25
    .line 26
    move-result v2

    .line 27
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    invoke-static {v1, p0}, Ljava/lang/Math;->min(II)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    sub-int/2addr v2, v3

    .line 40
    const v3, 0x3e59b3d0    # 0.2126f

    .line 41
    .line 42
    .line 43
    int-to-float v0, v0

    .line 44
    mul-float v0, v0, v3

    .line 45
    .line 46
    const v3, 0x3f371759    # 0.7152f

    .line 47
    .line 48
    .line 49
    int-to-float v1, v1

    .line 50
    mul-float v1, v1, v3

    .line 51
    .line 52
    add-float/2addr v1, v0

    .line 53
    const v0, 0x3d93dd98    # 0.0722f

    .line 54
    .line 55
    .line 56
    int-to-float p0, p0

    .line 57
    mul-float p0, p0, v0

    .line 58
    .line 59
    add-float/2addr p0, v1

    .line 60
    const/high16 v0, 0x434c0000    # 204.0f

    .line 61
    .line 62
    cmpl-float v0, p0, v0

    .line 63
    .line 64
    if-ltz v0, :cond_1

    .line 65
    .line 66
    const/16 v0, 0x2a

    .line 67
    .line 68
    if-gt v2, v0, :cond_1

    .line 69
    .line 70
    const/4 p0, 0x0

    .line 71
    return p0

    .line 72
    :cond_1
    const/high16 v0, 0x42800000    # 64.0f

    .line 73
    .line 74
    cmpg-float p0, p0, v0

    .line 75
    .line 76
    if-gtz p0, :cond_2

    .line 77
    .line 78
    const/16 p0, 0x38

    .line 79
    .line 80
    if-gt v2, p0, :cond_2

    .line 81
    .line 82
    const/4 p0, 0x2

    .line 83
    return p0

    .line 84
    :cond_2
    const/4 p0, 0x1

    .line 85
    return p0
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

.method public static h()V
    .locals 2

    .line 1
    invoke-static {}, Lw3/M;->u()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    sget-object v0, Lw3/M;->A:Ljava/lang/Object;

    .line 8
    .line 9
    monitor-enter v0

    .line 10
    :try_start_0
    sget-object v1, Lw3/M;->B:Ljava/util/WeakHashMap;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->clear()V

    .line 13
    .line 14
    .line 15
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 16
    sget-object v1, Lw3/M;->D:Landroid/util/LruCache;

    .line 17
    .line 18
    monitor-enter v1

    .line 19
    :try_start_1
    invoke-virtual {v1}, Landroid/util/LruCache;->evictAll()V

    .line 20
    .line 21
    .line 22
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    sget-object v0, Lw3/M;->C:Ljava/lang/ThreadLocal;

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->remove()V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception v0

    .line 30
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    throw v0

    .line 32
    :catchall_1
    move-exception v1

    .line 33
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 34
    throw v1

    .line 35
    :cond_0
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

.method public static i()V
    .locals 4

    .line 1
    invoke-static {}, Lw3/M;->u()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lw3/M;->K()Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x3

    .line 10
    if-eq v0, v2, :cond_0

    .line 11
    .line 12
    sget-object v2, Lw3/M;->L:Ljava/lang/Object;

    .line 13
    .line 14
    monitor-enter v2

    .line 15
    :try_start_0
    sget-object v3, Lw3/M;->M:Ljava/util/WeakHashMap;

    .line 16
    .line 17
    invoke-virtual {v3}, Ljava/util/WeakHashMap;->clear()V

    .line 18
    .line 19
    .line 20
    monitor-exit v2

    .line 21
    goto :goto_0

    .line 22
    :catchall_0
    move-exception v0

    .line 23
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    throw v0

    .line 25
    :cond_0
    :goto_0
    const/4 v2, 0x2

    .line 26
    if-eq v0, v2, :cond_1

    .line 27
    .line 28
    sget-object v0, Lw3/M;->I:Ljava/lang/Object;

    .line 29
    .line 30
    monitor-enter v0

    .line 31
    :try_start_1
    sget-object v2, Lw3/M;->J:Ljava/util/WeakHashMap;

    .line 32
    .line 33
    invoke-virtual {v2}, Ljava/util/WeakHashMap;->clear()V

    .line 34
    .line 35
    .line 36
    monitor-exit v0

    .line 37
    goto :goto_1

    .line 38
    :catchall_1
    move-exception v1

    .line 39
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 40
    throw v1

    .line 41
    :cond_1
    :goto_1
    if-nez v1, :cond_2

    .line 42
    .line 43
    sget-object v0, Lw3/M;->N:Ljava/lang/Object;

    .line 44
    .line 45
    monitor-enter v0

    .line 46
    :try_start_2
    sget-object v1, Lw3/M;->O:Ljava/util/WeakHashMap;

    .line 47
    .line 48
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->clear()V

    .line 49
    .line 50
    .line 51
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 52
    sget-object v1, Lw3/M;->R:Landroid/util/LruCache;

    .line 53
    .line 54
    monitor-enter v1

    .line 55
    :try_start_3
    invoke-virtual {v1}, Landroid/util/LruCache;->evictAll()V

    .line 56
    .line 57
    .line 58
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 59
    sget-object v0, Lw3/M;->H:Landroid/util/LruCache;

    .line 60
    .line 61
    monitor-enter v0

    .line 62
    :try_start_4
    invoke-virtual {v0}, Landroid/util/LruCache;->evictAll()V

    .line 63
    .line 64
    .line 65
    monitor-exit v0

    .line 66
    return-void

    .line 67
    :catchall_2
    move-exception v1

    .line 68
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 69
    throw v1

    .line 70
    :catchall_3
    move-exception v0

    .line 71
    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 72
    throw v0

    .line 73
    :catchall_4
    move-exception v1

    .line 74
    :try_start_6
    monitor-exit v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 75
    throw v1

    .line 76
    :cond_2
    return-void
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

.method public static j(Landroid/graphics/Canvas;IZ)V
    .locals 4

    .line 1
    if-lez p1, :cond_3

    .line 2
    .line 3
    invoke-static {}, Lw3/b;->q()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_3

    .line 10
    :cond_0
    int-to-long v0, p1

    .line 11
    const/4 v2, 0x1

    .line 12
    shl-long/2addr v0, v2

    .line 13
    if-eqz p2, :cond_1

    .line 14
    .line 15
    const-wide/16 v2, 0x1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const-wide/16 v2, 0x0

    .line 19
    .line 20
    :goto_0
    or-long/2addr v0, v2

    .line 21
    sget-object v2, Lw3/M;->R:Landroid/util/LruCache;

    .line 22
    .line 23
    monitor-enter v2

    .line 24
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object v3

    .line 28
    invoke-virtual {v2, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    check-cast v3, Lw3/L;

    .line 33
    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    new-instance v3, Lw3/L;

    .line 37
    .line 38
    invoke-direct {v3, p1, p2}, Lw3/L;-><init>(IZ)V

    .line 39
    .line 40
    .line 41
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 42
    .line 43
    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v2, p1, v3}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    goto :goto_1

    .line 49
    :catchall_0
    move-exception p0

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    :goto_1
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    iget-object p1, v3, Lw3/L;->a:Landroid/graphics/Path;

    .line 53
    .line 54
    if-eqz p1, :cond_3

    .line 55
    .line 56
    iget-object p2, v3, Lw3/L;->c:Landroid/graphics/Paint;

    .line 57
    .line 58
    invoke-virtual {p0, p1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, v3, Lw3/L;->b:Landroid/graphics/Path;

    .line 62
    .line 63
    iget-object p2, v3, Lw3/L;->d:Landroid/graphics/Paint;

    .line 64
    .line 65
    invoke-virtual {p0, p1, p2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :goto_2
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 70
    throw p0

    .line 71
    :cond_3
    :goto_3
    return-void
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

.method public static k(Landroid/graphics/Canvas;Landroid/graphics/Rect;I)V
    .locals 5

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
    if-lez v0, :cond_4

    .line 10
    .line 11
    if-lez v1, :cond_4

    .line 12
    .line 13
    invoke-static {p2}, Landroid/graphics/Color;->alpha(I)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    invoke-static {v0, v1}, Lw3/M;->z(II)Lw3/K;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_4

    .line 25
    .line 26
    iget-object v1, v0, Lw3/K;->b:Landroid/graphics/Bitmap;

    .line 27
    .line 28
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    sget-object v1, Lw3/M;->t0:LJ4/b;

    .line 36
    .line 37
    invoke-virtual {v1}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    check-cast v1, Landroid/graphics/Paint;

    .line 42
    .line 43
    if-nez v1, :cond_2

    .line 44
    .line 45
    goto :goto_2

    .line 46
    :cond_2
    sget-object v2, Lw3/M;->q0:Ljava/lang/Object;

    .line 47
    .line 48
    monitor-enter v2

    .line 49
    :try_start_0
    sget-object v3, Lw3/M;->s0:Landroid/graphics/PorterDuffColorFilter;

    .line 50
    .line 51
    if-eqz v3, :cond_3

    .line 52
    .line 53
    sget v4, Lw3/M;->r0:I

    .line 54
    .line 55
    if-ne v4, p2, :cond_3

    .line 56
    .line 57
    monitor-exit v2

    .line 58
    goto :goto_0

    .line 59
    :catchall_0
    move-exception p0

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    new-instance v3, Landroid/graphics/PorterDuffColorFilter;

    .line 62
    .line 63
    sget-object v4, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 64
    .line 65
    invoke-direct {v3, p2, v4}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 66
    .line 67
    .line 68
    sput p2, Lw3/M;->r0:I

    .line 69
    .line 70
    sput-object v3, Lw3/M;->s0:Landroid/graphics/PorterDuffColorFilter;

    .line 71
    .line 72
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 73
    :goto_0
    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 74
    .line 75
    .line 76
    iget-object p2, v0, Lw3/K;->b:Landroid/graphics/Bitmap;

    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    invoke-virtual {p0, p2, v0, p1, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 80
    .line 81
    .line 82
    return-void

    .line 83
    :goto_1
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 84
    throw p0

    .line 85
    :cond_4
    :goto_2
    return-void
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

.method public static l(Landroid/content/Context;)V
    .locals 1

    .line 1
    sget-boolean v0, Lw3/M;->n:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    invoke-static {p0}, Lw3/M;->I(Landroid/content/Context;)V

    .line 8
    .line 9
    .line 10
    :cond_0
    return-void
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

.method public static m(I)V
    .locals 1

    .line 1
    sget-object v0, Lw3/M;->j0:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    invoke-static {p0}, Lw3/M;->n(I)V

    .line 5
    .line 6
    .line 7
    monitor-exit v0

    .line 8
    return-void

    .line 9
    :catchall_0
    move-exception p0

    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    throw p0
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

.method public static n(I)V
    .locals 1

    .line 1
    sget-boolean v0, Lw3/M;->l0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget v0, Lw3/M;->k0:I

    .line 6
    .line 7
    if-ne v0, p0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    sput p0, Lw3/M;->k0:I

    .line 11
    .line 12
    invoke-static {p0}, Lw3/M;->e(I)Landroid/graphics/ColorMatrixColorFilter;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    sput-object v0, Lw3/M;->m0:Landroid/graphics/ColorMatrixColorFilter;

    .line 17
    .line 18
    invoke-static {p0}, Lw3/M;->c(I)Landroid/graphics/ColorMatrixColorFilter;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lw3/M;->n0:Landroid/graphics/ColorMatrixColorFilter;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-static {p0, v0}, Lw3/M;->d(IZ)Landroid/graphics/ColorMatrixColorFilter;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    sput-object v0, Lw3/M;->o0:Landroid/graphics/ColorMatrixColorFilter;

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    invoke-static {p0, v0}, Lw3/M;->d(IZ)Landroid/graphics/ColorMatrixColorFilter;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    sput-object p0, Lw3/M;->p0:Landroid/graphics/ColorMatrixColorFilter;

    .line 37
    .line 38
    sput-boolean v0, Lw3/M;->l0:Z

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
    .line 108
.end method

.method public static o(Landroid/content/Context;)Z
    .locals 12

    .line 1
    sget-object v0, Lw3/M;->t:LJ4/b;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [I

    .line 8
    .line 9
    const/4 v1, 0x1

    .line 10
    const/4 v2, 0x0

    .line 11
    if-eqz v0, :cond_6

    .line 12
    .line 13
    sget-object v3, Lcom/anagh/weather/network/n;->a:Ljava/lang/Object;

    .line 14
    .line 15
    array-length v3, v0

    .line 16
    const/4 v4, 0x2

    .line 17
    if-ge v3, v4, :cond_0

    .line 18
    .line 19
    goto/16 :goto_4

    .line 20
    .line 21
    :cond_0
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    sget-boolean v4, Lcom/anagh/weather/network/n;->b:Z

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    sget-object v4, Lcom/anagh/weather/network/n;->f:Ljava/lang/String;

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-eqz v4, :cond_1

    .line 40
    .line 41
    sget-boolean p0, Lcom/anagh/weather/network/n;->c:Z

    .line 42
    .line 43
    if-eqz p0, :cond_6

    .line 44
    .line 45
    sget p0, Lcom/anagh/weather/network/n;->d:I

    .line 46
    .line 47
    aput p0, v0, v2

    .line 48
    .line 49
    sget p0, Lcom/anagh/weather/network/n;->e:I

    .line 50
    .line 51
    aput p0, v0, v1

    .line 52
    .line 53
    goto :goto_2

    .line 54
    :cond_1
    sget-object v4, Lcom/anagh/weather/network/n;->m:Ljava/lang/Object;

    .line 55
    .line 56
    monitor-enter v4

    .line 57
    :try_start_0
    sget-object v5, Lcom/anagh/weather/network/n;->n:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 58
    .line 59
    const-wide/16 v6, 0x0

    .line 60
    .line 61
    if-eqz v5, :cond_2

    .line 62
    .line 63
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getSys()Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;

    .line 64
    .line 65
    .line 66
    move-result-object v5

    .line 67
    if-eqz v5, :cond_2

    .line 68
    .line 69
    sget-object v5, Lcom/anagh/weather/network/n;->n:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 70
    .line 71
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getSys()Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;->getSunrise()J

    .line 76
    .line 77
    .line 78
    move-result-wide v8

    .line 79
    sget-object v5, Lcom/anagh/weather/network/n;->n:Lcom/anagh/weather/model/openweathermodel/CurrentResponse;

    .line 80
    .line 81
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse;->getSys()Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;

    .line 82
    .line 83
    .line 84
    move-result-object v5

    .line 85
    invoke-virtual {v5}, Lcom/anagh/weather/model/openweathermodel/CurrentResponse$Sys;->getSunset()J

    .line 86
    .line 87
    .line 88
    move-result-wide v10

    .line 89
    goto :goto_0

    .line 90
    :catchall_0
    move-exception p0

    .line 91
    goto :goto_3

    .line 92
    :cond_2
    move-wide v8, v6

    .line 93
    move-wide v10, v8

    .line 94
    :goto_0
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 95
    cmp-long v4, v8, v6

    .line 96
    .line 97
    if-lez v4, :cond_3

    .line 98
    .line 99
    cmp-long v4, v10, v6

    .line 100
    .line 101
    if-gtz v4, :cond_4

    .line 102
    .line 103
    :cond_3
    if-eqz p0, :cond_4

    .line 104
    .line 105
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 106
    .line 107
    .line 108
    move-result-object p0

    .line 109
    invoke-static {p0}, Lcom/anagh/weather/network/n;->o(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 110
    .line 111
    .line 112
    move-result-object p0

    .line 113
    const-string v4, "cached_sunrise_ms"

    .line 114
    .line 115
    invoke-interface {p0, v4, v6, v7}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 116
    .line 117
    .line 118
    move-result-wide v8

    .line 119
    const-string v4, "cached_sunset_ms"

    .line 120
    .line 121
    invoke-interface {p0, v4, v6, v7}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    .line 122
    .line 123
    .line 124
    move-result-wide v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 125
    goto :goto_1

    .line 126
    :catchall_1
    nop

    .line 127
    :cond_4
    :goto_1
    cmp-long p0, v8, v6

    .line 128
    .line 129
    if-lez p0, :cond_5

    .line 130
    .line 131
    cmp-long p0, v10, v6

    .line 132
    .line 133
    if-lez p0, :cond_5

    .line 134
    .line 135
    invoke-static {v8, v9, v10, v11}, Lcom/anagh/weather/network/n;->c(JJ)V

    .line 136
    .line 137
    .line 138
    sget-boolean p0, Lcom/anagh/weather/network/n;->c:Z

    .line 139
    .line 140
    if-eqz p0, :cond_5

    .line 141
    .line 142
    sget p0, Lcom/anagh/weather/network/n;->d:I

    .line 143
    .line 144
    aput p0, v0, v2

    .line 145
    .line 146
    sget p0, Lcom/anagh/weather/network/n;->e:I

    .line 147
    .line 148
    aput p0, v0, v1

    .line 149
    .line 150
    :goto_2
    aget p0, v0, v2

    .line 151
    .line 152
    aget v0, v0, v1

    .line 153
    .line 154
    goto :goto_5

    .line 155
    :cond_5
    sget-object p0, Lcom/anagh/weather/network/n;->a:Ljava/lang/Object;

    .line 156
    .line 157
    monitor-enter p0

    .line 158
    :try_start_2
    sput-boolean v1, Lcom/anagh/weather/network/n;->b:Z

    .line 159
    .line 160
    sput-boolean v2, Lcom/anagh/weather/network/n;->c:Z

    .line 161
    .line 162
    sput-object v3, Lcom/anagh/weather/network/n;->f:Ljava/lang/String;

    .line 163
    .line 164
    monitor-exit p0

    .line 165
    goto :goto_4

    .line 166
    :catchall_2
    move-exception v0

    .line 167
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 168
    throw v0

    .line 169
    :goto_3
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 170
    throw p0

    .line 171
    :cond_6
    :goto_4
    const/16 p0, 0x168

    .line 172
    .line 173
    const/16 v0, 0x438

    .line 174
    .line 175
    :goto_5
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    const/16 v4, 0xb

    .line 180
    .line 181
    invoke-virtual {v3, v4}, Ljava/util/Calendar;->get(I)I

    .line 182
    .line 183
    .line 184
    move-result v4

    .line 185
    mul-int/lit8 v4, v4, 0x3c

    .line 186
    .line 187
    const/16 v5, 0xc

    .line 188
    .line 189
    invoke-virtual {v3, v5}, Ljava/util/Calendar;->get(I)I

    .line 190
    .line 191
    .line 192
    move-result v3

    .line 193
    add-int/2addr v3, v4

    .line 194
    if-lt v3, p0, :cond_8

    .line 195
    .line 196
    if-lt v3, v0, :cond_7

    .line 197
    .line 198
    goto :goto_6

    .line 199
    :cond_7
    const/4 v1, 0x0

    .line 200
    :cond_8
    :goto_6
    return v1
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

.method public static p(Landroid/graphics/Bitmap;)Landroid/graphics/ColorMatrixColorFilter;
    .locals 2

    .line 1
    invoke-static {}, Lw3/M;->u()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x2

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    const/4 p0, 0x0

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-static {p0}, Lw3/M;->f(Landroid/graphics/Bitmap;)I

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    sget v0, Lw3/M;->u:I

    .line 15
    .line 16
    invoke-static {p0, v0}, Lw3/M;->B(II)Landroid/graphics/ColorMatrixColorFilter;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    return-object p0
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

.method public static q(Landroid/graphics/Bitmap;I)Landroid/graphics/ColorMatrixColorFilter;
    .locals 0

    .line 1
    invoke-static {p0}, Lw3/M;->f(Landroid/graphics/Bitmap;)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p1}, Lw3/M;->H(I)I

    .line 6
    .line 7
    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1}, Lw3/M;->B(II)Landroid/graphics/ColorMatrixColorFilter;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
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

.method public static r(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 27

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    if-eqz v1, :cond_26

    .line 4
    .line 5
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto/16 :goto_10

    .line 12
    .line 13
    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v2, 0x1a

    .line 16
    .line 17
    if-lt v0, v2, :cond_1

    .line 18
    .line 19
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    invoke-static {}, LD/l;->g()Landroid/graphics/Bitmap$Config;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    if-ne v0, v2, :cond_1

    .line 28
    .line 29
    goto/16 :goto_e

    .line 30
    .line 31
    :cond_1
    invoke-static {}, Lw3/b;->q()Z

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    invoke-static {v1}, Lw3/b;->l(Landroid/graphics/Bitmap;)Lw3/a;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0}, Lw3/a;->a()Z

    .line 44
    .line 45
    .line 46
    move-result v2

    .line 47
    if-eqz v2, :cond_2

    .line 48
    .line 49
    invoke-static {v1, v0}, Lw3/M;->x(Landroid/graphics/Bitmap;Lw3/a;)Landroid/graphics/Bitmap;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    return-object v0

    .line 54
    :cond_2
    invoke-static {v1}, Lw3/M;->f(Landroid/graphics/Bitmap;)I

    .line 55
    .line 56
    .line 57
    move-result v0

    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    goto/16 :goto_e

    .line 61
    .line 62
    :cond_3
    sget-object v2, Lw3/M;->A:Ljava/lang/Object;

    .line 63
    .line 64
    monitor-enter v2

    .line 65
    :try_start_0
    sget-object v0, Lw3/M;->B:Ljava/util/WeakHashMap;

    .line 66
    .line 67
    invoke-virtual {v0, v1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Landroid/graphics/Bitmap;

    .line 72
    .line 73
    if-eqz v0, :cond_4

    .line 74
    .line 75
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 76
    .line 77
    .line 78
    move-result v3

    .line 79
    if-nez v3, :cond_4

    .line 80
    .line 81
    monitor-exit v2

    .line 82
    return-object v0

    .line 83
    :catchall_0
    move-exception v0

    .line 84
    goto/16 :goto_f

    .line 85
    .line 86
    :cond_4
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 87
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 88
    .line 89
    .line 90
    move-result v4

    .line 91
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 92
    .line 93
    .line 94
    move-result v7

    .line 95
    if-lez v4, :cond_25

    .line 96
    .line 97
    if-gtz v7, :cond_5

    .line 98
    .line 99
    goto/16 :goto_e

    .line 100
    .line 101
    :cond_5
    mul-int v0, v4, v7

    .line 102
    .line 103
    invoke-static {v0}, Lw3/M;->M(I)[I

    .line 104
    .line 105
    .line 106
    move-result-object v2

    .line 107
    :try_start_1
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_6

    .line 112
    .line 113
    goto/16 :goto_e

    .line 114
    .line 115
    :cond_6
    const/4 v6, 0x0

    .line 116
    const/4 v3, 0x0

    .line 117
    const/4 v5, 0x0

    .line 118
    move v8, v7

    .line 119
    move v7, v4

    .line 120
    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 121
    .line 122
    .line 123
    sget v3, Lw3/M;->S:I

    .line 124
    .line 125
    invoke-static {v3}, Landroid/graphics/Color;->red(I)I

    .line 126
    .line 127
    .line 128
    move-result v3

    .line 129
    sget v5, Lw3/M;->S:I

    .line 130
    .line 131
    invoke-static {v5}, Landroid/graphics/Color;->green(I)I

    .line 132
    .line 133
    .line 134
    move-result v5

    .line 135
    sget v6, Lw3/M;->S:I

    .line 136
    .line 137
    invoke-static {v6}, Landroid/graphics/Color;->blue(I)I

    .line 138
    .line 139
    .line 140
    move-result v6

    .line 141
    shl-int/lit8 v7, v3, 0x10

    .line 142
    .line 143
    shl-int/lit8 v9, v5, 0x8

    .line 144
    .line 145
    or-int/2addr v7, v9

    .line 146
    or-int/2addr v7, v6

    .line 147
    int-to-float v3, v3

    .line 148
    const/high16 v9, 0x437f0000    # 255.0f

    .line 149
    .line 150
    sub-float v10, v9, v3

    .line 151
    .line 152
    int-to-float v5, v5

    .line 153
    sub-float v11, v9, v5

    .line 154
    .line 155
    int-to-float v6, v6

    .line 156
    sub-float/2addr v9, v6

    .line 157
    const/4 v13, 0x0

    .line 158
    :goto_0
    if-ge v13, v0, :cond_24

    .line 159
    .line 160
    aget v14, v2, v13

    .line 161
    .line 162
    ushr-int/lit8 v15, v14, 0x18

    .line 163
    .line 164
    const/16 v12, 0xa

    .line 165
    .line 166
    if-ge v15, v12, :cond_7

    .line 167
    .line 168
    move/from16 v16, v0

    .line 169
    .line 170
    move-object/from16 v17, v2

    .line 171
    .line 172
    :goto_1
    move/from16 v19, v3

    .line 173
    .line 174
    move/from16 v20, v4

    .line 175
    .line 176
    move/from16 v21, v5

    .line 177
    .line 178
    goto/16 :goto_d

    .line 179
    .line 180
    :cond_7
    shr-int/lit8 v12, v14, 0x10

    .line 181
    .line 182
    move/from16 v16, v0

    .line 183
    .line 184
    const/16 v0, 0xff

    .line 185
    .line 186
    and-int/2addr v12, v0

    .line 187
    move-object/from16 v17, v2

    .line 188
    .line 189
    shr-int/lit8 v2, v14, 0x8

    .line 190
    .line 191
    and-int/2addr v2, v0

    .line 192
    and-int/lit16 v14, v14, 0xff

    .line 193
    .line 194
    const/16 v0, 0xf9

    .line 195
    .line 196
    if-lt v12, v0, :cond_8

    .line 197
    .line 198
    if-lt v2, v0, :cond_8

    .line 199
    .line 200
    if-lt v14, v0, :cond_8

    .line 201
    .line 202
    shl-int/lit8 v0, v15, 0x18

    .line 203
    .line 204
    or-int/2addr v0, v7

    .line 205
    aput v0, v17, v13

    .line 206
    .line 207
    goto :goto_1

    .line 208
    :cond_8
    if-lt v12, v2, :cond_9

    .line 209
    .line 210
    if-lt v12, v14, :cond_a

    .line 211
    .line 212
    move v0, v12

    .line 213
    goto :goto_2

    .line 214
    :cond_9
    if-lt v2, v14, :cond_a

    .line 215
    .line 216
    move v0, v2

    .line 217
    goto :goto_2

    .line 218
    :cond_a
    move v0, v14

    .line 219
    :goto_2
    if-gt v12, v2, :cond_b

    .line 220
    .line 221
    if-gt v12, v14, :cond_c

    .line 222
    .line 223
    move/from16 v18, v0

    .line 224
    .line 225
    move/from16 v19, v3

    .line 226
    .line 227
    move v0, v12

    .line 228
    goto :goto_3

    .line 229
    :cond_b
    if-gt v2, v14, :cond_c

    .line 230
    .line 231
    move/from16 v18, v0

    .line 232
    .line 233
    move v0, v2

    .line 234
    move/from16 v19, v3

    .line 235
    .line 236
    goto :goto_3

    .line 237
    :cond_c
    move/from16 v18, v0

    .line 238
    .line 239
    move/from16 v19, v3

    .line 240
    .line 241
    move v0, v14

    .line 242
    :goto_3
    sub-int v3, v18, v0

    .line 243
    .line 244
    mul-int/lit8 v18, v12, 0x36

    .line 245
    .line 246
    move/from16 v20, v4

    .line 247
    .line 248
    mul-int/lit16 v4, v2, 0xb7

    .line 249
    .line 250
    add-int v4, v4, v18

    .line 251
    .line 252
    mul-int/lit8 v18, v14, 0x13

    .line 253
    .line 254
    add-int v18, v18, v4

    .line 255
    .line 256
    shr-int/lit8 v4, v18, 0x8

    .line 257
    .line 258
    move/from16 v21, v5

    .line 259
    .line 260
    const/16 v23, 0x0

    .line 261
    .line 262
    const/high16 v24, 0x3f000000    # 0.5f

    .line 263
    .line 264
    const/high16 v25, 0x3f800000    # 1.0f

    .line 265
    .line 266
    const/16 v5, 0x10

    .line 267
    .line 268
    if-gt v3, v5, :cond_1b

    .line 269
    .line 270
    const/16 v5, 0x4b

    .line 271
    .line 272
    if-lt v4, v5, :cond_d

    .line 273
    .line 274
    const/16 v5, 0xc

    .line 275
    .line 276
    if-le v3, v5, :cond_d

    .line 277
    .line 278
    goto/16 :goto_8

    .line 279
    .line 280
    :cond_d
    const/16 v0, 0xa5

    .line 281
    .line 282
    if-gt v4, v0, :cond_10

    .line 283
    .line 284
    shr-int/lit8 v0, v18, 0xa

    .line 285
    .line 286
    rsub-int v0, v0, 0xf5

    .line 287
    .line 288
    const/16 v2, 0xb9

    .line 289
    .line 290
    if-ge v0, v2, :cond_e

    .line 291
    .line 292
    const/16 v0, 0xb9

    .line 293
    .line 294
    :cond_e
    add-int/lit8 v2, v0, 0x2

    .line 295
    .line 296
    const/16 v3, 0xff

    .line 297
    .line 298
    if-le v2, v3, :cond_f

    .line 299
    .line 300
    const/16 v2, 0xff

    .line 301
    .line 302
    :cond_f
    shl-int/lit8 v3, v15, 0x18

    .line 303
    .line 304
    shl-int/lit8 v4, v0, 0x10

    .line 305
    .line 306
    or-int/2addr v3, v4

    .line 307
    shl-int/lit8 v0, v0, 0x8

    .line 308
    .line 309
    or-int/2addr v0, v3

    .line 310
    or-int/2addr v0, v2

    .line 311
    aput v0, v17, v13

    .line 312
    .line 313
    goto/16 :goto_d

    .line 314
    .line 315
    :cond_10
    const/16 v0, 0xeb

    .line 316
    .line 317
    if-lt v4, v0, :cond_11

    .line 318
    .line 319
    shl-int/lit8 v0, v15, 0x18

    .line 320
    .line 321
    or-int/2addr v0, v7

    .line 322
    aput v0, v17, v13

    .line 323
    .line 324
    goto/16 :goto_d

    .line 325
    .line 326
    :cond_11
    rsub-int v0, v4, 0xeb

    .line 327
    .line 328
    int-to-float v0, v0

    .line 329
    const v2, 0x3c6a0ea1

    .line 330
    .line 331
    .line 332
    mul-float v0, v0, v2

    .line 333
    .line 334
    cmpg-float v2, v0, v23

    .line 335
    .line 336
    if-gez v2, :cond_12

    .line 337
    .line 338
    const/4 v0, 0x0

    .line 339
    goto :goto_4

    .line 340
    :cond_12
    cmpl-float v2, v0, v25

    .line 341
    .line 342
    if-lez v2, :cond_13

    .line 343
    .line 344
    const/high16 v0, 0x3f800000    # 1.0f

    .line 345
    .line 346
    :cond_13
    :goto_4
    mul-float v2, v0, v0

    .line 347
    .line 348
    const/high16 v3, 0x40400000    # 3.0f

    .line 349
    .line 350
    const/high16 v5, 0x40000000    # 2.0f

    .line 351
    .line 352
    invoke-static {v0, v5, v3, v2}, Lk0/a;->j(FFFF)F

    .line 353
    .line 354
    .line 355
    move-result v0

    .line 356
    sub-float v25, v25, v0

    .line 357
    .line 358
    int-to-float v2, v4

    .line 359
    const/high16 v3, 0x3e800000    # 0.25f

    .line 360
    .line 361
    mul-float v2, v2, v3

    .line 362
    .line 363
    const/high16 v3, 0x43750000    # 245.0f

    .line 364
    .line 365
    sub-float/2addr v3, v2

    .line 366
    const/high16 v2, 0x43390000    # 185.0f

    .line 367
    .line 368
    cmpg-float v4, v3, v2

    .line 369
    .line 370
    if-gez v4, :cond_14

    .line 371
    .line 372
    const/high16 v3, 0x43390000    # 185.0f

    .line 373
    .line 374
    :cond_14
    mul-float v2, v19, v25

    .line 375
    .line 376
    mul-float v4, v3, v0

    .line 377
    .line 378
    add-float/2addr v2, v4

    .line 379
    add-float v2, v2, v24

    .line 380
    .line 381
    float-to-int v2, v2

    .line 382
    mul-float v5, v21, v25

    .line 383
    .line 384
    add-float/2addr v5, v4

    .line 385
    add-float v5, v5, v24

    .line 386
    .line 387
    float-to-int v4, v5

    .line 388
    mul-float v25, v25, v6

    .line 389
    .line 390
    const/high16 v26, 0x40000000    # 2.0f

    .line 391
    .line 392
    add-float v3, v3, v26

    .line 393
    .line 394
    mul-float v3, v3, v0

    .line 395
    .line 396
    add-float v3, v3, v25

    .line 397
    .line 398
    add-float v3, v3, v24

    .line 399
    .line 400
    float-to-int v0, v3

    .line 401
    if-gez v2, :cond_15

    .line 402
    .line 403
    const/4 v2, 0x0

    .line 404
    const/16 v3, 0xff

    .line 405
    .line 406
    goto :goto_5

    .line 407
    :cond_15
    const/16 v3, 0xff

    .line 408
    .line 409
    if-le v2, v3, :cond_16

    .line 410
    .line 411
    const/16 v2, 0xff

    .line 412
    .line 413
    :cond_16
    :goto_5
    if-gez v4, :cond_17

    .line 414
    .line 415
    const/4 v4, 0x0

    .line 416
    goto :goto_6

    .line 417
    :cond_17
    if-le v4, v3, :cond_18

    .line 418
    .line 419
    const/16 v4, 0xff

    .line 420
    .line 421
    :cond_18
    :goto_6
    if-gez v0, :cond_19

    .line 422
    .line 423
    const/4 v0, 0x0

    .line 424
    goto :goto_7

    .line 425
    :cond_19
    if-le v0, v3, :cond_1a

    .line 426
    .line 427
    const/16 v0, 0xff

    .line 428
    .line 429
    :cond_1a
    :goto_7
    shl-int/lit8 v3, v15, 0x18

    .line 430
    .line 431
    const/16 v22, 0x10

    .line 432
    .line 433
    shl-int/lit8 v2, v2, 0x10

    .line 434
    .line 435
    or-int/2addr v2, v3

    .line 436
    shl-int/lit8 v3, v4, 0x8

    .line 437
    .line 438
    or-int/2addr v2, v3

    .line 439
    or-int/2addr v0, v2

    .line 440
    aput v0, v17, v13

    .line 441
    .line 442
    goto :goto_d

    .line 443
    :cond_1b
    :goto_8
    rsub-int v0, v0, 0xf9

    .line 444
    .line 445
    int-to-float v0, v0

    .line 446
    const v3, 0x3bfc0fc1

    .line 447
    .line 448
    .line 449
    mul-float v0, v0, v3

    .line 450
    .line 451
    cmpg-float v3, v0, v23

    .line 452
    .line 453
    if-gtz v3, :cond_1c

    .line 454
    .line 455
    goto :goto_9

    .line 456
    :cond_1c
    cmpl-float v3, v0, v25

    .line 457
    .line 458
    if-ltz v3, :cond_1d

    .line 459
    .line 460
    const/high16 v23, 0x3f800000    # 1.0f

    .line 461
    .line 462
    goto :goto_9

    .line 463
    :cond_1d
    mul-float v3, v0, v0

    .line 464
    .line 465
    const/high16 v4, 0x40400000    # 3.0f

    .line 466
    .line 467
    const/high16 v5, 0x40000000    # 2.0f

    .line 468
    .line 469
    invoke-static {v0, v5, v4, v3}, Lk0/a;->j(FFFF)F

    .line 470
    .line 471
    .line 472
    move-result v23

    .line 473
    :goto_9
    sub-float v25, v25, v23

    .line 474
    .line 475
    int-to-float v0, v12

    .line 476
    mul-float v3, v25, v10

    .line 477
    .line 478
    sub-float/2addr v0, v3

    .line 479
    add-float v0, v0, v24

    .line 480
    .line 481
    float-to-int v3, v0

    .line 482
    int-to-float v0, v2

    .line 483
    mul-float v2, v25, v11

    .line 484
    .line 485
    sub-float/2addr v0, v2

    .line 486
    add-float v0, v0, v24

    .line 487
    .line 488
    float-to-int v0, v0

    .line 489
    int-to-float v2, v14

    .line 490
    mul-float v25, v25, v9

    .line 491
    .line 492
    sub-float v2, v2, v25

    .line 493
    .line 494
    add-float v2, v2, v24

    .line 495
    .line 496
    float-to-int v2, v2

    .line 497
    if-gez v3, :cond_1e

    .line 498
    .line 499
    const/4 v3, 0x0

    .line 500
    const/16 v4, 0xff

    .line 501
    .line 502
    goto :goto_a

    .line 503
    :cond_1e
    const/16 v4, 0xff

    .line 504
    .line 505
    if-le v3, v4, :cond_1f

    .line 506
    .line 507
    const/16 v3, 0xff

    .line 508
    .line 509
    :cond_1f
    :goto_a
    if-gez v0, :cond_20

    .line 510
    .line 511
    const/4 v0, 0x0

    .line 512
    goto :goto_b

    .line 513
    :cond_20
    if-le v0, v4, :cond_21

    .line 514
    .line 515
    const/16 v0, 0xff

    .line 516
    .line 517
    :cond_21
    :goto_b
    if-gez v2, :cond_22

    .line 518
    .line 519
    const/4 v2, 0x0

    .line 520
    goto :goto_c

    .line 521
    :cond_22
    if-le v2, v4, :cond_23

    .line 522
    .line 523
    const/16 v2, 0xff

    .line 524
    .line 525
    :cond_23
    :goto_c
    shl-int/lit8 v4, v15, 0x18

    .line 526
    .line 527
    const/16 v22, 0x10

    .line 528
    .line 529
    shl-int/lit8 v3, v3, 0x10

    .line 530
    .line 531
    or-int/2addr v3, v4

    .line 532
    shl-int/lit8 v0, v0, 0x8

    .line 533
    .line 534
    or-int/2addr v0, v3

    .line 535
    or-int/2addr v0, v2

    .line 536
    aput v0, v17, v13

    .line 537
    .line 538
    :goto_d
    add-int/lit8 v13, v13, 0x1

    .line 539
    .line 540
    move/from16 v0, v16

    .line 541
    .line 542
    move-object/from16 v2, v17

    .line 543
    .line 544
    move/from16 v3, v19

    .line 545
    .line 546
    move/from16 v4, v20

    .line 547
    .line 548
    move/from16 v5, v21

    .line 549
    .line 550
    goto/16 :goto_0

    .line 551
    .line 552
    :cond_24
    move-object/from16 v17, v2

    .line 553
    .line 554
    move/from16 v20, v4

    .line 555
    .line 556
    :try_start_2
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 557
    .line 558
    const/4 v4, 0x0

    .line 559
    move/from16 v6, v20

    .line 560
    .line 561
    move v7, v8

    .line 562
    move-object/from16 v3, v17

    .line 563
    .line 564
    move/from16 v5, v20

    .line 565
    .line 566
    move-object v8, v0

    .line 567
    invoke-static/range {v3 .. v8}, Landroid/graphics/Bitmap;->createBitmap([IIIIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 568
    .line 569
    .line 570
    move-result-object v0

    .line 571
    sget-object v2, Lw3/M;->A:Ljava/lang/Object;

    .line 572
    .line 573
    monitor-enter v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 574
    :try_start_3
    sget-object v3, Lw3/M;->B:Ljava/util/WeakHashMap;

    .line 575
    .line 576
    invoke-virtual {v3, v1, v0}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 577
    .line 578
    .line 579
    monitor-exit v2

    .line 580
    return-object v0

    .line 581
    :catchall_1
    move-exception v0

    .line 582
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 583
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 584
    :catchall_2
    move-exception v0

    .line 585
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 586
    .line 587
    .line 588
    return-object v1

    .line 589
    :catchall_3
    move-exception v0

    .line 590
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 591
    .line 592
    .line 593
    :cond_25
    :goto_e
    return-object v1

    .line 594
    :goto_f
    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 595
    throw v0

    .line 596
    :cond_26
    :goto_10
    return-object v1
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

.method public static s(I)I
    .locals 5

    .line 1
    invoke-static {p0}, Lw3/M;->H(I)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p0}, Landroid/graphics/Color;->red(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    int-to-float v0, v0

    .line 10
    sget v1, Lw3/M;->j:F

    .line 11
    .line 12
    mul-float v0, v0, v1

    .line 13
    .line 14
    sget v2, Lw3/M;->i:F

    .line 15
    .line 16
    add-float/2addr v0, v2

    .line 17
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/16 v3, 0xff

    .line 22
    .line 23
    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    invoke-static {p0}, Landroid/graphics/Color;->green(I)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    int-to-float v4, v4

    .line 32
    mul-float v4, v4, v1

    .line 33
    .line 34
    add-float/2addr v4, v2

    .line 35
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    .line 40
    .line 41
    .line 42
    move-result v4

    .line 43
    invoke-static {p0}, Landroid/graphics/Color;->blue(I)I

    .line 44
    .line 45
    .line 46
    move-result p0

    .line 47
    int-to-float p0, p0

    .line 48
    mul-float p0, p0, v1

    .line 49
    .line 50
    add-float/2addr p0, v2

    .line 51
    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    .line 52
    .line 53
    .line 54
    move-result p0

    .line 55
    invoke-static {v3, p0}, Ljava/lang/Math;->min(II)I

    .line 56
    .line 57
    .line 58
    move-result p0

    .line 59
    invoke-static {v0, v4, p0}, Landroid/graphics/Color;->rgb(III)I

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    return p0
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

.method public static t(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 1

    .line 1
    if-eqz p0, :cond_1

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {}, Lw3/M;->u()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 15
    .line 16
    invoke-static {p0}, Lw3/M;->r(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    return-object v0

    .line 23
    :cond_1
    :goto_0
    return-object p0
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

.method public static u()I
    .locals 1

    .line 1
    sget v0, Lw3/M;->o:I

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    sget-boolean v0, Lw3/M;->p:Z

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    sget-boolean v0, Lw3/M;->q:Z

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    sget v0, Lw3/M;->o:I

    .line 16
    .line 17
    return v0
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

.method public static v(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    invoke-static {}, Lw3/b;->q()Z

    .line 6
    .line 7
    .line 8
    move-result v2

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_c

    .line 11
    .line 12
    if-eqz v0, :cond_c

    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    goto/16 :goto_5

    .line 21
    .line 22
    :cond_0
    invoke-static {v0}, Lw3/b;->l(Landroid/graphics/Bitmap;)Lw3/a;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    if-eqz v2, :cond_c

    .line 27
    .line 28
    invoke-virtual {v2}, Lw3/a;->a()Z

    .line 29
    .line 30
    .line 31
    move-result v4

    .line 32
    if-nez v4, :cond_1

    .line 33
    .line 34
    goto/16 :goto_5

    .line 35
    .line 36
    :cond_1
    sget-object v4, Lw3/M;->L:Ljava/lang/Object;

    .line 37
    .line 38
    monitor-enter v4

    .line 39
    :try_start_0
    sget-object v5, Lw3/M;->M:Ljava/util/WeakHashMap;

    .line 40
    .line 41
    invoke-virtual {v5, v0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v6

    .line 45
    check-cast v6, Lw3/J;

    .line 46
    .line 47
    const/4 v7, 0x3

    .line 48
    if-eqz v6, :cond_2

    .line 49
    .line 50
    iget v8, v6, Lw3/J;->a:I

    .line 51
    .line 52
    if-ne v8, v7, :cond_2

    .line 53
    .line 54
    iget v8, v6, Lw3/J;->b:I

    .line 55
    .line 56
    if-ne v8, v1, :cond_2

    .line 57
    .line 58
    iget-object v8, v6, Lw3/J;->c:Landroid/graphics/Bitmap;

    .line 59
    .line 60
    if-eqz v8, :cond_2

    .line 61
    .line 62
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 63
    .line 64
    .line 65
    move-result v8

    .line 66
    if-nez v8, :cond_2

    .line 67
    .line 68
    iget-object v0, v6, Lw3/J;->c:Landroid/graphics/Bitmap;

    .line 69
    .line 70
    monitor-exit v4

    .line 71
    return-object v0

    .line 72
    :catchall_0
    move-exception v0

    .line 73
    goto/16 :goto_4

    .line 74
    .line 75
    :cond_2
    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 76
    iget-object v6, v2, Lw3/a;->b:Landroid/graphics/Bitmap;

    .line 77
    .line 78
    if-eqz v6, :cond_c

    .line 79
    .line 80
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 81
    .line 82
    .line 83
    move-result v8

    .line 84
    if-eqz v8, :cond_3

    .line 85
    .line 86
    goto/16 :goto_5

    .line 87
    .line 88
    :cond_3
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    if-lez v8, :cond_c

    .line 97
    .line 98
    if-gtz v9, :cond_4

    .line 99
    .line 100
    goto/16 :goto_5

    .line 101
    .line 102
    :cond_4
    :try_start_1
    sget-object v10, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 103
    .line 104
    invoke-static {v8, v9, v10}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 105
    .line 106
    .line 107
    move-result-object v10

    .line 108
    new-instance v11, Landroid/graphics/Canvas;

    .line 109
    .line 110
    invoke-direct {v11, v10}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 111
    .line 112
    .line 113
    invoke-static {v8, v9}, Lw3/M;->z(II)Lw3/K;

    .line 114
    .line 115
    .line 116
    move-result-object v12

    .line 117
    sget-object v13, Lw3/M;->g0:LJ4/b;

    .line 118
    .line 119
    invoke-virtual {v13}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v14

    .line 123
    check-cast v14, Landroid/graphics/Paint;

    .line 124
    .line 125
    if-nez v14, :cond_5

    .line 126
    .line 127
    new-instance v14, Landroid/graphics/Paint;

    .line 128
    .line 129
    invoke-direct {v14, v7}, Landroid/graphics/Paint;-><init>(I)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v13, v14}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    goto :goto_0

    .line 136
    :catchall_1
    move-exception v0

    .line 137
    goto/16 :goto_3

    .line 138
    .line 139
    :cond_5
    :goto_0
    sget-object v13, Lw3/M;->Z:Landroid/graphics/PorterDuffColorFilter;

    .line 140
    .line 141
    invoke-virtual {v14, v13}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 142
    .line 143
    .line 144
    int-to-float v13, v9

    .line 145
    const v15, 0x3c656042    # 0.014f

    .line 146
    .line 147
    .line 148
    mul-float v13, v13, v15

    .line 149
    .line 150
    const/high16 v15, 0x3f800000    # 1.0f

    .line 151
    .line 152
    invoke-static {v15, v13}, Ljava/lang/Math;->max(FF)F

    .line 153
    .line 154
    .line 155
    move-result v13

    .line 156
    sget-object v15, Lw3/M;->G:LJ4/b;

    .line 157
    .line 158
    invoke-virtual {v15}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 159
    .line 160
    .line 161
    move-result-object v16

    .line 162
    check-cast v16, Landroid/graphics/Rect;

    .line 163
    .line 164
    if-nez v16, :cond_6

    .line 165
    .line 166
    new-instance v7, Landroid/graphics/Rect;

    .line 167
    .line 168
    invoke-direct {v7}, Landroid/graphics/Rect;-><init>()V

    .line 169
    .line 170
    .line 171
    invoke-virtual {v15, v7}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_6
    move-object/from16 v7, v16

    .line 176
    .line 177
    :goto_1
    const/4 v15, 0x0

    .line 178
    invoke-virtual {v7, v15, v15, v8, v9}, Landroid/graphics/Rect;->set(IIII)V

    .line 179
    .line 180
    .line 181
    invoke-virtual {v11}, Landroid/graphics/Canvas;->save()I

    .line 182
    .line 183
    .line 184
    const/4 v8, 0x0

    .line 185
    invoke-virtual {v11, v8, v13}, Landroid/graphics/Canvas;->translate(FF)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {v11, v6, v3, v7, v14}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {v11}, Landroid/graphics/Canvas;->restore()V

    .line 192
    .line 193
    .line 194
    sget-object v9, Lw3/M;->F:LJ4/b;

    .line 195
    .line 196
    invoke-virtual {v9}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v13

    .line 200
    check-cast v13, Landroid/graphics/Paint;

    .line 201
    .line 202
    if-nez v13, :cond_7

    .line 203
    .line 204
    new-instance v13, Landroid/graphics/Paint;

    .line 205
    .line 206
    const/4 v14, 0x3

    .line 207
    invoke-direct {v13, v14}, Landroid/graphics/Paint;-><init>(I)V

    .line 208
    .line 209
    .line 210
    invoke-virtual {v9, v13}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 211
    .line 212
    .line 213
    :cond_7
    iget v9, v2, Lw3/a;->a:I

    .line 214
    .line 215
    const/high16 v14, 0x10000000

    .line 216
    .line 217
    and-int/2addr v14, v9

    .line 218
    if-eqz v14, :cond_8

    .line 219
    .line 220
    const/4 v15, 0x1

    .line 221
    :cond_8
    if-eqz v15, :cond_9

    .line 222
    .line 223
    ushr-int/lit8 v14, v9, 0x1a

    .line 224
    .line 225
    const/16 v17, 0x3

    .line 226
    .line 227
    and-int/lit8 v14, v14, 0x3

    .line 228
    .line 229
    const/4 v15, 0x2

    .line 230
    if-ne v14, v15, :cond_9

    .line 231
    .line 232
    const v2, 0xffffff

    .line 233
    .line 234
    .line 235
    and-int/2addr v2, v9

    .line 236
    const/high16 v9, -0x1000000

    .line 237
    .line 238
    or-int/2addr v2, v9

    .line 239
    invoke-static {v2}, Lw3/M;->a(I)I

    .line 240
    .line 241
    .line 242
    move-result v2

    .line 243
    new-instance v9, Landroid/graphics/PorterDuffColorFilter;

    .line 244
    .line 245
    sget-object v14, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 246
    .line 247
    invoke-direct {v9, v2, v14}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 248
    .line 249
    .line 250
    invoke-virtual {v13, v9}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 251
    .line 252
    .line 253
    goto :goto_2

    .line 254
    :cond_9
    invoke-virtual {v2}, Lw3/a;->b()Z

    .line 255
    .line 256
    .line 257
    move-result v9

    .line 258
    if-eqz v9, :cond_a

    .line 259
    .line 260
    if-eqz v1, :cond_a

    .line 261
    .line 262
    iget v2, v2, Lw3/a;->a:I

    .line 263
    .line 264
    ushr-int/lit8 v2, v2, 0x1a

    .line 265
    .line 266
    const/4 v14, 0x3

    .line 267
    and-int/2addr v2, v14

    .line 268
    if-eq v2, v14, :cond_a

    .line 269
    .line 270
    sget-object v2, Lw3/M;->X:Landroid/graphics/ColorMatrixColorFilter;

    .line 271
    .line 272
    invoke-virtual {v13, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 273
    .line 274
    .line 275
    goto :goto_2

    .line 276
    :cond_a
    invoke-virtual {v13, v3}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 277
    .line 278
    .line 279
    :goto_2
    invoke-virtual {v11, v6, v3, v7, v13}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v13, v3}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 283
    .line 284
    .line 285
    if-eqz v12, :cond_b

    .line 286
    .line 287
    iget-object v2, v12, Lw3/K;->b:Landroid/graphics/Bitmap;

    .line 288
    .line 289
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 290
    .line 291
    .line 292
    move-result v2

    .line 293
    if-nez v2, :cond_b

    .line 294
    .line 295
    iget-object v2, v12, Lw3/K;->b:Landroid/graphics/Bitmap;

    .line 296
    .line 297
    sget-object v6, Lw3/M;->K:Landroid/graphics/Paint;

    .line 298
    .line 299
    invoke-virtual {v11, v2, v8, v8, v6}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 300
    .line 301
    .line 302
    :cond_b
    invoke-virtual {v11, v3}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 303
    .line 304
    .line 305
    monitor-enter v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 306
    :try_start_2
    new-instance v2, Lw3/J;

    .line 307
    .line 308
    const/4 v14, 0x3

    .line 309
    invoke-direct {v2, v10, v14, v1}, Lw3/J;-><init>(Landroid/graphics/Bitmap;II)V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v5, v0, v2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 313
    .line 314
    .line 315
    monitor-exit v4

    .line 316
    return-object v10

    .line 317
    :catchall_2
    move-exception v0

    .line 318
    monitor-exit v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 319
    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 320
    :goto_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 321
    .line 322
    .line 323
    return-object v3

    .line 324
    :goto_4
    :try_start_4
    monitor-exit v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 325
    throw v0

    .line 326
    :cond_c
    :goto_5
    return-object v3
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

.method public static w(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;
    .locals 12

    .line 1
    invoke-static {}, Lw3/b;->q()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_a

    .line 6
    .line 7
    if-eqz p0, :cond_a

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto/16 :goto_9

    .line 16
    .line 17
    :cond_0
    sget-object v0, Lw3/M;->N:Ljava/lang/Object;

    .line 18
    .line 19
    monitor-enter v0

    .line 20
    :try_start_0
    sget-object v1, Lw3/M;->O:Ljava/util/WeakHashMap;

    .line 21
    .line 22
    invoke-virtual {v1, p0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    check-cast v2, Lw3/J;

    .line 27
    .line 28
    const/4 v3, 0x3

    .line 29
    if-eqz v2, :cond_1

    .line 30
    .line 31
    iget v4, v2, Lw3/J;->a:I

    .line 32
    .line 33
    if-ne v4, v3, :cond_1

    .line 34
    .line 35
    iget v4, v2, Lw3/J;->b:I

    .line 36
    .line 37
    if-ne v4, p1, :cond_1

    .line 38
    .line 39
    iget-object v4, v2, Lw3/J;->c:Landroid/graphics/Bitmap;

    .line 40
    .line 41
    if-eqz v4, :cond_1

    .line 42
    .line 43
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 44
    .line 45
    .line 46
    move-result v4

    .line 47
    if-nez v4, :cond_1

    .line 48
    .line 49
    iget-object p0, v2, Lw3/J;->c:Landroid/graphics/Bitmap;

    .line 50
    .line 51
    monitor-exit v0

    .line 52
    return-object p0

    .line 53
    :catchall_0
    move-exception p0

    .line 54
    goto/16 :goto_8

    .line 55
    .line 56
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 57
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 58
    .line 59
    .line 60
    move-result v2

    .line 61
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 62
    .line 63
    .line 64
    move-result v4

    .line 65
    if-lez v2, :cond_9

    .line 66
    .line 67
    if-gtz v4, :cond_2

    .line 68
    .line 69
    goto/16 :goto_7

    .line 70
    .line 71
    :cond_2
    :try_start_1
    invoke-static {p0, p1}, Lw3/M;->v(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;

    .line 72
    .line 73
    .line 74
    move-result-object v5

    .line 75
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 76
    .line 77
    invoke-static {v2, v4, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    new-instance v7, Landroid/graphics/Canvas;

    .line 82
    .line 83
    invoke-direct {v7, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 84
    .line 85
    .line 86
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 87
    .line 88
    .line 89
    move-result v2

    .line 90
    sget-object v4, Lw3/M;->F:LJ4/b;

    .line 91
    .line 92
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v8

    .line 96
    check-cast v8, Landroid/graphics/Paint;

    .line 97
    .line 98
    if-nez v8, :cond_3

    .line 99
    .line 100
    new-instance v8, Landroid/graphics/Paint;

    .line 101
    .line 102
    invoke-direct {v8, v3}, Landroid/graphics/Paint;-><init>(I)V

    .line 103
    .line 104
    .line 105
    invoke-virtual {v4, v8}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :catchall_1
    move-exception p1

    .line 110
    goto/16 :goto_6

    .line 111
    .line 112
    :cond_3
    :goto_0
    const/4 v4, 0x0

    .line 113
    const/4 v9, 0x0

    .line 114
    if-eqz v5, :cond_4

    .line 115
    .line 116
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 117
    .line 118
    .line 119
    move-result v10

    .line 120
    if-nez v10, :cond_4

    .line 121
    .line 122
    invoke-static {v7, v2, p1}, Lw3/M;->j(Landroid/graphics/Canvas;IZ)V

    .line 123
    .line 124
    .line 125
    invoke-virtual {v8, v9}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 126
    .line 127
    .line 128
    invoke-virtual {v7, v5, v4, v4, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 129
    .line 130
    .line 131
    goto :goto_4

    .line 132
    :cond_4
    invoke-static {p0}, Lw3/M;->f(Landroid/graphics/Bitmap;)I

    .line 133
    .line 134
    .line 135
    move-result v5

    .line 136
    if-nez v5, :cond_5

    .line 137
    .line 138
    sget-object v5, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->J:Landroid/graphics/ColorMatrixColorFilter;

    .line 139
    .line 140
    goto :goto_1

    .line 141
    :cond_5
    move-object v5, v9

    .line 142
    :goto_1
    invoke-virtual {v8, v5}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 143
    .line 144
    .line 145
    invoke-virtual {v7, p0, v4, v4, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 146
    .line 147
    .line 148
    invoke-virtual {v8, v9}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 149
    .line 150
    .line 151
    int-to-long v4, v2

    .line 152
    const/4 v8, 0x1

    .line 153
    shl-long/2addr v4, v8

    .line 154
    if-eqz p1, :cond_6

    .line 155
    .line 156
    const-wide/16 v10, 0x1

    .line 157
    .line 158
    goto :goto_2

    .line 159
    :cond_6
    const-wide/16 v10, 0x0

    .line 160
    .line 161
    :goto_2
    or-long/2addr v4, v10

    .line 162
    sget-object v8, Lw3/M;->R:Landroid/util/LruCache;

    .line 163
    .line 164
    monitor-enter v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 165
    :try_start_2
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 166
    .line 167
    .line 168
    move-result-object v10

    .line 169
    invoke-virtual {v8, v10}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v10

    .line 173
    check-cast v10, Lw3/L;

    .line 174
    .line 175
    if-nez v10, :cond_7

    .line 176
    .line 177
    new-instance v10, Lw3/L;

    .line 178
    .line 179
    invoke-direct {v10, v2, p1}, Lw3/L;-><init>(IZ)V

    .line 180
    .line 181
    .line 182
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    invoke-virtual {v8, v2, v10}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    goto :goto_3

    .line 190
    :catchall_2
    move-exception p1

    .line 191
    goto :goto_5

    .line 192
    :cond_7
    :goto_3
    monitor-exit v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 193
    :try_start_3
    iget-object v2, v10, Lw3/L;->a:Landroid/graphics/Path;

    .line 194
    .line 195
    if-eqz v2, :cond_8

    .line 196
    .line 197
    iget-object v2, v10, Lw3/L;->b:Landroid/graphics/Path;

    .line 198
    .line 199
    iget-object v4, v10, Lw3/L;->d:Landroid/graphics/Paint;

    .line 200
    .line 201
    invoke-virtual {v7, v2, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 202
    .line 203
    .line 204
    :cond_8
    :goto_4
    invoke-virtual {v7, v9}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 205
    .line 206
    .line 207
    monitor-enter v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 208
    :try_start_4
    new-instance v2, Lw3/J;

    .line 209
    .line 210
    invoke-direct {v2, v6, v3, p1}, Lw3/J;-><init>(Landroid/graphics/Bitmap;II)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v1, p0, v2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 214
    .line 215
    .line 216
    monitor-exit v0

    .line 217
    return-object v6

    .line 218
    :catchall_3
    move-exception p1

    .line 219
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 220
    :try_start_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 221
    :goto_5
    :try_start_6
    monitor-exit v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    .line 222
    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    .line 223
    :goto_6
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    :cond_9
    :goto_7
    return-object p0

    .line 227
    :goto_8
    :try_start_8
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 228
    throw p0

    .line 229
    :cond_a
    :goto_9
    return-object p0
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

.method public static x(Landroid/graphics/Bitmap;Lw3/a;)Landroid/graphics/Bitmap;
    .locals 18

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    iget v2, v0, Lw3/a;->a:I

    .line 6
    .line 7
    ushr-int/lit8 v3, v2, 0x1a

    .line 8
    .line 9
    const/4 v4, 0x3

    .line 10
    and-int/2addr v3, v4

    .line 11
    const/4 v6, 0x1

    .line 12
    if-ne v3, v6, :cond_0

    .line 13
    .line 14
    const/4 v7, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v7, 0x0

    .line 17
    :goto_0
    if-ne v3, v4, :cond_1

    .line 18
    .line 19
    const/4 v8, 0x1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    const/4 v8, 0x0

    .line 22
    :goto_1
    const/4 v9, 0x2

    .line 23
    if-ne v3, v9, :cond_2

    .line 24
    .line 25
    const/high16 v3, 0x10000000

    .line 26
    .line 27
    and-int/2addr v2, v3

    .line 28
    if-eqz v2, :cond_2

    .line 29
    .line 30
    const/4 v2, 0x1

    .line 31
    goto :goto_2

    .line 32
    :cond_2
    const/4 v2, 0x0

    .line 33
    :goto_2
    iget-boolean v3, v0, Lw3/a;->c:Z

    .line 34
    .line 35
    if-nez v7, :cond_3

    .line 36
    .line 37
    if-nez v8, :cond_3

    .line 38
    .line 39
    if-nez v2, :cond_3

    .line 40
    .line 41
    if-nez v3, :cond_3

    .line 42
    .line 43
    goto/16 :goto_9

    .line 44
    .line 45
    :cond_3
    sget-object v8, Lw3/M;->A:Ljava/lang/Object;

    .line 46
    .line 47
    monitor-enter v8

    .line 48
    :try_start_0
    sget-object v9, Lw3/M;->B:Ljava/util/WeakHashMap;

    .line 49
    .line 50
    invoke-virtual {v9, v1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    .line 52
    .line 53
    move-result-object v10

    .line 54
    check-cast v10, Landroid/graphics/Bitmap;

    .line 55
    .line 56
    if-eqz v10, :cond_4

    .line 57
    .line 58
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 59
    .line 60
    .line 61
    move-result v11

    .line 62
    if-nez v11, :cond_4

    .line 63
    .line 64
    monitor-exit v8

    .line 65
    return-object v10

    .line 66
    :catchall_0
    move-exception v0

    .line 67
    goto/16 :goto_a

    .line 68
    .line 69
    :cond_4
    monitor-exit v8
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 70
    iget-object v10, v0, Lw3/a;->b:Landroid/graphics/Bitmap;

    .line 71
    .line 72
    if-eqz v10, :cond_11

    .line 73
    .line 74
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    if-eqz v11, :cond_5

    .line 79
    .line 80
    goto/16 :goto_9

    .line 81
    .line 82
    :cond_5
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 83
    .line 84
    .line 85
    move-result v11

    .line 86
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getHeight()I

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    if-lez v11, :cond_11

    .line 91
    .line 92
    if-gtz v12, :cond_6

    .line 93
    .line 94
    goto/16 :goto_9

    .line 95
    .line 96
    :cond_6
    :try_start_1
    sget-object v13, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 97
    .line 98
    invoke-static {v11, v12, v13}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 99
    .line 100
    .line 101
    move-result-object v13

    .line 102
    new-instance v14, Landroid/graphics/Canvas;

    .line 103
    .line 104
    invoke-direct {v14, v13}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 105
    .line 106
    .line 107
    invoke-static {v11, v12}, Lw3/M;->y(II)Landroid/graphics/Path;

    .line 108
    .line 109
    .line 110
    move-result-object v15

    .line 111
    if-lez v11, :cond_7

    .line 112
    .line 113
    if-lez v12, :cond_7

    .line 114
    .line 115
    invoke-static {v11, v12}, Lw3/M;->y(II)Landroid/graphics/Path;

    .line 116
    .line 117
    .line 118
    move-result-object v5

    .line 119
    if-nez v5, :cond_8

    .line 120
    .line 121
    :cond_7
    move/from16 v17, v2

    .line 122
    .line 123
    goto :goto_4

    .line 124
    :cond_8
    sget-object v4, Lw3/M;->E:LJ4/b;

    .line 125
    .line 126
    invoke-virtual {v4}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v16

    .line 130
    check-cast v16, Landroid/graphics/Paint;

    .line 131
    .line 132
    if-nez v16, :cond_9

    .line 133
    .line 134
    move/from16 v17, v2

    .line 135
    .line 136
    new-instance v2, Landroid/graphics/Paint;

    .line 137
    .line 138
    invoke-direct {v2, v6}, Landroid/graphics/Paint;-><init>(I)V

    .line 139
    .line 140
    .line 141
    sget-object v6, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 142
    .line 143
    invoke-virtual {v2, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v4, v2}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 147
    .line 148
    .line 149
    goto :goto_3

    .line 150
    :cond_9
    move/from16 v17, v2

    .line 151
    .line 152
    move-object/from16 v2, v16

    .line 153
    .line 154
    :goto_3
    sget v4, Lw3/M;->S:I

    .line 155
    .line 156
    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setColor(I)V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v14, v5, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 160
    .line 161
    .line 162
    :goto_4
    sget-object v2, Lw3/M;->F:LJ4/b;

    .line 163
    .line 164
    invoke-virtual {v2}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v4

    .line 168
    check-cast v4, Landroid/graphics/Paint;

    .line 169
    .line 170
    if-nez v4, :cond_a

    .line 171
    .line 172
    new-instance v4, Landroid/graphics/Paint;

    .line 173
    .line 174
    const/4 v5, 0x3

    .line 175
    invoke-direct {v4, v5}, Landroid/graphics/Paint;-><init>(I)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {v2, v4}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    goto :goto_5

    .line 182
    :catchall_1
    move-exception v0

    .line 183
    goto/16 :goto_8

    .line 184
    .line 185
    :cond_a
    :goto_5
    const/4 v2, 0x0

    .line 186
    if-nez v7, :cond_b

    .line 187
    .line 188
    if-eqz v3, :cond_c

    .line 189
    .line 190
    :cond_b
    invoke-virtual {v0}, Lw3/a;->b()Z

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    if-eqz v3, :cond_c

    .line 195
    .line 196
    sget-object v0, Lw3/M;->X:Landroid/graphics/ColorMatrixColorFilter;

    .line 197
    .line 198
    invoke-virtual {v4, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 199
    .line 200
    .line 201
    goto :goto_6

    .line 202
    :cond_c
    if-eqz v17, :cond_d

    .line 203
    .line 204
    iget v0, v0, Lw3/a;->a:I

    .line 205
    .line 206
    const v3, 0xffffff

    .line 207
    .line 208
    .line 209
    and-int/2addr v0, v3

    .line 210
    const/high16 v3, -0x1000000

    .line 211
    .line 212
    or-int/2addr v0, v3

    .line 213
    invoke-static {v0}, Lw3/M;->a(I)I

    .line 214
    .line 215
    .line 216
    move-result v0

    .line 217
    new-instance v3, Landroid/graphics/PorterDuffColorFilter;

    .line 218
    .line 219
    sget-object v5, Landroid/graphics/PorterDuff$Mode;->SRC_IN:Landroid/graphics/PorterDuff$Mode;

    .line 220
    .line 221
    invoke-direct {v3, v0, v5}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 225
    .line 226
    .line 227
    goto :goto_6

    .line 228
    :cond_d
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 229
    .line 230
    .line 231
    :goto_6
    invoke-virtual {v14}, Landroid/graphics/Canvas;->save()I

    .line 232
    .line 233
    .line 234
    if-eqz v15, :cond_e

    .line 235
    .line 236
    invoke-virtual {v14, v15}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 237
    .line 238
    .line 239
    :cond_e
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->getWidth()I

    .line 240
    .line 241
    .line 242
    move-result v0

    .line 243
    if-ne v0, v11, :cond_f

    .line 244
    .line 245
    invoke-virtual {v10}, Landroid/graphics/Bitmap;->getHeight()I

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    if-ne v0, v12, :cond_f

    .line 250
    .line 251
    const/4 v0, 0x0

    .line 252
    invoke-virtual {v14, v10, v0, v0, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 253
    .line 254
    .line 255
    goto :goto_7

    .line 256
    :cond_f
    sget-object v0, Lw3/M;->G:LJ4/b;

    .line 257
    .line 258
    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    .line 259
    .line 260
    .line 261
    move-result-object v3

    .line 262
    check-cast v3, Landroid/graphics/Rect;

    .line 263
    .line 264
    if-nez v3, :cond_10

    .line 265
    .line 266
    new-instance v3, Landroid/graphics/Rect;

    .line 267
    .line 268
    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v0, v3}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    .line 272
    .line 273
    .line 274
    :cond_10
    const/4 v0, 0x0

    .line 275
    invoke-virtual {v3, v0, v0, v11, v12}, Landroid/graphics/Rect;->set(IIII)V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v14, v10, v2, v3, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 279
    .line 280
    .line 281
    :goto_7
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 282
    .line 283
    .line 284
    invoke-virtual {v14}, Landroid/graphics/Canvas;->restore()V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v14, v2}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 288
    .line 289
    .line 290
    monitor-enter v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 291
    :try_start_2
    invoke-virtual {v9, v1, v13}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    .line 293
    .line 294
    monitor-exit v8

    .line 295
    return-object v13

    .line 296
    :catchall_2
    move-exception v0

    .line 297
    monitor-exit v8
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 298
    :try_start_3
    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 299
    :goto_8
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 300
    .line 301
    .line 302
    :cond_11
    :goto_9
    return-object v1

    .line 303
    :goto_a
    :try_start_4
    monitor-exit v8
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 304
    throw v0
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

.method public static y(II)Landroid/graphics/Path;
    .locals 6

    .line 1
    int-to-long v0, p0

    .line 2
    const/16 v2, 0x20

    .line 3
    .line 4
    shl-long/2addr v0, v2

    .line 5
    int-to-long v2, p1

    .line 6
    const-wide v4, 0xffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr v2, v4

    .line 12
    or-long/2addr v0, v2

    .line 13
    sget-object v2, Lw3/M;->D:Landroid/util/LruCache;

    .line 14
    .line 15
    monitor-enter v2

    .line 16
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-virtual {v2, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    check-cast v3, Landroid/graphics/Path;

    .line 25
    .line 26
    if-eqz v3, :cond_0

    .line 27
    .line 28
    monitor-exit v2

    .line 29
    return-object v3

    .line 30
    :catchall_0
    move-exception p0

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    int-to-float p0, p0

    .line 33
    int-to-float p1, p1

    .line 34
    invoke-static {p0, p1}, Lcom/anagh/openliquid/internal/ioslauncher/j;->e(FF)Landroid/graphics/Path;

    .line 35
    .line 36
    .line 37
    move-result-object p0

    .line 38
    if-eqz p0, :cond_1

    .line 39
    .line 40
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    invoke-virtual {v2, p1, p0}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    :cond_1
    monitor-exit v2

    .line 48
    return-object p0

    .line 49
    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 50
    throw p0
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

.method public static z(II)Lw3/K;
    .locals 8

    .line 1
    if-lez p0, :cond_2

    .line 2
    .line 3
    if-gtz p1, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    int-to-long v0, p0

    .line 7
    const/16 v2, 0x20

    .line 8
    .line 9
    shl-long/2addr v0, v2

    .line 10
    int-to-long v2, p1

    .line 11
    const-wide v4, 0xffffffffL

    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    and-long/2addr v2, v4

    .line 17
    or-long/2addr v0, v2

    .line 18
    sget-object v2, Lw3/M;->H:Landroid/util/LruCache;

    .line 19
    .line 20
    monitor-enter v2

    .line 21
    :try_start_0
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v2, v3}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lw3/K;

    .line 30
    .line 31
    if-eqz v3, :cond_1

    .line 32
    .line 33
    iget-object v4, v3, Lw3/K;->b:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    invoke-virtual {v4}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 36
    .line 37
    .line 38
    move-result v4

    .line 39
    if-nez v4, :cond_1

    .line 40
    .line 41
    monitor-exit v2

    .line 42
    return-object v3

    .line 43
    :catchall_0
    move-exception p0

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    new-instance v3, Lw3/K;

    .line 46
    .line 47
    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    sget v5, Lw3/M;->U:F

    .line 52
    .line 53
    sget v6, Lw3/M;->V:F

    .line 54
    .line 55
    const v7, 0x3f0ccccd    # 0.55f

    .line 56
    .line 57
    .line 58
    mul-float v6, v6, v7

    .line 59
    .line 60
    const/high16 v7, 0x3fc00000    # 1.5f

    .line 61
    .line 62
    invoke-static {v7, v6}, Ljava/lang/Math;->max(FF)F

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    add-float/2addr v6, v5

    .line 67
    int-to-float v4, v4

    .line 68
    const v5, 0x3cd4fdf4    # 0.026f

    .line 69
    .line 70
    .line 71
    mul-float v5, v5, v4

    .line 72
    .line 73
    const v7, 0x3d75c28f    # 0.06f

    .line 74
    .line 75
    .line 76
    mul-float v4, v4, v7

    .line 77
    .line 78
    invoke-static {v6, v5}, Ljava/lang/Math;->max(FF)F

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-static {v4, v5}, Ljava/lang/Math;->min(FF)F

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    const/high16 v5, 0x40000000    # 2.0f

    .line 87
    .line 88
    invoke-static {v5, v4}, Ljava/lang/Math;->max(FF)F

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    invoke-direct {v3, p0, v4, p1}, Lw3/K;-><init>(IFI)V

    .line 93
    .line 94
    .line 95
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {v2, p0, v3}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    monitor-exit v2

    .line 103
    return-object v3

    .line 104
    :goto_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 105
    throw p0

    .line 106
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 107
    return-object p0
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
