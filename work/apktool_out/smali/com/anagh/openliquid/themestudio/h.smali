.class public final synthetic Lcom/anagh/openliquid/themestudio/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic k:I

.field public final synthetic l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;


# direct methods
.method public synthetic constructor <init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/anagh/openliquid/themestudio/h;->k:I

    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/h;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v3, 0x0

    .line 4
    const/4 v4, 0x0

    .line 5
    const/4 v5, 0x1

    .line 6
    const/4 v6, 0x2

    .line 7
    iget v7, v0, Lcom/anagh/openliquid/themestudio/h;->k:I

    .line 8
    .line 9
    packed-switch v7, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    iget-object v9, v0, Lcom/anagh/openliquid/themestudio/h;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 13
    .line 14
    iget-boolean v7, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->O:Z

    .line 15
    .line 16
    if-eqz v7, :cond_0

    .line 17
    .line 18
    goto/16 :goto_7

    .line 19
    .line 20
    :cond_0
    iput-boolean v5, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->O:Z

    .line 21
    .line 22
    iput-boolean v4, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->P:Z

    .line 23
    .line 24
    iget-object v7, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->r0:Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 25
    .line 26
    invoke-virtual {v7, v4}, Landroid/view/View;->setEnabled(Z)V

    .line 27
    .line 28
    .line 29
    iget-object v7, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->s0:Landroid/widget/TextView;

    .line 30
    .line 31
    const v8, 0x7f120212

    .line 32
    .line 33
    .line 34
    invoke-virtual {v7, v8}, Landroid/widget/TextView;->setText(I)V

    .line 35
    .line 36
    .line 37
    iget-object v7, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->S:Lcom/google/android/gms/internal/ads/ad;

    .line 38
    .line 39
    invoke-virtual {v9, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    .line 45
    .line 46
    invoke-virtual {v9}, Landroid/app/Activity;->isFinishing()Z

    .line 47
    .line 48
    .line 49
    move-result v10

    .line 50
    if-nez v10, :cond_7

    .line 51
    .line 52
    invoke-virtual {v9}, Landroid/app/Activity;->isDestroyed()Z

    .line 53
    .line 54
    .line 55
    move-result v10

    .line 56
    if-eqz v10, :cond_1

    .line 57
    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :cond_1
    iget-object v10, v7, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 61
    .line 62
    check-cast v10, Landroid/widget/FrameLayout;

    .line 63
    .line 64
    const/16 v11, 0x8

    .line 65
    .line 66
    if-eqz v10, :cond_2

    .line 67
    .line 68
    goto/16 :goto_0

    .line 69
    .line 70
    :cond_2
    const v10, 0x1020002

    .line 71
    .line 72
    .line 73
    invoke-virtual {v9, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 74
    .line 75
    .line 76
    move-result-object v10

    .line 77
    check-cast v10, Landroid/view/ViewGroup;

    .line 78
    .line 79
    if-nez v10, :cond_3

    .line 80
    .line 81
    goto/16 :goto_0

    .line 82
    .line 83
    :cond_3
    invoke-virtual {v10}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 84
    .line 85
    .line 86
    move-result-object v12

    .line 87
    invoke-virtual {v12}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 88
    .line 89
    .line 90
    move-result-object v13

    .line 91
    new-instance v14, Landroid/widget/FrameLayout;

    .line 92
    .line 93
    invoke-direct {v14, v12}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 94
    .line 95
    .line 96
    const v15, 0x7f06031c

    .line 97
    .line 98
    .line 99
    invoke-static {v12, v15}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 100
    .line 101
    .line 102
    move-result v15

    .line 103
    invoke-virtual {v14, v15}, Landroid/view/View;->setBackgroundColor(I)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v14, v5}, Landroid/view/View;->setClickable(Z)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v14, v5}, Landroid/view/View;->setFocusable(Z)V

    .line 110
    .line 111
    .line 112
    const v15, 0x7f07014b

    .line 113
    .line 114
    .line 115
    invoke-virtual {v13, v15}, Landroid/content/res/Resources;->getDimension(I)F

    .line 116
    .line 117
    .line 118
    move-result v15

    .line 119
    invoke-virtual {v14, v15}, Landroid/view/View;->setElevation(F)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {v14, v11}, Landroid/view/View;->setVisibility(I)V

    .line 123
    .line 124
    .line 125
    new-instance v15, Landroid/widget/LinearLayout;

    .line 126
    .line 127
    invoke-direct {v15, v12}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v15, v5}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 131
    .line 132
    .line 133
    const/16 v5, 0x11

    .line 134
    .line 135
    invoke-virtual {v15, v5}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 136
    .line 137
    .line 138
    const v1, 0x7f070384

    .line 139
    .line 140
    .line 141
    invoke-virtual {v13, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 142
    .line 143
    .line 144
    move-result v1

    .line 145
    new-instance v2, Landroidx/appcompat/widget/AppCompatImageView;

    .line 146
    .line 147
    invoke-direct {v2, v12, v3}, Landroidx/appcompat/widget/AppCompatImageView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 148
    .line 149
    .line 150
    const v3, 0x7f0800f2

    .line 151
    .line 152
    .line 153
    invoke-virtual {v2, v3}, Landroidx/appcompat/widget/AppCompatImageView;->setImageResource(I)V

    .line 154
    .line 155
    .line 156
    sget-object v3, Landroid/widget/ImageView$ScaleType;->FIT_CENTER:Landroid/widget/ImageView$ScaleType;

    .line 157
    .line 158
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setScaleType(Landroid/widget/ImageView$ScaleType;)V

    .line 159
    .line 160
    .line 161
    invoke-virtual {v2, v6}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 162
    .line 163
    .line 164
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    .line 165
    .line 166
    invoke-direct {v3, v1, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 167
    .line 168
    .line 169
    invoke-virtual {v15, v2, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 170
    .line 171
    .line 172
    new-instance v1, Landroid/widget/TextView;

    .line 173
    .line 174
    invoke-direct {v1, v12}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 175
    .line 176
    .line 177
    const v3, 0x106000b

    .line 178
    .line 179
    .line 180
    invoke-static {v12, v3}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 185
    .line 186
    .line 187
    const v3, 0x7f07014a

    .line 188
    .line 189
    .line 190
    invoke-virtual {v13, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 191
    .line 192
    .line 193
    move-result v3

    .line 194
    invoke-virtual {v1, v4, v3}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 195
    .line 196
    .line 197
    invoke-virtual {v1, v5}, Landroid/widget/TextView;->setGravity(I)V

    .line 198
    .line 199
    .line 200
    invoke-virtual {v1, v11}, Landroid/view/View;->setVisibility(I)V

    .line 201
    .line 202
    .line 203
    new-instance v3, Landroid/widget/LinearLayout$LayoutParams;

    .line 204
    .line 205
    const/4 v6, -0x2

    .line 206
    invoke-direct {v3, v6, v6}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 207
    .line 208
    .line 209
    const v11, 0x7f070149

    .line 210
    .line 211
    .line 212
    invoke-virtual {v13, v11}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 213
    .line 214
    .line 215
    move-result v11

    .line 216
    iput v11, v3, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 217
    .line 218
    invoke-virtual {v15, v1, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 219
    .line 220
    .line 221
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 222
    .line 223
    invoke-direct {v3, v6, v6, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 224
    .line 225
    .line 226
    invoke-virtual {v14, v15, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 227
    .line 228
    .line 229
    new-instance v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 230
    .line 231
    const/4 v5, -0x1

    .line 232
    invoke-direct {v3, v5, v5}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 233
    .line 234
    .line 235
    invoke-virtual {v10, v14, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 236
    .line 237
    .line 238
    const v3, 0x7f010027

    .line 239
    .line 240
    .line 241
    invoke-static {v12, v3}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 242
    .line 243
    .line 244
    move-result-object v3

    .line 245
    iput-object v3, v7, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 246
    .line 247
    iput-object v2, v7, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 248
    .line 249
    iput-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 250
    .line 251
    iput-object v14, v7, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 252
    .line 253
    :goto_0
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 254
    .line 255
    check-cast v1, Landroid/widget/FrameLayout;

    .line 256
    .line 257
    if-eqz v1, :cond_7

    .line 258
    .line 259
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 260
    .line 261
    check-cast v1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 262
    .line 263
    if-nez v1, :cond_4

    .line 264
    .line 265
    goto :goto_2

    .line 266
    :cond_4
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 267
    .line 268
    check-cast v1, Landroid/widget/TextView;

    .line 269
    .line 270
    if-eqz v1, :cond_6

    .line 271
    .line 272
    invoke-static {v8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 273
    .line 274
    .line 275
    move-result v1

    .line 276
    if-nez v1, :cond_5

    .line 277
    .line 278
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 279
    .line 280
    check-cast v1, Landroid/widget/TextView;

    .line 281
    .line 282
    invoke-virtual {v1, v8}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 283
    .line 284
    .line 285
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 286
    .line 287
    check-cast v1, Landroid/widget/TextView;

    .line 288
    .line 289
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 290
    .line 291
    .line 292
    goto :goto_1

    .line 293
    :cond_5
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->n:Ljava/lang/Object;

    .line 294
    .line 295
    check-cast v1, Landroid/widget/TextView;

    .line 296
    .line 297
    const/16 v2, 0x8

    .line 298
    .line 299
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 300
    .line 301
    .line 302
    :cond_6
    :goto_1
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 303
    .line 304
    check-cast v1, Landroid/widget/FrameLayout;

    .line 305
    .line 306
    invoke-virtual {v1}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 307
    .line 308
    .line 309
    move-result-object v1

    .line 310
    invoke-virtual {v1}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 311
    .line 312
    .line 313
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 314
    .line 315
    check-cast v1, Landroid/widget/FrameLayout;

    .line 316
    .line 317
    invoke-virtual {v1, v4}, Landroid/view/View;->setVisibility(I)V

    .line 318
    .line 319
    .line 320
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->l:Ljava/lang/Object;

    .line 321
    .line 322
    check-cast v1, Landroid/widget/FrameLayout;

    .line 323
    .line 324
    const/high16 v2, 0x3f800000    # 1.0f

    .line 325
    .line 326
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 327
    .line 328
    .line 329
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 330
    .line 331
    check-cast v1, Landroid/view/animation/Animation;

    .line 332
    .line 333
    if-eqz v1, :cond_7

    .line 334
    .line 335
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 336
    .line 337
    check-cast v1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 338
    .line 339
    invoke-virtual {v1}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 340
    .line 341
    .line 342
    move-result-object v1

    .line 343
    if-nez v1, :cond_7

    .line 344
    .line 345
    iget-object v1, v7, Lcom/google/android/gms/internal/ads/ad;->m:Ljava/lang/Object;

    .line 346
    .line 347
    check-cast v1, Landroidx/appcompat/widget/AppCompatImageView;

    .line 348
    .line 349
    iget-object v2, v7, Lcom/google/android/gms/internal/ads/ad;->o:Ljava/lang/Object;

    .line 350
    .line 351
    check-cast v2, Landroid/view/animation/Animation;

    .line 352
    .line 353
    invoke-virtual {v1, v2}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 354
    .line 355
    .line 356
    :cond_7
    :goto_2
    iget-object v1, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 357
    .line 358
    iget-object v2, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L:LP3/n;

    .line 359
    .line 360
    iget v3, v1, LP3/n;->A:I

    .line 361
    .line 362
    iget v5, v2, LP3/n;->A:I

    .line 363
    .line 364
    if-ne v3, v5, :cond_9

    .line 365
    .line 366
    iget v1, v1, LP3/n;->p:I

    .line 367
    .line 368
    iget v2, v2, LP3/n;->p:I

    .line 369
    .line 370
    if-eq v1, v2, :cond_8

    .line 371
    .line 372
    goto :goto_3

    .line 373
    :cond_8
    const/4 v12, 0x0

    .line 374
    goto :goto_4

    .line 375
    :cond_9
    :goto_3
    const/4 v12, 0x1

    .line 376
    :goto_4
    if-nez v12, :cond_b

    .line 377
    .line 378
    iget-boolean v1, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Q:Z

    .line 379
    .line 380
    if-nez v1, :cond_b

    .line 381
    .line 382
    iget-boolean v1, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->N:Z

    .line 383
    .line 384
    if-eqz v1, :cond_a

    .line 385
    .line 386
    goto :goto_5

    .line 387
    :cond_a
    :try_start_0
    iget-object v1, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->U:Landroid/content/BroadcastReceiver;

    .line 388
    .line 389
    new-instance v2, Landroid/content/IntentFilter;

    .line 390
    .line 391
    const-string v3, "com.anagh.openliquid.ACTION_THEME_STUDIO_APPLY_DONE"

    .line 392
    .line 393
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 394
    .line 395
    .line 396
    const/4 v3, 0x0

    .line 397
    const/4 v5, 0x4

    .line 398
    invoke-static {v9, v1, v2, v3, v5}, Landroid/support/v4/media/session/i;->D(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 399
    .line 400
    .line 401
    const/4 v1, 0x1

    .line 402
    iput-boolean v1, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->Q:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 403
    .line 404
    goto :goto_5

    .line 405
    :catchall_0
    nop

    .line 406
    :cond_b
    :goto_5
    iget-object v1, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 407
    .line 408
    invoke-virtual {v1}, LP3/n;->c()LP3/n;

    .line 409
    .line 410
    .line 411
    move-result-object v10

    .line 412
    iget v1, v10, LP3/n;->l:I

    .line 413
    .line 414
    iget-object v2, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L:LP3/n;

    .line 415
    .line 416
    iget v2, v2, LP3/n;->l:I

    .line 417
    .line 418
    if-eq v1, v2, :cond_c

    .line 419
    .line 420
    const/4 v13, 0x1

    .line 421
    goto :goto_6

    .line 422
    :cond_c
    const/4 v13, 0x0

    .line 423
    :goto_6
    invoke-virtual {v9}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 424
    .line 425
    .line 426
    move-result-object v11

    .line 427
    iget-object v1, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 428
    .line 429
    invoke-virtual {v1}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->getRealWidthPx()I

    .line 430
    .line 431
    .line 432
    move-result v1

    .line 433
    const/16 v2, 0x2d0

    .line 434
    .line 435
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 436
    .line 437
    .line 438
    move-result v14

    .line 439
    iget-object v1, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->m0:Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;

    .line 440
    .line 441
    invoke-virtual {v1}, Lcom/anagh/openliquid/themestudio/ui/FlexiblePhoneMockupView;->getRealHeightPx()I

    .line 442
    .line 443
    .line 444
    move-result v1

    .line 445
    const/16 v2, 0x500

    .line 446
    .line 447
    invoke-static {v2, v1}, Ljava/lang/Math;->max(II)I

    .line 448
    .line 449
    .line 450
    move-result v15

    .line 451
    iget-object v1, v9, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->G:Ljava/util/concurrent/ExecutorService;

    .line 452
    .line 453
    new-instance v8, Lcom/anagh/openliquid/themestudio/p;

    .line 454
    .line 455
    invoke-direct/range {v8 .. v15}, Lcom/anagh/openliquid/themestudio/p;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;LP3/n;Landroid/content/Context;ZZII)V

    .line 456
    .line 457
    .line 458
    invoke-interface {v1, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 459
    .line 460
    .line 461
    :goto_7
    return-void

    .line 462
    :pswitch_0
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/h;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 463
    .line 464
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->K:LP3/n;

    .line 465
    .line 466
    iget-object v2, v2, LP3/n;->b:Ljava/lang/String;

    .line 467
    .line 468
    new-instance v3, Landroid/content/Intent;

    .line 469
    .line 470
    const-class v4, Lcom/anagh/openliquid/themestudio/PopularThemesActivity;

    .line 471
    .line 472
    invoke-direct {v3, v1, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 473
    .line 474
    .line 475
    if-eqz v2, :cond_d

    .line 476
    .line 477
    const-string v4, "extra_active_theme_id"

    .line 478
    .line 479
    invoke-virtual {v3, v4, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 480
    .line 481
    .line 482
    :cond_d
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->E0:Landroidx/activity/result/c;

    .line 483
    .line 484
    invoke-virtual {v2, v3}, Landroidx/activity/result/c;->Y(Landroid/content/Intent;)V

    .line 485
    .line 486
    .line 487
    const v2, 0x7f01002d

    .line 488
    .line 489
    .line 490
    const v3, 0x7f01002e

    .line 491
    .line 492
    .line 493
    invoke-virtual {v1, v2, v3}, Landroid/app/Activity;->overridePendingTransition(II)V

    .line 494
    .line 495
    .line 496
    return-void

    .line 497
    :pswitch_1
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/h;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 498
    .line 499
    iget-object v2, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->y0:Landroidx/appcompat/app/h;

    .line 500
    .line 501
    invoke-static {v2}, Lcom/bumptech/glide/d;->N(Landroid/app/Dialog;)V

    .line 502
    .line 503
    .line 504
    const v2, 0x7f12021a

    .line 505
    .line 506
    .line 507
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 508
    .line 509
    .line 510
    move-result-object v2

    .line 511
    const v5, 0x7f12024b

    .line 512
    .line 513
    .line 514
    invoke-virtual {v1, v5}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 515
    .line 516
    .line 517
    move-result-object v5

    .line 518
    const v7, 0x7f120247

    .line 519
    .line 520
    .line 521
    invoke-virtual {v1, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 522
    .line 523
    .line 524
    move-result-object v7

    .line 525
    const v8, 0x7f12023e

    .line 526
    .line 527
    .line 528
    invoke-virtual {v1, v8}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 529
    .line 530
    .line 531
    move-result-object v8

    .line 532
    const/4 v9, 0x4

    .line 533
    new-array v9, v9, [Ljava/lang/CharSequence;

    .line 534
    .line 535
    aput-object v2, v9, v4

    .line 536
    .line 537
    const/4 v2, 0x1

    .line 538
    aput-object v5, v9, v2

    .line 539
    .line 540
    aput-object v7, v9, v6

    .line 541
    .line 542
    const/4 v2, 0x3

    .line 543
    aput-object v8, v9, v2

    .line 544
    .line 545
    new-instance v2, Lcom/anagh/openliquid/themestudio/i;

    .line 546
    .line 547
    invoke-direct {v2, v1, v6}, Lcom/anagh/openliquid/themestudio/i;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;I)V

    .line 548
    .line 549
    .line 550
    invoke-static {v1}, Lcom/bumptech/glide/d;->E(Landroid/content/Context;)Z

    .line 551
    .line 552
    .line 553
    move-result v4

    .line 554
    if-nez v4, :cond_e

    .line 555
    .line 556
    const v3, 0x7f12024d

    .line 557
    .line 558
    .line 559
    const/4 v5, -0x1

    .line 560
    invoke-static {v1, v3, v9, v5, v2}, Lcom/bumptech/glide/d;->d(Landroid/content/Context;I[Ljava/lang/CharSequence;ILI3/r;)Landroidx/appcompat/app/h;

    .line 561
    .line 562
    .line 563
    move-result-object v3

    .line 564
    :cond_e
    iput-object v3, v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->y0:Landroidx/appcompat/app/h;

    .line 565
    .line 566
    return-void

    .line 567
    :pswitch_2
    sget v1, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->L0:I

    .line 568
    .line 569
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/h;->l:Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;

    .line 570
    .line 571
    invoke-virtual {v1}, Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;->I()V

    .line 572
    .line 573
    .line 574
    return-void

    .line 575
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
