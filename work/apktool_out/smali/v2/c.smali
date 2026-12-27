.class public final Lv2/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lv2/b;

.field public final b:Lv2/b;

.field public final c:F

.field public final d:F

.field public final e:F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 17

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lv2/b;

    .line 7
    .line 8
    invoke-direct {v0}, Lv2/b;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object v0, v1, Lv2/c;->b:Lv2/b;

    .line 12
    .line 13
    new-instance v0, Lv2/b;

    .line 14
    .line 15
    invoke-direct {v0}, Lv2/b;-><init>()V

    .line 16
    .line 17
    .line 18
    iget v2, v0, Lv2/b;->k:I

    .line 19
    .line 20
    const/4 v8, 0x2

    .line 21
    const/4 v9, 0x1

    .line 22
    const/4 v10, 0x0

    .line 23
    if-eqz v2, :cond_4

    .line 24
    .line 25
    const-string v3, "badge"

    .line 26
    .line 27
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 28
    .line 29
    .line 30
    move-result-object v4

    .line 31
    invoke-virtual {v4, v2}, Landroid/content/res/Resources;->getXml(I)Landroid/content/res/XmlResourceParser;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    :cond_0
    invoke-interface {v4}, Lorg/xmlpull/v1/XmlPullParser;->next()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    if-eq v5, v8, :cond_1

    .line 40
    .line 41
    if-ne v5, v9, :cond_0

    .line 42
    .line 43
    :cond_1
    if-ne v5, v8, :cond_3

    .line 44
    .line 45
    invoke-interface {v4}, Lorg/xmlpull/v1/XmlPullParser;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-static {v5, v3}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    if-eqz v5, :cond_2

    .line 54
    .line 55
    invoke-static {v4}, Landroid/util/Xml;->asAttributeSet(Lorg/xmlpull/v1/XmlPullParser;)Landroid/util/AttributeSet;

    .line 56
    .line 57
    .line 58
    move-result-object v2
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 59
    invoke-interface {v2}, Landroid/util/AttributeSet;->getStyleAttribute()I

    .line 60
    .line 61
    .line 62
    move-result v3

    .line 63
    move/from16 v16, v3

    .line 64
    .line 65
    move-object v3, v2

    .line 66
    move/from16 v2, v16

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :catch_0
    move-exception v0

    .line 70
    goto :goto_0

    .line 71
    :catch_1
    move-exception v0

    .line 72
    goto :goto_0

    .line 73
    :cond_2
    :try_start_1
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 74
    .line 75
    new-instance v4, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    const-string v5, "Must have a <"

    .line 81
    .line 82
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 86
    .line 87
    .line 88
    const-string v3, "> start tag"

    .line 89
    .line 90
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    .line 92
    .line 93
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-direct {v0, v3}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 98
    .line 99
    .line 100
    throw v0

    .line 101
    :cond_3
    new-instance v0, Lorg/xmlpull/v1/XmlPullParserException;

    .line 102
    .line 103
    const-string v3, "No start tag found"

    .line 104
    .line 105
    invoke-direct {v0, v3}, Lorg/xmlpull/v1/XmlPullParserException;-><init>(Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    throw v0
    :try_end_1
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    .line 109
    :goto_0
    new-instance v3, Landroid/content/res/Resources$NotFoundException;

    .line 110
    .line 111
    new-instance v4, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    const-string v5, "Can\'t load badge resource ID #0x"

    .line 114
    .line 115
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    .line 124
    .line 125
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    .line 127
    .line 128
    move-result-object v2

    .line 129
    invoke-direct {v3, v2}, Landroid/content/res/Resources$NotFoundException;-><init>(Ljava/lang/String;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 133
    .line 134
    .line 135
    throw v3

    .line 136
    :cond_4
    const/4 v2, 0x0

    .line 137
    move-object v3, v2

    .line 138
    const/4 v2, 0x0

    .line 139
    :goto_1
    if-nez v2, :cond_5

    .line 140
    .line 141
    const v2, 0x7f1303f9

    .line 142
    .line 143
    .line 144
    const v6, 0x7f1303f9

    .line 145
    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_5
    move v6, v2

    .line 149
    :goto_2
    sget-object v4, Ls2/a;->a:[I

    .line 150
    .line 151
    new-array v7, v10, [I

    .line 152
    .line 153
    const v5, 0x7f04005b

    .line 154
    .line 155
    .line 156
    move-object/from16 v2, p1

    .line 157
    .line 158
    invoke-static/range {v2 .. v7}, LI2/C;->g(Landroid/content/Context;Landroid/util/AttributeSet;[III[I)Landroid/content/res/TypedArray;

    .line 159
    .line 160
    .line 161
    move-result-object v3

    .line 162
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 163
    .line 164
    .line 165
    move-result-object v4

    .line 166
    const v5, 0x7f07021d

    .line 167
    .line 168
    .line 169
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 170
    .line 171
    .line 172
    move-result v5

    .line 173
    invoke-virtual {v3, v8, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    int-to-float v5, v5

    .line 178
    iput v5, v1, Lv2/c;->c:F

    .line 179
    .line 180
    const v5, 0x7f07021c

    .line 181
    .line 182
    .line 183
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    const/4 v6, 0x4

    .line 188
    invoke-virtual {v3, v6, v5}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 189
    .line 190
    .line 191
    move-result v5

    .line 192
    int-to-float v5, v5

    .line 193
    iput v5, v1, Lv2/c;->e:F

    .line 194
    .line 195
    const v5, 0x7f070222

    .line 196
    .line 197
    .line 198
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 199
    .line 200
    .line 201
    move-result v4

    .line 202
    const/4 v5, 0x5

    .line 203
    invoke-virtual {v3, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 204
    .line 205
    .line 206
    move-result v4

    .line 207
    int-to-float v4, v4

    .line 208
    iput v4, v1, Lv2/c;->d:F

    .line 209
    .line 210
    iget-object v4, v1, Lv2/c;->b:Lv2/b;

    .line 211
    .line 212
    iget v7, v0, Lv2/b;->n:I

    .line 213
    .line 214
    const/4 v11, -0x2

    .line 215
    if-ne v7, v11, :cond_6

    .line 216
    .line 217
    const/16 v7, 0xff

    .line 218
    .line 219
    :cond_6
    iput v7, v4, Lv2/b;->n:I

    .line 220
    .line 221
    iget-object v7, v0, Lv2/b;->r:Ljava/lang/CharSequence;

    .line 222
    .line 223
    if-nez v7, :cond_7

    .line 224
    .line 225
    const v7, 0x7f120137

    .line 226
    .line 227
    .line 228
    invoke-virtual {v2, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 229
    .line 230
    .line 231
    move-result-object v7

    .line 232
    :cond_7
    iput-object v7, v4, Lv2/b;->r:Ljava/lang/CharSequence;

    .line 233
    .line 234
    iget-object v4, v1, Lv2/c;->b:Lv2/b;

    .line 235
    .line 236
    iget v7, v0, Lv2/b;->s:I

    .line 237
    .line 238
    if-nez v7, :cond_8

    .line 239
    .line 240
    const/high16 v7, 0x7f100000

    .line 241
    .line 242
    :cond_8
    iput v7, v4, Lv2/b;->s:I

    .line 243
    .line 244
    iget v7, v0, Lv2/b;->t:I

    .line 245
    .line 246
    if-nez v7, :cond_9

    .line 247
    .line 248
    const v7, 0x7f120139

    .line 249
    .line 250
    .line 251
    :cond_9
    iput v7, v4, Lv2/b;->t:I

    .line 252
    .line 253
    iget-object v7, v0, Lv2/b;->v:Ljava/lang/Boolean;

    .line 254
    .line 255
    if-eqz v7, :cond_b

    .line 256
    .line 257
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 258
    .line 259
    .line 260
    move-result v7

    .line 261
    if-eqz v7, :cond_a

    .line 262
    .line 263
    goto :goto_3

    .line 264
    :cond_a
    const/4 v7, 0x0

    .line 265
    goto :goto_4

    .line 266
    :cond_b
    :goto_3
    const/4 v7, 0x1

    .line 267
    :goto_4
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 268
    .line 269
    .line 270
    move-result-object v7

    .line 271
    iput-object v7, v4, Lv2/b;->v:Ljava/lang/Boolean;

    .line 272
    .line 273
    iget-object v4, v1, Lv2/c;->b:Lv2/b;

    .line 274
    .line 275
    iget v7, v0, Lv2/b;->p:I

    .line 276
    .line 277
    const/16 v12, 0x8

    .line 278
    .line 279
    if-ne v7, v11, :cond_c

    .line 280
    .line 281
    invoke-virtual {v3, v12, v6}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 282
    .line 283
    .line 284
    move-result v7

    .line 285
    :cond_c
    iput v7, v4, Lv2/b;->p:I

    .line 286
    .line 287
    iget v4, v0, Lv2/b;->o:I

    .line 288
    .line 289
    const/16 v7, 0x9

    .line 290
    .line 291
    if-eq v4, v11, :cond_d

    .line 292
    .line 293
    iget-object v11, v1, Lv2/c;->b:Lv2/b;

    .line 294
    .line 295
    iput v4, v11, Lv2/b;->o:I

    .line 296
    .line 297
    goto :goto_5

    .line 298
    :cond_d
    invoke-virtual {v3, v7}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 299
    .line 300
    .line 301
    move-result v4

    .line 302
    if-eqz v4, :cond_e

    .line 303
    .line 304
    iget-object v4, v1, Lv2/c;->b:Lv2/b;

    .line 305
    .line 306
    invoke-virtual {v3, v7, v10}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 307
    .line 308
    .line 309
    move-result v11

    .line 310
    iput v11, v4, Lv2/b;->o:I

    .line 311
    .line 312
    goto :goto_5

    .line 313
    :cond_e
    iget-object v4, v1, Lv2/c;->b:Lv2/b;

    .line 314
    .line 315
    const/4 v11, -0x1

    .line 316
    iput v11, v4, Lv2/b;->o:I

    .line 317
    .line 318
    :goto_5
    iget-object v4, v1, Lv2/c;->b:Lv2/b;

    .line 319
    .line 320
    iget-object v11, v0, Lv2/b;->l:Ljava/lang/Integer;

    .line 321
    .line 322
    if-nez v11, :cond_f

    .line 323
    .line 324
    invoke-static {v2, v3, v10}, Le5/b;->v(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 325
    .line 326
    .line 327
    move-result-object v11

    .line 328
    invoke-virtual {v11}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 329
    .line 330
    .line 331
    move-result v11

    .line 332
    goto :goto_6

    .line 333
    :cond_f
    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    .line 334
    .line 335
    .line 336
    move-result v11

    .line 337
    :goto_6
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 338
    .line 339
    .line 340
    move-result-object v11

    .line 341
    iput-object v11, v4, Lv2/b;->l:Ljava/lang/Integer;

    .line 342
    .line 343
    iget-object v4, v0, Lv2/b;->m:Ljava/lang/Integer;

    .line 344
    .line 345
    const/4 v11, 0x7

    .line 346
    const/4 v13, 0x6

    .line 347
    if-eqz v4, :cond_10

    .line 348
    .line 349
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 350
    .line 351
    iput-object v4, v2, Lv2/b;->m:Ljava/lang/Integer;

    .line 352
    .line 353
    goto/16 :goto_8

    .line 354
    .line 355
    :cond_10
    const/4 v4, 0x3

    .line 356
    invoke-virtual {v3, v4}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 357
    .line 358
    .line 359
    move-result v15

    .line 360
    if-eqz v15, :cond_11

    .line 361
    .line 362
    iget-object v5, v1, Lv2/c;->b:Lv2/b;

    .line 363
    .line 364
    invoke-static {v2, v3, v4}, Le5/b;->v(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {v2}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 369
    .line 370
    .line 371
    move-result v2

    .line 372
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 373
    .line 374
    .line 375
    move-result-object v2

    .line 376
    iput-object v2, v5, Lv2/b;->m:Ljava/lang/Integer;

    .line 377
    .line 378
    goto :goto_8

    .line 379
    :cond_11
    sget-object v15, Ls2/a;->F:[I

    .line 380
    .line 381
    const v14, 0x7f13021e

    .line 382
    .line 383
    .line 384
    invoke-virtual {v2, v14, v15}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 385
    .line 386
    .line 387
    move-result-object v15

    .line 388
    const/4 v14, 0x0

    .line 389
    invoke-virtual {v15, v10, v14}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 390
    .line 391
    .line 392
    invoke-static {v2, v15, v4}, Le5/b;->v(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 393
    .line 394
    .line 395
    move-result-object v4

    .line 396
    invoke-static {v2, v15, v6}, Le5/b;->v(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 397
    .line 398
    .line 399
    invoke-static {v2, v15, v5}, Le5/b;->v(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 400
    .line 401
    .line 402
    invoke-virtual {v15, v8, v10}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 403
    .line 404
    .line 405
    invoke-virtual {v15, v9, v9}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 406
    .line 407
    .line 408
    const/16 v5, 0xc

    .line 409
    .line 410
    invoke-virtual {v15, v5}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 411
    .line 412
    .line 413
    move-result v6

    .line 414
    if-eqz v6, :cond_12

    .line 415
    .line 416
    goto :goto_7

    .line 417
    :cond_12
    const/16 v5, 0xa

    .line 418
    .line 419
    :goto_7
    invoke-virtual {v15, v5, v10}, Landroid/content/res/TypedArray;->getResourceId(II)I

    .line 420
    .line 421
    .line 422
    invoke-virtual {v15, v5}, Landroid/content/res/TypedArray;->getString(I)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    const/16 v5, 0xe

    .line 426
    .line 427
    invoke-virtual {v15, v5, v10}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 428
    .line 429
    .line 430
    invoke-static {v2, v15, v13}, Le5/b;->v(Landroid/content/Context;Landroid/content/res/TypedArray;I)Landroid/content/res/ColorStateList;

    .line 431
    .line 432
    .line 433
    invoke-virtual {v15, v11, v14}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 434
    .line 435
    .line 436
    invoke-virtual {v15, v12, v14}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 437
    .line 438
    .line 439
    invoke-virtual {v15, v7, v14}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 440
    .line 441
    .line 442
    invoke-virtual {v15}, Landroid/content/res/TypedArray;->recycle()V

    .line 443
    .line 444
    .line 445
    sget-object v5, Ls2/a;->u:[I

    .line 446
    .line 447
    const v6, 0x7f13021e

    .line 448
    .line 449
    .line 450
    invoke-virtual {v2, v6, v5}, Landroid/content/Context;->obtainStyledAttributes(I[I)Landroid/content/res/TypedArray;

    .line 451
    .line 452
    .line 453
    move-result-object v2

    .line 454
    invoke-virtual {v2, v10}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 455
    .line 456
    .line 457
    invoke-virtual {v2, v10, v14}, Landroid/content/res/TypedArray;->getFloat(IF)F

    .line 458
    .line 459
    .line 460
    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    .line 461
    .line 462
    .line 463
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 464
    .line 465
    invoke-virtual {v4}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    .line 466
    .line 467
    .line 468
    move-result v4

    .line 469
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 470
    .line 471
    .line 472
    move-result-object v4

    .line 473
    iput-object v4, v2, Lv2/b;->m:Ljava/lang/Integer;

    .line 474
    .line 475
    :goto_8
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 476
    .line 477
    iget-object v4, v0, Lv2/b;->u:Ljava/lang/Integer;

    .line 478
    .line 479
    if-nez v4, :cond_13

    .line 480
    .line 481
    const v4, 0x800035

    .line 482
    .line 483
    .line 484
    invoke-virtual {v3, v9, v4}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 485
    .line 486
    .line 487
    move-result v4

    .line 488
    goto :goto_9

    .line 489
    :cond_13
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 490
    .line 491
    .line 492
    move-result v4

    .line 493
    :goto_9
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 494
    .line 495
    .line 496
    move-result-object v4

    .line 497
    iput-object v4, v2, Lv2/b;->u:Ljava/lang/Integer;

    .line 498
    .line 499
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 500
    .line 501
    iget-object v4, v0, Lv2/b;->w:Ljava/lang/Integer;

    .line 502
    .line 503
    if-nez v4, :cond_14

    .line 504
    .line 505
    invoke-virtual {v3, v13, v10}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 506
    .line 507
    .line 508
    move-result v4

    .line 509
    goto :goto_a

    .line 510
    :cond_14
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 511
    .line 512
    .line 513
    move-result v4

    .line 514
    :goto_a
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 515
    .line 516
    .line 517
    move-result-object v4

    .line 518
    iput-object v4, v2, Lv2/b;->w:Ljava/lang/Integer;

    .line 519
    .line 520
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 521
    .line 522
    iget-object v4, v0, Lv2/b;->w:Ljava/lang/Integer;

    .line 523
    .line 524
    if-nez v4, :cond_15

    .line 525
    .line 526
    const/16 v4, 0xa

    .line 527
    .line 528
    invoke-virtual {v3, v4, v10}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 529
    .line 530
    .line 531
    move-result v4

    .line 532
    goto :goto_b

    .line 533
    :cond_15
    iget-object v4, v0, Lv2/b;->x:Ljava/lang/Integer;

    .line 534
    .line 535
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 536
    .line 537
    .line 538
    move-result v4

    .line 539
    :goto_b
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 540
    .line 541
    .line 542
    move-result-object v4

    .line 543
    iput-object v4, v2, Lv2/b;->x:Ljava/lang/Integer;

    .line 544
    .line 545
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 546
    .line 547
    iget-object v4, v0, Lv2/b;->y:Ljava/lang/Integer;

    .line 548
    .line 549
    if-nez v4, :cond_16

    .line 550
    .line 551
    iget-object v4, v2, Lv2/b;->w:Ljava/lang/Integer;

    .line 552
    .line 553
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 554
    .line 555
    .line 556
    move-result v4

    .line 557
    invoke-virtual {v3, v11, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 558
    .line 559
    .line 560
    move-result v4

    .line 561
    goto :goto_c

    .line 562
    :cond_16
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 563
    .line 564
    .line 565
    move-result v4

    .line 566
    :goto_c
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 567
    .line 568
    .line 569
    move-result-object v4

    .line 570
    iput-object v4, v2, Lv2/b;->y:Ljava/lang/Integer;

    .line 571
    .line 572
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 573
    .line 574
    iget-object v4, v0, Lv2/b;->z:Ljava/lang/Integer;

    .line 575
    .line 576
    if-nez v4, :cond_17

    .line 577
    .line 578
    iget-object v4, v2, Lv2/b;->x:Ljava/lang/Integer;

    .line 579
    .line 580
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 581
    .line 582
    .line 583
    move-result v4

    .line 584
    const/16 v5, 0xb

    .line 585
    .line 586
    invoke-virtual {v3, v5, v4}, Landroid/content/res/TypedArray;->getDimensionPixelOffset(II)I

    .line 587
    .line 588
    .line 589
    move-result v4

    .line 590
    goto :goto_d

    .line 591
    :cond_17
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 592
    .line 593
    .line 594
    move-result v4

    .line 595
    :goto_d
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 596
    .line 597
    .line 598
    move-result-object v4

    .line 599
    iput-object v4, v2, Lv2/b;->z:Ljava/lang/Integer;

    .line 600
    .line 601
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 602
    .line 603
    iget-object v4, v0, Lv2/b;->A:Ljava/lang/Integer;

    .line 604
    .line 605
    if-nez v4, :cond_18

    .line 606
    .line 607
    const/4 v4, 0x0

    .line 608
    goto :goto_e

    .line 609
    :cond_18
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 610
    .line 611
    .line 612
    move-result v4

    .line 613
    :goto_e
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 614
    .line 615
    .line 616
    move-result-object v4

    .line 617
    iput-object v4, v2, Lv2/b;->A:Ljava/lang/Integer;

    .line 618
    .line 619
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 620
    .line 621
    iget-object v4, v0, Lv2/b;->B:Ljava/lang/Integer;

    .line 622
    .line 623
    if-nez v4, :cond_19

    .line 624
    .line 625
    goto :goto_f

    .line 626
    :cond_19
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    .line 627
    .line 628
    .line 629
    move-result v10

    .line 630
    :goto_f
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 631
    .line 632
    .line 633
    move-result-object v4

    .line 634
    iput-object v4, v2, Lv2/b;->B:Ljava/lang/Integer;

    .line 635
    .line 636
    invoke-virtual {v3}, Landroid/content/res/TypedArray;->recycle()V

    .line 637
    .line 638
    .line 639
    iget-object v2, v0, Lv2/b;->q:Ljava/util/Locale;

    .line 640
    .line 641
    if-nez v2, :cond_1b

    .line 642
    .line 643
    iget-object v2, v1, Lv2/c;->b:Lv2/b;

    .line 644
    .line 645
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 646
    .line 647
    const/16 v4, 0x18

    .line 648
    .line 649
    if-lt v3, v4, :cond_1a

    .line 650
    .line 651
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/u;->h()Ljava/util/Locale$Category;

    .line 652
    .line 653
    .line 654
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/u;->i()Ljava/util/Locale;

    .line 655
    .line 656
    .line 657
    move-result-object v3

    .line 658
    goto :goto_10

    .line 659
    :cond_1a
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 660
    .line 661
    .line 662
    move-result-object v3

    .line 663
    :goto_10
    iput-object v3, v2, Lv2/b;->q:Ljava/util/Locale;

    .line 664
    .line 665
    goto :goto_11

    .line 666
    :cond_1b
    iget-object v3, v1, Lv2/c;->b:Lv2/b;

    .line 667
    .line 668
    iput-object v2, v3, Lv2/b;->q:Ljava/util/Locale;

    .line 669
    .line 670
    :goto_11
    iput-object v0, v1, Lv2/c;->a:Lv2/b;

    .line 671
    .line 672
    return-void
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
