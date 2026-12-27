.class public final LQ0/b;
.super Ls0/d;
.source "SourceFile"


# instance fields
.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Ls0/m;I)V
    .locals 0

    .line 1
    iput p2, p0, LQ0/b;->d:I

    invoke-direct {p0, p1}, Ls0/p;-><init>(Ls0/m;)V

    return-void
.end method


# virtual methods
.method public final b()Ljava/lang/String;
    .locals 1

    .line 1
    iget v0, p0, LQ0/b;->d:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const-string v0, "INSERT OR REPLACE INTO `LeftPageWidget` (`widgetId`,`layoutId`,`order`,`size`,`type`) VALUES (nullif(?, 0),?,?,?,?)"

    .line 7
    .line 8
    return-object v0

    .line 9
    :pswitch_0
    const-string v0, "INSERT OR ABORT INTO `LeftPageWidget` (`widgetId`,`layoutId`,`order`,`size`,`type`) VALUES (nullif(?, 0),?,?,?,?)"

    .line 10
    .line 11
    return-object v0

    .line 12
    :pswitch_1
    const-string v0, "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)"

    .line 13
    .line 14
    return-object v0

    .line 15
    :pswitch_2
    const-string v0, "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"

    .line 16
    .line 17
    return-object v0

    .line 18
    :pswitch_3
    const-string v0, "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)"

    .line 19
    .line 20
    return-object v0

    .line 21
    :pswitch_4
    const-string v0, "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)"

    .line 22
    .line 23
    return-object v0

    .line 24
    :pswitch_5
    const-string v0, "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`system_id`) VALUES (?,?)"

    .line 25
    .line 26
    return-object v0

    .line 27
    :pswitch_6
    const-string v0, "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)"

    .line 28
    .line 29
    return-object v0

    .line 30
    :pswitch_7
    const-string v0, "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)"

    .line 31
    .line 32
    return-object v0

    .line 33
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final d(Lx0/j;Ljava/lang/Object;)V
    .locals 16

    .line 1
    move-object/from16 v1, p1

    .line 2
    .line 3
    move-object/from16 v2, p0

    .line 4
    .line 5
    iget v0, v2, LQ0/b;->d:I

    .line 6
    .line 7
    packed-switch v0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    move-object/from16 v0, p2

    .line 11
    .line 12
    check-cast v0, Lr3/a;

    .line 13
    .line 14
    iget v3, v0, Lr3/a;->a:I

    .line 15
    .line 16
    int-to-long v3, v3

    .line 17
    const/4 v5, 0x1

    .line 18
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 19
    .line 20
    .line 21
    iget v3, v0, Lr3/a;->b:I

    .line 22
    .line 23
    int-to-long v3, v3

    .line 24
    const/4 v5, 0x2

    .line 25
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 26
    .line 27
    .line 28
    iget v3, v0, Lr3/a;->c:I

    .line 29
    .line 30
    int-to-long v3, v3

    .line 31
    const/4 v5, 0x3

    .line 32
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 33
    .line 34
    .line 35
    iget v3, v0, Lr3/a;->d:I

    .line 36
    .line 37
    int-to-long v3, v3

    .line 38
    const/4 v5, 0x4

    .line 39
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 40
    .line 41
    .line 42
    iget v0, v0, Lr3/a;->e:I

    .line 43
    .line 44
    int-to-long v3, v0

    .line 45
    const/4 v0, 0x5

    .line 46
    invoke-interface {v1, v0, v3, v4}, Lw0/c;->o(IJ)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    :pswitch_0
    move-object/from16 v0, p2

    .line 51
    .line 52
    check-cast v0, Lr3/a;

    .line 53
    .line 54
    iget v3, v0, Lr3/a;->a:I

    .line 55
    .line 56
    int-to-long v3, v3

    .line 57
    const/4 v5, 0x1

    .line 58
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 59
    .line 60
    .line 61
    iget v3, v0, Lr3/a;->b:I

    .line 62
    .line 63
    int-to-long v3, v3

    .line 64
    const/4 v5, 0x2

    .line 65
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 66
    .line 67
    .line 68
    iget v3, v0, Lr3/a;->c:I

    .line 69
    .line 70
    int-to-long v3, v3

    .line 71
    const/4 v5, 0x3

    .line 72
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 73
    .line 74
    .line 75
    iget v3, v0, Lr3/a;->d:I

    .line 76
    .line 77
    int-to-long v3, v3

    .line 78
    const/4 v5, 0x4

    .line 79
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 80
    .line 81
    .line 82
    iget v0, v0, Lr3/a;->e:I

    .line 83
    .line 84
    int-to-long v3, v0

    .line 85
    const/4 v0, 0x5

    .line 86
    invoke-interface {v1, v0, v3, v4}, Lw0/c;->o(IJ)V

    .line 87
    .line 88
    .line 89
    return-void

    .line 90
    :pswitch_1
    move-object/from16 v0, p2

    .line 91
    .line 92
    check-cast v0, LQ0/k;

    .line 93
    .line 94
    iget-object v3, v0, LQ0/k;->a:Ljava/lang/String;

    .line 95
    .line 96
    const/4 v4, 0x1

    .line 97
    if-nez v3, :cond_0

    .line 98
    .line 99
    invoke-interface {v1, v4}, Lw0/c;->h(I)V

    .line 100
    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_0
    invoke-interface {v1, v4, v3}, Lw0/c;->f(ILjava/lang/String;)V

    .line 104
    .line 105
    .line 106
    :goto_0
    const/4 v3, 0x2

    .line 107
    iget-object v0, v0, LQ0/k;->b:Ljava/lang/String;

    .line 108
    .line 109
    if-nez v0, :cond_1

    .line 110
    .line 111
    invoke-interface {v1, v3}, Lw0/c;->h(I)V

    .line 112
    .line 113
    .line 114
    goto :goto_1

    .line 115
    :cond_1
    invoke-interface {v1, v3, v0}, Lw0/c;->f(ILjava/lang/String;)V

    .line 116
    .line 117
    .line 118
    :goto_1
    return-void

    .line 119
    :pswitch_2
    move-object/from16 v0, p2

    .line 120
    .line 121
    check-cast v0, LQ0/i;

    .line 122
    .line 123
    iget-object v3, v0, LQ0/i;->a:Ljava/lang/String;

    .line 124
    .line 125
    const/4 v4, 0x1

    .line 126
    if-nez v3, :cond_2

    .line 127
    .line 128
    invoke-interface {v1, v4}, Lw0/c;->h(I)V

    .line 129
    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_2
    invoke-interface {v1, v4, v3}, Lw0/c;->f(ILjava/lang/String;)V

    .line 133
    .line 134
    .line 135
    :goto_2
    iget v3, v0, LQ0/i;->b:I

    .line 136
    .line 137
    invoke-static {v3}, Lcom/bumptech/glide/d;->W(I)I

    .line 138
    .line 139
    .line 140
    move-result v3

    .line 141
    int-to-long v5, v3

    .line 142
    const/4 v3, 0x2

    .line 143
    invoke-interface {v1, v3, v5, v6}, Lw0/c;->o(IJ)V

    .line 144
    .line 145
    .line 146
    iget-object v5, v0, LQ0/i;->c:Ljava/lang/String;

    .line 147
    .line 148
    const/4 v6, 0x3

    .line 149
    if-nez v5, :cond_3

    .line 150
    .line 151
    invoke-interface {v1, v6}, Lw0/c;->h(I)V

    .line 152
    .line 153
    .line 154
    goto :goto_3

    .line 155
    :cond_3
    invoke-interface {v1, v6, v5}, Lw0/c;->f(ILjava/lang/String;)V

    .line 156
    .line 157
    .line 158
    :goto_3
    iget-object v5, v0, LQ0/i;->d:Ljava/lang/String;

    .line 159
    .line 160
    const/4 v7, 0x4

    .line 161
    if-nez v5, :cond_4

    .line 162
    .line 163
    invoke-interface {v1, v7}, Lw0/c;->h(I)V

    .line 164
    .line 165
    .line 166
    goto :goto_4

    .line 167
    :cond_4
    invoke-interface {v1, v7, v5}, Lw0/c;->f(ILjava/lang/String;)V

    .line 168
    .line 169
    .line 170
    :goto_4
    iget-object v5, v0, LQ0/i;->e:LJ0/g;

    .line 171
    .line 172
    invoke-static {v5}, LJ0/g;->c(LJ0/g;)[B

    .line 173
    .line 174
    .line 175
    move-result-object v5

    .line 176
    const/4 v8, 0x5

    .line 177
    if-nez v5, :cond_5

    .line 178
    .line 179
    invoke-interface {v1, v8}, Lw0/c;->h(I)V

    .line 180
    .line 181
    .line 182
    goto :goto_5

    .line 183
    :cond_5
    invoke-interface {v1, v8, v5}, Lw0/c;->q(I[B)V

    .line 184
    .line 185
    .line 186
    :goto_5
    iget-object v5, v0, LQ0/i;->f:LJ0/g;

    .line 187
    .line 188
    invoke-static {v5}, LJ0/g;->c(LJ0/g;)[B

    .line 189
    .line 190
    .line 191
    move-result-object v5

    .line 192
    const/4 v9, 0x6

    .line 193
    if-nez v5, :cond_6

    .line 194
    .line 195
    invoke-interface {v1, v9}, Lw0/c;->h(I)V

    .line 196
    .line 197
    .line 198
    goto :goto_6

    .line 199
    :cond_6
    invoke-interface {v1, v9, v5}, Lw0/c;->q(I[B)V

    .line 200
    .line 201
    .line 202
    :goto_6
    const/4 v5, 0x7

    .line 203
    iget-wide v10, v0, LQ0/i;->g:J

    .line 204
    .line 205
    invoke-interface {v1, v5, v10, v11}, Lw0/c;->o(IJ)V

    .line 206
    .line 207
    .line 208
    const/16 v5, 0x8

    .line 209
    .line 210
    iget-wide v10, v0, LQ0/i;->h:J

    .line 211
    .line 212
    invoke-interface {v1, v5, v10, v11}, Lw0/c;->o(IJ)V

    .line 213
    .line 214
    .line 215
    const/16 v5, 0x9

    .line 216
    .line 217
    iget-wide v10, v0, LQ0/i;->i:J

    .line 218
    .line 219
    invoke-interface {v1, v5, v10, v11}, Lw0/c;->o(IJ)V

    .line 220
    .line 221
    .line 222
    iget v5, v0, LQ0/i;->k:I

    .line 223
    .line 224
    int-to-long v10, v5

    .line 225
    const/16 v5, 0xa

    .line 226
    .line 227
    invoke-interface {v1, v5, v10, v11}, Lw0/c;->o(IJ)V

    .line 228
    .line 229
    .line 230
    iget v5, v0, LQ0/i;->l:I

    .line 231
    .line 232
    invoke-static {v5}, Lu/f;->a(I)I

    .line 233
    .line 234
    .line 235
    move-result v10

    .line 236
    const-string v12, " to int"

    .line 237
    .line 238
    const-string v13, "Could not convert "

    .line 239
    .line 240
    if-eqz v10, :cond_a

    .line 241
    .line 242
    if-ne v10, v4, :cond_7

    .line 243
    .line 244
    const/4 v5, 0x1

    .line 245
    goto :goto_8

    .line 246
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 247
    .line 248
    new-instance v1, Ljava/lang/StringBuilder;

    .line 249
    .line 250
    invoke-direct {v1, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 251
    .line 252
    .line 253
    const/4 v3, 0x1

    .line 254
    if-eq v5, v3, :cond_9

    .line 255
    .line 256
    const/4 v3, 0x2

    .line 257
    if-eq v5, v3, :cond_8

    .line 258
    .line 259
    const-string v3, "null"

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_8
    const-string v3, "LINEAR"

    .line 263
    .line 264
    goto :goto_7

    .line 265
    :cond_9
    const-string v3, "EXPONENTIAL"

    .line 266
    .line 267
    :goto_7
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 268
    .line 269
    .line 270
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    .line 272
    .line 273
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 278
    .line 279
    .line 280
    throw v0

    .line 281
    :cond_a
    const/4 v5, 0x0

    .line 282
    :goto_8
    const/16 v10, 0xb

    .line 283
    .line 284
    int-to-long v14, v5

    .line 285
    invoke-interface {v1, v10, v14, v15}, Lw0/c;->o(IJ)V

    .line 286
    .line 287
    .line 288
    const/16 v5, 0xc

    .line 289
    .line 290
    iget-wide v14, v0, LQ0/i;->m:J

    .line 291
    .line 292
    invoke-interface {v1, v5, v14, v15}, Lw0/c;->o(IJ)V

    .line 293
    .line 294
    .line 295
    const/16 v5, 0xd

    .line 296
    .line 297
    iget-wide v14, v0, LQ0/i;->n:J

    .line 298
    .line 299
    invoke-interface {v1, v5, v14, v15}, Lw0/c;->o(IJ)V

    .line 300
    .line 301
    .line 302
    const/16 v5, 0xe

    .line 303
    .line 304
    iget-wide v14, v0, LQ0/i;->o:J

    .line 305
    .line 306
    invoke-interface {v1, v5, v14, v15}, Lw0/c;->o(IJ)V

    .line 307
    .line 308
    .line 309
    const/16 v5, 0xf

    .line 310
    .line 311
    iget-wide v14, v0, LQ0/i;->p:J

    .line 312
    .line 313
    invoke-interface {v1, v5, v14, v15}, Lw0/c;->o(IJ)V

    .line 314
    .line 315
    .line 316
    iget-boolean v5, v0, LQ0/i;->q:Z

    .line 317
    .line 318
    const/16 v10, 0x10

    .line 319
    .line 320
    int-to-long v14, v5

    .line 321
    invoke-interface {v1, v10, v14, v15}, Lw0/c;->o(IJ)V

    .line 322
    .line 323
    .line 324
    iget v5, v0, LQ0/i;->r:I

    .line 325
    .line 326
    invoke-static {v5}, Lu/f;->a(I)I

    .line 327
    .line 328
    .line 329
    move-result v10

    .line 330
    if-eqz v10, :cond_e

    .line 331
    .line 332
    if-ne v10, v4, :cond_b

    .line 333
    .line 334
    const/4 v5, 0x1

    .line 335
    goto :goto_a

    .line 336
    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 337
    .line 338
    new-instance v1, Ljava/lang/StringBuilder;

    .line 339
    .line 340
    invoke-direct {v1, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 341
    .line 342
    .line 343
    const/4 v3, 0x1

    .line 344
    if-eq v5, v3, :cond_d

    .line 345
    .line 346
    const/4 v3, 0x2

    .line 347
    if-eq v5, v3, :cond_c

    .line 348
    .line 349
    const-string v3, "null"

    .line 350
    .line 351
    goto :goto_9

    .line 352
    :cond_c
    const-string v3, "DROP_WORK_REQUEST"

    .line 353
    .line 354
    goto :goto_9

    .line 355
    :cond_d
    const-string v3, "RUN_AS_NON_EXPEDITED_WORK_REQUEST"

    .line 356
    .line 357
    :goto_9
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 358
    .line 359
    .line 360
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 361
    .line 362
    .line 363
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 364
    .line 365
    .line 366
    move-result-object v1

    .line 367
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 368
    .line 369
    .line 370
    throw v0

    .line 371
    :cond_e
    const/4 v5, 0x0

    .line 372
    :goto_a
    const/16 v10, 0x11

    .line 373
    .line 374
    int-to-long v14, v5

    .line 375
    invoke-interface {v1, v10, v14, v15}, Lw0/c;->o(IJ)V

    .line 376
    .line 377
    .line 378
    iget-object v0, v0, LQ0/i;->j:LJ0/c;

    .line 379
    .line 380
    const/16 v15, 0x15

    .line 381
    .line 382
    const/16 v8, 0x14

    .line 383
    .line 384
    const/16 v11, 0x13

    .line 385
    .line 386
    const/16 v5, 0x12

    .line 387
    .line 388
    if-eqz v0, :cond_1a

    .line 389
    .line 390
    iget v10, v0, LJ0/c;->a:I

    .line 391
    .line 392
    invoke-static {v10}, Lu/f;->a(I)I

    .line 393
    .line 394
    .line 395
    move-result v14

    .line 396
    if-eqz v14, :cond_13

    .line 397
    .line 398
    if-eq v14, v4, :cond_14

    .line 399
    .line 400
    if-eq v14, v3, :cond_12

    .line 401
    .line 402
    if-eq v14, v6, :cond_11

    .line 403
    .line 404
    if-eq v14, v7, :cond_10

    .line 405
    .line 406
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 407
    .line 408
    const/16 v4, 0x1e

    .line 409
    .line 410
    if-lt v3, v4, :cond_f

    .line 411
    .line 412
    if-ne v10, v9, :cond_f

    .line 413
    .line 414
    const/4 v4, 0x5

    .line 415
    goto :goto_c

    .line 416
    :cond_f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 417
    .line 418
    new-instance v1, Ljava/lang/StringBuilder;

    .line 419
    .line 420
    invoke-direct {v1, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 421
    .line 422
    .line 423
    packed-switch v10, :pswitch_data_1

    .line 424
    .line 425
    .line 426
    const-string v3, "null"

    .line 427
    .line 428
    goto :goto_b

    .line 429
    :pswitch_3
    const-string v3, "TEMPORARILY_UNMETERED"

    .line 430
    .line 431
    goto :goto_b

    .line 432
    :pswitch_4
    const-string v3, "METERED"

    .line 433
    .line 434
    goto :goto_b

    .line 435
    :pswitch_5
    const-string v3, "NOT_ROAMING"

    .line 436
    .line 437
    goto :goto_b

    .line 438
    :pswitch_6
    const-string v3, "UNMETERED"

    .line 439
    .line 440
    goto :goto_b

    .line 441
    :pswitch_7
    const-string v3, "CONNECTED"

    .line 442
    .line 443
    goto :goto_b

    .line 444
    :pswitch_8
    const-string v3, "NOT_REQUIRED"

    .line 445
    .line 446
    :goto_b
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 447
    .line 448
    .line 449
    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 450
    .line 451
    .line 452
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 457
    .line 458
    .line 459
    throw v0

    .line 460
    :cond_10
    const/4 v4, 0x4

    .line 461
    goto :goto_c

    .line 462
    :cond_11
    const/4 v4, 0x3

    .line 463
    goto :goto_c

    .line 464
    :cond_12
    const/4 v4, 0x2

    .line 465
    goto :goto_c

    .line 466
    :cond_13
    const/4 v4, 0x0

    .line 467
    :cond_14
    :goto_c
    int-to-long v3, v4

    .line 468
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 469
    .line 470
    .line 471
    iget-boolean v3, v0, LJ0/c;->b:Z

    .line 472
    .line 473
    int-to-long v3, v3

    .line 474
    invoke-interface {v1, v11, v3, v4}, Lw0/c;->o(IJ)V

    .line 475
    .line 476
    .line 477
    iget-boolean v3, v0, LJ0/c;->c:Z

    .line 478
    .line 479
    int-to-long v3, v3

    .line 480
    invoke-interface {v1, v8, v3, v4}, Lw0/c;->o(IJ)V

    .line 481
    .line 482
    .line 483
    iget-boolean v3, v0, LJ0/c;->d:Z

    .line 484
    .line 485
    int-to-long v3, v3

    .line 486
    invoke-interface {v1, v15, v3, v4}, Lw0/c;->o(IJ)V

    .line 487
    .line 488
    .line 489
    iget-boolean v3, v0, LJ0/c;->e:Z

    .line 490
    .line 491
    int-to-long v3, v3

    .line 492
    const/16 v5, 0x16

    .line 493
    .line 494
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 495
    .line 496
    .line 497
    iget-wide v3, v0, LJ0/c;->f:J

    .line 498
    .line 499
    const/16 v5, 0x17

    .line 500
    .line 501
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 502
    .line 503
    .line 504
    iget-wide v3, v0, LJ0/c;->g:J

    .line 505
    .line 506
    const/16 v5, 0x18

    .line 507
    .line 508
    invoke-interface {v1, v5, v3, v4}, Lw0/c;->o(IJ)V

    .line 509
    .line 510
    .line 511
    iget-object v0, v0, LJ0/c;->h:LJ0/e;

    .line 512
    .line 513
    iget-object v3, v0, LJ0/e;->a:Ljava/util/HashSet;

    .line 514
    .line 515
    invoke-virtual {v3}, Ljava/util/HashSet;->size()I

    .line 516
    .line 517
    .line 518
    move-result v3

    .line 519
    const/4 v4, 0x0

    .line 520
    if-nez v3, :cond_15

    .line 521
    .line 522
    goto :goto_12

    .line 523
    :cond_15
    new-instance v3, Ljava/io/ByteArrayOutputStream;

    .line 524
    .line 525
    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 526
    .line 527
    .line 528
    :try_start_0
    new-instance v5, Ljava/io/ObjectOutputStream;

    .line 529
    .line 530
    invoke-direct {v5, v3}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 531
    .line 532
    .line 533
    iget-object v0, v0, LJ0/e;->a:Ljava/util/HashSet;

    .line 534
    .line 535
    :try_start_1
    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    .line 536
    .line 537
    .line 538
    move-result v4

    .line 539
    invoke-virtual {v5, v4}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 543
    .line 544
    .line 545
    move-result-object v0

    .line 546
    :goto_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 547
    .line 548
    .line 549
    move-result v4

    .line 550
    if-eqz v4, :cond_16

    .line 551
    .line 552
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 553
    .line 554
    .line 555
    move-result-object v4

    .line 556
    check-cast v4, LJ0/d;

    .line 557
    .line 558
    iget-object v6, v4, LJ0/d;->a:Landroid/net/Uri;

    .line 559
    .line 560
    invoke-virtual {v6}, Landroid/net/Uri;->toString()Ljava/lang/String;

    .line 561
    .line 562
    .line 563
    move-result-object v6

    .line 564
    invoke-virtual {v5, v6}, Ljava/io/ObjectOutputStream;->writeUTF(Ljava/lang/String;)V

    .line 565
    .line 566
    .line 567
    iget-boolean v4, v4, LJ0/d;->b:Z

    .line 568
    .line 569
    invoke-virtual {v5, v4}, Ljava/io/ObjectOutputStream;->writeBoolean(Z)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 570
    .line 571
    .line 572
    goto :goto_d

    .line 573
    :catchall_0
    move-exception v0

    .line 574
    move-object v1, v0

    .line 575
    move-object v4, v5

    .line 576
    goto :goto_13

    .line 577
    :catch_0
    move-exception v0

    .line 578
    move-object v4, v5

    .line 579
    goto :goto_f

    .line 580
    :cond_16
    :try_start_2
    invoke-virtual {v5}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1

    .line 581
    .line 582
    .line 583
    goto :goto_e

    .line 584
    :catch_1
    move-exception v0

    .line 585
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 586
    .line 587
    .line 588
    :goto_e
    :try_start_3
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2

    .line 589
    .line 590
    .line 591
    goto :goto_11

    .line 592
    :catch_2
    move-exception v0

    .line 593
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 594
    .line 595
    .line 596
    goto :goto_11

    .line 597
    :catchall_1
    move-exception v0

    .line 598
    move-object v1, v0

    .line 599
    goto :goto_13

    .line 600
    :catch_3
    move-exception v0

    .line 601
    :goto_f
    :try_start_4
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 602
    .line 603
    .line 604
    if-eqz v4, :cond_17

    .line 605
    .line 606
    :try_start_5
    invoke-virtual {v4}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    .line 607
    .line 608
    .line 609
    goto :goto_10

    .line 610
    :catch_4
    move-exception v0

    .line 611
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 612
    .line 613
    .line 614
    :cond_17
    :goto_10
    :try_start_6
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_2

    .line 615
    .line 616
    .line 617
    :goto_11
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    .line 618
    .line 619
    .line 620
    move-result-object v4

    .line 621
    :goto_12
    if-nez v4, :cond_18

    .line 622
    .line 623
    const/16 v3, 0x19

    .line 624
    .line 625
    invoke-interface {v1, v3}, Lw0/c;->h(I)V

    .line 626
    .line 627
    .line 628
    goto :goto_16

    .line 629
    :cond_18
    const/16 v3, 0x19

    .line 630
    .line 631
    invoke-interface {v1, v3, v4}, Lw0/c;->q(I[B)V

    .line 632
    .line 633
    .line 634
    goto :goto_16

    .line 635
    :goto_13
    if-eqz v4, :cond_19

    .line 636
    .line 637
    :try_start_7
    invoke-virtual {v4}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_5

    .line 638
    .line 639
    .line 640
    goto :goto_14

    .line 641
    :catch_5
    move-exception v0

    .line 642
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 643
    .line 644
    .line 645
    :cond_19
    :goto_14
    :try_start_8
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_6

    .line 646
    .line 647
    .line 648
    goto :goto_15

    .line 649
    :catch_6
    move-exception v0

    .line 650
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 651
    .line 652
    .line 653
    :goto_15
    throw v1

    .line 654
    :cond_1a
    invoke-interface {v1, v5}, Lw0/c;->h(I)V

    .line 655
    .line 656
    .line 657
    invoke-interface {v1, v11}, Lw0/c;->h(I)V

    .line 658
    .line 659
    .line 660
    invoke-interface {v1, v8}, Lw0/c;->h(I)V

    .line 661
    .line 662
    .line 663
    invoke-interface {v1, v15}, Lw0/c;->h(I)V

    .line 664
    .line 665
    .line 666
    const/16 v5, 0x16

    .line 667
    .line 668
    invoke-interface {v1, v5}, Lw0/c;->h(I)V

    .line 669
    .line 670
    .line 671
    const/16 v5, 0x17

    .line 672
    .line 673
    invoke-interface {v1, v5}, Lw0/c;->h(I)V

    .line 674
    .line 675
    .line 676
    const/16 v5, 0x18

    .line 677
    .line 678
    invoke-interface {v1, v5}, Lw0/c;->h(I)V

    .line 679
    .line 680
    .line 681
    const/16 v3, 0x19

    .line 682
    .line 683
    invoke-interface {v1, v3}, Lw0/c;->h(I)V

    .line 684
    .line 685
    .line 686
    :goto_16
    return-void

    .line 687
    :pswitch_9
    move-object/from16 v0, p2

    .line 688
    .line 689
    check-cast v0, LQ0/g;

    .line 690
    .line 691
    iget-object v3, v0, LQ0/g;->a:Ljava/lang/String;

    .line 692
    .line 693
    const/4 v4, 0x1

    .line 694
    if-nez v3, :cond_1b

    .line 695
    .line 696
    invoke-interface {v1, v4}, Lw0/c;->h(I)V

    .line 697
    .line 698
    .line 699
    goto :goto_17

    .line 700
    :cond_1b
    invoke-interface {v1, v4, v3}, Lw0/c;->f(ILjava/lang/String;)V

    .line 701
    .line 702
    .line 703
    :goto_17
    iget-object v0, v0, LQ0/g;->b:LJ0/g;

    .line 704
    .line 705
    invoke-static {v0}, LJ0/g;->c(LJ0/g;)[B

    .line 706
    .line 707
    .line 708
    move-result-object v0

    .line 709
    const/4 v3, 0x2

    .line 710
    if-nez v0, :cond_1c

    .line 711
    .line 712
    invoke-interface {v1, v3}, Lw0/c;->h(I)V

    .line 713
    .line 714
    .line 715
    goto :goto_18

    .line 716
    :cond_1c
    invoke-interface {v1, v3, v0}, Lw0/c;->q(I[B)V

    .line 717
    .line 718
    .line 719
    :goto_18
    return-void

    .line 720
    :pswitch_a
    move-object/from16 v0, p2

    .line 721
    .line 722
    check-cast v0, LQ0/f;

    .line 723
    .line 724
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 725
    .line 726
    .line 727
    const/4 v3, 0x1

    .line 728
    invoke-interface {v1, v3}, Lw0/c;->h(I)V

    .line 729
    .line 730
    .line 731
    const/4 v3, 0x2

    .line 732
    iget-object v0, v0, LQ0/f;->a:Ljava/lang/String;

    .line 733
    .line 734
    if-nez v0, :cond_1d

    .line 735
    .line 736
    invoke-interface {v1, v3}, Lw0/c;->h(I)V

    .line 737
    .line 738
    .line 739
    goto :goto_19

    .line 740
    :cond_1d
    invoke-interface {v1, v3, v0}, Lw0/c;->f(ILjava/lang/String;)V

    .line 741
    .line 742
    .line 743
    :goto_19
    return-void

    .line 744
    :pswitch_b
    move-object/from16 v0, p2

    .line 745
    .line 746
    check-cast v0, LQ0/d;

    .line 747
    .line 748
    iget-object v3, v0, LQ0/d;->a:Ljava/lang/String;

    .line 749
    .line 750
    const/4 v4, 0x1

    .line 751
    if-nez v3, :cond_1e

    .line 752
    .line 753
    invoke-interface {v1, v4}, Lw0/c;->h(I)V

    .line 754
    .line 755
    .line 756
    goto :goto_1a

    .line 757
    :cond_1e
    invoke-interface {v1, v4, v3}, Lw0/c;->f(ILjava/lang/String;)V

    .line 758
    .line 759
    .line 760
    :goto_1a
    iget v0, v0, LQ0/d;->b:I

    .line 761
    .line 762
    int-to-long v3, v0

    .line 763
    const/4 v0, 0x2

    .line 764
    invoke-interface {v1, v0, v3, v4}, Lw0/c;->o(IJ)V

    .line 765
    .line 766
    .line 767
    return-void

    .line 768
    :pswitch_c
    move-object/from16 v0, p2

    .line 769
    .line 770
    check-cast v0, LQ0/c;

    .line 771
    .line 772
    iget-object v3, v0, LQ0/c;->a:Ljava/lang/String;

    .line 773
    .line 774
    const/4 v4, 0x1

    .line 775
    if-nez v3, :cond_1f

    .line 776
    .line 777
    invoke-interface {v1, v4}, Lw0/c;->h(I)V

    .line 778
    .line 779
    .line 780
    goto :goto_1b

    .line 781
    :cond_1f
    invoke-interface {v1, v4, v3}, Lw0/c;->f(ILjava/lang/String;)V

    .line 782
    .line 783
    .line 784
    :goto_1b
    iget-object v0, v0, LQ0/c;->b:Ljava/lang/Long;

    .line 785
    .line 786
    const/4 v3, 0x2

    .line 787
    if-nez v0, :cond_20

    .line 788
    .line 789
    invoke-interface {v1, v3}, Lw0/c;->h(I)V

    .line 790
    .line 791
    .line 792
    goto :goto_1c

    .line 793
    :cond_20
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 794
    .line 795
    .line 796
    move-result-wide v4

    .line 797
    invoke-interface {v1, v3, v4, v5}, Lw0/c;->o(IJ)V

    .line 798
    .line 799
    .line 800
    :goto_1c
    return-void

    .line 801
    :pswitch_d
    move-object/from16 v0, p2

    .line 802
    .line 803
    check-cast v0, LQ0/a;

    .line 804
    .line 805
    iget-object v3, v0, LQ0/a;->a:Ljava/lang/String;

    .line 806
    .line 807
    const/4 v4, 0x1

    .line 808
    if-nez v3, :cond_21

    .line 809
    .line 810
    invoke-interface {v1, v4}, Lw0/c;->h(I)V

    .line 811
    .line 812
    .line 813
    goto :goto_1d

    .line 814
    :cond_21
    invoke-interface {v1, v4, v3}, Lw0/c;->f(ILjava/lang/String;)V

    .line 815
    .line 816
    .line 817
    :goto_1d
    const/4 v3, 0x2

    .line 818
    iget-object v0, v0, LQ0/a;->b:Ljava/lang/String;

    .line 819
    .line 820
    if-nez v0, :cond_22

    .line 821
    .line 822
    invoke-interface {v1, v3}, Lw0/c;->h(I)V

    .line 823
    .line 824
    .line 825
    goto :goto_1e

    .line 826
    :cond_22
    invoke-interface {v1, v3, v0}, Lw0/c;->f(ILjava/lang/String;)V

    .line 827
    .line 828
    .line 829
    :goto_1e
    return-void

    .line 830
    nop

    .line 831
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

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
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
    .end packed-switch
.end method
