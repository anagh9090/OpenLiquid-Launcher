.class public final Landroidx/appcompat/app/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO/q;
.implements Ll/v;


# instance fields
.field public final synthetic k:Landroidx/appcompat/app/u;


# direct methods
.method public synthetic constructor <init>(Landroidx/appcompat/app/u;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/appcompat/app/n;->k:Landroidx/appcompat/app/u;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Ll/k;Z)V
    .locals 9

    .line 1
    invoke-virtual {p1}, Ll/k;->k()Ll/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eq v0, p1, :cond_0

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v3, 0x0

    .line 12
    :goto_0
    if-eqz v3, :cond_1

    .line 13
    .line 14
    move-object p1, v0

    .line 15
    :cond_1
    iget-object v4, p0, Landroidx/appcompat/app/n;->k:Landroidx/appcompat/app/u;

    .line 16
    .line 17
    iget-object v5, v4, Landroidx/appcompat/app/u;->O:[Landroidx/appcompat/app/t;

    .line 18
    .line 19
    if-eqz v5, :cond_2

    .line 20
    .line 21
    array-length v6, v5

    .line 22
    goto :goto_1

    .line 23
    :cond_2
    const/4 v6, 0x0

    .line 24
    :goto_1
    if-ge v1, v6, :cond_4

    .line 25
    .line 26
    aget-object v7, v5, v1

    .line 27
    .line 28
    if-eqz v7, :cond_3

    .line 29
    .line 30
    iget-object v8, v7, Landroidx/appcompat/app/t;->h:Ll/k;

    .line 31
    .line 32
    if-ne v8, p1, :cond_3

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_4
    const/4 v7, 0x0

    .line 39
    :goto_2
    if-eqz v7, :cond_6

    .line 40
    .line 41
    if-eqz v3, :cond_5

    .line 42
    .line 43
    iget p1, v7, Landroidx/appcompat/app/t;->a:I

    .line 44
    .line 45
    invoke-virtual {v4, p1, v7, v0}, Landroidx/appcompat/app/u;->k(ILandroidx/appcompat/app/t;Ll/k;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v7, v2}, Landroidx/appcompat/app/u;->m(Landroidx/appcompat/app/t;Z)V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_5
    invoke-virtual {v4, v7, p2}, Landroidx/appcompat/app/u;->m(Landroidx/appcompat/app/t;Z)V

    .line 53
    .line 54
    .line 55
    :cond_6
    return-void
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

.method public j(Landroid/view/View;LO/p0;)LO/p0;
    .locals 17

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual/range {p2 .. p2}, LO/p0;->d()I

    .line 4
    .line 5
    .line 6
    move-result v2

    .line 7
    move-object/from16 v3, p0

    .line 8
    .line 9
    iget-object v4, v3, Landroidx/appcompat/app/n;->k:Landroidx/appcompat/app/u;

    .line 10
    .line 11
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    .line 13
    .line 14
    invoke-virtual/range {p2 .. p2}, LO/p0;->d()I

    .line 15
    .line 16
    .line 17
    move-result v5

    .line 18
    iget-object v6, v4, Landroidx/appcompat/app/u;->y:Landroidx/appcompat/widget/ActionBarContextView;

    .line 19
    .line 20
    const/16 v7, 0x8

    .line 21
    .line 22
    if-eqz v6, :cond_10

    .line 23
    .line 24
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 25
    .line 26
    .line 27
    move-result-object v6

    .line 28
    instance-of v6, v6, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 29
    .line 30
    if-eqz v6, :cond_10

    .line 31
    .line 32
    iget-object v6, v4, Landroidx/appcompat/app/u;->y:Landroidx/appcompat/widget/ActionBarContextView;

    .line 33
    .line 34
    invoke-virtual {v6}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 35
    .line 36
    .line 37
    move-result-object v6

    .line 38
    check-cast v6, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 39
    .line 40
    iget-object v8, v4, Landroidx/appcompat/app/u;->y:Landroidx/appcompat/widget/ActionBarContextView;

    .line 41
    .line 42
    invoke-virtual {v8}, Landroid/view/View;->isShown()Z

    .line 43
    .line 44
    .line 45
    move-result v8

    .line 46
    if-eqz v8, :cond_e

    .line 47
    .line 48
    iget-object v8, v4, Landroidx/appcompat/app/u;->f0:Landroid/graphics/Rect;

    .line 49
    .line 50
    if-nez v8, :cond_0

    .line 51
    .line 52
    new-instance v8, Landroid/graphics/Rect;

    .line 53
    .line 54
    invoke-direct {v8}, Landroid/graphics/Rect;-><init>()V

    .line 55
    .line 56
    .line 57
    iput-object v8, v4, Landroidx/appcompat/app/u;->f0:Landroid/graphics/Rect;

    .line 58
    .line 59
    new-instance v8, Landroid/graphics/Rect;

    .line 60
    .line 61
    invoke-direct {v8}, Landroid/graphics/Rect;-><init>()V

    .line 62
    .line 63
    .line 64
    iput-object v8, v4, Landroidx/appcompat/app/u;->g0:Landroid/graphics/Rect;

    .line 65
    .line 66
    :cond_0
    iget-object v8, v4, Landroidx/appcompat/app/u;->f0:Landroid/graphics/Rect;

    .line 67
    .line 68
    iget-object v9, v4, Landroidx/appcompat/app/u;->g0:Landroid/graphics/Rect;

    .line 69
    .line 70
    invoke-virtual/range {p2 .. p2}, LO/p0;->b()I

    .line 71
    .line 72
    .line 73
    move-result v10

    .line 74
    invoke-virtual/range {p2 .. p2}, LO/p0;->d()I

    .line 75
    .line 76
    .line 77
    move-result v11

    .line 78
    invoke-virtual/range {p2 .. p2}, LO/p0;->c()I

    .line 79
    .line 80
    .line 81
    move-result v12

    .line 82
    invoke-virtual/range {p2 .. p2}, LO/p0;->a()I

    .line 83
    .line 84
    .line 85
    move-result v13

    .line 86
    invoke-virtual {v8, v10, v11, v12, v13}, Landroid/graphics/Rect;->set(IIII)V

    .line 87
    .line 88
    .line 89
    iget-object v10, v4, Landroidx/appcompat/app/u;->D:Landroid/view/ViewGroup;

    .line 90
    .line 91
    sget-object v11, Lm/T0;->a:Ljava/lang/reflect/Method;

    .line 92
    .line 93
    if-eqz v11, :cond_1

    .line 94
    .line 95
    const/4 v12, 0x2

    .line 96
    :try_start_0
    new-array v12, v12, [Ljava/lang/Object;

    .line 97
    .line 98
    aput-object v8, v12, v1

    .line 99
    .line 100
    aput-object v9, v12, v0

    .line 101
    .line 102
    invoke-virtual {v11, v10, v12}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    :catch_0
    :cond_1
    iget v9, v8, Landroid/graphics/Rect;->top:I

    .line 106
    .line 107
    iget v10, v8, Landroid/graphics/Rect;->left:I

    .line 108
    .line 109
    iget v8, v8, Landroid/graphics/Rect;->right:I

    .line 110
    .line 111
    iget-object v11, v4, Landroidx/appcompat/app/u;->D:Landroid/view/ViewGroup;

    .line 112
    .line 113
    sget-object v12, LO/S;->a:Ljava/util/WeakHashMap;

    .line 114
    .line 115
    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 116
    .line 117
    const/16 v13, 0x17

    .line 118
    .line 119
    if-lt v12, v13, :cond_2

    .line 120
    .line 121
    invoke-static {v11}, LO/J;->a(Landroid/view/View;)LO/p0;

    .line 122
    .line 123
    .line 124
    move-result-object v11

    .line 125
    goto :goto_0

    .line 126
    :cond_2
    invoke-static {v11}, LO/I;->f(Landroid/view/View;)LO/p0;

    .line 127
    .line 128
    .line 129
    move-result-object v11

    .line 130
    :goto_0
    if-nez v11, :cond_3

    .line 131
    .line 132
    const/4 v12, 0x0

    .line 133
    goto :goto_1

    .line 134
    :cond_3
    invoke-virtual {v11}, LO/p0;->b()I

    .line 135
    .line 136
    .line 137
    move-result v12

    .line 138
    :goto_1
    if-nez v11, :cond_4

    .line 139
    .line 140
    const/4 v11, 0x0

    .line 141
    goto :goto_2

    .line 142
    :cond_4
    invoke-virtual {v11}, LO/p0;->c()I

    .line 143
    .line 144
    .line 145
    move-result v11

    .line 146
    :goto_2
    iget v13, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 147
    .line 148
    if-ne v13, v9, :cond_6

    .line 149
    .line 150
    iget v13, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 151
    .line 152
    if-ne v13, v10, :cond_6

    .line 153
    .line 154
    iget v13, v6, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 155
    .line 156
    if-eq v13, v8, :cond_5

    .line 157
    .line 158
    goto :goto_3

    .line 159
    :cond_5
    const/4 v8, 0x0

    .line 160
    goto :goto_4

    .line 161
    :cond_6
    :goto_3
    iput v9, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 162
    .line 163
    iput v10, v6, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 164
    .line 165
    iput v8, v6, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 166
    .line 167
    const/4 v8, 0x1

    .line 168
    :goto_4
    iget-object v10, v4, Landroidx/appcompat/app/u;->n:Landroid/content/Context;

    .line 169
    .line 170
    if-lez v9, :cond_7

    .line 171
    .line 172
    iget-object v9, v4, Landroidx/appcompat/app/u;->F:Landroid/view/View;

    .line 173
    .line 174
    if-nez v9, :cond_7

    .line 175
    .line 176
    new-instance v9, Landroid/view/View;

    .line 177
    .line 178
    invoke-direct {v9, v10}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 179
    .line 180
    .line 181
    iput-object v9, v4, Landroidx/appcompat/app/u;->F:Landroid/view/View;

    .line 182
    .line 183
    invoke-virtual {v9, v7}, Landroid/view/View;->setVisibility(I)V

    .line 184
    .line 185
    .line 186
    new-instance v9, Landroid/widget/FrameLayout$LayoutParams;

    .line 187
    .line 188
    iget v13, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 189
    .line 190
    const/16 v14, 0x33

    .line 191
    .line 192
    const/4 v15, -0x1

    .line 193
    invoke-direct {v9, v15, v13, v14}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 194
    .line 195
    .line 196
    iput v12, v9, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 197
    .line 198
    iput v11, v9, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 199
    .line 200
    iget-object v11, v4, Landroidx/appcompat/app/u;->D:Landroid/view/ViewGroup;

    .line 201
    .line 202
    iget-object v12, v4, Landroidx/appcompat/app/u;->F:Landroid/view/View;

    .line 203
    .line 204
    invoke-virtual {v11, v12, v15, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V

    .line 205
    .line 206
    .line 207
    goto :goto_5

    .line 208
    :cond_7
    iget-object v9, v4, Landroidx/appcompat/app/u;->F:Landroid/view/View;

    .line 209
    .line 210
    if-eqz v9, :cond_9

    .line 211
    .line 212
    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 213
    .line 214
    .line 215
    move-result-object v9

    .line 216
    check-cast v9, Landroid/view/ViewGroup$MarginLayoutParams;

    .line 217
    .line 218
    iget v13, v9, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 219
    .line 220
    iget v14, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 221
    .line 222
    if-ne v13, v14, :cond_8

    .line 223
    .line 224
    iget v13, v9, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 225
    .line 226
    if-ne v13, v12, :cond_8

    .line 227
    .line 228
    iget v13, v9, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 229
    .line 230
    if-eq v13, v11, :cond_9

    .line 231
    .line 232
    :cond_8
    iput v14, v9, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 233
    .line 234
    iput v12, v9, Landroid/view/ViewGroup$MarginLayoutParams;->leftMargin:I

    .line 235
    .line 236
    iput v11, v9, Landroid/view/ViewGroup$MarginLayoutParams;->rightMargin:I

    .line 237
    .line 238
    iget-object v11, v4, Landroidx/appcompat/app/u;->F:Landroid/view/View;

    .line 239
    .line 240
    invoke-virtual {v11, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 241
    .line 242
    .line 243
    :cond_9
    :goto_5
    iget-object v9, v4, Landroidx/appcompat/app/u;->F:Landroid/view/View;

    .line 244
    .line 245
    if-eqz v9, :cond_a

    .line 246
    .line 247
    goto :goto_6

    .line 248
    :cond_a
    const/4 v0, 0x0

    .line 249
    :goto_6
    if-eqz v0, :cond_c

    .line 250
    .line 251
    invoke-virtual {v9}, Landroid/view/View;->getVisibility()I

    .line 252
    .line 253
    .line 254
    move-result v9

    .line 255
    if-eqz v9, :cond_c

    .line 256
    .line 257
    iget-object v9, v4, Landroidx/appcompat/app/u;->F:Landroid/view/View;

    .line 258
    .line 259
    invoke-virtual {v9}, Landroid/view/View;->getWindowSystemUiVisibility()I

    .line 260
    .line 261
    .line 262
    move-result v11

    .line 263
    and-int/lit16 v11, v11, 0x2000

    .line 264
    .line 265
    if-eqz v11, :cond_b

    .line 266
    .line 267
    const v11, 0x7f060006

    .line 268
    .line 269
    .line 270
    invoke-static {v10, v11}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 271
    .line 272
    .line 273
    move-result v10

    .line 274
    goto :goto_7

    .line 275
    :cond_b
    const v11, 0x7f060005

    .line 276
    .line 277
    .line 278
    invoke-static {v10, v11}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 279
    .line 280
    .line 281
    move-result v10

    .line 282
    :goto_7
    invoke-virtual {v9, v10}, Landroid/view/View;->setBackgroundColor(I)V

    .line 283
    .line 284
    .line 285
    :cond_c
    iget-boolean v9, v4, Landroidx/appcompat/app/u;->K:Z

    .line 286
    .line 287
    if-nez v9, :cond_d

    .line 288
    .line 289
    if-eqz v0, :cond_d

    .line 290
    .line 291
    const/4 v5, 0x0

    .line 292
    :cond_d
    move/from16 v16, v5

    .line 293
    .line 294
    move v5, v0

    .line 295
    move v0, v8

    .line 296
    move/from16 v8, v16

    .line 297
    .line 298
    goto :goto_9

    .line 299
    :cond_e
    iget v8, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 300
    .line 301
    if-eqz v8, :cond_f

    .line 302
    .line 303
    iput v1, v6, Landroid/view/ViewGroup$MarginLayoutParams;->topMargin:I

    .line 304
    .line 305
    move v8, v5

    .line 306
    :goto_8
    const/4 v5, 0x0

    .line 307
    goto :goto_9

    .line 308
    :cond_f
    move v8, v5

    .line 309
    const/4 v0, 0x0

    .line 310
    goto :goto_8

    .line 311
    :goto_9
    if-eqz v0, :cond_11

    .line 312
    .line 313
    iget-object v0, v4, Landroidx/appcompat/app/u;->y:Landroidx/appcompat/widget/ActionBarContextView;

    .line 314
    .line 315
    invoke-virtual {v0, v6}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 316
    .line 317
    .line 318
    goto :goto_a

    .line 319
    :cond_10
    move v8, v5

    .line 320
    const/4 v5, 0x0

    .line 321
    :cond_11
    :goto_a
    iget-object v0, v4, Landroidx/appcompat/app/u;->F:Landroid/view/View;

    .line 322
    .line 323
    if-eqz v0, :cond_13

    .line 324
    .line 325
    if-eqz v5, :cond_12

    .line 326
    .line 327
    goto :goto_b

    .line 328
    :cond_12
    const/16 v1, 0x8

    .line 329
    .line 330
    :goto_b
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 331
    .line 332
    .line 333
    :cond_13
    if-eq v2, v8, :cond_14

    .line 334
    .line 335
    invoke-virtual/range {p2 .. p2}, LO/p0;->b()I

    .line 336
    .line 337
    .line 338
    move-result v0

    .line 339
    invoke-virtual/range {p2 .. p2}, LO/p0;->c()I

    .line 340
    .line 341
    .line 342
    move-result v1

    .line 343
    invoke-virtual/range {p2 .. p2}, LO/p0;->a()I

    .line 344
    .line 345
    .line 346
    move-result v2

    .line 347
    move-object/from16 v4, p2

    .line 348
    .line 349
    invoke-virtual {v4, v0, v8, v1, v2}, LO/p0;->f(IIII)LO/p0;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    :goto_c
    move-object/from16 v1, p1

    .line 354
    .line 355
    goto :goto_d

    .line 356
    :cond_14
    move-object/from16 v4, p2

    .line 357
    .line 358
    move-object v0, v4

    .line 359
    goto :goto_c

    .line 360
    :goto_d
    invoke-static {v1, v0}, LO/S;->k(Landroid/view/View;LO/p0;)LO/p0;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    return-object v0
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

.method public q(Ll/k;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Ll/k;->k()Ll/k;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    if-ne p1, v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Landroidx/appcompat/app/n;->k:Landroidx/appcompat/app/u;

    .line 8
    .line 9
    iget-boolean v1, v0, Landroidx/appcompat/app/u;->I:Z

    .line 10
    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    iget-object v1, v0, Landroidx/appcompat/app/u;->o:Landroid/view/Window;

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/Window;->getCallback()Landroid/view/Window$Callback;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget-boolean v0, v0, Landroidx/appcompat/app/u;->T:Z

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    const/16 v0, 0x6c

    .line 26
    .line 27
    invoke-interface {v1, v0, p1}, Landroid/view/Window$Callback;->onMenuOpened(ILandroid/view/Menu;)Z

    .line 28
    .line 29
    .line 30
    :cond_0
    const/4 p1, 0x1

    .line 31
    return p1
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
