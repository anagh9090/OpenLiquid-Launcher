.class public final LC3/d;
.super Lr0/D;
.source "SourceFile"


# instance fields
.field public final synthetic n:I

.field public o:Landroid/content/Context;

.field public p:Landroid/view/LayoutInflater;

.field public q:Ljava/util/List;

.field public r:I

.field public s:Landroid/view/animation/Animation;

.field public t:Z


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LC3/d;->n:I

    invoke-direct {p0}, Lr0/D;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Z)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LC3/d;->n:I

    .line 2
    invoke-direct {p0}, Lr0/D;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LC3/d;->q:Ljava/util/List;

    const/4 v0, -0x1

    .line 4
    iput v0, p0, LC3/d;->r:I

    .line 5
    iput-object p1, p0, LC3/d;->o:Landroid/content/Context;

    .line 6
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    iput-object v0, p0, LC3/d;->p:Landroid/view/LayoutInflater;

    const/high16 v0, 0x10a0000

    .line 7
    invoke-static {p1, v0}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    move-result-object p1

    iput-object p1, p0, LC3/d;->s:Landroid/view/animation/Animation;

    .line 8
    iput-boolean p2, p0, LC3/d;->t:Z

    return-void
.end method


# virtual methods
.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, LC3/d;->n:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LC3/d;->q:Ljava/util/List;

    .line 7
    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    :goto_0
    return v0

    .line 17
    :pswitch_0
    iget-object v0, p0, LC3/d;->q:Ljava/util/List;

    .line 18
    .line 19
    if-nez v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x0

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    :goto_1
    return v0

    .line 28
    nop

    .line 29
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final j(Lr0/e0;I)V
    .locals 7

    .line 1
    const/high16 v0, -0x1000000

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    iget v2, p0, LC3/d;->n:I

    .line 5
    .line 6
    packed-switch v2, :pswitch_data_0

    .line 7
    .line 8
    .line 9
    check-cast p1, LC3/f;

    .line 10
    .line 11
    iget-object v2, p0, LC3/d;->q:Ljava/util/List;

    .line 12
    .line 13
    if-eqz v2, :cond_a

    .line 14
    .line 15
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-ge p2, v2, :cond_a

    .line 20
    .line 21
    iget-object v2, p0, LC3/d;->o:Landroid/content/Context;

    .line 22
    .line 23
    instance-of v3, v2, Lcom/anagh/openliquid/internal/Launcher;

    .line 24
    .line 25
    const v4, 0x3f59999a    # 0.85f

    .line 26
    .line 27
    .line 28
    if-eqz v3, :cond_0

    .line 29
    .line 30
    move-object v3, v2

    .line 31
    check-cast v3, Lcom/anagh/openliquid/internal/Launcher;

    .line 32
    .line 33
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    if-eqz v5, :cond_0

    .line 38
    .line 39
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    iget v2, v2, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 44
    .line 45
    :goto_0
    int-to-float v2, v2

    .line 46
    mul-float v2, v2, v4

    .line 47
    .line 48
    float-to-int v2, v2

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    invoke-static {v2}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    if-eqz v3, :cond_1

    .line 55
    .line 56
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    if-eqz v5, :cond_1

    .line 61
    .line 62
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 63
    .line 64
    .line 65
    move-result-object v2

    .line 66
    iget v2, v2, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_1
    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 70
    .line 71
    .line 72
    move-result-object v2

    .line 73
    const v3, 0x7f07007a

    .line 74
    .line 75
    .line 76
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 77
    .line 78
    .line 79
    move-result v2

    .line 80
    :goto_1
    if-lez v2, :cond_3

    .line 81
    .line 82
    iget-object v3, p1, LC3/f;->E:Landroid/widget/ImageView;

    .line 83
    .line 84
    if-eqz v3, :cond_3

    .line 85
    .line 86
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    if-eqz v3, :cond_3

    .line 91
    .line 92
    iget-object v3, p1, LC3/f;->E:Landroid/widget/ImageView;

    .line 93
    .line 94
    invoke-virtual {v3}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    iget v5, v4, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 99
    .line 100
    if-ne v5, v2, :cond_2

    .line 101
    .line 102
    iget v5, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 103
    .line 104
    if-eq v5, v2, :cond_3

    .line 105
    .line 106
    :cond_2
    iput v2, v4, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 107
    .line 108
    iput v2, v4, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 109
    .line 110
    invoke-virtual {v3, v4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 111
    .line 112
    .line 113
    :cond_3
    iget-object v2, p1, LC3/f;->F:Landroid/widget/TextView;

    .line 114
    .line 115
    iget-object v3, p0, LC3/d;->q:Ljava/util/List;

    .line 116
    .line 117
    invoke-interface {v3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v3

    .line 121
    check-cast v3, Lcom/anagh/openliquid/internal/leftpage/widgets/F;

    .line 122
    .line 123
    iget-object v3, v3, Lcom/anagh/openliquid/internal/leftpage/widgets/F;->b:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v2, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 126
    .line 127
    .line 128
    iget-boolean v2, p0, LC3/d;->t:Z

    .line 129
    .line 130
    if-eqz v2, :cond_4

    .line 131
    .line 132
    const/4 v0, -0x1

    .line 133
    :cond_4
    iget-object v2, p1, LC3/f;->F:Landroid/widget/TextView;

    .line 134
    .line 135
    invoke-virtual {v2, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 136
    .line 137
    .line 138
    iget-object v0, p0, LC3/d;->q:Ljava/util/List;

    .line 139
    .line 140
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/F;

    .line 145
    .line 146
    iget-object v0, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/F;->d:Landroid/graphics/Bitmap;

    .line 147
    .line 148
    iget-object v2, p1, LC3/f;->E:Landroid/widget/ImageView;

    .line 149
    .line 150
    if-eqz v0, :cond_5

    .line 151
    .line 152
    iget-object v0, p0, LC3/d;->q:Ljava/util/List;

    .line 153
    .line 154
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/F;

    .line 159
    .line 160
    iget-object v0, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/F;->d:Landroid/graphics/Bitmap;

    .line 161
    .line 162
    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    .line 163
    .line 164
    .line 165
    goto/16 :goto_3

    .line 166
    .line 167
    :cond_5
    iget-object v0, p0, LC3/d;->q:Ljava/util/List;

    .line 168
    .line 169
    invoke-interface {v0, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    check-cast v0, Lcom/anagh/openliquid/internal/leftpage/widgets/F;

    .line 174
    .line 175
    iget-object v0, v0, Lcom/anagh/openliquid/internal/leftpage/widgets/F;->b:Ljava/lang/String;

    .line 176
    .line 177
    if-eqz v0, :cond_9

    .line 178
    .line 179
    sget v0, Lw3/i0;->f:I

    .line 180
    .line 181
    new-instance v0, LD1/g;

    .line 182
    .line 183
    const/4 v3, 0x5

    .line 184
    invoke-direct {v0, v3}, LD1/g;-><init>(I)V

    .line 185
    .line 186
    .line 187
    const-string v3, ""

    .line 188
    .line 189
    iput-object v3, v0, LD1/g;->c:Ljava/lang/Object;

    .line 190
    .line 191
    new-instance v4, Landroid/graphics/drawable/shapes/RectShape;

    .line 192
    .line 193
    invoke-direct {v4}, Landroid/graphics/drawable/shapes/RectShape;-><init>()V

    .line 194
    .line 195
    .line 196
    iput-object v4, v0, LD1/g;->e:Ljava/lang/Object;

    .line 197
    .line 198
    const-string v4, "sans-serif-light"

    .line 199
    .line 200
    const/4 v5, 0x0

    .line 201
    invoke-static {v4, v5}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    .line 202
    .line 203
    .line 204
    move-result-object v4

    .line 205
    iput-object v4, v0, LD1/g;->d:Ljava/lang/Object;

    .line 206
    .line 207
    iput v1, v0, LD1/g;->b:I

    .line 208
    .line 209
    iget-object v1, p0, LC3/d;->q:Ljava/util/List;

    .line 210
    .line 211
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v1

    .line 215
    check-cast v1, Lcom/anagh/openliquid/internal/leftpage/widgets/F;

    .line 216
    .line 217
    iget-object v1, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/F;->b:Ljava/lang/String;

    .line 218
    .line 219
    const-string v4, " "

    .line 220
    .line 221
    invoke-virtual {v1, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 222
    .line 223
    .line 224
    move-result-object v1

    .line 225
    array-length v4, v1

    .line 226
    const/4 v6, 0x1

    .line 227
    if-le v4, v6, :cond_7

    .line 228
    .line 229
    aget-object v4, v1, v5

    .line 230
    .line 231
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 232
    .line 233
    .line 234
    move-result v4

    .line 235
    if-nez v4, :cond_6

    .line 236
    .line 237
    new-instance v4, Ljava/lang/StringBuilder;

    .line 238
    .line 239
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    aget-object v3, v1, v5

    .line 243
    .line 244
    invoke-virtual {v3, v5, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v3

    .line 248
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 249
    .line 250
    .line 251
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 252
    .line 253
    .line 254
    move-result-object v3

    .line 255
    :cond_6
    aget-object v4, v1, v6

    .line 256
    .line 257
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 258
    .line 259
    .line 260
    move-result v4

    .line 261
    if-nez v4, :cond_8

    .line 262
    .line 263
    new-instance v4, Ljava/lang/StringBuilder;

    .line 264
    .line 265
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 266
    .line 267
    .line 268
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 269
    .line 270
    .line 271
    aget-object v1, v1, v6

    .line 272
    .line 273
    invoke-virtual {v1, v5, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 274
    .line 275
    .line 276
    move-result-object v1

    .line 277
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 281
    .line 282
    .line 283
    move-result-object v3

    .line 284
    goto :goto_2

    .line 285
    :cond_7
    aget-object v4, v1, v5

    .line 286
    .line 287
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 288
    .line 289
    .line 290
    move-result v4

    .line 291
    if-nez v4, :cond_8

    .line 292
    .line 293
    new-instance v4, Ljava/lang/StringBuilder;

    .line 294
    .line 295
    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    aget-object v1, v1, v5

    .line 299
    .line 300
    invoke-virtual {v1, v5, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 301
    .line 302
    .line 303
    move-result-object v1

    .line 304
    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 305
    .line 306
    .line 307
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 308
    .line 309
    .line 310
    move-result-object v3

    .line 311
    :cond_8
    :goto_2
    new-instance v1, Landroid/graphics/drawable/shapes/OvalShape;

    .line 312
    .line 313
    invoke-direct {v1}, Landroid/graphics/drawable/shapes/OvalShape;-><init>()V

    .line 314
    .line 315
    .line 316
    iput-object v1, v0, LD1/g;->e:Ljava/lang/Object;

    .line 317
    .line 318
    iput-object v3, v0, LD1/g;->c:Ljava/lang/Object;

    .line 319
    .line 320
    new-instance v1, Lw3/i0;

    .line 321
    .line 322
    invoke-direct {v1, v0}, Lw3/i0;-><init>(LD1/g;)V

    .line 323
    .line 324
    .line 325
    invoke-virtual {v2, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 326
    .line 327
    .line 328
    goto :goto_3

    .line 329
    :cond_9
    const v0, 0x7f0800d0

    .line 330
    .line 331
    .line 332
    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 333
    .line 334
    .line 335
    :goto_3
    iget v0, p0, LC3/d;->r:I

    .line 336
    .line 337
    if-le p2, v0, :cond_a

    .line 338
    .line 339
    iget-object v0, p0, LC3/d;->s:Landroid/view/animation/Animation;

    .line 340
    .line 341
    iget-object p1, p1, Lr0/e0;->k:Landroid/view/View;

    .line 342
    .line 343
    invoke-virtual {p1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 344
    .line 345
    .line 346
    iput p2, p0, LC3/d;->r:I

    .line 347
    .line 348
    :cond_a
    return-void

    .line 349
    :pswitch_0
    check-cast p1, LC3/c;

    .line 350
    .line 351
    iget-object v2, p0, LC3/d;->q:Ljava/util/List;

    .line 352
    .line 353
    if-eqz v2, :cond_d

    .line 354
    .line 355
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 356
    .line 357
    .line 358
    move-result v2

    .line 359
    if-ge p2, v2, :cond_d

    .line 360
    .line 361
    iget-object v2, p1, LC3/c;->E:Landroid/view/View;

    .line 362
    .line 363
    iget-object v3, p0, LC3/d;->q:Ljava/util/List;

    .line 364
    .line 365
    invoke-interface {v3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v3

    .line 369
    check-cast v3, LC3/a;

    .line 370
    .line 371
    iget v3, v3, LC3/a;->b:I

    .line 372
    .line 373
    invoke-virtual {v2, v3}, Landroid/view/View;->setBackgroundColor(I)V

    .line 374
    .line 375
    .line 376
    iget-object v2, p0, LC3/d;->q:Ljava/util/List;

    .line 377
    .line 378
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    check-cast v2, LC3/a;

    .line 383
    .line 384
    iget-object v2, v2, LC3/a;->c:Ljava/lang/String;

    .line 385
    .line 386
    iget-object v3, p1, LC3/c;->F:Landroid/widget/TextView;

    .line 387
    .line 388
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 389
    .line 390
    .line 391
    iget-object v2, p0, LC3/d;->q:Ljava/util/List;

    .line 392
    .line 393
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v2

    .line 397
    check-cast v2, LC3/a;

    .line 398
    .line 399
    iget-object v2, v2, LC3/a;->d:Ljava/lang/String;

    .line 400
    .line 401
    iget-object v4, p1, LC3/c;->G:Landroid/widget/TextView;

    .line 402
    .line 403
    invoke-virtual {v4, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 404
    .line 405
    .line 406
    iget-boolean v2, p0, LC3/d;->t:Z

    .line 407
    .line 408
    if-eqz v2, :cond_b

    .line 409
    .line 410
    const/4 v2, -0x1

    .line 411
    goto :goto_4

    .line 412
    :cond_b
    const/high16 v2, -0x1000000

    .line 413
    .line 414
    :goto_4
    invoke-virtual {v3, v2}, Landroid/widget/TextView;->setTextColor(I)V

    .line 415
    .line 416
    .line 417
    iget-boolean v2, p0, LC3/d;->t:Z

    .line 418
    .line 419
    if-eqz v2, :cond_c

    .line 420
    .line 421
    const/4 v0, -0x1

    .line 422
    :cond_c
    invoke-virtual {v4, v0}, Landroid/widget/TextView;->setTextColor(I)V

    .line 423
    .line 424
    .line 425
    iget v0, p0, LC3/d;->r:I

    .line 426
    .line 427
    if-le p2, v0, :cond_d

    .line 428
    .line 429
    iget-object v0, p0, LC3/d;->s:Landroid/view/animation/Animation;

    .line 430
    .line 431
    iget-object p1, p1, Lr0/e0;->k:Landroid/view/View;

    .line 432
    .line 433
    invoke-virtual {p1, v0}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 434
    .line 435
    .line 436
    iput p2, p0, LC3/d;->r:I

    .line 437
    .line 438
    :cond_d
    return-void

    .line 439
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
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

.method public final l(Landroid/view/ViewGroup;I)Lr0/e0;
    .locals 3

    .line 1
    iget p2, p0, LC3/d;->n:I

    .line 2
    .line 3
    packed-switch p2, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    new-instance p2, LC3/f;

    .line 7
    .line 8
    iget-object v0, p0, LC3/d;->p:Landroid/view/LayoutInflater;

    .line 9
    .line 10
    const v1, 0x7f0d0100

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-direct {p2, p0, p1}, LC3/f;-><init>(LC3/d;Landroid/view/View;)V

    .line 19
    .line 20
    .line 21
    return-object p2

    .line 22
    :pswitch_0
    new-instance p2, LC3/c;

    .line 23
    .line 24
    iget-object v0, p0, LC3/d;->p:Landroid/view/LayoutInflater;

    .line 25
    .line 26
    const v1, 0x7f0d006f

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v1, p1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p2, p0, p1}, LC3/c;-><init>(LC3/d;Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    return-object p2

    .line 38
    nop

    .line 39
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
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
