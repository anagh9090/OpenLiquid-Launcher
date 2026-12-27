.class public final Lcom/anagh/openliquid/internal/appslibrary/n;
.super Landroidx/constraintlayout/motion/widget/MotionLayout;
.source "SourceFile"

# interfaces
.implements Landroidx/constraintlayout/motion/widget/y;
.implements LM3/i;
.implements Ll3/e;


# instance fields
.field public final A:Lg2/e;

.field public final B:Landroid/view/inputmethod/InputMethodManager;

.field public final C:Landroid/view/animation/PathInterpolator;

.field public final D:Landroid/os/Handler;

.field public E:Ljava/util/concurrent/atomic/AtomicReference;

.field public F:Ljava/util/concurrent/atomic/AtomicReference;

.field public G:Z

.field public H:F

.field public final I:I

.field public J:Lm3/t;

.field public K:Lcom/anagh/openliquid/internal/appslibrary/e;

.field public final L:[I

.field public final M:[I

.field public N:I

.field public final O:Lcom/anagh/openliquid/internal/appslibrary/l;

.field public P:I

.field public final k:Lcom/anagh/openliquid/internal/Launcher;

.field public final l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

.field public final m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

.field public final n:Li3/b;

.field public final o:Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;

.field public final p:Ljava/util/ArrayList;

.field public final q:Ljava/util/ArrayList;

.field public final r:Landroid/widget/FrameLayout;

.field public final s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

.field public final t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

.field public final u:Lcom/anagh/openliquid/internal/ExtendedEditText;

.field public v:Z

.field public volatile w:Z

.field public final x:I

.field public y:Li3/i;

.field public z:Lcom/anagh/openliquid/internal/appslibrary/z;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    const/4 v4, 0x1

    .line 7
    const/4 v5, 0x2

    .line 8
    invoke-direct/range {p0 .. p1}, Landroidx/constraintlayout/motion/widget/MotionLayout;-><init>(Landroid/content/Context;)V

    .line 9
    .line 10
    .line 11
    new-instance v6, Ljava/util/ArrayList;

    .line 12
    .line 13
    const/16 v7, 0xe

    .line 14
    .line 15
    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v6, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->p:Ljava/util/ArrayList;

    .line 19
    .line 20
    new-instance v6, Ljava/util/ArrayList;

    .line 21
    .line 22
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v6, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->q:Ljava/util/ArrayList;

    .line 26
    .line 27
    iput-boolean v3, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->v:Z

    .line 28
    .line 29
    iput-boolean v3, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->w:Z

    .line 30
    .line 31
    new-instance v6, Landroid/view/animation/PathInterpolator;

    .line 32
    .line 33
    const/4 v7, 0x0

    .line 34
    const v8, 0x3f147ae1    # 0.58f

    .line 35
    .line 36
    .line 37
    const/high16 v9, 0x3f800000    # 1.0f

    .line 38
    .line 39
    invoke-direct {v6, v7, v7, v8, v9}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 40
    .line 41
    .line 42
    iput-object v6, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->C:Landroid/view/animation/PathInterpolator;

    .line 43
    .line 44
    new-instance v6, LK3/b;

    .line 45
    .line 46
    invoke-direct {v6, v5, v0}, LK3/b;-><init>(ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    new-instance v8, Landroid/os/Handler;

    .line 50
    .line 51
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 52
    .line 53
    .line 54
    move-result-object v9

    .line 55
    invoke-direct {v8, v9, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;Landroid/os/Handler$Callback;)V

    .line 56
    .line 57
    .line 58
    iput-object v8, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->D:Landroid/os/Handler;

    .line 59
    .line 60
    iput-boolean v3, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->G:Z

    .line 61
    .line 62
    new-array v6, v5, [I

    .line 63
    .line 64
    iput-object v6, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->L:[I

    .line 65
    .line 66
    new-array v6, v5, [I

    .line 67
    .line 68
    iput-object v6, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->M:[I

    .line 69
    .line 70
    iput v3, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->N:I

    .line 71
    .line 72
    new-instance v6, Lcom/anagh/openliquid/internal/appslibrary/l;

    .line 73
    .line 74
    invoke-direct {v6, v0}, Lcom/anagh/openliquid/internal/appslibrary/l;-><init>(Lcom/anagh/openliquid/internal/appslibrary/n;)V

    .line 75
    .line 76
    .line 77
    iput-object v6, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->O:Lcom/anagh/openliquid/internal/appslibrary/l;

    .line 78
    .line 79
    new-instance v6, LB3/s;

    .line 80
    .line 81
    const/4 v8, 0x4

    .line 82
    invoke-direct {v6, v8, v0}, LB3/s;-><init>(ILjava/lang/Object;)V

    .line 83
    .line 84
    .line 85
    sget v8, Lw3/M;->x:I

    .line 86
    .line 87
    iput v8, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->P:I

    .line 88
    .line 89
    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 90
    .line 91
    .line 92
    move-result-object v8

    .line 93
    const v9, 0x7f0d003e

    .line 94
    .line 95
    .line 96
    invoke-virtual {v8, v9, v0, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 97
    .line 98
    .line 99
    instance-of v8, v1, Lcom/anagh/openliquid/internal/Launcher;

    .line 100
    .line 101
    if-eqz v8, :cond_0

    .line 102
    .line 103
    move-object v8, v1

    .line 104
    check-cast v8, Lcom/anagh/openliquid/internal/Launcher;

    .line 105
    .line 106
    iput-object v8, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 107
    .line 108
    :cond_0
    invoke-virtual {v0, v7}, Landroid/view/View;->setX(F)V

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0, v7}, Landroid/view/View;->setY(F)V

    .line 112
    .line 113
    .line 114
    invoke-virtual {v0, v7}, Landroid/view/View;->setTranslationX(F)V

    .line 115
    .line 116
    .line 117
    invoke-virtual {v0, v7}, Landroid/view/View;->setTranslationY(F)V

    .line 118
    .line 119
    .line 120
    invoke-virtual {v0, v3, v3, v3, v3}, Landroid/view/View;->setPadding(IIII)V

    .line 121
    .line 122
    .line 123
    iget-object v8, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 124
    .line 125
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 126
    .line 127
    .line 128
    move-result-object v8

    .line 129
    iget v8, v8, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 130
    .line 131
    iput v8, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->x:I

    .line 132
    .line 133
    const v9, 0x7f0a038d

    .line 134
    .line 135
    .line 136
    invoke-virtual {v0, v9}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 137
    .line 138
    .line 139
    move-result-object v9

    .line 140
    check-cast v9, Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 141
    .line 142
    iput-object v9, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 143
    .line 144
    const v10, 0x7f0a0273

    .line 145
    .line 146
    .line 147
    invoke-virtual {v0, v10}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 148
    .line 149
    .line 150
    move-result-object v10

    .line 151
    check-cast v10, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 152
    .line 153
    iput-object v10, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 154
    .line 155
    new-instance v11, Li3/b;

    .line 156
    .line 157
    invoke-direct {v11}, Lr0/D;-><init>()V

    .line 158
    .line 159
    .line 160
    iput-object v11, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->n:Li3/b;

    .line 161
    .line 162
    const v12, 0x7f0a025a

    .line 163
    .line 164
    .line 165
    invoke-virtual {v0, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 166
    .line 167
    .line 168
    move-result-object v12

    .line 169
    check-cast v12, Landroid/widget/FrameLayout;

    .line 170
    .line 171
    iput-object v12, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->r:Landroid/widget/FrameLayout;

    .line 172
    .line 173
    const v13, 0x7f0a0356

    .line 174
    .line 175
    .line 176
    invoke-virtual {v0, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 177
    .line 178
    .line 179
    move-result-object v13

    .line 180
    check-cast v13, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 181
    .line 182
    iput-object v13, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 183
    .line 184
    const v14, 0x7f0a01ca

    .line 185
    .line 186
    .line 187
    invoke-virtual {v0, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v14

    .line 191
    check-cast v14, Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 192
    .line 193
    iput-object v14, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->u:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 194
    .line 195
    const v15, 0x7f0a008a

    .line 196
    .line 197
    .line 198
    invoke-virtual {v0, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 199
    .line 200
    .line 201
    move-result-object v15

    .line 202
    check-cast v15, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 203
    .line 204
    iput-object v15, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 205
    .line 206
    const/16 v16, 0x3

    .line 207
    .line 208
    const v2, 0x7f0a022f

    .line 209
    .line 210
    .line 211
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 212
    .line 213
    .line 214
    move-result-object v2

    .line 215
    check-cast v2, Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;

    .line 216
    .line 217
    iput-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->o:Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;

    .line 218
    .line 219
    new-instance v2, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 220
    .line 221
    invoke-direct {v2, v5}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v10, v2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setLayoutManager(Lr0/L;)V

    .line 225
    .line 226
    .line 227
    invoke-virtual {v10, v4}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 228
    .line 229
    .line 230
    new-instance v2, Lcom/anagh/openliquid/internal/appslibrary/t;

    .line 231
    .line 232
    const/16 v17, 0x2

    .line 233
    .line 234
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 235
    .line 236
    .line 237
    move-result-object v5

    .line 238
    mul-int/lit8 v18, v8, 0x3

    .line 239
    .line 240
    div-int/lit8 v3, v18, 0x2

    .line 241
    .line 242
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 243
    .line 244
    .line 245
    iput-object v5, v2, Lcom/anagh/openliquid/internal/appslibrary/t;->k:Landroid/content/res/Resources;

    .line 246
    .line 247
    iput v3, v2, Lcom/anagh/openliquid/internal/appslibrary/t;->l:I

    .line 248
    .line 249
    invoke-virtual {v10, v2}, Landroidx/recyclerview/widget/RecyclerView;->l(Lr0/J;)V

    .line 250
    .line 251
    .line 252
    invoke-virtual {v10, v11}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setAdapter(Lr0/D;)V

    .line 253
    .line 254
    .line 255
    new-instance v2, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 256
    .line 257
    invoke-direct {v2, v4}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {v15, v2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setLayoutManager(Lr0/L;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {v15, v4}, Landroidx/recyclerview/widget/RecyclerView;->setHasFixedSize(Z)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v12, v7}, Landroid/view/View;->setX(F)V

    .line 267
    .line 268
    .line 269
    invoke-virtual {v12, v7}, Landroid/view/View;->setY(F)V

    .line 270
    .line 271
    .line 272
    invoke-virtual {v12, v7}, Landroid/view/View;->setTranslationX(F)V

    .line 273
    .line 274
    .line 275
    invoke-virtual {v12, v7}, Landroid/view/View;->setTranslationY(F)V

    .line 276
    .line 277
    .line 278
    const/4 v2, 0x0

    .line 279
    invoke-virtual {v12, v2, v2, v2, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {v12}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 283
    .line 284
    .line 285
    move-result-object v2

    .line 286
    check-cast v2, Landroidx/constraintlayout/widget/d;

    .line 287
    .line 288
    iget-object v3, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 289
    .line 290
    iget v3, v3, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 291
    .line 292
    iput v3, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 293
    .line 294
    mul-int/lit8 v8, v8, 0x2

    .line 295
    .line 296
    invoke-virtual {v9}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 297
    .line 298
    .line 299
    move-result-object v2

    .line 300
    check-cast v2, Landroidx/constraintlayout/widget/d;

    .line 301
    .line 302
    iget-object v3, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 303
    .line 304
    iget-object v3, v3, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 305
    .line 306
    iget v5, v3, Lcom/anagh/openliquid/internal/b0;->k:I

    .line 307
    .line 308
    iget v7, v3, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 309
    .line 310
    add-int/2addr v5, v7

    .line 311
    iget v7, v3, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 312
    .line 313
    sub-int/2addr v5, v7

    .line 314
    iget v3, v3, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 315
    .line 316
    sub-int/2addr v5, v3

    .line 317
    const/4 v3, 0x0

    .line 318
    invoke-virtual {v2, v8, v5, v8, v3}, Landroid/view/ViewGroup$MarginLayoutParams;->setMargins(IIII)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v9, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 322
    .line 323
    .line 324
    iget v2, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 325
    .line 326
    add-int/2addr v5, v2

    .line 327
    add-int/2addr v5, v8

    .line 328
    invoke-virtual {v10}, Landroid/view/View;->getPaddingBottom()I

    .line 329
    .line 330
    .line 331
    move-result v2

    .line 332
    invoke-virtual {v10, v8, v5, v8, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 333
    .line 334
    .line 335
    invoke-virtual {v15, v8, v5, v8, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 336
    .line 337
    .line 338
    invoke-virtual {v13}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 339
    .line 340
    .line 341
    move-result-object v2

    .line 342
    check-cast v2, Landroidx/constraintlayout/widget/d;

    .line 343
    .line 344
    add-int/lit8 v5, v5, -0x8

    .line 345
    .line 346
    iput v5, v2, Landroid/view/ViewGroup$MarginLayoutParams;->height:I

    .line 347
    .line 348
    sget-boolean v2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 349
    .line 350
    if-eqz v2, :cond_1

    .line 351
    .line 352
    iget-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 353
    .line 354
    if-eqz v2, :cond_1

    .line 355
    .line 356
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 357
    .line 358
    .line 359
    move-result-object v2

    .line 360
    if-eqz v2, :cond_1

    .line 361
    .line 362
    iget-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 363
    .line 364
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 365
    .line 366
    .line 367
    move-result-object v2

    .line 368
    invoke-virtual {v9, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 369
    .line 370
    .line 371
    :cond_1
    iget-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 372
    .line 373
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 374
    .line 375
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/appslibrary/n;->setDarkMode(Z)V

    .line 376
    .line 377
    .line 378
    sget-boolean v2, Lcom/anagh/openliquid/internal/f3;->k:Z

    .line 379
    .line 380
    if-eqz v2, :cond_2

    .line 381
    .line 382
    const/4 v2, 0x0

    .line 383
    invoke-virtual {v14, v2}, Landroid/widget/TextView;->setShowSoftInputOnFocus(Z)V

    .line 384
    .line 385
    .line 386
    goto :goto_0

    .line 387
    :cond_2
    invoke-virtual {v14, v4}, Landroid/widget/TextView;->setTextIsSelectable(Z)V

    .line 388
    .line 389
    .line 390
    :goto_0
    new-instance v2, LB3/k;

    .line 391
    .line 392
    invoke-direct {v2, v0, v4}, LB3/k;-><init>(Landroid/view/ViewGroup;I)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {v14, v2}, Landroid/view/View;->setOnTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 396
    .line 397
    .line 398
    new-instance v2, LC3/b;

    .line 399
    .line 400
    const/4 v3, 0x7

    .line 401
    invoke-direct {v2, v3, v0}, LC3/b;-><init>(ILjava/lang/Object;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v9, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v14, v6}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->setTransitionListener(Landroidx/constraintlayout/motion/widget/y;)V

    .line 411
    .line 412
    .line 413
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 414
    .line 415
    .line 416
    move-result-object v2

    .line 417
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 418
    .line 419
    .line 420
    move-result-object v2

    .line 421
    iget v2, v2, Landroid/util/DisplayMetrics;->density:F

    .line 422
    .line 423
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/n;->a0()F

    .line 424
    .line 425
    .line 426
    move-result v3

    .line 427
    iput v3, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->H:F

    .line 428
    .line 429
    iget-object v5, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 430
    .line 431
    if-eqz v5, :cond_3

    .line 432
    .line 433
    invoke-virtual {v5, v3}, Lm3/t;->e(F)V

    .line 434
    .line 435
    .line 436
    :cond_3
    iget-object v5, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 437
    .line 438
    if-eqz v5, :cond_4

    .line 439
    .line 440
    invoke-virtual {v5, v3}, Lcom/anagh/openliquid/internal/appslibrary/e;->g(F)V

    .line 441
    .line 442
    .line 443
    :cond_4
    const/high16 v3, 0x42100000    # 36.0f

    .line 444
    .line 445
    mul-float v2, v2, v3

    .line 446
    .line 447
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 448
    .line 449
    .line 450
    move-result v2

    .line 451
    iput v2, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->I:I

    .line 452
    .line 453
    new-instance v2, Lg2/e;

    .line 454
    .line 455
    const/16 v3, 0x1d

    .line 456
    .line 457
    invoke-direct {v2, v1, v3}, Lg2/e;-><init>(Landroid/content/Context;I)V

    .line 458
    .line 459
    .line 460
    iput-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->A:Lg2/e;

    .line 461
    .line 462
    const-string v2, "input_method"

    .line 463
    .line 464
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 465
    .line 466
    .line 467
    move-result-object v1

    .line 468
    check-cast v1, Landroid/view/inputmethod/InputMethodManager;

    .line 469
    .line 470
    iput-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->B:Landroid/view/inputmethod/InputMethodManager;

    .line 471
    .line 472
    invoke-virtual {v13, v12}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBlurredView(Landroid/view/View;)V

    .line 473
    .line 474
    .line 475
    const/4 v1, 0x2

    .line 476
    new-array v1, v1, [Landroid/view/View;

    .line 477
    .line 478
    const/16 v19, 0x0

    .line 479
    .line 480
    aput-object v10, v1, v19

    .line 481
    .line 482
    aput-object v15, v1, v4

    .line 483
    .line 484
    iput-object v1, v13, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->A:[Landroid/view/View;

    .line 485
    .line 486
    invoke-virtual {v13, v4}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->o(Z)Z

    .line 487
    .line 488
    .line 489
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 490
    .line 491
    if-eqz v1, :cond_5

    .line 492
    .line 493
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 494
    .line 495
    const/16 v2, 0x21

    .line 496
    .line 497
    if-lt v1, v2, :cond_5

    .line 498
    .line 499
    instance-of v1, v12, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 500
    .line 501
    if-eqz v1, :cond_5

    .line 502
    .line 503
    check-cast v12, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 504
    .line 505
    new-instance v1, Lm2/h;

    .line 506
    .line 507
    const/16 v2, 0x13

    .line 508
    .line 509
    invoke-direct {v1, v2, v0, v12}, Lm2/h;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 510
    .line 511
    .line 512
    invoke-virtual {v9, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 513
    .line 514
    .line 515
    new-instance v1, Lcom/anagh/openliquid/internal/appslibrary/i;

    .line 516
    .line 517
    invoke-direct {v1, v0}, Lcom/anagh/openliquid/internal/appslibrary/i;-><init>(Lcom/anagh/openliquid/internal/appslibrary/n;)V

    .line 518
    .line 519
    .line 520
    invoke-virtual {v12, v1}, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;->setSecondaryInvalidatedListener(Lw3/l;)V

    .line 521
    .line 522
    .line 523
    :cond_5
    new-instance v1, LB3/p;

    .line 524
    .line 525
    const/4 v2, 0x3

    .line 526
    invoke-direct {v1, v2, v0}, LB3/p;-><init>(ILjava/lang/Object;)V

    .line 527
    .line 528
    .line 529
    new-instance v2, Lf5/h;

    .line 530
    .line 531
    const/16 v3, 0x1b

    .line 532
    .line 533
    invoke-direct {v2, v3, v0}, Lf5/h;-><init>(ILjava/lang/Object;)V

    .line 534
    .line 535
    .line 536
    invoke-virtual {v10, v1}, Landroidx/recyclerview/widget/RecyclerView;->m(Lr0/Q;)V

    .line 537
    .line 538
    .line 539
    invoke-virtual {v10, v2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setOnOverPullListener(Lz3/b;)V

    .line 540
    .line 541
    .line 542
    invoke-virtual {v15, v1}, Landroidx/recyclerview/widget/RecyclerView;->m(Lr0/Q;)V

    .line 543
    .line 544
    .line 545
    invoke-virtual {v15, v2}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setOnOverPullListener(Lz3/b;)V

    .line 546
    .line 547
    .line 548
    new-instance v1, Lcom/anagh/openliquid/internal/appslibrary/i;

    .line 549
    .line 550
    invoke-direct {v1, v0}, Lcom/anagh/openliquid/internal/appslibrary/i;-><init>(Lcom/anagh/openliquid/internal/appslibrary/n;)V

    .line 551
    .line 552
    .line 553
    invoke-virtual {v10, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setOnOverScrollListener(Ly3/d;)V

    .line 554
    .line 555
    .line 556
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 557
    .line 558
    if-eqz v1, :cond_6

    .line 559
    .line 560
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/n;->c0()V

    .line 561
    .line 562
    .line 563
    :cond_6
    return-void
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

.method public static D(Lcom/anagh/openliquid/internal/appslibrary/n;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    iget-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->A:Lg2/e;

    .line 13
    .line 14
    iget-object v3, v2, Lg2/e;->m:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v3, Ls3/a;

    .line 17
    .line 18
    invoke-static {v1, v3}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 19
    .line 20
    .line 21
    invoke-direct {v0}, Lcom/anagh/openliquid/internal/appslibrary/n;->getProtectedAppsSet()Ljava/util/Set;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    new-instance v4, Ljava/util/ArrayList;

    .line 26
    .line 27
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 28
    .line 29
    .line 30
    move-result v5

    .line 31
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 32
    .line 33
    .line 34
    new-instance v5, Ljava/util/ArrayList;

    .line 35
    .line 36
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 37
    .line 38
    .line 39
    new-instance v6, Ljava/util/ArrayList;

    .line 40
    .line 41
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 42
    .line 43
    .line 44
    new-instance v7, Ljava/util/ArrayList;

    .line 45
    .line 46
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 47
    .line 48
    .line 49
    new-instance v8, Ljava/util/ArrayList;

    .line 50
    .line 51
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 52
    .line 53
    .line 54
    new-instance v9, Ljava/util/ArrayList;

    .line 55
    .line 56
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 57
    .line 58
    .line 59
    new-instance v10, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 62
    .line 63
    .line 64
    new-instance v11, Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v12, Ljava/util/ArrayList;

    .line 70
    .line 71
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 72
    .line 73
    .line 74
    new-instance v13, Ljava/util/ArrayList;

    .line 75
    .line 76
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 77
    .line 78
    .line 79
    new-instance v14, Ljava/util/ArrayList;

    .line 80
    .line 81
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 82
    .line 83
    .line 84
    new-instance v15, Ljava/util/ArrayList;

    .line 85
    .line 86
    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    .line 87
    .line 88
    .line 89
    move-object/from16 v16, v2

    .line 90
    .line 91
    new-instance v2, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    move-object/from16 v17, v6

    .line 97
    .line 98
    new-instance v6, Ljava/util/ArrayList;

    .line 99
    .line 100
    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    .line 101
    .line 102
    .line 103
    move-object/from16 v18, v7

    .line 104
    .line 105
    new-instance v7, Ljava/util/ArrayList;

    .line 106
    .line 107
    move-object/from16 v19, v8

    .line 108
    .line 109
    const/4 v8, 0x4

    .line 110
    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 114
    .line 115
    .line 116
    move-result v8

    .line 117
    move-object/from16 v20, v7

    .line 118
    .line 119
    const/4 v7, 0x0

    .line 120
    :goto_0
    if-ge v7, v8, :cond_3

    .line 121
    .line 122
    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 123
    .line 124
    .line 125
    move-result-object v21

    .line 126
    add-int/lit8 v7, v7, 0x1

    .line 127
    .line 128
    move-object/from16 v1, v21

    .line 129
    .line 130
    check-cast v1, Lcom/anagh/openliquid/internal/c;

    .line 131
    .line 132
    move/from16 v21, v7

    .line 133
    .line 134
    if-eqz v1, :cond_2

    .line 135
    .line 136
    iget-object v7, v1, Lcom/anagh/openliquid/internal/c;->F:Landroid/content/pm/ApplicationInfo;

    .line 137
    .line 138
    if-nez v7, :cond_0

    .line 139
    .line 140
    :goto_1
    move-object/from16 v1, p1

    .line 141
    .line 142
    :goto_2
    move/from16 v7, v21

    .line 143
    .line 144
    goto :goto_0

    .line 145
    :cond_0
    invoke-static {v1, v3}, Lcom/anagh/openliquid/internal/appslibrary/n;->O(Lcom/anagh/openliquid/internal/c;Ljava/util/Set;)Z

    .line 146
    .line 147
    .line 148
    move-result v7

    .line 149
    if-eqz v7, :cond_1

    .line 150
    .line 151
    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 152
    .line 153
    .line 154
    goto :goto_1

    .line 155
    :cond_1
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/appslibrary/n;->M(Lcom/anagh/openliquid/internal/c;)I

    .line 159
    .line 160
    .line 161
    move-result v7

    .line 162
    packed-switch v7, :pswitch_data_0

    .line 163
    .line 164
    .line 165
    :pswitch_0
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    .line 167
    .line 168
    :goto_3
    move-object/from16 v7, v19

    .line 169
    .line 170
    :goto_4
    move-object/from16 v19, v3

    .line 171
    .line 172
    move-object/from16 v3, v18

    .line 173
    .line 174
    :goto_5
    move/from16 v18, v8

    .line 175
    .line 176
    move-object/from16 v8, v17

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :pswitch_1
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    goto :goto_3

    .line 183
    :pswitch_2
    invoke-virtual {v15, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 184
    .line 185
    .line 186
    goto :goto_3

    .line 187
    :pswitch_3
    invoke-virtual {v14, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 188
    .line 189
    .line 190
    goto :goto_3

    .line 191
    :pswitch_4
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 192
    .line 193
    .line 194
    goto :goto_3

    .line 195
    :pswitch_5
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    goto :goto_3

    .line 199
    :pswitch_6
    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    goto :goto_3

    .line 203
    :pswitch_7
    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 204
    .line 205
    .line 206
    goto :goto_3

    .line 207
    :pswitch_8
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    goto :goto_3

    .line 211
    :pswitch_9
    move-object/from16 v7, v19

    .line 212
    .line 213
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 214
    .line 215
    .line 216
    goto :goto_4

    .line 217
    :pswitch_a
    move-object/from16 v7, v19

    .line 218
    .line 219
    move-object/from16 v19, v3

    .line 220
    .line 221
    move-object/from16 v3, v18

    .line 222
    .line 223
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    goto :goto_5

    .line 227
    :pswitch_b
    move-object/from16 v7, v19

    .line 228
    .line 229
    move-object/from16 v19, v3

    .line 230
    .line 231
    move-object/from16 v3, v18

    .line 232
    .line 233
    move/from16 v18, v8

    .line 234
    .line 235
    move-object/from16 v8, v17

    .line 236
    .line 237
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    :goto_6
    move-object/from16 v1, p1

    .line 241
    .line 242
    move-object/from16 v17, v8

    .line 243
    .line 244
    move/from16 v8, v18

    .line 245
    .line 246
    move-object/from16 v18, v3

    .line 247
    .line 248
    :goto_7
    move-object/from16 v3, v19

    .line 249
    .line 250
    move-object/from16 v19, v7

    .line 251
    .line 252
    goto :goto_2

    .line 253
    :cond_2
    move-object/from16 v7, v19

    .line 254
    .line 255
    move-object/from16 v19, v3

    .line 256
    .line 257
    move-object/from16 v3, v18

    .line 258
    .line 259
    move-object/from16 v1, p1

    .line 260
    .line 261
    goto :goto_7

    .line 262
    :cond_3
    move-object/from16 v8, v17

    .line 263
    .line 264
    move-object/from16 v3, v18

    .line 265
    .line 266
    move-object/from16 v7, v19

    .line 267
    .line 268
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->E:Ljava/util/concurrent/atomic/AtomicReference;

    .line 269
    .line 270
    if-eqz v1, :cond_4

    .line 271
    .line 272
    invoke-interface {v1}, Lh4/b;->e()Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-nez v1, :cond_4

    .line 277
    .line 278
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/n;->E:Ljava/util/concurrent/atomic/AtomicReference;

    .line 279
    .line 280
    invoke-interface {v1}, Lh4/b;->b()V

    .line 281
    .line 282
    .line 283
    :cond_4
    new-instance v1, Lcom/anagh/openliquid/internal/appslibrary/k;

    .line 284
    .line 285
    move-object/from16 v17, v5

    .line 286
    .line 287
    const/4 v5, 0x0

    .line 288
    invoke-direct {v1, v5, v4}, Lcom/anagh/openliquid/internal/appslibrary/k;-><init>(ILjava/lang/Object;)V

    .line 289
    .line 290
    .line 291
    new-instance v5, Lo4/a;

    .line 292
    .line 293
    invoke-direct {v5, v1}, Lo4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 294
    .line 295
    .line 296
    sget-object v1, Lt4/f;->b:Lf4/e;

    .line 297
    .line 298
    invoke-virtual {v5, v1}, Le5/b;->T(Lf4/e;)Lo4/c;

    .line 299
    .line 300
    .line 301
    move-result-object v1

    .line 302
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 303
    .line 304
    .line 305
    move-result-object v5

    .line 306
    move-object/from16 v18, v6

    .line 307
    .line 308
    new-instance v6, Lcom/anagh/openliquid/internal/appslibrary/l;

    .line 309
    .line 310
    invoke-direct {v6, v0}, Lcom/anagh/openliquid/internal/appslibrary/l;-><init>(Lcom/anagh/openliquid/internal/appslibrary/n;)V

    .line 311
    .line 312
    .line 313
    :try_start_0
    new-instance v0, Lo4/b;

    .line 314
    .line 315
    move-object/from16 v19, v2

    .line 316
    .line 317
    const/4 v2, 0x0

    .line 318
    invoke-direct {v0, v6, v5, v2}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1, v0}, Le5/b;->R(Lf4/b;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 322
    .line 323
    .line 324
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 325
    .line 326
    .line 327
    move-result v0

    .line 328
    const/4 v1, 0x1

    .line 329
    const/4 v5, 0x1

    .line 330
    :goto_8
    const/4 v2, 0x4

    .line 331
    if-gt v5, v2, :cond_6

    .line 332
    .line 333
    sub-int v6, v0, v5

    .line 334
    .line 335
    if-ltz v6, :cond_5

    .line 336
    .line 337
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 338
    .line 339
    .line 340
    move-result-object v6

    .line 341
    check-cast v6, Lcom/anagh/openliquid/internal/c;

    .line 342
    .line 343
    move-object/from16 v2, v20

    .line 344
    .line 345
    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 346
    .line 347
    .line 348
    goto :goto_9

    .line 349
    :cond_5
    move-object/from16 v2, v20

    .line 350
    .line 351
    :goto_9
    add-int/lit8 v5, v5, 0x1

    .line 352
    .line 353
    move-object/from16 v20, v2

    .line 354
    .line 355
    goto :goto_8

    .line 356
    :cond_6
    move-object/from16 v5, v16

    .line 357
    .line 358
    move-object/from16 v2, v20

    .line 359
    .line 360
    iget-object v0, v5, Lg2/e;->m:Ljava/lang/Object;

    .line 361
    .line 362
    check-cast v0, Ls3/a;

    .line 363
    .line 364
    invoke-static {v2, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 365
    .line 366
    .line 367
    new-instance v0, Ljava/util/ArrayList;

    .line 368
    .line 369
    const/16 v4, 0xe

    .line 370
    .line 371
    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 372
    .line 373
    .line 374
    new-instance v4, Lj3/b;

    .line 375
    .line 376
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 377
    .line 378
    .line 379
    move-result-object v5

    .line 380
    const v6, 0x7f1201bc

    .line 381
    .line 382
    .line 383
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 384
    .line 385
    .line 386
    move-result-object v5

    .line 387
    const/4 v6, 0x0

    .line 388
    invoke-direct {v4, v5, v2, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 389
    .line 390
    .line 391
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 392
    .line 393
    .line 394
    new-instance v2, Lj3/b;

    .line 395
    .line 396
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 397
    .line 398
    .line 399
    move-result-object v4

    .line 400
    const v5, 0x7f1200ca

    .line 401
    .line 402
    .line 403
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 404
    .line 405
    .line 406
    move-result-object v4

    .line 407
    invoke-direct {v2, v4, v8, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 408
    .line 409
    .line 410
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    new-instance v2, Lj3/b;

    .line 414
    .line 415
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 416
    .line 417
    .line 418
    move-result-object v4

    .line 419
    const v5, 0x7f120052

    .line 420
    .line 421
    .line 422
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 423
    .line 424
    .line 425
    move-result-object v4

    .line 426
    invoke-direct {v2, v4, v3, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 430
    .line 431
    .line 432
    new-instance v2, Lj3/b;

    .line 433
    .line 434
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 435
    .line 436
    .line 437
    move-result-object v3

    .line 438
    const v4, 0x7f120269

    .line 439
    .line 440
    .line 441
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 442
    .line 443
    .line 444
    move-result-object v3

    .line 445
    invoke-direct {v2, v3, v7, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    new-instance v2, Lj3/b;

    .line 452
    .line 453
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 454
    .line 455
    .line 456
    move-result-object v3

    .line 457
    const v4, 0x7f1200ef

    .line 458
    .line 459
    .line 460
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 461
    .line 462
    .line 463
    move-result-object v3

    .line 464
    invoke-direct {v2, v3, v9, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 468
    .line 469
    .line 470
    new-instance v2, Lj3/b;

    .line 471
    .line 472
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 473
    .line 474
    .line 475
    move-result-object v3

    .line 476
    const v4, 0x7f1201e1

    .line 477
    .line 478
    .line 479
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 480
    .line 481
    .line 482
    move-result-object v3

    .line 483
    invoke-direct {v2, v3, v10, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 484
    .line 485
    .line 486
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    new-instance v2, Lj3/b;

    .line 490
    .line 491
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 492
    .line 493
    .line 494
    move-result-object v3

    .line 495
    const v4, 0x7f12015f

    .line 496
    .line 497
    .line 498
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 499
    .line 500
    .line 501
    move-result-object v3

    .line 502
    invoke-direct {v2, v3, v11, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 503
    .line 504
    .line 505
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 506
    .line 507
    .line 508
    new-instance v2, Lj3/b;

    .line 509
    .line 510
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 511
    .line 512
    .line 513
    move-result-object v3

    .line 514
    const v4, 0x7f120117

    .line 515
    .line 516
    .line 517
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 518
    .line 519
    .line 520
    move-result-object v3

    .line 521
    invoke-direct {v2, v3, v12, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 522
    .line 523
    .line 524
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 525
    .line 526
    .line 527
    new-instance v2, Lj3/b;

    .line 528
    .line 529
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 530
    .line 531
    .line 532
    move-result-object v3

    .line 533
    const v4, 0x7f12019d

    .line 534
    .line 535
    .line 536
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 537
    .line 538
    .line 539
    move-result-object v3

    .line 540
    invoke-direct {v2, v3, v13, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 541
    .line 542
    .line 543
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 544
    .line 545
    .line 546
    new-instance v2, Lj3/b;

    .line 547
    .line 548
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 549
    .line 550
    .line 551
    move-result-object v3

    .line 552
    const v4, 0x7f1201dc

    .line 553
    .line 554
    .line 555
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 556
    .line 557
    .line 558
    move-result-object v3

    .line 559
    invoke-direct {v2, v3, v14, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 560
    .line 561
    .line 562
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 563
    .line 564
    .line 565
    new-instance v2, Lj3/b;

    .line 566
    .line 567
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 568
    .line 569
    .line 570
    move-result-object v3

    .line 571
    const v4, 0x7f1200d4

    .line 572
    .line 573
    .line 574
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 575
    .line 576
    .line 577
    move-result-object v3

    .line 578
    invoke-direct {v2, v3, v15, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 579
    .line 580
    .line 581
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 582
    .line 583
    .line 584
    new-instance v2, Lj3/b;

    .line 585
    .line 586
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 587
    .line 588
    .line 589
    move-result-object v3

    .line 590
    const v4, 0x7f1200aa

    .line 591
    .line 592
    .line 593
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 594
    .line 595
    .line 596
    move-result-object v3

    .line 597
    move-object/from16 v4, v19

    .line 598
    .line 599
    invoke-direct {v2, v3, v4, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 600
    .line 601
    .line 602
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 603
    .line 604
    .line 605
    new-instance v2, Lj3/b;

    .line 606
    .line 607
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 608
    .line 609
    .line 610
    move-result-object v3

    .line 611
    const v4, 0x7f120173

    .line 612
    .line 613
    .line 614
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 615
    .line 616
    .line 617
    move-result-object v3

    .line 618
    move-object/from16 v4, v18

    .line 619
    .line 620
    invoke-direct {v2, v3, v4, v6}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 621
    .line 622
    .line 623
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 624
    .line 625
    .line 626
    new-instance v2, Lj3/b;

    .line 627
    .line 628
    invoke-virtual/range {p0 .. p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 629
    .line 630
    .line 631
    move-result-object v3

    .line 632
    const v4, 0x7f12019f

    .line 633
    .line 634
    .line 635
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 636
    .line 637
    .line 638
    move-result-object v3

    .line 639
    move-object/from16 v4, v17

    .line 640
    .line 641
    invoke-direct {v2, v3, v4, v1}, Lj3/b;-><init>(Ljava/lang/String;Ljava/util/ArrayList;Z)V

    .line 642
    .line 643
    .line 644
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 645
    .line 646
    .line 647
    return-object v0

    .line 648
    :catchall_0
    move-exception v0

    .line 649
    const-string v1, "subscribeActual failed"

    .line 650
    .line 651
    invoke-static {v0, v1, v0}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 652
    .line 653
    .line 654
    move-result-object v0

    .line 655
    throw v0

    .line 656
    :catch_0
    move-exception v0

    .line 657
    throw v0

    .line 658
    nop

    .line 659
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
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

.method public static F(Lcom/anagh/openliquid/internal/appslibrary/n;)V
    .locals 5

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_1

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v0, :cond_2

    .line 13
    .line 14
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    instance-of v4, v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 19
    .line 20
    if-eqz v4, :cond_1

    .line 21
    .line 22
    check-cast v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 23
    .line 24
    invoke-virtual {v3, v1}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->j0(Z)V

    .line 25
    .line 26
    .line 27
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_2
    :goto_1
    return-void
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

.method public static G(Lcom/anagh/openliquid/internal/appslibrary/n;Z)V
    .locals 4

    .line 1
    iget-object p0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    goto :goto_2

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    :goto_0
    if-ge v1, v0, :cond_4

    .line 12
    .line 13
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const v3, 0x7f0a021c

    .line 21
    .line 22
    .line 23
    invoke-virtual {v2, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    instance-of v3, v2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 28
    .line 29
    if-eqz v3, :cond_3

    .line 30
    .line 31
    check-cast v2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 32
    .line 33
    if-eqz p1, :cond_2

    .line 34
    .line 35
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->u0()V

    .line 36
    .line 37
    .line 38
    goto :goto_1

    .line 39
    :cond_2
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/BubbleTextView;->v0()V

    .line 40
    .line 41
    .line 42
    :cond_3
    :goto_1
    add-int/lit8 v1, v1, 0x1

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_4
    :goto_2
    return-void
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

.method public static N(Landroidx/recyclerview/widget/RecyclerView;I)Z
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_3

    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const v2, 0x3c23d70a    # 0.01f

    .line 13
    .line 14
    .line 15
    cmpg-float v0, v0, v2

    .line 16
    .line 17
    if-gtz v0, :cond_0

    .line 18
    .line 19
    goto :goto_2

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    int-to-float v0, v0

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    add-float/2addr v3, v0

    .line 30
    const/4 v0, 0x3

    .line 31
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 32
    .line 33
    .line 34
    move-result v4

    .line 35
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v4, 0x0

    .line 40
    :goto_0
    if-ge v4, v0, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 43
    .line 44
    .line 45
    move-result-object v5

    .line 46
    if-eqz v5, :cond_2

    .line 47
    .line 48
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    if-nez v6, :cond_2

    .line 53
    .line 54
    invoke-virtual {v5}, Landroid/view/View;->getAlpha()F

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    cmpg-float v6, v6, v2

    .line 59
    .line 60
    if-gtz v6, :cond_1

    .line 61
    .line 62
    goto :goto_1

    .line 63
    :cond_1
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    int-to-float v6, v6

    .line 68
    add-float/2addr v6, v3

    .line 69
    invoke-virtual {v5}, Landroid/view/View;->getTranslationY()F

    .line 70
    .line 71
    .line 72
    move-result v5

    .line 73
    add-float/2addr v5, v6

    .line 74
    int-to-float v6, p1

    .line 75
    cmpg-float v5, v5, v6

    .line 76
    .line 77
    if-gez v5, :cond_2

    .line 78
    .line 79
    const/4 p0, 0x1

    .line 80
    return p0

    .line 81
    :cond_2
    :goto_1
    add-int/lit8 v4, v4, 0x1

    .line 82
    .line 83
    goto :goto_0

    .line 84
    :cond_3
    :goto_2
    return v1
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

.method public static O(Lcom/anagh/openliquid/internal/c;Ljava/util/Set;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    .line 2
    .line 3
    if-eqz v0, :cond_2

    .line 4
    .line 5
    if-eqz p1, :cond_2

    .line 6
    .line 7
    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p0, p0, Lcom/anagh/openliquid/internal/i1;->A:Lcom/anagh/openliquid/internal/compat/q;

    .line 15
    .line 16
    if-eqz p0, :cond_1

    .line 17
    .line 18
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/compat/q;->equals(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    if-nez p0, :cond_1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-virtual {v0}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    invoke-interface {p1, p0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 34
    .line 35
    .line 36
    move-result p0

    .line 37
    return p0

    .line 38
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 39
    return p0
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

.method public static R(I)I
    .locals 0

    .line 1
    packed-switch p0, :pswitch_data_0

    .line 2
    .line 3
    .line 4
    :pswitch_0
    const/16 p0, 0xc

    .line 5
    .line 6
    return p0

    .line 7
    :pswitch_1
    const/16 p0, 0xd

    .line 8
    .line 9
    return p0

    .line 10
    :pswitch_2
    const/16 p0, 0xb

    .line 11
    .line 12
    return p0

    .line 13
    :pswitch_3
    const/16 p0, 0xa

    .line 14
    .line 15
    return p0

    .line 16
    :pswitch_4
    const/16 p0, 0x9

    .line 17
    .line 18
    return p0

    .line 19
    :pswitch_5
    const/16 p0, 0x8

    .line 20
    .line 21
    return p0

    .line 22
    :pswitch_6
    const/4 p0, 0x7

    .line 23
    return p0

    .line 24
    :pswitch_7
    const/4 p0, 0x6

    .line 25
    return p0

    .line 26
    :pswitch_8
    const/4 p0, 0x5

    .line 27
    return p0

    .line 28
    :pswitch_9
    const/4 p0, 0x4

    .line 29
    return p0

    .line 30
    :pswitch_a
    const/4 p0, 0x3

    .line 31
    return p0

    .line 32
    :pswitch_b
    const/4 p0, 0x2

    .line 33
    return p0

    .line 34
    :pswitch_c
    const/4 p0, 0x1

    .line 35
    return p0

    .line 36
    nop

    .line 37
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
    .line 38
    .line 39
.end method

.method public static U(Landroid/view/View;)V
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    instance-of v0, p0, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    check-cast p0, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/BubbleTextView;->q0()V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_1
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    check-cast p0, Landroid/view/ViewGroup;

    .line 19
    .line 20
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v1, 0x0

    .line 25
    :goto_0
    if-ge v1, v0, :cond_2

    .line 26
    .line 27
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-static {v2}, Lcom/anagh/openliquid/internal/appslibrary/n;->U(Landroid/view/View;)V

    .line 32
    .line 33
    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    :goto_1
    return-void
    .line 38
    .line 39
.end method

.method private getProtectedAppsSet()Ljava/util/Set;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashSet;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    if-eqz v2, :cond_1

    .line 15
    .line 16
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    const-string v2, "list_protected_apps"

    .line 21
    .line 22
    invoke-virtual {v1, v2}, Lw3/k0;->d(Ljava/lang/String;)Ljava/util/HashSet;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 35
    .line 36
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/lang/String;

    .line 41
    .line 42
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_0

    .line 47
    .line 48
    invoke-virtual {v0, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-object v0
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


# virtual methods
.method public final H(Ljava/util/ArrayList;)V
    .locals 8

    .line 1
    if-eqz p1, :cond_9

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_5

    .line 10
    .line 11
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->q:Ljava/util/ArrayList;

    .line 12
    .line 13
    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 14
    :try_start_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    const/4 v3, 0x0

    .line 20
    :cond_1
    :goto_0
    if-ge v3, v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    add-int/lit8 v3, v3, 0x1

    .line 27
    .line 28
    check-cast v4, Lcom/anagh/openliquid/internal/c;

    .line 29
    .line 30
    if-eqz v4, :cond_1

    .line 31
    .line 32
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->q:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    if-nez v5, :cond_1

    .line 39
    .line 40
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->q:Ljava/util/ArrayList;

    .line 41
    .line 42
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception p1

    .line 47
    goto/16 :goto_3

    .line 48
    .line 49
    :cond_2
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 50
    :try_start_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->p:Ljava/util/ArrayList;

    .line 51
    .line 52
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    const/16 v1, 0xe

    .line 57
    .line 58
    if-ne v0, v1, :cond_8

    .line 59
    .line 60
    invoke-direct {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->getProtectedAppsSet()Ljava/util/Set;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    const/4 v3, 0x0

    .line 69
    :cond_3
    :goto_1
    if-ge v3, v1, :cond_6

    .line 70
    .line 71
    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    add-int/lit8 v3, v3, 0x1

    .line 76
    .line 77
    check-cast v4, Lcom/anagh/openliquid/internal/c;

    .line 78
    .line 79
    if-nez v4, :cond_4

    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_4
    invoke-static {v4, v0}, Lcom/anagh/openliquid/internal/appslibrary/n;->O(Lcom/anagh/openliquid/internal/c;Ljava/util/Set;)Z

    .line 83
    .line 84
    .line 85
    move-result v5

    .line 86
    if-eqz v5, :cond_5

    .line 87
    .line 88
    const/16 v5, 0xd

    .line 89
    .line 90
    invoke-static {v5}, Lcom/anagh/openliquid/internal/appslibrary/n;->R(I)I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    goto :goto_2

    .line 95
    :catchall_1
    move-exception p1

    .line 96
    goto :goto_4

    .line 97
    :cond_5
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/appslibrary/n;->M(Lcom/anagh/openliquid/internal/c;)I

    .line 98
    .line 99
    .line 100
    move-result v5

    .line 101
    invoke-static {v5}, Lcom/anagh/openliquid/internal/appslibrary/n;->R(I)I

    .line 102
    .line 103
    .line 104
    move-result v5

    .line 105
    :goto_2
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->p:Ljava/util/ArrayList;

    .line 106
    .line 107
    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v6

    .line 111
    check-cast v6, Lj3/b;

    .line 112
    .line 113
    if-eqz v6, :cond_3

    .line 114
    .line 115
    iget-object v7, v6, Lj3/b;->b:Ljava/util/ArrayList;

    .line 116
    .line 117
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-nez v7, :cond_3

    .line 122
    .line 123
    iget-object v7, v6, Lj3/b;->b:Ljava/util/ArrayList;

    .line 124
    .line 125
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    iget-object v4, v6, Lj3/b;->b:Ljava/util/ArrayList;

    .line 129
    .line 130
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->A:Lg2/e;

    .line 131
    .line 132
    iget-object v6, v6, Lg2/e;->m:Ljava/lang/Object;

    .line 133
    .line 134
    check-cast v6, Ls3/a;

    .line 135
    .line 136
    invoke-static {v4, v6}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 137
    .line 138
    .line 139
    iget-object v4, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->n:Li3/b;

    .line 140
    .line 141
    invoke-virtual {v4, v5}, Lr0/D;->g(I)V

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 146
    .line 147
    if-eqz p1, :cond_9

    .line 148
    .line 149
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->p:Ljava/util/ArrayList;

    .line 150
    .line 151
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 152
    .line 153
    if-eqz v1, :cond_7

    .line 154
    .line 155
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 156
    .line 157
    if-eqz v1, :cond_7

    .line 158
    .line 159
    const/4 v2, 0x1

    .line 160
    :cond_7
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 161
    .line 162
    invoke-virtual {p1, v0, v2, v1}, Lcom/anagh/openliquid/internal/appslibrary/e;->i(Ljava/util/ArrayList;ZZ)V

    .line 163
    .line 164
    .line 165
    return-void

    .line 166
    :cond_8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->V()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 167
    .line 168
    .line 169
    return-void

    .line 170
    :goto_3
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 171
    :try_start_4
    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 172
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 173
    .line 174
    .line 175
    :cond_9
    :goto_5
    return-void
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

.method public final I(Lcom/anagh/openliquid/internal/appslibrary/e;)V
    .locals 12

    .line 1
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/appslibrary/e;->c()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    goto/16 :goto_6

    .line 8
    .line 9
    :cond_0
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    if-eqz v0, :cond_5

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 15
    .line 16
    if-eqz v0, :cond_5

    .line 17
    .line 18
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 35
    .line 36
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 37
    .line 38
    .line 39
    move-result-object v2

    .line 40
    if-eq v0, v2, :cond_1

    .line 41
    .line 42
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 43
    .line 44
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 45
    .line 46
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 47
    .line 48
    .line 49
    move-result-object v2

    .line 50
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    invoke-static {}, Lw3/P;->f()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 60
    .line 61
    const/16 v2, 0x21

    .line 62
    .line 63
    if-lt v0, v2, :cond_3

    .line 64
    .line 65
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 66
    .line 67
    iget-object v2, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->s:Landroid/graphics/Bitmap;

    .line 68
    .line 69
    if-eqz v2, :cond_2

    .line 70
    .line 71
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    if-nez v2, :cond_2

    .line 76
    .line 77
    iget-object v2, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->s:Landroid/graphics/Bitmap;

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_2
    move-object v2, v1

    .line 81
    :goto_0
    iget v3, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->p:I

    .line 82
    .line 83
    iget v4, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->q:I

    .line 84
    .line 85
    iget v5, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->r:I

    .line 86
    .line 87
    invoke-virtual {v0, v2, v3, v4, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->U(Landroid/graphics/Bitmap;III)V

    .line 88
    .line 89
    .line 90
    goto :goto_1

    .line 91
    :cond_3
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 92
    .line 93
    iget-object v7, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->b:Lm3/x;

    .line 94
    .line 95
    iget v8, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->p:I

    .line 96
    .line 97
    iget v9, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->q:I

    .line 98
    .line 99
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->I:I

    .line 100
    .line 101
    int-to-float v10, v0

    .line 102
    iget v11, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->r:I

    .line 103
    .line 104
    invoke-virtual/range {v6 .. v11}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->V(Lm3/x;IIFI)V

    .line 105
    .line 106
    .line 107
    goto :goto_1

    .line 108
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 109
    .line 110
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r()V

    .line 111
    .line 112
    .line 113
    :cond_5
    :goto_1
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 114
    .line 115
    if-eqz v2, :cond_c

    .line 116
    .line 117
    iget-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->t:Landroid/graphics/Bitmap;

    .line 118
    .line 119
    if-eqz v0, :cond_6

    .line 120
    .line 121
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 122
    .line 123
    .line 124
    move-result v0

    .line 125
    if-nez v0, :cond_6

    .line 126
    .line 127
    iget-object v0, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->t:Landroid/graphics/Bitmap;

    .line 128
    .line 129
    move-object v3, v0

    .line 130
    goto :goto_2

    .line 131
    :cond_6
    move-object v3, v1

    .line 132
    :goto_2
    iget v4, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->p:I

    .line 133
    .line 134
    iget v5, p1, Lcom/anagh/openliquid/internal/appslibrary/e;->q:I

    .line 135
    .line 136
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 137
    .line 138
    if-nez p1, :cond_7

    .line 139
    .line 140
    const/4 p1, 0x0

    .line 141
    const/4 v6, 0x0

    .line 142
    goto :goto_5

    .line 143
    :cond_7
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-lez v0, :cond_8

    .line 148
    .line 149
    const/4 v0, 0x0

    .line 150
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    :cond_8
    if-eqz v1, :cond_b

    .line 155
    .line 156
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 157
    .line 158
    if-eqz v0, :cond_b

    .line 159
    .line 160
    invoke-static {v1}, Landroidx/recyclerview/widget/RecyclerView;->Q(Landroid/view/View;)I

    .line 161
    .line 162
    .line 163
    move-result v0

    .line 164
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 165
    .line 166
    if-ltz v0, :cond_9

    .line 167
    .line 168
    iget v7, v6, Lcom/anagh/openliquid/internal/appslibrary/e;->o:I

    .line 169
    .line 170
    if-ge v0, v7, :cond_a

    .line 171
    .line 172
    iget-object v6, v6, Lcom/anagh/openliquid/internal/appslibrary/e;->n:[F

    .line 173
    .line 174
    aget v0, v6, v0

    .line 175
    .line 176
    goto :goto_3

    .line 177
    :cond_9
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 178
    .line 179
    .line 180
    :cond_a
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 181
    .line 182
    :goto_3
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 183
    .line 184
    .line 185
    move-result v6

    .line 186
    if-nez v6, :cond_b

    .line 187
    .line 188
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 189
    .line 190
    .line 191
    move-result v1

    .line 192
    int-to-float v1, v1

    .line 193
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 194
    .line 195
    .line 196
    move-result p1

    .line 197
    add-float/2addr p1, v1

    .line 198
    :goto_4
    sub-float p1, v0, p1

    .line 199
    .line 200
    move v6, p1

    .line 201
    goto :goto_5

    .line 202
    :cond_b
    invoke-virtual {p1}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollOffset()I

    .line 203
    .line 204
    .line 205
    move-result v0

    .line 206
    int-to-float v0, v0

    .line 207
    invoke-virtual {p1}, Landroid/view/View;->getTranslationY()F

    .line 208
    .line 209
    .line 210
    move-result p1

    .line 211
    goto :goto_4

    .line 212
    :goto_5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->P()Z

    .line 213
    .line 214
    .line 215
    move-result v7

    .line 216
    invoke-virtual/range {v2 .. v7}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->m(Landroid/graphics/Bitmap;IIFZ)V

    .line 217
    .line 218
    .line 219
    :cond_c
    :goto_6
    return-void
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

.method public final J()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLauncherView()Lcom/anagh/openliquid/internal/LauncherRootView;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLauncherView()Lcom/anagh/openliquid/internal/LauncherRootView;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const v1, 0x7f0a0089

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 23
    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/h;->o:Lcom/anagh/openliquid/internal/Launcher;

    .line 27
    .line 28
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Launcher;->appsLibraryLayout:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 29
    .line 30
    const/high16 v3, 0x3f800000    # 1.0f

    .line 31
    .line 32
    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 33
    .line 34
    .line 35
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Launcher;->appsLibraryLayout:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 36
    .line 37
    invoke-virtual {v2, v3}, Landroid/view/View;->setScaleX(F)V

    .line 38
    .line 39
    .line 40
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Launcher;->appsLibraryLayout:Lcom/anagh/openliquid/internal/appslibrary/n;

    .line 41
    .line 42
    invoke-virtual {v1, v3}, Landroid/view/View;->setScaleY(F)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    check-cast v1, Lcom/anagh/openliquid/internal/LauncherRootView;

    .line 50
    .line 51
    if-eqz v1, :cond_0

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    :cond_0
    return-void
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

.method public final K()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->G:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->r:Landroid/widget/FrameLayout;

    .line 5
    .line 6
    instance-of v2, v1, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    check-cast v1, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 11
    .line 12
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;->setSecondaryCaptureEnabled(Z)V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 16
    .line 17
    if-eqz v0, :cond_2

    .line 18
    .line 19
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 20
    .line 21
    if-eqz v1, :cond_1

    .line 22
    .line 23
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    const/4 v1, 0x0

    .line 29
    :goto_0
    invoke-virtual {v0, v1}, Lm3/t;->a(Lm3/e;)V

    .line 30
    .line 31
    .line 32
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 37
    .line 38
    const/16 v2, 0x21

    .line 39
    .line 40
    if-lt v1, v2, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 43
    .line 44
    .line 45
    :cond_3
    return-void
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
.end method

.method public final L()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_2

    .line 6
    .line 7
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 8
    .line 9
    if-nez v0, :cond_4

    .line 10
    .line 11
    new-instance v0, Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Lcom/anagh/openliquid/internal/appslibrary/e;-><init>(Landroid/content/Context;)V

    .line 18
    .line 19
    .line 20
    iput-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 21
    .line 22
    new-instance v1, Lcom/anagh/openliquid/internal/appslibrary/j;

    .line 23
    .line 24
    invoke-direct {v1, p0}, Lcom/anagh/openliquid/internal/appslibrary/j;-><init>(Lcom/anagh/openliquid/internal/appslibrary/n;)V

    .line 25
    .line 26
    .line 27
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 28
    .line 29
    invoke-direct {v2, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->e:Ljava/lang/ref/WeakReference;

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 43
    .line 44
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 45
    .line 46
    if-eqz v1, :cond_1

    .line 47
    .line 48
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    iget v1, v1, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 53
    .line 54
    div-int/lit8 v1, v1, 0x3

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_1
    const/16 v1, 0x8

    .line 58
    .line 59
    :goto_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 60
    .line 61
    if-eqz v2, :cond_2

    .line 62
    .line 63
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    iget v2, v2, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 68
    .line 69
    goto :goto_1

    .line 70
    :cond_2
    const/high16 v2, 0x42700000    # 60.0f

    .line 71
    .line 72
    mul-float v2, v2, v0

    .line 73
    .line 74
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 75
    .line 76
    .line 77
    move-result v2

    .line 78
    :goto_1
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 79
    .line 80
    iget-object v4, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 81
    .line 82
    iget v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->x:I

    .line 83
    .line 84
    mul-int/lit8 v5, v5, 0x3

    .line 85
    .line 86
    div-int/lit8 v5, v5, 0x2

    .line 87
    .line 88
    const/high16 v6, 0x41400000    # 12.0f

    .line 89
    .line 90
    mul-float v0, v0, v6

    .line 91
    .line 92
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 93
    .line 94
    .line 95
    new-instance v6, Ljava/lang/ref/WeakReference;

    .line 96
    .line 97
    invoke-direct {v6, v4}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    iput-object v6, v3, Lcom/anagh/openliquid/internal/appslibrary/e;->d:Ljava/lang/ref/WeakReference;

    .line 101
    .line 102
    const/4 v4, 0x0

    .line 103
    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    .line 104
    .line 105
    .line 106
    move-result v5

    .line 107
    iput v5, v3, Lcom/anagh/openliquid/internal/appslibrary/e;->g:I

    .line 108
    .line 109
    const/4 v5, 0x1

    .line 110
    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    .line 111
    .line 112
    .line 113
    move-result v2

    .line 114
    iput v2, v3, Lcom/anagh/openliquid/internal/appslibrary/e;->h:I

    .line 115
    .line 116
    invoke-static {v4, v1}, Ljava/lang/Math;->max(II)I

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    iput v1, v3, Lcom/anagh/openliquid/internal/appslibrary/e;->i:I

    .line 121
    .line 122
    const/high16 v1, 0x41000000    # 8.0f

    .line 123
    .line 124
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    iput v0, v3, Lcom/anagh/openliquid/internal/appslibrary/e;->j:F

    .line 129
    .line 130
    new-instance v0, Landroid/text/TextPaint;

    .line 131
    .line 132
    invoke-direct {v0, v5}, Landroid/text/TextPaint;-><init>(I)V

    .line 133
    .line 134
    .line 135
    iget v1, v3, Lcom/anagh/openliquid/internal/appslibrary/e;->j:F

    .line 136
    .line 137
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {v0}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    .line 141
    .line 142
    .line 143
    move-result-object v0

    .line 144
    iget v1, v0, Landroid/graphics/Paint$FontMetrics;->descent:F

    .line 145
    .line 146
    iget v0, v0, Landroid/graphics/Paint$FontMetrics;->ascent:F

    .line 147
    .line 148
    sub-float/2addr v1, v0

    .line 149
    float-to-double v0, v1

    .line 150
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 151
    .line 152
    .line 153
    move-result-wide v0

    .line 154
    double-to-int v0, v0

    .line 155
    invoke-static {v5, v0}, Ljava/lang/Math;->max(II)I

    .line 156
    .line 157
    .line 158
    move-result v0

    .line 159
    iput v0, v3, Lcom/anagh/openliquid/internal/appslibrary/e;->k:I

    .line 160
    .line 161
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 162
    .line 163
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->a0()F

    .line 164
    .line 165
    .line 166
    move-result v1

    .line 167
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/appslibrary/e;->g(F)V

    .line 168
    .line 169
    .line 170
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->p:Ljava/util/ArrayList;

    .line 171
    .line 172
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    if-nez v0, :cond_4

    .line 177
    .line 178
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 179
    .line 180
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->p:Ljava/util/ArrayList;

    .line 181
    .line 182
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 183
    .line 184
    if-eqz v2, :cond_3

    .line 185
    .line 186
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 187
    .line 188
    if-eqz v2, :cond_3

    .line 189
    .line 190
    const/4 v4, 0x1

    .line 191
    :cond_3
    sget-boolean v2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 192
    .line 193
    invoke-virtual {v0, v1, v4, v2}, Lcom/anagh/openliquid/internal/appslibrary/e;->i(Ljava/util/ArrayList;ZZ)V

    .line 194
    .line 195
    .line 196
    :cond_4
    :goto_2
    return-void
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

.method public final M(Lcom/anagh/openliquid/internal/c;)I
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    iget-object v1, p1, Lcom/anagh/openliquid/internal/c;->E:Landroid/content/ComponentName;

    .line 4
    .line 5
    iget-object v2, p1, Lcom/anagh/openliquid/internal/c;->F:Landroid/content/pm/ApplicationInfo;

    .line 6
    .line 7
    const/16 v3, 0x9

    .line 8
    .line 9
    if-eqz v2, :cond_9

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    :try_start_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getIconCache()Lcom/anagh/openliquid/internal/X0;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    if-eqz v4, :cond_0

    .line 18
    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getIconCache()Lcom/anagh/openliquid/internal/X0;

    .line 22
    .line 23
    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 26
    .line 27
    .line 28
    const/4 v5, 0x0

    .line 29
    :try_start_1
    iget-object v4, v4, Lcom/anagh/openliquid/internal/X0;->k:Landroid/content/SharedPreferences;

    .line 30
    .line 31
    invoke-virtual {v1}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object v6

    .line 35
    invoke-interface {v4, v6, v5}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 36
    .line 37
    .line 38
    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    nop

    .line 41
    :goto_0
    if-lez v5, :cond_0

    .line 42
    .line 43
    const/16 v4, 0xd

    .line 44
    .line 45
    if-ge v5, v4, :cond_0

    .line 46
    .line 47
    return v5

    .line 48
    :catchall_1
    nop

    .line 49
    :cond_0
    sget-boolean v4, Lcom/anagh/openliquid/internal/f3;->d:Z

    .line 50
    .line 51
    const/4 v5, 0x1

    .line 52
    const/16 v6, 0x8

    .line 53
    .line 54
    if-eqz v4, :cond_3

    .line 55
    .line 56
    invoke-static {v2}, Landroidx/appcompat/app/p;->a(Landroid/content/pm/ApplicationInfo;)I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    packed-switch v4, :pswitch_data_0

    .line 61
    .line 62
    .line 63
    goto :goto_4

    .line 64
    :pswitch_0
    invoke-static {p1}, Lcom/anagh/openliquid/internal/appslibrary/a;->a(Lcom/anagh/openliquid/internal/c;)I

    .line 65
    .line 66
    .line 67
    move-result v3

    .line 68
    const/16 p1, 0xa

    .line 69
    .line 70
    if-eq v3, p1, :cond_2

    .line 71
    .line 72
    const/16 p1, 0xb

    .line 73
    .line 74
    if-eq v3, p1, :cond_2

    .line 75
    .line 76
    const/16 p1, 0xc

    .line 77
    .line 78
    if-ne v3, p1, :cond_1

    .line 79
    .line 80
    goto :goto_2

    .line 81
    :cond_1
    :goto_1
    const/16 v12, 0x8

    .line 82
    .line 83
    goto :goto_5

    .line 84
    :cond_2
    :goto_2
    move v12, v3

    .line 85
    goto :goto_5

    .line 86
    :pswitch_1
    const/4 v3, 0x7

    .line 87
    const/4 v12, 0x7

    .line 88
    goto :goto_5

    .line 89
    :pswitch_2
    const/4 v3, 0x6

    .line 90
    const/4 v12, 0x6

    .line 91
    goto :goto_5

    .line 92
    :pswitch_3
    const/4 v3, 0x5

    .line 93
    const/4 v12, 0x5

    .line 94
    goto :goto_5

    .line 95
    :pswitch_4
    const/4 v3, 0x4

    .line 96
    const/4 v12, 0x4

    .line 97
    goto :goto_5

    .line 98
    :pswitch_5
    const/4 v3, 0x3

    .line 99
    const/4 v12, 0x3

    .line 100
    goto :goto_5

    .line 101
    :pswitch_6
    const/4 v3, 0x2

    .line 102
    const/4 v12, 0x2

    .line 103
    goto :goto_5

    .line 104
    :goto_3
    :pswitch_7
    const/4 v12, 0x1

    .line 105
    goto :goto_5

    .line 106
    :cond_3
    :goto_4
    iget v4, v2, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 107
    .line 108
    const/high16 v7, 0x2000000

    .line 109
    .line 110
    and-int/2addr v4, v7

    .line 111
    if-ne v4, v7, :cond_4

    .line 112
    .line 113
    goto :goto_3

    .line 114
    :cond_4
    invoke-static {p1}, Lcom/anagh/openliquid/internal/appslibrary/a;->a(Lcom/anagh/openliquid/internal/c;)I

    .line 115
    .line 116
    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_5

    .line 119
    .line 120
    move v12, p1

    .line 121
    goto :goto_5

    .line 122
    :cond_5
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 123
    .line 124
    const/16 v4, 0x1f

    .line 125
    .line 126
    if-lt p1, v4, :cond_6

    .line 127
    .line 128
    invoke-static {v2}, Landroidx/appcompat/app/p;->a(Landroid/content/pm/ApplicationInfo;)I

    .line 129
    .line 130
    .line 131
    move-result p1

    .line 132
    if-ne p1, v6, :cond_6

    .line 133
    .line 134
    goto :goto_1

    .line 135
    :cond_6
    iget p1, v2, Landroid/content/pm/ApplicationInfo;->flags:I

    .line 136
    .line 137
    and-int/lit8 v2, p1, 0x1

    .line 138
    .line 139
    if-nez v2, :cond_1

    .line 140
    .line 141
    and-int/lit16 p1, p1, 0x80

    .line 142
    .line 143
    if-eqz p1, :cond_7

    .line 144
    .line 145
    goto :goto_1

    .line 146
    :cond_7
    const/16 v12, 0x9

    .line 147
    .line 148
    :goto_5
    if-eqz v0, :cond_8

    .line 149
    .line 150
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getModel()Lcom/anagh/openliquid/internal/LauncherModel;

    .line 151
    .line 152
    .line 153
    move-result-object p1

    .line 154
    if-eqz p1, :cond_8

    .line 155
    .line 156
    if-eqz v1, :cond_8

    .line 157
    .line 158
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getModel()Lcom/anagh/openliquid/internal/LauncherModel;

    .line 159
    .line 160
    .line 161
    move-result-object v8

    .line 162
    invoke-virtual {v1}, Landroid/content/ComponentName;->flattenToString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v10

    .line 166
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 167
    .line 168
    .line 169
    invoke-static {}, Lcom/anagh/openliquid/internal/compat/q;->b()Lcom/anagh/openliquid/internal/compat/q;

    .line 170
    .line 171
    .line 172
    move-result-object v11

    .line 173
    new-instance v7, Lcom/anagh/openliquid/internal/u2;

    .line 174
    .line 175
    const/4 v13, 0x0

    .line 176
    const/4 v9, 0x0

    .line 177
    invoke-direct/range {v7 .. v13}, Lcom/anagh/openliquid/internal/u2;-><init>(Lcom/anagh/openliquid/internal/LauncherModel;[Ljava/lang/String;Ljava/lang/String;Lcom/anagh/openliquid/internal/compat/q;IZ)V

    .line 178
    .line 179
    .line 180
    invoke-static {v7}, Lcom/anagh/openliquid/internal/LauncherModel;->h(Lcom/anagh/openliquid/internal/u2;)V

    .line 181
    .line 182
    .line 183
    :cond_8
    return v12

    .line 184
    :cond_9
    return v3

    .line 185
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

.method public final P()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->v:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    :cond_0
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_1
    const/4 v0, 0x0

    .line 18
    return v0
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

.method public final S(IF)V
    .locals 4

    .line 1
    const v0, 0x7f0a008b

    .line 2
    .line 3
    .line 4
    const/high16 v1, 0x3f800000    # 1.0f

    .line 5
    .line 6
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 7
    .line 8
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 9
    .line 10
    if-ne p1, v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v3, p2}, Landroid/view/View;->setAlpha(F)V

    .line 13
    .line 14
    .line 15
    sub-float/2addr v1, p2

    .line 16
    invoke-virtual {v2, v1}, Landroid/view/View;->setAlpha(F)V

    .line 17
    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const v0, 0x7f0a0088

    .line 21
    .line 22
    .line 23
    if-ne p1, v0, :cond_1

    .line 24
    .line 25
    sub-float/2addr v1, p2

    .line 26
    invoke-virtual {v3, v1}, Landroid/view/View;->setAlpha(F)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v2, p2}, Landroid/view/View;->setAlpha(F)V

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 33
    .line 34
    if-eqz p1, :cond_2

    .line 35
    .line 36
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->j()V

    .line 37
    .line 38
    .line 39
    :cond_2
    const/4 p1, 0x0

    .line 40
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/appslibrary/n;->d0(Z)V

    .line 41
    .line 42
    .line 43
    return-void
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

.method public final T(I)V
    .locals 5

    .line 1
    const v0, 0x7f0a0088

    .line 2
    .line 3
    .line 4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->B:Landroid/view/inputmethod/InputMethodManager;

    .line 5
    .line 6
    const/4 v2, 0x1

    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object v4, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->u:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 9
    .line 10
    if-ne p1, v0, :cond_1

    .line 11
    .line 12
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->v:Z

    .line 13
    .line 14
    invoke-virtual {v4}, Landroid/view/View;->requestFocus()Z

    .line 15
    .line 16
    .line 17
    invoke-virtual {v4}, Landroid/view/View;->requestFocus()Z

    .line 18
    .line 19
    .line 20
    if-eqz v1, :cond_0

    .line 21
    .line 22
    invoke-virtual {v1, v4, v3}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->b0()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const v0, 0x7f0a008b

    .line 30
    .line 31
    .line 32
    if-ne p1, v0, :cond_3

    .line 33
    .line 34
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->o:Lcom/anagh/openliquid/internal/appslibrary/IndexBarView;

    .line 35
    .line 36
    const/16 v0, 0x8

    .line 37
    .line 38
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 39
    .line 40
    .line 41
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 42
    .line 43
    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 44
    .line 45
    .line 46
    const/4 v0, 0x0

    .line 47
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 48
    .line 49
    .line 50
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->v:Z

    .line 51
    .line 52
    const-string p1, ""

    .line 53
    .line 54
    invoke-virtual {v4, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v4}, Landroid/view/View;->clearFocus()V

    .line 58
    .line 59
    .line 60
    if-eqz v1, :cond_2

    .line 61
    .line 62
    invoke-virtual {v4}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    invoke-virtual {v1, p1, v3}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 67
    .line 68
    .line 69
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->b0()V

    .line 70
    .line 71
    .line 72
    :cond_3
    :goto_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 73
    .line 74
    if-eqz p1, :cond_4

    .line 75
    .line 76
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->j()V

    .line 77
    .line 78
    .line 79
    :cond_4
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/appslibrary/n;->d0(Z)V

    .line 80
    .line 81
    .line 82
    return-void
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

.method public final V()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->q:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    .line 11
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/appslibrary/n;->setApps(Ljava/util/ArrayList;)V

    .line 15
    .line 16
    .line 17
    :cond_0
    return-void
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

.method public final W()V
    .locals 5

    .line 1
    sget v0, Lw3/M;->x:I

    .line 2
    .line 3
    iput v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->P:I

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_6

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    if-ge v2, v0, :cond_5

    .line 16
    .line 17
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 18
    .line 19
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    instance-of v4, v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 24
    .line 25
    if-eqz v4, :cond_4

    .line 26
    .line 27
    check-cast v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 28
    .line 29
    iget-object v4, v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->P0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 30
    .line 31
    if-eqz v4, :cond_0

    .line 32
    .line 33
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->q0()V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v4, v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->Q0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 37
    .line 38
    if-eqz v4, :cond_1

    .line 39
    .line 40
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->q0()V

    .line 41
    .line 42
    .line 43
    :cond_1
    iget-object v4, v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->R0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 44
    .line 45
    if-eqz v4, :cond_2

    .line 46
    .line 47
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->q0()V

    .line 48
    .line 49
    .line 50
    :cond_2
    iget-object v4, v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->S0:Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;

    .line 51
    .line 52
    if-eqz v4, :cond_3

    .line 53
    .line 54
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryBubbleTextView;->q0()V

    .line 55
    .line 56
    .line 57
    :cond_3
    iget-object v3, v3, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->a1:Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 58
    .line 59
    if-eqz v3, :cond_4

    .line 60
    .line 61
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/appslibrary/h;->c()V

    .line 62
    .line 63
    .line 64
    :cond_4
    add-int/lit8 v2, v2, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 68
    .line 69
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Lr0/T;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Lr0/T;->a()V

    .line 74
    .line 75
    .line 76
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 77
    .line 78
    if-eqz v0, :cond_8

    .line 79
    .line 80
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    const/4 v2, 0x0

    .line 85
    :goto_1
    if-ge v2, v0, :cond_7

    .line 86
    .line 87
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 88
    .line 89
    invoke-virtual {v3, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-static {v3}, Lcom/anagh/openliquid/internal/appslibrary/n;->U(Landroid/view/View;)V

    .line 94
    .line 95
    .line 96
    add-int/lit8 v2, v2, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 100
    .line 101
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Lr0/T;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Lr0/T;->a()V

    .line 106
    .line 107
    .line 108
    :cond_8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 109
    .line 110
    if-eqz v0, :cond_9

    .line 111
    .line 112
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLauncherView()Lcom/anagh/openliquid/internal/LauncherRootView;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    if-eqz v0, :cond_9

    .line 117
    .line 118
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 119
    .line 120
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLauncherView()Lcom/anagh/openliquid/internal/LauncherRootView;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    const v2, 0x7f0a0089

    .line 125
    .line 126
    .line 127
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    instance-of v2, v0, Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 132
    .line 133
    if-eqz v2, :cond_9

    .line 134
    .line 135
    check-cast v0, Lcom/anagh/openliquid/internal/appslibrary/h;

    .line 136
    .line 137
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/h;->c()V

    .line 138
    .line 139
    .line 140
    :cond_9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 141
    .line 142
    if-eqz v0, :cond_c

    .line 143
    .line 144
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 145
    .line 146
    const/4 v3, 0x1

    .line 147
    if-eqz v2, :cond_a

    .line 148
    .line 149
    iget-boolean v2, v2, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 150
    .line 151
    if-eqz v2, :cond_a

    .line 152
    .line 153
    const/4 v1, 0x1

    .line 154
    :cond_a
    sget-boolean v2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 155
    .line 156
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->l:Z

    .line 157
    .line 158
    iput-boolean v2, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->m:Z

    .line 159
    .line 160
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->x:Z

    .line 161
    .line 162
    if-eqz v1, :cond_b

    .line 163
    .line 164
    goto :goto_2

    .line 165
    :cond_b
    iput-boolean v3, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->v:Z

    .line 166
    .line 167
    const-wide/16 v1, 0x64

    .line 168
    .line 169
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/appslibrary/e;->f(J)V

    .line 170
    .line 171
    .line 172
    :cond_c
    :goto_2
    return-void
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

.method public final X()V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->w:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_0

    .line 6
    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->w:Z

    .line 9
    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->J()V

    .line 11
    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->u:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->clearFocus()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->B:Landroid/view/inputmethod/InputMethodManager;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->u:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->B:Landroid/view/inputmethod/InputMethodManager;

    .line 33
    .line 34
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->u:Lcom/anagh/openliquid/internal/ExtendedEditText;

    .line 35
    .line 36
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 37
    .line 38
    .line 39
    move-result-object v1

    .line 40
    const/4 v2, 0x0

    .line 41
    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->K()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 48
    .line 49
    const/4 v1, 0x0

    .line 50
    if-eqz v0, :cond_3

    .line 51
    .line 52
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->t0:Ljava/util/ArrayList;

    .line 53
    .line 54
    if-eqz v0, :cond_2

    .line 55
    .line 56
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 57
    .line 58
    .line 59
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setOnOverPullListener(Lz3/b;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setAdapter(Lr0/D;)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 70
    .line 71
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Lr0/T;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    invoke-virtual {v0}, Lr0/T;->a()V

    .line 76
    .line 77
    .line 78
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 79
    .line 80
    if-eqz v0, :cond_5

    .line 81
    .line 82
    iget-object v0, v0, Landroidx/recyclerview/widget/RecyclerView;->t0:Ljava/util/ArrayList;

    .line 83
    .line 84
    if-eqz v0, :cond_4

    .line 85
    .line 86
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 87
    .line 88
    .line 89
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 90
    .line 91
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setOnOverPullListener(Lz3/b;)V

    .line 92
    .line 93
    .line 94
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 95
    .line 96
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;->setAdapter(Lr0/D;)V

    .line 97
    .line 98
    .line 99
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 100
    .line 101
    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getRecycledViewPool()Lr0/T;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-virtual {v0}, Lr0/T;->a()V

    .line 106
    .line 107
    .line 108
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 109
    .line 110
    if-eqz v0, :cond_6

    .line 111
    .line 112
    invoke-interface {v0}, Lh4/b;->e()Z

    .line 113
    .line 114
    .line 115
    move-result v0

    .line 116
    if-nez v0, :cond_6

    .line 117
    .line 118
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 119
    .line 120
    invoke-interface {v0}, Lh4/b;->b()V

    .line 121
    .line 122
    .line 123
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->E:Ljava/util/concurrent/atomic/AtomicReference;

    .line 124
    .line 125
    if-eqz v0, :cond_7

    .line 126
    .line 127
    invoke-interface {v0}, Lh4/b;->e()Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-nez v0, :cond_7

    .line 132
    .line 133
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->E:Ljava/util/concurrent/atomic/AtomicReference;

    .line 134
    .line 135
    invoke-interface {v0}, Lh4/b;->b()V

    .line 136
    .line 137
    .line 138
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->D:Landroid/os/Handler;

    .line 139
    .line 140
    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->r:Landroid/widget/FrameLayout;

    .line 144
    .line 145
    instance-of v2, v0, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 146
    .line 147
    if-eqz v2, :cond_8

    .line 148
    .line 149
    check-cast v0, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 150
    .line 151
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;->setSecondaryInvalidatedListener(Lw3/l;)V

    .line 152
    .line 153
    .line 154
    :cond_8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 155
    .line 156
    if-eqz v0, :cond_9

    .line 157
    .line 158
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 162
    .line 163
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r()V

    .line 164
    .line 165
    .line 166
    :cond_9
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 167
    .line 168
    if-eqz v2, :cond_a

    .line 169
    .line 170
    const/4 v4, 0x0

    .line 171
    const/4 v5, 0x0

    .line 172
    const/4 v3, 0x0

    .line 173
    const/4 v6, 0x0

    .line 174
    const/4 v7, 0x0

    .line 175
    invoke-virtual/range {v2 .. v7}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->m(Landroid/graphics/Bitmap;IIFZ)V

    .line 176
    .line 177
    .line 178
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 179
    .line 180
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->l()V

    .line 181
    .line 182
    .line 183
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 184
    .line 185
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBitmapBackground(Landroid/graphics/Bitmap;)V

    .line 186
    .line 187
    .line 188
    :cond_a
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 189
    .line 190
    if-eqz v0, :cond_b

    .line 191
    .line 192
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/e;->d()V

    .line 193
    .line 194
    .line 195
    iput-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 196
    .line 197
    :cond_b
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 198
    .line 199
    if-eqz v0, :cond_c

    .line 200
    .line 201
    invoke-virtual {v0}, Lm3/t;->c()V

    .line 202
    .line 203
    .line 204
    iput-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 205
    .line 206
    :cond_c
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 207
    .line 208
    if-eqz v0, :cond_d

    .line 209
    .line 210
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 211
    .line 212
    .line 213
    move-result-object v0

    .line 214
    if-eqz v0, :cond_d

    .line 215
    .line 216
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 217
    .line 218
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    invoke-virtual {v0, p0}, Ll3/f;->u(Ll3/e;)V

    .line 223
    .line 224
    .line 225
    :cond_d
    :goto_0
    return-void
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

.method public final Y()Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object v1, v0, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    :cond_1
    if-eqz v1, :cond_2

    .line 22
    .line 23
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    if-nez v0, :cond_2

    .line 28
    .line 29
    return-object v1

    .line 30
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    return-object v0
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
.end method

.method public final Z()Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-nez v2, :cond_1

    .line 18
    .line 19
    return-object v0

    .line 20
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    if-eqz v0, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object v0, v0, Ll3/f;->g:Landroid/graphics/Bitmap;

    .line 35
    .line 36
    return-object v0

    .line 37
    :cond_2
    return-object v1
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
.end method

.method public final a()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->a0()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->H:F

    .line 6
    .line 7
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v1, v0}, Lm3/t;->e(F)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1, v0}, Lcom/anagh/openliquid/internal/appslibrary/e;->g(F)V

    .line 19
    .line 20
    .line 21
    :cond_1
    new-instance v0, LB3/l;

    .line 22
    .line 23
    const/16 v1, 0x9

    .line 24
    .line 25
    invoke-direct {v0, v1, p0}, LB3/l;-><init>(ILjava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    invoke-virtual {p0, v0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 29
    .line 30
    .line 31
    return-void
    .line 32
    .line 33
.end method

.method public final a0()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0}, Ll3/f;->j()F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    return v0

    .line 20
    :cond_0
    const/4 v0, 0x0

    .line 21
    return v0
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

.method public final b0()V
    .locals 14

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->P()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_13

    .line 7
    .line 8
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->G:Z

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->K()V

    .line 13
    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    move-object v0, v2

    .line 26
    :goto_0
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 27
    .line 28
    if-eqz v3, :cond_2

    .line 29
    .line 30
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 31
    .line 32
    if-eqz v3, :cond_2

    .line 33
    .line 34
    if-eqz v0, :cond_2

    .line 35
    .line 36
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    if-eq v3, v0, :cond_2

    .line 41
    .line 42
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 43
    .line 44
    invoke-virtual {v3, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 45
    .line 46
    .line 47
    :cond_2
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 48
    .line 49
    if-eqz v3, :cond_15

    .line 50
    .line 51
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/appslibrary/e;->c()Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_15

    .line 56
    .line 57
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 58
    .line 59
    if-eqz v3, :cond_15

    .line 60
    .line 61
    iget-object v4, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->L:[I

    .line 62
    .line 63
    invoke-virtual {v3, v4}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 64
    .line 65
    .line 66
    const/4 v3, 0x1

    .line 67
    const/4 v4, 0x0

    .line 68
    if-eqz v0, :cond_3

    .line 69
    .line 70
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->M:[I

    .line 71
    .line 72
    invoke-virtual {v0, v5}, Lm3/e;->b([I)V

    .line 73
    .line 74
    .line 75
    goto :goto_1

    .line 76
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->M:[I

    .line 77
    .line 78
    aput v4, v0, v4

    .line 79
    .line 80
    aput v4, v0, v3

    .line 81
    .line 82
    :goto_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->L:[I

    .line 83
    .line 84
    aget v0, v0, v4

    .line 85
    .line 86
    int-to-float v0, v0

    .line 87
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->M:[I

    .line 88
    .line 89
    aget v5, v5, v4

    .line 90
    .line 91
    int-to-float v5, v5

    .line 92
    sub-float/2addr v0, v5

    .line 93
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 94
    .line 95
    invoke-virtual {v5}, Landroid/view/ViewGroup;->getChildCount()I

    .line 96
    .line 97
    .line 98
    move-result v5

    .line 99
    if-lez v5, :cond_4

    .line 100
    .line 101
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 102
    .line 103
    invoke-virtual {v5, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    goto :goto_2

    .line 108
    :cond_4
    move-object v5, v2

    .line 109
    :goto_2
    if-eqz v5, :cond_5

    .line 110
    .line 111
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 112
    .line 113
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 114
    .line 115
    .line 116
    invoke-static {v5}, Landroidx/recyclerview/widget/RecyclerView;->Q(Landroid/view/View;)I

    .line 117
    .line 118
    .line 119
    move-result v6

    .line 120
    goto :goto_3

    .line 121
    :cond_5
    const/4 v6, -0x1

    .line 122
    :goto_3
    iget-object v7, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 123
    .line 124
    if-ltz v6, :cond_6

    .line 125
    .line 126
    iget v8, v7, Lcom/anagh/openliquid/internal/appslibrary/e;->o:I

    .line 127
    .line 128
    if-ge v6, v8, :cond_7

    .line 129
    .line 130
    iget-object v7, v7, Lcom/anagh/openliquid/internal/appslibrary/e;->n:[F

    .line 131
    .line 132
    aget v6, v7, v6

    .line 133
    .line 134
    goto :goto_4

    .line 135
    :cond_6
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 136
    .line 137
    .line 138
    :cond_7
    const/high16 v6, 0x7fc00000    # Float.NaN

    .line 139
    .line 140
    :goto_4
    if-eqz v5, :cond_8

    .line 141
    .line 142
    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    if-nez v7, :cond_8

    .line 147
    .line 148
    iget-object v7, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->L:[I

    .line 149
    .line 150
    aget v7, v7, v3

    .line 151
    .line 152
    int-to-float v7, v7

    .line 153
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 154
    .line 155
    .line 156
    move-result v8

    .line 157
    int-to-float v8, v8

    .line 158
    add-float/2addr v7, v8

    .line 159
    sub-float/2addr v7, v6

    .line 160
    iget-object v8, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->M:[I

    .line 161
    .line 162
    aget v8, v8, v3

    .line 163
    .line 164
    int-to-float v8, v8

    .line 165
    sub-float/2addr v7, v8

    .line 166
    invoke-virtual {v5}, Landroid/view/View;->getTop()I

    .line 167
    .line 168
    .line 169
    move-result v5

    .line 170
    int-to-float v5, v5

    .line 171
    iget-object v8, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 172
    .line 173
    invoke-virtual {v8}, Landroid/view/View;->getTranslationY()F

    .line 174
    .line 175
    .line 176
    move-result v8

    .line 177
    add-float/2addr v8, v5

    .line 178
    sub-float/2addr v6, v8

    .line 179
    :goto_5
    move v12, v6

    .line 180
    goto :goto_6

    .line 181
    :cond_8
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 182
    .line 183
    invoke-virtual {v5}, Landroidx/recyclerview/widget/RecyclerView;->computeVerticalScrollOffset()I

    .line 184
    .line 185
    .line 186
    move-result v5

    .line 187
    int-to-float v5, v5

    .line 188
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->L:[I

    .line 189
    .line 190
    aget v6, v6, v3

    .line 191
    .line 192
    int-to-float v6, v6

    .line 193
    sub-float/2addr v6, v5

    .line 194
    iget-object v7, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->M:[I

    .line 195
    .line 196
    aget v7, v7, v3

    .line 197
    .line 198
    int-to-float v7, v7

    .line 199
    sub-float v7, v6, v7

    .line 200
    .line 201
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 202
    .line 203
    invoke-virtual {v6}, Landroid/view/View;->getTranslationY()F

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    sub-float v6, v5, v6

    .line 208
    .line 209
    goto :goto_5

    .line 210
    :goto_6
    sget-boolean v5, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 211
    .line 212
    if-eqz v5, :cond_b

    .line 213
    .line 214
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 215
    .line 216
    if-eqz v5, :cond_b

    .line 217
    .line 218
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 219
    .line 220
    .line 221
    invoke-static {}, Lw3/P;->f()Z

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    if-eqz v5, :cond_a

    .line 226
    .line 227
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 228
    .line 229
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 230
    .line 231
    invoke-virtual {v6}, Landroid/view/View;->getBottom()I

    .line 232
    .line 233
    .line 234
    move-result v6

    .line 235
    iget v8, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->I:I

    .line 236
    .line 237
    add-int/2addr v6, v8

    .line 238
    invoke-static {v5, v6}, Lcom/anagh/openliquid/internal/appslibrary/n;->N(Landroidx/recyclerview/widget/RecyclerView;I)Z

    .line 239
    .line 240
    .line 241
    move-result v5

    .line 242
    if-eqz v5, :cond_9

    .line 243
    .line 244
    iget-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 245
    .line 246
    invoke-virtual {v5}, Landroid/view/View;->getAlpha()F

    .line 247
    .line 248
    .line 249
    move-result v5

    .line 250
    goto :goto_7

    .line 251
    :cond_9
    const/4 v5, 0x0

    .line 252
    :goto_7
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 253
    .line 254
    invoke-virtual {v6, v0, v7, v5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->g0(FFF)V

    .line 255
    .line 256
    .line 257
    goto :goto_8

    .line 258
    :cond_a
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 259
    .line 260
    invoke-virtual {v0, v1, v1, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->g0(FFF)V

    .line 261
    .line 262
    .line 263
    :cond_b
    :goto_8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 264
    .line 265
    if-eqz v0, :cond_15

    .line 266
    .line 267
    iget-boolean v5, v0, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->f0:Z

    .line 268
    .line 269
    if-eqz v5, :cond_11

    .line 270
    .line 271
    iget-object v0, v0, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->b0:Landroid/graphics/Bitmap;

    .line 272
    .line 273
    if-eqz v0, :cond_11

    .line 274
    .line 275
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-nez v0, :cond_11

    .line 280
    .line 281
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 282
    .line 283
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->f0:Z

    .line 284
    .line 285
    if-nez v2, :cond_c

    .line 286
    .line 287
    goto/16 :goto_a

    .line 288
    .line 289
    :cond_c
    iget v2, v0, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->D:F

    .line 290
    .line 291
    invoke-virtual {v0, v4}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->o(Z)Z

    .line 292
    .line 293
    .line 294
    move-result v5

    .line 295
    iget v6, v0, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->e0:F

    .line 296
    .line 297
    sub-float/2addr v6, v12

    .line 298
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 299
    .line 300
    .line 301
    move-result v6

    .line 302
    const/high16 v7, 0x3e800000    # 0.25f

    .line 303
    .line 304
    cmpl-float v6, v6, v7

    .line 305
    .line 306
    if-ltz v6, :cond_d

    .line 307
    .line 308
    const/4 v6, 0x1

    .line 309
    goto :goto_9

    .line 310
    :cond_d
    const/4 v6, 0x0

    .line 311
    :goto_9
    if-eqz v6, :cond_e

    .line 312
    .line 313
    iput v12, v0, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->e0:F

    .line 314
    .line 315
    iput-boolean v3, v0, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->E:Z

    .line 316
    .line 317
    :cond_e
    if-eqz v5, :cond_10

    .line 318
    .line 319
    if-nez v6, :cond_f

    .line 320
    .line 321
    cmpg-float v3, v2, v1

    .line 322
    .line 323
    if-lez v3, :cond_f

    .line 324
    .line 325
    iget v3, v0, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->D:F

    .line 326
    .line 327
    sub-float v3, v2, v3

    .line 328
    .line 329
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 330
    .line 331
    .line 332
    move-result v3

    .line 333
    const v6, 0x3a83126f    # 0.001f

    .line 334
    .line 335
    .line 336
    cmpl-float v3, v3, v6

    .line 337
    .line 338
    if-lez v3, :cond_10

    .line 339
    .line 340
    :cond_f
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 341
    .line 342
    .line 343
    return-void

    .line 344
    :cond_10
    if-nez v5, :cond_15

    .line 345
    .line 346
    cmpl-float v1, v2, v1

    .line 347
    .line 348
    if-lez v1, :cond_15

    .line 349
    .line 350
    iput-boolean v4, v0, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->E:Z

    .line 351
    .line 352
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 353
    .line 354
    .line 355
    return-void

    .line 356
    :cond_11
    iget-object v8, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 357
    .line 358
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 359
    .line 360
    iget-object v1, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->t:Landroid/graphics/Bitmap;

    .line 361
    .line 362
    if-eqz v1, :cond_12

    .line 363
    .line 364
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 365
    .line 366
    .line 367
    move-result v1

    .line 368
    if-nez v1, :cond_12

    .line 369
    .line 370
    iget-object v2, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->t:Landroid/graphics/Bitmap;

    .line 371
    .line 372
    :cond_12
    move-object v9, v2

    .line 373
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 374
    .line 375
    iget v10, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->p:I

    .line 376
    .line 377
    iget v11, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->q:I

    .line 378
    .line 379
    const/4 v13, 0x1

    .line 380
    invoke-virtual/range {v8 .. v13}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->m(Landroid/graphics/Bitmap;IIFZ)V

    .line 381
    .line 382
    .line 383
    return-void

    .line 384
    :cond_13
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 385
    .line 386
    if-eqz v0, :cond_14

    .line 387
    .line 388
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 389
    .line 390
    if-eqz v0, :cond_14

    .line 391
    .line 392
    invoke-virtual {v0, v1, v1, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->g0(FFF)V

    .line 393
    .line 394
    .line 395
    :cond_14
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 396
    .line 397
    if-eqz v2, :cond_15

    .line 398
    .line 399
    const/4 v4, 0x0

    .line 400
    const/4 v5, 0x0

    .line 401
    const/4 v3, 0x0

    .line 402
    const/4 v6, 0x0

    .line 403
    const/4 v7, 0x0

    .line 404
    invoke-virtual/range {v2 .. v7}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->m(Landroid/graphics/Bitmap;IIFZ)V

    .line 405
    .line 406
    .line 407
    :cond_15
    :goto_a
    return-void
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
    .line 963
    .line 964
    .line 965
    .line 966
    .line 967
    .line 968
    .line 969
    .line 970
    .line 971
    .line 972
    .line 973
    .line 974
    .line 975
    .line 976
    .line 977
    .line 978
    .line 979
    .line 980
    .line 981
    .line 982
    .line 983
    .line 984
    .line 985
    .line 986
    .line 987
    .line 988
    .line 989
    .line 990
    .line 991
    .line 992
    .line 993
    .line 994
    .line 995
    .line 996
    .line 997
    .line 998
    .line 999
    .line 1000
    .line 1001
    .line 1002
    .line 1003
    .line 1004
    .line 1005
    .line 1006
    .line 1007
    .line 1008
    .line 1009
    .line 1010
    .line 1011
    .line 1012
    .line 1013
    .line 1014
    .line 1015
    .line 1016
    .line 1017
    .line 1018
    .line 1019
    .line 1020
    .line 1021
    .line 1022
    .line 1023
    .line 1024
    .line 1025
    .line 1026
    .line 1027
    .line 1028
    .line 1029
    .line 1030
    .line 1031
    .line 1032
    .line 1033
    .line 1034
    .line 1035
    .line 1036
    .line 1037
    .line 1038
    .line 1039
    .line 1040
    .line 1041
    .line 1042
    .line 1043
    .line 1044
    .line 1045
    .line 1046
    .line 1047
    .line 1048
    .line 1049
    .line 1050
    .line 1051
    .line 1052
    .line 1053
    .line 1054
    .line 1055
    .line 1056
    .line 1057
    .line 1058
    .line 1059
    .line 1060
    .line 1061
    .line 1062
    .line 1063
    .line 1064
    .line 1065
    .line 1066
    .line 1067
    .line 1068
    .line 1069
    .line 1070
    .line 1071
    .line 1072
    .line 1073
    .line 1074
    .line 1075
    .line 1076
    .line 1077
    .line 1078
    .line 1079
    .line 1080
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
.end method

.method public final c0()V
    .locals 4

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0, p0}, Ll3/f;->u(Ll3/e;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-virtual {v0, p0}, Ll3/f;->b(Ll3/e;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-static {}, Lw3/M;->K()Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 44
    .line 45
    if-eqz v1, :cond_1

    .line 46
    .line 47
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 48
    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 52
    .line 53
    .line 54
    :cond_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 55
    .line 56
    if-eqz v1, :cond_2

    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->Y()Landroid/graphics/Bitmap;

    .line 59
    .line 60
    .line 61
    move-result-object v2

    .line 62
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->setBitmapBackground(Landroid/graphics/Bitmap;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 66
    .line 67
    const/4 v2, 0x0

    .line 68
    if-nez v1, :cond_3

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 73
    .line 74
    if-eqz v0, :cond_5

    .line 75
    .line 76
    const/4 v0, 0x0

    .line 77
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 78
    .line 79
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 80
    .line 81
    .line 82
    move-result v1

    .line 83
    if-ge v0, v1, :cond_5

    .line 84
    .line 85
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 86
    .line 87
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 88
    .line 89
    .line 90
    move-result-object v1

    .line 91
    instance-of v3, v1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 92
    .line 93
    if-eqz v3, :cond_4

    .line 94
    .line 95
    check-cast v1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 96
    .line 97
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->b0()V

    .line 98
    .line 99
    .line 100
    :cond_4
    add-int/lit8 v0, v0, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 104
    .line 105
    if-eqz v0, :cond_8

    .line 106
    .line 107
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 108
    .line 109
    const/4 v3, 0x1

    .line 110
    if-eqz v1, :cond_6

    .line 111
    .line 112
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 113
    .line 114
    if-eqz v1, :cond_6

    .line 115
    .line 116
    const/4 v2, 0x1

    .line 117
    :cond_6
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 118
    .line 119
    iput-boolean v2, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->l:Z

    .line 120
    .line 121
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->m:Z

    .line 122
    .line 123
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->x:Z

    .line 124
    .line 125
    if-eqz v1, :cond_7

    .line 126
    .line 127
    goto :goto_1

    .line 128
    :cond_7
    iput-boolean v3, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->v:Z

    .line 129
    .line 130
    const-wide/16 v1, 0x64

    .line 131
    .line 132
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/appslibrary/e;->f(J)V

    .line 133
    .line 134
    .line 135
    :cond_8
    :goto_1
    return-void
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

.method public final d0(Z)V
    .locals 9

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 2
    .line 3
    if-eqz v0, :cond_12

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 6
    .line 7
    if-eqz v0, :cond_12

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->r:Landroid/widget/FrameLayout;

    .line 10
    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    goto/16 :goto_1

    .line 14
    .line 15
    :cond_0
    invoke-static {}, Lw3/P;->f()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_2

    .line 20
    .line 21
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->G:Z

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->K()V

    .line 26
    .line 27
    .line 28
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->b0()V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->P()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/e;->c()Z

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->b0()V

    .line 49
    .line 50
    .line 51
    return-void

    .line 52
    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 53
    .line 54
    const/4 v1, 0x0

    .line 55
    const/16 v2, 0x21

    .line 56
    .line 57
    const/4 v3, 0x1

    .line 58
    if-lt v0, v2, :cond_b

    .line 59
    .line 60
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 61
    .line 62
    if-nez p1, :cond_4

    .line 63
    .line 64
    goto :goto_0

    .line 65
    :cond_4
    invoke-virtual {p1}, Landroid/view/View;->getBottom()I

    .line 66
    .line 67
    .line 68
    move-result p1

    .line 69
    iget v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->I:I

    .line 70
    .line 71
    add-int/2addr p1, v0

    .line 72
    if-gtz p1, :cond_5

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    invoke-static {v0, p1}, Lcom/anagh/openliquid/internal/appslibrary/n;->N(Landroidx/recyclerview/widget/RecyclerView;I)Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    if-nez v0, :cond_7

    .line 84
    .line 85
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 86
    .line 87
    if-eqz v0, :cond_8

    .line 88
    .line 89
    invoke-static {v0, p1}, Lcom/anagh/openliquid/internal/appslibrary/n;->N(Landroidx/recyclerview/widget/RecyclerView;I)Z

    .line 90
    .line 91
    .line 92
    move-result p1

    .line 93
    if-eqz p1, :cond_8

    .line 94
    .line 95
    :cond_7
    const/4 v1, 0x1

    .line 96
    :cond_8
    :goto_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->r:Landroid/widget/FrameLayout;

    .line 97
    .line 98
    instance-of v0, p1, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 99
    .line 100
    if-eqz v0, :cond_9

    .line 101
    .line 102
    check-cast p1, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 103
    .line 104
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;->setSecondaryCaptureEnabled(Z)V

    .line 105
    .line 106
    .line 107
    :cond_9
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->G:Z

    .line 108
    .line 109
    if-eq v1, p1, :cond_a

    .line 110
    .line 111
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->G:Z

    .line 112
    .line 113
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 114
    .line 115
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 116
    .line 117
    .line 118
    return-void

    .line 119
    :cond_a
    if-eqz v1, :cond_11

    .line 120
    .line 121
    iget-object p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 122
    .line 123
    invoke-virtual {p1}, Landroid/view/View;->invalidate()V

    .line 124
    .line 125
    .line 126
    return-void

    .line 127
    :cond_b
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->P()Z

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    if-eqz v0, :cond_c

    .line 132
    .line 133
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->b0()V

    .line 134
    .line 135
    .line 136
    return-void

    .line 137
    :cond_c
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 138
    .line 139
    const/4 v2, 0x0

    .line 140
    invoke-virtual {v0, v2, v2, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->g0(FFF)V

    .line 141
    .line 142
    .line 143
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 144
    .line 145
    if-eqz v0, :cond_10

    .line 146
    .line 147
    iget-object v4, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 148
    .line 149
    invoke-virtual {v4}, Landroid/view/View;->getBottom()I

    .line 150
    .line 151
    .line 152
    move-result v4

    .line 153
    iget v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->I:I

    .line 154
    .line 155
    add-int/2addr v4, v5

    .line 156
    invoke-static {v0, v4}, Lcom/anagh/openliquid/internal/appslibrary/n;->N(Landroidx/recyclerview/widget/RecyclerView;I)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_10

    .line 161
    .line 162
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 163
    .line 164
    if-nez v0, :cond_e

    .line 165
    .line 166
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 175
    .line 176
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->a0()F

    .line 177
    .line 178
    .line 179
    move-result v4

    .line 180
    new-instance v5, Lm3/t;

    .line 181
    .line 182
    iget-object v6, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 183
    .line 184
    iget-object v7, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->r:Landroid/widget/FrameLayout;

    .line 185
    .line 186
    cmpl-float v8, v0, v2

    .line 187
    .line 188
    if-lez v8, :cond_d

    .line 189
    .line 190
    div-float v2, v4, v0

    .line 191
    .line 192
    :cond_d
    invoke-direct {v5, v6, v7, v2}, Lm3/t;-><init>(Lcom/anagh/openliquid/internal/core/LiquidGlassView;Landroid/view/View;F)V

    .line 193
    .line 194
    .line 195
    iput-object v5, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 196
    .line 197
    invoke-virtual {v5, v4}, Lm3/t;->e(F)V

    .line 198
    .line 199
    .line 200
    :cond_e
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 201
    .line 202
    if-eqz v0, :cond_f

    .line 203
    .line 204
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 205
    .line 206
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->Z()Landroid/graphics/Bitmap;

    .line 207
    .line 208
    .line 209
    move-result-object v2

    .line 210
    iget-object v4, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 211
    .line 212
    iget v5, v4, Lcom/anagh/openliquid/internal/Launcher;->screenWidth:I

    .line 213
    .line 214
    iget v4, v4, Lcom/anagh/openliquid/internal/Launcher;->screenHeight:I

    .line 215
    .line 216
    iput-object v2, v0, Lm3/t;->l:Landroid/graphics/Bitmap;

    .line 217
    .line 218
    invoke-static {v1, v5}, Ljava/lang/Math;->max(II)I

    .line 219
    .line 220
    .line 221
    move-result v2

    .line 222
    iput v2, v0, Lm3/t;->m:I

    .line 223
    .line 224
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 225
    .line 226
    .line 227
    move-result v1

    .line 228
    iput v1, v0, Lm3/t;->n:I

    .line 229
    .line 230
    :cond_f
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->G:Z

    .line 231
    .line 232
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 233
    .line 234
    invoke-virtual {v0, p1}, Lm3/t;->d(Z)V

    .line 235
    .line 236
    .line 237
    return-void

    .line 238
    :cond_10
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->G:Z

    .line 239
    .line 240
    if-eqz p1, :cond_11

    .line 241
    .line 242
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->K()V

    .line 243
    .line 244
    .line 245
    :cond_11
    return-void

    .line 246
    :cond_12
    :goto_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->b0()V

    .line 247
    .line 248
    .line 249
    return-void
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

.method public final dispatchKeyEventPreIme(Landroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x4

    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->m:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    invoke-virtual {p0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->transitionToStart()V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->dispatchKeyEventPreIme(Landroid/view/KeyEvent;)Z

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    return p1
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public getCallBack()Lcom/anagh/openliquid/internal/N1;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->O:Lcom/anagh/openliquid/internal/appslibrary/l;

    .line 2
    .line 3
    return-object v0
    .line 4
    .line 5
    .line 6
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

.method public final j()V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
    .line 4
    .line 5
    .line 6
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

.method public final onAttachedToWindow()V
    .locals 5

    .line 1
    invoke-super {p0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0, p0}, Ll3/f;->u(Ll3/e;)V

    .line 25
    .line 26
    .line 27
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 28
    .line 29
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0, p0}, Ll3/f;->b(Ll3/e;)V

    .line 34
    .line 35
    .line 36
    :cond_0
    const v0, 0x7f150006

    .line 37
    .line 38
    .line 39
    :try_start_0
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->loadLayoutDescription(I)V

    .line 40
    .line 41
    .line 42
    const v0, 0x7f0a0088

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/motion/widget/MotionLayout;->getConstraintSet(I)Landroidx/constraintlayout/widget/p;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    iget-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 50
    .line 51
    iget-object v2, v2, Lcom/anagh/openliquid/internal/Launcher;->mDeviceProfile:Lcom/anagh/openliquid/internal/b0;

    .line 52
    .line 53
    iget v3, v2, Lcom/anagh/openliquid/internal/b0;->k:I

    .line 54
    .line 55
    iget v4, v2, Lcom/anagh/openliquid/internal/b0;->L:I

    .line 56
    .line 57
    add-int/2addr v3, v4

    .line 58
    iget v4, v2, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 59
    .line 60
    sub-int/2addr v3, v4

    .line 61
    iget v2, v2, Lcom/anagh/openliquid/internal/b0;->I:I

    .line 62
    .line 63
    sub-int/2addr v3, v2

    .line 64
    iget v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->x:I

    .line 65
    .line 66
    mul-int/lit8 v2, v2, 0x2

    .line 67
    .line 68
    const/4 v4, 0x3

    .line 69
    invoke-virtual {v1, v4, v3}, Landroidx/constraintlayout/widget/p;->r(II)V

    .line 70
    .line 71
    .line 72
    const/4 v3, 0x6

    .line 73
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/widget/p;->r(II)V

    .line 74
    .line 75
    .line 76
    const/4 v3, 0x7

    .line 77
    invoke-virtual {v1, v3, v2}, Landroidx/constraintlayout/widget/p;->r(II)V

    .line 78
    .line 79
    .line 80
    invoke-virtual {p0, v0, v1}, Landroidx/constraintlayout/motion/widget/MotionLayout;->updateState(ILandroidx/constraintlayout/widget/p;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 81
    .line 82
    .line 83
    :catchall_0
    return-void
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

.method public final onDetachedFromWindow()V
    .locals 9

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->K()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->r:Landroid/widget/FrameLayout;

    .line 5
    .line 6
    instance-of v1, v0, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;

    .line 12
    .line 13
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/util/BlurSourceFrameLayout;->setSecondaryInvalidatedListener(Lw3/l;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setLiveBackdropSource(Lm3/q;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->r()V

    .line 24
    .line 25
    .line 26
    :cond_1
    iget-object v3, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->s:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 27
    .line 28
    if-eqz v3, :cond_2

    .line 29
    .line 30
    const/4 v5, 0x0

    .line 31
    const/4 v6, 0x0

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v7, 0x0

    .line 34
    const/4 v8, 0x0

    .line 35
    invoke-virtual/range {v3 .. v8}, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;->m(Landroid/graphics/Bitmap;IIFZ)V

    .line 36
    .line 37
    .line 38
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 39
    .line 40
    if-eqz v0, :cond_3

    .line 41
    .line 42
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/appslibrary/e;->d()V

    .line 43
    .line 44
    .line 45
    iput-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 46
    .line 47
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 48
    .line 49
    if-eqz v0, :cond_4

    .line 50
    .line 51
    invoke-virtual {v0}, Lm3/t;->c()V

    .line 52
    .line 53
    .line 54
    iput-object v2, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->J:Lm3/t;

    .line 55
    .line 56
    :cond_4
    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    .line 57
    .line 58
    .line 59
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 60
    .line 61
    if-eqz v0, :cond_5

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_5

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0, p0}, Ll3/f;->u(Ll3/e;)V

    .line 74
    .line 75
    .line 76
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 77
    .line 78
    if-eqz v0, :cond_6

    .line 79
    .line 80
    invoke-interface {v0}, Lh4/b;->e()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_6

    .line 85
    .line 86
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 87
    .line 88
    invoke-interface {v0}, Lh4/b;->b()V

    .line 89
    .line 90
    .line 91
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->E:Ljava/util/concurrent/atomic/AtomicReference;

    .line 92
    .line 93
    if-eqz v0, :cond_7

    .line 94
    .line 95
    invoke-interface {v0}, Lh4/b;->e()Z

    .line 96
    .line 97
    .line 98
    move-result v0

    .line 99
    if-nez v0, :cond_7

    .line 100
    .line 101
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->E:Ljava/util/concurrent/atomic/AtomicReference;

    .line 102
    .line 103
    invoke-interface {v0}, Lh4/b;->b()V

    .line 104
    .line 105
    .line 106
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->D:Landroid/os/Handler;

    .line 107
    .line 108
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    return-void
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

.method public final onLayout(ZIIII)V
    .locals 1

    .line 1
    invoke-super/range {p0 .. p5}, Landroidx/constraintlayout/motion/widget/MotionLayout;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move-object p1, p0

    .line 5
    iget-object p2, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 6
    .line 7
    const/4 p3, 0x0

    .line 8
    if-eqz p2, :cond_4

    .line 9
    .line 10
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 11
    .line 12
    .line 13
    move-result p2

    .line 14
    if-lez p2, :cond_4

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->L()V

    .line 17
    .line 18
    .line 19
    iget p2, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->N:I

    .line 20
    .line 21
    iget-object p4, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 22
    .line 23
    invoke-virtual {p4}, Landroid/view/View;->getWidth()I

    .line 24
    .line 25
    .line 26
    move-result p4

    .line 27
    const/4 p5, 0x1

    .line 28
    if-eq p2, p4, :cond_2

    .line 29
    .line 30
    iget-object p2, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 31
    .line 32
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 33
    .line 34
    .line 35
    move-result p2

    .line 36
    iput p2, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->N:I

    .line 37
    .line 38
    iget-object p2, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 39
    .line 40
    if-eqz p2, :cond_4

    .line 41
    .line 42
    iget-object p4, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 43
    .line 44
    if-eqz p4, :cond_0

    .line 45
    .line 46
    iget-boolean p4, p4, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 47
    .line 48
    if-eqz p4, :cond_0

    .line 49
    .line 50
    const/4 p4, 0x1

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    const/4 p4, 0x0

    .line 53
    :goto_0
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 54
    .line 55
    iput-boolean p4, p2, Lcom/anagh/openliquid/internal/appslibrary/e;->l:Z

    .line 56
    .line 57
    iput-boolean v0, p2, Lcom/anagh/openliquid/internal/appslibrary/e;->m:Z

    .line 58
    .line 59
    iget-boolean p4, p2, Lcom/anagh/openliquid/internal/appslibrary/e;->x:Z

    .line 60
    .line 61
    if-eqz p4, :cond_1

    .line 62
    .line 63
    goto :goto_2

    .line 64
    :cond_1
    iput-boolean p5, p2, Lcom/anagh/openliquid/internal/appslibrary/e;->v:Z

    .line 65
    .line 66
    const-wide/16 p4, 0x64

    .line 67
    .line 68
    invoke-virtual {p2, p4, p5}, Lcom/anagh/openliquid/internal/appslibrary/e;->f(J)V

    .line 69
    .line 70
    .line 71
    goto :goto_2

    .line 72
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    if-eqz p2, :cond_4

    .line 77
    .line 78
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 79
    .line 80
    .line 81
    move-result p2

    .line 82
    const p4, 0x3c23d70a    # 0.01f

    .line 83
    .line 84
    .line 85
    cmpl-float p2, p2, p4

    .line 86
    .line 87
    if-lez p2, :cond_4

    .line 88
    .line 89
    iget-object p2, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 90
    .line 91
    if-eqz p2, :cond_4

    .line 92
    .line 93
    iget-object p4, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 94
    .line 95
    if-eqz p4, :cond_3

    .line 96
    .line 97
    iget-boolean p4, p4, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 98
    .line 99
    if-eqz p4, :cond_3

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_3
    const/4 p5, 0x0

    .line 103
    :goto_1
    sget-boolean p4, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 104
    .line 105
    invoke-virtual {p2, p5, p4}, Lcom/anagh/openliquid/internal/appslibrary/e;->b(ZZ)V

    .line 106
    .line 107
    .line 108
    :cond_4
    :goto_2
    sget-boolean p2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 109
    .line 110
    if-eqz p2, :cond_5

    .line 111
    .line 112
    iget-object p2, p1, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 113
    .line 114
    if-eqz p2, :cond_5

    .line 115
    .line 116
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, p3}, Lcom/anagh/openliquid/internal/appslibrary/n;->d0(Z)V

    .line 120
    .line 121
    .line 122
    return-void

    .line 123
    :cond_5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/appslibrary/n;->b0()V

    .line 124
    .line 125
    .line 126
    return-void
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

.method public final q()V
    .locals 0

    .line 1
    return-void
.end method

.method public final r(Landroid/view/View;)V
    .locals 1

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->k:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->startAppShortcutOrInfoActivity(Landroid/view/View;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    .line 5
    .line 6
    return-void

    .line 7
    :catchall_0
    move-exception p1

    .line 8
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    return-void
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
.end method

.method public setApps(Ljava/util/ArrayList;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Lcom/anagh/openliquid/internal/c;",
            ">;)V"
        }
    .end annotation

    .line 1
    if-eqz p1, :cond_2

    .line 2
    .line 3
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->w:Z

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->q:Ljava/util/ArrayList;

    .line 9
    .line 10
    monitor-enter v0

    .line 11
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->q:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    .line 14
    .line 15
    .line 16
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->q:Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 19
    .line 20
    .line 21
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 22
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    invoke-interface {v0}, Lh4/b;->e()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 31
    .line 32
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->F:Ljava/util/concurrent/atomic/AtomicReference;

    .line 33
    .line 34
    invoke-interface {v0}, Lh4/b;->b()V

    .line 35
    .line 36
    .line 37
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 40
    .line 41
    .line 42
    new-instance p1, LB3/m;

    .line 43
    .line 44
    const/4 v1, 0x2

    .line 45
    invoke-direct {p1, v1, p0, v0}, LB3/m;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    new-instance v0, Lo4/a;

    .line 49
    .line 50
    invoke-direct {v0, p1}, Lo4/a;-><init>(Ljava/util/concurrent/Callable;)V

    .line 51
    .line 52
    .line 53
    sget-object p1, Lt4/f;->b:Lf4/e;

    .line 54
    .line 55
    invoke-virtual {v0, p1}, Le5/b;->T(Lf4/e;)Lo4/c;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-static {}, Lg4/b;->a()Lg4/e;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    new-instance v1, LI0/j;

    .line 64
    .line 65
    const/16 v2, 0x1c

    .line 66
    .line 67
    invoke-direct {v1, v2, p0}, LI0/j;-><init>(ILjava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    :try_start_1
    new-instance v2, Lo4/b;

    .line 71
    .line 72
    const/4 v3, 0x0

    .line 73
    invoke-direct {v2, v1, v0, v3}, Lo4/b;-><init>(Ljava/lang/Object;Lg4/e;I)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p1, v2}, Le5/b;->R(Lf4/b;)V
    :try_end_1
    .catch Ljava/lang/NullPointerException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    .line 78
    .line 79
    return-void

    .line 80
    :catchall_0
    move-exception p1

    .line 81
    const-string v0, "subscribeActual failed"

    .line 82
    .line 83
    invoke-static {p1, v0, p1}, Lcom/google/android/gms/internal/ads/Up;->h(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/NullPointerException;

    .line 84
    .line 85
    .line 86
    move-result-object p1

    .line 87
    throw p1

    .line 88
    :catch_0
    move-exception p1

    .line 89
    throw p1

    .line 90
    :catchall_1
    move-exception p1

    .line 91
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 92
    throw p1

    .line 93
    :cond_2
    :goto_0
    return-void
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

.method public setDarkMode(Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->t:Lcom/anagh/openliquid/internal/appslibrary/SearchBoxBackground;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ln3/a;->setDarkModeTransparentBackground(Z)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 12
    .line 13
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-ge v0, v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->l:Lcom/anagh/openliquid/internal/util/recyclerviewbouncy/BouncyRecyclerView;

    .line 20
    .line 21
    invoke-virtual {v1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    instance-of v2, v1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 26
    .line 27
    if-eqz v2, :cond_0

    .line 28
    .line 29
    check-cast v1, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/appslibrary/AppsLibraryItemFull;->k0()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 35
    .line 36
    .line 37
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/appslibrary/n;->K:Lcom/anagh/openliquid/internal/appslibrary/e;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 45
    .line 46
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->l:Z

    .line 47
    .line 48
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->m:Z

    .line 49
    .line 50
    iget-boolean p1, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->x:Z

    .line 51
    .line 52
    if-eqz p1, :cond_2

    .line 53
    .line 54
    goto :goto_1

    .line 55
    :cond_2
    const/4 p1, 0x1

    .line 56
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/appslibrary/e;->v:Z

    .line 57
    .line 58
    const-wide/16 v1, 0x64

    .line 59
    .line 60
    invoke-virtual {v0, v1, v2}, Lcom/anagh/openliquid/internal/appslibrary/e;->f(J)V

    .line 61
    .line 62
    .line 63
    :cond_3
    :goto_1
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

.method public setUseTransparency(Z)V
    .locals 0

    return-void
.end method
