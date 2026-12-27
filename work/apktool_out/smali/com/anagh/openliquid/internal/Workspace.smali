.class public Lcom/anagh/openliquid/internal/Workspace;
.super Lcom/anagh/openliquid/internal/O2;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/q0;
.implements Lcom/anagh/openliquid/internal/m0;
.implements Lcom/anagh/openliquid/internal/l0;
.implements Landroid/view/View$OnTouchListener;
.implements Lcom/anagh/openliquid/internal/c0;
.implements Landroid/view/ViewGroup$OnHierarchyChangeListener;
.implements Lcom/anagh/openliquid/internal/d1;
.implements Lcom/anagh/openliquid/internal/b3;
.implements Lg3/c;
.implements Lcom/anagh/openliquid/internal/X2;


# static fields
.field public static X1:Landroid/graphics/Rect;

.field public static Y1:Landroid/graphics/Rect;


# instance fields
.field public A0:Landroid/os/IBinder;

.field public A1:Lcom/anagh/openliquid/internal/FolderIcon;

.field public final B0:I

.field public B1:Z

.field public C0:I

.field public C1:Z

.field public D0:Lcom/anagh/openliquid/internal/V2;

.field public final D1:F

.field public E0:I

.field public final E1:Landroid/graphics/Canvas;

.field public F0:I

.field public F1:F

.field public G0:I

.field public G1:F

.field public final H0:Lw3/Q;

.field public H1:I

.field public final I0:Ljava/util/ArrayList;

.field public I1:I

.field public J0:Lcom/anagh/openliquid/internal/D1;

.field public J1:I

.field public K0:Z

.field public K1:Landroid/util/SparseArray;

.field public L0:Z

.field public final L1:Ljava/util/ArrayList;

.field public M0:Lcom/anagh/openliquid/internal/J;

.field public M1:Lcom/anagh/openliquid/internal/E0;

.field public final N0:Lcom/anagh/openliquid/internal/b0;

.field public N1:Z

.field public O0:[I

.field public O1:Z

.field public P0:I

.field public P1:F

.field public Q0:I

.field public final Q1:Lcom/anagh/openliquid/internal/v3;

.field public R0:Lcom/anagh/openliquid/internal/N1;

.field public R1:Lg3/e;

.field public S0:Lcom/anagh/openliquid/internal/N1;

.field public final S1:Lcom/anagh/openliquid/internal/n3;

.field public T0:Z

.field public final T1:Landroid/view/animation/DecelerateInterpolator;

.field public U0:Z

.field public U1:Z

.field public V0:F

.field public V1:J

.field public W0:Ljava/lang/String;

.field public W1:I

.field public X0:Ljava/lang/String;

.field public Y0:Lcom/anagh/openliquid/internal/CellLayout;

.field public Z0:Lcom/anagh/openliquid/internal/CellLayout;

.field public a1:Lcom/anagh/openliquid/internal/CellLayout;

.field public final b1:Lcom/anagh/openliquid/internal/Launcher;

.field public final c1:Lcom/anagh/openliquid/internal/X0;

.field public d1:Lcom/anagh/openliquid/internal/d0;

.field public final e1:[I

.field public final f1:[I

.field public g1:[F

.field public final h1:[F

.field public final i1:Landroid/graphics/Matrix;

.field public final j1:Landroid/graphics/Matrix;

.field public k1:Lg2/e;

.field public final l1:F

.field public final m1:F

.field public n1:Lcom/anagh/openliquid/internal/t3;

.field public o1:Z

.field public p1:Z

.field public q1:Z

.field public r1:Z

.field public final s1:[I

.field public final t1:[I

.field public final u1:Z

.field public final v1:Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;

.field public w1:LF1/c;

.field public final x1:Lcom/anagh/openliquid/internal/a;

.field public final y0:Landroid/animation/LayoutTransition;

.field public final y1:Lcom/anagh/openliquid/internal/a;

.field public final z0:Landroid/app/WallpaperManager;

.field public z1:Lcom/anagh/openliquid/internal/M0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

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
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 8

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/anagh/openliquid/internal/O2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    .line 2
    .line 3
    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->E0:I

    .line 6
    .line 7
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->F0:I

    .line 8
    .line 9
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->G0:I

    .line 10
    .line 11
    new-instance v1, Lw3/Q;

    .line 12
    .line 13
    invoke-direct {v1}, Landroid/util/LongSparseArray;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 17
    .line 18
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    .line 20
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->K0:Z

    .line 27
    .line 28
    const/4 v2, 0x1

    .line 29
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/Workspace;->L0:Z

    .line 30
    .line 31
    const/4 v3, 0x2

    .line 32
    new-array v4, v3, [I

    .line 33
    .line 34
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 35
    .line 36
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->P0:I

    .line 37
    .line 38
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->Q0:I

    .line 39
    .line 40
    const/high16 v4, -0x40800000    # -1.0f

    .line 41
    .line 42
    iput v4, p0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 43
    .line 44
    const-string v4, "Widgets page"

    .line 45
    .line 46
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->W0:Ljava/lang/String;

    .line 47
    .line 48
    const-string v4, "Apps Library page"

    .line 49
    .line 50
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->X0:Ljava/lang/String;

    .line 51
    .line 52
    const/4 v4, 0x0

    .line 53
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 54
    .line 55
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->Z0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 56
    .line 57
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->a1:Lcom/anagh/openliquid/internal/CellLayout;

    .line 58
    .line 59
    new-array v5, v3, [I

    .line 60
    .line 61
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->e1:[I

    .line 62
    .line 63
    new-array v5, v3, [I

    .line 64
    .line 65
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->f1:[I

    .line 66
    .line 67
    new-array v5, v3, [F

    .line 68
    .line 69
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 70
    .line 71
    new-array v5, v3, [F

    .line 72
    .line 73
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->h1:[F

    .line 74
    .line 75
    new-instance v5, Landroid/graphics/Matrix;

    .line 76
    .line 77
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 78
    .line 79
    .line 80
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->i1:Landroid/graphics/Matrix;

    .line 81
    .line 82
    new-instance v5, Landroid/graphics/Matrix;

    .line 83
    .line 84
    invoke-direct {v5}, Landroid/graphics/Matrix;-><init>()V

    .line 85
    .line 86
    .line 87
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->j1:Landroid/graphics/Matrix;

    .line 88
    .line 89
    sget-object v5, Lcom/anagh/openliquid/internal/t3;->l:Lcom/anagh/openliquid/internal/t3;

    .line 90
    .line 91
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 92
    .line 93
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->o1:Z

    .line 94
    .line 95
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/Workspace;->p1:Z

    .line 96
    .line 97
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->q1:Z

    .line 98
    .line 99
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->r1:Z

    .line 100
    .line 101
    new-array v5, v3, [I

    .line 102
    .line 103
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->s1:[I

    .line 104
    .line 105
    new-array v5, v3, [I

    .line 106
    .line 107
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->t1:[I

    .line 108
    .line 109
    new-instance v5, Landroid/graphics/Point;

    .line 110
    .line 111
    invoke-direct {v5}, Landroid/graphics/Point;-><init>()V

    .line 112
    .line 113
    .line 114
    new-instance v6, Lcom/anagh/openliquid/internal/a;

    .line 115
    .line 116
    invoke-direct {v6}, Lcom/anagh/openliquid/internal/a;-><init>()V

    .line 117
    .line 118
    .line 119
    iput-object v6, p0, Lcom/anagh/openliquid/internal/Workspace;->x1:Lcom/anagh/openliquid/internal/a;

    .line 120
    .line 121
    new-instance v6, Lcom/anagh/openliquid/internal/a;

    .line 122
    .line 123
    invoke-direct {v6}, Lcom/anagh/openliquid/internal/a;-><init>()V

    .line 124
    .line 125
    .line 126
    iput-object v6, p0, Lcom/anagh/openliquid/internal/Workspace;->y1:Lcom/anagh/openliquid/internal/a;

    .line 127
    .line 128
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->z1:Lcom/anagh/openliquid/internal/M0;

    .line 129
    .line 130
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->A1:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 131
    .line 132
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->B1:Z

    .line 133
    .line 134
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->C1:Z

    .line 135
    .line 136
    new-instance v4, Landroid/graphics/Canvas;

    .line 137
    .line 138
    invoke-direct {v4}, Landroid/graphics/Canvas;-><init>()V

    .line 139
    .line 140
    .line 141
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->E1:Landroid/graphics/Canvas;

    .line 142
    .line 143
    iput v1, p0, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 144
    .line 145
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->I1:I

    .line 146
    .line 147
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->J1:I

    .line 148
    .line 149
    new-instance v0, Ljava/util/ArrayList;

    .line 150
    .line 151
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 152
    .line 153
    .line 154
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->L1:Ljava/util/ArrayList;

    .line 155
    .line 156
    new-instance v0, Lcom/anagh/openliquid/internal/n3;

    .line 157
    .line 158
    const/4 v4, 0x0

    .line 159
    invoke-direct {v0, p0, v4}, Lcom/anagh/openliquid/internal/n3;-><init>(Lcom/anagh/openliquid/internal/Workspace;I)V

    .line 160
    .line 161
    .line 162
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->S1:Lcom/anagh/openliquid/internal/n3;

    .line 163
    .line 164
    new-instance v0, Landroid/view/animation/DecelerateInterpolator;

    .line 165
    .line 166
    const/high16 v4, 0x40400000    # 3.0f

    .line 167
    .line 168
    invoke-direct {v0, v4}, Landroid/view/animation/DecelerateInterpolator;-><init>(F)V

    .line 169
    .line 170
    .line 171
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->T1:Landroid/view/animation/DecelerateInterpolator;

    .line 172
    .line 173
    const-wide/16 v6, 0x0

    .line 174
    .line 175
    iput-wide v6, p0, Lcom/anagh/openliquid/internal/Workspace;->V1:J

    .line 176
    .line 177
    iput v1, p0, Lcom/anagh/openliquid/internal/Workspace;->W1:I

    .line 178
    .line 179
    move-object v0, p1

    .line 180
    check-cast v0, Lcom/anagh/openliquid/internal/Launcher;

    .line 181
    .line 182
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 183
    .line 184
    new-instance v4, Lcom/anagh/openliquid/internal/v3;

    .line 185
    .line 186
    invoke-direct {v4, v0, p0}, Lcom/anagh/openliquid/internal/v3;-><init>(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/Workspace;)V

    .line 187
    .line 188
    .line 189
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->Q1:Lcom/anagh/openliquid/internal/v3;

    .line 190
    .line 191
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 192
    .line 193
    .line 194
    move-result-object v4

    .line 195
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 196
    .line 197
    .line 198
    move-result-object v6

    .line 199
    iput-object v6, p0, Lcom/anagh/openliquid/internal/Workspace;->N0:Lcom/anagh/openliquid/internal/b0;

    .line 200
    .line 201
    iget-boolean v7, v6, Lcom/anagh/openliquid/internal/b0;->e:Z

    .line 202
    .line 203
    iput-boolean v7, p0, Lcom/anagh/openliquid/internal/Workspace;->u1:Z

    .line 204
    .line 205
    invoke-static {p1}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 206
    .line 207
    .line 208
    move-result-object v7

    .line 209
    iput-object v7, p0, Lcom/anagh/openliquid/internal/Workspace;->z0:Landroid/app/WallpaperManager;

    .line 210
    .line 211
    sget-object v7, Lcom/anagh/openliquid/g;->I:[I

    .line 212
    .line 213
    invoke-virtual {p1, p2, v7, v1, v1}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 214
    .line 215
    .line 216
    move-result-object p1

    .line 217
    const p2, 0x7f0b0019

    .line 218
    .line 219
    .line 220
    invoke-virtual {v4, p2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 221
    .line 222
    .line 223
    move-result p2

    .line 224
    int-to-float p2, p2

    .line 225
    const/high16 v7, 0x42c80000    # 100.0f

    .line 226
    .line 227
    div-float/2addr p2, v7

    .line 228
    iput p2, p0, Lcom/anagh/openliquid/internal/Workspace;->l1:F

    .line 229
    .line 230
    const p2, 0x7f0b0017

    .line 231
    .line 232
    .line 233
    invoke-virtual {v4, p2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 234
    .line 235
    .line 236
    move-result p2

    .line 237
    int-to-float p2, p2

    .line 238
    div-float/2addr p2, v7

    .line 239
    iput p2, p0, Lcom/anagh/openliquid/internal/Workspace;->m1:F

    .line 240
    .line 241
    invoke-virtual {p1, v3, v2}, Landroid/content/res/TypedArray;->getInt(II)I

    .line 242
    .line 243
    .line 244
    move-result v4

    .line 245
    iput v4, p0, Lcom/anagh/openliquid/internal/Workspace;->C0:I

    .line 246
    .line 247
    iput v4, p0, Lcom/anagh/openliquid/internal/Workspace;->B0:I

    .line 248
    .line 249
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 250
    .line 251
    .line 252
    invoke-virtual {p0, p0}, Landroid/view/ViewGroup;->setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V

    .line 253
    .line 254
    .line 255
    invoke-virtual {p0, v1}, Landroid/view/View;->setHapticFeedbackEnabled(Z)V

    .line 256
    .line 257
    .line 258
    iget p1, p0, Lcom/anagh/openliquid/internal/Workspace;->C0:I

    .line 259
    .line 260
    iput p1, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 261
    .line 262
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T1;->b:Lcom/anagh/openliquid/internal/X0;

    .line 267
    .line 268
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->c1:Lcom/anagh/openliquid/internal/X0;

    .line 269
    .line 270
    invoke-virtual {p0, v1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 274
    .line 275
    .line 276
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 277
    .line 278
    .line 279
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->setChildrenDrawnWithCacheEnabled(Z)V

    .line 280
    .line 281
    .line 282
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/O2;->setMinScale(F)V

    .line 283
    .line 284
    .line 285
    new-instance p1, Landroid/animation/LayoutTransition;

    .line 286
    .line 287
    invoke-direct {p1}, Landroid/animation/LayoutTransition;-><init>()V

    .line 288
    .line 289
    .line 290
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->y0:Landroid/animation/LayoutTransition;

    .line 291
    .line 292
    const/4 p2, 0x3

    .line 293
    invoke-virtual {p1, p2}, Landroid/animation/LayoutTransition;->enableTransitionType(I)V

    .line 294
    .line 295
    .line 296
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->y0:Landroid/animation/LayoutTransition;

    .line 297
    .line 298
    invoke-virtual {p1, v2}, Landroid/animation/LayoutTransition;->enableTransitionType(I)V

    .line 299
    .line 300
    .line 301
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->y0:Landroid/animation/LayoutTransition;

    .line 302
    .line 303
    invoke-virtual {p1, v3}, Landroid/animation/LayoutTransition;->disableTransitionType(I)V

    .line 304
    .line 305
    .line 306
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->y0:Landroid/animation/LayoutTransition;

    .line 307
    .line 308
    invoke-virtual {p1, v1}, Landroid/animation/LayoutTransition;->disableTransitionType(I)V

    .line 309
    .line 310
    .line 311
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->y0:Landroid/animation/LayoutTransition;

    .line 312
    .line 313
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->setLayoutTransition(Landroid/animation/LayoutTransition;)V

    .line 314
    .line 315
    .line 316
    new-instance p1, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;

    .line 317
    .line 318
    invoke-direct {p1, p0}, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;-><init>(Lcom/anagh/openliquid/internal/Workspace;)V

    .line 319
    .line 320
    .line 321
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->v1:Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;

    .line 322
    .line 323
    invoke-virtual {v0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 324
    .line 325
    .line 326
    move-result-object p1

    .line 327
    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 328
    .line 329
    .line 330
    move-result-object p1

    .line 331
    invoke-virtual {p1, v5}, Landroid/view/Display;->getSize(Landroid/graphics/Point;)V

    .line 332
    .line 333
    .line 334
    iget p1, v6, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 335
    .line 336
    int-to-float p1, p1

    .line 337
    const p2, 0x3f0ccccd    # 0.55f

    .line 338
    .line 339
    .line 340
    mul-float p1, p1, p2

    .line 341
    .line 342
    iput p1, p0, Lcom/anagh/openliquid/internal/Workspace;->D1:F

    .line 343
    .line 344
    sget-object p1, Lcom/anagh/openliquid/internal/f3;->o:Ljava/util/concurrent/ThreadPoolExecutor;

    .line 345
    .line 346
    new-instance p2, Lcom/anagh/openliquid/internal/x1;

    .line 347
    .line 348
    const/16 v0, 0x9

    .line 349
    .line 350
    invoke-direct {p2, v0, p0}, Lcom/anagh/openliquid/internal/x1;-><init>(ILjava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {p1, p2}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    .line 354
    .line 355
    .line 356
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->setMotionEventSplittingEnabled(Z)V

    .line 357
    .line 358
    .line 359
    return-void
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
.end method

.method public static E0(Landroid/view/View;ZLjava/util/ArrayList;)V
    .locals 3

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    goto :goto_1

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    const/16 p1, 0x8

    .line 11
    .line 12
    if-ne v0, p1, :cond_2

    .line 13
    .line 14
    goto :goto_1

    .line 15
    :cond_1
    if-eqz v0, :cond_2

    .line 16
    .line 17
    goto :goto_1

    .line 18
    :cond_2
    instance-of p1, p0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 19
    .line 20
    if-eqz p1, :cond_3

    .line 21
    .line 22
    move-object p1, p0

    .line 23
    check-cast p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 24
    .line 25
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassWidthPx()I

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    if-lez v0, :cond_3

    .line 36
    .line 37
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassHeightPx()I

    .line 38
    .line 39
    .line 40
    move-result v0

    .line 41
    if-lez v0, :cond_3

    .line 42
    .line 43
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    :cond_3
    instance-of p1, p0, Landroid/view/ViewGroup;

    .line 47
    .line 48
    if-eqz p1, :cond_4

    .line 49
    .line 50
    check-cast p0, Landroid/view/ViewGroup;

    .line 51
    .line 52
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    const/4 v0, 0x0

    .line 57
    const/4 v1, 0x0

    .line 58
    :goto_0
    if-ge v1, p1, :cond_4

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    invoke-static {v2, v0, p2}, Lcom/anagh/openliquid/internal/Workspace;->E0(Landroid/view/View;ZLjava/util/ArrayList;)V

    .line 65
    .line 66
    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 68
    .line 69
    goto :goto_0

    .line 70
    :cond_4
    :goto_1
    return-void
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

.method public static J0(Landroid/view/View;Landroid/graphics/Canvas;I)V
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 8
    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getScrollX()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    neg-int v0, v0

    .line 15
    int-to-float v0, v0

    .line 16
    int-to-float p2, p2

    .line 17
    const/high16 v1, 0x40000000    # 2.0f

    .line 18
    .line 19
    div-float/2addr p2, v1

    .line 20
    add-float/2addr v0, p2

    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getScrollY()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    neg-int v1, v1

    .line 26
    int-to-float v1, v1

    .line 27
    add-float/2addr v1, p2

    .line 28
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 35
    .line 36
    .line 37
    return-void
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

.method public static O0(IIIILcom/anagh/openliquid/internal/CellLayout;[I)[I
    .locals 10

    .line 1
    invoke-static {p4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v7, 0x0

    .line 5
    const/4 v9, 0x0

    .line 6
    move v5, p2

    .line 7
    move v6, p3

    .line 8
    move v1, p0

    .line 9
    move v2, p1

    .line 10
    move v3, p2

    .line 11
    move v4, p3

    .line 12
    move-object v0, p4

    .line 13
    move-object v8, p5

    .line 14
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/CellLayout;->r(IIIIIIZ[I[I)[I

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    return-object p0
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
.end method

.method public static P0(Lcom/anagh/openliquid/internal/Launcher;I)Landroid/graphics/Rect;
    .locals 6

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iget-object v0, v0, Lcom/anagh/openliquid/internal/T1;->e:Lcom/anagh/openliquid/internal/g1;

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    new-instance v2, Landroid/graphics/Point;

    .line 19
    .line 20
    invoke-direct {v2}, Landroid/graphics/Point;-><init>()V

    .line 21
    .line 22
    .line 23
    new-instance v3, Landroid/graphics/Point;

    .line 24
    .line 25
    invoke-direct {v3}, Landroid/graphics/Point;-><init>()V

    .line 26
    .line 27
    .line 28
    invoke-virtual {v1, v2, v3}, Landroid/view/Display;->getCurrentSizeRange(Landroid/graphics/Point;Landroid/graphics/Point;)V

    .line 29
    .line 30
    .line 31
    iget v1, v0, Lcom/anagh/openliquid/internal/g1;->d:I

    .line 32
    .line 33
    iget v4, v0, Lcom/anagh/openliquid/internal/g1;->c:I

    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    invoke-static {p0}, Lcom/anagh/openliquid/internal/f3;->z(Landroid/content/res/Resources;)Z

    .line 40
    .line 41
    .line 42
    const/4 p0, 0x0

    .line 43
    if-nez p1, :cond_1

    .line 44
    .line 45
    sget-object p1, Lcom/anagh/openliquid/internal/Workspace;->X1:Landroid/graphics/Rect;

    .line 46
    .line 47
    if-nez p1, :cond_0

    .line 48
    .line 49
    iget-object p1, v0, Lcom/anagh/openliquid/internal/g1;->q:Lcom/anagh/openliquid/internal/b0;

    .line 50
    .line 51
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/b0;->i()Landroid/graphics/Rect;

    .line 52
    .line 53
    .line 54
    move-result-object p1

    .line 55
    iget v0, v3, Landroid/graphics/Point;->x:I

    .line 56
    .line 57
    iget v3, p1, Landroid/graphics/Rect;->left:I

    .line 58
    .line 59
    sub-int/2addr v0, v3

    .line 60
    iget v3, p1, Landroid/graphics/Rect;->right:I

    .line 61
    .line 62
    sub-int/2addr v0, v3

    .line 63
    iget v2, v2, Landroid/graphics/Point;->y:I

    .line 64
    .line 65
    iget v3, p1, Landroid/graphics/Rect;->top:I

    .line 66
    .line 67
    sub-int/2addr v2, v3

    .line 68
    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    .line 69
    .line 70
    sub-int/2addr v2, p1

    .line 71
    new-instance p1, Landroid/graphics/Rect;

    .line 72
    .line 73
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 74
    .line 75
    .line 76
    sput-object p1, Lcom/anagh/openliquid/internal/Workspace;->X1:Landroid/graphics/Rect;

    .line 77
    .line 78
    div-int/2addr v0, v1

    .line 79
    div-int/2addr v2, v4

    .line 80
    invoke-virtual {p1, v0, v2, p0, p0}, Landroid/graphics/Rect;->set(IIII)V

    .line 81
    .line 82
    .line 83
    :cond_0
    sget-object p0, Lcom/anagh/openliquid/internal/Workspace;->X1:Landroid/graphics/Rect;

    .line 84
    .line 85
    return-object p0

    .line 86
    :cond_1
    const/4 v5, 0x1

    .line 87
    if-ne p1, v5, :cond_3

    .line 88
    .line 89
    sget-object p1, Lcom/anagh/openliquid/internal/Workspace;->Y1:Landroid/graphics/Rect;

    .line 90
    .line 91
    if-nez p1, :cond_2

    .line 92
    .line 93
    iget-object p1, v0, Lcom/anagh/openliquid/internal/g1;->r:Lcom/anagh/openliquid/internal/b0;

    .line 94
    .line 95
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/b0;->i()Landroid/graphics/Rect;

    .line 96
    .line 97
    .line 98
    move-result-object p1

    .line 99
    iget v0, v2, Landroid/graphics/Point;->x:I

    .line 100
    .line 101
    iget v2, p1, Landroid/graphics/Rect;->left:I

    .line 102
    .line 103
    sub-int/2addr v0, v2

    .line 104
    iget v2, p1, Landroid/graphics/Rect;->right:I

    .line 105
    .line 106
    sub-int/2addr v0, v2

    .line 107
    iget v2, v3, Landroid/graphics/Point;->y:I

    .line 108
    .line 109
    iget v3, p1, Landroid/graphics/Rect;->top:I

    .line 110
    .line 111
    sub-int/2addr v2, v3

    .line 112
    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    .line 113
    .line 114
    sub-int/2addr v2, p1

    .line 115
    new-instance p1, Landroid/graphics/Rect;

    .line 116
    .line 117
    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    .line 118
    .line 119
    .line 120
    sput-object p1, Lcom/anagh/openliquid/internal/Workspace;->Y1:Landroid/graphics/Rect;

    .line 121
    .line 122
    div-int/2addr v0, v1

    .line 123
    div-int/2addr v2, v4

    .line 124
    invoke-virtual {p1, v0, v2, p0, p0}, Landroid/graphics/Rect;->set(IIII)V

    .line 125
    .line 126
    .line 127
    :cond_2
    sget-object p0, Lcom/anagh/openliquid/internal/Workspace;->Y1:Landroid/graphics/Rect;

    .line 128
    .line 129
    return-object p0

    .line 130
    :cond_3
    const/4 p0, 0x0

    .line 131
    return-object p0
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

.method public static c1(J)Z
    .locals 3

    .line 1
    const-wide/16 v0, -0x12d

    .line 2
    .line 3
    cmp-long v2, p0, v0

    .line 4
    .line 5
    if-eqz v2, :cond_1

    .line 6
    .line 7
    const-wide/16 v0, -0x12e

    .line 8
    .line 9
    cmp-long v2, p0, v0

    .line 10
    .line 11
    if-nez v2, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p0, 0x0

    .line 15
    return p0

    .line 16
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 17
    return p0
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

.method public static i1(Landroid/view/View;[FLandroid/graphics/Matrix;)V
    .locals 2

    .line 1
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    aget v0, p1, p2

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    int-to-float v1, v1

    .line 15
    sub-float/2addr v0, v1

    .line 16
    aput v0, p1, p2

    .line 17
    .line 18
    const/4 p2, 0x1

    .line 19
    aget v0, p1, p2

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    int-to-float p0, p0

    .line 26
    sub-float/2addr v0, p0

    .line 27
    aput v0, p1, p2

    .line 28
    .line 29
    return-void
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

.method public static y1(Landroid/view/View;Ljava/lang/Object;)Z
    .locals 4

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/anagh/openliquid/internal/L;

    .line 15
    .line 16
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/L;->e:Z

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    iget v2, v1, Lcom/anagh/openliquid/internal/L;->c:I

    .line 21
    .line 22
    iget v3, v1, Lcom/anagh/openliquid/internal/L;->a:I

    .line 23
    .line 24
    if-ne v2, v3, :cond_1

    .line 25
    .line 26
    iget v2, v1, Lcom/anagh/openliquid/internal/L;->d:I

    .line 27
    .line 28
    iget v1, v1, Lcom/anagh/openliquid/internal/L;->b:I

    .line 29
    .line 30
    if-eq v2, v1, :cond_0

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_0
    instance-of v1, p0, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 34
    .line 35
    if-eqz v1, :cond_1

    .line 36
    .line 37
    check-cast p0, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 38
    .line 39
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    check-cast p1, Lcom/anagh/openliquid/internal/i1;

    .line 46
    .line 47
    iget-object v1, p0, Lcom/anagh/openliquid/internal/FolderIcon;->R0:Lcom/anagh/openliquid/internal/Folder;

    .line 48
    .line 49
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Folder;->b0:Z

    .line 50
    .line 51
    if-nez v1, :cond_1

    .line 52
    .line 53
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/FolderIcon;->s0(Lcom/anagh/openliquid/internal/i1;)Z

    .line 54
    .line 55
    .line 56
    move-result p0

    .line 57
    if-eqz p0, :cond_1

    .line 58
    .line 59
    const/4 p0, 0x1

    .line 60
    return p0

    .line 61
    :cond_1
    :goto_0
    return v0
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


# virtual methods
.method public final A(Landroid/view/MotionEvent;)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/anagh/openliquid/internal/Workspace;->F1:F

    .line 6
    .line 7
    sub-float/2addr v0, v1

    .line 8
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    iget v2, p0, Lcom/anagh/openliquid/internal/Workspace;->G1:F

    .line 13
    .line 14
    sub-float/2addr v1, v2

    .line 15
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x0

    .line 24
    invoke-static {v0, v2}, Ljava/lang/Float;->compare(FF)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    if-nez v2, :cond_0

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    div-float v2, v1, v0

    .line 32
    .line 33
    float-to-double v2, v2

    .line 34
    invoke-static {v2, v3}, Ljava/lang/Math;->atan(D)D

    .line 35
    .line 36
    .line 37
    move-result-wide v2

    .line 38
    double-to-float v2, v2

    .line 39
    iget v3, p0, Lcom/anagh/openliquid/internal/O2;->S:I

    .line 40
    .line 41
    int-to-float v3, v3

    .line 42
    cmpl-float v0, v0, v3

    .line 43
    .line 44
    if-gtz v0, :cond_1

    .line 45
    .line 46
    cmpl-float v0, v1, v3

    .line 47
    .line 48
    if-lez v0, :cond_2

    .line 49
    .line 50
    :cond_1
    iget v0, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 51
    .line 52
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_2

    .line 57
    .line 58
    invoke-virtual {v0}, Landroid/view/View;->cancelLongPress()V

    .line 59
    .line 60
    .line 61
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 69
    .line 70
    .line 71
    move-result v0

    .line 72
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 73
    .line 74
    .line 75
    const v0, 0x3f860a92

    .line 76
    .line 77
    .line 78
    cmpl-float v0, v2, v0

    .line 79
    .line 80
    if-lez v0, :cond_3

    .line 81
    .line 82
    :goto_0
    return-void

    .line 83
    :cond_3
    const v0, 0x3f060a92

    .line 84
    .line 85
    .line 86
    cmpl-float v1, v2, v0

    .line 87
    .line 88
    if-lez v1, :cond_4

    .line 89
    .line 90
    sub-float/2addr v2, v0

    .line 91
    div-float/2addr v2, v0

    .line 92
    float-to-double v0, v2

    .line 93
    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    .line 94
    .line 95
    .line 96
    move-result-wide v0

    .line 97
    double-to-float v0, v0

    .line 98
    const/high16 v1, 0x40800000    # 4.0f

    .line 99
    .line 100
    mul-float v0, v0, v1

    .line 101
    .line 102
    const/high16 v1, 0x3f800000    # 1.0f

    .line 103
    .line 104
    add-float/2addr v0, v1

    .line 105
    invoke-super {p0, p1, v0}, Lcom/anagh/openliquid/internal/O2;->G(Landroid/view/MotionEvent;F)V

    .line 106
    .line 107
    .line 108
    return-void

    .line 109
    :cond_4
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/O2;->A(Landroid/view/MotionEvent;)V

    .line 110
    .line 111
    .line 112
    return-void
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
.end method

.method public final A0(Landroid/view/View;Landroid/graphics/Point;Lcom/anagh/openliquid/internal/m0;Z)V
    .locals 27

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
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    invoke-static/range {p3 .. p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    invoke-virtual {v1}, Landroid/view/View;->clearFocus()V

    .line 17
    .line 18
    .line 19
    const/4 v3, 0x0

    .line 20
    invoke-virtual {v1, v3}, Landroid/view/View;->setPressed(Z)V

    .line 21
    .line 22
    .line 23
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 24
    .line 25
    invoke-virtual {v4, v1}, Lcom/anagh/openliquid/internal/Launcher;->onDragStarted(Landroid/view/View;)V

    .line 26
    .line 27
    .line 28
    new-instance v5, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 29
    .line 30
    const/4 v6, 0x2

    .line 31
    invoke-direct {v5, v6}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 32
    .line 33
    .line 34
    invoke-static {v4}, Lw3/F;->f(Landroid/content/Context;)Z

    .line 35
    .line 36
    .line 37
    move-result v7

    .line 38
    const/4 v8, 0x1

    .line 39
    if-eqz v7, :cond_0

    .line 40
    .line 41
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 42
    .line 43
    .line 44
    move-result-object v7

    .line 45
    if-eqz v7, :cond_0

    .line 46
    .line 47
    new-instance v7, Ljava/util/ArrayList;

    .line 48
    .line 49
    invoke-direct {v7, v6}, Ljava/util/ArrayList;-><init>(I)V

    .line 50
    .line 51
    .line 52
    invoke-static {v1, v8, v7}, Lcom/anagh/openliquid/internal/Workspace;->E0(Landroid/view/View;ZLjava/util/ArrayList;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_0
    const/4 v7, 0x0

    .line 57
    :goto_0
    invoke-virtual {v0, v1, v5}, Lcom/anagh/openliquid/internal/Workspace;->H0(Landroid/view/View;Ljava/util/concurrent/atomic/AtomicInteger;)Landroid/graphics/Bitmap;

    .line 58
    .line 59
    .line 60
    move-result-object v11

    .line 61
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getWidth()I

    .line 62
    .line 63
    .line 64
    move-result v10

    .line 65
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->getHeight()I

    .line 66
    .line 67
    .line 68
    move-result v12

    .line 69
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 70
    .line 71
    .line 72
    move-result-object v13

    .line 73
    iget-object v14, v0, Lcom/anagh/openliquid/internal/Workspace;->s1:[I

    .line 74
    .line 75
    invoke-virtual {v13, v1, v14}, Lcom/anagh/openliquid/internal/DragLayer;->getLocationInDragLayer(Landroid/view/View;[I)F

    .line 76
    .line 77
    .line 78
    move-result v19

    .line 79
    aget v13, v14, v3

    .line 80
    .line 81
    int-to-float v13, v13

    .line 82
    int-to-float v15, v10

    .line 83
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 84
    .line 85
    .line 86
    move-result v9

    .line 87
    int-to-float v9, v9

    .line 88
    mul-float v9, v9, v19

    .line 89
    .line 90
    sub-float v9, v15, v9

    .line 91
    .line 92
    const/high16 v21, 0x40000000    # 2.0f

    .line 93
    .line 94
    div-float v9, v9, v21

    .line 95
    .line 96
    sub-float/2addr v13, v9

    .line 97
    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    aget v13, v14, v8

    .line 102
    .line 103
    int-to-float v13, v13

    .line 104
    int-to-float v12, v12

    .line 105
    mul-float v17, v19, v12

    .line 106
    .line 107
    sub-float v12, v12, v17

    .line 108
    .line 109
    div-float v12, v12, v21

    .line 110
    .line 111
    sub-float/2addr v13, v12

    .line 112
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 113
    .line 114
    .line 115
    move-result v12

    .line 116
    int-to-float v12, v12

    .line 117
    div-float v12, v12, v21

    .line 118
    .line 119
    sub-float/2addr v13, v12

    .line 120
    invoke-static {v13}, Ljava/lang/Math;->round(F)I

    .line 121
    .line 122
    .line 123
    move-result v12

    .line 124
    instance-of v13, v1, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 125
    .line 126
    const/16 v22, 0x1

    .line 127
    .line 128
    iget-object v8, v0, Lcom/anagh/openliquid/internal/Workspace;->N0:Lcom/anagh/openliquid/internal/b0;

    .line 129
    .line 130
    if-eqz v13, :cond_3

    .line 131
    .line 132
    const/16 v23, 0x2

    .line 133
    .line 134
    move-object v6, v1

    .line 135
    check-cast v6, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 136
    .line 137
    iget v8, v8, Lcom/anagh/openliquid/internal/b0;->G:I

    .line 138
    .line 139
    const/16 v24, 0x0

    .line 140
    .line 141
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 142
    .line 143
    .line 144
    move-result v3

    .line 145
    sub-int/2addr v10, v8

    .line 146
    div-int/lit8 v10, v10, 0x2

    .line 147
    .line 148
    move-object/from16 v25, v4

    .line 149
    .line 150
    add-int v4, v10, v8

    .line 151
    .line 152
    add-int/2addr v8, v3

    .line 153
    move-object/from16 v26, v5

    .line 154
    .line 155
    iget-boolean v5, v6, Lcom/anagh/openliquid/internal/BubbleTextView;->V0:Z

    .line 156
    .line 157
    if-eqz v5, :cond_2

    .line 158
    .line 159
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/BubbleTextView;->getIcon()Landroid/graphics/drawable/Drawable;

    .line 160
    .line 161
    .line 162
    move-result-object v5

    .line 163
    invoke-virtual {v5}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    .line 164
    .line 165
    .line 166
    move-result-object v5

    .line 167
    iget v6, v2, Landroid/graphics/Point;->x:I

    .line 168
    .line 169
    iget v9, v2, Landroid/graphics/Point;->y:I

    .line 170
    .line 171
    invoke-virtual {v5, v6, v9}, Landroid/graphics/Rect;->contains(II)Z

    .line 172
    .line 173
    .line 174
    move-result v5

    .line 175
    if-eqz v5, :cond_1

    .line 176
    .line 177
    aget v2, v14, v24

    .line 178
    .line 179
    int-to-float v2, v2

    .line 180
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 181
    .line 182
    .line 183
    move-result v9

    .line 184
    goto :goto_1

    .line 185
    :cond_1
    aget v5, v14, v24

    .line 186
    .line 187
    iget v2, v2, Landroid/graphics/Point;->x:I

    .line 188
    .line 189
    add-int/2addr v5, v2

    .line 190
    int-to-float v2, v5

    .line 191
    div-float v15, v15, v21

    .line 192
    .line 193
    sub-float/2addr v2, v15

    .line 194
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 195
    .line 196
    .line 197
    move-result v9

    .line 198
    :cond_2
    :goto_1
    add-int/2addr v12, v3

    .line 199
    new-instance v2, Landroid/graphics/Point;

    .line 200
    .line 201
    invoke-virtual/range {v26 .. v26}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 202
    .line 203
    .line 204
    move-result v5

    .line 205
    neg-int v5, v5

    .line 206
    div-int/lit8 v5, v5, 0x2

    .line 207
    .line 208
    invoke-virtual/range {v26 .. v26}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 209
    .line 210
    .line 211
    move-result v6

    .line 212
    div-int/lit8 v6, v6, 0x2

    .line 213
    .line 214
    invoke-direct {v2, v5, v6}, Landroid/graphics/Point;-><init>(II)V

    .line 215
    .line 216
    .line 217
    new-instance v5, Landroid/graphics/Rect;

    .line 218
    .line 219
    invoke-direct {v5, v10, v3, v4, v8}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 220
    .line 221
    .line 222
    move-object/from16 v17, v2

    .line 223
    .line 224
    move-object/from16 v18, v5

    .line 225
    .line 226
    move v2, v13

    .line 227
    const/4 v8, 0x0

    .line 228
    :goto_2
    move v13, v12

    .line 229
    move v12, v9

    .line 230
    goto :goto_3

    .line 231
    :cond_3
    move-object/from16 v25, v4

    .line 232
    .line 233
    move-object/from16 v26, v5

    .line 234
    .line 235
    const/16 v23, 0x2

    .line 236
    .line 237
    const/16 v24, 0x0

    .line 238
    .line 239
    instance-of v2, v1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 240
    .line 241
    if-eqz v2, :cond_4

    .line 242
    .line 243
    iget v2, v8, Lcom/anagh/openliquid/internal/b0;->M:I

    .line 244
    .line 245
    new-instance v3, Landroid/graphics/Point;

    .line 246
    .line 247
    invoke-virtual/range {v26 .. v26}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 248
    .line 249
    .line 250
    move-result v4

    .line 251
    neg-int v4, v4

    .line 252
    div-int/lit8 v4, v4, 0x2

    .line 253
    .line 254
    invoke-virtual/range {v26 .. v26}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 255
    .line 256
    .line 257
    move-result v5

    .line 258
    div-int/lit8 v5, v5, 0x2

    .line 259
    .line 260
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 261
    .line 262
    .line 263
    move-result v6

    .line 264
    sub-int/2addr v5, v6

    .line 265
    invoke-direct {v3, v4, v5}, Landroid/graphics/Point;-><init>(II)V

    .line 266
    .line 267
    .line 268
    new-instance v4, Landroid/graphics/Rect;

    .line 269
    .line 270
    invoke-virtual {v1}, Landroid/view/View;->getPaddingTop()I

    .line 271
    .line 272
    .line 273
    move-result v5

    .line 274
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 275
    .line 276
    .line 277
    move-result v6

    .line 278
    const/4 v8, 0x0

    .line 279
    invoke-direct {v4, v8, v5, v6, v2}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 280
    .line 281
    .line 282
    move-object/from16 v17, v3

    .line 283
    .line 284
    move-object/from16 v18, v4

    .line 285
    .line 286
    move v2, v13

    .line 287
    goto :goto_2

    .line 288
    :cond_4
    const/4 v8, 0x0

    .line 289
    move v2, v13

    .line 290
    const/16 v17, 0x0

    .line 291
    .line 292
    const/16 v18, 0x0

    .line 293
    .line 294
    goto :goto_2

    .line 295
    :goto_3
    if-eqz v2, :cond_5

    .line 296
    .line 297
    move-object v2, v1

    .line 298
    check-cast v2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 299
    .line 300
    invoke-virtual {v2, v8}, Lcom/anagh/openliquid/internal/BubbleTextView;->setStayPressed(Z)V

    .line 301
    .line 302
    .line 303
    :cond_5
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 304
    .line 305
    .line 306
    move-result-object v2

    .line 307
    if-eqz v2, :cond_c

    .line 308
    .line 309
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v2

    .line 313
    instance-of v2, v2, Lcom/anagh/openliquid/internal/i1;

    .line 314
    .line 315
    if-eqz v2, :cond_c

    .line 316
    .line 317
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 318
    .line 319
    .line 320
    move-result-object v2

    .line 321
    instance-of v2, v2, Lcom/anagh/openliquid/internal/V2;

    .line 322
    .line 323
    if-eqz v2, :cond_6

    .line 324
    .line 325
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 326
    .line 327
    .line 328
    move-result-object v2

    .line 329
    check-cast v2, Lcom/anagh/openliquid/internal/V2;

    .line 330
    .line 331
    iput-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->D0:Lcom/anagh/openliquid/internal/V2;

    .line 332
    .line 333
    :cond_6
    iget-object v10, v0, Lcom/anagh/openliquid/internal/Workspace;->d1:Lcom/anagh/openliquid/internal/d0;

    .line 334
    .line 335
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 336
    .line 337
    .line 338
    move-result-object v15

    .line 339
    const/16 v16, 0x0

    .line 340
    .line 341
    move-object/from16 v14, p3

    .line 342
    .line 343
    move/from16 v20, p4

    .line 344
    .line 345
    invoke-virtual/range {v10 .. v20}, Lcom/anagh/openliquid/internal/d0;->l(Landroid/graphics/Bitmap;IILcom/anagh/openliquid/internal/m0;Ljava/lang/Object;ILandroid/graphics/Point;Landroid/graphics/Rect;FZ)Lcom/anagh/openliquid/internal/o0;

    .line 346
    .line 347
    .line 348
    move-result-object v2

    .line 349
    invoke-interface/range {p3 .. p3}, Lcom/anagh/openliquid/internal/m0;->getIntrinsicIconScaleFactor()F

    .line 350
    .line 351
    .line 352
    move-result v3

    .line 353
    invoke-virtual {v2, v3}, Lcom/anagh/openliquid/internal/o0;->setIntrinsicIconScaleFactor(F)V

    .line 354
    .line 355
    .line 356
    if-eqz v7, :cond_b

    .line 357
    .line 358
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 359
    .line 360
    .line 361
    move-result v3

    .line 362
    if-nez v3, :cond_b

    .line 363
    .line 364
    invoke-virtual/range {v25 .. v25}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 365
    .line 366
    .line 367
    move-result-object v3

    .line 368
    if-eqz v3, :cond_b

    .line 369
    .line 370
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 371
    .line 372
    .line 373
    move-result v3

    .line 374
    new-array v4, v3, [F

    .line 375
    .line 376
    new-array v5, v3, [F

    .line 377
    .line 378
    const/4 v6, 0x2

    .line 379
    new-array v6, v6, [F

    .line 380
    .line 381
    const/4 v8, 0x0

    .line 382
    :goto_4
    if-ge v8, v3, :cond_8

    .line 383
    .line 384
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v9

    .line 388
    check-cast v9, Landroid/view/View;

    .line 389
    .line 390
    const/4 v10, 0x0

    .line 391
    const/16 v24, 0x0

    .line 392
    .line 393
    aput v10, v6, v24

    .line 394
    .line 395
    aput v10, v6, v22

    .line 396
    .line 397
    :goto_5
    if-eq v9, v1, :cond_7

    .line 398
    .line 399
    invoke-virtual {v9}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 400
    .line 401
    .line 402
    move-result-object v10

    .line 403
    instance-of v12, v10, Landroid/view/View;

    .line 404
    .line 405
    if-eqz v12, :cond_7

    .line 406
    .line 407
    check-cast v10, Landroid/view/View;

    .line 408
    .line 409
    aget v12, v6, v24

    .line 410
    .line 411
    invoke-virtual {v9}, Landroid/view/View;->getLeft()I

    .line 412
    .line 413
    .line 414
    move-result v13

    .line 415
    int-to-float v13, v13

    .line 416
    invoke-virtual {v9}, Landroid/view/View;->getTranslationX()F

    .line 417
    .line 418
    .line 419
    move-result v14

    .line 420
    add-float/2addr v14, v13

    .line 421
    invoke-virtual {v10}, Landroid/view/View;->getScrollX()I

    .line 422
    .line 423
    .line 424
    move-result v13

    .line 425
    int-to-float v13, v13

    .line 426
    sub-float/2addr v14, v13

    .line 427
    add-float/2addr v14, v12

    .line 428
    aput v14, v6, v24

    .line 429
    .line 430
    aget v12, v6, v22

    .line 431
    .line 432
    invoke-virtual {v9}, Landroid/view/View;->getTop()I

    .line 433
    .line 434
    .line 435
    move-result v13

    .line 436
    int-to-float v13, v13

    .line 437
    invoke-virtual {v9}, Landroid/view/View;->getTranslationY()F

    .line 438
    .line 439
    .line 440
    move-result v9

    .line 441
    add-float/2addr v9, v13

    .line 442
    invoke-virtual {v10}, Landroid/view/View;->getScrollY()I

    .line 443
    .line 444
    .line 445
    move-result v13

    .line 446
    int-to-float v13, v13

    .line 447
    sub-float/2addr v9, v13

    .line 448
    add-float/2addr v9, v12

    .line 449
    aput v9, v6, v22

    .line 450
    .line 451
    move-object v9, v10

    .line 452
    const/16 v24, 0x0

    .line 453
    .line 454
    goto :goto_5

    .line 455
    :cond_7
    const/16 v24, 0x0

    .line 456
    .line 457
    aget v9, v6, v24

    .line 458
    .line 459
    aput v9, v4, v8

    .line 460
    .line 461
    aget v9, v6, v22

    .line 462
    .line 463
    aput v9, v5, v8

    .line 464
    .line 465
    add-int/lit8 v8, v8, 0x1

    .line 466
    .line 467
    goto :goto_4

    .line 468
    :cond_8
    invoke-virtual/range {v25 .. v25}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 469
    .line 470
    .line 471
    move-result-object v3

    .line 472
    invoke-virtual/range {v26 .. v26}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 473
    .line 474
    .line 475
    move-result v6

    .line 476
    int-to-float v6, v6

    .line 477
    div-float v6, v6, v21

    .line 478
    .line 479
    invoke-virtual {v1}, Landroid/view/View;->getScrollX()I

    .line 480
    .line 481
    .line 482
    move-result v8

    .line 483
    int-to-float v8, v8

    .line 484
    sub-float/2addr v6, v8

    .line 485
    invoke-virtual/range {v26 .. v26}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 486
    .line 487
    .line 488
    move-result v8

    .line 489
    int-to-float v8, v8

    .line 490
    div-float v8, v8, v21

    .line 491
    .line 492
    invoke-virtual {v1}, Landroid/view/View;->getScrollY()I

    .line 493
    .line 494
    .line 495
    move-result v9

    .line 496
    int-to-float v9, v9

    .line 497
    sub-float/2addr v8, v9

    .line 498
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/o0;->b()V

    .line 499
    .line 500
    .line 501
    invoke-interface {v7}, Ljava/util/List;->size()I

    .line 502
    .line 503
    .line 504
    move-result v9

    .line 505
    if-lez v9, :cond_b

    .line 506
    .line 507
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 508
    .line 509
    .line 510
    move-result v10

    .line 511
    if-lez v10, :cond_b

    .line 512
    .line 513
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 514
    .line 515
    .line 516
    move-result v10

    .line 517
    if-gtz v10, :cond_9

    .line 518
    .line 519
    goto :goto_7

    .line 520
    :cond_9
    new-instance v10, Ljava/lang/ref/WeakReference;

    .line 521
    .line 522
    invoke-direct {v10, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 523
    .line 524
    .line 525
    iput-object v10, v2, Lcom/anagh/openliquid/internal/o0;->z:Ljava/lang/ref/WeakReference;

    .line 526
    .line 527
    new-instance v1, Ljava/lang/ref/WeakReference;

    .line 528
    .line 529
    invoke-direct {v1, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 530
    .line 531
    .line 532
    iput-object v1, v2, Lcom/anagh/openliquid/internal/o0;->A:Ljava/lang/ref/WeakReference;

    .line 533
    .line 534
    new-array v1, v9, [Ljava/lang/ref/WeakReference;

    .line 535
    .line 536
    iput-object v1, v2, Lcom/anagh/openliquid/internal/o0;->B:[Ljava/lang/ref/WeakReference;

    .line 537
    .line 538
    new-array v1, v9, [F

    .line 539
    .line 540
    iput-object v1, v2, Lcom/anagh/openliquid/internal/o0;->C:[F

    .line 541
    .line 542
    new-array v1, v9, [F

    .line 543
    .line 544
    iput-object v1, v2, Lcom/anagh/openliquid/internal/o0;->D:[F

    .line 545
    .line 546
    new-array v1, v9, [F

    .line 547
    .line 548
    iput-object v1, v2, Lcom/anagh/openliquid/internal/o0;->E:[F

    .line 549
    .line 550
    new-array v1, v9, [F

    .line 551
    .line 552
    iput-object v1, v2, Lcom/anagh/openliquid/internal/o0;->F:[F

    .line 553
    .line 554
    new-array v1, v9, [Z

    .line 555
    .line 556
    iput-object v1, v2, Lcom/anagh/openliquid/internal/o0;->G:[Z

    .line 557
    .line 558
    const/4 v1, 0x0

    .line 559
    :goto_6
    if-ge v1, v9, :cond_a

    .line 560
    .line 561
    invoke-interface {v7, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v3

    .line 565
    check-cast v3, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 566
    .line 567
    const/4 v10, 0x1

    .line 568
    invoke-virtual {v3, v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setMotionLodEnabled(Z)V

    .line 569
    .line 570
    .line 571
    iget-object v12, v2, Lcom/anagh/openliquid/internal/o0;->B:[Ljava/lang/ref/WeakReference;

    .line 572
    .line 573
    new-instance v13, Ljava/lang/ref/WeakReference;

    .line 574
    .line 575
    invoke-direct {v13, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 576
    .line 577
    .line 578
    aput-object v13, v12, v1

    .line 579
    .line 580
    iget-object v12, v2, Lcom/anagh/openliquid/internal/o0;->C:[F

    .line 581
    .line 582
    aget v13, v4, v1

    .line 583
    .line 584
    aput v13, v12, v1

    .line 585
    .line 586
    iget-object v12, v2, Lcom/anagh/openliquid/internal/o0;->D:[F

    .line 587
    .line 588
    aget v13, v5, v1

    .line 589
    .line 590
    aput v13, v12, v1

    .line 591
    .line 592
    iget-object v12, v2, Lcom/anagh/openliquid/internal/o0;->E:[F

    .line 593
    .line 594
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassLeftPx()F

    .line 595
    .line 596
    .line 597
    move-result v13

    .line 598
    aput v13, v12, v1

    .line 599
    .line 600
    iget-object v12, v2, Lcom/anagh/openliquid/internal/o0;->F:[F

    .line 601
    .line 602
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getGlassTopPx()F

    .line 603
    .line 604
    .line 605
    move-result v3

    .line 606
    aput v3, v12, v1

    .line 607
    .line 608
    iget-object v3, v2, Lcom/anagh/openliquid/internal/o0;->G:[Z

    .line 609
    .line 610
    const/16 v24, 0x0

    .line 611
    .line 612
    aput-boolean v24, v3, v1

    .line 613
    .line 614
    add-int/lit8 v1, v1, 0x1

    .line 615
    .line 616
    const/16 v22, 0x1

    .line 617
    .line 618
    goto :goto_6

    .line 619
    :cond_a
    iput v9, v2, Lcom/anagh/openliquid/internal/o0;->H:I

    .line 620
    .line 621
    iput v6, v2, Lcom/anagh/openliquid/internal/o0;->I:F

    .line 622
    .line 623
    iput v8, v2, Lcom/anagh/openliquid/internal/o0;->J:F

    .line 624
    .line 625
    invoke-virtual {v2}, Landroid/view/View;->invalidate()V

    .line 626
    .line 627
    .line 628
    :cond_b
    :goto_7
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->recycle()V

    .line 629
    .line 630
    .line 631
    return-void

    .line 632
    :cond_c
    new-instance v2, Ljava/lang/StringBuilder;

    .line 633
    .line 634
    const-string v3, "Drag started with a view that has no tag set. This will cause a crash (issue 11627249) down the line. View: "

    .line 635
    .line 636
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 637
    .line 638
    .line 639
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 640
    .line 641
    .line 642
    const-string v3, "  tag: "

    .line 643
    .line 644
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 645
    .line 646
    .line 647
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 648
    .line 649
    .line 650
    move-result-object v1

    .line 651
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 652
    .line 653
    .line 654
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 655
    .line 656
    .line 657
    move-result-object v1

    .line 658
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 659
    .line 660
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    throw v2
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

.method public final A1()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 2
    .line 3
    sget-object v1, Lcom/anagh/openliquid/internal/t3;->l:Lcom/anagh/openliquid/internal/t3;

    .line 4
    .line 5
    if-eq v0, v1, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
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

.method public final B(Lcom/anagh/openliquid/internal/p0;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/Workspace;->r1:Z

    .line 5
    .line 6
    if-eqz p1, :cond_1

    .line 7
    .line 8
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/O2;->c0:Z

    .line 9
    .line 10
    if-eqz p1, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 13
    .line 14
    .line 15
    move-result p1

    .line 16
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 21
    .line 22
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->a1:Lcom/anagh/openliquid/internal/CellLayout;

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->Z0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->a1:Lcom/anagh/openliquid/internal/CellLayout;

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 31
    .line 32
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->a1:Lcom/anagh/openliquid/internal/CellLayout;

    .line 33
    .line 34
    :goto_0
    iget p1, p0, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 35
    .line 36
    const/4 v0, 0x1

    .line 37
    if-ne p1, v0, :cond_2

    .line 38
    .line 39
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->B1:Z

    .line 40
    .line 41
    goto :goto_1

    .line 42
    :cond_2
    const/4 v1, 0x2

    .line 43
    if-ne p1, v1, :cond_3

    .line 44
    .line 45
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->C1:Z

    .line 46
    .line 47
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 48
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDragOverlappingLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 49
    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->r1:Z

    .line 53
    .line 54
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDropLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 55
    .line 56
    .line 57
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDragOverlappingLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 58
    .line 59
    .line 60
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->k1:Lg2/e;

    .line 61
    .line 62
    iget-object p1, p1, Lg2/e;->l:Ljava/lang/Object;

    .line 63
    .line 64
    check-cast p1, Lcom/anagh/openliquid/internal/a;

    .line 65
    .line 66
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 67
    .line 68
    .line 69
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 70
    .line 71
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 72
    .line 73
    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/DragLayer;->hidePageHints()V

    .line 76
    .line 77
    .line 78
    return-void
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

.method public final B0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->A1:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v1, v0, Lcom/anagh/openliquid/internal/FolderIcon;->X0:Lcom/anagh/openliquid/internal/M0;

    .line 9
    .line 10
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/M0;->b()V

    .line 11
    .line 12
    .line 13
    iget-object v0, v0, Lcom/anagh/openliquid/internal/FolderIcon;->i1:Lcom/anagh/openliquid/internal/a;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->A1:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 20
    .line 21
    :cond_0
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
.end method

.method public final C()V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->K0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->D0:Lcom/anagh/openliquid/internal/V2;

    .line 8
    .line 9
    const/4 v3, 0x1

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p0, v3, v1, v2, v0}, Lcom/anagh/openliquid/internal/Workspace;->o1(ZLjava/lang/Runnable;IZ)V

    .line 16
    .line 17
    .line 18
    :cond_1
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/Workspace;->v1(Z)V

    .line 19
    .line 20
    .line 21
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/Launcher;->unlockScreenOrientation(Z)V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 27
    .line 28
    .line 29
    move-result-object v3

    .line 30
    sput-boolean v2, Lcom/anagh/openliquid/internal/InstallShortcutReceiver;->c:Z

    .line 31
    .line 32
    sget-boolean v2, Lcom/anagh/openliquid/internal/InstallShortcutReceiver;->b:Z

    .line 33
    .line 34
    if-eqz v2, :cond_2

    .line 35
    .line 36
    invoke-static {v3}, Lcom/anagh/openliquid/internal/InstallShortcutReceiver;->c(Landroid/content/Context;)V

    .line 37
    .line 38
    .line 39
    :cond_2
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->D0:Lcom/anagh/openliquid/internal/V2;

    .line 40
    .line 41
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->onInteractionEnd()V

    .line 42
    .line 43
    .line 44
    return-void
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

.method public final C0()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->z1:Lcom/anagh/openliquid/internal/M0;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/M0;->b()V

    .line 7
    .line 8
    .line 9
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->z1:Lcom/anagh/openliquid/internal/M0;

    .line 10
    .line 11
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->x1:Lcom/anagh/openliquid/internal/a;

    .line 12
    .line 13
    iput-object v1, v0, Lcom/anagh/openliquid/internal/a;->n:Lcom/anagh/openliquid/internal/I2;

    .line 14
    .line 15
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/a;->a()V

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

.method public final D(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    const-string p1, "container"

    .line 8
    .line 9
    const-string v0, "homescreen"

    .line 10
    .line 11
    invoke-virtual {p2, p1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string p1, "container_page"

    .line 15
    .line 16
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    invoke-virtual {p2, p1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    .line 21
    .line 22
    .line 23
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

.method public final D0(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->y1:Lcom/anagh/openliquid/internal/a;

    .line 4
    .line 5
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 6
    .line 7
    .line 8
    :cond_0
    const/4 p1, -0x1

    .line 9
    iput p1, p0, Lcom/anagh/openliquid/internal/Workspace;->I1:I

    .line 10
    .line 11
    iput p1, p0, Lcom/anagh/openliquid/internal/Workspace;->J1:I

    .line 12
    .line 13
    return-void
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

.method public final E(Lcom/anagh/openliquid/internal/m0;Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->v1(Z)V

    .line 9
    .line 10
    .line 11
    iget-object p2, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 12
    .line 13
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->lockScreenOrientation()V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->onInteractionBegin()V

    .line 17
    .line 18
    .line 19
    const/4 p2, 0x1

    .line 20
    sput-boolean p2, Lcom/anagh/openliquid/internal/InstallShortcutReceiver;->c:Z

    .line 21
    .line 22
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->L0:Z

    .line 23
    .line 24
    if-eqz v0, :cond_4

    .line 25
    .line 26
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Workspace;->K0:Z

    .line 27
    .line 28
    const/4 v0, 0x0

    .line 29
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->J0:Lcom/anagh/openliquid/internal/D1;

    .line 30
    .line 31
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->D0:Lcom/anagh/openliquid/internal/V2;

    .line 32
    .line 33
    if-eqz v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-ne v0, p2, :cond_0

    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    const/4 v0, 0x0

    .line 44
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->D0:Lcom/anagh/openliquid/internal/V2;

    .line 45
    .line 46
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 51
    .line 52
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 53
    .line 54
    .line 55
    move-result v1

    .line 56
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getLastNormalPageIndex()I

    .line 57
    .line 58
    .line 59
    move-result v2

    .line 60
    move p1, v0

    .line 61
    if-ne v1, v2, :cond_1

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    goto :goto_1

    .line 65
    :cond_1
    const/4 v0, 0x0

    .line 66
    :goto_1
    if-eqz p1, :cond_2

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    goto :goto_3

    .line 71
    :cond_2
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 72
    .line 73
    const-wide/16 v0, -0xc9

    .line 74
    .line 75
    invoke-virtual {p1, v0, v1}, Lw3/Q;->e(J)Z

    .line 76
    .line 77
    .line 78
    move-result p1

    .line 79
    if-nez p1, :cond_4

    .line 80
    .line 81
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    if-eqz p1, :cond_3

    .line 86
    .line 87
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 88
    .line 89
    .line 90
    move-result p1

    .line 91
    sub-int/2addr p1, p2

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 94
    .line 95
    .line 96
    move-result p1

    .line 97
    :goto_2
    invoke-virtual {p0, p1, v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->b1(IJ)V

    .line 98
    .line 99
    .line 100
    :cond_4
    :goto_3
    return-void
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

.method public final F(Landroid/view/View;Lcom/anagh/openliquid/internal/p0;Z)V
    .locals 7

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->N1:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    new-instance v1, Lcom/anagh/openliquid/internal/E0;

    .line 12
    .line 13
    const/4 v6, 0x2

    .line 14
    move-object v2, p0

    .line 15
    move-object v3, p1

    .line 16
    move-object v4, p2

    .line 17
    move v5, p3

    .line 18
    invoke-direct/range {v1 .. v6}, Lcom/anagh/openliquid/internal/E0;-><init>(Landroid/view/ViewGroup;Landroid/view/View;Lcom/anagh/openliquid/internal/p0;ZI)V

    .line 19
    .line 20
    .line 21
    iput-object v1, v2, Lcom/anagh/openliquid/internal/Workspace;->M1:Lcom/anagh/openliquid/internal/E0;

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    move-object v2, p0

    .line 25
    move-object v3, p1

    .line 26
    move-object v4, p2

    .line 27
    move v5, p3

    .line 28
    iget-object p1, v2, Lcom/anagh/openliquid/internal/Workspace;->M1:Lcom/anagh/openliquid/internal/E0;

    .line 29
    .line 30
    const/4 p2, 0x0

    .line 31
    if-eqz p1, :cond_1

    .line 32
    .line 33
    const/4 p1, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    :goto_0
    if-eqz v5, :cond_3

    .line 37
    .line 38
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-boolean p3, v2, Lcom/anagh/openliquid/internal/Workspace;->O1:Z

    .line 41
    .line 42
    if-eqz p3, :cond_3

    .line 43
    .line 44
    :cond_2
    if-eq v3, v2, :cond_5

    .line 45
    .line 46
    iget-object p3, v2, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 47
    .line 48
    if-eqz p3, :cond_5

    .line 49
    .line 50
    iget-object p3, p3, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 51
    .line 52
    invoke-virtual {p0, p3}, Lcom/anagh/openliquid/internal/Workspace;->r1(Landroid/view/View;)V

    .line 53
    .line 54
    .line 55
    goto :goto_1

    .line 56
    :cond_3
    iget-object p3, v2, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 57
    .line 58
    if-eqz p3, :cond_5

    .line 59
    .line 60
    iget-wide v0, p3, Lcom/anagh/openliquid/internal/J;->g:J

    .line 61
    .line 62
    iget-wide v5, p3, Lcom/anagh/openliquid/internal/J;->f:J

    .line 63
    .line 64
    iget-object p3, v2, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 65
    .line 66
    invoke-virtual {p3, v0, v1, v5, v6}, Lcom/anagh/openliquid/internal/Launcher;->getCellLayout(JJ)Lcom/anagh/openliquid/internal/CellLayout;

    .line 67
    .line 68
    .line 69
    move-result-object p3

    .line 70
    if-eqz p3, :cond_4

    .line 71
    .line 72
    iget-object v0, v2, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 73
    .line 74
    iget-object v0, v0, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 75
    .line 76
    invoke-virtual {p3, v0}, Lcom/anagh/openliquid/internal/CellLayout;->z(Landroid/view/View;)V

    .line 77
    .line 78
    .line 79
    goto :goto_1

    .line 80
    :cond_4
    sget-object p3, Lcom/anagh/openliquid/internal/T1;->h:Ljava/lang/ref/WeakReference;

    .line 81
    .line 82
    :cond_5
    :goto_1
    iget-boolean p3, v4, Lcom/anagh/openliquid/internal/p0;->k:Z

    .line 83
    .line 84
    if-nez p3, :cond_6

    .line 85
    .line 86
    if-eqz p1, :cond_7

    .line 87
    .line 88
    iget-boolean p1, v2, Lcom/anagh/openliquid/internal/Workspace;->O1:Z

    .line 89
    .line 90
    if-nez p1, :cond_7

    .line 91
    .line 92
    :cond_6
    iget-object p1, v2, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 93
    .line 94
    iget-object p1, p1, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 95
    .line 96
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 97
    .line 98
    .line 99
    :cond_7
    const/4 p1, 0x0

    .line 100
    iput-object p1, v2, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 101
    .line 102
    return-void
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

.method public final F0()J
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isWorkspaceLoading()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    const-string v1, "Workspace"

    .line 11
    .line 12
    const-string v2, "    - workspace loading, skip"

    .line 13
    .line 14
    invoke-static {v1, v2, v0}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    const-wide/16 v0, -0x1

    .line 18
    .line 19
    return-wide v0

    .line 20
    :cond_0
    const-wide/16 v1, -0xc9

    .line 21
    .line 22
    invoke-virtual {p0, v1, v2}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 23
    .line 24
    .line 25
    move-result v3

    .line 26
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 27
    .line 28
    invoke-virtual {v4, v1, v2}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    check-cast v5, Lcom/anagh/openliquid/internal/CellLayout;

    .line 33
    .line 34
    invoke-virtual {v4, v1, v2}, Landroid/util/LongSparseArray;->remove(J)V

    .line 35
    .line 36
    .line 37
    iget-object v6, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 38
    .line 39
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 40
    .line 41
    .line 42
    move-result-object v1

    .line 43
    invoke-virtual {v6, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->e()Lcom/anagh/openliquid/internal/LauncherProvider;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    iget-object v1, v1, Lcom/anagh/openliquid/internal/LauncherProvider;->l:Lcom/anagh/openliquid/internal/v2;

    .line 51
    .line 52
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/v2;->y()J

    .line 53
    .line 54
    .line 55
    move-result-wide v1

    .line 56
    invoke-virtual {v4, v1, v2, v5}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 57
    .line 58
    .line 59
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 60
    .line 61
    .line 62
    move-result-object v4

    .line 63
    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->x1()V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 70
    .line 71
    .line 72
    move-result-object v4

    .line 73
    if-eqz v4, :cond_1

    .line 74
    .line 75
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 76
    .line 77
    .line 78
    move-result-object v4

    .line 79
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/Workspace;->N(I)Lcom/bumptech/glide/manager/e;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    .line 84
    .line 85
    :cond_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getModel()Lcom/anagh/openliquid/internal/LauncherModel;

    .line 86
    .line 87
    .line 88
    move-result-object v3

    .line 89
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 90
    .line 91
    .line 92
    invoke-static {v0, v6}, Lcom/anagh/openliquid/internal/LauncherModel;->I(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 93
    .line 94
    .line 95
    return-wide v1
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

.method public final G(Landroid/view/MotionEvent;F)V
    .locals 0

    .line 1
    const/high16 p2, 0x3f800000    # 1.0f

    .line 2
    .line 3
    invoke-super {p0, p1, p2}, Lcom/anagh/openliquid/internal/O2;->G(Landroid/view/MotionEvent;F)V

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

.method public final G0(I)V
    .locals 10

    .line 1
    const-wide/16 v0, -0x12e

    .line 2
    .line 3
    const-wide/16 v2, -0x12d

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    move-wide v4, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-wide v4, v0

    .line 10
    :goto_0
    iget-object v6, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 11
    .line 12
    invoke-virtual {v6, v4, v5}, Lw3/Q;->e(J)Z

    .line 13
    .line 14
    .line 15
    move-result v7

    .line 16
    if-eqz v7, :cond_1

    .line 17
    .line 18
    goto :goto_2

    .line 19
    :cond_1
    iget-object v7, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 20
    .line 21
    invoke-virtual {v7}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 22
    .line 23
    .line 24
    move-result-object v7

    .line 25
    const v8, 0x7f0d0141

    .line 26
    .line 27
    .line 28
    const/4 v9, 0x0

    .line 29
    invoke-virtual {v7, v8, p0, v9}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    check-cast v7, Lcom/anagh/openliquid/internal/CellLayout;

    .line 34
    .line 35
    iput-boolean v9, v7, Lcom/anagh/openliquid/internal/CellLayout;->s:Z

    .line 36
    .line 37
    iput-boolean v9, v7, Lcom/anagh/openliquid/internal/CellLayout;->t:Z

    .line 38
    .line 39
    invoke-virtual {v6, v4, v5, v7}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 43
    .line 44
    if-nez p1, :cond_2

    .line 45
    .line 46
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v4, v9, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 51
    .line 52
    .line 53
    goto :goto_1

    .line 54
    :cond_2
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    invoke-virtual {v4, v2, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    :goto_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->N0:Lcom/anagh/openliquid/internal/b0;

    .line 66
    .line 67
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 68
    .line 69
    invoke-virtual {v7, v0, v9, v0, v9}, Landroid/view/View;->setPadding(IIII)V

    .line 70
    .line 71
    .line 72
    invoke-virtual {p0, v7, p1}, Lcom/anagh/openliquid/internal/O2;->v(Lcom/anagh/openliquid/internal/CellLayout;I)V

    .line 73
    .line 74
    .line 75
    const/high16 v0, -0x40800000    # -1.0f

    .line 76
    .line 77
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 78
    .line 79
    const/4 v0, -0x1

    .line 80
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->G0:I

    .line 81
    .line 82
    const/4 v0, 0x1

    .line 83
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->Q:Z

    .line 84
    .line 85
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->P:Z

    .line 86
    .line 87
    if-nez p1, :cond_4

    .line 88
    .line 89
    iget p1, p0, Lcom/anagh/openliquid/internal/Workspace;->B0:I

    .line 90
    .line 91
    add-int/2addr p1, v0

    .line 92
    iput p1, p0, Lcom/anagh/openliquid/internal/Workspace;->C0:I

    .line 93
    .line 94
    iget p1, p0, Lcom/anagh/openliquid/internal/O2;->t:I

    .line 95
    .line 96
    const/16 v1, -0x3e9

    .line 97
    .line 98
    if-eq p1, v1, :cond_3

    .line 99
    .line 100
    add-int/2addr p1, v0

    .line 101
    iput p1, p0, Lcom/anagh/openliquid/internal/O2;->t:I

    .line 102
    .line 103
    return-void

    .line 104
    :cond_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 105
    .line 106
    .line 107
    move-result p1

    .line 108
    add-int/2addr p1, v0

    .line 109
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/O2;->setCurrentPage(I)V

    .line 110
    .line 111
    .line 112
    :cond_4
    :goto_2
    return-void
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
.end method

.method public final H0(Landroid/view/View;Ljava/util/concurrent/atomic/AtomicInteger;)Landroid/graphics/Bitmap;
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    add-int/2addr v0, p2

    .line 16
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    add-int/2addr v1, p2

    .line 21
    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 22
    .line 23
    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->E1:Landroid/graphics/Canvas;

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 30
    .line 31
    .line 32
    invoke-static {p1, v1, p2}, Lcom/anagh/openliquid/internal/Workspace;->J0(Landroid/view/View;Landroid/graphics/Canvas;I)V

    .line 33
    .line 34
    .line 35
    const/4 p1, 0x0

    .line 36
    invoke-virtual {v1, p1}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V

    .line 37
    .line 38
    .line 39
    return-object v0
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

.method public final I0(Landroid/view/View;JLcom/anagh/openliquid/internal/CellLayout;[IFZLcom/anagh/openliquid/internal/o0;Lcom/anagh/openliquid/internal/n3;)Z
    .locals 20

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v2, p4

    .line 4
    .line 5
    invoke-static/range {p1 .. p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    invoke-static/range {p8 .. p8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    invoke-static/range {p9 .. p9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    iget v1, v0, Lcom/anagh/openliquid/internal/Workspace;->D1:F

    .line 18
    .line 19
    const/4 v9, 0x0

    .line 20
    cmpl-float v1, p6, v1

    .line 21
    .line 22
    if-lez v1, :cond_0

    .line 23
    .line 24
    goto/16 :goto_1

    .line 25
    .line 26
    :cond_0
    aget v1, p5, v9

    .line 27
    .line 28
    const/4 v10, 0x1

    .line 29
    aget v3, p5, v10

    .line 30
    .line 31
    iget-object v4, v2, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 32
    .line 33
    invoke-virtual {v4, v1, v3}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 34
    .line 35
    .line 36
    move-result-object v11

    .line 37
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 38
    .line 39
    if-eqz v1, :cond_1

    .line 40
    .line 41
    iget-object v1, v1, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 42
    .line 43
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->U0(Landroid/view/View;)Lcom/anagh/openliquid/internal/CellLayout;

    .line 44
    .line 45
    .line 46
    move-result-object v1

    .line 47
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 48
    .line 49
    iget v4, v3, Lcom/anagh/openliquid/internal/J;->b:I

    .line 50
    .line 51
    aget v5, p5, v9

    .line 52
    .line 53
    if-ne v4, v5, :cond_1

    .line 54
    .line 55
    iget v3, v3, Lcom/anagh/openliquid/internal/J;->c:I

    .line 56
    .line 57
    aget v4, p5, v10

    .line 58
    .line 59
    if-ne v3, v4, :cond_1

    .line 60
    .line 61
    if-ne v1, v2, :cond_1

    .line 62
    .line 63
    const/4 v1, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    const/4 v1, 0x0

    .line 66
    :goto_0
    if-eqz v11, :cond_5

    .line 67
    .line 68
    if-nez v1, :cond_5

    .line 69
    .line 70
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/Workspace;->B1:Z

    .line 71
    .line 72
    if-nez v1, :cond_2

    .line 73
    .line 74
    goto/16 :goto_1

    .line 75
    .line 76
    :cond_2
    iput-boolean v9, v0, Lcom/anagh/openliquid/internal/Workspace;->B1:Z

    .line 77
    .line 78
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/Workspace;->R0(Lcom/anagh/openliquid/internal/CellLayout;)J

    .line 79
    .line 80
    .line 81
    move-result-wide v5

    .line 82
    invoke-virtual {v11}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object v1

    .line 86
    instance-of v1, v1, Lcom/anagh/openliquid/internal/W2;

    .line 87
    .line 88
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v3

    .line 92
    instance-of v3, v3, Lcom/anagh/openliquid/internal/W2;

    .line 93
    .line 94
    if-eqz v1, :cond_5

    .line 95
    .line 96
    if-eqz v3, :cond_5

    .line 97
    .line 98
    invoke-virtual/range {p1 .. p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    move-object v13, v1

    .line 103
    check-cast v13, Lcom/anagh/openliquid/internal/W2;

    .line 104
    .line 105
    invoke-virtual {v11}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v1

    .line 109
    move-object v12, v1

    .line 110
    check-cast v12, Lcom/anagh/openliquid/internal/W2;

    .line 111
    .line 112
    if-nez p7, :cond_3

    .line 113
    .line 114
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 115
    .line 116
    iget-object v1, v1, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->U0(Landroid/view/View;)Lcom/anagh/openliquid/internal/CellLayout;

    .line 119
    .line 120
    .line 121
    move-result-object v1

    .line 122
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 123
    .line 124
    iget-object v3, v3, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 125
    .line 126
    invoke-virtual {v1, v3}, Lcom/anagh/openliquid/internal/CellLayout;->removeView(Landroid/view/View;)V

    .line 127
    .line 128
    .line 129
    :cond_3
    new-instance v15, Landroid/graphics/Rect;

    .line 130
    .line 131
    invoke-direct {v15}, Landroid/graphics/Rect;-><init>()V

    .line 132
    .line 133
    .line 134
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 135
    .line 136
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-virtual {v1, v11, v15}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F

    .line 141
    .line 142
    .line 143
    move-result v16

    .line 144
    invoke-virtual {v2, v11}, Lcom/anagh/openliquid/internal/CellLayout;->removeView(Landroid/view/View;)V

    .line 145
    .line 146
    .line 147
    aget v7, p5, v9

    .line 148
    .line 149
    aget v8, p5, v10

    .line 150
    .line 151
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 152
    .line 153
    move-wide/from16 v3, p2

    .line 154
    .line 155
    invoke-virtual/range {v1 .. v8}, Lcom/anagh/openliquid/internal/Launcher;->addFolder(Lcom/anagh/openliquid/internal/CellLayout;JJII)Lcom/anagh/openliquid/internal/FolderIcon;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    const/4 v2, -0x1

    .line 160
    iput v2, v12, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 161
    .line 162
    iput v2, v12, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 163
    .line 164
    iput v2, v13, Lcom/anagh/openliquid/internal/i1;->o:I

    .line 165
    .line 166
    iput v2, v13, Lcom/anagh/openliquid/internal/i1;->p:I

    .line 167
    .line 168
    if-eqz p8, :cond_4

    .line 169
    .line 170
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 174
    .line 175
    .line 176
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 177
    .line 178
    .line 179
    invoke-static {v13}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    invoke-static/range {p8 .. p8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    invoke-static {v15}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 186
    .line 187
    .line 188
    invoke-static/range {p9 .. p9}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 189
    .line 190
    .line 191
    move-object v2, v11

    .line 192
    check-cast v2, Lcom/anagh/openliquid/internal/BubbleTextView;

    .line 193
    .line 194
    invoke-static {v2}, Lcom/anagh/openliquid/internal/FolderIcon;->n0(Lcom/anagh/openliquid/internal/BubbleTextView;)Landroid/graphics/drawable/Drawable;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    .line 199
    .line 200
    .line 201
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 202
    .line 203
    .line 204
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/FolderIcon;->j0()V

    .line 205
    .line 206
    .line 207
    const/4 v3, 0x0

    .line 208
    const/16 v4, 0x15e

    .line 209
    .line 210
    invoke-virtual {v1, v2, v4, v9, v3}, Lcom/anagh/openliquid/internal/FolderIcon;->i0(Landroid/graphics/drawable/Drawable;IZLcom/anagh/openliquid/internal/B0;)V

    .line 211
    .line 212
    .line 213
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    iget-object v2, v1, Lcom/anagh/openliquid/internal/FolderIcon;->S0:Lcom/anagh/openliquid/internal/P0;

    .line 217
    .line 218
    invoke-virtual {v2, v12}, Lcom/anagh/openliquid/internal/P0;->f(Lcom/anagh/openliquid/internal/W2;)V

    .line 219
    .line 220
    .line 221
    const/16 v17, 0x1

    .line 222
    .line 223
    const/16 v19, 0x0

    .line 224
    .line 225
    move-object/from16 v14, p8

    .line 226
    .line 227
    move-object/from16 v18, p9

    .line 228
    .line 229
    move-object v12, v1

    .line 230
    invoke-virtual/range {v12 .. v19}, Lcom/anagh/openliquid/internal/FolderIcon;->p0(Lcom/anagh/openliquid/internal/W2;Lcom/anagh/openliquid/internal/o0;Landroid/graphics/Rect;FILcom/anagh/openliquid/internal/n3;Lcom/anagh/openliquid/internal/p0;)V

    .line 231
    .line 232
    .line 233
    return v10

    .line 234
    :cond_4
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 235
    .line 236
    .line 237
    invoke-static {v12}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 238
    .line 239
    .line 240
    iget-object v2, v1, Lcom/anagh/openliquid/internal/FolderIcon;->S0:Lcom/anagh/openliquid/internal/P0;

    .line 241
    .line 242
    invoke-virtual {v2, v12}, Lcom/anagh/openliquid/internal/P0;->f(Lcom/anagh/openliquid/internal/W2;)V

    .line 243
    .line 244
    .line 245
    invoke-static {v13}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 246
    .line 247
    .line 248
    iget-object v1, v1, Lcom/anagh/openliquid/internal/FolderIcon;->S0:Lcom/anagh/openliquid/internal/P0;

    .line 249
    .line 250
    invoke-virtual {v1, v13}, Lcom/anagh/openliquid/internal/P0;->f(Lcom/anagh/openliquid/internal/W2;)V

    .line 251
    .line 252
    .line 253
    return v10

    .line 254
    :cond_5
    :goto_1
    return v9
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
.end method

.method public final K([I)V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getFirstNormalPageIndex()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getLastNormalPageIndex()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    const/4 v3, 0x1

    .line 14
    sub-int/2addr v2, v3

    .line 15
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    aput v0, p1, v2

    .line 25
    .line 26
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    sub-int/2addr v2, v3

    .line 31
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    aput v0, p1, v3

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
.end method

.method public final K0(II)V
    .locals 3

    .line 1
    if-le p1, p2, :cond_0

    .line 2
    .line 3
    move v2, p2

    .line 4
    move p2, p1

    .line 5
    move p1, v2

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
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result p1

    .line 15
    const/4 v1, 0x1

    .line 16
    sub-int/2addr v0, v1

    .line 17
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 18
    .line 19
    .line 20
    move-result p2

    .line 21
    :goto_0
    if-gt p1, p2, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 28
    .line 29
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/CellLayout;->setChildrenDrawnWithCacheEnabled(Z)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/CellLayout;->setChildrenDrawingCacheEnabled(Z)V

    .line 33
    .line 34
    .line 35
    add-int/lit8 p1, p1, 0x1

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-void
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

.method public final L0(II)V
    .locals 7

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->p1:Z

    .line 2
    .line 3
    if-eqz v0, :cond_4

    .line 4
    .line 5
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 6
    .line 7
    if-nez v0, :cond_4

    .line 8
    .line 9
    invoke-static {}, Lw3/M;->K()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_4

    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-ne p1, p2, :cond_1

    .line 20
    .line 21
    add-int/lit8 v1, v0, -0x1

    .line 22
    .line 23
    if-ge p2, v1, :cond_0

    .line 24
    .line 25
    add-int/lit8 p2, p2, 0x1

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    if-lez p1, :cond_1

    .line 29
    .line 30
    add-int/lit8 p1, p1, -0x1

    .line 31
    .line 32
    :cond_1
    :goto_0
    iget v1, p0, Lcom/anagh/openliquid/internal/Workspace;->E0:I

    .line 33
    .line 34
    if-ne p1, v1, :cond_2

    .line 35
    .line 36
    iget v1, p0, Lcom/anagh/openliquid/internal/Workspace;->F0:I

    .line 37
    .line 38
    if-ne p2, v1, :cond_2

    .line 39
    .line 40
    iget v1, p0, Lcom/anagh/openliquid/internal/Workspace;->G0:I

    .line 41
    .line 42
    if-ne v0, v1, :cond_2

    .line 43
    .line 44
    goto :goto_3

    .line 45
    :cond_2
    iput p1, p0, Lcom/anagh/openliquid/internal/Workspace;->E0:I

    .line 46
    .line 47
    iput p2, p0, Lcom/anagh/openliquid/internal/Workspace;->F0:I

    .line 48
    .line 49
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->G0:I

    .line 50
    .line 51
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 52
    .line 53
    const-wide/16 v2, -0x12d

    .line 54
    .line 55
    invoke-virtual {v1, v2, v3}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 60
    .line 61
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 62
    .line 63
    const-wide/16 v3, -0x12e

    .line 64
    .line 65
    invoke-virtual {v2, v3, v4}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    check-cast v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 70
    .line 71
    const/4 v3, 0x0

    .line 72
    const/4 v4, 0x0

    .line 73
    :goto_1
    if-ge v4, v0, :cond_4

    .line 74
    .line 75
    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v5

    .line 79
    check-cast v5, Lcom/anagh/openliquid/internal/CellLayout;

    .line 80
    .line 81
    if-eq v5, v1, :cond_3

    .line 82
    .line 83
    if-eq v5, v2, :cond_3

    .line 84
    .line 85
    if-gt p1, v4, :cond_3

    .line 86
    .line 87
    if-gt v4, p2, :cond_3

    .line 88
    .line 89
    invoke-virtual {p0, v5}, Lcom/anagh/openliquid/internal/Workspace;->l0(Landroid/view/View;)Z

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    if-eqz v6, :cond_3

    .line 94
    .line 95
    const/4 v6, 0x1

    .line 96
    goto :goto_2

    .line 97
    :cond_3
    const/4 v6, 0x0

    .line 98
    :goto_2
    invoke-virtual {v5, v6}, Lcom/anagh/openliquid/internal/CellLayout;->o(Z)V

    .line 99
    .line 100
    .line 101
    add-int/lit8 v4, v4, 0x1

    .line 102
    .line 103
    goto :goto_1

    .line 104
    :cond_4
    :goto_3
    return-void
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

.method public final M0(Lcom/anagh/openliquid/internal/i1;Z)[I
    .locals 9

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x2

    .line 5
    new-array v0, v0, [I

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getFirstNormalPageIndex()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    if-ltz v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    if-ge v1, v2, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 24
    .line 25
    :goto_0
    move-object v2, v1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const/4 v1, 0x0

    .line 28
    goto :goto_0

    .line 29
    :goto_1
    const/4 v1, 0x1

    .line 30
    const/4 v8, 0x0

    .line 31
    if-eqz v2, :cond_2

    .line 32
    .line 33
    iget v5, p1, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 34
    .line 35
    iget v6, p1, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 36
    .line 37
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    new-instance v7, Landroid/graphics/Rect;

    .line 41
    .line 42
    invoke-direct {v7}, Landroid/graphics/Rect;-><init>()V

    .line 43
    .line 44
    .line 45
    const/4 v3, 0x0

    .line 46
    const/4 v4, 0x0

    .line 47
    invoke-virtual/range {v2 .. v7}, Lcom/anagh/openliquid/internal/CellLayout;->g(IIIILandroid/graphics/Rect;)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {v7}, Landroid/graphics/Rect;->width()I

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    aput p1, v0, v8

    .line 55
    .line 56
    invoke-virtual {v7}, Landroid/graphics/Rect;->height()I

    .line 57
    .line 58
    .line 59
    move-result p1

    .line 60
    aput p1, v0, v1

    .line 61
    .line 62
    if-eqz p2, :cond_1

    .line 63
    .line 64
    aget p2, v0, v8

    .line 65
    .line 66
    iget v2, p0, Lcom/anagh/openliquid/internal/Workspace;->l1:F

    .line 67
    .line 68
    float-to-int v2, v2

    .line 69
    mul-int p2, p2, v2

    .line 70
    .line 71
    aput p2, v0, v8

    .line 72
    .line 73
    mul-int p1, p1, v2

    .line 74
    .line 75
    aput p1, v0, v1

    .line 76
    .line 77
    :cond_1
    return-object v0

    .line 78
    :cond_2
    const p1, 0x7fffffff

    .line 79
    .line 80
    .line 81
    aput p1, v0, v8

    .line 82
    .line 83
    aput p1, v0, v1

    .line 84
    .line 85
    return-object v0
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

.method public final N(I)Lcom/bumptech/glide/manager/e;
    .locals 4

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 2
    .line 3
    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, -0xc9

    .line 6
    .line 7
    cmp-long p1, v0, v2

    .line 8
    .line 9
    if-nez p1, :cond_0

    .line 10
    .line 11
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 12
    .line 13
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumRightCustomPages()I

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    add-int/2addr v1, v0

    .line 26
    sub-int/2addr p1, v1

    .line 27
    const/4 v0, 0x1

    .line 28
    if-le p1, v0, :cond_0

    .line 29
    .line 30
    new-instance p1, Lcom/bumptech/glide/manager/e;

    .line 31
    .line 32
    const/4 v0, 0x3

    .line 33
    invoke-direct {p1, v0}, Lcom/bumptech/glide/manager/e;-><init>(I)V

    .line 34
    .line 35
    .line 36
    return-object p1

    .line 37
    :cond_0
    new-instance p1, Lcom/bumptech/glide/manager/e;

    .line 38
    .line 39
    const/4 v0, 0x3

    .line 40
    invoke-direct {p1, v0}, Lcom/bumptech/glide/manager/e;-><init>(I)V

    .line 41
    .line 42
    .line 43
    return-object p1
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
.end method

.method public final N0(IZLjava/lang/Runnable;)V
    .locals 7

    .line 1
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    const/4 v1, 0x1

    .line 6
    new-array v2, v1, [F

    .line 7
    .line 8
    const/4 v3, 0x0

    .line 9
    aput v0, v2, v3

    .line 10
    .line 11
    const-string v4, "alpha"

    .line 12
    .line 13
    invoke-static {v4, v2}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    const-string v4, "backgroundAlpha"

    .line 18
    .line 19
    new-array v5, v1, [F

    .line 20
    .line 21
    aput v0, v5, v3

    .line 22
    .line 23
    invoke-static {v4, v5}, Landroid/animation/PropertyValuesHolder;->ofFloat(Ljava/lang/String;[F)Landroid/animation/PropertyValuesHolder;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 28
    .line 29
    const-wide/16 v5, -0xc9

    .line 30
    .line 31
    invoke-virtual {v4, v5, v6}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v4

    .line 35
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 36
    .line 37
    new-instance v5, Lcom/anagh/openliquid/internal/D1;

    .line 38
    .line 39
    invoke-direct {v5, p0, v4, p2}, Lcom/anagh/openliquid/internal/D1;-><init>(Lcom/anagh/openliquid/internal/Workspace;Lcom/anagh/openliquid/internal/CellLayout;Z)V

    .line 40
    .line 41
    .line 42
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->J0:Lcom/anagh/openliquid/internal/D1;

    .line 43
    .line 44
    const/4 p2, 0x2

    .line 45
    new-array p2, p2, [Landroid/animation/PropertyValuesHolder;

    .line 46
    .line 47
    aput-object v2, p2, v3

    .line 48
    .line 49
    aput-object v0, p2, v1

    .line 50
    .line 51
    invoke-static {v4, p2}, Landroid/animation/ObjectAnimator;->ofPropertyValuesHolder(Ljava/lang/Object;[Landroid/animation/PropertyValuesHolder;)Landroid/animation/ObjectAnimator;

    .line 52
    .line 53
    .line 54
    move-result-object p2

    .line 55
    const/16 v0, 0x96

    .line 56
    .line 57
    int-to-long v0, v0

    .line 58
    invoke-virtual {p2, v0, v1}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    .line 59
    .line 60
    .line 61
    int-to-long v0, p1

    .line 62
    invoke-virtual {p2, v0, v1}, Landroid/animation/Animator;->setStartDelay(J)V

    .line 63
    .line 64
    .line 65
    new-instance p1, LB0/k;

    .line 66
    .line 67
    const/4 v0, 0x6

    .line 68
    invoke-direct {p1, v0, p0, p3}, LB0/k;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2, p1}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p2}, Landroid/animation/ObjectAnimator;->start()V

    .line 75
    .line 76
    .line 77
    return-void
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

.method public final Q0(Lcom/anagh/openliquid/internal/r3;)Landroid/view/View;
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    new-array v0, v0, [Landroid/view/View;

    .line 6
    .line 7
    new-instance v1, Lcom/anagh/openliquid/internal/P2;

    .line 8
    .line 9
    const/4 v2, 0x7

    .line 10
    invoke-direct {v1, v2, p1, v0}, Lcom/anagh/openliquid/internal/P2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    const/4 p1, 0x0

    .line 14
    invoke-virtual {p0, p1, v1}, Lcom/anagh/openliquid/internal/Workspace;->h1(ZLcom/anagh/openliquid/internal/r3;)V

    .line 15
    .line 16
    .line 17
    aget-object p1, v0, p1

    .line 18
    .line 19
    return-object p1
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

.method public final R0(Lcom/anagh/openliquid/internal/CellLayout;)J
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/util/LongSparseArray;->indexOfValue(Ljava/lang/Object;)I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    const/4 v1, -0x1

    .line 11
    if-eq p1, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0, p1}, Landroid/util/LongSparseArray;->keyAt(I)J

    .line 14
    .line 15
    .line 16
    move-result-wide v0

    .line 17
    return-wide v0

    .line 18
    :cond_0
    const-wide/16 v0, -0x1

    .line 19
    .line 20
    return-wide v0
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

.method public final S0(I)Ljava/lang/String;
    .locals 6

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 11
    .line 12
    .line 13
    move-result v3

    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumRightCustomPages()I

    .line 15
    .line 16
    .line 17
    move-result v4

    .line 18
    add-int/2addr v4, v3

    .line 19
    sub-int/2addr v2, v4

    .line 20
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 21
    .line 22
    const-wide/16 v4, -0xc9

    .line 23
    .line 24
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    if-ltz v3, :cond_1

    .line 33
    .line 34
    if-le v2, v0, :cond_1

    .line 35
    .line 36
    if-ne p1, v3, :cond_0

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 39
    .line 40
    .line 41
    move-result-object p1

    .line 42
    const v0, 0x7f1202e7

    .line 43
    .line 44
    .line 45
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_0
    add-int/lit8 v2, v2, -0x1

    .line 51
    .line 52
    :cond_1
    if-gtz v2, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    const v0, 0x7f120039

    .line 59
    .line 60
    .line 61
    invoke-virtual {p1, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object p1

    .line 65
    return-object p1

    .line 66
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 67
    .line 68
    .line 69
    move-result-object v3

    .line 70
    add-int/2addr p1, v0

    .line 71
    sub-int/2addr p1, v1

    .line 72
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    const/4 v2, 0x2

    .line 81
    new-array v2, v2, [Ljava/lang/Object;

    .line 82
    .line 83
    const/4 v4, 0x0

    .line 84
    aput-object p1, v2, v4

    .line 85
    .line 86
    aput-object v1, v2, v0

    .line 87
    .line 88
    const p1, 0x7f1202e8

    .line 89
    .line 90
    .line 91
    invoke-virtual {v3, p1, v2}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    .line 92
    .line 93
    .line 94
    move-result-object p1

    .line 95
    return-object p1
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

.method public final T0(J)I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroid/view/View;

    .line 8
    .line 9
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 10
    .line 11
    .line 12
    move-result p1

    .line 13
    return p1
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

.method public final U0(Landroid/view/View;)Lcom/anagh/openliquid/internal/CellLayout;
    .locals 6

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getWorkspaceAndHotseatCellLayouts()Ljava/util/ArrayList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    :cond_0
    if-ge v2, v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    add-int/lit8 v2, v2, 0x1

    .line 20
    .line 21
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 22
    .line 23
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    invoke-virtual {v4, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 28
    .line 29
    .line 30
    move-result v4

    .line 31
    const/4 v5, -0x1

    .line 32
    if-le v4, v5, :cond_0

    .line 33
    .line 34
    return-object v3

    .line 35
    :cond_1
    const/4 p1, 0x0

    .line 36
    return-object p1
    .line 37
    .line 38
    .line 39
.end method

.method public final V0(I)J
    .locals 2

    .line 1
    if-ltz p1, :cond_0

    .line 2
    .line 3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    if-ge p1, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    check-cast p1, Ljava/lang/Long;

    .line 16
    .line 17
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 18
    .line 19
    .line 20
    move-result-wide v0

    .line 21
    return-wide v0

    .line 22
    :cond_0
    const-wide/16 v0, -0x1

    .line 23
    .line 24
    return-wide v0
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

.method public final W()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/O2;->b0:Lcom/anagh/openliquid/internal/N2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/O2;->M(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    invoke-interface {v0, v1, v2}, Lcom/anagh/openliquid/internal/N2;->onPageSwitch(Landroid/view/View;I)V

    .line 18
    .line 19
    .line 20
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/O2;->h0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 21
    .line 22
    if-eqz v0, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getPageIndicatorDescription()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->p0:Z

    .line 32
    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    iget-object v0, p0, Lcom/anagh/openliquid/internal/O2;->h0:Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 36
    .line 37
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 38
    .line 39
    .line 40
    move-result v1

    .line 41
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->setActiveMarker(I)V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Y0()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    const/4 v2, 0x1

    .line 53
    const/4 v3, 0x0

    .line 54
    if-eqz v1, :cond_2

    .line 55
    .line 56
    const-wide/16 v4, -0x12d

    .line 57
    .line 58
    invoke-virtual {p0, v4, v5}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 59
    .line 60
    .line 61
    move-result v1

    .line 62
    if-ne v0, v1, :cond_2

    .line 63
    .line 64
    const/4 v1, 0x1

    .line 65
    goto :goto_0

    .line 66
    :cond_2
    const/4 v1, 0x0

    .line 67
    :goto_0
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/Workspace;->T0:Z

    .line 68
    .line 69
    if-eq v1, v4, :cond_4

    .line 70
    .line 71
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->T0:Z

    .line 72
    .line 73
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 74
    .line 75
    if-eqz v4, :cond_4

    .line 76
    .line 77
    if-eqz v1, :cond_3

    .line 78
    .line 79
    invoke-interface {v4, v3}, Lcom/anagh/openliquid/internal/N1;->g(Z)V

    .line 80
    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_3
    invoke-interface {v4}, Lcom/anagh/openliquid/internal/N1;->i()V

    .line 84
    .line 85
    .line 86
    :cond_4
    :goto_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 87
    .line 88
    .line 89
    move-result v1

    .line 90
    if-eqz v1, :cond_5

    .line 91
    .line 92
    const-wide/16 v4, -0x12e

    .line 93
    .line 94
    invoke-virtual {p0, v4, v5}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    if-ne v0, v1, :cond_5

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_5
    const/4 v2, 0x0

    .line 102
    :goto_2
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->U0:Z

    .line 103
    .line 104
    if-eq v2, v0, :cond_7

    .line 105
    .line 106
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/Workspace;->U0:Z

    .line 107
    .line 108
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 109
    .line 110
    if-eqz v0, :cond_7

    .line 111
    .line 112
    if-eqz v2, :cond_6

    .line 113
    .line 114
    invoke-interface {v0, v3}, Lcom/anagh/openliquid/internal/N1;->g(Z)V

    .line 115
    .line 116
    .line 117
    return-void

    .line 118
    :cond_6
    invoke-interface {v0}, Lcom/anagh/openliquid/internal/N1;->i()V

    .line 119
    .line 120
    .line 121
    :cond_7
    return-void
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

.method public final W0(J)Lcom/anagh/openliquid/internal/CellLayout;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 8
    .line 9
    return-object p1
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

.method public final X()V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->p0:Z

    .line 3
    .line 4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->isWorkspaceLoading()Z

    .line 7
    .line 8
    .line 9
    move-result v2

    .line 10
    if-eqz v2, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    :goto_0
    if-ge v0, v3, :cond_1

    .line 23
    .line 24
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 29
    .line 30
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/Workspace;->R0(Lcom/anagh/openliquid/internal/CellLayout;)J

    .line 31
    .line 32
    .line 33
    move-result-wide v4

    .line 34
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 35
    .line 36
    .line 37
    move-result-object v4

    .line 38
    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    add-int/lit8 v0, v0, 0x1

    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->x1()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getModel()Lcom/anagh/openliquid/internal/LauncherModel;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    .line 53
    .line 54
    invoke-static {v1, v2}, Lcom/anagh/openliquid/internal/LauncherModel;->I(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 55
    .line 56
    .line 57
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->y0:Landroid/animation/LayoutTransition;

    .line 58
    .line 59
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setLayoutTransition(Landroid/animation/LayoutTransition;)V

    .line 60
    .line 61
    .line 62
    return-void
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

.method public final X0(I)Lcom/anagh/openliquid/internal/a2;
    .locals 13

    .line 1
    const/4 v0, 0x0

    .line 2
    if-gtz p1, :cond_0

    .line 3
    .line 4
    return-object v0

    .line 5
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    const/4 v3, 0x0

    .line 11
    :goto_0
    if-ge v3, v1, :cond_4

    .line 12
    .line 13
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    instance-of v5, v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 18
    .line 19
    if-eqz v5, :cond_3

    .line 20
    .line 21
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 22
    .line 23
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 24
    .line 25
    .line 26
    move-result-object v4

    .line 27
    if-eqz v4, :cond_3

    .line 28
    .line 29
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 30
    .line 31
    .line 32
    move-result v5

    .line 33
    const/4 v6, 0x0

    .line 34
    :goto_1
    if-ge v6, v5, :cond_3

    .line 35
    .line 36
    invoke-virtual {v4, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 37
    .line 38
    .line 39
    move-result-object v7

    .line 40
    instance-of v8, v7, Lcom/anagh/openliquid/internal/a2;

    .line 41
    .line 42
    if-eqz v8, :cond_2

    .line 43
    .line 44
    move-object v8, v7

    .line 45
    check-cast v8, Lcom/anagh/openliquid/internal/a2;

    .line 46
    .line 47
    invoke-virtual {v7}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v7

    .line 51
    instance-of v9, v7, Lcom/anagh/openliquid/internal/b2;

    .line 52
    .line 53
    if-eqz v9, :cond_2

    .line 54
    .line 55
    check-cast v7, Lcom/anagh/openliquid/internal/b2;

    .line 56
    .line 57
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/b2;->g()Z

    .line 58
    .line 59
    .line 60
    move-result v9

    .line 61
    if-nez v9, :cond_1

    .line 62
    .line 63
    iget v9, v7, Lcom/anagh/openliquid/internal/b2;->B:I

    .line 64
    .line 65
    if-ne v9, p1, :cond_1

    .line 66
    .line 67
    return-object v8

    .line 68
    :cond_1
    if-nez v0, :cond_2

    .line 69
    .line 70
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/b2;->g()Z

    .line 71
    .line 72
    .line 73
    move-result v9

    .line 74
    if-eqz v9, :cond_2

    .line 75
    .line 76
    iget-wide v9, v7, Lcom/anagh/openliquid/internal/i1;->k:J

    .line 77
    .line 78
    int-to-long v11, p1

    .line 79
    cmp-long v7, v9, v11

    .line 80
    .line 81
    if-nez v7, :cond_2

    .line 82
    .line 83
    move-object v0, v8

    .line 84
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 85
    .line 86
    goto :goto_1

    .line 87
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :cond_4
    return-object v0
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

.method public final Y()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isHardwareAccelerated()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->v1(Z)V

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/O2;->v:I

    .line 13
    .line 14
    const/4 v1, -0x1

    .line 15
    if-eq v0, v1, :cond_1

    .line 16
    .line 17
    iget v1, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 18
    .line 19
    invoke-virtual {p0, v1, v0}, Lcom/anagh/openliquid/internal/Workspace;->K0(II)V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    iget v0, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 24
    .line 25
    add-int/lit8 v1, v0, -0x1

    .line 26
    .line 27
    add-int/lit8 v0, v0, 0x1

    .line 28
    .line 29
    invoke-virtual {p0, v1, v0}, Lcom/anagh/openliquid/internal/Workspace;->K0(II)V

    .line 30
    .line 31
    .line 32
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_2

    .line 37
    .line 38
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->k0()V

    .line 43
    .line 44
    .line 45
    :cond_2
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

.method public final Y0()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 2
    .line 3
    const-wide/16 v1, -0x12d

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lw3/Q;->e(J)Z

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

.method public final Z()V
    .locals 7

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->d0:Z

    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->isHardwareAccelerated()Z

    .line 5
    .line 6
    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->v1(Z)V

    .line 11
    .line 12
    .line 13
    goto :goto_1

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 15
    .line 16
    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-ge v2, v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v3

    .line 25
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 26
    .line 27
    invoke-virtual {v3, v0}, Lcom/anagh/openliquid/internal/CellLayout;->setChildrenDrawnWithCacheEnabled(Z)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->isHardwareAccelerated()Z

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    if-nez v4, :cond_1

    .line 35
    .line 36
    invoke-virtual {v3, v0}, Lcom/anagh/openliquid/internal/CellLayout;->setChildrenDrawingCacheEnabled(Z)V

    .line 37
    .line 38
    .line 39
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    :goto_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->d1:Lcom/anagh/openliquid/internal/d0;

    .line 43
    .line 44
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/d0;->f:Z

    .line 45
    .line 46
    if-eqz v1, :cond_3

    .line 47
    .line 48
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 49
    .line 50
    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_3

    .line 53
    .line 54
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->d1:Lcom/anagh/openliquid/internal/d0;

    .line 55
    .line 56
    iget-object v2, v1, Lcom/anagh/openliquid/internal/d0;->v:[I

    .line 57
    .line 58
    aget v3, v2, v0

    .line 59
    .line 60
    const/4 v4, 0x1

    .line 61
    aget v2, v2, v4

    .line 62
    .line 63
    iget-object v5, v1, Lcom/anagh/openliquid/internal/d0;->d:[I

    .line 64
    .line 65
    invoke-virtual {v1, v3, v2, v5}, Lcom/anagh/openliquid/internal/d0;->g(II[I)Lcom/anagh/openliquid/internal/q0;

    .line 66
    .line 67
    .line 68
    move-result-object v2

    .line 69
    iget-object v3, v1, Lcom/anagh/openliquid/internal/d0;->k:Lcom/anagh/openliquid/internal/p0;

    .line 70
    .line 71
    aget v6, v5, v0

    .line 72
    .line 73
    iput v6, v3, Lcom/anagh/openliquid/internal/p0;->a:I

    .line 74
    .line 75
    aget v4, v5, v4

    .line 76
    .line 77
    iput v4, v3, Lcom/anagh/openliquid/internal/p0;->b:I

    .line 78
    .line 79
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/d0;->c(Lcom/anagh/openliquid/internal/q0;)V

    .line 80
    .line 81
    .line 82
    :cond_3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->w1:LF1/c;

    .line 83
    .line 84
    if-eqz v1, :cond_4

    .line 85
    .line 86
    invoke-virtual {v1}, LF1/c;->run()V

    .line 87
    .line 88
    .line 89
    const/4 v1, 0x0

    .line 90
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->w1:LF1/c;

    .line 91
    .line 92
    :cond_4
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->q1:Z

    .line 93
    .line 94
    if-eqz v1, :cond_5

    .line 95
    .line 96
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->t1()V

    .line 97
    .line 98
    .line 99
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->q1:Z

    .line 100
    .line 101
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 102
    .line 103
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-nez v0, :cond_6

    .line 108
    .line 109
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    if-eqz v0, :cond_6

    .line 114
    .line 115
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    iget-object v1, v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->d1:Lcom/anagh/openliquid/internal/x1;

    .line 120
    .line 121
    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 122
    .line 123
    .line 124
    const-wide/16 v2, 0x559

    .line 125
    .line 126
    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postOnAnimationDelayed(Ljava/lang/Runnable;J)V

    .line 127
    .line 128
    .line 129
    :cond_6
    const/4 v0, 0x0

    .line 130
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->w1(F)V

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

.method public final Z0()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 2
    .line 3
    const-wide/16 v1, -0x12e

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lw3/Q;->e(J)Z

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

.method public final a0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final a1()Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumRightCustomPages()I

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    add-int/2addr v2, v1

    .line 14
    sub-int/2addr v0, v2

    .line 15
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 16
    .line 17
    const-wide/16 v2, -0xc9

    .line 18
    .line 19
    invoke-virtual {v1, v2, v3}, Lw3/Q;->e(J)Z

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    if-le v0, v1, :cond_0

    .line 27
    .line 28
    return v1

    .line 29
    :cond_0
    const/4 v0, 0x0

    .line 30
    return v0
    .line 31
    .line 32
    .line 33
.end method

.method public final addFocusables(Ljava/util/ArrayList;II)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isAppsViewVisible()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, p1, p2}, Landroid/view/View;->addFocusables(Ljava/util/ArrayList;I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_0
    invoke-super {p0, p1, p2, p3}, Lcom/anagh/openliquid/internal/O2;->addFocusables(Ljava/util/ArrayList;II)V

    .line 23
    .line 24
    .line 25
    :cond_1
    return-void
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

.method public final announceForAccessibility(Ljava/lang/CharSequence;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isAppsViewVisible()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->announceForAccessibility(Ljava/lang/CharSequence;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    return-void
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

.method public final b(Lcom/anagh/openliquid/internal/p0;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Workspace;->B1:Z

    .line 6
    .line 7
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Workspace;->C1:Z

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->a1:Lcom/anagh/openliquid/internal/CellLayout;

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getCurrentDropLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDropLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDragOverlappingLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 23
    .line 24
    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 29
    .line 30
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/DragLayer;->showPageHints()V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-void
    .line 38
    .line 39
.end method

.method public final b0()V
    .locals 0

    .line 1
    return-void
.end method

.method public final b1(IJ)V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 2
    .line 3
    invoke-virtual {v0, p2, p3}, Lw3/Q;->e(J)Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-nez v1, :cond_4

    .line 8
    .line 9
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 10
    .line 11
    invoke-virtual {v1}, Landroid/app/Activity;->getLayoutInflater()Landroid/view/LayoutInflater;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    const v3, 0x7f0d0141

    .line 16
    .line 17
    .line 18
    const/4 v4, 0x0

    .line 19
    invoke-virtual {v2, v3, p0, v4}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    check-cast v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 24
    .line 25
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Workspace;->N0:Lcom/anagh/openliquid/internal/b0;

    .line 26
    .line 27
    iget v5, v3, Lcom/anagh/openliquid/internal/b0;->F:I

    .line 28
    .line 29
    if-lez v5, :cond_0

    .line 30
    .line 31
    goto :goto_0

    .line 32
    :cond_0
    iget v5, v3, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 33
    .line 34
    :goto_0
    iget-boolean v6, v3, Lcom/anagh/openliquid/internal/b0;->h:Z

    .line 35
    .line 36
    if-nez v6, :cond_2

    .line 37
    .line 38
    iget-boolean v6, v3, Lcom/anagh/openliquid/internal/b0;->d:Z

    .line 39
    .line 40
    if-eqz v6, :cond_1

    .line 41
    .line 42
    goto :goto_1

    .line 43
    :cond_1
    const/4 v3, 0x0

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    :goto_1
    iget v3, v3, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 46
    .line 47
    :goto_2
    invoke-virtual {v2, v5, v3, v5, v4}, Landroid/view/View;->setPadding(IIII)V

    .line 48
    .line 49
    .line 50
    iget-object v3, p0, Lcom/anagh/openliquid/internal/O2;->R:Landroid/view/View$OnLongClickListener;

    .line 51
    .line 52
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v2, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {v2, v4}, Landroid/view/View;->setSoundEffectsEnabled(Z)V

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, p2, p3, v2}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 65
    .line 66
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 67
    .line 68
    .line 69
    move-result-object p2

    .line 70
    invoke-virtual {v0, p1, p2}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    .line 71
    .line 72
    .line 73
    invoke-virtual {p0, v2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;I)V

    .line 74
    .line 75
    .line 76
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    iget-object p1, p1, Lcom/anagh/openliquid/internal/T1;->f:Lg3/d;

    .line 81
    .line 82
    if-eqz p1, :cond_3

    .line 83
    .line 84
    iget-object p1, p1, Lg3/d;->m:LG/d;

    .line 85
    .line 86
    if-eqz p1, :cond_3

    .line 87
    .line 88
    const/4 p1, 0x1

    .line 89
    const/4 p2, 0x2

    .line 90
    invoke-virtual {v2, p2, p1}, Lcom/anagh/openliquid/internal/CellLayout;->n(IZ)V

    .line 91
    .line 92
    .line 93
    :cond_3
    return-void

    .line 94
    :cond_4
    new-instance p1, Ljava/lang/RuntimeException;

    .line 95
    .line 96
    new-instance v0, Ljava/lang/StringBuilder;

    .line 97
    .line 98
    const-string v1, "Screen id "

    .line 99
    .line 100
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 104
    .line 105
    .line 106
    const-string p2, " already exists!"

    .line 107
    .line 108
    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object p2

    .line 115
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    throw p1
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

.method public final computeScroll()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/O2;->computeScroll()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->v1:Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->b()V

    .line 7
    .line 8
    .line 9
    return-void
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

.method public final d0()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/O2;->d0()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setLayoutTransition(Landroid/animation/LayoutTransition;)V

    .line 6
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
.end method

.method public final d1()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 2
    .line 3
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 7
    .line 8
    sget-object v1, Lcom/anagh/openliquid/internal/t3;->p:Lcom/anagh/openliquid/internal/t3;

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    const/4 v0, 0x1

    .line 13
    return v0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    return v0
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

.method public final dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->K1:Landroid/util/SparseArray;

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

.method public final dispatchUnhandledMove(Landroid/view/View;I)Z
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    invoke-super {p0, p1, p2}, Lcom/anagh/openliquid/internal/O2;->dispatchUnhandledMove(Landroid/view/View;I)Z

    .line 11
    .line 12
    .line 13
    move-result p1

    .line 14
    return p1

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    return p1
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

.method public final e()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public final e0(F)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/O2;->y(F)V

    .line 2
    .line 3
    .line 4
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final e1()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/O2;->t:I

    .line 2
    .line 3
    const/16 v1, -0x3e9

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Y0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-wide/16 v0, -0x12d

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-ltz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_1
    :goto_0
    return v2
    .line 32
    .line 33
.end method

.method public final f(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p0, p1}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)F

    .line 11
    .line 12
    .line 13
    return-void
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

.method public final f1()Z
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/O2;->t:I

    .line 2
    .line 3
    const/16 v1, -0x3e9

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-ne v0, v1, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const-wide/16 v0, -0x12e

    .line 16
    .line 17
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    if-ltz v0, :cond_1

    .line 22
    .line 23
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 24
    .line 25
    .line 26
    move-result v1

    .line 27
    if-ne v0, v1, :cond_1

    .line 28
    .line 29
    const/4 v0, 0x1

    .line 30
    return v0

    .line 31
    :cond_1
    :goto_0
    return v2
    .line 32
    .line 33
.end method

.method public final g1(IILandroid/graphics/Rect;)Z
    .locals 4

    .line 1
    invoke-static {p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object p3, p0, Lcom/anagh/openliquid/internal/Workspace;->f1:[I

    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    aput p1, p3, v0

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    aput p2, p3, p1

    .line 11
    .line 12
    iget-object p2, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 13
    .line 14
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 15
    .line 16
    .line 17
    move-result-object p2

    .line 18
    invoke-virtual {p2, p0, p3, p1}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantCoordRelativeToSelf(Landroid/view/View;[IZ)F

    .line 19
    .line 20
    .line 21
    iget-object p2, p0, Lcom/anagh/openliquid/internal/Workspace;->N0:Lcom/anagh/openliquid/internal/b0;

    .line 22
    .line 23
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    .line 25
    .line 26
    new-instance v1, Landroid/graphics/Rect;

    .line 27
    .line 28
    iget v2, p2, Lcom/anagh/openliquid/internal/b0;->o:I

    .line 29
    .line 30
    iget v3, p2, Lcom/anagh/openliquid/internal/b0;->X:I

    .line 31
    .line 32
    sub-int/2addr v2, v3

    .line 33
    iget p2, p2, Lcom/anagh/openliquid/internal/b0;->n:I

    .line 34
    .line 35
    const v3, 0x7fffffff

    .line 36
    .line 37
    .line 38
    invoke-direct {v1, v0, v2, p2, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 39
    .line 40
    .line 41
    aget p2, p3, v0

    .line 42
    .line 43
    aget p1, p3, p1

    .line 44
    .line 45
    invoke-virtual {v1, p2, p1}, Landroid/graphics/Rect;->contains(II)Z

    .line 46
    .line 47
    .line 48
    move-result p1

    .line 49
    return p1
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

.method public getAllShortcutAndWidgetContainers()Ljava/util/ArrayList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/anagh/openliquid/internal/V2;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 18
    .line 19
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 30
    .line 31
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    if-eqz v2, :cond_1

    .line 36
    .line 37
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Hotseat;->getLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 50
    .line 51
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

.method public getCurrentCellLayout()Lcom/anagh/openliquid/internal/CellLayout;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 10
    .line 11
    return-object v0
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

.method public getCurrentDropLayout()Lcom/anagh/openliquid/internal/CellLayout;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 10
    .line 11
    return-object v0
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

.method public getCurrentPageDescription()Ljava/lang/String;
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/O2;->v:I

    .line 2
    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    iget v0, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 8
    .line 9
    :goto_0
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 10
    .line 11
    .line 12
    move-result-wide v1

    .line 13
    const-wide/16 v3, -0x12d

    .line 14
    .line 15
    cmp-long v5, v1, v3

    .line 16
    .line 17
    if-nez v5, :cond_1

    .line 18
    .line 19
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Workspace;->W0:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz v3, :cond_1

    .line 22
    .line 23
    return-object v3

    .line 24
    :cond_1
    const-wide/16 v3, -0x12e

    .line 25
    .line 26
    cmp-long v5, v1, v3

    .line 27
    .line 28
    if-nez v5, :cond_2

    .line 29
    .line 30
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->X0:Ljava/lang/String;

    .line 31
    .line 32
    if-eqz v1, :cond_2

    .line 33
    .line 34
    return-object v1

    .line 35
    :cond_2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->S0(I)Ljava/lang/String;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    return-object v0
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

.method public getCurrentPageOffsetFromCustomContent()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    sub-int/2addr v0, v1

    .line 16
    return v0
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

.method public getCustomContentCallbacks()Lcom/anagh/openliquid/internal/N1;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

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

.method public getDefaultPage()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/Workspace;->C0:I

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

.method public getDescendantFocusability()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const/high16 v0, 0x60000

    .line 8
    .line 9
    return v0

    .line 10
    :cond_0
    invoke-super {p0}, Landroid/view/ViewGroup;->getDescendantFocusability()I

    .line 11
    .line 12
    .line 13
    move-result v0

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

.method public getDragInfo()Lcom/anagh/openliquid/internal/J;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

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

.method public getFirstNormalPageIndex()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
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

.method public getIntrinsicIconScaleFactor()F
    .locals 1

    const/high16 v0, 0x3f800000    # 1.0f

    return v0
.end method

.method public getLastNormalPageIndex()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    add-int/lit8 v0, v0, -0x1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumRightCustomPages()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    sub-int/2addr v0, v1

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    return v0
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

.method public getNumLeftCustomPages()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Y0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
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

.method public getNumRightCustomPages()I
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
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

.method public getOpenFolder()Lcom/anagh/openliquid/internal/Folder;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x0

    .line 12
    :goto_0
    if-ge v2, v1, :cond_1

    .line 13
    .line 14
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 15
    .line 16
    .line 17
    move-result-object v3

    .line 18
    instance-of v4, v3, Lcom/anagh/openliquid/internal/Folder;

    .line 19
    .line 20
    if-eqz v4, :cond_0

    .line 21
    .line 22
    check-cast v3, Lcom/anagh/openliquid/internal/Folder;

    .line 23
    .line 24
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Folder;->getInfo()Lcom/anagh/openliquid/internal/P0;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/P0;->C:Z

    .line 29
    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    return-object v3

    .line 33
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v0, 0x0

    .line 37
    return-object v0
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

.method public getOverviewModeTranslationY()I
    .locals 7

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/anagh/openliquid/internal/f3;->z(Landroid/content/res/Resources;)Z

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->N0:Lcom/anagh/openliquid/internal/b0;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/b0;->i()Landroid/graphics/Rect;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    iget v2, v0, Lcom/anagh/openliquid/internal/b0;->o:I

    .line 15
    .line 16
    int-to-float v2, v2

    .line 17
    iget v3, v0, Lcom/anagh/openliquid/internal/b0;->t:F

    .line 18
    .line 19
    mul-float v3, v3, v2

    .line 20
    .line 21
    float-to-int v2, v3

    .line 22
    iget v3, v0, Lcom/anagh/openliquid/internal/b0;->p:I

    .line 23
    .line 24
    invoke-static {v3, v2}, Ljava/lang/Math;->max(II)I

    .line 25
    .line 26
    .line 27
    move-result v2

    .line 28
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->q:I

    .line 29
    .line 30
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNormalChildHeight()I

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    int-to-float v2, v2

    .line 39
    iget v3, p0, Lcom/anagh/openliquid/internal/Workspace;->m1:F

    .line 40
    .line 41
    mul-float v3, v3, v2

    .line 42
    .line 43
    float-to-int v2, v3

    .line 44
    iget-object v3, p0, Lcom/anagh/openliquid/internal/O2;->s0:Landroid/graphics/Rect;

    .line 45
    .line 46
    iget v4, v3, Landroid/graphics/Rect;->top:I

    .line 47
    .line 48
    iget v5, v1, Landroid/graphics/Rect;->top:I

    .line 49
    .line 50
    add-int/2addr v4, v5

    .line 51
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getViewportHeight()I

    .line 52
    .line 53
    .line 54
    move-result v5

    .line 55
    iget v6, v3, Landroid/graphics/Rect;->bottom:I

    .line 56
    .line 57
    sub-int/2addr v5, v6

    .line 58
    iget v1, v1, Landroid/graphics/Rect;->bottom:I

    .line 59
    .line 60
    sub-int/2addr v5, v1

    .line 61
    iget v1, v3, Landroid/graphics/Rect;->top:I

    .line 62
    .line 63
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getViewportHeight()I

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    .line 68
    .line 69
    sub-int/2addr v6, v3

    .line 70
    sub-int/2addr v6, v0

    .line 71
    sub-int/2addr v5, v4

    .line 72
    sub-int/2addr v5, v2

    .line 73
    div-int/lit8 v5, v5, 0x2

    .line 74
    .line 75
    add-int/2addr v5, v4

    .line 76
    sub-int/2addr v6, v1

    .line 77
    sub-int/2addr v6, v2

    .line 78
    div-int/lit8 v6, v6, 0x2

    .line 79
    .line 80
    add-int/2addr v6, v1

    .line 81
    neg-int v0, v5

    .line 82
    add-int/2addr v0, v6

    .line 83
    return v0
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

.method public getPageIndicatorClickListener()Landroid/view/View$OnClickListener;
    .locals 1

    .line 1
    new-instance v0, Lcom/anagh/openliquid/internal/o3;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/anagh/openliquid/internal/o3;-><init>(Lcom/anagh/openliquid/internal/Workspace;)V

    .line 4
    .line 5
    .line 6
    return-object v0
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

.method public getPageIndicatorDescription()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const v1, 0x7f1201d9

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getCurrentPageDescription()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string v2, ", "

    .line 25
    .line 26
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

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

.method public getPageShiftMatrix()Landroid/graphics/Matrix;
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/Workspace;->P1:F

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ljava/lang/Float;->compare(FF)I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->j1:Landroid/graphics/Matrix;

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    invoke-virtual {v0, v2}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    .line 17
    .line 18
    .line 19
    iget v2, p0, Lcom/anagh/openliquid/internal/Workspace;->P1:F

    .line 20
    .line 21
    neg-float v2, v2

    .line 22
    invoke-virtual {v0, v2, v1}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    .line 23
    .line 24
    .line 25
    return-object v0

    .line 26
    :cond_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/O2;->getPageShiftMatrix()Landroid/graphics/Matrix;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    return-object v0
    .line 31
    .line 32
    .line 33
.end method

.method public getRightCustomContentCallbacks()Lcom/anagh/openliquid/internal/N1;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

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

.method public getScreenOrder()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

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

.method public getState()Lcom/anagh/openliquid/internal/t3;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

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

.method public getUnboundedScrollX()I
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/O2;->getUnboundedScrollX()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    return v0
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

.method public getWallpaperOffsetForCenterPage()F
    .locals 5

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageNearestToCenterOfScreen()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->v1:Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;

    .line 10
    .line 11
    iget-object v2, v1, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->a:Lcom/anagh/openliquid/internal/Workspace;

    .line 12
    .line 13
    invoke-virtual {v2}, Landroid/view/ViewGroup;->getChildCount()I

    .line 14
    .line 15
    .line 16
    move-result v3

    .line 17
    const/4 v4, 0x4

    .line 18
    if-lt v3, v4, :cond_0

    .line 19
    .line 20
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Workspace;->a1()Z

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    if-eqz v2, :cond_0

    .line 25
    .line 26
    add-int/lit8 v3, v3, -0x1

    .line 27
    .line 28
    :cond_0
    sget-object v2, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->l:[I

    .line 29
    .line 30
    invoke-virtual {v1, v0, v3, v2}, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->c(II[I)V

    .line 31
    .line 32
    .line 33
    const/4 v0, 0x0

    .line 34
    aget v0, v2, v0

    .line 35
    .line 36
    int-to-float v0, v0

    .line 37
    const/4 v1, 0x1

    .line 38
    aget v1, v2, v1

    .line 39
    .line 40
    int-to-float v1, v1

    .line 41
    div-float/2addr v0, v1

    .line 42
    return v0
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

.method public getWorkspaceAndHotseatCellLayouts()Ljava/util/ArrayList;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lcom/anagh/openliquid/internal/CellLayout;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v1, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    check-cast v3, Lcom/anagh/openliquid/internal/CellLayout;

    .line 18
    .line 19
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    add-int/lit8 v2, v2, 0x1

    .line 23
    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    if-eqz v2, :cond_1

    .line 32
    .line 33
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Hotseat;->getLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 38
    .line 39
    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    :cond_1
    return-object v0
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

.method public final h()V
    .locals 0

    .line 1
    return-void
.end method

.method public final h0(I)V
    .locals 19

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/Workspace;->u1:Z

    .line 5
    .line 6
    const/high16 v3, -0x40800000    # -1.0f

    .line 7
    .line 8
    iget-boolean v4, v0, Lcom/anagh/openliquid/internal/O2;->t0:Z

    .line 9
    .line 10
    const/high16 v5, 0x3f800000    # 1.0f

    .line 11
    .line 12
    if-eqz v2, :cond_6

    .line 13
    .line 14
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_6

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result v6

    .line 28
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->getNumRightCustomPages()I

    .line 29
    .line 30
    .line 31
    move-result v7

    .line 32
    sub-int/2addr v6, v7

    .line 33
    :goto_0
    if-ge v2, v6, :cond_6

    .line 34
    .line 35
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 36
    .line 37
    .line 38
    move-result-object v7

    .line 39
    check-cast v7, Lcom/anagh/openliquid/internal/CellLayout;

    .line 40
    .line 41
    if-eqz v7, :cond_5

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getViewportWidth()I

    .line 44
    .line 45
    .line 46
    move-result v8

    .line 47
    div-int/lit8 v8, v8, 0x2

    .line 48
    .line 49
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 50
    .line 51
    .line 52
    move-result v9

    .line 53
    add-int/2addr v9, v8

    .line 54
    sub-int v8, p1, v9

    .line 55
    .line 56
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 57
    .line 58
    .line 59
    move-result v9

    .line 60
    add-int/lit8 v10, v2, 0x1

    .line 61
    .line 62
    if-gez v8, :cond_0

    .line 63
    .line 64
    if-eqz v4, :cond_1

    .line 65
    .line 66
    :cond_0
    if-lez v8, :cond_2

    .line 67
    .line 68
    if-eqz v4, :cond_2

    .line 69
    .line 70
    :cond_1
    add-int/lit8 v10, v2, -0x1

    .line 71
    .line 72
    :cond_2
    if-ltz v10, :cond_4

    .line 73
    .line 74
    sub-int/2addr v9, v1

    .line 75
    if-le v10, v9, :cond_3

    .line 76
    .line 77
    goto :goto_1

    .line 78
    :cond_3
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 79
    .line 80
    .line 81
    move-result v9

    .line 82
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 83
    .line 84
    .line 85
    move-result v10

    .line 86
    sub-int/2addr v9, v10

    .line 87
    invoke-static {v9}, Ljava/lang/Math;->abs(I)I

    .line 88
    .line 89
    .line 90
    move-result v9

    .line 91
    goto :goto_2

    .line 92
    :cond_4
    :goto_1
    invoke-virtual {v7}, Landroid/view/View;->getMeasuredWidth()I

    .line 93
    .line 94
    .line 95
    move-result v9

    .line 96
    iget v10, v0, Lcom/anagh/openliquid/internal/O2;->A:I

    .line 97
    .line 98
    add-int/2addr v9, v10

    .line 99
    :goto_2
    int-to-float v8, v8

    .line 100
    int-to-float v9, v9

    .line 101
    mul-float v9, v9, v5

    .line 102
    .line 103
    div-float/2addr v8, v9

    .line 104
    invoke-static {v8, v5}, Ljava/lang/Math;->min(FF)F

    .line 105
    .line 106
    .line 107
    move-result v8

    .line 108
    invoke-static {v8, v3}, Ljava/lang/Math;->max(FF)F

    .line 109
    .line 110
    .line 111
    move-result v8

    .line 112
    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    .line 113
    .line 114
    .line 115
    move-result v8

    .line 116
    sub-float v8, v5, v8

    .line 117
    .line 118
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 119
    .line 120
    .line 121
    move-result-object v7

    .line 122
    invoke-virtual {v7, v8}, Landroid/view/View;->setAlpha(F)V

    .line 123
    .line 124
    .line 125
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 126
    .line 127
    goto :goto_0

    .line 128
    :cond_6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->Y0()Z

    .line 129
    .line 130
    .line 131
    move-result v2

    .line 132
    iget-object v6, v0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 133
    .line 134
    const/4 v7, 0x0

    .line 135
    const/4 v8, 0x0

    .line 136
    if-nez v2, :cond_d

    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 139
    .line 140
    .line 141
    move-result v2

    .line 142
    if-eqz v2, :cond_7

    .line 143
    .line 144
    goto :goto_4

    .line 145
    :cond_7
    iget v2, v0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 146
    .line 147
    cmpl-float v2, v2, v8

    .line 148
    .line 149
    if-nez v2, :cond_8

    .line 150
    .line 151
    goto :goto_3

    .line 152
    :cond_8
    iput v8, v0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 153
    .line 154
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 155
    .line 156
    .line 157
    move-result-object v2

    .line 158
    if-eqz v2, :cond_9

    .line 159
    .line 160
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 161
    .line 162
    .line 163
    move-result-object v2

    .line 164
    invoke-virtual {v2, v8}, Lcom/anagh/openliquid/internal/Hotseat;->setTranslationX(F)V

    .line 165
    .line 166
    .line 167
    :cond_9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    if-eqz v2, :cond_a

    .line 172
    .line 173
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    invoke-virtual {v2, v8}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->setTranslationX(F)V

    .line 178
    .line 179
    .line 180
    :cond_a
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningFolder()Z

    .line 181
    .line 182
    .line 183
    move-result v2

    .line 184
    if-nez v2, :cond_c

    .line 185
    .line 186
    iget-boolean v2, v6, Lcom/anagh/openliquid/internal/Launcher;->showingFloatingMenu:Z

    .line 187
    .line 188
    if-nez v2, :cond_c

    .line 189
    .line 190
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getSearchView()Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 191
    .line 192
    .line 193
    move-result-object v2

    .line 194
    if-eqz v2, :cond_b

    .line 195
    .line 196
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getSearchView()Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 197
    .line 198
    .line 199
    move-result-object v2

    .line 200
    invoke-virtual {v2}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H()Z

    .line 201
    .line 202
    .line 203
    move-result v2

    .line 204
    if-nez v2, :cond_c

    .line 205
    .line 206
    :cond_b
    invoke-virtual {v6, v8}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 207
    .line 208
    .line 209
    :cond_c
    :goto_3
    const/16 v18, 0x1

    .line 210
    .line 211
    goto/16 :goto_b

    .line 212
    .line 213
    :cond_d
    :goto_4
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 214
    .line 215
    .line 216
    move-result v2

    .line 217
    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    .line 218
    .line 219
    .line 220
    move-result v9

    .line 221
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->Y0()Z

    .line 222
    .line 223
    .line 224
    move-result v10

    .line 225
    const-wide/16 v11, -0x12d

    .line 226
    .line 227
    if-eqz v10, :cond_10

    .line 228
    .line 229
    invoke-virtual {v0, v11, v12}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 230
    .line 231
    .line 232
    move-result v10

    .line 233
    if-ltz v10, :cond_10

    .line 234
    .line 235
    add-int/lit8 v13, v10, 0x1

    .line 236
    .line 237
    if-ge v13, v2, :cond_10

    .line 238
    .line 239
    if-nez v4, :cond_f

    .line 240
    .line 241
    invoke-virtual {v0, v13}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 242
    .line 243
    .line 244
    move-result v13

    .line 245
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 246
    .line 247
    .line 248
    move-result v14

    .line 249
    sub-int/2addr v13, v14

    .line 250
    int-to-float v13, v13

    .line 251
    cmpl-float v14, v13, v8

    .line 252
    .line 253
    if-lez v14, :cond_e

    .line 254
    .line 255
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 256
    .line 257
    .line 258
    move-result v14

    .line 259
    sub-int v14, v9, v14

    .line 260
    .line 261
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/O2;->L(I)I

    .line 262
    .line 263
    .line 264
    move-result v10

    .line 265
    sub-int/2addr v14, v10

    .line 266
    int-to-float v10, v14

    .line 267
    sub-float v10, v13, v10

    .line 268
    .line 269
    cmpl-float v14, v10, v8

    .line 270
    .line 271
    if-lez v14, :cond_e

    .line 272
    .line 273
    div-float v14, v10, v13

    .line 274
    .line 275
    invoke-static {v13, v10}, Ljava/lang/Math;->min(FF)F

    .line 276
    .line 277
    .line 278
    move-result v13

    .line 279
    goto :goto_5

    .line 280
    :cond_e
    const/4 v10, 0x0

    .line 281
    const/4 v13, 0x0

    .line 282
    const/4 v14, 0x0

    .line 283
    :goto_5
    move/from16 v16, v4

    .line 284
    .line 285
    goto :goto_6

    .line 286
    :cond_f
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 287
    .line 288
    .line 289
    move-result v10

    .line 290
    invoke-virtual {v0, v13}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 291
    .line 292
    .line 293
    move-result v14

    .line 294
    sub-int/2addr v10, v14

    .line 295
    int-to-float v10, v10

    .line 296
    cmpl-float v14, v10, v8

    .line 297
    .line 298
    if-lez v14, :cond_10

    .line 299
    .line 300
    invoke-virtual {v0, v13}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 301
    .line 302
    .line 303
    move-result v14

    .line 304
    sub-int v14, v9, v14

    .line 305
    .line 306
    invoke-virtual {v0, v13}, Lcom/anagh/openliquid/internal/O2;->L(I)I

    .line 307
    .line 308
    .line 309
    move-result v13

    .line 310
    sub-int/2addr v14, v13

    .line 311
    if-lez v14, :cond_10

    .line 312
    .line 313
    int-to-float v13, v14

    .line 314
    div-float v15, v13, v10

    .line 315
    .line 316
    neg-int v14, v14

    .line 317
    int-to-float v14, v14

    .line 318
    invoke-static {v10, v13}, Ljava/lang/Math;->min(FF)F

    .line 319
    .line 320
    .line 321
    move-result v10

    .line 322
    neg-float v13, v10

    .line 323
    move/from16 v16, v4

    .line 324
    .line 325
    move v10, v14

    .line 326
    move v14, v15

    .line 327
    goto :goto_6

    .line 328
    :cond_10
    move/from16 v16, v4

    .line 329
    .line 330
    const/4 v10, 0x0

    .line 331
    const/4 v13, 0x0

    .line 332
    const/4 v14, 0x0

    .line 333
    :goto_6
    const-wide/16 v3, -0x12e

    .line 334
    .line 335
    cmpl-float v17, v14, v8

    .line 336
    .line 337
    if-nez v17, :cond_12

    .line 338
    .line 339
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 340
    .line 341
    .line 342
    move-result v18

    .line 343
    if-eqz v18, :cond_12

    .line 344
    .line 345
    const/16 v18, 0x1

    .line 346
    .line 347
    invoke-virtual {v0, v3, v4}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 348
    .line 349
    .line 350
    move-result v1

    .line 351
    if-lez v1, :cond_13

    .line 352
    .line 353
    if-ge v1, v2, :cond_13

    .line 354
    .line 355
    if-nez v16, :cond_11

    .line 356
    .line 357
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 358
    .line 359
    .line 360
    move-result v2

    .line 361
    add-int/lit8 v1, v1, -0x1

    .line 362
    .line 363
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 364
    .line 365
    .line 366
    move-result v16

    .line 367
    sub-int v2, v2, v16

    .line 368
    .line 369
    int-to-float v2, v2

    .line 370
    cmpl-float v16, v2, v8

    .line 371
    .line 372
    if-lez v16, :cond_13

    .line 373
    .line 374
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 375
    .line 376
    .line 377
    move-result v16

    .line 378
    sub-int v9, v9, v16

    .line 379
    .line 380
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/O2;->L(I)I

    .line 381
    .line 382
    .line 383
    move-result v1

    .line 384
    sub-int/2addr v9, v1

    .line 385
    if-lez v9, :cond_13

    .line 386
    .line 387
    int-to-float v1, v9

    .line 388
    div-float v13, v1, v2

    .line 389
    .line 390
    neg-int v9, v9

    .line 391
    int-to-float v9, v9

    .line 392
    invoke-static {v2, v1}, Ljava/lang/Math;->min(FF)F

    .line 393
    .line 394
    .line 395
    move-result v1

    .line 396
    neg-float v1, v1

    .line 397
    goto :goto_7

    .line 398
    :cond_11
    add-int/lit8 v2, v1, -0x1

    .line 399
    .line 400
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 401
    .line 402
    .line 403
    move-result v16

    .line 404
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    sub-int v1, v16, v1

    .line 409
    .line 410
    int-to-float v1, v1

    .line 411
    cmpl-float v16, v1, v8

    .line 412
    .line 413
    if-lez v16, :cond_13

    .line 414
    .line 415
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 416
    .line 417
    .line 418
    move-result v16

    .line 419
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/O2;->L(I)I

    .line 420
    .line 421
    .line 422
    move-result v2

    .line 423
    add-int v2, v2, v16

    .line 424
    .line 425
    sub-int/2addr v2, v9

    .line 426
    if-lez v2, :cond_13

    .line 427
    .line 428
    int-to-float v9, v2

    .line 429
    div-float v13, v9, v1

    .line 430
    .line 431
    invoke-static {v1, v9}, Ljava/lang/Math;->min(FF)F

    .line 432
    .line 433
    .line 434
    move-result v1

    .line 435
    goto :goto_7

    .line 436
    :cond_12
    const/16 v18, 0x1

    .line 437
    .line 438
    :cond_13
    move v1, v13

    .line 439
    const/4 v9, 0x0

    .line 440
    const/4 v13, 0x0

    .line 441
    :goto_7
    if-lez v17, :cond_14

    .line 442
    .line 443
    goto :goto_8

    .line 444
    :cond_14
    cmpl-float v2, v13, v8

    .line 445
    .line 446
    if-lez v2, :cond_15

    .line 447
    .line 448
    neg-float v14, v13

    .line 449
    goto :goto_8

    .line 450
    :cond_15
    const/4 v14, 0x0

    .line 451
    :goto_8
    if-lez v17, :cond_16

    .line 452
    .line 453
    goto :goto_9

    .line 454
    :cond_16
    cmpl-float v2, v13, v8

    .line 455
    .line 456
    if-lez v2, :cond_17

    .line 457
    .line 458
    move v10, v9

    .line 459
    goto :goto_9

    .line 460
    :cond_17
    const/4 v10, 0x0

    .line 461
    :goto_9
    iget v2, v0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 462
    .line 463
    invoke-static {v14, v2}, Ljava/lang/Float;->compare(FF)I

    .line 464
    .line 465
    .line 466
    move-result v2

    .line 467
    if-nez v2, :cond_18

    .line 468
    .line 469
    goto/16 :goto_b

    .line 470
    .line 471
    :cond_18
    iget v2, v0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 472
    .line 473
    iput v14, v0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 474
    .line 475
    iget-object v9, v0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 476
    .line 477
    cmpl-float v13, v14, v8

    .line 478
    .line 479
    if-lez v13, :cond_1b

    .line 480
    .line 481
    cmpg-float v2, v2, v8

    .line 482
    .line 483
    if-gez v2, :cond_19

    .line 484
    .line 485
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 486
    .line 487
    if-eqz v2, :cond_19

    .line 488
    .line 489
    invoke-interface {v2}, Lcom/anagh/openliquid/internal/N1;->p()V

    .line 490
    .line 491
    .line 492
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 493
    .line 494
    invoke-interface {v2, v8}, Lcom/anagh/openliquid/internal/N1;->o(F)V

    .line 495
    .line 496
    .line 497
    :cond_19
    invoke-virtual {v9, v11, v12}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 498
    .line 499
    .line 500
    move-result-object v2

    .line 501
    check-cast v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 502
    .line 503
    if-eqz v2, :cond_1a

    .line 504
    .line 505
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 506
    .line 507
    .line 508
    move-result v3

    .line 509
    if-eqz v3, :cond_1a

    .line 510
    .line 511
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 512
    .line 513
    .line 514
    move-result v3

    .line 515
    if-nez v3, :cond_1a

    .line 516
    .line 517
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 518
    .line 519
    .line 520
    :cond_1a
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 521
    .line 522
    if-eqz v2, :cond_22

    .line 523
    .line 524
    invoke-static {v5, v14}, Ljava/lang/Math;->min(FF)F

    .line 525
    .line 526
    .line 527
    invoke-interface {v2}, Lcom/anagh/openliquid/internal/N1;->p()V

    .line 528
    .line 529
    .line 530
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 531
    .line 532
    invoke-interface {v2, v10}, Lcom/anagh/openliquid/internal/N1;->o(F)V

    .line 533
    .line 534
    .line 535
    goto/16 :goto_a

    .line 536
    .line 537
    :cond_1b
    cmpg-float v11, v14, v8

    .line 538
    .line 539
    if-gez v11, :cond_1e

    .line 540
    .line 541
    cmpl-float v2, v2, v8

    .line 542
    .line 543
    if-lez v2, :cond_1c

    .line 544
    .line 545
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 546
    .line 547
    if-eqz v2, :cond_1c

    .line 548
    .line 549
    invoke-interface {v2}, Lcom/anagh/openliquid/internal/N1;->p()V

    .line 550
    .line 551
    .line 552
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 553
    .line 554
    invoke-interface {v2, v8}, Lcom/anagh/openliquid/internal/N1;->o(F)V

    .line 555
    .line 556
    .line 557
    :cond_1c
    invoke-virtual {v9, v3, v4}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 558
    .line 559
    .line 560
    move-result-object v2

    .line 561
    check-cast v2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 562
    .line 563
    if-eqz v2, :cond_1d

    .line 564
    .line 565
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 566
    .line 567
    .line 568
    move-result v3

    .line 569
    if-eqz v3, :cond_1d

    .line 570
    .line 571
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 572
    .line 573
    .line 574
    move-result v3

    .line 575
    if-nez v3, :cond_1d

    .line 576
    .line 577
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 578
    .line 579
    .line 580
    :cond_1d
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 581
    .line 582
    if-eqz v2, :cond_22

    .line 583
    .line 584
    const/high16 v15, -0x40800000    # -1.0f

    .line 585
    .line 586
    invoke-static {v15, v14}, Ljava/lang/Math;->max(FF)F

    .line 587
    .line 588
    .line 589
    invoke-interface {v2}, Lcom/anagh/openliquid/internal/N1;->p()V

    .line 590
    .line 591
    .line 592
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 593
    .line 594
    invoke-interface {v2, v10}, Lcom/anagh/openliquid/internal/N1;->o(F)V

    .line 595
    .line 596
    .line 597
    goto :goto_a

    .line 598
    :cond_1e
    cmpl-float v3, v2, v8

    .line 599
    .line 600
    if-lez v3, :cond_1f

    .line 601
    .line 602
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 603
    .line 604
    if-eqz v3, :cond_1f

    .line 605
    .line 606
    invoke-interface {v3}, Lcom/anagh/openliquid/internal/N1;->p()V

    .line 607
    .line 608
    .line 609
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 610
    .line 611
    invoke-interface {v3, v8}, Lcom/anagh/openliquid/internal/N1;->o(F)V

    .line 612
    .line 613
    .line 614
    :cond_1f
    cmpg-float v2, v2, v8

    .line 615
    .line 616
    if-gez v2, :cond_20

    .line 617
    .line 618
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 619
    .line 620
    if-eqz v2, :cond_20

    .line 621
    .line 622
    invoke-interface {v2}, Lcom/anagh/openliquid/internal/N1;->p()V

    .line 623
    .line 624
    .line 625
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 626
    .line 627
    invoke-interface {v2, v8}, Lcom/anagh/openliquid/internal/N1;->o(F)V

    .line 628
    .line 629
    .line 630
    :cond_20
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 631
    .line 632
    if-nez v2, :cond_22

    .line 633
    .line 634
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 635
    .line 636
    if-nez v2, :cond_22

    .line 637
    .line 638
    if-eqz v6, :cond_22

    .line 639
    .line 640
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningFolder()Z

    .line 641
    .line 642
    .line 643
    move-result v2

    .line 644
    if-nez v2, :cond_22

    .line 645
    .line 646
    iget-boolean v2, v6, Lcom/anagh/openliquid/internal/Launcher;->showingFloatingMenu:Z

    .line 647
    .line 648
    if-nez v2, :cond_22

    .line 649
    .line 650
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getSearchView()Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 651
    .line 652
    .line 653
    move-result-object v2

    .line 654
    if-eqz v2, :cond_21

    .line 655
    .line 656
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getSearchView()Lcom/anagh/openliquid/searchview/SearchViewLayout;

    .line 657
    .line 658
    .line 659
    move-result-object v2

    .line 660
    invoke-virtual {v2}, Lcom/anagh/openliquid/searchview/SearchViewLayout;->H()Z

    .line 661
    .line 662
    .line 663
    move-result v2

    .line 664
    if-nez v2, :cond_22

    .line 665
    .line 666
    :cond_21
    invoke-virtual {v6, v8}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 667
    .line 668
    .line 669
    :cond_22
    :goto_a
    if-eqz v6, :cond_23

    .line 670
    .line 671
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 672
    .line 673
    .line 674
    move-result-object v2

    .line 675
    if-eqz v2, :cond_23

    .line 676
    .line 677
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 678
    .line 679
    .line 680
    move-result-object v2

    .line 681
    invoke-virtual {v2}, Landroid/view/View;->getTranslationX()F

    .line 682
    .line 683
    .line 684
    move-result v2

    .line 685
    cmpl-float v2, v2, v1

    .line 686
    .line 687
    if-eqz v2, :cond_23

    .line 688
    .line 689
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 690
    .line 691
    .line 692
    move-result-object v2

    .line 693
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/Hotseat;->setTranslationX(F)V

    .line 694
    .line 695
    .line 696
    :cond_23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 697
    .line 698
    .line 699
    move-result-object v2

    .line 700
    if-eqz v2, :cond_24

    .line 701
    .line 702
    invoke-virtual {v2}, Landroid/view/View;->getTranslationX()F

    .line 703
    .line 704
    .line 705
    move-result v3

    .line 706
    cmpl-float v3, v3, v1

    .line 707
    .line 708
    if-eqz v3, :cond_24

    .line 709
    .line 710
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->setTranslationX(F)V

    .line 711
    .line 712
    .line 713
    :cond_24
    :goto_b
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Workspace;->t1:[I

    .line 714
    .line 715
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/O2;->P([I)V

    .line 716
    .line 717
    .line 718
    aget v2, v1, v7

    .line 719
    .line 720
    aget v1, v1, v18

    .line 721
    .line 722
    invoke-virtual {v0, v2, v1}, Lcom/anagh/openliquid/internal/Workspace;->L0(II)V

    .line 723
    .line 724
    .line 725
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getViewportWidth()I

    .line 726
    .line 727
    .line 728
    move-result v1

    .line 729
    div-int/lit8 v1, v1, 0x2

    .line 730
    .line 731
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 732
    .line 733
    .line 734
    move-result v2

    .line 735
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/O2;->O(I)I

    .line 736
    .line 737
    .line 738
    move-result v2

    .line 739
    add-int/2addr v2, v1

    .line 740
    sub-int v1, p1, v2

    .line 741
    .line 742
    if-nez v1, :cond_26

    .line 743
    .line 744
    iget-boolean v2, v0, Lcom/anagh/openliquid/internal/O2;->c0:Z

    .line 745
    .line 746
    if-eqz v2, :cond_25

    .line 747
    .line 748
    goto :goto_c

    .line 749
    :cond_25
    const/4 v5, 0x0

    .line 750
    goto :goto_d

    .line 751
    :cond_26
    :goto_c
    if-eqz v1, :cond_27

    .line 752
    .line 753
    int-to-float v5, v1

    .line 754
    :cond_27
    :goto_d
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/Workspace;->w1(F)V

    .line 755
    .line 756
    .line 757
    return-void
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

.method public final h1(ZLcom/anagh/openliquid/internal/r3;)V
    .locals 13

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getAllShortcutAndWidgetContainers()Ljava/util/ArrayList;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 9
    .line 10
    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-ge v3, v1, :cond_4

    .line 15
    .line 16
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Lcom/anagh/openliquid/internal/V2;

    .line 21
    .line 22
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    const/4 v6, 0x0

    .line 27
    :goto_1
    if-ge v6, v5, :cond_3

    .line 28
    .line 29
    invoke-virtual {v4, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 30
    .line 31
    .line 32
    move-result-object v7

    .line 33
    invoke-virtual {v7}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v8

    .line 37
    check-cast v8, Lcom/anagh/openliquid/internal/i1;

    .line 38
    .line 39
    if-eqz p1, :cond_1

    .line 40
    .line 41
    instance-of v9, v8, Lcom/anagh/openliquid/internal/P0;

    .line 42
    .line 43
    if-eqz v9, :cond_1

    .line 44
    .line 45
    instance-of v9, v7, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 46
    .line 47
    if-eqz v9, :cond_1

    .line 48
    .line 49
    check-cast v7, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 50
    .line 51
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/FolderIcon;->getFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 52
    .line 53
    .line 54
    move-result-object v8

    .line 55
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/Folder;->getItemsInReadingOrder()Ljava/util/ArrayList;

    .line 56
    .line 57
    .line 58
    move-result-object v8

    .line 59
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 60
    .line 61
    .line 62
    move-result v9

    .line 63
    const/4 v10, 0x0

    .line 64
    :goto_2
    if-ge v10, v9, :cond_2

    .line 65
    .line 66
    invoke-virtual {v8, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 67
    .line 68
    .line 69
    move-result-object v11

    .line 70
    check-cast v11, Landroid/view/View;

    .line 71
    .line 72
    invoke-virtual {v11}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v12

    .line 76
    check-cast v12, Lcom/anagh/openliquid/internal/i1;

    .line 77
    .line 78
    invoke-interface {p2, v12, v11, v7}, Lcom/anagh/openliquid/internal/r3;->h(Lcom/anagh/openliquid/internal/i1;Landroid/view/View;Lcom/anagh/openliquid/internal/FolderIcon;)Z

    .line 79
    .line 80
    .line 81
    move-result v11

    .line 82
    if-eqz v11, :cond_0

    .line 83
    .line 84
    goto :goto_3

    .line 85
    :cond_0
    add-int/lit8 v10, v10, 0x1

    .line 86
    .line 87
    goto :goto_2

    .line 88
    :cond_1
    const/4 v9, 0x0

    .line 89
    invoke-interface {p2, v8, v7, v9}, Lcom/anagh/openliquid/internal/r3;->h(Lcom/anagh/openliquid/internal/i1;Landroid/view/View;Lcom/anagh/openliquid/internal/FolderIcon;)Z

    .line 90
    .line 91
    .line 92
    move-result v7

    .line 93
    if-eqz v7, :cond_2

    .line 94
    .line 95
    goto :goto_3

    .line 96
    :cond_2
    add-int/lit8 v6, v6, 0x1

    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 100
    .line 101
    goto :goto_0

    .line 102
    :cond_4
    :goto_3
    return-void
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

.method public final i0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0}, Lcom/anagh/openliquid/internal/O2;->i0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Folder;->M()V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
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
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->N1:Z

    .line 3
    .line 4
    return-void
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

.method public final j0()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0}, Lcom/anagh/openliquid/internal/O2;->j0()V

    .line 8
    .line 9
    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Folder;->M()V

    .line 17
    .line 18
    .line 19
    :cond_1
    return-void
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

.method public final j1(Lcom/anagh/openliquid/internal/Hotseat;[F)V
    .locals 5

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    aget v1, p2, v0

    .line 6
    .line 7
    float-to-int v1, v1

    .line 8
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->f1:[I

    .line 9
    .line 10
    aput v1, v2, v0

    .line 11
    .line 12
    const/4 v1, 0x1

    .line 13
    aget v3, p2, v1

    .line 14
    .line 15
    float-to-int v3, v3

    .line 16
    aput v3, v2, v1

    .line 17
    .line 18
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 19
    .line 20
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 21
    .line 22
    .line 23
    move-result-object v4

    .line 24
    invoke-virtual {v4, p0, v2, v1}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantCoordRelativeToSelf(Landroid/view/View;[IZ)F

    .line 25
    .line 26
    .line 27
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 28
    .line 29
    .line 30
    move-result-object v3

    .line 31
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Hotseat;->getLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    invoke-virtual {v3, p1, v2}, Lcom/anagh/openliquid/internal/DragLayer;->mapCoordInSelfToDescendent(Landroid/view/View;[I)F

    .line 36
    .line 37
    .line 38
    aget p1, v2, v0

    .line 39
    .line 40
    int-to-float p1, p1

    .line 41
    aput p1, p2, v0

    .line 42
    .line 43
    aget p1, v2, v1

    .line 44
    .line 45
    int-to-float p1, p1

    .line 46
    aput p1, p2, v1

    .line 47
    .line 48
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
.end method

.method public final k1(III)Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/b0;->g:Z

    .line 8
    .line 9
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    if-eqz v2, :cond_0

    .line 14
    .line 15
    if-nez v1, :cond_0

    .line 16
    .line 17
    new-instance v1, Landroid/graphics/Rect;

    .line 18
    .line 19
    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->getHitRect(Landroid/graphics/Rect;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, p1, p2}, Landroid/graphics/Rect;->contains(II)Z

    .line 30
    .line 31
    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_0

    .line 34
    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    if-nez p1, :cond_3

    .line 41
    .line 42
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    if-nez p1, :cond_3

    .line 47
    .line 48
    const/4 p1, 0x1

    .line 49
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Workspace;->r1:Z

    .line 50
    .line 51
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 52
    .line 53
    .line 54
    move-result p2

    .line 55
    if-nez p3, :cond_1

    .line 56
    .line 57
    const/4 p3, -0x1

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    const/4 p3, 0x1

    .line 60
    :goto_0
    add-int/2addr p2, p3

    .line 61
    const/4 p3, 0x0

    .line 62
    invoke-virtual {p0, p3}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDropLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 63
    .line 64
    .line 65
    if-ltz p2, :cond_3

    .line 66
    .line 67
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 68
    .line 69
    .line 70
    move-result p3

    .line 71
    if-ge p2, p3, :cond_3

    .line 72
    .line 73
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 74
    .line 75
    .line 76
    move-result-wide v0

    .line 77
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->c1(J)Z

    .line 78
    .line 79
    .line 80
    move-result p3

    .line 81
    if-eqz p3, :cond_2

    .line 82
    .line 83
    goto :goto_1

    .line 84
    :cond_2
    invoke-virtual {p0, p2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 85
    .line 86
    .line 87
    move-result-object p2

    .line 88
    check-cast p2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 89
    .line 90
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDragOverlappingLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 94
    .line 95
    .line 96
    return p1

    .line 97
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 98
    return p1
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

.method public final l0(Landroid/view/View;)Z
    .locals 2

    .line 1
    move-object v0, p1

    .line 2
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 3
    .line 4
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/O2;->l0(Landroid/view/View;)Z

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_1

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {p1}, Landroid/view/View;->getAlpha()F

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    const/4 v1, 0x0

    .line 19
    cmpl-float p1, p1, v1

    .line 20
    .line 21
    if-gtz p1, :cond_0

    .line 22
    .line 23
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getBackgroundAlpha()F

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    cmpl-float p1, p1, v1

    .line 28
    .line 29
    if-lez p1, :cond_1

    .line 30
    .line 31
    :cond_0
    const/4 p1, 0x1

    .line 32
    return p1

    .line 33
    :cond_1
    const/4 p1, 0x0

    .line 34
    return p1
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final l1()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getAppWidgetHost()Lcom/anagh/openliquid/internal/V1;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-nez v1, :cond_0

    .line 8
    .line 9
    goto :goto_3

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v1, :cond_5

    .line 17
    .line 18
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v4

    .line 22
    instance-of v5, v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 23
    .line 24
    if-eqz v5, :cond_4

    .line 25
    .line 26
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 27
    .line 28
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 29
    .line 30
    .line 31
    move-result-object v4

    .line 32
    if-nez v4, :cond_1

    .line 33
    .line 34
    goto :goto_2

    .line 35
    :cond_1
    invoke-virtual {v4}, Landroid/view/ViewGroup;->getChildCount()I

    .line 36
    .line 37
    .line 38
    move-result v5

    .line 39
    add-int/lit8 v5, v5, -0x1

    .line 40
    .line 41
    :goto_1
    if-ltz v5, :cond_4

    .line 42
    .line 43
    invoke-virtual {v4, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v6

    .line 47
    if-eqz v6, :cond_3

    .line 48
    .line 49
    invoke-virtual {v6}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    instance-of v7, v6, Lcom/anagh/openliquid/internal/b2;

    .line 54
    .line 55
    if-eqz v7, :cond_3

    .line 56
    .line 57
    check-cast v6, Lcom/anagh/openliquid/internal/b2;

    .line 58
    .line 59
    iget-object v7, v6, Lcom/anagh/openliquid/internal/b2;->G:Landroid/appwidget/AppWidgetHostView;

    .line 60
    .line 61
    instance-of v8, v7, Lcom/anagh/openliquid/internal/a2;

    .line 62
    .line 63
    if-eqz v8, :cond_3

    .line 64
    .line 65
    check-cast v7, Lcom/anagh/openliquid/internal/a2;

    .line 66
    .line 67
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/a2;->e()Z

    .line 68
    .line 69
    .line 70
    move-result v8

    .line 71
    if-eqz v8, :cond_3

    .line 72
    .line 73
    invoke-virtual {v0, v7, v6, v2}, Lcom/anagh/openliquid/internal/Launcher;->removeItem(Landroid/view/View;Lcom/anagh/openliquid/internal/i1;Z)Z

    .line 74
    .line 75
    .line 76
    invoke-virtual {v0, v6}, Lcom/anagh/openliquid/internal/Launcher;->bindAppWidget(Lcom/anagh/openliquid/internal/b2;)V

    .line 77
    .line 78
    .line 79
    iget-object v8, v6, Lcom/anagh/openliquid/internal/b2;->G:Landroid/appwidget/AppWidgetHostView;

    .line 80
    .line 81
    if-eqz v8, :cond_2

    .line 82
    .line 83
    invoke-virtual {v8}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 84
    .line 85
    .line 86
    move-result-object v8

    .line 87
    if-nez v8, :cond_3

    .line 88
    .line 89
    :cond_2
    iput-object v7, v6, Lcom/anagh/openliquid/internal/b2;->G:Landroid/appwidget/AppWidgetHostView;

    .line 90
    .line 91
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/a2;->q()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v0, v6}, Lcom/anagh/openliquid/internal/Launcher;->restoreAppWidgetToWorkspace(Lcom/anagh/openliquid/internal/b2;)V

    .line 95
    .line 96
    .line 97
    :cond_3
    add-int/lit8 v5, v5, -0x1

    .line 98
    .line 99
    goto :goto_1

    .line 100
    :cond_4
    :goto_2
    add-int/lit8 v3, v3, 0x1

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_5
    :goto_3
    return-void
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final m1()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setLayoutTransition(Landroid/animation/LayoutTransition;)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Y0()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/Workspace;->n1(I)V

    .line 13
    .line 14
    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    const/4 v0, 0x1

    .line 22
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->n1(I)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 26
    .line 27
    .line 28
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 31
    .line 32
    .line 33
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 34
    .line 35
    invoke-virtual {v0}, Landroid/util/LongSparseArray;->clear()V

    .line 36
    .line 37
    .line 38
    iget v0, p0, Lcom/anagh/openliquid/internal/Workspace;->B0:I

    .line 39
    .line 40
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->C0:I

    .line 41
    .line 42
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->T0:Z

    .line 43
    .line 44
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/Workspace;->U0:Z

    .line 45
    .line 46
    const/high16 v0, -0x40800000    # -1.0f

    .line 47
    .line 48
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 49
    .line 50
    const/4 v0, -0x1

    .line 51
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->G0:I

    .line 52
    .line 53
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->y0:Landroid/animation/LayoutTransition;

    .line 54
    .line 55
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setLayoutTransition(Landroid/animation/LayoutTransition;)V

    .line 56
    .line 57
    .line 58
    return-void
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

.method public final n1(I)V
    .locals 6

    .line 1
    const-wide/16 v0, -0x12e

    .line 2
    .line 3
    const-wide/16 v2, -0x12d

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    move-wide v4, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move-wide v4, v0

    .line 10
    :goto_0
    if-nez p1, :cond_1

    .line 11
    .line 12
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    :goto_1
    invoke-virtual {p0, v4, v5}, Lcom/anagh/openliquid/internal/Workspace;->W0(J)Lcom/anagh/openliquid/internal/CellLayout;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    if-nez v1, :cond_2

    .line 26
    .line 27
    return-void

    .line 28
    :cond_2
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 29
    .line 30
    invoke-virtual {v2, v4, v5}, Landroid/util/LongSparseArray;->remove(J)V

    .line 31
    .line 32
    .line 33
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 34
    .line 35
    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/O2;->removeView(Landroid/view/View;)V

    .line 39
    .line 40
    .line 41
    const/4 v0, 0x1

    .line 42
    const/16 v1, -0x3e9

    .line 43
    .line 44
    const/4 v2, 0x0

    .line 45
    const/4 v3, 0x0

    .line 46
    if-nez p1, :cond_6

    .line 47
    .line 48
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 49
    .line 50
    if-eqz v4, :cond_3

    .line 51
    .line 52
    invoke-interface {v4}, Lcom/anagh/openliquid/internal/N1;->p()V

    .line 53
    .line 54
    .line 55
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 56
    .line 57
    invoke-interface {v4}, Lcom/anagh/openliquid/internal/N1;->i()V

    .line 58
    .line 59
    .line 60
    iput-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->R0:Lcom/anagh/openliquid/internal/N1;

    .line 61
    .line 62
    :cond_3
    iput-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->W0:Ljava/lang/String;

    .line 63
    .line 64
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/Workspace;->T0:Z

    .line 65
    .line 66
    iget v4, p0, Lcom/anagh/openliquid/internal/Workspace;->B0:I

    .line 67
    .line 68
    iput v4, p0, Lcom/anagh/openliquid/internal/Workspace;->C0:I

    .line 69
    .line 70
    iget v4, p0, Lcom/anagh/openliquid/internal/O2;->t:I

    .line 71
    .line 72
    if-eq v4, v1, :cond_4

    .line 73
    .line 74
    sub-int/2addr v4, v0

    .line 75
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 76
    .line 77
    .line 78
    move-result v4

    .line 79
    iput v4, p0, Lcom/anagh/openliquid/internal/O2;->t:I

    .line 80
    .line 81
    goto :goto_2

    .line 82
    :cond_4
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-lez v4, :cond_5

    .line 87
    .line 88
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 89
    .line 90
    .line 91
    move-result v4

    .line 92
    sub-int/2addr v4, v0

    .line 93
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 94
    .line 95
    .line 96
    move-result v4

    .line 97
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/O2;->setCurrentPage(I)V

    .line 98
    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_5
    iget v4, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 102
    .line 103
    sub-int/2addr v4, v0

    .line 104
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 105
    .line 106
    .line 107
    move-result v4

    .line 108
    iput v4, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 109
    .line 110
    :cond_6
    :goto_2
    if-ne p1, v0, :cond_8

    .line 111
    .line 112
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 113
    .line 114
    if-eqz p1, :cond_7

    .line 115
    .line 116
    invoke-interface {p1}, Lcom/anagh/openliquid/internal/N1;->p()V

    .line 117
    .line 118
    .line 119
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 120
    .line 121
    invoke-interface {p1}, Lcom/anagh/openliquid/internal/N1;->i()V

    .line 122
    .line 123
    .line 124
    iput-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->S0:Lcom/anagh/openliquid/internal/N1;

    .line 125
    .line 126
    :cond_7
    iput-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->X0:Ljava/lang/String;

    .line 127
    .line 128
    iput-boolean v3, p0, Lcom/anagh/openliquid/internal/Workspace;->U0:Z

    .line 129
    .line 130
    iget p1, p0, Lcom/anagh/openliquid/internal/O2;->t:I

    .line 131
    .line 132
    if-ne p1, v1, :cond_8

    .line 133
    .line 134
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 135
    .line 136
    .line 137
    move-result p1

    .line 138
    if-lez p1, :cond_8

    .line 139
    .line 140
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 141
    .line 142
    .line 143
    move-result p1

    .line 144
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 145
    .line 146
    .line 147
    move-result v1

    .line 148
    if-lt p1, v1, :cond_8

    .line 149
    .line 150
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 151
    .line 152
    .line 153
    move-result p1

    .line 154
    sub-int/2addr p1, v0

    .line 155
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/O2;->setCurrentPage(I)V

    .line 156
    .line 157
    .line 158
    :cond_8
    const/high16 p1, -0x40800000    # -1.0f

    .line 159
    .line 160
    iput p1, p0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 161
    .line 162
    const/4 p1, -0x1

    .line 163
    iput p1, p0, Lcom/anagh/openliquid/internal/Workspace;->G0:I

    .line 164
    .line 165
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->Q:Z

    .line 166
    .line 167
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->P:Z

    .line 168
    .line 169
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

.method public final o1(ZLjava/lang/Runnable;IZ)V
    .locals 9

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isWorkspaceLoading()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    const-string v2, "    - workspace loading, skip"

    .line 11
    .line 12
    const-string v3, "Workspace"

    .line 13
    .line 14
    const/4 v4, 0x1

    .line 15
    if-eqz v1, :cond_0

    .line 16
    .line 17
    invoke-static {v3, v2, v4}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 18
    .line 19
    .line 20
    return-void

    .line 21
    :cond_0
    if-lez p3, :cond_1

    .line 22
    .line 23
    new-instance v0, Lcom/google/android/gms/ads/internal/util/k;

    .line 24
    .line 25
    invoke-direct {v0, p0, p1, p2, p4}, Lcom/google/android/gms/ads/internal/util/k;-><init>(Lcom/anagh/openliquid/internal/Workspace;ZLjava/lang/Runnable;Z)V

    .line 26
    .line 27
    .line 28
    int-to-long p1, p3

    .line 29
    invoke-virtual {p0, v0, p1, p2}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 30
    .line 31
    .line 32
    return-void

    .line 33
    :cond_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isWorkspaceLoading()Z

    .line 34
    .line 35
    .line 36
    move-result p1

    .line 37
    iget-object p3, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 38
    .line 39
    const-wide/16 v5, -0xc9

    .line 40
    .line 41
    if-eqz p1, :cond_2

    .line 42
    .line 43
    invoke-static {v3, v2, v4}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->a1()Z

    .line 48
    .line 49
    .line 50
    move-result p1

    .line 51
    if-nez p1, :cond_7

    .line 52
    .line 53
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    if-nez p1, :cond_3

    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_3
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    sub-int/2addr p1, v4

    .line 65
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumRightCustomPages()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    sub-int/2addr p1, v1

    .line 70
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 71
    .line 72
    .line 73
    move-result v1

    .line 74
    if-ge p1, v1, :cond_4

    .line 75
    .line 76
    goto :goto_0

    .line 77
    :cond_4
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 78
    .line 79
    .line 80
    move-result-object p1

    .line 81
    check-cast p1, Ljava/lang/Long;

    .line 82
    .line 83
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 84
    .line 85
    .line 86
    move-result-wide v1

    .line 87
    invoke-static {v1, v2}, Lcom/anagh/openliquid/internal/Workspace;->c1(J)Z

    .line 88
    .line 89
    .line 90
    move-result v3

    .line 91
    if-eqz v3, :cond_5

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_5
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 95
    .line 96
    invoke-virtual {v3, v1, v2}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v7

    .line 100
    check-cast v7, Lcom/anagh/openliquid/internal/CellLayout;

    .line 101
    .line 102
    if-nez v7, :cond_6

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :cond_6
    invoke-virtual {v7}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 106
    .line 107
    .line 108
    move-result-object v8

    .line 109
    invoke-virtual {v8}, Landroid/view/ViewGroup;->getChildCount()I

    .line 110
    .line 111
    .line 112
    move-result v8

    .line 113
    if-nez v8, :cond_7

    .line 114
    .line 115
    iget-boolean v8, v7, Lcom/anagh/openliquid/internal/CellLayout;->r:Z

    .line 116
    .line 117
    if-nez v8, :cond_7

    .line 118
    .line 119
    invoke-virtual {v3, v1, v2}, Landroid/util/LongSparseArray;->remove(J)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 123
    .line 124
    .line 125
    invoke-virtual {v3, v5, v6, v7}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 126
    .line 127
    .line 128
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 129
    .line 130
    .line 131
    move-result-object p1

    .line 132
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->x1()V

    .line 136
    .line 137
    .line 138
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getModel()Lcom/anagh/openliquid/internal/LauncherModel;

    .line 139
    .line 140
    .line 141
    move-result-object p1

    .line 142
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 143
    .line 144
    .line 145
    invoke-static {v0, p3}, Lcom/anagh/openliquid/internal/LauncherModel;->I(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 146
    .line 147
    .line 148
    :cond_7
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->a1()Z

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    if-eqz p1, :cond_9

    .line 153
    .line 154
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 155
    .line 156
    .line 157
    move-result-object p1

    .line 158
    invoke-virtual {p3, p1}, Ljava/util/ArrayList;->indexOf(Ljava/lang/Object;)I

    .line 159
    .line 160
    .line 161
    move-result p1

    .line 162
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 163
    .line 164
    .line 165
    move-result p3

    .line 166
    if-ne p3, p1, :cond_8

    .line 167
    .line 168
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 169
    .line 170
    .line 171
    move-result p1

    .line 172
    sub-int/2addr p1, v4

    .line 173
    const/16 p3, 0x190

    .line 174
    .line 175
    invoke-virtual {p0, p1, p3}, Lcom/anagh/openliquid/internal/O2;->o0(II)V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0, p3, p4, p2}, Lcom/anagh/openliquid/internal/Workspace;->N0(IZLjava/lang/Runnable;)V

    .line 179
    .line 180
    .line 181
    return-void

    .line 182
    :cond_8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 183
    .line 184
    .line 185
    move-result p1

    .line 186
    const/4 p3, 0x0

    .line 187
    invoke-virtual {p0, p1, p3}, Lcom/anagh/openliquid/internal/O2;->o0(II)V

    .line 188
    .line 189
    .line 190
    invoke-virtual {p0, p3, p4, p2}, Lcom/anagh/openliquid/internal/Workspace;->N0(IZLjava/lang/Runnable;)V

    .line 191
    .line 192
    .line 193
    return-void

    .line 194
    :cond_9
    if-eqz p4, :cond_a

    .line 195
    .line 196
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->t1()V

    .line 197
    .line 198
    .line 199
    :cond_a
    if-eqz p2, :cond_b

    .line 200
    .line 201
    invoke-interface {p2}, Ljava/lang/Runnable;->run()V

    .line 202
    .line 203
    .line 204
    :cond_b
    return-void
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

.method public final onAttachedToWindow()V
    .locals 9

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x2

    .line 4
    :try_start_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/O2;->onAttachedToWindow()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    .line 6
    .line 7
    goto :goto_0

    .line 8
    :catchall_0
    nop

    .line 9
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 10
    .line 11
    .line 12
    move-result-object v3

    .line 13
    iput-object v3, p0, Lcom/anagh/openliquid/internal/Workspace;->A0:Landroid/os/IBinder;

    .line 14
    .line 15
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->v1:Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;

    .line 16
    .line 17
    invoke-virtual {v4, v3}, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->a(Landroid/os/IBinder;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->computeScroll()V

    .line 21
    .line 22
    .line 23
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Workspace;->d1:Lcom/anagh/openliquid/internal/d0;

    .line 24
    .line 25
    if-eqz v3, :cond_0

    .line 26
    .line 27
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->A0:Landroid/os/IBinder;

    .line 28
    .line 29
    iput-object v4, v3, Lcom/anagh/openliquid/internal/d0;->n:Landroid/os/IBinder;

    .line 30
    .line 31
    :cond_0
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 32
    .line 33
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->A0:Landroid/os/IBinder;

    .line 34
    .line 35
    :try_start_1
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 36
    .line 37
    const/16 v6, 0x1c

    .line 38
    .line 39
    if-lt v5, v6, :cond_1

    .line 40
    .line 41
    const-string v5, "Landroid/app/WallpaperManager;"

    .line 42
    .line 43
    filled-new-array {v5}, [Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-static {v5}, Lorg/lsposed/hiddenapibypass/i;->a([Ljava/lang/String;)V

    .line 48
    .line 49
    .line 50
    invoke-static {v3}, Landroid/app/WallpaperManager;->getInstance(Landroid/content/Context;)Landroid/app/WallpaperManager;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    const-class v5, Landroid/app/WallpaperManager;

    .line 55
    .line 56
    const-string v6, "setWallpaperZoomOut"

    .line 57
    .line 58
    new-array v7, v2, [Ljava/lang/Class;

    .line 59
    .line 60
    const-class v8, Landroid/os/IBinder;

    .line 61
    .line 62
    aput-object v8, v7, v1

    .line 63
    .line 64
    sget-object v8, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 65
    .line 66
    aput-object v8, v7, v0

    .line 67
    .line 68
    invoke-virtual {v5, v6, v7}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 69
    .line 70
    .line 71
    move-result-object v5

    .line 72
    const/high16 v6, 0x3f800000    # 1.0f

    .line 73
    .line 74
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 75
    .line 76
    .line 77
    move-result-object v6

    .line 78
    new-array v2, v2, [Ljava/lang/Object;

    .line 79
    .line 80
    aput-object v4, v2, v1

    .line 81
    .line 82
    aput-object v6, v2, v0

    .line 83
    .line 84
    invoke-virtual {v5, v3, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 85
    .line 86
    .line 87
    :catch_0
    :catchall_1
    :cond_1
    return-void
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

.method public final onChildViewAdded(Landroid/view/View;Landroid/view/View;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    instance-of v0, p2, Lcom/anagh/openliquid/internal/CellLayout;

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    move-object v0, p2

    .line 12
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 13
    .line 14
    invoke-virtual {v0, p0}, Lcom/anagh/openliquid/internal/CellLayout;->setOnInterceptTouchListener(Landroid/view/View$OnTouchListener;)V

    .line 15
    .line 16
    .line 17
    const/4 v1, 0x1

    .line 18
    invoke-virtual {v0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 19
    .line 20
    .line 21
    const/4 v1, 0x2

    .line 22
    invoke-virtual {v0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 23
    .line 24
    .line 25
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 26
    .line 27
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->isShaking()Z

    .line 28
    .line 29
    .line 30
    move-result v1

    .line 31
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/CellLayout;->setIsShaking(Z)V

    .line 32
    .line 33
    .line 34
    invoke-super {p0, p1, p2}, Lcom/anagh/openliquid/internal/O2;->onChildViewAdded(Landroid/view/View;Landroid/view/View;)V

    .line 35
    .line 36
    .line 37
    return-void

    .line 38
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    .line 40
    const-string p2, "A Workspace can only have CellLayout children."

    .line 41
    .line 42
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    .line 44
    .line 45
    throw p1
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

.method public final onDetachedFromWindow()V
    .locals 2

    .line 1
    :try_start_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/O2;->onDetachedFromWindow()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    .line 3
    .line 4
    :catchall_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->v1:Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->a(Landroid/os/IBinder;)V

    .line 8
    .line 9
    .line 10
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->A0:Landroid/os/IBinder;

    .line 11
    .line 12
    return-void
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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->onDraw(Landroid/graphics/Canvas;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    if-eqz p1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getModel()Lcom/anagh/openliquid/internal/LauncherModel;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getModel()Lcom/anagh/openliquid/internal/LauncherModel;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    sget-object p1, Lcom/anagh/openliquid/internal/LauncherModel;->C:Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 28
    .line 29
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->S1:Lcom/anagh/openliquid/internal/n3;

    .line 30
    .line 31
    invoke-virtual {p0, p1}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 32
    .line 33
    .line 34
    :cond_0
    return-void
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final onGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 16
    .line 17
    .line 18
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/O2;->onGenericMotionEvent(Landroid/view/MotionEvent;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1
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

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 13

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->e1:[I

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->isWidgetConfigOverlayShowing()Z

    .line 9
    .line 10
    .line 11
    move-result v3

    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    if-eqz v1, :cond_3

    .line 16
    .line 17
    iget-object v1, v1, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 18
    .line 19
    if-eqz v1, :cond_3

    .line 20
    .line 21
    iget-object v3, v1, Lo3/d;->r:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsList;

    .line 22
    .line 23
    if-eqz v3, :cond_1

    .line 24
    .line 25
    invoke-virtual {v3}, Landroid/view/View;->getVisibility()I

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-eqz v3, :cond_2

    .line 30
    .line 31
    :cond_1
    iget-object v1, v1, Lo3/d;->s:Lcom/anagh/openliquid/internal/leftpage/SlidingUpWidgetsAppStyle;

    .line 32
    .line 33
    if-eqz v1, :cond_3

    .line 34
    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getVisibility()I

    .line 36
    .line 37
    .line 38
    move-result v1

    .line 39
    if-nez v1, :cond_3

    .line 40
    .line 41
    :cond_2
    :goto_0
    return v2

    .line 42
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 43
    .line 44
    .line 45
    move-result v1

    .line 46
    and-int/lit16 v1, v1, 0xff

    .line 47
    .line 48
    if-eqz v1, :cond_c

    .line 49
    .line 50
    const/4 v3, 0x1

    .line 51
    if-eq v1, v3, :cond_4

    .line 52
    .line 53
    const/4 v4, 0x6

    .line 54
    if-eq v1, v4, :cond_4

    .line 55
    .line 56
    goto/16 :goto_6

    .line 57
    .line 58
    :cond_4
    iget v1, p0, Lcom/anagh/openliquid/internal/O2;->O:I

    .line 59
    .line 60
    if-nez v1, :cond_d

    .line 61
    .line 62
    iget v1, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 63
    .line 64
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 65
    .line 66
    .line 67
    move-result-object v1

    .line 68
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 69
    .line 70
    if-eqz v1, :cond_d

    .line 71
    .line 72
    :try_start_0
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-virtual {p0, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 76
    .line 77
    .line 78
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    .line 79
    .line 80
    .line 81
    move-result v4

    .line 82
    aget v5, v0, v2

    .line 83
    .line 84
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getX(I)F

    .line 85
    .line 86
    .line 87
    move-result v6

    .line 88
    float-to-int v6, v6

    .line 89
    add-int/2addr v5, v6

    .line 90
    aput v5, v0, v2

    .line 91
    .line 92
    aget v5, v0, v3

    .line 93
    .line 94
    invoke-virtual {p1, v4}, Landroid/view/MotionEvent;->getY(I)F

    .line 95
    .line 96
    .line 97
    move-result v4

    .line 98
    float-to-int v4, v4

    .line 99
    add-int/2addr v5, v4

    .line 100
    aput v5, v0, v3

    .line 101
    .line 102
    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    .line 103
    .line 104
    .line 105
    move-result-object v7

    .line 106
    if-nez v7, :cond_5

    .line 107
    .line 108
    goto :goto_3

    .line 109
    :cond_5
    iget-object v6, p0, Lcom/anagh/openliquid/internal/Workspace;->z0:Landroid/app/WallpaperManager;

    .line 110
    .line 111
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getAction()I

    .line 112
    .line 113
    .line 114
    move-result v4

    .line 115
    if-ne v4, v3, :cond_6

    .line 116
    .line 117
    const-string v4, "android.wallpaper.tap"

    .line 118
    .line 119
    :goto_1
    move-object v8, v4

    .line 120
    goto :goto_2

    .line 121
    :cond_6
    const-string v4, "android.wallpaper.secondaryTap"

    .line 122
    .line 123
    goto :goto_1

    .line 124
    :goto_2
    aget v9, v0, v2

    .line 125
    .line 126
    aget v10, v0, v3

    .line 127
    .line 128
    const/4 v11, 0x0

    .line 129
    const/4 v12, 0x0

    .line 130
    invoke-virtual/range {v6 .. v12}, Landroid/app/WallpaperManager;->sendWallpaperCommand(Landroid/os/IBinder;Ljava/lang/String;IIILandroid/os/Bundle;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 131
    .line 132
    .line 133
    :catchall_0
    :goto_3
    :try_start_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 134
    .line 135
    .line 136
    move-result v4

    .line 137
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 138
    .line 139
    .line 140
    move-result v5

    .line 141
    int-to-float v5, v5

    .line 142
    sub-float/2addr v4, v5

    .line 143
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 144
    .line 145
    .line 146
    move-result v5

    .line 147
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 148
    .line 149
    .line 150
    move-result v6

    .line 151
    int-to-float v6, v6

    .line 152
    sub-float/2addr v5, v6

    .line 153
    float-to-int v6, v4

    .line 154
    float-to-int v7, v5

    .line 155
    invoke-virtual {v1, v6, v7, v0}, Lcom/anagh/openliquid/internal/CellLayout;->C(II[I)V

    .line 156
    .line 157
    .line 158
    aget v6, v0, v2

    .line 159
    .line 160
    aget v0, v0, v3

    .line 161
    .line 162
    iget-object v7, v1, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 163
    .line 164
    invoke-virtual {v7, v6, v0}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    if-eqz v0, :cond_7

    .line 169
    .line 170
    iput v2, p0, Lcom/anagh/openliquid/internal/Workspace;->W1:I

    .line 171
    .line 172
    goto/16 :goto_6

    .line 173
    .line 174
    :cond_7
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    if-eqz v0, :cond_9

    .line 179
    .line 180
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 181
    .line 182
    .line 183
    move-result v1

    .line 184
    const/4 v6, 0x0

    .line 185
    :goto_4
    if-ge v6, v1, :cond_9

    .line 186
    .line 187
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 188
    .line 189
    .line 190
    move-result-object v7

    .line 191
    if-eqz v7, :cond_8

    .line 192
    .line 193
    invoke-virtual {v7}, Landroid/view/View;->getVisibility()I

    .line 194
    .line 195
    .line 196
    move-result v8

    .line 197
    if-nez v8, :cond_8

    .line 198
    .line 199
    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    .line 200
    .line 201
    .line 202
    move-result v8

    .line 203
    int-to-float v8, v8

    .line 204
    cmpl-float v8, v4, v8

    .line 205
    .line 206
    if-ltz v8, :cond_8

    .line 207
    .line 208
    invoke-virtual {v7}, Landroid/view/View;->getRight()I

    .line 209
    .line 210
    .line 211
    move-result v8

    .line 212
    int-to-float v8, v8

    .line 213
    cmpg-float v8, v4, v8

    .line 214
    .line 215
    if-gtz v8, :cond_8

    .line 216
    .line 217
    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    .line 218
    .line 219
    .line 220
    move-result v8

    .line 221
    int-to-float v8, v8

    .line 222
    cmpl-float v8, v5, v8

    .line 223
    .line 224
    if-ltz v8, :cond_8

    .line 225
    .line 226
    invoke-virtual {v7}, Landroid/view/View;->getBottom()I

    .line 227
    .line 228
    .line 229
    move-result v7

    .line 230
    int-to-float v7, v7

    .line 231
    cmpg-float v7, v5, v7

    .line 232
    .line 233
    if-gtz v7, :cond_8

    .line 234
    .line 235
    iput v2, p0, Lcom/anagh/openliquid/internal/Workspace;->W1:I

    .line 236
    .line 237
    goto :goto_6

    .line 238
    :cond_8
    add-int/lit8 v6, v6, 0x1

    .line 239
    .line 240
    goto :goto_4

    .line 241
    :cond_9
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    .line 242
    .line 243
    .line 244
    move-result-wide v0

    .line 245
    iget-wide v4, p0, Lcom/anagh/openliquid/internal/Workspace;->V1:J

    .line 246
    .line 247
    sub-long v4, v0, v4

    .line 248
    .line 249
    const-wide/16 v6, 0x1f4

    .line 250
    .line 251
    cmp-long v8, v4, v6

    .line 252
    .line 253
    if-gtz v8, :cond_a

    .line 254
    .line 255
    iget v4, p0, Lcom/anagh/openliquid/internal/Workspace;->W1:I

    .line 256
    .line 257
    add-int/2addr v4, v3

    .line 258
    iput v4, p0, Lcom/anagh/openliquid/internal/Workspace;->W1:I

    .line 259
    .line 260
    goto :goto_5

    .line 261
    :cond_a
    iput v3, p0, Lcom/anagh/openliquid/internal/Workspace;->W1:I

    .line 262
    .line 263
    :goto_5
    iput-wide v0, p0, Lcom/anagh/openliquid/internal/Workspace;->V1:J

    .line 264
    .line 265
    iget v0, p0, Lcom/anagh/openliquid/internal/Workspace;->W1:I

    .line 266
    .line 267
    const/16 v1, 0xa

    .line 268
    .line 269
    if-lt v0, v1, :cond_d

    .line 270
    .line 271
    iput v2, p0, Lcom/anagh/openliquid/internal/Workspace;->W1:I

    .line 272
    .line 273
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 274
    .line 275
    .line 276
    move-result-object v0

    .line 277
    invoke-static {v0}, Lm3/n;->g(Landroid/content/Context;)Landroid/app/Activity;

    .line 278
    .line 279
    .line 280
    move-result-object v0

    .line 281
    if-eqz v0, :cond_d

    .line 282
    .line 283
    invoke-virtual {v0}, Landroid/app/Activity;->isFinishing()Z

    .line 284
    .line 285
    .line 286
    move-result v1

    .line 287
    if-nez v1, :cond_d

    .line 288
    .line 289
    invoke-virtual {v0}, Landroid/app/Activity;->isDestroyed()Z

    .line 290
    .line 291
    .line 292
    move-result v1

    .line 293
    if-eqz v1, :cond_b

    .line 294
    .line 295
    goto :goto_6

    .line 296
    :cond_b
    new-instance v1, LD/a;

    .line 297
    .line 298
    const/4 v2, 0x1

    .line 299
    invoke-direct {v1, v0, v2}, LD/a;-><init>(Landroid/app/Activity;I)V

    .line 300
    .line 301
    .line 302
    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 303
    .line 304
    .line 305
    goto :goto_6

    .line 306
    :cond_c
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 307
    .line 308
    .line 309
    move-result v0

    .line 310
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->F1:F

    .line 311
    .line 312
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 313
    .line 314
    .line 315
    move-result v0

    .line 316
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->G1:F

    .line 317
    .line 318
    :catchall_1
    :cond_d
    :goto_6
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/O2;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 319
    .line 320
    .line 321
    move-result p1

    .line 322
    return p1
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
.end method

.method public final onLayout(ZIIII)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->q:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 6
    .line 7
    if-ltz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    if-ge v0, v1, :cond_0

    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->v1:Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;

    .line 16
    .line 17
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->b()V

    .line 18
    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->v1:Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;

    .line 21
    .line 22
    iget-object v1, v0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->e:Landroid/os/IBinder;

    .line 23
    .line 24
    if-eqz v1, :cond_0

    .line 25
    .line 26
    iget-object v0, v0, Lcom/anagh/openliquid/internal/util/WallpaperOffsetInterpolator;->c:Lw3/n0;

    .line 27
    .line 28
    const/4 v2, 0x5

    .line 29
    invoke-static {v0, v2, v1}, Landroid/os/Message;->obtain(Landroid/os/Handler;ILjava/lang/Object;)Landroid/os/Message;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-super/range {p0 .. p5}, Lcom/anagh/openliquid/internal/O2;->onLayout(ZIIII)V

    .line 37
    .line 38
    .line 39
    return-void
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

.method public final onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z
    .locals 1

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isAppsViewVisible()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getOpenFolder()Lcom/anagh/openliquid/internal/Folder;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {v0, p1, p2}, Landroid/view/View;->requestFocus(ILandroid/graphics/Rect;)Z

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_0
    invoke-super {p0, p1, p2}, Lcom/anagh/openliquid/internal/O2;->onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_1
    const/4 p1, 0x0

    .line 29
    return p1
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

.method public final onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    if-nez p2, :cond_1

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 8
    .line 9
    .line 10
    move-result p2

    .line 11
    if-nez p2, :cond_0

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    iget p2, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 18
    .line 19
    if-eq p1, p2, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const/4 p1, 0x0

    .line 23
    return p1

    .line 24
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 25
    return p1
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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isWidgetConfigOverlayShowing()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    return p1

    .line 13
    :cond_0
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/O2;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    return p1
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

.method public final onWindowVisibilityChanged(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/Launcher;->onWindowVisibilityChanged(I)V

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

.method public final p1(Ljava/util/HashSet;Lcom/anagh/openliquid/internal/compat/q;)V
    .locals 14

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getWorkspaceAndHotseatCellLayouts()Ljava/util/ArrayList;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    :cond_0
    :goto_0
    if-ge v3, v1, :cond_6

    .line 18
    .line 19
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    add-int/lit8 v3, v3, 0x1

    .line 24
    .line 25
    check-cast v4, Lcom/anagh/openliquid/internal/CellLayout;

    .line 26
    .line 27
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 28
    .line 29
    .line 30
    move-result-object v5

    .line 31
    new-instance v11, Ljava/util/HashMap;

    .line 32
    .line 33
    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V

    .line 34
    .line 35
    .line 36
    const/4 v6, 0x0

    .line 37
    :goto_1
    invoke-virtual {v5}, Landroid/view/ViewGroup;->getChildCount()I

    .line 38
    .line 39
    .line 40
    move-result v7

    .line 41
    if-ge v6, v7, :cond_1

    .line 42
    .line 43
    invoke-virtual {v5, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 44
    .line 45
    .line 46
    move-result-object v7

    .line 47
    invoke-virtual {v7}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 48
    .line 49
    .line 50
    move-result-object v8

    .line 51
    check-cast v8, Lcom/anagh/openliquid/internal/i1;

    .line 52
    .line 53
    invoke-virtual {v11, v8, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    add-int/lit8 v6, v6, 0x1

    .line 57
    .line 58
    goto :goto_1

    .line 59
    :cond_1
    new-instance v10, Ljava/util/ArrayList;

    .line 60
    .line 61
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 62
    .line 63
    .line 64
    new-instance v9, Ljava/util/HashMap;

    .line 65
    .line 66
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 67
    .line 68
    .line 69
    new-instance v6, LB1/n;

    .line 70
    .line 71
    const/16 v12, 0x13

    .line 72
    .line 73
    move-object v7, p1

    .line 74
    move-object/from16 v8, p2

    .line 75
    .line 76
    invoke-direct/range {v6 .. v12}, LB1/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v11}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 80
    .line 81
    .line 82
    move-result-object v7

    .line 83
    invoke-static {v7, v6}, Lcom/anagh/openliquid/internal/LauncherModel;->i(Ljava/lang/Iterable;Lcom/anagh/openliquid/internal/n2;)Ljava/util/ArrayList;

    .line 84
    .line 85
    .line 86
    invoke-virtual {v9}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 87
    .line 88
    .line 89
    move-result-object v6

    .line 90
    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 91
    .line 92
    .line 93
    move-result-object v6

    .line 94
    :cond_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 95
    .line 96
    .line 97
    move-result v7

    .line 98
    if-eqz v7, :cond_3

    .line 99
    .line 100
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 101
    .line 102
    .line 103
    move-result-object v7

    .line 104
    check-cast v7, Lcom/anagh/openliquid/internal/P0;

    .line 105
    .line 106
    invoke-virtual {v9, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v8

    .line 110
    check-cast v8, Ljava/util/ArrayList;

    .line 111
    .line 112
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 113
    .line 114
    .line 115
    move-result v11

    .line 116
    const/4 v12, 0x0

    .line 117
    :goto_2
    if-ge v12, v11, :cond_2

    .line 118
    .line 119
    invoke-virtual {v8, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v13

    .line 123
    add-int/lit8 v12, v12, 0x1

    .line 124
    .line 125
    check-cast v13, Lcom/anagh/openliquid/internal/W2;

    .line 126
    .line 127
    invoke-virtual {v7, v13}, Lcom/anagh/openliquid/internal/P0;->g(Lcom/anagh/openliquid/internal/W2;)V

    .line 128
    .line 129
    .line 130
    goto :goto_2

    .line 131
    :cond_3
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 132
    .line 133
    .line 134
    move-result v6

    .line 135
    const/4 v7, 0x0

    .line 136
    :cond_4
    :goto_3
    if-ge v7, v6, :cond_5

    .line 137
    .line 138
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 139
    .line 140
    .line 141
    move-result-object v8

    .line 142
    add-int/lit8 v7, v7, 0x1

    .line 143
    .line 144
    check-cast v8, Landroid/view/View;

    .line 145
    .line 146
    invoke-virtual {v4, v8}, Lcom/anagh/openliquid/internal/CellLayout;->removeViewInLayout(Landroid/view/View;)V

    .line 147
    .line 148
    .line 149
    instance-of v9, v8, Lcom/anagh/openliquid/internal/q0;

    .line 150
    .line 151
    if-eqz v9, :cond_4

    .line 152
    .line 153
    iget-object v9, p0, Lcom/anagh/openliquid/internal/Workspace;->d1:Lcom/anagh/openliquid/internal/d0;

    .line 154
    .line 155
    check-cast v8, Lcom/anagh/openliquid/internal/q0;

    .line 156
    .line 157
    iget-object v9, v9, Lcom/anagh/openliquid/internal/d0;->l:Ljava/util/ArrayList;

    .line 158
    .line 159
    invoke-virtual {v9, v8}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 160
    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_5
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 164
    .line 165
    .line 166
    move-result v4

    .line 167
    if-lez v4, :cond_0

    .line 168
    .line 169
    invoke-virtual {v5}, Landroid/view/View;->requestLayout()V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v5}, Landroid/view/View;->invalidate()V

    .line 173
    .line 174
    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :cond_6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->t1()V

    .line 178
    .line 179
    .line 180
    return-void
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

.method public final performClick()Z
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/view/ViewGroup;->performClick()Z

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    return v0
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

.method public final q(Z)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 3
    .line 4
    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x2

    .line 7
    if-ge v0, v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 14
    .line 15
    invoke-virtual {v1, v2, p1}, Lcom/anagh/openliquid/internal/CellLayout;->n(IZ)V

    .line 16
    .line 17
    .line 18
    add-int/lit8 v0, v0, 0x1

    .line 19
    .line 20
    goto :goto_0

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    if-eqz p1, :cond_1

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {p0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 27
    .line 28
    .line 29
    goto :goto_1

    .line 30
    :cond_1
    invoke-virtual {p0, v0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 31
    .line 32
    .line 33
    :goto_1
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Hotseat;->getLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-virtual {v0, v2, p1}, Lcom/anagh/openliquid/internal/CellLayout;->n(IZ)V

    .line 42
    .line 43
    .line 44
    return-void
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
.end method

.method public final q1(Ljava/util/HashSet;Lcom/anagh/openliquid/internal/compat/q;)V
    .locals 10

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    new-instance v0, Ljava/util/HashSet;

    .line 8
    .line 9
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 10
    .line 11
    .line 12
    new-instance v1, Ljava/util/HashSet;

    .line 13
    .line 14
    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    .line 15
    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getWorkspaceAndHotseatCellLayouts()Ljava/util/ArrayList;

    .line 18
    .line 19
    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    :cond_0
    if-ge v5, v3, :cond_1

    .line 28
    .line 29
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v6

    .line 33
    add-int/lit8 v5, v5, 0x1

    .line 34
    .line 35
    check-cast v6, Lcom/anagh/openliquid/internal/CellLayout;

    .line 36
    .line 37
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 38
    .line 39
    .line 40
    move-result-object v6

    .line 41
    invoke-virtual {v6}, Landroid/view/ViewGroup;->getChildCount()I

    .line 42
    .line 43
    .line 44
    move-result v7

    .line 45
    const/4 v8, 0x0

    .line 46
    :goto_0
    if-ge v8, v7, :cond_0

    .line 47
    .line 48
    invoke-virtual {v6, v8}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 49
    .line 50
    .line 51
    move-result-object v9

    .line 52
    invoke-virtual {v9}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v9

    .line 56
    check-cast v9, Lcom/anagh/openliquid/internal/i1;

    .line 57
    .line 58
    invoke-virtual {v0, v9}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 59
    .line 60
    .line 61
    add-int/lit8 v8, v8, 0x1

    .line 62
    .line 63
    goto :goto_0

    .line 64
    :cond_1
    new-instance v2, Lg2/e;

    .line 65
    .line 66
    const/16 v3, 0x16

    .line 67
    .line 68
    invoke-direct {v2, p1, p2, v1, v3}, Lg2/e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 69
    .line 70
    .line 71
    invoke-static {v0, v2}, Lcom/anagh/openliquid/internal/LauncherModel;->i(Ljava/lang/Iterable;Lcom/anagh/openliquid/internal/n2;)Ljava/util/ArrayList;

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, v1, p2}, Lcom/anagh/openliquid/internal/Workspace;->p1(Ljava/util/HashSet;Lcom/anagh/openliquid/internal/compat/q;)V

    .line 75
    .line 76
    .line 77
    return-void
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
.end method

.method public final r()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 8
    .line 9
    iget-boolean v0, v0, Lcom/anagh/openliquid/internal/g1;->b:Z

    .line 10
    .line 11
    return v0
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

.method public final r1(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->U0(Landroid/view/View;)Lcom/anagh/openliquid/internal/CellLayout;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/CellLayout;->removeView(Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object v0, Lcom/anagh/openliquid/internal/T1;->h:Ljava/lang/ref/WeakReference;

    .line 15
    .line 16
    :goto_0
    instance-of v0, p1, Lcom/anagh/openliquid/internal/q0;

    .line 17
    .line 18
    if-eqz v0, :cond_1

    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->d1:Lcom/anagh/openliquid/internal/d0;

    .line 21
    .line 22
    check-cast p1, Lcom/anagh/openliquid/internal/q0;

    .line 23
    .line 24
    iget-object v0, v0, Lcom/anagh/openliquid/internal/d0;->l:Ljava/util/ArrayList;

    .line 25
    .line 26
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    :cond_1
    return-void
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

.method public final s(Lcom/anagh/openliquid/internal/p0;)V
    .locals 49

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    iget v1, v0, Lcom/anagh/openliquid/internal/Workspace;->D1:F

    .line 6
    .line 7
    const/4 v12, 0x1

    .line 8
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 12
    .line 13
    invoke-virtual {v10, v2}, Lcom/anagh/openliquid/internal/p0;->a([F)[F

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    iput-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 18
    .line 19
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->a1:Lcom/anagh/openliquid/internal/CellLayout;

    .line 20
    .line 21
    iget-object v11, v0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 22
    .line 23
    const/4 v9, 0x0

    .line 24
    if-eqz v2, :cond_1

    .line 25
    .line 26
    invoke-virtual {v11, v2}, Lcom/anagh/openliquid/internal/Launcher;->isHotseatLayout(Landroid/view/View;)Z

    .line 27
    .line 28
    .line 29
    move-result v3

    .line 30
    if-eqz v3, :cond_0

    .line 31
    .line 32
    invoke-virtual {v11}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 37
    .line 38
    invoke-virtual {v0, v3, v4}, Lcom/anagh/openliquid/internal/Workspace;->j1(Lcom/anagh/openliquid/internal/Hotseat;[F)V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 43
    .line 44
    invoke-static {v2, v3, v9}, Lcom/anagh/openliquid/internal/Workspace;->i1(Landroid/view/View;[FLandroid/graphics/Matrix;)V

    .line 45
    .line 46
    .line 47
    :cond_1
    :goto_0
    iget-object v3, v10, Lcom/anagh/openliquid/internal/p0;->h:Lcom/anagh/openliquid/internal/m0;

    .line 48
    .line 49
    const/4 v13, 0x0

    .line 50
    const/4 v15, 0x4

    .line 51
    const-wide/16 v24, -0x65

    .line 52
    .line 53
    if-eq v3, v0, :cond_19

    .line 54
    .line 55
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 56
    .line 57
    aget v7, v3, v13

    .line 58
    .line 59
    float-to-int v7, v7

    .line 60
    aget v3, v3, v12

    .line 61
    .line 62
    float-to-int v3, v3

    .line 63
    filled-new-array {v7, v3}, [I

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    iget-object v7, v10, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 68
    .line 69
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 70
    .line 71
    .line 72
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-object/from16 v26, v9

    .line 79
    .line 80
    new-instance v9, Lcom/anagh/openliquid/internal/n3;

    .line 81
    .line 82
    invoke-direct {v9, v0, v12}, Lcom/anagh/openliquid/internal/n3;-><init>(Lcom/anagh/openliquid/internal/Workspace;I)V

    .line 83
    .line 84
    .line 85
    move-object v8, v7

    .line 86
    check-cast v8, Lcom/anagh/openliquid/internal/i1;

    .line 87
    .line 88
    iget v4, v8, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 89
    .line 90
    iget v5, v8, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 91
    .line 92
    iget-object v6, v0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 93
    .line 94
    if-eqz v6, :cond_2

    .line 95
    .line 96
    iget v4, v6, Lcom/anagh/openliquid/internal/J;->d:I

    .line 97
    .line 98
    iget v5, v6, Lcom/anagh/openliquid/internal/J;->e:I

    .line 99
    .line 100
    :cond_2
    move v6, v5

    .line 101
    move v5, v4

    .line 102
    invoke-virtual {v11, v2}, Lcom/anagh/openliquid/internal/Launcher;->isHotseatLayout(Landroid/view/View;)Z

    .line 103
    .line 104
    .line 105
    move-result v4

    .line 106
    if-eqz v4, :cond_3

    .line 107
    .line 108
    move-wide/from16 v29, v24

    .line 109
    .line 110
    :goto_1
    const/16 v19, 0x0

    .line 111
    .line 112
    goto :goto_2

    .line 113
    :cond_3
    const-wide/16 v29, -0x64

    .line 114
    .line 115
    goto :goto_1

    .line 116
    :goto_2
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/Workspace;->R0(Lcom/anagh/openliquid/internal/CellLayout;)J

    .line 117
    .line 118
    .line 119
    move-result-wide v12

    .line 120
    invoke-virtual {v11, v2}, Lcom/anagh/openliquid/internal/Launcher;->isHotseatLayout(Landroid/view/View;)Z

    .line 121
    .line 122
    .line 123
    move-result v4

    .line 124
    if-nez v4, :cond_4

    .line 125
    .line 126
    iget v4, v0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 127
    .line 128
    invoke-virtual {v0, v4}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 129
    .line 130
    .line 131
    move-result-wide v17

    .line 132
    cmp-long v4, v12, v17

    .line 133
    .line 134
    if-eqz v4, :cond_4

    .line 135
    .line 136
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 137
    .line 138
    sget-object v14, Lcom/anagh/openliquid/internal/t3;->n:Lcom/anagh/openliquid/internal/t3;

    .line 139
    .line 140
    if-eq v4, v14, :cond_4

    .line 141
    .line 142
    invoke-virtual {v0, v12, v13}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 143
    .line 144
    .line 145
    move-result v4

    .line 146
    const/16 v14, 0x3b6

    .line 147
    .line 148
    invoke-virtual {v0, v4, v14}, Lcom/anagh/openliquid/internal/O2;->o0(II)V

    .line 149
    .line 150
    .line 151
    :cond_4
    instance-of v4, v8, Lcom/anagh/openliquid/internal/Q2;

    .line 152
    .line 153
    if-eqz v4, :cond_13

    .line 154
    .line 155
    move-object v9, v7

    .line 156
    check-cast v9, Lcom/anagh/openliquid/internal/Q2;

    .line 157
    .line 158
    iget v4, v9, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 159
    .line 160
    const/4 v14, 0x1

    .line 161
    if-ne v4, v14, :cond_8

    .line 162
    .line 163
    move-object v4, v3

    .line 164
    aget v3, v4, v19

    .line 165
    .line 166
    aget v4, v4, v14

    .line 167
    .line 168
    move-object v7, v8

    .line 169
    iget-object v8, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 170
    .line 171
    move-object/from16 v36, v7

    .line 172
    .line 173
    move-object v7, v2

    .line 174
    const/4 v2, 0x2

    .line 175
    invoke-static/range {v3 .. v8}, Lcom/anagh/openliquid/internal/Workspace;->O0(IIIILcom/anagh/openliquid/internal/CellLayout;[I)[I

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    move-object v4, v7

    .line 180
    iput-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 181
    .line 182
    iget-object v5, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 183
    .line 184
    aget v6, v5, v19

    .line 185
    .line 186
    aget v5, v5, v14

    .line 187
    .line 188
    invoke-virtual {v4, v6, v5, v3}, Lcom/anagh/openliquid/internal/CellLayout;->t(FF[I)F

    .line 189
    .line 190
    .line 191
    move-result v3

    .line 192
    iget-object v5, v10, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 193
    .line 194
    check-cast v5, Lcom/anagh/openliquid/internal/i1;

    .line 195
    .line 196
    iget-object v6, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 197
    .line 198
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 199
    .line 200
    .line 201
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    iget-object v7, v4, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 205
    .line 206
    cmpl-float v8, v3, v1

    .line 207
    .line 208
    if-lez v8, :cond_5

    .line 209
    .line 210
    const/4 v5, 0x0

    .line 211
    goto :goto_3

    .line 212
    :cond_5
    aget v8, v6, v19

    .line 213
    .line 214
    const/4 v14, 0x1

    .line 215
    aget v6, v6, v14

    .line 216
    .line 217
    invoke-virtual {v7, v8, v6}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 218
    .line 219
    .line 220
    move-result-object v6

    .line 221
    invoke-virtual {v0, v6, v5, v14}, Lcom/anagh/openliquid/internal/Workspace;->z1(Landroid/view/View;Lcom/anagh/openliquid/internal/i1;Z)Z

    .line 222
    .line 223
    .line 224
    move-result v5

    .line 225
    :goto_3
    if-nez v5, :cond_7

    .line 226
    .line 227
    iget-object v5, v10, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 228
    .line 229
    iget-object v6, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 230
    .line 231
    invoke-static {v5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 232
    .line 233
    .line 234
    invoke-static {v4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 235
    .line 236
    .line 237
    cmpl-float v1, v3, v1

    .line 238
    .line 239
    if-lez v1, :cond_6

    .line 240
    .line 241
    const/4 v1, 0x0

    .line 242
    goto :goto_4

    .line 243
    :cond_6
    aget v1, v6, v19

    .line 244
    .line 245
    const/16 v35, 0x1

    .line 246
    .line 247
    aget v3, v6, v35

    .line 248
    .line 249
    invoke-virtual {v7, v1, v3}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 250
    .line 251
    .line 252
    move-result-object v1

    .line 253
    invoke-static {v1, v5}, Lcom/anagh/openliquid/internal/Workspace;->y1(Landroid/view/View;Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    move-result v1

    .line 257
    :goto_4
    if-eqz v1, :cond_9

    .line 258
    .line 259
    :cond_7
    const/4 v1, 0x0

    .line 260
    goto :goto_5

    .line 261
    :cond_8
    move-object v4, v2

    .line 262
    move-object/from16 v36, v8

    .line 263
    .line 264
    const/4 v2, 0x2

    .line 265
    :cond_9
    const/4 v1, 0x1

    .line 266
    :goto_5
    iget-object v3, v10, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 267
    .line 268
    move-object v7, v3

    .line 269
    check-cast v7, Lcom/anagh/openliquid/internal/i1;

    .line 270
    .line 271
    if-eqz v1, :cond_d

    .line 272
    .line 273
    iget v1, v7, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 274
    .line 275
    iget v3, v7, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 276
    .line 277
    iget v5, v7, Lcom/anagh/openliquid/internal/i1;->s:I

    .line 278
    .line 279
    if-lez v5, :cond_a

    .line 280
    .line 281
    iget v6, v7, Lcom/anagh/openliquid/internal/i1;->t:I

    .line 282
    .line 283
    if-lez v6, :cond_a

    .line 284
    .line 285
    move/from16 v16, v5

    .line 286
    .line 287
    move/from16 v17, v6

    .line 288
    .line 289
    goto :goto_6

    .line 290
    :cond_a
    move/from16 v16, v1

    .line 291
    .line 292
    move/from16 v17, v3

    .line 293
    .line 294
    :goto_6
    new-array v1, v2, [I

    .line 295
    .line 296
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 297
    .line 298
    aget v3, v2, v19

    .line 299
    .line 300
    float-to-int v14, v3

    .line 301
    const/16 v35, 0x1

    .line 302
    .line 303
    aget v2, v2, v35

    .line 304
    .line 305
    float-to-int v2, v2

    .line 306
    move-object/from16 v8, v36

    .line 307
    .line 308
    iget v3, v8, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 309
    .line 310
    iget v5, v8, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 311
    .line 312
    iget-object v6, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 313
    .line 314
    const/16 v23, 0x3

    .line 315
    .line 316
    const/16 v18, 0x5

    .line 317
    .line 318
    const/16 v20, 0x0

    .line 319
    .line 320
    move-object/from16 v22, v1

    .line 321
    .line 322
    move v15, v2

    .line 323
    move/from16 v18, v3

    .line 324
    .line 325
    move/from16 v19, v5

    .line 326
    .line 327
    move-object/from16 v21, v6

    .line 328
    .line 329
    move-wide/from16 v31, v12

    .line 330
    .line 331
    const/4 v1, 0x5

    .line 332
    const/4 v2, 0x4

    .line 333
    const/4 v12, 0x0

    .line 334
    move-object v13, v4

    .line 335
    invoke-virtual/range {v13 .. v23}, Lcom/anagh/openliquid/internal/CellLayout;->B(IIIIIILandroid/view/View;[I[II)[I

    .line 336
    .line 337
    .line 338
    move-result-object v3

    .line 339
    iput-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 340
    .line 341
    aget v3, v22, v12

    .line 342
    .line 343
    iget v4, v7, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 344
    .line 345
    const/16 v35, 0x1

    .line 346
    .line 347
    if-ne v3, v4, :cond_c

    .line 348
    .line 349
    aget v4, v22, v35

    .line 350
    .line 351
    iget v5, v7, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 352
    .line 353
    if-eq v4, v5, :cond_b

    .line 354
    .line 355
    goto :goto_7

    .line 356
    :cond_b
    const/4 v4, 0x0

    .line 357
    goto :goto_8

    .line 358
    :cond_c
    :goto_7
    const/4 v4, 0x1

    .line 359
    :goto_8
    iput v3, v7, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 360
    .line 361
    aget v3, v22, v35

    .line 362
    .line 363
    iput v3, v7, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 364
    .line 365
    move v14, v4

    .line 366
    goto :goto_9

    .line 367
    :cond_d
    move-wide/from16 v31, v12

    .line 368
    .line 369
    move-object/from16 v8, v36

    .line 370
    .line 371
    const/4 v1, 0x5

    .line 372
    const/4 v2, 0x4

    .line 373
    const/4 v12, 0x0

    .line 374
    move-object v13, v4

    .line 375
    const/4 v14, 0x0

    .line 376
    :goto_9
    new-instance v4, Lcom/anagh/openliquid/internal/m3;

    .line 377
    .line 378
    move-object v1, v0

    .line 379
    move-object v0, v4

    .line 380
    move-object v2, v9

    .line 381
    move-wide/from16 v3, v29

    .line 382
    .line 383
    move-wide/from16 v5, v31

    .line 384
    .line 385
    const/4 v9, 0x4

    .line 386
    const/4 v15, 0x5

    .line 387
    invoke-direct/range {v0 .. v7}, Lcom/anagh/openliquid/internal/m3;-><init>(Lcom/anagh/openliquid/internal/Workspace;Lcom/anagh/openliquid/internal/Q2;JJLcom/anagh/openliquid/internal/i1;)V

    .line 388
    .line 389
    .line 390
    iget v1, v2, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 391
    .line 392
    if-eq v1, v9, :cond_f

    .line 393
    .line 394
    if-ne v1, v15, :cond_e

    .line 395
    .line 396
    goto :goto_a

    .line 397
    :cond_e
    const/4 v1, 0x0

    .line 398
    goto :goto_b

    .line 399
    :cond_f
    :goto_a
    const/4 v1, 0x1

    .line 400
    :goto_b
    if-eqz v1, :cond_10

    .line 401
    .line 402
    move-object v9, v2

    .line 403
    check-cast v9, LB3/c;

    .line 404
    .line 405
    iget-object v9, v9, LB3/c;->E:Landroid/appwidget/AppWidgetHostView;

    .line 406
    .line 407
    move-object v6, v9

    .line 408
    goto :goto_c

    .line 409
    :cond_10
    move-object/from16 v6, v26

    .line 410
    .line 411
    :goto_c
    if-eqz v6, :cond_11

    .line 412
    .line 413
    if-eqz v14, :cond_11

    .line 414
    .line 415
    iget v3, v7, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 416
    .line 417
    iget v4, v7, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 418
    .line 419
    invoke-static {v3, v4, v6, v11}, Lcom/anagh/openliquid/internal/f;->d(IILandroid/appwidget/AppWidgetHostView;Lcom/anagh/openliquid/internal/Launcher;)V

    .line 420
    .line 421
    .line 422
    :cond_11
    if-eqz v1, :cond_12

    .line 423
    .line 424
    move-object v9, v2

    .line 425
    check-cast v9, LB3/c;

    .line 426
    .line 427
    iget-object v1, v9, LB3/c;->D:Lcom/anagh/openliquid/internal/c2;

    .line 428
    .line 429
    if-eqz v1, :cond_12

    .line 430
    .line 431
    iget-object v1, v1, Landroid/appwidget/AppWidgetProviderInfo;->configure:Landroid/content/ComponentName;

    .line 432
    .line 433
    if-eqz v1, :cond_12

    .line 434
    .line 435
    const/4 v5, 0x1

    .line 436
    goto :goto_d

    .line 437
    :cond_12
    const/4 v5, 0x0

    .line 438
    :goto_d
    iget-object v3, v10, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 439
    .line 440
    move-object v4, v0

    .line 441
    move-object v1, v8

    .line 442
    move-object v2, v13

    .line 443
    move-object/from16 v0, p0

    .line 444
    .line 445
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/Workspace;->z0(Lcom/anagh/openliquid/internal/i1;Lcom/anagh/openliquid/internal/CellLayout;Lcom/anagh/openliquid/internal/o0;Ljava/lang/Runnable;ILandroid/appwidget/AppWidgetHostView;)V

    .line 446
    .line 447
    .line 448
    return-void

    .line 449
    :cond_13
    move-object v4, v3

    .line 450
    move-object v1, v8

    .line 451
    move-wide/from16 v31, v12

    .line 452
    .line 453
    const/4 v12, 0x0

    .line 454
    move-object v13, v2

    .line 455
    const/4 v2, 0x2

    .line 456
    iget v3, v1, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 457
    .line 458
    if-eqz v3, :cond_15

    .line 459
    .line 460
    const/4 v14, 0x1

    .line 461
    if-eq v3, v14, :cond_15

    .line 462
    .line 463
    if-ne v3, v2, :cond_14

    .line 464
    .line 465
    move-object v8, v1

    .line 466
    check-cast v8, Lcom/anagh/openliquid/internal/P0;

    .line 467
    .line 468
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->c1:Lcom/anagh/openliquid/internal/X0;

    .line 469
    .line 470
    invoke-static {v11, v13, v8, v2}, Lcom/anagh/openliquid/internal/FolderIcon;->m0(Lcom/anagh/openliquid/internal/Launcher;Lcom/anagh/openliquid/internal/CellLayout;Lcom/anagh/openliquid/internal/P0;Lcom/anagh/openliquid/internal/X0;)Lcom/anagh/openliquid/internal/FolderIcon;

    .line 471
    .line 472
    .line 473
    move-result-object v2

    .line 474
    move-object/from16 v28, v1

    .line 475
    .line 476
    :goto_e
    move-object v1, v2

    .line 477
    goto :goto_10

    .line 478
    :cond_14
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 479
    .line 480
    new-instance v3, Ljava/lang/StringBuilder;

    .line 481
    .line 482
    const-string v4, "Unknown item type: "

    .line 483
    .line 484
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 485
    .line 486
    .line 487
    iget v1, v1, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 488
    .line 489
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 490
    .line 491
    .line 492
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 493
    .line 494
    .line 495
    move-result-object v1

    .line 496
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 497
    .line 498
    .line 499
    throw v2

    .line 500
    :cond_15
    iget-wide v2, v1, Lcom/anagh/openliquid/internal/i1;->m:J

    .line 501
    .line 502
    const-wide/16 v7, -0x1

    .line 503
    .line 504
    cmp-long v14, v2, v7

    .line 505
    .line 506
    if-nez v14, :cond_16

    .line 507
    .line 508
    instance-of v2, v1, Lcom/anagh/openliquid/internal/c;

    .line 509
    .line 510
    if-eqz v2, :cond_16

    .line 511
    .line 512
    move-object v8, v1

    .line 513
    check-cast v8, Lcom/anagh/openliquid/internal/c;

    .line 514
    .line 515
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/c;->i()Lcom/anagh/openliquid/internal/W2;

    .line 516
    .line 517
    .line 518
    move-result-object v8

    .line 519
    goto :goto_f

    .line 520
    :cond_16
    move-object v8, v1

    .line 521
    :goto_f
    move-object v1, v8

    .line 522
    check-cast v1, Lcom/anagh/openliquid/internal/W2;

    .line 523
    .line 524
    invoke-virtual {v11, v13, v1}, Lcom/anagh/openliquid/internal/Launcher;->createShortcut(Landroid/view/ViewGroup;Lcom/anagh/openliquid/internal/W2;)Landroid/view/View;

    .line 525
    .line 526
    .line 527
    move-result-object v2

    .line 528
    move-object/from16 v28, v8

    .line 529
    .line 530
    goto :goto_e

    .line 531
    :goto_10
    aget v3, v4, v12

    .line 532
    .line 533
    const/16 v35, 0x1

    .line 534
    .line 535
    aget v4, v4, v35

    .line 536
    .line 537
    iget-object v8, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 538
    .line 539
    move-object v7, v13

    .line 540
    invoke-static/range {v3 .. v8}, Lcom/anagh/openliquid/internal/Workspace;->O0(IIIILcom/anagh/openliquid/internal/CellLayout;[I)[I

    .line 541
    .line 542
    .line 543
    move-result-object v2

    .line 544
    iput-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 545
    .line 546
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 547
    .line 548
    aget v4, v3, v12

    .line 549
    .line 550
    aget v3, v3, v35

    .line 551
    .line 552
    invoke-virtual {v13, v4, v3, v2}, Lcom/anagh/openliquid/internal/CellLayout;->t(FF[I)F

    .line 553
    .line 554
    .line 555
    move-result v4

    .line 556
    iput-object v9, v10, Lcom/anagh/openliquid/internal/p0;->j:Lcom/anagh/openliquid/internal/n3;

    .line 557
    .line 558
    iget-object v5, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 559
    .line 560
    const/4 v7, 0x1

    .line 561
    iget-object v8, v10, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 562
    .line 563
    move v6, v4

    .line 564
    move-object v4, v13

    .line 565
    move-wide/from16 v2, v29

    .line 566
    .line 567
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/Workspace;->I0(Landroid/view/View;JLcom/anagh/openliquid/internal/CellLayout;[IFZLcom/anagh/openliquid/internal/o0;Lcom/anagh/openliquid/internal/n3;)Z

    .line 568
    .line 569
    .line 570
    move-result v5

    .line 571
    move v4, v6

    .line 572
    if-eqz v5, :cond_17

    .line 573
    .line 574
    goto/16 :goto_22

    .line 575
    .line 576
    :cond_17
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 577
    .line 578
    const/4 v6, 0x1

    .line 579
    move-object v5, v10

    .line 580
    move-object v2, v13

    .line 581
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/Workspace;->y0(Landroid/view/View;Lcom/anagh/openliquid/internal/CellLayout;[IFLcom/anagh/openliquid/internal/p0;Z)Z

    .line 582
    .line 583
    .line 584
    move-result v3

    .line 585
    if-eqz v3, :cond_18

    .line 586
    .line 587
    goto/16 :goto_22

    .line 588
    .line 589
    :cond_18
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 590
    .line 591
    aget v3, v2, v12

    .line 592
    .line 593
    float-to-int v14, v3

    .line 594
    const/16 v35, 0x1

    .line 595
    .line 596
    aget v2, v2, v35

    .line 597
    .line 598
    float-to-int v15, v2

    .line 599
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 600
    .line 601
    const/16 v22, 0x0

    .line 602
    .line 603
    const/16 v23, 0x3

    .line 604
    .line 605
    const/16 v16, 0x1

    .line 606
    .line 607
    const/16 v17, 0x1

    .line 608
    .line 609
    const/16 v18, 0x1

    .line 610
    .line 611
    const/16 v19, 0x1

    .line 612
    .line 613
    const/16 v20, 0x0

    .line 614
    .line 615
    move-object/from16 v21, v2

    .line 616
    .line 617
    invoke-virtual/range {v13 .. v23}, Lcom/anagh/openliquid/internal/CellLayout;->B(IIIIIILandroid/view/View;[I[II)[I

    .line 618
    .line 619
    .line 620
    move-result-object v2

    .line 621
    iput-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 622
    .line 623
    aget v33, v2, v12

    .line 624
    .line 625
    const/16 v35, 0x1

    .line 626
    .line 627
    aget v34, v2, v35

    .line 628
    .line 629
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 630
    .line 631
    move-object/from16 v27, v2

    .line 632
    .line 633
    invoke-static/range {v27 .. v34}, Lcom/anagh/openliquid/internal/LauncherModel;->d(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJII)V

    .line 634
    .line 635
    .line 636
    move-object/from16 v8, v28

    .line 637
    .line 638
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 639
    .line 640
    aget v6, v2, v12

    .line 641
    .line 642
    aget v7, v2, v35

    .line 643
    .line 644
    iget v2, v8, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 645
    .line 646
    iget v3, v8, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 647
    .line 648
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 649
    .line 650
    .line 651
    move-object v4, v11

    .line 652
    const/4 v11, 0x0

    .line 653
    const/4 v10, 0x0

    .line 654
    move-object/from16 v14, p1

    .line 655
    .line 656
    move v8, v2

    .line 657
    move-object v12, v4

    .line 658
    move-object v15, v9

    .line 659
    move-wide/from16 v4, v31

    .line 660
    .line 661
    move v9, v3

    .line 662
    move-wide/from16 v2, v29

    .line 663
    .line 664
    invoke-virtual/range {v0 .. v11}, Lcom/anagh/openliquid/internal/Workspace;->x0(Landroid/view/View;JJIIIIZZ)V

    .line 665
    .line 666
    .line 667
    invoke-virtual {v13, v1}, Lcom/anagh/openliquid/internal/CellLayout;->z(Landroid/view/View;)V

    .line 668
    .line 669
    .line 670
    invoke-virtual {v13}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 671
    .line 672
    .line 673
    move-result-object v2

    .line 674
    invoke-virtual {v2, v1}, Lcom/anagh/openliquid/internal/V2;->g(Landroid/view/View;)V

    .line 675
    .line 676
    .line 677
    iget-object v2, v14, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 678
    .line 679
    if-eqz v2, :cond_30

    .line 680
    .line 681
    invoke-virtual {v0, v13}, Lcom/anagh/openliquid/internal/Workspace;->setFinalTransitionTransform(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 682
    .line 683
    .line 684
    invoke-virtual {v12}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 685
    .line 686
    .line 687
    move-result-object v2

    .line 688
    iget-object v3, v14, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 689
    .line 690
    invoke-virtual {v2, v3, v1, v15, v0}, Lcom/anagh/openliquid/internal/DragLayer;->animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;Landroid/view/View;Ljava/lang/Runnable;Landroid/view/View;)V

    .line 691
    .line 692
    .line 693
    invoke-static {v13}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 694
    .line 695
    .line 696
    return-void

    .line 697
    :cond_19
    move-object v13, v2

    .line 698
    move-object/from16 v26, v9

    .line 699
    .line 700
    move-object v14, v10

    .line 701
    move-object v10, v11

    .line 702
    const/4 v2, 0x2

    .line 703
    const/4 v9, 0x4

    .line 704
    const/4 v12, 0x0

    .line 705
    const/4 v15, 0x5

    .line 706
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 707
    .line 708
    if-eqz v1, :cond_30

    .line 709
    .line 710
    iget-object v1, v1, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 711
    .line 712
    const/16 v27, -0x1

    .line 713
    .line 714
    if-eqz v13, :cond_2b

    .line 715
    .line 716
    iget-boolean v3, v14, Lcom/anagh/openliquid/internal/p0;->k:Z

    .line 717
    .line 718
    if-nez v3, :cond_2b

    .line 719
    .line 720
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->U0(Landroid/view/View;)Lcom/anagh/openliquid/internal/CellLayout;

    .line 721
    .line 722
    .line 723
    move-result-object v3

    .line 724
    if-eq v3, v13, :cond_1a

    .line 725
    .line 726
    const/4 v11, 0x1

    .line 727
    goto :goto_11

    .line 728
    :cond_1a
    const/4 v11, 0x0

    .line 729
    :goto_11
    invoke-virtual {v10, v13}, Lcom/anagh/openliquid/internal/Launcher;->isHotseatLayout(Landroid/view/View;)Z

    .line 730
    .line 731
    .line 732
    move-result v28

    .line 733
    if-eqz v28, :cond_1b

    .line 734
    .line 735
    move-wide/from16 v38, v24

    .line 736
    .line 737
    goto :goto_12

    .line 738
    :cond_1b
    const-wide/16 v38, -0x64

    .line 739
    .line 740
    :goto_12
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 741
    .line 742
    aget v3, v3, v12

    .line 743
    .line 744
    if-gez v3, :cond_1c

    .line 745
    .line 746
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 747
    .line 748
    iget-wide v3, v3, Lcom/anagh/openliquid/internal/J;->f:J

    .line 749
    .line 750
    :goto_13
    move-wide v4, v3

    .line 751
    goto :goto_14

    .line 752
    :cond_1c
    invoke-virtual {v0, v13}, Lcom/anagh/openliquid/internal/Workspace;->R0(Lcom/anagh/openliquid/internal/CellLayout;)J

    .line 753
    .line 754
    .line 755
    move-result-wide v3

    .line 756
    goto :goto_13

    .line 757
    :goto_14
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 758
    .line 759
    if-eqz v3, :cond_1d

    .line 760
    .line 761
    iget v6, v3, Lcom/anagh/openliquid/internal/J;->d:I

    .line 762
    .line 763
    move/from16 v18, v6

    .line 764
    .line 765
    goto :goto_15

    .line 766
    :cond_1d
    const/16 v18, 0x1

    .line 767
    .line 768
    :goto_15
    if-eqz v3, :cond_1e

    .line 769
    .line 770
    iget v3, v3, Lcom/anagh/openliquid/internal/J;->e:I

    .line 771
    .line 772
    move/from16 v19, v3

    .line 773
    .line 774
    goto :goto_16

    .line 775
    :cond_1e
    const/16 v19, 0x1

    .line 776
    .line 777
    :goto_16
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 778
    .line 779
    aget v6, v3, v12

    .line 780
    .line 781
    float-to-int v6, v6

    .line 782
    const/16 v35, 0x1

    .line 783
    .line 784
    aget v3, v3, v35

    .line 785
    .line 786
    float-to-int v3, v3

    .line 787
    iget-object v8, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 788
    .line 789
    move-wide/from16 v46, v4

    .line 790
    .line 791
    move-object v7, v13

    .line 792
    move/from16 v5, v18

    .line 793
    .line 794
    move v4, v3

    .line 795
    move v3, v6

    .line 796
    move/from16 v6, v19

    .line 797
    .line 798
    invoke-static/range {v3 .. v8}, Lcom/anagh/openliquid/internal/Workspace;->O0(IIIILcom/anagh/openliquid/internal/CellLayout;[I)[I

    .line 799
    .line 800
    .line 801
    move-result-object v3

    .line 802
    iput-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 803
    .line 804
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 805
    .line 806
    aget v5, v4, v12

    .line 807
    .line 808
    aget v4, v4, v35

    .line 809
    .line 810
    invoke-virtual {v13, v5, v4, v3}, Lcom/anagh/openliquid/internal/CellLayout;->t(FF[I)F

    .line 811
    .line 812
    .line 813
    move-result v4

    .line 814
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/Workspace;->r1:Z

    .line 815
    .line 816
    if-nez v3, :cond_1f

    .line 817
    .line 818
    iget-object v5, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 819
    .line 820
    iget-object v8, v14, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 821
    .line 822
    const/4 v3, 0x4

    .line 823
    const/4 v9, 0x0

    .line 824
    const/4 v7, 0x0

    .line 825
    move v6, v4

    .line 826
    move-object v4, v13

    .line 827
    move-wide/from16 v2, v38

    .line 828
    .line 829
    const/4 v13, 0x2

    .line 830
    invoke-virtual/range {v0 .. v9}, Lcom/anagh/openliquid/internal/Workspace;->I0(Landroid/view/View;JLcom/anagh/openliquid/internal/CellLayout;[IFZLcom/anagh/openliquid/internal/o0;Lcom/anagh/openliquid/internal/n3;)Z

    .line 831
    .line 832
    .line 833
    move-result v5

    .line 834
    if-eqz v5, :cond_20

    .line 835
    .line 836
    goto/16 :goto_22

    .line 837
    .line 838
    :cond_1f
    move v6, v4

    .line 839
    move-object v4, v13

    .line 840
    const/4 v13, 0x2

    .line 841
    :cond_20
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 842
    .line 843
    move-object v2, v4

    .line 844
    move v4, v6

    .line 845
    const/4 v6, 0x0

    .line 846
    move-object v5, v14

    .line 847
    invoke-virtual/range {v0 .. v6}, Lcom/anagh/openliquid/internal/Workspace;->y0(Landroid/view/View;Lcom/anagh/openliquid/internal/CellLayout;[IFLcom/anagh/openliquid/internal/p0;Z)Z

    .line 848
    .line 849
    .line 850
    move-result v3

    .line 851
    move-object v4, v2

    .line 852
    move-object v2, v1

    .line 853
    move-object v1, v5

    .line 854
    if-eqz v3, :cond_21

    .line 855
    .line 856
    goto/16 :goto_22

    .line 857
    .line 858
    :cond_21
    iget-object v3, v1, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 859
    .line 860
    check-cast v3, Lcom/anagh/openliquid/internal/i1;

    .line 861
    .line 862
    iget v5, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 863
    .line 864
    iget v6, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 865
    .line 866
    iget v7, v3, Lcom/anagh/openliquid/internal/i1;->s:I

    .line 867
    .line 868
    if-lez v7, :cond_22

    .line 869
    .line 870
    iget v8, v3, Lcom/anagh/openliquid/internal/i1;->t:I

    .line 871
    .line 872
    if-lez v8, :cond_22

    .line 873
    .line 874
    move v5, v7

    .line 875
    move/from16 v17, v8

    .line 876
    .line 877
    goto :goto_17

    .line 878
    :cond_22
    move/from16 v17, v6

    .line 879
    .line 880
    :goto_17
    new-array v6, v13, [I

    .line 881
    .line 882
    iget-object v7, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 883
    .line 884
    aget v8, v7, v12

    .line 885
    .line 886
    float-to-int v14, v8

    .line 887
    const/16 v35, 0x1

    .line 888
    .line 889
    aget v7, v7, v35

    .line 890
    .line 891
    float-to-int v7, v7

    .line 892
    iget-object v8, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 893
    .line 894
    const/16 v23, 0x2

    .line 895
    .line 896
    move-object/from16 v20, v2

    .line 897
    .line 898
    move-object v13, v4

    .line 899
    move/from16 v16, v5

    .line 900
    .line 901
    move-object/from16 v22, v6

    .line 902
    .line 903
    move v15, v7

    .line 904
    move-object/from16 v21, v8

    .line 905
    .line 906
    const/4 v2, 0x5

    .line 907
    const/4 v9, 0x4

    .line 908
    invoke-virtual/range {v13 .. v23}, Lcom/anagh/openliquid/internal/CellLayout;->B(IIIIIILandroid/view/View;[I[II)[I

    .line 909
    .line 910
    .line 911
    move-result-object v4

    .line 912
    move-object/from16 v1, v20

    .line 913
    .line 914
    iput-object v4, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 915
    .line 916
    aget v5, v4, v12

    .line 917
    .line 918
    if-ltz v5, :cond_23

    .line 919
    .line 920
    aget v4, v4, v35

    .line 921
    .line 922
    if-ltz v4, :cond_23

    .line 923
    .line 924
    const/4 v4, 0x1

    .line 925
    goto :goto_18

    .line 926
    :cond_23
    const/4 v4, 0x0

    .line 927
    :goto_18
    if-eqz v4, :cond_25

    .line 928
    .line 929
    instance-of v5, v1, Landroid/appwidget/AppWidgetHostView;

    .line 930
    .line 931
    if-eqz v5, :cond_25

    .line 932
    .line 933
    aget v5, v22, v12

    .line 934
    .line 935
    iget v6, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 936
    .line 937
    const/16 v35, 0x1

    .line 938
    .line 939
    if-ne v5, v6, :cond_24

    .line 940
    .line 941
    aget v6, v22, v35

    .line 942
    .line 943
    iget v7, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 944
    .line 945
    if-eq v6, v7, :cond_25

    .line 946
    .line 947
    :cond_24
    iput v5, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 948
    .line 949
    aget v6, v22, v35

    .line 950
    .line 951
    iput v6, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 952
    .line 953
    move-object v7, v1

    .line 954
    check-cast v7, Landroid/appwidget/AppWidgetHostView;

    .line 955
    .line 956
    invoke-static {v5, v6, v7, v10}, Lcom/anagh/openliquid/internal/f;->d(IILandroid/appwidget/AppWidgetHostView;Lcom/anagh/openliquid/internal/Launcher;)V

    .line 957
    .line 958
    .line 959
    :cond_25
    iget v5, v0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 960
    .line 961
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 962
    .line 963
    .line 964
    move-result-wide v5

    .line 965
    move-wide/from16 v7, v46

    .line 966
    .line 967
    cmp-long v14, v5, v7

    .line 968
    .line 969
    if-eqz v14, :cond_26

    .line 970
    .line 971
    if-nez v28, :cond_26

    .line 972
    .line 973
    invoke-virtual {v0, v7, v8}, Lcom/anagh/openliquid/internal/Workspace;->T0(J)I

    .line 974
    .line 975
    .line 976
    move-result v5

    .line 977
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/O2;->n0(I)V

    .line 978
    .line 979
    .line 980
    move v14, v5

    .line 981
    goto :goto_19

    .line 982
    :cond_26
    const/4 v14, -0x1

    .line 983
    :goto_19
    if-eqz v4, :cond_2a

    .line 984
    .line 985
    invoke-virtual {v1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 986
    .line 987
    .line 988
    move-result-object v4

    .line 989
    move-object v15, v4

    .line 990
    check-cast v15, Lcom/anagh/openliquid/internal/i1;

    .line 991
    .line 992
    if-eqz v11, :cond_28

    .line 993
    .line 994
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->U0(Landroid/view/View;)Lcom/anagh/openliquid/internal/CellLayout;

    .line 995
    .line 996
    .line 997
    move-result-object v4

    .line 998
    if-eqz v4, :cond_27

    .line 999
    .line 1000
    invoke-virtual {v4, v1}, Lcom/anagh/openliquid/internal/CellLayout;->removeView(Landroid/view/View;)V

    .line 1001
    .line 1002
    .line 1003
    goto :goto_1a

    .line 1004
    :cond_27
    sget-object v4, Lcom/anagh/openliquid/internal/T1;->h:Ljava/lang/ref/WeakReference;

    .line 1005
    .line 1006
    :goto_1a
    iget-object v4, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 1007
    .line 1008
    aget v6, v4, v12

    .line 1009
    .line 1010
    const/16 v35, 0x1

    .line 1011
    .line 1012
    aget v4, v4, v35

    .line 1013
    .line 1014
    move-wide/from16 v46, v7

    .line 1015
    .line 1016
    iget v8, v15, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 1017
    .line 1018
    const/16 v16, 0x4

    .line 1019
    .line 1020
    iget v9, v15, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 1021
    .line 1022
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 1023
    .line 1024
    .line 1025
    move-object v5, v10

    .line 1026
    const/4 v10, 0x0

    .line 1027
    const/4 v11, 0x0

    .line 1028
    move-object/from16 v12, p1

    .line 1029
    .line 1030
    move v7, v4

    .line 1031
    move-object/from16 v16, v5

    .line 1032
    .line 1033
    move-object/from16 v17, v13

    .line 1034
    .line 1035
    move-wide/from16 v4, v46

    .line 1036
    .line 1037
    const/16 v19, 0x0

    .line 1038
    .line 1039
    move-object v13, v3

    .line 1040
    move-wide/from16 v2, v38

    .line 1041
    .line 1042
    invoke-virtual/range {v0 .. v11}, Lcom/anagh/openliquid/internal/Workspace;->x0(Landroid/view/View;JJIIIIZZ)V

    .line 1043
    .line 1044
    .line 1045
    move-object v7, v1

    .line 1046
    goto :goto_1b

    .line 1047
    :cond_28
    move-object/from16 v12, p1

    .line 1048
    .line 1049
    move-wide/from16 v46, v7

    .line 1050
    .line 1051
    move-object/from16 v16, v10

    .line 1052
    .line 1053
    move-object/from16 v17, v13

    .line 1054
    .line 1055
    const/16 v19, 0x0

    .line 1056
    .line 1057
    move-object v7, v1

    .line 1058
    move-object v13, v3

    .line 1059
    :goto_1b
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1060
    .line 1061
    .line 1062
    move-result-object v1

    .line 1063
    move-object v8, v1

    .line 1064
    check-cast v8, Lcom/anagh/openliquid/internal/L;

    .line 1065
    .line 1066
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 1067
    .line 1068
    aget v2, v1, v19

    .line 1069
    .line 1070
    iput v2, v8, Lcom/anagh/openliquid/internal/L;->c:I

    .line 1071
    .line 1072
    iput v2, v8, Lcom/anagh/openliquid/internal/L;->a:I

    .line 1073
    .line 1074
    const/4 v2, 0x1

    .line 1075
    aget v1, v1, v2

    .line 1076
    .line 1077
    iput v1, v8, Lcom/anagh/openliquid/internal/L;->d:I

    .line 1078
    .line 1079
    iput v1, v8, Lcom/anagh/openliquid/internal/L;->b:I

    .line 1080
    .line 1081
    iget v1, v13, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 1082
    .line 1083
    iput v1, v8, Lcom/anagh/openliquid/internal/L;->f:I

    .line 1084
    .line 1085
    iget v1, v13, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 1086
    .line 1087
    iput v1, v8, Lcom/anagh/openliquid/internal/L;->g:I

    .line 1088
    .line 1089
    iput-boolean v2, v8, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 1090
    .line 1091
    cmp-long v1, v38, v24

    .line 1092
    .line 1093
    if-eqz v1, :cond_29

    .line 1094
    .line 1095
    instance-of v1, v7, Lcom/anagh/openliquid/internal/a2;

    .line 1096
    .line 1097
    if-eqz v1, :cond_29

    .line 1098
    .line 1099
    move-object v3, v7

    .line 1100
    check-cast v3, Lcom/anagh/openliquid/internal/a2;

    .line 1101
    .line 1102
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/a2;->getAppWidgetInfo()Landroid/appwidget/AppWidgetProviderInfo;

    .line 1103
    .line 1104
    .line 1105
    move-result-object v1

    .line 1106
    if-eqz v1, :cond_29

    .line 1107
    .line 1108
    iget v1, v1, Landroid/appwidget/AppWidgetProviderInfo;->resizeMode:I

    .line 1109
    .line 1110
    if-eqz v1, :cond_29

    .line 1111
    .line 1112
    iget-boolean v1, v12, Lcom/anagh/openliquid/internal/p0;->i:Z

    .line 1113
    .line 1114
    if-nez v1, :cond_29

    .line 1115
    .line 1116
    new-instance v0, LF1/c;

    .line 1117
    .line 1118
    const/16 v5, 0x12

    .line 1119
    .line 1120
    const/4 v6, 0x0

    .line 1121
    move-object/from16 v1, p0

    .line 1122
    .line 1123
    move-object v2, v15

    .line 1124
    move-object/from16 v4, v17

    .line 1125
    .line 1126
    invoke-direct/range {v0 .. v6}, LF1/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 1127
    .line 1128
    .line 1129
    move-object/from16 v48, v1

    .line 1130
    .line 1131
    move-object v1, v0

    .line 1132
    move-object/from16 v0, v48

    .line 1133
    .line 1134
    new-instance v9, Lcom/anagh/openliquid/internal/y1;

    .line 1135
    .line 1136
    const/16 v3, 0x15

    .line 1137
    .line 1138
    invoke-direct {v9, v3, v0, v1}, Lcom/anagh/openliquid/internal/y1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1139
    .line 1140
    .line 1141
    goto :goto_1c

    .line 1142
    :cond_29
    move-object v2, v15

    .line 1143
    move-object/from16 v9, v26

    .line 1144
    .line 1145
    :goto_1c
    iget v1, v8, Lcom/anagh/openliquid/internal/L;->a:I

    .line 1146
    .line 1147
    iget v3, v8, Lcom/anagh/openliquid/internal/L;->b:I

    .line 1148
    .line 1149
    iget v4, v13, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 1150
    .line 1151
    iget v5, v13, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 1152
    .line 1153
    iget-object v6, v0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 1154
    .line 1155
    move/from16 v42, v1

    .line 1156
    .line 1157
    move-object/from16 v37, v2

    .line 1158
    .line 1159
    move/from16 v43, v3

    .line 1160
    .line 1161
    move/from16 v44, v4

    .line 1162
    .line 1163
    move/from16 v45, v5

    .line 1164
    .line 1165
    move-object/from16 v36, v6

    .line 1166
    .line 1167
    move-wide/from16 v40, v46

    .line 1168
    .line 1169
    invoke-static/range {v36 .. v45}, Lcom/anagh/openliquid/internal/LauncherModel;->t(Landroid/content/Context;Lcom/anagh/openliquid/internal/i1;JJIIII)V

    .line 1170
    .line 1171
    .line 1172
    goto :goto_1d

    .line 1173
    :cond_2a
    move-object/from16 v12, p1

    .line 1174
    .line 1175
    move-object v7, v1

    .line 1176
    move-object/from16 v16, v10

    .line 1177
    .line 1178
    const/16 v19, 0x0

    .line 1179
    .line 1180
    invoke-virtual {v7}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1181
    .line 1182
    .line 1183
    move-result-object v1

    .line 1184
    check-cast v1, Lcom/anagh/openliquid/internal/L;

    .line 1185
    .line 1186
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 1187
    .line 1188
    iget v3, v1, Lcom/anagh/openliquid/internal/L;->a:I

    .line 1189
    .line 1190
    aput v3, v2, v19

    .line 1191
    .line 1192
    iget v1, v1, Lcom/anagh/openliquid/internal/L;->b:I

    .line 1193
    .line 1194
    const/16 v35, 0x1

    .line 1195
    .line 1196
    aput v1, v2, v35

    .line 1197
    .line 1198
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 1199
    .line 1200
    .line 1201
    move-result-object v1

    .line 1202
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 1203
    .line 1204
    .line 1205
    move-result-object v1

    .line 1206
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 1207
    .line 1208
    invoke-virtual {v1, v7}, Lcom/anagh/openliquid/internal/CellLayout;->w(Landroid/view/View;)V

    .line 1209
    .line 1210
    .line 1211
    move-object/from16 v9, v26

    .line 1212
    .line 1213
    goto :goto_1d

    .line 1214
    :cond_2b
    move-object v7, v1

    .line 1215
    move-object/from16 v16, v10

    .line 1216
    .line 1217
    move-object v12, v14

    .line 1218
    const/16 v19, 0x0

    .line 1219
    .line 1220
    move-object/from16 v9, v26

    .line 1221
    .line 1222
    const/4 v14, -0x1

    .line 1223
    :goto_1d
    invoke-virtual {v7}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 1224
    .line 1225
    .line 1226
    move-result-object v1

    .line 1227
    invoke-interface {v1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 1228
    .line 1229
    .line 1230
    move-result-object v1

    .line 1231
    move-object v6, v1

    .line 1232
    check-cast v6, Lcom/anagh/openliquid/internal/CellLayout;

    .line 1233
    .line 1234
    new-instance v4, Lcom/anagh/openliquid/internal/y1;

    .line 1235
    .line 1236
    const/16 v1, 0x16

    .line 1237
    .line 1238
    invoke-direct {v4, v1, v0, v9}, Lcom/anagh/openliquid/internal/y1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    .line 1239
    .line 1240
    .line 1241
    const/4 v2, 0x1

    .line 1242
    iput-boolean v2, v0, Lcom/anagh/openliquid/internal/Workspace;->o1:Z

    .line 1243
    .line 1244
    iget-object v1, v12, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 1245
    .line 1246
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/o0;->r:Z

    .line 1247
    .line 1248
    if-eqz v1, :cond_2f

    .line 1249
    .line 1250
    invoke-virtual {v7}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 1251
    .line 1252
    .line 1253
    move-result-object v1

    .line 1254
    check-cast v1, Lcom/anagh/openliquid/internal/i1;

    .line 1255
    .line 1256
    iget v1, v1, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 1257
    .line 1258
    const/4 v9, 0x4

    .line 1259
    if-eq v1, v9, :cond_2c

    .line 1260
    .line 1261
    const/4 v15, 0x5

    .line 1262
    if-ne v1, v15, :cond_2d

    .line 1263
    .line 1264
    :cond_2c
    move-object v1, v7

    .line 1265
    goto :goto_20

    .line 1266
    :cond_2d
    if-gez v14, :cond_2e

    .line 1267
    .line 1268
    const/4 v3, -0x1

    .line 1269
    goto :goto_1e

    .line 1270
    :cond_2e
    const/16 v27, 0x12c

    .line 1271
    .line 1272
    const/16 v3, 0x12c

    .line 1273
    .line 1274
    :goto_1e
    invoke-virtual/range {v16 .. v16}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 1275
    .line 1276
    .line 1277
    move-result-object v0

    .line 1278
    iget-object v1, v12, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 1279
    .line 1280
    move-object/from16 v5, p0

    .line 1281
    .line 1282
    move-object v2, v7

    .line 1283
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/DragLayer;->animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;Landroid/view/View;ILjava/lang/Runnable;Landroid/view/View;)V

    .line 1284
    .line 1285
    .line 1286
    :goto_1f
    move-object v1, v2

    .line 1287
    goto :goto_21

    .line 1288
    :goto_20
    invoke-virtual/range {v16 .. v16}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 1289
    .line 1290
    .line 1291
    move-result-object v0

    .line 1292
    move-object v2, v1

    .line 1293
    iget-object v1, v12, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 1294
    .line 1295
    const/16 v3, 0x12c

    .line 1296
    .line 1297
    move-object/from16 v5, p0

    .line 1298
    .line 1299
    invoke-virtual/range {v0 .. v5}, Lcom/anagh/openliquid/internal/DragLayer;->animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;Landroid/view/View;ILjava/lang/Runnable;Landroid/view/View;)V

    .line 1300
    .line 1301
    .line 1302
    goto :goto_1f

    .line 1303
    :cond_2f
    move-object v1, v7

    .line 1304
    const/4 v0, 0x0

    .line 1305
    iput-boolean v0, v12, Lcom/anagh/openliquid/internal/p0;->l:Z

    .line 1306
    .line 1307
    invoke-virtual {v1, v0}, Landroid/view/View;->setVisibility(I)V

    .line 1308
    .line 1309
    .line 1310
    :goto_21
    invoke-virtual {v6, v1}, Lcom/anagh/openliquid/internal/CellLayout;->z(Landroid/view/View;)V

    .line 1311
    .line 1312
    .line 1313
    :cond_30
    :goto_22
    return-void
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

.method public final s1(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->K1:Landroid/util/SparseArray;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-ltz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-ge p1, v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->L1:Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    check-cast p1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 27
    .line 28
    if-eqz p1, :cond_0

    .line 29
    .line 30
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->K1:Landroid/util/SparseArray;

    .line 31
    .line 32
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    :try_start_0
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/CellLayout;->dispatchRestoreInstanceState(Landroid/util/SparseArray;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catch_0
    sget-object p1, Lcom/anagh/openliquid/internal/T1;->h:Ljava/lang/ref/WeakReference;

    .line 40
    .line 41
    :cond_0
    :goto_0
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
.end method

.method public setAddNewPageOnDrag(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Workspace;->L0:Z

    .line 2
    .line 3
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setCurrentDragOverlappingLayout(Lcom/anagh/openliquid/internal/CellLayout;)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->Z0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/CellLayout;->setIsDragOverlapping(Z)V

    .line 10
    .line 11
    .line 12
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->Z0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 13
    .line 14
    if-eqz p1, :cond_1

    .line 15
    .line 16
    const/4 v0, 0x1

    .line 17
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/CellLayout;->setIsDragOverlapping(Z)V

    .line 18
    .line 19
    .line 20
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 21
    .line 22
    .line 23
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setCurrentDropLayout(Lcom/anagh/openliquid/internal/CellLayout;)V
    .locals 5

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, -0x1

    .line 8
    const/4 v3, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->G()V

    .line 12
    .line 13
    .line 14
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 15
    .line 16
    iget-boolean v4, v0, Lcom/anagh/openliquid/internal/CellLayout;->L:Z

    .line 17
    .line 18
    if-eqz v4, :cond_0

    .line 19
    .line 20
    iput-boolean v1, v0, Lcom/anagh/openliquid/internal/CellLayout;->L:Z

    .line 21
    .line 22
    :cond_0
    iget-object v4, v0, Lcom/anagh/openliquid/internal/CellLayout;->K:[I

    .line 23
    .line 24
    aput v2, v4, v3

    .line 25
    .line 26
    aput v2, v4, v1

    .line 27
    .line 28
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->G()V

    .line 29
    .line 30
    .line 31
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/CellLayout;->setIsDragOverlapping(Z)V

    .line 32
    .line 33
    .line 34
    :cond_1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 35
    .line 36
    if-eqz p1, :cond_2

    .line 37
    .line 38
    iput-boolean v3, p1, Lcom/anagh/openliquid/internal/CellLayout;->L:Z

    .line 39
    .line 40
    :cond_2
    invoke-virtual {p0, v3}, Lcom/anagh/openliquid/internal/Workspace;->D0(Z)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->C0()V

    .line 44
    .line 45
    .line 46
    iget p1, p0, Lcom/anagh/openliquid/internal/Workspace;->P0:I

    .line 47
    .line 48
    if-ne v2, p1, :cond_4

    .line 49
    .line 50
    iget p1, p0, Lcom/anagh/openliquid/internal/Workspace;->Q0:I

    .line 51
    .line 52
    if-eq v2, p1, :cond_3

    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_3
    return-void

    .line 56
    :cond_4
    :goto_0
    iput v2, p0, Lcom/anagh/openliquid/internal/Workspace;->P0:I

    .line 57
    .line 58
    iput v2, p0, Lcom/anagh/openliquid/internal/Workspace;->Q0:I

    .line 59
    .line 60
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/Workspace;->setDragMode(I)V

    .line 61
    .line 62
    .line 63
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

.method public setCurrentPageAfterCustomContentSync(I)V
    .locals 4

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/O2;->a(Z)V

    .line 3
    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/high16 v2, -0x40800000    # -1.0f

    .line 10
    .line 11
    const/4 v3, -0x1

    .line 12
    if-nez v1, :cond_0

    .line 13
    .line 14
    const/4 p1, 0x0

    .line 15
    iput p1, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 16
    .line 17
    iput v3, p0, Lcom/anagh/openliquid/internal/O2;->v:I

    .line 18
    .line 19
    iput v2, p0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 20
    .line 21
    iput v3, p0, Lcom/anagh/openliquid/internal/Workspace;->G0:I

    .line 22
    .line 23
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->Q:Z

    .line 24
    .line 25
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->P:Z

    .line 26
    .line 27
    return-void

    .line 28
    :cond_0
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/O2;->v0(I)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput v2, p0, Lcom/anagh/openliquid/internal/Workspace;->V0:F

    .line 33
    .line 34
    iput v3, p0, Lcom/anagh/openliquid/internal/Workspace;->G0:I

    .line 35
    .line 36
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->Q:Z

    .line 37
    .line 38
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->P:Z

    .line 39
    .line 40
    iput p1, p0, Lcom/anagh/openliquid/internal/O2;->s:I

    .line 41
    .line 42
    iput v3, p0, Lcom/anagh/openliquid/internal/O2;->v:I

    .line 43
    .line 44
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->V0(I)J

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    invoke-static {v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->c1(J)Z

    .line 49
    .line 50
    .line 51
    move-result p1

    .line 52
    if-nez p1, :cond_2

    .line 53
    .line 54
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 55
    .line 56
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    const/4 v1, 0x0

    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/Hotseat;->setTranslationX(F)V

    .line 68
    .line 69
    .line 70
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 71
    .line 72
    .line 73
    move-result-object p1

    .line 74
    if-eqz p1, :cond_2

    .line 75
    .line 76
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 77
    .line 78
    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->setTranslationX(F)V

    .line 81
    .line 82
    .line 83
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->W()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->u0()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 93
    .line 94
    .line 95
    return-void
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

.method public setDragMode(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 2
    .line 3
    if-eq p1, v0, :cond_4

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->B0()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/Workspace;->D0(Z)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->C0()V

    .line 15
    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x2

    .line 19
    const/4 v1, 0x1

    .line 20
    if-ne p1, v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/Workspace;->D0(Z)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->C0()V

    .line 26
    .line 27
    .line 28
    goto :goto_0

    .line 29
    :cond_1
    if-ne p1, v1, :cond_2

    .line 30
    .line 31
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->B0()V

    .line 32
    .line 33
    .line 34
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/Workspace;->D0(Z)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    const/4 v0, 0x3

    .line 39
    if-ne p1, v0, :cond_3

    .line 40
    .line 41
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->B0()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->C0()V

    .line 45
    .line 46
    .line 47
    :cond_3
    :goto_0
    iput p1, p0, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 48
    .line 49
    :cond_4
    return-void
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

.method public setFinalTransitionTransform(Lcom/anagh/openliquid/internal/CellLayout;)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setInsets(Landroid/graphics/Rect;)V
    .locals 4

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/O2;->s0:Landroid/graphics/Rect;

    .line 5
    .line 6
    invoke-virtual {v0, p1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 7
    .line 8
    .line 9
    const-wide/16 v1, -0x12d

    .line 10
    .line 11
    invoke-virtual {p0, v1, v2}, Lcom/anagh/openliquid/internal/Workspace;->W0(J)Lcom/anagh/openliquid/internal/CellLayout;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eqz p1, :cond_0

    .line 17
    .line 18
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    if-eqz v2, :cond_0

    .line 23
    .line 24
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 25
    .line 26
    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 29
    .line 30
    .line 31
    move-result-object p1

    .line 32
    instance-of v2, p1, Lcom/anagh/openliquid/internal/d1;

    .line 33
    .line 34
    if-eqz v2, :cond_0

    .line 35
    .line 36
    check-cast p1, Lcom/anagh/openliquid/internal/d1;

    .line 37
    .line 38
    invoke-interface {p1, v0}, Lcom/anagh/openliquid/internal/d1;->setInsets(Landroid/graphics/Rect;)V

    .line 39
    .line 40
    .line 41
    :cond_0
    const-wide/16 v2, -0x12e

    .line 42
    .line 43
    invoke-virtual {p0, v2, v3}, Lcom/anagh/openliquid/internal/Workspace;->W0(J)Lcom/anagh/openliquid/internal/CellLayout;

    .line 44
    .line 45
    .line 46
    move-result-object p1

    .line 47
    if-eqz p1, :cond_1

    .line 48
    .line 49
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_1

    .line 54
    .line 55
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 56
    .line 57
    .line 58
    move-result-object p1

    .line 59
    invoke-virtual {p1, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    instance-of v1, p1, Lcom/anagh/openliquid/internal/d1;

    .line 64
    .line 65
    if-eqz v1, :cond_1

    .line 66
    .line 67
    check-cast p1, Lcom/anagh/openliquid/internal/d1;

    .line 68
    .line 69
    invoke-interface {p1, v0}, Lcom/anagh/openliquid/internal/d1;->setInsets(Landroid/graphics/Rect;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    return-void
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

.method public setLauncherOverlay(Lcom/anagh/openliquid/internal/O1;)V
    .locals 5

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    const/4 p1, 0x0

    .line 5
    invoke-static {p1, p1}, Ljava/lang/Math;->max(FF)F

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    const/high16 v1, 0x3f800000    # 1.0f

    .line 10
    .line 11
    div-float/2addr v0, v1

    .line 12
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Workspace;->T1:Landroid/view/animation/DecelerateInterpolator;

    .line 17
    .line 18
    invoke-virtual {v2, v0}, Landroid/view/animation/DecelerateInterpolator;->getInterpolation(F)F

    .line 19
    .line 20
    .line 21
    move-result v2

    .line 22
    sub-float v2, v1, v2

    .line 23
    .line 24
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 25
    .line 26
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredWidth()I

    .line 31
    .line 32
    .line 33
    move-result v4

    .line 34
    int-to-float v4, v4

    .line 35
    mul-float v4, v4, v0

    .line 36
    .line 37
    mul-float v4, v4, v1

    .line 38
    .line 39
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/O2;->t0:Z

    .line 40
    .line 41
    if-eqz v0, :cond_0

    .line 42
    .line 43
    neg-float v4, v4

    .line 44
    :cond_0
    iput v4, p0, Lcom/anagh/openliquid/internal/Workspace;->P1:F

    .line 45
    .line 46
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageIndicator()Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_1

    .line 51
    .line 52
    invoke-virtual {v0, v4}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->setTranslationX(F)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 56
    .line 57
    .line 58
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 59
    .line 60
    .line 61
    move-result v0

    .line 62
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-eqz v0, :cond_2

    .line 67
    .line 68
    invoke-virtual {v0, v4}, Landroid/view/View;->setTranslationX(F)V

    .line 69
    .line 70
    .line 71
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 72
    .line 73
    .line 74
    :cond_2
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    if-eqz v0, :cond_3

    .line 79
    .line 80
    invoke-virtual {v0, v4}, Lcom/anagh/openliquid/internal/Hotseat;->setTranslationX(F)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 84
    .line 85
    .line 86
    :cond_3
    cmpl-float v0, v4, p1

    .line 87
    .line 88
    if-nez v0, :cond_5

    .line 89
    .line 90
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    add-int/lit8 v0, v0, -0x1

    .line 95
    .line 96
    :goto_0
    if-ltz v0, :cond_5

    .line 97
    .line 98
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 99
    .line 100
    .line 101
    move-result-object v1

    .line 102
    if-eqz v1, :cond_4

    .line 103
    .line 104
    invoke-virtual {v1, p1}, Landroid/view/View;->setTranslationX(F)V

    .line 105
    .line 106
    .line 107
    invoke-virtual {v1, v2}, Landroid/view/View;->setAlpha(F)V

    .line 108
    .line 109
    .line 110
    :cond_4
    add-int/lit8 v0, v0, -0x1

    .line 111
    .line 112
    goto :goto_0

    .line 113
    :cond_5
    return-void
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
.end method

.method public setScaleX(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/O2;->setScaleX(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->w1(F)V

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

.method public setScaleY(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/O2;->setScaleY(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->w1(F)V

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

.method public setState(Lcom/anagh/openliquid/internal/t3;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 2
    .line 3
    return-void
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setTranslationY(F)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->setTranslationY(F)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->w1(F)V

    .line 5
    .line 6
    .line 7
    return-void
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

.method public setup(Lcom/anagh/openliquid/internal/d0;)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    new-instance v0, Lg2/e;

    .line 5
    .line 6
    const/16 v1, 0x15

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v0, v1, v2}, Lg2/e;-><init>(IZ)V

    .line 10
    .line 11
    .line 12
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 13
    .line 14
    iput-object v1, v0, Lg2/e;->n:Ljava/lang/Object;

    .line 15
    .line 16
    new-instance v1, Lcom/anagh/openliquid/internal/a;

    .line 17
    .line 18
    invoke-direct {v1}, Lcom/anagh/openliquid/internal/a;-><init>()V

    .line 19
    .line 20
    .line 21
    iput-object v1, v0, Lg2/e;->l:Ljava/lang/Object;

    .line 22
    .line 23
    iput-object v0, v1, Lcom/anagh/openliquid/internal/a;->n:Lcom/anagh/openliquid/internal/I2;

    .line 24
    .line 25
    iput-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->k1:Lg2/e;

    .line 26
    .line 27
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->d1:Lcom/anagh/openliquid/internal/d0;

    .line 28
    .line 29
    const/4 p1, 0x0

    .line 30
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->v1(Z)V

    .line 31
    .line 32
    .line 33
    return-void
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final t()Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    return v0
.end method

.method public final t1()V
    .locals 15

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isWorkspaceLoading()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x1

    .line 8
    if-eqz v1, :cond_0

    .line 9
    .line 10
    const-string v0, "Workspace"

    .line 11
    .line 12
    const-string v1, "    - workspace loading, skip"

    .line 13
    .line 14
    invoke-static {v0, v1, v2}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/O2;->c0:Z

    .line 19
    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/Workspace;->q1:Z

    .line 23
    .line 24
    return-void

    .line 25
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getNextPage()I

    .line 26
    .line 27
    .line 28
    move-result v1

    .line 29
    new-instance v3, Ljava/util/ArrayList;

    .line 30
    .line 31
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 32
    .line 33
    .line 34
    iget-object v4, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 35
    .line 36
    invoke-virtual {v4}, Landroid/util/LongSparseArray;->size()I

    .line 37
    .line 38
    .line 39
    move-result v5

    .line 40
    const/4 v6, 0x0

    .line 41
    const/4 v7, 0x0

    .line 42
    :goto_0
    if-ge v7, v5, :cond_3

    .line 43
    .line 44
    invoke-virtual {v4, v7}, Landroid/util/LongSparseArray;->keyAt(I)J

    .line 45
    .line 46
    .line 47
    move-result-wide v8

    .line 48
    invoke-virtual {v4, v7}, Landroid/util/LongSparseArray;->valueAt(I)Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v10

    .line 52
    check-cast v10, Lcom/anagh/openliquid/internal/CellLayout;

    .line 53
    .line 54
    const-wide/16 v11, 0x0

    .line 55
    .line 56
    cmp-long v13, v8, v11

    .line 57
    .line 58
    if-ltz v13, :cond_2

    .line 59
    .line 60
    invoke-virtual {v10}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 61
    .line 62
    .line 63
    move-result-object v10

    .line 64
    invoke-virtual {v10}, Landroid/view/ViewGroup;->getChildCount()I

    .line 65
    .line 66
    .line 67
    move-result v10

    .line 68
    if-nez v10, :cond_2

    .line 69
    .line 70
    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 71
    .line 72
    .line 73
    move-result-object v8

    .line 74
    invoke-virtual {v3, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    :cond_2
    add-int/lit8 v7, v7, 0x1

    .line 78
    .line 79
    goto :goto_0

    .line 80
    :cond_3
    invoke-static {}, Lcom/anagh/openliquid/internal/T1;->b()Lcom/anagh/openliquid/internal/T1;

    .line 81
    .line 82
    .line 83
    move-result-object v5

    .line 84
    iget-object v5, v5, Lcom/anagh/openliquid/internal/T1;->f:Lg3/d;

    .line 85
    .line 86
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 87
    .line 88
    .line 89
    move-result v7

    .line 90
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumRightCustomPages()I

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    add-int/2addr v8, v7

    .line 95
    add-int/2addr v8, v2

    .line 96
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    move-result v2

    .line 100
    const/4 v7, 0x0

    .line 101
    const/4 v9, 0x0

    .line 102
    :goto_1
    iget-object v10, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 103
    .line 104
    if-ge v9, v2, :cond_7

    .line 105
    .line 106
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v11

    .line 110
    add-int/lit8 v9, v9, 0x1

    .line 111
    .line 112
    check-cast v11, Ljava/lang/Long;

    .line 113
    .line 114
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 115
    .line 116
    .line 117
    move-result-wide v12

    .line 118
    invoke-virtual {v4, v12, v13}, Landroid/util/LongSparseArray;->get(J)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object v12

    .line 122
    check-cast v12, Lcom/anagh/openliquid/internal/CellLayout;

    .line 123
    .line 124
    invoke-virtual {v11}, Ljava/lang/Long;->longValue()J

    .line 125
    .line 126
    .line 127
    move-result-wide v13

    .line 128
    invoke-virtual {v4, v13, v14}, Landroid/util/LongSparseArray;->remove(J)V

    .line 129
    .line 130
    .line 131
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 132
    .line 133
    .line 134
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 135
    .line 136
    .line 137
    move-result v11

    .line 138
    if-le v11, v8, :cond_6

    .line 139
    .line 140
    invoke-virtual {p0, v12}, Landroid/view/ViewGroup;->indexOfChild(Landroid/view/View;)I

    .line 141
    .line 142
    .line 143
    move-result v10

    .line 144
    if-ge v10, v1, :cond_4

    .line 145
    .line 146
    add-int/lit8 v7, v7, 0x1

    .line 147
    .line 148
    :cond_4
    if-eqz v5, :cond_5

    .line 149
    .line 150
    iget-object v10, v5, Lg3/d;->m:LG/d;

    .line 151
    .line 152
    if-eqz v10, :cond_5

    .line 153
    .line 154
    const/4 v10, 0x2

    .line 155
    invoke-virtual {v12, v10, v6}, Lcom/anagh/openliquid/internal/CellLayout;->n(IZ)V

    .line 156
    .line 157
    .line 158
    :cond_5
    invoke-virtual {p0, v12}, Lcom/anagh/openliquid/internal/O2;->removeView(Landroid/view/View;)V

    .line 159
    .line 160
    .line 161
    goto :goto_2

    .line 162
    :cond_6
    const/4 v11, 0x0

    .line 163
    iput-object v11, p0, Lcom/anagh/openliquid/internal/Workspace;->J0:Lcom/anagh/openliquid/internal/D1;

    .line 164
    .line 165
    const-wide/16 v13, -0xc9

    .line 166
    .line 167
    invoke-virtual {v4, v13, v14, v12}, Landroid/util/LongSparseArray;->put(JLjava/lang/Object;)V

    .line 168
    .line 169
    .line 170
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 171
    .line 172
    .line 173
    move-result-object v11

    .line 174
    invoke-virtual {v10, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    :goto_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->x1()V

    .line 178
    .line 179
    .line 180
    goto :goto_1

    .line 181
    :cond_7
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 182
    .line 183
    .line 184
    move-result v2

    .line 185
    if-nez v2, :cond_8

    .line 186
    .line 187
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getModel()Lcom/anagh/openliquid/internal/LauncherModel;

    .line 188
    .line 189
    .line 190
    move-result-object v2

    .line 191
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 192
    .line 193
    .line 194
    invoke-static {v0, v10}, Lcom/anagh/openliquid/internal/LauncherModel;->I(Landroid/content/Context;Ljava/util/ArrayList;)V

    .line 195
    .line 196
    .line 197
    :cond_8
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-nez v0, :cond_9

    .line 202
    .line 203
    if-ltz v7, :cond_9

    .line 204
    .line 205
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getFirstNormalPageIndex()I

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    sub-int/2addr v1, v7

    .line 210
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getLastNormalPageIndex()I

    .line 211
    .line 212
    .line 213
    move-result v2

    .line 214
    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    .line 215
    .line 216
    .line 217
    move-result v1

    .line 218
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 219
    .line 220
    .line 221
    move-result v0

    .line 222
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/O2;->setCurrentPage(I)V

    .line 223
    .line 224
    .line 225
    :cond_9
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

.method public final u(Lcom/anagh/openliquid/internal/p0;)Z
    .locals 16

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v1, p1

    .line 4
    .line 5
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-object v6, v0, Lcom/anagh/openliquid/internal/Workspace;->a1:Lcom/anagh/openliquid/internal/CellLayout;

    .line 9
    .line 10
    iget-object v2, v1, Lcom/anagh/openliquid/internal/p0;->h:Lcom/anagh/openliquid/internal/m0;

    .line 11
    .line 12
    const/4 v12, 0x1

    .line 13
    if-eq v2, v0, :cond_d

    .line 14
    .line 15
    const/4 v13, 0x0

    .line 16
    if-nez v6, :cond_0

    .line 17
    .line 18
    goto/16 :goto_8

    .line 19
    .line 20
    :cond_0
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 21
    .line 22
    sget-object v3, Lcom/anagh/openliquid/internal/t3;->l:Lcom/anagh/openliquid/internal/t3;

    .line 23
    .line 24
    if-eq v2, v3, :cond_2

    .line 25
    .line 26
    sget-object v3, Lcom/anagh/openliquid/internal/t3;->n:Lcom/anagh/openliquid/internal/t3;

    .line 27
    .line 28
    if-ne v2, v3, :cond_1

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return v13

    .line 32
    :cond_2
    :goto_0
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 33
    .line 34
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/p0;->a([F)[F

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    iput-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 39
    .line 40
    iget-object v14, v0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 41
    .line 42
    invoke-virtual {v14, v6}, Lcom/anagh/openliquid/internal/Launcher;->isHotseatLayout(Landroid/view/View;)Z

    .line 43
    .line 44
    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_3

    .line 47
    .line 48
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 49
    .line 50
    .line 51
    move-result-object v2

    .line 52
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 53
    .line 54
    invoke-virtual {v0, v2, v3}, Lcom/anagh/openliquid/internal/Workspace;->j1(Lcom/anagh/openliquid/internal/Hotseat;[F)V

    .line 55
    .line 56
    .line 57
    goto :goto_1

    .line 58
    :cond_3
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-static {v6, v2, v3}, Lcom/anagh/openliquid/internal/Workspace;->i1(Landroid/view/View;[FLandroid/graphics/Matrix;)V

    .line 62
    .line 63
    .line 64
    :goto_1
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 65
    .line 66
    if-eqz v2, :cond_4

    .line 67
    .line 68
    iget v3, v2, Lcom/anagh/openliquid/internal/J;->d:I

    .line 69
    .line 70
    iget v2, v2, Lcom/anagh/openliquid/internal/J;->e:I

    .line 71
    .line 72
    :goto_2
    move v8, v2

    .line 73
    move v9, v3

    .line 74
    goto :goto_3

    .line 75
    :cond_4
    iget-object v2, v1, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, Lcom/anagh/openliquid/internal/i1;

    .line 78
    .line 79
    iget v3, v2, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 80
    .line 81
    iget v2, v2, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 82
    .line 83
    goto :goto_2

    .line 84
    :goto_3
    iget-object v2, v1, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 85
    .line 86
    instance-of v3, v2, LB3/c;

    .line 87
    .line 88
    if-eqz v3, :cond_5

    .line 89
    .line 90
    check-cast v2, LB3/c;

    .line 91
    .line 92
    iget v3, v2, Lcom/anagh/openliquid/internal/i1;->s:I

    .line 93
    .line 94
    iget v2, v2, Lcom/anagh/openliquid/internal/i1;->t:I

    .line 95
    .line 96
    move v5, v2

    .line 97
    move v4, v3

    .line 98
    goto :goto_4

    .line 99
    :cond_5
    move v5, v8

    .line 100
    move v4, v9

    .line 101
    :goto_4
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 102
    .line 103
    aget v3, v2, v13

    .line 104
    .line 105
    float-to-int v3, v3

    .line 106
    aget v2, v2, v12

    .line 107
    .line 108
    float-to-int v2, v2

    .line 109
    iget-object v7, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 110
    .line 111
    move v15, v3

    .line 112
    move v3, v2

    .line 113
    move v2, v15

    .line 114
    invoke-static/range {v2 .. v7}, Lcom/anagh/openliquid/internal/Workspace;->O0(IIIILcom/anagh/openliquid/internal/CellLayout;[I)[I

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    iput-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 119
    .line 120
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 121
    .line 122
    aget v7, v3, v13

    .line 123
    .line 124
    aget v3, v3, v12

    .line 125
    .line 126
    invoke-virtual {v6, v7, v3, v2}, Lcom/anagh/openliquid/internal/CellLayout;->t(FF[I)F

    .line 127
    .line 128
    .line 129
    move-result v2

    .line 130
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/Workspace;->B1:Z

    .line 131
    .line 132
    iget-object v7, v6, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 133
    .line 134
    if-eqz v3, :cond_7

    .line 135
    .line 136
    iget-object v3, v1, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 137
    .line 138
    check-cast v3, Lcom/anagh/openliquid/internal/i1;

    .line 139
    .line 140
    iget-object v10, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 141
    .line 142
    invoke-static {v3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 146
    .line 147
    .line 148
    iget v11, v0, Lcom/anagh/openliquid/internal/Workspace;->D1:F

    .line 149
    .line 150
    cmpl-float v11, v2, v11

    .line 151
    .line 152
    if-lez v11, :cond_6

    .line 153
    .line 154
    const/4 v3, 0x0

    .line 155
    goto :goto_5

    .line 156
    :cond_6
    aget v11, v10, v13

    .line 157
    .line 158
    aget v10, v10, v12

    .line 159
    .line 160
    invoke-virtual {v7, v11, v10}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 161
    .line 162
    .line 163
    move-result-object v10

    .line 164
    invoke-virtual {v0, v10, v3, v12}, Lcom/anagh/openliquid/internal/Workspace;->z1(Landroid/view/View;Lcom/anagh/openliquid/internal/i1;Z)Z

    .line 165
    .line 166
    .line 167
    move-result v3

    .line 168
    :goto_5
    if-eqz v3, :cond_7

    .line 169
    .line 170
    goto/16 :goto_a

    .line 171
    .line 172
    :cond_7
    iget-boolean v3, v0, Lcom/anagh/openliquid/internal/Workspace;->C1:Z

    .line 173
    .line 174
    if-eqz v3, :cond_9

    .line 175
    .line 176
    iget-object v1, v1, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 177
    .line 178
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 179
    .line 180
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 181
    .line 182
    .line 183
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    iget v10, v0, Lcom/anagh/openliquid/internal/Workspace;->D1:F

    .line 187
    .line 188
    cmpl-float v2, v2, v10

    .line 189
    .line 190
    if-lez v2, :cond_8

    .line 191
    .line 192
    const/4 v1, 0x0

    .line 193
    goto :goto_6

    .line 194
    :cond_8
    aget v2, v3, v13

    .line 195
    .line 196
    aget v3, v3, v12

    .line 197
    .line 198
    invoke-virtual {v7, v2, v3}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 199
    .line 200
    .line 201
    move-result-object v2

    .line 202
    invoke-static {v2, v1}, Lcom/anagh/openliquid/internal/Workspace;->y1(Landroid/view/View;Ljava/lang/Object;)Z

    .line 203
    .line 204
    .line 205
    move-result v1

    .line 206
    :goto_6
    if-eqz v1, :cond_9

    .line 207
    .line 208
    goto :goto_a

    .line 209
    :cond_9
    const/4 v1, 0x2

    .line 210
    new-array v10, v1, [I

    .line 211
    .line 212
    iget-object v1, v0, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 213
    .line 214
    aget v2, v1, v13

    .line 215
    .line 216
    float-to-int v2, v2

    .line 217
    aget v1, v1, v12

    .line 218
    .line 219
    float-to-int v3, v1

    .line 220
    move-object v1, v6

    .line 221
    move v6, v9

    .line 222
    iget-object v9, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 223
    .line 224
    const/4 v11, 0x4

    .line 225
    move v7, v8

    .line 226
    const/4 v8, 0x0

    .line 227
    invoke-virtual/range {v1 .. v11}, Lcom/anagh/openliquid/internal/CellLayout;->B(IIIIIILandroid/view/View;[I[II)[I

    .line 228
    .line 229
    .line 230
    move-result-object v2

    .line 231
    iput-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 232
    .line 233
    aget v3, v2, v13

    .line 234
    .line 235
    if-ltz v3, :cond_a

    .line 236
    .line 237
    aget v2, v2, v12

    .line 238
    .line 239
    if-ltz v2, :cond_a

    .line 240
    .line 241
    goto :goto_9

    .line 242
    :cond_a
    invoke-virtual {v14, v1}, Lcom/anagh/openliquid/internal/Launcher;->isHotseatLayout(Landroid/view/View;)Z

    .line 243
    .line 244
    .line 245
    move-result v1

    .line 246
    iget-object v2, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 247
    .line 248
    if-eqz v2, :cond_c

    .line 249
    .line 250
    if-eqz v1, :cond_c

    .line 251
    .line 252
    invoke-virtual {v14}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 253
    .line 254
    .line 255
    move-result-object v2

    .line 256
    iget-object v3, v0, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 257
    .line 258
    aget v4, v3, v13

    .line 259
    .line 260
    aget v3, v3, v12

    .line 261
    .line 262
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 263
    .line 264
    .line 265
    iget v2, v2, Lcom/anagh/openliquid/internal/Hotseat;->Y0:I

    .line 266
    .line 267
    if-ne v4, v2, :cond_b

    .line 268
    .line 269
    goto :goto_7

    .line 270
    :cond_b
    const/4 v12, 0x0

    .line 271
    :goto_7
    if-eqz v12, :cond_c

    .line 272
    .line 273
    :goto_8
    return v13

    .line 274
    :cond_c
    invoke-virtual {v14, v1}, Lcom/anagh/openliquid/internal/Launcher;->showOutOfSpaceMessage(Z)V

    .line 275
    .line 276
    .line 277
    return v13

    .line 278
    :cond_d
    move-object v1, v6

    .line 279
    :goto_9
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->R0(Lcom/anagh/openliquid/internal/CellLayout;)J

    .line 280
    .line 281
    .line 282
    move-result-wide v1

    .line 283
    const-wide/16 v3, -0xc9

    .line 284
    .line 285
    cmp-long v5, v1, v3

    .line 286
    .line 287
    if-nez v5, :cond_e

    .line 288
    .line 289
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Workspace;->F0()J

    .line 290
    .line 291
    .line 292
    :cond_e
    :goto_a
    return v12
.end method

.method public final u1()V
    .locals 8

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/f3;->k:Z

    .line 2
    .line 3
    sget-object v1, Lcom/anagh/openliquid/internal/t3;->l:Lcom/anagh/openliquid/internal/t3;

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x4

    .line 7
    if-eqz v0, :cond_6

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumLeftCustomPages()I

    .line 14
    .line 15
    .line 16
    move-result v4

    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->getNumRightCustomPages()I

    .line 18
    .line 19
    .line 20
    move-result v5

    .line 21
    sub-int/2addr v0, v5

    .line 22
    :goto_0
    sget-object v5, Lcom/anagh/openliquid/internal/t3;->p:Lcom/anagh/openliquid/internal/t3;

    .line 23
    .line 24
    if-ge v4, v0, :cond_3

    .line 25
    .line 26
    invoke-virtual {p0, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 27
    .line 28
    .line 29
    move-result-object v6

    .line 30
    check-cast v6, Lcom/anagh/openliquid/internal/CellLayout;

    .line 31
    .line 32
    invoke-static {v6}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    iget-object v7, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 36
    .line 37
    if-ne v7, v5, :cond_1

    .line 38
    .line 39
    const/4 v5, 0x1

    .line 40
    invoke-virtual {v6, v5}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 41
    .line 42
    .line 43
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    invoke-virtual {v5, v3}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 48
    .line 49
    .line 50
    invoke-virtual {p0, v4}, Lcom/anagh/openliquid/internal/Workspace;->S0(I)Ljava/lang/String;

    .line 51
    .line 52
    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v6, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 55
    .line 56
    .line 57
    iget-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->R1:Lg3/e;

    .line 58
    .line 59
    if-nez v5, :cond_0

    .line 60
    .line 61
    new-instance v5, Lg3/e;

    .line 62
    .line 63
    invoke-direct {v5, p0}, Lg3/e;-><init>(Lcom/anagh/openliquid/internal/Workspace;)V

    .line 64
    .line 65
    .line 66
    iput-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->R1:Lg3/e;

    .line 67
    .line 68
    :cond_0
    iget-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->R1:Lg3/e;

    .line 69
    .line 70
    invoke-virtual {v6, v5}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 71
    .line 72
    .line 73
    goto :goto_2

    .line 74
    :cond_1
    if-ne v7, v1, :cond_2

    .line 75
    .line 76
    const/4 v5, 0x0

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    const/4 v5, 0x4

    .line 79
    :goto_1
    const/4 v7, 0x2

    .line 80
    invoke-virtual {v6, v7}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 81
    .line 82
    .line 83
    invoke-virtual {v6}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 84
    .line 85
    .line 86
    move-result-object v7

    .line 87
    invoke-virtual {v7, v5}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 88
    .line 89
    .line 90
    const/4 v5, 0x0

    .line 91
    invoke-virtual {v6, v5}, Landroid/view/View;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v6, v5}, Landroid/view/View;->setAccessibilityDelegate(Landroid/view/View$AccessibilityDelegate;)V

    .line 95
    .line 96
    .line 97
    :goto_2
    add-int/lit8 v4, v4, 0x1

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 101
    .line 102
    if-eq v0, v1, :cond_5

    .line 103
    .line 104
    if-ne v0, v5, :cond_4

    .line 105
    .line 106
    goto :goto_3

    .line 107
    :cond_4
    const/4 v2, 0x4

    .line 108
    :cond_5
    :goto_3
    invoke-virtual {p0, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 109
    .line 110
    .line 111
    return-void

    .line 112
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 113
    .line 114
    if-ne v0, v1, :cond_7

    .line 115
    .line 116
    goto :goto_4

    .line 117
    :cond_7
    const/4 v2, 0x4

    .line 118
    :goto_4
    invoke-virtual {p0, v2}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 119
    .line 120
    .line 121
    return-void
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

.method public final v1(Z)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 2
    .line 3
    sget-object v1, Lcom/anagh/openliquid/internal/t3;->p:Lcom/anagh/openliquid/internal/t3;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eq v0, v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    :goto_0
    sget-boolean v1, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 13
    .line 14
    if-nez v1, :cond_3

    .line 15
    .line 16
    invoke-static {}, Lw3/M;->K()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 21
    .line 22
    goto :goto_1

    .line 23
    :cond_1
    if-nez p1, :cond_2

    .line 24
    .line 25
    if-nez v0, :cond_2

    .line 26
    .line 27
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/Workspace;->o1:Z

    .line 28
    .line 29
    if-nez p1, :cond_2

    .line 30
    .line 31
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/O2;->c0:Z

    .line 32
    .line 33
    if-eqz p1, :cond_3

    .line 34
    .line 35
    :cond_2
    const/4 p1, 0x1

    .line 36
    goto :goto_2

    .line 37
    :cond_3
    :goto_1
    const/4 p1, 0x0

    .line 38
    :goto_2
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->p1:Z

    .line 39
    .line 40
    if-eq p1, v0, :cond_5

    .line 41
    .line 42
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Workspace;->p1:Z

    .line 43
    .line 44
    const/4 v0, -0x1

    .line 45
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->E0:I

    .line 46
    .line 47
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->F0:I

    .line 48
    .line 49
    iput v0, p0, Lcom/anagh/openliquid/internal/Workspace;->G0:I

    .line 50
    .line 51
    if-eqz p1, :cond_4

    .line 52
    .line 53
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->t1:[I

    .line 54
    .line 55
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/O2;->P([I)V

    .line 56
    .line 57
    .line 58
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->t1:[I

    .line 59
    .line 60
    aget v0, p1, v3

    .line 61
    .line 62
    aget p1, p1, v2

    .line 63
    .line 64
    invoke-virtual {p0, v0, p1}, Lcom/anagh/openliquid/internal/Workspace;->L0(II)V

    .line 65
    .line 66
    .line 67
    return-void

    .line 68
    :cond_4
    const/4 p1, 0x0

    .line 69
    :goto_3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getPageCount()I

    .line 70
    .line 71
    .line 72
    move-result v0

    .line 73
    if-ge p1, v0, :cond_5

    .line 74
    .line 75
    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 80
    .line 81
    invoke-virtual {v0, v3}, Lcom/anagh/openliquid/internal/CellLayout;->o(Z)V

    .line 82
    .line 83
    .line 84
    add-int/lit8 p1, p1, 0x1

    .line 85
    .line 86
    goto :goto_3

    .line 87
    :cond_5
    return-void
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

.method public final w(Z)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->N1:Z

    .line 3
    .line 4
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Workspace;->O1:Z

    .line 5
    .line 6
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->M1:Lcom/anagh/openliquid/internal/E0;

    .line 7
    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/E0;->run()V

    .line 11
    .line 12
    .line 13
    :cond_0
    return-void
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

.method public final w0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->H0:Lw3/Q;

    .line 2
    .line 3
    const-wide/16 v1, -0xc9

    .line 4
    .line 5
    invoke-virtual {v0, v1, v2}, Lw3/Q;->e(J)Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    add-int/lit8 v0, v0, -0x1

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    :goto_0
    invoke-virtual {p0, v0, v1, v2}, Lcom/anagh/openliquid/internal/Workspace;->b1(IJ)V

    .line 29
    .line 30
    .line 31
    :cond_1
    return-void
    .line 32
    .line 33
.end method

.method public final w1(F)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    goto :goto_1

    .line 8
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->t1:[I

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/O2;->P([I)V

    .line 11
    .line 12
    .line 13
    const/4 v2, 0x0

    .line 14
    aget v3, v1, v2

    .line 15
    .line 16
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 17
    .line 18
    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x1

    .line 21
    sub-int/2addr v0, v4

    .line 22
    aget v1, v1, v4

    .line 23
    .line 24
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 25
    .line 26
    .line 27
    move-result v1

    .line 28
    if-le v3, v1, :cond_1

    .line 29
    .line 30
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/O2;->getCurrentPage()I

    .line 31
    .line 32
    .line 33
    move-result v1

    .line 34
    add-int/lit8 v3, v1, -0x1

    .line 35
    .line 36
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 37
    .line 38
    .line 39
    move-result v3

    .line 40
    add-int/2addr v1, v4

    .line 41
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 42
    .line 43
    .line 44
    move-result v1

    .line 45
    :cond_1
    :goto_0
    if-gt v3, v1, :cond_3

    .line 46
    .line 47
    invoke-virtual {p0, v3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    instance-of v2, v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 52
    .line 53
    if-eqz v2, :cond_2

    .line 54
    .line 55
    check-cast v0, Lcom/anagh/openliquid/internal/CellLayout;

    .line 56
    .line 57
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/V2;->r(F)V

    .line 62
    .line 63
    .line 64
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_3
    :goto_1
    return-void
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

.method public final x(Lcom/anagh/openliquid/internal/J;Z)V
    .locals 2

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    iget-object v0, p1, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 5
    .line 6
    invoke-virtual {v0}, Landroid/view/View;->isInTouchMode()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-nez v1, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 14
    .line 15
    instance-of p1, v0, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 16
    .line 17
    if-eqz p1, :cond_1

    .line 18
    .line 19
    move-object p1, v0

    .line 20
    check-cast p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 21
    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/FolderIcon;->setVisibilityGlassBackground(Z)V

    .line 24
    .line 25
    .line 26
    :cond_1
    const/4 p1, 0x4

    .line 27
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-interface {p1}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    check-cast p1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 39
    .line 40
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    .line 42
    .line 43
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 44
    .line 45
    .line 46
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/CellLayout;->x(Landroid/view/View;)V

    .line 47
    .line 48
    .line 49
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    invoke-static {p0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    new-instance p1, Landroid/graphics/Point;

    .line 56
    .line 57
    invoke-direct {p1}, Landroid/graphics/Point;-><init>()V

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0, p1, p0, p2}, Lcom/anagh/openliquid/internal/Workspace;->A0(Landroid/view/View;Landroid/graphics/Point;Lcom/anagh/openliquid/internal/m0;Z)V

    .line 61
    .line 62
    .line 63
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
.end method

.method public final x0(Landroid/view/View;JJIIIIZZ)V
    .locals 11

    .line 1
    move-wide v0, p4

    .line 2
    move/from16 v2, p8

    .line 3
    .line 4
    move/from16 v3, p9

    .line 5
    .line 6
    const-string v4, "Failed to add to item at ("

    .line 7
    .line 8
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 9
    .line 10
    .line 11
    const-wide/16 v5, -0x64

    .line 12
    .line 13
    cmp-long v7, p2, v5

    .line 14
    .line 15
    if-nez v7, :cond_0

    .line 16
    .line 17
    :try_start_0
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->W0(J)Lcom/anagh/openliquid/internal/CellLayout;

    .line 18
    .line 19
    .line 20
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    if-nez v5, :cond_0

    .line 22
    .line 23
    goto/16 :goto_6

    .line 24
    .line 25
    :catchall_0
    move-exception v0

    .line 26
    move-object p1, v0

    .line 27
    goto/16 :goto_5

    .line 28
    .line 29
    :cond_0
    const-wide/16 v5, -0xc9

    .line 30
    .line 31
    cmp-long v7, v0, v5

    .line 32
    .line 33
    if-eqz v7, :cond_a

    .line 34
    .line 35
    iget-object v5, p0, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 36
    .line 37
    const-wide/16 v6, -0x65

    .line 38
    .line 39
    const/4 v8, 0x1

    .line 40
    const/4 v9, 0x0

    .line 41
    cmp-long v10, p2, v6

    .line 42
    .line 43
    if-nez v10, :cond_3

    .line 44
    .line 45
    :try_start_1
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 46
    .line 47
    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/Hotseat;->getLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 50
    .line 51
    .line 52
    move-result-object p2

    .line 53
    new-instance p3, Lcom/anagh/openliquid/internal/S0;

    .line 54
    .line 55
    const/4 v6, 0x1

    .line 56
    invoke-direct {p3, v6}, Lcom/anagh/openliquid/internal/S0;-><init>(I)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 60
    .line 61
    .line 62
    instance-of p3, p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 63
    .line 64
    if-eqz p3, :cond_1

    .line 65
    .line 66
    move-object p3, p1

    .line 67
    check-cast p3, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 68
    .line 69
    invoke-virtual {p3, v9}, Lcom/anagh/openliquid/internal/FolderIcon;->setTextVisible(Z)V

    .line 70
    .line 71
    .line 72
    :cond_1
    if-eqz p11, :cond_2

    .line 73
    .line 74
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 75
    .line 76
    .line 77
    move-result-object p3

    .line 78
    long-to-int v1, v0

    .line 79
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 83
    .line 84
    .line 85
    move-result-object p3

    .line 86
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    .line 88
    .line 89
    const/4 p3, 0x0

    .line 90
    goto :goto_1

    .line 91
    :cond_2
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 92
    .line 93
    .line 94
    move-result-object p3

    .line 95
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    :goto_0
    move/from16 v1, p6

    .line 99
    .line 100
    move/from16 p3, p7

    .line 101
    .line 102
    goto :goto_1

    .line 103
    :cond_3
    instance-of p2, p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 104
    .line 105
    if-eqz p2, :cond_4

    .line 106
    .line 107
    move-object p2, p1

    .line 108
    check-cast p2, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 109
    .line 110
    invoke-virtual {p2, v8}, Lcom/anagh/openliquid/internal/FolderIcon;->setTextVisible(Z)V

    .line 111
    .line 112
    .line 113
    :cond_4
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/Workspace;->W0(J)Lcom/anagh/openliquid/internal/CellLayout;

    .line 114
    .line 115
    .line 116
    move-result-object p2

    .line 117
    new-instance p3, Lcom/anagh/openliquid/internal/S0;

    .line 118
    .line 119
    const/4 v0, 0x2

    .line 120
    invoke-direct {p3, v0}, Lcom/anagh/openliquid/internal/S0;-><init>(I)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {p1, p3}, Landroid/view/View;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    .line 124
    .line 125
    .line 126
    goto :goto_0

    .line 127
    :goto_1
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    instance-of v6, v0, Lcom/anagh/openliquid/internal/L;

    .line 132
    .line 133
    if-nez v6, :cond_5

    .line 134
    .line 135
    new-instance v0, Lcom/anagh/openliquid/internal/L;

    .line 136
    .line 137
    invoke-direct {v0, v1, p3, v2, v3}, Lcom/anagh/openliquid/internal/L;-><init>(IIII)V

    .line 138
    .line 139
    .line 140
    goto :goto_2

    .line 141
    :cond_5
    check-cast v0, Lcom/anagh/openliquid/internal/L;

    .line 142
    .line 143
    iput v1, v0, Lcom/anagh/openliquid/internal/L;->a:I

    .line 144
    .line 145
    iput p3, v0, Lcom/anagh/openliquid/internal/L;->b:I

    .line 146
    .line 147
    iput v2, v0, Lcom/anagh/openliquid/internal/L;->f:I

    .line 148
    .line 149
    iput v3, v0, Lcom/anagh/openliquid/internal/L;->g:I

    .line 150
    .line 151
    :goto_2
    if-gez v2, :cond_6

    .line 152
    .line 153
    if-gez v3, :cond_6

    .line 154
    .line 155
    iput-boolean v9, v0, Lcom/anagh/openliquid/internal/L;->h:Z

    .line 156
    .line 157
    :cond_6
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 158
    .line 159
    .line 160
    move-result-object p3

    .line 161
    check-cast p3, Lcom/anagh/openliquid/internal/i1;

    .line 162
    .line 163
    invoke-virtual {v5, p3}, Lcom/anagh/openliquid/internal/Launcher;->getViewIdForItem(Lcom/anagh/openliquid/internal/i1;)I

    .line 164
    .line 165
    .line 166
    move-result p3

    .line 167
    instance-of v1, p1, Lcom/anagh/openliquid/internal/Folder;

    .line 168
    .line 169
    xor-int/2addr v1, v8

    .line 170
    if-eqz p10, :cond_7

    .line 171
    .line 172
    const/16 p6, 0x0

    .line 173
    .line 174
    :goto_3
    move-object/from16 p5, p1

    .line 175
    .line 176
    move-object p4, p2

    .line 177
    move/from16 p7, p3

    .line 178
    .line 179
    move-object/from16 p8, v0

    .line 180
    .line 181
    move/from16 p9, v1

    .line 182
    .line 183
    goto :goto_4

    .line 184
    :cond_7
    const/4 v2, -0x1

    .line 185
    const/16 p6, -0x1

    .line 186
    .line 187
    goto :goto_3

    .line 188
    :goto_4
    invoke-virtual/range {p4 .. p9}, Lcom/anagh/openliquid/internal/CellLayout;->a(Landroid/view/View;IILcom/anagh/openliquid/internal/L;Z)Z

    .line 189
    .line 190
    .line 191
    move-result p2

    .line 192
    move-object/from16 v0, p8

    .line 193
    .line 194
    if-nez p2, :cond_8

    .line 195
    .line 196
    const-string p2, "Workspace"

    .line 197
    .line 198
    new-instance v1, Ljava/lang/StringBuilder;

    .line 199
    .line 200
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    iget v2, v0, Lcom/anagh/openliquid/internal/L;->a:I

    .line 204
    .line 205
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 206
    .line 207
    .line 208
    const-string v2, ","

    .line 209
    .line 210
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    .line 212
    .line 213
    iget v0, v0, Lcom/anagh/openliquid/internal/L;->b:I

    .line 214
    .line 215
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 216
    .line 217
    .line 218
    const-string v0, ") to CellLayout"

    .line 219
    .line 220
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    .line 222
    .line 223
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 224
    .line 225
    .line 226
    move-result-object v0

    .line 227
    invoke-static {p2, v0, v8}, Lcom/anagh/openliquid/internal/Launcher;->addDumpLog(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 228
    .line 229
    .line 230
    :cond_8
    instance-of p2, p1, Lcom/anagh/openliquid/internal/Folder;

    .line 231
    .line 232
    if-nez p2, :cond_9

    .line 233
    .line 234
    invoke-virtual {p1, v9}, Landroid/view/View;->setHapticFeedbackEnabled(Z)V

    .line 235
    .line 236
    .line 237
    iget-object p2, p0, Lcom/anagh/openliquid/internal/O2;->R:Landroid/view/View$OnLongClickListener;

    .line 238
    .line 239
    invoke-virtual {p1, p2}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

    .line 240
    .line 241
    .line 242
    :cond_9
    instance-of p2, p1, Lcom/anagh/openliquid/internal/q0;

    .line 243
    .line 244
    if-eqz p2, :cond_b

    .line 245
    .line 246
    iget-object p2, p0, Lcom/anagh/openliquid/internal/Workspace;->d1:Lcom/anagh/openliquid/internal/d0;

    .line 247
    .line 248
    check-cast p1, Lcom/anagh/openliquid/internal/q0;

    .line 249
    .line 250
    iget-object p2, p2, Lcom/anagh/openliquid/internal/d0;->l:Ljava/util/ArrayList;

    .line 251
    .line 252
    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 253
    .line 254
    .line 255
    return-void

    .line 256
    :cond_a
    new-instance p1, Ljava/lang/RuntimeException;

    .line 257
    .line 258
    const-string p2, "Screen id should not be EXTRA_EMPTY_SCREEN_ID"

    .line 259
    .line 260
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 261
    .line 262
    .line 263
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 264
    :goto_5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    :cond_b
    :goto_6
    return-void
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
.end method

.method public final x1()V
    .locals 4

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Workspace;->Z0()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 8
    .line 9
    const-wide/16 v1, -0x12e

    .line 10
    .line 11
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    .line 13
    .line 14
    move-result-object v3

    .line 15
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final y0(Landroid/view/View;Lcom/anagh/openliquid/internal/CellLayout;[IFLcom/anagh/openliquid/internal/p0;Z)Z
    .locals 1

    .line 1
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    invoke-static {p5}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    iget p1, p0, Lcom/anagh/openliquid/internal/Workspace;->D1:F

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    cmpl-float p1, p4, p1

    .line 14
    .line 15
    if-lez p1, :cond_0

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    aget p1, p3, v0

    .line 19
    .line 20
    const/4 p4, 0x1

    .line 21
    aget p3, p3, p4

    .line 22
    .line 23
    iget-object p2, p2, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 24
    .line 25
    invoke-virtual {p2, p1, p3}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    iget-boolean p2, p0, Lcom/anagh/openliquid/internal/Workspace;->C1:Z

    .line 30
    .line 31
    if-nez p2, :cond_1

    .line 32
    .line 33
    goto :goto_0

    .line 34
    :cond_1
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Workspace;->C1:Z

    .line 35
    .line 36
    instance-of p2, p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 37
    .line 38
    if-eqz p2, :cond_3

    .line 39
    .line 40
    check-cast p1, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 41
    .line 42
    iget-object p2, p5, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 43
    .line 44
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    .line 46
    .line 47
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    check-cast p2, Lcom/anagh/openliquid/internal/i1;

    .line 51
    .line 52
    iget-object p3, p1, Lcom/anagh/openliquid/internal/FolderIcon;->R0:Lcom/anagh/openliquid/internal/Folder;

    .line 53
    .line 54
    iget-boolean p3, p3, Lcom/anagh/openliquid/internal/Folder;->b0:Z

    .line 55
    .line 56
    if-nez p3, :cond_3

    .line 57
    .line 58
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/FolderIcon;->s0(Lcom/anagh/openliquid/internal/i1;)Z

    .line 59
    .line 60
    .line 61
    move-result p2

    .line 62
    if-eqz p2, :cond_3

    .line 63
    .line 64
    invoke-virtual {p1, p5}, Lcom/anagh/openliquid/internal/FolderIcon;->o0(Lcom/anagh/openliquid/internal/p0;)V

    .line 65
    .line 66
    .line 67
    if-nez p6, :cond_2

    .line 68
    .line 69
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 70
    .line 71
    iget-object p1, p1, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 72
    .line 73
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/Workspace;->U0(Landroid/view/View;)Lcom/anagh/openliquid/internal/CellLayout;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    iget-object p2, p0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 78
    .line 79
    iget-object p2, p2, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 80
    .line 81
    invoke-virtual {p1, p2}, Lcom/anagh/openliquid/internal/CellLayout;->removeView(Landroid/view/View;)V

    .line 82
    .line 83
    .line 84
    :cond_2
    return p4

    .line 85
    :cond_3
    :goto_0
    return v0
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
.end method

.method public final z(Lcom/anagh/openliquid/internal/p0;)V
    .locals 30

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/Workspace;->r1:Z

    .line 9
    .line 10
    if-nez v2, :cond_26

    .line 11
    .line 12
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 13
    .line 14
    sget-object v3, Lcom/anagh/openliquid/internal/t3;->l:Lcom/anagh/openliquid/internal/t3;

    .line 15
    .line 16
    sget-object v4, Lcom/anagh/openliquid/internal/t3;->n:Lcom/anagh/openliquid/internal/t3;

    .line 17
    .line 18
    if-eq v2, v3, :cond_1

    .line 19
    .line 20
    if-ne v2, v4, :cond_0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void

    .line 24
    :cond_1
    :goto_0
    new-instance v2, Landroid/graphics/Rect;

    .line 25
    .line 26
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 27
    .line 28
    .line 29
    iget-object v3, v0, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v3, Lcom/anagh/openliquid/internal/i1;

    .line 32
    .line 33
    if-nez v3, :cond_2

    .line 34
    .line 35
    sget-object v0, Lcom/anagh/openliquid/internal/T1;->h:Ljava/lang/ref/WeakReference;

    .line 36
    .line 37
    return-void

    .line 38
    :cond_2
    iget v5, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 39
    .line 40
    if-ltz v5, :cond_25

    .line 41
    .line 42
    iget v5, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 43
    .line 44
    if-ltz v5, :cond_25

    .line 45
    .line 46
    iget-object v5, v1, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 47
    .line 48
    invoke-virtual {v0, v5}, Lcom/anagh/openliquid/internal/p0;->a([F)[F

    .line 49
    .line 50
    .line 51
    move-result-object v5

    .line 52
    iput-object v5, v1, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 53
    .line 54
    iget-object v5, v1, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 55
    .line 56
    if-nez v5, :cond_3

    .line 57
    .line 58
    const/4 v15, 0x0

    .line 59
    goto :goto_1

    .line 60
    :cond_3
    iget-object v5, v5, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 61
    .line 62
    move-object v15, v5

    .line 63
    :goto_1
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 64
    .line 65
    .line 66
    move-result v5

    .line 67
    iget-object v8, v1, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 68
    .line 69
    const/4 v10, 0x2

    .line 70
    if-eqz v5, :cond_c

    .line 71
    .line 72
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    if-eqz v5, :cond_4

    .line 77
    .line 78
    iget v5, v0, Lcom/anagh/openliquid/internal/p0;->a:I

    .line 79
    .line 80
    iget v11, v0, Lcom/anagh/openliquid/internal/p0;->b:I

    .line 81
    .line 82
    invoke-virtual {v1, v5, v11, v2}, Lcom/anagh/openliquid/internal/Workspace;->g1(IILandroid/graphics/Rect;)Z

    .line 83
    .line 84
    .line 85
    move-result v2

    .line 86
    if-eqz v2, :cond_4

    .line 87
    .line 88
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Hotseat;->getLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 93
    .line 94
    .line 95
    move-result-object v2

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    const/4 v2, 0x0

    .line 98
    :goto_2
    if-nez v2, :cond_9

    .line 99
    .line 100
    iget-object v2, v0, Lcom/anagh/openliquid/internal/p0;->f:Lcom/anagh/openliquid/internal/o0;

    .line 101
    .line 102
    iget v5, v0, Lcom/anagh/openliquid/internal/p0;->a:I

    .line 103
    .line 104
    int-to-float v5, v5

    .line 105
    iget v11, v0, Lcom/anagh/openliquid/internal/p0;->b:I

    .line 106
    .line 107
    int-to-float v11, v11

    .line 108
    invoke-static {v2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 112
    .line 113
    .line 114
    move-result v2

    .line 115
    const v12, 0x7f7fffff    # Float.MAX_VALUE

    .line 116
    .line 117
    .line 118
    const/4 v13, 0x0

    .line 119
    const/4 v14, 0x0

    .line 120
    :goto_3
    if-ge v13, v2, :cond_8

    .line 121
    .line 122
    const/16 v19, 0x1

    .line 123
    .line 124
    iget-object v7, v1, Lcom/anagh/openliquid/internal/Workspace;->I0:Ljava/util/ArrayList;

    .line 125
    .line 126
    invoke-virtual {v7, v13}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 127
    .line 128
    .line 129
    move-result-object v7

    .line 130
    check-cast v7, Ljava/lang/Long;

    .line 131
    .line 132
    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    .line 133
    .line 134
    .line 135
    move-result-wide v16

    .line 136
    invoke-static/range {v16 .. v17}, Lcom/anagh/openliquid/internal/Workspace;->c1(J)Z

    .line 137
    .line 138
    .line 139
    move-result v7

    .line 140
    if-eqz v7, :cond_5

    .line 141
    .line 142
    move/from16 v20, v2

    .line 143
    .line 144
    const/16 v16, 0x0

    .line 145
    .line 146
    const/16 v17, 0x2

    .line 147
    .line 148
    goto/16 :goto_4

    .line 149
    .line 150
    :cond_5
    invoke-virtual {v1, v13}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 151
    .line 152
    .line 153
    move-result-object v7

    .line 154
    check-cast v7, Lcom/anagh/openliquid/internal/CellLayout;

    .line 155
    .line 156
    const/16 v16, 0x0

    .line 157
    .line 158
    new-array v9, v10, [F

    .line 159
    .line 160
    aput v5, v9, v16

    .line 161
    .line 162
    aput v11, v9, v19

    .line 163
    .line 164
    const/16 v17, 0x2

    .line 165
    .line 166
    invoke-virtual {v7}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    .line 167
    .line 168
    .line 169
    move-result-object v10

    .line 170
    iget-object v6, v1, Lcom/anagh/openliquid/internal/Workspace;->i1:Landroid/graphics/Matrix;

    .line 171
    .line 172
    invoke-virtual {v10, v6}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    .line 173
    .line 174
    .line 175
    invoke-static {v7, v9, v6}, Lcom/anagh/openliquid/internal/Workspace;->i1(Landroid/view/View;[FLandroid/graphics/Matrix;)V

    .line 176
    .line 177
    .line 178
    aget v6, v9, v16

    .line 179
    .line 180
    const/4 v10, 0x0

    .line 181
    cmpl-float v20, v6, v10

    .line 182
    .line 183
    if-ltz v20, :cond_6

    .line 184
    .line 185
    const/16 v20, 0x0

    .line 186
    .line 187
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 188
    .line 189
    .line 190
    move-result v10

    .line 191
    int-to-float v10, v10

    .line 192
    cmpg-float v6, v6, v10

    .line 193
    .line 194
    if-gtz v6, :cond_6

    .line 195
    .line 196
    aget v6, v9, v19

    .line 197
    .line 198
    cmpl-float v10, v6, v20

    .line 199
    .line 200
    if-ltz v10, :cond_6

    .line 201
    .line 202
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 203
    .line 204
    .line 205
    move-result v10

    .line 206
    int-to-float v10, v10

    .line 207
    cmpg-float v6, v6, v10

    .line 208
    .line 209
    if-gtz v6, :cond_6

    .line 210
    .line 211
    move-object v2, v7

    .line 212
    goto :goto_5

    .line 213
    :cond_6
    invoke-virtual {v7}, Landroid/view/View;->getWidth()I

    .line 214
    .line 215
    .line 216
    move-result v6

    .line 217
    div-int/lit8 v6, v6, 0x2

    .line 218
    .line 219
    int-to-float v6, v6

    .line 220
    iget-object v10, v1, Lcom/anagh/openliquid/internal/Workspace;->h1:[F

    .line 221
    .line 222
    aput v6, v10, v16

    .line 223
    .line 224
    invoke-virtual {v7}, Landroid/view/View;->getHeight()I

    .line 225
    .line 226
    .line 227
    move-result v6

    .line 228
    div-int/lit8 v6, v6, 0x2

    .line 229
    .line 230
    int-to-float v6, v6

    .line 231
    aput v6, v10, v19

    .line 232
    .line 233
    invoke-static {v7}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 234
    .line 235
    .line 236
    aget v6, v10, v16

    .line 237
    .line 238
    move/from16 v20, v2

    .line 239
    .line 240
    invoke-virtual {v7}, Landroid/view/View;->getLeft()I

    .line 241
    .line 242
    .line 243
    move-result v2

    .line 244
    int-to-float v2, v2

    .line 245
    add-float/2addr v6, v2

    .line 246
    aput v6, v10, v16

    .line 247
    .line 248
    aget v2, v10, v19

    .line 249
    .line 250
    invoke-virtual {v7}, Landroid/view/View;->getTop()I

    .line 251
    .line 252
    .line 253
    move-result v6

    .line 254
    int-to-float v6, v6

    .line 255
    add-float/2addr v2, v6

    .line 256
    aput v2, v10, v19

    .line 257
    .line 258
    aput v5, v9, v16

    .line 259
    .line 260
    aput v11, v9, v19

    .line 261
    .line 262
    aget v2, v10, v16

    .line 263
    .line 264
    sub-float v2, v5, v2

    .line 265
    .line 266
    aget v6, v10, v19

    .line 267
    .line 268
    sub-float/2addr v6, v6

    .line 269
    mul-float v2, v2, v2

    .line 270
    .line 271
    mul-float v6, v6, v6

    .line 272
    .line 273
    add-float/2addr v6, v2

    .line 274
    cmpg-float v2, v6, v12

    .line 275
    .line 276
    if-gez v2, :cond_7

    .line 277
    .line 278
    move v12, v6

    .line 279
    move-object v14, v7

    .line 280
    :cond_7
    :goto_4
    add-int/lit8 v13, v13, 0x1

    .line 281
    .line 282
    move/from16 v2, v20

    .line 283
    .line 284
    const/4 v10, 0x2

    .line 285
    goto/16 :goto_3

    .line 286
    .line 287
    :cond_8
    const/16 v16, 0x0

    .line 288
    .line 289
    const/16 v17, 0x2

    .line 290
    .line 291
    const/16 v19, 0x1

    .line 292
    .line 293
    move-object v2, v14

    .line 294
    goto :goto_5

    .line 295
    :cond_9
    const/16 v16, 0x0

    .line 296
    .line 297
    const/16 v17, 0x2

    .line 298
    .line 299
    const/16 v19, 0x1

    .line 300
    .line 301
    :goto_5
    iget-object v5, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 302
    .line 303
    if-eq v2, v5, :cond_10

    .line 304
    .line 305
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDropLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 306
    .line 307
    .line 308
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDragOverlappingLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 309
    .line 310
    .line 311
    iget-object v5, v1, Lcom/anagh/openliquid/internal/Workspace;->n1:Lcom/anagh/openliquid/internal/t3;

    .line 312
    .line 313
    if-ne v5, v4, :cond_10

    .line 314
    .line 315
    invoke-virtual {v8, v2}, Lcom/anagh/openliquid/internal/Launcher;->isHotseatLayout(Landroid/view/View;)Z

    .line 316
    .line 317
    .line 318
    move-result v2

    .line 319
    if-eqz v2, :cond_a

    .line 320
    .line 321
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Workspace;->k1:Lg2/e;

    .line 322
    .line 323
    iget-object v2, v2, Lg2/e;->l:Ljava/lang/Object;

    .line 324
    .line 325
    check-cast v2, Lcom/anagh/openliquid/internal/a;

    .line 326
    .line 327
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 328
    .line 329
    .line 330
    goto :goto_9

    .line 331
    :cond_a
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Workspace;->k1:Lg2/e;

    .line 332
    .line 333
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 334
    .line 335
    iget-object v5, v2, Lg2/e;->l:Ljava/lang/Object;

    .line 336
    .line 337
    check-cast v5, Lcom/anagh/openliquid/internal/a;

    .line 338
    .line 339
    invoke-virtual {v5}, Lcom/anagh/openliquid/internal/a;->a()V

    .line 340
    .line 341
    .line 342
    if-nez v4, :cond_b

    .line 343
    .line 344
    const-wide/16 v6, 0x3b6

    .line 345
    .line 346
    goto :goto_6

    .line 347
    :cond_b
    const-wide/16 v6, 0x1f4

    .line 348
    .line 349
    :goto_6
    invoke-virtual {v5, v6, v7}, Lcom/anagh/openliquid/internal/a;->b(J)V

    .line 350
    .line 351
    .line 352
    iput-object v4, v2, Lg2/e;->m:Ljava/lang/Object;

    .line 353
    .line 354
    goto :goto_9

    .line 355
    :cond_c
    const/16 v16, 0x0

    .line 356
    .line 357
    const/16 v17, 0x2

    .line 358
    .line 359
    const/16 v19, 0x1

    .line 360
    .line 361
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 362
    .line 363
    .line 364
    move-result-object v4

    .line 365
    if-eqz v4, :cond_e

    .line 366
    .line 367
    iget-object v4, v0, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 368
    .line 369
    instance-of v5, v4, Lcom/anagh/openliquid/internal/b2;

    .line 370
    .line 371
    if-nez v5, :cond_e

    .line 372
    .line 373
    instance-of v4, v4, LB3/c;

    .line 374
    .line 375
    if-eqz v4, :cond_d

    .line 376
    .line 377
    goto :goto_7

    .line 378
    :cond_d
    iget v4, v0, Lcom/anagh/openliquid/internal/p0;->a:I

    .line 379
    .line 380
    iget v5, v0, Lcom/anagh/openliquid/internal/p0;->b:I

    .line 381
    .line 382
    invoke-virtual {v1, v4, v5, v2}, Lcom/anagh/openliquid/internal/Workspace;->g1(IILandroid/graphics/Rect;)Z

    .line 383
    .line 384
    .line 385
    move-result v2

    .line 386
    if-eqz v2, :cond_e

    .line 387
    .line 388
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 389
    .line 390
    .line 391
    move-result-object v2

    .line 392
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Hotseat;->getLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 393
    .line 394
    .line 395
    move-result-object v2

    .line 396
    goto :goto_8

    .line 397
    :cond_e
    :goto_7
    const/4 v2, 0x0

    .line 398
    :goto_8
    if-nez v2, :cond_f

    .line 399
    .line 400
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Workspace;->getCurrentDropLayout()Lcom/anagh/openliquid/internal/CellLayout;

    .line 401
    .line 402
    .line 403
    move-result-object v2

    .line 404
    :cond_f
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 405
    .line 406
    if-eq v2, v4, :cond_10

    .line 407
    .line 408
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDropLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 409
    .line 410
    .line 411
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/Workspace;->setCurrentDragOverlappingLayout(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 412
    .line 413
    .line 414
    :cond_10
    :goto_9
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 415
    .line 416
    if-eqz v2, :cond_26

    .line 417
    .line 418
    invoke-virtual {v8, v2}, Lcom/anagh/openliquid/internal/Launcher;->isHotseatLayout(Landroid/view/View;)Z

    .line 419
    .line 420
    .line 421
    move-result v2

    .line 422
    if-eqz v2, :cond_11

    .line 423
    .line 424
    invoke-virtual {v8}, Lcom/anagh/openliquid/internal/Launcher;->getHotseat()Lcom/anagh/openliquid/internal/Hotseat;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 429
    .line 430
    invoke-virtual {v1, v2, v4}, Lcom/anagh/openliquid/internal/Workspace;->j1(Lcom/anagh/openliquid/internal/Hotseat;[F)V

    .line 431
    .line 432
    .line 433
    goto :goto_a

    .line 434
    :cond_11
    iget-object v2, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 435
    .line 436
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 437
    .line 438
    const/4 v5, 0x0

    .line 439
    invoke-static {v2, v4, v5}, Lcom/anagh/openliquid/internal/Workspace;->i1(Landroid/view/View;[FLandroid/graphics/Matrix;)V

    .line 440
    .line 441
    .line 442
    :goto_a
    iget v2, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 443
    .line 444
    iget v4, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 445
    .line 446
    iget v5, v3, Lcom/anagh/openliquid/internal/i1;->s:I

    .line 447
    .line 448
    if-lez v5, :cond_12

    .line 449
    .line 450
    iget v6, v3, Lcom/anagh/openliquid/internal/i1;->t:I

    .line 451
    .line 452
    if-lez v6, :cond_12

    .line 453
    .line 454
    move v2, v5

    .line 455
    move v10, v6

    .line 456
    goto :goto_b

    .line 457
    :cond_12
    move v10, v4

    .line 458
    :goto_b
    iget-object v4, v1, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 459
    .line 460
    aget v5, v4, v16

    .line 461
    .line 462
    float-to-int v7, v5

    .line 463
    aget v4, v4, v19

    .line 464
    .line 465
    float-to-int v8, v4

    .line 466
    iget-object v11, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 467
    .line 468
    iget-object v12, v1, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 469
    .line 470
    move v9, v2

    .line 471
    invoke-static/range {v7 .. v12}, Lcom/anagh/openliquid/internal/Workspace;->O0(IIIILcom/anagh/openliquid/internal/CellLayout;[I)[I

    .line 472
    .line 473
    .line 474
    move-result-object v2

    .line 475
    move v5, v9

    .line 476
    move v4, v10

    .line 477
    iput-object v2, v1, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 478
    .line 479
    aget v6, v2, v16

    .line 480
    .line 481
    aget v2, v2, v19

    .line 482
    .line 483
    iget v7, v1, Lcom/anagh/openliquid/internal/Workspace;->P0:I

    .line 484
    .line 485
    if-ne v6, v7, :cond_14

    .line 486
    .line 487
    iget v7, v1, Lcom/anagh/openliquid/internal/Workspace;->Q0:I

    .line 488
    .line 489
    if-eq v2, v7, :cond_13

    .line 490
    .line 491
    goto :goto_c

    .line 492
    :cond_13
    const/4 v7, 0x0

    .line 493
    goto :goto_d

    .line 494
    :cond_14
    :goto_c
    iput v6, v1, Lcom/anagh/openliquid/internal/Workspace;->P0:I

    .line 495
    .line 496
    iput v2, v1, Lcom/anagh/openliquid/internal/Workspace;->Q0:I

    .line 497
    .line 498
    const/4 v7, 0x0

    .line 499
    invoke-virtual {v1, v7}, Lcom/anagh/openliquid/internal/Workspace;->setDragMode(I)V

    .line 500
    .line 501
    .line 502
    :goto_d
    iget-object v8, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 503
    .line 504
    iget-object v9, v1, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 505
    .line 506
    aget v10, v9, v7

    .line 507
    .line 508
    aget v7, v9, v19

    .line 509
    .line 510
    iget-object v9, v1, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 511
    .line 512
    invoke-virtual {v8, v10, v7, v9}, Lcom/anagh/openliquid/internal/CellLayout;->t(FF[I)F

    .line 513
    .line 514
    .line 515
    move-result v7

    .line 516
    iget-object v8, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 517
    .line 518
    iget-object v9, v1, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 519
    .line 520
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 521
    .line 522
    .line 523
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 524
    .line 525
    .line 526
    iget v10, v1, Lcom/anagh/openliquid/internal/Workspace;->D1:F

    .line 527
    .line 528
    cmpl-float v7, v7, v10

    .line 529
    .line 530
    if-lez v7, :cond_15

    .line 531
    .line 532
    goto :goto_f

    .line 533
    :cond_15
    iget-object v7, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 534
    .line 535
    iget-object v10, v1, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 536
    .line 537
    const/4 v11, 0x0

    .line 538
    aget v12, v10, v11

    .line 539
    .line 540
    aget v10, v10, v19

    .line 541
    .line 542
    iget-object v7, v7, Lcom/anagh/openliquid/internal/CellLayout;->M:Lcom/anagh/openliquid/internal/V2;

    .line 543
    .line 544
    invoke-virtual {v7, v12, v10}, Lcom/anagh/openliquid/internal/V2;->e(II)Landroid/view/View;

    .line 545
    .line 546
    .line 547
    move-result-object v7

    .line 548
    iget-object v10, v0, Lcom/anagh/openliquid/internal/p0;->g:Ljava/lang/Object;

    .line 549
    .line 550
    check-cast v10, Lcom/anagh/openliquid/internal/i1;

    .line 551
    .line 552
    invoke-virtual {v1, v7, v10, v11}, Lcom/anagh/openliquid/internal/Workspace;->z1(Landroid/view/View;Lcom/anagh/openliquid/internal/i1;Z)Z

    .line 553
    .line 554
    .line 555
    move-result v12

    .line 556
    iget v13, v1, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 557
    .line 558
    if-nez v13, :cond_18

    .line 559
    .line 560
    if-eqz v12, :cond_18

    .line 561
    .line 562
    iget-object v13, v1, Lcom/anagh/openliquid/internal/Workspace;->x1:Lcom/anagh/openliquid/internal/a;

    .line 563
    .line 564
    iget-boolean v14, v13, Lcom/anagh/openliquid/internal/a;->o:Z

    .line 565
    .line 566
    if-nez v14, :cond_18

    .line 567
    .line 568
    new-instance v10, Lcom/anagh/openliquid/internal/q3;

    .line 569
    .line 570
    aget v12, v9, v11

    .line 571
    .line 572
    aget v9, v9, v19

    .line 573
    .line 574
    invoke-direct {v10, v1, v8, v12, v9}, Lcom/anagh/openliquid/internal/q3;-><init>(Lcom/anagh/openliquid/internal/Workspace;Lcom/anagh/openliquid/internal/CellLayout;II)V

    .line 575
    .line 576
    .line 577
    iget-boolean v8, v0, Lcom/anagh/openliquid/internal/p0;->i:Z

    .line 578
    .line 579
    if-nez v8, :cond_16

    .line 580
    .line 581
    iput-object v10, v13, Lcom/anagh/openliquid/internal/a;->n:Lcom/anagh/openliquid/internal/I2;

    .line 582
    .line 583
    const-wide/16 v8, 0x0

    .line 584
    .line 585
    invoke-virtual {v13, v8, v9}, Lcom/anagh/openliquid/internal/a;->b(J)V

    .line 586
    .line 587
    .line 588
    goto :goto_e

    .line 589
    :cond_16
    invoke-virtual {v10, v13}, Lcom/anagh/openliquid/internal/q3;->j(Lcom/anagh/openliquid/internal/a;)V

    .line 590
    .line 591
    .line 592
    :goto_e
    iget-object v0, v0, Lcom/anagh/openliquid/internal/p0;->m:LI2/D;

    .line 593
    .line 594
    if-eqz v0, :cond_17

    .line 595
    .line 596
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 597
    .line 598
    .line 599
    move-result-object v8

    .line 600
    invoke-static {v8, v7}, Lg3/f;->L(Landroid/content/Context;Landroid/view/View;)Ljava/lang/String;

    .line 601
    .line 602
    .line 603
    move-result-object v7

    .line 604
    invoke-virtual {v0, v7}, LI2/D;->a(Ljava/lang/String;)V

    .line 605
    .line 606
    .line 607
    :cond_17
    :goto_f
    const/4 v7, 0x0

    .line 608
    const/4 v8, 0x1

    .line 609
    const/4 v9, 0x2

    .line 610
    goto/16 :goto_12

    .line 611
    .line 612
    :cond_18
    invoke-static {v7, v10}, Lcom/anagh/openliquid/internal/Workspace;->y1(Landroid/view/View;Ljava/lang/Object;)Z

    .line 613
    .line 614
    .line 615
    move-result v8

    .line 616
    if-eqz v8, :cond_1e

    .line 617
    .line 618
    iget v9, v1, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 619
    .line 620
    if-nez v9, :cond_1e

    .line 621
    .line 622
    move-object v8, v7

    .line 623
    check-cast v8, Lcom/anagh/openliquid/internal/FolderIcon;

    .line 624
    .line 625
    iput-object v8, v1, Lcom/anagh/openliquid/internal/Workspace;->A1:Lcom/anagh/openliquid/internal/FolderIcon;

    .line 626
    .line 627
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 628
    .line 629
    .line 630
    invoke-static {v10}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 631
    .line 632
    .line 633
    iget-object v9, v8, Lcom/anagh/openliquid/internal/FolderIcon;->R0:Lcom/anagh/openliquid/internal/Folder;

    .line 634
    .line 635
    iget-boolean v9, v9, Lcom/anagh/openliquid/internal/Folder;->b0:Z

    .line 636
    .line 637
    if-nez v9, :cond_1c

    .line 638
    .line 639
    invoke-virtual {v8, v10}, Lcom/anagh/openliquid/internal/FolderIcon;->s0(Lcom/anagh/openliquid/internal/i1;)Z

    .line 640
    .line 641
    .line 642
    move-result v9

    .line 643
    if-nez v9, :cond_19

    .line 644
    .line 645
    goto :goto_10

    .line 646
    :cond_19
    invoke-virtual {v8}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 647
    .line 648
    .line 649
    move-result-object v9

    .line 650
    check-cast v9, Lcom/anagh/openliquid/internal/L;

    .line 651
    .line 652
    invoke-virtual {v8}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 653
    .line 654
    .line 655
    move-result-object v11

    .line 656
    invoke-interface {v11}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    .line 657
    .line 658
    .line 659
    move-result-object v11

    .line 660
    check-cast v11, Lcom/anagh/openliquid/internal/CellLayout;

    .line 661
    .line 662
    iget-object v12, v8, Lcom/anagh/openliquid/internal/FolderIcon;->X0:Lcom/anagh/openliquid/internal/M0;

    .line 663
    .line 664
    iget v13, v9, Lcom/anagh/openliquid/internal/L;->a:I

    .line 665
    .line 666
    iget v9, v9, Lcom/anagh/openliquid/internal/L;->b:I

    .line 667
    .line 668
    iput v13, v12, Lcom/anagh/openliquid/internal/M0;->a:I

    .line 669
    .line 670
    iput v9, v12, Lcom/anagh/openliquid/internal/M0;->b:I

    .line 671
    .line 672
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 673
    .line 674
    .line 675
    iput-object v11, v12, Lcom/anagh/openliquid/internal/M0;->c:Lcom/anagh/openliquid/internal/CellLayout;

    .line 676
    .line 677
    iget-object v9, v8, Lcom/anagh/openliquid/internal/FolderIcon;->X0:Lcom/anagh/openliquid/internal/M0;

    .line 678
    .line 679
    invoke-virtual {v9}, Lcom/anagh/openliquid/internal/M0;->a()V

    .line 680
    .line 681
    .line 682
    iget-object v9, v8, Lcom/anagh/openliquid/internal/FolderIcon;->X0:Lcom/anagh/openliquid/internal/M0;

    .line 683
    .line 684
    invoke-virtual {v11, v9}, Lcom/anagh/openliquid/internal/CellLayout;->I(Lcom/anagh/openliquid/internal/M0;)V

    .line 685
    .line 686
    .line 687
    iget-object v9, v8, Lcom/anagh/openliquid/internal/FolderIcon;->m1:Lcom/anagh/openliquid/internal/J0;

    .line 688
    .line 689
    iget-object v11, v8, Lcom/anagh/openliquid/internal/FolderIcon;->i1:Lcom/anagh/openliquid/internal/a;

    .line 690
    .line 691
    iput-object v9, v11, Lcom/anagh/openliquid/internal/a;->n:Lcom/anagh/openliquid/internal/I2;

    .line 692
    .line 693
    instance-of v9, v10, Lcom/anagh/openliquid/internal/c;

    .line 694
    .line 695
    if-nez v9, :cond_1a

    .line 696
    .line 697
    instance-of v9, v10, Lcom/anagh/openliquid/internal/W2;

    .line 698
    .line 699
    if-eqz v9, :cond_1b

    .line 700
    .line 701
    :cond_1a
    const-wide/16 v12, 0x320

    .line 702
    .line 703
    invoke-virtual {v11, v12, v13}, Lcom/anagh/openliquid/internal/a;->b(J)V

    .line 704
    .line 705
    .line 706
    :cond_1b
    iput-object v10, v8, Lcom/anagh/openliquid/internal/FolderIcon;->j1:Lcom/anagh/openliquid/internal/i1;

    .line 707
    .line 708
    :cond_1c
    :goto_10
    const/4 v9, 0x2

    .line 709
    invoke-virtual {v1, v9}, Lcom/anagh/openliquid/internal/Workspace;->setDragMode(I)V

    .line 710
    .line 711
    .line 712
    iget-object v0, v0, Lcom/anagh/openliquid/internal/p0;->m:LI2/D;

    .line 713
    .line 714
    if-eqz v0, :cond_1d

    .line 715
    .line 716
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 717
    .line 718
    .line 719
    move-result-object v8

    .line 720
    invoke-static {v8, v7}, Lg3/f;->L(Landroid/content/Context;Landroid/view/View;)Ljava/lang/String;

    .line 721
    .line 722
    .line 723
    move-result-object v7

    .line 724
    invoke-virtual {v0, v7}, LI2/D;->a(Ljava/lang/String;)V

    .line 725
    .line 726
    .line 727
    :cond_1d
    const/4 v7, 0x0

    .line 728
    const/4 v8, 0x1

    .line 729
    goto :goto_12

    .line 730
    :cond_1e
    const/4 v9, 0x2

    .line 731
    iget v0, v1, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 732
    .line 733
    if-ne v0, v9, :cond_1f

    .line 734
    .line 735
    if-nez v8, :cond_1f

    .line 736
    .line 737
    const/4 v7, 0x0

    .line 738
    invoke-virtual {v1, v7}, Lcom/anagh/openliquid/internal/Workspace;->setDragMode(I)V

    .line 739
    .line 740
    .line 741
    goto :goto_11

    .line 742
    :cond_1f
    const/4 v7, 0x0

    .line 743
    :goto_11
    iget v0, v1, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 744
    .line 745
    const/4 v8, 0x1

    .line 746
    if-ne v0, v8, :cond_20

    .line 747
    .line 748
    if-nez v12, :cond_20

    .line 749
    .line 750
    invoke-virtual {v1, v7}, Lcom/anagh/openliquid/internal/Workspace;->setDragMode(I)V

    .line 751
    .line 752
    .line 753
    :cond_20
    :goto_12
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 754
    .line 755
    iget-object v10, v1, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 756
    .line 757
    aget v11, v10, v7

    .line 758
    .line 759
    float-to-int v7, v11

    .line 760
    aget v10, v10, v8

    .line 761
    .line 762
    float-to-int v8, v10

    .line 763
    iget v11, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 764
    .line 765
    iget v12, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 766
    .line 767
    iget-object v10, v1, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 768
    .line 769
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 770
    .line 771
    .line 772
    invoke-static {v15}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 773
    .line 774
    .line 775
    const/16 v27, 0x0

    .line 776
    .line 777
    const/16 v29, 0x0

    .line 778
    .line 779
    move/from16 v25, v11

    .line 780
    .line 781
    move/from16 v26, v12

    .line 782
    .line 783
    move-object/from16 v20, v0

    .line 784
    .line 785
    move/from16 v21, v7

    .line 786
    .line 787
    move/from16 v22, v8

    .line 788
    .line 789
    move-object/from16 v28, v10

    .line 790
    .line 791
    move/from16 v23, v11

    .line 792
    .line 793
    move/from16 v24, v12

    .line 794
    .line 795
    invoke-virtual/range {v20 .. v29}, Lcom/anagh/openliquid/internal/CellLayout;->r(IIIIIIZ[I[I)[I

    .line 796
    .line 797
    .line 798
    move-result-object v0

    .line 799
    move-object/from16 v8, v20

    .line 800
    .line 801
    const/16 v16, 0x0

    .line 802
    .line 803
    const/16 v17, 0x2

    .line 804
    .line 805
    aget v9, v0, v16

    .line 806
    .line 807
    const/16 v19, 0x1

    .line 808
    .line 809
    aget v10, v0, v19

    .line 810
    .line 811
    move-object v13, v15

    .line 812
    iget-object v15, v8, Lcom/anagh/openliquid/internal/CellLayout;->R:Ljava/util/ArrayList;

    .line 813
    .line 814
    const/4 v14, 0x0

    .line 815
    move/from16 v11, v23

    .line 816
    .line 817
    move/from16 v12, v24

    .line 818
    .line 819
    const/4 v7, 0x2

    .line 820
    invoke-virtual/range {v8 .. v15}, Lcom/anagh/openliquid/internal/CellLayout;->u(IIIILandroid/view/View;Landroid/graphics/Rect;Ljava/util/ArrayList;)V

    .line 821
    .line 822
    .line 823
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    .line 824
    .line 825
    .line 826
    move-result v20

    .line 827
    iget v0, v1, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 828
    .line 829
    if-eqz v0, :cond_21

    .line 830
    .line 831
    const/4 v8, 0x3

    .line 832
    if-ne v0, v8, :cond_23

    .line 833
    .line 834
    :cond_21
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Workspace;->y1:Lcom/anagh/openliquid/internal/a;

    .line 835
    .line 836
    iget-boolean v8, v0, Lcom/anagh/openliquid/internal/a;->o:Z

    .line 837
    .line 838
    if-nez v8, :cond_23

    .line 839
    .line 840
    iget v8, v1, Lcom/anagh/openliquid/internal/Workspace;->I1:I

    .line 841
    .line 842
    if-ne v8, v6, :cond_22

    .line 843
    .line 844
    iget v6, v1, Lcom/anagh/openliquid/internal/Workspace;->J1:I

    .line 845
    .line 846
    if-eq v6, v2, :cond_23

    .line 847
    .line 848
    :cond_22
    new-array v2, v7, [I

    .line 849
    .line 850
    iget-object v8, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 851
    .line 852
    iget-object v6, v1, Lcom/anagh/openliquid/internal/Workspace;->g1:[F

    .line 853
    .line 854
    aget v9, v6, v16

    .line 855
    .line 856
    float-to-int v9, v9

    .line 857
    const/16 v19, 0x1

    .line 858
    .line 859
    aget v6, v6, v19

    .line 860
    .line 861
    float-to-int v10, v6

    .line 862
    move-object v15, v13

    .line 863
    iget v13, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 864
    .line 865
    iget v14, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 866
    .line 867
    iget-object v6, v1, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 868
    .line 869
    const/16 v18, 0x0

    .line 870
    .line 871
    move-object/from16 v17, v2

    .line 872
    .line 873
    move v12, v4

    .line 874
    move v11, v5

    .line 875
    move-object/from16 v16, v6

    .line 876
    .line 877
    invoke-virtual/range {v8 .. v18}, Lcom/anagh/openliquid/internal/CellLayout;->B(IIIIIILandroid/view/View;[I[II)[I

    .line 878
    .line 879
    .line 880
    move-object v5, v0

    .line 881
    move v2, v11

    .line 882
    move-object v13, v15

    .line 883
    new-instance v0, Lcom/anagh/openliquid/internal/s3;

    .line 884
    .line 885
    move v10, v4

    .line 886
    iget v4, v3, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 887
    .line 888
    iget v3, v3, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 889
    .line 890
    move-object v8, v5

    .line 891
    move-object v6, v13

    .line 892
    move v5, v3

    .line 893
    move v3, v10

    .line 894
    invoke-direct/range {v0 .. v6}, Lcom/anagh/openliquid/internal/s3;-><init>(Lcom/anagh/openliquid/internal/Workspace;IIIILandroid/view/View;)V

    .line 895
    .line 896
    .line 897
    iput-object v0, v8, Lcom/anagh/openliquid/internal/a;->n:Lcom/anagh/openliquid/internal/I2;

    .line 898
    .line 899
    const-wide/16 v2, 0x15e

    .line 900
    .line 901
    invoke-virtual {v8, v2, v3}, Lcom/anagh/openliquid/internal/a;->b(J)V

    .line 902
    .line 903
    .line 904
    :cond_23
    iget v0, v1, Lcom/anagh/openliquid/internal/Workspace;->H1:I

    .line 905
    .line 906
    const/4 v8, 0x1

    .line 907
    if-eq v0, v8, :cond_24

    .line 908
    .line 909
    if-eq v0, v7, :cond_24

    .line 910
    .line 911
    if-eqz v20, :cond_26

    .line 912
    .line 913
    :cond_24
    iget-object v0, v1, Lcom/anagh/openliquid/internal/Workspace;->Y0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 914
    .line 915
    if-eqz v0, :cond_26

    .line 916
    .line 917
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->G()V

    .line 918
    .line 919
    .line 920
    return-void

    .line 921
    :cond_25
    new-instance v0, Ljava/lang/RuntimeException;

    .line 922
    .line 923
    const-string v2, "Improper spans found"

    .line 924
    .line 925
    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 926
    .line 927
    .line 928
    throw v0

    .line 929
    :cond_26
    return-void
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

.method public final z0(Lcom/anagh/openliquid/internal/i1;Lcom/anagh/openliquid/internal/CellLayout;Lcom/anagh/openliquid/internal/o0;Ljava/lang/Runnable;ILandroid/appwidget/AppWidgetHostView;)V
    .locals 24

    .line 1
    move-object/from16 v14, p0

    .line 2
    .line 3
    move-object/from16 v0, p1

    .line 4
    .line 5
    move/from16 v7, p5

    .line 6
    .line 7
    move-object/from16 v8, p6

    .line 8
    .line 9
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    invoke-static/range {p3 .. p3}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    invoke-static/range {p4 .. p4}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    invoke-static {v8}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    new-instance v9, Landroid/graphics/Rect;

    .line 25
    .line 26
    invoke-direct {v9}, Landroid/graphics/Rect;-><init>()V

    .line 27
    .line 28
    .line 29
    iget-object v10, v14, Lcom/anagh/openliquid/internal/Workspace;->b1:Lcom/anagh/openliquid/internal/Launcher;

    .line 30
    .line 31
    invoke-virtual {v10}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    move-object/from16 v11, p3

    .line 36
    .line 37
    invoke-virtual {v1, v11, v9}, Lcom/anagh/openliquid/internal/DragLayer;->getViewRectRelativeToSelf(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 38
    .line 39
    .line 40
    const/4 v12, 0x2

    .line 41
    new-array v13, v12, [I

    .line 42
    .line 43
    new-array v15, v12, [F

    .line 44
    .line 45
    const/16 v16, 0x0

    .line 46
    .line 47
    const/high16 v17, 0x3f800000    # 1.0f

    .line 48
    .line 49
    aput v17, v15, v16

    .line 50
    .line 51
    const/4 v1, 0x1

    .line 52
    aput v17, v15, v1

    .line 53
    .line 54
    iget-object v2, v14, Lcom/anagh/openliquid/internal/Workspace;->O0:[I

    .line 55
    .line 56
    invoke-static {v11}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    invoke-static {v0}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    iget v4, v0, Lcom/anagh/openliquid/internal/i1;->q:I

    .line 66
    .line 67
    iget v5, v0, Lcom/anagh/openliquid/internal/i1;->r:I

    .line 68
    .line 69
    move-object v3, v2

    .line 70
    aget v2, v3, v16

    .line 71
    .line 72
    aget v3, v3, v1

    .line 73
    .line 74
    invoke-static/range {p2 .. p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    new-instance v6, Landroid/graphics/Rect;

    .line 78
    .line 79
    invoke-direct {v6}, Landroid/graphics/Rect;-><init>()V

    .line 80
    .line 81
    .line 82
    move-object/from16 v1, p2

    .line 83
    .line 84
    const/4 v12, 0x1

    .line 85
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/CellLayout;->g(IIIILandroid/graphics/Rect;)V

    .line 86
    .line 87
    .line 88
    iget v2, v6, Landroid/graphics/Rect;->left:I

    .line 89
    .line 90
    aput v2, v13, v16

    .line 91
    .line 92
    iget v2, v6, Landroid/graphics/Rect;->top:I

    .line 93
    .line 94
    aput v2, v13, v12

    .line 95
    .line 96
    invoke-virtual {v14, v1}, Lcom/anagh/openliquid/internal/Workspace;->setFinalTransitionTransform(Lcom/anagh/openliquid/internal/CellLayout;)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v10}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 100
    .line 101
    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v2, v1, v13, v12}, Lcom/anagh/openliquid/internal/DragLayer;->getDescendantCoordRelativeToSelf(Landroid/view/View;[IZ)F

    .line 104
    .line 105
    .line 106
    move-result v2

    .line 107
    invoke-static {v1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 108
    .line 109
    .line 110
    aget v3, v13, v16

    .line 111
    .line 112
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredWidth()I

    .line 113
    .line 114
    .line 115
    move-result v4

    .line 116
    int-to-float v4, v4

    .line 117
    invoke-virtual {v6}, Landroid/graphics/Rect;->width()I

    .line 118
    .line 119
    .line 120
    move-result v5

    .line 121
    int-to-float v5, v5

    .line 122
    mul-float v5, v5, v2

    .line 123
    .line 124
    sub-float/2addr v4, v5

    .line 125
    const/high16 v5, 0x40000000    # 2.0f

    .line 126
    .line 127
    div-float/2addr v4, v5

    .line 128
    move-object/from16 v19, v6

    .line 129
    .line 130
    const/high16 v20, 0x40000000    # 2.0f

    .line 131
    .line 132
    float-to-double v5, v4

    .line 133
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/CellLayout;->getUnusedHorizontalSpace()I

    .line 134
    .line 135
    .line 136
    move-result v1

    .line 137
    int-to-float v1, v1

    .line 138
    div-float v1, v1, v20

    .line 139
    .line 140
    move-object v4, v13

    .line 141
    const/16 v21, 0x1

    .line 142
    .line 143
    float-to-double v12, v1

    .line 144
    invoke-static {v12, v13}, Ljava/lang/Math;->ceil(D)D

    .line 145
    .line 146
    .line 147
    move-result-wide v12

    .line 148
    sub-double/2addr v5, v12

    .line 149
    double-to-int v1, v5

    .line 150
    sub-int/2addr v3, v1

    .line 151
    aput v3, v4, v16

    .line 152
    .line 153
    aget v1, v4, v21

    .line 154
    .line 155
    invoke-virtual {v11}, Landroid/view/View;->getMeasuredHeight()I

    .line 156
    .line 157
    .line 158
    move-result v3

    .line 159
    int-to-float v3, v3

    .line 160
    invoke-virtual/range {v19 .. v19}, Landroid/graphics/Rect;->height()I

    .line 161
    .line 162
    .line 163
    move-result v5

    .line 164
    int-to-float v5, v5

    .line 165
    mul-float v2, v2, v5

    .line 166
    .line 167
    sub-float/2addr v3, v2

    .line 168
    div-float v3, v3, v20

    .line 169
    .line 170
    float-to-int v2, v3

    .line 171
    sub-int/2addr v1, v2

    .line 172
    aput v1, v4, v21

    .line 173
    .line 174
    invoke-virtual {v10}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 175
    .line 176
    .line 177
    move-result-object v1

    .line 178
    const v2, 0x7f0b0008

    .line 179
    .line 180
    .line 181
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getInteger(I)I

    .line 182
    .line 183
    .line 184
    move-result v1

    .line 185
    add-int/lit16 v13, v1, -0xc8

    .line 186
    .line 187
    iget v0, v0, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 188
    .line 189
    const/4 v1, 0x4

    .line 190
    if-eq v0, v1, :cond_1

    .line 191
    .line 192
    const/4 v2, 0x5

    .line 193
    if-ne v0, v2, :cond_0

    .line 194
    .line 195
    goto :goto_0

    .line 196
    :cond_0
    const/4 v0, 0x0

    .line 197
    goto :goto_1

    .line 198
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 199
    :goto_1
    if-eqz v8, :cond_2

    .line 200
    .line 201
    goto :goto_2

    .line 202
    :cond_2
    if-eqz v0, :cond_3

    .line 203
    .line 204
    aput v17, v15, v21

    .line 205
    .line 206
    aput v17, v15, v16

    .line 207
    .line 208
    :cond_3
    :goto_2
    invoke-virtual {v10}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 209
    .line 210
    .line 211
    move-result-object v0

    .line 212
    if-ne v7, v1, :cond_4

    .line 213
    .line 214
    invoke-virtual {v10}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 215
    .line 216
    .line 217
    move-result-object v15

    .line 218
    const/16 v18, 0x0

    .line 219
    .line 220
    const v19, 0x3dcccccd    # 0.1f

    .line 221
    .line 222
    .line 223
    const v20, 0x3dcccccd    # 0.1f

    .line 224
    .line 225
    .line 226
    const/16 v21, 0x0

    .line 227
    .line 228
    move-object/from16 v22, p4

    .line 229
    .line 230
    move-object/from16 v17, v4

    .line 231
    .line 232
    move-object/from16 v16, v11

    .line 233
    .line 234
    move/from16 v23, v13

    .line 235
    .line 236
    invoke-virtual/range {v15 .. v23}, Lcom/anagh/openliquid/internal/DragLayer;->animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;[IFFFILjava/lang/Runnable;I)V

    .line 237
    .line 238
    .line 239
    return-void

    .line 240
    :cond_4
    move-object/from16 v17, v4

    .line 241
    .line 242
    const/4 v12, 0x1

    .line 243
    if-ne v7, v12, :cond_5

    .line 244
    .line 245
    const/4 v12, 0x2

    .line 246
    :goto_3
    const/16 v21, 0x1

    .line 247
    .line 248
    goto :goto_4

    .line 249
    :cond_5
    const/4 v12, 0x0

    .line 250
    goto :goto_3

    .line 251
    :goto_4
    new-instance v11, Lcom/anagh/openliquid/internal/y1;

    .line 252
    .line 253
    const/16 v1, 0x14

    .line 254
    .line 255
    const/4 v2, 0x0

    .line 256
    move-object/from16 v3, p4

    .line 257
    .line 258
    invoke-direct {v11, v8, v3, v1, v2}, Lcom/anagh/openliquid/internal/y1;-><init>(Ljava/lang/Object;Ljava/lang/Object;IZ)V

    .line 259
    .line 260
    .line 261
    iget v2, v9, Landroid/graphics/Rect;->left:I

    .line 262
    .line 263
    iget v3, v9, Landroid/graphics/Rect;->top:I

    .line 264
    .line 265
    aget v4, v17, v16

    .line 266
    .line 267
    aget v5, v17, v21

    .line 268
    .line 269
    aget v9, v15, v16

    .line 270
    .line 271
    aget v10, v15, v21

    .line 272
    .line 273
    const/high16 v7, 0x3f800000    # 1.0f

    .line 274
    .line 275
    const/high16 v8, 0x3f800000    # 1.0f

    .line 276
    .line 277
    const/high16 v6, 0x3f800000    # 1.0f

    .line 278
    .line 279
    move-object/from16 v1, p3

    .line 280
    .line 281
    invoke-virtual/range {v0 .. v14}, Lcom/anagh/openliquid/internal/DragLayer;->animateViewIntoPosition(Lcom/anagh/openliquid/internal/o0;IIIIFFFFFLjava/lang/Runnable;IILandroid/view/View;)V

    .line 282
    .line 283
    .line 284
    return-void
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
.end method

.method public final z1(Landroid/view/View;Lcom/anagh/openliquid/internal/i1;Z)Z
    .locals 4

    .line 1
    invoke-static {p2}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    invoke-static {p1}, Ljava/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    .line 5
    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    if-eqz p1, :cond_0

    .line 9
    .line 10
    invoke-virtual {p1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Lcom/anagh/openliquid/internal/L;

    .line 15
    .line 16
    iget-boolean v2, v1, Lcom/anagh/openliquid/internal/L;->e:Z

    .line 17
    .line 18
    if-eqz v2, :cond_0

    .line 19
    .line 20
    iget v2, v1, Lcom/anagh/openliquid/internal/L;->c:I

    .line 21
    .line 22
    iget v3, v1, Lcom/anagh/openliquid/internal/L;->a:I

    .line 23
    .line 24
    if-ne v2, v3, :cond_5

    .line 25
    .line 26
    iget v2, v1, Lcom/anagh/openliquid/internal/L;->d:I

    .line 27
    .line 28
    iget v1, v1, Lcom/anagh/openliquid/internal/L;->b:I

    .line 29
    .line 30
    if-eq v2, v1, :cond_0

    .line 31
    .line 32
    goto :goto_3

    .line 33
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Workspace;->M0:Lcom/anagh/openliquid/internal/J;

    .line 34
    .line 35
    const/4 v2, 0x1

    .line 36
    if-eqz v1, :cond_1

    .line 37
    .line 38
    iget-object v1, v1, Lcom/anagh/openliquid/internal/J;->a:Landroid/view/View;

    .line 39
    .line 40
    if-ne p1, v1, :cond_1

    .line 41
    .line 42
    const/4 v1, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const/4 v1, 0x0

    .line 45
    :goto_0
    if-eqz p1, :cond_5

    .line 46
    .line 47
    if-nez v1, :cond_5

    .line 48
    .line 49
    if-eqz p3, :cond_2

    .line 50
    .line 51
    iget-boolean p3, p0, Lcom/anagh/openliquid/internal/Workspace;->B1:Z

    .line 52
    .line 53
    if-nez p3, :cond_2

    .line 54
    .line 55
    goto :goto_3

    .line 56
    :cond_2
    invoke-virtual {p1}, Landroid/view/View;->getTag()Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    instance-of p1, p1, Lcom/anagh/openliquid/internal/W2;

    .line 61
    .line 62
    iget p2, p2, Lcom/anagh/openliquid/internal/i1;->l:I

    .line 63
    .line 64
    if-eqz p2, :cond_4

    .line 65
    .line 66
    if-ne p2, v2, :cond_3

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_3
    const/4 p2, 0x0

    .line 70
    goto :goto_2

    .line 71
    :cond_4
    :goto_1
    const/4 p2, 0x1

    .line 72
    :goto_2
    if-eqz p1, :cond_5

    .line 73
    .line 74
    if-eqz p2, :cond_5

    .line 75
    .line 76
    return v2

    .line 77
    :cond_5
    :goto_3
    return v0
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
