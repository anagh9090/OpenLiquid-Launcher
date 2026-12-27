.class public Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field public static final synthetic E0:I


# instance fields
.field public final A:Landroid/graphics/RectF;

.field public A0:Landroid/graphics/Bitmap;

.field public final B:Landroid/graphics/RectF;

.field public B0:F

.field public final C:Landroid/graphics/RectF;

.field public C0:F

.field public final D:Landroid/graphics/Path;

.field public final D0:Ljava/util/IdentityHashMap;

.field public final E:Landroid/graphics/Path;

.field public final F:Landroid/graphics/Path;

.field public final G:Landroid/graphics/Path;

.field public final H:Ljava/lang/String;

.field public final I:F

.field public J:I

.field public K:I

.field public L:I

.field public M:I

.field public N:I

.field public O:I

.field public P:I

.field public Q:Z

.field public R:I

.field public S:Z

.field public T:I

.field public U:I

.field public V:I

.field public W:I

.field public a0:I

.field public b0:I

.field public c0:I

.field public d0:I

.field public e0:Z

.field public f0:Z

.field public g0:Z

.field public h0:LP3/d;

.field public i0:Landroid/graphics/Bitmap;

.field public j0:Landroid/graphics/Bitmap;

.field public final k:Landroid/graphics/Paint;

.field public k0:Landroid/graphics/Bitmap;

.field public final l:Landroid/graphics/Paint;

.field public l0:F

.field public final m:Landroid/graphics/Paint;

.field public m0:Landroid/animation/ValueAnimator;

.field public final n:Landroid/graphics/Paint;

.field public n0:F

.field public final o:Landroid/text/TextPaint;

.field public o0:I

.field public final p:Landroid/graphics/Paint;

.field public p0:F

.field public final q:Landroid/graphics/Paint;

.field public q0:I

.field public final r:Landroid/graphics/Paint;

.field public r0:F

.field public final s:Landroid/graphics/Paint;

.field public s0:F

.field public final t:Landroid/graphics/Paint;

.field public t0:F

.field public final u:Landroid/graphics/Matrix;

.field public u0:F

.field public final v:Landroid/graphics/Matrix;

.field public v0:F

.field public final w:Landroid/graphics/Matrix;

.field public w0:I

.field public final x:Landroid/graphics/Matrix;

.field public x0:Landroid/graphics/LinearGradient;

.field public final y:Landroid/graphics/Matrix;

.field public y0:Landroid/graphics/LinearGradient;

.field public final z:Landroid/graphics/Rect;

.field public z0:Landroid/graphics/BitmapShader;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 11

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    new-instance p2, Landroid/graphics/Paint;

    .line 6
    .line 7
    const/4 v1, 0x3

    .line 8
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->k:Landroid/graphics/Paint;

    .line 12
    .line 13
    new-instance p2, Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->l:Landroid/graphics/Paint;

    .line 19
    .line 20
    new-instance p2, Landroid/graphics/Paint;

    .line 21
    .line 22
    const/4 v1, 0x1

    .line 23
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m:Landroid/graphics/Paint;

    .line 27
    .line 28
    new-instance p2, Landroid/graphics/Paint;

    .line 29
    .line 30
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->n:Landroid/graphics/Paint;

    .line 34
    .line 35
    new-instance v2, Landroid/text/TextPaint;

    .line 36
    .line 37
    invoke-direct {v2, v1}, Landroid/text/TextPaint;-><init>(I)V

    .line 38
    .line 39
    .line 40
    iput-object v2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->o:Landroid/text/TextPaint;

    .line 41
    .line 42
    new-instance v3, Landroid/graphics/Paint;

    .line 43
    .line 44
    invoke-direct {v3, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 45
    .line 46
    .line 47
    iput-object v3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->p:Landroid/graphics/Paint;

    .line 48
    .line 49
    new-instance v4, Landroid/graphics/Paint;

    .line 50
    .line 51
    invoke-direct {v4, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 52
    .line 53
    .line 54
    iput-object v4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->q:Landroid/graphics/Paint;

    .line 55
    .line 56
    new-instance v4, Landroid/graphics/Paint;

    .line 57
    .line 58
    invoke-direct {v4, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 59
    .line 60
    .line 61
    iput-object v4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->r:Landroid/graphics/Paint;

    .line 62
    .line 63
    new-instance v5, Landroid/graphics/Paint;

    .line 64
    .line 65
    invoke-direct {v5, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 66
    .line 67
    .line 68
    iput-object v5, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->s:Landroid/graphics/Paint;

    .line 69
    .line 70
    new-instance v6, Landroid/graphics/Paint;

    .line 71
    .line 72
    invoke-direct {v6, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 73
    .line 74
    .line 75
    iput-object v6, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->t:Landroid/graphics/Paint;

    .line 76
    .line 77
    new-instance v7, Landroid/graphics/Matrix;

    .line 78
    .line 79
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 80
    .line 81
    .line 82
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->u:Landroid/graphics/Matrix;

    .line 83
    .line 84
    new-instance v7, Landroid/graphics/Matrix;

    .line 85
    .line 86
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 87
    .line 88
    .line 89
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->v:Landroid/graphics/Matrix;

    .line 90
    .line 91
    new-instance v7, Landroid/graphics/Matrix;

    .line 92
    .line 93
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 94
    .line 95
    .line 96
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->w:Landroid/graphics/Matrix;

    .line 97
    .line 98
    new-instance v7, Landroid/graphics/Matrix;

    .line 99
    .line 100
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 101
    .line 102
    .line 103
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->x:Landroid/graphics/Matrix;

    .line 104
    .line 105
    new-instance v7, Landroid/graphics/Matrix;

    .line 106
    .line 107
    invoke-direct {v7}, Landroid/graphics/Matrix;-><init>()V

    .line 108
    .line 109
    .line 110
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->y:Landroid/graphics/Matrix;

    .line 111
    .line 112
    new-instance v7, Landroid/graphics/Rect;

    .line 113
    .line 114
    invoke-direct {v7}, Landroid/graphics/Rect;-><init>()V

    .line 115
    .line 116
    .line 117
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z:Landroid/graphics/Rect;

    .line 118
    .line 119
    new-instance v7, Landroid/graphics/RectF;

    .line 120
    .line 121
    invoke-direct {v7}, Landroid/graphics/RectF;-><init>()V

    .line 122
    .line 123
    .line 124
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A:Landroid/graphics/RectF;

    .line 125
    .line 126
    new-instance v7, Landroid/graphics/RectF;

    .line 127
    .line 128
    invoke-direct {v7}, Landroid/graphics/RectF;-><init>()V

    .line 129
    .line 130
    .line 131
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->B:Landroid/graphics/RectF;

    .line 132
    .line 133
    new-instance v7, Landroid/graphics/RectF;

    .line 134
    .line 135
    invoke-direct {v7}, Landroid/graphics/RectF;-><init>()V

    .line 136
    .line 137
    .line 138
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->C:Landroid/graphics/RectF;

    .line 139
    .line 140
    new-instance v7, Landroid/graphics/Path;

    .line 141
    .line 142
    invoke-direct {v7}, Landroid/graphics/Path;-><init>()V

    .line 143
    .line 144
    .line 145
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->D:Landroid/graphics/Path;

    .line 146
    .line 147
    new-instance v7, Landroid/graphics/Path;

    .line 148
    .line 149
    invoke-direct {v7}, Landroid/graphics/Path;-><init>()V

    .line 150
    .line 151
    .line 152
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->E:Landroid/graphics/Path;

    .line 153
    .line 154
    new-instance v7, Landroid/graphics/Path;

    .line 155
    .line 156
    invoke-direct {v7}, Landroid/graphics/Path;-><init>()V

    .line 157
    .line 158
    .line 159
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->F:Landroid/graphics/Path;

    .line 160
    .line 161
    new-instance v7, Landroid/graphics/Path;

    .line 162
    .line 163
    invoke-direct {v7}, Landroid/graphics/Path;-><init>()V

    .line 164
    .line 165
    .line 166
    iput-object v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->G:Landroid/graphics/Path;

    .line 167
    .line 168
    iput v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->J:I

    .line 169
    .line 170
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 171
    .line 172
    const v7, -0xa05718

    .line 173
    .line 174
    .line 175
    iput v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->L:I

    .line 176
    .line 177
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->M:I

    .line 178
    .line 179
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->N:I

    .line 180
    .line 181
    const/16 v7, 0x2d

    .line 182
    .line 183
    iput v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->O:I

    .line 184
    .line 185
    const/16 v8, 0x64

    .line 186
    .line 187
    iput v8, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->P:I

    .line 188
    .line 189
    iput-boolean v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->Q:Z

    .line 190
    .line 191
    iput v8, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->R:I

    .line 192
    .line 193
    iput-boolean v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->S:Z

    .line 194
    .line 195
    const/4 v8, -0x1

    .line 196
    iput v8, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->T:I

    .line 197
    .line 198
    iput v8, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->U:I

    .line 199
    .line 200
    const/16 v9, 0x14

    .line 201
    .line 202
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->V:I

    .line 203
    .line 204
    const/16 v9, 0x32

    .line 205
    .line 206
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->W:I

    .line 207
    .line 208
    const/16 v9, 0x3e

    .line 209
    .line 210
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a0:I

    .line 211
    .line 212
    iput v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->b0:I

    .line 213
    .line 214
    const/4 v7, 0x5

    .line 215
    iput v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->c0:I

    .line 216
    .line 217
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->d0:I

    .line 218
    .line 219
    iput-boolean v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->e0:Z

    .line 220
    .line 221
    iput-boolean v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->f0:Z

    .line 222
    .line 223
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->g0:Z

    .line 224
    .line 225
    const/high16 v7, 0x3f800000    # 1.0f

    .line 226
    .line 227
    iput v7, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->l0:F

    .line 228
    .line 229
    const/high16 v9, -0x40800000    # -1.0f

    .line 230
    .line 231
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->n0:F

    .line 232
    .line 233
    iput v8, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->o0:I

    .line 234
    .line 235
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->p0:F

    .line 236
    .line 237
    iput v8, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->q0:I

    .line 238
    .line 239
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->r0:F

    .line 240
    .line 241
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->s0:F

    .line 242
    .line 243
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->t0:F

    .line 244
    .line 245
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->u0:F

    .line 246
    .line 247
    const/high16 v10, 0x7fc00000    # Float.NaN

    .line 248
    .line 249
    iput v10, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->v0:F

    .line 250
    .line 251
    iput v8, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->w0:I

    .line 252
    .line 253
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->B0:F

    .line 254
    .line 255
    iput v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->C0:F

    .line 256
    .line 257
    new-instance v9, Ljava/util/IdentityHashMap;

    .line 258
    .line 259
    const/16 v10, 0x18

    .line 260
    .line 261
    invoke-direct {v9, v10}, Ljava/util/IdentityHashMap;-><init>(I)V

    .line 262
    .line 263
    .line 264
    iput-object v9, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->D0:Ljava/util/IdentityHashMap;

    .line 265
    .line 266
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 267
    .line 268
    .line 269
    move-result-object p1

    .line 270
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 271
    .line 272
    .line 273
    move-result-object p1

    .line 274
    iget p1, p1, Landroid/util/DisplayMetrics;->density:F

    .line 275
    .line 276
    iput p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->I:F

    .line 277
    .line 278
    sget-object v9, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 279
    .line 280
    invoke-virtual {p2, v9}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 281
    .line 282
    .line 283
    invoke-virtual {v4, v9}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 284
    .line 285
    .line 286
    const/high16 p2, 0x3f400000    # 0.75f

    .line 287
    .line 288
    mul-float p2, p2, p1

    .line 289
    .line 290
    const v10, 0x3f59999a    # 0.85f

    .line 291
    .line 292
    .line 293
    invoke-static {v10, p2}, Ljava/lang/Math;->max(FF)F

    .line 294
    .line 295
    .line 296
    move-result p2

    .line 297
    invoke-virtual {v4, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 298
    .line 299
    .line 300
    invoke-virtual {v5, v9}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 301
    .line 302
    .line 303
    const p2, 0x3f666666    # 0.9f

    .line 304
    .line 305
    .line 306
    mul-float p2, p2, p1

    .line 307
    .line 308
    invoke-static {v7, p2}, Ljava/lang/Math;->max(FF)F

    .line 309
    .line 310
    .line 311
    move-result p2

    .line 312
    invoke-virtual {v5, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 313
    .line 314
    .line 315
    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 316
    .line 317
    invoke-virtual {v6, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 318
    .line 319
    .line 320
    invoke-virtual {v2, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 321
    .line 322
    .line 323
    sget-object p2, Landroid/graphics/Paint$Align;->CENTER:Landroid/graphics/Paint$Align;

    .line 324
    .line 325
    invoke-virtual {v2, p2}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 326
    .line 327
    .line 328
    sget-object p2, Landroid/graphics/Typeface;->DEFAULT:Landroid/graphics/Typeface;

    .line 329
    .line 330
    invoke-static {p2, v0}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 331
    .line 332
    .line 333
    move-result-object v0

    .line 334
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 335
    .line 336
    .line 337
    const/high16 v0, 0x40000000    # 2.0f

    .line 338
    .line 339
    mul-float v0, v0, p1

    .line 340
    .line 341
    const v4, 0x3f4ccccd    # 0.8f

    .line 342
    .line 343
    .line 344
    mul-float p1, p1, v4

    .line 345
    .line 346
    const/high16 v4, -0x70000000

    .line 347
    .line 348
    const/4 v5, 0x0

    .line 349
    invoke-virtual {v2, v0, v5, p1, v4}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 350
    .line 351
    .line 352
    invoke-virtual {v3, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 353
    .line 354
    .line 355
    invoke-static {p2, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    .line 356
    .line 357
    .line 358
    move-result-object p1

    .line 359
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 360
    .line 361
    .line 362
    new-instance p1, Ljava/text/SimpleDateFormat;

    .line 363
    .line 364
    const-string p2, "H:mm"

    .line 365
    .line 366
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    invoke-direct {p1, p2, v0}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 371
    .line 372
    .line 373
    new-instance p2, Ljava/util/Date;

    .line 374
    .line 375
    invoke-direct {p2}, Ljava/util/Date;-><init>()V

    .line 376
    .line 377
    .line 378
    invoke-virtual {p1, p2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object p1

    .line 382
    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->H:Ljava/lang/String;

    .line 383
    .line 384
    return-void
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
.end method

.method public static b(Landroid/graphics/Bitmap;IILandroid/graphics/Matrix;)V
    .locals 3

    .line 1
    invoke-virtual {p3}, Landroid/graphics/Matrix;->reset()V

    .line 2
    .line 3
    .line 4
    if-eqz p0, :cond_2

    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-virtual {p0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 18
    .line 19
    .line 20
    move-result p0

    .line 21
    if-lez v0, :cond_2

    .line 22
    .line 23
    if-gtz p0, :cond_1

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_1
    int-to-float p1, p1

    .line 27
    int-to-float v0, v0

    .line 28
    div-float v1, p1, v0

    .line 29
    .line 30
    int-to-float p2, p2

    .line 31
    int-to-float p0, p0

    .line 32
    div-float v2, p2, p0

    .line 33
    .line 34
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 35
    .line 36
    .line 37
    move-result v1

    .line 38
    const/high16 v2, 0x3f000000    # 0.5f

    .line 39
    .line 40
    invoke-static {v0, v1, p1, v2}, Lk0/a;->j(FFFF)F

    .line 41
    .line 42
    .line 43
    move-result p1

    .line 44
    invoke-static {p0, v1, p2, v2}, Lk0/a;->j(FFFF)F

    .line 45
    .line 46
    .line 47
    move-result p0

    .line 48
    invoke-virtual {p3, v1, v1}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 49
    .line 50
    .line 51
    invoke-virtual {p3, p1, p0}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 52
    .line 53
    .line 54
    :cond_2
    :goto_0
    return-void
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


# virtual methods
.method public final a(LP3/n;I)V
    .locals 2

    .line 1
    and-int/lit8 v0, p2, 0x2

    .line 2
    .line 3
    const/high16 v1, -0x40800000    # -1.0f

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget v0, p1, LP3/n;->f:I

    .line 8
    .line 9
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->J:I

    .line 10
    .line 11
    iget v0, p1, LP3/n;->h:I

    .line 12
    .line 13
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->L:I

    .line 14
    .line 15
    invoke-virtual {p1}, LP3/n;->e()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->M:I

    .line 20
    .line 21
    iget v0, p1, LP3/n;->o:I

    .line 22
    .line 23
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->N:I

    .line 24
    .line 25
    iget v0, p1, LP3/n;->l:I

    .line 26
    .line 27
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->O:I

    .line 28
    .line 29
    iget v0, p1, LP3/n;->p:I

    .line 30
    .line 31
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->P:I

    .line 32
    .line 33
    iget-boolean v0, p1, LP3/n;->q:Z

    .line 34
    .line 35
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->Q:Z

    .line 36
    .line 37
    iget v0, p1, LP3/n;->r:I

    .line 38
    .line 39
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->R:I

    .line 40
    .line 41
    iget-boolean v0, p1, LP3/n;->s:Z

    .line 42
    .line 43
    iput-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->S:Z

    .line 44
    .line 45
    iget v0, p1, LP3/n;->t:I

    .line 46
    .line 47
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->T:I

    .line 48
    .line 49
    invoke-virtual {p0}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m()V

    .line 50
    .line 51
    .line 52
    const/4 v0, -0x1

    .line 53
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->o0:I

    .line 54
    .line 55
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->q0:I

    .line 56
    .line 57
    iput v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->r0:F

    .line 58
    .line 59
    :cond_0
    and-int/lit8 v0, p2, 0x4

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    iget v0, p1, LP3/n;->u:I

    .line 64
    .line 65
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 66
    .line 67
    invoke-virtual {p1}, LP3/n;->e()I

    .line 68
    .line 69
    .line 70
    move-result v0

    .line 71
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->M:I

    .line 72
    .line 73
    iget v0, p1, LP3/n;->v:I

    .line 74
    .line 75
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->V:I

    .line 76
    .line 77
    iget v0, p1, LP3/n;->w:I

    .line 78
    .line 79
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->W:I

    .line 80
    .line 81
    iget v0, p1, LP3/n;->x:I

    .line 82
    .line 83
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a0:I

    .line 84
    .line 85
    iget v0, p1, LP3/n;->y:I

    .line 86
    .line 87
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->b0:I

    .line 88
    .line 89
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 90
    .line 91
    iput v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->v0:F

    .line 92
    .line 93
    :cond_1
    and-int/lit8 p2, p2, 0x8

    .line 94
    .line 95
    if-eqz p2, :cond_2

    .line 96
    .line 97
    iget p2, p1, LP3/n;->A:I

    .line 98
    .line 99
    iput p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->c0:I

    .line 100
    .line 101
    iget p2, p1, LP3/n;->B:I

    .line 102
    .line 103
    iput p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->d0:I

    .line 104
    .line 105
    iget-boolean p2, p1, LP3/n;->C:Z

    .line 106
    .line 107
    iput-boolean p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->e0:Z

    .line 108
    .line 109
    iget-boolean p2, p1, LP3/n;->D:Z

    .line 110
    .line 111
    iput-boolean p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->f0:Z

    .line 112
    .line 113
    iget p2, p1, LP3/n;->p:I

    .line 114
    .line 115
    iput p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->P:I

    .line 116
    .line 117
    iget-boolean p1, p1, LP3/n;->q:Z

    .line 118
    .line 119
    iput-boolean p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->Q:Z

    .line 120
    .line 121
    iput v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->n0:F

    .line 122
    .line 123
    iput v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->p0:F

    .line 124
    .line 125
    iput v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->s0:F

    .line 126
    .line 127
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 128
    .line 129
    .line 130
    return-void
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

.method public final c(Landroid/graphics/Canvas;FFFF)V
    .locals 10

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 2
    .line 3
    iget-object v6, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m:Landroid/graphics/Paint;

    .line 4
    .line 5
    const/high16 v7, 0x42c80000    # 100.0f

    .line 6
    .line 7
    const/4 v8, 0x2

    .line 8
    if-eq v0, v8, :cond_1

    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z0:Landroid/graphics/BitmapShader;

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    int-to-float v0, v0

    .line 31
    const/high16 v1, 0x3f800000    # 1.0f

    .line 32
    .line 33
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    iget-object v2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 38
    .line 39
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 40
    .line 41
    .line 42
    move-result v2

    .line 43
    int-to-float v2, v2

    .line 44
    invoke-static {v1, v2}, Ljava/lang/Math;->max(FF)F

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    iget v3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->B0:F

    .line 49
    .line 50
    div-float/2addr v3, v0

    .line 51
    iget v4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->C0:F

    .line 52
    .line 53
    div-float/2addr v4, v2

    .line 54
    invoke-static {v3, v4}, Ljava/lang/Math;->max(FF)F

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    iget v4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->B0:F

    .line 59
    .line 60
    const/high16 v5, 0x3f000000    # 0.5f

    .line 61
    .line 62
    invoke-static {v0, v3, v4, v5}, Lk0/a;->j(FFFF)F

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    iget v4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->C0:F

    .line 67
    .line 68
    invoke-static {v2, v3, v4, v5}, Lk0/a;->j(FFFF)F

    .line 69
    .line 70
    .line 71
    move-result v2

    .line 72
    iget v4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 73
    .line 74
    if-nez v4, :cond_0

    .line 75
    .line 76
    iget v4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a0:I

    .line 77
    .line 78
    int-to-float v4, v4

    .line 79
    const v5, 0x3f19999a    # 0.6f

    .line 80
    .line 81
    .line 82
    mul-float v4, v4, v5

    .line 83
    .line 84
    iget v5, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->W:I

    .line 85
    .line 86
    int-to-float v5, v5

    .line 87
    const v9, 0x3ecccccd    # 0.4f

    .line 88
    .line 89
    .line 90
    mul-float v5, v5, v9

    .line 91
    .line 92
    add-float/2addr v5, v4

    .line 93
    div-float/2addr v5, v7

    .line 94
    const v4, 0x3d75c28f    # 0.06f

    .line 95
    .line 96
    .line 97
    mul-float v5, v5, v4

    .line 98
    .line 99
    add-float/2addr v5, v1

    .line 100
    goto :goto_0

    .line 101
    :cond_0
    const/high16 v5, 0x3f800000    # 1.0f

    .line 102
    .line 103
    :goto_0
    iget-object v4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->w:Landroid/graphics/Matrix;

    .line 104
    .line 105
    mul-float v3, v3, v5

    .line 106
    .line 107
    invoke-virtual {v4, v3, v3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 108
    .line 109
    .line 110
    sub-float/2addr v5, v1

    .line 111
    mul-float v1, v5, p2

    .line 112
    .line 113
    sub-float/2addr v0, v1

    .line 114
    mul-float v5, v5, p3

    .line 115
    .line 116
    sub-float/2addr v2, v5

    .line 117
    invoke-virtual {v4, v0, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z0:Landroid/graphics/BitmapShader;

    .line 121
    .line 122
    invoke-virtual {v0, v4}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z0:Landroid/graphics/BitmapShader;

    .line 126
    .line 127
    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 128
    .line 129
    .line 130
    add-float v4, p2, p4

    .line 131
    .line 132
    add-float v5, p3, p5

    .line 133
    .line 134
    move-object v1, p1

    .line 135
    move v2, p2

    .line 136
    move v3, p3

    .line 137
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 138
    .line 139
    .line 140
    const/4 p1, 0x0

    .line 141
    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 142
    .line 143
    .line 144
    goto :goto_1

    .line 145
    :cond_1
    move-object v1, p1

    .line 146
    move v2, p2

    .line 147
    move v3, p3

    .line 148
    :goto_1
    iget p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->J:I

    .line 149
    .line 150
    const/4 p2, 0x1

    .line 151
    if-nez p1, :cond_2

    .line 152
    .line 153
    const/4 p1, 0x1

    .line 154
    goto :goto_2

    .line 155
    :cond_2
    const/4 p1, 0x0

    .line 156
    :goto_2
    iget p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 157
    .line 158
    if-ne p3, v8, :cond_3

    .line 159
    .line 160
    const/16 p2, 0x30

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_3
    if-ne p3, p2, :cond_4

    .line 164
    .line 165
    iget p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->V:I

    .line 166
    .line 167
    int-to-float p2, p2

    .line 168
    div-float/2addr p2, v7

    .line 169
    const/high16 p3, 0x42500000    # 52.0f

    .line 170
    .line 171
    mul-float p2, p2, p3

    .line 172
    .line 173
    const/high16 p3, 0x42300000    # 44.0f

    .line 174
    .line 175
    add-float/2addr p2, p3

    .line 176
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 177
    .line 178
    .line 179
    move-result p2

    .line 180
    goto :goto_3

    .line 181
    :cond_4
    iget p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->V:I

    .line 182
    .line 183
    int-to-float p2, p2

    .line 184
    div-float/2addr p2, v7

    .line 185
    const/high16 p3, 0x42100000    # 36.0f

    .line 186
    .line 187
    mul-float p2, p2, p3

    .line 188
    .line 189
    invoke-static {p2}, Ljava/lang/Math;->round(F)I

    .line 190
    .line 191
    .line 192
    move-result p2

    .line 193
    :goto_3
    if-lez p2, :cond_6

    .line 194
    .line 195
    if-eqz p1, :cond_5

    .line 196
    .line 197
    const/16 p1, 0x18

    .line 198
    .line 199
    add-int/2addr p2, p1

    .line 200
    const/16 p3, 0xb9

    .line 201
    .line 202
    invoke-static {p3, p2}, Ljava/lang/Math;->min(II)I

    .line 203
    .line 204
    .line 205
    move-result p2

    .line 206
    const/16 p3, 0x1e

    .line 207
    .line 208
    invoke-static {p2, p1, p1, p3}, Landroid/graphics/Color;->argb(IIII)I

    .line 209
    .line 210
    .line 211
    move-result p1

    .line 212
    goto :goto_4

    .line 213
    :cond_5
    const/16 p1, 0xff

    .line 214
    .line 215
    invoke-static {p2, p1, p1, p1}, Landroid/graphics/Color;->argb(IIII)I

    .line 216
    .line 217
    .line 218
    move-result p1

    .line 219
    :goto_4
    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 220
    .line 221
    .line 222
    add-float v4, v2, p4

    .line 223
    .line 224
    add-float v5, v3, p5

    .line 225
    .line 226
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 227
    .line 228
    .line 229
    :cond_6
    iget p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->M:I

    .line 230
    .line 231
    if-eqz p1, :cond_7

    .line 232
    .line 233
    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 234
    .line 235
    .line 236
    add-float v4, v2, p4

    .line 237
    .line 238
    add-float v5, v3, p5

    .line 239
    .line 240
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 241
    .line 242
    .line 243
    :cond_7
    return-void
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

.method public final d(Landroid/graphics/Canvas;FFF)V
    .locals 10

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 2
    .line 3
    iget-object v6, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m:Landroid/graphics/Paint;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    const/4 v7, 0x0

    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 10
    .line 11
    .line 12
    const p2, 0x36ffffff

    .line 13
    .line 14
    .line 15
    invoke-virtual {v6, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 16
    .line 17
    .line 18
    const/4 v3, 0x0

    .line 19
    const/4 v2, 0x0

    .line 20
    move v5, p4

    .line 21
    move-object v1, p1

    .line 22
    move v4, p4

    .line 23
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 24
    .line 25
    .line 26
    return-void

    .line 27
    :cond_0
    move-object v1, p1

    .line 28
    move v4, p4

    .line 29
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z0:Landroid/graphics/BitmapShader;

    .line 30
    .line 31
    if-eqz p1, :cond_3

    .line 32
    .line 33
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 34
    .line 35
    if-eqz p1, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 38
    .line 39
    .line 40
    move-result p1

    .line 41
    if-eqz p1, :cond_1

    .line 42
    .line 43
    goto/16 :goto_1

    .line 44
    .line 45
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 46
    .line 47
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getWidth()I

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    int-to-float p1, p1

    .line 52
    const/high16 p4, 0x3f800000    # 1.0f

    .line 53
    .line 54
    invoke-static {p4, p1}, Ljava/lang/Math;->max(FF)F

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 59
    .line 60
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getHeight()I

    .line 61
    .line 62
    .line 63
    move-result v0

    .line 64
    int-to-float v0, v0

    .line 65
    invoke-static {p4, v0}, Ljava/lang/Math;->max(FF)F

    .line 66
    .line 67
    .line 68
    move-result v0

    .line 69
    iget v2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->B0:F

    .line 70
    .line 71
    div-float/2addr v2, p1

    .line 72
    iget v3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->C0:F

    .line 73
    .line 74
    div-float/2addr v3, v0

    .line 75
    invoke-static {v2, v3}, Ljava/lang/Math;->max(FF)F

    .line 76
    .line 77
    .line 78
    move-result v2

    .line 79
    iget v3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->B0:F

    .line 80
    .line 81
    const/high16 v5, 0x3f000000    # 0.5f

    .line 82
    .line 83
    invoke-static {p1, v2, v3, v5}, Lk0/a;->j(FFFF)F

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    iget v3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->C0:F

    .line 88
    .line 89
    invoke-static {v0, v2, v3, v5}, Lk0/a;->j(FFFF)F

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    iget v3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 94
    .line 95
    if-nez v3, :cond_2

    .line 96
    .line 97
    iget v3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a0:I

    .line 98
    .line 99
    int-to-float v3, v3

    .line 100
    const v8, 0x3f19999a    # 0.6f

    .line 101
    .line 102
    .line 103
    mul-float v3, v3, v8

    .line 104
    .line 105
    iget v8, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->W:I

    .line 106
    .line 107
    int-to-float v8, v8

    .line 108
    const v9, 0x3ecccccd    # 0.4f

    .line 109
    .line 110
    .line 111
    mul-float v8, v8, v9

    .line 112
    .line 113
    add-float/2addr v8, v3

    .line 114
    const/high16 v3, 0x42c80000    # 100.0f

    .line 115
    .line 116
    div-float/2addr v8, v3

    .line 117
    const v3, 0x3db851ec    # 0.09f

    .line 118
    .line 119
    .line 120
    mul-float v8, v8, v3

    .line 121
    .line 122
    add-float/2addr v8, p4

    .line 123
    goto :goto_0

    .line 124
    :cond_2
    const/high16 v8, 0x3f800000    # 1.0f

    .line 125
    .line 126
    :goto_0
    iget-object v3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->w:Landroid/graphics/Matrix;

    .line 127
    .line 128
    mul-float v2, v2, v8

    .line 129
    .line 130
    invoke-virtual {v3, v2, v2}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 131
    .line 132
    .line 133
    mul-float p2, p2, v8

    .line 134
    .line 135
    sub-float/2addr p1, p2

    .line 136
    sub-float p2, v8, p4

    .line 137
    .line 138
    mul-float p2, p2, v4

    .line 139
    .line 140
    mul-float p2, p2, v5

    .line 141
    .line 142
    sub-float/2addr p1, p2

    .line 143
    mul-float p3, p3, v8

    .line 144
    .line 145
    sub-float/2addr v0, p3

    .line 146
    sub-float/2addr v0, p2

    .line 147
    invoke-virtual {v3, p1, v0}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 148
    .line 149
    .line 150
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z0:Landroid/graphics/BitmapShader;

    .line 151
    .line 152
    invoke-virtual {p1, v3}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 153
    .line 154
    .line 155
    iget-object p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z0:Landroid/graphics/BitmapShader;

    .line 156
    .line 157
    invoke-virtual {v6, p1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 158
    .line 159
    .line 160
    const/4 v3, 0x0

    .line 161
    const/4 v2, 0x0

    .line 162
    move v5, v4

    .line 163
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 167
    .line 168
    .line 169
    :cond_3
    :goto_1
    return-void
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

.method public final e(Landroid/graphics/Canvas;FFFLandroid/graphics/Path;Landroid/graphics/Bitmap;FFI)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move/from16 v4, p4

    .line 6
    .line 7
    move-object/from16 v7, p6

    .line 8
    .line 9
    move/from16 v2, p7

    .line 10
    .line 11
    move/from16 v3, p8

    .line 12
    .line 13
    iget v5, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->J:I

    .line 14
    .line 15
    if-nez v5, :cond_0

    .line 16
    .line 17
    const/4 v10, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 v10, 0x0

    .line 20
    :goto_0
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 21
    .line 22
    .line 23
    move-result v11

    .line 24
    invoke-virtual/range {p1 .. p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 25
    .line 26
    .line 27
    move-object/from16 v5, p5

    .line 28
    .line 29
    invoke-virtual {v1, v5}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 30
    .line 31
    .line 32
    iget v5, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->J:I

    .line 33
    .line 34
    iget-object v6, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m:Landroid/graphics/Paint;

    .line 35
    .line 36
    iget-object v12, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->l:Landroid/graphics/Paint;

    .line 37
    .line 38
    iget-object v13, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A:Landroid/graphics/RectF;

    .line 39
    .line 40
    const/4 v14, 0x3

    .line 41
    const/4 v15, 0x0

    .line 42
    iget-object v8, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z:Landroid/graphics/Rect;

    .line 43
    .line 44
    const/4 v9, 0x0

    .line 45
    if-ne v5, v14, :cond_4

    .line 46
    .line 47
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->d(Landroid/graphics/Canvas;FFF)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v6, v15}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 51
    .line 52
    .line 53
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->M:I

    .line 54
    .line 55
    if-eqz v2, :cond_1

    .line 56
    .line 57
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 58
    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    const/4 v2, 0x0

    .line 62
    move/from16 v5, p4

    .line 63
    .line 64
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 65
    .line 66
    .line 67
    :cond_1
    invoke-static {v7}, Lw3/b;->p(Landroid/graphics/Bitmap;)Z

    .line 68
    .line 69
    .line 70
    move-result v2

    .line 71
    if-eqz v2, :cond_2

    .line 72
    .line 73
    invoke-static {v7, v10}, Lw3/M;->v(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    move-object v2, v15

    .line 79
    :goto_1
    if-eqz v2, :cond_3

    .line 80
    .line 81
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 82
    .line 83
    .line 84
    move-result v3

    .line 85
    if-nez v3, :cond_3

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_3
    move-object v2, v7

    .line 89
    :goto_2
    invoke-virtual {v12, v15}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 90
    .line 91
    .line 92
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 97
    .line 98
    .line 99
    move-result v5

    .line 100
    const/4 v6, 0x0

    .line 101
    invoke-virtual {v8, v6, v6, v3, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {v13, v9, v9, v4, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v2, v8, v13, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 108
    .line 109
    .line 110
    goto/16 :goto_6

    .line 111
    .line 112
    :cond_4
    const/4 v10, 0x2

    .line 113
    if-ne v5, v10, :cond_9

    .line 114
    .line 115
    invoke-virtual {v0, v1, v2, v3, v4}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->d(Landroid/graphics/Canvas;FFF)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v6, v15}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 119
    .line 120
    .line 121
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->L:I

    .line 122
    .line 123
    invoke-static {v2}, Lw3/M;->G(I)I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 128
    .line 129
    .line 130
    const/4 v3, 0x0

    .line 131
    const/4 v2, 0x0

    .line 132
    move/from16 v5, p4

    .line 133
    .line 134
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 135
    .line 136
    .line 137
    iget v1, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->M:I

    .line 138
    .line 139
    if-eqz v1, :cond_5

    .line 140
    .line 141
    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setColor(I)V

    .line 142
    .line 143
    .line 144
    const/4 v3, 0x0

    .line 145
    const/4 v2, 0x0

    .line 146
    move/from16 v5, p4

    .line 147
    .line 148
    move-object/from16 v1, p1

    .line 149
    .line 150
    move/from16 v4, p4

    .line 151
    .line 152
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 153
    .line 154
    .line 155
    goto :goto_3

    .line 156
    :cond_5
    move-object/from16 v1, p1

    .line 157
    .line 158
    move/from16 v4, p4

    .line 159
    .line 160
    :goto_3
    invoke-static {v7}, Lw3/b;->p(Landroid/graphics/Bitmap;)Z

    .line 161
    .line 162
    .line 163
    move-result v2

    .line 164
    if-eqz v2, :cond_6

    .line 165
    .line 166
    invoke-static {v7}, Lw3/M;->A(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 167
    .line 168
    .line 169
    move-result-object v15

    .line 170
    :cond_6
    if-eqz v15, :cond_8

    .line 171
    .line 172
    invoke-virtual {v15}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 173
    .line 174
    .line 175
    move-result v2

    .line 176
    if-nez v2, :cond_8

    .line 177
    .line 178
    invoke-static {v7}, Lw3/b;->l(Landroid/graphics/Bitmap;)Lw3/a;

    .line 179
    .line 180
    .line 181
    move-result-object v2

    .line 182
    if-eqz v2, :cond_7

    .line 183
    .line 184
    invoke-virtual {v2}, Lw3/a;->b()Z

    .line 185
    .line 186
    .line 187
    move-result v2

    .line 188
    if-eqz v2, :cond_7

    .line 189
    .line 190
    const/4 v2, 0x1

    .line 191
    goto :goto_4

    .line 192
    :cond_7
    const/4 v2, 0x0

    .line 193
    :goto_4
    iget v3, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->L:I

    .line 194
    .line 195
    invoke-static {v3, v2}, Lw3/M;->C(IZ)Landroid/graphics/ColorMatrixColorFilter;

    .line 196
    .line 197
    .line 198
    move-result-object v2

    .line 199
    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 200
    .line 201
    .line 202
    invoke-virtual {v15}, Landroid/graphics/Bitmap;->getWidth()I

    .line 203
    .line 204
    .line 205
    move-result v2

    .line 206
    invoke-virtual {v15}, Landroid/graphics/Bitmap;->getHeight()I

    .line 207
    .line 208
    .line 209
    move-result v3

    .line 210
    const/4 v6, 0x0

    .line 211
    invoke-virtual {v8, v6, v6, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v13, v9, v9, v4, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 215
    .line 216
    .line 217
    invoke-virtual {v1, v15, v8, v13, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 218
    .line 219
    .line 220
    goto :goto_6

    .line 221
    :cond_8
    const/4 v6, 0x0

    .line 222
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->L:I

    .line 223
    .line 224
    invoke-static {v7, v2}, Lw3/M;->q(Landroid/graphics/Bitmap;I)Landroid/graphics/ColorMatrixColorFilter;

    .line 225
    .line 226
    .line 227
    move-result-object v2

    .line 228
    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 229
    .line 230
    .line 231
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getWidth()I

    .line 232
    .line 233
    .line 234
    move-result v2

    .line 235
    invoke-virtual {v7}, Landroid/graphics/Bitmap;->getHeight()I

    .line 236
    .line 237
    .line 238
    move-result v3

    .line 239
    invoke-virtual {v8, v6, v6, v2, v3}, Landroid/graphics/Rect;->set(IIII)V

    .line 240
    .line 241
    .line 242
    invoke-virtual {v13, v9, v9, v4, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1, v7, v8, v13, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 246
    .line 247
    .line 248
    goto :goto_6

    .line 249
    :cond_9
    if-nez v5, :cond_b

    .line 250
    .line 251
    invoke-static {v7}, Lw3/M;->r(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 252
    .line 253
    .line 254
    move-result-object v2

    .line 255
    if-eqz v2, :cond_a

    .line 256
    .line 257
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 258
    .line 259
    .line 260
    move-result v3

    .line 261
    if-nez v3, :cond_a

    .line 262
    .line 263
    goto :goto_5

    .line 264
    :cond_a
    move-object v2, v7

    .line 265
    :goto_5
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->k(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    invoke-virtual {v12, v15}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 270
    .line 271
    .line 272
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 273
    .line 274
    .line 275
    move-result v3

    .line 276
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 277
    .line 278
    .line 279
    move-result v5

    .line 280
    const/4 v6, 0x0

    .line 281
    invoke-virtual {v8, v6, v6, v3, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 282
    .line 283
    .line 284
    invoke-virtual {v13, v9, v9, v4, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v1, v2, v8, v13, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 288
    .line 289
    .line 290
    goto :goto_6

    .line 291
    :cond_b
    const/4 v6, 0x0

    .line 292
    invoke-virtual {v0, v7}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->k(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 293
    .line 294
    .line 295
    move-result-object v2

    .line 296
    invoke-virtual {v12, v15}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    .line 297
    .line 298
    .line 299
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getWidth()I

    .line 300
    .line 301
    .line 302
    move-result v3

    .line 303
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->getHeight()I

    .line 304
    .line 305
    .line 306
    move-result v5

    .line 307
    invoke-virtual {v8, v6, v6, v3, v5}, Landroid/graphics/Rect;->set(IIII)V

    .line 308
    .line 309
    .line 310
    invoke-virtual {v13, v9, v9, v4, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 311
    .line 312
    .line 313
    invoke-virtual {v1, v2, v8, v13, v12}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    .line 314
    .line 315
    .line 316
    :goto_6
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->N:I

    .line 317
    .line 318
    if-lez v2, :cond_c

    .line 319
    .line 320
    invoke-virtual {v13, v9, v9, v4, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 321
    .line 322
    .line 323
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->N:I

    .line 324
    .line 325
    iget v3, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->O:I

    .line 326
    .line 327
    invoke-static {v3}, Lcom/anagh/openliquid/internal/ioslauncher/j;->f(I)F

    .line 328
    .line 329
    .line 330
    move-result v3

    .line 331
    iget v4, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->N:I

    .line 332
    .line 333
    iget v5, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->J:I

    .line 334
    .line 335
    invoke-static {v4, v5}, Lw3/G;->r(II)I

    .line 336
    .line 337
    .line 338
    move-result v4

    .line 339
    invoke-static {v7}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    .line 340
    .line 341
    .line 342
    move-result v5

    .line 343
    mul-int/lit8 v6, p9, 0x1f

    .line 344
    .line 345
    xor-int/2addr v5, v6

    .line 346
    move-object/from16 p2, v1

    .line 347
    .line 348
    move/from16 p4, v2

    .line 349
    .line 350
    move/from16 p5, v3

    .line 351
    .line 352
    move/from16 p6, v4

    .line 353
    .line 354
    move/from16 p7, v5

    .line 355
    .line 356
    move-object/from16 p3, v13

    .line 357
    .line 358
    invoke-static/range {p2 .. p7}, Lw3/G;->d(Landroid/graphics/Canvas;Landroid/graphics/RectF;IFII)V

    .line 359
    .line 360
    .line 361
    :cond_c
    invoke-virtual {v1, v11}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 362
    .line 363
    .line 364
    return-void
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
.end method

.method public final f(Landroid/graphics/Canvas;FFF[Landroid/graphics/Bitmap;ZI)V
    .locals 18

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    move-object/from16 v10, p5

    .line 6
    .line 7
    move/from16 v11, p7

    .line 8
    .line 9
    const/4 v12, 0x1

    .line 10
    if-eqz p6, :cond_0

    .line 11
    .line 12
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->E:Landroid/graphics/Path;

    .line 13
    .line 14
    :goto_0
    move-object v6, v2

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->D:Landroid/graphics/Path;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :goto_1
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 20
    .line 21
    .line 22
    move-result v13

    .line 23
    invoke-virtual/range {p1 .. p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {v1, v6}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v3, 0x0

    .line 31
    move/from16 v5, p4

    .line 32
    .line 33
    move/from16 v4, p4

    .line 34
    .line 35
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->c(Landroid/graphics/Canvas;FFFF)V

    .line 36
    .line 37
    .line 38
    move-object v8, v0

    .line 39
    iget v0, v8, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->N:I

    .line 40
    .line 41
    sget v1, Lw3/G;->a:I

    .line 42
    .line 43
    if-eq v0, v12, :cond_2

    .line 44
    .line 45
    const/4 v1, 0x3

    .line 46
    if-ne v0, v1, :cond_1

    .line 47
    .line 48
    goto :goto_2

    .line 49
    :cond_1
    move-object v14, v6

    .line 50
    goto :goto_3

    .line 51
    :cond_2
    :goto_2
    invoke-static/range {p4 .. p4}, Ljava/lang/Math;->round(F)I

    .line 52
    .line 53
    .line 54
    move-result v2

    .line 55
    invoke-static/range {p4 .. p4}, Ljava/lang/Math;->round(F)I

    .line 56
    .line 57
    .line 58
    move-result v3

    .line 59
    iget v0, v8, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->I:F

    .line 60
    .line 61
    const v1, 0x3ee66666    # 0.45f

    .line 62
    .line 63
    .line 64
    mul-float v4, v0, v1

    .line 65
    .line 66
    add-int/lit16 v5, v11, 0x2bd

    .line 67
    .line 68
    move-object v1, v6

    .line 69
    iget v6, v8, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->N:I

    .line 70
    .line 71
    const v7, 0x3f666666    # 0.9f

    .line 72
    .line 73
    .line 74
    move-object/from16 v0, p1

    .line 75
    .line 76
    invoke-static/range {v0 .. v7}, Lw3/G;->f(Landroid/graphics/Canvas;Landroid/graphics/Path;IIFIIF)V

    .line 77
    .line 78
    .line 79
    move-object v14, v1

    .line 80
    :goto_3
    if-eqz v10, :cond_6

    .line 81
    .line 82
    array-length v0, v10

    .line 83
    if-lez v0, :cond_6

    .line 84
    .line 85
    const v0, 0x3e0f5c29    # 0.14f

    .line 86
    .line 87
    .line 88
    mul-float v15, p4, v0

    .line 89
    .line 90
    const v0, 0x3da3d70a    # 0.08f

    .line 91
    .line 92
    .line 93
    mul-float v16, p4, v0

    .line 94
    .line 95
    const/high16 v0, 0x40000000    # 2.0f

    .line 96
    .line 97
    mul-float v0, v0, v15

    .line 98
    .line 99
    sub-float v0, p4, v0

    .line 100
    .line 101
    sub-float v0, v0, v16

    .line 102
    .line 103
    const/high16 v1, 0x3f000000    # 0.5f

    .line 104
    .line 105
    mul-float v4, v0, v1

    .line 106
    .line 107
    iget v0, v8, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->r0:F

    .line 108
    .line 109
    sub-float/2addr v0, v4

    .line 110
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 111
    .line 112
    .line 113
    move-result v0

    .line 114
    iget-object v5, v8, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->G:Landroid/graphics/Path;

    .line 115
    .line 116
    const/high16 v1, 0x3e800000    # 0.25f

    .line 117
    .line 118
    cmpl-float v0, v0, v1

    .line 119
    .line 120
    if-lez v0, :cond_3

    .line 121
    .line 122
    iput v4, v8, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->r0:F

    .line 123
    .line 124
    iget v0, v8, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->O:I

    .line 125
    .line 126
    invoke-static {v0}, Lcom/anagh/openliquid/internal/ioslauncher/j;->f(I)F

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    invoke-static {v5, v4, v4, v0}, Lcom/anagh/openliquid/internal/ioslauncher/j;->a(Landroid/graphics/Path;FFF)V

    .line 131
    .line 132
    .line 133
    :cond_3
    const/4 v0, 0x0

    .line 134
    :goto_4
    const/4 v1, 0x4

    .line 135
    array-length v2, v10

    .line 136
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 137
    .line 138
    .line 139
    move-result v1

    .line 140
    if-ge v0, v1, :cond_6

    .line 141
    .line 142
    aget-object v6, v10, v0

    .line 143
    .line 144
    if-eqz v6, :cond_4

    .line 145
    .line 146
    invoke-virtual {v6}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 147
    .line 148
    .line 149
    move-result v1

    .line 150
    if-eqz v1, :cond_5

    .line 151
    .line 152
    :cond_4
    move-object/from16 v1, p1

    .line 153
    .line 154
    move/from16 v17, v0

    .line 155
    .line 156
    move-object v0, v8

    .line 157
    goto :goto_5

    .line 158
    :cond_5
    rem-int/lit8 v1, v0, 0x2

    .line 159
    .line 160
    int-to-float v1, v1

    .line 161
    add-float v2, v4, v16

    .line 162
    .line 163
    mul-float v1, v1, v2

    .line 164
    .line 165
    add-float/2addr v1, v15

    .line 166
    div-int/lit8 v3, v0, 0x2

    .line 167
    .line 168
    int-to-float v3, v3

    .line 169
    mul-float v3, v3, v2

    .line 170
    .line 171
    add-float/2addr v3, v15

    .line 172
    add-float v7, p2, v1

    .line 173
    .line 174
    add-float v8, p3, v3

    .line 175
    .line 176
    mul-int/lit8 v2, v11, 0x7

    .line 177
    .line 178
    add-int v9, v2, v0

    .line 179
    .line 180
    move/from16 v17, v0

    .line 181
    .line 182
    move v2, v1

    .line 183
    move-object/from16 v0, p0

    .line 184
    .line 185
    move-object/from16 v1, p1

    .line 186
    .line 187
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->e(Landroid/graphics/Canvas;FFFLandroid/graphics/Path;Landroid/graphics/Bitmap;FFI)V

    .line 188
    .line 189
    .line 190
    :goto_5
    add-int/lit8 v2, v17, 0x1

    .line 191
    .line 192
    move-object v8, v0

    .line 193
    move v0, v2

    .line 194
    goto :goto_4

    .line 195
    :cond_6
    move-object/from16 v1, p1

    .line 196
    .line 197
    move-object v0, v8

    .line 198
    invoke-virtual {v1, v13}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 199
    .line 200
    .line 201
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 202
    .line 203
    if-nez v2, :cond_7

    .line 204
    .line 205
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 206
    .line 207
    .line 208
    move-result v2

    .line 209
    invoke-virtual/range {p1 .. p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 210
    .line 211
    .line 212
    iget-object v3, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->r:Landroid/graphics/Paint;

    .line 213
    .line 214
    const/16 v4, 0xc3

    .line 215
    .line 216
    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 217
    .line 218
    .line 219
    invoke-virtual {v1, v14, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 220
    .line 221
    .line 222
    invoke-virtual {v1, v2}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 223
    .line 224
    .line 225
    :cond_7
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
.end method

.method public final g(Landroid/graphics/Canvas;FFFLandroid/graphics/Bitmap;ZI)V
    .locals 10

    .line 1
    if-eqz p5, :cond_5

    .line 2
    .line 3
    invoke-virtual {p5}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_5

    .line 10
    :cond_0
    if-eqz p6, :cond_1

    .line 11
    .line 12
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->E:Landroid/graphics/Path;

    .line 13
    .line 14
    :goto_0
    move-object v5, v1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->D:Landroid/graphics/Path;

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :goto_1
    move v7, p2

    .line 20
    move v8, p3

    .line 21
    move-object v0, p0

    .line 22
    move-object v1, p1

    .line 23
    move v2, p2

    .line 24
    move v3, p3

    .line 25
    move v4, p4

    .line 26
    move-object v6, p5

    .line 27
    move/from16 v9, p7

    .line 28
    .line 29
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->e(Landroid/graphics/Canvas;FFFLandroid/graphics/Path;Landroid/graphics/Bitmap;FFI)V

    .line 30
    .line 31
    .line 32
    iget v2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->J:I

    .line 33
    .line 34
    const/4 v3, 0x3

    .line 35
    if-eq v2, v3, :cond_3

    .line 36
    .line 37
    const/4 v3, 0x2

    .line 38
    if-ne v2, v3, :cond_2

    .line 39
    .line 40
    goto :goto_2

    .line 41
    :cond_2
    const/4 v2, 0x0

    .line 42
    goto :goto_3

    .line 43
    :cond_3
    :goto_2
    const/4 v2, 0x1

    .line 44
    :goto_3
    iget v3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 45
    .line 46
    if-nez v3, :cond_5

    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    invoke-virtual/range {p1 .. p3}, Landroid/graphics/Canvas;->translate(FF)V

    .line 53
    .line 54
    .line 55
    iget-object v4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->r:Landroid/graphics/Paint;

    .line 56
    .line 57
    if-eqz v2, :cond_4

    .line 58
    .line 59
    const/16 v2, 0xeb

    .line 60
    .line 61
    goto :goto_4

    .line 62
    :cond_4
    const/16 v2, 0x5f

    .line 63
    .line 64
    :goto_4
    invoke-virtual {v4, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1, v5, v4}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p1, v3}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 71
    .line 72
    .line 73
    :cond_5
    :goto_5
    return-void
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
.end method

.method public final h()V
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_0

    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i0:Landroid/graphics/Bitmap;

    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->k0:Landroid/graphics/Bitmap;

    .line 10
    .line 11
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 14
    .line 15
    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_1

    .line 18
    .line 19
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 20
    .line 21
    if-eq v1, v0, :cond_1

    .line 22
    .line 23
    iput-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 24
    .line 25
    new-instance v1, Landroid/graphics/BitmapShader;

    .line 26
    .line 27
    sget-object v2, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 28
    .line 29
    invoke-direct {v1, v0, v2, v2}, Landroid/graphics/BitmapShader;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Shader$TileMode;Landroid/graphics/Shader$TileMode;)V

    .line 30
    .line 31
    .line 32
    iput-object v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->z0:Landroid/graphics/BitmapShader;

    .line 33
    .line 34
    :cond_1
    return-void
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
.end method

.method public final i(Landroid/graphics/Path;FZ)V
    .locals 3

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->p0:F

    .line 4
    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->n0:F

    .line 7
    .line 8
    :goto_0
    if-eqz p3, :cond_1

    .line 9
    .line 10
    iget v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->q0:I

    .line 11
    .line 12
    goto :goto_1

    .line 13
    :cond_1
    iget v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->o0:I

    .line 14
    .line 15
    :goto_1
    sub-float/2addr v0, p2

    .line 16
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    const/high16 v2, 0x3e800000    # 0.25f

    .line 21
    .line 22
    cmpg-float v0, v0, v2

    .line 23
    .line 24
    if-gez v0, :cond_2

    .line 25
    .line 26
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->O:I

    .line 27
    .line 28
    if-ne v1, v0, :cond_2

    .line 29
    .line 30
    return-void

    .line 31
    :cond_2
    if-eqz p3, :cond_3

    .line 32
    .line 33
    iput p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->p0:F

    .line 34
    .line 35
    iget p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->O:I

    .line 36
    .line 37
    iput p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->q0:I

    .line 38
    .line 39
    goto :goto_2

    .line 40
    :cond_3
    iput p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->n0:F

    .line 41
    .line 42
    iget p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->O:I

    .line 43
    .line 44
    iput p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->o0:I

    .line 45
    .line 46
    :goto_2
    iget p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->O:I

    .line 47
    .line 48
    invoke-static {p3}, Lcom/anagh/openliquid/internal/ioslauncher/j;->f(I)F

    .line 49
    .line 50
    .line 51
    move-result p3

    .line 52
    invoke-static {p1, p2, p2, p3}, Lcom/anagh/openliquid/internal/ioslauncher/j;->a(Landroid/graphics/Path;FFF)V

    .line 53
    .line 54
    .line 55
    return-void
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

.method public final j(F)V
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->x0:Landroid/graphics/LinearGradient;

    .line 4
    .line 5
    if-eqz v1, :cond_0

    .line 6
    .line 7
    iget v1, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->v0:F

    .line 8
    .line 9
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->b0:I

    .line 10
    .line 11
    int-to-float v2, v2

    .line 12
    cmpl-float v1, v1, v2

    .line 13
    .line 14
    if-nez v1, :cond_0

    .line 15
    .line 16
    iget v1, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->w0:I

    .line 17
    .line 18
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a0:I

    .line 19
    .line 20
    if-eq v1, v2, :cond_1

    .line 21
    .line 22
    :cond_0
    iget v1, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->b0:I

    .line 23
    .line 24
    int-to-float v2, v1

    .line 25
    iput v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->v0:F

    .line 26
    .line 27
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a0:I

    .line 28
    .line 29
    iput v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->w0:I

    .line 30
    .line 31
    int-to-double v1, v1

    .line 32
    invoke-static {v1, v2}, Ljava/lang/Math;->toRadians(D)D

    .line 33
    .line 34
    .line 35
    move-result-wide v1

    .line 36
    invoke-static {v1, v2}, Ljava/lang/Math;->cos(D)D

    .line 37
    .line 38
    .line 39
    move-result-wide v3

    .line 40
    double-to-float v3, v3

    .line 41
    const/high16 v4, 0x3f000000    # 0.5f

    .line 42
    .line 43
    mul-float v3, v3, v4

    .line 44
    .line 45
    invoke-static {v1, v2}, Ljava/lang/Math;->sin(D)D

    .line 46
    .line 47
    .line 48
    move-result-wide v1

    .line 49
    double-to-float v1, v1

    .line 50
    mul-float v1, v1, v4

    .line 51
    .line 52
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a0:I

    .line 53
    .line 54
    int-to-float v2, v2

    .line 55
    const/high16 v5, 0x42c80000    # 100.0f

    .line 56
    .line 57
    div-float/2addr v2, v5

    .line 58
    const v5, 0x3eb33333    # 0.35f

    .line 59
    .line 60
    .line 61
    mul-float v2, v2, v5

    .line 62
    .line 63
    const v5, 0x3f266666    # 0.65f

    .line 64
    .line 65
    .line 66
    add-float/2addr v2, v5

    .line 67
    const/high16 v5, 0x436b0000    # 235.0f

    .line 68
    .line 69
    mul-float v5, v5, v2

    .line 70
    .line 71
    invoke-static {v5}, Ljava/lang/Math;->round(F)I

    .line 72
    .line 73
    .line 74
    move-result v5

    .line 75
    const/16 v6, 0xff

    .line 76
    .line 77
    invoke-static {v6, v5}, Ljava/lang/Math;->min(II)I

    .line 78
    .line 79
    .line 80
    move-result v5

    .line 81
    const/high16 v7, 0x42500000    # 52.0f

    .line 82
    .line 83
    mul-float v7, v7, v2

    .line 84
    .line 85
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 86
    .line 87
    .line 88
    move-result v7

    .line 89
    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    const/high16 v8, 0x43250000    # 165.0f

    .line 94
    .line 95
    mul-float v2, v2, v8

    .line 96
    .line 97
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 98
    .line 99
    .line 100
    move-result v2

    .line 101
    invoke-static {v6, v2}, Ljava/lang/Math;->min(II)I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    new-instance v8, Landroid/graphics/LinearGradient;

    .line 106
    .line 107
    sub-float v9, v4, v3

    .line 108
    .line 109
    sub-float v10, v4, v1

    .line 110
    .line 111
    add-float v11, v3, v4

    .line 112
    .line 113
    add-float v12, v1, v4

    .line 114
    .line 115
    invoke-static {v5, v6, v6, v6}, Landroid/graphics/Color;->argb(IIII)I

    .line 116
    .line 117
    .line 118
    move-result v1

    .line 119
    invoke-static {v7, v6, v6, v6}, Landroid/graphics/Color;->argb(IIII)I

    .line 120
    .line 121
    .line 122
    move-result v3

    .line 123
    invoke-static {v2, v6, v6, v6}, Landroid/graphics/Color;->argb(IIII)I

    .line 124
    .line 125
    .line 126
    move-result v2

    .line 127
    filled-new-array {v1, v3, v2}, [I

    .line 128
    .line 129
    .line 130
    move-result-object v13

    .line 131
    const/4 v1, 0x3

    .line 132
    new-array v14, v1, [F

    .line 133
    .line 134
    fill-array-data v14, :array_0

    .line 135
    .line 136
    .line 137
    sget-object v15, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 138
    .line 139
    invoke-direct/range {v8 .. v15}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 140
    .line 141
    .line 142
    iput-object v8, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->x0:Landroid/graphics/LinearGradient;

    .line 143
    .line 144
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->r:Landroid/graphics/Paint;

    .line 145
    .line 146
    invoke-virtual {v1, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 147
    .line 148
    .line 149
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->s:Landroid/graphics/Paint;

    .line 150
    .line 151
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->x0:Landroid/graphics/LinearGradient;

    .line 152
    .line 153
    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 154
    .line 155
    .line 156
    :cond_1
    iget-object v1, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->x:Landroid/graphics/Matrix;

    .line 157
    .line 158
    move/from16 v2, p1

    .line 159
    .line 160
    invoke-virtual {v1, v2, v2}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 161
    .line 162
    .line 163
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->x0:Landroid/graphics/LinearGradient;

    .line 164
    .line 165
    invoke-virtual {v2, v1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 166
    .line 167
    .line 168
    return-void

    .line 169
    :array_0
    .array-data 4
        0x0
        0x3f000000    # 0.5f
        0x3f800000    # 1.0f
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

.method public final k(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->O:I

    .line 2
    .line 3
    const/16 v1, 0x2d

    .line 4
    .line 5
    if-ge v0, v1, :cond_2

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->D0:Ljava/util/IdentityHashMap;

    .line 15
    .line 16
    invoke-virtual {v0, p1}, Ljava/util/IdentityHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Landroid/graphics/Bitmap;

    .line 21
    .line 22
    if-eqz v1, :cond_1

    .line 23
    .line 24
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_1

    .line 29
    .line 30
    return-object v1

    .line 31
    :cond_1
    invoke-static {p1}, Lcom/anagh/openliquid/internal/f3;->p(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    if-eqz v1, :cond_2

    .line 36
    .line 37
    invoke-virtual {v1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 38
    .line 39
    .line 40
    move-result v2

    .line 41
    if-nez v2, :cond_2

    .line 42
    .line 43
    invoke-virtual {v0, p1, v1}, Ljava/util/IdentityHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    return-object v1

    .line 47
    :cond_2
    :goto_0
    return-object p1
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
.end method

.method public final l(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;Z)V
    .locals 4

    .line 1
    if-eqz p1, :cond_6

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    goto/16 :goto_3

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i0:Landroid/graphics/Bitmap;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    const/high16 v2, 0x3f800000    # 1.0f

    .line 15
    .line 16
    if-eqz v0, :cond_2

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_2

    .line 23
    .line 24
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i0:Landroid/graphics/Bitmap;

    .line 25
    .line 26
    if-eq v0, p1, :cond_2

    .line 27
    .line 28
    if-eqz p3, :cond_2

    .line 29
    .line 30
    iput-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->j0:Landroid/graphics/Bitmap;

    .line 31
    .line 32
    const/4 p3, 0x0

    .line 33
    iput p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->l0:F

    .line 34
    .line 35
    iget-object p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m0:Landroid/animation/ValueAnimator;

    .line 36
    .line 37
    if-eqz p3, :cond_1

    .line 38
    .line 39
    invoke-virtual {p3}, Landroid/animation/ValueAnimator;->cancel()V

    .line 40
    .line 41
    .line 42
    :cond_1
    const/4 p3, 0x2

    .line 43
    new-array p3, p3, [F

    .line 44
    .line 45
    fill-array-data p3, :array_0

    .line 46
    .line 47
    .line 48
    invoke-static {p3}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 49
    .line 50
    .line 51
    move-result-object p3

    .line 52
    const-wide/16 v2, 0x104

    .line 53
    .line 54
    invoke-virtual {p3, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 55
    .line 56
    .line 57
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 58
    .line 59
    const/high16 v2, 0x40000000    # 2.0f

    .line 60
    .line 61
    invoke-direct {v0, v2}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {p3, v0}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 65
    .line 66
    .line 67
    new-instance v0, LD3/k;

    .line 68
    .line 69
    const/4 v2, 0x3

    .line 70
    invoke-direct {v0, v2, p0}, LD3/k;-><init>(ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p3, v0}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 74
    .line 75
    .line 76
    iput-object p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m0:Landroid/animation/ValueAnimator;

    .line 77
    .line 78
    invoke-virtual {p3}, Landroid/animation/ValueAnimator;->start()V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :cond_2
    iput-object v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->j0:Landroid/graphics/Bitmap;

    .line 83
    .line 84
    iput v2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->l0:F

    .line 85
    .line 86
    :goto_0
    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i0:Landroid/graphics/Bitmap;

    .line 87
    .line 88
    if-eqz p2, :cond_3

    .line 89
    .line 90
    invoke-virtual {p2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 91
    .line 92
    .line 93
    move-result p3

    .line 94
    if-nez p3, :cond_3

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    move-object p2, p1

    .line 98
    :goto_1
    iput-object p2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->k0:Landroid/graphics/Bitmap;

    .line 99
    .line 100
    iput-object v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->A0:Landroid/graphics/Bitmap;

    .line 101
    .line 102
    invoke-static {p1}, Ll3/f;->e(Landroid/graphics/Bitmap;)I

    .line 103
    .line 104
    .line 105
    move-result p1

    .line 106
    iput p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->U:I

    .line 107
    .line 108
    invoke-virtual {p0}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m()V

    .line 109
    .line 110
    .line 111
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 112
    .line 113
    .line 114
    move-result p1

    .line 115
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    if-lez p1, :cond_5

    .line 120
    .line 121
    if-gtz p2, :cond_4

    .line 122
    .line 123
    goto :goto_2

    .line 124
    :cond_4
    iget-object p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i0:Landroid/graphics/Bitmap;

    .line 125
    .line 126
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->u:Landroid/graphics/Matrix;

    .line 127
    .line 128
    invoke-static {p3, p1, p2, v0}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->b(Landroid/graphics/Bitmap;IILandroid/graphics/Matrix;)V

    .line 129
    .line 130
    .line 131
    iget-object p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->j0:Landroid/graphics/Bitmap;

    .line 132
    .line 133
    iget-object v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->v:Landroid/graphics/Matrix;

    .line 134
    .line 135
    invoke-static {p3, p1, p2, v0}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->b(Landroid/graphics/Bitmap;IILandroid/graphics/Matrix;)V

    .line 136
    .line 137
    .line 138
    :cond_5
    :goto_2
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 139
    .line 140
    .line 141
    :cond_6
    :goto_3
    return-void

    .line 142
    nop

    .line 143
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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

.method public final m()V
    .locals 6

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->S:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->U:I

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->T:I

    .line 9
    .line 10
    const/high16 v1, -0x1000000

    .line 11
    .line 12
    or-int/2addr v0, v1

    .line 13
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->o:Landroid/text/TextPaint;

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, LH/a;->e(I)D

    .line 19
    .line 20
    .line 21
    move-result-wide v2

    .line 22
    const-wide v4, 0x3fd6666666666666L    # 0.35

    .line 23
    .line 24
    .line 25
    .line 26
    .line 27
    cmpg-double v0, v2, v4

    .line 28
    .line 29
    if-gez v0, :cond_1

    .line 30
    .line 31
    const/4 v0, 0x1

    .line 32
    goto :goto_1

    .line 33
    :cond_1
    const/4 v0, 0x0

    .line 34
    :goto_1
    iget v2, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->I:F

    .line 35
    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    const v3, 0x3f99999a    # 1.2f

    .line 39
    .line 40
    .line 41
    :goto_2
    mul-float v3, v3, v2

    .line 42
    .line 43
    goto :goto_3

    .line 44
    :cond_2
    const/high16 v3, 0x40000000    # 2.0f

    .line 45
    .line 46
    goto :goto_2

    .line 47
    :goto_3
    if-eqz v0, :cond_3

    .line 48
    .line 49
    const v4, 0x3ecccccd    # 0.4f

    .line 50
    .line 51
    .line 52
    :goto_4
    mul-float v2, v2, v4

    .line 53
    .line 54
    goto :goto_5

    .line 55
    :cond_3
    const v4, 0x3f4ccccd    # 0.8f

    .line 56
    .line 57
    .line 58
    goto :goto_4

    .line 59
    :goto_5
    if-eqz v0, :cond_4

    .line 60
    .line 61
    const v0, 0x45ffffff    # 8191.9995f

    .line 62
    .line 63
    .line 64
    goto :goto_6

    .line 65
    :cond_4
    const/high16 v0, -0x70000000

    .line 66
    .line 67
    :goto_6
    const/4 v4, 0x0

    .line 68
    invoke-virtual {v1, v3, v4, v2, v0}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    .line 69
    .line 70
    .line 71
    return-void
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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 44

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    const/4 v9, 0x1

    .line 6
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v7

    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v10

    .line 14
    if-lez v7, :cond_1e

    .line 15
    .line 16
    if-gtz v10, :cond_0

    .line 17
    .line 18
    goto/16 :goto_1b

    .line 19
    .line 20
    :cond_0
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->j0:Landroid/graphics/Bitmap;

    .line 21
    .line 22
    iget-object v3, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->k:Landroid/graphics/Paint;

    .line 23
    .line 24
    const/16 v11, 0xff

    .line 25
    .line 26
    if-eqz v2, :cond_1

    .line 27
    .line 28
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 29
    .line 30
    .line 31
    move-result v2

    .line 32
    if-nez v2, :cond_1

    .line 33
    .line 34
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->l0:F

    .line 35
    .line 36
    const v4, 0x3f7d70a4    # 0.99f

    .line 37
    .line 38
    .line 39
    cmpg-float v2, v2, v4

    .line 40
    .line 41
    if-gez v2, :cond_1

    .line 42
    .line 43
    invoke-virtual {v3, v11}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 44
    .line 45
    .line 46
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->j0:Landroid/graphics/Bitmap;

    .line 47
    .line 48
    iget-object v4, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->v:Landroid/graphics/Matrix;

    .line 49
    .line 50
    invoke-virtual {v1, v2, v4, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 51
    .line 52
    .line 53
    :cond_1
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i0:Landroid/graphics/Bitmap;

    .line 54
    .line 55
    iget-object v6, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->m:Landroid/graphics/Paint;

    .line 56
    .line 57
    const/4 v12, 0x0

    .line 58
    if-eqz v2, :cond_2

    .line 59
    .line 60
    invoke-virtual {v2}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 61
    .line 62
    .line 63
    move-result v2

    .line 64
    if-nez v2, :cond_2

    .line 65
    .line 66
    const/high16 v2, 0x437f0000    # 255.0f

    .line 67
    .line 68
    iget v4, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->l0:F

    .line 69
    .line 70
    mul-float v4, v4, v2

    .line 71
    .line 72
    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    .line 73
    .line 74
    .line 75
    move-result v2

    .line 76
    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 77
    .line 78
    .line 79
    iget-object v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i0:Landroid/graphics/Bitmap;

    .line 80
    .line 81
    iget-object v4, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->u:Landroid/graphics/Matrix;

    .line 82
    .line 83
    invoke-virtual {v1, v2, v4, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/Paint;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {v3, v11}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 87
    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_2
    invoke-virtual {v6, v12}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 91
    .line 92
    .line 93
    const v2, -0xe5e3d4

    .line 94
    .line 95
    .line 96
    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setColor(I)V

    .line 97
    .line 98
    .line 99
    int-to-float v4, v7

    .line 100
    int-to-float v5, v10

    .line 101
    const/4 v2, 0x0

    .line 102
    const/4 v3, 0x0

    .line 103
    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 104
    .line 105
    .line 106
    :goto_0
    int-to-float v10, v10

    .line 107
    const v2, 0x3d343958    # 0.044f

    .line 108
    .line 109
    .line 110
    mul-float v2, v2, v10

    .line 111
    .line 112
    int-to-float v13, v7

    .line 113
    const v3, 0x3d4ccccd    # 0.05f

    .line 114
    .line 115
    .line 116
    mul-float v3, v3, v13

    .line 117
    .line 118
    const/high16 v4, 0x40e00000    # 7.0f

    .line 119
    .line 120
    invoke-static {v4, v3}, Ljava/lang/Math;->max(FF)F

    .line 121
    .line 122
    .line 123
    move-result v3

    .line 124
    iget-object v4, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->p:Landroid/graphics/Paint;

    .line 125
    .line 126
    invoke-virtual {v4, v3}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 127
    .line 128
    .line 129
    const/4 v14, -0x1

    .line 130
    invoke-virtual {v4, v14}, Landroid/graphics/Paint;->setColor(I)V

    .line 131
    .line 132
    .line 133
    sget-object v5, Landroid/graphics/Paint$Align;->LEFT:Landroid/graphics/Paint$Align;

    .line 134
    .line 135
    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setTextAlign(Landroid/graphics/Paint$Align;)V

    .line 136
    .line 137
    .line 138
    const v5, 0x3db851ec    # 0.09f

    .line 139
    .line 140
    .line 141
    mul-float v5, v5, v13

    .line 142
    .line 143
    const v7, 0x3eb33333    # 0.35f

    .line 144
    .line 145
    .line 146
    mul-float v7, v7, v3

    .line 147
    .line 148
    add-float/2addr v7, v2

    .line 149
    iget-object v15, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->H:Ljava/lang/String;

    .line 150
    .line 151
    invoke-virtual {v1, v15, v5, v7, v4}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    .line 152
    .line 153
    .line 154
    const v4, 0x3f68f5c3    # 0.91f

    .line 155
    .line 156
    .line 157
    mul-float v4, v4, v13

    .line 158
    .line 159
    const v5, 0x3f1eb852    # 0.62f

    .line 160
    .line 161
    .line 162
    mul-float v3, v3, v5

    .line 163
    .line 164
    const v5, 0x3ff33333    # 1.9f

    .line 165
    .line 166
    .line 167
    mul-float v5, v5, v3

    .line 168
    .line 169
    const/high16 v15, 0x3f000000    # 0.5f

    .line 170
    .line 171
    mul-float v7, v3, v15

    .line 172
    .line 173
    sub-float/2addr v2, v7

    .line 174
    iget-object v7, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->n:Landroid/graphics/Paint;

    .line 175
    .line 176
    invoke-virtual {v7, v14}, Landroid/graphics/Paint;->setColor(I)V

    .line 177
    .line 178
    .line 179
    const v16, 0x3b9374bc    # 0.0045f

    .line 180
    .line 181
    .line 182
    mul-float v11, v13, v16

    .line 183
    .line 184
    const/16 v16, 0x3

    .line 185
    .line 186
    const v8, 0x3f4ccccd    # 0.8f

    .line 187
    .line 188
    .line 189
    invoke-static {v8, v11}, Ljava/lang/Math;->max(FF)F

    .line 190
    .line 191
    .line 192
    move-result v8

    .line 193
    invoke-virtual {v7, v8}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 194
    .line 195
    .line 196
    iget-object v8, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->B:Landroid/graphics/RectF;

    .line 197
    .line 198
    sub-float v5, v4, v5

    .line 199
    .line 200
    add-float v11, v2, v3

    .line 201
    .line 202
    invoke-virtual {v8, v5, v2, v4, v11}, Landroid/graphics/RectF;->set(FFFF)V

    .line 203
    .line 204
    .line 205
    const/high16 v17, 0x3e800000    # 0.25f

    .line 206
    .line 207
    const/high16 v18, 0x3f000000    # 0.5f

    .line 208
    .line 209
    mul-float v15, v3, v17

    .line 210
    .line 211
    invoke-virtual {v1, v8, v15, v15, v7}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 212
    .line 213
    .line 214
    invoke-virtual {v6, v12}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 215
    .line 216
    .line 217
    invoke-virtual {v6, v14}, Landroid/graphics/Paint;->setColor(I)V

    .line 218
    .line 219
    .line 220
    const v7, 0x3e23d70a    # 0.16f

    .line 221
    .line 222
    .line 223
    mul-float v7, v7, v3

    .line 224
    .line 225
    const/high16 v12, 0x3f800000    # 1.0f

    .line 226
    .line 227
    invoke-static {v12, v7}, Ljava/lang/Math;->max(FF)F

    .line 228
    .line 229
    .line 230
    move-result v7

    .line 231
    add-float v15, v5, v7

    .line 232
    .line 233
    add-float/2addr v2, v7

    .line 234
    sub-float/2addr v4, v7

    .line 235
    sub-float v7, v11, v7

    .line 236
    .line 237
    invoke-virtual {v8, v15, v2, v4, v7}, Landroid/graphics/RectF;->set(FFFF)V

    .line 238
    .line 239
    .line 240
    const v2, 0x3e19999a    # 0.15f

    .line 241
    .line 242
    .line 243
    mul-float v2, v2, v3

    .line 244
    .line 245
    invoke-virtual {v1, v8, v2, v2, v6}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 246
    .line 247
    .line 248
    const v2, 0x3d03126f    # 0.032f

    .line 249
    .line 250
    .line 251
    mul-float v2, v2, v13

    .line 252
    .line 253
    sub-float/2addr v5, v2

    .line 254
    const v2, 0x3c23d70a    # 0.01f

    .line 255
    .line 256
    .line 257
    mul-float v2, v2, v13

    .line 258
    .line 259
    const v4, 0x3f99999a    # 1.2f

    .line 260
    .line 261
    .line 262
    invoke-static {v4, v2}, Ljava/lang/Math;->max(FF)F

    .line 263
    .line 264
    .line 265
    move-result v2

    .line 266
    const v4, 0x3f266666    # 0.65f

    .line 267
    .line 268
    .line 269
    mul-float v4, v4, v2

    .line 270
    .line 271
    const/4 v7, 0x0

    .line 272
    :goto_1
    const/4 v14, 0x4

    .line 273
    if-ge v7, v14, :cond_3

    .line 274
    .line 275
    int-to-float v14, v7

    .line 276
    const v19, 0x3e4ccccd    # 0.2f

    .line 277
    .line 278
    .line 279
    mul-float v14, v14, v19

    .line 280
    .line 281
    const v19, 0x3ec28f5c    # 0.38f

    .line 282
    .line 283
    .line 284
    add-float v14, v14, v19

    .line 285
    .line 286
    mul-float v14, v14, v3

    .line 287
    .line 288
    rsub-int/lit8 v15, v7, 0x3

    .line 289
    .line 290
    int-to-float v15, v15

    .line 291
    add-float v20, v2, v4

    .line 292
    .line 293
    mul-float v20, v20, v15

    .line 294
    .line 295
    sub-float v15, v5, v20

    .line 296
    .line 297
    sub-float/2addr v15, v2

    .line 298
    sub-float v14, v11, v14

    .line 299
    .line 300
    add-float v12, v15, v2

    .line 301
    .line 302
    invoke-virtual {v8, v15, v14, v12, v11}, Landroid/graphics/RectF;->set(FFFF)V

    .line 303
    .line 304
    .line 305
    const v12, 0x3ecccccd    # 0.4f

    .line 306
    .line 307
    .line 308
    mul-float v12, v12, v2

    .line 309
    .line 310
    invoke-virtual {v1, v8, v12, v12, v6}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 311
    .line 312
    .line 313
    add-int/2addr v7, v9

    .line 314
    const/high16 v12, 0x3f800000    # 1.0f

    .line 315
    .line 316
    goto :goto_1

    .line 317
    :cond_3
    const v2, 0x3d7df3b6    # 0.062f

    .line 318
    .line 319
    .line 320
    mul-float v8, v13, v2

    .line 321
    .line 322
    const v2, 0x3ddd2f1b    # 0.108f

    .line 323
    .line 324
    .line 325
    mul-float v11, v10, v2

    .line 326
    .line 327
    const v2, 0x3dd4fdf4    # 0.104f

    .line 328
    .line 329
    .line 330
    mul-float v12, v10, v2

    .line 331
    .line 332
    iget v2, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->d0:I

    .line 333
    .line 334
    if-ne v2, v9, :cond_4

    .line 335
    .line 336
    const/16 v21, 0x0

    .line 337
    .line 338
    goto :goto_2

    .line 339
    :cond_4
    const v2, 0x3cb43958    # 0.022f

    .line 340
    .line 341
    .line 342
    mul-float v2, v2, v10

    .line 343
    .line 344
    move/from16 v21, v2

    .line 345
    .line 346
    :goto_2
    sub-float v2, v10, v12

    .line 347
    .line 348
    sub-float v22, v2, v21

    .line 349
    .line 350
    const v2, 0x3d54fdf4    # 0.052f

    .line 351
    .line 352
    .line 353
    mul-float v2, v2, v10

    .line 354
    .line 355
    sub-float v2, v22, v2

    .line 356
    .line 357
    const/high16 v3, 0x40000000    # 2.0f

    .line 358
    .line 359
    mul-float v3, v3, v8

    .line 360
    .line 361
    sub-float v3, v13, v3

    .line 362
    .line 363
    const/high16 v23, 0x40800000    # 4.0f

    .line 364
    .line 365
    div-float v24, v3, v23

    .line 366
    .line 367
    sub-float/2addr v2, v11

    .line 368
    iget v3, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->c0:I

    .line 369
    .line 370
    int-to-float v3, v3

    .line 371
    div-float/2addr v2, v3

    .line 372
    const/high16 v3, 0x3f800000    # 1.0f

    .line 373
    .line 374
    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    .line 375
    .line 376
    .line 377
    move-result v25

    .line 378
    const v26, 0x3f3851ec    # 0.72f

    .line 379
    .line 380
    .line 381
    mul-float v2, v24, v26

    .line 382
    .line 383
    const v3, 0x3f19999a    # 0.6f

    .line 384
    .line 385
    .line 386
    mul-float v3, v3, v25

    .line 387
    .line 388
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 389
    .line 390
    .line 391
    move-result v2

    .line 392
    iget v3, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->P:I

    .line 393
    .line 394
    int-to-float v3, v3

    .line 395
    const/high16 v4, 0x42c80000    # 100.0f

    .line 396
    .line 397
    div-float/2addr v3, v4

    .line 398
    const v5, 0x3f6147ae    # 0.88f

    .line 399
    .line 400
    .line 401
    mul-float v5, v5, v24

    .line 402
    .line 403
    mul-float v2, v2, v3

    .line 404
    .line 405
    invoke-static {v5, v2}, Ljava/lang/Math;->min(FF)F

    .line 406
    .line 407
    .line 408
    move-result v2

    .line 409
    const/high16 v5, 0x41400000    # 12.0f

    .line 410
    .line 411
    invoke-static {v5, v2}, Ljava/lang/Math;->max(FF)F

    .line 412
    .line 413
    .line 414
    move-result v2

    .line 415
    iget-object v5, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->D:Landroid/graphics/Path;

    .line 416
    .line 417
    const/4 v6, 0x0

    .line 418
    invoke-virtual {v0, v5, v2, v6}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i(Landroid/graphics/Path;FZ)V

    .line 419
    .line 420
    .line 421
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->j(F)V

    .line 422
    .line 423
    .line 424
    invoke-virtual {v0}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->h()V

    .line 425
    .line 426
    .line 427
    const v5, 0x3d27ef9e    # 0.041f

    .line 428
    .line 429
    .line 430
    mul-float v5, v5, v13

    .line 431
    .line 432
    iget v6, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->R:I

    .line 433
    .line 434
    int-to-float v6, v6

    .line 435
    div-float/2addr v6, v4

    .line 436
    mul-float v6, v6, v5

    .line 437
    .line 438
    const/high16 v4, 0x40b00000    # 5.5f

    .line 439
    .line 440
    invoke-static {v4, v6}, Ljava/lang/Math;->max(FF)F

    .line 441
    .line 442
    .line 443
    move-result v4

    .line 444
    iget-object v5, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->o:Landroid/text/TextPaint;

    .line 445
    .line 446
    invoke-virtual {v5, v4}, Landroid/graphics/Paint;->setTextSize(F)V

    .line 447
    .line 448
    .line 449
    iget-object v6, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->h0:LP3/d;

    .line 450
    .line 451
    const v27, 0x3eb851ec    # 0.36f

    .line 452
    .line 453
    .line 454
    if-eqz v6, :cond_b

    .line 455
    .line 456
    iget-object v7, v6, LP3/d;->a:Ljava/util/ArrayList;

    .line 457
    .line 458
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 459
    .line 460
    .line 461
    move-result v28

    .line 462
    if-nez v28, :cond_b

    .line 463
    .line 464
    const/16 v28, 0x0

    .line 465
    .line 466
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 467
    .line 468
    .line 469
    move-result v15

    .line 470
    const/16 v9, 0xc

    .line 471
    .line 472
    invoke-static {v9, v15}, Ljava/lang/Math;->min(II)I

    .line 473
    .line 474
    .line 475
    move-result v9

    .line 476
    const v15, 0x3f70a3d7    # 0.94f

    .line 477
    .line 478
    .line 479
    mul-float v15, v15, v24

    .line 480
    .line 481
    const/4 v14, 0x0

    .line 482
    :goto_3
    if-ge v14, v9, :cond_a

    .line 483
    .line 484
    invoke-virtual {v7, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 485
    .line 486
    .line 487
    move-result-object v29

    .line 488
    move-object/from16 v30, v6

    .line 489
    .line 490
    move-object/from16 v6, v29

    .line 491
    .line 492
    check-cast v6, LP3/c;

    .line 493
    .line 494
    iget v1, v6, LP3/c;->b:I

    .line 495
    .line 496
    if-ltz v1, :cond_9

    .line 497
    .line 498
    move/from16 v29, v2

    .line 499
    .line 500
    const/4 v2, 0x4

    .line 501
    if-ge v1, v2, :cond_8

    .line 502
    .line 503
    iget v2, v6, LP3/c;->c:I

    .line 504
    .line 505
    if-ltz v2, :cond_8

    .line 506
    .line 507
    move/from16 v31, v3

    .line 508
    .line 509
    iget v3, v0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->c0:I

    .line 510
    .line 511
    if-lt v2, v3, :cond_5

    .line 512
    .line 513
    move-object/from16 v1, p1

    .line 514
    .line 515
    move-object/from16 v33, v7

    .line 516
    .line 517
    move/from16 v34, v10

    .line 518
    .line 519
    move/from16 v36, v14

    .line 520
    .line 521
    move/from16 v35, v29

    .line 522
    .line 523
    move/from16 v14, v31

    .line 524
    .line 525
    const/4 v2, 0x1

    .line 526
    move-object v7, v0

    .line 527
    move/from16 v29, v4

    .line 528
    .line 529
    move-object v0, v5

    .line 530
    move/from16 v31, v9

    .line 531
    .line 532
    move-object/from16 v9, v30

    .line 533
    .line 534
    move/from16 v30, v8

    .line 535
    .line 536
    goto/16 :goto_8

    .line 537
    .line 538
    :cond_5
    int-to-float v1, v1

    .line 539
    add-float v1, v1, v18

    .line 540
    .line 541
    mul-float v1, v1, v24

    .line 542
    .line 543
    add-float v32, v1, v8

    .line 544
    .line 545
    int-to-float v1, v2

    .line 546
    add-float v1, v1, v27

    .line 547
    .line 548
    mul-float v1, v1, v25

    .line 549
    .line 550
    add-float/2addr v1, v11

    .line 551
    mul-float v2, v29, v18

    .line 552
    .line 553
    move v3, v2

    .line 554
    sub-float v2, v32, v3

    .line 555
    .line 556
    sub-float v3, v1, v3

    .line 557
    .line 558
    iget v1, v6, LP3/c;->a:I

    .line 559
    .line 560
    const/4 v0, 0x1

    .line 561
    if-ne v1, v0, :cond_6

    .line 562
    .line 563
    move-object v0, v5

    .line 564
    iget-object v5, v6, LP3/c;->f:[Landroid/graphics/Bitmap;

    .line 565
    .line 566
    move-object v1, v6

    .line 567
    const/4 v6, 0x0

    .line 568
    move/from16 v33, v29

    .line 569
    .line 570
    move/from16 v29, v4

    .line 571
    .line 572
    move/from16 v4, v33

    .line 573
    .line 574
    move-object/from16 v33, v7

    .line 575
    .line 576
    move/from16 v34, v10

    .line 577
    .line 578
    move v7, v14

    .line 579
    move/from16 v14, v31

    .line 580
    .line 581
    move-object v10, v1

    .line 582
    move/from16 v31, v9

    .line 583
    .line 584
    move-object/from16 v9, v30

    .line 585
    .line 586
    move-object/from16 v1, p1

    .line 587
    .line 588
    move/from16 v30, v8

    .line 589
    .line 590
    move-object v8, v0

    .line 591
    move-object/from16 v0, p0

    .line 592
    .line 593
    invoke-virtual/range {v0 .. v7}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->f(Landroid/graphics/Canvas;FFF[Landroid/graphics/Bitmap;ZI)V

    .line 594
    .line 595
    .line 596
    move/from16 v36, v7

    .line 597
    .line 598
    move-object/from16 v7, p0

    .line 599
    .line 600
    :goto_4
    move/from16 v35, v4

    .line 601
    .line 602
    goto :goto_5

    .line 603
    :cond_6
    move/from16 v33, v29

    .line 604
    .line 605
    move/from16 v29, v4

    .line 606
    .line 607
    move/from16 v4, v33

    .line 608
    .line 609
    move-object/from16 v33, v7

    .line 610
    .line 611
    move/from16 v34, v10

    .line 612
    .line 613
    move v7, v14

    .line 614
    move/from16 v14, v31

    .line 615
    .line 616
    move-object v10, v6

    .line 617
    move/from16 v31, v9

    .line 618
    .line 619
    move-object/from16 v9, v30

    .line 620
    .line 621
    move/from16 v30, v8

    .line 622
    .line 623
    move-object v8, v5

    .line 624
    iget-object v5, v10, LP3/c;->e:Landroid/graphics/Bitmap;

    .line 625
    .line 626
    const/4 v6, 0x0

    .line 627
    move-object/from16 v0, p0

    .line 628
    .line 629
    move-object/from16 v1, p1

    .line 630
    .line 631
    invoke-virtual/range {v0 .. v7}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->g(Landroid/graphics/Canvas;FFFLandroid/graphics/Bitmap;ZI)V

    .line 632
    .line 633
    .line 634
    move/from16 v36, v7

    .line 635
    .line 636
    move-object v7, v0

    .line 637
    goto :goto_4

    .line 638
    :goto_5
    iget-boolean v0, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->Q:Z

    .line 639
    .line 640
    if-eqz v0, :cond_7

    .line 641
    .line 642
    iget-object v0, v10, LP3/c;->d:Ljava/lang/String;

    .line 643
    .line 644
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 645
    .line 646
    .line 647
    move-result v1

    .line 648
    if-nez v1, :cond_7

    .line 649
    .line 650
    add-float v3, v3, v35

    .line 651
    .line 652
    const v1, 0x3fa3d70a    # 1.28f

    .line 653
    .line 654
    .line 655
    mul-float v4, v29, v1

    .line 656
    .line 657
    add-float v5, v4, v3

    .line 658
    .line 659
    sget-object v1, Landroid/text/TextUtils$TruncateAt;->END:Landroid/text/TextUtils$TruncateAt;

    .line 660
    .line 661
    invoke-static {v0, v8, v15, v1}, Landroid/text/TextUtils;->ellipsize(Ljava/lang/CharSequence;Landroid/text/TextPaint;FLandroid/text/TextUtils$TruncateAt;)Ljava/lang/CharSequence;

    .line 662
    .line 663
    .line 664
    move-result-object v1

    .line 665
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 666
    .line 667
    .line 668
    move-result v3

    .line 669
    const/4 v2, 0x0

    .line 670
    move-object/from16 v0, p1

    .line 671
    .line 672
    move-object v6, v8

    .line 673
    move/from16 v4, v32

    .line 674
    .line 675
    invoke-virtual/range {v0 .. v6}, Landroid/graphics/Canvas;->drawText(Ljava/lang/CharSequence;IIFFLandroid/graphics/Paint;)V

    .line 676
    .line 677
    .line 678
    move-object v1, v0

    .line 679
    move-object v0, v6

    .line 680
    :goto_6
    const/4 v2, 0x1

    .line 681
    goto :goto_8

    .line 682
    :cond_7
    move-object/from16 v1, p1

    .line 683
    .line 684
    move-object v0, v8

    .line 685
    goto :goto_6

    .line 686
    :cond_8
    move-object/from16 v1, p1

    .line 687
    .line 688
    move-object/from16 v33, v7

    .line 689
    .line 690
    move/from16 v31, v9

    .line 691
    .line 692
    move/from16 v34, v10

    .line 693
    .line 694
    move/from16 v36, v14

    .line 695
    .line 696
    move/from16 v35, v29

    .line 697
    .line 698
    move-object/from16 v9, v30

    .line 699
    .line 700
    move-object v7, v0

    .line 701
    move v14, v3

    .line 702
    move/from16 v29, v4

    .line 703
    .line 704
    :goto_7
    move-object v0, v5

    .line 705
    move/from16 v30, v8

    .line 706
    .line 707
    goto :goto_6

    .line 708
    :cond_9
    move-object/from16 v1, p1

    .line 709
    .line 710
    move/from16 v35, v2

    .line 711
    .line 712
    move/from16 v29, v4

    .line 713
    .line 714
    move-object/from16 v33, v7

    .line 715
    .line 716
    move/from16 v31, v9

    .line 717
    .line 718
    move/from16 v34, v10

    .line 719
    .line 720
    move/from16 v36, v14

    .line 721
    .line 722
    move-object/from16 v9, v30

    .line 723
    .line 724
    move-object v7, v0

    .line 725
    move v14, v3

    .line 726
    goto :goto_7

    .line 727
    :goto_8
    add-int/lit8 v3, v36, 0x1

    .line 728
    .line 729
    move v2, v14

    .line 730
    move v14, v3

    .line 731
    move v3, v2

    .line 732
    move-object v5, v0

    .line 733
    move-object v0, v7

    .line 734
    move-object v6, v9

    .line 735
    move/from16 v4, v29

    .line 736
    .line 737
    move/from16 v8, v30

    .line 738
    .line 739
    move/from16 v9, v31

    .line 740
    .line 741
    move-object/from16 v7, v33

    .line 742
    .line 743
    move/from16 v10, v34

    .line 744
    .line 745
    move/from16 v2, v35

    .line 746
    .line 747
    goto/16 :goto_3

    .line 748
    .line 749
    :cond_a
    move-object v7, v0

    .line 750
    move v14, v3

    .line 751
    move-object v9, v6

    .line 752
    move/from16 v34, v10

    .line 753
    .line 754
    const/4 v2, 0x1

    .line 755
    goto :goto_9

    .line 756
    :cond_b
    move-object v7, v0

    .line 757
    move v14, v3

    .line 758
    move-object v9, v6

    .line 759
    move/from16 v34, v10

    .line 760
    .line 761
    const/4 v2, 0x1

    .line 762
    const/16 v28, 0x0

    .line 763
    .line 764
    :goto_9
    const/4 v0, 0x2

    .line 765
    if-eqz v9, :cond_c

    .line 766
    .line 767
    iget v3, v9, LP3/d;->c:I

    .line 768
    .line 769
    const/4 v4, 0x4

    .line 770
    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    .line 771
    .line 772
    .line 773
    move-result v3

    .line 774
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 775
    .line 776
    .line 777
    move-result v3

    .line 778
    goto :goto_a

    .line 779
    :cond_c
    const/4 v3, 0x2

    .line 780
    :goto_a
    iget-boolean v4, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->f0:Z

    .line 781
    .line 782
    add-int/2addr v3, v4

    .line 783
    iget-boolean v5, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->e0:Z

    .line 784
    .line 785
    add-int/2addr v3, v5

    .line 786
    add-int/lit8 v5, v3, -0x1

    .line 787
    .line 788
    invoke-static {v5, v4}, Ljava/lang/Math;->min(II)I

    .line 789
    .line 790
    .line 791
    move-result v2

    .line 792
    const/4 v8, 0x0

    .line 793
    invoke-static {v8, v2}, Ljava/lang/Math;->max(II)I

    .line 794
    .line 795
    .line 796
    move-result v2

    .line 797
    const v4, 0x3c343958    # 0.011f

    .line 798
    .line 799
    .line 800
    mul-float v4, v4, v13

    .line 801
    .line 802
    const v6, 0x3fe66666    # 1.8f

    .line 803
    .line 804
    .line 805
    invoke-static {v6, v4}, Ljava/lang/Math;->max(FF)F

    .line 806
    .line 807
    .line 808
    move-result v4

    .line 809
    const v6, 0x4059999a    # 3.4f

    .line 810
    .line 811
    .line 812
    mul-float v6, v6, v4

    .line 813
    .line 814
    int-to-float v5, v5

    .line 815
    const/high16 v10, 0x3f000000    # 0.5f

    .line 816
    .line 817
    invoke-static {v5, v6, v13, v10}, Lk0/a;->j(FFFF)F

    .line 818
    .line 819
    .line 820
    move-result v5

    .line 821
    iget v10, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->d0:I

    .line 822
    .line 823
    if-ne v10, v0, :cond_d

    .line 824
    .line 825
    const v10, 0x3d3851ec    # 0.045f

    .line 826
    .line 827
    .line 828
    mul-float v10, v10, v34

    .line 829
    .line 830
    sub-float v10, v34, v10

    .line 831
    .line 832
    goto :goto_b

    .line 833
    :cond_d
    const v10, 0x3cc49ba6    # 0.024f

    .line 834
    .line 835
    .line 836
    mul-float v10, v10, v34

    .line 837
    .line 838
    sub-float v10, v22, v10

    .line 839
    .line 840
    :goto_b
    const/4 v11, 0x0

    .line 841
    :goto_c
    if-ge v11, v3, :cond_f

    .line 842
    .line 843
    iget-object v15, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->q:Landroid/graphics/Paint;

    .line 844
    .line 845
    if-ne v11, v2, :cond_e

    .line 846
    .line 847
    const/4 v8, -0x1

    .line 848
    goto :goto_d

    .line 849
    :cond_e
    const v19, 0x7affffff

    .line 850
    .line 851
    .line 852
    const v8, 0x7affffff

    .line 853
    .line 854
    .line 855
    :goto_d
    invoke-virtual {v15, v8}, Landroid/graphics/Paint;->setColor(I)V

    .line 856
    .line 857
    .line 858
    int-to-float v8, v11

    .line 859
    mul-float v8, v8, v6

    .line 860
    .line 861
    add-float/2addr v8, v5

    .line 862
    invoke-virtual {v1, v8, v10, v4, v15}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    .line 863
    .line 864
    .line 865
    const/4 v8, 0x1

    .line 866
    add-int/2addr v11, v8

    .line 867
    const/4 v8, 0x0

    .line 868
    goto :goto_c

    .line 869
    :cond_f
    const/4 v8, 0x1

    .line 870
    iget v2, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->d0:I

    .line 871
    .line 872
    if-eq v2, v0, :cond_1e

    .line 873
    .line 874
    iget-boolean v0, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->g0:Z

    .line 875
    .line 876
    if-nez v0, :cond_1e

    .line 877
    .line 878
    if-ne v2, v8, :cond_10

    .line 879
    .line 880
    const/4 v6, 0x1

    .line 881
    goto :goto_e

    .line 882
    :cond_10
    const/4 v6, 0x0

    .line 883
    :goto_e
    if-eqz v6, :cond_11

    .line 884
    .line 885
    const/4 v2, 0x0

    .line 886
    goto :goto_f

    .line 887
    :cond_11
    const v0, 0x3d2c0831    # 0.042f

    .line 888
    .line 889
    .line 890
    mul-float v0, v0, v13

    .line 891
    .line 892
    move v2, v0

    .line 893
    :goto_f
    sub-float v3, v13, v2

    .line 894
    .line 895
    sub-float v4, v34, v21

    .line 896
    .line 897
    sub-float v0, v4, v12

    .line 898
    .line 899
    iget-object v8, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->C:Landroid/graphics/RectF;

    .line 900
    .line 901
    invoke-virtual {v8, v2, v0, v3, v4}, Landroid/graphics/RectF;->set(FFFF)V

    .line 902
    .line 903
    .line 904
    move/from16 v39, v4

    .line 905
    .line 906
    invoke-virtual {v8}, Landroid/graphics/RectF;->width()F

    .line 907
    .line 908
    .line 909
    move-result v4

    .line 910
    iget v10, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->I:F

    .line 911
    .line 912
    if-eqz v6, :cond_12

    .line 913
    .line 914
    const/4 v5, 0x0

    .line 915
    goto :goto_10

    .line 916
    :cond_12
    mul-float v5, v12, v27

    .line 917
    .line 918
    const/high16 v6, 0x41b00000    # 22.0f

    .line 919
    .line 920
    mul-float v6, v6, v10

    .line 921
    .line 922
    invoke-static {v5, v6}, Ljava/lang/Math;->min(FF)F

    .line 923
    .line 924
    .line 925
    move-result v5

    .line 926
    :goto_10
    iget v6, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->s0:F

    .line 927
    .line 928
    sub-float/2addr v6, v4

    .line 929
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 930
    .line 931
    .line 932
    move-result v6

    .line 933
    iget-object v11, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->F:Landroid/graphics/Path;

    .line 934
    .line 935
    const v13, 0x3f0ccccd    # 0.55f

    .line 936
    .line 937
    .line 938
    cmpl-float v6, v6, v17

    .line 939
    .line 940
    if-gtz v6, :cond_14

    .line 941
    .line 942
    iget v6, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->t0:F

    .line 943
    .line 944
    sub-float/2addr v6, v12

    .line 945
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 946
    .line 947
    .line 948
    move-result v6

    .line 949
    cmpl-float v6, v6, v17

    .line 950
    .line 951
    if-gtz v6, :cond_14

    .line 952
    .line 953
    iget v6, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->u0:F

    .line 954
    .line 955
    sub-float/2addr v6, v5

    .line 956
    invoke-static {v6}, Ljava/lang/Math;->abs(F)F

    .line 957
    .line 958
    .line 959
    move-result v6

    .line 960
    cmpl-float v6, v6, v17

    .line 961
    .line 962
    if-lez v6, :cond_13

    .line 963
    .line 964
    goto :goto_11

    .line 965
    :cond_13
    move/from16 v37, v0

    .line 966
    .line 967
    move/from16 v36, v2

    .line 968
    .line 969
    move v6, v3

    .line 970
    goto :goto_14

    .line 971
    :cond_14
    :goto_11
    iput v4, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->s0:F

    .line 972
    .line 973
    iput v12, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->t0:F

    .line 974
    .line 975
    iput v5, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->u0:F

    .line 976
    .line 977
    cmpl-float v6, v5, v28

    .line 978
    .line 979
    if-lez v6, :cond_15

    .line 980
    .line 981
    move/from16 v41, v5

    .line 982
    .line 983
    move/from16 v37, v0

    .line 984
    .line 985
    move/from16 v36, v2

    .line 986
    .line 987
    move/from16 v38, v3

    .line 988
    .line 989
    move/from16 v40, v5

    .line 990
    .line 991
    move-object/from16 v35, v11

    .line 992
    .line 993
    invoke-static/range {v35 .. v41}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 994
    .line 995
    .line 996
    :goto_12
    move/from16 v6, v38

    .line 997
    .line 998
    goto :goto_13

    .line 999
    :cond_15
    move/from16 v37, v0

    .line 1000
    .line 1001
    move/from16 v36, v2

    .line 1002
    .line 1003
    move/from16 v38, v3

    .line 1004
    .line 1005
    move-object/from16 v35, v11

    .line 1006
    .line 1007
    invoke-virtual/range {v35 .. v35}, Landroid/graphics/Path;->reset()V

    .line 1008
    .line 1009
    .line 1010
    sget-object v40, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    .line 1011
    .line 1012
    invoke-virtual/range {v35 .. v40}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    .line 1013
    .line 1014
    .line 1015
    goto :goto_12

    .line 1016
    :goto_13
    new-instance v35, Landroid/graphics/LinearGradient;

    .line 1017
    .line 1018
    const v0, 0x46ffffff

    .line 1019
    .line 1020
    .line 1021
    const v2, 0xaffffff

    .line 1022
    .line 1023
    .line 1024
    const v3, 0x1effffff

    .line 1025
    .line 1026
    .line 1027
    filled-new-array {v0, v2, v3}, [I

    .line 1028
    .line 1029
    .line 1030
    move-result-object v40

    .line 1031
    const/4 v0, 0x3

    .line 1032
    new-array v2, v0, [F

    .line 1033
    .line 1034
    fill-array-data v2, :array_0

    .line 1035
    .line 1036
    .line 1037
    sget-object v42, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 1038
    .line 1039
    move/from16 v38, v36

    .line 1040
    .line 1041
    move-object/from16 v41, v2

    .line 1042
    .line 1043
    invoke-direct/range {v35 .. v42}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 1044
    .line 1045
    .line 1046
    move-object/from16 v0, v35

    .line 1047
    .line 1048
    iput-object v0, v7, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->y0:Landroid/graphics/LinearGradient;

    .line 1049
    .line 1050
    :goto_14
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 1051
    .line 1052
    .line 1053
    move-result v15

    .line 1054
    invoke-virtual {v1, v11}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 1055
    .line 1056
    .line 1057
    move-object v0, v7

    .line 1058
    move v5, v12

    .line 1059
    move/from16 v2, v36

    .line 1060
    .line 1061
    move/from16 v3, v37

    .line 1062
    .line 1063
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->c(Landroid/graphics/Canvas;FFFF)V

    .line 1064
    .line 1065
    .line 1066
    move-object v12, v0

    .line 1067
    move v7, v5

    .line 1068
    iget v0, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 1069
    .line 1070
    if-nez v0, :cond_16

    .line 1071
    .line 1072
    iget-object v0, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->y0:Landroid/graphics/LinearGradient;

    .line 1073
    .line 1074
    if-eqz v0, :cond_16

    .line 1075
    .line 1076
    iget-object v5, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->t:Landroid/graphics/Paint;

    .line 1077
    .line 1078
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 1079
    .line 1080
    .line 1081
    iget v0, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->a0:I

    .line 1082
    .line 1083
    int-to-float v0, v0

    .line 1084
    const v1, 0x3faccccd    # 1.35f

    .line 1085
    .line 1086
    .line 1087
    mul-float v0, v0, v1

    .line 1088
    .line 1089
    const/high16 v1, 0x42f00000    # 120.0f

    .line 1090
    .line 1091
    add-float/2addr v0, v1

    .line 1092
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 1093
    .line 1094
    .line 1095
    move-result v0

    .line 1096
    const/16 v1, 0xff

    .line 1097
    .line 1098
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 1099
    .line 1100
    .line 1101
    move-result v0

    .line 1102
    invoke-virtual {v5, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 1103
    .line 1104
    .line 1105
    move-object/from16 v0, p1

    .line 1106
    .line 1107
    move v3, v6

    .line 1108
    move/from16 v1, v36

    .line 1109
    .line 1110
    move/from16 v2, v37

    .line 1111
    .line 1112
    move v6, v4

    .line 1113
    move/from16 v4, v39

    .line 1114
    .line 1115
    invoke-virtual/range {v0 .. v5}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    .line 1116
    .line 1117
    .line 1118
    move/from16 v43, v1

    .line 1119
    .line 1120
    move-object v1, v0

    .line 1121
    move/from16 v0, v43

    .line 1122
    .line 1123
    goto :goto_15

    .line 1124
    :cond_16
    move-object/from16 v1, p1

    .line 1125
    .line 1126
    move v6, v4

    .line 1127
    move/from16 v0, v36

    .line 1128
    .line 1129
    move/from16 v2, v37

    .line 1130
    .line 1131
    :goto_15
    iget v3, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->N:I

    .line 1132
    .line 1133
    sget v4, Lw3/G;->a:I

    .line 1134
    .line 1135
    const/4 v4, 0x1

    .line 1136
    if-eq v3, v4, :cond_18

    .line 1137
    .line 1138
    const/4 v4, 0x3

    .line 1139
    if-ne v3, v4, :cond_17

    .line 1140
    .line 1141
    goto :goto_16

    .line 1142
    :cond_17
    move v10, v0

    .line 1143
    move v13, v7

    .line 1144
    move-object/from16 v16, v8

    .line 1145
    .line 1146
    move/from16 v31, v14

    .line 1147
    .line 1148
    move v8, v2

    .line 1149
    move v14, v6

    .line 1150
    goto :goto_17

    .line 1151
    :cond_18
    :goto_16
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    .line 1152
    .line 1153
    .line 1154
    invoke-virtual {v1, v0, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 1155
    .line 1156
    .line 1157
    move/from16 v37, v2

    .line 1158
    .line 1159
    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    .line 1160
    .line 1161
    .line 1162
    move-result v2

    .line 1163
    invoke-static {v7}, Ljava/lang/Math;->round(F)I

    .line 1164
    .line 1165
    .line 1166
    move-result v3

    .line 1167
    mul-float v4, v10, v13

    .line 1168
    .line 1169
    move v5, v6

    .line 1170
    iget v6, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->N:I

    .line 1171
    .line 1172
    move v10, v5

    .line 1173
    const/16 v5, 0x3df

    .line 1174
    .line 1175
    move v13, v7

    .line 1176
    const/high16 v7, 0x3f800000    # 1.0f

    .line 1177
    .line 1178
    const/4 v1, 0x0

    .line 1179
    move-object/from16 v16, v8

    .line 1180
    .line 1181
    move/from16 v31, v14

    .line 1182
    .line 1183
    move/from16 v8, v37

    .line 1184
    .line 1185
    move v14, v10

    .line 1186
    move v10, v0

    .line 1187
    move-object/from16 v0, p1

    .line 1188
    .line 1189
    invoke-static/range {v0 .. v7}, Lw3/G;->f(Landroid/graphics/Canvas;Landroid/graphics/Path;IIFIIF)V

    .line 1190
    .line 1191
    .line 1192
    move-object v1, v0

    .line 1193
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    .line 1194
    .line 1195
    .line 1196
    :goto_17
    invoke-virtual {v1, v15}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 1197
    .line 1198
    .line 1199
    iget-object v0, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->x0:Landroid/graphics/LinearGradient;

    .line 1200
    .line 1201
    if-eqz v0, :cond_1b

    .line 1202
    .line 1203
    iget-object v0, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->y:Landroid/graphics/Matrix;

    .line 1204
    .line 1205
    const/high16 v3, 0x3f800000    # 1.0f

    .line 1206
    .line 1207
    invoke-static {v3, v14}, Ljava/lang/Math;->max(FF)F

    .line 1208
    .line 1209
    .line 1210
    move-result v2

    .line 1211
    invoke-static {v3, v13}, Ljava/lang/Math;->max(FF)F

    .line 1212
    .line 1213
    .line 1214
    move-result v3

    .line 1215
    invoke-virtual {v0, v2, v3}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 1216
    .line 1217
    .line 1218
    invoke-virtual {v0, v10, v8}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 1219
    .line 1220
    .line 1221
    iget-object v2, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->x0:Landroid/graphics/LinearGradient;

    .line 1222
    .line 1223
    invoke-virtual {v2, v0}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 1224
    .line 1225
    .line 1226
    iget v0, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->K:I

    .line 1227
    .line 1228
    if-nez v0, :cond_19

    .line 1229
    .line 1230
    const/16 v0, 0xe6

    .line 1231
    .line 1232
    goto :goto_18

    .line 1233
    :cond_19
    const/4 v2, 0x1

    .line 1234
    if-ne v0, v2, :cond_1a

    .line 1235
    .line 1236
    const/16 v0, 0x82

    .line 1237
    .line 1238
    goto :goto_18

    .line 1239
    :cond_1a
    const/16 v0, 0x55

    .line 1240
    .line 1241
    :goto_18
    iget-object v2, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->s:Landroid/graphics/Paint;

    .line 1242
    .line 1243
    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setAlpha(I)V

    .line 1244
    .line 1245
    .line 1246
    invoke-virtual {v1, v11, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 1247
    .line 1248
    .line 1249
    :cond_1b
    if-eqz v9, :cond_1e

    .line 1250
    .line 1251
    iget-object v8, v9, LP3/d;->b:Ljava/util/ArrayList;

    .line 1252
    .line 1253
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 1254
    .line 1255
    .line 1256
    move-result v0

    .line 1257
    if-eqz v0, :cond_1c

    .line 1258
    .line 1259
    goto/16 :goto_1b

    .line 1260
    .line 1261
    :cond_1c
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 1262
    .line 1263
    .line 1264
    move-result v0

    .line 1265
    const/4 v2, 0x4

    .line 1266
    invoke-static {v2, v0}, Ljava/lang/Math;->min(II)I

    .line 1267
    .line 1268
    .line 1269
    move-result v9

    .line 1270
    mul-float v0, v13, v26

    .line 1271
    .line 1272
    div-float v4, v14, v23

    .line 1273
    .line 1274
    const v2, 0x3f333333    # 0.7f

    .line 1275
    .line 1276
    .line 1277
    mul-float v4, v4, v2

    .line 1278
    .line 1279
    invoke-static {v0, v4}, Ljava/lang/Math;->min(FF)F

    .line 1280
    .line 1281
    .line 1282
    move-result v0

    .line 1283
    const v2, 0x3f87ae14    # 1.06f

    .line 1284
    .line 1285
    .line 1286
    move/from16 v3, v31

    .line 1287
    .line 1288
    invoke-static {v2, v3}, Ljava/lang/Math;->min(FF)F

    .line 1289
    .line 1290
    .line 1291
    move-result v2

    .line 1292
    mul-float v4, v2, v0

    .line 1293
    .line 1294
    iget-object v0, v12, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->E:Landroid/graphics/Path;

    .line 1295
    .line 1296
    const/4 v2, 0x1

    .line 1297
    invoke-virtual {v12, v0, v4, v2}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i(Landroid/graphics/Path;FZ)V

    .line 1298
    .line 1299
    .line 1300
    invoke-virtual {v12, v4}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->j(F)V

    .line 1301
    .line 1302
    .line 1303
    const v0, 0x3e75c28f    # 0.24f

    .line 1304
    .line 1305
    .line 1306
    mul-float v0, v0, v13

    .line 1307
    .line 1308
    sub-float v0, v14, v0

    .line 1309
    .line 1310
    int-to-float v2, v9

    .line 1311
    div-float v11, v0, v2

    .line 1312
    .line 1313
    const v0, 0x3df5c28f    # 0.12f

    .line 1314
    .line 1315
    .line 1316
    mul-float v0, v0, v13

    .line 1317
    .line 1318
    add-float/2addr v10, v0

    .line 1319
    invoke-virtual/range {v16 .. v16}, Landroid/graphics/RectF;->centerY()F

    .line 1320
    .line 1321
    .line 1322
    move-result v13

    .line 1323
    const/4 v15, 0x0

    .line 1324
    :goto_19
    if-ge v15, v9, :cond_1e

    .line 1325
    .line 1326
    int-to-float v0, v15

    .line 1327
    const/high16 v18, 0x3f000000    # 0.5f

    .line 1328
    .line 1329
    add-float v0, v0, v18

    .line 1330
    .line 1331
    mul-float v0, v0, v11

    .line 1332
    .line 1333
    add-float/2addr v0, v10

    .line 1334
    mul-float v2, v4, v18

    .line 1335
    .line 1336
    sub-float/2addr v0, v2

    .line 1337
    sub-float v3, v13, v2

    .line 1338
    .line 1339
    invoke-virtual {v8, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1340
    .line 1341
    .line 1342
    move-result-object v2

    .line 1343
    check-cast v2, LP3/c;

    .line 1344
    .line 1345
    iget v5, v2, LP3/c;->a:I

    .line 1346
    .line 1347
    const/4 v14, 0x1

    .line 1348
    if-ne v5, v14, :cond_1d

    .line 1349
    .line 1350
    add-int/lit8 v7, v15, 0x64

    .line 1351
    .line 1352
    iget-object v5, v2, LP3/c;->f:[Landroid/graphics/Bitmap;

    .line 1353
    .line 1354
    const/4 v6, 0x1

    .line 1355
    move v2, v0

    .line 1356
    move-object v0, v12

    .line 1357
    invoke-virtual/range {v0 .. v7}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->f(Landroid/graphics/Canvas;FFF[Landroid/graphics/Bitmap;ZI)V

    .line 1358
    .line 1359
    .line 1360
    goto :goto_1a

    .line 1361
    :cond_1d
    add-int/lit8 v7, v15, 0x64

    .line 1362
    .line 1363
    iget-object v5, v2, LP3/c;->e:Landroid/graphics/Bitmap;

    .line 1364
    .line 1365
    const/4 v6, 0x1

    .line 1366
    move-object/from16 v1, p1

    .line 1367
    .line 1368
    move v2, v0

    .line 1369
    move-object/from16 v0, p0

    .line 1370
    .line 1371
    invoke-virtual/range {v0 .. v7}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->g(Landroid/graphics/Canvas;FFFLandroid/graphics/Bitmap;ZI)V

    .line 1372
    .line 1373
    .line 1374
    :goto_1a
    add-int/2addr v15, v14

    .line 1375
    move-object/from16 v12, p0

    .line 1376
    .line 1377
    move-object/from16 v1, p1

    .line 1378
    .line 1379
    goto :goto_19

    .line 1380
    :cond_1e
    :goto_1b
    return-void

    .line 1381
    :array_0
    .array-data 4
        0x0
        0x3f0ccccd    # 0.55f
        0x3f800000    # 1.0f
    .end array-data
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

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    int-to-float p3, p1

    .line 5
    iput p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->B0:F

    .line 6
    .line 7
    int-to-float p3, p2

    .line 8
    iput p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->C0:F

    .line 9
    .line 10
    if-lez p1, :cond_1

    .line 11
    .line 12
    if-gtz p2, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget-object p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->i0:Landroid/graphics/Bitmap;

    .line 16
    .line 17
    iget-object p4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->u:Landroid/graphics/Matrix;

    .line 18
    .line 19
    invoke-static {p3, p1, p2, p4}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->b(Landroid/graphics/Bitmap;IILandroid/graphics/Matrix;)V

    .line 20
    .line 21
    .line 22
    iget-object p3, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->j0:Landroid/graphics/Bitmap;

    .line 23
    .line 24
    iget-object p4, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->v:Landroid/graphics/Matrix;

    .line 25
    .line 26
    invoke-static {p3, p1, p2, p4}, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->b(Landroid/graphics/Bitmap;IILandroid/graphics/Matrix;)V

    .line 27
    .line 28
    .line 29
    :cond_1
    :goto_0
    const/high16 p1, -0x40800000    # -1.0f

    .line 30
    .line 31
    iput p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->n0:F

    .line 32
    .line 33
    iput p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->p0:F

    .line 34
    .line 35
    iput p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->s0:F

    .line 36
    .line 37
    const/high16 p1, 0x7fc00000    # Float.NaN

    .line 38
    .line 39
    iput p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->v0:F

    .line 40
    .line 41
    return-void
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

.method public setExternalDockGlassEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->g0:Z

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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

.method public setHomeScreenSnapshot(LP3/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/themestudio/ui/RealTimePreviewCanvasView;->h0:LP3/d;

    .line 2
    .line 3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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
