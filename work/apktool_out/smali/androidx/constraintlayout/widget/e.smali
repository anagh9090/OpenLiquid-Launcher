.class public final Landroidx/constraintlayout/widget/e;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public b:I

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public final synthetic h:Landroidx/constraintlayout/widget/ConstraintLayout;


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Landroidx/constraintlayout/widget/ConstraintLayout;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/constraintlayout/widget/e;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/constraintlayout/widget/e;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 7
    .line 8
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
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

.method public static a(III)Z
    .locals 2

    .line 1
    if-ne p0, p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    invoke-static {p0}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 5
    .line 6
    .line 7
    move-result p0

    .line 8
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getMode(I)I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    const/high16 v1, 0x40000000    # 2.0f

    .line 17
    .line 18
    if-ne v0, v1, :cond_2

    .line 19
    .line 20
    const/high16 v0, -0x80000000

    .line 21
    .line 22
    if-eq p0, v0, :cond_1

    .line 23
    .line 24
    if-nez p0, :cond_2

    .line 25
    .line 26
    :cond_1
    if-ne p2, p1, :cond_2

    .line 27
    .line 28
    :goto_0
    const/4 p0, 0x1

    .line 29
    return p0

    .line 30
    :cond_2
    const/4 p0, 0x0

    .line 31
    return p0
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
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
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
.end method


# virtual methods
.method public final b(Lw/e;Lx/b;)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v2, p2

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto/16 :goto_12

    .line 10
    .line 11
    :cond_0
    iget v3, v1, Lw/e;->h0:I

    .line 12
    .line 13
    const/16 v4, 0x8

    .line 14
    .line 15
    const/4 v5, 0x0

    .line 16
    if-ne v3, v4, :cond_1

    .line 17
    .line 18
    iput v5, v2, Lx/b;->e:I

    .line 19
    .line 20
    iput v5, v2, Lx/b;->f:I

    .line 21
    .line 22
    iput v5, v2, Lx/b;->g:I

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    iget-object v3, v1, Lw/e;->U:Lw/e;

    .line 26
    .line 27
    if-nez v3, :cond_2

    .line 28
    .line 29
    goto/16 :goto_12

    .line 30
    .line 31
    :cond_2
    iget-object v3, v0, Landroidx/constraintlayout/widget/e;->h:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 32
    .line 33
    invoke-static {v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->access$000(Landroidx/constraintlayout/widget/ConstraintLayout;)Lu/d;

    .line 34
    .line 35
    .line 36
    iget-object v4, v2, Lx/b;->a:Lw/d;

    .line 37
    .line 38
    iget-object v6, v2, Lx/b;->b:Lw/d;

    .line 39
    .line 40
    iget v7, v2, Lx/b;->c:I

    .line 41
    .line 42
    iget v8, v2, Lx/b;->d:I

    .line 43
    .line 44
    iget v9, v0, Landroidx/constraintlayout/widget/e;->b:I

    .line 45
    .line 46
    iget v10, v0, Landroidx/constraintlayout/widget/e;->c:I

    .line 47
    .line 48
    add-int/2addr v9, v10

    .line 49
    iget v10, v0, Landroidx/constraintlayout/widget/e;->d:I

    .line 50
    .line 51
    iget-object v11, v1, Lw/e;->g0:Landroid/view/View;

    .line 52
    .line 53
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    .line 54
    .line 55
    .line 56
    move-result v12

    .line 57
    iget-object v13, v1, Lw/e;->K:Lw/c;

    .line 58
    .line 59
    iget-object v14, v1, Lw/e;->I:Lw/c;

    .line 60
    .line 61
    const/4 v5, 0x2

    .line 62
    const/4 v15, 0x1

    .line 63
    if-eqz v12, :cond_e

    .line 64
    .line 65
    if-eq v12, v15, :cond_d

    .line 66
    .line 67
    if-eq v12, v5, :cond_6

    .line 68
    .line 69
    const/4 v7, 0x3

    .line 70
    if-eq v12, v7, :cond_3

    .line 71
    .line 72
    const/4 v7, 0x0

    .line 73
    goto/16 :goto_5

    .line 74
    .line 75
    :cond_3
    iget v7, v0, Landroidx/constraintlayout/widget/e;->f:I

    .line 76
    .line 77
    if-eqz v14, :cond_4

    .line 78
    .line 79
    iget v12, v14, Lw/c;->g:I

    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_4
    const/4 v12, 0x0

    .line 83
    :goto_0
    if-eqz v13, :cond_5

    .line 84
    .line 85
    iget v5, v13, Lw/c;->g:I

    .line 86
    .line 87
    add-int/2addr v12, v5

    .line 88
    :cond_5
    add-int/2addr v10, v12

    .line 89
    const/4 v5, -0x1

    .line 90
    invoke-static {v7, v10, v5}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 91
    .line 92
    .line 93
    move-result v7

    .line 94
    goto :goto_5

    .line 95
    :cond_6
    iget v5, v0, Landroidx/constraintlayout/widget/e;->f:I

    .line 96
    .line 97
    const/4 v7, -0x2

    .line 98
    invoke-static {v5, v10, v7}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 99
    .line 100
    .line 101
    move-result v5

    .line 102
    iget v7, v1, Lw/e;->r:I

    .line 103
    .line 104
    if-ne v7, v15, :cond_7

    .line 105
    .line 106
    const/4 v7, 0x1

    .line 107
    goto :goto_1

    .line 108
    :cond_7
    const/4 v7, 0x0

    .line 109
    :goto_1
    iget v10, v2, Lx/b;->j:I

    .line 110
    .line 111
    const/4 v12, 0x2

    .line 112
    if-eq v10, v15, :cond_8

    .line 113
    .line 114
    if-ne v10, v12, :cond_b

    .line 115
    .line 116
    :cond_8
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredHeight()I

    .line 117
    .line 118
    .line 119
    move-result v10

    .line 120
    invoke-virtual {v1}, Lw/e;->k()I

    .line 121
    .line 122
    .line 123
    move-result v15

    .line 124
    if-ne v10, v15, :cond_9

    .line 125
    .line 126
    const/4 v10, 0x1

    .line 127
    goto :goto_2

    .line 128
    :cond_9
    const/4 v10, 0x0

    .line 129
    :goto_2
    iget v15, v2, Lx/b;->j:I

    .line 130
    .line 131
    if-eq v15, v12, :cond_c

    .line 132
    .line 133
    if-eqz v7, :cond_c

    .line 134
    .line 135
    if-eqz v7, :cond_a

    .line 136
    .line 137
    if-nez v10, :cond_c

    .line 138
    .line 139
    :cond_a
    invoke-virtual {v1}, Lw/e;->A()Z

    .line 140
    .line 141
    .line 142
    move-result v7

    .line 143
    if-eqz v7, :cond_b

    .line 144
    .line 145
    goto :goto_4

    .line 146
    :cond_b
    :goto_3
    move v7, v5

    .line 147
    goto :goto_5

    .line 148
    :cond_c
    :goto_4
    invoke-virtual {v1}, Lw/e;->q()I

    .line 149
    .line 150
    .line 151
    move-result v5

    .line 152
    const/high16 v12, 0x40000000    # 2.0f

    .line 153
    .line 154
    invoke-static {v5, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 155
    .line 156
    .line 157
    move-result v5

    .line 158
    goto :goto_3

    .line 159
    :cond_d
    const/high16 v12, 0x40000000    # 2.0f

    .line 160
    .line 161
    iget v5, v0, Landroidx/constraintlayout/widget/e;->f:I

    .line 162
    .line 163
    const/4 v7, -0x2

    .line 164
    invoke-static {v5, v10, v7}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 165
    .line 166
    .line 167
    move-result v5

    .line 168
    goto :goto_3

    .line 169
    :cond_e
    const/high16 v12, 0x40000000    # 2.0f

    .line 170
    .line 171
    invoke-static {v7, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    goto :goto_3

    .line 176
    :goto_5
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 177
    .line 178
    .line 179
    move-result v5

    .line 180
    if-eqz v5, :cond_19

    .line 181
    .line 182
    const/4 v10, 0x1

    .line 183
    if-eq v5, v10, :cond_18

    .line 184
    .line 185
    const/4 v12, 0x2

    .line 186
    if-eq v5, v12, :cond_12

    .line 187
    .line 188
    const/4 v8, 0x3

    .line 189
    if-eq v5, v8, :cond_f

    .line 190
    .line 191
    const/4 v5, 0x0

    .line 192
    goto/16 :goto_9

    .line 193
    .line 194
    :cond_f
    iget v5, v0, Landroidx/constraintlayout/widget/e;->g:I

    .line 195
    .line 196
    if-eqz v14, :cond_10

    .line 197
    .line 198
    iget-object v8, v1, Lw/e;->J:Lw/c;

    .line 199
    .line 200
    iget v8, v8, Lw/c;->g:I

    .line 201
    .line 202
    goto :goto_6

    .line 203
    :cond_10
    const/4 v8, 0x0

    .line 204
    :goto_6
    if-eqz v13, :cond_11

    .line 205
    .line 206
    iget-object v10, v1, Lw/e;->L:Lw/c;

    .line 207
    .line 208
    iget v10, v10, Lw/c;->g:I

    .line 209
    .line 210
    add-int/2addr v8, v10

    .line 211
    :cond_11
    add-int/2addr v9, v8

    .line 212
    const/4 v8, -0x1

    .line 213
    invoke-static {v5, v9, v8}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 214
    .line 215
    .line 216
    move-result v5

    .line 217
    goto :goto_9

    .line 218
    :cond_12
    iget v5, v0, Landroidx/constraintlayout/widget/e;->g:I

    .line 219
    .line 220
    const/4 v8, -0x2

    .line 221
    invoke-static {v5, v9, v8}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    iget v8, v1, Lw/e;->s:I

    .line 226
    .line 227
    const/4 v10, 0x1

    .line 228
    if-ne v8, v10, :cond_13

    .line 229
    .line 230
    const/4 v8, 0x1

    .line 231
    goto :goto_7

    .line 232
    :cond_13
    const/4 v8, 0x0

    .line 233
    :goto_7
    iget v9, v2, Lx/b;->j:I

    .line 234
    .line 235
    const/4 v12, 0x2

    .line 236
    if-eq v9, v10, :cond_14

    .line 237
    .line 238
    if-ne v9, v12, :cond_1a

    .line 239
    .line 240
    :cond_14
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 241
    .line 242
    .line 243
    move-result v9

    .line 244
    invoke-virtual {v1}, Lw/e;->q()I

    .line 245
    .line 246
    .line 247
    move-result v10

    .line 248
    if-ne v9, v10, :cond_15

    .line 249
    .line 250
    const/4 v9, 0x1

    .line 251
    goto :goto_8

    .line 252
    :cond_15
    const/4 v9, 0x0

    .line 253
    :goto_8
    iget v10, v2, Lx/b;->j:I

    .line 254
    .line 255
    if-eq v10, v12, :cond_17

    .line 256
    .line 257
    if-eqz v8, :cond_17

    .line 258
    .line 259
    if-eqz v8, :cond_16

    .line 260
    .line 261
    if-nez v9, :cond_17

    .line 262
    .line 263
    :cond_16
    invoke-virtual {v1}, Lw/e;->B()Z

    .line 264
    .line 265
    .line 266
    move-result v8

    .line 267
    if-eqz v8, :cond_1a

    .line 268
    .line 269
    :cond_17
    invoke-virtual {v1}, Lw/e;->k()I

    .line 270
    .line 271
    .line 272
    move-result v5

    .line 273
    const/high16 v12, 0x40000000    # 2.0f

    .line 274
    .line 275
    invoke-static {v5, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 276
    .line 277
    .line 278
    move-result v5

    .line 279
    goto :goto_9

    .line 280
    :cond_18
    const/high16 v12, 0x40000000    # 2.0f

    .line 281
    .line 282
    iget v5, v0, Landroidx/constraintlayout/widget/e;->g:I

    .line 283
    .line 284
    const/4 v8, -0x2

    .line 285
    invoke-static {v5, v9, v8}, Landroid/view/ViewGroup;->getChildMeasureSpec(III)I

    .line 286
    .line 287
    .line 288
    move-result v5

    .line 289
    goto :goto_9

    .line 290
    :cond_19
    const/high16 v12, 0x40000000    # 2.0f

    .line 291
    .line 292
    invoke-static {v8, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 293
    .line 294
    .line 295
    move-result v5

    .line 296
    :cond_1a
    :goto_9
    iget-object v8, v1, Lw/e;->U:Lw/e;

    .line 297
    .line 298
    check-cast v8, Lw/f;

    .line 299
    .line 300
    if-eqz v8, :cond_1b

    .line 301
    .line 302
    invoke-static {v3}, Landroidx/constraintlayout/widget/ConstraintLayout;->access$100(Landroidx/constraintlayout/widget/ConstraintLayout;)I

    .line 303
    .line 304
    .line 305
    move-result v9

    .line 306
    const/16 v10, 0x100

    .line 307
    .line 308
    invoke-static {v9, v10}, Lw/j;->c(II)Z

    .line 309
    .line 310
    .line 311
    move-result v9

    .line 312
    if-eqz v9, :cond_1b

    .line 313
    .line 314
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 315
    .line 316
    .line 317
    move-result v9

    .line 318
    invoke-virtual {v1}, Lw/e;->q()I

    .line 319
    .line 320
    .line 321
    move-result v10

    .line 322
    if-ne v9, v10, :cond_1b

    .line 323
    .line 324
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 325
    .line 326
    .line 327
    move-result v9

    .line 328
    invoke-virtual {v8}, Lw/e;->q()I

    .line 329
    .line 330
    .line 331
    move-result v10

    .line 332
    if-ge v9, v10, :cond_1b

    .line 333
    .line 334
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredHeight()I

    .line 335
    .line 336
    .line 337
    move-result v9

    .line 338
    invoke-virtual {v1}, Lw/e;->k()I

    .line 339
    .line 340
    .line 341
    move-result v10

    .line 342
    if-ne v9, v10, :cond_1b

    .line 343
    .line 344
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredHeight()I

    .line 345
    .line 346
    .line 347
    move-result v9

    .line 348
    invoke-virtual {v8}, Lw/e;->k()I

    .line 349
    .line 350
    .line 351
    move-result v8

    .line 352
    if-ge v9, v8, :cond_1b

    .line 353
    .line 354
    invoke-virtual {v11}, Landroid/view/View;->getBaseline()I

    .line 355
    .line 356
    .line 357
    move-result v8

    .line 358
    iget v9, v1, Lw/e;->b0:I

    .line 359
    .line 360
    if-ne v8, v9, :cond_1b

    .line 361
    .line 362
    invoke-virtual {v1}, Lw/e;->z()Z

    .line 363
    .line 364
    .line 365
    move-result v8

    .line 366
    if-nez v8, :cond_1b

    .line 367
    .line 368
    iget v8, v1, Lw/e;->G:I

    .line 369
    .line 370
    invoke-virtual {v1}, Lw/e;->q()I

    .line 371
    .line 372
    .line 373
    move-result v9

    .line 374
    invoke-static {v8, v7, v9}, Landroidx/constraintlayout/widget/e;->a(III)Z

    .line 375
    .line 376
    .line 377
    move-result v8

    .line 378
    if-eqz v8, :cond_1b

    .line 379
    .line 380
    iget v8, v1, Lw/e;->H:I

    .line 381
    .line 382
    invoke-virtual {v1}, Lw/e;->k()I

    .line 383
    .line 384
    .line 385
    move-result v9

    .line 386
    invoke-static {v8, v5, v9}, Landroidx/constraintlayout/widget/e;->a(III)Z

    .line 387
    .line 388
    .line 389
    move-result v8

    .line 390
    if-eqz v8, :cond_1b

    .line 391
    .line 392
    invoke-virtual {v1}, Lw/e;->q()I

    .line 393
    .line 394
    .line 395
    move-result v3

    .line 396
    iput v3, v2, Lx/b;->e:I

    .line 397
    .line 398
    invoke-virtual {v1}, Lw/e;->k()I

    .line 399
    .line 400
    .line 401
    move-result v3

    .line 402
    iput v3, v2, Lx/b;->f:I

    .line 403
    .line 404
    iget v1, v1, Lw/e;->b0:I

    .line 405
    .line 406
    iput v1, v2, Lx/b;->g:I

    .line 407
    .line 408
    return-void

    .line 409
    :cond_1b
    sget-object v8, Lw/d;->m:Lw/d;

    .line 410
    .line 411
    if-ne v4, v8, :cond_1c

    .line 412
    .line 413
    const/4 v9, 0x1

    .line 414
    goto :goto_a

    .line 415
    :cond_1c
    const/4 v9, 0x0

    .line 416
    :goto_a
    if-ne v6, v8, :cond_1d

    .line 417
    .line 418
    const/4 v8, 0x1

    .line 419
    goto :goto_b

    .line 420
    :cond_1d
    const/4 v8, 0x0

    .line 421
    :goto_b
    sget-object v10, Lw/d;->n:Lw/d;

    .line 422
    .line 423
    sget-object v12, Lw/d;->k:Lw/d;

    .line 424
    .line 425
    if-eq v6, v10, :cond_1f

    .line 426
    .line 427
    if-ne v6, v12, :cond_1e

    .line 428
    .line 429
    goto :goto_c

    .line 430
    :cond_1e
    const/4 v6, 0x0

    .line 431
    goto :goto_d

    .line 432
    :cond_1f
    :goto_c
    const/4 v6, 0x1

    .line 433
    :goto_d
    if-eq v4, v10, :cond_21

    .line 434
    .line 435
    if-ne v4, v12, :cond_20

    .line 436
    .line 437
    goto :goto_e

    .line 438
    :cond_20
    const/4 v10, 0x0

    .line 439
    goto :goto_f

    .line 440
    :cond_21
    :goto_e
    const/4 v10, 0x1

    .line 441
    :goto_f
    const/4 v4, 0x0

    .line 442
    if-eqz v9, :cond_22

    .line 443
    .line 444
    iget v12, v1, Lw/e;->X:F

    .line 445
    .line 446
    cmpl-float v12, v12, v4

    .line 447
    .line 448
    if-lez v12, :cond_22

    .line 449
    .line 450
    const/4 v12, 0x1

    .line 451
    goto :goto_10

    .line 452
    :cond_22
    const/4 v12, 0x0

    .line 453
    :goto_10
    if-eqz v8, :cond_23

    .line 454
    .line 455
    iget v13, v1, Lw/e;->X:F

    .line 456
    .line 457
    cmpl-float v4, v13, v4

    .line 458
    .line 459
    if-lez v4, :cond_23

    .line 460
    .line 461
    const/4 v4, 0x1

    .line 462
    goto :goto_11

    .line 463
    :cond_23
    const/4 v4, 0x0

    .line 464
    :goto_11
    if-nez v11, :cond_24

    .line 465
    .line 466
    :goto_12
    return-void

    .line 467
    :cond_24
    invoke-virtual {v11}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 468
    .line 469
    .line 470
    move-result-object v13

    .line 471
    check-cast v13, Landroidx/constraintlayout/widget/d;

    .line 472
    .line 473
    iget v14, v2, Lx/b;->j:I

    .line 474
    .line 475
    const/4 v15, 0x1

    .line 476
    if-eq v14, v15, :cond_26

    .line 477
    .line 478
    const/4 v15, 0x2

    .line 479
    if-eq v14, v15, :cond_26

    .line 480
    .line 481
    if-eqz v9, :cond_26

    .line 482
    .line 483
    iget v9, v1, Lw/e;->r:I

    .line 484
    .line 485
    if-nez v9, :cond_26

    .line 486
    .line 487
    if-eqz v8, :cond_26

    .line 488
    .line 489
    iget v8, v1, Lw/e;->s:I

    .line 490
    .line 491
    if-eqz v8, :cond_25

    .line 492
    .line 493
    goto :goto_13

    .line 494
    :cond_25
    move-object/from16 v16, v3

    .line 495
    .line 496
    const/4 v0, 0x0

    .line 497
    const/4 v5, -0x1

    .line 498
    const/4 v8, 0x0

    .line 499
    const/4 v14, 0x0

    .line 500
    const/4 v15, 0x0

    .line 501
    goto/16 :goto_19

    .line 502
    .line 503
    :cond_26
    :goto_13
    invoke-virtual {v11, v7, v5}, Landroid/view/View;->measure(II)V

    .line 504
    .line 505
    .line 506
    iput v7, v1, Lw/e;->G:I

    .line 507
    .line 508
    iput v5, v1, Lw/e;->H:I

    .line 509
    .line 510
    const/4 v8, 0x0

    .line 511
    iput-boolean v8, v1, Lw/e;->g:Z

    .line 512
    .line 513
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 514
    .line 515
    .line 516
    move-result v8

    .line 517
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredHeight()I

    .line 518
    .line 519
    .line 520
    move-result v9

    .line 521
    invoke-virtual {v11}, Landroid/view/View;->getBaseline()I

    .line 522
    .line 523
    .line 524
    move-result v14

    .line 525
    iget v15, v1, Lw/e;->u:I

    .line 526
    .line 527
    if-lez v15, :cond_27

    .line 528
    .line 529
    invoke-static {v15, v8}, Ljava/lang/Math;->max(II)I

    .line 530
    .line 531
    .line 532
    move-result v15

    .line 533
    goto :goto_14

    .line 534
    :cond_27
    move v15, v8

    .line 535
    :goto_14
    iget v0, v1, Lw/e;->v:I

    .line 536
    .line 537
    if-lez v0, :cond_28

    .line 538
    .line 539
    invoke-static {v0, v15}, Ljava/lang/Math;->min(II)I

    .line 540
    .line 541
    .line 542
    move-result v15

    .line 543
    :cond_28
    iget v0, v1, Lw/e;->x:I

    .line 544
    .line 545
    if-lez v0, :cond_29

    .line 546
    .line 547
    invoke-static {v0, v9}, Ljava/lang/Math;->max(II)I

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    :goto_15
    move-object/from16 v16, v3

    .line 552
    .line 553
    goto :goto_16

    .line 554
    :cond_29
    move v0, v9

    .line 555
    goto :goto_15

    .line 556
    :goto_16
    iget v3, v1, Lw/e;->y:I

    .line 557
    .line 558
    if-lez v3, :cond_2a

    .line 559
    .line 560
    invoke-static {v3, v0}, Ljava/lang/Math;->min(II)I

    .line 561
    .line 562
    .line 563
    move-result v0

    .line 564
    :cond_2a
    invoke-static/range {v16 .. v16}, Landroidx/constraintlayout/widget/ConstraintLayout;->access$100(Landroidx/constraintlayout/widget/ConstraintLayout;)I

    .line 565
    .line 566
    .line 567
    move-result v3

    .line 568
    move/from16 v17, v4

    .line 569
    .line 570
    const/4 v4, 0x1

    .line 571
    invoke-static {v3, v4}, Lw/j;->c(II)Z

    .line 572
    .line 573
    .line 574
    move-result v3

    .line 575
    if-nez v3, :cond_2c

    .line 576
    .line 577
    const/high16 v3, 0x3f000000    # 0.5f

    .line 578
    .line 579
    if-eqz v12, :cond_2b

    .line 580
    .line 581
    if-eqz v6, :cond_2b

    .line 582
    .line 583
    iget v4, v1, Lw/e;->X:F

    .line 584
    .line 585
    int-to-float v6, v0

    .line 586
    mul-float v6, v6, v4

    .line 587
    .line 588
    add-float/2addr v6, v3

    .line 589
    float-to-int v3, v6

    .line 590
    move v15, v3

    .line 591
    goto :goto_17

    .line 592
    :cond_2b
    if-eqz v17, :cond_2c

    .line 593
    .line 594
    if-eqz v10, :cond_2c

    .line 595
    .line 596
    iget v0, v1, Lw/e;->X:F

    .line 597
    .line 598
    int-to-float v4, v15

    .line 599
    div-float/2addr v4, v0

    .line 600
    add-float/2addr v4, v3

    .line 601
    float-to-int v0, v4

    .line 602
    :cond_2c
    :goto_17
    if-ne v8, v15, :cond_2e

    .line 603
    .line 604
    if-eq v9, v0, :cond_2d

    .line 605
    .line 606
    goto :goto_18

    .line 607
    :cond_2d
    const/4 v5, -0x1

    .line 608
    const/4 v8, 0x0

    .line 609
    goto :goto_19

    .line 610
    :cond_2e
    :goto_18
    const/high16 v12, 0x40000000    # 2.0f

    .line 611
    .line 612
    if-eq v8, v15, :cond_2f

    .line 613
    .line 614
    invoke-static {v15, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 615
    .line 616
    .line 617
    move-result v7

    .line 618
    :cond_2f
    if-eq v9, v0, :cond_30

    .line 619
    .line 620
    invoke-static {v0, v12}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 621
    .line 622
    .line 623
    move-result v5

    .line 624
    :cond_30
    invoke-virtual {v11, v7, v5}, Landroid/view/View;->measure(II)V

    .line 625
    .line 626
    .line 627
    iput v7, v1, Lw/e;->G:I

    .line 628
    .line 629
    iput v5, v1, Lw/e;->H:I

    .line 630
    .line 631
    const/4 v8, 0x0

    .line 632
    iput-boolean v8, v1, Lw/e;->g:Z

    .line 633
    .line 634
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 635
    .line 636
    .line 637
    move-result v0

    .line 638
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredHeight()I

    .line 639
    .line 640
    .line 641
    move-result v3

    .line 642
    invoke-virtual {v11}, Landroid/view/View;->getBaseline()I

    .line 643
    .line 644
    .line 645
    move-result v4

    .line 646
    move v15, v0

    .line 647
    move v0, v3

    .line 648
    move v14, v4

    .line 649
    const/4 v5, -0x1

    .line 650
    :goto_19
    if-eq v14, v5, :cond_31

    .line 651
    .line 652
    const/4 v10, 0x1

    .line 653
    goto :goto_1a

    .line 654
    :cond_31
    const/4 v10, 0x0

    .line 655
    :goto_1a
    iget v3, v2, Lx/b;->c:I

    .line 656
    .line 657
    if-ne v15, v3, :cond_33

    .line 658
    .line 659
    iget v3, v2, Lx/b;->d:I

    .line 660
    .line 661
    if-eq v0, v3, :cond_32

    .line 662
    .line 663
    goto :goto_1b

    .line 664
    :cond_32
    const/4 v5, 0x0

    .line 665
    goto :goto_1c

    .line 666
    :cond_33
    :goto_1b
    const/4 v5, 0x1

    .line 667
    :goto_1c
    iput-boolean v5, v2, Lx/b;->i:Z

    .line 668
    .line 669
    iget-boolean v3, v13, Landroidx/constraintlayout/widget/d;->c0:Z

    .line 670
    .line 671
    if-eqz v3, :cond_34

    .line 672
    .line 673
    const/4 v10, 0x1

    .line 674
    :cond_34
    if-eqz v10, :cond_35

    .line 675
    .line 676
    const/4 v5, -0x1

    .line 677
    if-eq v14, v5, :cond_35

    .line 678
    .line 679
    iget v1, v1, Lw/e;->b0:I

    .line 680
    .line 681
    if-eq v1, v14, :cond_35

    .line 682
    .line 683
    const/4 v4, 0x1

    .line 684
    iput-boolean v4, v2, Lx/b;->i:Z

    .line 685
    .line 686
    :cond_35
    iput v15, v2, Lx/b;->e:I

    .line 687
    .line 688
    iput v0, v2, Lx/b;->f:I

    .line 689
    .line 690
    iput-boolean v10, v2, Lx/b;->h:Z

    .line 691
    .line 692
    iput v14, v2, Lx/b;->g:I

    .line 693
    .line 694
    invoke-static/range {v16 .. v16}, Landroidx/constraintlayout/widget/ConstraintLayout;->access$000(Landroidx/constraintlayout/widget/ConstraintLayout;)Lu/d;

    .line 695
    .line 696
    .line 697
    return-void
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
