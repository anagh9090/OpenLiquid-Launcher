.class public final LV4/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LT4/s;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LV4/a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b(Ljava/lang/String;)Z
    .locals 1

    .line 1
    const-string v0, "Connection"

    .line 2
    .line 3
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const-string v0, "Keep-Alive"

    .line 10
    .line 11
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    const-string v0, "Proxy-Authenticate"

    .line 18
    .line 19
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const-string v0, "Proxy-Authorization"

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-nez v0, :cond_0

    .line 32
    .line 33
    const-string v0, "TE"

    .line 34
    .line 35
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-nez v0, :cond_0

    .line 40
    .line 41
    const-string v0, "Trailers"

    .line 42
    .line 43
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 44
    .line 45
    .line 46
    move-result v0

    .line 47
    if-nez v0, :cond_0

    .line 48
    .line 49
    const-string v0, "Transfer-Encoding"

    .line 50
    .line 51
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_0

    .line 56
    .line 57
    const-string v0, "Upgrade"

    .line 58
    .line 59
    invoke-virtual {v0, p0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 60
    .line 61
    .line 62
    move-result p0

    .line 63
    if-nez p0, :cond_0

    .line 64
    .line 65
    const/4 p0, 0x1

    .line 66
    return p0

    .line 67
    :cond_0
    const/4 p0, 0x0

    .line 68
    return p0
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

.method public static c(LT4/G;)LT4/G;
    .locals 1

    .line 1
    if-eqz p0, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, LT4/G;->q:LT4/J;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, LT4/G;->g()LT4/F;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    const/4 v0, 0x0

    .line 12
    iput-object v0, p0, LT4/F;->g:LT4/J;

    .line 13
    .line 14
    invoke-virtual {p0}, LT4/F;->a()LT4/G;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    :cond_0
    return-object p0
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


# virtual methods
.method public final a(LX4/e;)LT4/G;
    .locals 18

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    const/16 v1, 0xa

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x1

    .line 8
    move-object/from16 v5, p0

    .line 9
    .line 10
    iget v6, v5, LV4/a;->a:I

    .line 11
    .line 12
    packed-switch v6, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    iget-object v1, v0, LX4/e;->c:Landroidx/work/impl/constraints/trackers/h;

    .line 16
    .line 17
    if-eqz v1, :cond_c

    .line 18
    .line 19
    iget-object v6, v1, Landroidx/work/impl/constraints/trackers/h;->l:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v6, LT4/l;

    .line 22
    .line 23
    iget-object v7, v1, Landroidx/work/impl/constraints/trackers/h;->n:Ljava/lang/Object;

    .line 24
    .line 25
    check-cast v7, LX4/b;

    .line 26
    .line 27
    iget-object v0, v0, LX4/e;->e:LT4/B;

    .line 28
    .line 29
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 30
    .line 31
    .line 32
    move-result-wide v8

    .line 33
    :try_start_0
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    .line 35
    .line 36
    invoke-interface {v7, v0}, LX4/b;->d(LT4/B;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3

    .line 37
    .line 38
    .line 39
    iget-object v10, v0, LT4/B;->b:Ljava/lang/String;

    .line 40
    .line 41
    invoke-static {v10}, Lc2/a;->T(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v10

    .line 45
    iget-object v11, v1, Landroidx/work/impl/constraints/trackers/h;->k:Ljava/lang/Object;

    .line 46
    .line 47
    check-cast v11, LW4/k;

    .line 48
    .line 49
    if-eqz v10, :cond_3

    .line 50
    .line 51
    iget-object v10, v0, LT4/B;->d:LT4/E;

    .line 52
    .line 53
    if-eqz v10, :cond_3

    .line 54
    .line 55
    iget-object v12, v0, LT4/B;->c:LT4/p;

    .line 56
    .line 57
    const-string v13, "Expect"

    .line 58
    .line 59
    invoke-virtual {v12, v13}, LT4/p;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v12

    .line 63
    const-string v13, "100-continue"

    .line 64
    .line 65
    invoke-virtual {v13, v12}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 66
    .line 67
    .line 68
    move-result v12

    .line 69
    if-eqz v12, :cond_0

    .line 70
    .line 71
    :try_start_1
    invoke-interface {v7}, LX4/b;->b()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 72
    .line 73
    .line 74
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1, v4}, Landroidx/work/impl/constraints/trackers/h;->p(Z)LT4/F;

    .line 78
    .line 79
    .line 80
    move-result-object v12

    .line 81
    const/4 v13, 0x1

    .line 82
    goto :goto_0

    .line 83
    :catch_0
    move-exception v0

    .line 84
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    .line 86
    .line 87
    invoke-virtual {v1, v0}, Landroidx/work/impl/constraints/trackers/h;->q(Ljava/io/IOException;)V

    .line 88
    .line 89
    .line 90
    throw v0

    .line 91
    :cond_0
    move-object v12, v2

    .line 92
    const/4 v13, 0x0

    .line 93
    :goto_0
    if-nez v12, :cond_1

    .line 94
    .line 95
    invoke-virtual {v10}, LT4/E;->a()J

    .line 96
    .line 97
    .line 98
    move-result-wide v14

    .line 99
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    invoke-interface {v7, v0, v14, v15}, LX4/b;->f(LT4/B;J)Ld5/u;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    new-instance v4, LW4/b;

    .line 107
    .line 108
    invoke-direct {v4, v1, v2, v14, v15}, LW4/b;-><init>(Landroidx/work/impl/constraints/trackers/h;Ld5/u;J)V

    .line 109
    .line 110
    .line 111
    sget-object v2, Ld5/n;->a:Ljava/util/logging/Logger;

    .line 112
    .line 113
    new-instance v2, Ld5/p;

    .line 114
    .line 115
    invoke-direct {v2, v4}, Ld5/p;-><init>(Ld5/u;)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v10, v2}, LT4/E;->c(Ld5/g;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v2}, Ld5/p;->close()V

    .line 122
    .line 123
    .line 124
    goto :goto_1

    .line 125
    :cond_1
    invoke-virtual {v11, v1, v4, v3, v2}, LW4/k;->c(Landroidx/work/impl/constraints/trackers/h;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 126
    .line 127
    .line 128
    invoke-interface {v7}, LX4/b;->h()LW4/e;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    iget-object v2, v2, LW4/e;->h:LZ4/p;

    .line 133
    .line 134
    if-eqz v2, :cond_2

    .line 135
    .line 136
    goto :goto_1

    .line 137
    :cond_2
    invoke-interface {v7}, LX4/b;->h()LW4/e;

    .line 138
    .line 139
    .line 140
    move-result-object v2

    .line 141
    invoke-virtual {v2}, LW4/e;->i()V

    .line 142
    .line 143
    .line 144
    :goto_1
    move-object v2, v12

    .line 145
    goto :goto_2

    .line 146
    :cond_3
    invoke-virtual {v11, v1, v4, v3, v2}, LW4/k;->c(Landroidx/work/impl/constraints/trackers/h;ZZLjava/io/IOException;)Ljava/io/IOException;

    .line 147
    .line 148
    .line 149
    const/4 v13, 0x0

    .line 150
    :goto_2
    :try_start_2
    invoke-interface {v7}, LX4/b;->a()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    .line 151
    .line 152
    .line 153
    if-nez v13, :cond_4

    .line 154
    .line 155
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    :cond_4
    if-nez v2, :cond_5

    .line 159
    .line 160
    invoke-virtual {v1, v3}, Landroidx/work/impl/constraints/trackers/h;->p(Z)LT4/F;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    :cond_5
    iput-object v0, v2, LT4/F;->a:LT4/B;

    .line 165
    .line 166
    invoke-interface {v7}, LX4/b;->h()LW4/e;

    .line 167
    .line 168
    .line 169
    move-result-object v4

    .line 170
    iget-object v4, v4, LW4/e;->f:LT4/n;

    .line 171
    .line 172
    iput-object v4, v2, LT4/F;->e:LT4/n;

    .line 173
    .line 174
    iput-wide v8, v2, LT4/F;->k:J

    .line 175
    .line 176
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 177
    .line 178
    .line 179
    move-result-wide v10

    .line 180
    iput-wide v10, v2, LT4/F;->l:J

    .line 181
    .line 182
    invoke-virtual {v2}, LT4/F;->a()LT4/G;

    .line 183
    .line 184
    .line 185
    move-result-object v2

    .line 186
    const/16 v4, 0x64

    .line 187
    .line 188
    iget v6, v2, LT4/G;->m:I

    .line 189
    .line 190
    if-ne v6, v4, :cond_6

    .line 191
    .line 192
    invoke-virtual {v1, v3}, Landroidx/work/impl/constraints/trackers/h;->p(Z)LT4/F;

    .line 193
    .line 194
    .line 195
    move-result-object v2

    .line 196
    iput-object v0, v2, LT4/F;->a:LT4/B;

    .line 197
    .line 198
    invoke-interface {v7}, LX4/b;->h()LW4/e;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    iget-object v0, v0, LW4/e;->f:LT4/n;

    .line 203
    .line 204
    iput-object v0, v2, LT4/F;->e:LT4/n;

    .line 205
    .line 206
    iput-wide v8, v2, LT4/F;->k:J

    .line 207
    .line 208
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 209
    .line 210
    .line 211
    move-result-wide v3

    .line 212
    iput-wide v3, v2, LT4/F;->l:J

    .line 213
    .line 214
    invoke-virtual {v2}, LT4/F;->a()LT4/G;

    .line 215
    .line 216
    .line 217
    move-result-object v2

    .line 218
    iget v6, v2, LT4/G;->m:I

    .line 219
    .line 220
    :cond_6
    invoke-virtual {v2}, LT4/G;->g()LT4/F;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    :try_start_3
    const-string v3, "Content-Type"

    .line 225
    .line 226
    invoke-virtual {v2, v3}, LT4/G;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object v9

    .line 230
    invoke-interface {v7, v2}, LX4/b;->c(LT4/G;)J

    .line 231
    .line 232
    .line 233
    move-result-wide v10

    .line 234
    invoke-interface {v7, v2}, LX4/b;->e(LT4/G;)Ld5/v;

    .line 235
    .line 236
    .line 237
    move-result-object v2

    .line 238
    new-instance v3, LW4/c;

    .line 239
    .line 240
    invoke-direct {v3, v1, v2, v10, v11}, LW4/c;-><init>(Landroidx/work/impl/constraints/trackers/h;Ld5/v;J)V

    .line 241
    .line 242
    .line 243
    new-instance v8, LT4/H;

    .line 244
    .line 245
    sget-object v2, Ld5/n;->a:Ljava/util/logging/Logger;

    .line 246
    .line 247
    new-instance v12, Ld5/q;

    .line 248
    .line 249
    invoke-direct {v12, v3}, Ld5/q;-><init>(Ld5/v;)V

    .line 250
    .line 251
    .line 252
    const/4 v13, 0x1

    .line 253
    invoke-direct/range {v8 .. v13}, LT4/H;-><init>(Ljava/lang/Object;JLd5/h;I)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    .line 254
    .line 255
    .line 256
    iput-object v8, v0, LT4/F;->g:LT4/J;

    .line 257
    .line 258
    invoke-virtual {v0}, LT4/F;->a()LT4/G;

    .line 259
    .line 260
    .line 261
    move-result-object v0

    .line 262
    iget-object v1, v0, LT4/G;->k:LT4/B;

    .line 263
    .line 264
    iget-object v1, v1, LT4/B;->c:LT4/p;

    .line 265
    .line 266
    const-string v2, "Connection"

    .line 267
    .line 268
    invoke-virtual {v1, v2}, LT4/p;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 269
    .line 270
    .line 271
    move-result-object v1

    .line 272
    const-string v3, "close"

    .line 273
    .line 274
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 275
    .line 276
    .line 277
    move-result v1

    .line 278
    if-nez v1, :cond_7

    .line 279
    .line 280
    invoke-virtual {v0, v2}, LT4/G;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v1

    .line 284
    invoke-virtual {v3, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 285
    .line 286
    .line 287
    move-result v1

    .line 288
    if-eqz v1, :cond_8

    .line 289
    .line 290
    :cond_7
    invoke-interface {v7}, LX4/b;->h()LW4/e;

    .line 291
    .line 292
    .line 293
    move-result-object v1

    .line 294
    invoke-virtual {v1}, LW4/e;->i()V

    .line 295
    .line 296
    .line 297
    :cond_8
    const/16 v1, 0xcc

    .line 298
    .line 299
    if-eq v6, v1, :cond_9

    .line 300
    .line 301
    const/16 v1, 0xcd

    .line 302
    .line 303
    if-ne v6, v1, :cond_a

    .line 304
    .line 305
    :cond_9
    iget-object v1, v0, LT4/G;->q:LT4/J;

    .line 306
    .line 307
    invoke-virtual {v1}, LT4/J;->a()J

    .line 308
    .line 309
    .line 310
    move-result-wide v2

    .line 311
    const-wide/16 v7, 0x0

    .line 312
    .line 313
    cmp-long v4, v2, v7

    .line 314
    .line 315
    if-gtz v4, :cond_b

    .line 316
    .line 317
    :cond_a
    return-object v0

    .line 318
    :cond_b
    new-instance v0, Ljava/net/ProtocolException;

    .line 319
    .line 320
    new-instance v2, Ljava/lang/StringBuilder;

    .line 321
    .line 322
    const-string v3, "HTTP "

    .line 323
    .line 324
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 325
    .line 326
    .line 327
    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 328
    .line 329
    .line 330
    const-string v3, " had non-zero Content-Length: "

    .line 331
    .line 332
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 333
    .line 334
    .line 335
    invoke-virtual {v1}, LT4/J;->a()J

    .line 336
    .line 337
    .line 338
    move-result-wide v3

    .line 339
    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 340
    .line 341
    .line 342
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-direct {v0, v1}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    .line 347
    .line 348
    .line 349
    throw v0

    .line 350
    :catch_1
    move-exception v0

    .line 351
    invoke-virtual {v1, v0}, Landroidx/work/impl/constraints/trackers/h;->q(Ljava/io/IOException;)V

    .line 352
    .line 353
    .line 354
    throw v0

    .line 355
    :catch_2
    move-exception v0

    .line 356
    invoke-virtual {v1, v0}, Landroidx/work/impl/constraints/trackers/h;->q(Ljava/io/IOException;)V

    .line 357
    .line 358
    .line 359
    throw v0

    .line 360
    :catch_3
    move-exception v0

    .line 361
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 362
    .line 363
    .line 364
    invoke-virtual {v1, v0}, Landroidx/work/impl/constraints/trackers/h;->q(Ljava/io/IOException;)V

    .line 365
    .line 366
    .line 367
    throw v0

    .line 368
    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 369
    .line 370
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 371
    .line 372
    .line 373
    throw v0

    .line 374
    :pswitch_0
    iget-object v1, v0, LX4/e;->e:LT4/B;

    .line 375
    .line 376
    iget-object v2, v0, LX4/e;->b:LW4/k;

    .line 377
    .line 378
    iget-object v6, v1, LT4/B;->b:Ljava/lang/String;

    .line 379
    .line 380
    const-string v7, "GET"

    .line 381
    .line 382
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 383
    .line 384
    .line 385
    move-result v6

    .line 386
    xor-int/lit8 v12, v6, 0x1

    .line 387
    .line 388
    iget-object v6, v2, LW4/k;->b:LW4/f;

    .line 389
    .line 390
    monitor-enter v6

    .line 391
    :try_start_4
    iget-boolean v4, v2, LW4/k;->n:Z

    .line 392
    .line 393
    if-nez v4, :cond_e

    .line 394
    .line 395
    iget-object v4, v2, LW4/k;->j:Landroidx/work/impl/constraints/trackers/h;

    .line 396
    .line 397
    if-nez v4, :cond_d

    .line 398
    .line 399
    monitor-exit v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 400
    iget-object v7, v2, LW4/k;->h:LW4/d;

    .line 401
    .line 402
    iget-object v4, v2, LW4/k;->a:LT4/x;

    .line 403
    .line 404
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 405
    .line 406
    .line 407
    iget v8, v0, LX4/e;->g:I

    .line 408
    .line 409
    iget v9, v0, LX4/e;->h:I

    .line 410
    .line 411
    iget v10, v0, LX4/e;->i:I

    .line 412
    .line 413
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 414
    .line 415
    .line 416
    iget-boolean v11, v4, LT4/x;->D:Z

    .line 417
    .line 418
    :try_start_5
    invoke-virtual/range {v7 .. v12}, LW4/d;->c(IIIZZ)LW4/e;

    .line 419
    .line 420
    .line 421
    move-result-object v6

    .line 422
    invoke-virtual {v6, v4, v0}, LW4/e;->h(LT4/x;LX4/e;)LX4/b;

    .line 423
    .line 424
    .line 425
    move-result-object v4
    :try_end_5
    .catch LW4/g; {:try_start_5 .. :try_end_5} :catch_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 426
    new-instance v6, Landroidx/work/impl/constraints/trackers/h;

    .line 427
    .line 428
    iget-object v7, v2, LW4/k;->c:LT4/A;

    .line 429
    .line 430
    iget-object v7, v2, LW4/k;->d:LT4/l;

    .line 431
    .line 432
    iget-object v8, v2, LW4/k;->h:LW4/d;

    .line 433
    .line 434
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 435
    .line 436
    .line 437
    iput-object v2, v6, Landroidx/work/impl/constraints/trackers/h;->k:Ljava/lang/Object;

    .line 438
    .line 439
    iput-object v7, v6, Landroidx/work/impl/constraints/trackers/h;->l:Ljava/lang/Object;

    .line 440
    .line 441
    iput-object v8, v6, Landroidx/work/impl/constraints/trackers/h;->m:Ljava/lang/Object;

    .line 442
    .line 443
    iput-object v4, v6, Landroidx/work/impl/constraints/trackers/h;->n:Ljava/lang/Object;

    .line 444
    .line 445
    iget-object v4, v2, LW4/k;->b:LW4/f;

    .line 446
    .line 447
    monitor-enter v4

    .line 448
    :try_start_6
    iput-object v6, v2, LW4/k;->j:Landroidx/work/impl/constraints/trackers/h;

    .line 449
    .line 450
    iput-boolean v3, v2, LW4/k;->k:Z

    .line 451
    .line 452
    iput-boolean v3, v2, LW4/k;->l:Z

    .line 453
    .line 454
    monitor-exit v4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 455
    invoke-virtual {v0, v1, v2, v6}, LX4/e;->b(LT4/B;LW4/k;Landroidx/work/impl/constraints/trackers/h;)LT4/G;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    return-object v0

    .line 460
    :catchall_0
    move-exception v0

    .line 461
    :try_start_7
    monitor-exit v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 462
    throw v0

    .line 463
    :catch_4
    move-exception v0

    .line 464
    goto :goto_3

    .line 465
    :catch_5
    move-exception v0

    .line 466
    goto :goto_4

    .line 467
    :goto_3
    invoke-virtual {v7}, LW4/d;->f()V

    .line 468
    .line 469
    .line 470
    new-instance v1, LW4/g;

    .line 471
    .line 472
    invoke-direct {v1, v0}, LW4/g;-><init>(Ljava/io/IOException;)V

    .line 473
    .line 474
    .line 475
    throw v1

    .line 476
    :goto_4
    invoke-virtual {v7}, LW4/d;->f()V

    .line 477
    .line 478
    .line 479
    throw v0

    .line 480
    :catchall_1
    move-exception v0

    .line 481
    goto :goto_5

    .line 482
    :cond_d
    :try_start_8
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 483
    .line 484
    const-string v1, "cannot make a new request because the previous response is still open: please call response.close()"

    .line 485
    .line 486
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 487
    .line 488
    .line 489
    throw v0

    .line 490
    :cond_e
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 491
    .line 492
    const-string v1, "released"

    .line 493
    .line 494
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 495
    .line 496
    .line 497
    throw v0

    .line 498
    :goto_5
    monitor-exit v6
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    .line 499
    throw v0

    .line 500
    :pswitch_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 501
    .line 502
    .line 503
    iget-object v6, v0, LX4/e;->e:LT4/B;

    .line 504
    .line 505
    new-instance v7, Lg2/g;

    .line 506
    .line 507
    invoke-direct {v7, v1, v6, v2}, Lg2/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 508
    .line 509
    .line 510
    if-eqz v6, :cond_10

    .line 511
    .line 512
    iget-object v8, v6, LT4/B;->f:LT4/d;

    .line 513
    .line 514
    if-eqz v8, :cond_f

    .line 515
    .line 516
    goto :goto_6

    .line 517
    :cond_f
    iget-object v8, v6, LT4/B;->c:LT4/p;

    .line 518
    .line 519
    invoke-static {v8}, LT4/d;->a(LT4/p;)LT4/d;

    .line 520
    .line 521
    .line 522
    move-result-object v8

    .line 523
    iput-object v8, v6, LT4/B;->f:LT4/d;

    .line 524
    .line 525
    :goto_6
    iget-boolean v6, v8, LT4/d;->j:Z

    .line 526
    .line 527
    if-eqz v6, :cond_10

    .line 528
    .line 529
    new-instance v7, Lg2/g;

    .line 530
    .line 531
    invoke-direct {v7, v1, v2, v2}, Lg2/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 532
    .line 533
    .line 534
    :cond_10
    iget-object v1, v7, Lg2/g;->l:Ljava/lang/Object;

    .line 535
    .line 536
    check-cast v1, LT4/B;

    .line 537
    .line 538
    iget-object v6, v7, Lg2/g;->m:Ljava/lang/Object;

    .line 539
    .line 540
    check-cast v6, LT4/G;

    .line 541
    .line 542
    if-nez v1, :cond_11

    .line 543
    .line 544
    if-nez v6, :cond_11

    .line 545
    .line 546
    new-instance v1, LT4/F;

    .line 547
    .line 548
    invoke-direct {v1}, LT4/F;-><init>()V

    .line 549
    .line 550
    .line 551
    iget-object v0, v0, LX4/e;->e:LT4/B;

    .line 552
    .line 553
    iput-object v0, v1, LT4/F;->a:LT4/B;

    .line 554
    .line 555
    sget-object v0, LT4/y;->m:LT4/y;

    .line 556
    .line 557
    iput-object v0, v1, LT4/F;->b:LT4/y;

    .line 558
    .line 559
    const/16 v0, 0x1f8

    .line 560
    .line 561
    iput v0, v1, LT4/F;->c:I

    .line 562
    .line 563
    const-string v0, "Unsatisfiable Request (only-if-cached)"

    .line 564
    .line 565
    iput-object v0, v1, LT4/F;->d:Ljava/lang/String;

    .line 566
    .line 567
    sget-object v0, LU4/b;->d:LT4/H;

    .line 568
    .line 569
    iput-object v0, v1, LT4/F;->g:LT4/J;

    .line 570
    .line 571
    const-wide/16 v2, -0x1

    .line 572
    .line 573
    iput-wide v2, v1, LT4/F;->k:J

    .line 574
    .line 575
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 576
    .line 577
    .line 578
    move-result-wide v2

    .line 579
    iput-wide v2, v1, LT4/F;->l:J

    .line 580
    .line 581
    invoke-virtual {v1}, LT4/F;->a()LT4/G;

    .line 582
    .line 583
    .line 584
    move-result-object v0

    .line 585
    goto/16 :goto_c

    .line 586
    .line 587
    :cond_11
    const-string v7, "cacheResponse"

    .line 588
    .line 589
    if-nez v1, :cond_13

    .line 590
    .line 591
    invoke-virtual {v6}, LT4/G;->g()LT4/F;

    .line 592
    .line 593
    .line 594
    move-result-object v0

    .line 595
    invoke-static {v6}, LV4/a;->c(LT4/G;)LT4/G;

    .line 596
    .line 597
    .line 598
    move-result-object v1

    .line 599
    if-eqz v1, :cond_12

    .line 600
    .line 601
    invoke-static {v7, v1}, LT4/F;->b(Ljava/lang/String;LT4/G;)V

    .line 602
    .line 603
    .line 604
    :cond_12
    iput-object v1, v0, LT4/F;->i:LT4/G;

    .line 605
    .line 606
    invoke-virtual {v0}, LT4/F;->a()LT4/G;

    .line 607
    .line 608
    .line 609
    move-result-object v0

    .line 610
    goto/16 :goto_c

    .line 611
    .line 612
    :cond_13
    invoke-virtual {v0, v1}, LX4/e;->a(LT4/B;)LT4/G;

    .line 613
    .line 614
    .line 615
    move-result-object v0

    .line 616
    const-string v1, "networkResponse"

    .line 617
    .line 618
    if-eqz v6, :cond_1f

    .line 619
    .line 620
    iget v8, v0, LT4/G;->m:I

    .line 621
    .line 622
    const/16 v9, 0x130

    .line 623
    .line 624
    if-ne v8, v9, :cond_1e

    .line 625
    .line 626
    invoke-virtual {v6}, LT4/G;->g()LT4/F;

    .line 627
    .line 628
    .line 629
    move-result-object v8

    .line 630
    new-instance v9, Ljava/util/ArrayList;

    .line 631
    .line 632
    const/16 v10, 0x14

    .line 633
    .line 634
    invoke-direct {v9, v10}, Ljava/util/ArrayList;-><init>(I)V

    .line 635
    .line 636
    .line 637
    iget-object v10, v6, LT4/G;->p:LT4/p;

    .line 638
    .line 639
    invoke-virtual {v10}, LT4/p;->g()I

    .line 640
    .line 641
    .line 642
    move-result v11

    .line 643
    const/4 v12, 0x0

    .line 644
    :goto_7
    iget-object v13, v0, LT4/G;->p:LT4/p;

    .line 645
    .line 646
    const-string v14, "Content-Type"

    .line 647
    .line 648
    const-string v15, "Content-Encoding"

    .line 649
    .line 650
    move-object/from16 v16, v2

    .line 651
    .line 652
    const-string v2, "Content-Length"

    .line 653
    .line 654
    if-ge v12, v11, :cond_18

    .line 655
    .line 656
    const/16 v17, 0x1

    .line 657
    .line 658
    invoke-virtual {v10, v12}, LT4/p;->d(I)Ljava/lang/String;

    .line 659
    .line 660
    .line 661
    move-result-object v4

    .line 662
    invoke-virtual {v10, v12}, LT4/p;->h(I)Ljava/lang/String;

    .line 663
    .line 664
    .line 665
    move-result-object v3

    .line 666
    const-string v5, "Warning"

    .line 667
    .line 668
    invoke-virtual {v5, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 669
    .line 670
    .line 671
    move-result v5

    .line 672
    if-eqz v5, :cond_14

    .line 673
    .line 674
    const-string v5, "1"

    .line 675
    .line 676
    invoke-virtual {v3, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 677
    .line 678
    .line 679
    move-result v5

    .line 680
    if-eqz v5, :cond_14

    .line 681
    .line 682
    goto :goto_9

    .line 683
    :cond_14
    invoke-virtual {v2, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 684
    .line 685
    .line 686
    move-result v2

    .line 687
    if-nez v2, :cond_16

    .line 688
    .line 689
    invoke-virtual {v15, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 690
    .line 691
    .line 692
    move-result v2

    .line 693
    if-nez v2, :cond_16

    .line 694
    .line 695
    invoke-virtual {v14, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 696
    .line 697
    .line 698
    move-result v2

    .line 699
    if-eqz v2, :cond_15

    .line 700
    .line 701
    goto :goto_8

    .line 702
    :cond_15
    invoke-static {v4}, LV4/a;->b(Ljava/lang/String;)Z

    .line 703
    .line 704
    .line 705
    move-result v2

    .line 706
    if-eqz v2, :cond_16

    .line 707
    .line 708
    invoke-virtual {v13, v4}, LT4/p;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 709
    .line 710
    .line 711
    move-result-object v2

    .line 712
    if-nez v2, :cond_17

    .line 713
    .line 714
    :cond_16
    :goto_8
    sget-object v2, LT4/l;->c:LT4/l;

    .line 715
    .line 716
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 717
    .line 718
    .line 719
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 720
    .line 721
    .line 722
    invoke-virtual {v3}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 723
    .line 724
    .line 725
    move-result-object v2

    .line 726
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 727
    .line 728
    .line 729
    :cond_17
    :goto_9
    add-int/lit8 v12, v12, 0x1

    .line 730
    .line 731
    move-object/from16 v5, p0

    .line 732
    .line 733
    move-object/from16 v2, v16

    .line 734
    .line 735
    const/4 v3, 0x0

    .line 736
    const/4 v4, 0x1

    .line 737
    goto :goto_7

    .line 738
    :cond_18
    const/16 v17, 0x1

    .line 739
    .line 740
    invoke-virtual {v13}, LT4/p;->g()I

    .line 741
    .line 742
    .line 743
    move-result v3

    .line 744
    const/4 v4, 0x0

    .line 745
    :goto_a
    if-ge v4, v3, :cond_1b

    .line 746
    .line 747
    invoke-virtual {v13, v4}, LT4/p;->d(I)Ljava/lang/String;

    .line 748
    .line 749
    .line 750
    move-result-object v5

    .line 751
    invoke-virtual {v2, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 752
    .line 753
    .line 754
    move-result v10

    .line 755
    if-nez v10, :cond_1a

    .line 756
    .line 757
    invoke-virtual {v15, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 758
    .line 759
    .line 760
    move-result v10

    .line 761
    if-nez v10, :cond_1a

    .line 762
    .line 763
    invoke-virtual {v14, v5}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 764
    .line 765
    .line 766
    move-result v10

    .line 767
    if-eqz v10, :cond_19

    .line 768
    .line 769
    goto :goto_b

    .line 770
    :cond_19
    invoke-static {v5}, LV4/a;->b(Ljava/lang/String;)Z

    .line 771
    .line 772
    .line 773
    move-result v10

    .line 774
    if-eqz v10, :cond_1a

    .line 775
    .line 776
    sget-object v10, LT4/l;->c:LT4/l;

    .line 777
    .line 778
    invoke-virtual {v13, v4}, LT4/p;->h(I)Ljava/lang/String;

    .line 779
    .line 780
    .line 781
    move-result-object v11

    .line 782
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 783
    .line 784
    .line 785
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 786
    .line 787
    .line 788
    invoke-virtual {v11}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 789
    .line 790
    .line 791
    move-result-object v5

    .line 792
    invoke-virtual {v9, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 793
    .line 794
    .line 795
    :cond_1a
    :goto_b
    add-int/lit8 v4, v4, 0x1

    .line 796
    .line 797
    goto :goto_a

    .line 798
    :cond_1b
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 799
    .line 800
    .line 801
    move-result v2

    .line 802
    new-array v2, v2, [Ljava/lang/String;

    .line 803
    .line 804
    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 805
    .line 806
    .line 807
    move-result-object v2

    .line 808
    check-cast v2, [Ljava/lang/String;

    .line 809
    .line 810
    new-instance v3, LT4/o;

    .line 811
    .line 812
    const/4 v4, 0x0

    .line 813
    invoke-direct {v3, v4}, LT4/o;-><init>(I)V

    .line 814
    .line 815
    .line 816
    iget-object v4, v3, LT4/o;->a:Ljava/util/ArrayList;

    .line 817
    .line 818
    invoke-static {v4, v2}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    .line 819
    .line 820
    .line 821
    iput-object v3, v8, LT4/F;->f:LT4/o;

    .line 822
    .line 823
    iget-wide v2, v0, LT4/G;->u:J

    .line 824
    .line 825
    iput-wide v2, v8, LT4/F;->k:J

    .line 826
    .line 827
    iget-wide v2, v0, LT4/G;->v:J

    .line 828
    .line 829
    iput-wide v2, v8, LT4/F;->l:J

    .line 830
    .line 831
    invoke-static {v6}, LV4/a;->c(LT4/G;)LT4/G;

    .line 832
    .line 833
    .line 834
    move-result-object v2

    .line 835
    if-eqz v2, :cond_1c

    .line 836
    .line 837
    invoke-static {v7, v2}, LT4/F;->b(Ljava/lang/String;LT4/G;)V

    .line 838
    .line 839
    .line 840
    :cond_1c
    iput-object v2, v8, LT4/F;->i:LT4/G;

    .line 841
    .line 842
    invoke-static {v0}, LV4/a;->c(LT4/G;)LT4/G;

    .line 843
    .line 844
    .line 845
    move-result-object v2

    .line 846
    if-eqz v2, :cond_1d

    .line 847
    .line 848
    invoke-static {v1, v2}, LT4/F;->b(Ljava/lang/String;LT4/G;)V

    .line 849
    .line 850
    .line 851
    :cond_1d
    iput-object v2, v8, LT4/F;->h:LT4/G;

    .line 852
    .line 853
    invoke-virtual {v8}, LT4/F;->a()LT4/G;

    .line 854
    .line 855
    .line 856
    iget-object v0, v0, LT4/G;->q:LT4/J;

    .line 857
    .line 858
    invoke-virtual {v0}, LT4/J;->close()V

    .line 859
    .line 860
    .line 861
    throw v16

    .line 862
    :cond_1e
    iget-object v2, v6, LT4/G;->q:LT4/J;

    .line 863
    .line 864
    invoke-static {v2}, LU4/b;->c(Ljava/io/Closeable;)V

    .line 865
    .line 866
    .line 867
    :cond_1f
    invoke-virtual {v0}, LT4/G;->g()LT4/F;

    .line 868
    .line 869
    .line 870
    move-result-object v2

    .line 871
    invoke-static {v6}, LV4/a;->c(LT4/G;)LT4/G;

    .line 872
    .line 873
    .line 874
    move-result-object v3

    .line 875
    if-eqz v3, :cond_20

    .line 876
    .line 877
    invoke-static {v7, v3}, LT4/F;->b(Ljava/lang/String;LT4/G;)V

    .line 878
    .line 879
    .line 880
    :cond_20
    iput-object v3, v2, LT4/F;->i:LT4/G;

    .line 881
    .line 882
    invoke-static {v0}, LV4/a;->c(LT4/G;)LT4/G;

    .line 883
    .line 884
    .line 885
    move-result-object v0

    .line 886
    if-eqz v0, :cond_21

    .line 887
    .line 888
    invoke-static {v1, v0}, LT4/F;->b(Ljava/lang/String;LT4/G;)V

    .line 889
    .line 890
    .line 891
    :cond_21
    iput-object v0, v2, LT4/F;->h:LT4/G;

    .line 892
    .line 893
    invoke-virtual {v2}, LT4/F;->a()LT4/G;

    .line 894
    .line 895
    .line 896
    move-result-object v0

    .line 897
    :goto_c
    return-object v0

    .line 898
    nop

    .line 899
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
