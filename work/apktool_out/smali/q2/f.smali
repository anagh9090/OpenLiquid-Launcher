.class public final Lq2/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Parcelable$Creator;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lq2/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final createFromParcel(Landroid/os/Parcel;)Ljava/lang/Object;
    .locals 7

    .line 1
    iget v0, p0, Lq2/f;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-static {p1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    move-object v2, v1

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    if-ge v4, v0, :cond_3

    .line 19
    .line 20
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 21
    .line 22
    .line 23
    move-result v4

    .line 24
    int-to-char v5, v4

    .line 25
    const/4 v6, 0x1

    .line 26
    if-eq v5, v6, :cond_2

    .line 27
    .line 28
    const/4 v6, 0x2

    .line 29
    if-eq v5, v6, :cond_1

    .line 30
    .line 31
    const/4 v6, 0x3

    .line 32
    if-eq v5, v6, :cond_0

    .line 33
    .line 34
    invoke-static {p1, v4}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-static {p1, v4}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 39
    .line 40
    .line 41
    move-result-object v2

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-static {p1, v4}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    invoke-static {p1, v4}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    goto :goto_0

    .line 53
    :cond_3
    invoke-static {p1, v0}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 54
    .line 55
    .line 56
    new-instance p1, Lx1/d;

    .line 57
    .line 58
    invoke-direct {p1, v3, v1, v2}, Lx1/d;-><init>(ZLandroid/os/IBinder;Landroid/os/IBinder;)V

    .line 59
    .line 60
    .line 61
    return-object p1

    .line 62
    :pswitch_0
    invoke-static {p1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    const/4 v1, 0x0

    .line 67
    const/4 v2, 0x0

    .line 68
    :goto_1
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 69
    .line 70
    .line 71
    move-result v3

    .line 72
    if-ge v3, v0, :cond_6

    .line 73
    .line 74
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 75
    .line 76
    .line 77
    move-result v3

    .line 78
    int-to-char v4, v3

    .line 79
    const/4 v5, 0x1

    .line 80
    if-eq v4, v5, :cond_5

    .line 81
    .line 82
    const/4 v5, 0x2

    .line 83
    if-eq v4, v5, :cond_4

    .line 84
    .line 85
    invoke-static {p1, v3}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 86
    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_4
    invoke-static {p1, v3}, Le5/b;->H(Landroid/os/Parcel;I)Landroid/os/IBinder;

    .line 90
    .line 91
    .line 92
    move-result-object v1

    .line 93
    goto :goto_1

    .line 94
    :cond_5
    invoke-static {p1, v3}, Le5/b;->G(Landroid/os/Parcel;I)Z

    .line 95
    .line 96
    .line 97
    move-result v2

    .line 98
    goto :goto_1

    .line 99
    :cond_6
    invoke-static {p1, v0}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 100
    .line 101
    .line 102
    new-instance p1, Lx1/a;

    .line 103
    .line 104
    invoke-direct {p1, v2, v1}, Lx1/a;-><init>(ZLandroid/os/IBinder;)V

    .line 105
    .line 106
    .line 107
    return-object p1

    .line 108
    :pswitch_1
    new-instance v0, Lw3/Z;

    .line 109
    .line 110
    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    .line 111
    .line 112
    .line 113
    const-class v1, Lw3/Z;

    .line 114
    .line 115
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 116
    .line 117
    .line 118
    move-result-object v1

    .line 119
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 120
    .line 121
    .line 122
    move-result v2

    .line 123
    const/4 v3, 0x0

    .line 124
    :goto_2
    if-ge v3, v2, :cond_7

    .line 125
    .line 126
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 127
    .line 128
    .line 129
    move-result v4

    .line 130
    :try_start_0
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readParcelable(Ljava/lang/ClassLoader;)Landroid/os/Parcelable;

    .line 131
    .line 132
    .line 133
    move-result-object v5

    .line 134
    invoke-virtual {v0, v4, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 135
    .line 136
    .line 137
    :catchall_0
    add-int/lit8 v3, v3, 0x1

    .line 138
    .line 139
    goto :goto_2

    .line 140
    :cond_7
    return-object v0

    .line 141
    :pswitch_2
    new-instance v0, Lv2/b;

    .line 142
    .line 143
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 144
    .line 145
    .line 146
    const/16 v1, 0xff

    .line 147
    .line 148
    iput v1, v0, Lv2/b;->n:I

    .line 149
    .line 150
    const/4 v1, -0x2

    .line 151
    iput v1, v0, Lv2/b;->o:I

    .line 152
    .line 153
    iput v1, v0, Lv2/b;->p:I

    .line 154
    .line 155
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 156
    .line 157
    iput-object v1, v0, Lv2/b;->v:Ljava/lang/Boolean;

    .line 158
    .line 159
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    iput v1, v0, Lv2/b;->k:I

    .line 164
    .line 165
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 166
    .line 167
    .line 168
    move-result-object v1

    .line 169
    check-cast v1, Ljava/lang/Integer;

    .line 170
    .line 171
    iput-object v1, v0, Lv2/b;->l:Ljava/lang/Integer;

    .line 172
    .line 173
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 174
    .line 175
    .line 176
    move-result-object v1

    .line 177
    check-cast v1, Ljava/lang/Integer;

    .line 178
    .line 179
    iput-object v1, v0, Lv2/b;->m:Ljava/lang/Integer;

    .line 180
    .line 181
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    iput v1, v0, Lv2/b;->n:I

    .line 186
    .line 187
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 188
    .line 189
    .line 190
    move-result v1

    .line 191
    iput v1, v0, Lv2/b;->o:I

    .line 192
    .line 193
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 194
    .line 195
    .line 196
    move-result v1

    .line 197
    iput v1, v0, Lv2/b;->p:I

    .line 198
    .line 199
    invoke-virtual {p1}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v1

    .line 203
    iput-object v1, v0, Lv2/b;->r:Ljava/lang/CharSequence;

    .line 204
    .line 205
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 206
    .line 207
    .line 208
    move-result v1

    .line 209
    iput v1, v0, Lv2/b;->s:I

    .line 210
    .line 211
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    check-cast v1, Ljava/lang/Integer;

    .line 216
    .line 217
    iput-object v1, v0, Lv2/b;->u:Ljava/lang/Integer;

    .line 218
    .line 219
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 220
    .line 221
    .line 222
    move-result-object v1

    .line 223
    check-cast v1, Ljava/lang/Integer;

    .line 224
    .line 225
    iput-object v1, v0, Lv2/b;->w:Ljava/lang/Integer;

    .line 226
    .line 227
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 228
    .line 229
    .line 230
    move-result-object v1

    .line 231
    check-cast v1, Ljava/lang/Integer;

    .line 232
    .line 233
    iput-object v1, v0, Lv2/b;->x:Ljava/lang/Integer;

    .line 234
    .line 235
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 236
    .line 237
    .line 238
    move-result-object v1

    .line 239
    check-cast v1, Ljava/lang/Integer;

    .line 240
    .line 241
    iput-object v1, v0, Lv2/b;->y:Ljava/lang/Integer;

    .line 242
    .line 243
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 244
    .line 245
    .line 246
    move-result-object v1

    .line 247
    check-cast v1, Ljava/lang/Integer;

    .line 248
    .line 249
    iput-object v1, v0, Lv2/b;->z:Ljava/lang/Integer;

    .line 250
    .line 251
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 252
    .line 253
    .line 254
    move-result-object v1

    .line 255
    check-cast v1, Ljava/lang/Integer;

    .line 256
    .line 257
    iput-object v1, v0, Lv2/b;->A:Ljava/lang/Integer;

    .line 258
    .line 259
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 260
    .line 261
    .line 262
    move-result-object v1

    .line 263
    check-cast v1, Ljava/lang/Integer;

    .line 264
    .line 265
    iput-object v1, v0, Lv2/b;->B:Ljava/lang/Integer;

    .line 266
    .line 267
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 268
    .line 269
    .line 270
    move-result-object v1

    .line 271
    check-cast v1, Ljava/lang/Boolean;

    .line 272
    .line 273
    iput-object v1, v0, Lv2/b;->v:Ljava/lang/Boolean;

    .line 274
    .line 275
    invoke-virtual {p1}, Landroid/os/Parcel;->readSerializable()Ljava/io/Serializable;

    .line 276
    .line 277
    .line 278
    move-result-object p1

    .line 279
    check-cast p1, Ljava/util/Locale;

    .line 280
    .line 281
    iput-object p1, v0, Lv2/b;->q:Ljava/util/Locale;

    .line 282
    .line 283
    return-object v0

    .line 284
    :pswitch_3
    new-instance v0, Lr0/l0;

    .line 285
    .line 286
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 287
    .line 288
    .line 289
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    iput v1, v0, Lr0/l0;->k:I

    .line 294
    .line 295
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 296
    .line 297
    .line 298
    move-result v1

    .line 299
    iput v1, v0, Lr0/l0;->l:I

    .line 300
    .line 301
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 302
    .line 303
    .line 304
    move-result v1

    .line 305
    iput v1, v0, Lr0/l0;->m:I

    .line 306
    .line 307
    if-lez v1, :cond_8

    .line 308
    .line 309
    new-array v1, v1, [I

    .line 310
    .line 311
    iput-object v1, v0, Lr0/l0;->n:[I

    .line 312
    .line 313
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readIntArray([I)V

    .line 314
    .line 315
    .line 316
    :cond_8
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 317
    .line 318
    .line 319
    move-result v1

    .line 320
    iput v1, v0, Lr0/l0;->o:I

    .line 321
    .line 322
    if-lez v1, :cond_9

    .line 323
    .line 324
    new-array v1, v1, [I

    .line 325
    .line 326
    iput-object v1, v0, Lr0/l0;->p:[I

    .line 327
    .line 328
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readIntArray([I)V

    .line 329
    .line 330
    .line 331
    :cond_9
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 332
    .line 333
    .line 334
    move-result v1

    .line 335
    const/4 v2, 0x0

    .line 336
    const/4 v3, 0x1

    .line 337
    if-ne v1, v3, :cond_a

    .line 338
    .line 339
    const/4 v1, 0x1

    .line 340
    goto :goto_3

    .line 341
    :cond_a
    const/4 v1, 0x0

    .line 342
    :goto_3
    iput-boolean v1, v0, Lr0/l0;->r:Z

    .line 343
    .line 344
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 345
    .line 346
    .line 347
    move-result v1

    .line 348
    if-ne v1, v3, :cond_b

    .line 349
    .line 350
    const/4 v1, 0x1

    .line 351
    goto :goto_4

    .line 352
    :cond_b
    const/4 v1, 0x0

    .line 353
    :goto_4
    iput-boolean v1, v0, Lr0/l0;->s:Z

    .line 354
    .line 355
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 356
    .line 357
    .line 358
    move-result v1

    .line 359
    if-ne v1, v3, :cond_c

    .line 360
    .line 361
    const/4 v2, 0x1

    .line 362
    :cond_c
    iput-boolean v2, v0, Lr0/l0;->t:Z

    .line 363
    .line 364
    const-class v1, Lr0/k0;

    .line 365
    .line 366
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readArrayList(Ljava/lang/ClassLoader;)Ljava/util/ArrayList;

    .line 371
    .line 372
    .line 373
    move-result-object p1

    .line 374
    iput-object p1, v0, Lr0/l0;->q:Ljava/util/ArrayList;

    .line 375
    .line 376
    return-object v0

    .line 377
    :pswitch_4
    new-instance v0, Lr0/k0;

    .line 378
    .line 379
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 380
    .line 381
    .line 382
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 383
    .line 384
    .line 385
    move-result v1

    .line 386
    iput v1, v0, Lr0/k0;->k:I

    .line 387
    .line 388
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    iput v1, v0, Lr0/k0;->l:I

    .line 393
    .line 394
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 395
    .line 396
    .line 397
    move-result v1

    .line 398
    const/4 v2, 0x1

    .line 399
    if-ne v1, v2, :cond_d

    .line 400
    .line 401
    goto :goto_5

    .line 402
    :cond_d
    const/4 v2, 0x0

    .line 403
    :goto_5
    iput-boolean v2, v0, Lr0/k0;->n:Z

    .line 404
    .line 405
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 406
    .line 407
    .line 408
    move-result v1

    .line 409
    if-lez v1, :cond_e

    .line 410
    .line 411
    new-array v1, v1, [I

    .line 412
    .line 413
    iput-object v1, v0, Lr0/k0;->m:[I

    .line 414
    .line 415
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->readIntArray([I)V

    .line 416
    .line 417
    .line 418
    :cond_e
    return-object v0

    .line 419
    :pswitch_5
    new-instance v0, Lr0/w;

    .line 420
    .line 421
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 422
    .line 423
    .line 424
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 425
    .line 426
    .line 427
    move-result v1

    .line 428
    iput v1, v0, Lr0/w;->k:I

    .line 429
    .line 430
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 431
    .line 432
    .line 433
    move-result v1

    .line 434
    iput v1, v0, Lr0/w;->l:I

    .line 435
    .line 436
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 437
    .line 438
    .line 439
    move-result p1

    .line 440
    const/4 v1, 0x1

    .line 441
    if-ne p1, v1, :cond_f

    .line 442
    .line 443
    goto :goto_6

    .line 444
    :cond_f
    const/4 v1, 0x0

    .line 445
    :goto_6
    iput-boolean v1, v0, Lr0/w;->m:Z

    .line 446
    .line 447
    return-object v0

    .line 448
    :pswitch_6
    invoke-static {p1}, Le5/b;->U(Landroid/os/Parcel;)I

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    const/4 v1, 0x0

    .line 453
    const/4 v2, 0x0

    .line 454
    move-object v3, v2

    .line 455
    :goto_7
    invoke-virtual {p1}, Landroid/os/Parcel;->dataPosition()I

    .line 456
    .line 457
    .line 458
    move-result v4

    .line 459
    if-ge v4, v0, :cond_13

    .line 460
    .line 461
    invoke-virtual {p1}, Landroid/os/Parcel;->readInt()I

    .line 462
    .line 463
    .line 464
    move-result v4

    .line 465
    int-to-char v5, v4

    .line 466
    const/4 v6, 0x1

    .line 467
    if-eq v5, v6, :cond_12

    .line 468
    .line 469
    const/4 v6, 0x2

    .line 470
    if-eq v5, v6, :cond_11

    .line 471
    .line 472
    const/4 v6, 0x3

    .line 473
    if-eq v5, v6, :cond_10

    .line 474
    .line 475
    invoke-static {p1, v4}, Le5/b;->Q(Landroid/os/Parcel;I)V

    .line 476
    .line 477
    .line 478
    goto :goto_7

    .line 479
    :cond_10
    sget-object v3, LW1/s;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 480
    .line 481
    invoke-static {p1, v4, v3}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 482
    .line 483
    .line 484
    move-result-object v3

    .line 485
    check-cast v3, LW1/s;

    .line 486
    .line 487
    goto :goto_7

    .line 488
    :cond_11
    sget-object v2, LT1/b;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 489
    .line 490
    invoke-static {p1, v4, v2}, Le5/b;->j(Landroid/os/Parcel;ILandroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    check-cast v2, LT1/b;

    .line 495
    .line 496
    goto :goto_7

    .line 497
    :cond_12
    invoke-static {p1, v4}, Le5/b;->I(Landroid/os/Parcel;I)I

    .line 498
    .line 499
    .line 500
    move-result v1

    .line 501
    goto :goto_7

    .line 502
    :cond_13
    invoke-static {p1, v0}, Le5/b;->s(Landroid/os/Parcel;I)V

    .line 503
    .line 504
    .line 505
    new-instance p1, Lq2/e;

    .line 506
    .line 507
    invoke-direct {p1, v1, v2, v3}, Lq2/e;-><init>(ILT1/b;LW1/s;)V

    .line 508
    .line 509
    .line 510
    return-object p1

    .line 511
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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

.method public final newArray(I)[Ljava/lang/Object;
    .locals 1

    .line 1
    iget v0, p0, Lq2/f;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-array p1, p1, [Lx1/d;

    .line 7
    .line 8
    return-object p1

    .line 9
    :pswitch_0
    new-array p1, p1, [Lx1/a;

    .line 10
    .line 11
    return-object p1

    .line 12
    :pswitch_1
    new-array p1, p1, [Lw3/Z;

    .line 13
    .line 14
    return-object p1

    .line 15
    :pswitch_2
    new-array p1, p1, [Lv2/b;

    .line 16
    .line 17
    return-object p1

    .line 18
    :pswitch_3
    new-array p1, p1, [Lr0/l0;

    .line 19
    .line 20
    return-object p1

    .line 21
    :pswitch_4
    new-array p1, p1, [Lr0/k0;

    .line 22
    .line 23
    return-object p1

    .line 24
    :pswitch_5
    new-array p1, p1, [Lr0/w;

    .line 25
    .line 26
    return-object p1

    .line 27
    :pswitch_6
    new-array p1, p1, [Lq2/e;

    .line 28
    .line 29
    return-object p1

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
