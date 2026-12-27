.class public final LB2/c;
.super Landroid/view/ViewOutlineProvider;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, LB2/c;->a:I

    iput-object p2, p0, LB2/c;->b:Ljava/lang/Object;

    invoke-direct {p0}, Landroid/view/ViewOutlineProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public final getOutline(Landroid/view/View;Landroid/graphics/Outline;)V
    .locals 13

    .line 1
    iget v0, p0, LB2/c;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v4

    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v5

    .line 14
    if-lez v4, :cond_2

    .line 15
    .line 16
    if-gtz v5, :cond_0

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_0
    iget-object v0, p0, LB2/c;->b:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v0, Lcom/anagh/openliquid/internal/util/RoundedImageView;

    .line 22
    .line 23
    iget v0, v0, Lcom/anagh/openliquid/internal/util/RoundedImageView;->n:F

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    cmpl-float v1, v0, v1

    .line 27
    .line 28
    if-lez v1, :cond_1

    .line 29
    .line 30
    :goto_0
    move v6, v0

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 33
    .line 34
    .line 35
    move-result-object p1

    .line 36
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    goto :goto_0

    .line 41
    :goto_1
    const/4 v2, 0x0

    .line 42
    const/4 v3, 0x0

    .line 43
    move-object v1, p2

    .line 44
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 45
    .line 46
    .line 47
    :cond_2
    :goto_2
    return-void

    .line 48
    :pswitch_0
    move-object v7, p2

    .line 49
    iget-object p1, p0, LB2/c;->b:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p1, Lt3/c;

    .line 52
    .line 53
    iget p2, p1, Lt3/c;->q:F

    .line 54
    .line 55
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 56
    .line 57
    .line 58
    move-result p2

    .line 59
    const/4 v0, 0x1

    .line 60
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 61
    .line 62
    .line 63
    move-result v10

    .line 64
    iget p2, p1, Lt3/c;->r:F

    .line 65
    .line 66
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 67
    .line 68
    .line 69
    move-result p2

    .line 70
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 71
    .line 72
    .line 73
    move-result v11

    .line 74
    invoke-static {v10, v11}, Ljava/lang/Math;->min(II)I

    .line 75
    .line 76
    .line 77
    move-result p2

    .line 78
    int-to-float p2, p2

    .line 79
    const/high16 v0, 0x3f000000    # 0.5f

    .line 80
    .line 81
    mul-float p2, p2, v0

    .line 82
    .line 83
    iget p1, p1, Lt3/c;->y:F

    .line 84
    .line 85
    const/4 v0, 0x0

    .line 86
    invoke-static {p1, v0, p2}, Lm3/n;->a(FFF)F

    .line 87
    .line 88
    .line 89
    move-result v12

    .line 90
    const/4 v8, 0x0

    .line 91
    const/4 v9, 0x0

    .line 92
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 93
    .line 94
    .line 95
    return-void

    .line 96
    :pswitch_1
    move-object v7, p2

    .line 97
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 102
    .line 103
    .line 104
    move-result v11

    .line 105
    if-lez v10, :cond_5

    .line 106
    .line 107
    if-gtz v11, :cond_3

    .line 108
    .line 109
    goto :goto_5

    .line 110
    :cond_3
    iget-object p2, p0, LB2/c;->b:Ljava/lang/Object;

    .line 111
    .line 112
    check-cast p2, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;

    .line 113
    .line 114
    iget p2, p2, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->W0:F

    .line 115
    .line 116
    const/4 v0, 0x0

    .line 117
    cmpl-float v0, p2, v0

    .line 118
    .line 119
    if-lez v0, :cond_4

    .line 120
    .line 121
    :goto_3
    move v12, p2

    .line 122
    goto :goto_4

    .line 123
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 128
    .line 129
    .line 130
    move-result p2

    .line 131
    goto :goto_3

    .line 132
    :goto_4
    const/4 v8, 0x0

    .line 133
    const/4 v9, 0x0

    .line 134
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 135
    .line 136
    .line 137
    :cond_5
    :goto_5
    return-void

    .line 138
    :pswitch_2
    move-object v7, p2

    .line 139
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 140
    .line 141
    .line 142
    move-result v10

    .line 143
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 144
    .line 145
    .line 146
    move-result v11

    .line 147
    if-lez v10, :cond_b

    .line 148
    .line 149
    if-gtz v11, :cond_6

    .line 150
    .line 151
    goto/16 :goto_8

    .line 152
    .line 153
    :cond_6
    iget-object p2, p0, LB2/c;->b:Ljava/lang/Object;

    .line 154
    .line 155
    check-cast p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 156
    .line 157
    iget v0, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->m:F

    .line 158
    .line 159
    const/4 v1, 0x0

    .line 160
    cmpl-float v1, v0, v1

    .line 161
    .line 162
    if-lez v1, :cond_7

    .line 163
    .line 164
    :goto_6
    move v12, v0

    .line 165
    goto :goto_7

    .line 166
    :cond_7
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 171
    .line 172
    .line 173
    move-result v0

    .line 174
    goto :goto_6

    .line 175
    :goto_7
    iget-boolean p1, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->r:Z

    .line 176
    .line 177
    if-nez p1, :cond_8

    .line 178
    .line 179
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->s:Z

    .line 180
    .line 181
    if-nez v0, :cond_8

    .line 182
    .line 183
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->t:Z

    .line 184
    .line 185
    if-nez v0, :cond_8

    .line 186
    .line 187
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->u:Z

    .line 188
    .line 189
    if-nez v0, :cond_8

    .line 190
    .line 191
    const/4 p1, 0x0

    .line 192
    invoke-virtual {v7, p1, p1, v10, v11}, Landroid/graphics/Outline;->setRect(IIII)V

    .line 193
    .line 194
    .line 195
    goto :goto_8

    .line 196
    :cond_8
    if-eqz p1, :cond_9

    .line 197
    .line 198
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->s:Z

    .line 199
    .line 200
    if-eqz v0, :cond_9

    .line 201
    .line 202
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->t:Z

    .line 203
    .line 204
    if-nez v0, :cond_9

    .line 205
    .line 206
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->u:Z

    .line 207
    .line 208
    if-nez v0, :cond_9

    .line 209
    .line 210
    float-to-double p1, v12

    .line 211
    invoke-static {p1, p2}, Ljava/lang/Math;->ceil(D)D

    .line 212
    .line 213
    .line 214
    move-result-wide p1

    .line 215
    double-to-int p1, p1

    .line 216
    add-int/2addr v11, p1

    .line 217
    const/4 v8, 0x0

    .line 218
    const/4 v9, 0x0

    .line 219
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 220
    .line 221
    .line 222
    goto :goto_8

    .line 223
    :cond_9
    if-nez p1, :cond_a

    .line 224
    .line 225
    iget-boolean p1, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->s:Z

    .line 226
    .line 227
    if-nez p1, :cond_a

    .line 228
    .line 229
    iget-boolean p1, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->t:Z

    .line 230
    .line 231
    if-eqz p1, :cond_a

    .line 232
    .line 233
    iget-boolean p1, p2, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->u:Z

    .line 234
    .line 235
    if-eqz p1, :cond_a

    .line 236
    .line 237
    float-to-double p1, v12

    .line 238
    invoke-static {p1, p2}, Ljava/lang/Math;->ceil(D)D

    .line 239
    .line 240
    .line 241
    move-result-wide p1

    .line 242
    double-to-int p1, p1

    .line 243
    neg-int v9, p1

    .line 244
    const/4 v8, 0x0

    .line 245
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 246
    .line 247
    .line 248
    goto :goto_8

    .line 249
    :cond_a
    const/4 v8, 0x0

    .line 250
    const/4 v9, 0x0

    .line 251
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 252
    .line 253
    .line 254
    :cond_b
    :goto_8
    return-void

    .line 255
    :pswitch_3
    move-object v7, p2

    .line 256
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 257
    .line 258
    .line 259
    move-result v10

    .line 260
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 261
    .line 262
    .line 263
    move-result v11

    .line 264
    if-lez v10, :cond_e

    .line 265
    .line 266
    if-gtz v11, :cond_c

    .line 267
    .line 268
    goto :goto_b

    .line 269
    :cond_c
    iget-object p2, p0, LB2/c;->b:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast p2, Lcom/anagh/openliquid/internal/editscreen/FrameLayoutRound;

    .line 272
    .line 273
    iget p2, p2, Lcom/anagh/openliquid/internal/editscreen/FrameLayoutRound;->m:F

    .line 274
    .line 275
    const/4 v0, 0x0

    .line 276
    cmpl-float v0, p2, v0

    .line 277
    .line 278
    if-lez v0, :cond_d

    .line 279
    .line 280
    :goto_9
    move v12, p2

    .line 281
    goto :goto_a

    .line 282
    :cond_d
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 283
    .line 284
    .line 285
    move-result-object p1

    .line 286
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 287
    .line 288
    .line 289
    move-result p2

    .line 290
    goto :goto_9

    .line 291
    :goto_a
    const/4 v8, 0x0

    .line 292
    const/4 v9, 0x0

    .line 293
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 294
    .line 295
    .line 296
    :cond_e
    :goto_b
    return-void

    .line 297
    :pswitch_4
    move-object v7, p2

    .line 298
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 299
    .line 300
    .line 301
    move-result p2

    .line 302
    iget-object v0, p0, LB2/c;->b:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast v0, Ln3/j;

    .line 305
    .line 306
    if-lez p2, :cond_f

    .line 307
    .line 308
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 309
    .line 310
    .line 311
    move-result p2

    .line 312
    :goto_c
    move v10, p2

    .line 313
    goto :goto_d

    .line 314
    :cond_f
    iget p2, v0, Ln3/j;->V0:I

    .line 315
    .line 316
    goto :goto_c

    .line 317
    :goto_d
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 318
    .line 319
    .line 320
    move-result p2

    .line 321
    if-lez p2, :cond_10

    .line 322
    .line 323
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 324
    .line 325
    .line 326
    move-result p1

    .line 327
    :goto_e
    move v11, p1

    .line 328
    goto :goto_f

    .line 329
    :cond_10
    iget p1, v0, Ln3/j;->W0:I

    .line 330
    .line 331
    goto :goto_e

    .line 332
    :goto_f
    if-lez v10, :cond_12

    .line 333
    .line 334
    if-gtz v11, :cond_11

    .line 335
    .line 336
    goto :goto_10

    .line 337
    :cond_11
    invoke-static {v10, v11}, Ljava/lang/Math;->min(II)I

    .line 338
    .line 339
    .line 340
    move-result p1

    .line 341
    int-to-float p1, p1

    .line 342
    const/high16 p2, 0x3f000000    # 0.5f

    .line 343
    .line 344
    mul-float p1, p1, p2

    .line 345
    .line 346
    iget p2, v0, Ln3/j;->u1:F

    .line 347
    .line 348
    const/4 v0, 0x0

    .line 349
    invoke-static {p2, v0, p1}, Lm3/n;->a(FFF)F

    .line 350
    .line 351
    .line 352
    move-result v12

    .line 353
    const/4 v8, 0x0

    .line 354
    const/4 v9, 0x0

    .line 355
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 356
    .line 357
    .line 358
    goto :goto_11

    .line 359
    :cond_12
    :goto_10
    invoke-virtual {v7}, Landroid/graphics/Outline;->setEmpty()V

    .line 360
    .line 361
    .line 362
    :goto_11
    return-void

    .line 363
    :pswitch_5
    move-object v7, p2

    .line 364
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 365
    .line 366
    .line 367
    move-result v10

    .line 368
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 369
    .line 370
    .line 371
    move-result v11

    .line 372
    if-lez v10, :cond_18

    .line 373
    .line 374
    if-gtz v11, :cond_13

    .line 375
    .line 376
    goto/16 :goto_14

    .line 377
    .line 378
    :cond_13
    iget-object p2, p0, LB2/c;->b:Ljava/lang/Object;

    .line 379
    .line 380
    check-cast p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;

    .line 381
    .line 382
    iget v0, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->m:F

    .line 383
    .line 384
    const/4 v1, 0x0

    .line 385
    cmpl-float v1, v0, v1

    .line 386
    .line 387
    if-lez v1, :cond_14

    .line 388
    .line 389
    :goto_12
    move v12, v0

    .line 390
    goto :goto_13

    .line 391
    :cond_14
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 392
    .line 393
    .line 394
    move-result-object p1

    .line 395
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    goto :goto_12

    .line 400
    :goto_13
    iget-boolean p1, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->r:Z

    .line 401
    .line 402
    if-nez p1, :cond_15

    .line 403
    .line 404
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->s:Z

    .line 405
    .line 406
    if-nez v0, :cond_15

    .line 407
    .line 408
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->t:Z

    .line 409
    .line 410
    if-nez v0, :cond_15

    .line 411
    .line 412
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->u:Z

    .line 413
    .line 414
    if-nez v0, :cond_15

    .line 415
    .line 416
    const/4 p1, 0x0

    .line 417
    invoke-virtual {v7, p1, p1, v10, v11}, Landroid/graphics/Outline;->setRect(IIII)V

    .line 418
    .line 419
    .line 420
    goto :goto_14

    .line 421
    :cond_15
    if-eqz p1, :cond_16

    .line 422
    .line 423
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->s:Z

    .line 424
    .line 425
    if-eqz v0, :cond_16

    .line 426
    .line 427
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->t:Z

    .line 428
    .line 429
    if-nez v0, :cond_16

    .line 430
    .line 431
    iget-boolean v0, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->u:Z

    .line 432
    .line 433
    if-nez v0, :cond_16

    .line 434
    .line 435
    float-to-double p1, v12

    .line 436
    invoke-static {p1, p2}, Ljava/lang/Math;->ceil(D)D

    .line 437
    .line 438
    .line 439
    move-result-wide p1

    .line 440
    double-to-int p1, p1

    .line 441
    add-int/2addr v11, p1

    .line 442
    const/4 v8, 0x0

    .line 443
    const/4 v9, 0x0

    .line 444
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 445
    .line 446
    .line 447
    goto :goto_14

    .line 448
    :cond_16
    if-nez p1, :cond_17

    .line 449
    .line 450
    iget-boolean p1, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->s:Z

    .line 451
    .line 452
    if-nez p1, :cond_17

    .line 453
    .line 454
    iget-boolean p1, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->t:Z

    .line 455
    .line 456
    if-eqz p1, :cond_17

    .line 457
    .line 458
    iget-boolean p1, p2, Lcom/anagh/openliquid/internal/editscreen/ConstraintLayoutRound;->u:Z

    .line 459
    .line 460
    if-eqz p1, :cond_17

    .line 461
    .line 462
    float-to-double p1, v12

    .line 463
    invoke-static {p1, p2}, Ljava/lang/Math;->ceil(D)D

    .line 464
    .line 465
    .line 466
    move-result-wide p1

    .line 467
    double-to-int p1, p1

    .line 468
    neg-int v9, p1

    .line 469
    const/4 v8, 0x0

    .line 470
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 471
    .line 472
    .line 473
    goto :goto_14

    .line 474
    :cond_17
    const/4 v8, 0x0

    .line 475
    const/4 v9, 0x0

    .line 476
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 477
    .line 478
    .line 479
    :cond_18
    :goto_14
    return-void

    .line 480
    :pswitch_6
    move-object v7, p2

    .line 481
    iget-object p1, p0, LB2/c;->b:Ljava/lang/Object;

    .line 482
    .line 483
    check-cast p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 484
    .line 485
    iget p2, p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->j0:F

    .line 486
    .line 487
    float-to-int v8, p2

    .line 488
    iget v0, p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->k0:F

    .line 489
    .line 490
    float-to-int v9, v0

    .line 491
    iget v1, p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->l0:I

    .line 492
    .line 493
    int-to-float v1, v1

    .line 494
    add-float/2addr p2, v1

    .line 495
    float-to-int v10, p2

    .line 496
    iget p2, p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->m0:I

    .line 497
    .line 498
    int-to-float p2, p2

    .line 499
    add-float/2addr v0, p2

    .line 500
    float-to-int v11, v0

    .line 501
    iget v12, p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->n0:F

    .line 502
    .line 503
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 504
    .line 505
    .line 506
    return-void

    .line 507
    :pswitch_7
    move-object v7, p2

    .line 508
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 509
    .line 510
    .line 511
    move-result v10

    .line 512
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 513
    .line 514
    .line 515
    move-result v11

    .line 516
    if-lez v10, :cond_1a

    .line 517
    .line 518
    if-gtz v11, :cond_19

    .line 519
    .line 520
    goto :goto_15

    .line 521
    :cond_19
    invoke-static {v10, v11}, Ljava/lang/Math;->min(II)I

    .line 522
    .line 523
    .line 524
    move-result p1

    .line 525
    int-to-float p1, p1

    .line 526
    const/high16 p2, 0x3f000000    # 0.5f

    .line 527
    .line 528
    mul-float p1, p1, p2

    .line 529
    .line 530
    iget-object p2, p0, LB2/c;->b:Ljava/lang/Object;

    .line 531
    .line 532
    check-cast p2, Lcom/anagh/openliquid/internal/H0;

    .line 533
    .line 534
    iget p2, p2, Lcom/anagh/openliquid/internal/H0;->I0:F

    .line 535
    .line 536
    const/4 v0, 0x0

    .line 537
    invoke-static {p2, v0, p1}, Lm3/n;->a(FFF)F

    .line 538
    .line 539
    .line 540
    move-result v12

    .line 541
    const/4 v8, 0x0

    .line 542
    const/4 v9, 0x0

    .line 543
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 544
    .line 545
    .line 546
    :cond_1a
    :goto_15
    return-void

    .line 547
    :pswitch_8
    move-object v7, p2

    .line 548
    const-string p2, "view"

    .line 549
    .line 550
    invoke-static {p1, p2}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 551
    .line 552
    .line 553
    const-string p2, "outline"

    .line 554
    .line 555
    invoke-static {v7, p2}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 556
    .line 557
    .line 558
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 559
    .line 560
    .line 561
    move-result v10

    .line 562
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 563
    .line 564
    .line 565
    move-result v11

    .line 566
    if-lez v10, :cond_1e

    .line 567
    .line 568
    if-gtz v11, :cond_1b

    .line 569
    .line 570
    goto :goto_18

    .line 571
    :cond_1b
    iget-object p1, p0, LB2/c;->b:Ljava/lang/Object;

    .line 572
    .line 573
    check-cast p1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 574
    .line 575
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->c()Z

    .line 576
    .line 577
    .line 578
    move-result p2

    .line 579
    if-eqz p2, :cond_1c

    .line 580
    .line 581
    invoke-virtual {v7}, Landroid/graphics/Outline;->setEmpty()V

    .line 582
    .line 583
    .line 584
    goto :goto_18

    .line 585
    :cond_1c
    iget p2, p1, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->k:F

    .line 586
    .line 587
    const/4 v0, 0x0

    .line 588
    cmpl-float v0, p2, v0

    .line 589
    .line 590
    if-lez v0, :cond_1d

    .line 591
    .line 592
    :goto_16
    move v12, p2

    .line 593
    goto :goto_17

    .line 594
    :cond_1d
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 595
    .line 596
    .line 597
    move-result-object p1

    .line 598
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 599
    .line 600
    .line 601
    move-result p2

    .line 602
    goto :goto_16

    .line 603
    :goto_17
    const/4 v8, 0x0

    .line 604
    const/4 v9, 0x0

    .line 605
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 606
    .line 607
    .line 608
    :cond_1e
    :goto_18
    return-void

    .line 609
    :pswitch_9
    move-object v7, p2

    .line 610
    const-string p2, "view"

    .line 611
    .line 612
    invoke-static {p1, p2}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 613
    .line 614
    .line 615
    const-string p2, "outline"

    .line 616
    .line 617
    invoke-static {v7, p2}, LI4/d;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 618
    .line 619
    .line 620
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 621
    .line 622
    .line 623
    move-result v10

    .line 624
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 625
    .line 626
    .line 627
    move-result v11

    .line 628
    if-lez v10, :cond_22

    .line 629
    .line 630
    if-gtz v11, :cond_1f

    .line 631
    .line 632
    goto :goto_1b

    .line 633
    :cond_1f
    iget-object p1, p0, LB2/c;->b:Ljava/lang/Object;

    .line 634
    .line 635
    check-cast p1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 636
    .line 637
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->d()Z

    .line 638
    .line 639
    .line 640
    move-result p2

    .line 641
    if-eqz p2, :cond_20

    .line 642
    .line 643
    invoke-virtual {v7}, Landroid/graphics/Outline;->setEmpty()V

    .line 644
    .line 645
    .line 646
    goto :goto_1b

    .line 647
    :cond_20
    iget p2, p1, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->k:F

    .line 648
    .line 649
    const/4 v0, 0x0

    .line 650
    cmpl-float v0, p2, v0

    .line 651
    .line 652
    if-lez v0, :cond_21

    .line 653
    .line 654
    :goto_19
    move v12, p2

    .line 655
    goto :goto_1a

    .line 656
    :cond_21
    invoke-virtual {p1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 657
    .line 658
    .line 659
    move-result-object p1

    .line 660
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 661
    .line 662
    .line 663
    move-result p2

    .line 664
    goto :goto_19

    .line 665
    :goto_1a
    const/4 v8, 0x0

    .line 666
    const/4 v9, 0x0

    .line 667
    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Outline;->setRoundRect(IIIIF)V

    .line 668
    .line 669
    .line 670
    :cond_22
    :goto_1b
    return-void

    .line 671
    :pswitch_a
    move-object v7, p2

    .line 672
    iget-object p1, p0, LB2/c;->b:Ljava/lang/Object;

    .line 673
    .line 674
    check-cast p1, Lcom/google/android/material/chip/Chip;

    .line 675
    .line 676
    iget-object p1, p1, Lcom/google/android/material/chip/Chip;->o:LB2/f;

    .line 677
    .line 678
    if-eqz p1, :cond_23

    .line 679
    .line 680
    invoke-virtual {p1, v7}, LB2/f;->getOutline(Landroid/graphics/Outline;)V

    .line 681
    .line 682
    .line 683
    goto :goto_1c

    .line 684
    :cond_23
    const/4 p1, 0x0

    .line 685
    invoke-virtual {v7, p1}, Landroid/graphics/Outline;->setAlpha(F)V

    .line 686
    .line 687
    .line 688
    :goto_1c
    return-void

    .line 689
    :pswitch_data_0
    .packed-switch 0x0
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
