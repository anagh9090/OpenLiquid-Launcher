.class public final Lcom/google/android/gms/internal/ads/e9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/m9;


# instance fields
.field public final synthetic k:I

.field public final l:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/e9;->k:I

    iput-object p2, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 9

    .line 1
    sget-object p1, Lcom/google/android/gms/internal/ads/u7;->w8:Lcom/google/android/gms/internal/ads/r7;

    .line 2
    .line 3
    sget-object v0, LB1/r;->d:LB1/r;

    .line 4
    .line 5
    iget-object v0, v0, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/Boolean;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-nez p1, :cond_0

    .line 18
    .line 19
    goto/16 :goto_7

    .line 20
    .line 21
    :cond_0
    const-string p1, "action"

    .line 22
    .line 23
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Ljava/lang/String;

    .line 28
    .line 29
    const-string v0, "adUnitId"

    .line 30
    .line 31
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    move-object v3, v0

    .line 36
    check-cast v3, Ljava/lang/String;

    .line 37
    .line 38
    const-string v0, "redirectUrl"

    .line 39
    .line 40
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    move-object v4, v0

    .line 45
    check-cast v4, Ljava/lang/String;

    .line 46
    .line 47
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    if-nez v0, :cond_a

    .line 52
    .line 53
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_a

    .line 58
    .line 59
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-nez v0, :cond_a

    .line 64
    .line 65
    const-string v0, "format"

    .line 66
    .line 67
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object p2

    .line 71
    check-cast p2, Ljava/lang/String;

    .line 72
    .line 73
    const-string v0, "load"

    .line 74
    .line 75
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    if-eqz v0, :cond_9

    .line 80
    .line 81
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 82
    .line 83
    .line 84
    move-result v0

    .line 85
    if-eqz v0, :cond_1

    .line 86
    .line 87
    goto/16 :goto_6

    .line 88
    .line 89
    :cond_1
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 90
    .line 91
    move-object v2, p1

    .line 92
    check-cast v2, Lcom/google/android/gms/internal/ads/Vl;

    .line 93
    .line 94
    monitor-enter v2

    .line 95
    :try_start_0
    invoke-virtual {p2}, Ljava/lang/String;->hashCode()I

    .line 96
    .line 97
    .line 98
    move-result p1

    .line 99
    const/4 v0, 0x3

    .line 100
    const/4 v1, 0x2

    .line 101
    const/4 v5, 0x0

    .line 102
    const/4 v6, 0x4

    .line 103
    const/4 v7, 0x1

    .line 104
    const/4 v8, 0x5

    .line 105
    sparse-switch p1, :sswitch_data_0

    .line 106
    .line 107
    .line 108
    goto :goto_0

    .line 109
    :sswitch_0
    const-string p1, "BANNER"

    .line 110
    .line 111
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    if-eqz p1, :cond_2

    .line 116
    .line 117
    const/4 p1, 0x1

    .line 118
    goto :goto_1

    .line 119
    :catchall_0
    move-exception v0

    .line 120
    move-object p1, v0

    .line 121
    goto/16 :goto_5

    .line 122
    .line 123
    :sswitch_1
    const-string p1, "REWARDED_INTERSTITIAL"

    .line 124
    .line 125
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result p1

    .line 129
    if-eqz p1, :cond_2

    .line 130
    .line 131
    const/4 p1, 0x5

    .line 132
    goto :goto_1

    .line 133
    :sswitch_2
    const-string p1, "REWARDED"

    .line 134
    .line 135
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 136
    .line 137
    .line 138
    move-result p1

    .line 139
    if-eqz p1, :cond_2

    .line 140
    .line 141
    const/4 p1, 0x4

    .line 142
    goto :goto_1

    .line 143
    :sswitch_3
    const-string p1, "APP_OPEN_AD"

    .line 144
    .line 145
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-eqz p1, :cond_2

    .line 150
    .line 151
    const/4 p1, 0x0

    .line 152
    goto :goto_1

    .line 153
    :sswitch_4
    const-string p1, "INTERSTITIAL"

    .line 154
    .line 155
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    move-result p1

    .line 159
    if-eqz p1, :cond_2

    .line 160
    .line 161
    const/4 p1, 0x2

    .line 162
    goto :goto_1

    .line 163
    :sswitch_5
    const-string p1, "NATIVE"

    .line 164
    .line 165
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 169
    if-eqz p1, :cond_2

    .line 170
    .line 171
    const/4 p1, 0x3

    .line 172
    goto :goto_1

    .line 173
    :cond_2
    :goto_0
    const/4 p1, -0x1

    .line 174
    :goto_1
    if-eqz p1, :cond_8

    .line 175
    .line 176
    if-eq p1, v7, :cond_7

    .line 177
    .line 178
    if-eq p1, v1, :cond_6

    .line 179
    .line 180
    if-eq p1, v0, :cond_5

    .line 181
    .line 182
    if-eq p1, v6, :cond_4

    .line 183
    .line 184
    if-eq p1, v8, :cond_3

    .line 185
    .line 186
    monitor-exit v2

    .line 187
    return-void

    .line 188
    :cond_3
    :try_start_1
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Vl;->I3()Landroid/content/Context;

    .line 189
    .line 190
    .line 191
    move-result-object p1

    .line 192
    invoke-static {}, Lcom/google/android/gms/internal/ads/Vl;->J3()Lu1/d;

    .line 193
    .line 194
    .line 195
    move-result-object p2

    .line 196
    new-instance v0, Lcom/google/android/gms/internal/ads/Rl;

    .line 197
    .line 198
    const/4 v1, 0x2

    .line 199
    invoke-direct {v0, v2, v3, v4, v1}, Lcom/google/android/gms/internal/ads/Rl;-><init>(Lcom/google/android/gms/internal/ads/Vl;Ljava/lang/String;Ljava/lang/String;I)V

    .line 200
    .line 201
    .line 202
    invoke-static {p1, v3, p2, v0}, Lcom/google/android/gms/internal/ads/Rc;->a(Landroid/content/Context;Ljava/lang/String;Lu1/d;Lcom/google/android/gms/internal/ads/Rl;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 203
    .line 204
    .line 205
    monitor-exit v2

    .line 206
    return-void

    .line 207
    :cond_4
    :try_start_2
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Vl;->I3()Landroid/content/Context;

    .line 208
    .line 209
    .line 210
    move-result-object p1

    .line 211
    invoke-static {}, Lcom/google/android/gms/internal/ads/Vl;->J3()Lu1/d;

    .line 212
    .line 213
    .line 214
    move-result-object p2

    .line 215
    new-instance v0, Lcom/google/android/gms/internal/ads/Rl;

    .line 216
    .line 217
    const/4 v1, 0x1

    .line 218
    invoke-direct {v0, v2, v3, v4, v1}, Lcom/google/android/gms/internal/ads/Rl;-><init>(Lcom/google/android/gms/internal/ads/Vl;Ljava/lang/String;Ljava/lang/String;I)V

    .line 219
    .line 220
    .line 221
    invoke-static {p1, v3, p2, v0}, Lcom/google/android/gms/internal/ads/Mc;->a(Landroid/content/Context;Ljava/lang/String;Lu1/d;Lcom/google/android/gms/internal/ads/Rl;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 222
    .line 223
    .line 224
    monitor-exit v2

    .line 225
    return-void

    .line 226
    :cond_5
    :try_start_3
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Vl;->I3()Landroid/content/Context;

    .line 227
    .line 228
    .line 229
    move-result-object p1

    .line 230
    const-string p2, "context cannot be null"

    .line 231
    .line 232
    invoke-static {p1, p2}, LW1/w;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 233
    .line 234
    .line 235
    sget-object p2, LB1/p;->f:LB1/p;

    .line 236
    .line 237
    iget-object p2, p2, LB1/p;->b:LB1/n;

    .line 238
    .line 239
    new-instance v0, Lcom/google/android/gms/internal/ads/ya;

    .line 240
    .line 241
    invoke-direct {v0}, Lcom/google/android/gms/internal/ads/ya;-><init>()V

    .line 242
    .line 243
    .line 244
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 245
    .line 246
    .line 247
    new-instance v1, LB1/j;

    .line 248
    .line 249
    invoke-direct {v1, p2, p1, v3, v0}, LB1/j;-><init>(LB1/n;Landroid/content/Context;Ljava/lang/String;Lcom/google/android/gms/internal/ads/ya;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v1, p1, v5}, LB1/o;->d(Landroid/content/Context;Z)Ljava/lang/Object;

    .line 253
    .line 254
    .line 255
    move-result-object p2

    .line 256
    check-cast p2, LB1/F;

    .line 257
    .line 258
    new-instance v1, Lcom/google/android/gms/internal/ads/Qq;

    .line 259
    .line 260
    const/16 v5, 0x11

    .line 261
    .line 262
    const/4 v6, 0x0

    .line 263
    invoke-direct/range {v1 .. v6}, Lcom/google/android/gms/internal/ads/Qq;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IZ)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 264
    .line 265
    .line 266
    :try_start_4
    new-instance v0, Lcom/google/android/gms/internal/ads/d9;

    .line 267
    .line 268
    const/4 v3, 0x1

    .line 269
    invoke-direct {v0, v3, v1}, Lcom/google/android/gms/internal/ads/d9;-><init>(ILjava/lang/Object;)V

    .line 270
    .line 271
    .line 272
    invoke-interface {p2, v0}, LB1/F;->H2(Lcom/google/android/gms/internal/ads/T8;)V
    :try_end_4
    .catch Landroid/os/RemoteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 273
    .line 274
    .line 275
    goto :goto_2

    .line 276
    :catch_0
    :try_start_5
    invoke-static {v8}, LE1/k;->j(I)Z

    .line 277
    .line 278
    .line 279
    :goto_2
    new-instance v0, Lcom/google/ads/mediation/d;

    .line 280
    .line 281
    invoke-direct {v0, v2, v4}, Lcom/google/ads/mediation/d;-><init>(Lcom/google/android/gms/internal/ads/Vl;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 282
    .line 283
    .line 284
    :try_start_6
    new-instance v1, LB1/T0;

    .line 285
    .line 286
    invoke-direct {v1, v0}, LB1/T0;-><init>(Lu1/a;)V

    .line 287
    .line 288
    .line 289
    invoke-interface {p2, v1}, LB1/F;->S2(LB1/x;)V
    :try_end_6
    .catch Landroid/os/RemoteException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 290
    .line 291
    .line 292
    goto :goto_3

    .line 293
    :catch_1
    :try_start_7
    invoke-static {v8}, LE1/k;->j(I)Z
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 294
    .line 295
    .line 296
    :goto_3
    :try_start_8
    new-instance v0, Lu1/c;

    .line 297
    .line 298
    invoke-interface {p2}, LB1/F;->a()LB1/C;

    .line 299
    .line 300
    .line 301
    move-result-object p2

    .line 302
    invoke-direct {v0, p1, p2}, Lu1/c;-><init>(Landroid/content/Context;LB1/C;)V
    :try_end_8
    .catch Landroid/os/RemoteException; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 303
    .line 304
    .line 305
    goto :goto_4

    .line 306
    :catch_2
    :try_start_9
    invoke-static {}, LE1/k;->f()V

    .line 307
    .line 308
    .line 309
    new-instance p2, LB1/K0;

    .line 310
    .line 311
    invoke-direct {p2}, LB1/E;-><init>()V

    .line 312
    .line 313
    .line 314
    new-instance v0, Lu1/c;

    .line 315
    .line 316
    new-instance v1, LB1/J0;

    .line 317
    .line 318
    invoke-direct {v1, p2}, LB1/J0;-><init>(LB1/K0;)V

    .line 319
    .line 320
    .line 321
    invoke-direct {v0, p1, v1}, Lu1/c;-><init>(Landroid/content/Context;LB1/C;)V

    .line 322
    .line 323
    .line 324
    :goto_4
    invoke-static {}, Lcom/google/android/gms/internal/ads/Vl;->J3()Lu1/d;

    .line 325
    .line 326
    .line 327
    move-result-object p1

    .line 328
    invoke-virtual {v0, p1}, Lu1/c;->a(Lu1/d;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 329
    .line 330
    .line 331
    monitor-exit v2

    .line 332
    goto :goto_7

    .line 333
    :cond_6
    :try_start_a
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Vl;->I3()Landroid/content/Context;

    .line 334
    .line 335
    .line 336
    move-result-object p1

    .line 337
    invoke-static {}, Lcom/google/android/gms/internal/ads/Vl;->J3()Lu1/d;

    .line 338
    .line 339
    .line 340
    move-result-object p2

    .line 341
    new-instance v0, Lcom/google/android/gms/internal/ads/Tl;

    .line 342
    .line 343
    invoke-direct {v0, v2, v3, v4}, Lcom/google/android/gms/internal/ads/Tl;-><init>(Lcom/google/android/gms/internal/ads/Vl;Ljava/lang/String;Ljava/lang/String;)V

    .line 344
    .line 345
    .line 346
    invoke-static {p1, v3, p2, v0}, LF1/a;->a(Landroid/content/Context;Ljava/lang/String;Lu1/d;LF1/b;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 347
    .line 348
    .line 349
    monitor-exit v2

    .line 350
    return-void

    .line 351
    :cond_7
    :try_start_b
    new-instance p1, Lu1/f;

    .line 352
    .line 353
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Vl;->I3()Landroid/content/Context;

    .line 354
    .line 355
    .line 356
    move-result-object p2

    .line 357
    invoke-direct {p1, p2}, Lu1/f;-><init>(Landroid/content/Context;)V

    .line 358
    .line 359
    .line 360
    sget-object p2, Lu1/e;->h:Lu1/e;

    .line 361
    .line 362
    invoke-virtual {p1, p2}, Lu1/h;->setAdSize(Lu1/e;)V

    .line 363
    .line 364
    .line 365
    invoke-virtual {p1, v3}, Lu1/h;->setAdUnitId(Ljava/lang/String;)V

    .line 366
    .line 367
    .line 368
    new-instance p2, Lcom/google/android/gms/internal/ads/Sl;

    .line 369
    .line 370
    invoke-direct {p2, v2, v3, p1, v4}, Lcom/google/android/gms/internal/ads/Sl;-><init>(Lcom/google/android/gms/internal/ads/Vl;Ljava/lang/String;Lu1/f;Ljava/lang/String;)V

    .line 371
    .line 372
    .line 373
    invoke-virtual {p1, p2}, Lu1/h;->setAdListener(Lu1/a;)V

    .line 374
    .line 375
    .line 376
    invoke-static {}, Lcom/google/android/gms/internal/ads/Vl;->J3()Lu1/d;

    .line 377
    .line 378
    .line 379
    move-result-object p2

    .line 380
    invoke-virtual {p1, p2}, Lu1/h;->a(Lu1/d;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 381
    .line 382
    .line 383
    monitor-exit v2

    .line 384
    return-void

    .line 385
    :cond_8
    :try_start_c
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/Vl;->I3()Landroid/content/Context;

    .line 386
    .line 387
    .line 388
    move-result-object p1

    .line 389
    invoke-static {}, Lcom/google/android/gms/internal/ads/Vl;->J3()Lu1/d;

    .line 390
    .line 391
    .line 392
    move-result-object p2

    .line 393
    new-instance v0, Lcom/google/android/gms/internal/ads/Rl;

    .line 394
    .line 395
    const/4 v1, 0x0

    .line 396
    invoke-direct {v0, v2, v3, v4, v1}, Lcom/google/android/gms/internal/ads/Rl;-><init>(Lcom/google/android/gms/internal/ads/Vl;Ljava/lang/String;Ljava/lang/String;I)V

    .line 397
    .line 398
    .line 399
    invoke-static {p1, v3, p2, v0}, Lcom/google/android/gms/internal/ads/V5;->a(Landroid/content/Context;Ljava/lang/String;Lu1/d;Lcom/google/android/gms/internal/ads/Rl;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 400
    .line 401
    .line 402
    monitor-exit v2

    .line 403
    return-void

    .line 404
    :goto_5
    :try_start_d
    monitor-exit v2
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    .line 405
    throw p1

    .line 406
    :cond_9
    :goto_6
    const-string p2, "show"

    .line 407
    .line 408
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 409
    .line 410
    .line 411
    move-result p1

    .line 412
    if-eqz p1, :cond_a

    .line 413
    .line 414
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 415
    .line 416
    check-cast p1, Lcom/google/android/gms/internal/ads/Vl;

    .line 417
    .line 418
    invoke-virtual {p1, v3, v4}, Lcom/google/android/gms/internal/ads/Vl;->H3(Ljava/lang/String;Ljava/lang/String;)V

    .line 419
    .line 420
    .line 421
    :cond_a
    :goto_7
    return-void

    .line 422
    nop

    .line 423
    :sswitch_data_0
    .sparse-switch
        -0x772abbe9 -> :sswitch_5
        -0x51d5b0d4 -> :sswitch_4
        -0x1987ba06 -> :sswitch_3
        0x205e3c0e -> :sswitch_2
        0x6e8e03bd -> :sswitch_1
        0x7458732c -> :sswitch_0
    .end sparse-switch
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

.method private final b(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 2

    .line 1
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 2
    .line 3
    if-eqz p2, :cond_1

    .line 4
    .line 5
    const-string p1, "height"

    .line 6
    .line 7
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 12
    .line 13
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 14
    .line 15
    .line 16
    move-result p2

    .line 17
    if-nez p2, :cond_1

    .line 18
    .line 19
    :try_start_0
    invoke-static {p1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 20
    .line 21
    .line 22
    move-result p1

    .line 23
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast p2, Lcom/google/android/gms/internal/ads/Se;

    .line 26
    .line 27
    monitor-enter p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    :try_start_1
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v0, Lcom/google/android/gms/internal/ads/Se;

    .line 31
    .line 32
    iget v1, v0, Lcom/google/android/gms/internal/ads/Se;->R:I

    .line 33
    .line 34
    if-eq v1, p1, :cond_0

    .line 35
    .line 36
    iput p1, v0, Lcom/google/android/gms/internal/ads/Se;->R:I

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->requestLayout()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :catchall_0
    move-exception p1

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    :goto_0
    monitor-exit p2

    .line 45
    return-void

    .line 46
    :goto_1
    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 47
    :try_start_2
    throw p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 48
    :catch_0
    const/4 p1, 0x5

    .line 49
    invoke-static {p1}, LE1/k;->j(I)Z

    .line 50
    .line 51
    .line 52
    :cond_1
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
.end method


# virtual methods
.method public final f(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 5

    .line 1
    iget v0, p0, Lcom/google/android/gms/internal/ads/e9;->k:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 7
    .line 8
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p1, Lcom/google/android/gms/internal/ads/Xj;

    .line 11
    .line 12
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/Xj;->b:Lcom/google/android/gms/internal/ads/Dk;

    .line 13
    .line 14
    invoke-virtual {p1, p2}, Lcom/google/android/gms/internal/ads/Dk;->b(Ljava/util/Map;)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :pswitch_0
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/e9;->b(Ljava/lang/Object;Ljava/util/Map;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_1
    const-string p1, "text"

    .line 23
    .line 24
    invoke-interface {p2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_2

    .line 29
    .line 30
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/CharSequence;

    .line 35
    .line 36
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_0
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    check-cast v0, Ljava/lang/String;

    .line 48
    .line 49
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v1, "Opening Share Sheet with text: "

    .line 54
    .line 55
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-static {v0}, Lcom/google/android/gms/ads/internal/util/E;->k(Ljava/lang/String;)V

    .line 60
    .line 61
    .line 62
    new-instance v0, Landroid/content/Intent;

    .line 63
    .line 64
    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    .line 65
    .line 66
    .line 67
    const-string v1, "android.intent.action.SEND"

    .line 68
    .line 69
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 70
    .line 71
    .line 72
    const-string v1, "text/plain"

    .line 73
    .line 74
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 75
    .line 76
    .line 77
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Ljava/lang/String;

    .line 82
    .line 83
    const-string v1, "android.intent.extra.TEXT"

    .line 84
    .line 85
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 86
    .line 87
    .line 88
    const-string p1, "title"

    .line 89
    .line 90
    invoke-interface {p2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 91
    .line 92
    .line 93
    move-result v1

    .line 94
    if-eqz v1, :cond_1

    .line 95
    .line 96
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    check-cast p1, Ljava/lang/String;

    .line 101
    .line 102
    const-string p2, "android.intent.extra.TITLE"

    .line 103
    .line 104
    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 105
    .line 106
    .line 107
    :cond_1
    :try_start_0
    sget-object p1, LA1/r;->A:LA1/r;

    .line 108
    .line 109
    iget-object p1, p1, LA1/r;->c:Lcom/google/android/gms/ads/internal/util/J;

    .line 110
    .line 111
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 112
    .line 113
    check-cast p1, Landroid/content/Context;

    .line 114
    .line 115
    invoke-static {p1, v0}, Lcom/google/android/gms/ads/internal/util/J;->p(Landroid/content/Context;Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 116
    .line 117
    .line 118
    goto :goto_0

    .line 119
    :catch_0
    move-exception p1

    .line 120
    const/4 p2, 0x5

    .line 121
    invoke-static {p2}, LE1/k;->j(I)Z

    .line 122
    .line 123
    .line 124
    sget-object p2, LA1/r;->A:LA1/r;

    .line 125
    .line 126
    iget-object p2, p2, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 127
    .line 128
    const-string v0, "ShareSheetGmsgHandler.onGmsg"

    .line 129
    .line 130
    invoke-virtual {p2, v0, p1}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    :cond_2
    :goto_0
    return-void

    .line 134
    :pswitch_2
    const-string p1, "action"

    .line 135
    .line 136
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 137
    .line 138
    .line 139
    move-result-object p1

    .line 140
    check-cast p1, Ljava/lang/String;

    .line 141
    .line 142
    const-string v0, "grant"

    .line 143
    .line 144
    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    iget-object v1, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 149
    .line 150
    check-cast v1, Lcom/google/android/gms/internal/ads/Vi;

    .line 151
    .line 152
    if-eqz v0, :cond_4

    .line 153
    .line 154
    const/4 p1, 0x0

    .line 155
    :try_start_1
    const-string v0, "amount"

    .line 156
    .line 157
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    check-cast v0, Ljava/lang/String;

    .line 162
    .line 163
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    const-string v2, "type"

    .line 168
    .line 169
    invoke-interface {p2, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object p2

    .line 173
    check-cast p2, Ljava/lang/String;

    .line 174
    .line 175
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 176
    .line 177
    .line 178
    move-result v2

    .line 179
    if-nez v2, :cond_3

    .line 180
    .line 181
    new-instance v2, Lcom/google/android/gms/internal/ads/yc;

    .line 182
    .line 183
    invoke-direct {v2, p2, v0}, Lcom/google/android/gms/internal/ads/yc;-><init>(Ljava/lang/String;I)V
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 184
    .line 185
    .line 186
    move-object p1, v2

    .line 187
    goto :goto_1

    .line 188
    :catch_1
    const/4 p2, 0x5

    .line 189
    invoke-static {p2}, LE1/k;->j(I)Z

    .line 190
    .line 191
    .line 192
    :cond_3
    :goto_1
    invoke-virtual {v1, p1}, Lcom/google/android/gms/internal/ads/Vi;->G0(Lcom/google/android/gms/internal/ads/yc;)V

    .line 193
    .line 194
    .line 195
    goto :goto_2

    .line 196
    :cond_4
    const-string p2, "video_start"

    .line 197
    .line 198
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 199
    .line 200
    .line 201
    move-result p2

    .line 202
    if-eqz p2, :cond_5

    .line 203
    .line 204
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Vi;->r()V

    .line 205
    .line 206
    .line 207
    goto :goto_2

    .line 208
    :cond_5
    const-string p2, "video_complete"

    .line 209
    .line 210
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result p1

    .line 214
    if-eqz p1, :cond_6

    .line 215
    .line 216
    invoke-virtual {v1}, Lcom/google/android/gms/internal/ads/Vi;->b()V

    .line 217
    .line 218
    .line 219
    :cond_6
    :goto_2
    return-void

    .line 220
    :pswitch_3
    invoke-direct {p0, p1, p2}, Lcom/google/android/gms/internal/ads/e9;->a(Ljava/lang/Object;Ljava/util/Map;)V

    .line 221
    .line 222
    .line 223
    return-void

    .line 224
    :pswitch_4
    const-string v0, "transparentBackground"

    .line 225
    .line 226
    check-cast p1, Lcom/google/android/gms/internal/ads/Ie;

    .line 227
    .line 228
    const-string v1, "1"

    .line 229
    .line 230
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 231
    .line 232
    .line 233
    move-result-object v0

    .line 234
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 235
    .line 236
    .line 237
    move-result v0

    .line 238
    const-string v1, "blur"

    .line 239
    .line 240
    const-string v2, "1"

    .line 241
    .line 242
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 243
    .line 244
    .line 245
    move-result-object v1

    .line 246
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 247
    .line 248
    .line 249
    move-result v1

    .line 250
    const/4 v2, 0x0

    .line 251
    :try_start_2
    const-string v3, "blurRadius"

    .line 252
    .line 253
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 254
    .line 255
    .line 256
    move-result-object v3

    .line 257
    if-eqz v3, :cond_7

    .line 258
    .line 259
    const-string v3, "blurRadius"

    .line 260
    .line 261
    invoke-interface {p2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 262
    .line 263
    .line 264
    move-result-object p2

    .line 265
    check-cast p2, Ljava/lang/String;

    .line 266
    .line 267
    invoke-static {p2}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 268
    .line 269
    .line 270
    move-result v2
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_2

    .line 271
    goto :goto_3

    .line 272
    :catch_2
    invoke-static {}, LE1/k;->f()V

    .line 273
    .line 274
    .line 275
    :cond_7
    :goto_3
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 276
    .line 277
    move-object v3, p2

    .line 278
    check-cast v3, Lcom/google/android/gms/internal/ads/p9;

    .line 279
    .line 280
    monitor-enter v3

    .line 281
    :try_start_3
    iput-boolean v0, v3, Lcom/google/android/gms/internal/ads/p9;->a:Z

    .line 282
    .line 283
    iget-object p2, v3, Lcom/google/android/gms/internal/ads/p9;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 284
    .line 285
    const/4 v4, 0x1

    .line 286
    invoke-virtual {p2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 287
    .line 288
    .line 289
    monitor-exit v3

    .line 290
    iget-object p2, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 291
    .line 292
    check-cast p2, Lcom/google/android/gms/internal/ads/p9;

    .line 293
    .line 294
    invoke-virtual {p2, v2, v1}, Lcom/google/android/gms/internal/ads/p9;->b(FZ)V

    .line 295
    .line 296
    .line 297
    invoke-interface {p1, v0}, Lcom/google/android/gms/internal/ads/Ie;->z(Z)V

    .line 298
    .line 299
    .line 300
    return-void

    .line 301
    :catchall_0
    move-exception p1

    .line 302
    :try_start_4
    monitor-exit v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 303
    throw p1

    .line 304
    :pswitch_5
    const-string p1, "name"

    .line 305
    .line 306
    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object p1

    .line 310
    check-cast p1, Ljava/lang/String;

    .line 311
    .line 312
    if-nez p1, :cond_8

    .line 313
    .line 314
    const-string p1, "App event with no name parameter."

    .line 315
    .line 316
    invoke-static {p1}, LE1/k;->h(Ljava/lang/String;)V

    .line 317
    .line 318
    .line 319
    goto :goto_4

    .line 320
    :cond_8
    const-string v0, "info"

    .line 321
    .line 322
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 323
    .line 324
    .line 325
    move-result-object p2

    .line 326
    check-cast p2, Ljava/lang/String;

    .line 327
    .line 328
    iget-object v0, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 329
    .line 330
    check-cast v0, Lcom/google/android/gms/internal/ads/g9;

    .line 331
    .line 332
    invoke-interface {v0, p1, p2}, Lcom/google/android/gms/internal/ads/g9;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 333
    .line 334
    .line 335
    :goto_4
    return-void

    .line 336
    :pswitch_6
    iget-object p1, p0, Lcom/google/android/gms/internal/ads/e9;->l:Ljava/lang/Object;

    .line 337
    .line 338
    check-cast p1, Lcom/google/android/gms/internal/ads/f9;

    .line 339
    .line 340
    if-nez p1, :cond_9

    .line 341
    .line 342
    goto :goto_6

    .line 343
    :cond_9
    const-string v0, "name"

    .line 344
    .line 345
    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    check-cast v0, Ljava/lang/String;

    .line 350
    .line 351
    if-nez v0, :cond_a

    .line 352
    .line 353
    const-string v0, "Ad metadata with no name parameter."

    .line 354
    .line 355
    invoke-static {v0}, LE1/k;->g(Ljava/lang/String;)V

    .line 356
    .line 357
    .line 358
    const-string v0, ""

    .line 359
    .line 360
    :cond_a
    const-string v1, "info"

    .line 361
    .line 362
    invoke-interface {p2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 363
    .line 364
    .line 365
    move-result v2

    .line 366
    const/4 v3, 0x0

    .line 367
    if-eqz v2, :cond_b

    .line 368
    .line 369
    :try_start_5
    new-instance v2, Lorg/json/JSONObject;

    .line 370
    .line 371
    invoke-interface {p2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 372
    .line 373
    .line 374
    move-result-object p2

    .line 375
    check-cast p2, Ljava/lang/String;

    .line 376
    .line 377
    invoke-direct {v2, p2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 378
    .line 379
    .line 380
    invoke-static {v2}, Landroid/support/v4/media/session/i;->c0(Lorg/json/JSONObject;)Landroid/os/Bundle;

    .line 381
    .line 382
    .line 383
    move-result-object v3
    :try_end_5
    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_3

    .line 384
    goto :goto_5

    .line 385
    :catch_3
    invoke-static {}, LE1/k;->f()V

    .line 386
    .line 387
    .line 388
    :cond_b
    :goto_5
    if-nez v3, :cond_c

    .line 389
    .line 390
    const-string p1, "Failed to convert ad metadata to Bundle."

    .line 391
    .line 392
    invoke-static {p1}, LE1/k;->e(Ljava/lang/String;)V

    .line 393
    .line 394
    .line 395
    goto :goto_6

    .line 396
    :cond_c
    invoke-interface {p1, v0, v3}, Lcom/google/android/gms/internal/ads/f9;->K(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 397
    .line 398
    .line 399
    :goto_6
    return-void

    .line 400
    nop

    .line 401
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
