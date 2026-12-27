.class public final synthetic Lcom/google/android/gms/internal/ads/Tf;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/android/gms/internal/ads/Gv;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/google/android/gms/internal/ads/Tf;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final k(Ljava/lang/Object;)LW2/a;
    .locals 8

    .line 1
    const/4 v0, 0x7

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    const-string v3, ""

    .line 5
    .line 6
    const/4 v4, -0x1

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x1

    .line 9
    iget v7, p0, Lcom/google/android/gms/internal/ads/Tf;->a:I

    .line 10
    .line 11
    packed-switch v7, :pswitch_data_0

    .line 12
    .line 13
    .line 14
    check-cast p1, Ljava/lang/Throwable;

    .line 15
    .line 16
    check-cast p1, Ljava/lang/Exception;

    .line 17
    .line 18
    invoke-static {v3}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1

    .line 23
    :pswitch_0
    check-cast p1, Lcom/google/android/gms/internal/ads/gr;

    .line 24
    .line 25
    sget-object p1, Lcom/google/android/gms/internal/ads/Tv;->l:Lcom/google/android/gms/internal/ads/Tv;

    .line 26
    .line 27
    return-object p1

    .line 28
    :pswitch_1
    check-cast p1, LQ1/b;

    .line 29
    .line 30
    if-nez p1, :cond_0

    .line 31
    .line 32
    new-instance p1, Lcom/google/android/gms/internal/ads/dp;

    .line 33
    .line 34
    invoke-direct {p1, v2, v4, v1}, Lcom/google/android/gms/internal/ads/dp;-><init>(Ljava/lang/String;II)V

    .line 35
    .line 36
    .line 37
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 38
    .line 39
    .line 40
    move-result-object p1

    .line 41
    goto :goto_0

    .line 42
    :cond_0
    new-instance v0, Lcom/google/android/gms/internal/ads/dp;

    .line 43
    .line 44
    iget-object v2, p1, LQ1/b;->a:Ljava/lang/String;

    .line 45
    .line 46
    iget p1, p1, LQ1/b;->b:I

    .line 47
    .line 48
    invoke-direct {v0, v2, p1, v1}, Lcom/google/android/gms/internal/ads/dp;-><init>(Ljava/lang/String;II)V

    .line 49
    .line 50
    .line 51
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    :goto_0
    return-object p1

    .line 56
    :pswitch_2
    check-cast p1, Lo0/b;

    .line 57
    .line 58
    if-nez p1, :cond_1

    .line 59
    .line 60
    new-instance p1, Lcom/google/android/gms/internal/ads/dp;

    .line 61
    .line 62
    invoke-direct {p1, v3, v6, v6}, Lcom/google/android/gms/internal/ads/dp;-><init>(Ljava/lang/String;II)V

    .line 63
    .line 64
    .line 65
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    goto :goto_2

    .line 70
    :cond_1
    invoke-static {}, Lcom/google/android/gms/internal/ads/FB;->x()Lcom/google/android/gms/internal/ads/EB;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    iget-object p1, p1, Lo0/b;->a:Ljava/util/AbstractCollection;

    .line 75
    .line 76
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    .line 82
    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_2

    .line 85
    .line 86
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    check-cast v1, Lo0/c;

    .line 91
    .line 92
    invoke-static {}, Lcom/google/android/gms/internal/ads/DB;->x()Lcom/google/android/gms/internal/ads/CB;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    iget v3, v1, Lo0/c;->c:I

    .line 97
    .line 98
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 99
    .line 100
    .line 101
    iget-object v4, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 102
    .line 103
    check-cast v4, Lcom/google/android/gms/internal/ads/DB;

    .line 104
    .line 105
    invoke-static {v4, v3}, Lcom/google/android/gms/internal/ads/DB;->y(Lcom/google/android/gms/internal/ads/DB;I)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 109
    .line 110
    .line 111
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 112
    .line 113
    check-cast v3, Lcom/google/android/gms/internal/ads/DB;

    .line 114
    .line 115
    iget-wide v4, v1, Lo0/c;->b:J

    .line 116
    .line 117
    invoke-static {v3, v4, v5}, Lcom/google/android/gms/internal/ads/DB;->z(Lcom/google/android/gms/internal/ads/DB;J)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 121
    .line 122
    .line 123
    iget-object v3, v2, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 124
    .line 125
    check-cast v3, Lcom/google/android/gms/internal/ads/DB;

    .line 126
    .line 127
    iget-wide v4, v1, Lo0/c;->a:J

    .line 128
    .line 129
    invoke-static {v3, v4, v5}, Lcom/google/android/gms/internal/ads/DB;->A(Lcom/google/android/gms/internal/ads/DB;J)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v2}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    check-cast v1, Lcom/google/android/gms/internal/ads/DB;

    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->e()V

    .line 139
    .line 140
    .line 141
    iget-object v2, v0, Lcom/google/android/gms/internal/ads/HA;->l:Lcom/google/android/gms/internal/ads/JA;

    .line 142
    .line 143
    check-cast v2, Lcom/google/android/gms/internal/ads/FB;

    .line 144
    .line 145
    invoke-static {v2, v1}, Lcom/google/android/gms/internal/ads/FB;->y(Lcom/google/android/gms/internal/ads/FB;Lcom/google/android/gms/internal/ads/DB;)V

    .line 146
    .line 147
    .line 148
    goto :goto_1

    .line 149
    :cond_2
    invoke-virtual {v0}, Lcom/google/android/gms/internal/ads/HA;->b()Lcom/google/android/gms/internal/ads/JA;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    check-cast p1, Lcom/google/android/gms/internal/ads/FB;

    .line 154
    .line 155
    invoke-virtual {p1}, Lcom/google/android/gms/internal/ads/lA;->d()[B

    .line 156
    .line 157
    .line 158
    move-result-object p1

    .line 159
    invoke-static {p1, v6}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    new-instance v0, Lcom/google/android/gms/internal/ads/dp;

    .line 164
    .line 165
    invoke-direct {v0, p1, v6, v6}, Lcom/google/android/gms/internal/ads/dp;-><init>(Ljava/lang/String;II)V

    .line 166
    .line 167
    .line 168
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 169
    .line 170
    .line 171
    move-result-object p1

    .line 172
    :goto_2
    return-object p1

    .line 173
    :pswitch_3
    check-cast p1, LQ1/b;

    .line 174
    .line 175
    if-nez p1, :cond_3

    .line 176
    .line 177
    new-instance p1, Lcom/google/android/gms/internal/ads/dp;

    .line 178
    .line 179
    invoke-direct {p1, v2, v4, v5}, Lcom/google/android/gms/internal/ads/dp;-><init>(Ljava/lang/String;II)V

    .line 180
    .line 181
    .line 182
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 183
    .line 184
    .line 185
    move-result-object p1

    .line 186
    goto :goto_3

    .line 187
    :cond_3
    new-instance v0, Lcom/google/android/gms/internal/ads/dp;

    .line 188
    .line 189
    iget-object v1, p1, LQ1/b;->a:Ljava/lang/String;

    .line 190
    .line 191
    iget p1, p1, LQ1/b;->b:I

    .line 192
    .line 193
    invoke-direct {v0, v1, p1, v5}, Lcom/google/android/gms/internal/ads/dp;-><init>(Ljava/lang/String;II)V

    .line 194
    .line 195
    .line 196
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 197
    .line 198
    .line 199
    move-result-object p1

    .line 200
    :goto_3
    return-object p1

    .line 201
    :pswitch_4
    check-cast p1, Ljava/lang/Throwable;

    .line 202
    .line 203
    instance-of p1, p1, Ljava/util/concurrent/TimeoutException;

    .line 204
    .line 205
    if-eqz p1, :cond_4

    .line 206
    .line 207
    new-instance p1, Lcom/google/android/gms/internal/ads/So;

    .line 208
    .line 209
    invoke-direct {p1, v5}, Lcom/google/android/gms/internal/ads/So;-><init>(I)V

    .line 210
    .line 211
    .line 212
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 213
    .line 214
    .line 215
    move-result-object p1

    .line 216
    goto :goto_4

    .line 217
    :cond_4
    new-instance p1, Lcom/google/android/gms/internal/ads/So;

    .line 218
    .line 219
    invoke-direct {p1, v6}, Lcom/google/android/gms/internal/ads/So;-><init>(I)V

    .line 220
    .line 221
    .line 222
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 223
    .line 224
    .line 225
    move-result-object p1

    .line 226
    :goto_4
    return-object p1

    .line 227
    :pswitch_5
    check-cast p1, Ljava/lang/String;

    .line 228
    .line 229
    new-instance v0, Lcom/google/android/gms/internal/ads/Qo;

    .line 230
    .line 231
    invoke-direct {v0, p1, v6}, Lcom/google/android/gms/internal/ads/Qo;-><init>(Ljava/lang/String;I)V

    .line 232
    .line 233
    .line 234
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 235
    .line 236
    .line 237
    move-result-object p1

    .line 238
    return-object p1

    .line 239
    :pswitch_6
    check-cast p1, Ljava/io/InputStream;

    .line 240
    .line 241
    invoke-static {}, Landroid/os/ParcelFileDescriptor;->createPipe()[Landroid/os/ParcelFileDescriptor;

    .line 242
    .line 243
    .line 244
    move-result-object v1

    .line 245
    aget-object v2, v1, v5

    .line 246
    .line 247
    aget-object v1, v1, v6

    .line 248
    .line 249
    sget-object v3, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 250
    .line 251
    new-instance v4, Lcom/google/android/gms/internal/ads/Ym;

    .line 252
    .line 253
    invoke-direct {v4, v0, p1, v1}, Lcom/google/android/gms/internal/ads/Ym;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 254
    .line 255
    .line 256
    invoke-virtual {v3, v4}, Lcom/google/android/gms/internal/ads/Ad;->execute(Ljava/lang/Runnable;)V

    .line 257
    .line 258
    .line 259
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 260
    .line 261
    .line 262
    move-result-object p1

    .line 263
    return-object p1

    .line 264
    :pswitch_7
    check-cast p1, Lorg/json/JSONObject;

    .line 265
    .line 266
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 267
    .line 268
    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object p1

    .line 272
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 273
    .line 274
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 275
    .line 276
    .line 277
    move-result-object p1

    .line 278
    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 279
    .line 280
    .line 281
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 282
    .line 283
    .line 284
    move-result-object p1

    .line 285
    return-object p1

    .line 286
    :pswitch_8
    check-cast p1, Lcom/google/android/gms/internal/ads/Dm;

    .line 287
    .line 288
    new-instance v0, Ljava/io/ByteArrayInputStream;

    .line 289
    .line 290
    new-instance v1, Lorg/json/JSONObject;

    .line 291
    .line 292
    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V

    .line 293
    .line 294
    .line 295
    :try_start_0
    const-string v2, "response"

    .line 296
    .line 297
    iget v3, p1, Lcom/google/android/gms/internal/ads/Dm;->a:I

    .line 298
    .line 299
    invoke-virtual {v1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 300
    .line 301
    .line 302
    new-instance v2, Lorg/json/JSONObject;

    .line 303
    .line 304
    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    .line 305
    .line 306
    .line 307
    iget-object v3, p1, Lcom/google/android/gms/internal/ads/Dm;->b:Ljava/util/HashMap;

    .line 308
    .line 309
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 310
    .line 311
    .line 312
    move-result-object v3

    .line 313
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 314
    .line 315
    .line 316
    move-result-object v3

    .line 317
    :cond_5
    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 318
    .line 319
    .line 320
    move-result v4

    .line 321
    if-eqz v4, :cond_8

    .line 322
    .line 323
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 324
    .line 325
    .line 326
    move-result-object v4

    .line 327
    check-cast v4, Ljava/lang/String;

    .line 328
    .line 329
    if-eqz v4, :cond_5

    .line 330
    .line 331
    iget-object v5, p1, Lcom/google/android/gms/internal/ads/Dm;->b:Ljava/util/HashMap;

    .line 332
    .line 333
    invoke-interface {v5, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 334
    .line 335
    .line 336
    move-result-object v5

    .line 337
    check-cast v5, Ljava/util/List;

    .line 338
    .line 339
    new-instance v6, Lorg/json/JSONArray;

    .line 340
    .line 341
    invoke-direct {v6}, Lorg/json/JSONArray;-><init>()V

    .line 342
    .line 343
    .line 344
    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 345
    .line 346
    .line 347
    move-result-object v5

    .line 348
    :cond_6
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 349
    .line 350
    .line 351
    move-result v7

    .line 352
    if-eqz v7, :cond_7

    .line 353
    .line 354
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 355
    .line 356
    .line 357
    move-result-object v7

    .line 358
    check-cast v7, Ljava/lang/String;

    .line 359
    .line 360
    if-eqz v7, :cond_6

    .line 361
    .line 362
    invoke-virtual {v6, v7}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 363
    .line 364
    .line 365
    goto :goto_6

    .line 366
    :catch_0
    move-exception p1

    .line 367
    goto :goto_7

    .line 368
    :cond_7
    invoke-virtual {v2, v4, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 369
    .line 370
    .line 371
    goto :goto_5

    .line 372
    :cond_8
    const-string v3, "headers"

    .line 373
    .line 374
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 375
    .line 376
    .line 377
    iget-object v2, p1, Lcom/google/android/gms/internal/ads/Dm;->c:Ljava/lang/String;

    .line 378
    .line 379
    if-eqz v2, :cond_9

    .line 380
    .line 381
    const-string v3, "body"

    .line 382
    .line 383
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 384
    .line 385
    .line 386
    :cond_9
    const-string v2, "latency"

    .line 387
    .line 388
    iget-wide v3, p1, Lcom/google/android/gms/internal/ads/Dm;->d:J

    .line 389
    .line 390
    invoke-virtual {v1, v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 391
    .line 392
    .line 393
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 394
    .line 395
    .line 396
    move-result-object p1

    .line 397
    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 398
    .line 399
    invoke-virtual {p1, v1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 400
    .line 401
    .line 402
    move-result-object p1

    .line 403
    invoke-direct {v0, p1}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    .line 404
    .line 405
    .line 406
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 407
    .line 408
    .line 409
    move-result-object p1

    .line 410
    return-object p1

    .line 411
    :goto_7
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 416
    .line 417
    .line 418
    move-result-object v0

    .line 419
    const-string v1, "Error converting response to JSONObject: "

    .line 420
    .line 421
    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    invoke-static {v0}, LE1/k;->h(Ljava/lang/String;)V

    .line 426
    .line 427
    .line 428
    new-instance v0, Lorg/json/JSONException;

    .line 429
    .line 430
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 431
    .line 432
    .line 433
    move-result-object p1

    .line 434
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object p1

    .line 438
    const-string v1, "Parsing HTTP Response: "

    .line 439
    .line 440
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 441
    .line 442
    .line 443
    move-result-object p1

    .line 444
    invoke-direct {v0, p1}, Lorg/json/JSONException;-><init>(Ljava/lang/String;)V

    .line 445
    .line 446
    .line 447
    throw v0

    .line 448
    :pswitch_9
    check-cast p1, Ljava/io/InputStream;

    .line 449
    .line 450
    invoke-static {}, Landroid/os/ParcelFileDescriptor;->createPipe()[Landroid/os/ParcelFileDescriptor;

    .line 451
    .line 452
    .line 453
    move-result-object v1

    .line 454
    aget-object v2, v1, v5

    .line 455
    .line 456
    aget-object v1, v1, v6

    .line 457
    .line 458
    sget-object v3, Lcom/google/android/gms/internal/ads/Bd;->a:Lcom/google/android/gms/internal/ads/Ad;

    .line 459
    .line 460
    new-instance v4, Lcom/google/android/gms/internal/ads/Ym;

    .line 461
    .line 462
    invoke-direct {v4, v0, p1, v1}, Lcom/google/android/gms/internal/ads/Ym;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 463
    .line 464
    .line 465
    invoke-virtual {v3, v4}, Lcom/google/android/gms/internal/ads/Ad;->execute(Ljava/lang/Runnable;)V

    .line 466
    .line 467
    .line 468
    invoke-static {v2}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 469
    .line 470
    .line 471
    move-result-object p1

    .line 472
    return-object p1

    .line 473
    :pswitch_a
    check-cast p1, Ljava/io/InputStream;

    .line 474
    .line 475
    new-instance v0, Lorg/json/JSONObject;

    .line 476
    .line 477
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 478
    .line 479
    .line 480
    if-nez p1, :cond_a

    .line 481
    .line 482
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 483
    .line 484
    .line 485
    move-result-object p1

    .line 486
    goto :goto_b

    .line 487
    :cond_a
    :try_start_1
    sget-object v1, LA1/r;->A:LA1/r;

    .line 488
    .line 489
    iget-object v1, v1, LA1/r;->c:Lcom/google/android/gms/ads/internal/util/J;

    .line 490
    .line 491
    new-instance v1, Ljava/io/InputStreamReader;

    .line 492
    .line 493
    invoke-direct {v1, p1}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    .line 494
    .line 495
    .line 496
    new-instance p1, Ljava/lang/StringBuilder;

    .line 497
    .line 498
    const/16 v2, 0x2000

    .line 499
    .line 500
    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 501
    .line 502
    .line 503
    const/16 v2, 0x800

    .line 504
    .line 505
    new-array v2, v2, [C

    .line 506
    .line 507
    :goto_8
    invoke-virtual {v1, v2}, Ljava/io/Reader;->read([C)I

    .line 508
    .line 509
    .line 510
    move-result v3

    .line 511
    if-eq v3, v4, :cond_b

    .line 512
    .line 513
    invoke-virtual {p1, v2, v5, v3}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    .line 514
    .line 515
    .line 516
    goto :goto_8

    .line 517
    :cond_b
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object p1

    .line 521
    new-instance v1, Lorg/json/JSONObject;

    .line 522
    .line 523
    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    .line 524
    .line 525
    .line 526
    move-object v0, v1

    .line 527
    goto :goto_a

    .line 528
    :catch_1
    move-exception p1

    .line 529
    goto :goto_9

    .line 530
    :catch_2
    move-exception p1

    .line 531
    :goto_9
    sget-object v1, LA1/r;->A:LA1/r;

    .line 532
    .line 533
    iget-object v1, v1, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 534
    .line 535
    const-string v2, "AdsServiceSignalTask.startAdsServiceSignalTask"

    .line 536
    .line 537
    invoke-virtual {v1, v2, p1}, Lcom/google/android/gms/internal/ads/wd;->i(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 538
    .line 539
    .line 540
    :goto_a
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 541
    .line 542
    .line 543
    move-result-object p1

    .line 544
    :goto_b
    return-object p1

    .line 545
    :pswitch_b
    check-cast p1, Lcom/google/android/gms/internal/ads/nm;

    .line 546
    .line 547
    sget-object p1, Lcom/google/android/gms/internal/ads/Tv;->l:Lcom/google/android/gms/internal/ads/Tv;

    .line 548
    .line 549
    return-object p1

    .line 550
    :pswitch_c
    check-cast p1, Ljava/util/concurrent/ExecutionException;

    .line 551
    .line 552
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 553
    .line 554
    .line 555
    move-result-object v0

    .line 556
    if-eqz v0, :cond_c

    .line 557
    .line 558
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 559
    .line 560
    .line 561
    move-result-object p1

    .line 562
    :cond_c
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->N(Ljava/lang/Throwable;)Lcom/google/android/gms/internal/ads/Sv;

    .line 563
    .line 564
    .line 565
    move-result-object p1

    .line 566
    return-object p1

    .line 567
    :pswitch_d
    check-cast p1, Ljava/util/concurrent/ExecutionException;

    .line 568
    .line 569
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    if-eqz v0, :cond_d

    .line 574
    .line 575
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 576
    .line 577
    .line 578
    move-result-object p1

    .line 579
    :cond_d
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->N(Ljava/lang/Throwable;)Lcom/google/android/gms/internal/ads/Sv;

    .line 580
    .line 581
    .line 582
    move-result-object p1

    .line 583
    return-object p1

    .line 584
    :pswitch_e
    check-cast p1, Ljava/util/concurrent/ExecutionException;

    .line 585
    .line 586
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 587
    .line 588
    .line 589
    move-result-object v0

    .line 590
    if-eqz v0, :cond_e

    .line 591
    .line 592
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 593
    .line 594
    .line 595
    move-result-object p1

    .line 596
    :cond_e
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->N(Ljava/lang/Throwable;)Lcom/google/android/gms/internal/ads/Sv;

    .line 597
    .line 598
    .line 599
    move-result-object p1

    .line 600
    return-object p1

    .line 601
    :pswitch_f
    check-cast p1, Lcom/google/android/gms/internal/ads/om;

    .line 602
    .line 603
    iget-object p1, p1, Lcom/google/android/gms/internal/ads/om;->a:Ljava/io/InputStream;

    .line 604
    .line 605
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 606
    .line 607
    .line 608
    move-result-object p1

    .line 609
    return-object p1

    .line 610
    :pswitch_10
    check-cast p1, Ljava/io/InputStream;

    .line 611
    .line 612
    sget-object p1, Lcom/google/android/gms/internal/ads/Tv;->l:Lcom/google/android/gms/internal/ads/Tv;

    .line 613
    .line 614
    return-object p1

    .line 615
    :pswitch_11
    check-cast p1, Ljava/util/concurrent/TimeoutException;

    .line 616
    .line 617
    new-instance p1, Lcom/google/android/gms/internal/ads/Xl;

    .line 618
    .line 619
    const/4 v0, 0x5

    .line 620
    invoke-direct {p1, v0}, Lcom/google/android/gms/internal/ads/Xl;-><init>(I)V

    .line 621
    .line 622
    .line 623
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->N(Ljava/lang/Throwable;)Lcom/google/android/gms/internal/ads/Sv;

    .line 624
    .line 625
    .line 626
    move-result-object p1

    .line 627
    return-object p1

    .line 628
    :pswitch_12
    check-cast p1, Ljava/util/concurrent/ExecutionException;

    .line 629
    .line 630
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 631
    .line 632
    .line 633
    move-result-object p1

    .line 634
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->N(Ljava/lang/Throwable;)Lcom/google/android/gms/internal/ads/Sv;

    .line 635
    .line 636
    .line 637
    move-result-object p1

    .line 638
    return-object p1

    .line 639
    :pswitch_13
    check-cast p1, Ljava/lang/Exception;

    .line 640
    .line 641
    invoke-static {}, Lcom/google/android/gms/ads/internal/util/E;->l()Z

    .line 642
    .line 643
    .line 644
    sget-object p1, Lcom/google/android/gms/internal/ads/Tv;->l:Lcom/google/android/gms/internal/ads/Tv;

    .line 645
    .line 646
    return-object p1

    .line 647
    :pswitch_14
    check-cast p1, LW2/a;

    .line 648
    .line 649
    return-object p1

    .line 650
    :pswitch_15
    check-cast p1, Ljava/lang/Throwable;

    .line 651
    .line 652
    sget-object v0, Lcom/google/android/gms/internal/ads/u7;->x9:Lcom/google/android/gms/internal/ads/r7;

    .line 653
    .line 654
    sget-object v1, LB1/r;->d:LB1/r;

    .line 655
    .line 656
    iget-object v1, v1, LB1/r;->c:Lcom/google/android/gms/internal/ads/t7;

    .line 657
    .line 658
    invoke-virtual {v1, v0}, Lcom/google/android/gms/internal/ads/t7;->a(Lcom/google/android/gms/internal/ads/r7;)Ljava/lang/Object;

    .line 659
    .line 660
    .line 661
    move-result-object v0

    .line 662
    check-cast v0, Ljava/lang/Boolean;

    .line 663
    .line 664
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 665
    .line 666
    .line 667
    move-result v0

    .line 668
    if-eqz v0, :cond_f

    .line 669
    .line 670
    sget-object v0, LA1/r;->A:LA1/r;

    .line 671
    .line 672
    iget-object v0, v0, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 673
    .line 674
    const-string v1, "GetTopicsApiWithRecordObservationActionHandlerUnsampled"

    .line 675
    .line 676
    invoke-virtual {v0, v1, p1}, Lcom/google/android/gms/internal/ads/wd;->j(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 677
    .line 678
    .line 679
    goto :goto_c

    .line 680
    :cond_f
    sget-object v0, LA1/r;->A:LA1/r;

    .line 681
    .line 682
    iget-object v0, v0, LA1/r;->g:Lcom/google/android/gms/internal/ads/wd;

    .line 683
    .line 684
    const-string v1, "GetTopicsApiWithRecordObservationActionHandler"

    .line 685
    .line 686
    invoke-virtual {v0, v1, p1}, Lcom/google/android/gms/internal/ads/wd;->h(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 687
    .line 688
    .line 689
    :goto_c
    new-instance p1, Lo0/b;

    .line 690
    .line 691
    sget-object v0, Lcom/google/android/gms/internal/ads/ru;->l:Lcom/google/android/gms/internal/ads/pu;

    .line 692
    .line 693
    sget-object v0, Lcom/google/android/gms/internal/ads/Iu;->o:Lcom/google/android/gms/internal/ads/Iu;

    .line 694
    .line 695
    invoke-direct {p1, v0}, Lo0/b;-><init>(Ljava/util/List;)V

    .line 696
    .line 697
    .line 698
    invoke-static {p1}, Lcom/google/android/gms/internal/ads/At;->Q(Ljava/lang/Object;)Lcom/google/android/gms/internal/ads/Tv;

    .line 699
    .line 700
    .line 701
    move-result-object p1

    .line 702
    return-object p1

    .line 703
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_15
        :pswitch_14
        :pswitch_13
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
