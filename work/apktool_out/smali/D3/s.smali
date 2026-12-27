.class public final LD3/s;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# static fields
.field public static final o0:Landroid/view/animation/PathInterpolator;

.field public static final p0:Landroid/view/animation/PathInterpolator;

.field public static final q0:[I

.field public static r0:I

.field public static s0:I

.field public static volatile t0:Ljava/util/List;

.field public static final u0:Ljava/lang/Object;

.field public static volatile v0:Z


# instance fields
.field public final A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

.field public final B:Landroid/widget/Spinner;

.field public C:I

.field public final D:Ljava/util/ArrayList;

.field public E:[I

.field public F:Landroid/animation/ValueAnimator;

.field public G:Z

.field public H:Lw3/F;

.field public I:F

.field public J:F

.field public K:F

.field public L:F

.field public M:F

.field public N:I

.field public O:I

.field public P:I

.field public Q:I

.field public R:F

.field public S:F

.field public T:F

.field public U:Z

.field public final V:I

.field public final W:Ljava/util/ArrayList;

.field public a0:Landroid/widget/ArrayAdapter;

.field public b0:I

.field public c0:Z

.field public d0:Ljava/util/List;

.field public e0:Ljava/lang/String;

.field public f0:Ljava/lang/String;

.field public g0:Ln3/c;

.field public h0:I

.field public i0:Z

.field public j0:Z

.field public final k:[I

.field public k0:Z

.field public final l:[I

.field public l0:I

.field public m:Lcom/anagh/openliquid/internal/Launcher;

.field public m0:Z

.field public n:Landroid/view/View;

.field public n0:Landroid/view/View;

.field public o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

.field public p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

.field public q:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

.field public r:Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

.field public s:Z

.field public t:I

.field public u:Landroid/view/ViewGroup;

.field public final v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

.field public final w:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

.field public final x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

.field public final y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

.field public final z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 2
    .line 3
    const v1, 0x3eb851ec    # 0.36f

    .line 4
    .line 5
    .line 6
    const v2, 0x3e6147ae    # 0.22f

    .line 7
    .line 8
    .line 9
    const/high16 v3, 0x3f800000    # 1.0f

    .line 10
    .line 11
    invoke-direct {v0, v2, v3, v1, v3}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 12
    .line 13
    .line 14
    sput-object v0, LD3/s;->o0:Landroid/view/animation/PathInterpolator;

    .line 15
    .line 16
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 17
    .line 18
    const/4 v1, 0x0

    .line 19
    const v2, 0x3e4ccccd    # 0.2f

    .line 20
    .line 21
    .line 22
    const v4, 0x3ea3d70a    # 0.32f

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v4, v1, v2, v3}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 26
    .line 27
    .line 28
    sput-object v0, LD3/s;->p0:Landroid/view/animation/PathInterpolator;

    .line 29
    .line 30
    const/4 v0, 0x2

    .line 31
    new-array v0, v0, [I

    .line 32
    .line 33
    sput-object v0, LD3/s;->q0:[I

    .line 34
    .line 35
    const/4 v0, 0x0

    .line 36
    sput v0, LD3/s;->r0:I

    .line 37
    .line 38
    sput v0, LD3/s;->s0:I

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    sput-object v1, LD3/s;->t0:Ljava/util/List;

    .line 42
    .line 43
    new-instance v1, Ljava/lang/Object;

    .line 44
    .line 45
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 46
    .line 47
    .line 48
    sput-object v1, LD3/s;->u0:Ljava/lang/Object;

    .line 49
    .line 50
    sput-boolean v0, LD3/s;->v0:Z

    .line 51
    .line 52
    return-void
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

.method public constructor <init>(Lcom/anagh/openliquid/internal/Launcher;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p1, v0, v1}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 4
    .line 5
    .line 6
    const/4 v2, 0x2

    .line 7
    new-array v3, v2, [I

    .line 8
    .line 9
    iput-object v3, p0, LD3/s;->k:[I

    .line 10
    .line 11
    new-array v2, v2, [I

    .line 12
    .line 13
    iput-object v2, p0, LD3/s;->l:[I

    .line 14
    .line 15
    iput-boolean v1, p0, LD3/s;->s:Z

    .line 16
    .line 17
    iput v1, p0, LD3/s;->t:I

    .line 18
    .line 19
    iput v1, p0, LD3/s;->C:I

    .line 20
    .line 21
    new-instance v2, Ljava/util/ArrayList;

    .line 22
    .line 23
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v2, p0, LD3/s;->D:Ljava/util/ArrayList;

    .line 27
    .line 28
    iput-boolean v1, p0, LD3/s;->G:Z

    .line 29
    .line 30
    const/4 v2, 0x0

    .line 31
    iput v2, p0, LD3/s;->I:F

    .line 32
    .line 33
    iput v2, p0, LD3/s;->J:F

    .line 34
    .line 35
    iput v2, p0, LD3/s;->K:F

    .line 36
    .line 37
    iput v2, p0, LD3/s;->L:F

    .line 38
    .line 39
    iput v2, p0, LD3/s;->M:F

    .line 40
    .line 41
    iput v1, p0, LD3/s;->N:I

    .line 42
    .line 43
    iput v1, p0, LD3/s;->O:I

    .line 44
    .line 45
    iput v1, p0, LD3/s;->P:I

    .line 46
    .line 47
    iput v1, p0, LD3/s;->Q:I

    .line 48
    .line 49
    const/high16 v2, 0x3f800000    # 1.0f

    .line 50
    .line 51
    iput v2, p0, LD3/s;->R:F

    .line 52
    .line 53
    new-instance v2, Ljava/util/ArrayList;

    .line 54
    .line 55
    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 56
    .line 57
    .line 58
    iput-object v2, p0, LD3/s;->W:Ljava/util/ArrayList;

    .line 59
    .line 60
    iput v1, p0, LD3/s;->b0:I

    .line 61
    .line 62
    iput-boolean v1, p0, LD3/s;->c0:Z

    .line 63
    .line 64
    iput-object v0, p0, LD3/s;->d0:Ljava/util/List;

    .line 65
    .line 66
    iput-object v0, p0, LD3/s;->e0:Ljava/lang/String;

    .line 67
    .line 68
    iput-object v0, p0, LD3/s;->f0:Ljava/lang/String;

    .line 69
    .line 70
    iput v1, p0, LD3/s;->h0:I

    .line 71
    .line 72
    iput-boolean v1, p0, LD3/s;->i0:Z

    .line 73
    .line 74
    iput-boolean v1, p0, LD3/s;->j0:Z

    .line 75
    .line 76
    iput-boolean v1, p0, LD3/s;->k0:Z

    .line 77
    .line 78
    const/4 v2, -0x1

    .line 79
    iput v2, p0, LD3/s;->l0:I

    .line 80
    .line 81
    iput-boolean v1, p0, LD3/s;->m0:Z

    .line 82
    .line 83
    iput-object v0, p0, LD3/s;->n0:Landroid/view/View;

    .line 84
    .line 85
    iput-object p1, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 86
    .line 87
    new-instance v0, Lw3/F;

    .line 88
    .line 89
    iget-object v2, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 90
    .line 91
    invoke-direct {v0, v2, p0}, Lw3/F;-><init>(Lcom/anagh/openliquid/internal/Launcher;LD3/s;)V

    .line 92
    .line 93
    .line 94
    iput-object v0, p0, LD3/s;->H:Lw3/F;

    .line 95
    .line 96
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    invoke-virtual {v0}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    iput v0, p0, LD3/s;->V:I

    .line 105
    .line 106
    const/4 v0, 0x1

    .line 107
    invoke-virtual {p0, v0}, Landroid/view/View;->setClickable(Z)V

    .line 108
    .line 109
    .line 110
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusable(Z)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {p0, v0}, Landroid/view/View;->setFocusableInTouchMode(Z)V

    .line 114
    .line 115
    .line 116
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 117
    .line 118
    .line 119
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 120
    .line 121
    .line 122
    new-instance v2, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 123
    .line 124
    invoke-direct {v2, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;-><init>(Landroid/content/Context;)V

    .line 125
    .line 126
    .line 127
    iput-object v2, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 128
    .line 129
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setOverlayCloneMode(Z)V

    .line 130
    .line 131
    .line 132
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 133
    .line 134
    const/16 v3, 0x11

    .line 135
    .line 136
    invoke-direct {v2, v1, v1, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 137
    .line 138
    .line 139
    iget-object v4, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 140
    .line 141
    invoke-virtual {v4, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 142
    .line 143
    .line 144
    iget-object v2, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 145
    .line 146
    const/4 v4, 0x4

    .line 147
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 148
    .line 149
    .line 150
    iget-object v2, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 151
    .line 152
    invoke-virtual {v2, v1}, Landroid/view/View;->setClickable(Z)V

    .line 153
    .line 154
    .line 155
    iget-object v2, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 156
    .line 157
    invoke-virtual {v2, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 158
    .line 159
    .line 160
    iget-object v2, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 161
    .line 162
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 163
    .line 164
    .line 165
    new-instance v2, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 166
    .line 167
    invoke-direct {v2, p1}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;-><init>(Landroid/content/Context;)V

    .line 168
    .line 169
    .line 170
    iput-object v2, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 171
    .line 172
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->setOverlayCloneMode(Z)V

    .line 173
    .line 174
    .line 175
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 176
    .line 177
    invoke-direct {v2, v1, v1, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(III)V

    .line 178
    .line 179
    .line 180
    iget-object v3, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 181
    .line 182
    invoke-virtual {v3, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 183
    .line 184
    .line 185
    iget-object v2, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 186
    .line 187
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 188
    .line 189
    .line 190
    iget-object v2, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 191
    .line 192
    invoke-virtual {v2, v1}, Landroid/view/View;->setClickable(Z)V

    .line 193
    .line 194
    .line 195
    iget-object v2, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 196
    .line 197
    invoke-virtual {v2, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 198
    .line 199
    .line 200
    iget-object v2, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 201
    .line 202
    invoke-virtual {p0, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 203
    .line 204
    .line 205
    invoke-static {p1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    .line 206
    .line 207
    .line 208
    move-result-object p1

    .line 209
    const v2, 0x7f0d0022

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1, v2, p0, v0}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 213
    .line 214
    .line 215
    const p1, 0x7f0a016f

    .line 216
    .line 217
    .line 218
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 219
    .line 220
    .line 221
    move-result-object p1

    .line 222
    check-cast p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 223
    .line 224
    iput-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 225
    .line 226
    const p1, 0x7f0a0170

    .line 227
    .line 228
    .line 229
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 230
    .line 231
    .line 232
    move-result-object p1

    .line 233
    check-cast p1, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 234
    .line 235
    iput-object p1, p0, LD3/s;->w:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 236
    .line 237
    const p1, 0x7f0a0334

    .line 238
    .line 239
    .line 240
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 241
    .line 242
    .line 243
    move-result-object p1

    .line 244
    check-cast p1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 245
    .line 246
    iput-object p1, p0, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 247
    .line 248
    const p1, 0x7f0a0333

    .line 249
    .line 250
    .line 251
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 252
    .line 253
    .line 254
    move-result-object p1

    .line 255
    check-cast p1, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 256
    .line 257
    iput-object p1, p0, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 258
    .line 259
    const p1, 0x7f0a03ca

    .line 260
    .line 261
    .line 262
    invoke-virtual {p0, p1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 263
    .line 264
    .line 265
    move-result-object p1

    .line 266
    check-cast p1, Landroid/widget/Spinner;

    .line 267
    .line 268
    iput-object p1, p0, LD3/s;->B:Landroid/widget/Spinner;

    .line 269
    .line 270
    iget-object p1, p0, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 271
    .line 272
    if-eqz p1, :cond_0

    .line 273
    .line 274
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setOverlayCloneMode(Z)V

    .line 275
    .line 276
    .line 277
    iget-object p1, p0, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 278
    .line 279
    invoke-virtual {p1, v1}, Landroid/view/View;->setClickable(Z)V

    .line 280
    .line 281
    .line 282
    iget-object p1, p0, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 283
    .line 284
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 285
    .line 286
    .line 287
    :cond_0
    iget-object p1, p0, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 288
    .line 289
    if-eqz p1, :cond_1

    .line 290
    .line 291
    invoke-virtual {p1, v0}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->setOverlayCloneMode(Z)V

    .line 292
    .line 293
    .line 294
    iget-object p1, p0, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 295
    .line 296
    invoke-virtual {p1, v1}, Landroid/view/View;->setClickable(Z)V

    .line 297
    .line 298
    .line 299
    iget-object p1, p0, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 300
    .line 301
    invoke-virtual {p1, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 302
    .line 303
    .line 304
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 305
    .line 306
    .line 307
    move-result-object p1

    .line 308
    const v2, 0x7f030004

    .line 309
    .line 310
    .line 311
    invoke-virtual {p1, v2}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 312
    .line 313
    .line 314
    move-result-object p1

    .line 315
    iput-object p1, p0, LD3/s;->E:[I

    .line 316
    .line 317
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 318
    .line 319
    if-eqz p1, :cond_2

    .line 320
    .line 321
    invoke-virtual {p1, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setSnowflakesEnabled(Z)V

    .line 322
    .line 323
    .line 324
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 325
    .line 326
    invoke-virtual {p1, v0}, Landroid/view/View;->setClickable(Z)V

    .line 327
    .line 328
    .line 329
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 330
    .line 331
    new-instance v1, LD3/h;

    .line 332
    .line 333
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 334
    .line 335
    .line 336
    invoke-virtual {p1, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 337
    .line 338
    .line 339
    :cond_2
    sget-object p1, LD3/s;->t0:Ljava/util/List;

    .line 340
    .line 341
    if-nez p1, :cond_6

    .line 342
    .line 343
    sget-boolean p1, LD3/s;->v0:Z

    .line 344
    .line 345
    if-eqz p1, :cond_3

    .line 346
    .line 347
    goto :goto_2

    .line 348
    :cond_3
    sget-object p1, LD3/s;->u0:Ljava/lang/Object;

    .line 349
    .line 350
    monitor-enter p1

    .line 351
    :try_start_0
    sget-object v1, LD3/s;->t0:Ljava/util/List;

    .line 352
    .line 353
    if-nez v1, :cond_5

    .line 354
    .line 355
    sget-boolean v1, LD3/s;->v0:Z

    .line 356
    .line 357
    if-eqz v1, :cond_4

    .line 358
    .line 359
    goto :goto_0

    .line 360
    :cond_4
    sput-boolean v0, LD3/s;->v0:Z

    .line 361
    .line 362
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 363
    new-instance p1, Ljava/lang/Thread;

    .line 364
    .line 365
    new-instance v0, LD3/j;

    .line 366
    .line 367
    const/4 v1, 0x0

    .line 368
    invoke-direct {v0, v1}, LD3/j;-><init>(I)V

    .line 369
    .line 370
    .line 371
    const-string v1, "TiOS-WorldTzPrewarm"

    .line 372
    .line 373
    invoke-direct {p1, v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 374
    .line 375
    .line 376
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 377
    .line 378
    .line 379
    return-void

    .line 380
    :catchall_0
    move-exception v0

    .line 381
    goto :goto_1

    .line 382
    :cond_5
    :goto_0
    :try_start_1
    monitor-exit p1

    .line 383
    return-void

    .line 384
    :goto_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 385
    throw v0

    .line 386
    :cond_6
    :goto_2
    return-void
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

.method public static d()Ljava/util/ArrayList;
    .locals 15

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {}, Ljava/util/TimeZone;->getAvailableIDs()[Ljava/lang/String;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 7
    .line 8
    .line 9
    move-result-wide v2

    .line 10
    new-instance v4, Ljava/util/ArrayList;

    .line 11
    .line 12
    array-length v5, v1

    .line 13
    invoke-direct {v4, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    .line 15
    .line 16
    array-length v5, v1

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v7, 0x0

    .line 19
    :goto_0
    if-ge v7, v5, :cond_5

    .line 20
    .line 21
    aget-object v8, v1, v7

    .line 22
    .line 23
    const-string v9, "/"

    .line 24
    .line 25
    invoke-virtual {v8, v9}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 26
    .line 27
    .line 28
    move-result v9

    .line 29
    if-eqz v9, :cond_4

    .line 30
    .line 31
    const-string v9, "Etc/"

    .line 32
    .line 33
    invoke-virtual {v8, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 34
    .line 35
    .line 36
    move-result v9

    .line 37
    if-nez v9, :cond_4

    .line 38
    .line 39
    const-string v9, "SystemV/"

    .line 40
    .line 41
    invoke-virtual {v8, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 42
    .line 43
    .line 44
    move-result v9

    .line 45
    if-eqz v9, :cond_0

    .line 46
    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :cond_0
    invoke-static {v8}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 50
    .line 51
    .line 52
    move-result-object v9

    .line 53
    invoke-virtual {v9, v2, v3}, Ljava/util/TimeZone;->getOffset(J)I

    .line 54
    .line 55
    .line 56
    move-result v9

    .line 57
    const v10, 0x36ee80

    .line 58
    .line 59
    .line 60
    div-int v10, v9, v10

    .line 61
    .line 62
    const v11, 0xea60

    .line 63
    .line 64
    .line 65
    div-int v11, v9, v11

    .line 66
    .line 67
    rem-int/lit8 v11, v11, 0x3c

    .line 68
    .line 69
    invoke-static {v11}, Ljava/lang/Math;->abs(I)I

    .line 70
    .line 71
    .line 72
    move-result v11

    .line 73
    if-nez v9, :cond_1

    .line 74
    .line 75
    const-string v10, "GMT+00:00"

    .line 76
    .line 77
    goto :goto_2

    .line 78
    :cond_1
    if-ltz v9, :cond_2

    .line 79
    .line 80
    const/16 v12, 0x2b

    .line 81
    .line 82
    goto :goto_1

    .line 83
    :cond_2
    const/16 v12, 0x2d

    .line 84
    .line 85
    :goto_1
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 86
    .line 87
    invoke-static {v12}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 88
    .line 89
    .line 90
    move-result-object v12

    .line 91
    invoke-static {v10}, Ljava/lang/Math;->abs(I)I

    .line 92
    .line 93
    .line 94
    move-result v10

    .line 95
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 96
    .line 97
    .line 98
    move-result-object v10

    .line 99
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 100
    .line 101
    .line 102
    move-result-object v11

    .line 103
    const/4 v14, 0x3

    .line 104
    new-array v14, v14, [Ljava/lang/Object;

    .line 105
    .line 106
    aput-object v12, v14, v6

    .line 107
    .line 108
    aput-object v10, v14, v0

    .line 109
    .line 110
    const/4 v10, 0x2

    .line 111
    aput-object v11, v14, v10

    .line 112
    .line 113
    const-string v10, "GMT%c%02d:%02d"

    .line 114
    .line 115
    invoke-static {v13, v10, v14}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v10

    .line 119
    :goto_2
    const/16 v11, 0x2f

    .line 120
    .line 121
    invoke-virtual {v8, v11}, Ljava/lang/String;->lastIndexOf(I)I

    .line 122
    .line 123
    .line 124
    move-result v11

    .line 125
    add-int/2addr v11, v0

    .line 126
    invoke-virtual {v8, v11}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v11

    .line 130
    const/16 v12, 0x5f

    .line 131
    .line 132
    const/16 v13, 0x20

    .line 133
    .line 134
    invoke-virtual {v11, v12, v13}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 135
    .line 136
    .line 137
    move-result-object v11

    .line 138
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 139
    .line 140
    .line 141
    move-result v12

    .line 142
    const/16 v13, 0xb

    .line 143
    .line 144
    if-lt v12, v13, :cond_3

    .line 145
    .line 146
    invoke-virtual {v11, v6, v13}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 147
    .line 148
    .line 149
    move-result-object v12

    .line 150
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 151
    .line 152
    invoke-virtual {v12, v13}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v12

    .line 156
    goto :goto_3

    .line 157
    :cond_3
    sget-object v12, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 158
    .line 159
    invoke-virtual {v11, v12}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v12

    .line 163
    :goto_3
    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 164
    .line 165
    new-instance v13, Ljava/lang/StringBuilder;

    .line 166
    .line 167
    const-string v14, "("

    .line 168
    .line 169
    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 170
    .line 171
    .line 172
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 173
    .line 174
    .line 175
    const-string v10, ") "

    .line 176
    .line 177
    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 178
    .line 179
    .line 180
    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    .line 182
    .line 183
    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 184
    .line 185
    .line 186
    move-result-object v10

    .line 187
    new-instance v11, LD3/q;

    .line 188
    .line 189
    invoke-direct {v11, v12, v10, v8, v9}, LD3/q;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {v4, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 193
    .line 194
    .line 195
    :cond_4
    :goto_4
    add-int/2addr v7, v0

    .line 196
    goto/16 :goto_0

    .line 197
    .line 198
    :cond_5
    new-instance v0, LD3/f;

    .line 199
    .line 200
    invoke-direct {v0, v6}, LD3/f;-><init>(I)V

    .line 201
    .line 202
    .line 203
    invoke-static {v4, v0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 204
    .line 205
    .line 206
    return-object v4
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

.method private getActiveFrontFlipWidget()Landroid/view/View;
    .locals 1

    .line 1
    iget-boolean v0, p0, LD3/s;->s:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 9
    .line 10
    return-object v0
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

.method private getActivePreviewWidget()Landroid/view/View;
    .locals 1

    .line 1
    iget-boolean v0, p0, LD3/s;->s:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 9
    .line 10
    return-object v0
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

.method private getActiveSourceGlassWidget()Lcom/anagh/openliquid/internal/core/LiquidGlassView;
    .locals 1

    .line 1
    iget-boolean v0, p0, LD3/s;->s:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LD3/s;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 6
    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, LD3/s;->o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 9
    .line 10
    return-object v0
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

.method private getActiveSourceWidget()Landroid/view/View;
    .locals 2

    .line 1
    iget-boolean v0, p0, LD3/s;->s:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, LD3/s;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget-object v0, p0, LD3/s;->o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 9
    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    if-lez v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-lez v1, :cond_1

    .line 23
    .line 24
    return-object v0

    .line 25
    :cond_1
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 26
    .line 27
    return-object v0
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public static getCachedOrBuildWorldTimezones()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LD3/q;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, LD3/s;->t0:Ljava/util/List;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, LD3/s;->d()Ljava/util/ArrayList;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    sget-object v1, LD3/s;->u0:Ljava/lang/Object;

    .line 15
    .line 16
    monitor-enter v1

    .line 17
    :try_start_0
    sget-object v2, LD3/s;->t0:Ljava/util/List;

    .line 18
    .line 19
    if-nez v2, :cond_1

    .line 20
    .line 21
    sput-object v0, LD3/s;->t0:Ljava/util/List;

    .line 22
    .line 23
    goto :goto_0

    .line 24
    :catchall_0
    move-exception v0

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    sget-object v0, LD3/s;->t0:Ljava/util/List;

    .line 27
    .line 28
    monitor-exit v1

    .line 29
    return-object v0

    .line 30
    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    throw v0
    .line 32
    .line 33
.end method

.method public static h(Landroid/view/View;)Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;
    .locals 2

    .line 1
    instance-of v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    check-cast p0, Landroid/view/ViewGroup;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-ge v0, v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, LD3/s;->h(Landroid/view/View;)Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    return-object v1

    .line 32
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p0, 0x0

    .line 36
    return-object p0
    .line 37
    .line 38
    .line 39
.end method

.method public static i(Landroid/view/View;)Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;
    .locals 2

    .line 1
    instance-of v0, p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    .line 9
    .line 10
    if-eqz v0, :cond_2

    .line 11
    .line 12
    check-cast p0, Landroid/view/ViewGroup;

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-ge v0, v1, :cond_2

    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-static {v1}, LD3/s;->i(Landroid/view/View;)Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 26
    .line 27
    .line 28
    move-result-object v1

    .line 29
    if-eqz v1, :cond_1

    .line 30
    .line 31
    return-object v1

    .line 32
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 p0, 0x0

    .line 36
    return-object p0
    .line 37
    .line 38
    .line 39
.end method

.method private setupColorPalette(Z)V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move/from16 v1, p1

    .line 4
    .line 5
    const v2, 0x7f0a031b

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    check-cast v2, Landroid/widget/LinearLayout;

    .line 13
    .line 14
    const v3, 0x7f0a031c

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0, v3}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    check-cast v3, Landroid/widget/LinearLayout;

    .line 22
    .line 23
    if-eqz v2, :cond_12

    .line 24
    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    goto/16 :goto_8

    .line 28
    .line 29
    :cond_0
    iget-object v4, v0, LD3/s;->E:[I

    .line 30
    .line 31
    if-eqz v4, :cond_1

    .line 32
    .line 33
    array-length v4, v4

    .line 34
    if-nez v4, :cond_2

    .line 35
    .line 36
    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v4

    .line 40
    const v5, 0x7f030004

    .line 41
    .line 42
    .line 43
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getIntArray(I)[I

    .line 44
    .line 45
    .line 46
    move-result-object v4

    .line 47
    iput-object v4, v0, LD3/s;->E:[I

    .line 48
    .line 49
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 50
    .line 51
    .line 52
    move-result-object v4

    .line 53
    const v5, 0x7f070086

    .line 54
    .line 55
    .line 56
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 57
    .line 58
    .line 59
    move-result v4

    .line 60
    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    .line 61
    .line 62
    .line 63
    move-result v5

    .line 64
    if-gtz v5, :cond_3

    .line 65
    .line 66
    iget-object v6, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 67
    .line 68
    if-eqz v6, :cond_3

    .line 69
    .line 70
    invoke-virtual {v6}, Landroid/view/View;->getWidth()I

    .line 71
    .line 72
    .line 73
    move-result v6

    .line 74
    if-lez v6, :cond_3

    .line 75
    .line 76
    iget-object v5, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 77
    .line 78
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 79
    .line 80
    .line 81
    move-result v5

    .line 82
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v6

    .line 86
    const v7, 0x7f0700e9

    .line 87
    .line 88
    .line 89
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 90
    .line 91
    .line 92
    move-result v6

    .line 93
    sub-int/2addr v5, v6

    .line 94
    :cond_3
    if-gtz v5, :cond_4

    .line 95
    .line 96
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object v5

    .line 100
    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 101
    .line 102
    .line 103
    move-result-object v5

    .line 104
    iget v5, v5, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 105
    .line 106
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 107
    .line 108
    .line 109
    move-result-object v6

    .line 110
    const v7, 0x7f0700e8

    .line 111
    .line 112
    .line 113
    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 114
    .line 115
    .line 116
    move-result v6

    .line 117
    sub-int/2addr v5, v6

    .line 118
    :cond_4
    div-int/lit8 v6, v5, 0x8

    .line 119
    .line 120
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 121
    .line 122
    .line 123
    move-result-object v7

    .line 124
    const v8, 0x7f0700eb

    .line 125
    .line 126
    .line 127
    invoke-virtual {v7, v8}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 128
    .line 129
    .line 130
    move-result v7

    .line 131
    sub-int v4, v6, v4

    .line 132
    .line 133
    int-to-float v4, v4

    .line 134
    const v8, 0x3f99999a    # 1.2f

    .line 135
    .line 136
    .line 137
    div-float/2addr v4, v8

    .line 138
    float-to-int v4, v4

    .line 139
    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    .line 140
    .line 141
    .line 142
    move-result v4

    .line 143
    int-to-float v7, v4

    .line 144
    const v9, 0x3faccccd    # 1.35f

    .line 145
    .line 146
    .line 147
    mul-float v7, v7, v9

    .line 148
    .line 149
    float-to-int v7, v7

    .line 150
    iget-boolean v9, v0, LD3/s;->k0:Z

    .line 151
    .line 152
    iget-object v10, v0, LD3/s;->D:Ljava/util/ArrayList;

    .line 153
    .line 154
    const/16 v11, 0x8

    .line 155
    .line 156
    const/4 v12, 0x0

    .line 157
    if-eqz v9, :cond_c

    .line 158
    .line 159
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 160
    .line 161
    .line 162
    move-result v9

    .line 163
    iget-object v13, v0, LD3/s;->E:[I

    .line 164
    .line 165
    array-length v13, v13

    .line 166
    if-ne v9, v13, :cond_c

    .line 167
    .line 168
    iget-boolean v8, v0, LD3/s;->m0:Z

    .line 169
    .line 170
    if-eq v8, v1, :cond_5

    .line 171
    .line 172
    iput-boolean v1, v0, LD3/s;->m0:Z

    .line 173
    .line 174
    iget-object v8, v0, LD3/s;->n0:Landroid/view/View;

    .line 175
    .line 176
    if-eqz v8, :cond_5

    .line 177
    .line 178
    new-instance v9, LD3/r;

    .line 179
    .line 180
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 181
    .line 182
    .line 183
    move-result-object v13

    .line 184
    invoke-direct {v9, v13, v1}, LD3/r;-><init>(Landroid/content/Context;Z)V

    .line 185
    .line 186
    .line 187
    invoke-virtual {v8, v9}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 188
    .line 189
    .line 190
    :cond_5
    iget v1, v0, LD3/s;->l0:I

    .line 191
    .line 192
    if-eq v5, v1, :cond_12

    .line 193
    .line 194
    if-lez v5, :cond_12

    .line 195
    .line 196
    iput v5, v0, LD3/s;->l0:I

    .line 197
    .line 198
    :goto_0
    iget-object v1, v0, LD3/s;->E:[I

    .line 199
    .line 200
    array-length v1, v1

    .line 201
    if-ge v12, v1, :cond_12

    .line 202
    .line 203
    if-ge v12, v11, :cond_6

    .line 204
    .line 205
    move-object v1, v2

    .line 206
    goto :goto_1

    .line 207
    :cond_6
    move-object v1, v3

    .line 208
    :goto_1
    if-ge v12, v11, :cond_7

    .line 209
    .line 210
    move v5, v12

    .line 211
    goto :goto_2

    .line 212
    :cond_7
    add-int/lit8 v5, v12, -0x8

    .line 213
    .line 214
    :goto_2
    invoke-virtual {v1}, Landroid/view/ViewGroup;->getChildCount()I

    .line 215
    .line 216
    .line 217
    move-result v8

    .line 218
    if-ge v5, v8, :cond_9

    .line 219
    .line 220
    invoke-virtual {v1, v5}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 225
    .line 226
    .line 227
    move-result-object v5

    .line 228
    if-eqz v5, :cond_9

    .line 229
    .line 230
    iget v8, v5, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 231
    .line 232
    if-ne v8, v6, :cond_8

    .line 233
    .line 234
    iget v8, v5, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 235
    .line 236
    if-eq v8, v7, :cond_9

    .line 237
    .line 238
    :cond_8
    iput v6, v5, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 239
    .line 240
    iput v7, v5, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 241
    .line 242
    invoke-virtual {v1, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 243
    .line 244
    .line 245
    :cond_9
    invoke-virtual {v10, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v1

    .line 249
    check-cast v1, Landroid/view/View;

    .line 250
    .line 251
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 252
    .line 253
    .line 254
    move-result-object v5

    .line 255
    if-eqz v5, :cond_b

    .line 256
    .line 257
    iget v8, v5, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 258
    .line 259
    if-ne v8, v4, :cond_a

    .line 260
    .line 261
    iget v8, v5, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 262
    .line 263
    if-eq v8, v4, :cond_b

    .line 264
    .line 265
    :cond_a
    iput v4, v5, Landroid/view/ViewGroup$LayoutParams;->width:I

    .line 266
    .line 267
    iput v4, v5, Landroid/view/ViewGroup$LayoutParams;->height:I

    .line 268
    .line 269
    invoke-virtual {v1, v5}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 270
    .line 271
    .line 272
    :cond_b
    add-int/lit8 v12, v12, 0x1

    .line 273
    .line 274
    goto :goto_0

    .line 275
    :cond_c
    invoke-virtual {v2}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 276
    .line 277
    .line 278
    invoke-virtual {v3}, Landroid/view/ViewGroup;->removeAllViews()V

    .line 279
    .line 280
    .line 281
    invoke-virtual {v10}, Ljava/util/ArrayList;->clear()V

    .line 282
    .line 283
    .line 284
    const/4 v9, 0x0

    .line 285
    iput-object v9, v0, LD3/s;->n0:Landroid/view/View;

    .line 286
    .line 287
    :goto_3
    iget-object v9, v0, LD3/s;->E:[I

    .line 288
    .line 289
    array-length v13, v9

    .line 290
    const/4 v14, 0x1

    .line 291
    if-ge v12, v13, :cond_11

    .line 292
    .line 293
    aget v9, v9, v12

    .line 294
    .line 295
    new-instance v13, Landroid/widget/FrameLayout;

    .line 296
    .line 297
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 298
    .line 299
    .line 300
    move-result-object v15

    .line 301
    invoke-direct {v13, v15}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;)V

    .line 302
    .line 303
    .line 304
    new-instance v15, Landroid/widget/LinearLayout$LayoutParams;

    .line 305
    .line 306
    invoke-direct {v15, v6, v7}, Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V

    .line 307
    .line 308
    .line 309
    invoke-virtual {v13, v15}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 310
    .line 311
    .line 312
    new-instance v15, Landroid/view/View;

    .line 313
    .line 314
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 315
    .line 316
    .line 317
    move-result-object v8

    .line 318
    invoke-direct {v15, v8}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    .line 319
    .line 320
    .line 321
    new-instance v8, Landroid/widget/FrameLayout$LayoutParams;

    .line 322
    .line 323
    invoke-direct {v8, v4, v4}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 324
    .line 325
    .line 326
    const/16 v11, 0x11

    .line 327
    .line 328
    iput v11, v8, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 329
    .line 330
    invoke-virtual {v15, v8}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 331
    .line 332
    .line 333
    if-nez v9, :cond_d

    .line 334
    .line 335
    iput-object v15, v0, LD3/s;->n0:Landroid/view/View;

    .line 336
    .line 337
    new-instance v11, LD3/r;

    .line 338
    .line 339
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 340
    .line 341
    .line 342
    move-result-object v14

    .line 343
    invoke-direct {v11, v14, v1}, LD3/r;-><init>(Landroid/content/Context;Z)V

    .line 344
    .line 345
    .line 346
    invoke-virtual {v15, v11}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 347
    .line 348
    .line 349
    const/high16 v16, 0x3f800000    # 1.0f

    .line 350
    .line 351
    goto :goto_5

    .line 352
    :cond_d
    new-instance v11, Landroid/graphics/drawable/GradientDrawable;

    .line 353
    .line 354
    invoke-direct {v11}, Landroid/graphics/drawable/GradientDrawable;-><init>()V

    .line 355
    .line 356
    .line 357
    invoke-virtual {v11, v14}, Landroid/graphics/drawable/GradientDrawable;->setShape(I)V

    .line 358
    .line 359
    .line 360
    invoke-virtual {v11, v9}, Landroid/graphics/drawable/GradientDrawable;->setColor(I)V

    .line 361
    .line 362
    .line 363
    const/4 v14, -0x1

    .line 364
    if-ne v9, v14, :cond_e

    .line 365
    .line 366
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 367
    .line 368
    .line 369
    move-result-object v14

    .line 370
    const/high16 v16, 0x3f800000    # 1.0f

    .line 371
    .line 372
    const v8, 0x7f060092

    .line 373
    .line 374
    .line 375
    invoke-static {v14, v8}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 376
    .line 377
    .line 378
    move-result v8

    .line 379
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 380
    .line 381
    .line 382
    move-result-object v14

    .line 383
    invoke-virtual {v14}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 384
    .line 385
    .line 386
    move-result-object v14

    .line 387
    iget v14, v14, Landroid/util/DisplayMetrics;->density:F

    .line 388
    .line 389
    mul-float v14, v14, v16

    .line 390
    .line 391
    float-to-int v14, v14

    .line 392
    invoke-virtual {v11, v14, v8}, Landroid/graphics/drawable/GradientDrawable;->setStroke(II)V

    .line 393
    .line 394
    .line 395
    goto :goto_4

    .line 396
    :cond_e
    const/high16 v16, 0x3f800000    # 1.0f

    .line 397
    .line 398
    :goto_4
    invoke-virtual {v15, v11}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 399
    .line 400
    .line 401
    :goto_5
    iget v8, v0, LD3/s;->C:I

    .line 402
    .line 403
    if-ne v9, v8, :cond_f

    .line 404
    .line 405
    const v8, 0x3f99999a    # 1.2f

    .line 406
    .line 407
    .line 408
    goto :goto_6

    .line 409
    :cond_f
    const/high16 v8, 0x3f800000    # 1.0f

    .line 410
    .line 411
    :goto_6
    invoke-virtual {v15, v8}, Landroid/view/View;->setScaleX(F)V

    .line 412
    .line 413
    .line 414
    invoke-virtual {v15, v8}, Landroid/view/View;->setScaleY(F)V

    .line 415
    .line 416
    .line 417
    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 418
    .line 419
    .line 420
    new-instance v8, LD3/g;

    .line 421
    .line 422
    const/4 v11, 0x0

    .line 423
    invoke-direct {v8, v9, v11, v0}, LD3/g;-><init>(IILjava/lang/Object;)V

    .line 424
    .line 425
    .line 426
    invoke-virtual {v13, v8}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 427
    .line 428
    .line 429
    invoke-virtual {v13, v15}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 430
    .line 431
    .line 432
    const/16 v8, 0x8

    .line 433
    .line 434
    if-ge v12, v8, :cond_10

    .line 435
    .line 436
    invoke-virtual {v2, v13}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 437
    .line 438
    .line 439
    goto :goto_7

    .line 440
    :cond_10
    invoke-virtual {v3, v13}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 441
    .line 442
    .line 443
    :goto_7
    add-int/lit8 v12, v12, 0x1

    .line 444
    .line 445
    const v8, 0x3f99999a    # 1.2f

    .line 446
    .line 447
    .line 448
    const/16 v11, 0x8

    .line 449
    .line 450
    goto/16 :goto_3

    .line 451
    .line 452
    :cond_11
    iput-boolean v14, v0, LD3/s;->k0:Z

    .line 453
    .line 454
    iput v5, v0, LD3/s;->l0:I

    .line 455
    .line 456
    iput-boolean v1, v0, LD3/s;->m0:Z

    .line 457
    .line 458
    :cond_12
    :goto_8
    return-void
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


# virtual methods
.method public final a(FJLandroid/view/animation/PathInterpolator;Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 3
    .line 4
    if-eqz v1, :cond_0

    .line 5
    .line 6
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 11
    .line 12
    iget-object v1, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 13
    .line 14
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    .line 15
    .line 16
    .line 17
    :cond_0
    iget v1, p0, LD3/s;->I:F

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    new-array v2, v2, [F

    .line 21
    .line 22
    aput v1, v2, v0

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    aput p1, v2, v1

    .line 26
    .line 27
    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    iput-object v1, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 32
    .line 33
    invoke-virtual {v1, p2, p3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 34
    .line 35
    .line 36
    iget-object p2, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 37
    .line 38
    invoke-virtual {p2, p4}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 39
    .line 40
    .line 41
    iget-object p2, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 42
    .line 43
    new-instance p3, LD3/k;

    .line 44
    .line 45
    invoke-direct {p3, v0, p0}, LD3/k;-><init>(ILjava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p2, p3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 49
    .line 50
    .line 51
    iget-object p2, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 52
    .line 53
    new-instance p3, LD3/p;

    .line 54
    .line 55
    invoke-direct {p3, p0, p1, p5}, LD3/p;-><init>(LD3/s;FLjava/lang/Runnable;)V

    .line 56
    .line 57
    .line 58
    invoke-virtual {p2, p3}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 59
    .line 60
    .line 61
    iget-object p1, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 62
    .line 63
    invoke-virtual {p1}, Landroid/animation/ValueAnimator;->start()V

    .line 64
    .line 65
    .line 66
    return-void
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

.method public final b(F)V
    .locals 14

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
    const/4 v1, 0x0

    .line 8
    invoke-static {v1, p1}, Ljava/lang/Math;->max(FF)F

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    iput p1, p0, LD3/s;->I:F

    .line 13
    .line 14
    iget-object v2, p0, LD3/s;->H:Lw3/F;

    .line 15
    .line 16
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2, p1}, Lw3/F;->b(F)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 22
    .line 23
    if-nez p1, :cond_1

    .line 24
    .line 25
    goto/16 :goto_0

    .line 26
    .line 27
    :cond_1
    invoke-direct {p0}, LD3/s;->getActiveFrontFlipWidget()Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iget v2, p0, LD3/s;->N:I

    .line 32
    .line 33
    const/4 v3, 0x0

    .line 34
    if-lez v2, :cond_a

    .line 35
    .line 36
    iget v4, p0, LD3/s;->O:I

    .line 37
    .line 38
    if-lez v4, :cond_a

    .line 39
    .line 40
    if-nez p1, :cond_2

    .line 41
    .line 42
    goto/16 :goto_1

    .line 43
    .line 44
    :cond_2
    iget v5, p0, LD3/s;->I:F

    .line 45
    .line 46
    sub-float v6, v0, v5

    .line 47
    .line 48
    iget v7, p0, LD3/s;->J:F

    .line 49
    .line 50
    mul-float v7, v7, v6

    .line 51
    .line 52
    iget v8, p0, LD3/s;->K:F

    .line 53
    .line 54
    mul-float v8, v8, v6

    .line 55
    .line 56
    iget v9, p0, LD3/s;->L:F

    .line 57
    .line 58
    mul-float v9, v9, v6

    .line 59
    .line 60
    iget v10, p0, LD3/s;->M:F

    .line 61
    .line 62
    mul-float v10, v10, v6

    .line 63
    .line 64
    const/high16 v11, 0x40800000    # 4.0f

    .line 65
    .line 66
    mul-float v11, v11, v5

    .line 67
    .line 68
    mul-float v11, v11, v6

    .line 69
    .line 70
    const v6, 0x3d75c28f    # 0.06f

    .line 71
    .line 72
    .line 73
    mul-float v11, v11, v6

    .line 74
    .line 75
    add-float/2addr v11, v0

    .line 76
    int-to-float v6, v2

    .line 77
    iget v12, p0, LD3/s;->P:I

    .line 78
    .line 79
    sub-int/2addr v12, v2

    .line 80
    int-to-float v2, v12

    .line 81
    mul-float v2, v2, v5

    .line 82
    .line 83
    add-float/2addr v2, v6

    .line 84
    mul-float v2, v2, v11

    .line 85
    .line 86
    int-to-float v6, v4

    .line 87
    iget v12, p0, LD3/s;->Q:I

    .line 88
    .line 89
    sub-int/2addr v12, v4

    .line 90
    int-to-float v4, v12

    .line 91
    mul-float v4, v4, v5

    .line 92
    .line 93
    add-float/2addr v4, v6

    .line 94
    mul-float v4, v4, v11

    .line 95
    .line 96
    const/high16 v6, 0x43340000    # 180.0f

    .line 97
    .line 98
    mul-float v11, v5, v6

    .line 99
    .line 100
    const/high16 v12, 0x3f000000    # 0.5f

    .line 101
    .line 102
    const/4 v13, 0x4

    .line 103
    cmpg-float v5, v5, v12

    .line 104
    .line 105
    if-gez v5, :cond_5

    .line 106
    .line 107
    iget-object v5, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 108
    .line 109
    invoke-virtual {v5}, Landroid/view/View;->getVisibility()I

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-eq v5, v13, :cond_3

    .line 114
    .line 115
    iget-object v5, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 116
    .line 117
    invoke-virtual {v5, v13}, Landroid/view/View;->setVisibility(I)V

    .line 118
    .line 119
    .line 120
    iget-object v5, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 121
    .line 122
    invoke-virtual {v5, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 123
    .line 124
    .line 125
    iget-object v5, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 126
    .line 127
    invoke-virtual {v5, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 128
    .line 129
    .line 130
    iget-object v5, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 131
    .line 132
    invoke-virtual {v5, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 133
    .line 134
    .line 135
    iget-object v5, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 136
    .line 137
    invoke-virtual {v5, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 138
    .line 139
    .line 140
    iget-object v0, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Landroid/view/View;->setRotationY(F)V

    .line 143
    .line 144
    .line 145
    :cond_3
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 146
    .line 147
    .line 148
    move-result v0

    .line 149
    if-eqz v0, :cond_4

    .line 150
    .line 151
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 152
    .line 153
    .line 154
    :cond_4
    iget v0, p0, LD3/s;->N:I

    .line 155
    .line 156
    int-to-float v0, v0

    .line 157
    div-float/2addr v2, v0

    .line 158
    iget v0, p0, LD3/s;->O:I

    .line 159
    .line 160
    int-to-float v0, v0

    .line 161
    div-float/2addr v4, v0

    .line 162
    invoke-virtual {p1, v7}, Landroid/view/View;->setTranslationX(F)V

    .line 163
    .line 164
    .line 165
    invoke-virtual {p1, v8}, Landroid/view/View;->setTranslationY(F)V

    .line 166
    .line 167
    .line 168
    invoke-virtual {p1, v2}, Landroid/view/View;->setScaleX(F)V

    .line 169
    .line 170
    .line 171
    invoke-virtual {p1, v4}, Landroid/view/View;->setScaleY(F)V

    .line 172
    .line 173
    .line 174
    iget v0, p0, LD3/s;->R:F

    .line 175
    .line 176
    mul-float v0, v0, v11

    .line 177
    .line 178
    invoke-virtual {p1, v0}, Landroid/view/View;->setRotationY(F)V

    .line 179
    .line 180
    .line 181
    instance-of v0, p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 182
    .line 183
    if-eqz v0, :cond_9

    .line 184
    .line 185
    check-cast p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 186
    .line 187
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 188
    .line 189
    .line 190
    move-result v0

    .line 191
    if-eqz v0, :cond_9

    .line 192
    .line 193
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 194
    .line 195
    .line 196
    return-void

    .line 197
    :cond_5
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 198
    .line 199
    .line 200
    move-result v5

    .line 201
    if-eq v5, v13, :cond_6

    .line 202
    .line 203
    invoke-virtual {p1, v13}, Landroid/view/View;->setVisibility(I)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 207
    .line 208
    .line 209
    invoke-virtual {p1, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 210
    .line 211
    .line 212
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleX(F)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p1, v0}, Landroid/view/View;->setScaleY(F)V

    .line 216
    .line 217
    .line 218
    invoke-virtual {p1, v1}, Landroid/view/View;->setRotationY(F)V

    .line 219
    .line 220
    .line 221
    :cond_6
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 222
    .line 223
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 224
    .line 225
    .line 226
    move-result p1

    .line 227
    if-eqz p1, :cond_7

    .line 228
    .line 229
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 230
    .line 231
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 232
    .line 233
    .line 234
    :cond_7
    iget p1, p0, LD3/s;->P:I

    .line 235
    .line 236
    const/4 v0, 0x1

    .line 237
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 238
    .line 239
    .line 240
    move-result p1

    .line 241
    int-to-float p1, p1

    .line 242
    div-float/2addr v2, p1

    .line 243
    iget p1, p0, LD3/s;->Q:I

    .line 244
    .line 245
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 246
    .line 247
    .line 248
    move-result p1

    .line 249
    int-to-float p1, p1

    .line 250
    div-float/2addr v4, p1

    .line 251
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 252
    .line 253
    invoke-virtual {p1, v9}, Landroid/view/View;->setTranslationX(F)V

    .line 254
    .line 255
    .line 256
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 257
    .line 258
    invoke-virtual {p1, v10}, Landroid/view/View;->setTranslationY(F)V

    .line 259
    .line 260
    .line 261
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 262
    .line 263
    invoke-virtual {p1, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 264
    .line 265
    .line 266
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 267
    .line 268
    invoke-virtual {p1, v4}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 269
    .line 270
    .line 271
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 272
    .line 273
    iget v0, p0, LD3/s;->R:F

    .line 274
    .line 275
    sub-float/2addr v11, v6

    .line 276
    mul-float v11, v11, v0

    .line 277
    .line 278
    invoke-virtual {p1, v11}, Landroid/view/View;->setRotationY(F)V

    .line 279
    .line 280
    .line 281
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 282
    .line 283
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 284
    .line 285
    .line 286
    move-result p1

    .line 287
    if-eqz p1, :cond_8

    .line 288
    .line 289
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 290
    .line 291
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 292
    .line 293
    .line 294
    :cond_8
    invoke-direct {p0}, LD3/s;->getActivePreviewWidget()Landroid/view/View;

    .line 295
    .line 296
    .line 297
    move-result-object p1

    .line 298
    instance-of v0, p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 299
    .line 300
    if-eqz v0, :cond_9

    .line 301
    .line 302
    check-cast p1, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 303
    .line 304
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 305
    .line 306
    .line 307
    move-result v0

    .line 308
    if-eqz v0, :cond_9

    .line 309
    .line 310
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 311
    .line 312
    .line 313
    :cond_9
    :goto_0
    return-void

    .line 314
    :cond_a
    :goto_1
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 315
    .line 316
    invoke-virtual {p1, v3}, Landroid/view/View;->setVisibility(I)V

    .line 317
    .line 318
    .line 319
    iget p1, p0, LD3/s;->I:F

    .line 320
    .line 321
    sub-float/2addr v0, p1

    .line 322
    const/high16 v1, -0x3d4c0000    # -90.0f

    .line 323
    .line 324
    mul-float v0, v0, v1

    .line 325
    .line 326
    const v1, 0x3e19999a    # 0.15f

    .line 327
    .line 328
    .line 329
    mul-float p1, p1, v1

    .line 330
    .line 331
    const v1, 0x3f59999a    # 0.85f

    .line 332
    .line 333
    .line 334
    add-float/2addr p1, v1

    .line 335
    iget-object v1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 336
    .line 337
    invoke-virtual {v1, v0}, Landroid/view/View;->setRotationY(F)V

    .line 338
    .line 339
    .line 340
    iget-object v0, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 341
    .line 342
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 343
    .line 344
    .line 345
    iget-object v0, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 346
    .line 347
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 348
    .line 349
    .line 350
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 351
    .line 352
    iget v0, p0, LD3/s;->I:F

    .line 353
    .line 354
    invoke-virtual {p1, v0}, Landroid/view/View;->setAlpha(F)V

    .line 355
    .line 356
    .line 357
    return-void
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

.method public final c(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V
    .locals 6

    .line 1
    if-nez p3, :cond_0

    .line 2
    .line 3
    return-void

    .line 4
    :cond_0
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LD3/s;->c0:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    const v2, 0x7f12009d

    .line 13
    .line 14
    .line 15
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const v3, 0x7f12009c

    .line 24
    .line 25
    .line 26
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v2

    .line 30
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 31
    .line 32
    .line 33
    move-result-object v3

    .line 34
    invoke-virtual {v3}, Ljava/util/TimeZone;->getRawOffset()I

    .line 35
    .line 36
    .line 37
    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    iget-object v4, p0, LD3/s;->W:Ljava/util/ArrayList;

    .line 39
    .line 40
    :try_start_1
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    .line 41
    .line 42
    .line 43
    new-instance v5, LD3/q;

    .line 44
    .line 45
    invoke-direct {v5, v1, v2, v1, v3}, LD3/q;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    invoke-virtual {v4, p3}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 52
    .line 53
    .line 54
    iget-object p3, p0, LD3/s;->a0:Landroid/widget/ArrayAdapter;

    .line 55
    .line 56
    if-eqz p3, :cond_1

    .line 57
    .line 58
    invoke-virtual {p3}, Landroid/widget/ArrayAdapter;->notifyDataSetChanged()V

    .line 59
    .line 60
    .line 61
    goto :goto_0

    .line 62
    :catchall_0
    move-exception p1

    .line 63
    goto :goto_3

    .line 64
    :cond_1
    :goto_0
    const/4 p3, 0x0

    .line 65
    :goto_1
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 66
    .line 67
    .line 68
    move-result v1

    .line 69
    if-ge p3, v1, :cond_3

    .line 70
    .line 71
    invoke-virtual {v4, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    check-cast v1, LD3/q;

    .line 76
    .line 77
    iget-object v2, v1, LD3/q;->c:Ljava/lang/String;

    .line 78
    .line 79
    invoke-virtual {v2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 80
    .line 81
    .line 82
    move-result v2

    .line 83
    if-nez v2, :cond_4

    .line 84
    .line 85
    iget-object v1, v1, LD3/q;->a:Ljava/lang/String;

    .line 86
    .line 87
    invoke-virtual {v1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 88
    .line 89
    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_2

    .line 92
    .line 93
    goto :goto_2

    .line 94
    :cond_2
    add-int/lit8 p3, p3, 0x1

    .line 95
    .line 96
    goto :goto_1

    .line 97
    :cond_3
    const/4 p3, 0x0

    .line 98
    :cond_4
    :goto_2
    iget-object p1, p0, LD3/s;->B:Landroid/widget/Spinner;

    .line 99
    .line 100
    if-eqz p1, :cond_5

    .line 101
    .line 102
    invoke-virtual {p1, p3, v0}, Landroid/widget/AbsSpinner;->setSelection(IZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 103
    .line 104
    .line 105
    :cond_5
    iput-boolean v0, p0, LD3/s;->c0:Z

    .line 106
    .line 107
    return-void

    .line 108
    :goto_3
    iput-boolean v0, p0, LD3/s;->c0:Z

    .line 109
    .line 110
    throw p1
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

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getKeyCode()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {p1}, Landroid/view/KeyEvent;->getAction()I

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    const/4 v1, 0x1

    .line 13
    if-ne v0, v1, :cond_0

    .line 14
    .line 15
    iget-boolean v0, p0, LD3/s;->G:Z

    .line 16
    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    invoke-virtual {p0}, LD3/s;->g()V

    .line 20
    .line 21
    .line 22
    return v1

    .line 23
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    .line 24
    .line 25
    .line 26
    move-result p1

    .line 27
    return p1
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

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->requestDisallowInterceptTouchEvent(Z)V

    .line 3
    .line 4
    .line 5
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    .line 6
    .line 7
    .line 8
    return v0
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

.method public final e(Landroid/view/View;[I[I)V
    .locals 9

    .line 1
    invoke-virtual {p0}, LD3/s;->l()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 10
    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    iget-object v0, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getScaleX()F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    .line 31
    .line 32
    :goto_0
    const v2, 0x3c23d70a    # 0.01f

    .line 33
    .line 34
    .line 35
    cmpg-float v3, v0, v2

    .line 36
    .line 37
    if-gtz v3, :cond_1

    .line 38
    .line 39
    const/high16 v0, 0x3f800000    # 1.0f

    .line 40
    .line 41
    :cond_1
    const/4 v3, 0x2

    .line 42
    new-array v4, v3, [I

    .line 43
    .line 44
    invoke-virtual {p1, v4}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 45
    .line 46
    .line 47
    sub-float v1, v0, v1

    .line 48
    .line 49
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    const/4 v5, 0x1

    .line 54
    const/4 v6, 0x0

    .line 55
    cmpg-float v1, v1, v2

    .line 56
    .line 57
    if-gez v1, :cond_2

    .line 58
    .line 59
    aget v0, v4, v6

    .line 60
    .line 61
    aput v0, p2, v6

    .line 62
    .line 63
    aget v0, v4, v5

    .line 64
    .line 65
    aput v0, p2, v5

    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 68
    .line 69
    .line 70
    move-result p2

    .line 71
    aput p2, p3, v6

    .line 72
    .line 73
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 74
    .line 75
    .line 76
    move-result p1

    .line 77
    aput p1, p3, v5

    .line 78
    .line 79
    return-void

    .line 80
    :cond_2
    iget-object v1, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 81
    .line 82
    if-eqz v1, :cond_3

    .line 83
    .line 84
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 85
    .line 86
    .line 87
    move-result-object v1

    .line 88
    goto :goto_1

    .line 89
    :cond_3
    const/4 v1, 0x0

    .line 90
    :goto_1
    if-eqz v1, :cond_4

    .line 91
    .line 92
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 93
    .line 94
    .line 95
    move-result v2

    .line 96
    if-lez v2, :cond_4

    .line 97
    .line 98
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 99
    .line 100
    .line 101
    move-result v2

    .line 102
    if-lez v2, :cond_4

    .line 103
    .line 104
    new-array v2, v3, [I

    .line 105
    .line 106
    invoke-virtual {v1, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 107
    .line 108
    .line 109
    aget v3, v2, v6

    .line 110
    .line 111
    int-to-float v3, v3

    .line 112
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    int-to-float v7, v7

    .line 117
    const/high16 v8, 0x3f000000    # 0.5f

    .line 118
    .line 119
    mul-float v7, v7, v8

    .line 120
    .line 121
    add-float/2addr v7, v3

    .line 122
    aget v2, v2, v5

    .line 123
    .line 124
    int-to-float v2, v2

    .line 125
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 126
    .line 127
    .line 128
    move-result v1

    .line 129
    int-to-float v1, v1

    .line 130
    mul-float v1, v1, v8

    .line 131
    .line 132
    add-float/2addr v1, v2

    .line 133
    aget v2, v4, v6

    .line 134
    .line 135
    int-to-float v2, v2

    .line 136
    sub-float/2addr v2, v7

    .line 137
    div-float/2addr v2, v0

    .line 138
    add-float/2addr v2, v7

    .line 139
    aget v3, v4, v5

    .line 140
    .line 141
    int-to-float v3, v3

    .line 142
    sub-float/2addr v3, v1

    .line 143
    div-float/2addr v3, v0

    .line 144
    add-float/2addr v3, v1

    .line 145
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    int-to-float v1, v1

    .line 150
    div-float/2addr v1, v0

    .line 151
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 152
    .line 153
    .line 154
    move-result p1

    .line 155
    int-to-float p1, p1

    .line 156
    div-float/2addr p1, v0

    .line 157
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    aput v0, p2, v6

    .line 162
    .line 163
    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    .line 164
    .line 165
    .line 166
    move-result v0

    .line 167
    aput v0, p2, v5

    .line 168
    .line 169
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 170
    .line 171
    .line 172
    move-result p2

    .line 173
    aput p2, p3, v6

    .line 174
    .line 175
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 176
    .line 177
    .line 178
    move-result p1

    .line 179
    aput p1, p3, v5

    .line 180
    .line 181
    return-void

    .line 182
    :cond_4
    aget v0, v4, v6

    .line 183
    .line 184
    aput v0, p2, v6

    .line 185
    .line 186
    aget v0, v4, v5

    .line 187
    .line 188
    aput v0, p2, v5

    .line 189
    .line 190
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 191
    .line 192
    .line 193
    move-result p2

    .line 194
    aput p2, p3, v6

    .line 195
    .line 196
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 197
    .line 198
    .line 199
    move-result p1

    .line 200
    aput p1, p3, v5

    .line 201
    .line 202
    return-void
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

.method public final f()V
    .locals 3

    .line 1
    iget-object v0, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-object v0, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 14
    .line 15
    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    iput-boolean v0, p0, LD3/s;->G:Z

    .line 18
    .line 19
    iget v0, p0, LD3/s;->b0:I

    .line 20
    .line 21
    add-int/lit8 v0, v0, 0x1

    .line 22
    .line 23
    iput v0, p0, LD3/s;->b0:I

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    iput-object v0, p0, LD3/s;->d0:Ljava/util/List;

    .line 27
    .line 28
    iput-object v0, p0, LD3/s;->e0:Ljava/lang/String;

    .line 29
    .line 30
    iput-object v0, p0, LD3/s;->f0:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v0, p0, LD3/s;->W:Ljava/util/ArrayList;

    .line 33
    .line 34
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 35
    .line 36
    .line 37
    iget-object v0, p0, LD3/s;->a0:Landroid/widget/ArrayAdapter;

    .line 38
    .line 39
    if-eqz v0, :cond_1

    .line 40
    .line 41
    invoke-virtual {v0}, Landroid/widget/ArrayAdapter;->notifyDataSetChanged()V

    .line 42
    .line 43
    .line 44
    :cond_1
    invoke-virtual {p0}, LD3/s;->n()V

    .line 45
    .line 46
    .line 47
    iget-object v0, p0, LD3/s;->H:Lw3/F;

    .line 48
    .line 49
    if-eqz v0, :cond_2

    .line 50
    .line 51
    invoke-virtual {v0}, Lw3/F;->e()V

    .line 52
    .line 53
    .line 54
    :cond_2
    iget-object v0, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 55
    .line 56
    const/high16 v1, 0x3f800000    # 1.0f

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    if-eqz v0, :cond_3

    .line 60
    .line 61
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 62
    .line 63
    .line 64
    iget-object v0, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 65
    .line 66
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationX(F)V

    .line 67
    .line 68
    .line 69
    iget-object v0, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 70
    .line 71
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 72
    .line 73
    .line 74
    iget-object v0, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 77
    .line 78
    .line 79
    iget-object v0, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 80
    .line 81
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 82
    .line 83
    .line 84
    iget-object v0, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 85
    .line 86
    invoke-virtual {v0, v2}, Landroid/view/View;->setRotationY(F)V

    .line 87
    .line 88
    .line 89
    :cond_3
    iget-object v0, p0, LD3/s;->o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 90
    .line 91
    if-eqz v0, :cond_4

    .line 92
    .line 93
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 94
    .line 95
    .line 96
    :cond_4
    iget-object v0, p0, LD3/s;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 97
    .line 98
    if-eqz v0, :cond_5

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 101
    .line 102
    .line 103
    :cond_5
    iget-object v0, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 104
    .line 105
    if-eqz v0, :cond_6

    .line 106
    .line 107
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 108
    .line 109
    .line 110
    iget-object v0, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 111
    .line 112
    invoke-virtual {v0, v2}, LD3/d;->setTranslationX(F)V

    .line 113
    .line 114
    .line 115
    iget-object v0, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 116
    .line 117
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 118
    .line 119
    .line 120
    iget-object v0, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 121
    .line 122
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 123
    .line 124
    .line 125
    iget-object v0, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 126
    .line 127
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 128
    .line 129
    .line 130
    iget-object v0, p0, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 131
    .line 132
    invoke-virtual {v0, v2}, Landroid/view/View;->setRotationY(F)V

    .line 133
    .line 134
    .line 135
    :cond_6
    iget-object v0, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 136
    .line 137
    if-eqz v0, :cond_7

    .line 138
    .line 139
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 140
    .line 141
    .line 142
    iget-object v0, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 143
    .line 144
    invoke-virtual {v0, v2}, LD3/d;->setTranslationX(F)V

    .line 145
    .line 146
    .line 147
    iget-object v0, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 148
    .line 149
    invoke-virtual {v0, v2}, Landroid/view/View;->setTranslationY(F)V

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 153
    .line 154
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 158
    .line 159
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 160
    .line 161
    .line 162
    iget-object v0, p0, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 163
    .line 164
    invoke-virtual {v0, v2}, Landroid/view/View;->setRotationY(F)V

    .line 165
    .line 166
    .line 167
    :cond_7
    iget-object v0, p0, LD3/s;->u:Landroid/view/ViewGroup;

    .line 168
    .line 169
    if-eqz v0, :cond_8

    .line 170
    .line 171
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 172
    .line 173
    .line 174
    return-void

    .line 175
    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 176
    .line 177
    .line 178
    move-result-object v0

    .line 179
    instance-of v1, v0, Landroid/view/ViewGroup;

    .line 180
    .line 181
    if-eqz v1, :cond_9

    .line 182
    .line 183
    check-cast v0, Landroid/view/ViewGroup;

    .line 184
    .line 185
    invoke-virtual {v0, p0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 186
    .line 187
    .line 188
    :cond_9
    return-void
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

.method public final g()V
    .locals 8

    .line 1
    iget-boolean v0, p0, LD3/s;->G:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, LD3/s;->G:Z

    .line 8
    .line 9
    iget-object v0, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 10
    .line 11
    if-eqz v0, :cond_1

    .line 12
    .line 13
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    iget-object v0, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 20
    .line 21
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    .line 22
    .line 23
    .line 24
    :cond_1
    invoke-direct {p0}, LD3/s;->getActiveSourceGlassWidget()Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    iget-boolean v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 31
    .line 32
    if-eqz v1, :cond_3

    .line 33
    .line 34
    iget-object v1, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 35
    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 39
    .line 40
    .line 41
    move-result-object v1

    .line 42
    if-eqz v1, :cond_2

    .line 43
    .line 44
    iget-object v1, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 45
    .line 46
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 47
    .line 48
    .line 49
    move-result-object v1

    .line 50
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 51
    .line 52
    .line 53
    :cond_2
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 54
    .line 55
    .line 56
    :cond_3
    invoke-direct {p0}, LD3/s;->getActiveFrontFlipWidget()Landroid/view/View;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    instance-of v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 61
    .line 62
    if-eqz v1, :cond_4

    .line 63
    .line 64
    check-cast v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 65
    .line 66
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 67
    .line 68
    .line 69
    :cond_4
    invoke-direct {p0}, LD3/s;->getActivePreviewWidget()Landroid/view/View;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    instance-of v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 74
    .line 75
    if-eqz v1, :cond_5

    .line 76
    .line 77
    check-cast v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 78
    .line 79
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 80
    .line 81
    .line 82
    :cond_5
    iget-object v0, p0, LD3/s;->H:Lw3/F;

    .line 83
    .line 84
    if-eqz v0, :cond_6

    .line 85
    .line 86
    const/4 v1, 0x0

    .line 87
    invoke-virtual {v0, v1}, Lw3/F;->j(Z)V

    .line 88
    .line 89
    .line 90
    :cond_6
    new-instance v7, LD3/e;

    .line 91
    .line 92
    const/4 v0, 0x0

    .line 93
    invoke-direct {v7, p0, v0}, LD3/e;-><init>(LD3/s;I)V

    .line 94
    .line 95
    .line 96
    sget-object v6, LD3/s;->p0:Landroid/view/animation/PathInterpolator;

    .line 97
    .line 98
    const/4 v3, 0x0

    .line 99
    const-wide/16 v4, 0x190

    .line 100
    .line 101
    move-object v2, p0

    .line 102
    invoke-virtual/range {v2 .. v7}, LD3/s;->a(FJLandroid/view/animation/PathInterpolator;Ljava/lang/Runnable;)V

    .line 103
    .line 104
    .line 105
    return-void
    .line 106
    .line 107
.end method

.method public getDepthBlurHelper()Lw3/F;
    .locals 1

    .line 1
    iget-object v0, p0, LD3/s;->H:Lw3/F;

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

.method public final j(Ljava/lang/String;Ljava/lang/String;)V
    .locals 12

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    iget-object v2, p0, LD3/s;->W:Ljava/util/ArrayList;

    .line 4
    .line 5
    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    .line 6
    .line 7
    .line 8
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 9
    .line 10
    .line 11
    move-result-object v2

    .line 12
    const v3, 0x7f12009d

    .line 13
    .line 14
    .line 15
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 20
    .line 21
    .line 22
    move-result-object v4

    .line 23
    const v5, 0x7f12009c

    .line 24
    .line 25
    .line 26
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object v4

    .line 30
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 31
    .line 32
    .line 33
    move-result-object v5

    .line 34
    invoke-virtual {v5}, Ljava/util/TimeZone;->getRawOffset()I

    .line 35
    .line 36
    .line 37
    move-result v5

    .line 38
    iget-object v6, p0, LD3/s;->W:Ljava/util/ArrayList;

    .line 39
    .line 40
    new-instance v7, LD3/q;

    .line 41
    .line 42
    invoke-direct {v7, v2, v4, v2, v5}, LD3/q;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 43
    .line 44
    .line 45
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    sget-object v4, LD3/s;->t0:Ljava/util/List;

    .line 49
    .line 50
    if-eqz v4, :cond_0

    .line 51
    .line 52
    iget-object p1, p0, LD3/s;->W:Ljava/util/ArrayList;

    .line 53
    .line 54
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 55
    .line 56
    .line 57
    return-void

    .line 58
    :cond_0
    const-string v4, "("

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    if-eqz p1, :cond_7

    .line 62
    .line 63
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    .line 64
    .line 65
    .line 66
    move-result v6

    .line 67
    if-nez v6, :cond_7

    .line 68
    .line 69
    const-string v6, "LOCAL"

    .line 70
    .line 71
    invoke-virtual {p1, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 72
    .line 73
    .line 74
    move-result v6

    .line 75
    if-nez v6, :cond_7

    .line 76
    .line 77
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 78
    .line 79
    .line 80
    move-result-object v6

    .line 81
    invoke-virtual {v6, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 82
    .line 83
    .line 84
    move-result-object v3

    .line 85
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 86
    .line 87
    .line 88
    move-result v3

    .line 89
    if-eqz v3, :cond_1

    .line 90
    .line 91
    goto/16 :goto_4

    .line 92
    .line 93
    :cond_1
    :try_start_0
    invoke-static {p1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 94
    .line 95
    .line 96
    move-result-object v3

    .line 97
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 98
    .line 99
    .line 100
    move-result-wide v6

    .line 101
    invoke-virtual {v3, v6, v7}, Ljava/util/TimeZone;->getOffset(J)I

    .line 102
    .line 103
    .line 104
    move-result v3

    .line 105
    const v6, 0x36ee80

    .line 106
    .line 107
    .line 108
    div-int v6, v3, v6

    .line 109
    .line 110
    const v7, 0xea60

    .line 111
    .line 112
    .line 113
    div-int v7, v3, v7

    .line 114
    .line 115
    rem-int/lit8 v7, v7, 0x3c

    .line 116
    .line 117
    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    .line 118
    .line 119
    .line 120
    move-result v7

    .line 121
    if-nez v3, :cond_2

    .line 122
    .line 123
    const-string v6, "GMT+00:00"

    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_2
    sget-object v8, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 127
    .line 128
    const-string v9, "GMT%c%02d:%02d"

    .line 129
    .line 130
    if-ltz v3, :cond_3

    .line 131
    .line 132
    const/16 v10, 0x2b

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_3
    const/16 v10, 0x2d

    .line 136
    .line 137
    :goto_0
    invoke-static {v10}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 138
    .line 139
    .line 140
    move-result-object v10

    .line 141
    invoke-static {v6}, Ljava/lang/Math;->abs(I)I

    .line 142
    .line 143
    .line 144
    move-result v6

    .line 145
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 146
    .line 147
    .line 148
    move-result-object v6

    .line 149
    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 150
    .line 151
    .line 152
    move-result-object v7

    .line 153
    const/4 v11, 0x3

    .line 154
    new-array v11, v11, [Ljava/lang/Object;

    .line 155
    .line 156
    aput-object v10, v11, v1

    .line 157
    .line 158
    aput-object v6, v11, v0

    .line 159
    .line 160
    const/4 v6, 0x2

    .line 161
    aput-object v7, v11, v6

    .line 162
    .line 163
    invoke-static {v8, v9, v11}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v6

    .line 167
    :goto_1
    const-string v7, "/"

    .line 168
    .line 169
    invoke-virtual {p1, v7}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 170
    .line 171
    .line 172
    move-result v7

    .line 173
    if-eqz v7, :cond_4

    .line 174
    .line 175
    const/16 v7, 0x2f

    .line 176
    .line 177
    invoke-virtual {p1, v7}, Ljava/lang/String;->lastIndexOf(I)I

    .line 178
    .line 179
    .line 180
    move-result v7

    .line 181
    add-int/2addr v7, v0

    .line 182
    invoke-virtual {p1, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 183
    .line 184
    .line 185
    move-result-object v0

    .line 186
    const/16 v7, 0x5f

    .line 187
    .line 188
    const/16 v8, 0x20

    .line 189
    .line 190
    invoke-virtual {v0, v7, v8}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    goto :goto_2

    .line 195
    :cond_4
    move-object v0, p1

    .line 196
    :goto_2
    if-eqz p2, :cond_5

    .line 197
    .line 198
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 199
    .line 200
    .line 201
    move-result v7

    .line 202
    if-nez v7, :cond_5

    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_5
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 206
    .line 207
    .line 208
    move-result p2

    .line 209
    const/16 v7, 0xb

    .line 210
    .line 211
    if-lt p2, v7, :cond_6

    .line 212
    .line 213
    invoke-virtual {v0, v1, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 214
    .line 215
    .line 216
    move-result-object p2

    .line 217
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 218
    .line 219
    invoke-virtual {p2, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    goto :goto_3

    .line 224
    :cond_6
    sget-object p2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 225
    .line 226
    invoke-virtual {v0, p2}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 227
    .line 228
    .line 229
    move-result-object p2

    .line 230
    :goto_3
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 231
    .line 232
    new-instance v1, Ljava/lang/StringBuilder;

    .line 233
    .line 234
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 238
    .line 239
    .line 240
    const-string v4, ") "

    .line 241
    .line 242
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 243
    .line 244
    .line 245
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 246
    .line 247
    .line 248
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 249
    .line 250
    .line 251
    move-result-object v0

    .line 252
    new-instance v1, LD3/q;

    .line 253
    .line 254
    invoke-direct {v1, p2, v0, p1, v3}, LD3/q;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 255
    .line 256
    .line 257
    move-object v5, v1

    .line 258
    goto :goto_4

    .line 259
    :catchall_0
    nop

    .line 260
    :cond_7
    :goto_4
    if-eqz v5, :cond_8

    .line 261
    .line 262
    iget-object p1, v5, LD3/q;->c:Ljava/lang/String;

    .line 263
    .line 264
    invoke-virtual {p1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 265
    .line 266
    .line 267
    move-result p1

    .line 268
    if-nez p1, :cond_8

    .line 269
    .line 270
    iget-object p1, p0, LD3/s;->W:Ljava/util/ArrayList;

    .line 271
    .line 272
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    :cond_8
    return-void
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
.end method

.method public final k()V
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    iget-boolean v1, v1, Lcom/anagh/openliquid/internal/Launcher;->isDarkMode:Z

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v1}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    iget v1, v1, Landroid/content/res/Configuration;->uiMode:I

    .line 21
    .line 22
    and-int/lit8 v1, v1, 0x30

    .line 23
    .line 24
    const/16 v4, 0x20

    .line 25
    .line 26
    if-ne v1, v4, :cond_1

    .line 27
    .line 28
    const/4 v1, 0x1

    .line 29
    goto :goto_0

    .line 30
    :cond_1
    const/4 v1, 0x0

    .line 31
    :goto_0
    iget-object v4, v0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 32
    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    sget-boolean v4, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 36
    .line 37
    if-eqz v4, :cond_2

    .line 38
    .line 39
    const/4 v4, 0x1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v4, 0x0

    .line 42
    :goto_1
    const v5, 0x7f0a042c

    .line 43
    .line 44
    .line 45
    invoke-virtual {v0, v5}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 46
    .line 47
    .line 48
    move-result-object v5

    .line 49
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 50
    .line 51
    .line 52
    move-result-object v6

    .line 53
    const v7, 0x7f06008f

    .line 54
    .line 55
    .line 56
    invoke-static {v6, v7}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 57
    .line 58
    .line 59
    move-result v6

    .line 60
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 61
    .line 62
    .line 63
    move-result-object v7

    .line 64
    const v8, 0x7f060090

    .line 65
    .line 66
    .line 67
    invoke-static {v7, v8}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 68
    .line 69
    .line 70
    move-result v7

    .line 71
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 72
    .line 73
    .line 74
    move-result-object v8

    .line 75
    const v9, 0x7f06008e

    .line 76
    .line 77
    .line 78
    invoke-static {v8, v9}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 79
    .line 80
    .line 81
    move-result v8

    .line 82
    if-eqz v4, :cond_7

    .line 83
    .line 84
    iget-object v4, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 85
    .line 86
    if-eqz v4, :cond_7

    .line 87
    .line 88
    invoke-virtual {v4, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 89
    .line 90
    .line 91
    iget-object v4, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 92
    .line 93
    const/4 v9, 0x0

    .line 94
    invoke-virtual {v4, v9}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 95
    .line 96
    .line 97
    iget-object v4, v0, LD3/s;->w:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 98
    .line 99
    if-eqz v4, :cond_3

    .line 100
    .line 101
    invoke-virtual {v4, v3}, Landroid/view/View;->setBackgroundColor(I)V

    .line 102
    .line 103
    .line 104
    :cond_3
    iget-object v4, v0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 105
    .line 106
    if-eqz v4, :cond_4

    .line 107
    .line 108
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 109
    .line 110
    .line 111
    move-result-object v9

    .line 112
    :cond_4
    move-object v11, v9

    .line 113
    if-eqz v11, :cond_a

    .line 114
    .line 115
    invoke-virtual {v11}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 116
    .line 117
    .line 118
    move-result v4

    .line 119
    if-nez v4, :cond_a

    .line 120
    .line 121
    iget-object v4, v0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 122
    .line 123
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    if-eqz v4, :cond_5

    .line 128
    .line 129
    iget-object v4, v0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 130
    .line 131
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 132
    .line 133
    .line 134
    move-result-object v4

    .line 135
    invoke-virtual {v4}, Ll3/f;->m()I

    .line 136
    .line 137
    .line 138
    move-result v4

    .line 139
    move v15, v4

    .line 140
    goto :goto_2

    .line 141
    :cond_5
    const/4 v15, 0x0

    .line 142
    :goto_2
    iget-object v4, v0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 143
    .line 144
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 145
    .line 146
    .line 147
    move-result-object v4

    .line 148
    if-eqz v4, :cond_6

    .line 149
    .line 150
    iget-object v3, v0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 151
    .line 152
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    invoke-virtual {v3}, Ll3/f;->l()I

    .line 157
    .line 158
    .line 159
    move-result v3

    .line 160
    move/from16 v16, v3

    .line 161
    .line 162
    goto :goto_3

    .line 163
    :cond_6
    const/16 v16, 0x0

    .line 164
    .line 165
    :goto_3
    iget-object v10, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 166
    .line 167
    const/4 v14, 0x0

    .line 168
    const/4 v12, 0x0

    .line 169
    const/4 v13, 0x0

    .line 170
    invoke-virtual/range {v10 .. v16}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 171
    .line 172
    .line 173
    goto :goto_5

    .line 174
    :cond_7
    iget-object v4, v0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 175
    .line 176
    if-eqz v4, :cond_8

    .line 177
    .line 178
    invoke-virtual {v4, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 179
    .line 180
    .line 181
    :cond_8
    iget-object v3, v0, LD3/s;->w:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 182
    .line 183
    if-eqz v3, :cond_a

    .line 184
    .line 185
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 186
    .line 187
    .line 188
    move-result-object v3

    .line 189
    if-eqz v1, :cond_9

    .line 190
    .line 191
    const v4, 0x7f06009f

    .line 192
    .line 193
    .line 194
    goto :goto_4

    .line 195
    :cond_9
    const v4, 0x7f06009e

    .line 196
    .line 197
    .line 198
    :goto_4
    invoke-static {v3, v4}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 199
    .line 200
    .line 201
    move-result v3

    .line 202
    iget-object v4, v0, LD3/s;->w:Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;

    .line 203
    .line 204
    invoke-virtual {v4, v3}, Landroid/view/View;->setBackgroundColor(I)V

    .line 205
    .line 206
    .line 207
    :cond_a
    :goto_5
    if-eqz v5, :cond_c

    .line 208
    .line 209
    if-eqz v1, :cond_b

    .line 210
    .line 211
    move v7, v6

    .line 212
    :cond_b
    invoke-virtual {v5, v7}, Landroid/view/View;->setBackgroundColor(I)V

    .line 213
    .line 214
    .line 215
    :cond_c
    iget-object v3, v0, LD3/s;->a0:Landroid/widget/ArrayAdapter;

    .line 216
    .line 217
    if-nez v3, :cond_d

    .line 218
    .line 219
    new-instance v3, Landroid/widget/ArrayAdapter;

    .line 220
    .line 221
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 222
    .line 223
    .line 224
    move-result-object v4

    .line 225
    iget-object v5, v0, LD3/s;->W:Ljava/util/ArrayList;

    .line 226
    .line 227
    const v7, 0x7f0d010e

    .line 228
    .line 229
    .line 230
    invoke-direct {v3, v4, v7, v5}, Landroid/widget/ArrayAdapter;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 231
    .line 232
    .line 233
    iput-object v3, v0, LD3/s;->a0:Landroid/widget/ArrayAdapter;

    .line 234
    .line 235
    const v4, 0x7f0d010d

    .line 236
    .line 237
    .line 238
    invoke-virtual {v3, v4}, Landroid/widget/ArrayAdapter;->setDropDownViewResource(I)V

    .line 239
    .line 240
    .line 241
    iget-object v3, v0, LD3/s;->B:Landroid/widget/Spinner;

    .line 242
    .line 243
    iget-object v4, v0, LD3/s;->a0:Landroid/widget/ArrayAdapter;

    .line 244
    .line 245
    invoke-virtual {v3, v4}, Landroid/widget/Spinner;->setAdapter(Landroid/widget/SpinnerAdapter;)V

    .line 246
    .line 247
    .line 248
    goto :goto_6

    .line 249
    :cond_d
    invoke-virtual {v3}, Landroid/widget/ArrayAdapter;->notifyDataSetChanged()V

    .line 250
    .line 251
    .line 252
    :goto_6
    if-eqz v1, :cond_e

    .line 253
    .line 254
    goto :goto_7

    .line 255
    :cond_e
    move v6, v8

    .line 256
    :goto_7
    iget-boolean v3, v0, LD3/s;->i0:Z

    .line 257
    .line 258
    if-eqz v3, :cond_f

    .line 259
    .line 260
    iget v3, v0, LD3/s;->h0:I

    .line 261
    .line 262
    if-ne v3, v6, :cond_f

    .line 263
    .line 264
    iget-object v3, v0, LD3/s;->g0:Ln3/c;

    .line 265
    .line 266
    if-nez v3, :cond_10

    .line 267
    .line 268
    :cond_f
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 269
    .line 270
    .line 271
    move-result-object v3

    .line 272
    const v4, 0x7f0700ea

    .line 273
    .line 274
    .line 275
    invoke-virtual {v3, v4}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 276
    .line 277
    .line 278
    move-result v3

    .line 279
    int-to-float v3, v3

    .line 280
    new-instance v4, Ln3/c;

    .line 281
    .line 282
    invoke-direct {v4, v6, v3}, Ln3/c;-><init>(IF)V

    .line 283
    .line 284
    .line 285
    iput-object v4, v0, LD3/s;->g0:Ln3/c;

    .line 286
    .line 287
    iput v6, v0, LD3/s;->h0:I

    .line 288
    .line 289
    iput-boolean v2, v0, LD3/s;->i0:Z

    .line 290
    .line 291
    iget-object v3, v0, LD3/s;->B:Landroid/widget/Spinner;

    .line 292
    .line 293
    invoke-virtual {v3, v4}, Landroid/widget/Spinner;->setPopupBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    .line 294
    .line 295
    .line 296
    iget-object v3, v0, LD3/s;->B:Landroid/widget/Spinner;

    .line 297
    .line 298
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 299
    .line 300
    .line 301
    move-result-object v4

    .line 302
    const v5, 0x7f0700ec

    .line 303
    .line 304
    .line 305
    invoke-virtual {v4, v5}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 306
    .line 307
    .line 308
    move-result v4

    .line 309
    invoke-virtual {v3, v4}, Landroid/widget/Spinner;->setDropDownVerticalOffset(I)V

    .line 310
    .line 311
    .line 312
    :cond_10
    iget-boolean v3, v0, LD3/s;->j0:Z

    .line 313
    .line 314
    if-nez v3, :cond_11

    .line 315
    .line 316
    iput-boolean v2, v0, LD3/s;->j0:Z

    .line 317
    .line 318
    iget-object v2, v0, LD3/s;->B:Landroid/widget/Spinner;

    .line 319
    .line 320
    new-instance v3, LD3/m;

    .line 321
    .line 322
    const/4 v4, 0x0

    .line 323
    invoke-direct {v3, v4, v0}, LD3/m;-><init>(ILjava/lang/Object;)V

    .line 324
    .line 325
    .line 326
    invoke-virtual {v2, v3}, Landroid/widget/AdapterView;->setOnItemSelectedListener(Landroid/widget/AdapterView$OnItemSelectedListener;)V

    .line 327
    .line 328
    .line 329
    const v2, 0x7f0a00ca

    .line 330
    .line 331
    .line 332
    invoke-virtual {v0, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 333
    .line 334
    .line 335
    move-result-object v2

    .line 336
    if-eqz v2, :cond_11

    .line 337
    .line 338
    new-instance v3, LC3/b;

    .line 339
    .line 340
    const/4 v4, 0x1

    .line 341
    invoke-direct {v3, v4, v0}, LC3/b;-><init>(ILjava/lang/Object;)V

    .line 342
    .line 343
    .line 344
    invoke-virtual {v2, v3}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 345
    .line 346
    .line 347
    :cond_11
    invoke-direct {v0, v1}, LD3/s;->setupColorPalette(Z)V

    .line 348
    .line 349
    .line 350
    return-void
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
.end method

.method public final l()Z
    .locals 5

    .line 1
    iget-object v0, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->isOpeningLeftPage()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return v1

    .line 13
    :cond_0
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v0, :cond_1

    .line 17
    .line 18
    return v2

    .line 19
    :cond_1
    :goto_0
    if-eqz v0, :cond_5

    .line 20
    .line 21
    instance-of v3, v0, Lo3/d;

    .line 22
    .line 23
    if-nez v3, :cond_4

    .line 24
    .line 25
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    .line 27
    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v3

    .line 33
    const-string v4, "leftpage"

    .line 34
    .line 35
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 36
    .line 37
    .line 38
    move-result v3

    .line 39
    if-nez v3, :cond_4

    .line 40
    .line 41
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v3

    .line 49
    const-string v4, "LeftPage"

    .line 50
    .line 51
    invoke-virtual {v3, v4}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 52
    .line 53
    .line 54
    move-result v3

    .line 55
    if-eqz v3, :cond_2

    .line 56
    .line 57
    goto :goto_2

    .line 58
    :cond_2
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 59
    .line 60
    .line 61
    move-result-object v3

    .line 62
    instance-of v3, v3, Landroid/view/View;

    .line 63
    .line 64
    if-eqz v3, :cond_3

    .line 65
    .line 66
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    goto :goto_1

    .line 71
    :cond_3
    const/4 v0, 0x0

    .line 72
    :goto_1
    check-cast v0, Landroid/view/View;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_4
    :goto_2
    return v1

    .line 76
    :cond_5
    return v2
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

.method public final m()V
    .locals 13

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 3
    .line 4
    .line 5
    move-result-object v1

    .line 6
    iget-object v2, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 7
    .line 8
    if-eqz v2, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move-object v2, v1

    .line 12
    :goto_0
    invoke-static {v2}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 13
    .line 14
    .line 15
    move-result-object v2

    .line 16
    const v3, 0x7f12009d

    .line 17
    .line 18
    .line 19
    invoke-virtual {v1, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v3

    .line 23
    const v4, 0x7f060091

    .line 24
    .line 25
    .line 26
    invoke-static {v1, v4}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    iget-boolean v4, p0, LD3/s;->s:Z

    .line 31
    .line 32
    const/4 v5, 0x0

    .line 33
    if-eqz v4, :cond_2

    .line 34
    .line 35
    iget-object v4, p0, LD3/s;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 36
    .line 37
    if-eqz v4, :cond_4

    .line 38
    .line 39
    iget-boolean v6, v4, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 40
    .line 41
    if-eqz v6, :cond_1

    .line 42
    .line 43
    :goto_1
    const/4 v1, 0x0

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 46
    .line 47
    .line 48
    move-result-object v4

    .line 49
    if-eqz v4, :cond_4

    .line 50
    .line 51
    iget-object v4, p0, LD3/s;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 52
    .line 53
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->o:Z

    .line 58
    .line 59
    if-eqz v4, :cond_4

    .line 60
    .line 61
    iget-object v1, p0, LD3/s;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 62
    .line 63
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->getCustomColor()I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    goto :goto_2

    .line 72
    :cond_2
    iget-object v4, p0, LD3/s;->o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 73
    .line 74
    if-eqz v4, :cond_4

    .line 75
    .line 76
    iget-boolean v6, v4, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G0:Z

    .line 77
    .line 78
    if-eqz v6, :cond_3

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    if-eqz v4, :cond_4

    .line 86
    .line 87
    iget-object v4, p0, LD3/s;->o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 88
    .line 89
    invoke-virtual {v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 90
    .line 91
    .line 92
    move-result-object v4

    .line 93
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->o:Z

    .line 94
    .line 95
    if-eqz v4, :cond_4

    .line 96
    .line 97
    iget-object v1, p0, LD3/s;->o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 98
    .line 99
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 100
    .line 101
    .line 102
    move-result-object v1

    .line 103
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->getCustomColor()I

    .line 104
    .line 105
    .line 106
    move-result v1

    .line 107
    :cond_4
    :goto_2
    new-instance v4, Ljava/lang/StringBuilder;

    .line 108
    .line 109
    const-string v6, "digital_clock_city_code_"

    .line 110
    .line 111
    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    .line 113
    .line 114
    iget v6, p0, LD3/s;->t:I

    .line 115
    .line 116
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 120
    .line 121
    .line 122
    move-result-object v4

    .line 123
    invoke-interface {v2, v4, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    new-instance v6, Ljava/lang/StringBuilder;

    .line 128
    .line 129
    const-string v7, "digital_clock_timezone_id_"

    .line 130
    .line 131
    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    .line 133
    .line 134
    iget v7, p0, LD3/s;->t:I

    .line 135
    .line 136
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v6

    .line 143
    invoke-interface {v2, v6, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 144
    .line 145
    .line 146
    move-result-object v6

    .line 147
    new-instance v7, Ljava/lang/StringBuilder;

    .line 148
    .line 149
    const-string v8, "digital_clock_color_theme_"

    .line 150
    .line 151
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 152
    .line 153
    .line 154
    iget v9, p0, LD3/s;->t:I

    .line 155
    .line 156
    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 160
    .line 161
    .line 162
    move-result-object v7

    .line 163
    invoke-interface {v2, v7}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    .line 164
    .line 165
    .line 166
    move-result v7

    .line 167
    if-eqz v7, :cond_5

    .line 168
    .line 169
    new-instance v7, Ljava/lang/StringBuilder;

    .line 170
    .line 171
    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    iget v8, p0, LD3/s;->t:I

    .line 175
    .line 176
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 180
    .line 181
    .line 182
    move-result-object v7

    .line 183
    invoke-interface {v2, v7, v1}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    .line 184
    .line 185
    .line 186
    move-result v1

    .line 187
    :cond_5
    const/4 v2, 0x0

    .line 188
    :goto_3
    iget-object v7, p0, LD3/s;->W:Ljava/util/ArrayList;

    .line 189
    .line 190
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 191
    .line 192
    .line 193
    move-result v8

    .line 194
    if-ge v2, v8, :cond_7

    .line 195
    .line 196
    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 197
    .line 198
    .line 199
    move-result-object v8

    .line 200
    check-cast v8, LD3/q;

    .line 201
    .line 202
    iget-object v9, v8, LD3/q;->c:Ljava/lang/String;

    .line 203
    .line 204
    invoke-virtual {v9, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 205
    .line 206
    .line 207
    move-result v9

    .line 208
    if-nez v9, :cond_8

    .line 209
    .line 210
    iget-object v8, v8, LD3/q;->a:Ljava/lang/String;

    .line 211
    .line 212
    invoke-virtual {v8, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 213
    .line 214
    .line 215
    move-result v8

    .line 216
    if-eqz v8, :cond_6

    .line 217
    .line 218
    goto :goto_4

    .line 219
    :cond_6
    add-int/2addr v2, v0

    .line 220
    goto :goto_3

    .line 221
    :cond_7
    const/4 v2, 0x0

    .line 222
    :cond_8
    :goto_4
    iget-object v8, p0, LD3/s;->B:Landroid/widget/Spinner;

    .line 223
    .line 224
    if-eqz v8, :cond_9

    .line 225
    .line 226
    invoke-virtual {v8, v2, v5}, Landroid/widget/AbsSpinner;->setSelection(IZ)V

    .line 227
    .line 228
    .line 229
    :cond_9
    iput v1, p0, LD3/s;->C:I

    .line 230
    .line 231
    iget-object v1, p0, LD3/s;->E:[I

    .line 232
    .line 233
    if-eqz v1, :cond_e

    .line 234
    .line 235
    const/4 v1, 0x0

    .line 236
    :goto_5
    iget-object v8, p0, LD3/s;->E:[I

    .line 237
    .line 238
    array-length v8, v8

    .line 239
    if-ge v1, v8, :cond_e

    .line 240
    .line 241
    iget-object v8, p0, LD3/s;->D:Ljava/util/ArrayList;

    .line 242
    .line 243
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 244
    .line 245
    .line 246
    move-result v9

    .line 247
    if-ge v1, v9, :cond_d

    .line 248
    .line 249
    invoke-virtual {v8, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 250
    .line 251
    .line 252
    move-result-object v8

    .line 253
    check-cast v8, Landroid/view/View;

    .line 254
    .line 255
    invoke-virtual {v8}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 256
    .line 257
    .line 258
    move-result-object v9

    .line 259
    invoke-virtual {v9}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 260
    .line 261
    .line 262
    iget-object v9, p0, LD3/s;->E:[I

    .line 263
    .line 264
    aget v9, v9, v1

    .line 265
    .line 266
    iget v10, p0, LD3/s;->C:I

    .line 267
    .line 268
    if-ne v9, v10, :cond_a

    .line 269
    .line 270
    const/4 v9, 0x1

    .line 271
    goto :goto_6

    .line 272
    :cond_a
    const/4 v9, 0x0

    .line 273
    :goto_6
    const/high16 v10, 0x3f800000    # 1.0f

    .line 274
    .line 275
    const v11, 0x3f99999a    # 1.2f

    .line 276
    .line 277
    .line 278
    if-eqz v9, :cond_b

    .line 279
    .line 280
    const v12, 0x3f99999a    # 1.2f

    .line 281
    .line 282
    .line 283
    goto :goto_7

    .line 284
    :cond_b
    const/high16 v12, 0x3f800000    # 1.0f

    .line 285
    .line 286
    :goto_7
    invoke-virtual {v8, v12}, Landroid/view/View;->setScaleX(F)V

    .line 287
    .line 288
    .line 289
    if-eqz v9, :cond_c

    .line 290
    .line 291
    const v10, 0x3f99999a    # 1.2f

    .line 292
    .line 293
    .line 294
    :cond_c
    invoke-virtual {v8, v10}, Landroid/view/View;->setScaleY(F)V

    .line 295
    .line 296
    .line 297
    :cond_d
    add-int/2addr v1, v0

    .line 298
    goto :goto_5

    .line 299
    :cond_e
    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    .line 300
    .line 301
    .line 302
    move-result v1

    .line 303
    if-nez v1, :cond_f

    .line 304
    .line 305
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 306
    .line 307
    .line 308
    move-result v1

    .line 309
    sub-int/2addr v1, v0

    .line 310
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 311
    .line 312
    .line 313
    move-result v1

    .line 314
    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    .line 315
    .line 316
    .line 317
    move-result v1

    .line 318
    invoke-virtual {v7, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    check-cast v1, LD3/q;

    .line 323
    .line 324
    goto :goto_8

    .line 325
    :cond_f
    const/4 v1, 0x0

    .line 326
    :goto_8
    if-eqz v1, :cond_10

    .line 327
    .line 328
    iget-object v4, v1, LD3/q;->a:Ljava/lang/String;

    .line 329
    .line 330
    :cond_10
    if-eqz v1, :cond_11

    .line 331
    .line 332
    iget-object v6, v1, LD3/q;->c:Ljava/lang/String;

    .line 333
    .line 334
    :cond_11
    invoke-virtual {v3, v4}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 335
    .line 336
    .line 337
    move-result v1

    .line 338
    if-nez v1, :cond_13

    .line 339
    .line 340
    invoke-virtual {v3, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 341
    .line 342
    .line 343
    move-result v1

    .line 344
    if-eqz v1, :cond_12

    .line 345
    .line 346
    goto :goto_9

    .line 347
    :cond_12
    const/4 v1, 0x0

    .line 348
    goto :goto_a

    .line 349
    :cond_13
    :goto_9
    const/4 v1, 0x1

    .line 350
    :goto_a
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 351
    .line 352
    .line 353
    move-result-object v2

    .line 354
    invoke-virtual {v2}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 355
    .line 356
    .line 357
    move-result-object v2

    .line 358
    if-eqz v1, :cond_14

    .line 359
    .line 360
    sget-object v3, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->p0:LT1/j;

    .line 361
    .line 362
    invoke-static {v2}, LT1/j;->m(Ljava/lang/String;)Ljava/lang/String;

    .line 363
    .line 364
    .line 365
    move-result-object v3

    .line 366
    goto :goto_b

    .line 367
    :cond_14
    move-object v3, v4

    .line 368
    :goto_b
    if-eqz v1, :cond_15

    .line 369
    .line 370
    sget-object v4, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->Q0:Landroid/graphics/Typeface;

    .line 371
    .line 372
    invoke-static {v2}, Lcom/bumptech/glide/d;->q(Ljava/lang/String;)Ljava/lang/String;

    .line 373
    .line 374
    .line 375
    move-result-object v4

    .line 376
    :cond_15
    if-eqz v1, :cond_16

    .line 377
    .line 378
    move-object v6, v2

    .line 379
    :cond_16
    iget-object v1, p0, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 380
    .line 381
    if-eqz v1, :cond_19

    .line 382
    .line 383
    iget v2, p0, LD3/s;->C:I

    .line 384
    .line 385
    iget-object v7, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 386
    .line 387
    if-eqz v7, :cond_17

    .line 388
    .line 389
    invoke-virtual {v7, v2, v3, v6}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->d(ILjava/lang/String;Ljava/lang/String;)V

    .line 390
    .line 391
    .line 392
    :cond_17
    if-nez v2, :cond_18

    .line 393
    .line 394
    const/4 v2, 0x1

    .line 395
    goto :goto_c

    .line 396
    :cond_18
    const/4 v2, 0x0

    .line 397
    :goto_c
    invoke-virtual {v1, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setLiquidGlassEnabled(Z)V

    .line 398
    .line 399
    .line 400
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->h1:Z

    .line 401
    .line 402
    :cond_19
    iget-object v1, p0, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 403
    .line 404
    if-eqz v1, :cond_1c

    .line 405
    .line 406
    iget v2, p0, LD3/s;->C:I

    .line 407
    .line 408
    iget-object v3, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->b1:Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 409
    .line 410
    if-eqz v3, :cond_1a

    .line 411
    .line 412
    invoke-virtual {v3, v2, v4, v6}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->e(ILjava/lang/String;Ljava/lang/String;)V

    .line 413
    .line 414
    .line 415
    :cond_1a
    if-nez v2, :cond_1b

    .line 416
    .line 417
    const/4 v5, 0x1

    .line 418
    :cond_1b
    invoke-virtual {v1, v5}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->setLiquidGlassEnabled(Z)V

    .line 419
    .line 420
    .line 421
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->h1:Z

    .line 422
    .line 423
    :cond_1c
    invoke-virtual {p0}, LD3/s;->p()V

    .line 424
    .line 425
    .line 426
    return-void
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

.method public final n()V
    .locals 3

    .line 1
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 10
    .line 11
    .line 12
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 13
    .line 14
    const/4 v1, 0x0

    .line 15
    invoke-virtual {v0, v1}, Landroid/view/View;->setRotationY(F)V

    .line 16
    .line 17
    .line 18
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 19
    .line 20
    const/high16 v2, 0x3f800000    # 1.0f

    .line 21
    .line 22
    invoke-virtual {v0, v2}, Landroid/view/View;->setScaleX(F)V

    .line 23
    .line 24
    .line 25
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {v0, v2}, Landroid/view/View;->setScaleY(F)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 31
    .line 32
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationX(F)V

    .line 33
    .line 34
    .line 35
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 36
    .line 37
    invoke-virtual {v0, v1}, Landroid/view/View;->setTranslationY(F)V

    .line 38
    .line 39
    .line 40
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 41
    .line 42
    invoke-virtual {v0, v2}, Landroid/view/View;->setAlpha(F)V

    .line 43
    .line 44
    .line 45
    iget-object v0, p0, LD3/s;->n:Landroid/view/View;

    .line 46
    .line 47
    const/4 v1, 0x0

    .line 48
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 49
    .line 50
    .line 51
    :cond_0
    return-void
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

.method public final o(Lcom/anagh/openliquid/internal/Launcher;Landroid/view/View;ILandroid/view/ViewGroup;)V
    .locals 20

    .line 1
    move-object/from16 v1, p0

    .line 2
    .line 3
    move/from16 v0, p3

    .line 4
    .line 5
    const/4 v6, 0x4

    .line 6
    const/4 v7, 0x1

    .line 7
    move-object/from16 v2, p1

    .line 8
    .line 9
    iput-object v2, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 10
    .line 11
    const/4 v8, 0x0

    .line 12
    if-nez p2, :cond_0

    .line 13
    .line 14
    move-object v2, v8

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    move-object/from16 v2, p2

    .line 17
    .line 18
    :goto_0
    if-eqz v2, :cond_3

    .line 19
    .line 20
    instance-of v3, v2, Lcom/anagh/openliquid/internal/a2;

    .line 21
    .line 22
    if-eqz v3, :cond_1

    .line 23
    .line 24
    check-cast v2, Lcom/anagh/openliquid/internal/a2;

    .line 25
    .line 26
    goto :goto_1

    .line 27
    :cond_1
    invoke-virtual {v2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    instance-of v3, v2, Landroid/view/View;

    .line 32
    .line 33
    if-eqz v3, :cond_2

    .line 34
    .line 35
    check-cast v2, Landroid/view/View;

    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_2
    move-object v2, v8

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    move-object/from16 v2, p2

    .line 41
    .line 42
    :goto_1
    iput-object v2, v1, LD3/s;->n:Landroid/view/View;

    .line 43
    .line 44
    iget-object v2, v1, LD3/s;->H:Lw3/F;

    .line 45
    .line 46
    if-nez v2, :cond_4

    .line 47
    .line 48
    iget-object v2, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 49
    .line 50
    if-eqz v2, :cond_4

    .line 51
    .line 52
    new-instance v2, Lw3/F;

    .line 53
    .line 54
    iget-object v3, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 55
    .line 56
    invoke-direct {v2, v3, v1}, Lw3/F;-><init>(Lcom/anagh/openliquid/internal/Launcher;LD3/s;)V

    .line 57
    .line 58
    .line 59
    iput-object v2, v1, LD3/s;->H:Lw3/F;

    .line 60
    .line 61
    :cond_4
    iget-object v2, v1, LD3/s;->H:Lw3/F;

    .line 62
    .line 63
    if-eqz v2, :cond_5

    .line 64
    .line 65
    iget-object v3, v1, LD3/s;->n:Landroid/view/View;

    .line 66
    .line 67
    iput-object v3, v2, Lw3/F;->c:Landroid/view/View;

    .line 68
    .line 69
    :cond_5
    iget-object v2, v1, LD3/s;->n:Landroid/view/View;

    .line 70
    .line 71
    instance-of v3, v2, Lcom/anagh/openliquid/internal/a2;

    .line 72
    .line 73
    const/4 v9, 0x0

    .line 74
    const/high16 v10, 0x3f800000    # 1.0f

    .line 75
    .line 76
    if-eqz v3, :cond_8

    .line 77
    .line 78
    check-cast v2, Lcom/anagh/openliquid/internal/a2;

    .line 79
    .line 80
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/a2;->cancelLongPress()V

    .line 81
    .line 82
    .line 83
    iget-object v3, v2, Lcom/anagh/openliquid/internal/a2;->K:Lcom/anagh/openliquid/internal/Y1;

    .line 84
    .line 85
    invoke-virtual {v2, v3}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 86
    .line 87
    .line 88
    iget-object v3, v2, Lcom/anagh/openliquid/internal/a2;->E:Landroid/animation/ObjectAnimator;

    .line 89
    .line 90
    if-eqz v3, :cond_6

    .line 91
    .line 92
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 93
    .line 94
    .line 95
    move-result v3

    .line 96
    if-eqz v3, :cond_6

    .line 97
    .line 98
    iget-object v3, v2, Lcom/anagh/openliquid/internal/a2;->E:Landroid/animation/ObjectAnimator;

    .line 99
    .line 100
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->cancel()V

    .line 101
    .line 102
    .line 103
    :cond_6
    iget-object v3, v2, Lcom/anagh/openliquid/internal/a2;->F:Landroid/animation/ObjectAnimator;

    .line 104
    .line 105
    if-eqz v3, :cond_7

    .line 106
    .line 107
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 108
    .line 109
    .line 110
    move-result v3

    .line 111
    if-eqz v3, :cond_7

    .line 112
    .line 113
    iget-object v3, v2, Lcom/anagh/openliquid/internal/a2;->F:Landroid/animation/ObjectAnimator;

    .line 114
    .line 115
    invoke-virtual {v3}, Landroid/animation/ValueAnimator;->cancel()V

    .line 116
    .line 117
    .line 118
    :cond_7
    iput-boolean v9, v2, Lcom/anagh/openliquid/internal/a2;->D:Z

    .line 119
    .line 120
    invoke-virtual {v2, v10}, Lcom/anagh/openliquid/internal/a2;->setScaleX(F)V

    .line 121
    .line 122
    .line 123
    invoke-virtual {v2, v10}, Lcom/anagh/openliquid/internal/a2;->setScaleY(F)V

    .line 124
    .line 125
    .line 126
    goto :goto_2

    .line 127
    :cond_8
    if-eqz v2, :cond_9

    .line 128
    .line 129
    invoke-virtual {v2}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 130
    .line 131
    .line 132
    move-result-object v2

    .line 133
    invoke-virtual {v2}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 134
    .line 135
    .line 136
    iget-object v2, v1, LD3/s;->n:Landroid/view/View;

    .line 137
    .line 138
    invoke-virtual {v2, v10}, Landroid/view/View;->setScaleX(F)V

    .line 139
    .line 140
    .line 141
    iget-object v2, v1, LD3/s;->n:Landroid/view/View;

    .line 142
    .line 143
    invoke-virtual {v2, v10}, Landroid/view/View;->setScaleY(F)V

    .line 144
    .line 145
    .line 146
    :cond_9
    :goto_2
    iget-object v2, v1, LD3/s;->n:Landroid/view/View;

    .line 147
    .line 148
    invoke-static {v2}, LD3/s;->i(Landroid/view/View;)Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 149
    .line 150
    .line 151
    move-result-object v2

    .line 152
    iget-object v3, v1, LD3/s;->n:Landroid/view/View;

    .line 153
    .line 154
    invoke-static {v3}, LD3/s;->h(Landroid/view/View;)Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    iput-object v2, v1, LD3/s;->o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 159
    .line 160
    iput-object v3, v1, LD3/s;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 161
    .line 162
    if-nez v3, :cond_b

    .line 163
    .line 164
    iget-object v4, v1, LD3/s;->n:Landroid/view/View;

    .line 165
    .line 166
    instance-of v5, v4, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 167
    .line 168
    if-nez v5, :cond_b

    .line 169
    .line 170
    instance-of v4, v4, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 171
    .line 172
    if-eqz v4, :cond_a

    .line 173
    .line 174
    goto :goto_3

    .line 175
    :cond_a
    const/4 v4, 0x0

    .line 176
    goto :goto_4

    .line 177
    :cond_b
    :goto_3
    const/4 v4, 0x1

    .line 178
    :goto_4
    iput-boolean v4, v1, LD3/s;->s:Z

    .line 179
    .line 180
    if-eqz v2, :cond_c

    .line 181
    .line 182
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 183
    .line 184
    .line 185
    move-result-object v4

    .line 186
    goto :goto_5

    .line 187
    :cond_c
    move-object v4, v8

    .line 188
    :goto_5
    iput-object v4, v1, LD3/s;->q:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 189
    .line 190
    if-eqz v3, :cond_d

    .line 191
    .line 192
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getClockView()Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 193
    .line 194
    .line 195
    move-result-object v4

    .line 196
    goto :goto_6

    .line 197
    :cond_d
    iget-object v4, v1, LD3/s;->n:Landroid/view/View;

    .line 198
    .line 199
    instance-of v5, v4, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 200
    .line 201
    if-eqz v5, :cond_e

    .line 202
    .line 203
    check-cast v4, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 204
    .line 205
    goto :goto_6

    .line 206
    :cond_e
    move-object v4, v8

    .line 207
    :goto_6
    iput-object v4, v1, LD3/s;->r:Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 208
    .line 209
    iput v0, v1, LD3/s;->t:I

    .line 210
    .line 211
    if-gtz v0, :cond_f

    .line 212
    .line 213
    if-eqz v2, :cond_f

    .line 214
    .line 215
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->getWidgetId()I

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    iput v0, v1, LD3/s;->t:I

    .line 220
    .line 221
    :cond_f
    iget v0, v1, LD3/s;->t:I

    .line 222
    .line 223
    if-gtz v0, :cond_10

    .line 224
    .line 225
    if-eqz v3, :cond_10

    .line 226
    .line 227
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->getWidgetId()I

    .line 228
    .line 229
    .line 230
    move-result v0

    .line 231
    iput v0, v1, LD3/s;->t:I

    .line 232
    .line 233
    :cond_10
    iget v0, v1, LD3/s;->t:I

    .line 234
    .line 235
    if-gtz v0, :cond_11

    .line 236
    .line 237
    iget-object v0, v1, LD3/s;->n:Landroid/view/View;

    .line 238
    .line 239
    instance-of v2, v0, Lcom/anagh/openliquid/internal/a2;

    .line 240
    .line 241
    if-eqz v2, :cond_11

    .line 242
    .line 243
    check-cast v0, Lcom/anagh/openliquid/internal/a2;

    .line 244
    .line 245
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/a2;->getAppWidgetId()I

    .line 246
    .line 247
    .line 248
    move-result v0

    .line 249
    iput v0, v1, LD3/s;->t:I

    .line 250
    .line 251
    :cond_11
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 252
    .line 253
    if-eqz v0, :cond_15

    .line 254
    .line 255
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 256
    .line 257
    .line 258
    move-result-object v0

    .line 259
    if-eqz v0, :cond_15

    .line 260
    .line 261
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 262
    .line 263
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    iget-object v2, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 268
    .line 269
    if-eqz v2, :cond_12

    .line 270
    .line 271
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 272
    .line 273
    .line 274
    :cond_12
    iget-object v2, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 275
    .line 276
    if-eqz v2, :cond_13

    .line 277
    .line 278
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 279
    .line 280
    .line 281
    :cond_13
    iget-object v2, v1, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 282
    .line 283
    if-eqz v2, :cond_14

    .line 284
    .line 285
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 286
    .line 287
    .line 288
    :cond_14
    iget-object v2, v1, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 289
    .line 290
    if-eqz v2, :cond_15

    .line 291
    .line 292
    invoke-virtual {v2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 293
    .line 294
    .line 295
    :cond_15
    iget-object v0, v1, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 296
    .line 297
    const/16 v2, 0x8

    .line 298
    .line 299
    if-eqz v0, :cond_17

    .line 300
    .line 301
    invoke-virtual {v0, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setOverlayCloneMode(Z)V

    .line 302
    .line 303
    .line 304
    iget-object v0, v1, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 305
    .line 306
    iget-boolean v3, v1, LD3/s;->s:Z

    .line 307
    .line 308
    if-eqz v3, :cond_16

    .line 309
    .line 310
    const/16 v3, 0x8

    .line 311
    .line 312
    goto :goto_7

    .line 313
    :cond_16
    const/4 v3, 0x0

    .line 314
    :goto_7
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 315
    .line 316
    .line 317
    :cond_17
    iget-object v0, v1, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 318
    .line 319
    if-eqz v0, :cond_19

    .line 320
    .line 321
    invoke-virtual {v0, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->setOverlayCloneMode(Z)V

    .line 322
    .line 323
    .line 324
    iget-object v0, v1, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 325
    .line 326
    iget-boolean v3, v1, LD3/s;->s:Z

    .line 327
    .line 328
    if-eqz v3, :cond_18

    .line 329
    .line 330
    const/4 v2, 0x0

    .line 331
    :cond_18
    invoke-virtual {v0, v2}, Landroid/view/View;->setVisibility(I)V

    .line 332
    .line 333
    .line 334
    :cond_19
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 335
    .line 336
    if-eqz v0, :cond_1a

    .line 337
    .line 338
    invoke-virtual {v0, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setOverlayCloneMode(Z)V

    .line 339
    .line 340
    .line 341
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 342
    .line 343
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 344
    .line 345
    .line 346
    :cond_1a
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 347
    .line 348
    if-eqz v0, :cond_1b

    .line 349
    .line 350
    invoke-virtual {v0, v7}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->setOverlayCloneMode(Z)V

    .line 351
    .line 352
    .line 353
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 354
    .line 355
    invoke-virtual {v0, v6}, Landroid/view/View;->setVisibility(I)V

    .line 356
    .line 357
    .line 358
    :cond_1b
    iget-boolean v0, v1, LD3/s;->s:Z

    .line 359
    .line 360
    if-eqz v0, :cond_1e

    .line 361
    .line 362
    iget-object v2, v1, LD3/s;->r:Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 363
    .line 364
    if-eqz v2, :cond_1e

    .line 365
    .line 366
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->getSavedHomescreenLocation()[I

    .line 367
    .line 368
    .line 369
    move-result-object v0

    .line 370
    aget v2, v0, v9

    .line 371
    .line 372
    if-nez v2, :cond_1d

    .line 373
    .line 374
    aget v3, v0, v7

    .line 375
    .line 376
    if-eqz v3, :cond_1c

    .line 377
    .line 378
    goto :goto_8

    .line 379
    :cond_1c
    iget-object v0, v1, LD3/s;->r:Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 380
    .line 381
    iget-object v2, v1, LD3/s;->k:[I

    .line 382
    .line 383
    invoke-virtual {v0, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 384
    .line 385
    .line 386
    iget-object v0, v1, LD3/s;->r:Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 387
    .line 388
    iget-object v2, v1, LD3/s;->k:[I

    .line 389
    .line 390
    aget v3, v2, v9

    .line 391
    .line 392
    aget v2, v2, v7

    .line 393
    .line 394
    iget-object v4, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->s:[I

    .line 395
    .line 396
    aput v3, v4, v9

    .line 397
    .line 398
    aput v2, v4, v7

    .line 399
    .line 400
    iput-boolean v7, v0, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->t:Z

    .line 401
    .line 402
    goto :goto_a

    .line 403
    :cond_1d
    :goto_8
    iget-object v3, v1, LD3/s;->k:[I

    .line 404
    .line 405
    aput v2, v3, v9

    .line 406
    .line 407
    aget v0, v0, v7

    .line 408
    .line 409
    aput v0, v3, v7

    .line 410
    .line 411
    goto :goto_a

    .line 412
    :cond_1e
    if-nez v0, :cond_21

    .line 413
    .line 414
    iget-object v0, v1, LD3/s;->q:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 415
    .line 416
    if-eqz v0, :cond_21

    .line 417
    .line 418
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->getSavedHomescreenLocation()[I

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    aget v2, v0, v9

    .line 423
    .line 424
    if-nez v2, :cond_20

    .line 425
    .line 426
    aget v3, v0, v7

    .line 427
    .line 428
    if-eqz v3, :cond_1f

    .line 429
    .line 430
    goto :goto_9

    .line 431
    :cond_1f
    iget-object v0, v1, LD3/s;->q:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 432
    .line 433
    iget-object v2, v1, LD3/s;->k:[I

    .line 434
    .line 435
    invoke-virtual {v0, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 436
    .line 437
    .line 438
    iget-object v0, v1, LD3/s;->q:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 439
    .line 440
    iget-object v2, v1, LD3/s;->k:[I

    .line 441
    .line 442
    aget v3, v2, v9

    .line 443
    .line 444
    aget v2, v2, v7

    .line 445
    .line 446
    iget-object v4, v0, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->s:[I

    .line 447
    .line 448
    aput v3, v4, v9

    .line 449
    .line 450
    aput v2, v4, v7

    .line 451
    .line 452
    iput-boolean v7, v0, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->t:Z

    .line 453
    .line 454
    goto :goto_a

    .line 455
    :cond_20
    :goto_9
    iget-object v3, v1, LD3/s;->k:[I

    .line 456
    .line 457
    aput v2, v3, v9

    .line 458
    .line 459
    aget v0, v0, v7

    .line 460
    .line 461
    aput v0, v3, v7

    .line 462
    .line 463
    goto :goto_a

    .line 464
    :cond_21
    iget-object v0, v1, LD3/s;->n:Landroid/view/View;

    .line 465
    .line 466
    if-eqz v0, :cond_22

    .line 467
    .line 468
    iget-object v2, v1, LD3/s;->k:[I

    .line 469
    .line 470
    invoke-virtual {v0, v2}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 471
    .line 472
    .line 473
    goto :goto_a

    .line 474
    :cond_22
    iget-object v0, v1, LD3/s;->k:[I

    .line 475
    .line 476
    aput v9, v0, v9

    .line 477
    .line 478
    aput v9, v0, v7

    .line 479
    .line 480
    :goto_a
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 481
    .line 482
    .line 483
    move-result-object v0

    .line 484
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 485
    .line 486
    .line 487
    move-result-object v0

    .line 488
    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    .line 489
    .line 490
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 491
    .line 492
    .line 493
    move-result-object v2

    .line 494
    invoke-virtual {v2}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 495
    .line 496
    .line 497
    move-result-object v2

    .line 498
    iget v2, v2, Landroid/util/DisplayMetrics;->heightPixels:I

    .line 499
    .line 500
    sget v3, LD3/s;->r0:I

    .line 501
    .line 502
    if-ne v3, v0, :cond_24

    .line 503
    .line 504
    sget v0, LD3/s;->s0:I

    .line 505
    .line 506
    if-ne v0, v2, :cond_24

    .line 507
    .line 508
    sget-object v0, LD3/s;->q0:[I

    .line 509
    .line 510
    aget v2, v0, v9

    .line 511
    .line 512
    if-nez v2, :cond_23

    .line 513
    .line 514
    aget v3, v0, v7

    .line 515
    .line 516
    if-eqz v3, :cond_24

    .line 517
    .line 518
    :cond_23
    iget-object v3, v1, LD3/s;->l:[I

    .line 519
    .line 520
    aput v2, v3, v9

    .line 521
    .line 522
    aget v0, v0, v7

    .line 523
    .line 524
    aput v0, v3, v7

    .line 525
    .line 526
    :goto_b
    move-object/from16 v0, p4

    .line 527
    .line 528
    goto :goto_c

    .line 529
    :cond_24
    iget-object v0, v1, LD3/s;->l:[I

    .line 530
    .line 531
    aput v9, v0, v9

    .line 532
    .line 533
    aput v9, v0, v7

    .line 534
    .line 535
    goto :goto_b

    .line 536
    :goto_c
    iput-object v0, v1, LD3/s;->u:Landroid/view/ViewGroup;

    .line 537
    .line 538
    iput-boolean v9, v1, LD3/s;->G:Z

    .line 539
    .line 540
    const/4 v11, 0x0

    .line 541
    iput v11, v1, LD3/s;->I:F

    .line 542
    .line 543
    iput v11, v1, LD3/s;->J:F

    .line 544
    .line 545
    iput v11, v1, LD3/s;->K:F

    .line 546
    .line 547
    iput v11, v1, LD3/s;->L:F

    .line 548
    .line 549
    iput v11, v1, LD3/s;->M:F

    .line 550
    .line 551
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 552
    .line 553
    if-eqz v0, :cond_25

    .line 554
    .line 555
    invoke-virtual {v0, v11}, Landroid/view/View;->setTranslationX(F)V

    .line 556
    .line 557
    .line 558
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 559
    .line 560
    invoke-virtual {v0, v11}, Landroid/view/View;->setTranslationY(F)V

    .line 561
    .line 562
    .line 563
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 564
    .line 565
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 566
    .line 567
    .line 568
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 569
    .line 570
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 571
    .line 572
    .line 573
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 574
    .line 575
    invoke-virtual {v0, v11}, Landroid/view/View;->setRotationY(F)V

    .line 576
    .line 577
    .line 578
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 579
    .line 580
    invoke-virtual {v0, v10}, Landroid/view/View;->setAlpha(F)V

    .line 581
    .line 582
    .line 583
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 584
    .line 585
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 586
    .line 587
    .line 588
    :cond_25
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 589
    .line 590
    if-eqz v0, :cond_26

    .line 591
    .line 592
    invoke-virtual {v0, v11}, LD3/d;->setTranslationX(F)V

    .line 593
    .line 594
    .line 595
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 596
    .line 597
    invoke-virtual {v0, v11}, Landroid/view/View;->setTranslationY(F)V

    .line 598
    .line 599
    .line 600
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 601
    .line 602
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 603
    .line 604
    .line 605
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 606
    .line 607
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 608
    .line 609
    .line 610
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 611
    .line 612
    invoke-virtual {v0, v11}, Landroid/view/View;->setRotationY(F)V

    .line 613
    .line 614
    .line 615
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 616
    .line 617
    invoke-virtual {v0, v10}, Landroid/view/View;->setAlpha(F)V

    .line 618
    .line 619
    .line 620
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 621
    .line 622
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 623
    .line 624
    .line 625
    :cond_26
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 626
    .line 627
    if-eqz v0, :cond_27

    .line 628
    .line 629
    invoke-virtual {v0, v11}, LD3/d;->setTranslationX(F)V

    .line 630
    .line 631
    .line 632
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 633
    .line 634
    invoke-virtual {v0, v11}, Landroid/view/View;->setTranslationY(F)V

    .line 635
    .line 636
    .line 637
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 638
    .line 639
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 640
    .line 641
    .line 642
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 643
    .line 644
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 645
    .line 646
    .line 647
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 648
    .line 649
    invoke-virtual {v0, v11}, Landroid/view/View;->setRotationY(F)V

    .line 650
    .line 651
    .line 652
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 653
    .line 654
    invoke-virtual {v0, v10}, Landroid/view/View;->setAlpha(F)V

    .line 655
    .line 656
    .line 657
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 658
    .line 659
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->q()V

    .line 660
    .line 661
    .line 662
    :cond_27
    invoke-virtual {v1}, LD3/s;->l()Z

    .line 663
    .line 664
    .line 665
    move-result v0

    .line 666
    if-eqz v0, :cond_28

    .line 667
    .line 668
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 669
    .line 670
    if-eqz v0, :cond_28

    .line 671
    .line 672
    invoke-virtual {v0, v10}, Lcom/anagh/openliquid/internal/Launcher;->showBlurWallpaperBackground(F)V

    .line 673
    .line 674
    .line 675
    :cond_28
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 676
    .line 677
    if-eqz v0, :cond_29

    .line 678
    .line 679
    goto :goto_d

    .line 680
    :cond_29
    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 681
    .line 682
    .line 683
    move-result-object v0

    .line 684
    :goto_d
    invoke-static {v0}, Le5/b;->x(Landroid/content/Context;)Landroid/content/SharedPreferences;

    .line 685
    .line 686
    .line 687
    move-result-object v0

    .line 688
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 689
    .line 690
    .line 691
    move-result-object v2

    .line 692
    const v3, 0x7f12009d

    .line 693
    .line 694
    .line 695
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    .line 696
    .line 697
    .line 698
    move-result-object v2

    .line 699
    new-instance v3, Ljava/lang/StringBuilder;

    .line 700
    .line 701
    const-string v4, "digital_clock_city_code_"

    .line 702
    .line 703
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 704
    .line 705
    .line 706
    iget v4, v1, LD3/s;->t:I

    .line 707
    .line 708
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 709
    .line 710
    .line 711
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 712
    .line 713
    .line 714
    move-result-object v3

    .line 715
    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 716
    .line 717
    .line 718
    move-result-object v4

    .line 719
    new-instance v3, Ljava/lang/StringBuilder;

    .line 720
    .line 721
    const-string v5, "digital_clock_timezone_id_"

    .line 722
    .line 723
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 724
    .line 725
    .line 726
    iget v5, v1, LD3/s;->t:I

    .line 727
    .line 728
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 729
    .line 730
    .line 731
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 732
    .line 733
    .line 734
    move-result-object v3

    .line 735
    invoke-interface {v0, v3, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 736
    .line 737
    .line 738
    move-result-object v3

    .line 739
    iput-object v8, v1, LD3/s;->d0:Ljava/util/List;

    .line 740
    .line 741
    iput-object v8, v1, LD3/s;->e0:Ljava/lang/String;

    .line 742
    .line 743
    iput-object v8, v1, LD3/s;->f0:Ljava/lang/String;

    .line 744
    .line 745
    iput-boolean v7, v1, LD3/s;->c0:Z

    .line 746
    .line 747
    :try_start_0
    invoke-virtual {v1, v3, v4}, LD3/s;->j(Ljava/lang/String;Ljava/lang/String;)V

    .line 748
    .line 749
    .line 750
    invoke-virtual {v1}, LD3/s;->k()V

    .line 751
    .line 752
    .line 753
    invoke-virtual {v1}, LD3/s;->m()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 754
    .line 755
    .line 756
    iput-boolean v9, v1, LD3/s;->c0:Z

    .line 757
    .line 758
    sget-object v0, LD3/s;->t0:Ljava/util/List;

    .line 759
    .line 760
    if-eqz v0, :cond_2a

    .line 761
    .line 762
    goto :goto_e

    .line 763
    :cond_2a
    iget v0, v1, LD3/s;->b0:I

    .line 764
    .line 765
    add-int/lit8 v2, v0, 0x1

    .line 766
    .line 767
    iput v2, v1, LD3/s;->b0:I

    .line 768
    .line 769
    new-instance v12, Ljava/lang/Thread;

    .line 770
    .line 771
    new-instance v0, LD3/i;

    .line 772
    .line 773
    const/4 v5, 0x0

    .line 774
    invoke-direct/range {v0 .. v5}, LD3/i;-><init>(Landroid/widget/FrameLayout;ILjava/lang/Object;Ljava/lang/Object;I)V

    .line 775
    .line 776
    .line 777
    const-string v2, "TiOS-WorldTzLoader"

    .line 778
    .line 779
    invoke-direct {v12, v0, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    .line 780
    .line 781
    .line 782
    invoke-virtual {v12}, Ljava/lang/Thread;->start()V

    .line 783
    .line 784
    .line 785
    :goto_e
    iget-boolean v0, v1, LD3/s;->s:Z

    .line 786
    .line 787
    if-eqz v0, :cond_2c

    .line 788
    .line 789
    iget-object v0, v1, LD3/s;->A:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 790
    .line 791
    if-eqz v0, :cond_2b

    .line 792
    .line 793
    iget-object v2, v1, LD3/s;->p:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 794
    .line 795
    if-eqz v2, :cond_2b

    .line 796
    .line 797
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->J0(Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;)V

    .line 798
    .line 799
    .line 800
    goto :goto_f

    .line 801
    :cond_2b
    if-eqz v0, :cond_2e

    .line 802
    .line 803
    iget-object v2, v1, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 804
    .line 805
    if-eqz v2, :cond_2e

    .line 806
    .line 807
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->J0(Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;)V

    .line 808
    .line 809
    .line 810
    goto :goto_f

    .line 811
    :cond_2c
    iget-object v0, v1, LD3/s;->z:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 812
    .line 813
    if-eqz v0, :cond_2d

    .line 814
    .line 815
    iget-object v2, v1, LD3/s;->o:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 816
    .line 817
    if-eqz v2, :cond_2d

    .line 818
    .line 819
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->J0(Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;)V

    .line 820
    .line 821
    .line 822
    goto :goto_f

    .line 823
    :cond_2d
    if-eqz v0, :cond_2e

    .line 824
    .line 825
    iget-object v2, v1, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 826
    .line 827
    if-eqz v2, :cond_2e

    .line 828
    .line 829
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->J0(Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;)V

    .line 830
    .line 831
    .line 832
    :cond_2e
    :goto_f
    iget-object v0, v1, LD3/s;->u:Landroid/view/ViewGroup;

    .line 833
    .line 834
    if-eqz v0, :cond_50

    .line 835
    .line 836
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 837
    .line 838
    .line 839
    move-result-object v0

    .line 840
    if-eqz v0, :cond_2f

    .line 841
    .line 842
    invoke-virtual {v1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 843
    .line 844
    .line 845
    move-result-object v0

    .line 846
    check-cast v0, Landroid/view/ViewGroup;

    .line 847
    .line 848
    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 849
    .line 850
    .line 851
    :cond_2f
    iget-object v0, v1, LD3/s;->u:Landroid/view/ViewGroup;

    .line 852
    .line 853
    new-instance v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 854
    .line 855
    const/4 v3, -0x1

    .line 856
    invoke-direct {v2, v3, v3}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    .line 857
    .line 858
    .line 859
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewGroup;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 860
    .line 861
    .line 862
    invoke-virtual {v1}, Landroid/view/View;->bringToFront()V

    .line 863
    .line 864
    .line 865
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 866
    .line 867
    const/4 v2, 0x2

    .line 868
    if-eqz v0, :cond_30

    .line 869
    .line 870
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 871
    .line 872
    if-eqz v0, :cond_30

    .line 873
    .line 874
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 875
    .line 876
    if-nez v0, :cond_31

    .line 877
    .line 878
    :cond_30
    :goto_10
    const/16 p2, 0x0

    .line 879
    .line 880
    goto/16 :goto_1d

    .line 881
    .line 882
    :cond_31
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 883
    .line 884
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getBlurGlassWallpaper()Landroid/graphics/Bitmap;

    .line 885
    .line 886
    .line 887
    move-result-object v13

    .line 888
    iget-object v0, v1, LD3/s;->n:Landroid/view/View;

    .line 889
    .line 890
    if-eqz v0, :cond_32

    .line 891
    .line 892
    new-array v3, v2, [Landroid/view/View;

    .line 893
    .line 894
    aput-object v1, v3, v9

    .line 895
    .line 896
    aput-object v0, v3, v7

    .line 897
    .line 898
    goto :goto_11

    .line 899
    :cond_32
    new-array v3, v7, [Landroid/view/View;

    .line 900
    .line 901
    aput-object v1, v3, v9

    .line 902
    .line 903
    :goto_11
    invoke-virtual {v1}, LD3/s;->l()Z

    .line 904
    .line 905
    .line 906
    move-result v0

    .line 907
    if-eqz v0, :cond_33

    .line 908
    .line 909
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 910
    .line 911
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 912
    .line 913
    if-eqz v0, :cond_33

    .line 914
    .line 915
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 916
    .line 917
    .line 918
    move-result v0

    .line 919
    if-lez v0, :cond_33

    .line 920
    .line 921
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 922
    .line 923
    iget-object v0, v0, Lcom/anagh/openliquid/internal/Launcher;->leftPage:Lo3/d;

    .line 924
    .line 925
    goto :goto_12

    .line 926
    :cond_33
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 927
    .line 928
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getDragLayer()Lcom/anagh/openliquid/internal/DragLayer;

    .line 929
    .line 930
    .line 931
    move-result-object v0

    .line 932
    :goto_12
    iget-object v12, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 933
    .line 934
    iget-object v4, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 935
    .line 936
    invoke-virtual {v4}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    .line 937
    .line 938
    .line 939
    sget-object v4, Lm3/l;->a:Ljava/util/concurrent/ExecutorService;

    .line 940
    .line 941
    if-nez v12, :cond_34

    .line 942
    .line 943
    goto :goto_10

    .line 944
    :cond_34
    if-eqz v0, :cond_35

    .line 945
    .line 946
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 947
    .line 948
    .line 949
    move-result v4

    .line 950
    if-lez v4, :cond_35

    .line 951
    .line 952
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 953
    .line 954
    .line 955
    move-result v4

    .line 956
    move/from16 v17, v4

    .line 957
    .line 958
    goto :goto_13

    .line 959
    :cond_35
    const/16 v17, 0x0

    .line 960
    .line 961
    :goto_13
    if-eqz v0, :cond_36

    .line 962
    .line 963
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 964
    .line 965
    .line 966
    move-result v4

    .line 967
    if-lez v4, :cond_36

    .line 968
    .line 969
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 970
    .line 971
    .line 972
    move-result v4

    .line 973
    move/from16 v18, v4

    .line 974
    .line 975
    goto :goto_14

    .line 976
    :cond_36
    const/16 v18, 0x0

    .line 977
    .line 978
    :goto_14
    if-eqz v13, :cond_37

    .line 979
    .line 980
    invoke-virtual {v13}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 981
    .line 982
    .line 983
    move-result v4

    .line 984
    if-nez v4, :cond_37

    .line 985
    .line 986
    const/4 v15, 0x0

    .line 987
    const/16 v16, 0x0

    .line 988
    .line 989
    const/4 v14, 0x0

    .line 990
    invoke-virtual/range {v12 .. v18}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->R(Landroid/graphics/Bitmap;IIZII)V

    .line 991
    .line 992
    .line 993
    :cond_37
    if-eqz v0, :cond_30

    .line 994
    .line 995
    if-lez v17, :cond_30

    .line 996
    .line 997
    if-gtz v18, :cond_38

    .line 998
    .line 999
    goto :goto_10

    .line 1000
    :cond_38
    div-int/lit8 v4, v17, 0x4

    .line 1001
    .line 1002
    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    .line 1003
    .line 1004
    .line 1005
    move-result v15

    .line 1006
    div-int/lit8 v4, v18, 0x4

    .line 1007
    .line 1008
    invoke-static {v7, v4}, Ljava/lang/Math;->max(II)I

    .line 1009
    .line 1010
    .line 1011
    move-result v4

    .line 1012
    new-instance v5, Ljava/lang/ref/WeakReference;

    .line 1013
    .line 1014
    invoke-direct {v5, v12}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    .line 1015
    .line 1016
    .line 1017
    array-length v12, v3

    .line 1018
    if-lez v12, :cond_3a

    .line 1019
    .line 1020
    array-length v12, v3

    .line 1021
    new-array v12, v12, [I

    .line 1022
    .line 1023
    const/4 v14, 0x0

    .line 1024
    :goto_15
    array-length v8, v3

    .line 1025
    if-ge v14, v8, :cond_3b

    .line 1026
    .line 1027
    aget-object v8, v3, v14

    .line 1028
    .line 1029
    if-eqz v8, :cond_39

    .line 1030
    .line 1031
    invoke-virtual {v8}, Landroid/view/View;->getVisibility()I

    .line 1032
    .line 1033
    .line 1034
    move-result v16

    .line 1035
    aput v16, v12, v14

    .line 1036
    .line 1037
    invoke-virtual {v8, v6}, Landroid/view/View;->setVisibility(I)V

    .line 1038
    .line 1039
    .line 1040
    :cond_39
    add-int/2addr v14, v7

    .line 1041
    goto :goto_15

    .line 1042
    :cond_3a
    const/4 v12, 0x0

    .line 1043
    :cond_3b
    :try_start_1
    sget-object v8, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    .line 1044
    .line 1045
    invoke-static {v15, v4, v8}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    .line 1046
    .line 1047
    .line 1048
    move-result-object v8
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 1049
    :try_start_2
    new-instance v14, Landroid/graphics/Canvas;

    .line 1050
    .line 1051
    invoke-direct {v14, v8}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 1052
    .line 1053
    .line 1054
    const/16 p2, 0x0

    .line 1055
    .line 1056
    int-to-float v9, v15

    .line 1057
    :try_start_3
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    .line 1058
    .line 1059
    .line 1060
    move-result v6

    .line 1061
    int-to-float v6, v6

    .line 1062
    div-float/2addr v9, v6

    .line 1063
    int-to-float v6, v4

    .line 1064
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 1065
    .line 1066
    .line 1067
    move-result v10

    .line 1068
    int-to-float v10, v10

    .line 1069
    div-float/2addr v6, v10

    .line 1070
    invoke-virtual {v14, v9, v6}, Landroid/graphics/Canvas;->scale(FF)V

    .line 1071
    .line 1072
    .line 1073
    invoke-virtual {v0, v14}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 1074
    .line 1075
    .line 1076
    if-eqz v12, :cond_3d

    .line 1077
    .line 1078
    const/4 v0, 0x0

    .line 1079
    :goto_16
    array-length v6, v3

    .line 1080
    if-ge v0, v6, :cond_3d

    .line 1081
    .line 1082
    aget-object v6, v3, v0

    .line 1083
    .line 1084
    if-eqz v6, :cond_3c

    .line 1085
    .line 1086
    aget v9, v12, v0

    .line 1087
    .line 1088
    invoke-virtual {v6, v9}, Landroid/view/View;->setVisibility(I)V

    .line 1089
    .line 1090
    .line 1091
    :cond_3c
    add-int/2addr v0, v7

    .line 1092
    goto :goto_16

    .line 1093
    :cond_3d
    move-object v14, v8

    .line 1094
    goto :goto_1c

    .line 1095
    :catchall_0
    :goto_17
    nop

    .line 1096
    goto :goto_18

    .line 1097
    :catchall_1
    const/16 p2, 0x0

    .line 1098
    .line 1099
    goto :goto_17

    .line 1100
    :catchall_2
    const/16 p2, 0x0

    .line 1101
    .line 1102
    nop

    .line 1103
    const/4 v8, 0x0

    .line 1104
    :goto_18
    if-eqz v8, :cond_40

    .line 1105
    .line 1106
    :try_start_4
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->isRecycled()Z

    .line 1107
    .line 1108
    .line 1109
    move-result v0

    .line 1110
    if-nez v0, :cond_40

    .line 1111
    .line 1112
    invoke-virtual {v8}, Landroid/graphics/Bitmap;->recycle()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 1113
    .line 1114
    .line 1115
    const/4 v8, 0x0

    .line 1116
    goto :goto_1a

    .line 1117
    :catchall_3
    move-exception v0

    .line 1118
    if-eqz v12, :cond_3f

    .line 1119
    .line 1120
    const/4 v9, 0x0

    .line 1121
    :goto_19
    array-length v2, v3

    .line 1122
    if-ge v9, v2, :cond_3f

    .line 1123
    .line 1124
    aget-object v2, v3, v9

    .line 1125
    .line 1126
    if-eqz v2, :cond_3e

    .line 1127
    .line 1128
    aget v4, v12, v9

    .line 1129
    .line 1130
    invoke-virtual {v2, v4}, Landroid/view/View;->setVisibility(I)V

    .line 1131
    .line 1132
    .line 1133
    :cond_3e
    add-int/2addr v9, v7

    .line 1134
    goto :goto_19

    .line 1135
    :cond_3f
    throw v0

    .line 1136
    :cond_40
    :goto_1a
    if-eqz v12, :cond_3d

    .line 1137
    .line 1138
    const/4 v0, 0x0

    .line 1139
    :goto_1b
    array-length v6, v3

    .line 1140
    if-ge v0, v6, :cond_3d

    .line 1141
    .line 1142
    aget-object v6, v3, v0

    .line 1143
    .line 1144
    if-eqz v6, :cond_41

    .line 1145
    .line 1146
    aget v9, v12, v0

    .line 1147
    .line 1148
    invoke-virtual {v6, v9}, Landroid/view/View;->setVisibility(I)V

    .line 1149
    .line 1150
    .line 1151
    :cond_41
    add-int/2addr v0, v7

    .line 1152
    goto :goto_1b

    .line 1153
    :goto_1c
    if-nez v14, :cond_42

    .line 1154
    .line 1155
    goto :goto_1d

    .line 1156
    :cond_42
    new-instance v12, Lm3/f;

    .line 1157
    .line 1158
    move/from16 v16, v4

    .line 1159
    .line 1160
    move/from16 v19, v18

    .line 1161
    .line 1162
    move/from16 v18, v17

    .line 1163
    .line 1164
    move-object/from16 v17, v5

    .line 1165
    .line 1166
    invoke-direct/range {v12 .. v19}, Lm3/f;-><init>(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;IILjava/lang/ref/WeakReference;II)V

    .line 1167
    .line 1168
    .line 1169
    sget-object v0, Lm3/l;->a:Ljava/util/concurrent/ExecutorService;

    .line 1170
    .line 1171
    invoke-interface {v0, v12}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 1172
    .line 1173
    .line 1174
    :goto_1d
    iget-object v0, v1, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 1175
    .line 1176
    if-eqz v0, :cond_50

    .line 1177
    .line 1178
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1179
    .line 1180
    if-nez v0, :cond_43

    .line 1181
    .line 1182
    goto/16 :goto_20

    .line 1183
    .line 1184
    :cond_43
    iget-object v0, v1, LD3/s;->H:Lw3/F;

    .line 1185
    .line 1186
    if-eqz v0, :cond_44

    .line 1187
    .line 1188
    iget-object v3, v1, LD3/s;->n:Landroid/view/View;

    .line 1189
    .line 1190
    iput-object v3, v0, Lw3/F;->c:Landroid/view/View;

    .line 1191
    .line 1192
    :cond_44
    invoke-virtual {v1}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 1193
    .line 1194
    .line 1195
    move-result-object v0

    .line 1196
    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 1197
    .line 1198
    .line 1199
    move-result-object v0

    .line 1200
    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    .line 1201
    .line 1202
    const v3, 0x463b8000    # 12000.0f

    .line 1203
    .line 1204
    .line 1205
    mul-float v3, v3, v0

    .line 1206
    .line 1207
    iget-object v4, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1208
    .line 1209
    invoke-virtual {v4, v3}, Landroid/view/View;->setCameraDistance(F)V

    .line 1210
    .line 1211
    .line 1212
    invoke-direct {v1}, LD3/s;->getActiveFrontFlipWidget()Landroid/view/View;

    .line 1213
    .line 1214
    .line 1215
    move-result-object v4

    .line 1216
    if-eqz v4, :cond_45

    .line 1217
    .line 1218
    invoke-virtual {v4, v3}, Landroid/view/View;->setCameraDistance(F)V

    .line 1219
    .line 1220
    .line 1221
    :cond_45
    invoke-direct {v1}, LD3/s;->getActivePreviewWidget()Landroid/view/View;

    .line 1222
    .line 1223
    .line 1224
    move-result-object v3

    .line 1225
    invoke-direct {v1}, LD3/s;->getActiveSourceWidget()Landroid/view/View;

    .line 1226
    .line 1227
    .line 1228
    move-result-object v5

    .line 1229
    if-eqz v5, :cond_46

    .line 1230
    .line 1231
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 1232
    .line 1233
    .line 1234
    move-result v6

    .line 1235
    if-lez v6, :cond_46

    .line 1236
    .line 1237
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 1238
    .line 1239
    .line 1240
    move-result v6

    .line 1241
    if-gtz v6, :cond_47

    .line 1242
    .line 1243
    :cond_46
    iget-object v5, v1, LD3/s;->n:Landroid/view/View;

    .line 1244
    .line 1245
    :cond_47
    const/high16 v6, 0x3f000000    # 0.5f

    .line 1246
    .line 1247
    if-eqz v5, :cond_4d

    .line 1248
    .line 1249
    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    .line 1250
    .line 1251
    .line 1252
    move-result v8

    .line 1253
    if-lez v8, :cond_4d

    .line 1254
    .line 1255
    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    .line 1256
    .line 1257
    .line 1258
    move-result v8

    .line 1259
    if-lez v8, :cond_4d

    .line 1260
    .line 1261
    new-array v8, v2, [I

    .line 1262
    .line 1263
    const/high16 v9, 0x3f000000    # 0.5f

    .line 1264
    .line 1265
    new-array v6, v2, [I

    .line 1266
    .line 1267
    invoke-virtual {v1, v5, v8, v6}, LD3/s;->e(Landroid/view/View;[I[I)V

    .line 1268
    .line 1269
    .line 1270
    aget v2, v6, p2

    .line 1271
    .line 1272
    iput v2, v1, LD3/s;->N:I

    .line 1273
    .line 1274
    aget v2, v6, v7

    .line 1275
    .line 1276
    iput v2, v1, LD3/s;->O:I

    .line 1277
    .line 1278
    aget v2, v8, p2

    .line 1279
    .line 1280
    iget-object v10, v1, LD3/s;->k:[I

    .line 1281
    .line 1282
    aput v2, v10, p2

    .line 1283
    .line 1284
    aget v2, v8, v7

    .line 1285
    .line 1286
    aput v2, v10, v7

    .line 1287
    .line 1288
    aget v2, v8, p2

    .line 1289
    .line 1290
    aget v10, v8, v7

    .line 1291
    .line 1292
    iget-boolean v12, v1, LD3/s;->s:Z

    .line 1293
    .line 1294
    if-eqz v12, :cond_48

    .line 1295
    .line 1296
    iget-object v12, v1, LD3/s;->r:Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;

    .line 1297
    .line 1298
    if-eqz v12, :cond_49

    .line 1299
    .line 1300
    iget-object v13, v12, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->s:[I

    .line 1301
    .line 1302
    aput v2, v13, p2

    .line 1303
    .line 1304
    aput v10, v13, v7

    .line 1305
    .line 1306
    iput-boolean v7, v12, Lcom/anagh/openliquid/internal/widget/view/AnalogClockView;->t:Z

    .line 1307
    .line 1308
    goto :goto_1e

    .line 1309
    :cond_48
    iget-object v12, v1, LD3/s;->q:Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;

    .line 1310
    .line 1311
    if-eqz v12, :cond_49

    .line 1312
    .line 1313
    iget-object v13, v12, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->s:[I

    .line 1314
    .line 1315
    aput v2, v13, p2

    .line 1316
    .line 1317
    aput v10, v13, v7

    .line 1318
    .line 1319
    iput-boolean v7, v12, Lcom/anagh/openliquid/internal/widget/view/DigitalClockView;->t:Z

    .line 1320
    .line 1321
    :cond_49
    :goto_1e
    if-eqz v4, :cond_4c

    .line 1322
    .line 1323
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 1324
    .line 1325
    .line 1326
    move-result-object v2

    .line 1327
    check-cast v2, Landroid/widget/FrameLayout$LayoutParams;

    .line 1328
    .line 1329
    iget v7, v2, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 1330
    .line 1331
    iget v10, v1, LD3/s;->N:I

    .line 1332
    .line 1333
    const/16 v12, 0x11

    .line 1334
    .line 1335
    if-ne v7, v10, :cond_4a

    .line 1336
    .line 1337
    iget v7, v2, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 1338
    .line 1339
    iget v13, v1, LD3/s;->O:I

    .line 1340
    .line 1341
    if-ne v7, v13, :cond_4a

    .line 1342
    .line 1343
    iget v7, v2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 1344
    .line 1345
    if-eq v7, v12, :cond_4b

    .line 1346
    .line 1347
    :cond_4a
    iput v10, v2, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 1348
    .line 1349
    iget v7, v1, LD3/s;->O:I

    .line 1350
    .line 1351
    iput v7, v2, Landroid/widget/FrameLayout$LayoutParams;->height:I

    .line 1352
    .line 1353
    iput v12, v2, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 1354
    .line 1355
    invoke-virtual {v4, v2}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 1356
    .line 1357
    .line 1358
    :cond_4b
    iget v2, v1, LD3/s;->N:I

    .line 1359
    .line 1360
    int-to-float v2, v2

    .line 1361
    mul-float v2, v2, v9

    .line 1362
    .line 1363
    invoke-virtual {v4, v2}, Landroid/view/View;->setPivotX(F)V

    .line 1364
    .line 1365
    .line 1366
    iget v2, v1, LD3/s;->O:I

    .line 1367
    .line 1368
    int-to-float v2, v2

    .line 1369
    mul-float v2, v2, v9

    .line 1370
    .line 1371
    invoke-virtual {v4, v2}, Landroid/view/View;->setPivotY(F)V

    .line 1372
    .line 1373
    .line 1374
    invoke-virtual {v4, v11}, Landroid/view/View;->setTranslationX(F)V

    .line 1375
    .line 1376
    .line 1377
    invoke-virtual {v4, v11}, Landroid/view/View;->setTranslationY(F)V

    .line 1378
    .line 1379
    .line 1380
    const/high16 v2, 0x3f800000    # 1.0f

    .line 1381
    .line 1382
    invoke-virtual {v4, v2}, Landroid/view/View;->setScaleX(F)V

    .line 1383
    .line 1384
    .line 1385
    invoke-virtual {v4, v2}, Landroid/view/View;->setScaleY(F)V

    .line 1386
    .line 1387
    .line 1388
    invoke-virtual {v4, v11}, Landroid/view/View;->setRotationY(F)V

    .line 1389
    .line 1390
    .line 1391
    const/4 v7, 0x4

    .line 1392
    invoke-virtual {v4, v7}, Landroid/view/View;->setVisibility(I)V

    .line 1393
    .line 1394
    .line 1395
    goto :goto_1f

    .line 1396
    :cond_4c
    const/high16 v2, 0x3f800000    # 1.0f

    .line 1397
    .line 1398
    :goto_1f
    iget-object v7, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1399
    .line 1400
    invoke-virtual {v7, v11}, Landroid/view/View;->setTranslationX(F)V

    .line 1401
    .line 1402
    .line 1403
    iget-object v7, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1404
    .line 1405
    invoke-virtual {v7, v11}, Landroid/view/View;->setTranslationY(F)V

    .line 1406
    .line 1407
    .line 1408
    iget-object v7, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1409
    .line 1410
    invoke-virtual {v7, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleX(F)V

    .line 1411
    .line 1412
    .line 1413
    iget-object v7, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1414
    .line 1415
    invoke-virtual {v7, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setScaleY(F)V

    .line 1416
    .line 1417
    .line 1418
    iget-object v2, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1419
    .line 1420
    invoke-virtual {v2, v11}, Landroid/view/View;->setRotationY(F)V

    .line 1421
    .line 1422
    .line 1423
    iget-object v2, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1424
    .line 1425
    const/4 v7, 0x4

    .line 1426
    invoke-virtual {v2, v7}, Landroid/view/View;->setVisibility(I)V

    .line 1427
    .line 1428
    .line 1429
    const/4 v10, 0x0

    .line 1430
    invoke-virtual {v1, v10}, Landroid/view/View;->setBackgroundColor(I)V

    .line 1431
    .line 1432
    .line 1433
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 1434
    .line 1435
    .line 1436
    move-result-object v9

    .line 1437
    move v2, v0

    .line 1438
    new-instance v0, LD3/o;

    .line 1439
    .line 1440
    move-object v7, v3

    .line 1441
    move-object v3, v4

    .line 1442
    move-object v4, v5

    .line 1443
    move-object v5, v8

    .line 1444
    invoke-direct/range {v0 .. v7}, LD3/o;-><init>(LD3/s;FLandroid/view/View;Landroid/view/View;[I[ILandroid/view/View;)V

    .line 1445
    .line 1446
    .line 1447
    invoke-virtual {v9, v0}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    .line 1448
    .line 1449
    .line 1450
    goto :goto_20

    .line 1451
    :cond_4d
    const/high16 v9, 0x3f000000    # 0.5f

    .line 1452
    .line 1453
    const/4 v10, 0x0

    .line 1454
    iput v10, v1, LD3/s;->N:I

    .line 1455
    .line 1456
    iput v10, v1, LD3/s;->O:I

    .line 1457
    .line 1458
    iget-object v0, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1459
    .line 1460
    if-eqz v0, :cond_4e

    .line 1461
    .line 1462
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 1463
    .line 1464
    .line 1465
    move-result v0

    .line 1466
    if-eqz v0, :cond_4e

    .line 1467
    .line 1468
    new-array v0, v2, [I

    .line 1469
    .line 1470
    iget-object v2, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1471
    .line 1472
    invoke-virtual {v2, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 1473
    .line 1474
    .line 1475
    iget-object v2, v1, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 1476
    .line 1477
    aget v3, v0, v10

    .line 1478
    .line 1479
    aget v0, v0, v7

    .line 1480
    .line 1481
    invoke-virtual {v2, v3, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->S(II)V

    .line 1482
    .line 1483
    .line 1484
    :cond_4e
    iget-object v0, v1, LD3/s;->H:Lw3/F;

    .line 1485
    .line 1486
    if-eqz v0, :cond_4f

    .line 1487
    .line 1488
    iget-object v2, v1, LD3/s;->n:Landroid/view/View;

    .line 1489
    .line 1490
    iput-object v2, v0, Lw3/F;->c:Landroid/view/View;

    .line 1491
    .line 1492
    invoke-virtual {v0, v7}, Lw3/F;->j(Z)V

    .line 1493
    .line 1494
    .line 1495
    :cond_4f
    invoke-virtual {v1, v9}, LD3/s;->b(F)V

    .line 1496
    .line 1497
    .line 1498
    sget-object v5, LD3/s;->o0:Landroid/view/animation/PathInterpolator;

    .line 1499
    .line 1500
    new-instance v6, LD3/e;

    .line 1501
    .line 1502
    invoke-direct {v6, v1, v7}, LD3/e;-><init>(LD3/s;I)V

    .line 1503
    .line 1504
    .line 1505
    const/high16 v2, 0x3f800000    # 1.0f

    .line 1506
    .line 1507
    const-wide/16 v3, 0x21a

    .line 1508
    .line 1509
    invoke-virtual/range {v1 .. v6}, LD3/s;->a(FJLandroid/view/animation/PathInterpolator;Ljava/lang/Runnable;)V

    .line 1510
    .line 1511
    .line 1512
    :cond_50
    :goto_20
    return-void

    .line 1513
    :catchall_4
    move-exception v0

    .line 1514
    const/4 v10, 0x0

    .line 1515
    iput-boolean v10, v1, LD3/s;->c0:Z

    .line 1516
    .line 1517
    throw v0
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

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LD3/s;->G:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget-object v0, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 6
    .line 7
    if-eqz v0, :cond_0

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onInterceptTouchEvent(Landroid/view/MotionEvent;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    return p1

    .line 21
    :cond_1
    :goto_0
    const/4 p1, 0x1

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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 10

    .line 1
    iget-boolean v0, p0, LD3/s;->G:Z

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_6

    .line 5
    .line 6
    iget-object v0, p0, LD3/s;->F:Landroid/animation/ValueAnimator;

    .line 7
    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    goto/16 :goto_0

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    const/4 v3, 0x0

    .line 31
    if-eqz p1, :cond_5

    .line 32
    .line 33
    const/4 v4, 0x2

    .line 34
    if-eq p1, v1, :cond_3

    .line 35
    .line 36
    if-eq p1, v4, :cond_2

    .line 37
    .line 38
    const/4 v0, 0x3

    .line 39
    if-eq p1, v0, :cond_1

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_1
    iput-boolean v3, p0, LD3/s;->U:Z

    .line 43
    .line 44
    return v1

    .line 45
    :cond_2
    iget p1, p0, LD3/s;->S:F

    .line 46
    .line 47
    sub-float/2addr v0, p1

    .line 48
    iget p1, p0, LD3/s;->T:F

    .line 49
    .line 50
    sub-float/2addr v2, p1

    .line 51
    float-to-double v3, v0

    .line 52
    float-to-double v5, v2

    .line 53
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->hypot(DD)D

    .line 54
    .line 55
    .line 56
    move-result-wide v2

    .line 57
    iget p1, p0, LD3/s;->V:I

    .line 58
    .line 59
    int-to-double v4, p1

    .line 60
    cmpl-double p1, v2, v4

    .line 61
    .line 62
    if-lez p1, :cond_6

    .line 63
    .line 64
    iput-boolean v1, p0, LD3/s;->U:Z

    .line 65
    .line 66
    return v1

    .line 67
    :cond_3
    iget-boolean p1, p0, LD3/s;->U:Z

    .line 68
    .line 69
    if-nez p1, :cond_4

    .line 70
    .line 71
    iget-object p1, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 72
    .line 73
    if-eqz p1, :cond_4

    .line 74
    .line 75
    new-array v5, v4, [I

    .line 76
    .line 77
    invoke-virtual {p1, v5}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 78
    .line 79
    .line 80
    new-instance p1, Landroid/graphics/Rect;

    .line 81
    .line 82
    aget v6, v5, v3

    .line 83
    .line 84
    aget v7, v5, v1

    .line 85
    .line 86
    iget-object v8, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 87
    .line 88
    invoke-virtual {v8}, Landroid/view/View;->getWidth()I

    .line 89
    .line 90
    .line 91
    move-result v8

    .line 92
    add-int/2addr v8, v6

    .line 93
    aget v5, v5, v1

    .line 94
    .line 95
    iget-object v9, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 96
    .line 97
    invoke-virtual {v9}, Landroid/view/View;->getHeight()I

    .line 98
    .line 99
    .line 100
    move-result v9

    .line 101
    add-int/2addr v9, v5

    .line 102
    invoke-direct {p1, v6, v7, v8, v9}, Landroid/graphics/Rect;-><init>(IIII)V

    .line 103
    .line 104
    .line 105
    new-array v4, v4, [I

    .line 106
    .line 107
    invoke-virtual {p0, v4}, Landroid/view/View;->getLocationOnScreen([I)V

    .line 108
    .line 109
    .line 110
    float-to-int v0, v0

    .line 111
    aget v5, v4, v3

    .line 112
    .line 113
    add-int/2addr v0, v5

    .line 114
    float-to-int v2, v2

    .line 115
    aget v4, v4, v1

    .line 116
    .line 117
    add-int/2addr v2, v4

    .line 118
    invoke-virtual {p1, v0, v2}, Landroid/graphics/Rect;->contains(II)Z

    .line 119
    .line 120
    .line 121
    move-result p1

    .line 122
    if-nez p1, :cond_4

    .line 123
    .line 124
    invoke-virtual {p0}, LD3/s;->g()V

    .line 125
    .line 126
    .line 127
    return v1

    .line 128
    :cond_4
    iput-boolean v3, p0, LD3/s;->U:Z

    .line 129
    .line 130
    return v1

    .line 131
    :cond_5
    iput v0, p0, LD3/s;->S:F

    .line 132
    .line 133
    iput v2, p0, LD3/s;->T:F

    .line 134
    .line 135
    iput-boolean v3, p0, LD3/s;->U:Z

    .line 136
    .line 137
    :cond_6
    :goto_0
    return v1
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

.method public final p()V
    .locals 5

    .line 1
    iget v0, p0, LD3/s;->C:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    iget-object v3, p0, LD3/s;->m:Lcom/anagh/openliquid/internal/Launcher;

    .line 11
    .line 12
    if-eqz v3, :cond_1

    .line 13
    .line 14
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 15
    .line 16
    if-eqz v3, :cond_1

    .line 17
    .line 18
    const/4 v3, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    const/4 v3, 0x0

    .line 21
    :goto_1
    iget-object v4, p0, LD3/s;->v:Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 22
    .line 23
    if-eqz v4, :cond_2

    .line 24
    .line 25
    invoke-virtual {v4, v3}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 26
    .line 27
    .line 28
    :cond_2
    iget-object v3, p0, LD3/s;->x:Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;

    .line 29
    .line 30
    if-eqz v3, :cond_4

    .line 31
    .line 32
    iget-boolean v4, p0, LD3/s;->s:Z

    .line 33
    .line 34
    if-nez v4, :cond_3

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    const/4 v4, 0x1

    .line 39
    goto :goto_2

    .line 40
    :cond_3
    const/4 v4, 0x0

    .line 41
    :goto_2
    invoke-virtual {v3, v4}, Lcom/anagh/openliquid/internal/leftpage/widgets/DigitalClockWidget_2x2;->setLiquidGlassEnabled(Z)V

    .line 42
    .line 43
    .line 44
    :cond_4
    iget-object v3, p0, LD3/s;->y:Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;

    .line 45
    .line 46
    if-eqz v3, :cond_6

    .line 47
    .line 48
    iget-boolean v4, p0, LD3/s;->s:Z

    .line 49
    .line 50
    if-eqz v4, :cond_5

    .line 51
    .line 52
    if-eqz v0, :cond_5

    .line 53
    .line 54
    const/4 v1, 0x1

    .line 55
    :cond_5
    invoke-virtual {v3, v1}, Lcom/anagh/openliquid/internal/leftpage/widgets/AnalogClockWidget_2x2;->setLiquidGlassEnabled(Z)V

    .line 56
    .line 57
    .line 58
    :cond_6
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
