.class public final Lcom/google/android/gms/internal/ads/C9;
.super Lcom/google/android/gms/internal/ads/x5;
.source "SourceFile"


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroidx/media/j;)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Lcom/google/android/gms/internal/ads/C9;->k:I

    .line 1
    const-string v0, "com.google.android.gms.ads.measurement.IAppMeasurementProxy"

    invoke-direct {p0, v0}, Lcom/google/android/gms/internal/ads/x5;-><init>(Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/C9;->l:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lcom/google/android/gms/internal/ads/Cd;)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Lcom/google/android/gms/internal/ads/C9;->k:I

    .line 3
    iput-object p1, p0, Lcom/google/android/gms/internal/ads/C9;->l:Ljava/lang/Object;

    .line 4
    const-string p1, "com.google.android.gms.ads.internal.httpcache.IHttpAssetsCacheCallback"

    invoke-direct {p0, p1}, Lcom/google/android/gms/internal/ads/x5;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final F3(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 12

    .line 1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/C9;->l:Ljava/lang/Object;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    iget v3, p0, Lcom/google/android/gms/internal/ads/C9;->k:I

    .line 6
    .line 7
    packed-switch v3, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    const-class v3, Ljava/lang/String;

    .line 11
    .line 12
    const-wide/16 v4, 0x1388

    .line 13
    .line 14
    const/4 v6, 0x0

    .line 15
    const-wide/16 v7, 0x1f4

    .line 16
    .line 17
    check-cast v0, Landroidx/media/j;

    .line 18
    .line 19
    packed-switch p1, :pswitch_data_1

    .line 20
    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    goto/16 :goto_5

    .line 24
    .line 25
    :pswitch_0
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 26
    .line 27
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/ads/y5;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Landroid/os/Bundle;

    .line 32
    .line 33
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 34
    .line 35
    .line 36
    iget-object p2, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p2, Lk2/r;

    .line 39
    .line 40
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    new-instance v0, Lk2/g;

    .line 44
    .line 45
    invoke-direct {v0, p2, p1, v1}, Lk2/g;-><init>(Lk2/r;Landroid/os/Bundle;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, v0}, Lk2/r;->b(Lk2/o;)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 52
    .line 53
    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :pswitch_1
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 57
    .line 58
    check-cast p1, Lk2/r;

    .line 59
    .line 60
    iget-object p1, p1, Lk2/r;->g:Ljava/lang/String;

    .line 61
    .line 62
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 63
    .line 64
    .line 65
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 66
    .line 67
    .line 68
    goto/16 :goto_5

    .line 69
    .line 70
    :pswitch_2
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Lk2/r;

    .line 73
    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    new-instance p2, Lk2/b;

    .line 78
    .line 79
    invoke-direct {p2}, Lk2/b;-><init>()V

    .line 80
    .line 81
    .line 82
    new-instance v0, Lk2/k;

    .line 83
    .line 84
    const/4 v2, 0x4

    .line 85
    invoke-direct {v0, p1, p2, v2}, Lk2/k;-><init>(Lk2/r;Lk2/b;I)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1, v0}, Lk2/r;->b(Lk2/o;)V

    .line 89
    .line 90
    .line 91
    invoke-virtual {p2, v7, v8}, Lk2/b;->A2(J)Landroid/os/Bundle;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    invoke-static {p1, v3}, Lk2/b;->d3(Landroid/os/Bundle;Ljava/lang/Class;)Ljava/lang/Object;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    check-cast p1, Ljava/lang/String;

    .line 100
    .line 101
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 105
    .line 106
    .line 107
    goto/16 :goto_5

    .line 108
    .line 109
    :pswitch_3
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 110
    .line 111
    check-cast p1, Lk2/r;

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    new-instance p2, Lk2/b;

    .line 117
    .line 118
    invoke-direct {p2}, Lk2/b;-><init>()V

    .line 119
    .line 120
    .line 121
    new-instance v0, Lk2/k;

    .line 122
    .line 123
    const/4 v2, 0x3

    .line 124
    invoke-direct {v0, p1, p2, v2}, Lk2/k;-><init>(Lk2/r;Lk2/b;I)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {p1, v0}, Lk2/r;->b(Lk2/o;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {p2, v7, v8}, Lk2/b;->A2(J)Landroid/os/Bundle;

    .line 131
    .line 132
    .line 133
    move-result-object p1

    .line 134
    invoke-static {p1, v3}, Lk2/b;->d3(Landroid/os/Bundle;Ljava/lang/Class;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object p1

    .line 138
    check-cast p1, Ljava/lang/String;

    .line 139
    .line 140
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    goto/16 :goto_5

    .line 147
    .line 148
    :pswitch_4
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 149
    .line 150
    .line 151
    move-result-object p1

    .line 152
    invoke-static {p1}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 153
    .line 154
    .line 155
    move-result-object p1

    .line 156
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 157
    .line 158
    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 161
    .line 162
    .line 163
    move-result-object v3

    .line 164
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 165
    .line 166
    .line 167
    if-eqz p1, :cond_0

    .line 168
    .line 169
    invoke-static {p1}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p1

    .line 173
    move-object v6, p1

    .line 174
    check-cast v6, Landroid/app/Activity;

    .line 175
    .line 176
    :cond_0
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 177
    .line 178
    check-cast p1, Lk2/r;

    .line 179
    .line 180
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 181
    .line 182
    .line 183
    new-instance p2, Lk2/i;

    .line 184
    .line 185
    invoke-direct {p2, p1, v6, v2, v3}, Lk2/i;-><init>(Lk2/r;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V

    .line 186
    .line 187
    .line 188
    invoke-virtual {p1, p2}, Lk2/r;->b(Lk2/o;)V

    .line 189
    .line 190
    .line 191
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 192
    .line 193
    .line 194
    goto/16 :goto_5

    .line 195
    .line 196
    :pswitch_5
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 201
    .line 202
    .line 203
    iget-object p2, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 204
    .line 205
    check-cast p2, Lk2/r;

    .line 206
    .line 207
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 208
    .line 209
    .line 210
    new-instance v0, Lk2/j;

    .line 211
    .line 212
    invoke-direct {v0, p2, p1, v1}, Lk2/j;-><init>(Lk2/r;Ljava/lang/String;I)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p2, v0}, Lk2/r;->b(Lk2/o;)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 219
    .line 220
    .line 221
    goto/16 :goto_5

    .line 222
    .line 223
    :pswitch_6
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object p1

    .line 227
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 228
    .line 229
    .line 230
    iget-object p2, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 231
    .line 232
    check-cast p2, Lk2/r;

    .line 233
    .line 234
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    new-instance v0, Lk2/j;

    .line 238
    .line 239
    invoke-direct {v0, p2, p1, v2}, Lk2/j;-><init>(Lk2/r;Ljava/lang/String;I)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {p2, v0}, Lk2/r;->b(Lk2/o;)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 246
    .line 247
    .line 248
    goto/16 :goto_5

    .line 249
    .line 250
    :pswitch_7
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 251
    .line 252
    check-cast p1, Lk2/r;

    .line 253
    .line 254
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 255
    .line 256
    .line 257
    new-instance p2, Lk2/b;

    .line 258
    .line 259
    invoke-direct {p2}, Lk2/b;-><init>()V

    .line 260
    .line 261
    .line 262
    new-instance v0, Lk2/k;

    .line 263
    .line 264
    const/4 v2, 0x2

    .line 265
    invoke-direct {v0, p1, p2, v2}, Lk2/k;-><init>(Lk2/r;Lk2/b;I)V

    .line 266
    .line 267
    .line 268
    invoke-virtual {p1, v0}, Lk2/r;->b(Lk2/o;)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {p2, v7, v8}, Lk2/b;->A2(J)Landroid/os/Bundle;

    .line 272
    .line 273
    .line 274
    move-result-object p2

    .line 275
    const-class v0, Ljava/lang/Long;

    .line 276
    .line 277
    invoke-static {p2, v0}, Lk2/b;->d3(Landroid/os/Bundle;Ljava/lang/Class;)Ljava/lang/Object;

    .line 278
    .line 279
    .line 280
    move-result-object p2

    .line 281
    check-cast p2, Ljava/lang/Long;

    .line 282
    .line 283
    if-nez p2, :cond_1

    .line 284
    .line 285
    new-instance p2, Ljava/util/Random;

    .line 286
    .line 287
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 288
    .line 289
    .line 290
    move-result-wide v2

    .line 291
    iget-object v0, p1, Lk2/r;->b:La2/a;

    .line 292
    .line 293
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 294
    .line 295
    .line 296
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 297
    .line 298
    .line 299
    move-result-wide v4

    .line 300
    xor-long/2addr v2, v4

    .line 301
    invoke-direct {p2, v2, v3}, Ljava/util/Random;-><init>(J)V

    .line 302
    .line 303
    .line 304
    invoke-virtual {p2}, Ljava/util/Random;->nextLong()J

    .line 305
    .line 306
    .line 307
    move-result-wide v2

    .line 308
    iget p2, p1, Lk2/r;->e:I

    .line 309
    .line 310
    add-int/2addr p2, v1

    .line 311
    iput p2, p1, Lk2/r;->e:I

    .line 312
    .line 313
    int-to-long p1, p2

    .line 314
    add-long/2addr v2, p1

    .line 315
    goto :goto_0

    .line 316
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 317
    .line 318
    .line 319
    move-result-wide v2

    .line 320
    :goto_0
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 321
    .line 322
    .line 323
    invoke-virtual {p3, v2, v3}, Landroid/os/Parcel;->writeLong(J)V

    .line 324
    .line 325
    .line 326
    goto/16 :goto_5

    .line 327
    .line 328
    :pswitch_8
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast p1, Lk2/r;

    .line 331
    .line 332
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 333
    .line 334
    .line 335
    new-instance p2, Lk2/b;

    .line 336
    .line 337
    invoke-direct {p2}, Lk2/b;-><init>()V

    .line 338
    .line 339
    .line 340
    new-instance v0, Lk2/k;

    .line 341
    .line 342
    invoke-direct {v0, p1, p2, v2}, Lk2/k;-><init>(Lk2/r;Lk2/b;I)V

    .line 343
    .line 344
    .line 345
    invoke-virtual {p1, v0}, Lk2/r;->b(Lk2/o;)V

    .line 346
    .line 347
    .line 348
    invoke-virtual {p2, v7, v8}, Lk2/b;->A2(J)Landroid/os/Bundle;

    .line 349
    .line 350
    .line 351
    move-result-object p1

    .line 352
    invoke-static {p1, v3}, Lk2/b;->d3(Landroid/os/Bundle;Ljava/lang/Class;)Ljava/lang/Object;

    .line 353
    .line 354
    .line 355
    move-result-object p1

    .line 356
    check-cast p1, Ljava/lang/String;

    .line 357
    .line 358
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 359
    .line 360
    .line 361
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 362
    .line 363
    .line 364
    goto/16 :goto_5

    .line 365
    .line 366
    :pswitch_9
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 367
    .line 368
    check-cast p1, Lk2/r;

    .line 369
    .line 370
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 371
    .line 372
    .line 373
    new-instance p2, Lk2/b;

    .line 374
    .line 375
    invoke-direct {p2}, Lk2/b;-><init>()V

    .line 376
    .line 377
    .line 378
    new-instance v0, Lk2/k;

    .line 379
    .line 380
    invoke-direct {v0, p1, p2, v1}, Lk2/k;-><init>(Lk2/r;Lk2/b;I)V

    .line 381
    .line 382
    .line 383
    invoke-virtual {p1, v0}, Lk2/r;->b(Lk2/o;)V

    .line 384
    .line 385
    .line 386
    const-wide/16 v4, 0x32

    .line 387
    .line 388
    invoke-virtual {p2, v4, v5}, Lk2/b;->A2(J)Landroid/os/Bundle;

    .line 389
    .line 390
    .line 391
    move-result-object p1

    .line 392
    invoke-static {p1, v3}, Lk2/b;->d3(Landroid/os/Bundle;Ljava/lang/Class;)Ljava/lang/Object;

    .line 393
    .line 394
    .line 395
    move-result-object p1

    .line 396
    check-cast p1, Ljava/lang/String;

    .line 397
    .line 398
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 399
    .line 400
    .line 401
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    .line 402
    .line 403
    .line 404
    goto/16 :goto_5

    .line 405
    .line 406
    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 407
    .line 408
    .line 409
    move-result-object v8

    .line 410
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 411
    .line 412
    .line 413
    move-result-object v9

    .line 414
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 415
    .line 416
    .line 417
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 418
    .line 419
    move-object v7, p1

    .line 420
    check-cast v7, Lk2/r;

    .line 421
    .line 422
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 423
    .line 424
    .line 425
    new-instance v10, Lk2/b;

    .line 426
    .line 427
    invoke-direct {v10}, Lk2/b;-><init>()V

    .line 428
    .line 429
    .line 430
    new-instance v6, Lk2/i;

    .line 431
    .line 432
    const/4 v11, 0x0

    .line 433
    invoke-direct/range {v6 .. v11}, Lk2/i;-><init>(Lk2/r;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 434
    .line 435
    .line 436
    invoke-virtual {v7, v6}, Lk2/r;->b(Lk2/o;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v10, v4, v5}, Lk2/b;->A2(J)Landroid/os/Bundle;

    .line 440
    .line 441
    .line 442
    move-result-object p1

    .line 443
    const-class p2, Ljava/util/List;

    .line 444
    .line 445
    invoke-static {p1, p2}, Lk2/b;->d3(Landroid/os/Bundle;Ljava/lang/Class;)Ljava/lang/Object;

    .line 446
    .line 447
    .line 448
    move-result-object p1

    .line 449
    check-cast p1, Ljava/util/List;

    .line 450
    .line 451
    if-nez p1, :cond_2

    .line 452
    .line 453
    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 454
    .line 455
    :cond_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 456
    .line 457
    .line 458
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeList(Ljava/util/List;)V

    .line 459
    .line 460
    .line 461
    goto/16 :goto_5

    .line 462
    .line 463
    :pswitch_b
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 464
    .line 465
    .line 466
    move-result-object v4

    .line 467
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 468
    .line 469
    .line 470
    move-result-object v5

    .line 471
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 472
    .line 473
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/ads/y5;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 474
    .line 475
    .line 476
    move-result-object p1

    .line 477
    move-object v6, p1

    .line 478
    check-cast v6, Landroid/os/Bundle;

    .line 479
    .line 480
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 481
    .line 482
    .line 483
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 484
    .line 485
    move-object v3, p1

    .line 486
    check-cast v3, Lk2/r;

    .line 487
    .line 488
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 489
    .line 490
    .line 491
    new-instance v2, Lk2/h;

    .line 492
    .line 493
    const/4 v7, 0x0

    .line 494
    invoke-direct/range {v2 .. v7}, Lk2/h;-><init>(Lk2/r;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;I)V

    .line 495
    .line 496
    .line 497
    invoke-virtual {v3, v2}, Lk2/r;->b(Lk2/o;)V

    .line 498
    .line 499
    .line 500
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 501
    .line 502
    .line 503
    goto/16 :goto_5

    .line 504
    .line 505
    :pswitch_c
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 506
    .line 507
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/ads/y5;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 508
    .line 509
    .line 510
    move-result-object p1

    .line 511
    check-cast p1, Landroid/os/Bundle;

    .line 512
    .line 513
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 514
    .line 515
    .line 516
    iget-object p2, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 517
    .line 518
    check-cast p2, Lk2/r;

    .line 519
    .line 520
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 521
    .line 522
    .line 523
    new-instance v0, Lk2/g;

    .line 524
    .line 525
    invoke-direct {v0, p2, p1, v2}, Lk2/g;-><init>(Lk2/r;Landroid/os/Bundle;I)V

    .line 526
    .line 527
    .line 528
    invoke-virtual {p2, v0}, Lk2/r;->b(Lk2/o;)V

    .line 529
    .line 530
    .line 531
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 532
    .line 533
    .line 534
    goto/16 :goto_5

    .line 535
    .line 536
    :pswitch_d
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object p1

    .line 540
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 541
    .line 542
    .line 543
    iget-object p2, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 544
    .line 545
    check-cast p2, Lk2/r;

    .line 546
    .line 547
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 548
    .line 549
    .line 550
    new-instance v0, Lk2/b;

    .line 551
    .line 552
    invoke-direct {v0}, Lk2/b;-><init>()V

    .line 553
    .line 554
    .line 555
    new-instance v2, Lk2/m;

    .line 556
    .line 557
    invoke-direct {v2, p2, p1, v0, v1}, Lk2/m;-><init>(Lk2/r;Ljava/lang/Object;Lk2/b;I)V

    .line 558
    .line 559
    .line 560
    invoke-virtual {p2, v2}, Lk2/r;->b(Lk2/o;)V

    .line 561
    .line 562
    .line 563
    const-wide/16 p1, 0x2710

    .line 564
    .line 565
    invoke-virtual {v0, p1, p2}, Lk2/b;->A2(J)Landroid/os/Bundle;

    .line 566
    .line 567
    .line 568
    move-result-object p1

    .line 569
    const-class p2, Ljava/lang/Integer;

    .line 570
    .line 571
    invoke-static {p1, p2}, Lk2/b;->d3(Landroid/os/Bundle;Ljava/lang/Class;)Ljava/lang/Object;

    .line 572
    .line 573
    .line 574
    move-result-object p1

    .line 575
    check-cast p1, Ljava/lang/Integer;

    .line 576
    .line 577
    if-nez p1, :cond_3

    .line 578
    .line 579
    const/16 p1, 0x19

    .line 580
    .line 581
    goto :goto_1

    .line 582
    :cond_3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 583
    .line 584
    .line 585
    move-result p1

    .line 586
    :goto_1
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 587
    .line 588
    .line 589
    invoke-virtual {p3, p1}, Landroid/os/Parcel;->writeInt(I)V

    .line 590
    .line 591
    .line 592
    goto/16 :goto_5

    .line 593
    .line 594
    :pswitch_e
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 595
    .line 596
    .line 597
    move-result-object v8

    .line 598
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 599
    .line 600
    .line 601
    move-result-object v9

    .line 602
    sget-object p1, Lcom/google/android/gms/internal/ads/y5;->a:Ljava/lang/ClassLoader;

    .line 603
    .line 604
    invoke-virtual {p2}, Landroid/os/Parcel;->readInt()I

    .line 605
    .line 606
    .line 607
    move-result p1

    .line 608
    if-eqz p1, :cond_4

    .line 609
    .line 610
    const/4 v10, 0x1

    .line 611
    goto :goto_2

    .line 612
    :cond_4
    const/4 v10, 0x0

    .line 613
    :goto_2
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 614
    .line 615
    .line 616
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 617
    .line 618
    move-object v7, p1

    .line 619
    check-cast v7, Lk2/r;

    .line 620
    .line 621
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 622
    .line 623
    .line 624
    new-instance v11, Lk2/b;

    .line 625
    .line 626
    invoke-direct {v11}, Lk2/b;-><init>()V

    .line 627
    .line 628
    .line 629
    new-instance v6, Lk2/l;

    .line 630
    .line 631
    invoke-direct/range {v6 .. v11}, Lk2/l;-><init>(Lk2/r;Ljava/lang/String;Ljava/lang/String;ZLk2/b;)V

    .line 632
    .line 633
    .line 634
    invoke-virtual {v7, v6}, Lk2/r;->b(Lk2/o;)V

    .line 635
    .line 636
    .line 637
    invoke-virtual {v11, v4, v5}, Lk2/b;->A2(J)Landroid/os/Bundle;

    .line 638
    .line 639
    .line 640
    move-result-object p1

    .line 641
    if-eqz p1, :cond_8

    .line 642
    .line 643
    invoke-virtual {p1}, Landroid/os/BaseBundle;->size()I

    .line 644
    .line 645
    .line 646
    move-result p2

    .line 647
    if-nez p2, :cond_5

    .line 648
    .line 649
    goto :goto_4

    .line 650
    :cond_5
    new-instance p2, Ljava/util/HashMap;

    .line 651
    .line 652
    invoke-virtual {p1}, Landroid/os/BaseBundle;->size()I

    .line 653
    .line 654
    .line 655
    move-result v0

    .line 656
    invoke-direct {p2, v0}, Ljava/util/HashMap;-><init>(I)V

    .line 657
    .line 658
    .line 659
    invoke-virtual {p1}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    .line 660
    .line 661
    .line 662
    move-result-object v0

    .line 663
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    :cond_6
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 668
    .line 669
    .line 670
    move-result v2

    .line 671
    if-eqz v2, :cond_9

    .line 672
    .line 673
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 674
    .line 675
    .line 676
    move-result-object v2

    .line 677
    check-cast v2, Ljava/lang/String;

    .line 678
    .line 679
    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    .line 680
    .line 681
    .line 682
    move-result-object v3

    .line 683
    instance-of v4, v3, Ljava/lang/Double;

    .line 684
    .line 685
    if-nez v4, :cond_7

    .line 686
    .line 687
    instance-of v4, v3, Ljava/lang/Long;

    .line 688
    .line 689
    if-nez v4, :cond_7

    .line 690
    .line 691
    instance-of v4, v3, Ljava/lang/String;

    .line 692
    .line 693
    if-eqz v4, :cond_6

    .line 694
    .line 695
    :cond_7
    invoke-virtual {p2, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 696
    .line 697
    .line 698
    goto :goto_3

    .line 699
    :cond_8
    :goto_4
    sget-object p2, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    .line 700
    .line 701
    :cond_9
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 702
    .line 703
    .line 704
    invoke-virtual {p3, p2}, Landroid/os/Parcel;->writeMap(Ljava/util/Map;)V

    .line 705
    .line 706
    .line 707
    goto/16 :goto_5

    .line 708
    .line 709
    :pswitch_f
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 710
    .line 711
    .line 712
    move-result-object v4

    .line 713
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 714
    .line 715
    .line 716
    move-result-object v5

    .line 717
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 718
    .line 719
    .line 720
    move-result-object p1

    .line 721
    invoke-static {p1}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 722
    .line 723
    .line 724
    move-result-object p1

    .line 725
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 726
    .line 727
    .line 728
    if-eqz p1, :cond_a

    .line 729
    .line 730
    invoke-static {p1}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 731
    .line 732
    .line 733
    move-result-object v6

    .line 734
    :cond_a
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 735
    .line 736
    move-object v3, p1

    .line 737
    check-cast v3, Lk2/r;

    .line 738
    .line 739
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 740
    .line 741
    .line 742
    new-instance v2, Lk2/i;

    .line 743
    .line 744
    const/4 v7, 0x3

    .line 745
    invoke-direct/range {v2 .. v7}, Lk2/i;-><init>(Lk2/r;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 746
    .line 747
    .line 748
    invoke-virtual {v3, v2}, Lk2/r;->b(Lk2/o;)V

    .line 749
    .line 750
    .line 751
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 752
    .line 753
    .line 754
    goto :goto_5

    .line 755
    :pswitch_10
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 756
    .line 757
    .line 758
    move-result-object v6

    .line 759
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 760
    .line 761
    .line 762
    move-result-object v7

    .line 763
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 764
    .line 765
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/ads/y5;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 766
    .line 767
    .line 768
    move-result-object p1

    .line 769
    move-object v8, p1

    .line 770
    check-cast v8, Landroid/os/Bundle;

    .line 771
    .line 772
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 773
    .line 774
    .line 775
    iget-object p1, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 776
    .line 777
    move-object v5, p1

    .line 778
    check-cast v5, Lk2/r;

    .line 779
    .line 780
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 781
    .line 782
    .line 783
    new-instance v4, Lk2/h;

    .line 784
    .line 785
    const/4 v9, 0x1

    .line 786
    invoke-direct/range {v4 .. v9}, Lk2/h;-><init>(Lk2/r;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;I)V

    .line 787
    .line 788
    .line 789
    invoke-virtual {v5, v4}, Lk2/r;->b(Lk2/o;)V

    .line 790
    .line 791
    .line 792
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 793
    .line 794
    .line 795
    goto :goto_5

    .line 796
    :pswitch_11
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 797
    .line 798
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/ads/y5;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 799
    .line 800
    .line 801
    move-result-object p1

    .line 802
    check-cast p1, Landroid/os/Bundle;

    .line 803
    .line 804
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 805
    .line 806
    .line 807
    iget-object p2, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 808
    .line 809
    check-cast p2, Lk2/r;

    .line 810
    .line 811
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 812
    .line 813
    .line 814
    new-instance v0, Lk2/b;

    .line 815
    .line 816
    invoke-direct {v0}, Lk2/b;-><init>()V

    .line 817
    .line 818
    .line 819
    new-instance v3, Lk2/m;

    .line 820
    .line 821
    invoke-direct {v3, p2, p1, v0, v2}, Lk2/m;-><init>(Lk2/r;Ljava/lang/Object;Lk2/b;I)V

    .line 822
    .line 823
    .line 824
    invoke-virtual {p2, v3}, Lk2/r;->b(Lk2/o;)V

    .line 825
    .line 826
    .line 827
    invoke-virtual {v0, v4, v5}, Lk2/b;->A2(J)Landroid/os/Bundle;

    .line 828
    .line 829
    .line 830
    move-result-object p1

    .line 831
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 832
    .line 833
    .line 834
    invoke-static {p3, p1}, Lcom/google/android/gms/internal/ads/y5;->d(Landroid/os/Parcel;Landroid/os/Parcelable;)V

    .line 835
    .line 836
    .line 837
    goto :goto_5

    .line 838
    :pswitch_12
    sget-object p1, Landroid/os/Bundle;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 839
    .line 840
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/ads/y5;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 841
    .line 842
    .line 843
    move-result-object p1

    .line 844
    check-cast p1, Landroid/os/Bundle;

    .line 845
    .line 846
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 847
    .line 848
    .line 849
    iget-object p2, v0, Landroidx/media/j;->l:Ljava/lang/Object;

    .line 850
    .line 851
    check-cast p2, Lk2/r;

    .line 852
    .line 853
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 854
    .line 855
    .line 856
    new-instance v0, Lk2/b;

    .line 857
    .line 858
    invoke-direct {v0}, Lk2/b;-><init>()V

    .line 859
    .line 860
    .line 861
    new-instance v3, Lk2/m;

    .line 862
    .line 863
    invoke-direct {v3, p2, p1, v0, v2}, Lk2/m;-><init>(Lk2/r;Ljava/lang/Object;Lk2/b;I)V

    .line 864
    .line 865
    .line 866
    invoke-virtual {p2, v3}, Lk2/r;->b(Lk2/o;)V

    .line 867
    .line 868
    .line 869
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 870
    .line 871
    .line 872
    :goto_5
    return v1

    .line 873
    :pswitch_13
    if-ne p1, v1, :cond_b

    .line 874
    .line 875
    sget-object p1, Landroid/os/ParcelFileDescriptor;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 876
    .line 877
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/ads/y5;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 878
    .line 879
    .line 880
    move-result-object p1

    .line 881
    check-cast p1, Landroid/os/ParcelFileDescriptor;

    .line 882
    .line 883
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 884
    .line 885
    .line 886
    check-cast v0, Lcom/google/android/gms/internal/ads/Cd;

    .line 887
    .line 888
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/Cd;->b(Ljava/lang/Object;)Z

    .line 889
    .line 890
    .line 891
    goto :goto_6

    .line 892
    :cond_b
    const/4 v1, 0x0

    .line 893
    :goto_6
    return v1

    .line 894
    nop

    .line 895
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
    .end packed-switch

    .line 896
    .line 897
    .line 898
    .line 899
    .line 900
    .line 901
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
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
