.class public final LR0/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final k:LK0/e;

.field public final l:Lm2/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "EnqueueRunnable"

    .line 2
    .line 3
    invoke-static {v0}, LJ0/n;->e(Ljava/lang/String;)Ljava/lang/String;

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
.end method

.method public constructor <init>(LK0/e;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LR0/d;->k:LK0/e;

    .line 5
    .line 6
    new-instance p1, Lm2/h;

    .line 7
    .line 8
    const/4 v0, 0x4

    .line 9
    invoke-direct {p1, v0}, Lm2/h;-><init>(I)V

    .line 10
    .line 11
    .line 12
    iput-object p1, p0, LR0/d;->l:Lm2/h;

    .line 13
    .line 14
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public static a(LK0/e;)Z
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    invoke-static {v0}, LK0/e;->R(LK0/e;)Ljava/util/HashSet;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    new-array v3, v2, [Ljava/lang/String;

    .line 9
    .line 10
    invoke-virtual {v1, v3}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, [Ljava/lang/String;

    .line 15
    .line 16
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 17
    .line 18
    .line 19
    move-result-wide v3

    .line 20
    iget-object v5, v0, LK0/e;->i:LK0/m;

    .line 21
    .line 22
    iget-object v6, v5, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    array-length v8, v1

    .line 27
    if-lez v8, :cond_0

    .line 28
    .line 29
    const/4 v8, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v8, 0x0

    .line 32
    :goto_0
    const/4 v10, 0x4

    .line 33
    if-eqz v8, :cond_5

    .line 34
    .line 35
    array-length v11, v1

    .line 36
    const/4 v12, 0x0

    .line 37
    const/4 v13, 0x1

    .line 38
    const/4 v14, 0x0

    .line 39
    const/4 v15, 0x0

    .line 40
    :goto_1
    if-ge v12, v11, :cond_6

    .line 41
    .line 42
    aget-object v7, v1, v12

    .line 43
    .line 44
    invoke-virtual {v6}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 45
    .line 46
    .line 47
    move-result-object v9

    .line 48
    invoke-virtual {v9, v7}, LQ0/j;->h(Ljava/lang/String;)LQ0/i;

    .line 49
    .line 50
    .line 51
    move-result-object v7

    .line 52
    if-nez v7, :cond_1

    .line 53
    .line 54
    invoke-static {}, LJ0/n;->c()LJ0/n;

    .line 55
    .line 56
    .line 57
    move-result-object v1

    .line 58
    new-array v3, v2, [Ljava/lang/Throwable;

    .line 59
    .line 60
    invoke-virtual {v1, v3}, LJ0/n;->b([Ljava/lang/Throwable;)V

    .line 61
    .line 62
    .line 63
    :goto_2
    const/4 v12, 0x1

    .line 64
    goto/16 :goto_10

    .line 65
    .line 66
    :cond_1
    iget v7, v7, LQ0/i;->b:I

    .line 67
    .line 68
    const/4 v9, 0x3

    .line 69
    if-ne v7, v9, :cond_2

    .line 70
    .line 71
    const/4 v9, 0x1

    .line 72
    goto :goto_3

    .line 73
    :cond_2
    const/4 v9, 0x0

    .line 74
    :goto_3
    and-int/2addr v13, v9

    .line 75
    if-ne v7, v10, :cond_3

    .line 76
    .line 77
    const/4 v15, 0x1

    .line 78
    goto :goto_4

    .line 79
    :cond_3
    const/4 v9, 0x6

    .line 80
    if-ne v7, v9, :cond_4

    .line 81
    .line 82
    const/4 v14, 0x1

    .line 83
    :cond_4
    :goto_4
    add-int/lit8 v12, v12, 0x1

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_5
    const/4 v13, 0x1

    .line 87
    const/4 v14, 0x0

    .line 88
    const/4 v15, 0x0

    .line 89
    :cond_6
    const/4 v7, 0x0

    .line 90
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    if-nez v7, :cond_d

    .line 95
    .line 96
    if-nez v8, :cond_d

    .line 97
    .line 98
    invoke-virtual {v6}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 99
    .line 100
    .line 101
    move-result-object v9

    .line 102
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    const-string v11, "SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)"

    .line 106
    .line 107
    const/4 v12, 0x1

    .line 108
    invoke-static {v12, v11}, Ls0/n;->g(ILjava/lang/String;)Ls0/n;

    .line 109
    .line 110
    .line 111
    move-result-object v11

    .line 112
    invoke-virtual {v11, v12}, Ls0/n;->h(I)V

    .line 113
    .line 114
    .line 115
    iget-object v9, v9, LQ0/j;->a:Ljava/lang/Object;

    .line 116
    .line 117
    check-cast v9, Landroidx/work/impl/WorkDatabase_Impl;

    .line 118
    .line 119
    invoke-virtual {v9}, Ls0/m;->b()V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v9, v11}, Ls0/m;->l(Lw0/d;)Landroid/database/Cursor;

    .line 123
    .line 124
    .line 125
    move-result-object v9

    .line 126
    :try_start_0
    const-string v12, "id"

    .line 127
    .line 128
    invoke-static {v9, v12}, Lcom/bumptech/glide/e;->G(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 129
    .line 130
    .line 131
    move-result v12

    .line 132
    const-string v2, "state"

    .line 133
    .line 134
    invoke-static {v9, v2}, Lcom/bumptech/glide/e;->G(Landroid/database/Cursor;Ljava/lang/String;)I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    new-instance v10, Ljava/util/ArrayList;

    .line 139
    .line 140
    move-object/from16 v16, v6

    .line 141
    .line 142
    invoke-interface {v9}, Landroid/database/Cursor;->getCount()I

    .line 143
    .line 144
    .line 145
    move-result v6

    .line 146
    invoke-direct {v10, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 147
    .line 148
    .line 149
    :goto_5
    invoke-interface {v9}, Landroid/database/Cursor;->moveToNext()Z

    .line 150
    .line 151
    .line 152
    move-result v6

    .line 153
    if-eqz v6, :cond_7

    .line 154
    .line 155
    new-instance v6, LQ0/h;

    .line 156
    .line 157
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 158
    .line 159
    .line 160
    move/from16 v17, v7

    .line 161
    .line 162
    invoke-interface {v9, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v7

    .line 166
    iput-object v7, v6, LQ0/h;->a:Ljava/lang/String;

    .line 167
    .line 168
    invoke-interface {v9, v2}, Landroid/database/Cursor;->getInt(I)I

    .line 169
    .line 170
    .line 171
    move-result v7

    .line 172
    invoke-static {v7}, Lcom/bumptech/glide/d;->C(I)I

    .line 173
    .line 174
    .line 175
    move-result v7

    .line 176
    iput v7, v6, LQ0/h;->b:I

    .line 177
    .line 178
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 179
    .line 180
    .line 181
    move/from16 v7, v17

    .line 182
    .line 183
    goto :goto_5

    .line 184
    :catchall_0
    move-exception v0

    .line 185
    goto/16 :goto_8

    .line 186
    .line 187
    :cond_7
    move/from16 v17, v7

    .line 188
    .line 189
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v11}, Ls0/n;->j()V

    .line 193
    .line 194
    .line 195
    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    .line 196
    .line 197
    .line 198
    move-result v2

    .line 199
    if-nez v2, :cond_e

    .line 200
    .line 201
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 202
    .line 203
    .line 204
    move-result v2

    .line 205
    const/4 v6, 0x0

    .line 206
    :cond_8
    if-ge v6, v2, :cond_a

    .line 207
    .line 208
    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 209
    .line 210
    .line 211
    move-result-object v7

    .line 212
    add-int/lit8 v6, v6, 0x1

    .line 213
    .line 214
    check-cast v7, LQ0/h;

    .line 215
    .line 216
    iget v7, v7, LQ0/h;->b:I

    .line 217
    .line 218
    const/4 v12, 0x1

    .line 219
    if-eq v7, v12, :cond_9

    .line 220
    .line 221
    const/4 v9, 0x2

    .line 222
    if-ne v7, v9, :cond_8

    .line 223
    .line 224
    :cond_9
    const/4 v2, 0x0

    .line 225
    goto/16 :goto_2

    .line 226
    .line 227
    :cond_a
    new-instance v2, LR0/b;

    .line 228
    .line 229
    const/4 v6, 0x1

    .line 230
    invoke-direct {v2, v5, v6}, LR0/b;-><init>(LK0/m;I)V

    .line 231
    .line 232
    .line 233
    invoke-virtual {v2}, LR0/c;->run()V

    .line 234
    .line 235
    .line 236
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 237
    .line 238
    .line 239
    move-result-object v2

    .line 240
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 241
    .line 242
    .line 243
    move-result v6

    .line 244
    const/4 v7, 0x0

    .line 245
    :goto_6
    if-ge v7, v6, :cond_c

    .line 246
    .line 247
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 248
    .line 249
    .line 250
    move-result-object v9

    .line 251
    add-int/lit8 v7, v7, 0x1

    .line 252
    .line 253
    check-cast v9, LQ0/h;

    .line 254
    .line 255
    iget-object v9, v9, LQ0/h;->a:Ljava/lang/String;

    .line 256
    .line 257
    iget-object v11, v2, LQ0/j;->a:Ljava/lang/Object;

    .line 258
    .line 259
    check-cast v11, Landroidx/work/impl/WorkDatabase_Impl;

    .line 260
    .line 261
    invoke-virtual {v11}, Ls0/m;->b()V

    .line 262
    .line 263
    .line 264
    iget-object v12, v2, LQ0/j;->c:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v12, LQ0/e;

    .line 267
    .line 268
    move-object/from16 v18, v2

    .line 269
    .line 270
    invoke-virtual {v12}, Ls0/p;->a()Lx0/j;

    .line 271
    .line 272
    .line 273
    move-result-object v2

    .line 274
    if-nez v9, :cond_b

    .line 275
    .line 276
    move/from16 v19, v6

    .line 277
    .line 278
    const/4 v6, 0x1

    .line 279
    invoke-interface {v2, v6}, Lw0/c;->h(I)V

    .line 280
    .line 281
    .line 282
    goto :goto_7

    .line 283
    :cond_b
    move/from16 v19, v6

    .line 284
    .line 285
    const/4 v6, 0x1

    .line 286
    invoke-interface {v2, v6, v9}, Lw0/c;->f(ILjava/lang/String;)V

    .line 287
    .line 288
    .line 289
    :goto_7
    invoke-virtual {v11}, Ls0/m;->c()V

    .line 290
    .line 291
    .line 292
    :try_start_1
    invoke-virtual {v2}, Lx0/j;->c()I

    .line 293
    .line 294
    .line 295
    invoke-virtual {v11}, Ls0/m;->m()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 296
    .line 297
    .line 298
    invoke-virtual {v11}, Ls0/m;->j()V

    .line 299
    .line 300
    .line 301
    invoke-virtual {v12, v2}, Ls0/p;->c(Lx0/j;)V

    .line 302
    .line 303
    .line 304
    move-object/from16 v2, v18

    .line 305
    .line 306
    move/from16 v6, v19

    .line 307
    .line 308
    goto :goto_6

    .line 309
    :catchall_1
    move-exception v0

    .line 310
    invoke-virtual {v11}, Ls0/m;->j()V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v12, v2}, Ls0/p;->c(Lx0/j;)V

    .line 314
    .line 315
    .line 316
    throw v0

    .line 317
    :cond_c
    const/4 v2, 0x1

    .line 318
    goto :goto_9

    .line 319
    :goto_8
    invoke-interface {v9}, Landroid/database/Cursor;->close()V

    .line 320
    .line 321
    .line 322
    invoke-virtual {v11}, Ls0/n;->j()V

    .line 323
    .line 324
    .line 325
    throw v0

    .line 326
    :cond_d
    move-object/from16 v16, v6

    .line 327
    .line 328
    move/from16 v17, v7

    .line 329
    .line 330
    :cond_e
    const/4 v2, 0x0

    .line 331
    :goto_9
    iget-object v6, v0, LK0/e;->j:Ljava/util/List;

    .line 332
    .line 333
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 334
    .line 335
    .line 336
    move-result-object v6

    .line 337
    move v12, v2

    .line 338
    :goto_a
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 339
    .line 340
    .line 341
    move-result v2

    .line 342
    if-eqz v2, :cond_1a

    .line 343
    .line 344
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 345
    .line 346
    .line 347
    move-result-object v2

    .line 348
    check-cast v2, LJ0/o;

    .line 349
    .line 350
    iget-object v7, v2, LJ0/o;->b:LQ0/i;

    .line 351
    .line 352
    if-eqz v8, :cond_11

    .line 353
    .line 354
    if-nez v13, :cond_11

    .line 355
    .line 356
    if-eqz v15, :cond_f

    .line 357
    .line 358
    const/4 v9, 0x4

    .line 359
    iput v9, v7, LQ0/i;->b:I

    .line 360
    .line 361
    goto :goto_b

    .line 362
    :cond_f
    const/4 v9, 0x4

    .line 363
    if-eqz v14, :cond_10

    .line 364
    .line 365
    const/4 v10, 0x6

    .line 366
    iput v10, v7, LQ0/i;->b:I

    .line 367
    .line 368
    goto :goto_b

    .line 369
    :cond_10
    const/4 v10, 0x6

    .line 370
    const/4 v11, 0x5

    .line 371
    iput v11, v7, LQ0/i;->b:I

    .line 372
    .line 373
    goto :goto_b

    .line 374
    :cond_11
    const/4 v9, 0x4

    .line 375
    const/4 v10, 0x6

    .line 376
    invoke-virtual {v7}, LQ0/i;->c()Z

    .line 377
    .line 378
    .line 379
    move-result v11

    .line 380
    if-nez v11, :cond_12

    .line 381
    .line 382
    iput-wide v3, v7, LQ0/i;->n:J

    .line 383
    .line 384
    goto :goto_b

    .line 385
    :cond_12
    const-wide/16 v9, 0x0

    .line 386
    .line 387
    iput-wide v9, v7, LQ0/i;->n:J

    .line 388
    .line 389
    :goto_b
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 390
    .line 391
    const/16 v10, 0x17

    .line 392
    .line 393
    if-lt v9, v10, :cond_13

    .line 394
    .line 395
    const/16 v10, 0x19

    .line 396
    .line 397
    if-gt v9, v10, :cond_13

    .line 398
    .line 399
    invoke-static {v7}, LR0/d;->b(LQ0/i;)V

    .line 400
    .line 401
    .line 402
    goto :goto_c

    .line 403
    :cond_13
    const/16 v10, 0x16

    .line 404
    .line 405
    if-gt v9, v10, :cond_15

    .line 406
    .line 407
    const-string v9, "androidx.work.impl.background.gcm.GcmScheduler"

    .line 408
    .line 409
    :try_start_2
    invoke-static {v9}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 410
    .line 411
    .line 412
    move-result-object v9

    .line 413
    iget-object v10, v5, LK0/m;->o:Ljava/util/List;

    .line 414
    .line 415
    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 416
    .line 417
    .line 418
    move-result-object v10

    .line 419
    :cond_14
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    .line 420
    .line 421
    .line 422
    move-result v11

    .line 423
    if-eqz v11, :cond_15

    .line 424
    .line 425
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 426
    .line 427
    .line 428
    move-result-object v11

    .line 429
    check-cast v11, LK0/c;

    .line 430
    .line 431
    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 432
    .line 433
    .line 434
    move-result-object v11

    .line 435
    invoke-virtual {v9, v11}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 436
    .line 437
    .line 438
    move-result v11
    :try_end_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_2 .. :try_end_2} :catch_0

    .line 439
    if-eqz v11, :cond_14

    .line 440
    .line 441
    invoke-static {v7}, LR0/d;->b(LQ0/i;)V

    .line 442
    .line 443
    .line 444
    goto :goto_c

    .line 445
    :catch_0
    nop

    .line 446
    :cond_15
    :goto_c
    iget v9, v7, LQ0/i;->b:I

    .line 447
    .line 448
    const/4 v10, 0x1

    .line 449
    if-ne v9, v10, :cond_16

    .line 450
    .line 451
    const/4 v12, 0x1

    .line 452
    :cond_16
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->t()LQ0/j;

    .line 453
    .line 454
    .line 455
    move-result-object v9

    .line 456
    iget-object v10, v9, LQ0/j;->a:Ljava/lang/Object;

    .line 457
    .line 458
    check-cast v10, Landroidx/work/impl/WorkDatabase_Impl;

    .line 459
    .line 460
    invoke-virtual {v10}, Ls0/m;->b()V

    .line 461
    .line 462
    .line 463
    invoke-virtual {v10}, Ls0/m;->c()V

    .line 464
    .line 465
    .line 466
    :try_start_3
    iget-object v9, v9, LQ0/j;->b:Ljava/lang/Object;

    .line 467
    .line 468
    check-cast v9, LQ0/b;

    .line 469
    .line 470
    invoke-virtual {v9, v7}, Ls0/d;->e(Ljava/lang/Object;)V

    .line 471
    .line 472
    .line 473
    invoke-virtual {v10}, Ls0/m;->m()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    .line 474
    .line 475
    .line 476
    invoke-virtual {v10}, Ls0/m;->j()V

    .line 477
    .line 478
    .line 479
    iget-object v7, v2, LJ0/o;->a:Ljava/util/UUID;

    .line 480
    .line 481
    if-eqz v8, :cond_17

    .line 482
    .line 483
    array-length v9, v1

    .line 484
    const/4 v10, 0x0

    .line 485
    :goto_d
    if-ge v10, v9, :cond_17

    .line 486
    .line 487
    aget-object v11, v1, v10

    .line 488
    .line 489
    move-object/from16 v18, v1

    .line 490
    .line 491
    new-instance v1, LQ0/a;

    .line 492
    .line 493
    move-wide/from16 v19, v3

    .line 494
    .line 495
    invoke-virtual {v7}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v3

    .line 499
    invoke-direct {v1, v3, v11}, LQ0/a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 500
    .line 501
    .line 502
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->o()Lm2/h;

    .line 503
    .line 504
    .line 505
    move-result-object v3

    .line 506
    iget-object v4, v3, Lm2/h;->l:Ljava/lang/Object;

    .line 507
    .line 508
    check-cast v4, Landroidx/work/impl/WorkDatabase_Impl;

    .line 509
    .line 510
    invoke-virtual {v4}, Ls0/m;->b()V

    .line 511
    .line 512
    .line 513
    invoke-virtual {v4}, Ls0/m;->c()V

    .line 514
    .line 515
    .line 516
    :try_start_4
    iget-object v3, v3, Lm2/h;->m:Ljava/lang/Object;

    .line 517
    .line 518
    check-cast v3, LQ0/b;

    .line 519
    .line 520
    invoke-virtual {v3, v1}, Ls0/d;->e(Ljava/lang/Object;)V

    .line 521
    .line 522
    .line 523
    invoke-virtual {v4}, Ls0/m;->m()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 524
    .line 525
    .line 526
    invoke-virtual {v4}, Ls0/m;->j()V

    .line 527
    .line 528
    .line 529
    add-int/lit8 v10, v10, 0x1

    .line 530
    .line 531
    move-object/from16 v1, v18

    .line 532
    .line 533
    move-wide/from16 v3, v19

    .line 534
    .line 535
    goto :goto_d

    .line 536
    :catchall_2
    move-exception v0

    .line 537
    invoke-virtual {v4}, Ls0/m;->j()V

    .line 538
    .line 539
    .line 540
    throw v0

    .line 541
    :cond_17
    move-object/from16 v18, v1

    .line 542
    .line 543
    move-wide/from16 v19, v3

    .line 544
    .line 545
    iget-object v1, v2, LJ0/o;->c:Ljava/util/HashSet;

    .line 546
    .line 547
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 548
    .line 549
    .line 550
    move-result-object v1

    .line 551
    :goto_e
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 552
    .line 553
    .line 554
    move-result v2

    .line 555
    if-eqz v2, :cond_18

    .line 556
    .line 557
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v2

    .line 561
    check-cast v2, Ljava/lang/String;

    .line 562
    .line 563
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->u()Lg2/g;

    .line 564
    .line 565
    .line 566
    move-result-object v3

    .line 567
    new-instance v4, LQ0/k;

    .line 568
    .line 569
    invoke-virtual {v7}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 570
    .line 571
    .line 572
    move-result-object v9

    .line 573
    invoke-direct {v4, v2, v9}, LQ0/k;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 574
    .line 575
    .line 576
    iget-object v2, v3, Lg2/g;->l:Ljava/lang/Object;

    .line 577
    .line 578
    check-cast v2, Landroidx/work/impl/WorkDatabase_Impl;

    .line 579
    .line 580
    invoke-virtual {v2}, Ls0/m;->b()V

    .line 581
    .line 582
    .line 583
    invoke-virtual {v2}, Ls0/m;->c()V

    .line 584
    .line 585
    .line 586
    :try_start_5
    iget-object v3, v3, Lg2/g;->m:Ljava/lang/Object;

    .line 587
    .line 588
    check-cast v3, LQ0/b;

    .line 589
    .line 590
    invoke-virtual {v3, v4}, Ls0/d;->e(Ljava/lang/Object;)V

    .line 591
    .line 592
    .line 593
    invoke-virtual {v2}, Ls0/m;->m()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    .line 594
    .line 595
    .line 596
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 597
    .line 598
    .line 599
    goto :goto_e

    .line 600
    :catchall_3
    move-exception v0

    .line 601
    invoke-virtual {v2}, Ls0/m;->j()V

    .line 602
    .line 603
    .line 604
    throw v0

    .line 605
    :cond_18
    if-nez v17, :cond_19

    .line 606
    .line 607
    invoke-virtual/range {v16 .. v16}, Landroidx/work/impl/WorkDatabase;->r()Lm2/h;

    .line 608
    .line 609
    .line 610
    move-result-object v1

    .line 611
    new-instance v2, LQ0/f;

    .line 612
    .line 613
    invoke-virtual {v7}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 614
    .line 615
    .line 616
    move-result-object v3

    .line 617
    invoke-direct {v2, v3}, LQ0/f;-><init>(Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    iget-object v3, v1, Lm2/h;->l:Ljava/lang/Object;

    .line 621
    .line 622
    check-cast v3, Landroidx/work/impl/WorkDatabase_Impl;

    .line 623
    .line 624
    invoke-virtual {v3}, Ls0/m;->b()V

    .line 625
    .line 626
    .line 627
    invoke-virtual {v3}, Ls0/m;->c()V

    .line 628
    .line 629
    .line 630
    :try_start_6
    iget-object v1, v1, Lm2/h;->m:Ljava/lang/Object;

    .line 631
    .line 632
    check-cast v1, LQ0/b;

    .line 633
    .line 634
    invoke-virtual {v1, v2}, Ls0/d;->e(Ljava/lang/Object;)V

    .line 635
    .line 636
    .line 637
    invoke-virtual {v3}, Ls0/m;->m()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 638
    .line 639
    .line 640
    invoke-virtual {v3}, Ls0/m;->j()V

    .line 641
    .line 642
    .line 643
    goto :goto_f

    .line 644
    :catchall_4
    move-exception v0

    .line 645
    invoke-virtual {v3}, Ls0/m;->j()V

    .line 646
    .line 647
    .line 648
    throw v0

    .line 649
    :cond_19
    :goto_f
    move-object/from16 v1, v18

    .line 650
    .line 651
    move-wide/from16 v3, v19

    .line 652
    .line 653
    goto/16 :goto_a

    .line 654
    .line 655
    :catchall_5
    move-exception v0

    .line 656
    invoke-virtual {v10}, Ls0/m;->j()V

    .line 657
    .line 658
    .line 659
    throw v0

    .line 660
    :cond_1a
    move v2, v12

    .line 661
    goto/16 :goto_2

    .line 662
    .line 663
    :goto_10
    iput-boolean v12, v0, LK0/e;->m:Z

    .line 664
    .line 665
    return v2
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

.method public static b(LQ0/i;)V
    .locals 5

    .line 1
    iget-object v0, p0, LQ0/i;->j:LJ0/c;

    .line 2
    .line 3
    iget-object v1, p0, LQ0/i;->c:Ljava/lang/String;

    .line 4
    .line 5
    const-class v2, Landroidx/work/impl/workers/ConstraintTrackingWorker;

    .line 6
    .line 7
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v3

    .line 15
    if-nez v3, :cond_1

    .line 16
    .line 17
    iget-boolean v3, v0, LJ0/c;->d:Z

    .line 18
    .line 19
    if-nez v3, :cond_0

    .line 20
    .line 21
    iget-boolean v0, v0, LJ0/c;->e:Z

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    :cond_0
    new-instance v0, LJ0/f;

    .line 26
    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct {v0, v3}, LJ0/f;-><init>(I)V

    .line 29
    .line 30
    .line 31
    iget-object v3, p0, LQ0/i;->e:LJ0/g;

    .line 32
    .line 33
    iget-object v3, v3, LJ0/g;->a:Ljava/util/HashMap;

    .line 34
    .line 35
    invoke-virtual {v0, v3}, LJ0/f;->a(Ljava/util/HashMap;)V

    .line 36
    .line 37
    .line 38
    iget-object v3, v0, LJ0/f;->a:Ljava/util/HashMap;

    .line 39
    .line 40
    const-string v4, "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME"

    .line 41
    .line 42
    invoke-virtual {v3, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iput-object v1, p0, LQ0/i;->c:Ljava/lang/String;

    .line 50
    .line 51
    new-instance v1, LJ0/g;

    .line 52
    .line 53
    iget-object v0, v0, LJ0/f;->a:Ljava/util/HashMap;

    .line 54
    .line 55
    invoke-direct {v1, v0}, LJ0/g;-><init>(Ljava/util/HashMap;)V

    .line 56
    .line 57
    .line 58
    invoke-static {v1}, LJ0/g;->c(LJ0/g;)[B

    .line 59
    .line 60
    .line 61
    iput-object v1, p0, LQ0/i;->e:LJ0/g;

    .line 62
    .line 63
    :cond_1
    return-void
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


# virtual methods
.method public final run()V
    .locals 5

    .line 1
    iget-object v0, p0, LR0/d;->l:Lm2/h;

    .line 2
    .line 3
    iget-object v1, p0, LR0/d;->k:LK0/e;

    .line 4
    .line 5
    const-string v2, "WorkContinuation has cycles ("

    .line 6
    .line 7
    :try_start_0
    new-instance v3, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    invoke-static {v1, v3}, LK0/e;->Q(LK0/e;Ljava/util/HashSet;)Z

    .line 13
    .line 14
    .line 15
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    if-nez v3, :cond_1

    .line 17
    .line 18
    iget-object v2, v1, LK0/e;->i:LK0/m;

    .line 19
    .line 20
    :try_start_1
    iget-object v3, v2, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 21
    .line 22
    invoke-virtual {v3}, Ls0/m;->c()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 23
    .line 24
    .line 25
    :try_start_2
    invoke-static {v1}, LR0/d;->a(LK0/e;)Z

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    invoke-virtual {v3}, Ls0/m;->m()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 30
    .line 31
    .line 32
    :try_start_3
    invoke-virtual {v3}, Ls0/m;->j()V

    .line 33
    .line 34
    .line 35
    if-eqz v1, :cond_0

    .line 36
    .line 37
    iget-object v1, v2, LK0/m;->k:Landroid/content/Context;

    .line 38
    .line 39
    const-class v3, Landroidx/work/impl/background/systemalarm/RescheduleReceiver;

    .line 40
    .line 41
    const/4 v4, 0x1

    .line 42
    invoke-static {v1, v3, v4}, LR0/g;->a(Landroid/content/Context;Ljava/lang/Class;Z)V

    .line 43
    .line 44
    .line 45
    iget-object v1, v2, LK0/m;->l:LJ0/b;

    .line 46
    .line 47
    iget-object v3, v2, LK0/m;->m:Landroidx/work/impl/WorkDatabase;

    .line 48
    .line 49
    iget-object v2, v2, LK0/m;->o:Ljava/util/List;

    .line 50
    .line 51
    invoke-static {v1, v3, v2}, LK0/d;->a(LJ0/b;Landroidx/work/impl/WorkDatabase;Ljava/util/List;)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :catchall_0
    move-exception v1

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    :goto_0
    sget-object v1, LJ0/s;->c:LJ0/r;

    .line 58
    .line 59
    invoke-virtual {v0, v1}, Lm2/h;->e0(Lcom/bumptech/glide/e;)V

    .line 60
    .line 61
    .line 62
    return-void

    .line 63
    :catchall_1
    move-exception v1

    .line 64
    invoke-virtual {v3}, Ls0/m;->j()V

    .line 65
    .line 66
    .line 67
    throw v1

    .line 68
    :cond_1
    new-instance v3, Ljava/lang/IllegalStateException;

    .line 69
    .line 70
    new-instance v4, Ljava/lang/StringBuilder;

    .line 71
    .line 72
    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 76
    .line 77
    .line 78
    const-string v1, ")"

    .line 79
    .line 80
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    .line 82
    .line 83
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 84
    .line 85
    .line 86
    move-result-object v1

    .line 87
    invoke-direct {v3, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 88
    .line 89
    .line 90
    throw v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 91
    :goto_1
    new-instance v2, LJ0/p;

    .line 92
    .line 93
    invoke-direct {v2, v1}, LJ0/p;-><init>(Ljava/lang/Throwable;)V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v0, v2}, Lm2/h;->e0(Lcom/bumptech/glide/e;)V

    .line 97
    .line 98
    .line 99
    return-void
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method
