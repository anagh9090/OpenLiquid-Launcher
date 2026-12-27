.class public final LQ3/k;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final l:[I

.field public static final m:[I

.field public static final n:[I

.field public static final o:[I


# instance fields
.field public final a:LP3/n;

.field public final b:Landroid/widget/LinearLayout;

.field public final c:Ljava/util/ArrayList;

.field public final d:[Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

.field public final e:[Landroid/widget/ImageView;

.field public final f:[Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

.field public final g:[Landroid/widget/ImageView;

.field public final h:LR3/f;

.field public final i:LR3/f;

.field public j:Landroid/widget/HorizontalScrollView;

.field public k:LQ3/j;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x6

    .line 3
    filled-new-array {v0, v1}, [I

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, LQ3/k;->l:[I

    .line 8
    .line 9
    const v0, 0x7f120234

    .line 10
    .line 11
    .line 12
    const v1, 0x7f120235

    .line 13
    .line 14
    .line 15
    filled-new-array {v0, v1}, [I

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    sput-object v0, LQ3/k;->m:[I

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    const/4 v1, 0x2

    .line 23
    const/4 v2, 0x0

    .line 24
    filled-new-array {v2, v0, v1}, [I

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    sput-object v0, LQ3/k;->n:[I

    .line 29
    .line 30
    const v0, 0x7f120226

    .line 31
    .line 32
    .line 33
    const v1, 0x7f120224

    .line 34
    .line 35
    .line 36
    const v2, 0x7f120223

    .line 37
    .line 38
    .line 39
    filled-new-array {v2, v0, v1}, [I

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    sput-object v0, LQ3/k;->o:[I

    .line 44
    .line 45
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

.method public constructor <init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;LP3/n;Lm3/e;)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v6, p2

    .line 6
    .line 7
    move-object/from16 v2, p3

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v3, Ljava/util/ArrayList;

    .line 13
    .line 14
    const/16 v4, 0xa

    .line 15
    .line 16
    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 17
    .line 18
    .line 19
    iput-object v3, v0, LQ3/k;->c:Ljava/util/ArrayList;

    .line 20
    .line 21
    const/4 v4, 0x2

    .line 22
    new-array v5, v4, [Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 23
    .line 24
    iput-object v5, v0, LQ3/k;->d:[Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 25
    .line 26
    new-array v5, v4, [Landroid/widget/ImageView;

    .line 27
    .line 28
    iput-object v5, v0, LQ3/k;->e:[Landroid/widget/ImageView;

    .line 29
    .line 30
    const/4 v5, 0x3

    .line 31
    new-array v7, v5, [Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 32
    .line 33
    iput-object v7, v0, LQ3/k;->f:[Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 34
    .line 35
    new-array v7, v5, [Landroid/widget/ImageView;

    .line 36
    .line 37
    iput-object v7, v0, LQ3/k;->g:[Landroid/widget/ImageView;

    .line 38
    .line 39
    iput-object v6, v0, LQ3/k;->a:LP3/n;

    .line 40
    .line 41
    invoke-static {v1}, Lcom/bumptech/glide/e;->B(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)Landroid/widget/LinearLayout;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    iput-object v7, v0, LQ3/k;->b:Landroid/widget/LinearLayout;

    .line 46
    .line 47
    const/4 v7, 0x0

    .line 48
    invoke-static {v1, v2, v3, v7}, Lcom/bumptech/glide/e;->m(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;Lm3/e;Ljava/util/ArrayList;Z)Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-static {v1}, Lcom/bumptech/glide/e;->n(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)Landroid/widget/LinearLayout;

    .line 53
    .line 54
    .line 55
    move-result-object v8

    .line 56
    const v9, 0x7f080136

    .line 57
    .line 58
    .line 59
    const v10, 0x7f120236

    .line 60
    .line 61
    .line 62
    invoke-static {v1, v9, v10}, Lcom/bumptech/glide/e;->o(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;II)Landroid/widget/LinearLayout;

    .line 63
    .line 64
    .line 65
    move-result-object v9

    .line 66
    invoke-virtual {v8, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 67
    .line 68
    .line 69
    new-instance v9, Landroid/widget/LinearLayout;

    .line 70
    .line 71
    invoke-direct {v9, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {v9, v7}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 75
    .line 76
    .line 77
    new-instance v10, Landroid/widget/LinearLayout$LayoutParams;

    .line 78
    .line 79
    const/4 v11, -0x1

    .line 80
    const/4 v12, -0x2

    .line 81
    invoke-direct {v10, v11, v12}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 82
    .line 83
    .line 84
    const/high16 v13, 0x41200000    # 10.0f

    .line 85
    .line 86
    invoke-static {v1, v13}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 87
    .line 88
    .line 89
    move-result v14

    .line 90
    iput v14, v10, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 91
    .line 92
    invoke-virtual {v9, v10}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 93
    .line 94
    .line 95
    const/high16 v10, 0x41000000    # 8.0f

    .line 96
    .line 97
    invoke-static {v1, v10}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 98
    .line 99
    .line 100
    move-result v10

    .line 101
    const/high16 v14, 0x42080000    # 34.0f

    .line 102
    .line 103
    invoke-static {v1, v14}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 104
    .line 105
    .line 106
    move-result v14

    .line 107
    const/4 v15, 0x0

    .line 108
    :goto_0
    const/4 v5, 0x1

    .line 109
    const v13, 0x7f070360

    .line 110
    .line 111
    .line 112
    const/4 v11, 0x0

    .line 113
    if-ge v15, v4, :cond_1

    .line 114
    .line 115
    sget-object v16, LQ3/k;->l:[I

    .line 116
    .line 117
    aget v4, v16, v15

    .line 118
    .line 119
    new-instance v12, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 120
    .line 121
    invoke-direct {v12, v1, v11}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v12, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 125
    .line 126
    .line 127
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 128
    .line 129
    .line 130
    move-result-object v11

    .line 131
    invoke-virtual {v11, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 132
    .line 133
    .line 134
    move-result v11

    .line 135
    invoke-virtual {v12, v11}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setCornerRadiusPx(F)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v12, v5}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setTactilePressEnabled(Z)V

    .line 139
    .line 140
    .line 141
    invoke-virtual {v12, v5}, Landroid/view/View;->setClickable(Z)V

    .line 142
    .line 143
    .line 144
    new-instance v11, Landroid/widget/LinearLayout$LayoutParams;

    .line 145
    .line 146
    const/high16 v13, 0x3f800000    # 1.0f

    .line 147
    .line 148
    invoke-direct {v11, v7, v14, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(IIF)V

    .line 149
    .line 150
    .line 151
    if-nez v15, :cond_0

    .line 152
    .line 153
    iput v10, v11, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 154
    .line 155
    :cond_0
    invoke-virtual {v12, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 156
    .line 157
    .line 158
    new-instance v11, LQ3/i;

    .line 159
    .line 160
    const/4 v13, 0x0

    .line 161
    invoke-direct {v11, v0, v4, v13}, LQ3/i;-><init>(LQ3/k;II)V

    .line 162
    .line 163
    .line 164
    invoke-virtual {v12, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 165
    .line 166
    .line 167
    new-instance v4, Landroid/widget/LinearLayout;

    .line 168
    .line 169
    invoke-direct {v4, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v4, v7}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 173
    .line 174
    .line 175
    const/16 v11, 0x11

    .line 176
    .line 177
    invoke-virtual {v4, v11}, Landroid/widget/LinearLayout;->setGravity(I)V

    .line 178
    .line 179
    .line 180
    new-instance v11, Landroid/widget/FrameLayout$LayoutParams;

    .line 181
    .line 182
    const/4 v13, -0x1

    .line 183
    invoke-direct {v11, v13, v13}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {v4, v11}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 187
    .line 188
    .line 189
    new-instance v11, Landroid/widget/TextView;

    .line 190
    .line 191
    invoke-direct {v11, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 192
    .line 193
    .line 194
    sget-object v13, LQ3/k;->m:[I

    .line 195
    .line 196
    aget v13, v13, v15

    .line 197
    .line 198
    invoke-virtual {v11, v13}, Landroid/widget/TextView;->setText(I)V

    .line 199
    .line 200
    .line 201
    const v13, 0x7f0602fb

    .line 202
    .line 203
    .line 204
    invoke-static {v1, v13}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 205
    .line 206
    .line 207
    move-result v13

    .line 208
    invoke-virtual {v11, v13}, Landroid/widget/TextView;->setTextColor(I)V

    .line 209
    .line 210
    .line 211
    const/high16 v13, 0x41480000    # 12.5f

    .line 212
    .line 213
    const/4 v7, 0x2

    .line 214
    invoke-virtual {v11, v7, v13}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 215
    .line 216
    .line 217
    sget-object v7, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 218
    .line 219
    invoke-static {v7, v5}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 220
    .line 221
    .line 222
    move-result-object v7

    .line 223
    invoke-virtual {v11, v7}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 224
    .line 225
    .line 226
    const/4 v7, 0x0

    .line 227
    invoke-virtual {v11, v7}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 228
    .line 229
    .line 230
    invoke-virtual {v4, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 231
    .line 232
    .line 233
    new-instance v7, Landroid/widget/ImageView;

    .line 234
    .line 235
    invoke-direct {v7, v1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    .line 236
    .line 237
    .line 238
    const v11, 0x7f08015e

    .line 239
    .line 240
    .line 241
    invoke-virtual {v7, v11}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 242
    .line 243
    .line 244
    const/high16 v11, 0x40000000    # 2.0f

    .line 245
    .line 246
    invoke-static {v1, v11}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 247
    .line 248
    .line 249
    move-result v11

    .line 250
    invoke-virtual {v7, v11, v11, v11, v11}, Landroid/view/View;->setPadding(IIII)V

    .line 251
    .line 252
    .line 253
    new-instance v11, Landroid/graphics/drawable/GradientDrawable;

    .line 254
    .line 255
    invoke-direct {v11}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 256
    .line 257
    .line 258
    invoke-virtual {v11, v5}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 259
    .line 260
    .line 261
    const v5, 0x7f0602fe

    .line 262
    .line 263
    .line 264
    invoke-static {v1, v5}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 265
    .line 266
    .line 267
    move-result v5

    .line 268
    invoke-virtual {v11, v5}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 269
    .line 270
    .line 271
    invoke-virtual {v7, v11}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 272
    .line 273
    .line 274
    const v5, 0x7f0602ee

    .line 275
    .line 276
    .line 277
    invoke-static {v1, v5}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 278
    .line 279
    .line 280
    move-result v5

    .line 281
    invoke-static {v5}, Landroid/content/res/ColorStateList;->valueOf(I)Landroid/content/res/ColorStateList;

    .line 282
    .line 283
    .line 284
    move-result-object v5

    .line 285
    invoke-static {v7, v5}, Landroid/support/v4/media/session/i;->H(Landroid/widget/ImageView;Landroid/content/res/ColorStateList;)V

    .line 286
    .line 287
    .line 288
    const/16 v5, 0x8

    .line 289
    .line 290
    invoke-virtual {v7, v5}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 291
    .line 292
    .line 293
    const/high16 v5, 0x41600000    # 14.0f

    .line 294
    .line 295
    invoke-static {v1, v5}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 296
    .line 297
    .line 298
    move-result v5

    .line 299
    new-instance v11, Landroid/widget/LinearLayout$LayoutParams;

    .line 300
    .line 301
    invoke-direct {v11, v5, v5}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 302
    .line 303
    .line 304
    const/high16 v5, 0x40a00000    # 5.0f

    .line 305
    .line 306
    invoke-static {v1, v5}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 307
    .line 308
    .line 309
    move-result v5

    .line 310
    iput v5, v11, Landroid/widget/LinearLayout$LayoutParams;->leftMargin:I

    .line 311
    .line 312
    invoke-virtual {v4, v7, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {v12, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 316
    .line 317
    .line 318
    iget-object v4, v0, LQ3/k;->c:Ljava/util/ArrayList;

    .line 319
    .line 320
    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 321
    .line 322
    .line 323
    iget-object v4, v0, LQ3/k;->d:[Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 324
    .line 325
    aput-object v12, v4, v15

    .line 326
    .line 327
    iget-object v4, v0, LQ3/k;->e:[Landroid/widget/ImageView;

    .line 328
    .line 329
    aput-object v7, v4, v15

    .line 330
    .line 331
    invoke-virtual {v9, v12}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 332
    .line 333
    .line 334
    add-int/lit8 v15, v15, 0x1

    .line 335
    .line 336
    const/4 v4, 0x2

    .line 337
    const/4 v7, 0x0

    .line 338
    const/4 v11, -0x1

    .line 339
    const/4 v12, -0x2

    .line 340
    const/high16 v13, 0x41200000    # 10.0f

    .line 341
    .line 342
    goto/16 :goto_0

    .line 343
    .line 344
    :cond_1
    invoke-virtual {v8, v9}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 345
    .line 346
    .line 347
    invoke-virtual {v3, v8}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 348
    .line 349
    .line 350
    iget-object v4, v0, LQ3/k;->b:Landroid/widget/LinearLayout;

    .line 351
    .line 352
    invoke-virtual {v4, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 353
    .line 354
    .line 355
    iget-object v3, v0, LQ3/k;->c:Ljava/util/ArrayList;

    .line 356
    .line 357
    invoke-static {v1, v2, v3, v5}, Lcom/bumptech/glide/e;->m(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;Lm3/e;Ljava/util/ArrayList;Z)Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 358
    .line 359
    .line 360
    move-result-object v3

    .line 361
    invoke-static {v1}, Lcom/bumptech/glide/e;->n(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)Landroid/widget/LinearLayout;

    .line 362
    .line 363
    .line 364
    move-result-object v4

    .line 365
    const v7, 0x7f080135

    .line 366
    .line 367
    .line 368
    const v8, 0x7f120225

    .line 369
    .line 370
    .line 371
    invoke-static {v1, v7, v8}, Lcom/bumptech/glide/e;->o(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;II)Landroid/widget/LinearLayout;

    .line 372
    .line 373
    .line 374
    move-result-object v7

    .line 375
    invoke-virtual {v4, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 376
    .line 377
    .line 378
    new-instance v7, Landroid/widget/HorizontalScrollView;

    .line 379
    .line 380
    invoke-direct {v7, v1}, Landroid/widget/HorizontalScrollView;-><init>(Landroid/content/Context;)V

    .line 381
    .line 382
    .line 383
    const/4 v8, 0x0

    .line 384
    invoke-virtual {v7, v8}, Landroid/view/View;->setHorizontalScrollBarEnabled(Z)V

    .line 385
    .line 386
    .line 387
    const/4 v9, 0x2

    .line 388
    invoke-virtual {v7, v9}, Landroid/view/View;->setOverScrollMode(I)V

    .line 389
    .line 390
    .line 391
    new-instance v9, Landroid/widget/LinearLayout$LayoutParams;

    .line 392
    .line 393
    const/4 v10, -0x1

    .line 394
    const/4 v12, -0x2

    .line 395
    invoke-direct {v9, v10, v12}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 396
    .line 397
    .line 398
    const/high16 v10, 0x41200000    # 10.0f

    .line 399
    .line 400
    invoke-static {v1, v10}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 401
    .line 402
    .line 403
    move-result v10

    .line 404
    iput v10, v9, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 405
    .line 406
    invoke-virtual {v7, v9}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 407
    .line 408
    .line 409
    new-instance v9, Landroid/widget/LinearLayout;

    .line 410
    .line 411
    invoke-direct {v9, v1}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v9, v8}, Landroid/widget/LinearLayout;->setOrientation(I)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v7, v9}, Landroid/widget/HorizontalScrollView;->addView(Landroid/view/View;)V

    .line 418
    .line 419
    .line 420
    const/high16 v8, 0x40c00000    # 6.0f

    .line 421
    .line 422
    invoke-static {v1, v8}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 423
    .line 424
    .line 425
    move-result v8

    .line 426
    const/4 v10, 0x0

    .line 427
    :goto_1
    const/4 v12, 0x3

    .line 428
    if-ge v10, v12, :cond_4

    .line 429
    .line 430
    sget-object v14, LQ3/k;->n:[I

    .line 431
    .line 432
    aget v14, v14, v10

    .line 433
    .line 434
    new-instance v15, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 435
    .line 436
    invoke-direct {v15, v1, v11}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 437
    .line 438
    .line 439
    invoke-virtual {v15, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 440
    .line 441
    .line 442
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 443
    .line 444
    .line 445
    move-result-object v11

    .line 446
    invoke-virtual {v11, v13}, Landroid/content/res/Resources;->getDimension(I)F

    .line 447
    .line 448
    .line 449
    move-result v11

    .line 450
    invoke-virtual {v15, v11}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setCornerRadiusPx(F)V

    .line 451
    .line 452
    .line 453
    invoke-virtual {v15, v5}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setTactilePressEnabled(Z)V

    .line 454
    .line 455
    .line 456
    invoke-virtual {v15, v5}, Landroid/view/View;->setClickable(Z)V

    .line 457
    .line 458
    .line 459
    if-nez v10, :cond_2

    .line 460
    .line 461
    const/16 v11, 0x4a

    .line 462
    .line 463
    goto :goto_2

    .line 464
    :cond_2
    const/16 v11, 0x38

    .line 465
    .line 466
    :goto_2
    new-instance v12, Landroid/widget/LinearLayout$LayoutParams;

    .line 467
    .line 468
    int-to-float v11, v11

    .line 469
    invoke-static {v1, v11}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 470
    .line 471
    .line 472
    move-result v11

    .line 473
    const/high16 v13, 0x42280000    # 42.0f

    .line 474
    .line 475
    invoke-static {v1, v13}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 476
    .line 477
    .line 478
    move-result v13

    .line 479
    invoke-direct {v12, v11, v13}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 480
    .line 481
    .line 482
    const/4 v11, 0x2

    .line 483
    if-ge v10, v11, :cond_3

    .line 484
    .line 485
    iput v8, v12, Landroid/widget/LinearLayout$LayoutParams;->rightMargin:I

    .line 486
    .line 487
    :cond_3
    invoke-virtual {v15, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 488
    .line 489
    .line 490
    new-instance v11, LQ3/i;

    .line 491
    .line 492
    const/4 v12, 0x1

    .line 493
    invoke-direct {v11, v0, v14, v12}, LQ3/i;-><init>(LQ3/k;II)V

    .line 494
    .line 495
    .line 496
    invoke-virtual {v15, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 497
    .line 498
    .line 499
    new-instance v11, Landroid/widget/FrameLayout;

    .line 500
    .line 501
    invoke-direct {v11, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 502
    .line 503
    .line 504
    new-instance v12, Landroid/widget/FrameLayout$LayoutParams;

    .line 505
    .line 506
    const/4 v13, -0x1

    .line 507
    invoke-direct {v12, v13, v13}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 508
    .line 509
    .line 510
    invoke-virtual {v11, v12}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 511
    .line 512
    .line 513
    new-instance v12, Landroid/widget/TextView;

    .line 514
    .line 515
    invoke-direct {v12, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 516
    .line 517
    .line 518
    sget-object v13, LQ3/k;->o:[I

    .line 519
    .line 520
    aget v13, v13, v10

    .line 521
    .line 522
    invoke-virtual {v12, v13}, Landroid/widget/TextView;->setText(I)V

    .line 523
    .line 524
    .line 525
    const v13, 0x7f0602fb

    .line 526
    .line 527
    .line 528
    invoke-static {v1, v13}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 529
    .line 530
    .line 531
    move-result v14

    .line 532
    invoke-virtual {v12, v14}, Landroid/widget/TextView;->setTextColor(I)V

    .line 533
    .line 534
    .line 535
    const/high16 v14, 0x41280000    # 10.5f

    .line 536
    .line 537
    const/4 v13, 0x2

    .line 538
    invoke-virtual {v12, v13, v14}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 539
    .line 540
    .line 541
    sget-object v14, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 542
    .line 543
    invoke-static {v14, v5}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 544
    .line 545
    .line 546
    move-result-object v14

    .line 547
    invoke-virtual {v12, v14}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 548
    .line 549
    .line 550
    const/16 v14, 0x11

    .line 551
    .line 552
    invoke-virtual {v12, v14}, Landroid/widget/TextView;->setGravity(I)V

    .line 553
    .line 554
    .line 555
    const/4 v5, 0x0

    .line 556
    const v13, 0x3f733333    # 0.95f

    .line 557
    .line 558
    .line 559
    invoke-virtual {v12, v5, v13}, Landroid/widget/TextView;->setLineSpacing(FF)V

    .line 560
    .line 561
    .line 562
    new-instance v5, Landroid/widget/FrameLayout$LayoutParams;

    .line 563
    .line 564
    const/4 v13, -0x1

    .line 565
    invoke-direct {v5, v13, v13, v14}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 566
    .line 567
    .line 568
    invoke-virtual {v11, v12, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 569
    .line 570
    .line 571
    invoke-static {v1}, Lcom/bumptech/glide/e;->q(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)Landroid/widget/ImageView;

    .line 572
    .line 573
    .line 574
    move-result-object v5

    .line 575
    invoke-virtual {v11, v5}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 576
    .line 577
    .line 578
    invoke-virtual {v15, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 579
    .line 580
    .line 581
    iget-object v11, v0, LQ3/k;->c:Ljava/util/ArrayList;

    .line 582
    .line 583
    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 584
    .line 585
    .line 586
    iget-object v11, v0, LQ3/k;->f:[Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 587
    .line 588
    aput-object v15, v11, v10

    .line 589
    .line 590
    iget-object v11, v0, LQ3/k;->g:[Landroid/widget/ImageView;

    .line 591
    .line 592
    aput-object v5, v11, v10

    .line 593
    .line 594
    invoke-virtual {v9, v15}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 595
    .line 596
    .line 597
    add-int/lit8 v10, v10, 0x1

    .line 598
    .line 599
    const/4 v5, 0x1

    .line 600
    const/4 v11, 0x0

    .line 601
    const v13, 0x7f070360

    .line 602
    .line 603
    .line 604
    goto/16 :goto_1

    .line 605
    .line 606
    :cond_4
    iput-object v7, v0, LQ3/k;->j:Landroid/widget/HorizontalScrollView;

    .line 607
    .line 608
    new-instance v5, LQ3/j;

    .line 609
    .line 610
    const/4 v8, 0x0

    .line 611
    invoke-direct {v5, v8, v0}, LQ3/j;-><init>(ILjava/lang/Object;)V

    .line 612
    .line 613
    .line 614
    iput-object v5, v0, LQ3/k;->k:LQ3/j;

    .line 615
    .line 616
    invoke-virtual {v7}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 617
    .line 618
    .line 619
    move-result-object v5

    .line 620
    iget-object v8, v0, LQ3/k;->k:LQ3/j;

    .line 621
    .line 622
    invoke-virtual {v5, v8}, Landroid/view/ViewTreeObserver;->addOnScrollChangedListener(Landroid/view/ViewTreeObserver$OnScrollChangedListener;)V

    .line 623
    .line 624
    .line 625
    invoke-virtual {v4, v7}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 626
    .line 627
    .line 628
    invoke-virtual {v3, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 629
    .line 630
    .line 631
    iget-object v4, v0, LQ3/k;->b:Landroid/widget/LinearLayout;

    .line 632
    .line 633
    invoke-virtual {v4, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 634
    .line 635
    .line 636
    new-instance v5, LR3/f;

    .line 637
    .line 638
    invoke-direct {v5, v1}, LR3/f;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)V

    .line 639
    .line 640
    .line 641
    iput-object v5, v0, LQ3/k;->h:LR3/f;

    .line 642
    .line 643
    const v7, 0x7f060301

    .line 644
    .line 645
    .line 646
    invoke-static {v1, v7}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 647
    .line 648
    .line 649
    move-result v3

    .line 650
    invoke-virtual {v5, v3}, LR3/f;->setAccentColor(I)V

    .line 651
    .line 652
    .line 653
    iget-boolean v3, v6, LP3/n;->C:Z

    .line 654
    .line 655
    const/4 v8, 0x0

    .line 656
    invoke-virtual {v5, v3, v8}, LR3/f;->a(ZZ)V

    .line 657
    .line 658
    .line 659
    new-instance v3, LQ3/h;

    .line 660
    .line 661
    const/4 v4, 0x0

    .line 662
    invoke-direct {v3, v6, v4}, LQ3/h;-><init>(LP3/n;I)V

    .line 663
    .line 664
    .line 665
    invoke-virtual {v5, v3}, LR3/f;->setOnCheckedChangeListener(LR3/e;)V

    .line 666
    .line 667
    .line 668
    iget-object v8, v0, LQ3/k;->b:Landroid/widget/LinearLayout;

    .line 669
    .line 670
    const v3, 0x7f08013d

    .line 671
    .line 672
    .line 673
    const v4, 0x7f120213

    .line 674
    .line 675
    .line 676
    invoke-virtual/range {v0 .. v5}, LQ3/k;->a(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;Lm3/e;IILR3/f;)Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 677
    .line 678
    .line 679
    move-result-object v3

    .line 680
    invoke-virtual {v8, v3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 681
    .line 682
    .line 683
    new-instance v5, LR3/f;

    .line 684
    .line 685
    invoke-direct {v5, v1}, LR3/f;-><init>(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)V

    .line 686
    .line 687
    .line 688
    iput-object v5, v0, LQ3/k;->i:LR3/f;

    .line 689
    .line 690
    invoke-static {v1, v7}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 691
    .line 692
    .line 693
    move-result v2

    .line 694
    invoke-virtual {v5, v2}, LR3/f;->setAccentColor(I)V

    .line 695
    .line 696
    .line 697
    iget-boolean v2, v6, LP3/n;->D:Z

    .line 698
    .line 699
    const/4 v8, 0x0

    .line 700
    invoke-virtual {v5, v2, v8}, LR3/f;->a(ZZ)V

    .line 701
    .line 702
    .line 703
    new-instance v2, LQ3/h;

    .line 704
    .line 705
    const/4 v3, 0x1

    .line 706
    invoke-direct {v2, v6, v3}, LQ3/h;-><init>(LP3/n;I)V

    .line 707
    .line 708
    .line 709
    invoke-virtual {v5, v2}, LR3/f;->setOnCheckedChangeListener(LR3/e;)V

    .line 710
    .line 711
    .line 712
    iget-object v7, v0, LQ3/k;->b:Landroid/widget/LinearLayout;

    .line 713
    .line 714
    const v3, 0x7f08013f

    .line 715
    .line 716
    .line 717
    const v4, 0x7f120254

    .line 718
    .line 719
    .line 720
    move-object/from16 v2, p3

    .line 721
    .line 722
    invoke-virtual/range {v0 .. v5}, LQ3/k;->a(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;Lm3/e;IILR3/f;)Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 723
    .line 724
    .line 725
    move-result-object v1

    .line 726
    invoke-virtual {v7, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 727
    .line 728
    .line 729
    invoke-virtual {v0, v6}, LQ3/k;->b(LP3/n;)V

    .line 730
    .line 731
    .line 732
    return-void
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


# virtual methods
.method public final a(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;Lm3/e;IILR3/f;)Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;
    .locals 3

    .line 1
    iget-object v0, p0, LQ3/k;->c:Ljava/util/ArrayList;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {p1, p2, v0, v1}, Lcom/bumptech/glide/e;->m(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;Lm3/e;Ljava/util/ArrayList;Z)Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 5
    .line 6
    .line 7
    move-result-object p2

    .line 8
    invoke-static {p1}, Lcom/bumptech/glide/e;->n(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;)Landroid/widget/LinearLayout;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-static {p1, p3, p4}, Lcom/bumptech/glide/e;->o(Lcom/anagh/openliquid/themestudio/ThemeStudioActivity;II)Landroid/widget/LinearLayout;

    .line 13
    .line 14
    .line 15
    move-result-object p3

    .line 16
    invoke-virtual {v0, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 17
    .line 18
    .line 19
    new-instance p3, Landroid/widget/FrameLayout;

    .line 20
    .line 21
    invoke-direct {p3, p1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 22
    .line 23
    .line 24
    new-instance p4, Landroid/widget/LinearLayout$LayoutParams;

    .line 25
    .line 26
    const/4 v1, -0x1

    .line 27
    const/4 v2, -0x2

    .line 28
    invoke-direct {p4, v1, v2}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 29
    .line 30
    .line 31
    const/high16 v1, 0x41200000    # 10.0f

    .line 32
    .line 33
    invoke-static {p1, v1}, Lcom/bumptech/glide/e;->D(Landroid/content/Context;F)I

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iput p1, p4, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    .line 38
    .line 39
    invoke-virtual {p3, p4}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 40
    .line 41
    .line 42
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    .line 43
    .line 44
    const p4, 0x800005

    .line 45
    .line 46
    .line 47
    invoke-direct {p1, v2, v2, p4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p3, p5, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 51
    .line 52
    .line 53
    invoke-virtual {v0, p3}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 54
    .line 55
    .line 56
    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 57
    .line 58
    .line 59
    return-object p2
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

.method public final b(LP3/n;)V
    .locals 9

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    :goto_0
    const/4 v2, 0x2

    .line 4
    const/16 v3, 0x8

    .line 5
    .line 6
    const/high16 v4, 0x3f800000    # 1.0f

    .line 7
    .line 8
    const v5, 0x3fe66666    # 1.8f

    .line 9
    .line 10
    .line 11
    const/4 v6, 0x1

    .line 12
    if-ge v1, v2, :cond_3

    .line 13
    .line 14
    iget v2, p1, LP3/n;->A:I

    .line 15
    .line 16
    sget-object v7, LQ3/k;->l:[I

    .line 17
    .line 18
    aget v7, v7, v1

    .line 19
    .line 20
    if-ne v2, v7, :cond_0

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const/4 v6, 0x0

    .line 24
    :goto_1
    iget-object v2, p0, LQ3/k;->d:[Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 25
    .line 26
    aget-object v7, v2, v1

    .line 27
    .line 28
    invoke-virtual {v7, v6}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setSelectedHighlight(Z)V

    .line 29
    .line 30
    .line 31
    aget-object v2, v2, v1

    .line 32
    .line 33
    if-eqz v6, :cond_1

    .line 34
    .line 35
    const v4, 0x3fe66666    # 1.8f

    .line 36
    .line 37
    .line 38
    :cond_1
    invoke-virtual {v2, v4}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setStrokeWidthDp(F)V

    .line 39
    .line 40
    .line 41
    iget-object v2, p0, LQ3/k;->e:[Landroid/widget/ImageView;

    .line 42
    .line 43
    aget-object v2, v2, v1

    .line 44
    .line 45
    if-eqz v6, :cond_2

    .line 46
    .line 47
    const/4 v3, 0x0

    .line 48
    :cond_2
    invoke-virtual {v2, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    add-int/lit8 v1, v1, 0x1

    .line 52
    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const/4 v1, 0x0

    .line 55
    :goto_2
    const/4 v2, 0x3

    .line 56
    if-ge v1, v2, :cond_7

    .line 57
    .line 58
    iget v2, p1, LP3/n;->B:I

    .line 59
    .line 60
    sget-object v7, LQ3/k;->n:[I

    .line 61
    .line 62
    aget v7, v7, v1

    .line 63
    .line 64
    if-ne v2, v7, :cond_4

    .line 65
    .line 66
    const/4 v2, 0x1

    .line 67
    goto :goto_3

    .line 68
    :cond_4
    const/4 v2, 0x0

    .line 69
    :goto_3
    iget-object v7, p0, LQ3/k;->f:[Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;

    .line 70
    .line 71
    aget-object v8, v7, v1

    .line 72
    .line 73
    invoke-virtual {v8, v2}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setSelectedHighlight(Z)V

    .line 74
    .line 75
    .line 76
    aget-object v7, v7, v1

    .line 77
    .line 78
    if-eqz v2, :cond_5

    .line 79
    .line 80
    const v8, 0x3fe66666    # 1.8f

    .line 81
    .line 82
    .line 83
    goto :goto_4

    .line 84
    :cond_5
    const/high16 v8, 0x3f800000    # 1.0f

    .line 85
    .line 86
    :goto_4
    invoke-virtual {v7, v8}, Lcom/anagh/openliquid/themestudio/ui/GlassSurfaceView;->setStrokeWidthDp(F)V

    .line 87
    .line 88
    .line 89
    iget-object v7, p0, LQ3/k;->g:[Landroid/widget/ImageView;

    .line 90
    .line 91
    aget-object v7, v7, v1

    .line 92
    .line 93
    if-eqz v2, :cond_6

    .line 94
    .line 95
    const/4 v2, 0x0

    .line 96
    goto :goto_5

    .line 97
    :cond_6
    const/16 v2, 0x8

    .line 98
    .line 99
    :goto_5
    invoke-virtual {v7, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    .line 100
    .line 101
    .line 102
    add-int/lit8 v1, v1, 0x1

    .line 103
    .line 104
    goto :goto_2

    .line 105
    :cond_7
    iget-boolean v1, p1, LP3/n;->C:Z

    .line 106
    .line 107
    iget-object v2, p0, LQ3/k;->h:LR3/f;

    .line 108
    .line 109
    invoke-virtual {v2, v1, v0}, LR3/f;->a(ZZ)V

    .line 110
    .line 111
    .line 112
    iget-object v1, p0, LQ3/k;->i:LR3/f;

    .line 113
    .line 114
    iget-boolean p1, p1, LP3/n;->D:Z

    .line 115
    .line 116
    invoke-virtual {v1, p1, v0}, LR3/f;->a(ZZ)V

    .line 117
    .line 118
    .line 119
    return-void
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
