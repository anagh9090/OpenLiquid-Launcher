.class public final Landroidx/constraintlayout/motion/widget/p;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:[Landroidx/constraintlayout/motion/widget/m;

.field public B:I

.field public C:I

.field public D:Landroid/view/View;

.field public E:I

.field public F:F

.field public G:Landroid/view/animation/Interpolator;

.field public H:Z

.field public final a:Landroid/graphics/Rect;

.field public final b:Landroid/view/View;

.field public final c:I

.field public d:Z

.field public e:I

.field public final f:Landroidx/constraintlayout/motion/widget/A;

.field public final g:Landroidx/constraintlayout/motion/widget/A;

.field public final h:Landroidx/constraintlayout/motion/widget/n;

.field public final i:Landroidx/constraintlayout/motion/widget/n;

.field public j:[Lc2/a;

.field public k:Lv/b;

.field public l:F

.field public m:F

.field public n:F

.field public o:[I

.field public p:[D

.field public q:[D

.field public r:[Ljava/lang/String;

.field public s:[I

.field public final t:[F

.field public final u:Ljava/util/ArrayList;

.field public final v:[F

.field public final w:Ljava/util/ArrayList;

.field public x:Ljava/util/HashMap;

.field public y:Ljava/util/HashMap;

.field public z:Ljava/util/HashMap;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Landroidx/constraintlayout/motion/widget/p;->a:Landroid/graphics/Rect;

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/p;->d:Z

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    iput v1, p0, Landroidx/constraintlayout/motion/widget/p;->e:I

    .line 16
    .line 17
    new-instance v2, Landroidx/constraintlayout/motion/widget/A;

    .line 18
    .line 19
    invoke-direct {v2}, Landroidx/constraintlayout/motion/widget/A;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 23
    .line 24
    new-instance v2, Landroidx/constraintlayout/motion/widget/A;

    .line 25
    .line 26
    invoke-direct {v2}, Landroidx/constraintlayout/motion/widget/A;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/p;->g:Landroidx/constraintlayout/motion/widget/A;

    .line 30
    .line 31
    new-instance v2, Landroidx/constraintlayout/motion/widget/n;

    .line 32
    .line 33
    invoke-direct {v2}, Landroidx/constraintlayout/motion/widget/n;-><init>()V

    .line 34
    .line 35
    .line 36
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/p;->h:Landroidx/constraintlayout/motion/widget/n;

    .line 37
    .line 38
    new-instance v2, Landroidx/constraintlayout/motion/widget/n;

    .line 39
    .line 40
    invoke-direct {v2}, Landroidx/constraintlayout/motion/widget/n;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v2, p0, Landroidx/constraintlayout/motion/widget/p;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 44
    .line 45
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 46
    .line 47
    iput v2, p0, Landroidx/constraintlayout/motion/widget/p;->l:F

    .line 48
    .line 49
    const/4 v3, 0x0

    .line 50
    iput v3, p0, Landroidx/constraintlayout/motion/widget/p;->m:F

    .line 51
    .line 52
    const/high16 v3, 0x3f800000    # 1.0f

    .line 53
    .line 54
    iput v3, p0, Landroidx/constraintlayout/motion/widget/p;->n:F

    .line 55
    .line 56
    const/4 v3, 0x4

    .line 57
    new-array v3, v3, [F

    .line 58
    .line 59
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/p;->t:[F

    .line 60
    .line 61
    new-instance v3, Ljava/util/ArrayList;

    .line 62
    .line 63
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 64
    .line 65
    .line 66
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/p;->u:Ljava/util/ArrayList;

    .line 67
    .line 68
    const/4 v3, 0x1

    .line 69
    new-array v3, v3, [F

    .line 70
    .line 71
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/p;->v:[F

    .line 72
    .line 73
    new-instance v3, Ljava/util/ArrayList;

    .line 74
    .line 75
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 76
    .line 77
    .line 78
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/p;->w:Ljava/util/ArrayList;

    .line 79
    .line 80
    iput v1, p0, Landroidx/constraintlayout/motion/widget/p;->B:I

    .line 81
    .line 82
    iput v1, p0, Landroidx/constraintlayout/motion/widget/p;->C:I

    .line 83
    .line 84
    const/4 v3, 0x0

    .line 85
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/p;->D:Landroid/view/View;

    .line 86
    .line 87
    iput v1, p0, Landroidx/constraintlayout/motion/widget/p;->E:I

    .line 88
    .line 89
    iput v2, p0, Landroidx/constraintlayout/motion/widget/p;->F:F

    .line 90
    .line 91
    iput-object v3, p0, Landroidx/constraintlayout/motion/widget/p;->G:Landroid/view/animation/Interpolator;

    .line 92
    .line 93
    iput-boolean v0, p0, Landroidx/constraintlayout/motion/widget/p;->H:Z

    .line 94
    .line 95
    iput-object p1, p0, Landroidx/constraintlayout/motion/widget/p;->b:Landroid/view/View;

    .line 96
    .line 97
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iput v0, p0, Landroidx/constraintlayout/motion/widget/p;->c:I

    .line 102
    .line 103
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 104
    .line 105
    .line 106
    move-result-object p1

    .line 107
    instance-of v0, p1, Landroidx/constraintlayout/widget/d;

    .line 108
    .line 109
    if-eqz v0, :cond_0

    .line 110
    .line 111
    check-cast p1, Landroidx/constraintlayout/widget/d;

    .line 112
    .line 113
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    :cond_0
    return-void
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
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
.end method

.method public static g(Landroid/graphics/Rect;Landroid/graphics/Rect;III)V
    .locals 2

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    if-eq p2, v0, :cond_3

    .line 4
    .line 5
    if-eq p2, v1, :cond_2

    .line 6
    .line 7
    const/4 v0, 0x3

    .line 8
    if-eq p2, v0, :cond_1

    .line 9
    .line 10
    const/4 p4, 0x4

    .line 11
    if-eq p2, p4, :cond_0

    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    iget p2, p0, Landroid/graphics/Rect;->left:I

    .line 15
    .line 16
    iget p4, p0, Landroid/graphics/Rect;->right:I

    .line 17
    .line 18
    add-int/2addr p2, p4

    .line 19
    iget p4, p0, Landroid/graphics/Rect;->bottom:I

    .line 20
    .line 21
    iget v0, p0, Landroid/graphics/Rect;->top:I

    .line 22
    .line 23
    add-int/2addr p4, v0

    .line 24
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    add-int/2addr v0, p4

    .line 29
    div-int/2addr v0, v1

    .line 30
    sub-int/2addr p3, v0

    .line 31
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 32
    .line 33
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 34
    .line 35
    .line 36
    move-result p3

    .line 37
    sub-int/2addr p2, p3

    .line 38
    div-int/2addr p2, v1

    .line 39
    iput p2, p1, Landroid/graphics/Rect;->top:I

    .line 40
    .line 41
    iget p2, p1, Landroid/graphics/Rect;->left:I

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 44
    .line 45
    .line 46
    move-result p3

    .line 47
    add-int/2addr p3, p2

    .line 48
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 49
    .line 50
    iget p2, p1, Landroid/graphics/Rect;->top:I

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 53
    .line 54
    .line 55
    move-result p0

    .line 56
    add-int/2addr p0, p2

    .line 57
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 58
    .line 59
    return-void

    .line 60
    :cond_1
    iget p2, p0, Landroid/graphics/Rect;->left:I

    .line 61
    .line 62
    iget p3, p0, Landroid/graphics/Rect;->right:I

    .line 63
    .line 64
    add-int/2addr p2, p3

    .line 65
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 66
    .line 67
    .line 68
    move-result p3

    .line 69
    div-int/2addr p3, v1

    .line 70
    iget v0, p0, Landroid/graphics/Rect;->top:I

    .line 71
    .line 72
    add-int/2addr p3, v0

    .line 73
    div-int/lit8 v0, p2, 0x2

    .line 74
    .line 75
    sub-int/2addr p3, v0

    .line 76
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 79
    .line 80
    .line 81
    move-result p3

    .line 82
    add-int/2addr p3, p2

    .line 83
    div-int/2addr p3, v1

    .line 84
    sub-int/2addr p4, p3

    .line 85
    iput p4, p1, Landroid/graphics/Rect;->top:I

    .line 86
    .line 87
    iget p2, p1, Landroid/graphics/Rect;->left:I

    .line 88
    .line 89
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 90
    .line 91
    .line 92
    move-result p3

    .line 93
    add-int/2addr p3, p2

    .line 94
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 95
    .line 96
    iget p2, p1, Landroid/graphics/Rect;->top:I

    .line 97
    .line 98
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 99
    .line 100
    .line 101
    move-result p0

    .line 102
    add-int/2addr p0, p2

    .line 103
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 104
    .line 105
    return-void

    .line 106
    :cond_2
    iget p2, p0, Landroid/graphics/Rect;->left:I

    .line 107
    .line 108
    iget p4, p0, Landroid/graphics/Rect;->right:I

    .line 109
    .line 110
    add-int/2addr p2, p4

    .line 111
    iget p4, p0, Landroid/graphics/Rect;->top:I

    .line 112
    .line 113
    iget v0, p0, Landroid/graphics/Rect;->bottom:I

    .line 114
    .line 115
    add-int/2addr p4, v0

    .line 116
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    add-int/2addr v0, p4

    .line 121
    div-int/2addr v0, v1

    .line 122
    sub-int/2addr p3, v0

    .line 123
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 124
    .line 125
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 126
    .line 127
    .line 128
    move-result p3

    .line 129
    sub-int/2addr p2, p3

    .line 130
    div-int/2addr p2, v1

    .line 131
    iput p2, p1, Landroid/graphics/Rect;->top:I

    .line 132
    .line 133
    iget p2, p1, Landroid/graphics/Rect;->left:I

    .line 134
    .line 135
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 136
    .line 137
    .line 138
    move-result p3

    .line 139
    add-int/2addr p3, p2

    .line 140
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 141
    .line 142
    iget p2, p1, Landroid/graphics/Rect;->top:I

    .line 143
    .line 144
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 145
    .line 146
    .line 147
    move-result p0

    .line 148
    add-int/2addr p0, p2

    .line 149
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 150
    .line 151
    return-void

    .line 152
    :cond_3
    iget p2, p0, Landroid/graphics/Rect;->left:I

    .line 153
    .line 154
    iget p3, p0, Landroid/graphics/Rect;->right:I

    .line 155
    .line 156
    add-int/2addr p2, p3

    .line 157
    iget p3, p0, Landroid/graphics/Rect;->top:I

    .line 158
    .line 159
    iget v0, p0, Landroid/graphics/Rect;->bottom:I

    .line 160
    .line 161
    add-int/2addr p3, v0

    .line 162
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    sub-int/2addr p3, v0

    .line 167
    div-int/2addr p3, v1

    .line 168
    iput p3, p1, Landroid/graphics/Rect;->left:I

    .line 169
    .line 170
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 171
    .line 172
    .line 173
    move-result p3

    .line 174
    add-int/2addr p3, p2

    .line 175
    div-int/2addr p3, v1

    .line 176
    sub-int/2addr p4, p3

    .line 177
    iput p4, p1, Landroid/graphics/Rect;->top:I

    .line 178
    .line 179
    iget p2, p1, Landroid/graphics/Rect;->left:I

    .line 180
    .line 181
    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    .line 182
    .line 183
    .line 184
    move-result p3

    .line 185
    add-int/2addr p3, p2

    .line 186
    iput p3, p1, Landroid/graphics/Rect;->right:I

    .line 187
    .line 188
    iget p2, p1, Landroid/graphics/Rect;->top:I

    .line 189
    .line 190
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 191
    .line 192
    .line 193
    move-result p0

    .line 194
    add-int/2addr p0, p2

    .line 195
    iput p0, p1, Landroid/graphics/Rect;->bottom:I

    .line 196
    .line 197
    return-void
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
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
.end method


# virtual methods
.method public final a(F[F)F
    .locals 12

    .line 1
    const/4 v0, 0x0

    .line 2
    const/high16 v1, 0x3f800000    # 1.0f

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz p2, :cond_0

    .line 6
    .line 7
    aput v1, p2, v2

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    iget v3, p0, Landroidx/constraintlayout/motion/widget/p;->n:F

    .line 11
    .line 12
    float-to-double v4, v3

    .line 13
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 14
    .line 15
    cmpl-double v8, v4, v6

    .line 16
    .line 17
    if-eqz v8, :cond_2

    .line 18
    .line 19
    iget v4, p0, Landroidx/constraintlayout/motion/widget/p;->m:F

    .line 20
    .line 21
    cmpg-float v5, p1, v4

    .line 22
    .line 23
    if-gez v5, :cond_1

    .line 24
    .line 25
    const/4 p1, 0x0

    .line 26
    :cond_1
    cmpl-float v5, p1, v4

    .line 27
    .line 28
    if-lez v5, :cond_2

    .line 29
    .line 30
    float-to-double v8, p1

    .line 31
    cmpg-double v5, v8, v6

    .line 32
    .line 33
    if-gez v5, :cond_2

    .line 34
    .line 35
    sub-float/2addr p1, v4

    .line 36
    mul-float p1, p1, v3

    .line 37
    .line 38
    invoke-static {p1, v1}, Ljava/lang/Math;->min(FF)F

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    :cond_2
    :goto_0
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 43
    .line 44
    iget-object v3, v3, Landroidx/constraintlayout/motion/widget/A;->k:Lv/e;

    .line 45
    .line 46
    iget-object v4, p0, Landroidx/constraintlayout/motion/widget/p;->u:Ljava/util/ArrayList;

    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v5

    .line 52
    const/high16 v6, 0x7fc00000    # Float.NaN

    .line 53
    .line 54
    const/4 v7, 0x0

    .line 55
    :cond_3
    :goto_1
    if-ge v7, v5, :cond_5

    .line 56
    .line 57
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 58
    .line 59
    .line 60
    move-result-object v8

    .line 61
    add-int/lit8 v7, v7, 0x1

    .line 62
    .line 63
    check-cast v8, Landroidx/constraintlayout/motion/widget/A;

    .line 64
    .line 65
    iget-object v9, v8, Landroidx/constraintlayout/motion/widget/A;->k:Lv/e;

    .line 66
    .line 67
    if-eqz v9, :cond_3

    .line 68
    .line 69
    iget v10, v8, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 70
    .line 71
    cmpg-float v11, v10, p1

    .line 72
    .line 73
    if-gez v11, :cond_4

    .line 74
    .line 75
    move-object v3, v9

    .line 76
    move v0, v10

    .line 77
    goto :goto_1

    .line 78
    :cond_4
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    if-eqz v9, :cond_3

    .line 83
    .line 84
    iget v6, v8, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_5
    if-eqz v3, :cond_7

    .line 88
    .line 89
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 90
    .line 91
    .line 92
    move-result v4

    .line 93
    if-eqz v4, :cond_6

    .line 94
    .line 95
    goto :goto_2

    .line 96
    :cond_6
    move v1, v6

    .line 97
    :goto_2
    sub-float/2addr p1, v0

    .line 98
    sub-float/2addr v1, v0

    .line 99
    div-float/2addr p1, v1

    .line 100
    float-to-double v4, p1

    .line 101
    invoke-virtual {v3, v4, v5}, Lv/e;->a(D)D

    .line 102
    .line 103
    .line 104
    move-result-wide v6

    .line 105
    double-to-float p1, v6

    .line 106
    mul-float p1, p1, v1

    .line 107
    .line 108
    add-float/2addr p1, v0

    .line 109
    if-eqz p2, :cond_7

    .line 110
    .line 111
    invoke-virtual {v3, v4, v5}, Lv/e;->b(D)D

    .line 112
    .line 113
    .line 114
    move-result-wide v0

    .line 115
    double-to-float v0, v0

    .line 116
    aput v0, p2, v2

    .line 117
    .line 118
    :cond_7
    return p1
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
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
.end method

.method public final b(D[F[F)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-wide/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v3, p4

    .line 6
    .line 7
    const/4 v4, 0x4

    .line 8
    new-array v5, v4, [D

    .line 9
    .line 10
    new-array v6, v4, [D

    .line 11
    .line 12
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 13
    .line 14
    const/4 v8, 0x0

    .line 15
    aget-object v7, v7, v8

    .line 16
    .line 17
    invoke-virtual {v7, v1, v2, v5}, Lc2/a;->x(D[D)V

    .line 18
    .line 19
    .line 20
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 21
    .line 22
    aget-object v7, v7, v8

    .line 23
    .line 24
    invoke-virtual {v7, v1, v2, v6}, Lc2/a;->A(D[D)V

    .line 25
    .line 26
    .line 27
    const/4 v7, 0x0

    .line 28
    invoke-static {v3, v7}, Ljava/util/Arrays;->fill([FF)V

    .line 29
    .line 30
    .line 31
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 32
    .line 33
    iget-object v10, v0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 34
    .line 35
    iget v11, v10, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 36
    .line 37
    iget v12, v10, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 38
    .line 39
    iget v13, v10, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 40
    .line 41
    iget v14, v10, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 42
    .line 43
    const/4 v8, 0x0

    .line 44
    const/4 v15, 0x0

    .line 45
    const/16 v16, 0x0

    .line 46
    .line 47
    const/16 v17, 0x0

    .line 48
    .line 49
    const/16 v18, 0x0

    .line 50
    .line 51
    const/16 v19, 0x0

    .line 52
    .line 53
    :goto_0
    array-length v4, v9

    .line 54
    if-ge v15, v4, :cond_4

    .line 55
    .line 56
    aget-wide v0, v5, v15

    .line 57
    .line 58
    double-to-float v0, v0

    .line 59
    aget-wide v2, v6, v15

    .line 60
    .line 61
    double-to-float v2, v2

    .line 62
    aget v3, v9, v15

    .line 63
    .line 64
    const/4 v4, 0x1

    .line 65
    if-eq v3, v4, :cond_3

    .line 66
    .line 67
    const/4 v1, 0x2

    .line 68
    if-eq v3, v1, :cond_2

    .line 69
    .line 70
    const/4 v1, 0x3

    .line 71
    if-eq v3, v1, :cond_1

    .line 72
    .line 73
    const/4 v1, 0x4

    .line 74
    if-eq v3, v1, :cond_0

    .line 75
    .line 76
    goto :goto_1

    .line 77
    :cond_0
    move v14, v0

    .line 78
    move/from16 v19, v2

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_1
    const/4 v1, 0x4

    .line 82
    move v13, v0

    .line 83
    move/from16 v17, v2

    .line 84
    .line 85
    goto :goto_1

    .line 86
    :cond_2
    const/4 v1, 0x4

    .line 87
    move v12, v0

    .line 88
    move v8, v2

    .line 89
    goto :goto_1

    .line 90
    :cond_3
    const/4 v1, 0x4

    .line 91
    move v11, v0

    .line 92
    move v7, v2

    .line 93
    :goto_1
    add-int/lit8 v15, v15, 0x1

    .line 94
    .line 95
    move-object/from16 v0, p0

    .line 96
    .line 97
    move-wide/from16 v1, p1

    .line 98
    .line 99
    move-object/from16 v3, p4

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_4
    const/high16 v0, 0x40000000    # 2.0f

    .line 103
    .line 104
    div-float v17, v17, v0

    .line 105
    .line 106
    add-float v17, v17, v7

    .line 107
    .line 108
    div-float v19, v19, v0

    .line 109
    .line 110
    add-float v19, v19, v8

    .line 111
    .line 112
    iget-object v1, v10, Landroidx/constraintlayout/motion/widget/A;->w:Landroidx/constraintlayout/motion/widget/p;

    .line 113
    .line 114
    if-eqz v1, :cond_5

    .line 115
    .line 116
    const/4 v2, 0x2

    .line 117
    new-array v3, v2, [F

    .line 118
    .line 119
    new-array v2, v2, [F

    .line 120
    .line 121
    move-wide/from16 v4, p1

    .line 122
    .line 123
    invoke-virtual {v1, v4, v5, v3, v2}, Landroidx/constraintlayout/motion/widget/p;->b(D[F[F)V

    .line 124
    .line 125
    .line 126
    aget v1, v3, v18

    .line 127
    .line 128
    const/16 v21, 0x1

    .line 129
    .line 130
    aget v3, v3, v21

    .line 131
    .line 132
    aget v4, v2, v18

    .line 133
    .line 134
    aget v2, v2, v21

    .line 135
    .line 136
    float-to-double v5, v1

    .line 137
    float-to-double v9, v11

    .line 138
    float-to-double v11, v12

    .line 139
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 140
    .line 141
    .line 142
    move-result-wide v19

    .line 143
    mul-double v19, v19, v9

    .line 144
    .line 145
    add-double v19, v19, v5

    .line 146
    .line 147
    div-float v1, v13, v0

    .line 148
    .line 149
    float-to-double v5, v1

    .line 150
    sub-double v5, v19, v5

    .line 151
    .line 152
    double-to-float v1, v5

    .line 153
    float-to-double v5, v3

    .line 154
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 155
    .line 156
    .line 157
    move-result-wide v19

    .line 158
    mul-double v19, v19, v9

    .line 159
    .line 160
    sub-double v5, v5, v19

    .line 161
    .line 162
    div-float v3, v14, v0

    .line 163
    .line 164
    float-to-double v9, v3

    .line 165
    sub-double/2addr v5, v9

    .line 166
    double-to-float v3, v5

    .line 167
    float-to-double v4, v4

    .line 168
    float-to-double v6, v7

    .line 169
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 170
    .line 171
    .line 172
    move-result-wide v9

    .line 173
    mul-double v9, v9, v6

    .line 174
    .line 175
    add-double/2addr v9, v4

    .line 176
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 177
    .line 178
    .line 179
    move-result-wide v4

    .line 180
    move/from16 v17, v1

    .line 181
    .line 182
    const/high16 v15, 0x40000000    # 2.0f

    .line 183
    .line 184
    float-to-double v0, v8

    .line 185
    mul-double v4, v4, v0

    .line 186
    .line 187
    add-double/2addr v4, v9

    .line 188
    double-to-float v4, v4

    .line 189
    float-to-double v8, v2

    .line 190
    invoke-static {v11, v12}, Ljava/lang/Math;->cos(D)D

    .line 191
    .line 192
    .line 193
    move-result-wide v19

    .line 194
    mul-double v19, v19, v6

    .line 195
    .line 196
    sub-double v8, v8, v19

    .line 197
    .line 198
    invoke-static {v11, v12}, Ljava/lang/Math;->sin(D)D

    .line 199
    .line 200
    .line 201
    move-result-wide v5

    .line 202
    mul-double v5, v5, v0

    .line 203
    .line 204
    add-double/2addr v5, v8

    .line 205
    double-to-float v0, v5

    .line 206
    move/from16 v19, v0

    .line 207
    .line 208
    move v12, v3

    .line 209
    move/from16 v11, v17

    .line 210
    .line 211
    move/from16 v17, v4

    .line 212
    .line 213
    goto :goto_2

    .line 214
    :cond_5
    const/high16 v15, 0x40000000    # 2.0f

    .line 215
    .line 216
    :goto_2
    div-float/2addr v13, v15

    .line 217
    add-float/2addr v13, v11

    .line 218
    add-float v13, v13, v16

    .line 219
    .line 220
    aput v13, p3, v18

    .line 221
    .line 222
    div-float/2addr v14, v15

    .line 223
    add-float/2addr v14, v12

    .line 224
    add-float v14, v14, v16

    .line 225
    .line 226
    const/16 v21, 0x1

    .line 227
    .line 228
    aput v14, p3, v21

    .line 229
    .line 230
    aput v17, p4, v18

    .line 231
    .line 232
    aput v19, p4, v21

    .line 233
    .line 234
    return-void
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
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
.end method

.method public final c(FFF[F)V
    .locals 11

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/p;->v:[F

    .line 2
    .line 3
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/motion/widget/p;->a(F[F)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_3

    .line 11
    .line 12
    aget-object v1, v1, v2

    .line 13
    .line 14
    float-to-double v3, p1

    .line 15
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 16
    .line 17
    invoke-virtual {v1, v3, v4, p1}, Lc2/a;->A(D[D)V

    .line 18
    .line 19
    .line 20
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 21
    .line 22
    aget-object p1, p1, v2

    .line 23
    .line 24
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 25
    .line 26
    invoke-virtual {p1, v3, v4, v1}, Lc2/a;->x(D[D)V

    .line 27
    .line 28
    .line 29
    aget p1, v0, v2

    .line 30
    .line 31
    :goto_0
    iget-object v9, p0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 32
    .line 33
    array-length v0, v9

    .line 34
    if-ge v2, v0, :cond_0

    .line 35
    .line 36
    aget-wide v0, v9, v2

    .line 37
    .line 38
    float-to-double v5, p1

    .line 39
    mul-double v0, v0, v5

    .line 40
    .line 41
    aput-wide v0, v9, v2

    .line 42
    .line 43
    add-int/lit8 v2, v2, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/p;->k:Lv/b;

    .line 47
    .line 48
    if-eqz p1, :cond_2

    .line 49
    .line 50
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 51
    .line 52
    array-length v1, v0

    .line 53
    if-lez v1, :cond_1

    .line 54
    .line 55
    invoke-virtual {p1, v3, v4, v0}, Lv/b;->x(D[D)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/p;->k:Lv/b;

    .line 59
    .line 60
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 61
    .line 62
    invoke-virtual {p1, v3, v4, v0}, Lv/b;->A(D[D)V

    .line 63
    .line 64
    .line 65
    iget-object v8, p0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 66
    .line 67
    iget-object v9, p0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 68
    .line 69
    iget-object v10, p0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 70
    .line 71
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 72
    .line 73
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    .line 75
    .line 76
    move v5, p2

    .line 77
    move v6, p3

    .line 78
    move-object v7, p4

    .line 79
    invoke-static/range {v5 .. v10}, Landroidx/constraintlayout/motion/widget/A;->e(FF[F[I[D[D)V

    .line 80
    .line 81
    .line 82
    :cond_1
    return-void

    .line 83
    :cond_2
    move v5, p2

    .line 84
    move v6, p3

    .line 85
    move-object v7, p4

    .line 86
    iget-object v8, p0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 87
    .line 88
    iget-object v10, p0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 89
    .line 90
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 91
    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    invoke-static/range {v5 .. v10}, Landroidx/constraintlayout/motion/widget/A;->e(FF[F[I[D[D)V

    .line 96
    .line 97
    .line 98
    return-void

    .line 99
    :cond_3
    move v5, p2

    .line 100
    move v6, p3

    .line 101
    move-object v7, p4

    .line 102
    iget-object p1, p0, Landroidx/constraintlayout/motion/widget/p;->g:Landroidx/constraintlayout/motion/widget/A;

    .line 103
    .line 104
    iget p2, p1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 105
    .line 106
    iget-object p3, p0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 107
    .line 108
    iget p4, p3, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 109
    .line 110
    sub-float/2addr p2, p4

    .line 111
    iget p4, p1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 112
    .line 113
    iget v0, p3, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 114
    .line 115
    sub-float/2addr p4, v0

    .line 116
    iget v0, p1, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 117
    .line 118
    iget v1, p3, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 119
    .line 120
    sub-float/2addr v0, v1

    .line 121
    iget p1, p1, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 122
    .line 123
    iget p3, p3, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 124
    .line 125
    sub-float/2addr p1, p3

    .line 126
    add-float/2addr v0, p2

    .line 127
    add-float/2addr p1, p4

    .line 128
    const/high16 p3, 0x3f800000    # 1.0f

    .line 129
    .line 130
    sub-float v1, p3, v5

    .line 131
    .line 132
    mul-float v1, v1, p2

    .line 133
    .line 134
    mul-float v0, v0, v5

    .line 135
    .line 136
    add-float/2addr v0, v1

    .line 137
    aput v0, v7, v2

    .line 138
    .line 139
    sub-float/2addr p3, v6

    .line 140
    mul-float p3, p3, p4

    .line 141
    .line 142
    mul-float p1, p1, v6

    .line 143
    .line 144
    add-float/2addr p1, p3

    .line 145
    const/4 p2, 0x1

    .line 146
    aput p1, v7, p2

    .line 147
    .line 148
    return-void
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
.end method

.method public final d()F
    .locals 23

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    new-array v7, v1, [F

    .line 5
    .line 6
    const/16 v1, 0x63

    .line 7
    .line 8
    int-to-float v1, v1

    .line 9
    const/high16 v9, 0x3f800000    # 1.0f

    .line 10
    .line 11
    div-float v1, v9, v1

    .line 12
    .line 13
    const-wide/16 v2, 0x0

    .line 14
    .line 15
    move-wide v12, v2

    .line 16
    move-wide v14, v12

    .line 17
    const/4 v2, 0x0

    .line 18
    const/16 v16, 0x0

    .line 19
    .line 20
    :goto_0
    const/16 v3, 0x64

    .line 21
    .line 22
    if-ge v2, v3, :cond_6

    .line 23
    .line 24
    int-to-float v3, v2

    .line 25
    mul-float v3, v3, v1

    .line 26
    .line 27
    float-to-double v4, v3

    .line 28
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 29
    .line 30
    iget-object v6, v6, Landroidx/constraintlayout/motion/widget/A;->k:Lv/e;

    .line 31
    .line 32
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/p;->u:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 35
    .line 36
    .line 37
    move-result v9

    .line 38
    const/high16 v17, 0x7fc00000    # Float.NaN

    .line 39
    .line 40
    const/4 v10, 0x0

    .line 41
    const/16 v18, 0x0

    .line 42
    .line 43
    :goto_1
    if-ge v10, v9, :cond_2

    .line 44
    .line 45
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    move-result-object v19

    .line 49
    add-int/lit8 v10, v10, 0x1

    .line 50
    .line 51
    const/16 v20, 0x0

    .line 52
    .line 53
    move-object/from16 v11, v19

    .line 54
    .line 55
    check-cast v11, Landroidx/constraintlayout/motion/widget/A;

    .line 56
    .line 57
    move/from16 v19, v1

    .line 58
    .line 59
    iget-object v1, v11, Landroidx/constraintlayout/motion/widget/A;->k:Lv/e;

    .line 60
    .line 61
    if-eqz v1, :cond_1

    .line 62
    .line 63
    move-object/from16 v21, v1

    .line 64
    .line 65
    iget v1, v11, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 66
    .line 67
    cmpg-float v22, v1, v3

    .line 68
    .line 69
    if-gez v22, :cond_0

    .line 70
    .line 71
    move/from16 v18, v1

    .line 72
    .line 73
    move-object/from16 v6, v21

    .line 74
    .line 75
    goto :goto_2

    .line 76
    :cond_0
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->isNaN(F)Z

    .line 77
    .line 78
    .line 79
    move-result v1

    .line 80
    if-eqz v1, :cond_1

    .line 81
    .line 82
    iget v1, v11, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 83
    .line 84
    move/from16 v17, v1

    .line 85
    .line 86
    :cond_1
    :goto_2
    move/from16 v1, v19

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_2
    move/from16 v19, v1

    .line 90
    .line 91
    const/16 v20, 0x0

    .line 92
    .line 93
    if-eqz v6, :cond_4

    .line 94
    .line 95
    invoke-static/range {v17 .. v17}, Ljava/lang/Float;->isNaN(F)Z

    .line 96
    .line 97
    .line 98
    move-result v1

    .line 99
    if-eqz v1, :cond_3

    .line 100
    .line 101
    const/high16 v17, 0x3f800000    # 1.0f

    .line 102
    .line 103
    :cond_3
    sub-float v3, v3, v18

    .line 104
    .line 105
    sub-float v17, v17, v18

    .line 106
    .line 107
    div-float v3, v3, v17

    .line 108
    .line 109
    float-to-double v3, v3

    .line 110
    invoke-virtual {v6, v3, v4}, Lv/e;->a(D)D

    .line 111
    .line 112
    .line 113
    move-result-wide v3

    .line 114
    double-to-float v1, v3

    .line 115
    mul-float v1, v1, v17

    .line 116
    .line 117
    add-float v1, v1, v18

    .line 118
    .line 119
    float-to-double v4, v1

    .line 120
    :cond_4
    move-wide v3, v4

    .line 121
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 122
    .line 123
    aget-object v1, v1, v20

    .line 124
    .line 125
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 126
    .line 127
    invoke-virtual {v1, v3, v4, v5}, Lc2/a;->x(D[D)V

    .line 128
    .line 129
    .line 130
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 131
    .line 132
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 133
    .line 134
    const/4 v8, 0x0

    .line 135
    move v11, v2

    .line 136
    iget-object v2, v0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 137
    .line 138
    invoke-virtual/range {v2 .. v8}, Landroidx/constraintlayout/motion/widget/A;->c(D[I[D[FI)V

    .line 139
    .line 140
    .line 141
    const/4 v1, 0x1

    .line 142
    if-lez v11, :cond_5

    .line 143
    .line 144
    aget v2, v7, v1

    .line 145
    .line 146
    float-to-double v2, v2

    .line 147
    sub-double/2addr v14, v2

    .line 148
    aget v2, v7, v20

    .line 149
    .line 150
    float-to-double v2, v2

    .line 151
    sub-double/2addr v12, v2

    .line 152
    invoke-static {v14, v15, v12, v13}, Ljava/lang/Math;->hypot(DD)D

    .line 153
    .line 154
    .line 155
    move-result-wide v2

    .line 156
    double-to-float v2, v2

    .line 157
    add-float v16, v16, v2

    .line 158
    .line 159
    :cond_5
    aget v2, v7, v20

    .line 160
    .line 161
    float-to-double v12, v2

    .line 162
    aget v1, v7, v1

    .line 163
    .line 164
    float-to-double v14, v1

    .line 165
    add-int/lit8 v2, v11, 0x1

    .line 166
    .line 167
    move/from16 v1, v19

    .line 168
    .line 169
    const/high16 v9, 0x3f800000    # 1.0f

    .line 170
    .line 171
    goto/16 :goto_0

    .line 172
    .line 173
    :cond_6
    return v16
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
.end method

.method public final e(FJLandroid/view/View;Lv/f;)Z
    .locals 37

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v5, p4

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    move/from16 v2, p1

    .line 7
    .line 8
    invoke-virtual {v0, v2, v1}, Landroidx/constraintlayout/motion/widget/p;->a(F[F)F

    .line 9
    .line 10
    .line 11
    move-result v2

    .line 12
    iget v3, v0, Landroidx/constraintlayout/motion/widget/p;->E:I

    .line 13
    .line 14
    const/high16 v8, 0x3f800000    # 1.0f

    .line 15
    .line 16
    const/4 v9, -0x1

    .line 17
    if-eq v3, v9, :cond_3

    .line 18
    .line 19
    int-to-float v3, v3

    .line 20
    div-float v3, v8, v3

    .line 21
    .line 22
    div-float v4, v2, v3

    .line 23
    .line 24
    float-to-double v10, v4

    .line 25
    invoke-static {v10, v11}, Ljava/lang/Math;->floor(D)D

    .line 26
    .line 27
    .line 28
    move-result-wide v10

    .line 29
    double-to-float v4, v10

    .line 30
    mul-float v4, v4, v3

    .line 31
    .line 32
    rem-float/2addr v2, v3

    .line 33
    div-float/2addr v2, v3

    .line 34
    iget v6, v0, Landroidx/constraintlayout/motion/widget/p;->F:F

    .line 35
    .line 36
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 37
    .line 38
    .line 39
    move-result v6

    .line 40
    if-nez v6, :cond_0

    .line 41
    .line 42
    iget v6, v0, Landroidx/constraintlayout/motion/widget/p;->F:F

    .line 43
    .line 44
    add-float/2addr v2, v6

    .line 45
    rem-float/2addr v2, v8

    .line 46
    :cond_0
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->G:Landroid/view/animation/Interpolator;

    .line 47
    .line 48
    if-eqz v6, :cond_1

    .line 49
    .line 50
    invoke-interface {v6, v2}, Landroid/animation/TimeInterpolator;->getInterpolation(F)F

    .line 51
    .line 52
    .line 53
    move-result v2

    .line 54
    goto :goto_0

    .line 55
    :cond_1
    float-to-double v10, v2

    .line 56
    const-wide/high16 v12, 0x3fe0000000000000L    # 0.5

    .line 57
    .line 58
    cmpl-double v2, v10, v12

    .line 59
    .line 60
    if-lez v2, :cond_2

    .line 61
    .line 62
    const/high16 v2, 0x3f800000    # 1.0f

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_2
    const/4 v2, 0x0

    .line 66
    :goto_0
    mul-float v2, v2, v3

    .line 67
    .line 68
    add-float/2addr v2, v4

    .line 69
    :cond_3
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->y:Ljava/util/HashMap;

    .line 70
    .line 71
    if-eqz v3, :cond_4

    .line 72
    .line 73
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 74
    .line 75
    .line 76
    move-result-object v3

    .line 77
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 78
    .line 79
    .line 80
    move-result-object v3

    .line 81
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 82
    .line 83
    .line 84
    move-result v4

    .line 85
    if-eqz v4, :cond_4

    .line 86
    .line 87
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v4

    .line 91
    check-cast v4, Ly/k;

    .line 92
    .line 93
    invoke-virtual {v4, v5, v2}, Ly/k;->c(Landroid/view/View;F)V

    .line 94
    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_4
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->x:Ljava/util/HashMap;

    .line 98
    .line 99
    const/4 v10, 0x0

    .line 100
    if-eqz v3, :cond_7

    .line 101
    .line 102
    invoke-virtual {v3}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 103
    .line 104
    .line 105
    move-result-object v3

    .line 106
    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    move-object v12, v1

    .line 111
    const/4 v13, 0x0

    .line 112
    :goto_2
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 113
    .line 114
    .line 115
    move-result v1

    .line 116
    if-eqz v1, :cond_6

    .line 117
    .line 118
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    check-cast v1, Ly/q;

    .line 123
    .line 124
    instance-of v3, v1, Ly/o;

    .line 125
    .line 126
    if-eqz v3, :cond_5

    .line 127
    .line 128
    move-object v12, v1

    .line 129
    check-cast v12, Ly/o;

    .line 130
    .line 131
    goto :goto_2

    .line 132
    :cond_5
    move-wide/from16 v3, p2

    .line 133
    .line 134
    move-object/from16 v6, p5

    .line 135
    .line 136
    invoke-virtual/range {v1 .. v6}, Ly/q;->d(FJLandroid/view/View;Lv/f;)Z

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    or-int/2addr v13, v1

    .line 141
    move-object/from16 v5, p4

    .line 142
    .line 143
    goto :goto_2

    .line 144
    :cond_6
    move-object v1, v12

    .line 145
    goto :goto_3

    .line 146
    :cond_7
    const/4 v13, 0x0

    .line 147
    :goto_3
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 148
    .line 149
    iget-object v11, v0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 150
    .line 151
    if-eqz v3, :cond_26

    .line 152
    .line 153
    aget-object v3, v3, v10

    .line 154
    .line 155
    float-to-double v14, v2

    .line 156
    const/high16 p1, 0x3f000000    # 0.5f

    .line 157
    .line 158
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 159
    .line 160
    invoke-virtual {v3, v14, v15, v6}, Lc2/a;->x(D[D)V

    .line 161
    .line 162
    .line 163
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 164
    .line 165
    aget-object v3, v3, v10

    .line 166
    .line 167
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 168
    .line 169
    invoke-virtual {v3, v14, v15, v6}, Lc2/a;->A(D[D)V

    .line 170
    .line 171
    .line 172
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->k:Lv/b;

    .line 173
    .line 174
    if-eqz v3, :cond_8

    .line 175
    .line 176
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 177
    .line 178
    const/16 v16, 0x0

    .line 179
    .line 180
    array-length v7, v6

    .line 181
    if-lez v7, :cond_9

    .line 182
    .line 183
    invoke-virtual {v3, v14, v15, v6}, Lv/b;->x(D[D)V

    .line 184
    .line 185
    .line 186
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->k:Lv/b;

    .line 187
    .line 188
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 189
    .line 190
    invoke-virtual {v3, v14, v15, v6}, Lv/b;->A(D[D)V

    .line 191
    .line 192
    .line 193
    goto :goto_4

    .line 194
    :cond_8
    const/16 v16, 0x0

    .line 195
    .line 196
    :cond_9
    :goto_4
    iget-boolean v3, v0, Landroidx/constraintlayout/motion/widget/p;->H:Z

    .line 197
    .line 198
    if-nez v3, :cond_1c

    .line 199
    .line 200
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 201
    .line 202
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 203
    .line 204
    const/high16 v17, 0x40000000    # 2.0f

    .line 205
    .line 206
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 207
    .line 208
    const/high16 v18, 0x3f800000    # 1.0f

    .line 209
    .line 210
    iget-boolean v8, v0, Landroidx/constraintlayout/motion/widget/p;->d:Z

    .line 211
    .line 212
    iget v9, v11, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 213
    .line 214
    const/16 v19, 0x0

    .line 215
    .line 216
    iget v10, v11, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 217
    .line 218
    iget v4, v11, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 219
    .line 220
    const/16 v20, 0x1

    .line 221
    .line 222
    iget v12, v11, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 223
    .line 224
    move-object/from16 v21, v1

    .line 225
    .line 226
    array-length v1, v3

    .line 227
    if-eqz v1, :cond_a

    .line 228
    .line 229
    iget-object v1, v11, Landroidx/constraintlayout/motion/widget/A;->z:[D

    .line 230
    .line 231
    array-length v1, v1

    .line 232
    move/from16 v22, v4

    .line 233
    .line 234
    array-length v4, v3

    .line 235
    add-int/lit8 v4, v4, -0x1

    .line 236
    .line 237
    aget v4, v3, v4

    .line 238
    .line 239
    if-gt v1, v4, :cond_b

    .line 240
    .line 241
    array-length v1, v3

    .line 242
    add-int/lit8 v1, v1, -0x1

    .line 243
    .line 244
    aget v1, v3, v1

    .line 245
    .line 246
    add-int/lit8 v1, v1, 0x1

    .line 247
    .line 248
    new-array v4, v1, [D

    .line 249
    .line 250
    iput-object v4, v11, Landroidx/constraintlayout/motion/widget/A;->z:[D

    .line 251
    .line 252
    new-array v1, v1, [D

    .line 253
    .line 254
    iput-object v1, v11, Landroidx/constraintlayout/motion/widget/A;->A:[D

    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_a
    move/from16 v22, v4

    .line 258
    .line 259
    :cond_b
    :goto_5
    iget-object v1, v11, Landroidx/constraintlayout/motion/widget/A;->z:[D

    .line 260
    .line 261
    move-object v4, v7

    .line 262
    move/from16 v23, v8

    .line 263
    .line 264
    const-wide/high16 v7, 0x7ff8000000000000L    # Double.NaN

    .line 265
    .line 266
    invoke-static {v1, v7, v8}, Ljava/util/Arrays;->fill([DD)V

    .line 267
    .line 268
    .line 269
    const/4 v1, 0x0

    .line 270
    :goto_6
    array-length v7, v3

    .line 271
    if-ge v1, v7, :cond_c

    .line 272
    .line 273
    iget-object v7, v11, Landroidx/constraintlayout/motion/widget/A;->z:[D

    .line 274
    .line 275
    aget v8, v3, v1

    .line 276
    .line 277
    aget-wide v24, v4, v1

    .line 278
    .line 279
    aput-wide v24, v7, v8

    .line 280
    .line 281
    iget-object v7, v11, Landroidx/constraintlayout/motion/widget/A;->A:[D

    .line 282
    .line 283
    aget-wide v24, v6, v1

    .line 284
    .line 285
    aput-wide v24, v7, v8

    .line 286
    .line 287
    add-int/lit8 v1, v1, 0x1

    .line 288
    .line 289
    goto :goto_6

    .line 290
    :cond_c
    const/high16 v1, 0x7fc00000    # Float.NaN

    .line 291
    .line 292
    move/from16 v25, v22

    .line 293
    .line 294
    const/4 v3, 0x0

    .line 295
    const/4 v7, 0x0

    .line 296
    const/4 v8, 0x0

    .line 297
    const/16 v22, 0x0

    .line 298
    .line 299
    const/16 v24, 0x0

    .line 300
    .line 301
    :goto_7
    iget-object v4, v11, Landroidx/constraintlayout/motion/widget/A;->z:[D

    .line 302
    .line 303
    move/from16 v26, v12

    .line 304
    .line 305
    array-length v12, v4

    .line 306
    move-object/from16 v27, v4

    .line 307
    .line 308
    if-ge v3, v12, :cond_14

    .line 309
    .line 310
    aget-wide v28, v27, v3

    .line 311
    .line 312
    invoke-static/range {v28 .. v29}, Ljava/lang/Double;->isNaN(D)Z

    .line 313
    .line 314
    .line 315
    move-result v12

    .line 316
    if-eqz v12, :cond_d

    .line 317
    .line 318
    move/from16 v27, v13

    .line 319
    .line 320
    goto :goto_a

    .line 321
    :cond_d
    iget-object v12, v11, Landroidx/constraintlayout/motion/widget/A;->z:[D

    .line 322
    .line 323
    aget-wide v27, v12, v3

    .line 324
    .line 325
    invoke-static/range {v27 .. v28}, Ljava/lang/Double;->isNaN(D)Z

    .line 326
    .line 327
    .line 328
    move-result v12

    .line 329
    const-wide/16 v27, 0x0

    .line 330
    .line 331
    if-eqz v12, :cond_e

    .line 332
    .line 333
    :goto_8
    move-wide/from16 v4, v27

    .line 334
    .line 335
    goto :goto_9

    .line 336
    :cond_e
    iget-object v12, v11, Landroidx/constraintlayout/motion/widget/A;->z:[D

    .line 337
    .line 338
    aget-wide v29, v12, v3

    .line 339
    .line 340
    add-double v27, v29, v27

    .line 341
    .line 342
    goto :goto_8

    .line 343
    :goto_9
    double-to-float v4, v4

    .line 344
    iget-object v5, v11, Landroidx/constraintlayout/motion/widget/A;->A:[D

    .line 345
    .line 346
    move/from16 v27, v13

    .line 347
    .line 348
    aget-wide v12, v5, v3

    .line 349
    .line 350
    double-to-float v5, v12

    .line 351
    const/4 v12, 0x1

    .line 352
    if-eq v3, v12, :cond_13

    .line 353
    .line 354
    const/4 v12, 0x2

    .line 355
    if-eq v3, v12, :cond_12

    .line 356
    .line 357
    const/4 v12, 0x3

    .line 358
    if-eq v3, v12, :cond_11

    .line 359
    .line 360
    const/4 v12, 0x4

    .line 361
    if-eq v3, v12, :cond_10

    .line 362
    .line 363
    const/4 v5, 0x5

    .line 364
    if-eq v3, v5, :cond_f

    .line 365
    .line 366
    :goto_a
    move/from16 v12, v26

    .line 367
    .line 368
    goto :goto_b

    .line 369
    :cond_f
    move v1, v4

    .line 370
    goto :goto_a

    .line 371
    :cond_10
    move v12, v4

    .line 372
    move/from16 v24, v5

    .line 373
    .line 374
    goto :goto_b

    .line 375
    :cond_11
    move/from16 v25, v4

    .line 376
    .line 377
    move/from16 v22, v5

    .line 378
    .line 379
    goto :goto_a

    .line 380
    :cond_12
    move v10, v4

    .line 381
    move v8, v5

    .line 382
    goto :goto_a

    .line 383
    :cond_13
    move v9, v4

    .line 384
    move v7, v5

    .line 385
    goto :goto_a

    .line 386
    :goto_b
    add-int/lit8 v3, v3, 0x1

    .line 387
    .line 388
    move/from16 v13, v27

    .line 389
    .line 390
    const/16 v20, 0x1

    .line 391
    .line 392
    goto :goto_7

    .line 393
    :cond_14
    move/from16 v27, v13

    .line 394
    .line 395
    iget-object v3, v11, Landroidx/constraintlayout/motion/widget/A;->w:Landroidx/constraintlayout/motion/widget/p;

    .line 396
    .line 397
    if-eqz v3, :cond_17

    .line 398
    .line 399
    const/4 v12, 0x2

    .line 400
    new-array v4, v12, [F

    .line 401
    .line 402
    new-array v5, v12, [F

    .line 403
    .line 404
    invoke-virtual {v3, v14, v15, v4, v5}, Landroidx/constraintlayout/motion/widget/p;->b(D[F[F)V

    .line 405
    .line 406
    .line 407
    aget v3, v4, v19

    .line 408
    .line 409
    const/16 v20, 0x1

    .line 410
    .line 411
    aget v4, v4, v20

    .line 412
    .line 413
    aget v13, v5, v19

    .line 414
    .line 415
    aget v5, v5, v20

    .line 416
    .line 417
    move/from16 v22, v13

    .line 418
    .line 419
    float-to-double v12, v3

    .line 420
    move-wide/from16 v29, v12

    .line 421
    .line 422
    float-to-double v12, v9

    .line 423
    float-to-double v9, v10

    .line 424
    invoke-static {v9, v10}, Ljava/lang/Math;->sin(D)D

    .line 425
    .line 426
    .line 427
    move-result-wide v31

    .line 428
    mul-double v31, v31, v12

    .line 429
    .line 430
    add-double v31, v31, v29

    .line 431
    .line 432
    div-float v3, v25, v17

    .line 433
    .line 434
    move-wide/from16 v29, v9

    .line 435
    .line 436
    float-to-double v9, v3

    .line 437
    sub-double v9, v31, v9

    .line 438
    .line 439
    double-to-float v9, v9

    .line 440
    float-to-double v3, v4

    .line 441
    invoke-static/range {v29 .. v30}, Ljava/lang/Math;->cos(D)D

    .line 442
    .line 443
    .line 444
    move-result-wide v31

    .line 445
    mul-double v31, v31, v12

    .line 446
    .line 447
    sub-double v3, v3, v31

    .line 448
    .line 449
    div-float v10, v26, v17

    .line 450
    .line 451
    move-wide/from16 v31, v3

    .line 452
    .line 453
    float-to-double v3, v10

    .line 454
    sub-double v3, v31, v3

    .line 455
    .line 456
    double-to-float v10, v3

    .line 457
    move/from16 v3, v22

    .line 458
    .line 459
    float-to-double v3, v3

    .line 460
    move-wide/from16 v31, v3

    .line 461
    .line 462
    float-to-double v3, v7

    .line 463
    invoke-static/range {v29 .. v30}, Ljava/lang/Math;->sin(D)D

    .line 464
    .line 465
    .line 466
    move-result-wide v33

    .line 467
    mul-double v33, v33, v3

    .line 468
    .line 469
    add-double v33, v33, v31

    .line 470
    .line 471
    invoke-static/range {v29 .. v30}, Ljava/lang/Math;->cos(D)D

    .line 472
    .line 473
    .line 474
    move-result-wide v31

    .line 475
    mul-double v31, v31, v12

    .line 476
    .line 477
    float-to-double v7, v8

    .line 478
    mul-double v31, v31, v7

    .line 479
    .line 480
    move-wide/from16 v35, v3

    .line 481
    .line 482
    add-double v3, v31, v33

    .line 483
    .line 484
    double-to-float v3, v3

    .line 485
    float-to-double v4, v5

    .line 486
    invoke-static/range {v29 .. v30}, Ljava/lang/Math;->cos(D)D

    .line 487
    .line 488
    .line 489
    move-result-wide v31

    .line 490
    mul-double v31, v31, v35

    .line 491
    .line 492
    sub-double v4, v4, v31

    .line 493
    .line 494
    invoke-static/range {v29 .. v30}, Ljava/lang/Math;->sin(D)D

    .line 495
    .line 496
    .line 497
    move-result-wide v29

    .line 498
    mul-double v29, v29, v12

    .line 499
    .line 500
    mul-double v29, v29, v7

    .line 501
    .line 502
    add-double v4, v29, v4

    .line 503
    .line 504
    double-to-float v4, v4

    .line 505
    array-length v5, v6

    .line 506
    const/4 v12, 0x2

    .line 507
    if-lt v5, v12, :cond_15

    .line 508
    .line 509
    float-to-double v7, v3

    .line 510
    aput-wide v7, v6, v19

    .line 511
    .line 512
    float-to-double v7, v4

    .line 513
    const/16 v20, 0x1

    .line 514
    .line 515
    aput-wide v7, v6, v20

    .line 516
    .line 517
    :cond_15
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 518
    .line 519
    .line 520
    move-result v5

    .line 521
    if-nez v5, :cond_16

    .line 522
    .line 523
    float-to-double v5, v1

    .line 524
    float-to-double v7, v4

    .line 525
    float-to-double v3, v3

    .line 526
    invoke-static {v7, v8, v3, v4}, Ljava/lang/Math;->atan2(DD)D

    .line 527
    .line 528
    .line 529
    move-result-wide v3

    .line 530
    invoke-static {v3, v4}, Ljava/lang/Math;->toDegrees(D)D

    .line 531
    .line 532
    .line 533
    move-result-wide v3

    .line 534
    add-double/2addr v3, v5

    .line 535
    double-to-float v1, v3

    .line 536
    move-object/from16 v5, p4

    .line 537
    .line 538
    invoke-virtual {v5, v1}, Landroid/view/View;->setRotation(F)V

    .line 539
    .line 540
    .line 541
    goto :goto_c

    .line 542
    :cond_16
    move-object/from16 v5, p4

    .line 543
    .line 544
    goto :goto_c

    .line 545
    :cond_17
    move-object/from16 v5, p4

    .line 546
    .line 547
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    .line 548
    .line 549
    .line 550
    move-result v3

    .line 551
    if-nez v3, :cond_18

    .line 552
    .line 553
    div-float v22, v22, v17

    .line 554
    .line 555
    add-float v3, v22, v7

    .line 556
    .line 557
    div-float v24, v24, v17

    .line 558
    .line 559
    add-float v4, v24, v8

    .line 560
    .line 561
    float-to-double v6, v4

    .line 562
    float-to-double v3, v3

    .line 563
    invoke-static {v6, v7, v3, v4}, Ljava/lang/Math;->atan2(DD)D

    .line 564
    .line 565
    .line 566
    move-result-wide v3

    .line 567
    invoke-static {v3, v4}, Ljava/lang/Math;->toDegrees(D)D

    .line 568
    .line 569
    .line 570
    move-result-wide v3

    .line 571
    double-to-float v3, v3

    .line 572
    add-float/2addr v1, v3

    .line 573
    add-float v1, v1, v16

    .line 574
    .line 575
    invoke-virtual {v5, v1}, Landroid/view/View;->setRotation(F)V

    .line 576
    .line 577
    .line 578
    :cond_18
    :goto_c
    add-float v9, v9, p1

    .line 579
    .line 580
    float-to-int v1, v9

    .line 581
    add-float v10, v10, p1

    .line 582
    .line 583
    float-to-int v3, v10

    .line 584
    add-float v9, v9, v25

    .line 585
    .line 586
    float-to-int v4, v9

    .line 587
    add-float v10, v10, v26

    .line 588
    .line 589
    float-to-int v6, v10

    .line 590
    sub-int v7, v4, v1

    .line 591
    .line 592
    sub-int v8, v6, v3

    .line 593
    .line 594
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredWidth()I

    .line 595
    .line 596
    .line 597
    move-result v9

    .line 598
    if-ne v7, v9, :cond_1a

    .line 599
    .line 600
    invoke-virtual {v5}, Landroid/view/View;->getMeasuredHeight()I

    .line 601
    .line 602
    .line 603
    move-result v9

    .line 604
    if-eq v8, v9, :cond_19

    .line 605
    .line 606
    goto :goto_d

    .line 607
    :cond_19
    if-eqz v23, :cond_1b

    .line 608
    .line 609
    :cond_1a
    :goto_d
    const/high16 v9, 0x40000000    # 2.0f

    .line 610
    .line 611
    invoke-static {v7, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 612
    .line 613
    .line 614
    move-result v7

    .line 615
    invoke-static {v8, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 616
    .line 617
    .line 618
    move-result v8

    .line 619
    invoke-virtual {v5, v7, v8}, Landroid/view/View;->measure(II)V

    .line 620
    .line 621
    .line 622
    :cond_1b
    invoke-virtual {v5, v1, v3, v4, v6}, Landroid/view/View;->layout(IIII)V

    .line 623
    .line 624
    .line 625
    const/4 v1, 0x0

    .line 626
    iput-boolean v1, v0, Landroidx/constraintlayout/motion/widget/p;->d:Z

    .line 627
    .line 628
    goto :goto_e

    .line 629
    :cond_1c
    move-object/from16 v5, p4

    .line 630
    .line 631
    move-object/from16 v21, v1

    .line 632
    .line 633
    move/from16 v27, v13

    .line 634
    .line 635
    const/high16 v17, 0x40000000    # 2.0f

    .line 636
    .line 637
    const/high16 v18, 0x3f800000    # 1.0f

    .line 638
    .line 639
    :goto_e
    iget v1, v0, Landroidx/constraintlayout/motion/widget/p;->C:I

    .line 640
    .line 641
    const/4 v3, -0x1

    .line 642
    if-eq v1, v3, :cond_1e

    .line 643
    .line 644
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->D:Landroid/view/View;

    .line 645
    .line 646
    if-nez v1, :cond_1d

    .line 647
    .line 648
    invoke-virtual {v5}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 649
    .line 650
    .line 651
    move-result-object v1

    .line 652
    check-cast v1, Landroid/view/View;

    .line 653
    .line 654
    iget v3, v0, Landroidx/constraintlayout/motion/widget/p;->C:I

    .line 655
    .line 656
    invoke-virtual {v1, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 657
    .line 658
    .line 659
    move-result-object v1

    .line 660
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->D:Landroid/view/View;

    .line 661
    .line 662
    :cond_1d
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->D:Landroid/view/View;

    .line 663
    .line 664
    if-eqz v1, :cond_1e

    .line 665
    .line 666
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 667
    .line 668
    .line 669
    move-result v1

    .line 670
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->D:Landroid/view/View;

    .line 671
    .line 672
    invoke-virtual {v3}, Landroid/view/View;->getBottom()I

    .line 673
    .line 674
    .line 675
    move-result v3

    .line 676
    add-int/2addr v3, v1

    .line 677
    int-to-float v1, v3

    .line 678
    div-float v1, v1, v17

    .line 679
    .line 680
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->D:Landroid/view/View;

    .line 681
    .line 682
    invoke-virtual {v3}, Landroid/view/View;->getLeft()I

    .line 683
    .line 684
    .line 685
    move-result v3

    .line 686
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/p;->D:Landroid/view/View;

    .line 687
    .line 688
    invoke-virtual {v4}, Landroid/view/View;->getRight()I

    .line 689
    .line 690
    .line 691
    move-result v4

    .line 692
    add-int/2addr v4, v3

    .line 693
    int-to-float v3, v4

    .line 694
    div-float v3, v3, v17

    .line 695
    .line 696
    invoke-virtual {v5}, Landroid/view/View;->getRight()I

    .line 697
    .line 698
    .line 699
    move-result v4

    .line 700
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 701
    .line 702
    .line 703
    move-result v6

    .line 704
    sub-int/2addr v4, v6

    .line 705
    if-lez v4, :cond_1e

    .line 706
    .line 707
    invoke-virtual {v5}, Landroid/view/View;->getBottom()I

    .line 708
    .line 709
    .line 710
    move-result v4

    .line 711
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 712
    .line 713
    .line 714
    move-result v6

    .line 715
    sub-int/2addr v4, v6

    .line 716
    if-lez v4, :cond_1e

    .line 717
    .line 718
    invoke-virtual {v5}, Landroid/view/View;->getLeft()I

    .line 719
    .line 720
    .line 721
    move-result v4

    .line 722
    int-to-float v4, v4

    .line 723
    sub-float/2addr v3, v4

    .line 724
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 725
    .line 726
    .line 727
    move-result v4

    .line 728
    int-to-float v4, v4

    .line 729
    sub-float/2addr v1, v4

    .line 730
    invoke-virtual {v5, v3}, Landroid/view/View;->setPivotX(F)V

    .line 731
    .line 732
    .line 733
    invoke-virtual {v5, v1}, Landroid/view/View;->setPivotY(F)V

    .line 734
    .line 735
    .line 736
    :cond_1e
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->y:Ljava/util/HashMap;

    .line 737
    .line 738
    if-eqz v1, :cond_20

    .line 739
    .line 740
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 741
    .line 742
    .line 743
    move-result-object v1

    .line 744
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 745
    .line 746
    .line 747
    move-result-object v1

    .line 748
    :cond_1f
    :goto_f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 749
    .line 750
    .line 751
    move-result v3

    .line 752
    if-eqz v3, :cond_20

    .line 753
    .line 754
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 755
    .line 756
    .line 757
    move-result-object v3

    .line 758
    check-cast v3, Ly/k;

    .line 759
    .line 760
    instance-of v4, v3, Ly/i;

    .line 761
    .line 762
    if-eqz v4, :cond_1f

    .line 763
    .line 764
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 765
    .line 766
    array-length v6, v4

    .line 767
    const/4 v12, 0x1

    .line 768
    if-le v6, v12, :cond_1f

    .line 769
    .line 770
    check-cast v3, Ly/i;

    .line 771
    .line 772
    const/16 v19, 0x0

    .line 773
    .line 774
    aget-wide v6, v4, v19

    .line 775
    .line 776
    aget-wide v8, v4, v12

    .line 777
    .line 778
    invoke-virtual {v3, v2}, Ly/k;->a(F)F

    .line 779
    .line 780
    .line 781
    move-result v3

    .line 782
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->atan2(DD)D

    .line 783
    .line 784
    .line 785
    move-result-wide v6

    .line 786
    invoke-static {v6, v7}, Ljava/lang/Math;->toDegrees(D)D

    .line 787
    .line 788
    .line 789
    move-result-wide v6

    .line 790
    double-to-float v4, v6

    .line 791
    add-float/2addr v3, v4

    .line 792
    invoke-virtual {v5, v3}, Landroid/view/View;->setRotation(F)V

    .line 793
    .line 794
    .line 795
    goto :goto_f

    .line 796
    :cond_20
    if-eqz v21, :cond_21

    .line 797
    .line 798
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 799
    .line 800
    const/16 v19, 0x0

    .line 801
    .line 802
    aget-wide v7, v1, v19

    .line 803
    .line 804
    const/16 v20, 0x1

    .line 805
    .line 806
    aget-wide v9, v1, v20

    .line 807
    .line 808
    move-wide/from16 v3, p2

    .line 809
    .line 810
    move-object/from16 v6, p5

    .line 811
    .line 812
    move-object/from16 v1, v21

    .line 813
    .line 814
    invoke-virtual/range {v1 .. v6}, Ly/q;->b(FJLandroid/view/View;Lv/f;)F

    .line 815
    .line 816
    .line 817
    move-result v3

    .line 818
    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->atan2(DD)D

    .line 819
    .line 820
    .line 821
    move-result-wide v6

    .line 822
    invoke-static {v6, v7}, Ljava/lang/Math;->toDegrees(D)D

    .line 823
    .line 824
    .line 825
    move-result-wide v6

    .line 826
    double-to-float v4, v6

    .line 827
    add-float/2addr v3, v4

    .line 828
    invoke-virtual {v5, v3}, Landroid/view/View;->setRotation(F)V

    .line 829
    .line 830
    .line 831
    iget-boolean v1, v1, Ly/q;->h:Z

    .line 832
    .line 833
    or-int v13, v27, v1

    .line 834
    .line 835
    goto :goto_10

    .line 836
    :cond_21
    move/from16 v13, v27

    .line 837
    .line 838
    :goto_10
    const/4 v12, 0x1

    .line 839
    :goto_11
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 840
    .line 841
    array-length v3, v1

    .line 842
    if-ge v12, v3, :cond_22

    .line 843
    .line 844
    aget-object v1, v1, v12

    .line 845
    .line 846
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->t:[F

    .line 847
    .line 848
    invoke-virtual {v1, v14, v15, v3}, Lc2/a;->y(D[F)V

    .line 849
    .line 850
    .line 851
    iget-object v1, v11, Landroidx/constraintlayout/motion/widget/A;->x:Ljava/util/LinkedHashMap;

    .line 852
    .line 853
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/p;->r:[Ljava/lang/String;

    .line 854
    .line 855
    add-int/lit8 v6, v12, -0x1

    .line 856
    .line 857
    aget-object v4, v4, v6

    .line 858
    .line 859
    invoke-virtual {v1, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 860
    .line 861
    .line 862
    move-result-object v1

    .line 863
    check-cast v1, Landroidx/constraintlayout/widget/a;

    .line 864
    .line 865
    invoke-static {v1, v5, v3}, Le5/b;->N(Landroidx/constraintlayout/widget/a;Landroid/view/View;[F)V

    .line 866
    .line 867
    .line 868
    add-int/lit8 v12, v12, 0x1

    .line 869
    .line 870
    goto :goto_11

    .line 871
    :cond_22
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->h:Landroidx/constraintlayout/motion/widget/n;

    .line 872
    .line 873
    iget v3, v1, Landroidx/constraintlayout/motion/widget/n;->l:I

    .line 874
    .line 875
    if-nez v3, :cond_25

    .line 876
    .line 877
    cmpg-float v3, v2, v16

    .line 878
    .line 879
    if-gtz v3, :cond_23

    .line 880
    .line 881
    iget v1, v1, Landroidx/constraintlayout/motion/widget/n;->m:I

    .line 882
    .line 883
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 884
    .line 885
    .line 886
    goto :goto_12

    .line 887
    :cond_23
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 888
    .line 889
    cmpl-float v4, v2, v18

    .line 890
    .line 891
    if-ltz v4, :cond_24

    .line 892
    .line 893
    iget v1, v3, Landroidx/constraintlayout/motion/widget/n;->m:I

    .line 894
    .line 895
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 896
    .line 897
    .line 898
    goto :goto_12

    .line 899
    :cond_24
    iget v3, v3, Landroidx/constraintlayout/motion/widget/n;->m:I

    .line 900
    .line 901
    iget v1, v1, Landroidx/constraintlayout/motion/widget/n;->m:I

    .line 902
    .line 903
    if-eq v3, v1, :cond_25

    .line 904
    .line 905
    const/4 v1, 0x0

    .line 906
    invoke-virtual {v5, v1}, Landroid/view/View;->setVisibility(I)V

    .line 907
    .line 908
    .line 909
    :cond_25
    :goto_12
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->A:[Landroidx/constraintlayout/motion/widget/m;

    .line 910
    .line 911
    if-eqz v1, :cond_29

    .line 912
    .line 913
    const/4 v1, 0x0

    .line 914
    :goto_13
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->A:[Landroidx/constraintlayout/motion/widget/m;

    .line 915
    .line 916
    array-length v4, v3

    .line 917
    if-ge v1, v4, :cond_29

    .line 918
    .line 919
    aget-object v3, v3, v1

    .line 920
    .line 921
    invoke-virtual {v3, v5, v2}, Landroidx/constraintlayout/motion/widget/m;->g(Landroid/view/View;F)V

    .line 922
    .line 923
    .line 924
    add-int/lit8 v1, v1, 0x1

    .line 925
    .line 926
    goto :goto_13

    .line 927
    :cond_26
    move-object/from16 v5, p4

    .line 928
    .line 929
    move/from16 v27, v13

    .line 930
    .line 931
    const/high16 p1, 0x3f000000    # 0.5f

    .line 932
    .line 933
    iget v1, v11, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 934
    .line 935
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->g:Landroidx/constraintlayout/motion/widget/A;

    .line 936
    .line 937
    iget v4, v3, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 938
    .line 939
    invoke-static {v4, v1, v2, v1}, Lw3/a0;->a(FFFF)F

    .line 940
    .line 941
    .line 942
    move-result v1

    .line 943
    iget v4, v11, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 944
    .line 945
    iget v6, v3, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 946
    .line 947
    invoke-static {v6, v4, v2, v4}, Lw3/a0;->a(FFFF)F

    .line 948
    .line 949
    .line 950
    move-result v4

    .line 951
    iget v6, v11, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 952
    .line 953
    iget v7, v3, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 954
    .line 955
    invoke-static {v7, v6, v2, v6}, Lw3/a0;->a(FFFF)F

    .line 956
    .line 957
    .line 958
    move-result v8

    .line 959
    iget v9, v11, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 960
    .line 961
    iget v3, v3, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 962
    .line 963
    invoke-static {v3, v9, v2, v9}, Lw3/a0;->a(FFFF)F

    .line 964
    .line 965
    .line 966
    move-result v10

    .line 967
    add-float v1, v1, p1

    .line 968
    .line 969
    float-to-int v11, v1

    .line 970
    add-float v4, v4, p1

    .line 971
    .line 972
    float-to-int v12, v4

    .line 973
    add-float/2addr v1, v8

    .line 974
    float-to-int v1, v1

    .line 975
    add-float/2addr v4, v10

    .line 976
    float-to-int v4, v4

    .line 977
    sub-int v8, v1, v11

    .line 978
    .line 979
    sub-int v10, v4, v12

    .line 980
    .line 981
    cmpl-float v6, v7, v6

    .line 982
    .line 983
    if-nez v6, :cond_27

    .line 984
    .line 985
    cmpl-float v3, v3, v9

    .line 986
    .line 987
    if-nez v3, :cond_27

    .line 988
    .line 989
    iget-boolean v3, v0, Landroidx/constraintlayout/motion/widget/p;->d:Z

    .line 990
    .line 991
    if-eqz v3, :cond_28

    .line 992
    .line 993
    :cond_27
    const/high16 v9, 0x40000000    # 2.0f

    .line 994
    .line 995
    invoke-static {v8, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 996
    .line 997
    .line 998
    move-result v3

    .line 999
    invoke-static {v10, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 1000
    .line 1001
    .line 1002
    move-result v6

    .line 1003
    invoke-virtual {v5, v3, v6}, Landroid/view/View;->measure(II)V

    .line 1004
    .line 1005
    .line 1006
    const/4 v3, 0x0

    .line 1007
    iput-boolean v3, v0, Landroidx/constraintlayout/motion/widget/p;->d:Z

    .line 1008
    .line 1009
    :cond_28
    invoke-virtual {v5, v11, v12, v1, v4}, Landroid/view/View;->layout(IIII)V

    .line 1010
    .line 1011
    .line 1012
    move/from16 v13, v27

    .line 1013
    .line 1014
    :cond_29
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->z:Ljava/util/HashMap;

    .line 1015
    .line 1016
    if-eqz v1, :cond_2b

    .line 1017
    .line 1018
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v1

    .line 1022
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 1023
    .line 1024
    .line 1025
    move-result-object v1

    .line 1026
    :goto_14
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 1027
    .line 1028
    .line 1029
    move-result v3

    .line 1030
    if-eqz v3, :cond_2b

    .line 1031
    .line 1032
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1033
    .line 1034
    .line 1035
    move-result-object v3

    .line 1036
    check-cast v3, Ly/f;

    .line 1037
    .line 1038
    instance-of v4, v3, Ly/d;

    .line 1039
    .line 1040
    if-eqz v4, :cond_2a

    .line 1041
    .line 1042
    check-cast v3, Ly/d;

    .line 1043
    .line 1044
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 1045
    .line 1046
    const/16 v19, 0x0

    .line 1047
    .line 1048
    aget-wide v6, v4, v19

    .line 1049
    .line 1050
    const/16 v20, 0x1

    .line 1051
    .line 1052
    aget-wide v8, v4, v20

    .line 1053
    .line 1054
    invoke-virtual {v3, v2}, Ly/f;->a(F)F

    .line 1055
    .line 1056
    .line 1057
    move-result v3

    .line 1058
    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->atan2(DD)D

    .line 1059
    .line 1060
    .line 1061
    move-result-wide v6

    .line 1062
    invoke-static {v6, v7}, Ljava/lang/Math;->toDegrees(D)D

    .line 1063
    .line 1064
    .line 1065
    move-result-wide v6

    .line 1066
    double-to-float v4, v6

    .line 1067
    add-float/2addr v3, v4

    .line 1068
    invoke-virtual {v5, v3}, Landroid/view/View;->setRotation(F)V

    .line 1069
    .line 1070
    .line 1071
    goto :goto_14

    .line 1072
    :cond_2a
    const/16 v19, 0x0

    .line 1073
    .line 1074
    const/16 v20, 0x1

    .line 1075
    .line 1076
    invoke-virtual {v3, v5, v2}, Ly/f;->e(Landroid/view/View;F)V

    .line 1077
    .line 1078
    .line 1079
    goto :goto_14

    .line 1080
    :cond_2b
    return v13
    .line 1081
    .line 1082
    .line 1083
    .line 1084
    .line 1085
    .line 1086
    .line 1087
    .line 1088
    .line 1089
    .line 1090
    .line 1091
    .line 1092
    .line 1093
    .line 1094
    .line 1095
    .line 1096
    .line 1097
    .line 1098
    .line 1099
    .line 1100
    .line 1101
    .line 1102
    .line 1103
    .line 1104
    .line 1105
    .line 1106
    .line 1107
    .line 1108
    .line 1109
    .line 1110
    .line 1111
    .line 1112
    .line 1113
    .line 1114
    .line 1115
    .line 1116
    .line 1117
    .line 1118
    .line 1119
    .line 1120
    .line 1121
    .line 1122
    .line 1123
    .line 1124
    .line 1125
    .line 1126
    .line 1127
    .line 1128
    .line 1129
    .line 1130
    .line 1131
    .line 1132
    .line 1133
    .line 1134
    .line 1135
    .line 1136
    .line 1137
    .line 1138
    .line 1139
    .line 1140
    .line 1141
    .line 1142
    .line 1143
    .line 1144
    .line 1145
    .line 1146
    .line 1147
    .line 1148
    .line 1149
    .line 1150
    .line 1151
    .line 1152
    .line 1153
    .line 1154
    .line 1155
    .line 1156
    .line 1157
    .line 1158
    .line 1159
    .line 1160
    .line 1161
    .line 1162
    .line 1163
    .line 1164
    .line 1165
    .line 1166
    .line 1167
    .line 1168
    .line 1169
    .line 1170
    .line 1171
    .line 1172
    .line 1173
    .line 1174
    .line 1175
    .line 1176
    .line 1177
    .line 1178
    .line 1179
    .line 1180
    .line 1181
    .line 1182
    .line 1183
    .line 1184
    .line 1185
    .line 1186
    .line 1187
    .line 1188
    .line 1189
    .line 1190
    .line 1191
    .line 1192
    .line 1193
    .line 1194
    .line 1195
    .line 1196
    .line 1197
    .line 1198
    .line 1199
    .line 1200
    .line 1201
    .line 1202
    .line 1203
    .line 1204
    .line 1205
    .line 1206
    .line 1207
    .line 1208
    .line 1209
    .line 1210
    .line 1211
    .line 1212
    .line 1213
    .line 1214
    .line 1215
    .line 1216
    .line 1217
    .line 1218
    .line 1219
    .line 1220
    .line 1221
    .line 1222
    .line 1223
    .line 1224
    .line 1225
    .line 1226
    .line 1227
    .line 1228
    .line 1229
    .line 1230
    .line 1231
    .line 1232
    .line 1233
    .line 1234
    .line 1235
    .line 1236
    .line 1237
    .line 1238
    .line 1239
    .line 1240
    .line 1241
    .line 1242
    .line 1243
    .line 1244
    .line 1245
    .line 1246
    .line 1247
    .line 1248
    .line 1249
    .line 1250
    .line 1251
    .line 1252
    .line 1253
    .line 1254
    .line 1255
    .line 1256
    .line 1257
    .line 1258
    .line 1259
    .line 1260
    .line 1261
    .line 1262
    .line 1263
    .line 1264
    .line 1265
    .line 1266
    .line 1267
    .line 1268
    .line 1269
    .line 1270
    .line 1271
    .line 1272
    .line 1273
    .line 1274
    .line 1275
    .line 1276
    .line 1277
    .line 1278
    .line 1279
    .line 1280
    .line 1281
    .line 1282
    .line 1283
    .line 1284
    .line 1285
    .line 1286
    .line 1287
    .line 1288
    .line 1289
    .line 1290
    .line 1291
    .line 1292
    .line 1293
    .line 1294
    .line 1295
    .line 1296
    .line 1297
    .line 1298
    .line 1299
    .line 1300
    .line 1301
    .line 1302
    .line 1303
    .line 1304
    .line 1305
    .line 1306
    .line 1307
    .line 1308
    .line 1309
    .line 1310
    .line 1311
    .line 1312
    .line 1313
    .line 1314
    .line 1315
    .line 1316
    .line 1317
    .line 1318
    .line 1319
    .line 1320
    .line 1321
    .line 1322
    .line 1323
    .line 1324
    .line 1325
    .line 1326
    .line 1327
    .line 1328
    .line 1329
    .line 1330
    .line 1331
    .line 1332
    .line 1333
    .line 1334
    .line 1335
    .line 1336
    .line 1337
    .line 1338
    .line 1339
    .line 1340
    .line 1341
    .line 1342
    .line 1343
    .line 1344
    .line 1345
    .line 1346
    .line 1347
    .line 1348
    .line 1349
    .line 1350
    .line 1351
    .line 1352
    .line 1353
    .line 1354
    .line 1355
    .line 1356
    .line 1357
    .line 1358
    .line 1359
    .line 1360
    .line 1361
    .line 1362
    .line 1363
    .line 1364
    .line 1365
    .line 1366
    .line 1367
    .line 1368
    .line 1369
    .line 1370
    .line 1371
    .line 1372
    .line 1373
    .line 1374
    .line 1375
    .line 1376
    .line 1377
    .line 1378
    .line 1379
    .line 1380
    .line 1381
    .line 1382
    .line 1383
    .line 1384
    .line 1385
    .line 1386
    .line 1387
    .line 1388
    .line 1389
    .line 1390
    .line 1391
    .line 1392
    .line 1393
    .line 1394
    .line 1395
    .line 1396
    .line 1397
    .line 1398
    .line 1399
    .line 1400
    .line 1401
    .line 1402
    .line 1403
    .line 1404
    .line 1405
    .line 1406
    .line 1407
    .line 1408
    .line 1409
    .line 1410
    .line 1411
    .line 1412
    .line 1413
    .line 1414
    .line 1415
    .line 1416
    .line 1417
    .line 1418
    .line 1419
    .line 1420
    .line 1421
    .line 1422
    .line 1423
    .line 1424
    .line 1425
    .line 1426
    .line 1427
    .line 1428
    .line 1429
    .line 1430
    .line 1431
    .line 1432
    .line 1433
    .line 1434
    .line 1435
    .line 1436
    .line 1437
    .line 1438
    .line 1439
    .line 1440
    .line 1441
    .line 1442
    .line 1443
    .line 1444
    .line 1445
    .line 1446
    .line 1447
    .line 1448
    .line 1449
    .line 1450
    .line 1451
    .line 1452
    .line 1453
    .line 1454
    .line 1455
    .line 1456
    .line 1457
    .line 1458
    .line 1459
    .line 1460
    .line 1461
    .line 1462
    .line 1463
    .line 1464
    .line 1465
    .line 1466
    .line 1467
    .line 1468
    .line 1469
    .line 1470
    .line 1471
    .line 1472
    .line 1473
    .line 1474
    .line 1475
    .line 1476
    .line 1477
    .line 1478
    .line 1479
    .line 1480
    .line 1481
    .line 1482
    .line 1483
    .line 1484
    .line 1485
    .line 1486
    .line 1487
    .line 1488
    .line 1489
    .line 1490
    .line 1491
    .line 1492
    .line 1493
    .line 1494
    .line 1495
    .line 1496
    .line 1497
    .line 1498
    .line 1499
    .line 1500
    .line 1501
    .line 1502
    .line 1503
    .line 1504
    .line 1505
    .line 1506
    .line 1507
    .line 1508
    .line 1509
    .line 1510
    .line 1511
    .line 1512
    .line 1513
    .line 1514
    .line 1515
    .line 1516
    .line 1517
    .line 1518
    .line 1519
    .line 1520
    .line 1521
    .line 1522
    .line 1523
    .line 1524
    .line 1525
    .line 1526
    .line 1527
    .line 1528
    .line 1529
    .line 1530
    .line 1531
    .line 1532
    .line 1533
    .line 1534
    .line 1535
    .line 1536
    .line 1537
    .line 1538
    .line 1539
    .line 1540
    .line 1541
    .line 1542
    .line 1543
    .line 1544
    .line 1545
    .line 1546
    .line 1547
    .line 1548
    .line 1549
    .line 1550
    .line 1551
    .line 1552
    .line 1553
    .line 1554
    .line 1555
    .line 1556
    .line 1557
    .line 1558
    .line 1559
    .line 1560
    .line 1561
    .line 1562
    .line 1563
    .line 1564
    .line 1565
    .line 1566
    .line 1567
    .line 1568
    .line 1569
    .line 1570
    .line 1571
    .line 1572
    .line 1573
    .line 1574
    .line 1575
    .line 1576
    .line 1577
    .line 1578
    .line 1579
    .line 1580
    .line 1581
    .line 1582
    .line 1583
    .line 1584
    .line 1585
    .line 1586
    .line 1587
    .line 1588
    .line 1589
    .line 1590
    .line 1591
    .line 1592
    .line 1593
    .line 1594
    .line 1595
    .line 1596
    .line 1597
    .line 1598
    .line 1599
    .line 1600
    .line 1601
    .line 1602
    .line 1603
    .line 1604
    .line 1605
    .line 1606
    .line 1607
    .line 1608
    .line 1609
    .line 1610
    .line 1611
    .line 1612
    .line 1613
    .line 1614
    .line 1615
    .line 1616
    .line 1617
    .line 1618
    .line 1619
    .line 1620
    .line 1621
    .line 1622
    .line 1623
    .line 1624
    .line 1625
    .line 1626
    .line 1627
    .line 1628
    .line 1629
    .line 1630
    .line 1631
    .line 1632
    .line 1633
    .line 1634
    .line 1635
    .line 1636
    .line 1637
    .line 1638
    .line 1639
    .line 1640
    .line 1641
    .line 1642
    .line 1643
    .line 1644
    .line 1645
    .line 1646
    .line 1647
    .line 1648
    .line 1649
    .line 1650
    .line 1651
    .line 1652
    .line 1653
    .line 1654
    .line 1655
    .line 1656
    .line 1657
    .line 1658
    .line 1659
    .line 1660
    .line 1661
    .line 1662
    .line 1663
    .line 1664
    .line 1665
    .line 1666
    .line 1667
    .line 1668
    .line 1669
    .line 1670
    .line 1671
    .line 1672
    .line 1673
    .line 1674
    .line 1675
    .line 1676
    .line 1677
    .line 1678
    .line 1679
    .line 1680
    .line 1681
    .line 1682
    .line 1683
    .line 1684
    .line 1685
    .line 1686
    .line 1687
    .line 1688
    .line 1689
    .line 1690
    .line 1691
    .line 1692
    .line 1693
    .line 1694
    .line 1695
    .line 1696
    .line 1697
    .line 1698
    .line 1699
    .line 1700
    .line 1701
    .line 1702
    .line 1703
    .line 1704
    .line 1705
    .line 1706
    .line 1707
    .line 1708
    .line 1709
    .line 1710
    .line 1711
    .line 1712
    .line 1713
    .line 1714
    .line 1715
    .line 1716
    .line 1717
    .line 1718
    .line 1719
    .line 1720
    .line 1721
    .line 1722
    .line 1723
    .line 1724
    .line 1725
    .line 1726
    .line 1727
    .line 1728
    .line 1729
    .line 1730
    .line 1731
    .line 1732
    .line 1733
    .line 1734
    .line 1735
    .line 1736
    .line 1737
    .line 1738
    .line 1739
    .line 1740
    .line 1741
    .line 1742
    .line 1743
    .line 1744
    .line 1745
    .line 1746
    .line 1747
    .line 1748
    .line 1749
    .line 1750
    .line 1751
    .line 1752
    .line 1753
    .line 1754
    .line 1755
    .line 1756
    .line 1757
    .line 1758
    .line 1759
    .line 1760
    .line 1761
    .line 1762
    .line 1763
    .line 1764
    .line 1765
    .line 1766
    .line 1767
    .line 1768
    .line 1769
    .line 1770
    .line 1771
    .line 1772
    .line 1773
    .line 1774
    .line 1775
    .line 1776
    .line 1777
    .line 1778
    .line 1779
    .line 1780
    .line 1781
    .line 1782
    .line 1783
    .line 1784
    .line 1785
    .line 1786
    .line 1787
    .line 1788
    .line 1789
    .line 1790
    .line 1791
    .line 1792
    .line 1793
    .line 1794
    .line 1795
    .line 1796
    .line 1797
    .line 1798
    .line 1799
    .line 1800
    .line 1801
    .line 1802
    .line 1803
    .line 1804
    .line 1805
    .line 1806
    .line 1807
    .line 1808
    .line 1809
    .line 1810
    .line 1811
    .line 1812
    .line 1813
    .line 1814
    .line 1815
    .line 1816
    .line 1817
    .line 1818
    .line 1819
    .line 1820
    .line 1821
    .line 1822
    .line 1823
    .line 1824
    .line 1825
    .line 1826
    .line 1827
    .line 1828
    .line 1829
    .line 1830
    .line 1831
    .line 1832
    .line 1833
    .line 1834
    .line 1835
    .line 1836
    .line 1837
    .line 1838
    .line 1839
    .line 1840
    .line 1841
    .line 1842
    .line 1843
    .line 1844
    .line 1845
    .line 1846
    .line 1847
    .line 1848
    .line 1849
    .line 1850
    .line 1851
    .line 1852
    .line 1853
    .line 1854
    .line 1855
    .line 1856
    .line 1857
    .line 1858
    .line 1859
    .line 1860
    .line 1861
    .line 1862
    .line 1863
    .line 1864
    .line 1865
    .line 1866
    .line 1867
    .line 1868
    .line 1869
    .line 1870
    .line 1871
    .line 1872
    .line 1873
    .line 1874
    .line 1875
    .line 1876
    .line 1877
    .line 1878
    .line 1879
    .line 1880
    .line 1881
    .line 1882
    .line 1883
    .line 1884
    .line 1885
    .line 1886
    .line 1887
    .line 1888
    .line 1889
    .line 1890
    .line 1891
    .line 1892
    .line 1893
    .line 1894
    .line 1895
    .line 1896
    .line 1897
    .line 1898
    .line 1899
    .line 1900
    .line 1901
    .line 1902
    .line 1903
    .line 1904
    .line 1905
    .line 1906
    .line 1907
    .line 1908
    .line 1909
    .line 1910
    .line 1911
    .line 1912
    .line 1913
    .line 1914
    .line 1915
    .line 1916
    .line 1917
    .line 1918
    .line 1919
    .line 1920
    .line 1921
    .line 1922
    .line 1923
    .line 1924
    .line 1925
    .line 1926
    .line 1927
    .line 1928
    .line 1929
    .line 1930
    .line 1931
    .line 1932
    .line 1933
    .line 1934
    .line 1935
    .line 1936
    .line 1937
    .line 1938
    .line 1939
    .line 1940
    .line 1941
    .line 1942
    .line 1943
    .line 1944
    .line 1945
    .line 1946
    .line 1947
    .line 1948
    .line 1949
    .line 1950
    .line 1951
    .line 1952
    .line 1953
    .line 1954
    .line 1955
    .line 1956
    .line 1957
    .line 1958
    .line 1959
    .line 1960
    .line 1961
    .line 1962
    .line 1963
    .line 1964
    .line 1965
    .line 1966
    .line 1967
    .line 1968
    .line 1969
    .line 1970
    .line 1971
    .line 1972
    .line 1973
    .line 1974
    .line 1975
    .line 1976
    .line 1977
    .line 1978
    .line 1979
    .line 1980
    .line 1981
    .line 1982
    .line 1983
    .line 1984
    .line 1985
    .line 1986
    .line 1987
    .line 1988
    .line 1989
    .line 1990
    .line 1991
    .line 1992
    .line 1993
    .line 1994
    .line 1995
    .line 1996
    .line 1997
    .line 1998
    .line 1999
    .line 2000
    .line 2001
    .line 2002
    .line 2003
    .line 2004
    .line 2005
    .line 2006
    .line 2007
    .line 2008
    .line 2009
    .line 2010
    .line 2011
    .line 2012
    .line 2013
    .line 2014
    .line 2015
    .line 2016
    .line 2017
    .line 2018
    .line 2019
    .line 2020
    .line 2021
    .line 2022
    .line 2023
    .line 2024
    .line 2025
    .line 2026
    .line 2027
    .line 2028
    .line 2029
    .line 2030
    .line 2031
    .line 2032
    .line 2033
    .line 2034
    .line 2035
    .line 2036
    .line 2037
    .line 2038
    .line 2039
    .line 2040
    .line 2041
    .line 2042
    .line 2043
    .line 2044
    .line 2045
    .line 2046
    .line 2047
    .line 2048
    .line 2049
    .line 2050
    .line 2051
    .line 2052
    .line 2053
    .line 2054
    .line 2055
    .line 2056
    .line 2057
    .line 2058
    .line 2059
    .line 2060
    .line 2061
    .line 2062
    .line 2063
    .line 2064
    .line 2065
    .line 2066
    .line 2067
    .line 2068
    .line 2069
    .line 2070
    .line 2071
    .line 2072
    .line 2073
    .line 2074
    .line 2075
    .line 2076
    .line 2077
    .line 2078
    .line 2079
    .line 2080
    .line 2081
    .line 2082
    .line 2083
    .line 2084
    .line 2085
    .line 2086
    .line 2087
    .line 2088
    .line 2089
    .line 2090
    .line 2091
    .line 2092
    .line 2093
    .line 2094
    .line 2095
    .line 2096
    .line 2097
    .line 2098
    .line 2099
    .line 2100
    .line 2101
    .line 2102
    .line 2103
    .line 2104
    .line 2105
    .line 2106
    .line 2107
    .line 2108
    .line 2109
    .line 2110
    .line 2111
    .line 2112
    .line 2113
    .line 2114
    .line 2115
    .line 2116
    .line 2117
    .line 2118
    .line 2119
    .line 2120
    .line 2121
    .line 2122
    .line 2123
    .line 2124
    .line 2125
    .line 2126
    .line 2127
    .line 2128
    .line 2129
    .line 2130
    .line 2131
    .line 2132
    .line 2133
    .line 2134
    .line 2135
    .line 2136
    .line 2137
    .line 2138
    .line 2139
    .line 2140
    .line 2141
    .line 2142
    .line 2143
    .line 2144
    .line 2145
    .line 2146
    .line 2147
    .line 2148
    .line 2149
    .line 2150
    .line 2151
    .line 2152
    .line 2153
    .line 2154
    .line 2155
    .line 2156
    .line 2157
    .line 2158
    .line 2159
    .line 2160
    .line 2161
    .line 2162
    .line 2163
    .line 2164
    .line 2165
    .line 2166
    .line 2167
    .line 2168
    .line 2169
    .line 2170
    .line 2171
    .line 2172
    .line 2173
    .line 2174
    .line 2175
    .line 2176
    .line 2177
    .line 2178
    .line 2179
    .line 2180
    .line 2181
    .line 2182
    .line 2183
    .line 2184
    .line 2185
    .line 2186
    .line 2187
    .line 2188
    .line 2189
    .line 2190
    .line 2191
    .line 2192
    .line 2193
    .line 2194
    .line 2195
    .line 2196
    .line 2197
    .line 2198
    .line 2199
    .line 2200
    .line 2201
    .line 2202
    .line 2203
    .line 2204
    .line 2205
    .line 2206
    .line 2207
    .line 2208
    .line 2209
    .line 2210
    .line 2211
    .line 2212
    .line 2213
    .line 2214
    .line 2215
    .line 2216
    .line 2217
    .line 2218
    .line 2219
    .line 2220
    .line 2221
    .line 2222
    .line 2223
    .line 2224
    .line 2225
    .line 2226
    .line 2227
    .line 2228
    .line 2229
    .line 2230
    .line 2231
    .line 2232
    .line 2233
    .line 2234
    .line 2235
    .line 2236
    .line 2237
    .line 2238
    .line 2239
    .line 2240
    .line 2241
    .line 2242
    .line 2243
    .line 2244
    .line 2245
    .line 2246
    .line 2247
    .line 2248
    .line 2249
    .line 2250
    .line 2251
    .line 2252
    .line 2253
    .line 2254
    .line 2255
    .line 2256
    .line 2257
    .line 2258
    .line 2259
    .line 2260
    .line 2261
    .line 2262
    .line 2263
    .line 2264
    .line 2265
    .line 2266
    .line 2267
    .line 2268
    .line 2269
    .line 2270
    .line 2271
    .line 2272
    .line 2273
    .line 2274
    .line 2275
    .line 2276
    .line 2277
    .line 2278
    .line 2279
    .line 2280
    .line 2281
    .line 2282
    .line 2283
    .line 2284
    .line 2285
    .line 2286
    .line 2287
    .line 2288
    .line 2289
    .line 2290
    .line 2291
    .line 2292
    .line 2293
    .line 2294
    .line 2295
    .line 2296
    .line 2297
    .line 2298
    .line 2299
    .line 2300
    .line 2301
    .line 2302
    .line 2303
    .line 2304
    .line 2305
    .line 2306
    .line 2307
    .line 2308
    .line 2309
    .line 2310
    .line 2311
    .line 2312
    .line 2313
    .line 2314
    .line 2315
    .line 2316
    .line 2317
    .line 2318
    .line 2319
    .line 2320
    .line 2321
    .line 2322
    .line 2323
    .line 2324
    .line 2325
    .line 2326
    .line 2327
    .line 2328
    .line 2329
    .line 2330
    .line 2331
    .line 2332
    .line 2333
    .line 2334
    .line 2335
    .line 2336
    .line 2337
    .line 2338
    .line 2339
    .line 2340
    .line 2341
    .line 2342
    .line 2343
    .line 2344
    .line 2345
    .line 2346
    .line 2347
    .line 2348
    .line 2349
    .line 2350
    .line 2351
    .line 2352
    .line 2353
    .line 2354
    .line 2355
    .line 2356
    .line 2357
    .line 2358
    .line 2359
    .line 2360
    .line 2361
    .line 2362
    .line 2363
    .line 2364
    .line 2365
    .line 2366
    .line 2367
    .line 2368
    .line 2369
    .line 2370
    .line 2371
    .line 2372
    .line 2373
    .line 2374
    .line 2375
    .line 2376
    .line 2377
    .line 2378
    .line 2379
    .line 2380
    .line 2381
    .line 2382
    .line 2383
    .line 2384
    .line 2385
    .line 2386
    .line 2387
    .line 2388
    .line 2389
    .line 2390
    .line 2391
    .line 2392
    .line 2393
    .line 2394
    .line 2395
    .line 2396
    .line 2397
    .line 2398
    .line 2399
    .line 2400
    .line 2401
    .line 2402
    .line 2403
    .line 2404
    .line 2405
    .line 2406
    .line 2407
    .line 2408
    .line 2409
    .line 2410
    .line 2411
    .line 2412
    .line 2413
    .line 2414
    .line 2415
    .line 2416
    .line 2417
    .line 2418
    .line 2419
    .line 2420
    .line 2421
    .line 2422
    .line 2423
    .line 2424
    .line 2425
    .line 2426
    .line 2427
    .line 2428
    .line 2429
    .line 2430
    .line 2431
    .line 2432
    .line 2433
    .line 2434
    .line 2435
    .line 2436
    .line 2437
    .line 2438
    .line 2439
    .line 2440
    .line 2441
    .line 2442
    .line 2443
    .line 2444
    .line 2445
    .line 2446
    .line 2447
    .line 2448
    .line 2449
    .line 2450
    .line 2451
    .line 2452
    .line 2453
    .line 2454
    .line 2455
    .line 2456
    .line 2457
    .line 2458
    .line 2459
    .line 2460
    .line 2461
    .line 2462
    .line 2463
    .line 2464
    .line 2465
    .line 2466
    .line 2467
    .line 2468
    .line 2469
    .line 2470
    .line 2471
    .line 2472
    .line 2473
    .line 2474
    .line 2475
    .line 2476
    .line 2477
    .line 2478
    .line 2479
    .line 2480
    .line 2481
    .line 2482
    .line 2483
    .line 2484
    .line 2485
    .line 2486
    .line 2487
    .line 2488
    .line 2489
    .line 2490
    .line 2491
    .line 2492
    .line 2493
    .line 2494
    .line 2495
    .line 2496
    .line 2497
    .line 2498
    .line 2499
    .line 2500
    .line 2501
    .line 2502
    .line 2503
    .line 2504
    .line 2505
    .line 2506
    .line 2507
    .line 2508
    .line 2509
    .line 2510
    .line 2511
    .line 2512
    .line 2513
    .line 2514
    .line 2515
    .line 2516
    .line 2517
    .line 2518
    .line 2519
    .line 2520
    .line 2521
    .line 2522
    .line 2523
    .line 2524
    .line 2525
    .line 2526
    .line 2527
    .line 2528
    .line 2529
    .line 2530
    .line 2531
    .line 2532
    .line 2533
    .line 2534
    .line 2535
    .line 2536
    .line 2537
    .line 2538
    .line 2539
    .line 2540
    .line 2541
    .line 2542
    .line 2543
    .line 2544
    .line 2545
    .line 2546
    .line 2547
    .line 2548
    .line 2549
    .line 2550
    .line 2551
    .line 2552
    .line 2553
    .line 2554
    .line 2555
    .line 2556
    .line 2557
    .line 2558
    .line 2559
    .line 2560
    .line 2561
    .line 2562
    .line 2563
    .line 2564
    .line 2565
    .line 2566
    .line 2567
    .line 2568
    .line 2569
    .line 2570
    .line 2571
    .line 2572
    .line 2573
    .line 2574
    .line 2575
    .line 2576
    .line 2577
    .line 2578
    .line 2579
    .line 2580
    .line 2581
    .line 2582
    .line 2583
    .line 2584
    .line 2585
    .line 2586
    .line 2587
    .line 2588
    .line 2589
    .line 2590
    .line 2591
    .line 2592
    .line 2593
    .line 2594
    .line 2595
    .line 2596
    .line 2597
    .line 2598
    .line 2599
    .line 2600
    .line 2601
    .line 2602
    .line 2603
    .line 2604
    .line 2605
    .line 2606
    .line 2607
    .line 2608
    .line 2609
    .line 2610
    .line 2611
    .line 2612
    .line 2613
    .line 2614
    .line 2615
    .line 2616
    .line 2617
    .line 2618
    .line 2619
    .line 2620
    .line 2621
    .line 2622
    .line 2623
    .line 2624
    .line 2625
    .line 2626
    .line 2627
    .line 2628
    .line 2629
    .line 2630
    .line 2631
    .line 2632
    .line 2633
.end method

.method public final f(Landroidx/constraintlayout/motion/widget/A;)V
    .locals 4

    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/motion/widget/p;->b:Landroid/view/View;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->getX()F

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    float-to-int v0, v0

    .line 8
    int-to-float v0, v0

    .line 9
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/p;->b:Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/view/View;->getY()F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    float-to-int v1, v1

    .line 16
    int-to-float v1, v1

    .line 17
    iget-object v2, p0, Landroidx/constraintlayout/motion/widget/p;->b:Landroid/view/View;

    .line 18
    .line 19
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v2

    .line 23
    int-to-float v2, v2

    .line 24
    iget-object v3, p0, Landroidx/constraintlayout/motion/widget/p;->b:Landroid/view/View;

    .line 25
    .line 26
    invoke-virtual {v3}, Landroid/view/View;->getHeight()I

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    int-to-float v3, v3

    .line 31
    invoke-virtual {p1, v0, v1, v2, v3}, Landroidx/constraintlayout/motion/widget/A;->d(FFFF)V

    .line 32
    .line 33
    .line 34
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final h(IIJ)V
    .locals 55

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const-string v1, "translationY"

    .line 4
    .line 5
    const-string v2, "translationX"

    .line 6
    .line 7
    const-string v3, "scaleY"

    .line 8
    .line 9
    const-string v4, "scaleX"

    .line 10
    .line 11
    const-string v5, "rotationY"

    .line 12
    .line 13
    const-string v6, "rotationX"

    .line 14
    .line 15
    const-string v7, "progress"

    .line 16
    .line 17
    const-string v8, "transitionPathRotate"

    .line 18
    .line 19
    const-string v9, "rotation"

    .line 20
    .line 21
    const-string v10, "elevation"

    .line 22
    .line 23
    const-string v11, "alpha"

    .line 24
    .line 25
    new-instance v21, Ljava/util/HashSet;

    .line 26
    .line 27
    invoke-direct/range {v21 .. v21}, Ljava/util/HashSet;-><init>()V

    .line 28
    .line 29
    .line 30
    new-instance v12, Ljava/util/HashSet;

    .line 31
    .line 32
    invoke-direct {v12}, Ljava/util/HashSet;-><init>()V

    .line 33
    .line 34
    .line 35
    const/16 v22, 0x1

    .line 36
    .line 37
    new-instance v15, Ljava/util/HashSet;

    .line 38
    .line 39
    invoke-direct {v15}, Ljava/util/HashSet;-><init>()V

    .line 40
    .line 41
    .line 42
    new-instance v14, Ljava/util/HashSet;

    .line 43
    .line 44
    invoke-direct {v14}, Ljava/util/HashSet;-><init>()V

    .line 45
    .line 46
    .line 47
    new-instance v13, Ljava/util/HashMap;

    .line 48
    .line 49
    invoke-direct {v13}, Ljava/util/HashMap;-><init>()V

    .line 50
    .line 51
    .line 52
    move-object/from16 v25, v13

    .line 53
    .line 54
    iget v13, v0, Landroidx/constraintlayout/motion/widget/p;->B:I

    .line 55
    .line 56
    move-object/from16 v26, v12

    .line 57
    .line 58
    iget-object v12, v0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 59
    .line 60
    move-object/from16 v27, v14

    .line 61
    .line 62
    const/4 v14, -0x1

    .line 63
    if-eq v13, v14, :cond_0

    .line 64
    .line 65
    iput v13, v12, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 66
    .line 67
    :cond_0
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/p;->h:Landroidx/constraintlayout/motion/widget/n;

    .line 68
    .line 69
    iget v14, v13, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 70
    .line 71
    move-object/from16 v28, v12

    .line 72
    .line 73
    iget-object v12, v0, Landroidx/constraintlayout/motion/widget/p;->i:Landroidx/constraintlayout/motion/widget/n;

    .line 74
    .line 75
    iget v0, v12, Landroidx/constraintlayout/motion/widget/n;->o:F

    .line 76
    .line 77
    invoke-static {v14, v0}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    if-eqz v0, :cond_1

    .line 82
    .line 83
    invoke-virtual {v15, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 84
    .line 85
    .line 86
    :cond_1
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 87
    .line 88
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->p:F

    .line 89
    .line 90
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_2

    .line 95
    .line 96
    invoke-virtual {v15, v10}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 97
    .line 98
    .line 99
    :cond_2
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->m:I

    .line 100
    .line 101
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->m:I

    .line 102
    .line 103
    if-eq v0, v14, :cond_4

    .line 104
    .line 105
    move/from16 v29, v0

    .line 106
    .line 107
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->l:I

    .line 108
    .line 109
    if-nez v0, :cond_4

    .line 110
    .line 111
    if-eqz v29, :cond_3

    .line 112
    .line 113
    if-nez v14, :cond_4

    .line 114
    .line 115
    :cond_3
    invoke-virtual {v15, v11}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 116
    .line 117
    .line 118
    :cond_4
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 119
    .line 120
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->q:F

    .line 121
    .line 122
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 123
    .line 124
    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    invoke-virtual {v15, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_5
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->z:F

    .line 132
    .line 133
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 134
    .line 135
    .line 136
    move-result v0

    .line 137
    if-eqz v0, :cond_6

    .line 138
    .line 139
    iget v0, v12, Landroidx/constraintlayout/motion/widget/n;->z:F

    .line 140
    .line 141
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-nez v0, :cond_7

    .line 146
    .line 147
    :cond_6
    invoke-virtual {v15, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 148
    .line 149
    .line 150
    :cond_7
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->A:F

    .line 151
    .line 152
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_8

    .line 157
    .line 158
    iget v0, v12, Landroidx/constraintlayout/motion/widget/n;->A:F

    .line 159
    .line 160
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    if-nez v0, :cond_9

    .line 165
    .line 166
    :cond_8
    invoke-virtual {v15, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 167
    .line 168
    .line 169
    :cond_9
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 170
    .line 171
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->r:F

    .line 172
    .line 173
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_a

    .line 178
    .line 179
    invoke-virtual {v15, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    :cond_a
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 183
    .line 184
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->k:F

    .line 185
    .line 186
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_b

    .line 191
    .line 192
    invoke-virtual {v15, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    :cond_b
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->u:F

    .line 196
    .line 197
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->u:F

    .line 198
    .line 199
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_c

    .line 204
    .line 205
    const-string v0, "transformPivotX"

    .line 206
    .line 207
    invoke-virtual {v15, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    :cond_c
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->v:F

    .line 211
    .line 212
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->v:F

    .line 213
    .line 214
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 215
    .line 216
    .line 217
    move-result v0

    .line 218
    if-eqz v0, :cond_d

    .line 219
    .line 220
    const-string v0, "transformPivotY"

    .line 221
    .line 222
    invoke-virtual {v15, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    :cond_d
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 226
    .line 227
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->s:F

    .line 228
    .line 229
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 230
    .line 231
    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_e

    .line 234
    .line 235
    invoke-virtual {v15, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 236
    .line 237
    .line 238
    :cond_e
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->t:F

    .line 239
    .line 240
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->t:F

    .line 241
    .line 242
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 243
    .line 244
    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_f

    .line 247
    .line 248
    invoke-virtual {v15, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 249
    .line 250
    .line 251
    :cond_f
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->w:F

    .line 252
    .line 253
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->w:F

    .line 254
    .line 255
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_10

    .line 260
    .line 261
    invoke-virtual {v15, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 262
    .line 263
    .line 264
    :cond_10
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->x:F

    .line 265
    .line 266
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->x:F

    .line 267
    .line 268
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 269
    .line 270
    .line 271
    move-result v0

    .line 272
    if-eqz v0, :cond_11

    .line 273
    .line 274
    invoke-virtual {v15, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 275
    .line 276
    .line 277
    :cond_11
    iget v0, v13, Landroidx/constraintlayout/motion/widget/n;->y:F

    .line 278
    .line 279
    iget v14, v12, Landroidx/constraintlayout/motion/widget/n;->y:F

    .line 280
    .line 281
    invoke-static {v0, v14}, Landroidx/constraintlayout/motion/widget/n;->c(FF)Z

    .line 282
    .line 283
    .line 284
    move-result v0

    .line 285
    if-eqz v0, :cond_12

    .line 286
    .line 287
    const-string v0, "translationZ"

    .line 288
    .line 289
    invoke-virtual {v15, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 290
    .line 291
    .line 292
    :cond_12
    move-object/from16 v0, p0

    .line 293
    .line 294
    iget-object v14, v0, Landroidx/constraintlayout/motion/widget/p;->w:Ljava/util/ArrayList;

    .line 295
    .line 296
    move-object/from16 v29, v12

    .line 297
    .line 298
    iget-object v12, v0, Landroidx/constraintlayout/motion/widget/p;->g:Landroidx/constraintlayout/motion/widget/A;

    .line 299
    .line 300
    move-object/from16 v30, v13

    .line 301
    .line 302
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/p;->u:Ljava/util/ArrayList;

    .line 303
    .line 304
    move-object/from16 v31, v6

    .line 305
    .line 306
    if-eqz v14, :cond_3b

    .line 307
    .line 308
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 309
    .line 310
    .line 311
    move-result v6

    .line 312
    move-object/from16 v34, v5

    .line 313
    .line 314
    const/4 v5, 0x0

    .line 315
    const/16 v35, 0x0

    .line 316
    .line 317
    :goto_0
    if-ge v5, v6, :cond_3a

    .line 318
    .line 319
    invoke-virtual {v14, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 320
    .line 321
    .line 322
    move-result-object v36

    .line 323
    add-int/lit8 v5, v5, 0x1

    .line 324
    .line 325
    move/from16 v37, v5

    .line 326
    .line 327
    move-object/from16 v5, v36

    .line 328
    .line 329
    check-cast v5, Landroidx/constraintlayout/motion/widget/b;

    .line 330
    .line 331
    move/from16 v36, v6

    .line 332
    .line 333
    instance-of v6, v5, Landroidx/constraintlayout/motion/widget/i;

    .line 334
    .line 335
    if-eqz v6, :cond_35

    .line 336
    .line 337
    check-cast v5, Landroidx/constraintlayout/motion/widget/i;

    .line 338
    .line 339
    new-instance v6, Landroidx/constraintlayout/motion/widget/A;

    .line 340
    .line 341
    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    .line 342
    .line 343
    .line 344
    move-object/from16 v38, v2

    .line 345
    .line 346
    const/4 v2, 0x0

    .line 347
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->l:I

    .line 348
    .line 349
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 350
    .line 351
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->s:F

    .line 352
    .line 353
    const/4 v2, -0x1

    .line 354
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 355
    .line 356
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->u:I

    .line 357
    .line 358
    const/high16 v2, 0x7fc00000    # Float.NaN

    .line 359
    .line 360
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->v:F

    .line 361
    .line 362
    const/4 v2, 0x0

    .line 363
    iput-object v2, v6, Landroidx/constraintlayout/motion/widget/A;->w:Landroidx/constraintlayout/motion/widget/p;

    .line 364
    .line 365
    new-instance v2, Ljava/util/LinkedHashMap;

    .line 366
    .line 367
    invoke-direct {v2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 368
    .line 369
    .line 370
    iput-object v2, v6, Landroidx/constraintlayout/motion/widget/A;->x:Ljava/util/LinkedHashMap;

    .line 371
    .line 372
    const/4 v2, 0x0

    .line 373
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->y:I

    .line 374
    .line 375
    move-object/from16 v39, v1

    .line 376
    .line 377
    const/16 v2, 0x12

    .line 378
    .line 379
    new-array v1, v2, [D

    .line 380
    .line 381
    iput-object v1, v6, Landroidx/constraintlayout/motion/widget/A;->z:[D

    .line 382
    .line 383
    new-array v1, v2, [D

    .line 384
    .line 385
    iput-object v1, v6, Landroidx/constraintlayout/motion/widget/A;->A:[D

    .line 386
    .line 387
    move-object/from16 v1, v28

    .line 388
    .line 389
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->u:I

    .line 390
    .line 391
    const/high16 v28, 0x42c80000    # 100.0f

    .line 392
    .line 393
    move-object/from16 v40, v7

    .line 394
    .line 395
    const/4 v7, -0x1

    .line 396
    if-eq v2, v7, :cond_1a

    .line 397
    .line 398
    iget v2, v5, Landroidx/constraintlayout/motion/widget/b;->a:I

    .line 399
    .line 400
    int-to-float v2, v2

    .line 401
    div-float v2, v2, v28

    .line 402
    .line 403
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 404
    .line 405
    iget v7, v5, Landroidx/constraintlayout/motion/widget/i;->h:I

    .line 406
    .line 407
    iput v7, v6, Landroidx/constraintlayout/motion/widget/A;->l:I

    .line 408
    .line 409
    iget v7, v5, Landroidx/constraintlayout/motion/widget/i;->m:I

    .line 410
    .line 411
    iput v7, v6, Landroidx/constraintlayout/motion/widget/A;->y:I

    .line 412
    .line 413
    iget v7, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 414
    .line 415
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 416
    .line 417
    .line 418
    move-result v7

    .line 419
    if-eqz v7, :cond_13

    .line 420
    .line 421
    move v7, v2

    .line 422
    :goto_1
    move-object/from16 v41, v4

    .line 423
    .line 424
    goto :goto_2

    .line 425
    :cond_13
    iget v7, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 426
    .line 427
    goto :goto_1

    .line 428
    :goto_2
    iget v4, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 429
    .line 430
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 431
    .line 432
    .line 433
    move-result v4

    .line 434
    if-eqz v4, :cond_14

    .line 435
    .line 436
    move v4, v2

    .line 437
    :goto_3
    move-object/from16 v42, v3

    .line 438
    .line 439
    goto :goto_4

    .line 440
    :cond_14
    iget v4, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 441
    .line 442
    goto :goto_3

    .line 443
    :goto_4
    iget v3, v12, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 444
    .line 445
    move/from16 v28, v3

    .line 446
    .line 447
    iget v3, v1, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 448
    .line 449
    sub-float v28, v28, v3

    .line 450
    .line 451
    move/from16 v43, v3

    .line 452
    .line 453
    iget v3, v12, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 454
    .line 455
    move/from16 v44, v3

    .line 456
    .line 457
    iget v3, v1, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 458
    .line 459
    sub-float v44, v44, v3

    .line 460
    .line 461
    move/from16 v45, v3

    .line 462
    .line 463
    iget v3, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 464
    .line 465
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->n:F

    .line 466
    .line 467
    mul-float v28, v28, v7

    .line 468
    .line 469
    add-float v3, v28, v43

    .line 470
    .line 471
    float-to-int v3, v3

    .line 472
    int-to-float v3, v3

    .line 473
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 474
    .line 475
    mul-float v44, v44, v4

    .line 476
    .line 477
    add-float v3, v44, v45

    .line 478
    .line 479
    float-to-int v3, v3

    .line 480
    int-to-float v3, v3

    .line 481
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 482
    .line 483
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->m:I

    .line 484
    .line 485
    move-object/from16 v43, v9

    .line 486
    .line 487
    const/4 v9, 0x2

    .line 488
    if-eq v3, v9, :cond_17

    .line 489
    .line 490
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 491
    .line 492
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 493
    .line 494
    .line 495
    move-result v3

    .line 496
    if-eqz v3, :cond_15

    .line 497
    .line 498
    move v3, v2

    .line 499
    goto :goto_5

    .line 500
    :cond_15
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 501
    .line 502
    :goto_5
    iget v4, v12, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 503
    .line 504
    iget v7, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 505
    .line 506
    invoke-static {v4, v7, v3, v7}, Lw3/a0;->a(FFFF)F

    .line 507
    .line 508
    .line 509
    move-result v3

    .line 510
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 511
    .line 512
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 513
    .line 514
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 515
    .line 516
    .line 517
    move-result v3

    .line 518
    if-eqz v3, :cond_16

    .line 519
    .line 520
    goto :goto_6

    .line 521
    :cond_16
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 522
    .line 523
    :goto_6
    iget v3, v12, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 524
    .line 525
    iget v4, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 526
    .line 527
    invoke-static {v3, v4, v2, v4}, Lw3/a0;->a(FFFF)F

    .line 528
    .line 529
    .line 530
    move-result v2

    .line 531
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 532
    .line 533
    goto :goto_9

    .line 534
    :cond_17
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 535
    .line 536
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 537
    .line 538
    .line 539
    move-result v3

    .line 540
    if-eqz v3, :cond_18

    .line 541
    .line 542
    iget v3, v12, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 543
    .line 544
    iget v4, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 545
    .line 546
    invoke-static {v3, v4, v2, v4}, Lw3/a0;->a(FFFF)F

    .line 547
    .line 548
    .line 549
    move-result v3

    .line 550
    goto :goto_7

    .line 551
    :cond_18
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 552
    .line 553
    invoke-static {v4, v7}, Ljava/lang/Math;->min(FF)F

    .line 554
    .line 555
    .line 556
    move-result v4

    .line 557
    mul-float v3, v3, v4

    .line 558
    .line 559
    :goto_7
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 560
    .line 561
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 562
    .line 563
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 564
    .line 565
    .line 566
    move-result v3

    .line 567
    if-eqz v3, :cond_19

    .line 568
    .line 569
    iget v3, v12, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 570
    .line 571
    iget v4, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 572
    .line 573
    invoke-static {v3, v4, v2, v4}, Lw3/a0;->a(FFFF)F

    .line 574
    .line 575
    .line 576
    move-result v2

    .line 577
    goto :goto_8

    .line 578
    :cond_19
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 579
    .line 580
    :goto_8
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 581
    .line 582
    :goto_9
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->u:I

    .line 583
    .line 584
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->u:I

    .line 585
    .line 586
    iget-object v2, v5, Landroidx/constraintlayout/motion/widget/i;->f:Ljava/lang/String;

    .line 587
    .line 588
    invoke-static {v2}, Lv/e;->c(Ljava/lang/String;)Lv/e;

    .line 589
    .line 590
    .line 591
    move-result-object v2

    .line 592
    iput-object v2, v6, Landroidx/constraintlayout/motion/widget/A;->k:Lv/e;

    .line 593
    .line 594
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->g:I

    .line 595
    .line 596
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 597
    .line 598
    :goto_a
    const/high16 v32, 0x7fc00000    # Float.NaN

    .line 599
    .line 600
    goto/16 :goto_24

    .line 601
    .line 602
    :cond_1a
    move-object/from16 v42, v3

    .line 603
    .line 604
    move-object/from16 v41, v4

    .line 605
    .line 606
    move-object/from16 v43, v9

    .line 607
    .line 608
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->m:I

    .line 609
    .line 610
    const/4 v7, 0x1

    .line 611
    if-eq v2, v7, :cond_2f

    .line 612
    .line 613
    const/4 v9, 0x2

    .line 614
    if-eq v2, v9, :cond_2a

    .line 615
    .line 616
    const/4 v7, 0x3

    .line 617
    if-eq v2, v7, :cond_21

    .line 618
    .line 619
    iget v2, v5, Landroidx/constraintlayout/motion/widget/b;->a:I

    .line 620
    .line 621
    int-to-float v2, v2

    .line 622
    div-float v2, v2, v28

    .line 623
    .line 624
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 625
    .line 626
    iget v7, v5, Landroidx/constraintlayout/motion/widget/i;->h:I

    .line 627
    .line 628
    iput v7, v6, Landroidx/constraintlayout/motion/widget/A;->l:I

    .line 629
    .line 630
    iget v7, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 631
    .line 632
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    .line 633
    .line 634
    .line 635
    move-result v7

    .line 636
    if-eqz v7, :cond_1b

    .line 637
    .line 638
    move v7, v2

    .line 639
    goto :goto_b

    .line 640
    :cond_1b
    iget v7, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 641
    .line 642
    :goto_b
    iget v9, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 643
    .line 644
    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    .line 645
    .line 646
    .line 647
    move-result v9

    .line 648
    if-eqz v9, :cond_1c

    .line 649
    .line 650
    move v9, v2

    .line 651
    goto :goto_c

    .line 652
    :cond_1c
    iget v9, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 653
    .line 654
    :goto_c
    iget v3, v12, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 655
    .line 656
    const/high16 v45, 0x40000000    # 2.0f

    .line 657
    .line 658
    iget v4, v1, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 659
    .line 660
    sub-float v28, v3, v4

    .line 661
    .line 662
    move/from16 v46, v2

    .line 663
    .line 664
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 665
    .line 666
    move/from16 v47, v2

    .line 667
    .line 668
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 669
    .line 670
    sub-float v48, v47, v2

    .line 671
    .line 672
    move/from16 v49, v2

    .line 673
    .line 674
    iget v2, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 675
    .line 676
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->n:F

    .line 677
    .line 678
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 679
    .line 680
    div-float v50, v4, v45

    .line 681
    .line 682
    add-float v50, v50, v2

    .line 683
    .line 684
    move/from16 v51, v2

    .line 685
    .line 686
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 687
    .line 688
    div-float v52, v49, v45

    .line 689
    .line 690
    add-float v52, v52, v2

    .line 691
    .line 692
    move/from16 v53, v2

    .line 693
    .line 694
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 695
    .line 696
    div-float v3, v3, v45

    .line 697
    .line 698
    add-float/2addr v3, v2

    .line 699
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 700
    .line 701
    div-float v47, v47, v45

    .line 702
    .line 703
    add-float v47, v47, v2

    .line 704
    .line 705
    sub-float v3, v3, v50

    .line 706
    .line 707
    sub-float v47, v47, v52

    .line 708
    .line 709
    mul-float v2, v3, v46

    .line 710
    .line 711
    add-float v2, v2, v51

    .line 712
    .line 713
    mul-float v28, v28, v7

    .line 714
    .line 715
    div-float v7, v28, v45

    .line 716
    .line 717
    sub-float/2addr v2, v7

    .line 718
    float-to-int v2, v2

    .line 719
    int-to-float v2, v2

    .line 720
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 721
    .line 722
    mul-float v2, v47, v46

    .line 723
    .line 724
    add-float v2, v2, v53

    .line 725
    .line 726
    mul-float v48, v48, v9

    .line 727
    .line 728
    div-float v9, v48, v45

    .line 729
    .line 730
    sub-float/2addr v2, v9

    .line 731
    float-to-int v2, v2

    .line 732
    int-to-float v2, v2

    .line 733
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 734
    .line 735
    add-float v4, v4, v28

    .line 736
    .line 737
    float-to-int v2, v4

    .line 738
    int-to-float v2, v2

    .line 739
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 740
    .line 741
    add-float v2, v49, v48

    .line 742
    .line 743
    float-to-int v2, v2

    .line 744
    int-to-float v2, v2

    .line 745
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 746
    .line 747
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 748
    .line 749
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 750
    .line 751
    .line 752
    move-result v2

    .line 753
    if-eqz v2, :cond_1d

    .line 754
    .line 755
    move/from16 v2, v46

    .line 756
    .line 757
    :goto_d
    const/high16 v32, 0x7fc00000    # Float.NaN

    .line 758
    .line 759
    goto :goto_e

    .line 760
    :cond_1d
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 761
    .line 762
    goto :goto_d

    .line 763
    :goto_e
    invoke-static/range {v32 .. v32}, Ljava/lang/Float;->isNaN(F)Z

    .line 764
    .line 765
    .line 766
    move-result v4

    .line 767
    if-eqz v4, :cond_1e

    .line 768
    .line 769
    const/4 v4, 0x0

    .line 770
    :goto_f
    move/from16 v28, v2

    .line 771
    .line 772
    goto :goto_10

    .line 773
    :cond_1e
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 774
    .line 775
    goto :goto_f

    .line 776
    :goto_10
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 777
    .line 778
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 779
    .line 780
    .line 781
    move-result v2

    .line 782
    if-eqz v2, :cond_1f

    .line 783
    .line 784
    move/from16 v2, v46

    .line 785
    .line 786
    goto :goto_11

    .line 787
    :cond_1f
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 788
    .line 789
    :goto_11
    invoke-static/range {v32 .. v32}, Ljava/lang/Float;->isNaN(F)Z

    .line 790
    .line 791
    .line 792
    move-result v45

    .line 793
    if-eqz v45, :cond_20

    .line 794
    .line 795
    const/16 v44, 0x0

    .line 796
    .line 797
    :goto_12
    move/from16 v45, v2

    .line 798
    .line 799
    const/4 v2, 0x0

    .line 800
    goto :goto_13

    .line 801
    :cond_20
    const/high16 v44, 0x7fc00000    # Float.NaN

    .line 802
    .line 803
    goto :goto_12

    .line 804
    :goto_13
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->y:I

    .line 805
    .line 806
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 807
    .line 808
    mul-float v28, v28, v3

    .line 809
    .line 810
    add-float v28, v28, v2

    .line 811
    .line 812
    mul-float v44, v44, v47

    .line 813
    .line 814
    add-float v44, v44, v28

    .line 815
    .line 816
    sub-float v2, v44, v7

    .line 817
    .line 818
    float-to-int v2, v2

    .line 819
    int-to-float v2, v2

    .line 820
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 821
    .line 822
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 823
    .line 824
    mul-float v3, v3, v4

    .line 825
    .line 826
    add-float/2addr v3, v2

    .line 827
    mul-float v47, v47, v45

    .line 828
    .line 829
    add-float v47, v47, v3

    .line 830
    .line 831
    sub-float v2, v47, v9

    .line 832
    .line 833
    float-to-int v2, v2

    .line 834
    int-to-float v2, v2

    .line 835
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 836
    .line 837
    iget-object v2, v5, Landroidx/constraintlayout/motion/widget/i;->f:Ljava/lang/String;

    .line 838
    .line 839
    invoke-static {v2}, Lv/e;->c(Ljava/lang/String;)Lv/e;

    .line 840
    .line 841
    .line 842
    move-result-object v2

    .line 843
    iput-object v2, v6, Landroidx/constraintlayout/motion/widget/A;->k:Lv/e;

    .line 844
    .line 845
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->g:I

    .line 846
    .line 847
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 848
    .line 849
    goto/16 :goto_a

    .line 850
    .line 851
    :cond_21
    const/high16 v45, 0x40000000    # 2.0f

    .line 852
    .line 853
    iget v2, v5, Landroidx/constraintlayout/motion/widget/b;->a:I

    .line 854
    .line 855
    int-to-float v2, v2

    .line 856
    div-float v2, v2, v28

    .line 857
    .line 858
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 859
    .line 860
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->h:I

    .line 861
    .line 862
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->l:I

    .line 863
    .line 864
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 865
    .line 866
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 867
    .line 868
    .line 869
    move-result v3

    .line 870
    if-eqz v3, :cond_22

    .line 871
    .line 872
    move v3, v2

    .line 873
    goto :goto_14

    .line 874
    :cond_22
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 875
    .line 876
    :goto_14
    iget v4, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 877
    .line 878
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 879
    .line 880
    .line 881
    move-result v4

    .line 882
    if-eqz v4, :cond_23

    .line 883
    .line 884
    move v4, v2

    .line 885
    goto :goto_15

    .line 886
    :cond_23
    iget v4, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 887
    .line 888
    :goto_15
    iget v7, v12, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 889
    .line 890
    iget v9, v1, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 891
    .line 892
    sub-float v28, v7, v9

    .line 893
    .line 894
    move/from16 v46, v2

    .line 895
    .line 896
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 897
    .line 898
    move/from16 v47, v2

    .line 899
    .line 900
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 901
    .line 902
    sub-float v48, v47, v2

    .line 903
    .line 904
    move/from16 v49, v2

    .line 905
    .line 906
    iget v2, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 907
    .line 908
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->n:F

    .line 909
    .line 910
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 911
    .line 912
    div-float v50, v9, v45

    .line 913
    .line 914
    add-float v50, v50, v2

    .line 915
    .line 916
    move/from16 v51, v2

    .line 917
    .line 918
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 919
    .line 920
    div-float v52, v49, v45

    .line 921
    .line 922
    add-float v52, v52, v2

    .line 923
    .line 924
    move/from16 v53, v2

    .line 925
    .line 926
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 927
    .line 928
    div-float v7, v7, v45

    .line 929
    .line 930
    add-float/2addr v7, v2

    .line 931
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 932
    .line 933
    div-float v47, v47, v45

    .line 934
    .line 935
    add-float v47, v47, v2

    .line 936
    .line 937
    cmpl-float v2, v50, v7

    .line 938
    .line 939
    if-lez v2, :cond_24

    .line 940
    .line 941
    move/from16 v54, v50

    .line 942
    .line 943
    move/from16 v50, v7

    .line 944
    .line 945
    move/from16 v7, v54

    .line 946
    .line 947
    :cond_24
    cmpl-float v2, v52, v47

    .line 948
    .line 949
    if-lez v2, :cond_25

    .line 950
    .line 951
    goto :goto_16

    .line 952
    :cond_25
    move/from16 v54, v52

    .line 953
    .line 954
    move/from16 v52, v47

    .line 955
    .line 956
    move/from16 v47, v54

    .line 957
    .line 958
    :goto_16
    sub-float v7, v7, v50

    .line 959
    .line 960
    sub-float v52, v52, v47

    .line 961
    .line 962
    mul-float v2, v7, v46

    .line 963
    .line 964
    add-float v2, v2, v51

    .line 965
    .line 966
    mul-float v28, v28, v3

    .line 967
    .line 968
    div-float v3, v28, v45

    .line 969
    .line 970
    sub-float/2addr v2, v3

    .line 971
    float-to-int v2, v2

    .line 972
    int-to-float v2, v2

    .line 973
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 974
    .line 975
    mul-float v2, v52, v46

    .line 976
    .line 977
    add-float v2, v2, v53

    .line 978
    .line 979
    mul-float v48, v48, v4

    .line 980
    .line 981
    div-float v4, v48, v45

    .line 982
    .line 983
    sub-float/2addr v2, v4

    .line 984
    float-to-int v2, v2

    .line 985
    int-to-float v2, v2

    .line 986
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 987
    .line 988
    add-float v9, v9, v28

    .line 989
    .line 990
    float-to-int v2, v9

    .line 991
    int-to-float v2, v2

    .line 992
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 993
    .line 994
    add-float v2, v49, v48

    .line 995
    .line 996
    float-to-int v2, v2

    .line 997
    int-to-float v2, v2

    .line 998
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 999
    .line 1000
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 1001
    .line 1002
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 1003
    .line 1004
    .line 1005
    move-result v2

    .line 1006
    if-eqz v2, :cond_26

    .line 1007
    .line 1008
    move/from16 v2, v46

    .line 1009
    .line 1010
    :goto_17
    const/high16 v32, 0x7fc00000    # Float.NaN

    .line 1011
    .line 1012
    goto :goto_18

    .line 1013
    :cond_26
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 1014
    .line 1015
    goto :goto_17

    .line 1016
    :goto_18
    invoke-static/range {v32 .. v32}, Ljava/lang/Float;->isNaN(F)Z

    .line 1017
    .line 1018
    .line 1019
    move-result v9

    .line 1020
    if-eqz v9, :cond_27

    .line 1021
    .line 1022
    const/4 v9, 0x0

    .line 1023
    :goto_19
    move/from16 v28, v2

    .line 1024
    .line 1025
    goto :goto_1a

    .line 1026
    :cond_27
    const/high16 v9, 0x7fc00000    # Float.NaN

    .line 1027
    .line 1028
    goto :goto_19

    .line 1029
    :goto_1a
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 1030
    .line 1031
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 1032
    .line 1033
    .line 1034
    move-result v2

    .line 1035
    if-eqz v2, :cond_28

    .line 1036
    .line 1037
    move/from16 v2, v46

    .line 1038
    .line 1039
    goto :goto_1b

    .line 1040
    :cond_28
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 1041
    .line 1042
    :goto_1b
    invoke-static/range {v32 .. v32}, Ljava/lang/Float;->isNaN(F)Z

    .line 1043
    .line 1044
    .line 1045
    move-result v45

    .line 1046
    if-eqz v45, :cond_29

    .line 1047
    .line 1048
    const/16 v44, 0x0

    .line 1049
    .line 1050
    :goto_1c
    move/from16 v45, v2

    .line 1051
    .line 1052
    const/4 v2, 0x0

    .line 1053
    goto :goto_1d

    .line 1054
    :cond_29
    const/high16 v44, 0x7fc00000    # Float.NaN

    .line 1055
    .line 1056
    goto :goto_1c

    .line 1057
    :goto_1d
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->y:I

    .line 1058
    .line 1059
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1060
    .line 1061
    mul-float v28, v28, v7

    .line 1062
    .line 1063
    add-float v28, v28, v2

    .line 1064
    .line 1065
    mul-float v44, v44, v52

    .line 1066
    .line 1067
    add-float v44, v44, v28

    .line 1068
    .line 1069
    sub-float v2, v44, v3

    .line 1070
    .line 1071
    float-to-int v2, v2

    .line 1072
    int-to-float v2, v2

    .line 1073
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1074
    .line 1075
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1076
    .line 1077
    mul-float v7, v7, v9

    .line 1078
    .line 1079
    add-float/2addr v7, v2

    .line 1080
    mul-float v52, v52, v45

    .line 1081
    .line 1082
    add-float v52, v52, v7

    .line 1083
    .line 1084
    sub-float v2, v52, v4

    .line 1085
    .line 1086
    float-to-int v2, v2

    .line 1087
    int-to-float v2, v2

    .line 1088
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1089
    .line 1090
    iget-object v2, v5, Landroidx/constraintlayout/motion/widget/i;->f:Ljava/lang/String;

    .line 1091
    .line 1092
    invoke-static {v2}, Lv/e;->c(Ljava/lang/String;)Lv/e;

    .line 1093
    .line 1094
    .line 1095
    move-result-object v2

    .line 1096
    iput-object v2, v6, Landroidx/constraintlayout/motion/widget/A;->k:Lv/e;

    .line 1097
    .line 1098
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->g:I

    .line 1099
    .line 1100
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 1101
    .line 1102
    goto/16 :goto_24

    .line 1103
    .line 1104
    :cond_2a
    const/high16 v32, 0x7fc00000    # Float.NaN

    .line 1105
    .line 1106
    const/high16 v45, 0x40000000    # 2.0f

    .line 1107
    .line 1108
    iget v2, v5, Landroidx/constraintlayout/motion/widget/b;->a:I

    .line 1109
    .line 1110
    int-to-float v2, v2

    .line 1111
    div-float v2, v2, v28

    .line 1112
    .line 1113
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 1114
    .line 1115
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->h:I

    .line 1116
    .line 1117
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->l:I

    .line 1118
    .line 1119
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 1120
    .line 1121
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 1122
    .line 1123
    .line 1124
    move-result v3

    .line 1125
    if-eqz v3, :cond_2b

    .line 1126
    .line 1127
    move v3, v2

    .line 1128
    goto :goto_1e

    .line 1129
    :cond_2b
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 1130
    .line 1131
    :goto_1e
    iget v4, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 1132
    .line 1133
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 1134
    .line 1135
    .line 1136
    move-result v4

    .line 1137
    if-eqz v4, :cond_2c

    .line 1138
    .line 1139
    move v4, v2

    .line 1140
    goto :goto_1f

    .line 1141
    :cond_2c
    iget v4, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 1142
    .line 1143
    :goto_1f
    iget v7, v12, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 1144
    .line 1145
    iget v9, v1, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 1146
    .line 1147
    sub-float v28, v7, v9

    .line 1148
    .line 1149
    move/from16 v44, v2

    .line 1150
    .line 1151
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 1152
    .line 1153
    move/from16 v46, v2

    .line 1154
    .line 1155
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 1156
    .line 1157
    sub-float v47, v46, v2

    .line 1158
    .line 1159
    move/from16 v48, v2

    .line 1160
    .line 1161
    iget v2, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 1162
    .line 1163
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->n:F

    .line 1164
    .line 1165
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1166
    .line 1167
    div-float v49, v9, v45

    .line 1168
    .line 1169
    add-float v49, v49, v2

    .line 1170
    .line 1171
    move/from16 v50, v2

    .line 1172
    .line 1173
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1174
    .line 1175
    div-float v51, v48, v45

    .line 1176
    .line 1177
    add-float v51, v51, v2

    .line 1178
    .line 1179
    move/from16 v52, v2

    .line 1180
    .line 1181
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1182
    .line 1183
    div-float v7, v7, v45

    .line 1184
    .line 1185
    add-float/2addr v7, v2

    .line 1186
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1187
    .line 1188
    div-float v46, v46, v45

    .line 1189
    .line 1190
    add-float v46, v46, v2

    .line 1191
    .line 1192
    sub-float v7, v7, v49

    .line 1193
    .line 1194
    sub-float v46, v46, v51

    .line 1195
    .line 1196
    mul-float v7, v7, v44

    .line 1197
    .line 1198
    add-float v7, v7, v50

    .line 1199
    .line 1200
    mul-float v28, v28, v3

    .line 1201
    .line 1202
    div-float v2, v28, v45

    .line 1203
    .line 1204
    sub-float/2addr v7, v2

    .line 1205
    float-to-int v2, v7

    .line 1206
    int-to-float v2, v2

    .line 1207
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1208
    .line 1209
    mul-float v46, v46, v44

    .line 1210
    .line 1211
    add-float v46, v46, v52

    .line 1212
    .line 1213
    mul-float v47, v47, v4

    .line 1214
    .line 1215
    div-float v2, v47, v45

    .line 1216
    .line 1217
    sub-float v2, v46, v2

    .line 1218
    .line 1219
    float-to-int v2, v2

    .line 1220
    int-to-float v2, v2

    .line 1221
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1222
    .line 1223
    add-float v9, v9, v28

    .line 1224
    .line 1225
    float-to-int v2, v9

    .line 1226
    int-to-float v2, v2

    .line 1227
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 1228
    .line 1229
    add-float v2, v48, v47

    .line 1230
    .line 1231
    float-to-int v2, v2

    .line 1232
    int-to-float v2, v2

    .line 1233
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 1234
    .line 1235
    const/4 v9, 0x2

    .line 1236
    iput v9, v6, Landroidx/constraintlayout/motion/widget/A;->y:I

    .line 1237
    .line 1238
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 1239
    .line 1240
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 1241
    .line 1242
    .line 1243
    move-result v2

    .line 1244
    if-nez v2, :cond_2d

    .line 1245
    .line 1246
    iget v2, v6, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 1247
    .line 1248
    float-to-int v2, v2

    .line 1249
    sub-int v2, p1, v2

    .line 1250
    .line 1251
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 1252
    .line 1253
    int-to-float v2, v2

    .line 1254
    mul-float v3, v3, v2

    .line 1255
    .line 1256
    float-to-int v2, v3

    .line 1257
    int-to-float v2, v2

    .line 1258
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1259
    .line 1260
    :cond_2d
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 1261
    .line 1262
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 1263
    .line 1264
    .line 1265
    move-result v2

    .line 1266
    if-nez v2, :cond_2e

    .line 1267
    .line 1268
    iget v2, v6, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 1269
    .line 1270
    float-to-int v2, v2

    .line 1271
    sub-int v2, p2, v2

    .line 1272
    .line 1273
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 1274
    .line 1275
    int-to-float v2, v2

    .line 1276
    mul-float v3, v3, v2

    .line 1277
    .line 1278
    float-to-int v2, v3

    .line 1279
    int-to-float v2, v2

    .line 1280
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1281
    .line 1282
    :cond_2e
    iget v2, v6, Landroidx/constraintlayout/motion/widget/A;->u:I

    .line 1283
    .line 1284
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->u:I

    .line 1285
    .line 1286
    iget-object v2, v5, Landroidx/constraintlayout/motion/widget/i;->f:Ljava/lang/String;

    .line 1287
    .line 1288
    invoke-static {v2}, Lv/e;->c(Ljava/lang/String;)Lv/e;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v2

    .line 1292
    iput-object v2, v6, Landroidx/constraintlayout/motion/widget/A;->k:Lv/e;

    .line 1293
    .line 1294
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->g:I

    .line 1295
    .line 1296
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 1297
    .line 1298
    goto/16 :goto_24

    .line 1299
    .line 1300
    :cond_2f
    const/high16 v32, 0x7fc00000    # Float.NaN

    .line 1301
    .line 1302
    const/high16 v45, 0x40000000    # 2.0f

    .line 1303
    .line 1304
    iget v2, v5, Landroidx/constraintlayout/motion/widget/b;->a:I

    .line 1305
    .line 1306
    int-to-float v2, v2

    .line 1307
    div-float v2, v2, v28

    .line 1308
    .line 1309
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 1310
    .line 1311
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->h:I

    .line 1312
    .line 1313
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->l:I

    .line 1314
    .line 1315
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 1316
    .line 1317
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 1318
    .line 1319
    .line 1320
    move-result v3

    .line 1321
    if-eqz v3, :cond_30

    .line 1322
    .line 1323
    move v3, v2

    .line 1324
    goto :goto_20

    .line 1325
    :cond_30
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->i:F

    .line 1326
    .line 1327
    :goto_20
    iget v4, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 1328
    .line 1329
    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    .line 1330
    .line 1331
    .line 1332
    move-result v4

    .line 1333
    if-eqz v4, :cond_31

    .line 1334
    .line 1335
    move v4, v2

    .line 1336
    goto :goto_21

    .line 1337
    :cond_31
    iget v4, v5, Landroidx/constraintlayout/motion/widget/i;->j:F

    .line 1338
    .line 1339
    :goto_21
    iget v7, v12, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 1340
    .line 1341
    iget v9, v1, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 1342
    .line 1343
    sub-float/2addr v7, v9

    .line 1344
    iget v9, v12, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 1345
    .line 1346
    move/from16 v28, v2

    .line 1347
    .line 1348
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 1349
    .line 1350
    sub-float/2addr v9, v2

    .line 1351
    iget v2, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 1352
    .line 1353
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->n:F

    .line 1354
    .line 1355
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 1356
    .line 1357
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 1358
    .line 1359
    .line 1360
    move-result v2

    .line 1361
    if-eqz v2, :cond_32

    .line 1362
    .line 1363
    goto :goto_22

    .line 1364
    :cond_32
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->k:F

    .line 1365
    .line 1366
    move/from16 v28, v2

    .line 1367
    .line 1368
    :goto_22
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1369
    .line 1370
    move/from16 v46, v2

    .line 1371
    .line 1372
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 1373
    .line 1374
    div-float v47, v2, v45

    .line 1375
    .line 1376
    add-float v47, v47, v46

    .line 1377
    .line 1378
    move/from16 v48, v2

    .line 1379
    .line 1380
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1381
    .line 1382
    move/from16 v49, v2

    .line 1383
    .line 1384
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 1385
    .line 1386
    div-float v50, v2, v45

    .line 1387
    .line 1388
    add-float v50, v50, v49

    .line 1389
    .line 1390
    move/from16 v51, v2

    .line 1391
    .line 1392
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1393
    .line 1394
    move/from16 v52, v2

    .line 1395
    .line 1396
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 1397
    .line 1398
    div-float v2, v2, v45

    .line 1399
    .line 1400
    add-float v2, v2, v52

    .line 1401
    .line 1402
    move/from16 v52, v2

    .line 1403
    .line 1404
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1405
    .line 1406
    move/from16 v53, v2

    .line 1407
    .line 1408
    iget v2, v12, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 1409
    .line 1410
    div-float v2, v2, v45

    .line 1411
    .line 1412
    add-float v2, v2, v53

    .line 1413
    .line 1414
    sub-float v47, v52, v47

    .line 1415
    .line 1416
    sub-float v2, v2, v50

    .line 1417
    .line 1418
    mul-float v50, v47, v28

    .line 1419
    .line 1420
    add-float v46, v46, v50

    .line 1421
    .line 1422
    mul-float v7, v7, v3

    .line 1423
    .line 1424
    div-float v3, v7, v45

    .line 1425
    .line 1426
    move/from16 v52, v3

    .line 1427
    .line 1428
    sub-float v3, v46, v52

    .line 1429
    .line 1430
    float-to-int v3, v3

    .line 1431
    int-to-float v3, v3

    .line 1432
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1433
    .line 1434
    mul-float v28, v28, v2

    .line 1435
    .line 1436
    add-float v3, v49, v28

    .line 1437
    .line 1438
    mul-float v9, v9, v4

    .line 1439
    .line 1440
    div-float v4, v9, v45

    .line 1441
    .line 1442
    sub-float/2addr v3, v4

    .line 1443
    float-to-int v3, v3

    .line 1444
    int-to-float v3, v3

    .line 1445
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1446
    .line 1447
    add-float v3, v48, v7

    .line 1448
    .line 1449
    float-to-int v3, v3

    .line 1450
    int-to-float v3, v3

    .line 1451
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 1452
    .line 1453
    add-float v3, v51, v9

    .line 1454
    .line 1455
    float-to-int v3, v3

    .line 1456
    int-to-float v3, v3

    .line 1457
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 1458
    .line 1459
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 1460
    .line 1461
    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    .line 1462
    .line 1463
    .line 1464
    move-result v3

    .line 1465
    if-eqz v3, :cond_33

    .line 1466
    .line 1467
    const/4 v3, 0x0

    .line 1468
    goto :goto_23

    .line 1469
    :cond_33
    iget v3, v5, Landroidx/constraintlayout/motion/widget/i;->l:F

    .line 1470
    .line 1471
    :goto_23
    neg-float v2, v2

    .line 1472
    mul-float v2, v2, v3

    .line 1473
    .line 1474
    mul-float v47, v47, v3

    .line 1475
    .line 1476
    const/4 v7, 0x1

    .line 1477
    iput v7, v6, Landroidx/constraintlayout/motion/widget/A;->y:I

    .line 1478
    .line 1479
    iget v3, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1480
    .line 1481
    add-float v3, v3, v50

    .line 1482
    .line 1483
    sub-float v3, v3, v52

    .line 1484
    .line 1485
    float-to-int v3, v3

    .line 1486
    int-to-float v3, v3

    .line 1487
    iget v7, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1488
    .line 1489
    add-float v7, v7, v28

    .line 1490
    .line 1491
    sub-float/2addr v7, v4

    .line 1492
    float-to-int v4, v7

    .line 1493
    int-to-float v4, v4

    .line 1494
    add-float/2addr v3, v2

    .line 1495
    iput v3, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 1496
    .line 1497
    add-float v4, v4, v47

    .line 1498
    .line 1499
    iput v4, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 1500
    .line 1501
    iget v2, v6, Landroidx/constraintlayout/motion/widget/A;->u:I

    .line 1502
    .line 1503
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->u:I

    .line 1504
    .line 1505
    iget-object v2, v5, Landroidx/constraintlayout/motion/widget/i;->f:Ljava/lang/String;

    .line 1506
    .line 1507
    invoke-static {v2}, Lv/e;->c(Ljava/lang/String;)Lv/e;

    .line 1508
    .line 1509
    .line 1510
    move-result-object v2

    .line 1511
    iput-object v2, v6, Landroidx/constraintlayout/motion/widget/A;->k:Lv/e;

    .line 1512
    .line 1513
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->g:I

    .line 1514
    .line 1515
    iput v2, v6, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 1516
    .line 1517
    :goto_24
    invoke-static {v13, v6}, Ljava/util/Collections;->binarySearch(Ljava/util/List;Ljava/lang/Object;)I

    .line 1518
    .line 1519
    .line 1520
    move-result v2

    .line 1521
    neg-int v2, v2

    .line 1522
    const/16 v22, 0x1

    .line 1523
    .line 1524
    add-int/lit8 v2, v2, -0x1

    .line 1525
    .line 1526
    invoke-virtual {v13, v2, v6}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 1527
    .line 1528
    .line 1529
    iget v2, v5, Landroidx/constraintlayout/motion/widget/i;->e:I

    .line 1530
    .line 1531
    const/4 v7, -0x1

    .line 1532
    if-eq v2, v7, :cond_34

    .line 1533
    .line 1534
    iput v2, v0, Landroidx/constraintlayout/motion/widget/p;->e:I

    .line 1535
    .line 1536
    :cond_34
    move-object/from16 v4, v25

    .line 1537
    .line 1538
    move-object/from16 v3, v26

    .line 1539
    .line 1540
    move-object/from16 v2, v27

    .line 1541
    .line 1542
    goto :goto_26

    .line 1543
    :cond_35
    move-object/from16 v39, v1

    .line 1544
    .line 1545
    move-object/from16 v38, v2

    .line 1546
    .line 1547
    move-object/from16 v42, v3

    .line 1548
    .line 1549
    move-object/from16 v41, v4

    .line 1550
    .line 1551
    move-object/from16 v40, v7

    .line 1552
    .line 1553
    move-object/from16 v43, v9

    .line 1554
    .line 1555
    move-object/from16 v1, v28

    .line 1556
    .line 1557
    const/high16 v32, 0x7fc00000    # Float.NaN

    .line 1558
    .line 1559
    instance-of v2, v5, Landroidx/constraintlayout/motion/widget/f;

    .line 1560
    .line 1561
    if-eqz v2, :cond_36

    .line 1562
    .line 1563
    move-object/from16 v2, v27

    .line 1564
    .line 1565
    invoke-virtual {v5, v2}, Landroidx/constraintlayout/motion/widget/b;->d(Ljava/util/HashSet;)V

    .line 1566
    .line 1567
    .line 1568
    move-object/from16 v4, v25

    .line 1569
    .line 1570
    move-object/from16 v3, v26

    .line 1571
    .line 1572
    goto :goto_26

    .line 1573
    :cond_36
    move-object/from16 v2, v27

    .line 1574
    .line 1575
    instance-of v3, v5, Landroidx/constraintlayout/motion/widget/k;

    .line 1576
    .line 1577
    if-eqz v3, :cond_37

    .line 1578
    .line 1579
    move-object/from16 v3, v26

    .line 1580
    .line 1581
    invoke-virtual {v5, v3}, Landroidx/constraintlayout/motion/widget/b;->d(Ljava/util/HashSet;)V

    .line 1582
    .line 1583
    .line 1584
    goto :goto_25

    .line 1585
    :cond_37
    move-object/from16 v3, v26

    .line 1586
    .line 1587
    instance-of v4, v5, Landroidx/constraintlayout/motion/widget/m;

    .line 1588
    .line 1589
    if-eqz v4, :cond_39

    .line 1590
    .line 1591
    if-nez v35, :cond_38

    .line 1592
    .line 1593
    new-instance v35, Ljava/util/ArrayList;

    .line 1594
    .line 1595
    invoke-direct/range {v35 .. v35}, Ljava/util/ArrayList;-><init>()V

    .line 1596
    .line 1597
    .line 1598
    :cond_38
    move-object/from16 v4, v35

    .line 1599
    .line 1600
    check-cast v5, Landroidx/constraintlayout/motion/widget/m;

    .line 1601
    .line 1602
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1603
    .line 1604
    .line 1605
    move-object/from16 v35, v4

    .line 1606
    .line 1607
    :goto_25
    move-object/from16 v4, v25

    .line 1608
    .line 1609
    goto :goto_26

    .line 1610
    :cond_39
    move-object/from16 v4, v25

    .line 1611
    .line 1612
    invoke-virtual {v5, v4}, Landroidx/constraintlayout/motion/widget/b;->f(Ljava/util/HashMap;)V

    .line 1613
    .line 1614
    .line 1615
    invoke-virtual {v5, v15}, Landroidx/constraintlayout/motion/widget/b;->d(Ljava/util/HashSet;)V

    .line 1616
    .line 1617
    .line 1618
    :goto_26
    move-object/from16 v28, v1

    .line 1619
    .line 1620
    move-object/from16 v27, v2

    .line 1621
    .line 1622
    move-object/from16 v26, v3

    .line 1623
    .line 1624
    move-object/from16 v25, v4

    .line 1625
    .line 1626
    move/from16 v6, v36

    .line 1627
    .line 1628
    move/from16 v5, v37

    .line 1629
    .line 1630
    move-object/from16 v2, v38

    .line 1631
    .line 1632
    move-object/from16 v1, v39

    .line 1633
    .line 1634
    move-object/from16 v7, v40

    .line 1635
    .line 1636
    move-object/from16 v4, v41

    .line 1637
    .line 1638
    move-object/from16 v3, v42

    .line 1639
    .line 1640
    move-object/from16 v9, v43

    .line 1641
    .line 1642
    const/16 v22, 0x1

    .line 1643
    .line 1644
    goto/16 :goto_0

    .line 1645
    .line 1646
    :cond_3a
    move-object/from16 v5, v35

    .line 1647
    .line 1648
    :goto_27
    move-object/from16 v39, v1

    .line 1649
    .line 1650
    move-object/from16 v38, v2

    .line 1651
    .line 1652
    move-object/from16 v42, v3

    .line 1653
    .line 1654
    move-object/from16 v41, v4

    .line 1655
    .line 1656
    move-object/from16 v40, v7

    .line 1657
    .line 1658
    move-object/from16 v43, v9

    .line 1659
    .line 1660
    move-object/from16 v4, v25

    .line 1661
    .line 1662
    move-object/from16 v3, v26

    .line 1663
    .line 1664
    move-object/from16 v2, v27

    .line 1665
    .line 1666
    move-object/from16 v1, v28

    .line 1667
    .line 1668
    const/high16 v32, 0x7fc00000    # Float.NaN

    .line 1669
    .line 1670
    goto :goto_28

    .line 1671
    :cond_3b
    move-object/from16 v34, v5

    .line 1672
    .line 1673
    const/4 v5, 0x0

    .line 1674
    goto :goto_27

    .line 1675
    :goto_28
    if-eqz v5, :cond_3c

    .line 1676
    .line 1677
    const/4 v6, 0x0

    .line 1678
    new-array v7, v6, [Landroidx/constraintlayout/motion/widget/m;

    .line 1679
    .line 1680
    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 1681
    .line 1682
    .line 1683
    move-result-object v5

    .line 1684
    check-cast v5, [Landroidx/constraintlayout/motion/widget/m;

    .line 1685
    .line 1686
    iput-object v5, v0, Landroidx/constraintlayout/motion/widget/p;->A:[Landroidx/constraintlayout/motion/widget/m;

    .line 1687
    .line 1688
    :cond_3c
    invoke-virtual {v15}, Ljava/util/HashSet;->isEmpty()Z

    .line 1689
    .line 1690
    .line 1691
    move-result v5

    .line 1692
    const-string v6, "CUSTOM,"

    .line 1693
    .line 1694
    const-string v7, ","

    .line 1695
    .line 1696
    if-nez v5, :cond_57

    .line 1697
    .line 1698
    new-instance v5, Ljava/util/HashMap;

    .line 1699
    .line 1700
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 1701
    .line 1702
    .line 1703
    iput-object v5, v0, Landroidx/constraintlayout/motion/widget/p;->y:Ljava/util/HashMap;

    .line 1704
    .line 1705
    invoke-virtual {v15}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 1706
    .line 1707
    .line 1708
    move-result-object v5

    .line 1709
    :goto_29
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 1710
    .line 1711
    .line 1712
    move-result v9

    .line 1713
    if-eqz v9, :cond_52

    .line 1714
    .line 1715
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1716
    .line 1717
    .line 1718
    move-result-object v9

    .line 1719
    check-cast v9, Ljava/lang/String;

    .line 1720
    .line 1721
    invoke-virtual {v9, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 1722
    .line 1723
    .line 1724
    move-result v25

    .line 1725
    if-eqz v25, :cond_40

    .line 1726
    .line 1727
    move-object/from16 v27, v2

    .line 1728
    .line 1729
    new-instance v2, Landroid/util/SparseArray;

    .line 1730
    .line 1731
    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    .line 1732
    .line 1733
    .line 1734
    invoke-virtual {v9, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1735
    .line 1736
    .line 1737
    move-result-object v25

    .line 1738
    move-object/from16 v26, v3

    .line 1739
    .line 1740
    const/16 v22, 0x1

    .line 1741
    .line 1742
    aget-object v3, v25, v22

    .line 1743
    .line 1744
    move-object/from16 p1, v5

    .line 1745
    .line 1746
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 1747
    .line 1748
    .line 1749
    move-result v5

    .line 1750
    move-object/from16 v25, v15

    .line 1751
    .line 1752
    const/4 v15, 0x0

    .line 1753
    :goto_2a
    if-ge v15, v5, :cond_3f

    .line 1754
    .line 1755
    invoke-virtual {v14, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1756
    .line 1757
    .line 1758
    move-result-object v28

    .line 1759
    add-int/lit8 v15, v15, 0x1

    .line 1760
    .line 1761
    move/from16 p2, v5

    .line 1762
    .line 1763
    move-object/from16 v5, v28

    .line 1764
    .line 1765
    check-cast v5, Landroidx/constraintlayout/motion/widget/b;

    .line 1766
    .line 1767
    move/from16 v28, v15

    .line 1768
    .line 1769
    iget-object v15, v5, Landroidx/constraintlayout/motion/widget/b;->d:Ljava/util/HashMap;

    .line 1770
    .line 1771
    if-nez v15, :cond_3e

    .line 1772
    .line 1773
    :cond_3d
    :goto_2b
    move/from16 v5, p2

    .line 1774
    .line 1775
    move/from16 v15, v28

    .line 1776
    .line 1777
    const/16 v22, 0x1

    .line 1778
    .line 1779
    goto :goto_2a

    .line 1780
    :cond_3e
    invoke-virtual {v15, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1781
    .line 1782
    .line 1783
    move-result-object v15

    .line 1784
    check-cast v15, Landroidx/constraintlayout/widget/a;

    .line 1785
    .line 1786
    if-eqz v15, :cond_3d

    .line 1787
    .line 1788
    iget v5, v5, Landroidx/constraintlayout/motion/widget/b;->a:I

    .line 1789
    .line 1790
    invoke-virtual {v2, v5, v15}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 1791
    .line 1792
    .line 1793
    goto :goto_2b

    .line 1794
    :cond_3f
    new-instance v3, Ly/h;

    .line 1795
    .line 1796
    invoke-direct {v3}, Ly/k;-><init>()V

    .line 1797
    .line 1798
    .line 1799
    invoke-virtual {v9, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 1800
    .line 1801
    .line 1802
    move-result-object v5

    .line 1803
    const/16 v22, 0x1

    .line 1804
    .line 1805
    aget-object v5, v5, v22

    .line 1806
    .line 1807
    iput-object v2, v3, Ly/h;->f:Landroid/util/SparseArray;

    .line 1808
    .line 1809
    move-object/from16 v28, v1

    .line 1810
    .line 1811
    move-object/from16 v35, v12

    .line 1812
    .line 1813
    move-object/from16 v36, v13

    .line 1814
    .line 1815
    move-object/from16 v1, v39

    .line 1816
    .line 1817
    move-object/from16 v15, v40

    .line 1818
    .line 1819
    move-object/from16 v5, v41

    .line 1820
    .line 1821
    move-object/from16 v2, v43

    .line 1822
    .line 1823
    move-object v12, v3

    .line 1824
    move-object/from16 v3, v42

    .line 1825
    .line 1826
    goto/16 :goto_33

    .line 1827
    .line 1828
    :cond_40
    move-object/from16 v27, v2

    .line 1829
    .line 1830
    move-object/from16 v26, v3

    .line 1831
    .line 1832
    move-object/from16 p1, v5

    .line 1833
    .line 1834
    move-object/from16 v25, v15

    .line 1835
    .line 1836
    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    .line 1837
    .line 1838
    .line 1839
    move-result v2

    .line 1840
    sparse-switch v2, :sswitch_data_0

    .line 1841
    .line 1842
    .line 1843
    :goto_2c
    move-object/from16 v28, v1

    .line 1844
    .line 1845
    move-object/from16 v35, v12

    .line 1846
    .line 1847
    move-object/from16 v36, v13

    .line 1848
    .line 1849
    move-object/from16 v13, v31

    .line 1850
    .line 1851
    move-object/from16 v12, v38

    .line 1852
    .line 1853
    move-object/from16 v1, v39

    .line 1854
    .line 1855
    move-object/from16 v15, v40

    .line 1856
    .line 1857
    move-object/from16 v5, v41

    .line 1858
    .line 1859
    move-object/from16 v3, v42

    .line 1860
    .line 1861
    move-object/from16 v2, v43

    .line 1862
    .line 1863
    :goto_2d
    const/16 v31, -0x1

    .line 1864
    .line 1865
    goto/16 :goto_31

    .line 1866
    .line 1867
    :sswitch_0
    const-string v2, "waveOffset"

    .line 1868
    .line 1869
    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1870
    .line 1871
    .line 1872
    move-result v2

    .line 1873
    if-nez v2, :cond_41

    .line 1874
    .line 1875
    goto :goto_2c

    .line 1876
    :cond_41
    const/16 v2, 0xf

    .line 1877
    .line 1878
    move-object/from16 v28, v1

    .line 1879
    .line 1880
    move-object/from16 v35, v12

    .line 1881
    .line 1882
    move-object/from16 v36, v13

    .line 1883
    .line 1884
    move-object/from16 v13, v31

    .line 1885
    .line 1886
    move-object/from16 v12, v38

    .line 1887
    .line 1888
    move-object/from16 v1, v39

    .line 1889
    .line 1890
    move-object/from16 v15, v40

    .line 1891
    .line 1892
    move-object/from16 v5, v41

    .line 1893
    .line 1894
    move-object/from16 v3, v42

    .line 1895
    .line 1896
    move-object/from16 v2, v43

    .line 1897
    .line 1898
    const/16 v31, 0xf

    .line 1899
    .line 1900
    goto/16 :goto_31

    .line 1901
    .line 1902
    :sswitch_1
    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1903
    .line 1904
    .line 1905
    move-result v2

    .line 1906
    if-nez v2, :cond_42

    .line 1907
    .line 1908
    goto :goto_2c

    .line 1909
    :cond_42
    const/16 v2, 0xe

    .line 1910
    .line 1911
    move-object/from16 v28, v1

    .line 1912
    .line 1913
    move-object/from16 v35, v12

    .line 1914
    .line 1915
    move-object/from16 v36, v13

    .line 1916
    .line 1917
    move-object/from16 v13, v31

    .line 1918
    .line 1919
    move-object/from16 v12, v38

    .line 1920
    .line 1921
    move-object/from16 v1, v39

    .line 1922
    .line 1923
    move-object/from16 v15, v40

    .line 1924
    .line 1925
    move-object/from16 v5, v41

    .line 1926
    .line 1927
    move-object/from16 v3, v42

    .line 1928
    .line 1929
    move-object/from16 v2, v43

    .line 1930
    .line 1931
    const/16 v31, 0xe

    .line 1932
    .line 1933
    goto/16 :goto_31

    .line 1934
    .line 1935
    :sswitch_2
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1936
    .line 1937
    .line 1938
    move-result v2

    .line 1939
    if-nez v2, :cond_43

    .line 1940
    .line 1941
    goto :goto_2c

    .line 1942
    :cond_43
    const/16 v2, 0xd

    .line 1943
    .line 1944
    move-object/from16 v28, v1

    .line 1945
    .line 1946
    move-object/from16 v35, v12

    .line 1947
    .line 1948
    move-object/from16 v36, v13

    .line 1949
    .line 1950
    move-object/from16 v13, v31

    .line 1951
    .line 1952
    move-object/from16 v12, v38

    .line 1953
    .line 1954
    move-object/from16 v1, v39

    .line 1955
    .line 1956
    move-object/from16 v15, v40

    .line 1957
    .line 1958
    move-object/from16 v5, v41

    .line 1959
    .line 1960
    move-object/from16 v3, v42

    .line 1961
    .line 1962
    move-object/from16 v2, v43

    .line 1963
    .line 1964
    const/16 v31, 0xd

    .line 1965
    .line 1966
    goto/16 :goto_31

    .line 1967
    .line 1968
    :sswitch_3
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 1969
    .line 1970
    .line 1971
    move-result v2

    .line 1972
    if-nez v2, :cond_44

    .line 1973
    .line 1974
    goto/16 :goto_2c

    .line 1975
    .line 1976
    :cond_44
    const/16 v2, 0xc

    .line 1977
    .line 1978
    move-object/from16 v28, v1

    .line 1979
    .line 1980
    move-object/from16 v35, v12

    .line 1981
    .line 1982
    move-object/from16 v36, v13

    .line 1983
    .line 1984
    move-object/from16 v13, v31

    .line 1985
    .line 1986
    move-object/from16 v12, v38

    .line 1987
    .line 1988
    move-object/from16 v1, v39

    .line 1989
    .line 1990
    move-object/from16 v15, v40

    .line 1991
    .line 1992
    move-object/from16 v5, v41

    .line 1993
    .line 1994
    move-object/from16 v3, v42

    .line 1995
    .line 1996
    move-object/from16 v2, v43

    .line 1997
    .line 1998
    const/16 v31, 0xc

    .line 1999
    .line 2000
    goto/16 :goto_31

    .line 2001
    .line 2002
    :sswitch_4
    move-object/from16 v2, v43

    .line 2003
    .line 2004
    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2005
    .line 2006
    .line 2007
    move-result v3

    .line 2008
    if-nez v3, :cond_45

    .line 2009
    .line 2010
    goto/16 :goto_2e

    .line 2011
    .line 2012
    :cond_45
    const/16 v3, 0xb

    .line 2013
    .line 2014
    move-object/from16 v28, v1

    .line 2015
    .line 2016
    move-object/from16 v35, v12

    .line 2017
    .line 2018
    move-object/from16 v36, v13

    .line 2019
    .line 2020
    move-object/from16 v13, v31

    .line 2021
    .line 2022
    move-object/from16 v12, v38

    .line 2023
    .line 2024
    move-object/from16 v1, v39

    .line 2025
    .line 2026
    move-object/from16 v15, v40

    .line 2027
    .line 2028
    move-object/from16 v5, v41

    .line 2029
    .line 2030
    move-object/from16 v3, v42

    .line 2031
    .line 2032
    const/16 v31, 0xb

    .line 2033
    .line 2034
    goto/16 :goto_31

    .line 2035
    .line 2036
    :sswitch_5
    move-object/from16 v2, v43

    .line 2037
    .line 2038
    const-string v3, "transformPivotY"

    .line 2039
    .line 2040
    invoke-virtual {v9, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2041
    .line 2042
    .line 2043
    move-result v3

    .line 2044
    if-nez v3, :cond_46

    .line 2045
    .line 2046
    goto :goto_2e

    .line 2047
    :cond_46
    const/16 v3, 0xa

    .line 2048
    .line 2049
    move-object/from16 v28, v1

    .line 2050
    .line 2051
    move-object/from16 v35, v12

    .line 2052
    .line 2053
    move-object/from16 v36, v13

    .line 2054
    .line 2055
    move-object/from16 v13, v31

    .line 2056
    .line 2057
    move-object/from16 v12, v38

    .line 2058
    .line 2059
    move-object/from16 v1, v39

    .line 2060
    .line 2061
    move-object/from16 v15, v40

    .line 2062
    .line 2063
    move-object/from16 v5, v41

    .line 2064
    .line 2065
    move-object/from16 v3, v42

    .line 2066
    .line 2067
    const/16 v31, 0xa

    .line 2068
    .line 2069
    goto/16 :goto_31

    .line 2070
    .line 2071
    :sswitch_6
    move-object/from16 v2, v43

    .line 2072
    .line 2073
    const-string v3, "transformPivotX"

    .line 2074
    .line 2075
    invoke-virtual {v9, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2076
    .line 2077
    .line 2078
    move-result v3

    .line 2079
    if-nez v3, :cond_47

    .line 2080
    .line 2081
    goto :goto_2e

    .line 2082
    :cond_47
    move-object/from16 v28, v1

    .line 2083
    .line 2084
    move-object/from16 v35, v12

    .line 2085
    .line 2086
    move-object/from16 v36, v13

    .line 2087
    .line 2088
    move-object/from16 v13, v31

    .line 2089
    .line 2090
    move-object/from16 v12, v38

    .line 2091
    .line 2092
    move-object/from16 v1, v39

    .line 2093
    .line 2094
    move-object/from16 v15, v40

    .line 2095
    .line 2096
    move-object/from16 v5, v41

    .line 2097
    .line 2098
    move-object/from16 v3, v42

    .line 2099
    .line 2100
    const/16 v31, 0x9

    .line 2101
    .line 2102
    goto/16 :goto_31

    .line 2103
    .line 2104
    :sswitch_7
    move-object/from16 v2, v43

    .line 2105
    .line 2106
    const-string v3, "waveVariesBy"

    .line 2107
    .line 2108
    invoke-virtual {v9, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2109
    .line 2110
    .line 2111
    move-result v3

    .line 2112
    if-nez v3, :cond_48

    .line 2113
    .line 2114
    :goto_2e
    move-object/from16 v28, v1

    .line 2115
    .line 2116
    move-object/from16 v35, v12

    .line 2117
    .line 2118
    move-object/from16 v36, v13

    .line 2119
    .line 2120
    move-object/from16 v13, v31

    .line 2121
    .line 2122
    move-object/from16 v12, v38

    .line 2123
    .line 2124
    move-object/from16 v1, v39

    .line 2125
    .line 2126
    move-object/from16 v15, v40

    .line 2127
    .line 2128
    move-object/from16 v5, v41

    .line 2129
    .line 2130
    move-object/from16 v3, v42

    .line 2131
    .line 2132
    goto/16 :goto_2d

    .line 2133
    .line 2134
    :cond_48
    move-object/from16 v28, v1

    .line 2135
    .line 2136
    move-object/from16 v35, v12

    .line 2137
    .line 2138
    move-object/from16 v36, v13

    .line 2139
    .line 2140
    move-object/from16 v13, v31

    .line 2141
    .line 2142
    move-object/from16 v12, v38

    .line 2143
    .line 2144
    move-object/from16 v1, v39

    .line 2145
    .line 2146
    move-object/from16 v15, v40

    .line 2147
    .line 2148
    move-object/from16 v5, v41

    .line 2149
    .line 2150
    move-object/from16 v3, v42

    .line 2151
    .line 2152
    const/16 v31, 0x8

    .line 2153
    .line 2154
    goto/16 :goto_31

    .line 2155
    .line 2156
    :sswitch_8
    move-object/from16 v3, v42

    .line 2157
    .line 2158
    move-object/from16 v2, v43

    .line 2159
    .line 2160
    invoke-virtual {v9, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2161
    .line 2162
    .line 2163
    move-result v5

    .line 2164
    move-object/from16 v28, v1

    .line 2165
    .line 2166
    move-object/from16 v35, v12

    .line 2167
    .line 2168
    move-object/from16 v36, v13

    .line 2169
    .line 2170
    move-object/from16 v13, v31

    .line 2171
    .line 2172
    move-object/from16 v12, v38

    .line 2173
    .line 2174
    move-object/from16 v1, v39

    .line 2175
    .line 2176
    move-object/from16 v15, v40

    .line 2177
    .line 2178
    if-nez v5, :cond_49

    .line 2179
    .line 2180
    move-object/from16 v5, v41

    .line 2181
    .line 2182
    goto/16 :goto_2d

    .line 2183
    .line 2184
    :cond_49
    move-object/from16 v5, v41

    .line 2185
    .line 2186
    const/16 v31, 0x7

    .line 2187
    .line 2188
    goto/16 :goto_31

    .line 2189
    .line 2190
    :sswitch_9
    move-object/from16 v5, v41

    .line 2191
    .line 2192
    move-object/from16 v3, v42

    .line 2193
    .line 2194
    move-object/from16 v2, v43

    .line 2195
    .line 2196
    invoke-virtual {v9, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2197
    .line 2198
    .line 2199
    move-result v15

    .line 2200
    move-object/from16 v28, v1

    .line 2201
    .line 2202
    move-object/from16 v35, v12

    .line 2203
    .line 2204
    move-object/from16 v36, v13

    .line 2205
    .line 2206
    move-object/from16 v13, v31

    .line 2207
    .line 2208
    move-object/from16 v12, v38

    .line 2209
    .line 2210
    move-object/from16 v1, v39

    .line 2211
    .line 2212
    if-nez v15, :cond_4a

    .line 2213
    .line 2214
    move-object/from16 v15, v40

    .line 2215
    .line 2216
    goto/16 :goto_2d

    .line 2217
    .line 2218
    :cond_4a
    move-object/from16 v15, v40

    .line 2219
    .line 2220
    const/16 v31, 0x6

    .line 2221
    .line 2222
    goto/16 :goto_31

    .line 2223
    .line 2224
    :sswitch_a
    move-object/from16 v15, v40

    .line 2225
    .line 2226
    move-object/from16 v5, v41

    .line 2227
    .line 2228
    move-object/from16 v3, v42

    .line 2229
    .line 2230
    move-object/from16 v2, v43

    .line 2231
    .line 2232
    invoke-virtual {v9, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2233
    .line 2234
    .line 2235
    move-result v28

    .line 2236
    if-nez v28, :cond_4b

    .line 2237
    .line 2238
    move-object/from16 v28, v1

    .line 2239
    .line 2240
    move-object/from16 v35, v12

    .line 2241
    .line 2242
    move-object/from16 v36, v13

    .line 2243
    .line 2244
    move-object/from16 v13, v31

    .line 2245
    .line 2246
    move-object/from16 v12, v38

    .line 2247
    .line 2248
    goto :goto_2f

    .line 2249
    :cond_4b
    move-object/from16 v28, v1

    .line 2250
    .line 2251
    move-object/from16 v35, v12

    .line 2252
    .line 2253
    move-object/from16 v36, v13

    .line 2254
    .line 2255
    move-object/from16 v13, v31

    .line 2256
    .line 2257
    move-object/from16 v12, v38

    .line 2258
    .line 2259
    move-object/from16 v1, v39

    .line 2260
    .line 2261
    const/16 v31, 0x5

    .line 2262
    .line 2263
    goto/16 :goto_31

    .line 2264
    .line 2265
    :sswitch_b
    move-object/from16 v28, v1

    .line 2266
    .line 2267
    move-object/from16 v15, v40

    .line 2268
    .line 2269
    move-object/from16 v5, v41

    .line 2270
    .line 2271
    move-object/from16 v3, v42

    .line 2272
    .line 2273
    move-object/from16 v2, v43

    .line 2274
    .line 2275
    const-string v1, "translationZ"

    .line 2276
    .line 2277
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2278
    .line 2279
    .line 2280
    move-result v1

    .line 2281
    move-object/from16 v35, v12

    .line 2282
    .line 2283
    move-object/from16 v36, v13

    .line 2284
    .line 2285
    move-object/from16 v13, v31

    .line 2286
    .line 2287
    move-object/from16 v12, v38

    .line 2288
    .line 2289
    if-nez v1, :cond_4c

    .line 2290
    .line 2291
    :goto_2f
    move-object/from16 v1, v39

    .line 2292
    .line 2293
    goto/16 :goto_2d

    .line 2294
    .line 2295
    :cond_4c
    move-object/from16 v1, v39

    .line 2296
    .line 2297
    const/16 v31, 0x4

    .line 2298
    .line 2299
    goto/16 :goto_31

    .line 2300
    .line 2301
    :sswitch_c
    move-object/from16 v28, v1

    .line 2302
    .line 2303
    move-object/from16 v1, v39

    .line 2304
    .line 2305
    move-object/from16 v15, v40

    .line 2306
    .line 2307
    move-object/from16 v5, v41

    .line 2308
    .line 2309
    move-object/from16 v3, v42

    .line 2310
    .line 2311
    move-object/from16 v2, v43

    .line 2312
    .line 2313
    invoke-virtual {v9, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2314
    .line 2315
    .line 2316
    move-result v35

    .line 2317
    if-nez v35, :cond_4d

    .line 2318
    .line 2319
    move-object/from16 v35, v12

    .line 2320
    .line 2321
    move-object/from16 v36, v13

    .line 2322
    .line 2323
    move-object/from16 v13, v31

    .line 2324
    .line 2325
    move-object/from16 v12, v38

    .line 2326
    .line 2327
    goto/16 :goto_2d

    .line 2328
    .line 2329
    :cond_4d
    move-object/from16 v35, v12

    .line 2330
    .line 2331
    move-object/from16 v36, v13

    .line 2332
    .line 2333
    move-object/from16 v13, v31

    .line 2334
    .line 2335
    move-object/from16 v12, v38

    .line 2336
    .line 2337
    const/16 v31, 0x3

    .line 2338
    .line 2339
    goto/16 :goto_31

    .line 2340
    .line 2341
    :sswitch_d
    move-object/from16 v28, v1

    .line 2342
    .line 2343
    move-object/from16 v35, v12

    .line 2344
    .line 2345
    move-object/from16 v12, v38

    .line 2346
    .line 2347
    move-object/from16 v1, v39

    .line 2348
    .line 2349
    move-object/from16 v15, v40

    .line 2350
    .line 2351
    move-object/from16 v5, v41

    .line 2352
    .line 2353
    move-object/from16 v3, v42

    .line 2354
    .line 2355
    move-object/from16 v2, v43

    .line 2356
    .line 2357
    invoke-virtual {v9, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2358
    .line 2359
    .line 2360
    move-result v36

    .line 2361
    if-nez v36, :cond_4e

    .line 2362
    .line 2363
    move-object/from16 v36, v13

    .line 2364
    .line 2365
    goto :goto_30

    .line 2366
    :cond_4e
    move-object/from16 v36, v13

    .line 2367
    .line 2368
    move-object/from16 v13, v31

    .line 2369
    .line 2370
    const/16 v31, 0x2

    .line 2371
    .line 2372
    goto :goto_31

    .line 2373
    :sswitch_e
    move-object/from16 v28, v1

    .line 2374
    .line 2375
    move-object/from16 v35, v12

    .line 2376
    .line 2377
    move-object/from16 v36, v13

    .line 2378
    .line 2379
    move-object/from16 v13, v34

    .line 2380
    .line 2381
    move-object/from16 v12, v38

    .line 2382
    .line 2383
    move-object/from16 v1, v39

    .line 2384
    .line 2385
    move-object/from16 v15, v40

    .line 2386
    .line 2387
    move-object/from16 v5, v41

    .line 2388
    .line 2389
    move-object/from16 v3, v42

    .line 2390
    .line 2391
    move-object/from16 v2, v43

    .line 2392
    .line 2393
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2394
    .line 2395
    .line 2396
    move-result v34

    .line 2397
    if-nez v34, :cond_4f

    .line 2398
    .line 2399
    move-object/from16 v34, v13

    .line 2400
    .line 2401
    :goto_30
    move-object/from16 v13, v31

    .line 2402
    .line 2403
    goto/16 :goto_2d

    .line 2404
    .line 2405
    :cond_4f
    move-object/from16 v34, v13

    .line 2406
    .line 2407
    move-object/from16 v13, v31

    .line 2408
    .line 2409
    const/16 v31, 0x1

    .line 2410
    .line 2411
    goto :goto_31

    .line 2412
    :sswitch_f
    move-object/from16 v28, v1

    .line 2413
    .line 2414
    move-object/from16 v35, v12

    .line 2415
    .line 2416
    move-object/from16 v36, v13

    .line 2417
    .line 2418
    move-object/from16 v13, v31

    .line 2419
    .line 2420
    move-object/from16 v12, v38

    .line 2421
    .line 2422
    move-object/from16 v1, v39

    .line 2423
    .line 2424
    move-object/from16 v15, v40

    .line 2425
    .line 2426
    move-object/from16 v5, v41

    .line 2427
    .line 2428
    move-object/from16 v3, v42

    .line 2429
    .line 2430
    move-object/from16 v2, v43

    .line 2431
    .line 2432
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 2433
    .line 2434
    .line 2435
    move-result v31

    .line 2436
    if-nez v31, :cond_50

    .line 2437
    .line 2438
    goto/16 :goto_2d

    .line 2439
    .line 2440
    :cond_50
    const/16 v31, 0x0

    .line 2441
    .line 2442
    :goto_31
    packed-switch v31, :pswitch_data_0

    .line 2443
    .line 2444
    .line 2445
    move-object/from16 v38, v12

    .line 2446
    .line 2447
    move-object/from16 v31, v13

    .line 2448
    .line 2449
    const/4 v12, 0x0

    .line 2450
    goto/16 :goto_33

    .line 2451
    .line 2452
    :pswitch_0
    move-object/from16 v31, v13

    .line 2453
    .line 2454
    new-instance v13, Ly/g;

    .line 2455
    .line 2456
    move-object/from16 v38, v12

    .line 2457
    .line 2458
    const/4 v12, 0x0

    .line 2459
    invoke-direct {v13, v12}, Ly/g;-><init>(I)V

    .line 2460
    .line 2461
    .line 2462
    :goto_32
    move-object v12, v13

    .line 2463
    goto/16 :goto_33

    .line 2464
    .line 2465
    :pswitch_1
    move-object/from16 v38, v12

    .line 2466
    .line 2467
    move-object/from16 v31, v13

    .line 2468
    .line 2469
    const/4 v12, 0x0

    .line 2470
    new-instance v13, Ly/g;

    .line 2471
    .line 2472
    invoke-direct {v13, v12}, Ly/g;-><init>(I)V

    .line 2473
    .line 2474
    .line 2475
    goto :goto_32

    .line 2476
    :pswitch_2
    move-object/from16 v38, v12

    .line 2477
    .line 2478
    move-object/from16 v31, v13

    .line 2479
    .line 2480
    new-instance v12, Ly/i;

    .line 2481
    .line 2482
    invoke-direct {v12}, Ly/k;-><init>()V

    .line 2483
    .line 2484
    .line 2485
    goto/16 :goto_33

    .line 2486
    .line 2487
    :pswitch_3
    move-object/from16 v38, v12

    .line 2488
    .line 2489
    move-object/from16 v31, v13

    .line 2490
    .line 2491
    new-instance v12, Ly/g;

    .line 2492
    .line 2493
    const/4 v13, 0x1

    .line 2494
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2495
    .line 2496
    .line 2497
    goto/16 :goto_33

    .line 2498
    .line 2499
    :pswitch_4
    move-object/from16 v38, v12

    .line 2500
    .line 2501
    move-object/from16 v31, v13

    .line 2502
    .line 2503
    new-instance v12, Ly/g;

    .line 2504
    .line 2505
    const/4 v13, 0x4

    .line 2506
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2507
    .line 2508
    .line 2509
    goto/16 :goto_33

    .line 2510
    .line 2511
    :pswitch_5
    move-object/from16 v38, v12

    .line 2512
    .line 2513
    move-object/from16 v31, v13

    .line 2514
    .line 2515
    new-instance v12, Ly/g;

    .line 2516
    .line 2517
    const/4 v13, 0x3

    .line 2518
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2519
    .line 2520
    .line 2521
    goto/16 :goto_33

    .line 2522
    .line 2523
    :pswitch_6
    move-object/from16 v38, v12

    .line 2524
    .line 2525
    move-object/from16 v31, v13

    .line 2526
    .line 2527
    new-instance v12, Ly/g;

    .line 2528
    .line 2529
    const/4 v13, 0x2

    .line 2530
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2531
    .line 2532
    .line 2533
    goto/16 :goto_33

    .line 2534
    .line 2535
    :pswitch_7
    move-object/from16 v38, v12

    .line 2536
    .line 2537
    move-object/from16 v31, v13

    .line 2538
    .line 2539
    new-instance v12, Ly/g;

    .line 2540
    .line 2541
    const/4 v13, 0x0

    .line 2542
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2543
    .line 2544
    .line 2545
    goto :goto_33

    .line 2546
    :pswitch_8
    move-object/from16 v38, v12

    .line 2547
    .line 2548
    move-object/from16 v31, v13

    .line 2549
    .line 2550
    new-instance v12, Ly/g;

    .line 2551
    .line 2552
    const/16 v13, 0x8

    .line 2553
    .line 2554
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2555
    .line 2556
    .line 2557
    goto :goto_33

    .line 2558
    :pswitch_9
    move-object/from16 v38, v12

    .line 2559
    .line 2560
    move-object/from16 v31, v13

    .line 2561
    .line 2562
    new-instance v12, Ly/g;

    .line 2563
    .line 2564
    const/4 v13, 0x7

    .line 2565
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2566
    .line 2567
    .line 2568
    goto :goto_33

    .line 2569
    :pswitch_a
    move-object/from16 v38, v12

    .line 2570
    .line 2571
    move-object/from16 v31, v13

    .line 2572
    .line 2573
    new-instance v12, Ly/j;

    .line 2574
    .line 2575
    invoke-direct {v12}, Ly/k;-><init>()V

    .line 2576
    .line 2577
    .line 2578
    const/4 v13, 0x0

    .line 2579
    iput-boolean v13, v12, Ly/j;->f:Z

    .line 2580
    .line 2581
    goto :goto_33

    .line 2582
    :pswitch_b
    move-object/from16 v38, v12

    .line 2583
    .line 2584
    move-object/from16 v31, v13

    .line 2585
    .line 2586
    new-instance v12, Ly/g;

    .line 2587
    .line 2588
    const/16 v13, 0xb

    .line 2589
    .line 2590
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2591
    .line 2592
    .line 2593
    goto :goto_33

    .line 2594
    :pswitch_c
    move-object/from16 v38, v12

    .line 2595
    .line 2596
    move-object/from16 v31, v13

    .line 2597
    .line 2598
    new-instance v12, Ly/g;

    .line 2599
    .line 2600
    const/16 v13, 0xa

    .line 2601
    .line 2602
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2603
    .line 2604
    .line 2605
    goto :goto_33

    .line 2606
    :pswitch_d
    move-object/from16 v38, v12

    .line 2607
    .line 2608
    move-object/from16 v31, v13

    .line 2609
    .line 2610
    new-instance v12, Ly/g;

    .line 2611
    .line 2612
    const/16 v13, 0x9

    .line 2613
    .line 2614
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2615
    .line 2616
    .line 2617
    goto :goto_33

    .line 2618
    :pswitch_e
    move-object/from16 v38, v12

    .line 2619
    .line 2620
    move-object/from16 v31, v13

    .line 2621
    .line 2622
    new-instance v12, Ly/g;

    .line 2623
    .line 2624
    const/4 v13, 0x6

    .line 2625
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2626
    .line 2627
    .line 2628
    goto :goto_33

    .line 2629
    :pswitch_f
    move-object/from16 v38, v12

    .line 2630
    .line 2631
    move-object/from16 v31, v13

    .line 2632
    .line 2633
    new-instance v12, Ly/g;

    .line 2634
    .line 2635
    const/4 v13, 0x5

    .line 2636
    invoke-direct {v12, v13}, Ly/g;-><init>(I)V

    .line 2637
    .line 2638
    .line 2639
    :goto_33
    if-nez v12, :cond_51

    .line 2640
    .line 2641
    :goto_34
    move-object/from16 v39, v1

    .line 2642
    .line 2643
    move-object/from16 v43, v2

    .line 2644
    .line 2645
    move-object/from16 v42, v3

    .line 2646
    .line 2647
    move-object/from16 v41, v5

    .line 2648
    .line 2649
    move-object/from16 v40, v15

    .line 2650
    .line 2651
    move-object/from16 v15, v25

    .line 2652
    .line 2653
    move-object/from16 v3, v26

    .line 2654
    .line 2655
    move-object/from16 v2, v27

    .line 2656
    .line 2657
    move-object/from16 v1, v28

    .line 2658
    .line 2659
    move-object/from16 v12, v35

    .line 2660
    .line 2661
    move-object/from16 v13, v36

    .line 2662
    .line 2663
    move-object/from16 v5, p1

    .line 2664
    .line 2665
    goto/16 :goto_29

    .line 2666
    .line 2667
    :cond_51
    iput-object v9, v12, Ly/k;->e:Ljava/lang/String;

    .line 2668
    .line 2669
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/p;->y:Ljava/util/HashMap;

    .line 2670
    .line 2671
    invoke-virtual {v13, v9, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2672
    .line 2673
    .line 2674
    goto :goto_34

    .line 2675
    :cond_52
    move-object/from16 v28, v1

    .line 2676
    .line 2677
    move-object/from16 v27, v2

    .line 2678
    .line 2679
    move-object/from16 v26, v3

    .line 2680
    .line 2681
    move-object/from16 v35, v12

    .line 2682
    .line 2683
    move-object/from16 v36, v13

    .line 2684
    .line 2685
    move-object/from16 v25, v15

    .line 2686
    .line 2687
    move-object/from16 v1, v39

    .line 2688
    .line 2689
    move-object/from16 v15, v40

    .line 2690
    .line 2691
    move-object/from16 v5, v41

    .line 2692
    .line 2693
    move-object/from16 v3, v42

    .line 2694
    .line 2695
    move-object/from16 v2, v43

    .line 2696
    .line 2697
    if-eqz v14, :cond_54

    .line 2698
    .line 2699
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 2700
    .line 2701
    .line 2702
    move-result v9

    .line 2703
    const/4 v12, 0x0

    .line 2704
    :goto_35
    if-ge v12, v9, :cond_54

    .line 2705
    .line 2706
    invoke-virtual {v14, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2707
    .line 2708
    .line 2709
    move-result-object v13

    .line 2710
    const/16 v22, 0x1

    .line 2711
    .line 2712
    add-int/lit8 v12, v12, 0x1

    .line 2713
    .line 2714
    check-cast v13, Landroidx/constraintlayout/motion/widget/b;

    .line 2715
    .line 2716
    move/from16 p1, v9

    .line 2717
    .line 2718
    instance-of v9, v13, Landroidx/constraintlayout/motion/widget/d;

    .line 2719
    .line 2720
    if-eqz v9, :cond_53

    .line 2721
    .line 2722
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/p;->y:Ljava/util/HashMap;

    .line 2723
    .line 2724
    invoke-virtual {v13, v9}, Landroidx/constraintlayout/motion/widget/b;->a(Ljava/util/HashMap;)V

    .line 2725
    .line 2726
    .line 2727
    :cond_53
    move/from16 v9, p1

    .line 2728
    .line 2729
    goto :goto_35

    .line 2730
    :cond_54
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/p;->y:Ljava/util/HashMap;

    .line 2731
    .line 2732
    move-object/from16 v12, v30

    .line 2733
    .line 2734
    const/4 v13, 0x0

    .line 2735
    invoke-virtual {v12, v9, v13}, Landroidx/constraintlayout/motion/widget/n;->a(Ljava/util/HashMap;I)V

    .line 2736
    .line 2737
    .line 2738
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/p;->y:Ljava/util/HashMap;

    .line 2739
    .line 2740
    const/16 v12, 0x64

    .line 2741
    .line 2742
    move-object/from16 v13, v29

    .line 2743
    .line 2744
    invoke-virtual {v13, v9, v12}, Landroidx/constraintlayout/motion/widget/n;->a(Ljava/util/HashMap;I)V

    .line 2745
    .line 2746
    .line 2747
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/p;->y:Ljava/util/HashMap;

    .line 2748
    .line 2749
    invoke-virtual {v9}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 2750
    .line 2751
    .line 2752
    move-result-object v9

    .line 2753
    invoke-interface {v9}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 2754
    .line 2755
    .line 2756
    move-result-object v9

    .line 2757
    :goto_36
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 2758
    .line 2759
    .line 2760
    move-result v12

    .line 2761
    if-eqz v12, :cond_58

    .line 2762
    .line 2763
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2764
    .line 2765
    .line 2766
    move-result-object v12

    .line 2767
    check-cast v12, Ljava/lang/String;

    .line 2768
    .line 2769
    invoke-virtual {v4, v12}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 2770
    .line 2771
    .line 2772
    move-result v13

    .line 2773
    if-eqz v13, :cond_55

    .line 2774
    .line 2775
    invoke-virtual {v4, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2776
    .line 2777
    .line 2778
    move-result-object v13

    .line 2779
    check-cast v13, Ljava/lang/Integer;

    .line 2780
    .line 2781
    if-eqz v13, :cond_55

    .line 2782
    .line 2783
    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    .line 2784
    .line 2785
    .line 2786
    move-result v13

    .line 2787
    :goto_37
    move-object/from16 p1, v9

    .line 2788
    .line 2789
    goto :goto_38

    .line 2790
    :cond_55
    const/4 v13, 0x0

    .line 2791
    goto :goto_37

    .line 2792
    :goto_38
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/p;->y:Ljava/util/HashMap;

    .line 2793
    .line 2794
    invoke-virtual {v9, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2795
    .line 2796
    .line 2797
    move-result-object v9

    .line 2798
    check-cast v9, Ly/k;

    .line 2799
    .line 2800
    if-eqz v9, :cond_56

    .line 2801
    .line 2802
    invoke-virtual {v9, v13}, Ly/k;->d(I)V

    .line 2803
    .line 2804
    .line 2805
    :cond_56
    move-object/from16 v9, p1

    .line 2806
    .line 2807
    goto :goto_36

    .line 2808
    :cond_57
    move-object/from16 v28, v1

    .line 2809
    .line 2810
    move-object/from16 v27, v2

    .line 2811
    .line 2812
    move-object/from16 v26, v3

    .line 2813
    .line 2814
    move-object/from16 v35, v12

    .line 2815
    .line 2816
    move-object/from16 v36, v13

    .line 2817
    .line 2818
    move-object/from16 v25, v15

    .line 2819
    .line 2820
    move-object/from16 v1, v39

    .line 2821
    .line 2822
    move-object/from16 v15, v40

    .line 2823
    .line 2824
    move-object/from16 v5, v41

    .line 2825
    .line 2826
    move-object/from16 v3, v42

    .line 2827
    .line 2828
    move-object/from16 v2, v43

    .line 2829
    .line 2830
    :cond_58
    invoke-virtual/range {v26 .. v26}, Ljava/util/HashSet;->isEmpty()Z

    .line 2831
    .line 2832
    .line 2833
    move-result v9

    .line 2834
    if-nez v9, :cond_70

    .line 2835
    .line 2836
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/p;->x:Ljava/util/HashMap;

    .line 2837
    .line 2838
    if-nez v9, :cond_59

    .line 2839
    .line 2840
    new-instance v9, Ljava/util/HashMap;

    .line 2841
    .line 2842
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 2843
    .line 2844
    .line 2845
    iput-object v9, v0, Landroidx/constraintlayout/motion/widget/p;->x:Ljava/util/HashMap;

    .line 2846
    .line 2847
    :cond_59
    invoke-virtual/range {v26 .. v26}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 2848
    .line 2849
    .line 2850
    move-result-object v9

    .line 2851
    :goto_39
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    .line 2852
    .line 2853
    .line 2854
    move-result v12

    .line 2855
    if-eqz v12, :cond_6c

    .line 2856
    .line 2857
    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 2858
    .line 2859
    .line 2860
    move-result-object v12

    .line 2861
    check-cast v12, Ljava/lang/String;

    .line 2862
    .line 2863
    iget-object v13, v0, Landroidx/constraintlayout/motion/widget/p;->x:Ljava/util/HashMap;

    .line 2864
    .line 2865
    invoke-virtual {v13, v12}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 2866
    .line 2867
    .line 2868
    move-result v13

    .line 2869
    if-eqz v13, :cond_5a

    .line 2870
    .line 2871
    goto :goto_39

    .line 2872
    :cond_5a
    invoke-virtual {v12, v6}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 2873
    .line 2874
    .line 2875
    move-result v13

    .line 2876
    if-eqz v13, :cond_5e

    .line 2877
    .line 2878
    new-instance v13, Landroid/util/SparseArray;

    .line 2879
    .line 2880
    invoke-direct {v13}, Landroid/util/SparseArray;-><init>()V

    .line 2881
    .line 2882
    .line 2883
    invoke-virtual {v12, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 2884
    .line 2885
    .line 2886
    move-result-object v26

    .line 2887
    move-object/from16 p1, v9

    .line 2888
    .line 2889
    const/16 v22, 0x1

    .line 2890
    .line 2891
    aget-object v9, v26, v22

    .line 2892
    .line 2893
    move-object/from16 p2, v6

    .line 2894
    .line 2895
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 2896
    .line 2897
    .line 2898
    move-result v6

    .line 2899
    move-object/from16 v26, v4

    .line 2900
    .line 2901
    const/4 v4, 0x0

    .line 2902
    :goto_3a
    if-ge v4, v6, :cond_5d

    .line 2903
    .line 2904
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 2905
    .line 2906
    .line 2907
    move-result-object v29

    .line 2908
    add-int/lit8 v4, v4, 0x1

    .line 2909
    .line 2910
    move/from16 v30, v4

    .line 2911
    .line 2912
    move-object/from16 v4, v29

    .line 2913
    .line 2914
    check-cast v4, Landroidx/constraintlayout/motion/widget/b;

    .line 2915
    .line 2916
    move/from16 v29, v6

    .line 2917
    .line 2918
    iget-object v6, v4, Landroidx/constraintlayout/motion/widget/b;->d:Ljava/util/HashMap;

    .line 2919
    .line 2920
    if-nez v6, :cond_5c

    .line 2921
    .line 2922
    :cond_5b
    :goto_3b
    move/from16 v6, v29

    .line 2923
    .line 2924
    move/from16 v4, v30

    .line 2925
    .line 2926
    const/16 v22, 0x1

    .line 2927
    .line 2928
    goto :goto_3a

    .line 2929
    :cond_5c
    invoke-virtual {v6, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2930
    .line 2931
    .line 2932
    move-result-object v6

    .line 2933
    check-cast v6, Landroidx/constraintlayout/widget/a;

    .line 2934
    .line 2935
    if-eqz v6, :cond_5b

    .line 2936
    .line 2937
    iget v4, v4, Landroidx/constraintlayout/motion/widget/b;->a:I

    .line 2938
    .line 2939
    invoke-virtual {v13, v4, v6}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 2940
    .line 2941
    .line 2942
    goto :goto_3b

    .line 2943
    :cond_5d
    new-instance v4, Ly/n;

    .line 2944
    .line 2945
    invoke-direct {v4}, Ly/q;-><init>()V

    .line 2946
    .line 2947
    .line 2948
    new-instance v6, Landroid/util/SparseArray;

    .line 2949
    .line 2950
    invoke-direct {v6}, Landroid/util/SparseArray;-><init>()V

    .line 2951
    .line 2952
    .line 2953
    iput-object v6, v4, Ly/n;->m:Landroid/util/SparseArray;

    .line 2954
    .line 2955
    invoke-virtual {v12, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 2956
    .line 2957
    .line 2958
    move-result-object v6

    .line 2959
    const/16 v22, 0x1

    .line 2960
    .line 2961
    aget-object v6, v6, v22

    .line 2962
    .line 2963
    iput-object v6, v4, Ly/n;->k:Ljava/lang/String;

    .line 2964
    .line 2965
    iput-object v13, v4, Ly/n;->l:Landroid/util/SparseArray;

    .line 2966
    .line 2967
    move-object/from16 v39, v1

    .line 2968
    .line 2969
    move-object/from16 v43, v2

    .line 2970
    .line 2971
    move-object v9, v4

    .line 2972
    move-object/from16 v6, v31

    .line 2973
    .line 2974
    move-object/from16 v13, v34

    .line 2975
    .line 2976
    move-object/from16 v4, v38

    .line 2977
    .line 2978
    :goto_3c
    move-wide/from16 v1, p3

    .line 2979
    .line 2980
    goto/16 :goto_42

    .line 2981
    .line 2982
    :cond_5e
    move-object/from16 v26, v4

    .line 2983
    .line 2984
    move-object/from16 p2, v6

    .line 2985
    .line 2986
    move-object/from16 p1, v9

    .line 2987
    .line 2988
    invoke-virtual {v12}, Ljava/lang/String;->hashCode()I

    .line 2989
    .line 2990
    .line 2991
    move-result v4

    .line 2992
    sparse-switch v4, :sswitch_data_1

    .line 2993
    .line 2994
    .line 2995
    :goto_3d
    move-object/from16 v6, v31

    .line 2996
    .line 2997
    move-object/from16 v13, v34

    .line 2998
    .line 2999
    move-object/from16 v4, v38

    .line 3000
    .line 3001
    :goto_3e
    const/4 v9, -0x1

    .line 3002
    goto/16 :goto_3f

    .line 3003
    .line 3004
    :sswitch_10
    invoke-virtual {v12, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3005
    .line 3006
    .line 3007
    move-result v4

    .line 3008
    if-nez v4, :cond_5f

    .line 3009
    .line 3010
    goto :goto_3d

    .line 3011
    :cond_5f
    const/16 v4, 0xb

    .line 3012
    .line 3013
    move-object/from16 v6, v31

    .line 3014
    .line 3015
    move-object/from16 v13, v34

    .line 3016
    .line 3017
    move-object/from16 v4, v38

    .line 3018
    .line 3019
    const/16 v9, 0xb

    .line 3020
    .line 3021
    goto/16 :goto_3f

    .line 3022
    .line 3023
    :sswitch_11
    invoke-virtual {v12, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3024
    .line 3025
    .line 3026
    move-result v4

    .line 3027
    if-nez v4, :cond_60

    .line 3028
    .line 3029
    goto :goto_3d

    .line 3030
    :cond_60
    const/16 v4, 0xa

    .line 3031
    .line 3032
    move-object/from16 v6, v31

    .line 3033
    .line 3034
    move-object/from16 v13, v34

    .line 3035
    .line 3036
    move-object/from16 v4, v38

    .line 3037
    .line 3038
    const/16 v9, 0xa

    .line 3039
    .line 3040
    goto/16 :goto_3f

    .line 3041
    .line 3042
    :sswitch_12
    invoke-virtual {v12, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3043
    .line 3044
    .line 3045
    move-result v4

    .line 3046
    if-nez v4, :cond_61

    .line 3047
    .line 3048
    goto :goto_3d

    .line 3049
    :cond_61
    move-object/from16 v6, v31

    .line 3050
    .line 3051
    move-object/from16 v13, v34

    .line 3052
    .line 3053
    move-object/from16 v4, v38

    .line 3054
    .line 3055
    const/16 v9, 0x9

    .line 3056
    .line 3057
    goto/16 :goto_3f

    .line 3058
    .line 3059
    :sswitch_13
    invoke-virtual {v12, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3060
    .line 3061
    .line 3062
    move-result v4

    .line 3063
    if-nez v4, :cond_62

    .line 3064
    .line 3065
    goto :goto_3d

    .line 3066
    :cond_62
    move-object/from16 v6, v31

    .line 3067
    .line 3068
    move-object/from16 v13, v34

    .line 3069
    .line 3070
    move-object/from16 v4, v38

    .line 3071
    .line 3072
    const/16 v9, 0x8

    .line 3073
    .line 3074
    goto/16 :goto_3f

    .line 3075
    .line 3076
    :sswitch_14
    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3077
    .line 3078
    .line 3079
    move-result v4

    .line 3080
    if-nez v4, :cond_63

    .line 3081
    .line 3082
    goto :goto_3d

    .line 3083
    :cond_63
    move-object/from16 v6, v31

    .line 3084
    .line 3085
    move-object/from16 v13, v34

    .line 3086
    .line 3087
    move-object/from16 v4, v38

    .line 3088
    .line 3089
    const/4 v9, 0x7

    .line 3090
    goto/16 :goto_3f

    .line 3091
    .line 3092
    :sswitch_15
    invoke-virtual {v12, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3093
    .line 3094
    .line 3095
    move-result v4

    .line 3096
    if-nez v4, :cond_64

    .line 3097
    .line 3098
    goto :goto_3d

    .line 3099
    :cond_64
    move-object/from16 v6, v31

    .line 3100
    .line 3101
    move-object/from16 v13, v34

    .line 3102
    .line 3103
    move-object/from16 v4, v38

    .line 3104
    .line 3105
    const/4 v9, 0x6

    .line 3106
    goto/16 :goto_3f

    .line 3107
    .line 3108
    :sswitch_16
    invoke-virtual {v12, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3109
    .line 3110
    .line 3111
    move-result v4

    .line 3112
    if-nez v4, :cond_65

    .line 3113
    .line 3114
    goto :goto_3d

    .line 3115
    :cond_65
    move-object/from16 v6, v31

    .line 3116
    .line 3117
    move-object/from16 v13, v34

    .line 3118
    .line 3119
    move-object/from16 v4, v38

    .line 3120
    .line 3121
    const/4 v9, 0x5

    .line 3122
    goto :goto_3f

    .line 3123
    :sswitch_17
    const-string v4, "translationZ"

    .line 3124
    .line 3125
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3126
    .line 3127
    .line 3128
    move-result v4

    .line 3129
    if-nez v4, :cond_66

    .line 3130
    .line 3131
    goto/16 :goto_3d

    .line 3132
    .line 3133
    :cond_66
    move-object/from16 v6, v31

    .line 3134
    .line 3135
    move-object/from16 v13, v34

    .line 3136
    .line 3137
    move-object/from16 v4, v38

    .line 3138
    .line 3139
    const/4 v9, 0x4

    .line 3140
    goto :goto_3f

    .line 3141
    :sswitch_18
    invoke-virtual {v12, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3142
    .line 3143
    .line 3144
    move-result v4

    .line 3145
    if-nez v4, :cond_67

    .line 3146
    .line 3147
    goto/16 :goto_3d

    .line 3148
    .line 3149
    :cond_67
    move-object/from16 v6, v31

    .line 3150
    .line 3151
    move-object/from16 v13, v34

    .line 3152
    .line 3153
    move-object/from16 v4, v38

    .line 3154
    .line 3155
    const/4 v9, 0x3

    .line 3156
    goto :goto_3f

    .line 3157
    :sswitch_19
    move-object/from16 v4, v38

    .line 3158
    .line 3159
    invoke-virtual {v12, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3160
    .line 3161
    .line 3162
    move-result v6

    .line 3163
    if-nez v6, :cond_68

    .line 3164
    .line 3165
    move-object/from16 v6, v31

    .line 3166
    .line 3167
    move-object/from16 v13, v34

    .line 3168
    .line 3169
    goto/16 :goto_3e

    .line 3170
    .line 3171
    :cond_68
    move-object/from16 v6, v31

    .line 3172
    .line 3173
    move-object/from16 v13, v34

    .line 3174
    .line 3175
    const/4 v9, 0x2

    .line 3176
    goto :goto_3f

    .line 3177
    :sswitch_1a
    move-object/from16 v13, v34

    .line 3178
    .line 3179
    move-object/from16 v4, v38

    .line 3180
    .line 3181
    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3182
    .line 3183
    .line 3184
    move-result v6

    .line 3185
    if-nez v6, :cond_69

    .line 3186
    .line 3187
    move-object/from16 v6, v31

    .line 3188
    .line 3189
    goto/16 :goto_3e

    .line 3190
    .line 3191
    :cond_69
    move-object/from16 v6, v31

    .line 3192
    .line 3193
    const/4 v9, 0x1

    .line 3194
    goto :goto_3f

    .line 3195
    :sswitch_1b
    move-object/from16 v6, v31

    .line 3196
    .line 3197
    move-object/from16 v13, v34

    .line 3198
    .line 3199
    move-object/from16 v4, v38

    .line 3200
    .line 3201
    invoke-virtual {v12, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 3202
    .line 3203
    .line 3204
    move-result v9

    .line 3205
    if-nez v9, :cond_6a

    .line 3206
    .line 3207
    goto/16 :goto_3e

    .line 3208
    .line 3209
    :cond_6a
    const/4 v9, 0x0

    .line 3210
    :goto_3f
    packed-switch v9, :pswitch_data_1

    .line 3211
    .line 3212
    .line 3213
    move-object/from16 v39, v1

    .line 3214
    .line 3215
    move-object/from16 v43, v2

    .line 3216
    .line 3217
    const/4 v9, 0x0

    .line 3218
    goto/16 :goto_3c

    .line 3219
    .line 3220
    :pswitch_10
    new-instance v9, Ly/m;

    .line 3221
    .line 3222
    move-object/from16 v39, v1

    .line 3223
    .line 3224
    const/4 v1, 0x0

    .line 3225
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3226
    .line 3227
    .line 3228
    :goto_40
    move-object/from16 v43, v2

    .line 3229
    .line 3230
    move-wide/from16 v1, p3

    .line 3231
    .line 3232
    goto/16 :goto_41

    .line 3233
    .line 3234
    :pswitch_11
    move-object/from16 v39, v1

    .line 3235
    .line 3236
    new-instance v9, Ly/o;

    .line 3237
    .line 3238
    invoke-direct {v9}, Ly/q;-><init>()V

    .line 3239
    .line 3240
    .line 3241
    goto :goto_40

    .line 3242
    :pswitch_12
    move-object/from16 v39, v1

    .line 3243
    .line 3244
    new-instance v9, Ly/m;

    .line 3245
    .line 3246
    const/4 v1, 0x1

    .line 3247
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3248
    .line 3249
    .line 3250
    goto :goto_40

    .line 3251
    :pswitch_13
    move-object/from16 v39, v1

    .line 3252
    .line 3253
    new-instance v9, Ly/m;

    .line 3254
    .line 3255
    const/4 v1, 0x2

    .line 3256
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3257
    .line 3258
    .line 3259
    goto :goto_40

    .line 3260
    :pswitch_14
    move-object/from16 v39, v1

    .line 3261
    .line 3262
    new-instance v9, Ly/m;

    .line 3263
    .line 3264
    const/4 v1, 0x6

    .line 3265
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3266
    .line 3267
    .line 3268
    goto :goto_40

    .line 3269
    :pswitch_15
    move-object/from16 v39, v1

    .line 3270
    .line 3271
    new-instance v9, Ly/m;

    .line 3272
    .line 3273
    const/4 v1, 0x5

    .line 3274
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3275
    .line 3276
    .line 3277
    goto :goto_40

    .line 3278
    :pswitch_16
    move-object/from16 v39, v1

    .line 3279
    .line 3280
    new-instance v9, Ly/p;

    .line 3281
    .line 3282
    invoke-direct {v9}, Ly/q;-><init>()V

    .line 3283
    .line 3284
    .line 3285
    const/4 v1, 0x0

    .line 3286
    iput-boolean v1, v9, Ly/p;->k:Z

    .line 3287
    .line 3288
    goto :goto_40

    .line 3289
    :pswitch_17
    move-object/from16 v39, v1

    .line 3290
    .line 3291
    new-instance v9, Ly/m;

    .line 3292
    .line 3293
    const/16 v1, 0x9

    .line 3294
    .line 3295
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3296
    .line 3297
    .line 3298
    goto :goto_40

    .line 3299
    :pswitch_18
    move-object/from16 v39, v1

    .line 3300
    .line 3301
    const/16 v1, 0x9

    .line 3302
    .line 3303
    new-instance v9, Ly/m;

    .line 3304
    .line 3305
    const/16 v1, 0x8

    .line 3306
    .line 3307
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3308
    .line 3309
    .line 3310
    goto :goto_40

    .line 3311
    :pswitch_19
    move-object/from16 v39, v1

    .line 3312
    .line 3313
    const/16 v1, 0x8

    .line 3314
    .line 3315
    new-instance v9, Ly/m;

    .line 3316
    .line 3317
    const/4 v1, 0x7

    .line 3318
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3319
    .line 3320
    .line 3321
    goto :goto_40

    .line 3322
    :pswitch_1a
    move-object/from16 v39, v1

    .line 3323
    .line 3324
    const/4 v1, 0x7

    .line 3325
    new-instance v9, Ly/m;

    .line 3326
    .line 3327
    const/4 v1, 0x4

    .line 3328
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3329
    .line 3330
    .line 3331
    goto :goto_40

    .line 3332
    :pswitch_1b
    move-object/from16 v39, v1

    .line 3333
    .line 3334
    new-instance v9, Ly/m;

    .line 3335
    .line 3336
    const/4 v1, 0x3

    .line 3337
    invoke-direct {v9, v1}, Ly/m;-><init>(I)V

    .line 3338
    .line 3339
    .line 3340
    goto :goto_40

    .line 3341
    :goto_41
    iput-wide v1, v9, Ly/q;->i:J

    .line 3342
    .line 3343
    :goto_42
    if-nez v9, :cond_6b

    .line 3344
    .line 3345
    :goto_43
    move-object/from16 v9, p1

    .line 3346
    .line 3347
    move-object/from16 v38, v4

    .line 3348
    .line 3349
    move-object/from16 v31, v6

    .line 3350
    .line 3351
    move-object/from16 v34, v13

    .line 3352
    .line 3353
    move-object/from16 v4, v26

    .line 3354
    .line 3355
    move-object/from16 v1, v39

    .line 3356
    .line 3357
    move-object/from16 v2, v43

    .line 3358
    .line 3359
    move-object/from16 v6, p2

    .line 3360
    .line 3361
    goto/16 :goto_39

    .line 3362
    .line 3363
    :cond_6b
    iput-object v12, v9, Ly/q;->f:Ljava/lang/String;

    .line 3364
    .line 3365
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->x:Ljava/util/HashMap;

    .line 3366
    .line 3367
    invoke-virtual {v1, v12, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3368
    .line 3369
    .line 3370
    goto :goto_43

    .line 3371
    :cond_6c
    move-object/from16 v26, v4

    .line 3372
    .line 3373
    move-object/from16 p2, v6

    .line 3374
    .line 3375
    if-eqz v14, :cond_6e

    .line 3376
    .line 3377
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 3378
    .line 3379
    .line 3380
    move-result v1

    .line 3381
    const/4 v2, 0x0

    .line 3382
    :cond_6d
    :goto_44
    if-ge v2, v1, :cond_6e

    .line 3383
    .line 3384
    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 3385
    .line 3386
    .line 3387
    move-result-object v3

    .line 3388
    const/16 v22, 0x1

    .line 3389
    .line 3390
    add-int/lit8 v2, v2, 0x1

    .line 3391
    .line 3392
    check-cast v3, Landroidx/constraintlayout/motion/widget/b;

    .line 3393
    .line 3394
    instance-of v4, v3, Landroidx/constraintlayout/motion/widget/k;

    .line 3395
    .line 3396
    if-eqz v4, :cond_6d

    .line 3397
    .line 3398
    check-cast v3, Landroidx/constraintlayout/motion/widget/k;

    .line 3399
    .line 3400
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/p;->x:Ljava/util/HashMap;

    .line 3401
    .line 3402
    invoke-virtual {v3, v4}, Landroidx/constraintlayout/motion/widget/k;->g(Ljava/util/HashMap;)V

    .line 3403
    .line 3404
    .line 3405
    goto :goto_44

    .line 3406
    :cond_6e
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->x:Ljava/util/HashMap;

    .line 3407
    .line 3408
    invoke-virtual {v1}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 3409
    .line 3410
    .line 3411
    move-result-object v1

    .line 3412
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 3413
    .line 3414
    .line 3415
    move-result-object v1

    .line 3416
    :goto_45
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 3417
    .line 3418
    .line 3419
    move-result v2

    .line 3420
    if-eqz v2, :cond_71

    .line 3421
    .line 3422
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 3423
    .line 3424
    .line 3425
    move-result-object v2

    .line 3426
    check-cast v2, Ljava/lang/String;

    .line 3427
    .line 3428
    move-object/from16 v4, v26

    .line 3429
    .line 3430
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    .line 3431
    .line 3432
    .line 3433
    move-result v3

    .line 3434
    if-eqz v3, :cond_6f

    .line 3435
    .line 3436
    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3437
    .line 3438
    .line 3439
    move-result-object v3

    .line 3440
    check-cast v3, Ljava/lang/Integer;

    .line 3441
    .line 3442
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    .line 3443
    .line 3444
    .line 3445
    move-result v3

    .line 3446
    goto :goto_46

    .line 3447
    :cond_6f
    const/4 v3, 0x0

    .line 3448
    :goto_46
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/p;->x:Ljava/util/HashMap;

    .line 3449
    .line 3450
    invoke-virtual {v5, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3451
    .line 3452
    .line 3453
    move-result-object v2

    .line 3454
    check-cast v2, Ly/q;

    .line 3455
    .line 3456
    invoke-virtual {v2, v3}, Ly/q;->e(I)V

    .line 3457
    .line 3458
    .line 3459
    move-object/from16 v26, v4

    .line 3460
    .line 3461
    goto :goto_45

    .line 3462
    :cond_70
    move-object/from16 p2, v6

    .line 3463
    .line 3464
    :cond_71
    invoke-virtual/range {v36 .. v36}, Ljava/util/ArrayList;->size()I

    .line 3465
    .line 3466
    .line 3467
    move-result v1

    .line 3468
    const/16 v23, 0x2

    .line 3469
    .line 3470
    add-int/lit8 v2, v1, 0x2

    .line 3471
    .line 3472
    new-array v3, v2, [Landroidx/constraintlayout/motion/widget/A;

    .line 3473
    .line 3474
    const/4 v13, 0x0

    .line 3475
    aput-object v28, v3, v13

    .line 3476
    .line 3477
    const/16 v22, 0x1

    .line 3478
    .line 3479
    add-int/lit8 v1, v1, 0x1

    .line 3480
    .line 3481
    aput-object v35, v3, v1

    .line 3482
    .line 3483
    invoke-virtual/range {v36 .. v36}, Ljava/util/ArrayList;->size()I

    .line 3484
    .line 3485
    .line 3486
    move-result v1

    .line 3487
    if-lez v1, :cond_72

    .line 3488
    .line 3489
    iget v1, v0, Landroidx/constraintlayout/motion/widget/p;->e:I

    .line 3490
    .line 3491
    const/4 v7, -0x1

    .line 3492
    if-ne v1, v7, :cond_72

    .line 3493
    .line 3494
    iput v13, v0, Landroidx/constraintlayout/motion/widget/p;->e:I

    .line 3495
    .line 3496
    :cond_72
    invoke-virtual/range {v36 .. v36}, Ljava/util/ArrayList;->size()I

    .line 3497
    .line 3498
    .line 3499
    move-result v1

    .line 3500
    const/4 v4, 0x1

    .line 3501
    const/4 v5, 0x0

    .line 3502
    :goto_47
    if-ge v5, v1, :cond_73

    .line 3503
    .line 3504
    move-object/from16 v6, v36

    .line 3505
    .line 3506
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 3507
    .line 3508
    .line 3509
    move-result-object v7

    .line 3510
    const/16 v22, 0x1

    .line 3511
    .line 3512
    add-int/lit8 v5, v5, 0x1

    .line 3513
    .line 3514
    check-cast v7, Landroidx/constraintlayout/motion/widget/A;

    .line 3515
    .line 3516
    add-int/lit8 v8, v4, 0x1

    .line 3517
    .line 3518
    aput-object v7, v3, v4

    .line 3519
    .line 3520
    move v4, v8

    .line 3521
    goto :goto_47

    .line 3522
    :cond_73
    new-instance v1, Ljava/util/HashSet;

    .line 3523
    .line 3524
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 3525
    .line 3526
    .line 3527
    move-object/from16 v4, v35

    .line 3528
    .line 3529
    iget-object v4, v4, Landroidx/constraintlayout/motion/widget/A;->x:Ljava/util/LinkedHashMap;

    .line 3530
    .line 3531
    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    .line 3532
    .line 3533
    .line 3534
    move-result-object v4

    .line 3535
    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 3536
    .line 3537
    .line 3538
    move-result-object v4

    .line 3539
    :goto_48
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 3540
    .line 3541
    .line 3542
    move-result v5

    .line 3543
    if-eqz v5, :cond_76

    .line 3544
    .line 3545
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 3546
    .line 3547
    .line 3548
    move-result-object v5

    .line 3549
    check-cast v5, Ljava/lang/String;

    .line 3550
    .line 3551
    move-object/from16 v6, v28

    .line 3552
    .line 3553
    iget-object v7, v6, Landroidx/constraintlayout/motion/widget/A;->x:Ljava/util/LinkedHashMap;

    .line 3554
    .line 3555
    invoke-virtual {v7, v5}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 3556
    .line 3557
    .line 3558
    move-result v7

    .line 3559
    if-eqz v7, :cond_74

    .line 3560
    .line 3561
    new-instance v7, Ljava/lang/StringBuilder;

    .line 3562
    .line 3563
    move-object/from16 v8, p2

    .line 3564
    .line 3565
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 3566
    .line 3567
    .line 3568
    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3569
    .line 3570
    .line 3571
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 3572
    .line 3573
    .line 3574
    move-result-object v7

    .line 3575
    move-object/from16 v9, v25

    .line 3576
    .line 3577
    invoke-virtual {v9, v7}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 3578
    .line 3579
    .line 3580
    move-result v7

    .line 3581
    if-nez v7, :cond_75

    .line 3582
    .line 3583
    invoke-virtual {v1, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 3584
    .line 3585
    .line 3586
    goto :goto_49

    .line 3587
    :cond_74
    move-object/from16 v8, p2

    .line 3588
    .line 3589
    move-object/from16 v9, v25

    .line 3590
    .line 3591
    :cond_75
    :goto_49
    move-object/from16 v28, v6

    .line 3592
    .line 3593
    move-object/from16 p2, v8

    .line 3594
    .line 3595
    move-object/from16 v25, v9

    .line 3596
    .line 3597
    goto :goto_48

    .line 3598
    :cond_76
    const/4 v13, 0x0

    .line 3599
    new-array v4, v13, [Ljava/lang/String;

    .line 3600
    .line 3601
    invoke-virtual {v1, v4}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 3602
    .line 3603
    .line 3604
    move-result-object v1

    .line 3605
    check-cast v1, [Ljava/lang/String;

    .line 3606
    .line 3607
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->r:[Ljava/lang/String;

    .line 3608
    .line 3609
    array-length v1, v1

    .line 3610
    new-array v1, v1, [I

    .line 3611
    .line 3612
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->s:[I

    .line 3613
    .line 3614
    const/4 v1, 0x0

    .line 3615
    :goto_4a
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/p;->r:[Ljava/lang/String;

    .line 3616
    .line 3617
    array-length v5, v4

    .line 3618
    if-ge v1, v5, :cond_79

    .line 3619
    .line 3620
    aget-object v4, v4, v1

    .line 3621
    .line 3622
    iget-object v5, v0, Landroidx/constraintlayout/motion/widget/p;->s:[I

    .line 3623
    .line 3624
    const/16 v24, 0x0

    .line 3625
    .line 3626
    aput v24, v5, v1

    .line 3627
    .line 3628
    const/4 v5, 0x0

    .line 3629
    :goto_4b
    if-ge v5, v2, :cond_77

    .line 3630
    .line 3631
    aget-object v6, v3, v5

    .line 3632
    .line 3633
    iget-object v6, v6, Landroidx/constraintlayout/motion/widget/A;->x:Ljava/util/LinkedHashMap;

    .line 3634
    .line 3635
    invoke-virtual {v6, v4}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 3636
    .line 3637
    .line 3638
    move-result v6

    .line 3639
    if-eqz v6, :cond_78

    .line 3640
    .line 3641
    aget-object v6, v3, v5

    .line 3642
    .line 3643
    iget-object v6, v6, Landroidx/constraintlayout/motion/widget/A;->x:Ljava/util/LinkedHashMap;

    .line 3644
    .line 3645
    invoke-virtual {v6, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3646
    .line 3647
    .line 3648
    move-result-object v6

    .line 3649
    check-cast v6, Landroidx/constraintlayout/widget/a;

    .line 3650
    .line 3651
    if-eqz v6, :cond_78

    .line 3652
    .line 3653
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/p;->s:[I

    .line 3654
    .line 3655
    aget v5, v4, v1

    .line 3656
    .line 3657
    invoke-virtual {v6}, Landroidx/constraintlayout/widget/a;->c()I

    .line 3658
    .line 3659
    .line 3660
    move-result v6

    .line 3661
    add-int/2addr v6, v5

    .line 3662
    aput v6, v4, v1

    .line 3663
    .line 3664
    :cond_77
    const/16 v22, 0x1

    .line 3665
    .line 3666
    goto :goto_4c

    .line 3667
    :cond_78
    const/16 v22, 0x1

    .line 3668
    .line 3669
    add-int/lit8 v5, v5, 0x1

    .line 3670
    .line 3671
    goto :goto_4b

    .line 3672
    :goto_4c
    add-int/lit8 v1, v1, 0x1

    .line 3673
    .line 3674
    goto :goto_4a

    .line 3675
    :cond_79
    const/16 v24, 0x0

    .line 3676
    .line 3677
    aget-object v1, v3, v24

    .line 3678
    .line 3679
    iget v1, v1, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 3680
    .line 3681
    const/4 v7, -0x1

    .line 3682
    if-eq v1, v7, :cond_7a

    .line 3683
    .line 3684
    const/4 v1, 0x1

    .line 3685
    goto :goto_4d

    .line 3686
    :cond_7a
    const/4 v1, 0x0

    .line 3687
    :goto_4d
    array-length v4, v4

    .line 3688
    const/16 v33, 0x12

    .line 3689
    .line 3690
    add-int v6, v33, v4

    .line 3691
    .line 3692
    new-array v4, v6, [Z

    .line 3693
    .line 3694
    const/4 v5, 0x1

    .line 3695
    :goto_4e
    if-ge v5, v2, :cond_7b

    .line 3696
    .line 3697
    aget-object v7, v3, v5

    .line 3698
    .line 3699
    const/16 v22, 0x1

    .line 3700
    .line 3701
    add-int/lit8 v8, v5, -0x1

    .line 3702
    .line 3703
    aget-object v8, v3, v8

    .line 3704
    .line 3705
    iget v9, v7, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 3706
    .line 3707
    iget v10, v8, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 3708
    .line 3709
    invoke-static {v9, v10}, Landroidx/constraintlayout/motion/widget/A;->b(FF)Z

    .line 3710
    .line 3711
    .line 3712
    move-result v9

    .line 3713
    iget v10, v7, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 3714
    .line 3715
    iget v11, v8, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 3716
    .line 3717
    invoke-static {v10, v11}, Landroidx/constraintlayout/motion/widget/A;->b(FF)Z

    .line 3718
    .line 3719
    .line 3720
    move-result v10

    .line 3721
    const/16 v24, 0x0

    .line 3722
    .line 3723
    aget-boolean v11, v4, v24

    .line 3724
    .line 3725
    iget v12, v7, Landroidx/constraintlayout/motion/widget/A;->n:F

    .line 3726
    .line 3727
    iget v13, v8, Landroidx/constraintlayout/motion/widget/A;->n:F

    .line 3728
    .line 3729
    invoke-static {v12, v13}, Landroidx/constraintlayout/motion/widget/A;->b(FF)Z

    .line 3730
    .line 3731
    .line 3732
    move-result v12

    .line 3733
    or-int/2addr v11, v12

    .line 3734
    aput-boolean v11, v4, v24

    .line 3735
    .line 3736
    const/16 v22, 0x1

    .line 3737
    .line 3738
    aget-boolean v11, v4, v22

    .line 3739
    .line 3740
    or-int/2addr v9, v10

    .line 3741
    or-int/2addr v9, v1

    .line 3742
    or-int v10, v11, v9

    .line 3743
    .line 3744
    aput-boolean v10, v4, v22

    .line 3745
    .line 3746
    const/16 v23, 0x2

    .line 3747
    .line 3748
    aget-boolean v10, v4, v23

    .line 3749
    .line 3750
    or-int/2addr v9, v10

    .line 3751
    aput-boolean v9, v4, v23

    .line 3752
    .line 3753
    const/16 v21, 0x3

    .line 3754
    .line 3755
    aget-boolean v9, v4, v21

    .line 3756
    .line 3757
    iget v10, v7, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 3758
    .line 3759
    iget v11, v8, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 3760
    .line 3761
    invoke-static {v10, v11}, Landroidx/constraintlayout/motion/widget/A;->b(FF)Z

    .line 3762
    .line 3763
    .line 3764
    move-result v10

    .line 3765
    or-int/2addr v9, v10

    .line 3766
    aput-boolean v9, v4, v21

    .line 3767
    .line 3768
    const/16 v20, 0x4

    .line 3769
    .line 3770
    aget-boolean v9, v4, v20

    .line 3771
    .line 3772
    iget v7, v7, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 3773
    .line 3774
    iget v8, v8, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 3775
    .line 3776
    invoke-static {v7, v8}, Landroidx/constraintlayout/motion/widget/A;->b(FF)Z

    .line 3777
    .line 3778
    .line 3779
    move-result v7

    .line 3780
    or-int/2addr v7, v9

    .line 3781
    aput-boolean v7, v4, v20

    .line 3782
    .line 3783
    const/16 v22, 0x1

    .line 3784
    .line 3785
    add-int/lit8 v5, v5, 0x1

    .line 3786
    .line 3787
    goto :goto_4e

    .line 3788
    :cond_7b
    const/4 v1, 0x1

    .line 3789
    const/4 v5, 0x0

    .line 3790
    :goto_4f
    const/16 v22, 0x1

    .line 3791
    .line 3792
    if-ge v1, v6, :cond_7d

    .line 3793
    .line 3794
    aget-boolean v7, v4, v1

    .line 3795
    .line 3796
    if-eqz v7, :cond_7c

    .line 3797
    .line 3798
    add-int/lit8 v5, v5, 0x1

    .line 3799
    .line 3800
    :cond_7c
    add-int/lit8 v1, v1, 0x1

    .line 3801
    .line 3802
    goto :goto_4f

    .line 3803
    :cond_7d
    new-array v1, v5, [I

    .line 3804
    .line 3805
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 3806
    .line 3807
    const/4 v9, 0x2

    .line 3808
    invoke-static {v9, v5}, Ljava/lang/Math;->max(II)I

    .line 3809
    .line 3810
    .line 3811
    move-result v1

    .line 3812
    new-array v5, v1, [D

    .line 3813
    .line 3814
    iput-object v5, v0, Landroidx/constraintlayout/motion/widget/p;->p:[D

    .line 3815
    .line 3816
    new-array v1, v1, [D

    .line 3817
    .line 3818
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->q:[D

    .line 3819
    .line 3820
    const/4 v1, 0x1

    .line 3821
    const/4 v5, 0x0

    .line 3822
    :goto_50
    if-ge v1, v6, :cond_7f

    .line 3823
    .line 3824
    aget-boolean v7, v4, v1

    .line 3825
    .line 3826
    if-eqz v7, :cond_7e

    .line 3827
    .line 3828
    iget-object v7, v0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 3829
    .line 3830
    const/16 v22, 0x1

    .line 3831
    .line 3832
    add-int/lit8 v15, v5, 0x1

    .line 3833
    .line 3834
    aput v1, v7, v5

    .line 3835
    .line 3836
    move v5, v15

    .line 3837
    goto :goto_51

    .line 3838
    :cond_7e
    const/16 v22, 0x1

    .line 3839
    .line 3840
    :goto_51
    add-int/lit8 v1, v1, 0x1

    .line 3841
    .line 3842
    goto :goto_50

    .line 3843
    :cond_7f
    const/16 v22, 0x1

    .line 3844
    .line 3845
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 3846
    .line 3847
    array-length v1, v1

    .line 3848
    const/4 v9, 0x2

    .line 3849
    new-array v4, v9, [I

    .line 3850
    .line 3851
    aput v1, v4, v22

    .line 3852
    .line 3853
    const/16 v24, 0x0

    .line 3854
    .line 3855
    aput v2, v4, v24

    .line 3856
    .line 3857
    sget-object v1, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 3858
    .line 3859
    invoke-static {v1, v4}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 3860
    .line 3861
    .line 3862
    move-result-object v4

    .line 3863
    check-cast v4, [[D

    .line 3864
    .line 3865
    new-array v5, v2, [D

    .line 3866
    .line 3867
    const/4 v6, 0x0

    .line 3868
    :goto_52
    if-ge v6, v2, :cond_82

    .line 3869
    .line 3870
    aget-object v7, v3, v6

    .line 3871
    .line 3872
    aget-object v8, v4, v6

    .line 3873
    .line 3874
    iget-object v9, v0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 3875
    .line 3876
    iget v10, v7, Landroidx/constraintlayout/motion/widget/A;->n:F

    .line 3877
    .line 3878
    iget v11, v7, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 3879
    .line 3880
    iget v12, v7, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 3881
    .line 3882
    iget v13, v7, Landroidx/constraintlayout/motion/widget/A;->q:F

    .line 3883
    .line 3884
    iget v15, v7, Landroidx/constraintlayout/motion/widget/A;->r:F

    .line 3885
    .line 3886
    iget v7, v7, Landroidx/constraintlayout/motion/widget/A;->s:F

    .line 3887
    .line 3888
    move-object/from16 v18, v3

    .line 3889
    .line 3890
    move/from16 v19, v6

    .line 3891
    .line 3892
    const/4 v3, 0x6

    .line 3893
    new-array v6, v3, [F

    .line 3894
    .line 3895
    const/16 v24, 0x0

    .line 3896
    .line 3897
    aput v10, v6, v24

    .line 3898
    .line 3899
    const/16 v22, 0x1

    .line 3900
    .line 3901
    aput v11, v6, v22

    .line 3902
    .line 3903
    const/16 v23, 0x2

    .line 3904
    .line 3905
    aput v12, v6, v23

    .line 3906
    .line 3907
    const/16 v21, 0x3

    .line 3908
    .line 3909
    aput v13, v6, v21

    .line 3910
    .line 3911
    const/16 v20, 0x4

    .line 3912
    .line 3913
    aput v15, v6, v20

    .line 3914
    .line 3915
    const/16 v16, 0x5

    .line 3916
    .line 3917
    aput v7, v6, v16

    .line 3918
    .line 3919
    const/4 v7, 0x0

    .line 3920
    const/4 v10, 0x0

    .line 3921
    :goto_53
    array-length v11, v9

    .line 3922
    if-ge v7, v11, :cond_81

    .line 3923
    .line 3924
    aget v11, v9, v7

    .line 3925
    .line 3926
    if-ge v11, v3, :cond_80

    .line 3927
    .line 3928
    add-int/lit8 v15, v10, 0x1

    .line 3929
    .line 3930
    aget v3, v6, v11

    .line 3931
    .line 3932
    float-to-double v11, v3

    .line 3933
    aput-wide v11, v8, v10

    .line 3934
    .line 3935
    move v10, v15

    .line 3936
    :cond_80
    add-int/lit8 v7, v7, 0x1

    .line 3937
    .line 3938
    const/4 v3, 0x6

    .line 3939
    goto :goto_53

    .line 3940
    :cond_81
    aget-object v3, v18, v19

    .line 3941
    .line 3942
    iget v3, v3, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 3943
    .line 3944
    float-to-double v6, v3

    .line 3945
    aput-wide v6, v5, v19

    .line 3946
    .line 3947
    add-int/lit8 v6, v19, 0x1

    .line 3948
    .line 3949
    move-object/from16 v3, v18

    .line 3950
    .line 3951
    goto :goto_52

    .line 3952
    :cond_82
    move-object/from16 v18, v3

    .line 3953
    .line 3954
    const/4 v3, 0x0

    .line 3955
    :goto_54
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 3956
    .line 3957
    array-length v7, v6

    .line 3958
    if-ge v3, v7, :cond_84

    .line 3959
    .line 3960
    aget v6, v6, v3

    .line 3961
    .line 3962
    const/4 v13, 0x6

    .line 3963
    if-ge v6, v13, :cond_83

    .line 3964
    .line 3965
    new-instance v6, Ljava/lang/StringBuilder;

    .line 3966
    .line 3967
    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    .line 3968
    .line 3969
    .line 3970
    sget-object v7, Landroidx/constraintlayout/motion/widget/A;->B:[Ljava/lang/String;

    .line 3971
    .line 3972
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/p;->o:[I

    .line 3973
    .line 3974
    aget v8, v8, v3

    .line 3975
    .line 3976
    aget-object v7, v7, v8

    .line 3977
    .line 3978
    const-string v8, " ["

    .line 3979
    .line 3980
    invoke-static {v6, v7, v8}, Lcom/google/android/gms/internal/ads/Up;->q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 3981
    .line 3982
    .line 3983
    move-result-object v6

    .line 3984
    const/4 v7, 0x0

    .line 3985
    :goto_55
    if-ge v7, v2, :cond_83

    .line 3986
    .line 3987
    new-instance v8, Ljava/lang/StringBuilder;

    .line 3988
    .line 3989
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 3990
    .line 3991
    .line 3992
    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3993
    .line 3994
    .line 3995
    aget-object v6, v4, v7

    .line 3996
    .line 3997
    aget-wide v9, v6, v3

    .line 3998
    .line 3999
    invoke-virtual {v8, v9, v10}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 4000
    .line 4001
    .line 4002
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 4003
    .line 4004
    .line 4005
    move-result-object v6

    .line 4006
    const/16 v22, 0x1

    .line 4007
    .line 4008
    add-int/lit8 v7, v7, 0x1

    .line 4009
    .line 4010
    goto :goto_55

    .line 4011
    :cond_83
    const/16 v22, 0x1

    .line 4012
    .line 4013
    add-int/lit8 v3, v3, 0x1

    .line 4014
    .line 4015
    goto :goto_54

    .line 4016
    :cond_84
    const/16 v22, 0x1

    .line 4017
    .line 4018
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->r:[Ljava/lang/String;

    .line 4019
    .line 4020
    array-length v3, v3

    .line 4021
    add-int/lit8 v3, v3, 0x1

    .line 4022
    .line 4023
    new-array v3, v3, [Lc2/a;

    .line 4024
    .line 4025
    iput-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 4026
    .line 4027
    const/4 v3, 0x0

    .line 4028
    :goto_56
    iget-object v6, v0, Landroidx/constraintlayout/motion/widget/p;->r:[Ljava/lang/String;

    .line 4029
    .line 4030
    array-length v7, v6

    .line 4031
    if-ge v3, v7, :cond_8c

    .line 4032
    .line 4033
    aget-object v6, v6, v3

    .line 4034
    .line 4035
    const/4 v7, 0x0

    .line 4036
    const/4 v8, 0x0

    .line 4037
    const/4 v9, 0x0

    .line 4038
    const/4 v10, 0x0

    .line 4039
    :goto_57
    if-ge v7, v2, :cond_8b

    .line 4040
    .line 4041
    aget-object v11, v18, v7

    .line 4042
    .line 4043
    iget-object v11, v11, Landroidx/constraintlayout/motion/widget/A;->x:Ljava/util/LinkedHashMap;

    .line 4044
    .line 4045
    invoke-virtual {v11, v6}, Ljava/util/AbstractMap;->containsKey(Ljava/lang/Object;)Z

    .line 4046
    .line 4047
    .line 4048
    move-result v11

    .line 4049
    if-eqz v11, :cond_8a

    .line 4050
    .line 4051
    if-nez v10, :cond_86

    .line 4052
    .line 4053
    new-array v9, v2, [D

    .line 4054
    .line 4055
    aget-object v10, v18, v7

    .line 4056
    .line 4057
    iget-object v10, v10, Landroidx/constraintlayout/motion/widget/A;->x:Ljava/util/LinkedHashMap;

    .line 4058
    .line 4059
    invoke-virtual {v10, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4060
    .line 4061
    .line 4062
    move-result-object v10

    .line 4063
    check-cast v10, Landroidx/constraintlayout/widget/a;

    .line 4064
    .line 4065
    if-nez v10, :cond_85

    .line 4066
    .line 4067
    const/4 v10, 0x0

    .line 4068
    :goto_58
    const/4 v13, 0x2

    .line 4069
    goto :goto_59

    .line 4070
    :cond_85
    invoke-virtual {v10}, Landroidx/constraintlayout/widget/a;->c()I

    .line 4071
    .line 4072
    .line 4073
    move-result v10

    .line 4074
    goto :goto_58

    .line 4075
    :goto_59
    new-array v11, v13, [I

    .line 4076
    .line 4077
    const/16 v22, 0x1

    .line 4078
    .line 4079
    aput v10, v11, v22

    .line 4080
    .line 4081
    const/16 v24, 0x0

    .line 4082
    .line 4083
    aput v2, v11, v24

    .line 4084
    .line 4085
    invoke-static {v1, v11}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 4086
    .line 4087
    .line 4088
    move-result-object v10

    .line 4089
    check-cast v10, [[D

    .line 4090
    .line 4091
    :cond_86
    aget-object v11, v18, v7

    .line 4092
    .line 4093
    iget v12, v11, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 4094
    .line 4095
    float-to-double v12, v12

    .line 4096
    aput-wide v12, v9, v8

    .line 4097
    .line 4098
    aget-object v12, v10, v8

    .line 4099
    .line 4100
    iget-object v11, v11, Landroidx/constraintlayout/motion/widget/A;->x:Ljava/util/LinkedHashMap;

    .line 4101
    .line 4102
    invoke-virtual {v11, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4103
    .line 4104
    .line 4105
    move-result-object v11

    .line 4106
    check-cast v11, Landroidx/constraintlayout/widget/a;

    .line 4107
    .line 4108
    if-nez v11, :cond_87

    .line 4109
    .line 4110
    move-object/from16 p1, v6

    .line 4111
    .line 4112
    move v13, v7

    .line 4113
    goto :goto_5a

    .line 4114
    :cond_87
    invoke-virtual {v11}, Landroidx/constraintlayout/widget/a;->c()I

    .line 4115
    .line 4116
    .line 4117
    move-result v13

    .line 4118
    const/4 v15, 0x1

    .line 4119
    if-ne v13, v15, :cond_89

    .line 4120
    .line 4121
    invoke-virtual {v11}, Landroidx/constraintlayout/widget/a;->a()F

    .line 4122
    .line 4123
    .line 4124
    move-result v11

    .line 4125
    move-object/from16 p1, v6

    .line 4126
    .line 4127
    move v13, v7

    .line 4128
    float-to-double v6, v11

    .line 4129
    const/16 v24, 0x0

    .line 4130
    .line 4131
    aput-wide v6, v12, v24

    .line 4132
    .line 4133
    :cond_88
    :goto_5a
    const/16 v22, 0x1

    .line 4134
    .line 4135
    goto :goto_5c

    .line 4136
    :cond_89
    move-object/from16 p1, v6

    .line 4137
    .line 4138
    move v13, v7

    .line 4139
    invoke-virtual {v11}, Landroidx/constraintlayout/widget/a;->c()I

    .line 4140
    .line 4141
    .line 4142
    move-result v6

    .line 4143
    new-array v7, v6, [F

    .line 4144
    .line 4145
    invoke-virtual {v11, v7}, Landroidx/constraintlayout/widget/a;->b([F)V

    .line 4146
    .line 4147
    .line 4148
    const/4 v11, 0x0

    .line 4149
    const/16 v16, 0x0

    .line 4150
    .line 4151
    :goto_5b
    if-ge v11, v6, :cond_88

    .line 4152
    .line 4153
    add-int/lit8 v17, v16, 0x1

    .line 4154
    .line 4155
    const/16 v22, 0x1

    .line 4156
    .line 4157
    aget v15, v7, v11

    .line 4158
    .line 4159
    move/from16 p2, v6

    .line 4160
    .line 4161
    move-object/from16 v19, v7

    .line 4162
    .line 4163
    float-to-double v6, v15

    .line 4164
    aput-wide v6, v12, v16

    .line 4165
    .line 4166
    add-int/lit8 v11, v11, 0x1

    .line 4167
    .line 4168
    move/from16 v6, p2

    .line 4169
    .line 4170
    move/from16 v16, v17

    .line 4171
    .line 4172
    move-object/from16 v7, v19

    .line 4173
    .line 4174
    const/4 v15, 0x1

    .line 4175
    goto :goto_5b

    .line 4176
    :goto_5c
    add-int/lit8 v8, v8, 0x1

    .line 4177
    .line 4178
    goto :goto_5d

    .line 4179
    :cond_8a
    move-object/from16 p1, v6

    .line 4180
    .line 4181
    move v13, v7

    .line 4182
    const/16 v22, 0x1

    .line 4183
    .line 4184
    :goto_5d
    add-int/lit8 v7, v13, 0x1

    .line 4185
    .line 4186
    move-object/from16 v6, p1

    .line 4187
    .line 4188
    goto/16 :goto_57

    .line 4189
    .line 4190
    :cond_8b
    const/16 v22, 0x1

    .line 4191
    .line 4192
    invoke-static {v9, v8}, Ljava/util/Arrays;->copyOf([DI)[D

    .line 4193
    .line 4194
    .line 4195
    move-result-object v6

    .line 4196
    invoke-static {v10, v8}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    .line 4197
    .line 4198
    .line 4199
    move-result-object v7

    .line 4200
    check-cast v7, [[D

    .line 4201
    .line 4202
    iget-object v8, v0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 4203
    .line 4204
    add-int/lit8 v3, v3, 0x1

    .line 4205
    .line 4206
    iget v9, v0, Landroidx/constraintlayout/motion/widget/p;->e:I

    .line 4207
    .line 4208
    invoke-static {v9, v6, v7}, Lc2/a;->o(I[D[[D)Lc2/a;

    .line 4209
    .line 4210
    .line 4211
    move-result-object v6

    .line 4212
    aput-object v6, v8, v3

    .line 4213
    .line 4214
    goto/16 :goto_56

    .line 4215
    .line 4216
    :cond_8c
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->j:[Lc2/a;

    .line 4217
    .line 4218
    iget v6, v0, Landroidx/constraintlayout/motion/widget/p;->e:I

    .line 4219
    .line 4220
    invoke-static {v6, v5, v4}, Lc2/a;->o(I[D[[D)Lc2/a;

    .line 4221
    .line 4222
    .line 4223
    move-result-object v4

    .line 4224
    const/16 v24, 0x0

    .line 4225
    .line 4226
    aput-object v4, v3, v24

    .line 4227
    .line 4228
    aget-object v3, v18, v24

    .line 4229
    .line 4230
    iget v3, v3, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 4231
    .line 4232
    const/4 v7, -0x1

    .line 4233
    if-eq v3, v7, :cond_8e

    .line 4234
    .line 4235
    new-array v3, v2, [I

    .line 4236
    .line 4237
    new-array v4, v2, [D

    .line 4238
    .line 4239
    const/4 v9, 0x2

    .line 4240
    new-array v5, v9, [I

    .line 4241
    .line 4242
    const/16 v22, 0x1

    .line 4243
    .line 4244
    aput v9, v5, v22

    .line 4245
    .line 4246
    aput v2, v5, v24

    .line 4247
    .line 4248
    invoke-static {v1, v5}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 4249
    .line 4250
    .line 4251
    move-result-object v1

    .line 4252
    check-cast v1, [[D

    .line 4253
    .line 4254
    const/4 v5, 0x0

    .line 4255
    :goto_5e
    if-ge v5, v2, :cond_8d

    .line 4256
    .line 4257
    aget-object v6, v18, v5

    .line 4258
    .line 4259
    iget v7, v6, Landroidx/constraintlayout/motion/widget/A;->t:I

    .line 4260
    .line 4261
    aput v7, v3, v5

    .line 4262
    .line 4263
    iget v7, v6, Landroidx/constraintlayout/motion/widget/A;->m:F

    .line 4264
    .line 4265
    float-to-double v7, v7

    .line 4266
    aput-wide v7, v4, v5

    .line 4267
    .line 4268
    aget-object v7, v1, v5

    .line 4269
    .line 4270
    iget v8, v6, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 4271
    .line 4272
    float-to-double v8, v8

    .line 4273
    const/16 v24, 0x0

    .line 4274
    .line 4275
    aput-wide v8, v7, v24

    .line 4276
    .line 4277
    iget v6, v6, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 4278
    .line 4279
    float-to-double v8, v6

    .line 4280
    const/16 v22, 0x1

    .line 4281
    .line 4282
    aput-wide v8, v7, v22

    .line 4283
    .line 4284
    add-int/lit8 v5, v5, 0x1

    .line 4285
    .line 4286
    goto :goto_5e

    .line 4287
    :cond_8d
    const/16 v24, 0x0

    .line 4288
    .line 4289
    new-instance v2, Lv/b;

    .line 4290
    .line 4291
    invoke-direct {v2, v3, v4, v1}, Lv/b;-><init>([I[D[[D)V

    .line 4292
    .line 4293
    .line 4294
    iput-object v2, v0, Landroidx/constraintlayout/motion/widget/p;->k:Lv/b;

    .line 4295
    .line 4296
    :cond_8e
    new-instance v1, Ljava/util/HashMap;

    .line 4297
    .line 4298
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 4299
    .line 4300
    .line 4301
    iput-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->z:Ljava/util/HashMap;

    .line 4302
    .line 4303
    if-eqz v14, :cond_94

    .line 4304
    .line 4305
    invoke-virtual/range {v27 .. v27}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 4306
    .line 4307
    .line 4308
    move-result-object v1

    .line 4309
    const/high16 v6, 0x7fc00000    # Float.NaN

    .line 4310
    .line 4311
    :goto_5f
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 4312
    .line 4313
    .line 4314
    move-result v2

    .line 4315
    if-eqz v2, :cond_91

    .line 4316
    .line 4317
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 4318
    .line 4319
    .line 4320
    move-result-object v2

    .line 4321
    check-cast v2, Ljava/lang/String;

    .line 4322
    .line 4323
    invoke-static {v2}, Ly/f;->c(Ljava/lang/String;)Ly/f;

    .line 4324
    .line 4325
    .line 4326
    move-result-object v3

    .line 4327
    if-nez v3, :cond_8f

    .line 4328
    .line 4329
    goto :goto_5f

    .line 4330
    :cond_8f
    iget v4, v3, Ly/f;->e:I

    .line 4331
    .line 4332
    const/4 v7, 0x1

    .line 4333
    if-ne v4, v7, :cond_90

    .line 4334
    .line 4335
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 4336
    .line 4337
    .line 4338
    move-result v4

    .line 4339
    if-eqz v4, :cond_90

    .line 4340
    .line 4341
    invoke-virtual {v0}, Landroidx/constraintlayout/motion/widget/p;->d()F

    .line 4342
    .line 4343
    .line 4344
    move-result v4

    .line 4345
    move v6, v4

    .line 4346
    :cond_90
    iput-object v2, v3, Ly/f;->b:Ljava/lang/String;

    .line 4347
    .line 4348
    iget-object v4, v0, Landroidx/constraintlayout/motion/widget/p;->z:Ljava/util/HashMap;

    .line 4349
    .line 4350
    invoke-virtual {v4, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4351
    .line 4352
    .line 4353
    goto :goto_5f

    .line 4354
    :cond_91
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 4355
    .line 4356
    .line 4357
    move-result v1

    .line 4358
    const/4 v13, 0x0

    .line 4359
    :cond_92
    :goto_60
    if-ge v13, v1, :cond_93

    .line 4360
    .line 4361
    invoke-virtual {v14, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 4362
    .line 4363
    .line 4364
    move-result-object v2

    .line 4365
    const/16 v22, 0x1

    .line 4366
    .line 4367
    add-int/lit8 v13, v13, 0x1

    .line 4368
    .line 4369
    check-cast v2, Landroidx/constraintlayout/motion/widget/b;

    .line 4370
    .line 4371
    instance-of v3, v2, Landroidx/constraintlayout/motion/widget/f;

    .line 4372
    .line 4373
    if-eqz v3, :cond_92

    .line 4374
    .line 4375
    check-cast v2, Landroidx/constraintlayout/motion/widget/f;

    .line 4376
    .line 4377
    iget-object v3, v0, Landroidx/constraintlayout/motion/widget/p;->z:Ljava/util/HashMap;

    .line 4378
    .line 4379
    invoke-virtual {v2, v3}, Landroidx/constraintlayout/motion/widget/f;->g(Ljava/util/HashMap;)V

    .line 4380
    .line 4381
    .line 4382
    goto :goto_60

    .line 4383
    :cond_93
    iget-object v1, v0, Landroidx/constraintlayout/motion/widget/p;->z:Ljava/util/HashMap;

    .line 4384
    .line 4385
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    .line 4386
    .line 4387
    .line 4388
    move-result-object v1

    .line 4389
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 4390
    .line 4391
    .line 4392
    move-result-object v1

    .line 4393
    :goto_61
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 4394
    .line 4395
    .line 4396
    move-result v2

    .line 4397
    if-eqz v2, :cond_94

    .line 4398
    .line 4399
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 4400
    .line 4401
    .line 4402
    move-result-object v2

    .line 4403
    check-cast v2, Ly/f;

    .line 4404
    .line 4405
    invoke-virtual {v2}, Ly/f;->f()V

    .line 4406
    .line 4407
    .line 4408
    goto :goto_61

    .line 4409
    :cond_94
    return-void

    .line 4410
    nop

    :sswitch_data_0
    .sparse-switch
        -0x4a771f66 -> :sswitch_f
        -0x4a771f65 -> :sswitch_e
        -0x490b9c39 -> :sswitch_d
        -0x490b9c38 -> :sswitch_c
        -0x490b9c37 -> :sswitch_b
        -0x3bab3dd3 -> :sswitch_a
        -0x3621dfb2 -> :sswitch_9
        -0x3621dfb1 -> :sswitch_8
        -0x2f893320 -> :sswitch_7
        -0x2d5a2d1e -> :sswitch_6
        -0x2d5a2d1d -> :sswitch_5
        -0x266f082 -> :sswitch_4
        -0x42d1a3 -> :sswitch_3
        0x2382115 -> :sswitch_2
        0x589b15e -> :sswitch_1
        0x94e04ec -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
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

    :sswitch_data_1
    .sparse-switch
        -0x4a771f66 -> :sswitch_1b
        -0x4a771f65 -> :sswitch_1a
        -0x490b9c39 -> :sswitch_19
        -0x490b9c38 -> :sswitch_18
        -0x490b9c37 -> :sswitch_17
        -0x3bab3dd3 -> :sswitch_16
        -0x3621dfb2 -> :sswitch_15
        -0x3621dfb1 -> :sswitch_14
        -0x266f082 -> :sswitch_13
        -0x42d1a3 -> :sswitch_12
        0x2382115 -> :sswitch_11
        0x589b15e -> :sswitch_10
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
    .end packed-switch
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    const-string v1, " start: x: "

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/p;->f:Landroidx/constraintlayout/motion/widget/A;

    .line 9
    .line 10
    iget v2, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 11
    .line 12
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 13
    .line 14
    .line 15
    const-string v2, " y: "

    .line 16
    .line 17
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    iget v1, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    const-string v1, " end: x: "

    .line 26
    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    iget-object v1, p0, Landroidx/constraintlayout/motion/widget/p;->g:Landroidx/constraintlayout/motion/widget/A;

    .line 31
    .line 32
    iget v3, v1, Landroidx/constraintlayout/motion/widget/A;->o:F

    .line 33
    .line 34
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    iget v1, v1, Landroidx/constraintlayout/motion/widget/A;->p:F

    .line 41
    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v0

    .line 49
    return-object v0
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
.end method
