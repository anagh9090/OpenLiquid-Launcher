.class public Lcom/anagh/openliquid/internal/FastBitmapDrawable;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# static fields
.field public static final G:Lcom/anagh/openliquid/internal/s0;

.field public static final H:Landroid/util/SparseArray;

.field public static final I:Landroid/graphics/PorterDuffXfermode;

.field public static final J:Landroid/graphics/ColorMatrixColorFilter;

.field public static final K:[I

.field public static final L:[I

.field public static final M:[I

.field public static final N:[F

.field public static final O:Ljava/lang/Object;

.field public static final P:Landroid/graphics/Paint;

.field public static final Q:Landroid/graphics/Paint;

.field public static final R:Landroid/util/LruCache;

.field public static final S:Ljava/util/WeakHashMap;

.field public static final T:Ljava/util/WeakHashMap;

.field public static final U:Ljava/util/WeakHashMap;


# instance fields
.field public A:Z

.field public B:Z

.field public C:Z

.field public D:I

.field public E:I

.field public F:Landroid/graphics/Bitmap;

.field public final a:Landroid/graphics/Paint;

.field public final b:Landroid/graphics/Bitmap;

.field public final c:I

.field public d:Lcom/anagh/openliquid/internal/u0;

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:Landroid/animation/AnimatorSet;

.field public final j:F

.field public final k:Landroid/graphics/RectF;

.field public final l:Landroid/graphics/RectF;

.field public final m:Z

.field public final n:Landroid/graphics/Paint;

.field public o:Landroid/graphics/Bitmap;

.field public p:Landroid/graphics/Bitmap;

.field public q:I

.field public r:Z

.field public s:I

.field public t:Landroid/graphics/Paint;

.field public u:Landroid/graphics/Bitmap;

.field public v:Z

.field public w:Z

.field public x:Landroid/graphics/ColorMatrixColorFilter;

.field public y:Landroid/graphics/ColorFilter;

.field public z:Landroid/graphics/ColorFilter;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/16 v0, 0x9

    .line 2
    .line 3
    new-instance v1, Lcom/anagh/openliquid/internal/s0;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    sput-object v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->G:Lcom/anagh/openliquid/internal/s0;

    .line 9
    .line 10
    new-instance v1, Landroid/util/SparseArray;

    .line 11
    .line 12
    invoke-direct {v1}, Landroid/util/SparseArray;-><init>()V

    .line 13
    .line 14
    .line 15
    sput-object v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->H:Landroid/util/SparseArray;

    .line 16
    .line 17
    new-instance v1, Landroid/graphics/PorterDuffXfermode;

    .line 18
    .line 19
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->OVERLAY:Landroid/graphics/PorterDuff$Mode;

    .line 20
    .line 21
    invoke-direct {v1, v2}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    .line 22
    .line 23
    .line 24
    sput-object v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->I:Landroid/graphics/PorterDuffXfermode;

    .line 25
    .line 26
    new-instance v1, Landroid/graphics/ColorMatrixColorFilter;

    .line 27
    .line 28
    const/16 v2, 0x14

    .line 29
    .line 30
    new-array v2, v2, [F

    .line 31
    .line 32
    fill-array-data v2, :array_0

    .line 33
    .line 34
    .line 35
    invoke-direct {v1, v2}, Landroid/graphics/ColorMatrixColorFilter;-><init>([F)V

    .line 36
    .line 37
    .line 38
    sput-object v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->J:Landroid/graphics/ColorMatrixColorFilter;

    .line 39
    .line 40
    new-array v2, v0, [I

    .line 41
    .line 42
    fill-array-data v2, :array_1

    .line 43
    .line 44
    .line 45
    sput-object v2, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->K:[I

    .line 46
    .line 47
    new-array v2, v0, [I

    .line 48
    .line 49
    fill-array-data v2, :array_2

    .line 50
    .line 51
    .line 52
    sput-object v2, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->L:[I

    .line 53
    .line 54
    new-array v2, v0, [I

    .line 55
    .line 56
    fill-array-data v2, :array_3

    .line 57
    .line 58
    .line 59
    sput-object v2, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->M:[I

    .line 60
    .line 61
    new-array v0, v0, [F

    .line 62
    .line 63
    fill-array-data v0, :array_4

    .line 64
    .line 65
    .line 66
    sput-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->N:[F

    .line 67
    .line 68
    new-instance v0, Ljava/lang/Object;

    .line 69
    .line 70
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 71
    .line 72
    .line 73
    sput-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->O:Ljava/lang/Object;

    .line 74
    .line 75
    new-instance v0, Landroid/graphics/Paint;

    .line 76
    .line 77
    const/4 v2, 0x2

    .line 78
    invoke-direct {v0, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 79
    .line 80
    .line 81
    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 82
    .line 83
    .line 84
    sput-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->P:Landroid/graphics/Paint;

    .line 85
    .line 86
    new-instance v0, Landroid/graphics/Paint;

    .line 87
    .line 88
    invoke-direct {v0, v2}, Landroid/graphics/Paint;-><init>(I)V

    .line 89
    .line 90
    .line 91
    sput-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->Q:Landroid/graphics/Paint;

    .line 92
    .line 93
    new-instance v0, Landroid/util/LruCache;

    .line 94
    .line 95
    const/16 v1, 0x18

    .line 96
    .line 97
    invoke-direct {v0, v1}, Landroid/util/LruCache;-><init>(I)V

    .line 98
    .line 99
    .line 100
    sput-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->R:Landroid/util/LruCache;

    .line 101
    .line 102
    new-instance v0, Ljava/util/WeakHashMap;

    .line 103
    .line 104
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 105
    .line 106
    .line 107
    sput-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->S:Ljava/util/WeakHashMap;

    .line 108
    .line 109
    new-instance v0, Ljava/util/WeakHashMap;

    .line 110
    .line 111
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 112
    .line 113
    .line 114
    sput-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->T:Ljava/util/WeakHashMap;

    .line 115
    .line 116
    new-instance v0, Ljava/util/WeakHashMap;

    .line 117
    .line 118
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 119
    .line 120
    .line 121
    sput-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->U:Ljava/util/WeakHashMap;

    .line 122
    .line 123
    return-void

    .line 124
    nop

    .line 125
    :array_0
    .array-data 4
        0x3f874226
        -0x41fa4ebd
        -0x43a898a3
        0x0
        -0x3eb33330    # -12.800003f
        -0x42e0b0e3
        0x3f770cee
        -0x43a898a3
        0x0
        -0x3eb33330    # -12.800003f
        -0x42e0b0e3
        -0x41fa4ebd
        0x3f8a8dd0
        0x0
        -0x3eb33330    # -12.800003f
        0x0
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
    .end array-data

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
    :array_1
    .array-data 4
        0x1affffff
        0x4dffffff    # 5.3687088E8f
        -0x1
        0x4dffffff    # 5.3687088E8f
        0x1affffff
        0x4dffffff    # 5.3687088E8f
        -0x1
        0x4dffffff    # 5.3687088E8f
        0x1affffff
    .end array-data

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
    :array_2
    .array-data 4
        0x18ffffff
        0x26ffffff
        0x5cffffff
        0x26ffffff
        0x18ffffff
        0x26ffffff
        0x5cffffff
        0x26ffffff
        0x18ffffff
    .end array-data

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
    :array_3
    .array-data 4
        0x1affffff
        0x2effffff
        -0x7f000001
        0x3bffffff
        0x1affffff
        0x3bffffff
        -0x7f000001
        0x3bffffff
        0x1affffff
    .end array-data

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
    :array_4
    .array-data 4
        0x0
        0x3dcccccd    # 0.1f
        0x3e6b851f    # 0.23f
        0x3ecccccd    # 0.4f
        0x3f000000    # 0.5f
        0x3f19999a    # 0.6f
        0x3f451eb8    # 0.77f
        0x3f666666    # 0.9f
        0x3f800000    # 1.0f
    .end array-data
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

.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;Landroid/graphics/Bitmap;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 2
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a:Landroid/graphics/Paint;

    .line 3
    sget-object v0, Lcom/anagh/openliquid/internal/u0;->n:Lcom/anagh/openliquid/internal/u0;

    iput-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d:Lcom/anagh/openliquid/internal/u0;

    const/4 v0, 0x0

    .line 4
    iput v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->e:I

    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f:I

    const/16 v1, 0xff

    .line 6
    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    const v1, 0x7fffffff

    .line 7
    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->h:I

    .line 8
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->k:Landroid/graphics/RectF;

    .line 9
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->l:Landroid/graphics/RectF;

    .line 10
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->m:Z

    const/4 v1, -0x1

    .line 11
    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->q:I

    .line 12
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->r:Z

    const/4 v2, 0x2

    .line 13
    iput v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->s:I

    .line 14
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->v:Z

    .line 15
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->w:Z

    .line 16
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 17
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 18
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 19
    iput v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 20
    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->E:I

    .line 21
    const-string v1, "bitmap"

    invoke-static {p2, v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 22
    invoke-static {p2}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->c:I

    .line 23
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v1

    if-nez v1, :cond_4

    .line 24
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p2

    invoke-virtual {p0, v0, v0, v1, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    const/4 p2, 0x1

    if-eqz p1, :cond_0

    .line 25
    iget-boolean v1, p1, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->w:Z

    .line 26
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    if-nez v1, :cond_1

    .line 27
    invoke-static {}, Lw3/M;->K()Z

    move-result v1

    if-eqz v1, :cond_2

    :cond_1
    const/4 v0, 0x1

    :cond_2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->v:Z

    if-eqz p1, :cond_3

    .line 28
    invoke-static {p1}, Lw3/M;->l(Landroid/content/Context;)V

    .line 29
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->h()V

    return-void

    .line 30
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "bitmap is recycled"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;Landroid/graphics/Bitmap;IZ)V
    .locals 4

    .line 31
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    .line 32
    new-instance v0, Landroid/graphics/Paint;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a:Landroid/graphics/Paint;

    .line 33
    sget-object v0, Lcom/anagh/openliquid/internal/u0;->n:Lcom/anagh/openliquid/internal/u0;

    iput-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d:Lcom/anagh/openliquid/internal/u0;

    const/4 v0, 0x0

    .line 34
    iput v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->e:I

    .line 35
    iput v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f:I

    const/16 v1, 0xff

    .line 36
    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    const v1, 0x7fffffff

    .line 37
    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->h:I

    .line 38
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->k:Landroid/graphics/RectF;

    .line 39
    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->l:Landroid/graphics/RectF;

    .line 40
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->m:Z

    const/4 v2, -0x1

    .line 41
    iput v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->q:I

    .line 42
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->r:Z

    const/4 v3, 0x2

    .line 43
    iput v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->s:I

    .line 44
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->v:Z

    .line 45
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->w:Z

    .line 46
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 47
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 48
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 49
    iput v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 50
    iput v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->E:I

    .line 51
    const-string v3, "bitmap"

    invoke-static {p2, v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    iput-object p2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 52
    invoke-static {p2}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v3

    iput v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->c:I

    .line 53
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v3

    if-nez v3, :cond_1

    .line 54
    iput-boolean p4, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->m:Z

    .line 55
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v3

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p2

    invoke-virtual {p0, v0, v0, v3, p2}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    if-eqz p4, :cond_0

    const/4 p2, 0x1

    .line 56
    invoke-static {p2, p3}, Ljava/lang/Math;->max(II)I

    move-result p3

    .line 57
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p4

    const v0, 0x7f070134

    invoke-virtual {p4, v0}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p4

    int-to-float p4, p4

    iput p4, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->j:F

    int-to-float p3, p3

    const/4 p4, 0x0

    .line 58
    invoke-virtual {v1, p4, p4, p3, p3}, Landroid/graphics/RectF;->set(FFFF)V

    .line 59
    new-instance p3, Landroid/graphics/Paint;

    invoke-direct {p3, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->n:Landroid/graphics/Paint;

    .line 60
    invoke-virtual {p3, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 61
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p3, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 62
    :cond_0
    invoke-static {p1}, Lw3/M;->l(Landroid/content/Context;)V

    .line 63
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->h()V

    return-void

    .line 64
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "bitmap is recycled"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static c(IZ)V
    .locals 4

    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x1

    .line 4
    if-ne p0, v2, :cond_0

    .line 5
    .line 6
    if-nez p1, :cond_1

    .line 7
    .line 8
    :cond_0
    if-ne p0, v0, :cond_2

    .line 9
    .line 10
    :cond_1
    const/4 v3, 0x1

    .line 11
    goto :goto_0

    .line 12
    :cond_2
    const/4 v3, 0x0

    .line 13
    :goto_0
    if-nez p0, :cond_3

    .line 14
    .line 15
    if-eqz p1, :cond_3

    .line 16
    .line 17
    const/4 p1, 0x1

    .line 18
    goto :goto_1

    .line 19
    :cond_3
    const/4 p1, 0x0

    .line 20
    :goto_1
    if-ne p0, v0, :cond_4

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    :cond_4
    sget-object p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->O:Ljava/lang/Object;

    .line 24
    .line 25
    monitor-enter p0

    .line 26
    if-nez v3, :cond_5

    .line 27
    .line 28
    :try_start_0
    sget-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->S:Ljava/util/WeakHashMap;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/util/WeakHashMap;->clear()V

    .line 31
    .line 32
    .line 33
    goto :goto_2

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_3

    .line 36
    :cond_5
    :goto_2
    if-nez p1, :cond_6

    .line 37
    .line 38
    sget-object p1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->T:Ljava/util/WeakHashMap;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/util/WeakHashMap;->clear()V

    .line 41
    .line 42
    .line 43
    :cond_6
    if-nez v1, :cond_7

    .line 44
    .line 45
    sget-object p1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->U:Ljava/util/WeakHashMap;

    .line 46
    .line 47
    invoke-virtual {p1}, Ljava/util/WeakHashMap;->clear()V

    .line 48
    .line 49
    .line 50
    :cond_7
    monitor-exit p0

    .line 51
    return-void

    .line 52
    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw p1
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

.method public static d(Lcom/anagh/openliquid/internal/u0;Lcom/anagh/openliquid/internal/u0;)I
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    const/4 v0, 0x0

    .line 6
    const/4 v1, 0x3

    .line 7
    const/4 v2, 0x2

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz p1, :cond_3

    .line 10
    .line 11
    if-eq p1, v3, :cond_4

    .line 12
    .line 13
    const/16 v3, 0xe1

    .line 14
    .line 15
    if-eq p1, v2, :cond_2

    .line 16
    .line 17
    if-eq p1, v1, :cond_0

    .line 18
    .line 19
    return v0

    .line 20
    :cond_0
    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    sget-object p1, Lcom/anagh/openliquid/internal/u0;->n:Lcom/anagh/openliquid/internal/u0;

    .line 24
    .line 25
    if-ne p0, p1, :cond_1

    .line 26
    .line 27
    return v3

    .line 28
    :cond_1
    const/16 p0, 0x96

    .line 29
    .line 30
    return p0

    .line 31
    :cond_2
    return v3

    .line 32
    :cond_3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-eq p0, v3, :cond_6

    .line 37
    .line 38
    if-eq p0, v2, :cond_5

    .line 39
    .line 40
    if-eq p0, v1, :cond_5

    .line 41
    .line 42
    :cond_4
    const/16 p0, 0x170

    .line 43
    .line 44
    return p0

    .line 45
    :cond_5
    const/16 p0, 0x113

    .line 46
    .line 47
    return p0

    .line 48
    :cond_6
    return v0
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

.method public static e(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 2

    .line 1
    if-eqz p0, :cond_2

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-static {}, Lw3/M;->u()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_1

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    :cond_1
    invoke-static {p0, v1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    return-object p0

    .line 23
    :cond_2
    :goto_0
    const/4 p0, 0x0

    .line 24
    return-object p0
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

.method public static f(III)Lcom/anagh/openliquid/internal/t0;
    .locals 12

    .line 1
    int-to-long v0, p0

    .line 2
    const/16 v2, 0x22

    .line 3
    .line 4
    shl-long/2addr v0, v2

    .line 5
    int-to-long v2, p1

    .line 6
    const-wide v4, 0xffffffffL

    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    and-long/2addr v2, v4

    .line 12
    const/4 v4, 0x2

    .line 13
    shl-long/2addr v2, v4

    .line 14
    or-long/2addr v0, v2

    .line 15
    int-to-long v2, p2

    .line 16
    const-wide/16 v5, 0x3

    .line 17
    .line 18
    and-long/2addr v2, v5

    .line 19
    or-long/2addr v0, v2

    .line 20
    sget-object v2, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->O:Ljava/lang/Object;

    .line 21
    .line 22
    monitor-enter v2

    .line 23
    :try_start_0
    sget-object v3, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->R:Landroid/util/LruCache;

    .line 24
    .line 25
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 26
    .line 27
    .line 28
    move-result-object v5

    .line 29
    invoke-virtual {v3, v5}, Landroid/util/LruCache;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v5

    .line 33
    check-cast v5, Lcom/anagh/openliquid/internal/t0;

    .line 34
    .line 35
    if-eqz v5, :cond_0

    .line 36
    .line 37
    monitor-exit v2

    .line 38
    return-object v5

    .line 39
    :catchall_0
    move-exception p0

    .line 40
    goto/16 :goto_2

    .line 41
    .line 42
    :cond_0
    int-to-float p0, p0

    .line 43
    int-to-float p1, p1

    .line 44
    invoke-static {p0, p1}, Lcom/anagh/openliquid/internal/ioslauncher/j;->e(FF)Landroid/graphics/Path;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    if-nez v5, :cond_1

    .line 49
    .line 50
    const/4 p0, 0x0

    .line 51
    monitor-exit v2

    .line 52
    return-object p0

    .line 53
    :cond_1
    sget v6, Lw3/M;->U:F

    .line 54
    .line 55
    const/high16 v7, 0x3f000000    # 0.5f

    .line 56
    .line 57
    cmpl-float v8, v6, v7

    .line 58
    .line 59
    if-lez v8, :cond_2

    .line 60
    .line 61
    goto :goto_0

    .line 62
    :cond_2
    invoke-static {}, Landroid/content/res/Resources;->getSystem()Landroid/content/res/Resources;

    .line 63
    .line 64
    .line 65
    move-result-object v6

    .line 66
    invoke-virtual {v6}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 67
    .line 68
    .line 69
    move-result-object v6

    .line 70
    iget v6, v6, Landroid/util/DisplayMetrics;->density:F

    .line 71
    .line 72
    const v8, 0x3f4ccccd    # 0.8f

    .line 73
    .line 74
    .line 75
    mul-float v6, v6, v8

    .line 76
    .line 77
    :goto_0
    const/high16 v8, 0x3fc00000    # 1.5f

    .line 78
    .line 79
    invoke-static {v8, v6}, Ljava/lang/Math;->max(FF)F

    .line 80
    .line 81
    .line 82
    move-result v6

    .line 83
    const/4 v8, 0x1

    .line 84
    if-ne p2, v4, :cond_3

    .line 85
    .line 86
    sget-object v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->M:[I

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    if-ne p2, v8, :cond_4

    .line 90
    .line 91
    sget-object v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->L:[I

    .line 92
    .line 93
    goto :goto_1

    .line 94
    :cond_4
    sget-object v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->K:[I

    .line 95
    .line 96
    :goto_1
    new-instance v9, Landroid/graphics/Paint;

    .line 97
    .line 98
    invoke-direct {v9, v8}, Landroid/graphics/Paint;-><init>(I)V

    .line 99
    .line 100
    .line 101
    sget-object v8, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 102
    .line 103
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 104
    .line 105
    .line 106
    sget-object v8, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 107
    .line 108
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 109
    .line 110
    .line 111
    sget-object v8, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 112
    .line 113
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v9, v6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 117
    .line 118
    .line 119
    new-instance v8, Landroid/graphics/SweepGradient;

    .line 120
    .line 121
    mul-float v10, p0, v7

    .line 122
    .line 123
    mul-float v7, v7, p1

    .line 124
    .line 125
    sget-object v11, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->N:[F

    .line 126
    .line 127
    invoke-direct {v8, v10, v7, v4, v11}, Landroid/graphics/SweepGradient;-><init>(FF[I[F)V

    .line 128
    .line 129
    .line 130
    invoke-virtual {v9, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 131
    .line 132
    .line 133
    if-nez p2, :cond_5

    .line 134
    .line 135
    sget-object p2, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->I:Landroid/graphics/PorterDuffXfermode;

    .line 136
    .line 137
    invoke-virtual {v9, p2}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    .line 138
    .line 139
    .line 140
    :cond_5
    new-instance p2, Landroid/graphics/Matrix;

    .line 141
    .line 142
    invoke-direct {p2}, Landroid/graphics/Matrix;-><init>()V

    .line 143
    .line 144
    .line 145
    sub-float v4, p0, v6

    .line 146
    .line 147
    div-float/2addr v4, p0

    .line 148
    const p0, 0x3c23d70a    # 0.01f

    .line 149
    .line 150
    .line 151
    invoke-static {p0, v4}, Ljava/lang/Math;->max(FF)F

    .line 152
    .line 153
    .line 154
    move-result v4

    .line 155
    sub-float v6, p1, v6

    .line 156
    .line 157
    div-float/2addr v6, p1

    .line 158
    invoke-static {p0, v6}, Ljava/lang/Math;->max(FF)F

    .line 159
    .line 160
    .line 161
    move-result p0

    .line 162
    invoke-virtual {p2, v4, p0, v10, v7}, Landroid/graphics/Matrix;->setScale(FFFF)V

    .line 163
    .line 164
    .line 165
    new-instance p0, Landroid/graphics/Path;

    .line 166
    .line 167
    invoke-direct {p0}, Landroid/graphics/Path;-><init>()V

    .line 168
    .line 169
    .line 170
    invoke-virtual {v5, p2, p0}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;Landroid/graphics/Path;)V

    .line 171
    .line 172
    .line 173
    new-instance p1, Lcom/anagh/openliquid/internal/t0;

    .line 174
    .line 175
    invoke-direct {p1, v9, p0}, Lcom/anagh/openliquid/internal/t0;-><init>(Landroid/graphics/Paint;Landroid/graphics/Path;)V

    .line 176
    .line 177
    .line 178
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 179
    .line 180
    .line 181
    move-result-object p0

    .line 182
    invoke-virtual {v3, p0, p1}, Landroid/util/LruCache;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 183
    .line 184
    .line 185
    monitor-exit v2

    .line 186
    return-object p1

    .line 187
    :goto_2
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 188
    throw p0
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

.method public static g(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;
    .locals 8

    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p0, :cond_6

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    goto :goto_2

    .line 11
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    if-lez v1, :cond_6

    .line 20
    .line 21
    if-gtz v2, :cond_1

    .line 22
    .line 23
    goto :goto_2

    .line 24
    :cond_1
    if-nez p1, :cond_2

    .line 25
    .line 26
    sget-object v3, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->S:Ljava/util/WeakHashMap;

    .line 27
    .line 28
    sget-object v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->P:Landroid/graphics/Paint;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/4 v3, 0x2

    .line 32
    if-ne p1, v3, :cond_3

    .line 33
    .line 34
    sget-object v3, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->U:Ljava/util/WeakHashMap;

    .line 35
    .line 36
    sget-object v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->Q:Landroid/graphics/Paint;

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_3
    sget-object v3, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->T:Ljava/util/WeakHashMap;

    .line 40
    .line 41
    sget-object v4, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->Q:Landroid/graphics/Paint;

    .line 42
    .line 43
    :goto_0
    sget-object v5, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->O:Ljava/lang/Object;

    .line 44
    .line 45
    monitor-enter v5

    .line 46
    :try_start_0
    invoke-virtual {v3, p0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v6

    .line 50
    check-cast v6, Landroid/graphics/Bitmap;

    .line 51
    .line 52
    if-eqz v6, :cond_4

    .line 53
    .line 54
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 55
    .line 56
    .line 57
    move-result v7

    .line 58
    if-nez v7, :cond_4

    .line 59
    .line 60
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    .line 61
    .line 62
    .line 63
    move-result v7

    .line 64
    if-ne v7, v1, :cond_4

    .line 65
    .line 66
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    .line 67
    .line 68
    .line 69
    move-result v7

    .line 70
    if-ne v7, v2, :cond_4

    .line 71
    .line 72
    monitor-exit v5

    .line 73
    return-object v6

    .line 74
    :catchall_0
    move-exception p0

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    invoke-static {v1, v2, p1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f(III)Lcom/anagh/openliquid/internal/t0;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    if-nez p1, :cond_5

    .line 81
    .line 82
    monitor-exit v5

    .line 83
    return-object v0

    .line 84
    :cond_5
    sget-object v6, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 85
    .line 86
    invoke-static {v1, v2, v6}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 87
    .line 88
    .line 89
    move-result-object v1

    .line 90
    new-instance v2, Landroid/graphics/Canvas;

    .line 91
    .line 92
    invoke-direct {v2, v1}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    .line 93
    .line 94
    .line 95
    const/4 v6, 0x0

    .line 96
    invoke-virtual {v2, p0, v6, v6, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    .line 97
    .line 98
    .line 99
    iget-object v4, p1, Lcom/anagh/openliquid/internal/t0;->b:Landroid/graphics/Path;

    .line 100
    .line 101
    iget-object p1, p1, Lcom/anagh/openliquid/internal/t0;->a:Landroid/graphics/Paint;

    .line 102
    .line 103
    invoke-virtual {v2, v4, p1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {v2, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 107
    .line 108
    .line 109
    invoke-virtual {v3, p0, v1}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    .line 111
    .line 112
    monitor-exit v5

    .line 113
    return-object v1

    .line 114
    :goto_1
    monitor-exit v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 115
    throw p0

    .line 116
    :cond_6
    :goto_2
    return-object v0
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

.method public static j()V
    .locals 2

    .line 1
    sget-object v0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->O:Ljava/lang/Object;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    sget-object v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->S:Ljava/util/WeakHashMap;

    .line 5
    .line 6
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->clear()V

    .line 7
    .line 8
    .line 9
    sget-object v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->T:Ljava/util/WeakHashMap;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->clear()V

    .line 12
    .line 13
    .line 14
    sget-object v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->U:Ljava/util/WeakHashMap;

    .line 15
    .line 16
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->clear()V

    .line 17
    .line 18
    .line 19
    sget-object v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->R:Landroid/util/LruCache;

    .line 20
    .line 21
    invoke-virtual {v1}, Landroid/util/LruCache;->evictAll()V

    .line 22
    .line 23
    .line 24
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 25
    sget-object v1, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->H:Landroid/util/SparseArray;

    .line 26
    .line 27
    monitor-enter v1

    .line 28
    :try_start_1
    invoke-virtual {v1}, Landroid/util/SparseArray;->clear()V

    .line 29
    .line 30
    .line 31
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 32
    invoke-static {}, Lw3/G;->u()V

    .line 33
    .line 34
    .line 35
    invoke-static {}, Lw3/M;->U()V

    .line 36
    .line 37
    .line 38
    return-void

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 41
    throw v0

    .line 42
    :catchall_1
    move-exception v1

    .line 43
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 44
    throw v1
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


# virtual methods
.method public final a(Lcom/anagh/openliquid/internal/u0;)Z
    .locals 7

    .line 1
    const/4 v0, 0x1

    .line 2
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d:Lcom/anagh/openliquid/internal/u0;

    .line 3
    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq v1, p1, :cond_2

    .line 6
    .line 7
    iput-object p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d:Lcom/anagh/openliquid/internal/u0;

    .line 8
    .line 9
    iget-object v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i:Landroid/animation/AnimatorSet;

    .line 10
    .line 11
    if-eqz v3, :cond_0

    .line 12
    .line 13
    invoke-virtual {v3}, Landroid/animation/Animator;->removeAllListeners()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {v3}, Landroid/animation/AnimatorSet;->cancel()V

    .line 17
    .line 18
    .line 19
    :cond_0
    const/4 v3, 0x0

    .line 20
    iput-object v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i:Landroid/animation/AnimatorSet;

    .line 21
    .line 22
    new-instance v3, Landroid/animation/AnimatorSet;

    .line 23
    .line 24
    invoke-direct {v3}, Landroid/animation/AnimatorSet;-><init>()V

    .line 25
    .line 26
    .line 27
    iput-object v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i:Landroid/animation/AnimatorSet;

    .line 28
    .line 29
    iget v4, p1, Lcom/anagh/openliquid/internal/u0;->k:F

    .line 30
    .line 31
    new-array v5, v0, [F

    .line 32
    .line 33
    aput v4, v5, v2

    .line 34
    .line 35
    const-string v4, "desaturation"

    .line 36
    .line 37
    invoke-static {p0, v4, v5}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 38
    .line 39
    .line 40
    move-result-object v4

    .line 41
    iget v5, p1, Lcom/anagh/openliquid/internal/u0;->l:F

    .line 42
    .line 43
    new-array v6, v0, [F

    .line 44
    .line 45
    aput v5, v6, v2

    .line 46
    .line 47
    const-string v5, "brightness"

    .line 48
    .line 49
    invoke-static {p0, v5, v6}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    .line 50
    .line 51
    .line 52
    move-result-object v5

    .line 53
    const/4 v6, 0x2

    .line 54
    new-array v6, v6, [Landroid/animation/Animator;

    .line 55
    .line 56
    aput-object v4, v6, v2

    .line 57
    .line 58
    aput-object v5, v6, v0

    .line 59
    .line 60
    invoke-virtual {v3, v6}, Landroid/animation/AnimatorSet;->playTogether([Landroid/animation/Animator;)V

    .line 61
    .line 62
    .line 63
    iget-object v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i:Landroid/animation/AnimatorSet;

    .line 64
    .line 65
    iget-object v4, p1, Lcom/anagh/openliquid/internal/u0;->m:Landroid/animation/TimeInterpolator;

    .line 66
    .line 67
    invoke-virtual {v3, v4}, Landroid/animation/AnimatorSet;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 68
    .line 69
    .line 70
    iget-object v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i:Landroid/animation/AnimatorSet;

    .line 71
    .line 72
    invoke-static {v1, p1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d(Lcom/anagh/openliquid/internal/u0;Lcom/anagh/openliquid/internal/u0;)I

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    int-to-long v4, v4

    .line 77
    invoke-virtual {v3, v4, v5}, Landroid/animation/AnimatorSet;->setDuration(J)Landroid/animation/AnimatorSet;

    .line 78
    .line 79
    .line 80
    iget-object v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i:Landroid/animation/AnimatorSet;

    .line 81
    .line 82
    sget-object v4, Lcom/anagh/openliquid/internal/u0;->q:Lcom/anagh/openliquid/internal/u0;

    .line 83
    .line 84
    if-ne p1, v4, :cond_1

    .line 85
    .line 86
    invoke-static {v1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    sget-object p1, Lcom/anagh/openliquid/internal/u0;->n:Lcom/anagh/openliquid/internal/u0;

    .line 90
    .line 91
    if-ne v1, p1, :cond_1

    .line 92
    .line 93
    const/16 v2, 0x25

    .line 94
    .line 95
    :cond_1
    int-to-long v1, v2

    .line 96
    invoke-virtual {v3, v1, v2}, Landroid/animation/AnimatorSet;->setStartDelay(J)V

    .line 97
    .line 98
    .line 99
    iget-object p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i:Landroid/animation/AnimatorSet;

    .line 100
    .line 101
    invoke-virtual {p1}, Landroid/animation/AnimatorSet;->start()V

    .line 102
    .line 103
    .line 104
    return v0

    .line 105
    :cond_2
    return v2
    .line 106
    .line 107
    .line 108
.end method

.method public final b()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->y:Landroid/graphics/ColorFilter;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->z:Landroid/graphics/ColorFilter;

    .line 7
    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->x:Landroid/graphics/ColorMatrixColorFilter;

    .line 12
    .line 13
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a:Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 16
    .line 17
    .line 18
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

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 6
    .line 7
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a:Landroid/graphics/Paint;

    .line 8
    .line 9
    iget v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->c:I

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v1, :cond_1

    .line 13
    .line 14
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    if-eqz v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_1

    .line 23
    .line 24
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 25
    .line 26
    if-eqz v1, :cond_0

    .line 27
    .line 28
    iget v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 29
    .line 30
    invoke-static {p1, v0, v1}, Lw3/M;->k(Landroid/graphics/Canvas;Landroid/graphics/Rect;I)V

    .line 31
    .line 32
    .line 33
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    invoke-virtual {p1, v1, v4, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 36
    .line 37
    .line 38
    iget v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 39
    .line 40
    invoke-static {p1, v0, v1, v3}, Lw3/G;->k(Landroid/graphics/Canvas;Landroid/graphics/Rect;II)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->u:Landroid/graphics/Bitmap;

    .line 45
    .line 46
    if-eqz v1, :cond_2

    .line 47
    .line 48
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-nez v1, :cond_2

    .line 53
    .line 54
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->u:Landroid/graphics/Bitmap;

    .line 55
    .line 56
    goto :goto_0

    .line 57
    :cond_2
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 58
    .line 59
    :goto_0
    if-eqz v1, :cond_c

    .line 60
    .line 61
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 62
    .line 63
    .line 64
    move-result v5

    .line 65
    if-eqz v5, :cond_3

    .line 66
    .line 67
    goto/16 :goto_2

    .line 68
    .line 69
    :cond_3
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->m:Z

    .line 70
    .line 71
    if-eqz v5, :cond_5

    .line 72
    .line 73
    iget-object v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->k:Landroid/graphics/RectF;

    .line 74
    .line 75
    iget v6, v0, Landroid/graphics/Rect;->left:I

    .line 76
    .line 77
    int-to-float v6, v6

    .line 78
    iget v7, v0, Landroid/graphics/Rect;->top:I

    .line 79
    .line 80
    int-to-float v7, v7

    .line 81
    iget v8, v0, Landroid/graphics/Rect;->right:I

    .line 82
    .line 83
    int-to-float v8, v8

    .line 84
    iget v9, v0, Landroid/graphics/Rect;->bottom:I

    .line 85
    .line 86
    int-to-float v9, v9

    .line 87
    invoke-virtual {v5, v6, v7, v8, v9}, Landroid/graphics/RectF;->set(FFFF)V

    .line 88
    .line 89
    .line 90
    iget-object v6, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->n:Landroid/graphics/Paint;

    .line 91
    .line 92
    if-eqz v6, :cond_4

    .line 93
    .line 94
    iget v7, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->j:F

    .line 95
    .line 96
    invoke-virtual {p1, v5, v7, v7, v6}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 97
    .line 98
    .line 99
    :cond_4
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 100
    .line 101
    .line 102
    move-result v5

    .line 103
    int-to-float v5, v5

    .line 104
    const v6, 0x3dcccccd    # 0.1f

    .line 105
    .line 106
    .line 107
    mul-float v5, v5, v6

    .line 108
    .line 109
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 110
    .line 111
    .line 112
    move-result v7

    .line 113
    int-to-float v7, v7

    .line 114
    mul-float v7, v7, v6

    .line 115
    .line 116
    iget-object v6, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->l:Landroid/graphics/RectF;

    .line 117
    .line 118
    iget v8, v0, Landroid/graphics/Rect;->left:I

    .line 119
    .line 120
    int-to-float v8, v8

    .line 121
    add-float/2addr v8, v5

    .line 122
    iget v9, v0, Landroid/graphics/Rect;->top:I

    .line 123
    .line 124
    int-to-float v9, v9

    .line 125
    add-float/2addr v9, v7

    .line 126
    iget v10, v0, Landroid/graphics/Rect;->right:I

    .line 127
    .line 128
    int-to-float v10, v10

    .line 129
    sub-float/2addr v10, v5

    .line 130
    iget v5, v0, Landroid/graphics/Rect;->bottom:I

    .line 131
    .line 132
    int-to-float v5, v5

    .line 133
    sub-float/2addr v5, v7

    .line 134
    invoke-virtual {v6, v8, v9, v10, v5}, Landroid/graphics/RectF;->set(FFFF)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p1, v1, v4, v6, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 138
    .line 139
    .line 140
    iget v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 141
    .line 142
    invoke-static {p1, v0, v1, v3}, Lw3/G;->k(Landroid/graphics/Canvas;Landroid/graphics/Rect;II)V

    .line 143
    .line 144
    .line 145
    return-void

    .line 146
    :cond_5
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->r:Z

    .line 147
    .line 148
    if-eqz v5, :cond_a

    .line 149
    .line 150
    invoke-virtual {p1, v1, v4, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 151
    .line 152
    .line 153
    iget v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 154
    .line 155
    invoke-static {p1, v0, v1, v3}, Lw3/G;->k(Landroid/graphics/Canvas;Landroid/graphics/Rect;II)V

    .line 156
    .line 157
    .line 158
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 159
    .line 160
    .line 161
    move-result v1

    .line 162
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 163
    .line 164
    .line 165
    move-result v2

    .line 166
    if-lez v1, :cond_c

    .line 167
    .line 168
    if-lez v2, :cond_c

    .line 169
    .line 170
    iget v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 171
    .line 172
    if-lez v3, :cond_c

    .line 173
    .line 174
    iget v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->s:I

    .line 175
    .line 176
    invoke-static {v1, v2, v3}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f(III)Lcom/anagh/openliquid/internal/t0;

    .line 177
    .line 178
    .line 179
    move-result-object v1

    .line 180
    if-eqz v1, :cond_c

    .line 181
    .line 182
    iget v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 183
    .line 184
    iget-object v3, v1, Lcom/anagh/openliquid/internal/t0;->a:Landroid/graphics/Paint;

    .line 185
    .line 186
    const/16 v4, 0xff

    .line 187
    .line 188
    if-ge v2, v4, :cond_7

    .line 189
    .line 190
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->t:Landroid/graphics/Paint;

    .line 191
    .line 192
    if-nez v2, :cond_6

    .line 193
    .line 194
    new-instance v2, Landroid/graphics/Paint;

    .line 195
    .line 196
    const/4 v4, 0x1

    .line 197
    invoke-direct {v2, v4}, Landroid/graphics/Paint;-><init>(I)V

    .line 198
    .line 199
    .line 200
    iput-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->t:Landroid/graphics/Paint;

    .line 201
    .line 202
    :cond_6
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->t:Landroid/graphics/Paint;

    .line 203
    .line 204
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->set(Landroid/graphics/Paint;)V

    .line 205
    .line 206
    .line 207
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->t:Landroid/graphics/Paint;

    .line 208
    .line 209
    iget v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 210
    .line 211
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 212
    .line 213
    .line 214
    iget-object v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->t:Landroid/graphics/Paint;

    .line 215
    .line 216
    :cond_7
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 217
    .line 218
    iget-object v1, v1, Lcom/anagh/openliquid/internal/t0;->b:Landroid/graphics/Path;

    .line 219
    .line 220
    if-nez v2, :cond_9

    .line 221
    .line 222
    iget v2, v0, Landroid/graphics/Rect;->top:I

    .line 223
    .line 224
    if-eqz v2, :cond_8

    .line 225
    .line 226
    goto :goto_1

    .line 227
    :cond_8
    invoke-virtual {p1, v1, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 228
    .line 229
    .line 230
    return-void

    .line 231
    :cond_9
    :goto_1
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 232
    .line 233
    .line 234
    iget v2, v0, Landroid/graphics/Rect;->left:I

    .line 235
    .line 236
    int-to-float v2, v2

    .line 237
    iget v0, v0, Landroid/graphics/Rect;->top:I

    .line 238
    .line 239
    int-to-float v0, v0

    .line 240
    invoke-virtual {p1, v2, v0}, Landroid/graphics/Canvas;->translate(FF)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {p1, v1, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 244
    .line 245
    .line 246
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 247
    .line 248
    .line 249
    return-void

    .line 250
    :cond_a
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->v:Z

    .line 251
    .line 252
    if-eqz v5, :cond_b

    .line 253
    .line 254
    iget-object v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 255
    .line 256
    if-eqz v5, :cond_b

    .line 257
    .line 258
    invoke-virtual {v5}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 259
    .line 260
    .line 261
    move-result v5

    .line 262
    if-nez v5, :cond_b

    .line 263
    .line 264
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 265
    .line 266
    invoke-virtual {p1, v1, v4, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 267
    .line 268
    .line 269
    iget v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 270
    .line 271
    invoke-static {p1, v0, v1, v3}, Lw3/G;->k(Landroid/graphics/Canvas;Landroid/graphics/Rect;II)V

    .line 272
    .line 273
    .line 274
    return-void

    .line 275
    :cond_b
    invoke-virtual {p1, v1, v4, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    .line 276
    .line 277
    .line 278
    iget v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 279
    .line 280
    invoke-static {p1, v0, v1, v3}, Lw3/G;->k(Landroid/graphics/Canvas;Landroid/graphics/Rect;II)V

    .line 281
    .line 282
    .line 283
    :cond_c
    :goto_2
    return-void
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

.method public final getAlpha()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 2
    .line 3
    return v0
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

.method public getBrightness()F
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    const/high16 v1, 0x42400000    # 48.0f

    .line 5
    .line 6
    div-float/2addr v0, v1

    .line 7
    return v0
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

.method public getDesaturation()F
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->e:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    const/high16 v1, 0x42400000    # 48.0f

    .line 5
    .line 6
    div-float/2addr v0, v1

    .line 7
    return v0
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

.method public final getIntrinsicHeight()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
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

.method public final getIntrinsicWidth()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    return v0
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

.method public final getMinimumHeight()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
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

.method public final getMinimumWidth()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    return v0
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

.method public final getOpacity()I
    .locals 1

    const/4 v0, -0x3

    return v0
.end method

.method public final h()V
    .locals 15

    .line 1
    invoke-static {}, Lw3/M;->u()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    sget-object v1, Lw3/P;->b:Lw3/O;

    .line 6
    .line 7
    iget v1, v1, Lw3/O;->q:I

    .line 8
    .line 9
    iget v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->E:I

    .line 10
    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x1

    .line 13
    if-eq v2, v1, :cond_0

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v2, 0x0

    .line 18
    :goto_0
    const/4 v5, 0x3

    .line 19
    if-ne v0, v5, :cond_1

    .line 20
    .line 21
    invoke-static {}, Lw3/b;->q()Z

    .line 22
    .line 23
    .line 24
    move-result v5

    .line 25
    if-eqz v5, :cond_1

    .line 26
    .line 27
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 28
    .line 29
    if-nez v5, :cond_1

    .line 30
    .line 31
    const/4 v5, 0x1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v5, 0x0

    .line 34
    :goto_1
    const/4 v6, 0x2

    .line 35
    if-ne v0, v6, :cond_2

    .line 36
    .line 37
    iget-boolean v7, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 38
    .line 39
    if-nez v7, :cond_2

    .line 40
    .line 41
    const/4 v7, 0x1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    const/4 v7, 0x0

    .line 44
    :goto_2
    if-eqz v7, :cond_3

    .line 45
    .line 46
    invoke-static {}, Lw3/b;->q()Z

    .line 47
    .line 48
    .line 49
    move-result v8

    .line 50
    if-eqz v8, :cond_3

    .line 51
    .line 52
    const/4 v8, 0x1

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    const/4 v8, 0x0

    .line 55
    :goto_3
    if-nez v5, :cond_5

    .line 56
    .line 57
    if-eqz v8, :cond_4

    .line 58
    .line 59
    goto :goto_4

    .line 60
    :cond_4
    const/4 v9, 0x0

    .line 61
    goto :goto_5

    .line 62
    :cond_5
    :goto_4
    const/4 v9, 0x1

    .line 63
    :goto_5
    sget-object v10, Lw3/P;->b:Lw3/O;

    .line 64
    .line 65
    iget v10, v10, Lw3/O;->j:I

    .line 66
    .line 67
    if-nez v10, :cond_6

    .line 68
    .line 69
    const/4 v10, 0x1

    .line 70
    goto :goto_6

    .line 71
    :cond_6
    const/4 v10, 0x0

    .line 72
    :goto_6
    iget-boolean v11, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->m:Z

    .line 73
    .line 74
    if-nez v11, :cond_8

    .line 75
    .line 76
    iget-boolean v11, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 77
    .line 78
    if-nez v11, :cond_8

    .line 79
    .line 80
    if-eqz v10, :cond_8

    .line 81
    .line 82
    sget-boolean v10, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 83
    .line 84
    if-nez v10, :cond_7

    .line 85
    .line 86
    if-nez v5, :cond_7

    .line 87
    .line 88
    if-eqz v7, :cond_8

    .line 89
    .line 90
    :cond_7
    const/4 v10, 0x1

    .line 91
    goto :goto_7

    .line 92
    :cond_8
    const/4 v10, 0x0

    .line 93
    :goto_7
    iget-object v11, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 94
    .line 95
    if-nez v11, :cond_a

    .line 96
    .line 97
    iget-boolean v11, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 98
    .line 99
    if-nez v11, :cond_a

    .line 100
    .line 101
    iget v11, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 102
    .line 103
    if-eqz v11, :cond_9

    .line 104
    .line 105
    goto :goto_8

    .line 106
    :cond_9
    const/4 v11, 0x0

    .line 107
    goto :goto_9

    .line 108
    :cond_a
    :goto_8
    const/4 v11, 0x1

    .line 109
    :goto_9
    iput-boolean v10, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->v:Z

    .line 110
    .line 111
    invoke-static {}, Lcom/anagh/openliquid/internal/Launcher;->getActiveInstance()Lcom/anagh/openliquid/internal/Launcher;

    .line 112
    .line 113
    .line 114
    move-result-object v12

    .line 115
    if-eqz v12, :cond_b

    .line 116
    .line 117
    iget-boolean v12, v12, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 118
    .line 119
    iput-boolean v12, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->w:Z

    .line 120
    .line 121
    :cond_b
    const/4 v12, -0x1

    .line 122
    const/4 v13, 0x0

    .line 123
    if-eqz v9, :cond_12

    .line 124
    .line 125
    iget-boolean v9, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 126
    .line 127
    if-eqz v9, :cond_12

    .line 128
    .line 129
    iget-boolean v9, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->m:Z

    .line 130
    .line 131
    if-nez v9, :cond_12

    .line 132
    .line 133
    if-eqz v8, :cond_e

    .line 134
    .line 135
    iget-object v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 136
    .line 137
    invoke-static {v8}, Lw3/M;->A(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 138
    .line 139
    .line 140
    move-result-object v8

    .line 141
    if-eqz v8, :cond_11

    .line 142
    .line 143
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 144
    .line 145
    .line 146
    move-result v9

    .line 147
    if-nez v9, :cond_11

    .line 148
    .line 149
    sget v0, Lw3/M;->u:I

    .line 150
    .line 151
    invoke-static {v0}, Lw3/M;->G(I)I

    .line 152
    .line 153
    .line 154
    move-result v0

    .line 155
    iget-object v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 156
    .line 157
    invoke-static {v5}, Lw3/M;->D(Landroid/graphics/Bitmap;)Landroid/graphics/ColorMatrixColorFilter;

    .line 158
    .line 159
    .line 160
    move-result-object v5

    .line 161
    if-eqz v11, :cond_d

    .line 162
    .line 163
    if-nez v2, :cond_d

    .line 164
    .line 165
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 166
    .line 167
    if-ne v8, v2, :cond_d

    .line 168
    .line 169
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 170
    .line 171
    if-eqz v2, :cond_d

    .line 172
    .line 173
    iget v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 174
    .line 175
    if-ne v2, v0, :cond_d

    .line 176
    .line 177
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->x:Landroid/graphics/ColorMatrixColorFilter;

    .line 178
    .line 179
    invoke-static {v2, v5}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    if-eqz v2, :cond_d

    .line 184
    .line 185
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->u:Landroid/graphics/Bitmap;

    .line 186
    .line 187
    if-nez v2, :cond_d

    .line 188
    .line 189
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 190
    .line 191
    if-nez v2, :cond_d

    .line 192
    .line 193
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->r:Z

    .line 194
    .line 195
    if-eqz v2, :cond_c

    .line 196
    .line 197
    goto :goto_a

    .line 198
    :cond_c
    const/4 v2, 0x0

    .line 199
    goto :goto_b

    .line 200
    :cond_d
    :goto_a
    const/4 v2, 0x1

    .line 201
    :goto_b
    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->E:I

    .line 202
    .line 203
    iput-object v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 204
    .line 205
    iput-boolean v4, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 206
    .line 207
    iput v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 208
    .line 209
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->u:Landroid/graphics/Bitmap;

    .line 210
    .line 211
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 212
    .line 213
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->p:Landroid/graphics/Bitmap;

    .line 214
    .line 215
    iput v12, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->q:I

    .line 216
    .line 217
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->r:Z

    .line 218
    .line 219
    iput-object v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->x:Landroid/graphics/ColorMatrixColorFilter;

    .line 220
    .line 221
    if-eqz v2, :cond_24

    .line 222
    .line 223
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b()V

    .line 224
    .line 225
    .line 226
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 227
    .line 228
    .line 229
    return-void

    .line 230
    :cond_e
    iget-object v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 231
    .line 232
    iget-boolean v9, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->w:Z

    .line 233
    .line 234
    invoke-static {v8, v9}, Lw3/M;->v(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;

    .line 235
    .line 236
    .line 237
    move-result-object v8

    .line 238
    if-eqz v8, :cond_11

    .line 239
    .line 240
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 241
    .line 242
    .line 243
    move-result v9

    .line 244
    if-nez v9, :cond_11

    .line 245
    .line 246
    if-eqz v11, :cond_10

    .line 247
    .line 248
    if-nez v2, :cond_10

    .line 249
    .line 250
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 251
    .line 252
    if-ne v8, v0, :cond_10

    .line 253
    .line 254
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 255
    .line 256
    if-nez v0, :cond_10

    .line 257
    .line 258
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->x:Landroid/graphics/ColorMatrixColorFilter;

    .line 259
    .line 260
    if-nez v0, :cond_10

    .line 261
    .line 262
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->u:Landroid/graphics/Bitmap;

    .line 263
    .line 264
    if-nez v0, :cond_10

    .line 265
    .line 266
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 267
    .line 268
    if-nez v0, :cond_10

    .line 269
    .line 270
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->r:Z

    .line 271
    .line 272
    if-eqz v0, :cond_f

    .line 273
    .line 274
    goto :goto_c

    .line 275
    :cond_f
    const/4 v4, 0x0

    .line 276
    :cond_10
    :goto_c
    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->E:I

    .line 277
    .line 278
    iput-object v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 279
    .line 280
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 281
    .line 282
    iput v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 283
    .line 284
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->u:Landroid/graphics/Bitmap;

    .line 285
    .line 286
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 287
    .line 288
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->p:Landroid/graphics/Bitmap;

    .line 289
    .line 290
    iput v12, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->q:I

    .line 291
    .line 292
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->r:Z

    .line 293
    .line 294
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->x:Landroid/graphics/ColorMatrixColorFilter;

    .line 295
    .line 296
    if-eqz v4, :cond_24

    .line 297
    .line 298
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b()V

    .line 299
    .line 300
    .line 301
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 302
    .line 303
    .line 304
    return-void

    .line 305
    :cond_11
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->B:Z

    .line 306
    .line 307
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 308
    .line 309
    iput v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 310
    .line 311
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 312
    .line 313
    goto :goto_d

    .line 314
    :cond_12
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->C:Z

    .line 315
    .line 316
    iput v3, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->D:I

    .line 317
    .line 318
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->F:Landroid/graphics/Bitmap;

    .line 319
    .line 320
    :goto_d
    if-nez v0, :cond_14

    .line 321
    .line 322
    iget-boolean v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->A:Z

    .line 323
    .line 324
    if-nez v8, :cond_14

    .line 325
    .line 326
    iget-object v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 327
    .line 328
    invoke-static {v8}, Lw3/M;->r(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 329
    .line 330
    .line 331
    move-result-object v8

    .line 332
    iget-object v9, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 333
    .line 334
    if-eq v8, v9, :cond_13

    .line 335
    .line 336
    goto :goto_e

    .line 337
    :cond_13
    move-object v8, v13

    .line 338
    :goto_e
    move-object v9, v8

    .line 339
    move-object v8, v13

    .line 340
    goto :goto_f

    .line 341
    :cond_14
    if-eqz v7, :cond_15

    .line 342
    .line 343
    iget-object v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 344
    .line 345
    invoke-static {v8}, Lw3/M;->p(Landroid/graphics/Bitmap;)Landroid/graphics/ColorMatrixColorFilter;

    .line 346
    .line 347
    .line 348
    move-result-object v8

    .line 349
    move-object v9, v13

    .line 350
    goto :goto_f

    .line 351
    :cond_15
    move-object v8, v13

    .line 352
    move-object v9, v8

    .line 353
    :goto_f
    if-eqz v10, :cond_16

    .line 354
    .line 355
    if-eqz v8, :cond_16

    .line 356
    .line 357
    const/4 v14, 0x1

    .line 358
    goto :goto_10

    .line 359
    :cond_16
    const/4 v14, 0x0

    .line 360
    :goto_10
    if-eqz v7, :cond_17

    .line 361
    .line 362
    goto :goto_12

    .line 363
    :cond_17
    if-eqz v5, :cond_18

    .line 364
    .line 365
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 366
    .line 367
    invoke-static {v0}, Lw3/M;->f(Landroid/graphics/Bitmap;)I

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-nez v0, :cond_1a

    .line 372
    .line 373
    goto :goto_11

    .line 374
    :cond_18
    if-ne v0, v4, :cond_19

    .line 375
    .line 376
    :goto_11
    const/4 v6, 0x0

    .line 377
    goto :goto_12

    .line 378
    :cond_19
    const/4 v6, 0x1

    .line 379
    :cond_1a
    :goto_12
    if-eqz v10, :cond_1b

    .line 380
    .line 381
    if-nez v14, :cond_1b

    .line 382
    .line 383
    const/4 v0, 0x1

    .line 384
    goto :goto_13

    .line 385
    :cond_1b
    const/4 v0, 0x0

    .line 386
    :goto_13
    if-eqz v9, :cond_1c

    .line 387
    .line 388
    move-object v5, v9

    .line 389
    goto :goto_14

    .line 390
    :cond_1c
    iget-object v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b:Landroid/graphics/Bitmap;

    .line 391
    .line 392
    :goto_14
    if-eqz v0, :cond_1e

    .line 393
    .line 394
    iget-object v7, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->p:Landroid/graphics/Bitmap;

    .line 395
    .line 396
    if-ne v7, v5, :cond_1d

    .line 397
    .line 398
    iget v7, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->q:I

    .line 399
    .line 400
    if-ne v7, v6, :cond_1d

    .line 401
    .line 402
    iget-object v7, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 403
    .line 404
    if-eqz v7, :cond_1d

    .line 405
    .line 406
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 407
    .line 408
    .line 409
    move-result v7

    .line 410
    if-eqz v7, :cond_1e

    .line 411
    .line 412
    :cond_1d
    const/4 v7, 0x1

    .line 413
    goto :goto_15

    .line 414
    :cond_1e
    const/4 v7, 0x0

    .line 415
    :goto_15
    if-nez v0, :cond_1f

    .line 416
    .line 417
    iget-object v10, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 418
    .line 419
    if-nez v10, :cond_20

    .line 420
    .line 421
    :cond_1f
    if-eqz v11, :cond_21

    .line 422
    .line 423
    :cond_20
    const/4 v10, 0x1

    .line 424
    goto :goto_16

    .line 425
    :cond_21
    const/4 v10, 0x0

    .line 426
    :goto_16
    iget-boolean v11, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->r:Z

    .line 427
    .line 428
    if-ne v11, v14, :cond_22

    .line 429
    .line 430
    if-eqz v14, :cond_23

    .line 431
    .line 432
    iget v11, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->s:I

    .line 433
    .line 434
    if-eq v11, v6, :cond_23

    .line 435
    .line 436
    :cond_22
    const/4 v3, 0x1

    .line 437
    :cond_23
    if-nez v2, :cond_25

    .line 438
    .line 439
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->u:Landroid/graphics/Bitmap;

    .line 440
    .line 441
    if-ne v9, v2, :cond_25

    .line 442
    .line 443
    iget-object v2, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->x:Landroid/graphics/ColorMatrixColorFilter;

    .line 444
    .line 445
    invoke-static {v8, v2}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 446
    .line 447
    .line 448
    move-result v2

    .line 449
    if-eqz v2, :cond_25

    .line 450
    .line 451
    if-nez v7, :cond_25

    .line 452
    .line 453
    if-nez v10, :cond_25

    .line 454
    .line 455
    if-nez v3, :cond_25

    .line 456
    .line 457
    :cond_24
    return-void

    .line 458
    :cond_25
    iput v1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->E:I

    .line 459
    .line 460
    iput-object v9, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->u:Landroid/graphics/Bitmap;

    .line 461
    .line 462
    iput-object v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->x:Landroid/graphics/ColorMatrixColorFilter;

    .line 463
    .line 464
    iput-boolean v14, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->r:Z

    .line 465
    .line 466
    iput v6, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->s:I

    .line 467
    .line 468
    if-eqz v7, :cond_26

    .line 469
    .line 470
    iput-object v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->p:Landroid/graphics/Bitmap;

    .line 471
    .line 472
    iput v6, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->q:I

    .line 473
    .line 474
    invoke-static {v5, v6}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap;

    .line 475
    .line 476
    .line 477
    move-result-object v0

    .line 478
    iput-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 479
    .line 480
    goto :goto_17

    .line 481
    :cond_26
    if-nez v0, :cond_27

    .line 482
    .line 483
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 484
    .line 485
    if-eqz v0, :cond_27

    .line 486
    .line 487
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->o:Landroid/graphics/Bitmap;

    .line 488
    .line 489
    iput-object v13, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->p:Landroid/graphics/Bitmap;

    .line 490
    .line 491
    iput v12, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->q:I

    .line 492
    .line 493
    :cond_27
    :goto_17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b()V

    .line 494
    .line 495
    .line 496
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 497
    .line 498
    .line 499
    return-void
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

.method public final i(Lcom/anagh/openliquid/internal/u0;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d:Lcom/anagh/openliquid/internal/u0;

    .line 2
    .line 3
    if-eq v0, p1, :cond_1

    .line 4
    .line 5
    iput-object p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->d:Lcom/anagh/openliquid/internal/u0;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i:Landroid/animation/AnimatorSet;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/animation/Animator;->removeAllListeners()V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0}, Landroid/animation/AnimatorSet;->cancel()V

    .line 15
    .line 16
    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->i:Landroid/animation/AnimatorSet;

    .line 19
    .line 20
    iget v0, p1, Lcom/anagh/openliquid/internal/u0;->k:F

    .line 21
    .line 22
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->setDesaturation(F)V

    .line 23
    .line 24
    .line 25
    iget p1, p1, Lcom/anagh/openliquid/internal/u0;->l:F

    .line 26
    .line 27
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->setBrightness(F)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_1
    const/4 p1, 0x0

    .line 33
    return p1
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final k()V
    .locals 12

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    const/16 v1, 0x8

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x0

    .line 8
    :try_start_0
    iget v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->e:I

    .line 9
    .line 10
    if-nez v5, :cond_0

    .line 11
    .line 12
    iget v6, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f:I

    .line 13
    .line 14
    if-lez v6, :cond_0

    .line 15
    .line 16
    const/4 v6, 0x1

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception v0

    .line 19
    goto/16 :goto_6

    .line 20
    .line 21
    :cond_0
    const/4 v6, 0x0

    .line 22
    :goto_0
    const/4 v7, -0x1

    .line 23
    if-lez v5, :cond_1

    .line 24
    .line 25
    shl-int/2addr v5, v1

    .line 26
    iget v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f:I

    .line 27
    .line 28
    :goto_1
    or-int/2addr v5, v8

    .line 29
    goto :goto_2

    .line 30
    :cond_1
    iget v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f:I

    .line 31
    .line 32
    if-lez v5, :cond_2

    .line 33
    .line 34
    const/high16 v8, 0x1000000

    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    const/4 v5, -0x1

    .line 38
    :goto_2
    iget v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->h:I

    .line 39
    .line 40
    if-ne v5, v8, :cond_3

    .line 41
    .line 42
    goto/16 :goto_7

    .line 43
    .line 44
    :cond_3
    iput v5, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->h:I

    .line 45
    .line 46
    if-ne v5, v7, :cond_4

    .line 47
    .line 48
    const/4 v0, 0x0

    .line 49
    iput-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->z:Landroid/graphics/ColorFilter;

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b()V

    .line 52
    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_4
    sget-object v7, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->H:Landroid/util/SparseArray;

    .line 59
    .line 60
    monitor-enter v7
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 61
    :try_start_1
    invoke-virtual {v7, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v8

    .line 65
    check-cast v8, Landroid/graphics/ColorFilter;

    .line 66
    .line 67
    if-nez v8, :cond_7

    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->getBrightness()F

    .line 70
    .line 71
    .line 72
    move-result v8

    .line 73
    const/high16 v9, 0x437f0000    # 255.0f

    .line 74
    .line 75
    mul-float v9, v9, v8

    .line 76
    .line 77
    float-to-int v9, v9

    .line 78
    if-eqz v6, :cond_5

    .line 79
    .line 80
    new-instance v0, Landroid/graphics/PorterDuffColorFilter;

    .line 81
    .line 82
    invoke-static {v9, v3, v3, v3}, Landroid/graphics/Color;->argb(IIII)I

    .line 83
    .line 84
    .line 85
    move-result v1

    .line 86
    sget-object v2, Landroid/graphics/PorterDuff$Mode;->SRC_ATOP:Landroid/graphics/PorterDuff$Mode;

    .line 87
    .line 88
    invoke-direct {v0, v1, v2}, Landroid/graphics/PorterDuffColorFilter;-><init>(ILandroid/graphics/PorterDuff$Mode;)V

    .line 89
    .line 90
    .line 91
    :goto_3
    move-object v8, v0

    .line 92
    goto :goto_4

    .line 93
    :catchall_0
    move-exception v0

    .line 94
    goto :goto_5

    .line 95
    :cond_5
    new-instance v6, Landroid/graphics/ColorMatrix;

    .line 96
    .line 97
    invoke-direct {v6}, Landroid/graphics/ColorMatrix;-><init>()V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->getDesaturation()F

    .line 101
    .line 102
    .line 103
    move-result v10

    .line 104
    sub-float v10, v0, v10

    .line 105
    .line 106
    invoke-virtual {v6, v10}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    .line 107
    .line 108
    .line 109
    iget v10, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f:I

    .line 110
    .line 111
    if-lez v10, :cond_6

    .line 112
    .line 113
    sub-float v8, v0, v8

    .line 114
    .line 115
    new-instance v10, Landroid/graphics/ColorMatrix;

    .line 116
    .line 117
    int-to-float v9, v9

    .line 118
    const/16 v11, 0x14

    .line 119
    .line 120
    new-array v11, v11, [F

    .line 121
    .line 122
    aput v8, v11, v3

    .line 123
    .line 124
    aput v4, v11, v2

    .line 125
    .line 126
    const/4 v2, 0x2

    .line 127
    aput v4, v11, v2

    .line 128
    .line 129
    const/4 v2, 0x3

    .line 130
    aput v4, v11, v2

    .line 131
    .line 132
    const/4 v2, 0x4

    .line 133
    aput v9, v11, v2

    .line 134
    .line 135
    const/4 v2, 0x5

    .line 136
    aput v4, v11, v2

    .line 137
    .line 138
    const/4 v2, 0x6

    .line 139
    aput v8, v11, v2

    .line 140
    .line 141
    const/4 v2, 0x7

    .line 142
    aput v4, v11, v2

    .line 143
    .line 144
    aput v4, v11, v1

    .line 145
    .line 146
    const/16 v1, 0x9

    .line 147
    .line 148
    aput v9, v11, v1

    .line 149
    .line 150
    const/16 v1, 0xa

    .line 151
    .line 152
    aput v4, v11, v1

    .line 153
    .line 154
    const/16 v1, 0xb

    .line 155
    .line 156
    aput v4, v11, v1

    .line 157
    .line 158
    const/16 v1, 0xc

    .line 159
    .line 160
    aput v8, v11, v1

    .line 161
    .line 162
    const/16 v1, 0xd

    .line 163
    .line 164
    aput v4, v11, v1

    .line 165
    .line 166
    const/16 v1, 0xe

    .line 167
    .line 168
    aput v9, v11, v1

    .line 169
    .line 170
    const/16 v1, 0xf

    .line 171
    .line 172
    aput v4, v11, v1

    .line 173
    .line 174
    const/16 v1, 0x10

    .line 175
    .line 176
    aput v4, v11, v1

    .line 177
    .line 178
    const/16 v1, 0x11

    .line 179
    .line 180
    aput v4, v11, v1

    .line 181
    .line 182
    const/16 v1, 0x12

    .line 183
    .line 184
    aput v0, v11, v1

    .line 185
    .line 186
    const/16 v0, 0x13

    .line 187
    .line 188
    aput v4, v11, v0

    .line 189
    .line 190
    invoke-direct {v10, v11}, Landroid/graphics/ColorMatrix;-><init>([F)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {v6, v10}, Landroid/graphics/ColorMatrix;->preConcat(Landroid/graphics/ColorMatrix;)V

    .line 194
    .line 195
    .line 196
    :cond_6
    new-instance v0, Landroid/graphics/ColorMatrixColorFilter;

    .line 197
    .line 198
    invoke-direct {v0, v6}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    .line 199
    .line 200
    .line 201
    goto :goto_3

    .line 202
    :goto_4
    invoke-virtual {v7, v5, v8}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 203
    .line 204
    .line 205
    :cond_7
    monitor-exit v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 206
    :try_start_2
    iput-object v8, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->z:Landroid/graphics/ColorFilter;

    .line 207
    .line 208
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b()V

    .line 209
    .line 210
    .line 211
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    .line 212
    .line 213
    .line 214
    return-void

    .line 215
    :goto_5
    :try_start_3
    monitor-exit v7
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 216
    :try_start_4
    throw v0
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0

    .line 217
    :goto_6
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 218
    .line 219
    .line 220
    :goto_7
    return-void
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

.method public final setAlpha(I)V
    .locals 1

    .line 1
    const/16 v0, 0xff

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a:Landroid/graphics/Paint;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 17
    .line 18
    .line 19
    iget-object p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->n:Landroid/graphics/Paint;

    .line 20
    .line 21
    if-eqz p1, :cond_0

    .line 22
    .line 23
    iget v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->g:I

    .line 24
    .line 25
    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 26
    .line 27
    .line 28
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 29
    .line 30
    .line 31
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setBrightness(F)V
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/high16 v0, 0x42400000    # 48.0f

    .line 13
    .line 14
    mul-float p1, p1, v0

    .line 15
    .line 16
    float-to-double v0, p1

    .line 17
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    double-to-int p1, v0

    .line 22
    iget v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f:I

    .line 23
    .line 24
    if-eq v0, p1, :cond_0

    .line 25
    .line 26
    iput p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->f:I

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->k()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->y:Landroid/graphics/ColorFilter;

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->y:Landroid/graphics/ColorFilter;

    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->n:Landroid/graphics/Paint;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 13
    .line 14
    .line 15
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->b()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 19
    .line 20
    .line 21
    return-void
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

.method public setDesaturation(F)V
    .locals 2
    .annotation build Landroidx/annotation/Keep;
    .end annotation

    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(FF)F

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    const/high16 v0, 0x42400000    # 48.0f

    .line 13
    .line 14
    mul-float p1, p1, v0

    .line 15
    .line 16
    float-to-double v0, p1

    .line 17
    invoke-static {v0, v1}, Ljava/lang/Math;->floor(D)D

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    double-to-int p1, v0

    .line 22
    iget v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->e:I

    .line 23
    .line 24
    if-eq v0, p1, :cond_0

    .line 25
    .line 26
    iput p1, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->e:I

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->k()V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final setFilterBitmap(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/FastBitmapDrawable;->a:Landroid/graphics/Paint;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    .line 4
    .line 5
    .line 6
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method
