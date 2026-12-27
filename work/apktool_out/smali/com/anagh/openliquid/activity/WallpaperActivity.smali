.class public Lcom/anagh/openliquid/activity/WallpaperActivity;
.super Lcom/anagh/openliquid/activity/BaseActivity;
.source "SourceFile"

# interfaces
.implements Lx3/a;


# static fields
.field public static final synthetic E0:I


# instance fields
.field public A0:Z

.field public B0:Landroidx/work/impl/constraints/trackers/e;

.field public C0:Landroid/content/BroadcastReceiver;

.field public final D0:Landroidx/activity/result/c;

.field public K:Landroid/content/Context;

.field public L:Lw3/k0;

.field public M:Landroid/app/WallpaperManager;

.field public N:LS3/j;

.field public O:I

.field public P:I

.field public Q:Z

.field public R:Landroidx/recyclerview/widget/RecyclerView;

.field public S:LE3/t;

.field public T:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

.field public U:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

.field public V:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

.field public W:Landroid/view/View;

.field public X:Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

.field public Y:Landroid/widget/EditText;

.field public Z:Landroid/widget/HorizontalScrollView;

.field public a0:Landroid/widget/LinearLayout;

.field public b0:Landroid/widget/TextView;

.field public final c0:Ljava/util/ArrayList;

.field public final d0:Ljava/util/ArrayList;

.field public final e0:Ljava/util/ArrayList;

.field public f0:Z

.field public g0:Landroidx/constraintlayout/widget/ConstraintLayout;

.field public h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

.field public i0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

.field public j0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

.field public k0:Landroid/widget/FrameLayout;

.field public l0:Landroidx/appcompat/widget/AppCompatImageView;

.field public m0:Landroid/view/animation/Animation;

.field public final n0:Landroid/os/Handler;

.field public final o0:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final p0:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final q0:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final r0:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final s0:Landroid/graphics/RectF;

.field public final t0:[I

.field public u0:Lcom/anagh/openliquid/activity/S;

.field public v0:Lcom/anagh/openliquid/activity/S;

.field public w0:Z

.field public volatile x0:Z

.field public final y0:Lcom/anagh/openliquid/activity/J;

.field public z0:Lcom/anagh/openliquid/activity/O;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/anagh/openliquid/activity/BaseActivity;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/ArrayList;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->c0:Ljava/util/ArrayList;

    .line 10
    .line 11
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->d0:Ljava/util/ArrayList;

    .line 17
    .line 18
    new-instance v0, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->e0:Ljava/util/ArrayList;

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0:Z

    .line 27
    .line 28
    new-instance v1, Landroid/os/Handler;

    .line 29
    .line 30
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 35
    .line 36
    .line 37
    iput-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->n0:Landroid/os/Handler;

    .line 38
    .line 39
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 40
    .line 41
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 42
    .line 43
    .line 44
    iput-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 45
    .line 46
    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 47
    .line 48
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    .line 49
    .line 50
    .line 51
    iput-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->p0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 52
    .line 53
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 54
    .line 55
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 56
    .line 57
    .line 58
    iput-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->q0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 59
    .line 60
    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 61
    .line 62
    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 63
    .line 64
    .line 65
    iput-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 66
    .line 67
    new-instance v1, Landroid/graphics/RectF;

    .line 68
    .line 69
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 70
    .line 71
    .line 72
    iput-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->s0:Landroid/graphics/RectF;

    .line 73
    .line 74
    const/4 v1, 0x2

    .line 75
    new-array v1, v1, [I

    .line 76
    .line 77
    iput-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->t0:[I

    .line 78
    .line 79
    iput-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->w0:Z

    .line 80
    .line 81
    iput-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 82
    .line 83
    new-instance v1, Lcom/anagh/openliquid/activity/J;

    .line 84
    .line 85
    const/4 v2, 0x0

    .line 86
    invoke-direct {v1, p0, v2}, Lcom/anagh/openliquid/activity/J;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V

    .line 87
    .line 88
    .line 89
    iput-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->y0:Lcom/anagh/openliquid/activity/J;

    .line 90
    .line 91
    iput-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->A0:Z

    .line 92
    .line 93
    new-instance v0, Landroidx/fragment/app/x;

    .line 94
    .line 95
    const/4 v1, 0x2

    .line 96
    invoke-direct {v0, v1}, Landroidx/fragment/app/x;-><init>(I)V

    .line 97
    .line 98
    .line 99
    new-instance v1, Lcom/anagh/openliquid/activity/I;

    .line 100
    .line 101
    invoke-direct {v1, p0}, Lcom/anagh/openliquid/activity/I;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p0, v0, v1}, Landroidx/activity/ComponentActivity;->A(Landroidx/fragment/app/x;Landroidx/activity/result/b;)Landroidx/activity/result/c;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    iput-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->D0:Landroidx/activity/result/c;

    .line 109
    .line 110
    return-void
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
.end method

.method public static synthetic L(Lcom/anagh/openliquid/activity/WallpaperActivity;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->p0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 5
    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->v0:Lcom/anagh/openliquid/activity/S;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->P()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 15
    .line 16
    invoke-static {v0}, Lcom/bumptech/glide/c;->g(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iget-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->v0:Lcom/anagh/openliquid/activity/S;

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Lcom/bumptech/glide/o;->o(Lp1/f;)V

    .line 23
    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->v0:Lcom/anagh/openliquid/activity/S;

    .line 27
    .line 28
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 29
    .line 30
    if-nez v0, :cond_3

    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_1

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->W()V

    .line 40
    .line 41
    .line 42
    if-eqz p1, :cond_2

    .line 43
    .line 44
    const/4 p1, -0x1

    .line 45
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setResult(I)V

    .line 46
    .line 47
    .line 48
    const p1, 0x7f12026f

    .line 49
    .line 50
    .line 51
    invoke-static {p0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->X()V

    .line 59
    .line 60
    .line 61
    return-void

    .line 62
    :cond_2
    const p1, 0x7f120270

    .line 63
    .line 64
    .line 65
    invoke-static {p0, p1, v1}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 66
    .line 67
    .line 68
    move-result-object p0

    .line 69
    invoke-virtual {p0}, Landroid/widget/Toast;->show()V

    .line 70
    .line 71
    .line 72
    :cond_3
    :goto_0
    return-void
    .line 73
.end method


# virtual methods
.method public final M(Z)V
    .locals 16

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    iget-boolean v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 4
    .line 5
    if-nez v0, :cond_8

    .line 6
    .line 7
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->p0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x1

    .line 11
    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    goto/16 :goto_5

    .line 18
    .line 19
    :cond_0
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->getImageBitmap()Landroid/graphics/Bitmap;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    const v4, 0x7f120270

    .line 26
    .line 27
    .line 28
    if-eqz v0, :cond_7

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 31
    .line 32
    .line 33
    move-result v5

    .line 34
    if-eqz v5, :cond_1

    .line 35
    .line 36
    goto/16 :goto_4

    .line 37
    .line 38
    :cond_1
    iget-object v5, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 39
    .line 40
    iget-object v6, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->s0:Landroid/graphics/RectF;

    .line 41
    .line 42
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 43
    .line 44
    .line 45
    move-result v7

    .line 46
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    iget-object v9, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->r:Landroid/graphics/Bitmap;

    .line 51
    .line 52
    if-eqz v9, :cond_6

    .line 53
    .line 54
    invoke-virtual {v9}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 55
    .line 56
    .line 57
    move-result v9

    .line 58
    if-nez v9, :cond_6

    .line 59
    .line 60
    if-lez v7, :cond_6

    .line 61
    .line 62
    if-lez v8, :cond_6

    .line 63
    .line 64
    iget v9, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->s:I

    .line 65
    .line 66
    if-lez v9, :cond_6

    .line 67
    .line 68
    iget v9, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->t:I

    .line 69
    .line 70
    if-gtz v9, :cond_2

    .line 71
    .line 72
    goto/16 :goto_3

    .line 73
    .line 74
    :cond_2
    iget-boolean v4, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->v:Z

    .line 75
    .line 76
    if-nez v4, :cond_3

    .line 77
    .line 78
    invoke-virtual {v5, v7, v8}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->e(II)V

    .line 79
    .line 80
    .line 81
    :cond_3
    iget-object v4, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->k:Landroid/graphics/Matrix;

    .line 82
    .line 83
    iget-object v9, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->l:[F

    .line 84
    .line 85
    invoke-virtual {v4, v9}, Landroid/graphics/Matrix;->getValues([F)V

    .line 86
    .line 87
    .line 88
    aget v4, v9, v2

    .line 89
    .line 90
    const v10, 0x38d1b717    # 1.0E-4f

    .line 91
    .line 92
    .line 93
    invoke-static {v10, v4}, Ljava/lang/Math;->max(FF)F

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    const/4 v10, 0x2

    .line 98
    aget v10, v9, v10

    .line 99
    .line 100
    const/4 v11, 0x5

    .line 101
    aget v9, v9, v11

    .line 102
    .line 103
    iget v11, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->s:I

    .line 104
    .line 105
    int-to-float v11, v11

    .line 106
    const/high16 v12, 0x3f800000    # 1.0f

    .line 107
    .line 108
    sub-float/2addr v11, v12

    .line 109
    neg-float v13, v10

    .line 110
    div-float/2addr v13, v4

    .line 111
    invoke-static {v11, v13}, Ljava/lang/Math;->min(FF)F

    .line 112
    .line 113
    .line 114
    move-result v11

    .line 115
    const/4 v13, 0x0

    .line 116
    invoke-static {v13, v11}, Ljava/lang/Math;->max(FF)F

    .line 117
    .line 118
    .line 119
    move-result v11

    .line 120
    iget v14, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->t:I

    .line 121
    .line 122
    int-to-float v14, v14

    .line 123
    sub-float/2addr v14, v12

    .line 124
    neg-float v15, v9

    .line 125
    div-float/2addr v15, v4

    .line 126
    invoke-static {v14, v15}, Ljava/lang/Math;->min(FF)F

    .line 127
    .line 128
    .line 129
    move-result v14

    .line 130
    invoke-static {v13, v14}, Ljava/lang/Math;->max(FF)F

    .line 131
    .line 132
    .line 133
    move-result v13

    .line 134
    add-float v14, v11, v12

    .line 135
    .line 136
    iget v15, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->s:I

    .line 137
    .line 138
    int-to-float v15, v15

    .line 139
    int-to-float v7, v7

    .line 140
    sub-float/2addr v7, v10

    .line 141
    div-float/2addr v7, v4

    .line 142
    invoke-static {v15, v7}, Ljava/lang/Math;->min(FF)F

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    invoke-static {v14, v7}, Ljava/lang/Math;->max(FF)F

    .line 147
    .line 148
    .line 149
    move-result v7

    .line 150
    add-float/2addr v12, v13

    .line 151
    iget v10, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->t:I

    .line 152
    .line 153
    int-to-float v10, v10

    .line 154
    int-to-float v8, v8

    .line 155
    sub-float/2addr v8, v9

    .line 156
    div-float/2addr v8, v4

    .line 157
    invoke-static {v10, v8}, Ljava/lang/Math;->min(FF)F

    .line 158
    .line 159
    .line 160
    move-result v4

    .line 161
    invoke-static {v12, v4}, Ljava/lang/Math;->max(FF)F

    .line 162
    .line 163
    .line 164
    move-result v4

    .line 165
    invoke-virtual {v6, v11, v13, v7, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 166
    .line 167
    .line 168
    iget v4, v6, Landroid/graphics/RectF;->left:F

    .line 169
    .line 170
    iget v7, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->s:I

    .line 171
    .line 172
    int-to-float v7, v7

    .line 173
    div-float/2addr v4, v7

    .line 174
    iget v8, v6, Landroid/graphics/RectF;->top:F

    .line 175
    .line 176
    iget v5, v5, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->t:I

    .line 177
    .line 178
    int-to-float v5, v5

    .line 179
    div-float/2addr v8, v5

    .line 180
    iget v9, v6, Landroid/graphics/RectF;->right:F

    .line 181
    .line 182
    div-float/2addr v9, v7

    .line 183
    iget v7, v6, Landroid/graphics/RectF;->bottom:F

    .line 184
    .line 185
    div-float/2addr v7, v5

    .line 186
    invoke-virtual {v6, v4, v8, v9, v7}, Landroid/graphics/RectF;->set(FFFF)V

    .line 187
    .line 188
    .line 189
    const/4 v4, 0x1

    .line 190
    new-instance v3, Landroid/graphics/RectF;

    .line 191
    .line 192
    iget-object v5, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->s0:Landroid/graphics/RectF;

    .line 193
    .line 194
    invoke-direct {v3, v5}, Landroid/graphics/RectF;-><init>(Landroid/graphics/RectF;)V

    .line 195
    .line 196
    .line 197
    iget v5, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->O:I

    .line 198
    .line 199
    iget v6, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->P:I

    .line 200
    .line 201
    invoke-static {v5, v6}, Ll3/f;->f(II)[I

    .line 202
    .line 203
    .line 204
    move-result-object v5

    .line 205
    invoke-static {v1}, LS3/j;->i(Landroid/content/Context;)Z

    .line 206
    .line 207
    .line 208
    move-result v6

    .line 209
    if-eqz v6, :cond_4

    .line 210
    .line 211
    aget v7, v5, v2

    .line 212
    .line 213
    aget v8, v5, v4

    .line 214
    .line 215
    invoke-static {v7, v8}, Ljava/lang/Math;->max(II)I

    .line 216
    .line 217
    .line 218
    move-result v7

    .line 219
    goto :goto_0

    .line 220
    :cond_4
    aget v7, v5, v2

    .line 221
    .line 222
    :goto_0
    if-eqz v6, :cond_5

    .line 223
    .line 224
    aget v2, v5, v2

    .line 225
    .line 226
    aget v4, v5, v4

    .line 227
    .line 228
    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    .line 229
    .line 230
    .line 231
    move-result v2

    .line 232
    :goto_1
    move v5, v2

    .line 233
    goto :goto_2

    .line 234
    :cond_5
    aget v2, v5, v4

    .line 235
    .line 236
    goto :goto_1

    .line 237
    :goto_2
    invoke-virtual {v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->a0()V

    .line 238
    .line 239
    .line 240
    sget-object v8, Lcom/anagh/openliquid/internal/f3;->o:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 241
    .line 242
    move-object v2, v0

    .line 243
    new-instance v0, Lcom/anagh/openliquid/activity/M;

    .line 244
    .line 245
    move/from16 v6, p1

    .line 246
    .line 247
    move v4, v7

    .line 248
    invoke-direct/range {v0 .. v6}, Lcom/anagh/openliquid/activity/M;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;Landroid/graphics/Bitmap;Landroid/graphics/RectF;IIZ)V

    .line 249
    .line 250
    .line 251
    invoke-virtual {v8, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 252
    .line 253
    .line 254
    return-void

    .line 255
    :cond_6
    :goto_3
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->p0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 256
    .line 257
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 258
    .line 259
    .line 260
    invoke-static {v1, v4, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 261
    .line 262
    .line 263
    move-result-object v0

    .line 264
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 265
    .line 266
    .line 267
    return-void

    .line 268
    :cond_7
    :goto_4
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->p0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 269
    .line 270
    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 271
    .line 272
    .line 273
    invoke-static {v1, v4, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;II)Landroid/widget/Toast;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    .line 278
    .line 279
    .line 280
    :cond_8
    :goto_5
    return-void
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

.method public final N()V
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/bumptech/glide/d;->F(Landroid/content/Context;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 6
    .line 7
    const v0, 0x7f0a0367

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    iget-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 15
    .line 16
    xor-int/lit8 v1, v1, 0x1

    .line 17
    .line 18
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/activity/BaseActivity;->H(Landroid/view/View;Z)V

    .line 19
    .line 20
    .line 21
    iget-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 22
    .line 23
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/activity/BaseActivity;->I(Z)V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->U:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->setDarkMode(Z)V

    .line 33
    .line 34
    .line 35
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->V:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 36
    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    iget-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 40
    .line 41
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->setDarkMode(Z)V

    .line 42
    .line 43
    .line 44
    :cond_1
    const v0, 0x7f0a00b0

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    if-eqz v0, :cond_3

    .line 52
    .line 53
    iget-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 54
    .line 55
    if-eqz v1, :cond_2

    .line 56
    .line 57
    const v1, 0x7f06001e

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_2
    const v1, 0x7f06001d

    .line 62
    .line 63
    .line 64
    :goto_0
    invoke-static {p0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 65
    .line 66
    .line 67
    move-result v1

    .line 68
    invoke-virtual {v0, v1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 69
    .line 70
    .line 71
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->X:Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 72
    .line 73
    if-eqz v0, :cond_6

    .line 74
    .line 75
    iget-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 76
    .line 77
    if-eqz v1, :cond_4

    .line 78
    .line 79
    const v1, 0x7f06031e

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_4
    const v1, 0x7f06031f

    .line 84
    .line 85
    .line 86
    :goto_1
    invoke-static {p0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->setFillColor(I)V

    .line 91
    .line 92
    .line 93
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->X:Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 94
    .line 95
    iget-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 96
    .line 97
    if-eqz v1, :cond_5

    .line 98
    .line 99
    const v1, 0x7f060327

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_5
    const v1, 0x7f060328

    .line 104
    .line 105
    .line 106
    :goto_2
    invoke-static {p0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 107
    .line 108
    .line 109
    move-result v1

    .line 110
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->setStrokeColor(I)V

    .line 111
    .line 112
    .line 113
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y:Landroid/widget/EditText;

    .line 114
    .line 115
    const v1, 0x7f060321

    .line 116
    .line 117
    .line 118
    const v2, 0x7f060320

    .line 119
    .line 120
    .line 121
    if-eqz v0, :cond_9

    .line 122
    .line 123
    iget-boolean v3, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 124
    .line 125
    if-eqz v3, :cond_7

    .line 126
    .line 127
    const v3, 0x7f060329

    .line 128
    .line 129
    .line 130
    goto :goto_3

    .line 131
    :cond_7
    const v3, 0x7f06032a

    .line 132
    .line 133
    .line 134
    :goto_3
    invoke-static {p0, v3}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 135
    .line 136
    .line 137
    move-result v3

    .line 138
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setTextColor(I)V

    .line 139
    .line 140
    .line 141
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y:Landroid/widget/EditText;

    .line 142
    .line 143
    iget-boolean v3, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 144
    .line 145
    if-eqz v3, :cond_8

    .line 146
    .line 147
    const v3, 0x7f060320

    .line 148
    .line 149
    .line 150
    goto :goto_4

    .line 151
    :cond_8
    const v3, 0x7f060321

    .line 152
    .line 153
    .line 154
    :goto_4
    invoke-static {p0, v3}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 155
    .line 156
    .line 157
    move-result v3

    .line 158
    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setHintTextColor(I)V

    .line 159
    .line 160
    .line 161
    :cond_9
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->b0:Landroid/widget/TextView;

    .line 162
    .line 163
    if-eqz v0, :cond_b

    .line 164
    .line 165
    iget-boolean v3, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 166
    .line 167
    if-eqz v3, :cond_a

    .line 168
    .line 169
    const v1, 0x7f060320

    .line 170
    .line 171
    .line 172
    :cond_a
    invoke-static {p0, v1}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 173
    .line 174
    .line 175
    move-result v1

    .line 176
    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    .line 177
    .line 178
    .line 179
    :cond_b
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0()V

    .line 180
    .line 181
    .line 182
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 183
    .line 184
    if-eqz v0, :cond_c

    .line 185
    .line 186
    iget-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 187
    .line 188
    iget-boolean v2, v0, LE3/t;->t:Z

    .line 189
    .line 190
    if-eq v2, v1, :cond_c

    .line 191
    .line 192
    iput-boolean v1, v0, LE3/t;->t:Z

    .line 193
    .line 194
    invoke-virtual {v0}, LE3/t;->c()I

    .line 195
    .line 196
    .line 197
    move-result v1

    .line 198
    const/4 v2, 0x0

    .line 199
    iget-object v0, v0, Lr0/D;->k:Lr0/E;

    .line 200
    .line 201
    const/4 v3, 0x0

    .line 202
    invoke-virtual {v0, v3, v1, v2}, Lr0/E;->d(IILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_c
    return-void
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

.method public final O()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->u0:Lcom/anagh/openliquid/activity/S;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->p0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->u0:Lcom/anagh/openliquid/activity/S;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->v0:Lcom/anagh/openliquid/activity/S;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {v0}, Lcom/bumptech/glide/c;->g(Landroid/content/Context;)Lcom/bumptech/glide/o;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->u0:Lcom/anagh/openliquid/activity/S;

    .line 25
    .line 26
    invoke-virtual {v0, v1}, Lcom/bumptech/glide/o;->o(Lp1/f;)V

    .line 27
    .line 28
    .line 29
    :goto_0
    const/4 v0, 0x0

    .line 30
    iput-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->u0:Lcom/anagh/openliquid/activity/S;

    .line 31
    .line 32
    :cond_1
    return-void
    .line 33
.end method

.method public final P()V
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->i0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v6, 0x0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    const/4 v3, 0x0

    .line 10
    const/4 v4, 0x0

    .line 11
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget-object v7, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->j0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 15
    .line 16
    if-eqz v7, :cond_1

    .line 17
    .line 18
    const/4 v12, 0x0

    .line 19
    const/4 v13, 0x0

    .line 20
    const/4 v8, 0x0

    .line 21
    const/4 v9, 0x0

    .line 22
    const/4 v10, 0x0

    .line 23
    const/4 v11, 0x0

    .line 24
    invoke-virtual/range {v7 .. v13}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final R(Z)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->n0:Landroid/os/Handler;

    .line 5
    .line 6
    iget-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->y0:Lcom/anagh/openliquid/activity/J;

    .line 7
    .line 8
    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->V()V

    .line 12
    .line 13
    .line 14
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y:Landroid/widget/EditText;

    .line 15
    .line 16
    const-string v2, ""

    .line 17
    .line 18
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 19
    .line 20
    .line 21
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->X:Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 22
    .line 23
    const/16 v2, 0x8

    .line 24
    .line 25
    invoke-virtual {v1, v2}, Landroid/view/View;->setVisibility(I)V

    .line 26
    .line 27
    .line 28
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->W:Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 31
    .line 32
    .line 33
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->V:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 34
    .line 35
    const v2, 0x7f080146

    .line 36
    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->setIconResource(I)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->c0()V

    .line 42
    .line 43
    .line 44
    if-eqz p1, :cond_0

    .line 45
    .line 46
    iget-object p1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 47
    .line 48
    invoke-virtual {p1}, LS3/j;->n()Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    if-nez p1, :cond_0

    .line 57
    .line 58
    iget-object p1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 59
    .line 60
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 65
    .line 66
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 67
    .line 68
    .line 69
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 70
    .line 71
    invoke-virtual {v1}, LS3/j;->o()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-virtual {v1, p0, v2}, LS3/j;->A(Landroid/content/Context;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0()V

    .line 80
    .line 81
    .line 82
    iget-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 83
    .line 84
    invoke-virtual {v2, v1}, LE3/t;->t(Ljava/util/ArrayList;)V

    .line 85
    .line 86
    .line 87
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 88
    .line 89
    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->p0(I)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->e0(Z)V

    .line 93
    .line 94
    .line 95
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->U(IZ)V

    .line 99
    .line 100
    .line 101
    :cond_0
    return-void
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public final S(Ljava/lang/String;)V
    .locals 5

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const-string p1, ""

    .line 9
    .line 10
    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    iget-object p1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 18
    .line 19
    invoke-virtual {p1}, LS3/j;->n()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_1

    .line 28
    .line 29
    iget-object p1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 30
    .line 31
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 32
    .line 33
    .line 34
    move-result p1

    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 41
    .line 42
    invoke-virtual {v0}, LS3/j;->o()Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    invoke-virtual {v0, p0, v2}, LS3/j;->A(Landroid/content/Context;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0()V

    .line 51
    .line 52
    .line 53
    iget-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 54
    .line 55
    invoke-virtual {v2, v0}, LE3/t;->t(Ljava/util/ArrayList;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->e0(Z)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0, p1, v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->U(IZ)V

    .line 65
    .line 66
    .line 67
    :cond_1
    return-void

    .line 68
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 69
    .line 70
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    iget-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 75
    .line 76
    invoke-virtual {v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 77
    .line 78
    .line 79
    iget-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 80
    .line 81
    monitor-enter v2

    .line 82
    :try_start_0
    invoke-static {p0}, LS3/j;->i(Landroid/content/Context;)Z

    .line 83
    .line 84
    .line 85
    move-result v3

    .line 86
    iget-boolean v4, v2, LS3/j;->k:Z

    .line 87
    .line 88
    if-eq v3, v4, :cond_3

    .line 89
    .line 90
    const/4 v4, 0x1

    .line 91
    goto :goto_1

    .line 92
    :cond_3
    const/4 v4, 0x0

    .line 93
    :goto_1
    iput-boolean v3, v2, LS3/j;->k:Z

    .line 94
    .line 95
    if-eqz v4, :cond_4

    .line 96
    .line 97
    iget-object v3, v2, LS3/j;->j:Ljava/util/HashMap;

    .line 98
    .line 99
    invoke-virtual {v3}, Ljava/util/HashMap;->clear()V

    .line 100
    .line 101
    .line 102
    goto :goto_2

    .line 103
    :catchall_0
    move-exception p1

    .line 104
    goto :goto_5

    .line 105
    :cond_4
    :goto_2
    invoke-virtual {p1}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object p1

    .line 109
    const-string v3, "\\s+"

    .line 110
    .line 111
    const-string v4, " "

    .line 112
    .line 113
    invoke-virtual {p1, v3, v4}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 118
    .line 119
    .line 120
    move-result v3

    .line 121
    if-eqz v3, :cond_5

    .line 122
    .line 123
    iget-object p1, v2, LS3/j;->l:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v2, p0, p1}, LS3/j;->A(Landroid/content/Context;Ljava/lang/String;)Ljava/util/ArrayList;

    .line 126
    .line 127
    .line 128
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 129
    monitor-exit v2

    .line 130
    goto :goto_4

    .line 131
    :cond_5
    :try_start_1
    iput-object p1, v2, LS3/j;->m:Ljava/lang/String;

    .line 132
    .line 133
    iget-object v3, v2, LS3/j;->e:Ljava/util/ArrayList;

    .line 134
    .line 135
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v2}, LS3/j;->y()V

    .line 139
    .line 140
    .line 141
    new-instance v3, Ljava/util/ArrayList;

    .line 142
    .line 143
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 144
    .line 145
    .line 146
    const-string v4, "all"

    .line 147
    .line 148
    invoke-virtual {v2, v4, p1, v3}, LS3/j;->f(Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 149
    .line 150
    .line 151
    invoke-static {p1}, LS3/j;->u(Ljava/lang/String;)Ljava/lang/String;

    .line 152
    .line 153
    .line 154
    move-result-object p1

    .line 155
    if-eqz p1, :cond_6

    .line 156
    .line 157
    iget-object v4, v2, LS3/j;->j:Ljava/util/HashMap;

    .line 158
    .line 159
    invoke-virtual {v4, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object p1

    .line 163
    check-cast p1, Ljava/util/List;

    .line 164
    .line 165
    if-eqz p1, :cond_6

    .line 166
    .line 167
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object p1

    .line 171
    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v4

    .line 175
    if-eqz v4, :cond_6

    .line 176
    .line 177
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v4

    .line 181
    check-cast v4, LS3/c;

    .line 182
    .line 183
    invoke-virtual {v2, v3, v4}, LS3/j;->b(Ljava/util/ArrayList;LS3/c;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 184
    .line 185
    .line 186
    goto :goto_3

    .line 187
    :cond_6
    monitor-exit v2

    .line 188
    move-object p1, v3

    .line 189
    :goto_4
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0()V

    .line 190
    .line 191
    .line 192
    iget-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 193
    .line 194
    invoke-virtual {v2, p1}, LE3/t;->t(Ljava/util/ArrayList;)V

    .line 195
    .line 196
    .line 197
    iget-object p1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 198
    .line 199
    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->p0(I)V

    .line 200
    .line 201
    .line 202
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->e0(Z)V

    .line 203
    .line 204
    .line 205
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 206
    .line 207
    .line 208
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->U(IZ)V

    .line 209
    .line 210
    .line 211
    return-void

    .line 212
    :goto_5
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 213
    throw p1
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

.method public final T(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    :goto_0
    invoke-virtual {p0, v0, p1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->U(IZ)V

    .line 15
    .line 16
    .line 17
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final U(IZ)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eq p1, v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->o0:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    const/4 v2, 0x1

    .line 18
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->n0:Landroid/os/Handler;

    .line 26
    .line 27
    new-instance v1, Lcom/anagh/openliquid/activity/G;

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    invoke-direct {v1, p0, p1, v2}, Lcom/anagh/openliquid/activity/G;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;II)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 34
    .line 35
    .line 36
    sget-object v0, Lcom/anagh/openliquid/internal/f3;->o:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 37
    .line 38
    new-instance v1, Lcom/anagh/openliquid/internal/y;

    .line 39
    .line 40
    invoke-direct {v1, p0, p1, p2, v2}, Lcom/anagh/openliquid/internal/y;-><init>(Landroid/view/KeyEvent$Callback;IZI)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 44
    .line 45
    .line 46
    :cond_2
    :goto_0
    return-void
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

.method public final V()V
    .locals 3

    .line 1
    const-string v0, "input_method"

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y:Landroid/widget/EditText;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    .line 21
    .line 22
    .line 23
    :cond_0
    return-void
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
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->k0:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->l0:Landroidx/appcompat/widget/AppCompatImageView;

    .line 4
    .line 5
    if-eqz v0, :cond_1

    .line 6
    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v1}, Landroid/view/View;->clearAnimation()V

    .line 11
    .line 12
    .line 13
    const/16 v1, 0x8

    .line 14
    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 16
    .line 17
    .line 18
    :cond_1
    :goto_0
    return-void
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

.method public final X()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->q0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    .line 14
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->P()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->O()V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->W()V

    .line 24
    .line 25
    .line 26
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 27
    .line 28
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 36
    .line 37
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/4 v1, 0x0

    .line 42
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 43
    .line 44
    .line 45
    move-result-object v0

    .line 46
    const-wide/16 v1, 0xdc

    .line 47
    .line 48
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 53
    .line 54
    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 55
    .line 56
    .line 57
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    new-instance v1, LB0/l;

    .line 62
    .line 63
    const/16 v2, 0xe

    .line 64
    .line 65
    invoke-direct {v1, v2, p0}, LB0/l;-><init>(ILjava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 69
    .line 70
    .line 71
    move-result-object v0

    .line 72
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 73
    .line 74
    .line 75
    :cond_1
    :goto_0
    return-void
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

.method public final Y()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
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

.method public final Z()V
    .locals 5

    .line 1
    invoke-static {p0}, Ll3/f;->n(Landroid/content/Context;)[I

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0}, LS3/j;->i(Landroid/content/Context;)Z

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x0

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    aget v1, v0, v3

    .line 14
    .line 15
    aget v4, v0, v2

    .line 16
    .line 17
    invoke-static {v1, v4}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result v1

    .line 21
    iput v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->O:I

    .line 22
    .line 23
    aget v1, v0, v3

    .line 24
    .line 25
    aget v0, v0, v2

    .line 26
    .line 27
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    iput v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->P:I

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_0
    aget v1, v0, v3

    .line 35
    .line 36
    iput v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->O:I

    .line 37
    .line 38
    aget v0, v0, v2

    .line 39
    .line 40
    iput v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->P:I

    .line 41
    .line 42
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 43
    .line 44
    if-eqz v0, :cond_1

    .line 45
    .line 46
    monitor-enter v0

    .line 47
    monitor-exit v0

    .line 48
    :cond_1
    return-void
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

.method public final a0()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->k0:Landroid/widget/FrameLayout;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->l0:Landroidx/appcompat/widget/AppCompatImageView;

    .line 4
    .line 5
    iget-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->m0:Landroid/view/animation/Animation;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v3, 0x0

    .line 13
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    if-eqz v2, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/view/View;->getAnimation()Landroid/view/animation/Animation;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1, v2}, Landroid/view/View;->startAnimation(Landroid/view/animation/Animation;)V

    .line 25
    .line 26
    .line 27
    :cond_1
    :goto_0
    return-void
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final b0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 11
    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->c0()V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 26
    .line 27
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    const/high16 v1, 0x3f800000    # 1.0f

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    const-wide/16 v1, 0xdc

    .line 38
    .line 39
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    new-instance v1, Landroid/view/animation/DecelerateInterpolator;

    .line 44
    .line 45
    invoke-direct {v1}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)Landroid/view/ViewPropertyAnimator;

    .line 49
    .line 50
    .line 51
    move-result-object v0

    .line 52
    const/4 v1, 0x0

    .line 53
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->setListener(Landroid/animation/Animator$AnimatorListener;)Landroid/view/ViewPropertyAnimator;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 58
    .line 59
    .line 60
    return-void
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

.method public final c0()V
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 2
    .line 3
    const/16 v1, 0x21

    .line 4
    .line 5
    if-ge v0, v1, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    iget-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->f0:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->d0()V

    .line 20
    .line 21
    .line 22
    return-void

    .line 23
    :cond_2
    :goto_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->A0:Z

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->z0:Lcom/anagh/openliquid/activity/O;

    .line 28
    .line 29
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Up;->t(Lcom/anagh/openliquid/activity/O;)Z

    .line 30
    .line 31
    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    :try_start_0
    invoke-static {p0}, LP/d;->f(Lcom/anagh/openliquid/activity/WallpaperActivity;)Landroid/window/OnBackInvokedDispatcher;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    invoke-static {v1, v0}, LP/d;->x(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V

    .line 40
    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    iput-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->A0:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 44
    .line 45
    return-void

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    :cond_3
    :goto_1
    return-void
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

.method public final d0()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->A0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->z0:Lcom/anagh/openliquid/activity/O;

    .line 6
    .line 7
    invoke-static {v0}, Lcom/google/android/gms/internal/ads/Up;->t(Lcom/anagh/openliquid/activity/O;)Z

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    :try_start_0
    invoke-static {p0}, LP/d;->f(Lcom/anagh/openliquid/activity/WallpaperActivity;)Landroid/window/OnBackInvokedDispatcher;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-static {v2, v0}, LP/d;->r(Landroid/window/OnBackInvokedDispatcher;Landroid/window/OnBackInvokedCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 19
    .line 20
    .line 21
    iput-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->A0:Z

    .line 22
    .line 23
    return-void

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    .line 27
    .line 28
    iput-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->A0:Z

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :catchall_1
    move-exception v0

    .line 32
    iput-boolean v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->A0:Z

    .line 33
    .line 34
    throw v0

    .line 35
    :cond_0
    :goto_0
    return-void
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
.end method

.method public final e0(Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->b0:Landroid/widget/TextView;

    .line 2
    .line 3
    if-eqz v0, :cond_3

    .line 4
    .line 5
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    goto :goto_2

    .line 10
    :cond_0
    const/4 v1, 0x0

    .line 11
    if-eqz p1, :cond_1

    .line 12
    .line 13
    iget-object p1, v0, LE3/t;->p:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_1

    .line 20
    .line 21
    const/4 p1, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const/4 p1, 0x0

    .line 24
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->b0:Landroid/widget/TextView;

    .line 25
    .line 26
    if-eqz p1, :cond_2

    .line 27
    .line 28
    goto :goto_1

    .line 29
    :cond_2
    const/16 v1, 0x8

    .line 30
    .line 31
    :goto_1
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 32
    .line 33
    .line 34
    :cond_3
    :goto_2
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final f0()V
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, LS3/j;->o()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "all"

    .line 11
    .line 12
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v3, 0x0

    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, LS3/j;->n()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-nez v1, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    goto :goto_1

    .line 30
    :cond_1
    const/4 v1, 0x0

    .line 31
    :goto_1
    iget-boolean v4, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 32
    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    const v4, 0x7f060322

    .line 36
    .line 37
    .line 38
    goto :goto_2

    .line 39
    :cond_2
    const v4, 0x7f060323

    .line 40
    .line 41
    .line 42
    :goto_2
    invoke-static {p0, v4}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    const v5, 0x7f060324

    .line 47
    .line 48
    .line 49
    invoke-static {p0, v5}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 50
    .line 51
    .line 52
    move-result v5

    .line 53
    iget-boolean v6, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 54
    .line 55
    if-eqz v6, :cond_3

    .line 56
    .line 57
    const v6, 0x7f060325

    .line 58
    .line 59
    .line 60
    goto :goto_3

    .line 61
    :cond_3
    const v6, 0x7f060326

    .line 62
    .line 63
    .line 64
    :goto_3
    invoke-static {p0, v6}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 65
    .line 66
    .line 67
    move-result v6

    .line 68
    iget-boolean v7, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 69
    .line 70
    if-eqz v7, :cond_4

    .line 71
    .line 72
    const v7, 0x7f060327

    .line 73
    .line 74
    .line 75
    goto :goto_4

    .line 76
    :cond_4
    const v7, 0x7f060328

    .line 77
    .line 78
    .line 79
    :goto_4
    invoke-static {p0, v7}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 80
    .line 81
    .line 82
    move-result v7

    .line 83
    iget-boolean v8, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->Q:Z

    .line 84
    .line 85
    if-eqz v8, :cond_5

    .line 86
    .line 87
    const v8, 0x7f060329

    .line 88
    .line 89
    .line 90
    goto :goto_5

    .line 91
    :cond_5
    const v8, 0x7f06032a

    .line 92
    .line 93
    .line 94
    :goto_5
    invoke-static {p0, v8}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    const/4 v9, 0x0

    .line 99
    :goto_6
    iget-object v10, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->c0:Ljava/util/ArrayList;

    .line 100
    .line 101
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 102
    .line 103
    .line 104
    move-result v11

    .line 105
    if-ge v9, v11, :cond_a

    .line 106
    .line 107
    iget-object v11, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->d0:Ljava/util/ArrayList;

    .line 108
    .line 109
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 110
    .line 111
    .line 112
    move-result v12

    .line 113
    if-ge v9, v12, :cond_a

    .line 114
    .line 115
    if-nez v1, :cond_6

    .line 116
    .line 117
    invoke-virtual {v10, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v10

    .line 121
    check-cast v10, LS3/g;

    .line 122
    .line 123
    iget-object v10, v10, LS3/g;->a:Ljava/lang/String;

    .line 124
    .line 125
    invoke-virtual {v10, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    .line 127
    .line 128
    move-result v10

    .line 129
    if-eqz v10, :cond_6

    .line 130
    .line 131
    const/4 v10, 0x1

    .line 132
    goto :goto_7

    .line 133
    :cond_6
    const/4 v10, 0x0

    .line 134
    :goto_7
    invoke-virtual {v11, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    check-cast v11, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 139
    .line 140
    iget-object v12, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->e0:Ljava/util/ArrayList;

    .line 141
    .line 142
    invoke-virtual {v12, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 143
    .line 144
    .line 145
    move-result-object v12

    .line 146
    check-cast v12, Landroid/widget/TextView;

    .line 147
    .line 148
    if-eqz v10, :cond_7

    .line 149
    .line 150
    move v13, v4

    .line 151
    goto :goto_8

    .line 152
    :cond_7
    move v13, v6

    .line 153
    :goto_8
    invoke-virtual {v11, v13}, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->setFillColor(I)V

    .line 154
    .line 155
    .line 156
    if-eqz v10, :cond_8

    .line 157
    .line 158
    const/4 v13, 0x0

    .line 159
    goto :goto_9

    .line 160
    :cond_8
    move v13, v7

    .line 161
    :goto_9
    invoke-virtual {v11, v13}, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->setStrokeColor(I)V

    .line 162
    .line 163
    .line 164
    if-eqz v10, :cond_9

    .line 165
    .line 166
    move v10, v5

    .line 167
    goto :goto_a

    .line 168
    :cond_9
    move v10, v8

    .line 169
    :goto_a
    invoke-virtual {v12, v10}, Landroid/widget/TextView;->setTextColor(I)V

    .line 170
    .line 171
    .line 172
    add-int/lit8 v9, v9, 0x1

    .line 173
    .line 174
    goto :goto_6

    .line 175
    :cond_a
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

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->Z()V

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->N()V

    .line 8
    .line 9
    .line 10
    invoke-static {p0}, LS3/j;->i(Landroid/content/Context;)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 15
    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-boolean v1, v0, LS3/j;->k:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    .line 21
    monitor-exit v0

    .line 22
    if-eq v1, p1, :cond_0

    .line 23
    .line 24
    const/4 p1, 0x1

    .line 25
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->T(Z)V

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 31
    throw p1

    .line 32
    :cond_0
    return-void
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 21

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    const-string v2, "winter"

    .line 4
    .line 5
    const-string v3, "summer"

    .line 6
    .line 7
    const-string v4, "spring"

    .line 8
    .line 9
    const/4 v5, 0x5

    .line 10
    const/4 v6, 0x2

    .line 11
    const/4 v8, 0x1

    .line 12
    invoke-super/range {p0 .. p1}, Lcom/anagh/openliquid/activity/BaseActivity;->onCreate(Landroid/os/Bundle;)V

    .line 13
    .line 14
    .line 15
    const v9, 0x7f0d0123

    .line 16
    .line 17
    .line 18
    invoke-virtual {v1, v9}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 22
    .line 23
    .line 24
    move-result-object v9

    .line 25
    iput-object v9, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 26
    .line 27
    new-instance v10, Lw3/k0;

    .line 28
    .line 29
    invoke-direct {v10, v9}, Lw3/k0;-><init>(Landroid/content/Context;)V

    .line 30
    .line 31
    .line 32
    iput-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->L:Lw3/k0;

    .line 33
    .line 34
    iget-object v9, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->K:Landroid/content/Context;

    .line 35
    .line 36
    invoke-static {v9}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 37
    .line 38
    .line 39
    move-result-object v9

    .line 40
    iput-object v9, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->M:Landroid/app/WallpaperManager;

    .line 41
    .line 42
    new-instance v9, LS3/j;

    .line 43
    .line 44
    invoke-direct {v9, v1}, LS3/j;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V

    .line 45
    .line 46
    .line 47
    iput-object v9, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->Z()V

    .line 50
    .line 51
    .line 52
    const v9, 0x7f120271

    .line 53
    .line 54
    .line 55
    invoke-virtual {v1, v9}, Lcom/anagh/openliquid/activity/BaseActivity;->K(I)V

    .line 56
    .line 57
    .line 58
    const v9, 0x7f0a00b2

    .line 59
    .line 60
    .line 61
    invoke-virtual {v1, v9}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 62
    .line 63
    .line 64
    move-result-object v9

    .line 65
    check-cast v9, Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 66
    .line 67
    iput-object v9, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->T:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 68
    .line 69
    const v9, 0x7f0a04ab

    .line 70
    .line 71
    .line 72
    invoke-virtual {v1, v9}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v9

    .line 76
    check-cast v9, Landroid/widget/LinearLayout;

    .line 77
    .line 78
    const v10, 0x7f0a0042

    .line 79
    .line 80
    .line 81
    invoke-virtual {v1, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 82
    .line 83
    .line 84
    move-result-object v10

    .line 85
    check-cast v10, Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 86
    .line 87
    iput-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->U:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 88
    .line 89
    const v10, 0x7f0a005f

    .line 90
    .line 91
    .line 92
    invoke-virtual {v1, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 93
    .line 94
    .line 95
    move-result-object v10

    .line 96
    check-cast v10, Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 97
    .line 98
    iput-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->V:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 99
    .line 100
    const v10, 0x7f0a0046

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 104
    .line 105
    .line 106
    move-result-object v10

    .line 107
    iput-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->W:Landroid/view/View;

    .line 108
    .line 109
    const v10, 0x7f0a04ac

    .line 110
    .line 111
    .line 112
    invoke-virtual {v1, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 113
    .line 114
    .line 115
    move-result-object v10

    .line 116
    check-cast v10, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 117
    .line 118
    iput-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->X:Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 119
    .line 120
    const v10, 0x7f0a01cb

    .line 121
    .line 122
    .line 123
    invoke-virtual {v1, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 124
    .line 125
    .line 126
    move-result-object v10

    .line 127
    check-cast v10, Landroid/widget/EditText;

    .line 128
    .line 129
    iput-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y:Landroid/widget/EditText;

    .line 130
    .line 131
    const v10, 0x7f0a04ae

    .line 132
    .line 133
    .line 134
    invoke-virtual {v1, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 135
    .line 136
    .line 137
    move-result-object v10

    .line 138
    check-cast v10, Landroid/widget/HorizontalScrollView;

    .line 139
    .line 140
    iput-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->Z:Landroid/widget/HorizontalScrollView;

    .line 141
    .line 142
    const v10, 0x7f0a04ad

    .line 143
    .line 144
    .line 145
    invoke-virtual {v1, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 146
    .line 147
    .line 148
    move-result-object v10

    .line 149
    check-cast v10, Landroid/widget/LinearLayout;

    .line 150
    .line 151
    iput-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->a0:Landroid/widget/LinearLayout;

    .line 152
    .line 153
    const v10, 0x7f0a0489

    .line 154
    .line 155
    .line 156
    invoke-virtual {v1, v10}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 157
    .line 158
    .line 159
    move-result-object v10

    .line 160
    check-cast v10, Landroid/widget/TextView;

    .line 161
    .line 162
    iput-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->b0:Landroid/widget/TextView;

    .line 163
    .line 164
    iget-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->V:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 165
    .line 166
    const v11, 0x7f080146

    .line 167
    .line 168
    .line 169
    invoke-virtual {v10, v11}, Lcom/anagh/openliquid/wallpaper/CircularIconButton;->setIconResource(I)V

    .line 170
    .line 171
    .line 172
    iget-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->V:Lcom/anagh/openliquid/wallpaper/CircularIconButton;

    .line 173
    .line 174
    new-instance v11, Lcom/anagh/openliquid/activity/H;

    .line 175
    .line 176
    invoke-direct {v11, v1, v6}, Lcom/anagh/openliquid/activity/H;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V

    .line 177
    .line 178
    .line 179
    invoke-virtual {v10, v11}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 180
    .line 181
    .line 182
    iget-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y:Landroid/widget/EditText;

    .line 183
    .line 184
    new-instance v11, Lcom/anagh/openliquid/activity/N;

    .line 185
    .line 186
    invoke-direct {v11, v1}, Lcom/anagh/openliquid/activity/N;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v10, v11}, Landroid/widget/TextView;->setOnEditorActionListener(Landroid/widget/TextView$OnEditorActionListener;)V

    .line 190
    .line 191
    .line 192
    iget-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->Y:Landroid/widget/EditText;

    .line 193
    .line 194
    new-instance v11, LB3/s;

    .line 195
    .line 196
    invoke-direct {v11, v5, v1}, LB3/s;-><init>(ILjava/lang/Object;)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {v10, v11}, Landroid/widget/TextView;->addTextChangedListener(Landroid/text/TextWatcher;)V

    .line 200
    .line 201
    .line 202
    iget-object v10, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->c0:Ljava/util/ArrayList;

    .line 203
    .line 204
    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    .line 205
    .line 206
    .line 207
    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    .line 208
    .line 209
    .line 210
    move-result-object v11

    .line 211
    invoke-virtual {v11, v6}, Ljava/util/Calendar;->get(I)I

    .line 212
    .line 213
    .line 214
    move-result v12

    .line 215
    invoke-virtual {v11, v5}, Ljava/util/Calendar;->get(I)I

    .line 216
    .line 217
    .line 218
    move-result v13

    .line 219
    invoke-static {v11}, LS3/j;->z(Ljava/util/Calendar;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object v11

    .line 223
    new-instance v14, Ljava/util/ArrayList;

    .line 224
    .line 225
    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    .line 226
    .line 227
    .line 228
    new-instance v15, Ljava/util/LinkedHashSet;

    .line 229
    .line 230
    invoke-direct {v15}, Ljava/util/LinkedHashSet;-><init>()V

    .line 231
    .line 232
    .line 233
    const-string v6, "all"

    .line 234
    .line 235
    const v0, 0x7f12027f

    .line 236
    .line 237
    .line 238
    invoke-static {v14, v15, v6, v0}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 239
    .line 240
    .line 241
    const-string v0, "featured"

    .line 242
    .line 243
    const v6, 0x7f120283

    .line 244
    .line 245
    .line 246
    invoke-static {v14, v15, v0, v6}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 247
    .line 248
    .line 249
    const/16 v0, 0xb

    .line 250
    .line 251
    const-string v5, "christmas"

    .line 252
    .line 253
    const v7, 0x7f120286

    .line 254
    .line 255
    .line 256
    const-string v6, "lunar_new_year"

    .line 257
    .line 258
    if-eq v12, v0, :cond_0

    .line 259
    .line 260
    const/16 v0, 0xa

    .line 261
    .line 262
    if-ne v12, v0, :cond_1

    .line 263
    .line 264
    const/16 v0, 0xf

    .line 265
    .line 266
    if-lt v13, v0, :cond_1

    .line 267
    .line 268
    :cond_0
    const v0, 0x7f120281

    .line 269
    .line 270
    .line 271
    goto :goto_0

    .line 272
    :cond_1
    if-eqz v12, :cond_2

    .line 273
    .line 274
    if-ne v12, v8, :cond_3

    .line 275
    .line 276
    const/16 v0, 0x14

    .line 277
    .line 278
    if-gt v13, v0, :cond_3

    .line 279
    .line 280
    :cond_2
    invoke-static {v14, v15, v6, v7}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 281
    .line 282
    .line 283
    goto :goto_1

    .line 284
    :goto_0
    invoke-static {v14, v15, v5, v0}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 285
    .line 286
    .line 287
    :cond_3
    :goto_1
    const v0, 0x7f12028b

    .line 288
    .line 289
    .line 290
    const v12, 0x7f12028c

    .line 291
    .line 292
    .line 293
    const v13, 0x7f12028e

    .line 294
    .line 295
    .line 296
    const/16 v19, -0x1

    .line 297
    .line 298
    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    .line 299
    .line 300
    .line 301
    move-result v20

    .line 302
    sparse-switch v20, :sswitch_data_0

    .line 303
    .line 304
    .line 305
    goto :goto_2

    .line 306
    :sswitch_0
    invoke-virtual {v11, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 307
    .line 308
    .line 309
    move-result v20

    .line 310
    if-nez v20, :cond_4

    .line 311
    .line 312
    goto :goto_2

    .line 313
    :cond_4
    const/16 v19, 0x2

    .line 314
    .line 315
    goto :goto_2

    .line 316
    :sswitch_1
    invoke-virtual {v11, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 317
    .line 318
    .line 319
    move-result v16

    .line 320
    if-nez v16, :cond_5

    .line 321
    .line 322
    goto :goto_2

    .line 323
    :cond_5
    const/16 v19, 0x1

    .line 324
    .line 325
    goto :goto_2

    .line 326
    :sswitch_2
    invoke-virtual {v11, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 327
    .line 328
    .line 329
    move-result v16

    .line 330
    if-nez v16, :cond_6

    .line 331
    .line 332
    goto :goto_2

    .line 333
    :cond_6
    const/16 v19, 0x0

    .line 334
    .line 335
    :goto_2
    packed-switch v19, :pswitch_data_0

    .line 336
    .line 337
    .line 338
    const v8, 0x7f120280

    .line 339
    .line 340
    .line 341
    goto :goto_3

    .line 342
    :pswitch_0
    const v8, 0x7f12028e

    .line 343
    .line 344
    .line 345
    goto :goto_3

    .line 346
    :pswitch_1
    const v8, 0x7f12028c

    .line 347
    .line 348
    .line 349
    goto :goto_3

    .line 350
    :pswitch_2
    const v8, 0x7f12028b

    .line 351
    .line 352
    .line 353
    :goto_3
    invoke-static {v14, v15, v11, v8}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 354
    .line 355
    .line 356
    const-string v8, "nature"

    .line 357
    .line 358
    const v11, 0x7f120288

    .line 359
    .line 360
    .line 361
    invoke-static {v14, v15, v8, v11}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 362
    .line 363
    .line 364
    const-string v8, "mountains"

    .line 365
    .line 366
    const v11, 0x7f120287

    .line 367
    .line 368
    .line 369
    invoke-static {v14, v15, v8, v11}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 370
    .line 371
    .line 372
    const-string v8, "ocean"

    .line 373
    .line 374
    const v11, 0x7f120289

    .line 375
    .line 376
    .line 377
    invoke-static {v14, v15, v8, v11}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 378
    .line 379
    .line 380
    const-string v8, "forest"

    .line 381
    .line 382
    const v11, 0x7f120285

    .line 383
    .line 384
    .line 385
    invoke-static {v14, v15, v8, v11}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 386
    .line 387
    .line 388
    const-string v8, "flowers"

    .line 389
    .line 390
    const v11, 0x7f120284

    .line 391
    .line 392
    .line 393
    invoke-static {v14, v15, v8, v11}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 394
    .line 395
    .line 396
    const-string v8, "sky"

    .line 397
    .line 398
    const v11, 0x7f12028a

    .line 399
    .line 400
    .line 401
    invoke-static {v14, v15, v8, v11}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 402
    .line 403
    .line 404
    const-string v8, "waterfalls"

    .line 405
    .line 406
    const v11, 0x7f12028d

    .line 407
    .line 408
    .line 409
    invoke-static {v14, v15, v8, v11}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 410
    .line 411
    .line 412
    const-string v8, "desert"

    .line 413
    .line 414
    const v11, 0x7f120282

    .line 415
    .line 416
    .line 417
    invoke-static {v14, v15, v8, v11}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 418
    .line 419
    .line 420
    const v8, 0x7f120281

    .line 421
    .line 422
    .line 423
    invoke-static {v14, v15, v5, v8}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 424
    .line 425
    .line 426
    invoke-static {v14, v15, v6, v7}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 427
    .line 428
    .line 429
    invoke-static {v14, v15, v2, v13}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 430
    .line 431
    .line 432
    invoke-static {v14, v15, v4, v0}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 433
    .line 434
    .line 435
    invoke-static {v14, v15, v3, v12}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 436
    .line 437
    .line 438
    const-string v0, "autumn"

    .line 439
    .line 440
    const v2, 0x7f120280

    .line 441
    .line 442
    .line 443
    invoke-static {v14, v15, v0, v2}, LS3/j;->a(Ljava/util/ArrayList;Ljava/util/LinkedHashSet;Ljava/lang/String;I)V

    .line 444
    .line 445
    .line 446
    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 447
    .line 448
    .line 449
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->d0:Ljava/util/ArrayList;

    .line 450
    .line 451
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 452
    .line 453
    .line 454
    iget-object v2, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->e0:Ljava/util/ArrayList;

    .line 455
    .line 456
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 457
    .line 458
    .line 459
    iget-object v3, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->a0:Landroid/widget/LinearLayout;

    .line 460
    .line 461
    invoke-virtual {v3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 462
    .line 463
    .line 464
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 465
    .line 466
    .line 467
    move-result-object v3

    .line 468
    const v4, 0x7f07038b

    .line 469
    .line 470
    .line 471
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 472
    .line 473
    .line 474
    move-result v3

    .line 475
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 476
    .line 477
    .line 478
    move-result-object v4

    .line 479
    const v5, 0x7f07038d

    .line 480
    .line 481
    .line 482
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimension(I)F

    .line 483
    .line 484
    .line 485
    move-result v4

    .line 486
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 487
    .line 488
    .line 489
    move-result-object v5

    .line 490
    const v6, 0x7f07038c

    .line 491
    .line 492
    .line 493
    invoke-virtual {v5, v6}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 494
    .line 495
    .line 496
    move-result v5

    .line 497
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 498
    .line 499
    .line 500
    move-result-object v6

    .line 501
    const v7, 0x7f07038a

    .line 502
    .line 503
    .line 504
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 505
    .line 506
    .line 507
    move-result v6

    .line 508
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 509
    .line 510
    .line 511
    move-result-object v7

    .line 512
    const v8, 0x7f07038e

    .line 513
    .line 514
    .line 515
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimension(I)F

    .line 516
    .line 517
    .line 518
    move-result v7

    .line 519
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 520
    .line 521
    .line 522
    move-result-object v8

    .line 523
    const v11, 0x7f07038f

    .line 524
    .line 525
    .line 526
    invoke-virtual {v8, v11}, Landroid/content/res/Resources;->getDimension(I)F

    .line 527
    .line 528
    .line 529
    move-result v8

    .line 530
    const/4 v11, 0x0

    .line 531
    :goto_4
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 532
    .line 533
    .line 534
    move-result v12

    .line 535
    const/4 v13, 0x0

    .line 536
    if-ge v11, v12, :cond_a

    .line 537
    .line 538
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v12

    .line 542
    check-cast v12, LS3/g;

    .line 543
    .line 544
    new-instance v14, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;

    .line 545
    .line 546
    invoke-direct {v14, v1, v13}, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 547
    .line 548
    .line 549
    invoke-virtual {v14, v4}, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->setCornerRadiusPx(F)V

    .line 550
    .line 551
    .line 552
    const/4 v13, 0x0

    .line 553
    invoke-static {v13, v7}, Ljava/lang/Math;->max(FF)F

    .line 554
    .line 555
    .line 556
    move-result v13

    .line 557
    iget v15, v14, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->p:F

    .line 558
    .line 559
    sub-float/2addr v15, v13

    .line 560
    invoke-static {v15}, Ljava/lang/Math;->abs(F)F

    .line 561
    .line 562
    .line 563
    move-result v15

    .line 564
    const v16, 0x3dcccccd    # 0.1f

    .line 565
    .line 566
    .line 567
    cmpl-float v15, v15, v16

    .line 568
    .line 569
    if-gtz v15, :cond_8

    .line 570
    .line 571
    iget v15, v14, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->q:I

    .line 572
    .line 573
    if-eqz v15, :cond_7

    .line 574
    .line 575
    goto :goto_6

    .line 576
    :cond_7
    move/from16 p1, v4

    .line 577
    .line 578
    :goto_5
    const/4 v4, 0x1

    .line 579
    goto :goto_7

    .line 580
    :cond_8
    :goto_6
    iput v13, v14, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->p:F

    .line 581
    .line 582
    const/4 v15, 0x0

    .line 583
    iput v15, v14, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->q:I

    .line 584
    .line 585
    move/from16 p1, v4

    .line 586
    .line 587
    iget-object v4, v14, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->n:Landroid/graphics/Paint;

    .line 588
    .line 589
    invoke-virtual {v4, v13}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 590
    .line 591
    .line 592
    invoke-virtual {v4, v15}, Landroid/graphics/Paint;->setColor(I)V

    .line 593
    .line 594
    .line 595
    invoke-virtual {v14}, Landroid/view/View;->getWidth()I

    .line 596
    .line 597
    .line 598
    move-result v4

    .line 599
    invoke-virtual {v14}, Landroid/view/View;->getHeight()I

    .line 600
    .line 601
    .line 602
    move-result v13

    .line 603
    invoke-virtual {v14, v4, v13}, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->a(II)V

    .line 604
    .line 605
    .line 606
    invoke-virtual {v14}, Landroid/view/View;->invalidate()V

    .line 607
    .line 608
    .line 609
    goto :goto_5

    .line 610
    :goto_7
    invoke-virtual {v14, v4}, Landroid/view/View;->setClickable(Z)V

    .line 611
    .line 612
    .line 613
    invoke-virtual {v14, v4}, Landroid/view/View;->setFocusable(Z)V

    .line 614
    .line 615
    .line 616
    new-instance v13, Landroid/widget/LinearLayout$LayoutParams;

    .line 617
    .line 618
    const/4 v15, -0x2

    .line 619
    invoke-direct {v13, v15, v3}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 620
    .line 621
    .line 622
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 623
    .line 624
    .line 625
    move-result v16

    .line 626
    const/16 v18, 0x1

    .line 627
    .line 628
    add-int/lit8 v4, v16, -0x1

    .line 629
    .line 630
    if-ge v11, v4, :cond_9

    .line 631
    .line 632
    invoke-virtual {v13, v6}, Landroid/view/ViewGroup$MarginLayoutParams;->setMarginEnd(I)V

    .line 633
    .line 634
    .line 635
    :cond_9
    invoke-virtual {v14, v13}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 636
    .line 637
    .line 638
    const/4 v4, 0x0

    .line 639
    invoke-virtual {v14, v5, v4, v5, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 640
    .line 641
    .line 642
    new-instance v13, Landroid/widget/TextView;

    .line 643
    .line 644
    invoke-direct {v13, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    .line 645
    .line 646
    .line 647
    iget v12, v12, LS3/g;->b:I

    .line 648
    .line 649
    invoke-virtual {v13, v12}, Landroid/widget/TextView;->setText(I)V

    .line 650
    .line 651
    .line 652
    const/16 v12, 0x11

    .line 653
    .line 654
    invoke-virtual {v13, v12}, Landroid/widget/TextView;->setGravity(I)V

    .line 655
    .line 656
    .line 657
    const/4 v12, 0x1

    .line 658
    invoke-virtual {v13, v12}, Landroid/widget/TextView;->setSingleLine(Z)V

    .line 659
    .line 660
    .line 661
    invoke-virtual {v13, v4}, Landroid/widget/TextView;->setIncludeFontPadding(Z)V

    .line 662
    .line 663
    .line 664
    invoke-virtual {v13, v4, v8}, Landroid/widget/TextView;->setTextSize(IF)V

    .line 665
    .line 666
    .line 667
    sget-object v4, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 668
    .line 669
    invoke-static {v4, v12}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 670
    .line 671
    .line 672
    move-result-object v4

    .line 673
    invoke-virtual {v13, v4}, Landroid/widget/TextView;->setTypeface(Landroid/graphics/Typeface;)V

    .line 674
    .line 675
    .line 676
    new-instance v4, Landroid/widget/FrameLayout$LayoutParams;

    .line 677
    .line 678
    const/16 v12, 0x11

    .line 679
    .line 680
    invoke-direct {v4, v15, v15, v12}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 681
    .line 682
    .line 683
    invoke-virtual {v14, v13, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 684
    .line 685
    .line 686
    new-instance v4, LD3/g;

    .line 687
    .line 688
    const/4 v12, 0x5

    .line 689
    invoke-direct {v4, v11, v12, v1}, LD3/g;-><init>(IILjava/lang/Object;)V

    .line 690
    .line 691
    .line 692
    invoke-virtual {v14, v4}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 693
    .line 694
    .line 695
    iget-object v4, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->a0:Landroid/widget/LinearLayout;

    .line 696
    .line 697
    invoke-virtual {v4, v14}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 698
    .line 699
    .line 700
    invoke-virtual {v0, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 701
    .line 702
    .line 703
    invoke-virtual {v2, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 704
    .line 705
    .line 706
    const/16 v18, 0x1

    .line 707
    .line 708
    add-int/lit8 v11, v11, 0x1

    .line 709
    .line 710
    move/from16 v4, p1

    .line 711
    .line 712
    goto/16 :goto_4

    .line 713
    .line 714
    :cond_a
    const v0, 0x7f0a00b0

    .line 715
    .line 716
    .line 717
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 718
    .line 719
    .line 720
    move-result-object v0

    .line 721
    const v2, 0x7f0a0313

    .line 722
    .line 723
    .line 724
    invoke-virtual {v1, v2}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 725
    .line 726
    .line 727
    move-result-object v2

    .line 728
    check-cast v2, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;

    .line 729
    .line 730
    const v3, 0x7f0a0202

    .line 731
    .line 732
    .line 733
    invoke-virtual {v1, v3}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 734
    .line 735
    .line 736
    move-result-object v3

    .line 737
    check-cast v3, Landroidx/recyclerview/widget/RecyclerView;

    .line 738
    .line 739
    iput-object v3, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 740
    .line 741
    invoke-virtual {v1}, Landroidx/appcompat/app/AppCompatActivity;->getResources()Landroid/content/res/Resources;

    .line 742
    .line 743
    .line 744
    move-result-object v3

    .line 745
    const v4, 0x7f070087

    .line 746
    .line 747
    .line 748
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 749
    .line 750
    .line 751
    move-result v3

    .line 752
    new-instance v4, Landroidx/recyclerview/widget/GridLayoutManager;

    .line 753
    .line 754
    const/4 v5, 0x3

    .line 755
    invoke-direct {v4, v5}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(I)V

    .line 756
    .line 757
    .line 758
    new-instance v5, LE3/t;

    .line 759
    .line 760
    iget v6, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->O:I

    .line 761
    .line 762
    invoke-direct {v5, v1, v6, v3}, LE3/t;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;II)V

    .line 763
    .line 764
    .line 765
    iput-object v5, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 766
    .line 767
    iput-object v1, v5, LE3/t;->v:Lcom/anagh/openliquid/activity/WallpaperActivity;

    .line 768
    .line 769
    new-instance v5, Lcom/anagh/openliquid/activity/P;

    .line 770
    .line 771
    invoke-direct {v5, v1}, Lcom/anagh/openliquid/activity/P;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V

    .line 772
    .line 773
    .line 774
    iput-object v5, v4, Landroidx/recyclerview/widget/GridLayoutManager;->K:Lr0/n;

    .line 775
    .line 776
    iget-object v5, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 777
    .line 778
    invoke-virtual {v5, v4}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Lr0/L;)V

    .line 779
    .line 780
    .line 781
    iget-object v5, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 782
    .line 783
    const/4 v15, 0x0

    .line 784
    invoke-virtual {v5, v15}, Landroidx/recyclerview/widget/RecyclerView;->setNestedScrollingEnabled(Z)V

    .line 785
    .line 786
    .line 787
    iget-object v5, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 788
    .line 789
    const/16 v6, 0xc

    .line 790
    .line 791
    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/RecyclerView;->setItemViewCacheSize(I)V

    .line 792
    .line 793
    .line 794
    iget-object v5, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 795
    .line 796
    new-instance v6, LE3/c;

    .line 797
    .line 798
    invoke-direct {v6, v3}, LE3/c;-><init>(I)V

    .line 799
    .line 800
    .line 801
    invoke-virtual {v5, v6}, Landroidx/recyclerview/widget/RecyclerView;->l(Lr0/J;)V

    .line 802
    .line 803
    .line 804
    iget-object v3, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 805
    .line 806
    iget-object v5, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 807
    .line 808
    invoke-virtual {v3, v5}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 809
    .line 810
    .line 811
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/util/overscroll/OverScrollLayout;->setOnOverScrollFinishListener(Lx3/a;)V

    .line 812
    .line 813
    .line 814
    iget-object v2, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->T:Lcom/anagh/openliquid/internal/util/RealTimeBlurView;

    .line 815
    .line 816
    iget-object v3, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 817
    .line 818
    const/4 v12, 0x1

    .line 819
    new-array v5, v12, [Landroid/view/View;

    .line 820
    .line 821
    const/16 v17, 0x0

    .line 822
    .line 823
    aput-object v3, v5, v17

    .line 824
    .line 825
    invoke-virtual {v1, v2, v0, v5}, Lcom/anagh/openliquid/activity/BaseActivity;->J(Lcom/anagh/openliquid/internal/util/RealTimeBlurView;Landroid/view/View;[Landroid/view/View;)V

    .line 826
    .line 827
    .line 828
    new-instance v0, Lcom/anagh/openliquid/activity/w;

    .line 829
    .line 830
    invoke-direct {v0, v1, v12}, Lcom/anagh/openliquid/activity/w;-><init>(Lcom/anagh/openliquid/activity/BaseActivity;I)V

    .line 831
    .line 832
    .line 833
    invoke-virtual {v9, v0}, Landroid/view/View;->addOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 834
    .line 835
    .line 836
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 837
    .line 838
    new-instance v2, Lcom/anagh/openliquid/activity/Q;

    .line 839
    .line 840
    invoke-direct {v2, v1, v4}, Lcom/anagh/openliquid/activity/Q;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;Landroidx/recyclerview/widget/GridLayoutManager;)V

    .line 841
    .line 842
    .line 843
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->m(Lr0/Q;)V

    .line 844
    .line 845
    .line 846
    const v0, 0x7f0a027d

    .line 847
    .line 848
    .line 849
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 850
    .line 851
    .line 852
    move-result-object v0

    .line 853
    check-cast v0, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 854
    .line 855
    iput-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 856
    .line 857
    const v0, 0x7f0a04aa

    .line 858
    .line 859
    .line 860
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    check-cast v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 865
    .line 866
    iput-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 867
    .line 868
    const v0, 0x7f0a00cc

    .line 869
    .line 870
    .line 871
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 872
    .line 873
    .line 874
    move-result-object v0

    .line 875
    check-cast v0, Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 876
    .line 877
    iput-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->i0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 878
    .line 879
    const v0, 0x7f0a00cb

    .line 880
    .line 881
    .line 882
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 883
    .line 884
    .line 885
    move-result-object v0

    .line 886
    check-cast v0, Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 887
    .line 888
    iput-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->j0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 889
    .line 890
    const v0, 0x7f0a0336

    .line 891
    .line 892
    .line 893
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 894
    .line 895
    .line 896
    move-result-object v0

    .line 897
    check-cast v0, Landroid/widget/FrameLayout;

    .line 898
    .line 899
    iput-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->k0:Landroid/widget/FrameLayout;

    .line 900
    .line 901
    const v0, 0x7f0a0337

    .line 902
    .line 903
    .line 904
    invoke-virtual {v1, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    .line 905
    .line 906
    .line 907
    move-result-object v0

    .line 908
    check-cast v0, Landroidx/appcompat/widget/AppCompatImageView;

    .line 909
    .line 910
    iput-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->l0:Landroidx/appcompat/widget/AppCompatImageView;

    .line 911
    .line 912
    const v0, 0x7f010027

    .line 913
    .line 914
    .line 915
    invoke-static {v1, v0}, Landroid/view/animation/AnimationUtils;->loadAnimation(Landroid/content/Context;I)Landroid/view/animation/Animation;

    .line 916
    .line 917
    .line 918
    move-result-object v0

    .line 919
    iput-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->m0:Landroid/view/animation/Animation;

    .line 920
    .line 921
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->i0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 922
    .line 923
    const v2, 0x7f1201d8

    .line 924
    .line 925
    .line 926
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 927
    .line 928
    .line 929
    move-result-object v2

    .line 930
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;->setButtonLabel(Ljava/lang/CharSequence;)V

    .line 931
    .line 932
    .line 933
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->j0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 934
    .line 935
    const v2, 0x7f1201d5

    .line 936
    .line 937
    .line 938
    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 939
    .line 940
    .line 941
    move-result-object v2

    .line 942
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;->setButtonLabel(Ljava/lang/CharSequence;)V

    .line 943
    .line 944
    .line 945
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->j0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 946
    .line 947
    const v2, 0x7f060318

    .line 948
    .line 949
    .line 950
    invoke-static {v1, v2}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 951
    .line 952
    .line 953
    move-result v2

    .line 954
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;->setGlassTintColor(I)V

    .line 955
    .line 956
    .line 957
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->i0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 958
    .line 959
    new-instance v2, Lcom/anagh/openliquid/activity/H;

    .line 960
    .line 961
    const/4 v15, 0x0

    .line 962
    invoke-direct {v2, v1, v15}, Lcom/anagh/openliquid/activity/H;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V

    .line 963
    .line 964
    .line 965
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 966
    .line 967
    .line 968
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->j0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 969
    .line 970
    new-instance v2, Lcom/anagh/openliquid/activity/H;

    .line 971
    .line 972
    const/4 v12, 0x1

    .line 973
    invoke-direct {v2, v1, v12}, Lcom/anagh/openliquid/activity/H;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;I)V

    .line 974
    .line 975
    .line 976
    invoke-virtual {v0, v2}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 977
    .line 978
    .line 979
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 980
    .line 981
    new-instance v2, Lcom/anagh/openliquid/activity/I;

    .line 982
    .line 983
    invoke-direct {v2, v1}, Lcom/anagh/openliquid/activity/I;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V

    .line 984
    .line 985
    .line 986
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->setOnViewportChangedListener(LS3/b;)V

    .line 987
    .line 988
    .line 989
    invoke-virtual {v1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->N()V

    .line 990
    .line 991
    .line 992
    new-instance v0, Landroidx/fragment/app/u;

    .line 993
    .line 994
    invoke-direct {v0, v1, v12}, Landroidx/fragment/app/u;-><init>(Landroidx/appcompat/app/AppCompatActivity;I)V

    .line 995
    .line 996
    .line 997
    iget-object v2, v1, Landroidx/activity/ComponentActivity;->q:Landroidx/activity/g;

    .line 998
    .line 999
    invoke-virtual {v2, v1, v0}, Landroidx/activity/g;->a(Landroidx/lifecycle/r;Landroidx/fragment/app/u;)V

    .line 1000
    .line 1001
    .line 1002
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 1003
    .line 1004
    const/16 v2, 0x21

    .line 1005
    .line 1006
    if-lt v0, v2, :cond_b

    .line 1007
    .line 1008
    new-instance v2, Lcom/anagh/openliquid/activity/O;

    .line 1009
    .line 1010
    invoke-direct {v2, v1}, Lcom/anagh/openliquid/activity/O;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V

    .line 1011
    .line 1012
    .line 1013
    iput-object v2, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->z0:Lcom/anagh/openliquid/activity/O;

    .line 1014
    .line 1015
    :cond_b
    const-string v2, "connectivity"

    .line 1016
    .line 1017
    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 1018
    .line 1019
    .line 1020
    move-result-object v2

    .line 1021
    check-cast v2, Landroid/net/ConnectivityManager;

    .line 1022
    .line 1023
    if-nez v2, :cond_c

    .line 1024
    .line 1025
    goto :goto_8

    .line 1026
    :cond_c
    const/16 v3, 0x18

    .line 1027
    .line 1028
    if-lt v0, v3, :cond_d

    .line 1029
    .line 1030
    new-instance v0, Landroidx/work/impl/constraints/trackers/e;

    .line 1031
    .line 1032
    const/4 v3, 0x4

    .line 1033
    invoke-direct {v0, v3, v1}, Landroidx/work/impl/constraints/trackers/e;-><init>(ILjava/lang/Object;)V

    .line 1034
    .line 1035
    .line 1036
    iput-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->B0:Landroidx/work/impl/constraints/trackers/e;

    .line 1037
    .line 1038
    :try_start_0
    invoke-static {v2, v0}, Lcom/anagh/openliquid/internal/compat/u;->m(Landroid/net/ConnectivityManager;Landroidx/work/impl/constraints/trackers/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1039
    .line 1040
    .line 1041
    goto :goto_8

    .line 1042
    :catchall_0
    move-exception v0

    .line 1043
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 1044
    .line 1045
    .line 1046
    goto :goto_8

    .line 1047
    :cond_d
    new-instance v0, Lcom/anagh/openliquid/activity/WallpaperActivity$8;

    .line 1048
    .line 1049
    invoke-direct {v0, v1}, Lcom/anagh/openliquid/activity/WallpaperActivity$8;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;)V

    .line 1050
    .line 1051
    .line 1052
    iput-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->C0:Landroid/content/BroadcastReceiver;

    .line 1053
    .line 1054
    new-instance v2, Landroid/content/IntentFilter;

    .line 1055
    .line 1056
    const-string v3, "android.net.conn.CONNECTIVITY_CHANGE"

    .line 1057
    .line 1058
    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    .line 1059
    .line 1060
    .line 1061
    const/4 v3, 0x4

    .line 1062
    invoke-static {v1, v0, v2, v13, v3}, Landroid/support/v4/media/session/i;->D(Landroid/content/Context;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Landroid/os/Handler;I)Landroid/content/Intent;

    .line 1063
    .line 1064
    .line 1065
    :goto_8
    iget-object v0, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 1066
    .line 1067
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 1068
    .line 1069
    .line 1070
    move-result v0

    .line 1071
    iget-object v2, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 1072
    .line 1073
    invoke-virtual {v2}, LS3/j;->p()Ljava/util/ArrayList;

    .line 1074
    .line 1075
    .line 1076
    move-result-object v2

    .line 1077
    iget-object v3, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 1078
    .line 1079
    invoke-virtual {v3, v2}, LE3/t;->t(Ljava/util/ArrayList;)V

    .line 1080
    .line 1081
    .line 1082
    iget-object v2, v1, Lcom/anagh/openliquid/activity/WallpaperActivity;->S:LE3/t;

    .line 1083
    .line 1084
    const/4 v12, 0x1

    .line 1085
    invoke-virtual {v2, v12}, LE3/t;->u(Z)V

    .line 1086
    .line 1087
    .line 1088
    invoke-virtual {v1}, Lcom/anagh/openliquid/activity/BaseActivity;->F()V

    .line 1089
    .line 1090
    .line 1091
    sget-object v2, Lcom/anagh/openliquid/internal/f3;->o:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 1092
    .line 1093
    new-instance v3, Lcom/anagh/openliquid/activity/G;

    .line 1094
    .line 1095
    const/4 v15, 0x0

    .line 1096
    invoke-direct {v3, v1, v0, v15}, Lcom/anagh/openliquid/activity/G;-><init>(Lcom/anagh/openliquid/activity/WallpaperActivity;II)V

    .line 1097
    .line 1098
    .line 1099
    invoke-virtual {v2, v3}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 1100
    .line 1101
    .line 1102
    return-void

    .line 1103
    :sswitch_data_0
    .sparse-switch
        -0x3562fdf3 -> :sswitch_2
        -0x351ec051 -> :sswitch_1
        -0x2ef3e93b -> :sswitch_0
    .end sparse-switch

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
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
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
    .line 2634
    .line 2635
    .line 2636
    .line 2637
    .line 2638
    .line 2639
    .line 2640
    .line 2641
    .line 2642
    .line 2643
    .line 2644
    .line 2645
    .line 2646
    .line 2647
    .line 2648
    .line 2649
    .line 2650
    .line 2651
    .line 2652
    .line 2653
    .line 2654
    .line 2655
    .line 2656
    .line 2657
    .line 2658
    .line 2659
    .line 2660
    .line 2661
    .line 2662
    .line 2663
    .line 2664
    .line 2665
    .line 2666
    .line 2667
    .line 2668
    .line 2669
    .line 2670
    .line 2671
    .line 2672
    .line 2673
    .line 2674
    .line 2675
    .line 2676
    .line 2677
    .line 2678
    .line 2679
    .line 2680
    .line 2681
    .line 2682
    .line 2683
    .line 2684
    .line 2685
    .line 2686
    .line 2687
    .line 2688
    .line 2689
    .line 2690
    .line 2691
    .line 2692
    .line 2693
    .line 2694
    .line 2695
    .line 2696
    .line 2697
    .line 2698
    .line 2699
    .line 2700
    .line 2701
    .line 2702
    .line 2703
    .line 2704
    .line 2705
    .line 2706
    .line 2707
    .line 2708
    .line 2709
    .line 2710
    .line 2711
    .line 2712
    .line 2713
    .line 2714
    .line 2715
    .line 2716
    .line 2717
    .line 2718
    .line 2719
    .line 2720
    .line 2721
    .line 2722
    .line 2723
    .line 2724
    .line 2725
    .line 2726
    .line 2727
    .line 2728
    .line 2729
    .line 2730
    .line 2731
    .line 2732
    .line 2733
    .line 2734
    .line 2735
    .line 2736
    .line 2737
    .line 2738
    .line 2739
    .line 2740
    .line 2741
    .line 2742
    .line 2743
    .line 2744
    .line 2745
    .line 2746
    .line 2747
    .line 2748
    .line 2749
    .line 2750
    .line 2751
    .line 2752
    .line 2753
    .line 2754
    .line 2755
    .line 2756
    .line 2757
    .line 2758
    .line 2759
    .line 2760
    .line 2761
    .line 2762
    .line 2763
    .line 2764
    .line 2765
    .line 2766
    .line 2767
    .line 2768
    .line 2769
    .line 2770
    .line 2771
    .line 2772
    .line 2773
    .line 2774
    .line 2775
    .line 2776
    .line 2777
    .line 2778
    .line 2779
    .line 2780
    .line 2781
    .line 2782
    .line 2783
    .line 2784
    .line 2785
    .line 2786
    .line 2787
    .line 2788
    .line 2789
    .line 2790
    .line 2791
    .line 2792
    .line 2793
    .line 2794
    .line 2795
    .line 2796
    .line 2797
    .line 2798
    .line 2799
    .line 2800
    .line 2801
    .line 2802
    .line 2803
    .line 2804
    .line 2805
    .line 2806
    .line 2807
    .line 2808
    .line 2809
    .line 2810
    .line 2811
    .line 2812
    .line 2813
    .line 2814
    .line 2815
    .line 2816
    .line 2817
    .line 2818
    .line 2819
    .line 2820
    .line 2821
    .line 2822
    .line 2823
    .line 2824
    .line 2825
    .line 2826
    .line 2827
    .line 2828
    .line 2829
    .line 2830
    .line 2831
    .line 2832
    .line 2833
    .line 2834
    .line 2835
    .line 2836
    .line 2837
    .line 2838
    .line 2839
    .line 2840
    .line 2841
    .line 2842
    .line 2843
    .line 2844
    .line 2845
    .line 2846
    .line 2847
    .line 2848
    .line 2849
    .line 2850
    .line 2851
    .line 2852
    .line 2853
    .line 2854
    .line 2855
    .line 2856
    .line 2857
    .line 2858
    .line 2859
    .line 2860
    .line 2861
    .line 2862
    .line 2863
    .line 2864
    .line 2865
    .line 2866
    .line 2867
    .line 2868
    .line 2869
    .line 2870
    .line 2871
    .line 2872
    .line 2873
    .line 2874
    .line 2875
    .line 2876
    .line 2877
    .line 2878
    .line 2879
    .line 2880
    .line 2881
    .line 2882
    .line 2883
    .line 2884
    .line 2885
    .line 2886
    .line 2887
    .line 2888
    .line 2889
    .line 2890
    .line 2891
    .line 2892
    .line 2893
    .line 2894
    .line 2895
    .line 2896
    .line 2897
    .line 2898
    .line 2899
    .line 2900
    .line 2901
    .line 2902
    .line 2903
    .line 2904
    .line 2905
    .line 2906
    .line 2907
    .line 2908
    .line 2909
    .line 2910
    .line 2911
    .line 2912
    .line 2913
    .line 2914
    .line 2915
    .line 2916
    .line 2917
    .line 2918
    .line 2919
    .line 2920
    .line 2921
    .line 2922
    .line 2923
    .line 2924
    .line 2925
    .line 2926
    .line 2927
    .line 2928
    .line 2929
    .line 2930
    .line 2931
    .line 2932
    .line 2933
    .line 2934
    .line 2935
    .line 2936
    .line 2937
    .line 2938
    .line 2939
    .line 2940
    .line 2941
    .line 2942
    .line 2943
    .line 2944
    .line 2945
    .line 2946
    .line 2947
    .line 2948
    .line 2949
    .line 2950
    .line 2951
    .line 2952
    .line 2953
    .line 2954
    .line 2955
    .line 2956
    .line 2957
    .line 2958
    .line 2959
    .line 2960
    .line 2961
    .line 2962
    .line 2963
    .line 2964
    .line 2965
    .line 2966
    .line 2967
    .line 2968
    .line 2969
    .line 2970
    .line 2971
    .line 2972
    .line 2973
    .line 2974
    .line 2975
    .line 2976
    .line 2977
    .line 2978
    .line 2979
    .line 2980
    .line 2981
    .line 2982
    .line 2983
    .line 2984
    .line 2985
    .line 2986
    .line 2987
    .line 2988
    .line 2989
    .line 2990
    .line 2991
    .line 2992
    .line 2993
    .line 2994
    .line 2995
    .line 2996
    .line 2997
    .line 2998
    .line 2999
    .line 3000
    .line 3001
    .line 3002
    .line 3003
    .line 3004
    .line 3005
    .line 3006
    .line 3007
    .line 3008
    .line 3009
    .line 3010
    .line 3011
    .line 3012
    .line 3013
    .line 3014
    .line 3015
    .line 3016
    .line 3017
    .line 3018
    .line 3019
    .line 3020
    .line 3021
    .line 3022
    .line 3023
    .line 3024
    .line 3025
    .line 3026
    .line 3027
    .line 3028
    .line 3029
    .line 3030
    .line 3031
    .line 3032
    .line 3033
    .line 3034
    .line 3035
    .line 3036
    .line 3037
    .line 3038
    .line 3039
    .line 3040
    .line 3041
    .line 3042
    .line 3043
    .line 3044
    .line 3045
    .line 3046
    .line 3047
    .line 3048
    .line 3049
    .line 3050
    .line 3051
    .line 3052
    .line 3053
    .line 3054
    .line 3055
    .line 3056
    .line 3057
    .line 3058
    .line 3059
    .line 3060
    .line 3061
    .line 3062
    .line 3063
    .line 3064
    .line 3065
    .line 3066
    .line 3067
    .line 3068
    .line 3069
    .line 3070
    .line 3071
    .line 3072
    .line 3073
    .line 3074
    .line 3075
    .line 3076
    .line 3077
    .line 3078
    .line 3079
    .line 3080
    .line 3081
    .line 3082
    .line 3083
    .line 3084
    .line 3085
    .line 3086
    .line 3087
    .line 3088
    .line 3089
    .line 3090
    .line 3091
    .line 3092
    .line 3093
    .line 3094
    .line 3095
    .line 3096
    .line 3097
    .line 3098
    .line 3099
    .line 3100
    .line 3101
    .line 3102
    .line 3103
    .line 3104
    .line 3105
    .line 3106
    .line 3107
    .line 3108
    .line 3109
    .line 3110
    .line 3111
    .line 3112
.end method

.method public final onDestroy()V
    .locals 3

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->q0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 7
    .line 8
    .line 9
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->r0:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 10
    .line 11
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    .line 12
    .line 13
    .line 14
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 15
    .line 16
    const/16 v1, 0x21

    .line 17
    .line 18
    if-lt v0, v1, :cond_0

    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->d0()V

    .line 21
    .line 22
    .line 23
    :cond_0
    const/16 v1, 0x18

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    if-lt v0, v1, :cond_2

    .line 27
    .line 28
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->B0:Landroidx/work/impl/constraints/trackers/e;

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    const-string v0, "connectivity"

    .line 33
    .line 34
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v0

    .line 38
    check-cast v0, Landroid/net/ConnectivityManager;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    :try_start_0
    iget-object v1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->B0:Landroidx/work/impl/constraints/trackers/e;

    .line 43
    .line 44
    invoke-virtual {v0, v1}, Landroid/net/ConnectivityManager;->unregisterNetworkCallback(Landroid/net/ConnectivityManager$NetworkCallback;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    .line 46
    .line 47
    :catchall_0
    :cond_1
    iput-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->B0:Landroidx/work/impl/constraints/trackers/e;

    .line 48
    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->C0:Landroid/content/BroadcastReceiver;

    .line 51
    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    :try_start_1
    invoke-virtual {p0, v0}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 55
    .line 56
    .line 57
    :catchall_1
    iput-object v2, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->C0:Landroid/content/BroadcastReceiver;

    .line 58
    .line 59
    :cond_3
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->n0:Landroid/os/Handler;

    .line 60
    .line 61
    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->P()V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->O()V

    .line 68
    .line 69
    .line 70
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->l0:Landroidx/appcompat/widget/AppCompatImageView;

    .line 71
    .line 72
    if-eqz v0, :cond_4

    .line 73
    .line 74
    invoke-virtual {v0}, Landroid/view/View;->clearAnimation()V

    .line 75
    .line 76
    .line 77
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->g0:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 78
    .line 79
    if-eqz v0, :cond_5

    .line 80
    .line 81
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 86
    .line 87
    .line 88
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->h0:Lcom/anagh/openliquid/wallpaper/WallpaperCropView;

    .line 89
    .line 90
    if-eqz v0, :cond_6

    .line 91
    .line 92
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->h()V

    .line 93
    .line 94
    .line 95
    invoke-virtual {v0}, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->c()V

    .line 96
    .line 97
    .line 98
    iput-object v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->F:LS3/b;

    .line 99
    .line 100
    iput-object v2, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->r:Landroid/graphics/Bitmap;

    .line 101
    .line 102
    const/4 v1, 0x0

    .line 103
    iput v1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->s:I

    .line 104
    .line 105
    iput v1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->t:I

    .line 106
    .line 107
    iput-boolean v1, v0, Lcom/anagh/openliquid/wallpaper/WallpaperCropView;->v:Z

    .line 108
    .line 109
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->i0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 110
    .line 111
    if-eqz v0, :cond_7

    .line 112
    .line 113
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M()V

    .line 114
    .line 115
    .line 116
    :cond_7
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->j0:Lcom/anagh/openliquid/wallpaper/LiquidGlassCircleButton;

    .line 117
    .line 118
    if-eqz v0, :cond_8

    .line 119
    .line 120
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M()V

    .line 121
    .line 122
    .line 123
    :cond_8
    iget-object v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->R:Landroidx/recyclerview/widget/RecyclerView;

    .line 124
    .line 125
    if-eqz v0, :cond_9

    .line 126
    .line 127
    invoke-virtual {v0, v2}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Lr0/D;)V

    .line 128
    .line 129
    .line 130
    :cond_9
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    .line 131
    .line 132
    .line 133
    return-void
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

.method public final q(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->x0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    if-ne p1, v0, :cond_1

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/activity/WallpaperActivity;->T(Z)V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_1
    const/4 v0, 0x2

    .line 14
    if-ne p1, v0, :cond_2

    .line 15
    .line 16
    iget-object p1, p0, Lcom/anagh/openliquid/activity/WallpaperActivity;->N:LS3/j;

    .line 17
    .line 18
    invoke-virtual {p1}, LS3/j;->s()Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    if-eqz p1, :cond_2

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/activity/WallpaperActivity;->T(Z)V

    .line 26
    .line 27
    .line 28
    :cond_2
    :goto_0
    return-void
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
