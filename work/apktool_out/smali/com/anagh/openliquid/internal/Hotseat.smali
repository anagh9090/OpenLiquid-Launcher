.class public Lcom/anagh/openliquid/internal/Hotseat;
.super Lcom/anagh/openliquid/internal/core/LiquidGlassView;
.source "SourceFile"

# interfaces
.implements Lcom/anagh/openliquid/internal/X2;
.implements Lcom/anagh/openliquid/internal/d1;


# static fields
.field public static final i1:Landroid/view/animation/PathInterpolator;


# instance fields
.field public final P0:Landroid/graphics/RectF;

.field public final Q0:Landroid/graphics/Rect;

.field public R0:Z

.field public final S0:Lcom/anagh/openliquid/internal/b0;

.field public T0:Lcom/anagh/openliquid/internal/CellLayout;

.field public final U0:Lcom/anagh/openliquid/internal/Launcher;

.field public V0:Z

.field public W0:Z

.field public X0:Z

.field public Y0:I

.field public Z0:Ll3/a;

.field public final a1:Landroid/graphics/Rect;

.field public final b1:I

.field public final c1:F

.field public d1:I

.field public e1:F

.field public f1:F

.field public g1:Landroid/animation/ValueAnimator;

.field public h1:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Landroid/view/animation/PathInterpolator;

    .line 2
    .line 3
    const/high16 v1, 0x3f800000    # 1.0f

    .line 4
    .line 5
    const v2, 0x3eb851ec    # 0.36f

    .line 6
    .line 7
    .line 8
    const v3, 0x3e6147ae    # 0.22f

    .line 9
    .line 10
    .line 11
    invoke-direct {v0, v3, v1, v2, v1}, Landroid/view/animation/PathInterpolator;-><init>(FFFF)V

    .line 12
    .line 13
    .line 14
    sput-object v0, Lcom/anagh/openliquid/internal/Hotseat;->i1:Landroid/view/animation/PathInterpolator;

    .line 15
    .line 16
    return-void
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
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    new-instance p2, Landroid/graphics/RectF;

    .line 6
    .line 7
    invoke-direct {p2}, Landroid/graphics/RectF;-><init>()V

    .line 8
    .line 9
    .line 10
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 11
    .line 12
    new-instance p2, Landroid/graphics/Rect;

    .line 13
    .line 14
    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    .line 15
    .line 16
    .line 17
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->Q0:Landroid/graphics/Rect;

    .line 18
    .line 19
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->R0:Z

    .line 20
    .line 21
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 22
    .line 23
    new-instance p2, Landroid/graphics/Rect;

    .line 24
    .line 25
    invoke-direct {p2}, Landroid/graphics/Rect;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->a1:Landroid/graphics/Rect;

    .line 29
    .line 30
    const/high16 p2, -0x40800000    # -1.0f

    .line 31
    .line 32
    iput p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->e1:F

    .line 33
    .line 34
    iput p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->f1:F

    .line 35
    .line 36
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->h1:Z

    .line 37
    .line 38
    check-cast p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 39
    .line 40
    iput-object p1, p0, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 41
    .line 42
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getDeviceProfile()Lcom/anagh/openliquid/internal/b0;

    .line 43
    .line 44
    .line 45
    move-result-object p2

    .line 46
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->S0:Lcom/anagh/openliquid/internal/b0;

    .line 47
    .line 48
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/b0;->e()I

    .line 49
    .line 50
    .line 51
    move-result p2

    .line 52
    iput p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->b1:I

    .line 53
    .line 54
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getTinyDB()Lw3/k0;

    .line 55
    .line 56
    .line 57
    move-result-object p2

    .line 58
    const-string v1, "iphone_8_style"

    .line 59
    .line 60
    invoke-virtual {p2, v1}, Lw3/k0;->b(Ljava/lang/String;)Z

    .line 61
    .line 62
    .line 63
    move-result p2

    .line 64
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->V0:Z

    .line 65
    .line 66
    sget-object p2, Lw3/P;->b:Lw3/O;

    .line 67
    .line 68
    iget-boolean p2, p2, Lw3/O;->f:Z

    .line 69
    .line 70
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->W0:Z

    .line 71
    .line 72
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 73
    .line 74
    .line 75
    move-result-object p2

    .line 76
    const v1, 0x7f07012f

    .line 77
    .line 78
    .line 79
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getDimension(I)F

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    iput p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->c1:F

    .line 84
    .line 85
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->o0()F

    .line 86
    .line 87
    .line 88
    move-result v1

    .line 89
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/Hotseat;->W0:Z

    .line 90
    .line 91
    if-eqz v2, :cond_0

    .line 92
    .line 93
    const/16 p1, 0x8

    .line 94
    .line 95
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    .line 96
    .line 97
    .line 98
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 99
    .line 100
    .line 101
    return-void

    .line 102
    :cond_0
    invoke-static {}, Lcom/anagh/openliquid/internal/Hotseat;->l0()Z

    .line 103
    .line 104
    .line 105
    move-result v2

    .line 106
    if-eqz v2, :cond_2

    .line 107
    .line 108
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->V0:Z

    .line 109
    .line 110
    if-eqz v0, :cond_1

    .line 111
    .line 112
    const/4 v0, 0x0

    .line 113
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadius(F)V

    .line 114
    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_1
    const v0, 0x3f4ccccd    # 0.8f

    .line 118
    .line 119
    .line 120
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadiusFraction(F)V

    .line 121
    .line 122
    .line 123
    :goto_0
    const v0, 0x3e6147ae    # 0.22f

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionHeightFraction(F)V

    .line 127
    .line 128
    .line 129
    const v0, 0x3e75c28f    # 0.24f

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionAmountFraction(F)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setStrokeWidthPx(F)V

    .line 136
    .line 137
    .line 138
    sget p2, Lw3/P;->c:F

    .line 139
    .line 140
    invoke-virtual {p0, p2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setHighlightAngle(F)V

    .line 141
    .line 142
    .line 143
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 144
    .line 145
    .line 146
    move-result-object p2

    .line 147
    if-eqz p2, :cond_3

    .line 148
    .line 149
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 150
    .line 151
    .line 152
    move-result-object p1

    .line 153
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 154
    .line 155
    .line 156
    return-void

    .line 157
    :cond_2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 161
    .line 162
    .line 163
    move-result-object p2

    .line 164
    if-eqz p2, :cond_3

    .line 165
    .line 166
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 167
    .line 168
    .line 169
    move-result-object p1

    .line 170
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 171
    .line 172
    .line 173
    new-instance p2, Ll3/a;

    .line 174
    .line 175
    const/4 v0, 0x1

    .line 176
    invoke-direct {p2, p1, v1, v0}, Ll3/a;-><init>(Ll3/f;FI)V

    .line 177
    .line 178
    .line 179
    iput-object p2, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 180
    .line 181
    :cond_3
    return-void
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

.method public static l0()Z
    .locals 1

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    sget-object v0, Lw3/P;->b:Lw3/O;

    .line 6
    .line 7
    iget v0, v0, Lw3/O;->j:I

    .line 8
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


# virtual methods
.method public final D(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    const-string p1, "container"

    .line 2
    .line 3
    const-string v0, "hotseat"

    .line 4
    .line 5
    invoke-virtual {p2, p1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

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

.method public getGlassHeight()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    float-to-int v0, v0

    .line 19
    return v0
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

.method public getGlassLeft()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iget v0, v0, Landroid/graphics/RectF;->left:F

    .line 12
    .line 13
    return v0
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

.method public getGlassTop()F
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    return v0

    .line 11
    :cond_0
    iget v0, v0, Landroid/graphics/RectF;->top:F

    .line 12
    .line 13
    return v0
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

.method public getGlassWidth()I
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    return v0

    .line 14
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    float-to-int v0, v0

    .line 19
    return v0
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

.method public getInsetBottom()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->Q0:Landroid/graphics/Rect;

    .line 2
    .line 3
    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    .line 4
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

.method public getLayout()Lcom/anagh/openliquid/internal/CellLayout;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 11
    .line 12
    return-object v0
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

.method public getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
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

.method public final i0()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->S0:Lcom/anagh/openliquid/internal/b0;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    goto/16 :goto_1

    .line 6
    .line 7
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->Q0:Landroid/graphics/Rect;

    .line 8
    .line 9
    iget v2, v1, Landroid/graphics/Rect;->bottom:I

    .line 10
    .line 11
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/b0;->b(I)I

    .line 12
    .line 13
    .line 14
    move-result v2

    .line 15
    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    instance-of v4, v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 20
    .line 21
    const/4 v5, 0x1

    .line 22
    if-eqz v4, :cond_2

    .line 23
    .line 24
    check-cast v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 25
    .line 26
    iget v4, v3, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 27
    .line 28
    iget v6, v1, Landroid/graphics/Rect;->left:I

    .line 29
    .line 30
    if-ne v4, v6, :cond_1

    .line 31
    .line 32
    iget v4, v3, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 33
    .line 34
    iget v7, v1, Landroid/graphics/Rect;->top:I

    .line 35
    .line 36
    if-ne v4, v7, :cond_1

    .line 37
    .line 38
    iget v4, v3, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 39
    .line 40
    iget v7, v1, Landroid/graphics/Rect;->right:I

    .line 41
    .line 42
    if-ne v4, v7, :cond_1

    .line 43
    .line 44
    iget v4, v3, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 45
    .line 46
    if-eq v4, v2, :cond_2

    .line 47
    .line 48
    :cond_1
    iput v6, v3, Landroid/widget/FrameLayout$LayoutParams;->leftMargin:I

    .line 49
    .line 50
    iget v4, v1, Landroid/graphics/Rect;->top:I

    .line 51
    .line 52
    iput v4, v3, Landroid/widget/FrameLayout$LayoutParams;->topMargin:I

    .line 53
    .line 54
    iget v1, v1, Landroid/graphics/Rect;->right:I

    .line 55
    .line 56
    iput v1, v3, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    .line 57
    .line 58
    iput v2, v3, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 59
    .line 60
    iput-boolean v5, p0, Lcom/anagh/openliquid/internal/Hotseat;->R0:Z

    .line 61
    .line 62
    invoke-virtual {p0, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 63
    .line 64
    .line 65
    :cond_2
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 66
    .line 67
    if-eqz v1, :cond_7

    .line 68
    .line 69
    if-nez v0, :cond_3

    .line 70
    .line 71
    goto :goto_1

    .line 72
    :cond_3
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getPageIndicator()Landroid/view/View;

    .line 73
    .line 74
    .line 75
    move-result-object v1

    .line 76
    if-eqz v1, :cond_7

    .line 77
    .line 78
    invoke-virtual {v1}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    .line 79
    .line 80
    .line 81
    move-result-object v3

    .line 82
    instance-of v4, v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 83
    .line 84
    if-eqz v4, :cond_7

    .line 85
    .line 86
    check-cast v3, Landroid/widget/FrameLayout$LayoutParams;

    .line 87
    .line 88
    instance-of v4, v3, Lcom/anagh/openliquid/internal/a1;

    .line 89
    .line 90
    if-eqz v4, :cond_4

    .line 91
    .line 92
    move-object v4, v3

    .line 93
    check-cast v4, Lcom/anagh/openliquid/internal/a1;

    .line 94
    .line 95
    iget-boolean v4, v4, Lcom/anagh/openliquid/internal/a1;->a:Z

    .line 96
    .line 97
    if-nez v4, :cond_4

    .line 98
    .line 99
    const/4 v4, 0x1

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    const/4 v4, 0x0

    .line 102
    :goto_0
    if-eqz v4, :cond_5

    .line 103
    .line 104
    move-object v6, v3

    .line 105
    check-cast v6, Lcom/anagh/openliquid/internal/a1;

    .line 106
    .line 107
    iput-boolean v5, v6, Lcom/anagh/openliquid/internal/a1;->a:Z

    .line 108
    .line 109
    :cond_5
    invoke-virtual {v0, v2}, Lcom/anagh/openliquid/internal/b0;->d(I)I

    .line 110
    .line 111
    .line 112
    move-result v0

    .line 113
    if-nez v4, :cond_6

    .line 114
    .line 115
    iget v2, v3, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 116
    .line 117
    if-eq v2, v0, :cond_7

    .line 118
    .line 119
    :cond_6
    iput v0, v3, Landroid/widget/FrameLayout$LayoutParams;->bottomMargin:I

    .line 120
    .line 121
    invoke-virtual {v1, v3}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 122
    .line 123
    .line 124
    :cond_7
    :goto_1
    return-void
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

.method public final j0()F
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/view/View;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Landroid/view/View;

    .line 10
    .line 11
    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    const/4 v0, 0x0

    .line 17
    :goto_0
    if-lez v0, :cond_1

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_1
    iget v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->b1:I

    .line 21
    .line 22
    :goto_1
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 23
    .line 24
    .line 25
    move-result v1

    .line 26
    if-lez v1, :cond_2

    .line 27
    .line 28
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 29
    .line 30
    .line 31
    move-result v1

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    iget v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->d1:I

    .line 34
    .line 35
    :goto_2
    if-lez v1, :cond_3

    .line 36
    .line 37
    if-le v0, v1, :cond_3

    .line 38
    .line 39
    sub-int/2addr v0, v1

    .line 40
    int-to-float v0, v0

    .line 41
    return v0

    .line 42
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-lez v0, :cond_4

    .line 47
    .line 48
    int-to-float v0, v0

    .line 49
    return v0

    .line 50
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->S0:Lcom/anagh/openliquid/internal/b0;

    .line 51
    .line 52
    if-eqz v0, :cond_5

    .line 53
    .line 54
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->X:I

    .line 55
    .line 56
    int-to-float v0, v0

    .line 57
    const/high16 v1, 0x40000000    # 2.0f

    .line 58
    .line 59
    mul-float v0, v0, v1

    .line 60
    .line 61
    return v0

    .line 62
    :cond_5
    const/high16 v0, 0x43c80000    # 400.0f

    .line 63
    .line 64
    return v0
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

.method public final k0()V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 3
    .line 4
    iget-boolean v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->h1:Z

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-static {v0, p0}, Lcom/anagh/openliquid/internal/S1;->e(ILandroid/view/View;)V

    .line 9
    .line 10
    .line 11
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->h1:Z

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x0

    .line 18
    cmpl-float v0, v0, v1

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/Hotseat;->setTranslationY(F)V

    .line 23
    .line 24
    .line 25
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    const/high16 v1, 0x3f800000    # 1.0f

    .line 30
    .line 31
    cmpl-float v0, v0, v1

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    invoke-virtual {p0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 36
    .line 37
    .line 38
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->n0()V

    .line 39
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
.end method

.method public final m0()V
    .locals 5

    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x2

    .line 3
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 4
    .line 5
    if-eqz v2, :cond_0

    .line 6
    .line 7
    invoke-virtual {v2}, Landroid/animation/ValueAnimator;->cancel()V

    .line 8
    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    iput-object v2, p0, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 12
    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v3, 0x0

    .line 18
    cmpl-float v2, v2, v3

    .line 19
    .line 20
    if-eqz v2, :cond_1

    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 23
    .line 24
    .line 25
    move-result v2

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->j0()F

    .line 28
    .line 29
    .line 30
    move-result v2

    .line 31
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->n0()V

    .line 32
    .line 33
    .line 34
    sget-boolean v3, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 35
    .line 36
    if-nez v3, :cond_2

    .line 37
    .line 38
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/Hotseat;->h1:Z

    .line 39
    .line 40
    if-nez v3, :cond_2

    .line 41
    .line 42
    invoke-virtual {p0}, Landroid/view/View;->getLayerType()I

    .line 43
    .line 44
    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_2

    .line 47
    .line 48
    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    .line 49
    .line 50
    .line 51
    move-result v3

    .line 52
    if-eqz v3, :cond_2

    .line 53
    .line 54
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 55
    .line 56
    .line 57
    move-result v3

    .line 58
    if-lez v3, :cond_2

    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 61
    .line 62
    .line 63
    move-result v3

    .line 64
    if-lez v3, :cond_2

    .line 65
    .line 66
    invoke-static {v1, p0}, Lcom/anagh/openliquid/internal/S1;->e(ILandroid/view/View;)V

    .line 67
    .line 68
    .line 69
    invoke-static {p0}, Lcom/anagh/openliquid/internal/S1;->d(Landroid/view/View;)V

    .line 70
    .line 71
    .line 72
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->h1:Z

    .line 73
    .line 74
    :cond_2
    new-array v1, v1, [F

    .line 75
    .line 76
    fill-array-data v1, :array_0

    .line 77
    .line 78
    .line 79
    invoke-static {v1}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    .line 80
    .line 81
    .line 82
    move-result-object v1

    .line 83
    const-wide/16 v3, 0x64

    .line 84
    .line 85
    invoke-virtual {v1, v3, v4}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    .line 86
    .line 87
    .line 88
    const-wide/16 v3, 0x208

    .line 89
    .line 90
    invoke-virtual {v1, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    .line 91
    .line 92
    .line 93
    sget-object v3, Lcom/anagh/openliquid/internal/Hotseat;->i1:Landroid/view/animation/PathInterpolator;

    .line 94
    .line 95
    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    .line 96
    .line 97
    .line 98
    new-instance v3, Lcom/anagh/openliquid/internal/r;

    .line 99
    .line 100
    invoke-direct {v3, p0, v2, v0}, Lcom/anagh/openliquid/internal/r;-><init>(Landroid/widget/FrameLayout;FI)V

    .line 101
    .line 102
    .line 103
    invoke-virtual {v1, v3}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    .line 104
    .line 105
    .line 106
    new-instance v0, LB0/l;

    .line 107
    .line 108
    const/16 v2, 0x9

    .line 109
    .line 110
    invoke-direct {v0, v2, p0}, LB0/l;-><init>(ILjava/lang/Object;)V

    .line 111
    .line 112
    .line 113
    invoke-virtual {v1, v0}, Landroid/animation/Animator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    .line 114
    .line 115
    .line 116
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->g1:Landroid/animation/ValueAnimator;

    .line 117
    .line 118
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    .line 119
    .line 120
    .line 121
    return-void

    .line 122
    nop

    .line 123
    :array_0
    .array-data 4
        0x0
        0x3f800000    # 1.0f
    .end array-data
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

.method public final n0()V
    .locals 2

    .line 1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 6
    .line 7
    .line 8
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 9
    .line 10
    if-eqz v0, :cond_1

    .line 11
    .line 12
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 19
    .line 20
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x0

    .line 25
    invoke-virtual {v0, v1}, Lcom/anagh/openliquid/internal/V2;->r(F)V

    .line 26
    .line 27
    .line 28
    :cond_1
    return-void
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
.end method

.method public final o0()F
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->V0:Z

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    return v1

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 8
    .line 9
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 10
    .line 11
    .line 12
    move-result v2

    .line 13
    if-nez v2, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    .line 16
    .line 17
    .line 18
    move-result v2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 21
    .line 22
    .line 23
    move-result v2

    .line 24
    int-to-float v2, v2

    .line 25
    :goto_0
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 26
    .line 27
    .line 28
    move-result v3

    .line 29
    if-nez v3, :cond_2

    .line 30
    .line 31
    invoke-virtual {v0}, Landroid/graphics/RectF;->height()F

    .line 32
    .line 33
    .line 34
    move-result v0

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    int-to-float v0, v0

    .line 41
    :goto_1
    cmpl-float v3, v2, v1

    .line 42
    .line 43
    if-lez v3, :cond_3

    .line 44
    .line 45
    cmpl-float v1, v0, v1

    .line 46
    .line 47
    if-lez v1, :cond_3

    .line 48
    .line 49
    invoke-static {v2, v0}, Ljava/lang/Math;->min(FF)F

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    const/high16 v1, 0x3f000000    # 0.5f

    .line 54
    .line 55
    mul-float v0, v0, v1

    .line 56
    .line 57
    const v1, 0x3f4ccccd    # 0.8f

    .line 58
    .line 59
    .line 60
    mul-float v0, v0, v1

    .line 61
    .line 62
    return v0

    .line 63
    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    const v1, 0x7f070125

    .line 68
    .line 69
    .line 70
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    int-to-float v0, v0

    .line 75
    return v0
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

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->W0:Z

    .line 5
    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    invoke-static {}, Lcom/anagh/openliquid/internal/Hotseat;->l0()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    if-nez v0, :cond_0

    .line 19
    .line 20
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    return-void
    .line 32
    .line 33
.end method

.method public final onFinishInflate()V
    .locals 4

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->S0:Lcom/anagh/openliquid/internal/b0;

    .line 5
    .line 6
    iget-object v1, v0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 7
    .line 8
    iget v1, v1, Lcom/anagh/openliquid/internal/g1;->l:I

    .line 9
    .line 10
    iput v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->Y0:I

    .line 11
    .line 12
    const v1, 0x7f0a0256

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 16
    .line 17
    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/anagh/openliquid/internal/CellLayout;

    .line 20
    .line 21
    iput-object v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 22
    .line 23
    iget-object v2, v0, Lcom/anagh/openliquid/internal/b0;->a:Lcom/anagh/openliquid/internal/g1;

    .line 24
    .line 25
    iget v2, v2, Lcom/anagh/openliquid/internal/g1;->k:I

    .line 26
    .line 27
    const/4 v3, 0x1

    .line 28
    invoke-virtual {v1, v2, v3}, Lcom/anagh/openliquid/internal/CellLayout;->H(II)V

    .line 29
    .line 30
    .line 31
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 32
    .line 33
    invoke-virtual {v1, v3}, Lcom/anagh/openliquid/internal/CellLayout;->setIsHotseat(Z)V

    .line 34
    .line 35
    .line 36
    iget v1, v0, Lcom/anagh/openliquid/internal/b0;->F:I

    .line 37
    .line 38
    if-lez v1, :cond_0

    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_0
    iget v1, v0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 42
    .line 43
    :goto_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 44
    .line 45
    const/4 v2, 0x0

    .line 46
    invoke-virtual {v0, v1, v2, v1, v2}, Landroid/view/View;->setPadding(IIII)V

    .line 47
    .line 48
    .line 49
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->W0:Z

    .line 50
    .line 51
    if-nez v0, :cond_1

    .line 52
    .line 53
    invoke-static {}, Lcom/anagh/openliquid/internal/Hotseat;->l0()Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_1

    .line 58
    .line 59
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 60
    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 64
    .line 65
    .line 66
    move-result-object v1

    .line 67
    if-eqz v1, :cond_1

    .line 68
    .line 69
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 74
    .line 75
    .line 76
    :cond_1
    return-void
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

.method public final onInterceptTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 2
    .line 3
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Launcher;->getWorkspace()Lcom/anagh/openliquid/internal/Workspace;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    invoke-virtual {p1}, Lcom/anagh/openliquid/internal/Workspace;->A1()Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1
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

.method public final onLayout(ZIIII)V
    .locals 2

    .line 1
    invoke-super/range {p0 .. p5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onLayout(ZIIII)V

    .line 2
    .line 3
    .line 4
    move p2, p1

    .line 5
    move-object p1, p0

    .line 6
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result p4

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result p5

    .line 14
    const/4 v0, 0x0

    .line 15
    if-nez p2, :cond_0

    .line 16
    .line 17
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->R0:Z

    .line 18
    .line 19
    if-nez p2, :cond_0

    .line 20
    .line 21
    iget-boolean p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->V0:Z

    .line 22
    .line 23
    if-nez p2, :cond_5

    .line 24
    .line 25
    iget-object p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 26
    .line 27
    invoke-virtual {p2}, Landroid/graphics/RectF;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result p2

    .line 31
    if-eqz p2, :cond_5

    .line 32
    .line 33
    :cond_0
    if-lez p4, :cond_5

    .line 34
    .line 35
    if-lez p5, :cond_5

    .line 36
    .line 37
    const/4 p2, 0x0

    .line 38
    :try_start_0
    iput-boolean p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->R0:Z

    .line 39
    .line 40
    iput p3, p1, Lcom/anagh/openliquid/internal/Hotseat;->d1:I

    .line 41
    .line 42
    invoke-virtual {p0, p4, p5}, Lcom/anagh/openliquid/internal/Hotseat;->q0(II)V

    .line 43
    .line 44
    .line 45
    invoke-static {}, Lcom/anagh/openliquid/internal/Hotseat;->l0()Z

    .line 46
    .line 47
    .line 48
    move-result v1

    .line 49
    if-eqz v1, :cond_1

    .line 50
    .line 51
    const/4 p2, 0x0

    .line 52
    invoke-virtual {p0, p2}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 56
    .line 57
    .line 58
    goto/16 :goto_2

    .line 59
    .line 60
    :cond_1
    iget-object v1, p1, Lcom/anagh/openliquid/internal/Hotseat;->a1:Landroid/graphics/Rect;

    .line 61
    .line 62
    invoke-virtual {v1, p2, p2, p4, p5}, Landroid/graphics/Rect;->set(IIII)V

    .line 63
    .line 64
    .line 65
    iget-object p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->a1:Landroid/graphics/Rect;

    .line 66
    .line 67
    invoke-virtual {p0, p2}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->o0()F

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    iget-object p4, p1, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 75
    .line 76
    if-nez p4, :cond_2

    .line 77
    .line 78
    iget-object p4, p1, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 79
    .line 80
    if-eqz p4, :cond_2

    .line 81
    .line 82
    invoke-virtual {p4}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 83
    .line 84
    .line 85
    move-result-object p4

    .line 86
    if-eqz p4, :cond_2

    .line 87
    .line 88
    iget-object p4, p1, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 89
    .line 90
    invoke-virtual {p4}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 91
    .line 92
    .line 93
    move-result-object p4

    .line 94
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    .line 96
    .line 97
    new-instance p5, Ll3/a;

    .line 98
    .line 99
    const/4 v1, 0x1

    .line 100
    invoke-direct {p5, p4, p2, v1}, Ll3/a;-><init>(Ll3/f;FI)V

    .line 101
    .line 102
    .line 103
    iput-object p5, p1, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 104
    .line 105
    goto :goto_0

    .line 106
    :catchall_0
    nop

    .line 107
    goto :goto_2

    .line 108
    :cond_2
    :goto_0
    iget-object p4, p1, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 109
    .line 110
    if-eqz p4, :cond_5

    .line 111
    .line 112
    invoke-static {v0, p2}, Ljava/lang/Math;->max(FF)F

    .line 113
    .line 114
    .line 115
    move-result p2

    .line 116
    iget p5, p4, Ll3/a;->q:F

    .line 117
    .line 118
    sub-float/2addr p5, p2

    .line 119
    invoke-static {p5}, Ljava/lang/Math;->abs(F)F

    .line 120
    .line 121
    .line 122
    move-result p5

    .line 123
    const/high16 v1, 0x3e800000    # 0.25f

    .line 124
    .line 125
    cmpl-float p5, p5, v1

    .line 126
    .line 127
    if-lez p5, :cond_3

    .line 128
    .line 129
    iput p2, p4, Ll3/a;->q:F

    .line 130
    .line 131
    invoke-virtual {p4}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 132
    .line 133
    .line 134
    :cond_3
    iget-object p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 135
    .line 136
    invoke-virtual {p2}, Landroid/graphics/RectF;->isEmpty()Z

    .line 137
    .line 138
    .line 139
    move-result p2

    .line 140
    if-eqz p2, :cond_4

    .line 141
    .line 142
    const/4 p2, 0x0

    .line 143
    goto :goto_1

    .line 144
    :cond_4
    iget-object p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 145
    .line 146
    iget p2, p2, Landroid/graphics/RectF;->left:F

    .line 147
    .line 148
    :goto_1
    iput p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->e1:F

    .line 149
    .line 150
    int-to-float p2, p3

    .line 151
    iput p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->f1:F

    .line 152
    .line 153
    iget-object p3, p1, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 154
    .line 155
    iget-object p4, p1, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 156
    .line 157
    invoke-virtual {p3, p4}, Ll3/a;->c(Landroid/graphics/RectF;)V

    .line 158
    .line 159
    .line 160
    iget-object p3, p1, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 161
    .line 162
    iget p4, p1, Lcom/anagh/openliquid/internal/Hotseat;->e1:F

    .line 163
    .line 164
    invoke-virtual {p3, p4}, Ll3/a;->e(F)V

    .line 165
    .line 166
    .line 167
    iget-object p3, p1, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 168
    .line 169
    invoke-virtual {p3, p2}, Ll3/a;->f(F)V

    .line 170
    .line 171
    .line 172
    iget-object p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 173
    .line 174
    invoke-virtual {p0, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 175
    .line 176
    .line 177
    :cond_5
    :goto_2
    sget-boolean p2, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 178
    .line 179
    if-nez p2, :cond_6

    .line 180
    .line 181
    invoke-static {}, Lw3/M;->K()Z

    .line 182
    .line 183
    .line 184
    move-result p2

    .line 185
    if-eqz p2, :cond_7

    .line 186
    .line 187
    :cond_6
    iget-object p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 188
    .line 189
    if-eqz p2, :cond_7

    .line 190
    .line 191
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 192
    .line 193
    .line 194
    move-result-object p2

    .line 195
    if-eqz p2, :cond_7

    .line 196
    .line 197
    iget-object p2, p1, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 198
    .line 199
    invoke-virtual {p2}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 200
    .line 201
    .line 202
    move-result-object p2

    .line 203
    invoke-virtual {p2, v0}, Lcom/anagh/openliquid/internal/V2;->r(F)V

    .line 204
    .line 205
    .line 206
    :cond_7
    return-void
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

.method public final p0()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->W0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 11
    .line 12
    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/Hotseat;->q0(II)V

    .line 15
    .line 16
    .line 17
    invoke-static {}, Lcom/anagh/openliquid/internal/Hotseat;->l0()Z

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x1

    .line 23
    if-eqz v0, :cond_3

    .line 24
    .line 25
    const/4 v0, 0x0

    .line 26
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 30
    .line 31
    .line 32
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->V0:Z

    .line 33
    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadius(F)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const v0, 0x3f4ccccd    # 0.8f

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadiusFraction(F)V

    .line 44
    .line 45
    .line 46
    :goto_0
    const v0, 0x3e6147ae    # 0.22f

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionHeightFraction(F)V

    .line 50
    .line 51
    .line 52
    const v0, 0x3e75c28f    # 0.24f

    .line 53
    .line 54
    .line 55
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionAmountFraction(F)V

    .line 56
    .line 57
    .line 58
    iget v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->c1:F

    .line 59
    .line 60
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setStrokeWidthPx(F)V

    .line 61
    .line 62
    .line 63
    sget v0, Lw3/P;->c:F

    .line 64
    .line 65
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setHighlightAngle(F)V

    .line 66
    .line 67
    .line 68
    invoke-virtual {p0, v2}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 69
    .line 70
    .line 71
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 72
    .line 73
    if-eqz v0, :cond_2

    .line 74
    .line 75
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 76
    .line 77
    .line 78
    move-result-object v0

    .line 79
    if-eqz v0, :cond_2

    .line 80
    .line 81
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 82
    .line 83
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 88
    .line 89
    .line 90
    :cond_2
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 91
    .line 92
    .line 93
    goto/16 :goto_3

    .line 94
    .line 95
    :cond_3
    const/4 v0, 0x0

    .line 96
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->o0()F

    .line 100
    .line 101
    .line 102
    move-result v0

    .line 103
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 104
    .line 105
    if-nez v3, :cond_4

    .line 106
    .line 107
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 108
    .line 109
    if-eqz v3, :cond_4

    .line 110
    .line 111
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 112
    .line 113
    .line 114
    move-result-object v3

    .line 115
    if-eqz v3, :cond_4

    .line 116
    .line 117
    iget-object v3, p0, Lcom/anagh/openliquid/internal/Hotseat;->U0:Lcom/anagh/openliquid/internal/Launcher;

    .line 118
    .line 119
    invoke-virtual {v3}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 120
    .line 121
    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    .line 125
    .line 126
    new-instance v4, Ll3/a;

    .line 127
    .line 128
    invoke-direct {v4, v3, v0, v2}, Ll3/a;-><init>(Ll3/f;FI)V

    .line 129
    .line 130
    .line 131
    iput-object v4, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 132
    .line 133
    :cond_4
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 134
    .line 135
    if-eqz v2, :cond_9

    .line 136
    .line 137
    invoke-static {v1, v0}, Ljava/lang/Math;->max(FF)F

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    iget v3, v2, Ll3/a;->q:F

    .line 142
    .line 143
    sub-float/2addr v3, v0

    .line 144
    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    const/high16 v4, 0x3e800000    # 0.25f

    .line 149
    .line 150
    cmpl-float v3, v3, v4

    .line 151
    .line 152
    if-lez v3, :cond_5

    .line 153
    .line 154
    iput v0, v2, Ll3/a;->q:F

    .line 155
    .line 156
    invoke-virtual {v2}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 157
    .line 158
    .line 159
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 160
    .line 161
    iget-object v2, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 162
    .line 163
    invoke-virtual {v0, v2}, Ll3/a;->c(Landroid/graphics/RectF;)V

    .line 164
    .line 165
    .line 166
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 167
    .line 168
    invoke-virtual {v0}, Landroid/graphics/RectF;->isEmpty()Z

    .line 169
    .line 170
    .line 171
    move-result v0

    .line 172
    if-eqz v0, :cond_6

    .line 173
    .line 174
    goto :goto_1

    .line 175
    :cond_6
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 176
    .line 177
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 178
    .line 179
    :goto_1
    iput v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->e1:F

    .line 180
    .line 181
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 182
    .line 183
    invoke-virtual {v0, v1}, Ll3/a;->e(F)V

    .line 184
    .line 185
    .line 186
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 187
    .line 188
    .line 189
    move-result v0

    .line 190
    if-lez v0, :cond_7

    .line 191
    .line 192
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 193
    .line 194
    .line 195
    move-result v0

    .line 196
    goto :goto_2

    .line 197
    :cond_7
    iget v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->d1:I

    .line 198
    .line 199
    :goto_2
    if-lez v0, :cond_8

    .line 200
    .line 201
    int-to-float v0, v0

    .line 202
    iput v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->f1:F

    .line 203
    .line 204
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 205
    .line 206
    invoke-virtual {v1, v0}, Ll3/a;->f(F)V

    .line 207
    .line 208
    .line 209
    :cond_8
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 210
    .line 211
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 212
    .line 213
    .line 214
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 215
    .line 216
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 217
    .line 218
    .line 219
    :cond_9
    :goto_3
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 220
    .line 221
    .line 222
    return-void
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

.method public final q0(II)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->V0:Z

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->P0:Landroid/graphics/RectF;

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {v1}, Landroid/graphics/RectF;->setEmpty()V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    if-lez p1, :cond_2

    .line 12
    .line 13
    if-lez p2, :cond_2

    .line 14
    .line 15
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->S0:Lcom/anagh/openliquid/internal/b0;

    .line 16
    .line 17
    iget v2, v0, Lcom/anagh/openliquid/internal/b0;->F:I

    .line 18
    .line 19
    if-lez v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    iget v2, v0, Lcom/anagh/openliquid/internal/b0;->E:I

    .line 23
    .line 24
    :goto_0
    int-to-float v2, v2

    .line 25
    iget v0, v0, Lcom/anagh/openliquid/internal/b0;->Y:I

    .line 26
    .line 27
    int-to-float v0, v0

    .line 28
    sub-float/2addr v2, v0

    .line 29
    const/4 v0, 0x0

    .line 30
    invoke-static {v0, v2}, Ljava/lang/Math;->max(FF)F

    .line 31
    .line 32
    .line 33
    move-result v2

    .line 34
    int-to-float p1, p1

    .line 35
    sub-float/2addr p1, v2

    .line 36
    invoke-static {v2, p1}, Ljava/lang/Math;->max(FF)F

    .line 37
    .line 38
    .line 39
    move-result p1

    .line 40
    int-to-float p2, p2

    .line 41
    invoke-virtual {v1, v2, v0, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 42
    .line 43
    .line 44
    :cond_2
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
.end method

.method public setDockHidden(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->W0:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Hotseat;->W0:Z

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    if-eqz p1, :cond_1

    .line 10
    .line 11
    const/16 p1, 0x8

    .line 12
    .line 13
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->i0()V

    .line 20
    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-super {p0, v0}, Landroid/widget/FrameLayout;->setVisibility(I)V

    .line 24
    .line 25
    .line 26
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Hotseat;->R0:Z

    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->i0()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->p0()V

    .line 33
    .line 34
    .line 35
    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 39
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

.method public setInsets(Landroid/graphics/Rect;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->Q0:Landroid/graphics/Rect;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Landroid/graphics/Rect;->set(Landroid/graphics/Rect;)V

    .line 6
    .line 7
    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-virtual {v0}, Landroid/graphics/Rect;->setEmpty()V

    .line 10
    .line 11
    .line 12
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->i0()V

    .line 13
    .line 14
    .line 15
    return-void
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

.method public setIphone8Style(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->S0:Lcom/anagh/openliquid/internal/b0;

    .line 2
    .line 3
    iput-boolean p1, v0, Lcom/anagh/openliquid/internal/b0;->Z:Z

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->V0:Z

    .line 6
    .line 7
    if-ne v0, p1, :cond_0

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->i0()V

    .line 10
    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Hotseat;->V0:Z

    .line 14
    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/Hotseat;->R0:Z

    .line 17
    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 19
    .line 20
    .line 21
    move-result p1

    .line 22
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/internal/Hotseat;->q0(II)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->i0()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/Hotseat;->p0()V

    .line 33
    .line 34
    .line 35
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 39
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

.method public setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Landroid/view/View;->setOnLongClickListener(Landroid/view/View$OnLongClickListener;)V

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

.method public setTranslationX(F)V
    .locals 2

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setTranslationX(F)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->e1:F

    .line 9
    .line 10
    add-float/2addr v1, p1

    .line 11
    invoke-virtual {v0, v1}, Ll3/a;->e(F)V

    .line 12
    .line 13
    .line 14
    :cond_0
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 15
    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 19
    .line 20
    .line 21
    :cond_1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 22
    .line 23
    if-nez v0, :cond_2

    .line 24
    .line 25
    invoke-static {}, Lw3/M;->K()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 32
    .line 33
    if-eqz v0, :cond_3

    .line 34
    .line 35
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-eqz v0, :cond_3

    .line 40
    .line 41
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 42
    .line 43
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/V2;->r(F)V

    .line 48
    .line 49
    .line 50
    :cond_3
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
    .line 108
.end method

.method public setTranslationY(F)V
    .locals 3

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setTranslationY(F)V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->Z0:Ll3/a;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget v1, p0, Lcom/anagh/openliquid/internal/Hotseat;->f1:F

    .line 9
    .line 10
    const/4 v2, 0x0

    .line 11
    cmpl-float v2, v1, v2

    .line 12
    .line 13
    if-ltz v2, :cond_0

    .line 14
    .line 15
    add-float/2addr v1, p1

    .line 16
    invoke-virtual {v0, v1}, Ll3/a;->f(F)V

    .line 17
    .line 18
    .line 19
    :cond_0
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->X0:Z

    .line 20
    .line 21
    if-nez v0, :cond_3

    .line 22
    .line 23
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 24
    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 28
    .line 29
    .line 30
    :cond_1
    sget-boolean v0, Lcom/anagh/openliquid/internal/Launcher;->isUseLiquidGlass:Z

    .line 31
    .line 32
    if-nez v0, :cond_2

    .line 33
    .line 34
    invoke-static {}, Lw3/M;->K()Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 41
    .line 42
    if-eqz v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_3

    .line 49
    .line 50
    iget-object v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->T0:Lcom/anagh/openliquid/internal/CellLayout;

    .line 51
    .line 52
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/CellLayout;->getShortcutsAndWidgets()Lcom/anagh/openliquid/internal/V2;

    .line 53
    .line 54
    .line 55
    move-result-object v0

    .line 56
    invoke-virtual {v0, p1}, Lcom/anagh/openliquid/internal/V2;->r(F)V

    .line 57
    .line 58
    .line 59
    :cond_3
    return-void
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

.method public setVisibility(I)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/Hotseat;->W0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/16 p1, 0x8

    .line 6
    .line 7
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setVisibility(I)V

    .line 8
    .line 9
    .line 10
    return-void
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
