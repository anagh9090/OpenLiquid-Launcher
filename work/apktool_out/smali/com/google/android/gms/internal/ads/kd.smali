.class public abstract Lcom/google/android/gms/internal/ads/kd;
.super Lcom/google/android/gms/internal/ads/x5;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/ld;


# static fields
.field public static final synthetic k:I


# virtual methods
.method public final F3(ILandroid/os/Parcel;Landroid/os/Parcel;)Z
    .locals 10

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    packed-switch p1, :pswitch_data_0

    .line 5
    .line 6
    .line 7
    return v0

    .line 8
    :pswitch_0
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    invoke-static {p1}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    invoke-static {v3}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    invoke-virtual {p2}, Landroid/os/Parcel;->readString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    invoke-static {v5}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 33
    .line 34
    .line 35
    move-result-object v5

    .line 36
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 37
    .line 38
    .line 39
    move-object p2, p0

    .line 40
    check-cast p2, LK1/g;

    .line 41
    .line 42
    sget-object v6, Lcom/google/android/gms/internal/ads/u7;->P8:Lcom/google/android/gms/internal/ads/r7;

    .line 43
    .line 44
    sget-object v7, LB1/r;->d:LB1/r;

    .line 45
    .line 46
    iget-object v7, v7, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 47
    .line 48
    invoke-virtual {v7, v6}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    check-cast v6, Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    if-nez v6, :cond_0

    .line 59
    .line 60
    new-instance p1, Ld2/b;

    .line 61
    .line 62
    invoke-direct {p1, v2}, Ld2/b;-><init>(Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    goto/16 :goto_2

    .line 66
    .line 67
    :cond_0
    invoke-static {p1}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    check-cast p1, Landroid/content/Context;

    .line 72
    .line 73
    invoke-static {v3}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    check-cast v3, Lp/f;

    .line 78
    .line 79
    invoke-static {v5}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v5

    .line 83
    check-cast v5, Lcom/google/android/gms/internal/ads/D7;

    .line 84
    .line 85
    iget-object v6, p2, LK1/g;->O:Lcom/google/android/gms/internal/ads/k;

    .line 86
    .line 87
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    if-eqz p1, :cond_6

    .line 91
    .line 92
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 93
    .line 94
    .line 95
    move-result v7

    .line 96
    if-nez v7, :cond_5

    .line 97
    .line 98
    if-eqz v3, :cond_4

    .line 99
    .line 100
    iput-object p1, v6, Lcom/google/android/gms/internal/ads/k;->j:Ljava/lang/Object;

    .line 101
    .line 102
    iput-object v4, v6, Lcom/google/android/gms/internal/ads/k;->h:Ljava/lang/Object;

    .line 103
    .line 104
    new-instance p1, Lcom/google/android/gms/internal/ads/D7;

    .line 105
    .line 106
    invoke-direct {p1, v6, v5}, Lcom/google/android/gms/internal/ads/D7;-><init>(Lcom/google/android/gms/internal/ads/k;Lcom/google/android/gms/internal/ads/D7;)V

    .line 107
    .line 108
    .line 109
    iput-object p1, v6, Lcom/google/android/gms/internal/ads/k;->f:Ljava/lang/Object;

    .line 110
    .line 111
    new-instance v4, Lp/c;

    .line 112
    .line 113
    invoke-direct {v4, p1}, Lp/c;-><init>(Lcom/google/android/gms/internal/ads/D7;)V

    .line 114
    .line 115
    .line 116
    iget-object p1, v3, Lp/f;->a:La/d;

    .line 117
    .line 118
    :try_start_0
    invoke-interface {p1, v4}, La/d;->X2(Lp/c;)Z

    .line 119
    .line 120
    .line 121
    move-result v5
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 122
    if-nez v5, :cond_1

    .line 123
    .line 124
    goto :goto_0

    .line 125
    :cond_1
    new-instance v2, Lm3/d;

    .line 126
    .line 127
    iget-object v3, v3, Lp/f;->b:Landroid/content/ComponentName;

    .line 128
    .line 129
    invoke-direct {v2, p1, v4, v3}, Lm3/d;-><init>(La/d;Lp/c;Landroid/content/ComponentName;)V

    .line 130
    .line 131
    .line 132
    goto :goto_0

    .line 133
    :catch_0
    nop

    .line 134
    :goto_0
    iput-object v2, v6, Lcom/google/android/gms/internal/ads/k;->g:Ljava/lang/Object;

    .line 135
    .line 136
    if-nez v2, :cond_2

    .line 137
    .line 138
    const-string p1, "CustomTabsClient failed to create new session."

    .line 139
    .line 140
    invoke-static {p1}, LE1/k;->e(Ljava/lang/String;)V

    .line 141
    .line 142
    .line 143
    :cond_2
    sget-object p1, Lcom/google/android/gms/internal/ads/a8;->a:Lcom/google/android/gms/internal/ads/O3;

    .line 144
    .line 145
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/O3;->t()Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p1

    .line 149
    check-cast p1, Ljava/lang/Boolean;

    .line 150
    .line 151
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    if-eqz p1, :cond_3

    .line 156
    .line 157
    iget-object p1, p2, LK1/g;->P:LK1/s;

    .line 158
    .line 159
    monitor-enter p1

    .line 160
    :try_start_1
    invoke-virtual {p1, v1}, LK1/s;->c(Z)V

    .line 161
    .line 162
    .line 163
    invoke-virtual {p1, v0}, LK1/s;->c(Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 164
    .line 165
    .line 166
    monitor-exit p1

    .line 167
    goto :goto_1

    .line 168
    :catchall_0
    move-exception v0

    .line 169
    move-object p2, v0

    .line 170
    :try_start_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 171
    throw p2

    .line 172
    :cond_3
    :goto_1
    iget-object p1, v6, Lcom/google/android/gms/internal/ads/k;->g:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast p1, Lm3/d;

    .line 175
    .line 176
    new-instance p2, Ld2/b;

    .line 177
    .line 178
    invoke-direct {p2, p1}, Ld2/b;-><init>(Ljava/lang/Object;)V

    .line 179
    .line 180
    .line 181
    move-object p1, p2

    .line 182
    :goto_2
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 183
    .line 184
    .line 185
    invoke-static {p3, p1}, Lcom/google/android/gms/internal/ads/y5;->e(Landroid/os/Parcel;Landroid/os/IInterface;)V

    .line 186
    .line 187
    .line 188
    return v1

    .line 189
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 190
    .line 191
    const-string p2, "CustomTabsClient parameter is null"

    .line 192
    .line 193
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 194
    .line 195
    .line 196
    throw p1

    .line 197
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 198
    .line 199
    const-string p2, "Origin parameter is empty or null"

    .line 200
    .line 201
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw p1

    .line 205
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 206
    .line 207
    const-string p2, "App Context parameter is null"

    .line 208
    .line 209
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 210
    .line 211
    .line 212
    throw p1

    .line 213
    :pswitch_1
    sget-object p1, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 214
    .line 215
    invoke-virtual {p2, p1}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 216
    .line 217
    .line 218
    move-result-object p1

    .line 219
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 220
    .line 221
    .line 222
    move-result-object v0

    .line 223
    invoke-static {v0}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/Lb;->G3(Landroid/os/IBinder;)Lcom/google/android/gms/internal/ads/Mb;

    .line 232
    .line 233
    .line 234
    move-result-object v2

    .line 235
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 236
    .line 237
    .line 238
    move-object p2, p0

    .line 239
    check-cast p2, LK1/g;

    .line 240
    .line 241
    invoke-virtual {p2, p1, v0, v2, v1}, LK1/g;->K3(Ljava/util/ArrayList;Ld2/a;Lcom/google/android/gms/internal/ads/Mb;Z)V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 245
    .line 246
    .line 247
    return v1

    .line 248
    :pswitch_2
    sget-object p1, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 249
    .line 250
    invoke-virtual {p2, p1}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 251
    .line 252
    .line 253
    move-result-object p1

    .line 254
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 255
    .line 256
    .line 257
    move-result-object v0

    .line 258
    invoke-static {v0}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 263
    .line 264
    .line 265
    move-result-object v2

    .line 266
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/Lb;->G3(Landroid/os/IBinder;)Lcom/google/android/gms/internal/ads/Mb;

    .line 267
    .line 268
    .line 269
    move-result-object v2

    .line 270
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 271
    .line 272
    .line 273
    move-object p2, p0

    .line 274
    check-cast p2, LK1/g;

    .line 275
    .line 276
    invoke-virtual {p2, p1, v0, v2, v1}, LK1/g;->L3(Ljava/util/ArrayList;Ld2/a;Lcom/google/android/gms/internal/ads/Mb;Z)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 280
    .line 281
    .line 282
    return v1

    .line 283
    :pswitch_3
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 284
    .line 285
    .line 286
    move-result-object p1

    .line 287
    invoke-static {p1}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 288
    .line 289
    .line 290
    move-result-object p1

    .line 291
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 292
    .line 293
    .line 294
    move-object p2, p0

    .line 295
    check-cast p2, LK1/g;

    .line 296
    .line 297
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->E8:Lcom/google/android/gms/internal/ads/r7;

    .line 298
    .line 299
    sget-object v2, LB1/r;->d:LB1/r;

    .line 300
    .line 301
    iget-object v3, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 302
    .line 303
    invoke-virtual {v3, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v0

    .line 307
    check-cast v0, Ljava/lang/Boolean;

    .line 308
    .line 309
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 310
    .line 311
    .line 312
    move-result v0

    .line 313
    if-nez v0, :cond_7

    .line 314
    .line 315
    goto :goto_3

    .line 316
    :cond_7
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->M6:Lcom/google/android/gms/internal/ads/r7;

    .line 317
    .line 318
    iget-object v2, v2, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 319
    .line 320
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 321
    .line 322
    .line 323
    move-result-object v3

    .line 324
    check-cast v3, Ljava/lang/Boolean;

    .line 325
    .line 326
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 327
    .line 328
    .line 329
    move-result v3

    .line 330
    if-nez v3, :cond_8

    .line 331
    .line 332
    invoke-virtual {p2}, LK1/g;->J3()V

    .line 333
    .line 334
    .line 335
    :cond_8
    invoke-static {p1}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object p1

    .line 339
    move-object v4, p1

    .line 340
    check-cast v4, Landroid/webkit/WebView;

    .line 341
    .line 342
    if-nez v4, :cond_9

    .line 343
    .line 344
    const-string p1, "The webView cannot be null."

    .line 345
    .line 346
    invoke-static {p1}, LE1/k;->e(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    goto :goto_3

    .line 350
    :cond_9
    new-instance v3, LK1/a;

    .line 351
    .line 352
    iget-object v8, p2, LK1/g;->o:Lcom/google/android/gms/internal/ads/Jq;

    .line 353
    .line 354
    iget-object v9, p2, LK1/g;->P:LK1/s;

    .line 355
    .line 356
    iget-object v5, p2, LK1/g;->n:Lcom/google/android/gms/internal/ads/L4;

    .line 357
    .line 358
    iget-object v6, p2, LK1/g;->v:Lcom/google/android/gms/internal/ads/nl;

    .line 359
    .line 360
    iget-object v7, p2, LK1/g;->w:Lcom/google/android/gms/internal/ads/Nr;

    .line 361
    .line 362
    invoke-direct/range {v3 .. v9}, LK1/a;-><init>(Landroid/webkit/WebView;Lcom/google/android/gms/internal/ads/L4;Lcom/google/android/gms/internal/ads/nl;Lcom/google/android/gms/internal/ads/Nr;Lcom/google/android/gms/internal/ads/Jq;LK1/s;)V

    .line 363
    .line 364
    .line 365
    const-string p1, "gmaSdk"

    .line 366
    .line 367
    invoke-virtual {v4, v3, p1}, Landroid/webkit/WebView;->addJavascriptInterface(Ljava/lang/Object;Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->O8:Lcom/google/android/gms/internal/ads/r7;

    .line 371
    .line 372
    invoke-virtual {v2, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 373
    .line 374
    .line 375
    move-result-object p1

    .line 376
    check-cast p1, Ljava/lang/Boolean;

    .line 377
    .line 378
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 379
    .line 380
    .line 381
    move-result p1

    .line 382
    if-eqz p1, :cond_a

    .line 383
    .line 384
    sget-object p1, LA1/r;->A:LA1/r;

    .line 385
    .line 386
    iget-object p1, p1, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 387
    .line 388
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/wd;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 389
    .line 390
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 391
    .line 392
    .line 393
    :cond_a
    invoke-virtual {v2, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object p1

    .line 397
    check-cast p1, Ljava/lang/Boolean;

    .line 398
    .line 399
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 400
    .line 401
    .line 402
    move-result p1

    .line 403
    if-eqz p1, :cond_b

    .line 404
    .line 405
    invoke-virtual {p2}, LK1/g;->J3()V

    .line 406
    .line 407
    .line 408
    :cond_b
    :goto_3
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 409
    .line 410
    .line 411
    return v1

    .line 412
    :pswitch_4
    sget-object p1, Lcom/google/android/gms/internal/ads/Pb;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 413
    .line 414
    invoke-static {p2, p1}, Lcom/google/android/gms/internal/ads/y5;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 415
    .line 416
    .line 417
    move-result-object p1

    .line 418
    check-cast p1, Lcom/google/android/gms/internal/ads/Pb;

    .line 419
    .line 420
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 421
    .line 422
    .line 423
    move-object p2, p0

    .line 424
    check-cast p2, LK1/g;

    .line 425
    .line 426
    iput-object p1, p2, LK1/g;->s:Lcom/google/android/gms/internal/ads/Pb;

    .line 427
    .line 428
    iget-object p1, p2, LK1/g;->p:Lcom/google/android/gms/internal/ads/Sq;

    .line 429
    .line 430
    invoke-virtual {p1, v1}, Lcom/google/android/gms/internal/ads/Sq;->b(I)V

    .line 431
    .line 432
    .line 433
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 434
    .line 435
    .line 436
    return v1

    .line 437
    :pswitch_5
    sget-object p1, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 438
    .line 439
    invoke-virtual {p2, p1}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 440
    .line 441
    .line 442
    move-result-object p1

    .line 443
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 444
    .line 445
    .line 446
    move-result-object v2

    .line 447
    invoke-static {v2}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 448
    .line 449
    .line 450
    move-result-object v2

    .line 451
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 452
    .line 453
    .line 454
    move-result-object v3

    .line 455
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/Lb;->G3(Landroid/os/IBinder;)Lcom/google/android/gms/internal/ads/Mb;

    .line 456
    .line 457
    .line 458
    move-result-object v3

    .line 459
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 460
    .line 461
    .line 462
    move-object p2, p0

    .line 463
    check-cast p2, LK1/g;

    .line 464
    .line 465
    invoke-virtual {p2, p1, v2, v3, v0}, LK1/g;->K3(Ljava/util/ArrayList;Ld2/a;Lcom/google/android/gms/internal/ads/Mb;Z)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 469
    .line 470
    .line 471
    return v1

    .line 472
    :pswitch_6
    sget-object p1, Landroid/net/Uri;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 473
    .line 474
    invoke-virtual {p2, p1}, Landroid/os/Parcel;->createTypedArrayList(Landroid/os/Parcelable$Creator;)Ljava/util/ArrayList;

    .line 475
    .line 476
    .line 477
    move-result-object p1

    .line 478
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 479
    .line 480
    .line 481
    move-result-object v2

    .line 482
    invoke-static {v2}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 483
    .line 484
    .line 485
    move-result-object v2

    .line 486
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 487
    .line 488
    .line 489
    move-result-object v3

    .line 490
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/Lb;->G3(Landroid/os/IBinder;)Lcom/google/android/gms/internal/ads/Mb;

    .line 491
    .line 492
    .line 493
    move-result-object v3

    .line 494
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 495
    .line 496
    .line 497
    move-object p2, p0

    .line 498
    check-cast p2, LK1/g;

    .line 499
    .line 500
    invoke-virtual {p2, p1, v2, v3, v0}, LK1/g;->L3(Ljava/util/ArrayList;Ld2/a;Lcom/google/android/gms/internal/ads/Mb;Z)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 504
    .line 505
    .line 506
    return v1

    .line 507
    :pswitch_7
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 508
    .line 509
    .line 510
    move-result-object p1

    .line 511
    invoke-static {p1}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 512
    .line 513
    .line 514
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 515
    .line 516
    .line 517
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 518
    .line 519
    .line 520
    invoke-virtual {p3, v2}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 521
    .line 522
    .line 523
    return v1

    .line 524
    :pswitch_8
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 525
    .line 526
    .line 527
    move-result-object p1

    .line 528
    invoke-static {p1}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 529
    .line 530
    .line 531
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 532
    .line 533
    .line 534
    move-result-object p1

    .line 535
    invoke-static {p1}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 536
    .line 537
    .line 538
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 542
    .line 543
    .line 544
    invoke-virtual {p3, v2}, Landroid/os/Parcel;->writeStrongBinder(Landroid/os/IBinder;)V

    .line 545
    .line 546
    .line 547
    return v1

    .line 548
    :pswitch_9
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 549
    .line 550
    .line 551
    move-result-object p1

    .line 552
    invoke-static {p1}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 553
    .line 554
    .line 555
    move-result-object p1

    .line 556
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 557
    .line 558
    .line 559
    move-object p2, p0

    .line 560
    check-cast p2, LK1/g;

    .line 561
    .line 562
    sget-object v3, Lcom/google/android/gms/internal/ads/u7;->O6:Lcom/google/android/gms/internal/ads/r7;

    .line 563
    .line 564
    sget-object v4, LB1/r;->d:LB1/r;

    .line 565
    .line 566
    iget-object v4, v4, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 567
    .line 568
    invoke-virtual {v4, v3}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 569
    .line 570
    .line 571
    move-result-object v3

    .line 572
    check-cast v3, Ljava/lang/Boolean;

    .line 573
    .line 574
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 575
    .line 576
    .line 577
    move-result v3

    .line 578
    if-nez v3, :cond_c

    .line 579
    .line 580
    goto :goto_5

    .line 581
    :cond_c
    invoke-static {p1}, Ld2/b;->U2(Ld2/a;)Ljava/lang/Object;

    .line 582
    .line 583
    .line 584
    move-result-object p1

    .line 585
    check-cast p1, Landroid/view/MotionEvent;

    .line 586
    .line 587
    iget-object v3, p2, LK1/g;->s:Lcom/google/android/gms/internal/ads/Pb;

    .line 588
    .line 589
    if-nez v3, :cond_d

    .line 590
    .line 591
    goto :goto_4

    .line 592
    :cond_d
    iget-object v2, v3, Lcom/google/android/gms/internal/ads/Pb;->k:Landroid/view/View;

    .line 593
    .line 594
    :goto_4
    const/4 v3, 0x2

    .line 595
    new-array v3, v3, [I

    .line 596
    .line 597
    if-eqz v2, :cond_e

    .line 598
    .line 599
    invoke-virtual {v2, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 600
    .line 601
    .line 602
    :cond_e
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawX()F

    .line 603
    .line 604
    .line 605
    move-result v2

    .line 606
    float-to-int v2, v2

    .line 607
    aget v0, v3, v0

    .line 608
    .line 609
    sub-int/2addr v2, v0

    .line 610
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getRawY()F

    .line 611
    .line 612
    .line 613
    move-result v0

    .line 614
    float-to-int v0, v0

    .line 615
    aget v3, v3, v1

    .line 616
    .line 617
    sub-int/2addr v0, v3

    .line 618
    new-instance v3, Landroid/graphics/Point;

    .line 619
    .line 620
    invoke-direct {v3, v2, v0}, Landroid/graphics/Point;-><init>(II)V

    .line 621
    .line 622
    .line 623
    iput-object v3, p2, LK1/g;->t:Landroid/graphics/Point;

    .line 624
    .line 625
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 626
    .line 627
    .line 628
    move-result v0

    .line 629
    if-nez v0, :cond_f

    .line 630
    .line 631
    iget-object v0, p2, LK1/g;->t:Landroid/graphics/Point;

    .line 632
    .line 633
    iput-object v0, p2, LK1/g;->u:Landroid/graphics/Point;

    .line 634
    .line 635
    :cond_f
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    .line 636
    .line 637
    .line 638
    move-result-object p1

    .line 639
    iget-object v0, p2, LK1/g;->t:Landroid/graphics/Point;

    .line 640
    .line 641
    iget v2, v0, Landroid/graphics/Point;->x:I

    .line 642
    .line 643
    int-to-float v2, v2

    .line 644
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 645
    .line 646
    int-to-float v0, v0

    .line 647
    invoke-virtual {p1, v2, v0}, Landroid/view/MotionEvent;->setLocation(FF)V

    .line 648
    .line 649
    .line 650
    iget-object p2, p2, LK1/g;->n:Lcom/google/android/gms/internal/ads/L4;

    .line 651
    .line 652
    iget-object p2, p2, Lcom/google/android/gms/internal/ads/L4;->b:Lcom/google/android/gms/internal/ads/J4;

    .line 653
    .line 654
    invoke-interface {p2, p1}, Lcom/google/android/gms/internal/ads/J4;->a(Landroid/view/MotionEvent;)V

    .line 655
    .line 656
    .line 657
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    .line 658
    .line 659
    .line 660
    :goto_5
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 661
    .line 662
    .line 663
    return v1

    .line 664
    :pswitch_a
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 665
    .line 666
    .line 667
    move-result-object p1

    .line 668
    invoke-static {p1}, Ld2/b;->A2(Landroid/os/IBinder;)Ld2/a;

    .line 669
    .line 670
    .line 671
    move-result-object p1

    .line 672
    sget-object v0, Lcom/google/android/gms/internal/ads/pd;->CREATOR:Landroid/os/Parcelable$Creator;

    .line 673
    .line 674
    invoke-static {p2, v0}, Lcom/google/android/gms/internal/ads/y5;->a(Landroid/os/Parcel;Landroid/os/Parcelable$Creator;)Landroid/os/Parcelable;

    .line 675
    .line 676
    .line 677
    move-result-object v0

    .line 678
    check-cast v0, Lcom/google/android/gms/internal/ads/pd;

    .line 679
    .line 680
    invoke-virtual {p2}, Landroid/os/Parcel;->readStrongBinder()Landroid/os/IBinder;

    .line 681
    .line 682
    .line 683
    move-result-object v3

    .line 684
    if-nez v3, :cond_10

    .line 685
    .line 686
    goto :goto_6

    .line 687
    :cond_10
    const-string v2, "com.google.android.gms.ads.internal.signals.ISignalCallback"

    .line 688
    .line 689
    invoke-interface {v3, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    .line 690
    .line 691
    .line 692
    move-result-object v4

    .line 693
    instance-of v5, v4, Lcom/google/android/gms/internal/ads/id;

    .line 694
    .line 695
    if-eqz v5, :cond_11

    .line 696
    .line 697
    move-object v2, v4

    .line 698
    check-cast v2, Lcom/google/android/gms/internal/ads/id;

    .line 699
    .line 700
    goto :goto_6

    .line 701
    :cond_11
    new-instance v4, Lcom/google/android/gms/internal/ads/hd;

    .line 702
    .line 703
    const/4 v5, 0x0

    .line 704
    invoke-direct {v4, v3, v2, v5}, Lcom/google/android/gms/internal/ads/w5;-><init>(Landroid/os/IBinder;Ljava/lang/String;I)V

    .line 705
    .line 706
    .line 707
    move-object v2, v4

    .line 708
    :goto_6
    invoke-static {p2}, Lcom/google/android/gms/internal/ads/y5;->b(Landroid/os/Parcel;)V

    .line 709
    .line 710
    .line 711
    move-object p2, p0

    .line 712
    check-cast p2, LK1/g;

    .line 713
    .line 714
    invoke-virtual {p2, p1, v0, v2}, LK1/g;->T2(Ld2/a;Lcom/google/android/gms/internal/ads/pd;Lcom/google/android/gms/internal/ads/id;)V

    .line 715
    .line 716
    .line 717
    invoke-virtual {p3}, Landroid/os/Parcel;->writeNoException()V

    .line 718
    .line 719
    .line 720
    return v1

    .line 721
    :pswitch_data_0
    .packed-switch 0x1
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
