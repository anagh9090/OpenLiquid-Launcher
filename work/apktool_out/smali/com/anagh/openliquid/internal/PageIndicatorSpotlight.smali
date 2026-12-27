.class public Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;
.super Lcom/anagh/openliquid/internal/core/LiquidGlassView;
.source "SourceFile"


# static fields
.field public static final synthetic e1:I


# instance fields
.field public P0:Lcom/anagh/openliquid/internal/DotsView;

.field public Q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

.field public R0:I

.field public S0:I

.field public T0:I

.field public U0:I

.field public V0:I

.field public W0:Z

.field public X0:Ll3/a;

.field public final Y0:Landroid/graphics/RectF;

.field public final Z0:Landroid/graphics/Rect;

.field public a1:F

.field public b1:F

.field public final c1:Lcom/anagh/openliquid/internal/Launcher;

.field public final d1:Lcom/anagh/openliquid/internal/x1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 7
    .line 8
    new-instance v2, Landroid/graphics/RectF;

    .line 9
    .line 10
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 11
    .line 12
    .line 13
    iput-object v2, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Y0:Landroid/graphics/RectF;

    .line 14
    .line 15
    new-instance v2, Landroid/graphics/Rect;

    .line 16
    .line 17
    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    .line 18
    .line 19
    .line 20
    iput-object v2, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Z0:Landroid/graphics/Rect;

    .line 21
    .line 22
    const/high16 v2, -0x40800000    # -1.0f

    .line 23
    .line 24
    iput v2, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->a1:F

    .line 25
    .line 26
    new-instance v2, Lcom/anagh/openliquid/internal/x1;

    .line 27
    .line 28
    const/4 v3, 0x7

    .line 29
    invoke-direct {v2, v3, p0}, Lcom/anagh/openliquid/internal/x1;-><init>(ILjava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iput-object v2, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->d1:Lcom/anagh/openliquid/internal/x1;

    .line 33
    .line 34
    instance-of v2, p1, Lcom/anagh/openliquid/internal/Launcher;

    .line 35
    .line 36
    if-eqz v2, :cond_0

    .line 37
    .line 38
    move-object v2, p1

    .line 39
    check-cast v2, Lcom/anagh/openliquid/internal/Launcher;

    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_0
    move-object v2, v1

    .line 43
    :goto_0
    iput-object v2, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->c1:Lcom/anagh/openliquid/internal/Launcher;

    .line 44
    .line 45
    sget-object v3, Lcom/anagh/openliquid/g;->r:[I

    .line 46
    .line 47
    invoke-virtual {p1, p2, v3, v0, v0}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    const/4 p2, 0x1

    .line 52
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->W0:Z

    .line 57
    .line 58
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 59
    .line 60
    .line 61
    iget-boolean p1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->W0:Z

    .line 62
    .line 63
    if-eqz p1, :cond_2

    .line 64
    .line 65
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const p2, 0x7f0700ff

    .line 70
    .line 71
    .line 72
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 73
    .line 74
    .line 75
    move-result p1

    .line 76
    int-to-float p1, p1

    .line 77
    iput p1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->b1:F

    .line 78
    .line 79
    const/high16 p1, 0x3f800000    # 1.0f

    .line 80
    .line 81
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadiusFraction(F)V

    .line 82
    .line 83
    .line 84
    const/high16 p1, 0x3f000000    # 0.5f

    .line 85
    .line 86
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionHeightFraction(F)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionAmountFraction(F)V

    .line 90
    .line 91
    .line 92
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 93
    .line 94
    .line 95
    move-result p1

    .line 96
    if-eqz p1, :cond_1

    .line 97
    .line 98
    if-eqz v2, :cond_4

    .line 99
    .line 100
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 101
    .line 102
    .line 103
    move-result-object p1

    .line 104
    if-eqz p1, :cond_4

    .line 105
    .line 106
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 107
    .line 108
    .line 109
    move-result-object p1

    .line 110
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 111
    .line 112
    .line 113
    goto :goto_1

    .line 114
    :cond_1
    if-eqz v2, :cond_4

    .line 115
    .line 116
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    if-eqz p1, :cond_4

    .line 121
    .line 122
    invoke-virtual {v2}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    iget p2, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->b1:F

    .line 127
    .line 128
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 129
    .line 130
    .line 131
    new-instance v0, Ll3/a;

    .line 132
    .line 133
    const/4 v2, 0x4

    .line 134
    invoke-direct {v0, p1, p2, v2}, Ll3/a;-><init>(Ll3/f;FI)V

    .line 135
    .line 136
    .line 137
    iput-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 138
    .line 139
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 140
    .line 141
    .line 142
    goto :goto_1

    .line 143
    :cond_2
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getRenderer()Lm3/m;

    .line 147
    .line 148
    .line 149
    move-result-object p1

    .line 150
    if-eqz p1, :cond_3

    .line 151
    .line 152
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M()V

    .line 153
    .line 154
    .line 155
    :cond_3
    invoke-virtual {p0, v1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 156
    .line 157
    .line 158
    :cond_4
    :goto_1
    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->setLayoutTransition(Landroid/animation/LayoutTransition;)V

    .line 159
    .line 160
    .line 161
    return-void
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

.method public static j0(II)I
    .locals 0

    .line 1
    if-gez p0, :cond_0

    .line 2
    .line 3
    const/4 p0, 0x0

    .line 4
    return p0

    .line 5
    :cond_0
    invoke-static {p0, p1}, Ljava/lang/Math;->min(II)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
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


# virtual methods
.method public final d0()V
    .locals 5

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->W0:Z

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 6
    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    iget-object v1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->c1:Lcom/anagh/openliquid/internal/Launcher;

    .line 14
    .line 15
    if-eqz v0, :cond_2

    .line 16
    .line 17
    const/4 v0, 0x0

    .line 18
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 22
    .line 23
    .line 24
    const/high16 v0, 0x3f800000    # 1.0f

    .line 25
    .line 26
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadiusFraction(F)V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropBitmap()Landroid/graphics/Bitmap;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    if-nez v0, :cond_1

    .line 40
    .line 41
    if-eqz v1, :cond_1

    .line 42
    .line 43
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    if-eqz v0, :cond_1

    .line 48
    .line 49
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 54
    .line 55
    .line 56
    :cond_1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 57
    .line 58
    .line 59
    return-void

    .line 60
    :cond_2
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 61
    .line 62
    .line 63
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 64
    .line 65
    const/4 v2, 0x0

    .line 66
    if-nez v0, :cond_4

    .line 67
    .line 68
    if-eqz v1, :cond_4

    .line 69
    .line 70
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_4

    .line 75
    .line 76
    iget v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->b1:F

    .line 77
    .line 78
    cmpg-float v0, v0, v2

    .line 79
    .line 80
    if-gtz v0, :cond_3

    .line 81
    .line 82
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 83
    .line 84
    .line 85
    move-result-object v0

    .line 86
    const v3, 0x7f0700ff

    .line 87
    .line 88
    .line 89
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 90
    .line 91
    .line 92
    move-result v0

    .line 93
    int-to-float v0, v0

    .line 94
    iput v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->b1:F

    .line 95
    .line 96
    :cond_3
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/Launcher;->getBlurWallpaperProvider()Ll3/f;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget v1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->b1:F

    .line 101
    .line 102
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    new-instance v3, Ll3/a;

    .line 106
    .line 107
    const/4 v4, 0x4

    .line 108
    invoke-direct {v3, v0, v1, v4}, Ll3/a;-><init>(Ll3/f;FI)V

    .line 109
    .line 110
    .line 111
    iput-object v3, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 112
    .line 113
    :cond_4
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 114
    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 118
    .line 119
    .line 120
    move-result v0

    .line 121
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 122
    .line 123
    .line 124
    move-result v1

    .line 125
    if-lez v0, :cond_5

    .line 126
    .line 127
    if-lez v1, :cond_5

    .line 128
    .line 129
    iget-object v3, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Z0:Landroid/graphics/Rect;

    .line 130
    .line 131
    const/4 v4, 0x0

    .line 132
    invoke-virtual {v3, v4, v4, v0, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 133
    .line 134
    .line 135
    invoke-virtual {p0, v3}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 136
    .line 137
    .line 138
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 139
    .line 140
    .line 141
    move-result v3

    .line 142
    int-to-float v3, v3

    .line 143
    iput v3, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->a1:F

    .line 144
    .line 145
    int-to-float v0, v0

    .line 146
    int-to-float v1, v1

    .line 147
    iget-object v3, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Y0:Landroid/graphics/RectF;

    .line 148
    .line 149
    invoke-virtual {v3, v2, v2, v0, v1}, Landroid/graphics/RectF;->set(FFFF)V

    .line 150
    .line 151
    .line 152
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 153
    .line 154
    invoke-virtual {v0, v3}, Ll3/a;->c(Landroid/graphics/RectF;)V

    .line 155
    .line 156
    .line 157
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 158
    .line 159
    invoke-virtual {p0}, Landroid/view/View;->getLeft()I

    .line 160
    .line 161
    .line 162
    move-result v1

    .line 163
    int-to-float v1, v1

    .line 164
    invoke-virtual {p0}, Landroid/view/View;->getTranslationX()F

    .line 165
    .line 166
    .line 167
    move-result v2

    .line 168
    add-float/2addr v2, v1

    .line 169
    invoke-virtual {v0, v2}, Ll3/a;->e(F)V

    .line 170
    .line 171
    .line 172
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 173
    .line 174
    invoke-virtual {p0}, Landroid/view/View;->getTop()I

    .line 175
    .line 176
    .line 177
    move-result v1

    .line 178
    int-to-float v1, v1

    .line 179
    invoke-virtual {p0}, Landroid/view/View;->getTranslationY()F

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    add-float/2addr v2, v1

    .line 184
    invoke-virtual {v0, v2}, Ll3/a;->f(F)V

    .line 185
    .line 186
    .line 187
    :cond_5
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 188
    .line 189
    invoke-virtual {p0, v0}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 190
    .line 191
    .line 192
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 193
    .line 194
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    .line 195
    .line 196
    .line 197
    :cond_6
    return-void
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

.method public getNoOfPages()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->R0:I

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

.method public getVisibleDotCounts()I
    .locals 1

    const/4 v0, 0x5

    return v0
.end method

.method public final i0(I)I
    .locals 3

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->R0:I

    .line 2
    .line 3
    const/4 v1, 0x5

    .line 4
    if-gt v0, v1, :cond_0

    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    add-int/lit8 v1, v0, -0x5

    .line 8
    .line 9
    const/4 v2, 0x2

    .line 10
    if-gt p1, v2, :cond_1

    .line 11
    .line 12
    :goto_0
    const/4 p1, 0x0

    .line 13
    return p1

    .line 14
    :cond_1
    add-int/lit8 v0, v0, -0x3

    .line 15
    .line 16
    if-lt p1, v0, :cond_2

    .line 17
    .line 18
    return v1

    .line 19
    :cond_2
    sub-int/2addr p1, v2

    .line 20
    invoke-static {p1, v1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->j0(II)I

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    return p1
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

.method public final k0()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->d1:Lcom/anagh/openliquid/internal/x1;

    .line 2
    .line 3
    invoke-virtual {p0, v0}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    .line 4
    .line 5
    .line 6
    iget v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->V0:I

    .line 7
    .line 8
    add-int/lit8 v0, v0, 0x1

    .line 9
    .line 10
    iput v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->V0:I

    .line 11
    .line 12
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 21
    .line 22
    .line 23
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 24
    .line 25
    const/4 v1, 0x0

    .line 26
    invoke-virtual {v0, v1}, Landroid/view/View;->setAlpha(F)V

    .line 27
    .line 28
    .line 29
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 30
    .line 31
    const/16 v1, 0x8

    .line 32
    .line 33
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 34
    .line 35
    .line 36
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->P0:Lcom/anagh/openliquid/internal/DotsView;

    .line 37
    .line 38
    if-eqz v0, :cond_1

    .line 39
    .line 40
    invoke-virtual {v0}, Landroid/view/View;->animate()Landroid/view/ViewPropertyAnimator;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->cancel()V

    .line 45
    .line 46
    .line 47
    const/high16 v1, 0x3f800000    # 1.0f

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Landroid/view/ViewPropertyAnimator;->alpha(F)Landroid/view/ViewPropertyAnimator;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-wide/16 v1, 0xb4

    .line 54
    .line 55
    invoke-virtual {v0, v1, v2}, Landroid/view/ViewPropertyAnimator;->setDuration(J)Landroid/view/ViewPropertyAnimator;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    invoke-virtual {v0}, Landroid/view/ViewPropertyAnimator;->start()V

    .line 60
    .line 61
    .line 62
    :cond_1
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

.method public final l0(Z)V
    .locals 25

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget-object v1, v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->P0:Lcom/anagh/openliquid/internal/DotsView;

    .line 4
    .line 5
    if-eqz v1, :cond_17

    .line 6
    .line 7
    iget v2, v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->R0:I

    .line 8
    .line 9
    iget v3, v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->S0:I

    .line 10
    .line 11
    iget v4, v0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->T0:I

    .line 12
    .line 13
    const/4 v7, 0x0

    .line 14
    invoke-static {v7, v2}, Ljava/lang/Math;->max(II)I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    if-nez v2, :cond_0

    .line 19
    .line 20
    const/4 v5, 0x0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    add-int/lit8 v5, v2, -0x1

    .line 23
    .line 24
    if-gez v3, :cond_1

    .line 25
    .line 26
    const/4 v3, 0x0

    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    .line 29
    .line 30
    .line 31
    move-result v3

    .line 32
    :goto_0
    move v5, v3

    .line 33
    :goto_1
    const/4 v3, 0x5

    .line 34
    if-gt v2, v3, :cond_2

    .line 35
    .line 36
    const/4 v4, 0x0

    .line 37
    goto :goto_3

    .line 38
    :cond_2
    add-int/lit8 v3, v2, -0x5

    .line 39
    .line 40
    if-gez v4, :cond_3

    .line 41
    .line 42
    const/4 v3, 0x0

    .line 43
    goto :goto_2

    .line 44
    :cond_3
    invoke-static {v4, v3}, Ljava/lang/Math;->min(II)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    :goto_2
    move v4, v3

    .line 49
    :goto_3
    iget v3, v1, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 50
    .line 51
    if-ne v2, v3, :cond_4

    .line 52
    .line 53
    iget v6, v1, Lcom/anagh/openliquid/internal/DotsView;->x:I

    .line 54
    .line 55
    if-ne v5, v6, :cond_4

    .line 56
    .line 57
    iget v6, v1, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 58
    .line 59
    if-ne v4, v6, :cond_4

    .line 60
    .line 61
    goto/16 :goto_10

    .line 62
    .line 63
    :cond_4
    if-eqz p1, :cond_15

    .line 64
    .line 65
    if-ne v2, v3, :cond_15

    .line 66
    .line 67
    if-lez v2, :cond_15

    .line 68
    .line 69
    iget v3, v1, Lcom/anagh/openliquid/internal/DotsView;->x:I

    .line 70
    .line 71
    if-eq v5, v3, :cond_15

    .line 72
    .line 73
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 74
    .line 75
    .line 76
    move-result v3

    .line 77
    if-lez v3, :cond_15

    .line 78
    .line 79
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 80
    .line 81
    .line 82
    move-result-wide v8

    .line 83
    invoke-virtual {v1, v8, v9}, Lcom/anagh/openliquid/internal/DotsView;->a(J)F

    .line 84
    .line 85
    .line 86
    move-result v3

    .line 87
    const/4 v6, 0x0

    .line 88
    :goto_4
    iget v8, v1, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 89
    .line 90
    iget-object v9, v1, Lcom/anagh/openliquid/internal/DotsView;->u:[F

    .line 91
    .line 92
    iget-object v10, v1, Lcom/anagh/openliquid/internal/DotsView;->o:[F

    .line 93
    .line 94
    iget-object v11, v1, Lcom/anagh/openliquid/internal/DotsView;->s:[F

    .line 95
    .line 96
    iget-object v12, v1, Lcom/anagh/openliquid/internal/DotsView;->q:[F

    .line 97
    .line 98
    iget-object v13, v1, Lcom/anagh/openliquid/internal/DotsView;->v:[F

    .line 99
    .line 100
    iget-object v14, v1, Lcom/anagh/openliquid/internal/DotsView;->t:[F

    .line 101
    .line 102
    iget-object v15, v1, Lcom/anagh/openliquid/internal/DotsView;->r:[F

    .line 103
    .line 104
    iget-object v7, v1, Lcom/anagh/openliquid/internal/DotsView;->p:[F

    .line 105
    .line 106
    if-ge v6, v8, :cond_5

    .line 107
    .line 108
    aget v8, v10, v6

    .line 109
    .line 110
    aget v7, v7, v6

    .line 111
    .line 112
    invoke-static {v8, v7, v3}, Lcom/anagh/openliquid/internal/DotsView;->b(FFF)F

    .line 113
    .line 114
    .line 115
    move-result v7

    .line 116
    aput v7, v10, v6

    .line 117
    .line 118
    aget v7, v12, v6

    .line 119
    .line 120
    aget v8, v15, v6

    .line 121
    .line 122
    invoke-static {v7, v8, v3}, Lcom/anagh/openliquid/internal/DotsView;->b(FFF)F

    .line 123
    .line 124
    .line 125
    move-result v7

    .line 126
    aput v7, v12, v6

    .line 127
    .line 128
    aget v7, v11, v6

    .line 129
    .line 130
    aget v8, v14, v6

    .line 131
    .line 132
    invoke-static {v7, v8, v3}, Lcom/anagh/openliquid/internal/DotsView;->b(FFF)F

    .line 133
    .line 134
    .line 135
    move-result v7

    .line 136
    aput v7, v11, v6

    .line 137
    .line 138
    aget v7, v9, v6

    .line 139
    .line 140
    aget v8, v13, v6

    .line 141
    .line 142
    invoke-static {v7, v8, v3}, Lcom/anagh/openliquid/internal/DotsView;->b(FFF)F

    .line 143
    .line 144
    .line 145
    move-result v7

    .line 146
    aput v7, v9, v6

    .line 147
    .line 148
    add-int/lit8 v6, v6, 0x1

    .line 149
    .line 150
    const/4 v7, 0x0

    .line 151
    goto :goto_4

    .line 152
    :cond_5
    const/4 v8, 0x0

    .line 153
    iput-boolean v8, v1, Lcom/anagh/openliquid/internal/DotsView;->A:Z

    .line 154
    .line 155
    move-object/from16 v16, v9

    .line 156
    .line 157
    const-wide/16 v8, 0x0

    .line 158
    .line 159
    iput-wide v8, v1, Lcom/anagh/openliquid/internal/DotsView;->B:J

    .line 160
    .line 161
    const/4 v3, 0x0

    .line 162
    const/4 v6, 0x0

    .line 163
    :goto_5
    iget v8, v1, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 164
    .line 165
    iget-object v9, v1, Lcom/anagh/openliquid/internal/DotsView;->n:[I

    .line 166
    .line 167
    if-ge v3, v8, :cond_8

    .line 168
    .line 169
    aget v8, v16, v3

    .line 170
    .line 171
    const v17, 0x38d1b717    # 1.0E-4f

    .line 172
    .line 173
    .line 174
    cmpg-float v8, v8, v17

    .line 175
    .line 176
    if-gtz v8, :cond_6

    .line 177
    .line 178
    goto :goto_6

    .line 179
    :cond_6
    if-eq v6, v3, :cond_7

    .line 180
    .line 181
    aget v8, v9, v3

    .line 182
    .line 183
    aput v8, v9, v6

    .line 184
    .line 185
    aget v8, v10, v3

    .line 186
    .line 187
    aput v8, v10, v6

    .line 188
    .line 189
    aget v8, v7, v3

    .line 190
    .line 191
    aput v8, v7, v6

    .line 192
    .line 193
    aget v8, v12, v3

    .line 194
    .line 195
    aput v8, v12, v6

    .line 196
    .line 197
    aget v8, v15, v3

    .line 198
    .line 199
    aput v8, v15, v6

    .line 200
    .line 201
    aget v8, v11, v3

    .line 202
    .line 203
    aput v8, v11, v6

    .line 204
    .line 205
    aget v8, v14, v3

    .line 206
    .line 207
    aput v8, v14, v6

    .line 208
    .line 209
    aget v8, v16, v3

    .line 210
    .line 211
    aput v8, v16, v6

    .line 212
    .line 213
    aget v8, v13, v3

    .line 214
    .line 215
    aput v8, v13, v6

    .line 216
    .line 217
    :cond_7
    add-int/lit8 v6, v6, 0x1

    .line 218
    .line 219
    :goto_6
    add-int/lit8 v3, v3, 0x1

    .line 220
    .line 221
    goto :goto_5

    .line 222
    :cond_8
    iput v6, v1, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 223
    .line 224
    iget v3, v1, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 225
    .line 226
    iget v8, v1, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 227
    .line 228
    invoke-static {v8, v3}, Lcom/anagh/openliquid/internal/DotsView;->g(II)I

    .line 229
    .line 230
    .line 231
    move-result v3

    .line 232
    invoke-static {v4, v2}, Lcom/anagh/openliquid/internal/DotsView;->g(II)I

    .line 233
    .line 234
    .line 235
    move-result v6

    .line 236
    iput v2, v1, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 237
    .line 238
    iput v5, v1, Lcom/anagh/openliquid/internal/DotsView;->x:I

    .line 239
    .line 240
    iput v4, v1, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 241
    .line 242
    const/4 v2, 0x0

    .line 243
    :goto_7
    iget v0, v1, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 244
    .line 245
    const v17, 0x3f008081

    .line 246
    .line 247
    .line 248
    const/high16 v18, 0x3f800000    # 1.0f

    .line 249
    .line 250
    const/16 v19, 0x0

    .line 251
    .line 252
    const/16 v20, -0x1

    .line 253
    .line 254
    if-ge v2, v0, :cond_c

    .line 255
    .line 256
    move v0, v2

    .line 257
    aget v2, v9, v0

    .line 258
    .line 259
    move/from16 v21, v3

    .line 260
    .line 261
    sub-int v3, v2, v4

    .line 262
    .line 263
    if-ltz v3, :cond_a

    .line 264
    .line 265
    if-ge v3, v6, :cond_a

    .line 266
    .line 267
    invoke-virtual {v1, v3, v6}, Lcom/anagh/openliquid/internal/DotsView;->h(II)F

    .line 268
    .line 269
    .line 270
    move-result v19

    .line 271
    aput v19, v7, v0

    .line 272
    .line 273
    move/from16 v24, v21

    .line 274
    .line 275
    move/from16 v21, v0

    .line 276
    .line 277
    move/from16 v0, v24

    .line 278
    .line 279
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/DotsView;->d(IIIII)F

    .line 280
    .line 281
    .line 282
    move-result v3

    .line 283
    aput v3, v15, v21

    .line 284
    .line 285
    if-ne v2, v5, :cond_9

    .line 286
    .line 287
    const/high16 v17, 0x3f800000    # 1.0f

    .line 288
    .line 289
    :cond_9
    aput v17, v14, v21

    .line 290
    .line 291
    aput v18, v13, v21

    .line 292
    .line 293
    goto :goto_9

    .line 294
    :cond_a
    move/from16 v24, v21

    .line 295
    .line 296
    move/from16 v21, v0

    .line 297
    .line 298
    move/from16 v0, v24

    .line 299
    .line 300
    if-ge v2, v4, :cond_b

    .line 301
    .line 302
    const/4 v2, -0x1

    .line 303
    goto :goto_8

    .line 304
    :cond_b
    move v2, v6

    .line 305
    :goto_8
    invoke-virtual {v1, v2, v6}, Lcom/anagh/openliquid/internal/DotsView;->h(II)F

    .line 306
    .line 307
    .line 308
    move-result v2

    .line 309
    aput v2, v7, v21

    .line 310
    .line 311
    aget v2, v12, v21

    .line 312
    .line 313
    aput v2, v15, v21

    .line 314
    .line 315
    aget v2, v11, v21

    .line 316
    .line 317
    aput v2, v14, v21

    .line 318
    .line 319
    aput v19, v13, v21

    .line 320
    .line 321
    :goto_9
    add-int/lit8 v2, v21, 0x1

    .line 322
    .line 323
    move v3, v0

    .line 324
    goto :goto_7

    .line 325
    :cond_c
    move v0, v3

    .line 326
    const/4 v3, 0x0

    .line 327
    :goto_a
    if-ge v3, v6, :cond_13

    .line 328
    .line 329
    add-int v2, v4, v3

    .line 330
    .line 331
    move/from16 v21, v4

    .line 332
    .line 333
    move-object/from16 v22, v7

    .line 334
    .line 335
    const/4 v4, 0x0

    .line 336
    :goto_b
    iget v7, v1, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 337
    .line 338
    if-ge v4, v7, :cond_e

    .line 339
    .line 340
    move/from16 v23, v4

    .line 341
    .line 342
    aget v4, v9, v23

    .line 343
    .line 344
    if-ne v4, v2, :cond_d

    .line 345
    .line 346
    move/from16 v4, v23

    .line 347
    .line 348
    goto :goto_c

    .line 349
    :cond_d
    add-int/lit8 v4, v23, 0x1

    .line 350
    .line 351
    goto :goto_b

    .line 352
    :cond_e
    const/4 v4, -0x1

    .line 353
    :goto_c
    if-ltz v4, :cond_f

    .line 354
    .line 355
    move/from16 v4, v21

    .line 356
    .line 357
    goto :goto_f

    .line 358
    :cond_f
    const/16 v4, 0x8

    .line 359
    .line 360
    if-lt v7, v4, :cond_10

    .line 361
    .line 362
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/DotsView;->c()V

    .line 363
    .line 364
    .line 365
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 366
    .line 367
    .line 368
    return-void

    .line 369
    :cond_10
    add-int/lit8 v4, v7, 0x1

    .line 370
    .line 371
    iput v4, v1, Lcom/anagh/openliquid/internal/DotsView;->z:I

    .line 372
    .line 373
    if-ge v2, v8, :cond_11

    .line 374
    .line 375
    const/4 v4, -0x1

    .line 376
    goto :goto_d

    .line 377
    :cond_11
    move v4, v0

    .line 378
    :goto_d
    if-ne v2, v5, :cond_12

    .line 379
    .line 380
    const/high16 v23, 0x3f800000    # 1.0f

    .line 381
    .line 382
    goto :goto_e

    .line 383
    :cond_12
    const v23, 0x3f008081

    .line 384
    .line 385
    .line 386
    :goto_e
    aput v2, v9, v7

    .line 387
    .line 388
    invoke-virtual {v1, v4, v0}, Lcom/anagh/openliquid/internal/DotsView;->h(II)F

    .line 389
    .line 390
    .line 391
    move-result v4

    .line 392
    aput v4, v10, v7

    .line 393
    .line 394
    invoke-virtual {v1, v3, v6}, Lcom/anagh/openliquid/internal/DotsView;->h(II)F

    .line 395
    .line 396
    .line 397
    move-result v4

    .line 398
    aput v4, v22, v7

    .line 399
    .line 400
    aput v19, v12, v7

    .line 401
    .line 402
    move/from16 v4, v21

    .line 403
    .line 404
    invoke-virtual/range {v1 .. v6}, Lcom/anagh/openliquid/internal/DotsView;->d(IIIII)F

    .line 405
    .line 406
    .line 407
    move-result v2

    .line 408
    aput v2, v15, v7

    .line 409
    .line 410
    aput v23, v14, v7

    .line 411
    .line 412
    aput v23, v11, v7

    .line 413
    .line 414
    aput v19, v16, v7

    .line 415
    .line 416
    aput v18, v13, v7

    .line 417
    .line 418
    :goto_f
    add-int/lit8 v3, v3, 0x1

    .line 419
    .line 420
    move-object/from16 v7, v22

    .line 421
    .line 422
    goto :goto_a

    .line 423
    :cond_13
    if-eq v0, v6, :cond_14

    .line 424
    .line 425
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 426
    .line 427
    .line 428
    :cond_14
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    .line 429
    .line 430
    .line 431
    move-result-wide v2

    .line 432
    iput-wide v2, v1, Lcom/anagh/openliquid/internal/DotsView;->B:J

    .line 433
    .line 434
    const/4 v0, 0x1

    .line 435
    iput-boolean v0, v1, Lcom/anagh/openliquid/internal/DotsView;->A:Z

    .line 436
    .line 437
    invoke-virtual {v1}, Landroid/view/View;->postInvalidateOnAnimation()V

    .line 438
    .line 439
    .line 440
    return-void

    .line 441
    :cond_15
    iget v0, v1, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 442
    .line 443
    iget v3, v1, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 444
    .line 445
    invoke-static {v0, v3}, Lcom/anagh/openliquid/internal/DotsView;->g(II)I

    .line 446
    .line 447
    .line 448
    move-result v0

    .line 449
    iput v2, v1, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 450
    .line 451
    iput v5, v1, Lcom/anagh/openliquid/internal/DotsView;->x:I

    .line 452
    .line 453
    iput v4, v1, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 454
    .line 455
    invoke-virtual {v1}, Lcom/anagh/openliquid/internal/DotsView;->c()V

    .line 456
    .line 457
    .line 458
    iget v2, v1, Lcom/anagh/openliquid/internal/DotsView;->y:I

    .line 459
    .line 460
    iget v3, v1, Lcom/anagh/openliquid/internal/DotsView;->w:I

    .line 461
    .line 462
    invoke-static {v2, v3}, Lcom/anagh/openliquid/internal/DotsView;->g(II)I

    .line 463
    .line 464
    .line 465
    move-result v2

    .line 466
    if-eq v0, v2, :cond_16

    .line 467
    .line 468
    invoke-virtual {v1}, Landroid/view/View;->requestLayout()V

    .line 469
    .line 470
    .line 471
    :cond_16
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 472
    .line 473
    .line 474
    :cond_17
    :goto_10
    return-void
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

.method public final onAttachedToWindow()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->W0:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    if-nez v0, :cond_0

    .line 16
    .line 17
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropBitmap()Landroid/graphics/Bitmap;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    if-nez v0, :cond_0

    .line 22
    .line 23
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->c1:Lcom/anagh/openliquid/internal/Launcher;

    .line 24
    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    if-eqz v1, :cond_0

    .line 32
    .line 33
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onAttachedToWindow()V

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

.method public final onFinishInflate()V
    .locals 6

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a031a

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lcom/anagh/openliquid/internal/DotsView;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->P0:Lcom/anagh/openliquid/internal/DotsView;

    .line 14
    .line 15
    const v0, 0x7f0a047e

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    check-cast v0, Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 25
    .line 26
    const/4 v1, 0x0

    .line 27
    if-eqz v0, :cond_0

    .line 28
    .line 29
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_0

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v0, 0x0

    .line 38
    :goto_0
    iget-object v2, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->P0:Lcom/anagh/openliquid/internal/DotsView;

    .line 39
    .line 40
    const/high16 v3, 0x3f800000    # 1.0f

    .line 41
    .line 42
    const/4 v4, 0x0

    .line 43
    if-eqz v2, :cond_2

    .line 44
    .line 45
    if-eqz v0, :cond_1

    .line 46
    .line 47
    const/4 v5, 0x0

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    const/high16 v5, 0x3f800000    # 1.0f

    .line 50
    .line 51
    :goto_1
    invoke-virtual {v2, v5}, Landroid/view/View;->setAlpha(F)V

    .line 52
    .line 53
    .line 54
    :cond_2
    iget-object v2, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 55
    .line 56
    if-eqz v2, :cond_4

    .line 57
    .line 58
    if-eqz v0, :cond_3

    .line 59
    .line 60
    goto :goto_2

    .line 61
    :cond_3
    const/4 v3, 0x0

    .line 62
    :goto_2
    invoke-virtual {v2, v3}, Landroid/view/View;->setAlpha(F)V

    .line 63
    .line 64
    .line 65
    :cond_4
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->l0(Z)V

    .line 66
    .line 67
    .line 68
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->W0:Z

    .line 69
    .line 70
    if-eqz v0, :cond_5

    .line 71
    .line 72
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_5

    .line 77
    .line 78
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropManager()Lm3/e;

    .line 79
    .line 80
    .line 81
    move-result-object v0

    .line 82
    if-nez v0, :cond_5

    .line 83
    .line 84
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getBackdropBitmap()Landroid/graphics/Bitmap;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-nez v0, :cond_5

    .line 89
    .line 90
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->c1:Lcom/anagh/openliquid/internal/Launcher;

    .line 91
    .line 92
    if-eqz v0, :cond_5

    .line 93
    .line 94
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 95
    .line 96
    .line 97
    move-result-object v1

    .line 98
    if-eqz v1, :cond_5

    .line 99
    .line 100
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/Launcher;->getLiquidGlassBackdropManager()Lm3/e;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setBackdropManager(Lm3/e;)V

    .line 105
    .line 106
    .line 107
    :cond_5
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Z0:Landroid/graphics/Rect;

    .line 2
    .line 3
    invoke-super/range {p0 .. p5}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onLayout(ZIIII)V

    .line 4
    .line 5
    .line 6
    move p4, p3

    .line 7
    move p3, p2

    .line 8
    move p2, p1

    .line 9
    move-object p1, p0

    .line 10
    iget-boolean p5, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->W0:Z

    .line 11
    .line 12
    if-eqz p5, :cond_1

    .line 13
    .line 14
    :try_start_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 15
    .line 16
    .line 17
    move-result p5

    .line 18
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz p2, :cond_1

    .line 23
    .line 24
    if-lez p5, :cond_1

    .line 25
    .line 26
    if-lez v1, :cond_1

    .line 27
    .line 28
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 29
    .line 30
    .line 31
    move-result p2

    .line 32
    if-eqz p2, :cond_0

    .line 33
    .line 34
    const/4 p2, 0x0

    .line 35
    invoke-virtual {p0, p2}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 36
    .line 37
    .line 38
    goto :goto_0

    .line 39
    :catchall_0
    move-exception v0

    .line 40
    move-object p2, v0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const/4 p2, 0x0

    .line 43
    invoke-virtual {v0, p2, p2, p5, v1}, Landroid/graphics/Rect;->set(IIII)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {p0, v0}, Landroid/view/View;->setClipBounds(Landroid/graphics/Rect;)V

    .line 47
    .line 48
    .line 49
    :goto_0
    int-to-float p2, p3

    .line 50
    iput p2, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->a1:F

    .line 51
    .line 52
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 53
    .line 54
    .line 55
    move-result p3

    .line 56
    if-nez p3, :cond_1

    .line 57
    .line 58
    iget-object p3, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 59
    .line 60
    if-eqz p3, :cond_1

    .line 61
    .line 62
    iget-object p3, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Y0:Landroid/graphics/RectF;

    .line 63
    .line 64
    int-to-float p5, p5

    .line 65
    int-to-float v0, v1

    .line 66
    const/4 v1, 0x0

    .line 67
    :try_start_1
    invoke-virtual {p3, v1, v1, p5, v0}, Landroid/graphics/RectF;->set(FFFF)V

    .line 68
    .line 69
    .line 70
    iget-object p5, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 71
    .line 72
    invoke-virtual {p5, p3}, Ll3/a;->c(Landroid/graphics/RectF;)V

    .line 73
    .line 74
    .line 75
    iget-object p3, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 76
    .line 77
    invoke-virtual {p3, p2}, Ll3/a;->e(F)V

    .line 78
    .line 79
    .line 80
    iget-object p2, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 81
    .line 82
    int-to-float p3, p4

    .line 83
    invoke-virtual {p2, p3}, Ll3/a;->f(F)V

    .line 84
    .line 85
    .line 86
    iget-object p2, p1, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 87
    .line 88
    invoke-virtual {p0, p2}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 89
    .line 90
    .line 91
    return-void

    .line 92
    :goto_1
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 93
    .line 94
    .line 95
    :cond_1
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

.method public setActiveMarker(I)V
    .locals 7

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->R0:I

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 5
    .line 6
    iput v1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->U0:I

    .line 7
    .line 8
    iput v1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->S0:I

    .line 9
    .line 10
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->l0(Z)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :cond_0
    const/4 v2, 0x1

    .line 15
    sub-int/2addr v0, v2

    .line 16
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->j0(II)I

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    iput p1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->U0:I

    .line 21
    .line 22
    if-ltz p1, :cond_9

    .line 23
    .line 24
    iget v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->R0:I

    .line 25
    .line 26
    if-lt p1, v0, :cond_1

    .line 27
    .line 28
    goto :goto_2

    .line 29
    :cond_1
    iput p1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->U0:I

    .line 30
    .line 31
    iget v3, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->S0:I

    .line 32
    .line 33
    if-ne p1, v3, :cond_2

    .line 34
    .line 35
    goto :goto_2

    .line 36
    :cond_2
    iput p1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->S0:I

    .line 37
    .line 38
    iget v4, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->T0:I

    .line 39
    .line 40
    const/4 v5, 0x5

    .line 41
    if-gt v0, v5, :cond_3

    .line 42
    .line 43
    const/4 p1, 0x0

    .line 44
    goto :goto_1

    .line 45
    :cond_3
    sub-int/2addr v0, v5

    .line 46
    invoke-static {v4, v0}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->j0(II)I

    .line 47
    .line 48
    .line 49
    move-result v4

    .line 50
    sub-int v5, p1, v3

    .line 51
    .line 52
    invoke-static {v5}, Ljava/lang/Math;->abs(I)I

    .line 53
    .line 54
    .line 55
    move-result v5

    .line 56
    if-le v5, v2, :cond_4

    .line 57
    .line 58
    add-int/lit8 p1, p1, -0x2

    .line 59
    .line 60
    invoke-static {p1, v0}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->j0(II)I

    .line 61
    .line 62
    .line 63
    move-result p1

    .line 64
    goto :goto_1

    .line 65
    :cond_4
    sub-int v5, v3, v4

    .line 66
    .line 67
    if-le p1, v3, :cond_5

    .line 68
    .line 69
    const/4 v6, 0x3

    .line 70
    if-lt v5, v6, :cond_5

    .line 71
    .line 72
    add-int/lit8 v4, v4, 0x1

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :cond_5
    if-ge p1, v3, :cond_6

    .line 76
    .line 77
    if-gt v5, v2, :cond_6

    .line 78
    .line 79
    add-int/lit8 v4, v4, -0x1

    .line 80
    .line 81
    :cond_6
    :goto_0
    invoke-static {v4, v0}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->j0(II)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    :goto_1
    iput p1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->T0:I

    .line 86
    .line 87
    iget-object p1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->Q0:Lcom/anagh/openliquid/internal/util/TextViewCustomFont;

    .line 88
    .line 89
    if-eqz p1, :cond_7

    .line 90
    .line 91
    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    .line 92
    .line 93
    .line 94
    move-result p1

    .line 95
    if-eqz p1, :cond_8

    .line 96
    .line 97
    :cond_7
    const/4 v1, 0x1

    .line 98
    :cond_8
    invoke-virtual {p0, v1}, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->l0(Z)V

    .line 99
    .line 100
    .line 101
    :cond_9
    :goto_2
    return-void
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public setHasBackground(Z)V
    .locals 2

    .line 1
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->W0:Z

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->b1:F

    .line 6
    .line 7
    const/4 v1, 0x0

    .line 8
    cmpg-float v0, v0, v1

    .line 9
    .line 10
    if-gtz v0, :cond_0

    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    const v1, 0x7f0700ff

    .line 17
    .line 18
    .line 19
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    int-to-float v0, v0

    .line 24
    iput v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->b1:F

    .line 25
    .line 26
    const/high16 v0, 0x3f800000    # 1.0f

    .line 27
    .line 28
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setCornerRadiusFraction(F)V

    .line 29
    .line 30
    .line 31
    const/high16 v0, 0x3f000000    # 0.5f

    .line 32
    .line 33
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionHeightFraction(F)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setRefractionAmountFraction(F)V

    .line 37
    .line 38
    .line 39
    :cond_0
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setGlassEnabled(Z)V

    .line 40
    .line 41
    .line 42
    if-nez p1, :cond_2

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->getRenderer()Lm3/m;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_1

    .line 49
    .line 50
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->M()V

    .line 51
    .line 52
    .line 53
    :cond_1
    const/4 p1, 0x0

    .line 54
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    .line 55
    .line 56
    .line 57
    :cond_2
    return-void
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

.method public setMarkerScale(F)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->P0:Lcom/anagh/openliquid/internal/DotsView;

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
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->P0:Lcom/anagh/openliquid/internal/DotsView;

    .line 13
    .line 14
    invoke-virtual {v0, p1}, Landroid/view/View;->setScaleX(F)V

    .line 15
    .line 16
    .line 17
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->P0:Lcom/anagh/openliquid/internal/DotsView;

    .line 18
    .line 19
    invoke-virtual {v0, p1}, Landroid/view/View;->setScaleY(F)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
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
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->W0:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    iget v1, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->a1:F

    .line 23
    .line 24
    add-float/2addr p1, v1

    .line 25
    invoke-virtual {v0, p1}, Ll3/a;->e(F)V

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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setTranslationY(F)V
    .locals 1

    .line 1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->setTranslationY(F)V

    .line 2
    .line 3
    .line 4
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->W0:Z

    .line 5
    .line 6
    if-eqz v0, :cond_1

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 9
    .line 10
    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 15
    .line 16
    .line 17
    return-void

    .line 18
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/PageIndicatorSpotlight;->X0:Ll3/a;

    .line 19
    .line 20
    if-eqz v0, :cond_1

    .line 21
    .line 22
    invoke-virtual {v0, p1}, Ll3/a;->f(F)V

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
.end method
