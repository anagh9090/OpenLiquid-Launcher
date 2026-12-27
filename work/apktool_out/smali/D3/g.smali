.class public final synthetic LD3/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(IILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, LD3/g;->k:I

    iput-object p3, p0, LD3/g;->m:Ljava/lang/Object;

    iput p1, p0, LD3/g;->l:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 22

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    iget v4, v0, LD3/g;->l:I

    .line 7
    .line 8
    iget-object v5, v0, LD3/g;->m:Ljava/lang/Object;

    .line 9
    .line 10
    iget v6, v0, LD3/g;->k:I

    .line 11
    .line 12
    packed-switch v6, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    check-cast v5, Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 16
    .line 17
    if-ltz v4, :cond_5

    .line 18
    .line 19
    iget-object v3, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->c0:Ljava/util/ArrayList;

    .line 20
    .line 21
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v6

    .line 25
    if-lt v4, v6, :cond_0

    .line 26
    .line 27
    goto/16 :goto_1

    .line 28
    .line 29
    :cond_0
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    check-cast v3, LS3/g;

    .line 34
    .line 35
    iget-boolean v6, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0:Z

    .line 36
    .line 37
    if-eqz v6, :cond_1

    .line 38
    .line 39
    invoke-virtual {v5, v2}, Lcom/anagh/openliquid/activity/WallpaperActivity;->R(Z)V

    .line 40
    .line 41
    .line 42
    :cond_1
    iget-object v6, v3, LS3/g;->a:Ljava/lang/String;

    .line 43
    .line 44
    iget-object v7, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 45
    .line 46
    invoke-virtual {v7}, LS3/j;->o()Ljava/lang/String;

    .line 47
    .line 48
    .line 49
    move-result-object v7

    .line 50
    invoke-virtual {v6, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 51
    .line 52
    .line 53
    move-result v6

    .line 54
    if-eqz v6, :cond_2

    .line 55
    .line 56
    iget-object v6, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 57
    .line 58
    invoke-virtual {v6}, LS3/j;->n()Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v6

    .line 62
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 63
    .line 64
    .line 65
    move-result v6

    .line 66
    if-eqz v6, :cond_2

    .line 67
    .line 68
    iget-object v1, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 69
    .line 70
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->s0(I)V

    .line 71
    .line 72
    .line 73
    goto :goto_1

    .line 74
    :cond_2
    iget-object v6, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 75
    .line 76
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 77
    .line 78
    .line 79
    move-result v6

    .line 80
    iget-object v7, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 81
    .line 82
    invoke-virtual {v7, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 83
    .line 84
    .line 85
    iget-object v7, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 86
    .line 87
    iget-object v3, v3, LS3/g;->a:Ljava/lang/String;

    .line 88
    .line 89
    invoke-virtual {v7, v5, v3}, LS3/j;->A(Landroid/content/Context;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 90
    .line 91
    .line 92
    move-result-object v3

    .line 93
    invoke-virtual {v5}, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0()V

    .line 94
    .line 95
    .line 96
    iget-object v7, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->Z:Landroid/widget/HorizontalScrollView;

    .line 97
    .line 98
    if-eqz v7, :cond_4

    .line 99
    .line 100
    if-ltz v4, :cond_4

    .line 101
    .line 102
    iget-object v7, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->d0:Ljava/util/ArrayList;

    .line 103
    .line 104
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    if-lt v4, v8, :cond_3

    .line 109
    .line 110
    goto :goto_0

    .line 111
    :cond_3
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v4

    .line 115
    check-cast v4, Landroid/view/View;

    .line 116
    .line 117
    invoke-virtual {v4}, Landroid/view/View;->getLeft()I

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    iget-object v8, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->Z:Landroid/widget/HorizontalScrollView;

    .line 122
    .line 123
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 124
    .line 125
    .line 126
    move-result v8

    .line 127
    invoke-virtual {v4}, Landroid/view/View;->getWidth()I

    .line 128
    .line 129
    .line 130
    move-result v4

    .line 131
    sub-int/2addr v8, v4

    .line 132
    div-int/2addr v8, v1

    .line 133
    sub-int/2addr v7, v8

    .line 134
    invoke-static {v2, v7}, Ljava/lang/Math;->max(II)I

    .line 135
    .line 136
    .line 137
    move-result v1

    .line 138
    iget-object v4, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->Z:Landroid/widget/HorizontalScrollView;

    .line 139
    .line 140
    invoke-virtual {v4, v1, v2}, Landroid/widget/HorizontalScrollView;->smoothScrollTo(II)V

    .line 141
    .line 142
    .line 143
    :cond_4
    :goto_0
    iget-object v1, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 144
    .line 145
    invoke-virtual {v1, v3}, LE3/t;->t(Ljava/util/ArrayList;)V

    .line 146
    .line 147
    .line 148
    iget-object v1, v5, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 149
    .line 150
    invoke-virtual {v1, v2}, Landroidx/recyclerview/widget/RecyclerView;->p0(I)V

    .line 151
    .line 152
    .line 153
    invoke-virtual {v5, v2}, Lcom/anagh/openliquid/activity/WallpaperActivity;->e0(Z)V

    .line 154
    .line 155
    .line 156
    invoke-virtual {v5}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 157
    .line 158
    .line 159
    invoke-virtual {v5, v6, v2}, Lcom/anagh/openliquid/activity/WallpaperActivity;->U(IZ)V

    .line 160
    .line 161
    .line 162
    goto :goto_1

    .line 163
    :cond_5
    sget v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->E0:I

    .line 164
    .line 165
    :goto_1
    return-void

    .line 166
    :pswitch_0
    sget v6, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->t1:I

    .line 167
    .line 168
    check-cast v5, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;

    .line 169
    .line 170
    invoke-virtual {v5}, LD3/d;->q0()Z

    .line 171
    .line 172
    .line 173
    move-result v6

    .line 174
    if-eqz v6, :cond_6

    .line 175
    .line 176
    iget-object v1, v5, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->r1:Landroid/view/View$OnClickListener;

    .line 177
    .line 178
    if-eqz v1, :cond_d

    .line 179
    .line 180
    invoke-interface {v1, v5}, Landroid/view/View$OnClickListener;->onClick(Landroid/view/View;)V

    .line 181
    .line 182
    .line 183
    goto/16 :goto_5

    .line 184
    .line 185
    :cond_6
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 186
    .line 187
    .line 188
    move-result-object v6

    .line 189
    invoke-static {v6}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 190
    .line 191
    .line 192
    move-result-object v6

    .line 193
    if-eqz v6, :cond_7

    .line 194
    .line 195
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 196
    .line 197
    .line 198
    move-result v6

    .line 199
    if-eqz v6, :cond_7

    .line 200
    .line 201
    goto/16 :goto_5

    .line 202
    .line 203
    :cond_7
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->getWidgetId()I

    .line 204
    .line 205
    .line 206
    move-result v6

    .line 207
    iget-object v7, v5, Lcom/anagh/openliquid/internal/leftpage/widgets/WorldClockWidget_4x2;->q1:[Ljava/lang/String;

    .line 208
    .line 209
    aget-object v7, v7, v4

    .line 210
    .line 211
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 212
    .line 213
    .line 214
    move-result-object v8

    .line 215
    new-instance v9, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;

    .line 216
    .line 217
    invoke-direct {v9, v5, v6, v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/p0;-><init>(Landroid/view/KeyEvent$Callback;II)V

    .line 218
    .line 219
    .line 220
    move-object v4, v8

    .line 221
    :goto_2
    instance-of v5, v4, Landroid/content/ContextWrapper;

    .line 222
    .line 223
    const/4 v6, 0x0

    .line 224
    if-eqz v5, :cond_9

    .line 225
    .line 226
    move-object v5, v4

    .line 227
    check-cast v5, Landroid/content/ContextWrapper;

    .line 228
    .line 229
    instance-of v10, v4, Landroid/app/Activity;

    .line 230
    .line 231
    if-eqz v10, :cond_8

    .line 232
    .line 233
    check-cast v4, Landroid/app/Activity;

    .line 234
    .line 235
    goto :goto_3

    .line 236
    :cond_8
    invoke-virtual {v5}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 237
    .line 238
    .line 239
    move-result-object v4

    .line 240
    goto :goto_2

    .line 241
    :cond_9
    move-object v4, v6

    .line 242
    :goto_3
    if-eqz v4, :cond_d

    .line 243
    .line 244
    invoke-virtual {v4}, Landroid/app/Activity;->isFinishing()Z

    .line 245
    .line 246
    .line 247
    move-result v5

    .line 248
    if-nez v5, :cond_d

    .line 249
    .line 250
    invoke-virtual {v4}, Landroid/app/Activity;->isDestroyed()Z

    .line 251
    .line 252
    .line 253
    move-result v5

    .line 254
    if-eqz v5, :cond_a

    .line 255
    .line 256
    goto/16 :goto_5

    .line 257
    .line 258
    :cond_a
    sget-object v5, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k:Ljava/lang/ref/WeakReference;

    .line 259
    .line 260
    if-eqz v5, :cond_b

    .line 261
    .line 262
    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 263
    .line 264
    .line 265
    move-result-object v5

    .line 266
    check-cast v5, Landroid/app/Dialog;

    .line 267
    .line 268
    goto :goto_4

    .line 269
    :cond_b
    move-object v5, v6

    .line 270
    :goto_4
    if-eqz v5, :cond_c

    .line 271
    .line 272
    invoke-virtual {v5}, Landroid/app/Dialog;->isShowing()Z

    .line 273
    .line 274
    .line 275
    move-result v10

    .line 276
    if-eqz v10, :cond_c

    .line 277
    .line 278
    :try_start_0
    invoke-virtual {v5}, Landroid/app/Dialog;->dismiss()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 279
    .line 280
    .line 281
    :catchall_0
    :cond_c
    sput-object v6, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k:Ljava/lang/ref/WeakReference;

    .line 282
    .line 283
    invoke-static {v8}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 284
    .line 285
    .line 286
    move-result v5

    .line 287
    invoke-static {v8}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 288
    .line 289
    .line 290
    move-result-object v10

    .line 291
    const v11, 0x7f0d006b

    .line 292
    .line 293
    .line 294
    invoke-virtual {v10, v11, v6, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 295
    .line 296
    .line 297
    move-result-object v10

    .line 298
    const v11, 0x7f0a0180

    .line 299
    .line 300
    .line 301
    invoke-virtual {v10, v11}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 302
    .line 303
    .line 304
    move-result-object v11

    .line 305
    check-cast v11, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 306
    .line 307
    const v12, 0x7f0a0187

    .line 308
    .line 309
    .line 310
    invoke-virtual {v10, v12}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 311
    .line 312
    .line 313
    move-result-object v12

    .line 314
    check-cast v12, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 315
    .line 316
    const v13, 0x7f0a0521

    .line 317
    .line 318
    .line 319
    invoke-virtual {v10, v13}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 320
    .line 321
    .line 322
    move-result-object v13

    .line 323
    check-cast v13, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 324
    .line 325
    const v14, 0x7f0a0522

    .line 326
    .line 327
    .line 328
    invoke-virtual {v10, v14}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 329
    .line 330
    .line 331
    move-result-object v14

    .line 332
    check-cast v14, Landroidx/appcompat/widget/AppCompatEditText;

    .line 333
    .line 334
    const v15, 0x7f0a0520

    .line 335
    .line 336
    .line 337
    invoke-virtual {v10, v15}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 338
    .line 339
    .line 340
    move-result-object v15

    .line 341
    check-cast v15, Landroidx/recyclerview/widget/RecyclerView;

    .line 342
    .line 343
    const v2, 0x7f0a00c0

    .line 344
    .line 345
    .line 346
    invoke-virtual {v10, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 347
    .line 348
    .line 349
    move-result-object v2

    .line 350
    check-cast v2, Lcom/anagh/openliquid/internal/editscreen/SmoothButton;

    .line 351
    .line 352
    invoke-static {v11, v5}, Lcom/bumptech/glide/d;->a0(Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;Z)V

    .line 353
    .line 354
    .line 355
    invoke-static {v12, v5}, Lcom/bumptech/glide/d;->f0(Landroid/widget/TextView;Z)V

    .line 356
    .line 357
    .line 358
    invoke-static {v13, v14, v5}, Lcom/bumptech/glide/d;->b0(Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;Landroidx/appcompat/widget/AppCompatEditText;Z)V

    .line 359
    .line 360
    .line 361
    invoke-static {v2, v5}, Lcom/bumptech/glide/d;->X(Lcom/anagh/openliquid/internal/editscreen/SmoothButton;Z)V

    .line 362
    .line 363
    .line 364
    new-instance v11, Landroid/app/Dialog;

    .line 365
    .line 366
    invoke-direct {v11, v4}, Landroid/app/Dialog;-><init>(Landroid/content/Context;)V

    .line 367
    .line 368
    .line 369
    invoke-virtual {v11, v3}, Landroid/app/Dialog;->requestWindowFeature(I)Z

    .line 370
    .line 371
    .line 372
    invoke-virtual {v11, v10}, Landroid/app/Dialog;->setContentView(Landroid/view/View;)V

    .line 373
    .line 374
    .line 375
    invoke-virtual {v11, v3}, Landroid/app/Dialog;->setCancelable(Z)V

    .line 376
    .line 377
    .line 378
    invoke-virtual {v11, v3}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 379
    .line 380
    .line 381
    new-instance v4, Ljava/util/ArrayList;

    .line 382
    .line 383
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 384
    .line 385
    .line 386
    new-instance v10, Lcom/anagh/openliquid/internal/leftpage/widgets/l0;

    .line 387
    .line 388
    new-instance v12, Lcom/anagh/openliquid/internal/appslibrary/m;

    .line 389
    .line 390
    invoke-direct {v12, v11, v9}, Lcom/anagh/openliquid/internal/appslibrary/m;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 391
    .line 392
    .line 393
    invoke-direct {v10, v8, v7, v5, v12}, Lcom/anagh/openliquid/internal/leftpage/widgets/l0;-><init>(Landroid/content/Context;Ljava/lang/String;ZLcom/anagh/openliquid/internal/appslibrary/m;)V

    .line 394
    .line 395
    .line 396
    new-instance v5, Landroidx/recyclerview/widget/LinearLayoutManager;

    .line 397
    .line 398
    invoke-direct {v5, v3}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(I)V

    .line 399
    .line 400
    .line 401
    invoke-virtual {v15, v5}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 402
    .line 403
    .line 404
    invoke-virtual {v15, v6}, Landroidx/recyclerview/widget/RecyclerView;->setItemAnimator(Lr0/I;)V

    .line 405
    .line 406
    .line 407
    invoke-virtual {v15, v10}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 408
    .line 409
    .line 410
    new-instance v3, Ljava/lang/StringBuilder;

    .line 411
    .line 412
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 413
    .line 414
    .line 415
    const v5, 0x7f1202d9

    .line 416
    .line 417
    .line 418
    invoke-virtual {v8, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 419
    .line 420
    .line 421
    move-result-object v5

    .line 422
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    const-string v5, " ("

    .line 426
    .line 427
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 428
    .line 429
    .line 430
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 431
    .line 432
    .line 433
    move-result-object v5

    .line 434
    invoke-virtual {v5}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v5

    .line 438
    invoke-static {v8, v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/m0;->b(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    .line 439
    .line 440
    .line 441
    move-result-object v5

    .line 442
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 443
    .line 444
    .line 445
    const-string v5, ")"

    .line 446
    .line 447
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 448
    .line 449
    .line 450
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 451
    .line 452
    .line 453
    move-result-object v3

    .line 454
    new-instance v5, LD3/q;

    .line 455
    .line 456
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 457
    .line 458
    .line 459
    move-result-object v6

    .line 460
    invoke-virtual {v6}, Ljava/util/TimeZone;->getRawOffset()I

    .line 461
    .line 462
    .line 463
    move-result v6

    .line 464
    const-string v7, "LOC"

    .line 465
    .line 466
    const-string v9, "LOCAL"

    .line 467
    .line 468
    invoke-direct {v5, v7, v3, v9, v6}, LD3/q;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 469
    .line 470
    .line 471
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 472
    .line 473
    .line 474
    iget-object v3, v10, Lcom/anagh/openliquid/internal/leftpage/widgets/l0;->r:Ljava/util/ArrayList;

    .line 475
    .line 476
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 477
    .line 478
    .line 479
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 480
    .line 481
    .line 482
    invoke-virtual {v10}, Lr0/D;->f()V

    .line 483
    .line 484
    .line 485
    new-instance v3, Landroid/os/Handler;

    .line 486
    .line 487
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 488
    .line 489
    .line 490
    move-result-object v6

    .line 491
    invoke-direct {v3, v6}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 492
    .line 493
    .line 494
    sget-object v6, Lcom/anagh/openliquid/internal/f3;->o:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 495
    .line 496
    new-instance v15, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;

    .line 497
    .line 498
    move-object/from16 v16, v3

    .line 499
    .line 500
    move-object/from16 v18, v4

    .line 501
    .line 502
    move-object/from16 v19, v5

    .line 503
    .line 504
    move-object/from16 v21, v10

    .line 505
    .line 506
    move-object/from16 v17, v11

    .line 507
    .line 508
    move-object/from16 v20, v14

    .line 509
    .line 510
    invoke-direct/range {v15 .. v21}, Lcom/anagh/openliquid/internal/leftpage/widgets/i0;-><init>(Landroid/os/Handler;Landroid/app/Dialog;Ljava/util/ArrayList;LD3/q;Landroidx/appcompat/widget/AppCompatEditText;Lcom/anagh/openliquid/internal/leftpage/widgets/l0;)V

    .line 511
    .line 512
    .line 513
    move-object/from16 v3, v17

    .line 514
    .line 515
    move-object/from16 v5, v21

    .line 516
    .line 517
    invoke-virtual {v6, v15}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 518
    .line 519
    .line 520
    new-instance v6, Lcom/anagh/openliquid/internal/leftpage/widgets/j0;

    .line 521
    .line 522
    invoke-direct {v6, v5, v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/j0;-><init>(Lcom/anagh/openliquid/internal/leftpage/widgets/l0;Ljava/util/ArrayList;)V

    .line 523
    .line 524
    .line 525
    invoke-virtual {v14, v6}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 526
    .line 527
    .line 528
    new-instance v4, Lcom/anagh/openliquid/internal/leftpage/widgets/w;

    .line 529
    .line 530
    invoke-direct {v4, v14, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/w;-><init>(Landroidx/appcompat/widget/AppCompatEditText;I)V

    .line 531
    .line 532
    .line 533
    invoke-virtual {v3, v4}, Landroid/app/Dialog;->setOnDismissListener(Landroid/content/DialogInterface$OnDismissListener;)V

    .line 534
    .line 535
    .line 536
    new-instance v4, Lcom/anagh/openliquid/internal/leftpage/widgets/x;

    .line 537
    .line 538
    invoke-direct {v4, v3, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/x;-><init>(Landroid/app/Dialog;I)V

    .line 539
    .line 540
    .line 541
    invoke-virtual {v2, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 542
    .line 543
    .line 544
    const/4 v1, 0x0

    .line 545
    invoke-static {v3, v8, v1}, Lcom/bumptech/glide/d;->b(Landroid/app/Dialog;Landroid/content/Context;Z)V

    .line 546
    .line 547
    .line 548
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 549
    .line 550
    invoke-direct {v1, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 551
    .line 552
    .line 553
    sput-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/r;->k:Ljava/lang/ref/WeakReference;

    .line 554
    .line 555
    invoke-virtual {v3}, Landroid/app/Dialog;->show()V

    .line 556
    .line 557
    .line 558
    :cond_d
    :goto_5
    return-void

    .line 559
    :pswitch_1
    sget-object v1, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;->r1:[I

    .line 560
    .line 561
    check-cast v5, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;

    .line 562
    .line 563
    invoke-virtual {v5}, LD3/d;->q0()Z

    .line 564
    .line 565
    .line 566
    move-result v1

    .line 567
    if-eqz v1, :cond_e

    .line 568
    .line 569
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;->J0()V

    .line 570
    .line 571
    .line 572
    goto :goto_7

    .line 573
    :cond_e
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 574
    .line 575
    .line 576
    move-result-object v1

    .line 577
    invoke-static {v1}, Lw3/j0;->l(Landroid/content/Context;)Lcom/anagh/openliquid/internal/Launcher;

    .line 578
    .line 579
    .line 580
    move-result-object v1

    .line 581
    if-eqz v1, :cond_f

    .line 582
    .line 583
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 584
    .line 585
    .line 586
    move-result v1

    .line 587
    if-eqz v1, :cond_f

    .line 588
    .line 589
    goto :goto_7

    .line 590
    :cond_f
    iget-object v1, v5, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/V;

    .line 591
    .line 592
    if-eqz v1, :cond_12

    .line 593
    .line 594
    const-string v2, "checklist"

    .line 595
    .line 596
    iget-object v1, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/V;->a:Ljava/lang/String;

    .line 597
    .line 598
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 599
    .line 600
    .line 601
    move-result v1

    .line 602
    if-eqz v1, :cond_12

    .line 603
    .line 604
    if-ltz v4, :cond_12

    .line 605
    .line 606
    iget-object v1, v5, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/V;

    .line 607
    .line 608
    iget-object v1, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/V;->d:Ljava/util/ArrayList;

    .line 609
    .line 610
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 611
    .line 612
    .line 613
    move-result v1

    .line 614
    if-lt v4, v1, :cond_10

    .line 615
    .line 616
    goto :goto_6

    .line 617
    :cond_10
    iget-object v1, v5, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/V;

    .line 618
    .line 619
    iget-object v1, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/V;->d:Ljava/util/ArrayList;

    .line 620
    .line 621
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 622
    .line 623
    .line 624
    move-result-object v1

    .line 625
    check-cast v1, Lcom/anagh/openliquid/internal/leftpage/widgets/U;

    .line 626
    .line 627
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/U;->b:Z

    .line 628
    .line 629
    xor-int/2addr v2, v3

    .line 630
    iput-boolean v2, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/U;->b:Z

    .line 631
    .line 632
    invoke-virtual {v5}, LD3/d;->getWidgetId()I

    .line 633
    .line 634
    .line 635
    move-result v1

    .line 636
    if-lez v1, :cond_11

    .line 637
    .line 638
    invoke-virtual {v5}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 639
    .line 640
    .line 641
    move-result-object v2

    .line 642
    iget-object v3, v5, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/V;

    .line 643
    .line 644
    invoke-static {v2, v1, v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/W;->d(Landroid/content/Context;ILcom/anagh/openliquid/internal/leftpage/widgets/V;)V

    .line 645
    .line 646
    .line 647
    :cond_11
    iget-object v1, v5, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;->o1:Lcom/anagh/openliquid/internal/leftpage/widgets/V;

    .line 648
    .line 649
    invoke-virtual {v5, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;->I0(Lcom/anagh/openliquid/internal/leftpage/widgets/V;)V

    .line 650
    .line 651
    .line 652
    goto :goto_7

    .line 653
    :cond_12
    :goto_6
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/NotesWidget;->J0()V

    .line 654
    .line 655
    .line 656
    :goto_7
    return-void

    .line 657
    :pswitch_2
    sget-object v1, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->e1:LR3/c;

    .line 658
    .line 659
    check-cast v5, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;

    .line 660
    .line 661
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 662
    .line 663
    .line 664
    if-ltz v4, :cond_17

    .line 665
    .line 666
    const/4 v1, 0x4

    .line 667
    if-lt v4, v1, :cond_13

    .line 668
    .line 669
    goto :goto_9

    .line 670
    :cond_13
    iget v2, v5, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->b1:I

    .line 671
    .line 672
    if-eq v2, v4, :cond_14

    .line 673
    .line 674
    const/4 v2, 0x1

    .line 675
    goto :goto_8

    .line 676
    :cond_14
    const/4 v2, 0x0

    .line 677
    :goto_8
    iput v4, v5, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->b1:I

    .line 678
    .line 679
    if-eqz v2, :cond_15

    .line 680
    .line 681
    invoke-virtual {v5, v1}, Landroid/view/View;->performHapticFeedback(I)Z

    .line 682
    .line 683
    .line 684
    :cond_15
    iget-object v1, v5, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->c1:LX/e;

    .line 685
    .line 686
    if-nez v1, :cond_16

    .line 687
    .line 688
    new-instance v1, LX/e;

    .line 689
    .line 690
    sget-object v2, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->e1:LR3/c;

    .line 691
    .line 692
    invoke-direct {v1, v5, v2}, LX/e;-><init>(Ljava/lang/Object;Lcom/bumptech/glide/e;)V

    .line 693
    .line 694
    .line 695
    iput-object v1, v5, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->c1:LX/e;

    .line 696
    .line 697
    new-instance v1, LX/f;

    .line 698
    .line 699
    invoke-direct {v1}, LX/f;-><init>()V

    .line 700
    .line 701
    .line 702
    const v2, 0x44bb8000    # 1500.0f

    .line 703
    .line 704
    .line 705
    invoke-virtual {v1, v2}, LX/f;->b(F)V

    .line 706
    .line 707
    .line 708
    const v2, 0x3f4ccccd    # 0.8f

    .line 709
    .line 710
    .line 711
    invoke-virtual {v1, v2}, LX/f;->a(F)V

    .line 712
    .line 713
    .line 714
    iget-object v2, v5, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->c1:LX/e;

    .line 715
    .line 716
    iput-object v1, v2, LX/e;->j:LX/f;

    .line 717
    .line 718
    const v1, 0x3ba3d70a    # 0.005f

    .line 719
    .line 720
    .line 721
    iput v1, v2, LX/e;->g:F

    .line 722
    .line 723
    :cond_16
    iget-object v1, v5, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->c1:LX/e;

    .line 724
    .line 725
    int-to-float v2, v4

    .line 726
    invoke-virtual {v1, v2}, LX/e;->a(F)V

    .line 727
    .line 728
    .line 729
    iget-object v1, v5, Lcom/anagh/openliquid/themestudio/ui/LiquidTabPillBar;->d1:LR3/d;

    .line 730
    .line 731
    if-eqz v1, :cond_17

    .line 732
    .line 733
    check-cast v1, Lcom/anagh/openliquid/themestudio/i;

    .line 734
    .line 735
    sget v2, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L0:I

    .line 736
    .line 737
    iget-object v1, v1, Lcom/anagh/openliquid/themestudio/i;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 738
    .line 739
    invoke-virtual {v1, v4}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->M(I)V

    .line 740
    .line 741
    .line 742
    :cond_17
    :goto_9
    return-void

    .line 743
    :pswitch_3
    check-cast v5, LQ3/n;

    .line 744
    .line 745
    iget-object v1, v5, LQ3/n;->b:LP3/n;

    .line 746
    .line 747
    iget v2, v1, LP3/n;->f:I

    .line 748
    .line 749
    if-eq v2, v4, :cond_18

    .line 750
    .line 751
    const/4 v2, 0x1

    .line 752
    goto :goto_a

    .line 753
    :cond_18
    const/4 v2, 0x0

    .line 754
    :goto_a
    const/4 v6, 0x3

    .line 755
    if-ne v4, v6, :cond_19

    .line 756
    .line 757
    iget v7, v1, LP3/n;->u:I

    .line 758
    .line 759
    if-eqz v7, :cond_19

    .line 760
    .line 761
    goto :goto_b

    .line 762
    :cond_19
    const/4 v3, 0x0

    .line 763
    :goto_b
    if-nez v2, :cond_1a

    .line 764
    .line 765
    if-eqz v3, :cond_1c

    .line 766
    .line 767
    :cond_1a
    iput v4, v1, LP3/n;->f:I

    .line 768
    .line 769
    if-ne v4, v6, :cond_1b

    .line 770
    .line 771
    const/4 v2, 0x0

    .line 772
    iput v2, v1, LP3/n;->u:I

    .line 773
    .line 774
    :cond_1b
    invoke-virtual {v1}, LP3/n;->d()V

    .line 775
    .line 776
    .line 777
    const/4 v2, 0x6

    .line 778
    invoke-virtual {v1, v2}, LP3/n;->f(I)V

    .line 779
    .line 780
    .line 781
    :cond_1c
    invoke-virtual {v5, v1}, LQ3/n;->b(LP3/n;)V

    .line 782
    .line 783
    .line 784
    return-void

    .line 785
    :pswitch_4
    check-cast v5, LD3/s;

    .line 786
    .line 787
    iput v4, v5, LD3/s;->C:I

    .line 788
    .line 789
    const/4 v1, 0x0

    .line 790
    :goto_c
    iget-object v4, v5, LD3/s;->E:[I

    .line 791
    .line 792
    array-length v4, v4

    .line 793
    if-ge v1, v4, :cond_21

    .line 794
    .line 795
    iget-object v4, v5, LD3/s;->D:Ljava/util/ArrayList;

    .line 796
    .line 797
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 798
    .line 799
    .line 800
    move-result v6

    .line 801
    if-ge v1, v6, :cond_20

    .line 802
    .line 803
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 804
    .line 805
    .line 806
    move-result-object v4

    .line 807
    check-cast v4, Landroid/view/View;

    .line 808
    .line 809
    iget-object v6, v5, LD3/s;->E:[I

    .line 810
    .line 811
    aget v6, v6, v1

    .line 812
    .line 813
    iget v7, v5, LD3/s;->C:I

    .line 814
    .line 815
    if-ne v6, v7, :cond_1d

    .line 816
    .line 817
    const/4 v6, 0x1

    .line 818
    goto :goto_d

    .line 819
    :cond_1d
    const/4 v6, 0x0

    .line 820
    :goto_d
    invoke-virtual {v4}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 821
    .line 822
    .line 823
    move-result-object v4

    .line 824
    const/high16 v7, 0x3f800000    # 1.0f

    .line 825
    .line 826
    const v8, 0x3f99999a    # 1.2f

    .line 827
    .line 828
    .line 829
    if-eqz v6, :cond_1e

    .line 830
    .line 831
    const v9, 0x3f99999a    # 1.2f

    .line 832
    .line 833
    .line 834
    goto :goto_e

    .line 835
    :cond_1e
    const/high16 v9, 0x3f800000    # 1.0f

    .line 836
    .line 837
    :goto_e
    invoke-virtual {v4, v9}, Landroid/view/ViewPropertyAnimator;->scaleX(F)Landroid/view/ViewPropertyAnimator;

    .line 838
    .line 839
    .line 840
    move-result-object v4

    .line 841
    if-eqz v6, :cond_1f

    .line 842
    .line 843
    const v7, 0x3f99999a    # 1.2f

    .line 844
    .line 845
    .line 846
    :cond_1f
    invoke-virtual {v4, v7}, Landroid/view/ViewPropertyAnimator;->scaleY(F)Landroid/view/ViewPropertyAnimator;

    .line 847
    .line 848
    .line 849
    move-result-object v4

    .line 850
    const-wide/16 v6, 0xb4

    .line 851
    .line 852
    invoke-virtual {v4, v6, v7}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 853
    .line 854
    .line 855
    move-result-object v4

    .line 856
    invoke-virtual {v4}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 857
    .line 858
    .line 859
    :cond_20
    add-int/2addr v1, v3

    .line 860
    goto :goto_c

    .line 861
    :cond_21
    iget-object v1, v5, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 862
    .line 863
    if-eqz v1, :cond_22

    .line 864
    .line 865
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 866
    .line 867
    .line 868
    move-result-object v1

    .line 869
    if-eqz v1, :cond_22

    .line 870
    .line 871
    iget-object v1, v5, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 872
    .line 873
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 874
    .line 875
    .line 876
    move-result-object v1

    .line 877
    iget v2, v5, LD3/s;->C:I

    .line 878
    .line 879
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->setCustomColor(I)V

    .line 880
    .line 881
    .line 882
    :cond_22
    iget-object v1, v5, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 883
    .line 884
    if-eqz v1, :cond_23

    .line 885
    .line 886
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 887
    .line 888
    .line 889
    move-result-object v1

    .line 890
    if-eqz v1, :cond_23

    .line 891
    .line 892
    iget-object v1, v5, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 893
    .line 894
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 895
    .line 896
    .line 897
    move-result-object v1

    .line 898
    iget v2, v5, LD3/s;->C:I

    .line 899
    .line 900
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->setCustomColor(I)V

    .line 901
    .line 902
    .line 903
    :cond_23
    invoke-virtual {v5}, LD3/s;->p()V

    .line 904
    .line 905
    .line 906
    return-void

    .line 907
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
