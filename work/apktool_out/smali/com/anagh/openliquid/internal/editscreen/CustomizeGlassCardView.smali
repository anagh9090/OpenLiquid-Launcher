.class public Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;
.super Lcom/anagh/openliquid/internal/core/LiquidGlassView;
.source "SourceFile"


# instance fields
.field public final P0:I

.field public final Q0:I

.field public final R0:I

.field public final S0:I

.field public final T0:I

.field public final U0:I

.field public V0:I

.field public W0:I

.field public X0:I

.field public Y0:Landroid/view/View;

.field public Z0:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

.field public a1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

.field public b1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

.field public c1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

.field public d1:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

.field public e1:Lcom/anagh/openliquid/customui/ColorSeekBar;

.field public final f1:[Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

.field public g1:Landroid/graphics/drawable/GradientDrawable;

.field public h1:I

.field public i1:I

.field public j1:I

.field public k1:I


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
    iput v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->W0:I

    .line 6
    .line 7
    const/4 p1, 0x4

    .line 8
    new-array p1, p1, [Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 9
    .line 10
    iput-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->f1:[Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 11
    .line 12
    const/4 p1, -0x1

    .line 13
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->h1:I

    .line 14
    .line 15
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->i1:I

    .line 16
    .line 17
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->j1:I

    .line 18
    .line 19
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->k1:I

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    const p2, 0x7f0700a7

    .line 26
    .line 27
    .line 28
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 29
    .line 30
    .line 31
    move-result p1

    .line 32
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->P0:I

    .line 33
    .line 34
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 35
    .line 36
    .line 37
    move-result-object p1

    .line 38
    const p2, 0x7f0700b0

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 42
    .line 43
    .line 44
    move-result p1

    .line 45
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Q0:I

    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 48
    .line 49
    .line 50
    move-result-object p2

    .line 51
    const v1, 0x7f0700af

    .line 52
    .line 53
    .line 54
    invoke-virtual {p2, v1}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 55
    .line 56
    .line 57
    move-result p2

    .line 58
    iput p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->R0:I

    .line 59
    .line 60
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    const v2, 0x7f0700ad

    .line 65
    .line 66
    .line 67
    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 68
    .line 69
    .line 70
    move-result v1

    .line 71
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->S0:I

    .line 72
    .line 73
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    const v3, 0x7f0700ac

    .line 78
    .line 79
    .line 80
    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 81
    .line 82
    .line 83
    move-result v2

    .line 84
    iput v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->T0:I

    .line 85
    .line 86
    add-int/2addr p1, p2

    .line 87
    add-int/2addr v1, v2

    .line 88
    invoke-static {p1, v1}, Ljava/lang/Math;->max(II)I

    .line 89
    .line 90
    .line 91
    move-result p1

    .line 92
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->U0:I

    .line 93
    .line 94
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

    .line 95
    .line 96
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 97
    .line 98
    .line 99
    move-result-object p1

    .line 100
    const p2, 0x7f0701ec

    .line 101
    .line 102
    .line 103
    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    .line 104
    .line 105
    .line 106
    move-result p1

    .line 107
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 108
    .line 109
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 110
    .line 111
    .line 112
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipToPadding(Z)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->setSnowflakesEnabled(Z)V

    .line 116
    .line 117
    .line 118
    return-void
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


# virtual methods
.method public final E()Z
    .locals 1

    .line 1
    const/4 v0, 0x0

    return v0
.end method

.method public final d0()V
    .locals 1

    .line 1
    invoke-super {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->d0()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->g1:Landroid/graphics/drawable/GradientDrawable;

    .line 11
    .line 12
    if-eqz v0, :cond_0

    .line 13
    .line 14
    const/4 v0, 0x0

    .line 15
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->l0()V

    .line 19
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

.method public getCurrentTopOffsetPx()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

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

.method public getExtraRevealHeightPx()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->W0:I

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

.method public getGlassHeight()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 6
    .line 7
    sub-int/2addr v0, v1

    .line 8
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

    .line 9
    .line 10
    sub-int/2addr v0, v1

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result v0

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

.method public getGlassLeft()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    return v0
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

.method public getGlassTop()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    return v0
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

.method public getGlassWidth()I
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 6
    .line 7
    mul-int/lit8 v1, v1, 0x2

    .line 8
    .line 9
    sub-int/2addr v0, v1

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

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

.method public getSeekBarTargetRevealHeightPx()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->S0:I

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->T0:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    return v0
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

.method public getSwitchTargetRevealHeightPx()I
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Q0:I

    .line 2
    .line 3
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->R0:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    return v0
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

.method public final i0()V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

    .line 2
    .line 3
    int-to-float v0, v0

    .line 4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Y0:Landroid/view/View;

    .line 5
    .line 6
    if-eqz v1, :cond_0

    .line 7
    .line 8
    invoke-virtual {v1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 9
    .line 10
    .line 11
    :cond_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Z0:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 12
    .line 13
    if-eqz v1, :cond_1

    .line 14
    .line 15
    invoke-virtual {v1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 16
    .line 17
    .line 18
    :cond_1
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->a1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 19
    .line 20
    if-eqz v1, :cond_2

    .line 21
    .line 22
    invoke-virtual {v1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 23
    .line 24
    .line 25
    :cond_2
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->b1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 26
    .line 27
    if-eqz v1, :cond_3

    .line 28
    .line 29
    invoke-virtual {v1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 30
    .line 31
    .line 32
    :cond_3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->c1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 33
    .line 34
    if-eqz v1, :cond_4

    .line 35
    .line 36
    invoke-virtual {v1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 37
    .line 38
    .line 39
    :cond_4
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->d1:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 40
    .line 41
    if-eqz v1, :cond_5

    .line 42
    .line 43
    invoke-virtual {v1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 44
    .line 45
    .line 46
    :cond_5
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->e1:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 47
    .line 48
    if-eqz v1, :cond_6

    .line 49
    .line 50
    invoke-virtual {v1, v0}, Landroid/view/View;->setTranslationY(F)V

    .line 51
    .line 52
    .line 53
    :cond_6
    return-void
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

.method public final j0()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Z0:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->f1:[Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 4
    .line 5
    const/16 v2, 0x8

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    if-eq v0, v2, :cond_0

    .line 15
    .line 16
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Z0:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 17
    .line 18
    aput-object v0, v1, v3

    .line 19
    .line 20
    const/4 v3, 0x1

    .line 21
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->a1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 22
    .line 23
    if-eqz v0, :cond_1

    .line 24
    .line 25
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eq v0, v2, :cond_1

    .line 30
    .line 31
    add-int/lit8 v0, v3, 0x1

    .line 32
    .line 33
    iget-object v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->a1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 34
    .line 35
    aput-object v4, v1, v3

    .line 36
    .line 37
    move v3, v0

    .line 38
    :cond_1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->b1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 39
    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eq v0, v2, :cond_2

    .line 47
    .line 48
    add-int/lit8 v0, v3, 0x1

    .line 49
    .line 50
    iget-object v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->b1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 51
    .line 52
    aput-object v4, v1, v3

    .line 53
    .line 54
    move v3, v0

    .line 55
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->c1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 56
    .line 57
    if-eqz v0, :cond_3

    .line 58
    .line 59
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eq v0, v2, :cond_3

    .line 64
    .line 65
    add-int/lit8 v0, v3, 0x1

    .line 66
    .line 67
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->c1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 68
    .line 69
    aput-object v2, v1, v3

    .line 70
    .line 71
    return v0

    .line 72
    :cond_3
    return v3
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

.method public final k0(FF)Z
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    const/4 v2, 0x0

    .line 10
    if-lez v0, :cond_1

    .line 11
    .line 12
    if-gtz v1, :cond_0

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    iget v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 16
    .line 17
    int-to-float v4, v3

    .line 18
    cmpl-float v4, p1, v4

    .line 19
    .line 20
    if-ltz v4, :cond_1

    .line 21
    .line 22
    sub-int/2addr v0, v3

    .line 23
    int-to-float v0, v0

    .line 24
    cmpg-float p1, p1, v0

    .line 25
    .line 26
    if-gtz p1, :cond_1

    .line 27
    .line 28
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

    .line 29
    .line 30
    int-to-float p1, p1

    .line 31
    cmpl-float p1, p2, p1

    .line 32
    .line 33
    if-ltz p1, :cond_1

    .line 34
    .line 35
    sub-int/2addr v1, v3

    .line 36
    int-to-float p1, v1

    .line 37
    cmpg-float p1, p2, p1

    .line 38
    .line 39
    if-gtz p1, :cond_1

    .line 40
    .line 41
    const/4 p1, 0x1

    .line 42
    return p1

    .line 43
    :cond_1
    :goto_0
    return v2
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

.method public final l0()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->g1:Landroid/graphics/drawable/GradientDrawable;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 6
    .line 7
    .line 8
    move-result v0

    .line 9
    if-lez v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-lez v0, :cond_0

    .line 16
    .line 17
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 20
    .line 21
    .line 22
    move-result v1

    .line 23
    iget v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 24
    .line 25
    sub-int/2addr v1, v2

    .line 26
    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    .line 27
    .line 28
    .line 29
    move-result v1

    .line 30
    const/4 v2, 0x0

    .line 31
    iget v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

    .line 32
    .line 33
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 34
    .line 35
    .line 36
    move-result v2

    .line 37
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    iget v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 42
    .line 43
    sub-int/2addr v3, v4

    .line 44
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 45
    .line 46
    .line 47
    move-result v3

    .line 48
    iget-object v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->g1:Landroid/graphics/drawable/GradientDrawable;

    .line 49
    .line 50
    invoke-virtual {v4, v0, v2, v1, v3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    .line 51
    .line 52
    .line 53
    :cond_0
    return-void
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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->onDraw(Landroid/graphics/Canvas;)V

    .line 8
    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->g1:Landroid/graphics/drawable/GradientDrawable;

    .line 12
    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    invoke-virtual {v0, p1}, Landroid/graphics/drawable/GradientDrawable;->draw(Landroid/graphics/Canvas;)V

    .line 16
    .line 17
    .line 18
    :cond_1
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public final onFinishInflate()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroid/widget/FrameLayout;->onFinishInflate()V

    .line 2
    .line 3
    .line 4
    const v0, 0x7f0a042f

    .line 5
    .line 6
    .line 7
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    iput-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Y0:Landroid/view/View;

    .line 12
    .line 13
    const v0, 0x7f0a014d

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 21
    .line 22
    iput-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Z0:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 23
    .line 24
    const v0, 0x7f0a014c

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 32
    .line 33
    iput-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->a1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 34
    .line 35
    const v0, 0x7f0a014e

    .line 36
    .line 37
    .line 38
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 43
    .line 44
    iput-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->b1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 45
    .line 46
    const v0, 0x7f0a014f

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 54
    .line 55
    iput-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->c1:Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 56
    .line 57
    const v0, 0x7f0a0158

    .line 58
    .line 59
    .line 60
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 65
    .line 66
    iput-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->d1:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 67
    .line 68
    const v0, 0x7f0a0115

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    check-cast v0, Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 76
    .line 77
    iput-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->e1:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 78
    .line 79
    return-void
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

.method public final onLayout(ZIIII)V
    .locals 9

    .line 1
    sub-int/2addr p4, p2

    .line 2
    iget p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 3
    .line 4
    mul-int/lit8 p2, p2, 0x2

    .line 5
    .line 6
    sub-int/2addr p4, p2

    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-static {p2, p4}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result p3

    .line 12
    iget p4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->P0:I

    .line 13
    .line 14
    mul-int/lit8 p5, p4, 0x2

    .line 15
    .line 16
    sub-int/2addr p3, p5

    .line 17
    invoke-static {p2, p3}, Ljava/lang/Math;->max(II)I

    .line 18
    .line 19
    .line 20
    move-result p3

    .line 21
    iget p5, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 22
    .line 23
    add-int/2addr p5, p4

    .line 24
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Y0:Landroid/view/View;

    .line 25
    .line 26
    const/16 v1, 0x8

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eq v0, v1, :cond_0

    .line 35
    .line 36
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Y0:Landroid/view/View;

    .line 37
    .line 38
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredWidth()I

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Y0:Landroid/view/View;

    .line 43
    .line 44
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 45
    .line 46
    .line 47
    move-result v2

    .line 48
    sub-int v3, p3, v0

    .line 49
    .line 50
    div-int/lit8 v3, v3, 0x2

    .line 51
    .line 52
    add-int/2addr v3, p5

    .line 53
    iget-object v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Y0:Landroid/view/View;

    .line 54
    .line 55
    add-int/2addr v0, v3

    .line 56
    add-int v5, p4, v2

    .line 57
    .line 58
    invoke-virtual {v4, v3, p4, v0, v5}, Landroid/view/View;->layout(IIII)V

    .line 59
    .line 60
    .line 61
    add-int/2addr v2, p4

    .line 62
    add-int/2addr p4, v2

    .line 63
    :cond_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->j0()I

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-lez v0, :cond_1

    .line 68
    .line 69
    div-int v2, p3, v0

    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_1
    const/4 v2, 0x0

    .line 73
    :goto_0
    if-lez v0, :cond_2

    .line 74
    .line 75
    mul-int v3, v2, v0

    .line 76
    .line 77
    sub-int/2addr p3, v3

    .line 78
    div-int/lit8 p3, p3, 0x2

    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_2
    const/4 p3, 0x0

    .line 82
    :goto_1
    add-int/2addr p3, p5

    .line 83
    const/4 v3, 0x0

    .line 84
    :goto_2
    if-ge p2, v0, :cond_3

    .line 85
    .line 86
    iget-object v4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->f1:[Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 87
    .line 88
    aget-object v4, v4, p2

    .line 89
    .line 90
    invoke-virtual {v4}, Landroid/view/View;->getMeasuredHeight()I

    .line 91
    .line 92
    .line 93
    move-result v5

    .line 94
    mul-int v6, v2, p2

    .line 95
    .line 96
    add-int/2addr v6, p3

    .line 97
    add-int v7, v6, v2

    .line 98
    .line 99
    add-int v8, p4, v5

    .line 100
    .line 101
    invoke-virtual {v4, v6, p4, v7, v8}, Landroid/view/View;->layout(IIII)V

    .line 102
    .line 103
    .line 104
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 105
    .line 106
    .line 107
    move-result v3

    .line 108
    add-int/lit8 p2, p2, 0x1

    .line 109
    .line 110
    goto :goto_2

    .line 111
    :cond_3
    add-int/2addr p4, v3

    .line 112
    iget-object p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->d1:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 113
    .line 114
    if-eqz p2, :cond_4

    .line 115
    .line 116
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 117
    .line 118
    .line 119
    move-result p2

    .line 120
    if-eq p2, v1, :cond_4

    .line 121
    .line 122
    iget p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Q0:I

    .line 123
    .line 124
    add-int/2addr p2, p4

    .line 125
    iget-object p3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->d1:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 126
    .line 127
    invoke-virtual {p3}, Landroid/view/View;->getMeasuredWidth()I

    .line 128
    .line 129
    .line 130
    move-result v0

    .line 131
    add-int/2addr v0, p5

    .line 132
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->d1:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 133
    .line 134
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 135
    .line 136
    .line 137
    move-result v2

    .line 138
    add-int/2addr v2, p2

    .line 139
    invoke-virtual {p3, p5, p2, v0, v2}, Landroid/view/View;->layout(IIII)V

    .line 140
    .line 141
    .line 142
    :cond_4
    iget-object p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->e1:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 143
    .line 144
    if-eqz p2, :cond_5

    .line 145
    .line 146
    invoke-virtual {p2}, Landroid/view/View;->getVisibility()I

    .line 147
    .line 148
    .line 149
    move-result p2

    .line 150
    if-eq p2, v1, :cond_5

    .line 151
    .line 152
    iget p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->S0:I

    .line 153
    .line 154
    add-int/2addr p4, p2

    .line 155
    iget-object p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->e1:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 156
    .line 157
    invoke-virtual {p2}, Landroid/view/View;->getMeasuredWidth()I

    .line 158
    .line 159
    .line 160
    move-result p3

    .line 161
    add-int/2addr p3, p5

    .line 162
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->e1:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 163
    .line 164
    invoke-virtual {v0}, Landroid/view/View;->getMeasuredHeight()I

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    add-int/2addr v0, p4

    .line 169
    invoke-virtual {p2, p5, p4, p3, v0}, Landroid/view/View;->layout(IIII)V

    .line 170
    .line 171
    .line 172
    :cond_5
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->i0()V

    .line 173
    .line 174
    .line 175
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->l0()V

    .line 176
    .line 177
    .line 178
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->getGlassWidth()I

    .line 179
    .line 180
    .line 181
    move-result p2

    .line 182
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->getGlassHeight()I

    .line 183
    .line 184
    .line 185
    move-result p3

    .line 186
    iget p4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

    .line 187
    .line 188
    if-nez p1, :cond_8

    .line 189
    .line 190
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->h1:I

    .line 191
    .line 192
    if-ne p2, p1, :cond_8

    .line 193
    .line 194
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->i1:I

    .line 195
    .line 196
    if-ne p3, p1, :cond_8

    .line 197
    .line 198
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->j1:I

    .line 199
    .line 200
    if-ne p4, p1, :cond_8

    .line 201
    .line 202
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 203
    .line 204
    iget p5, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->k1:I

    .line 205
    .line 206
    if-eq p1, p5, :cond_6

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :cond_6
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 210
    .line 211
    .line 212
    move-result p1

    .line 213
    if-eqz p1, :cond_7

    .line 214
    .line 215
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->b0()V

    .line 216
    .line 217
    .line 218
    :cond_7
    return-void

    .line 219
    :cond_8
    :goto_3
    iput p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->h1:I

    .line 220
    .line 221
    iput p3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->i1:I

    .line 222
    .line 223
    iput p4, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->j1:I

    .line 224
    .line 225
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 226
    .line 227
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->k1:I

    .line 228
    .line 229
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 230
    .line 231
    .line 232
    return-void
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

.method public final onMeasure(II)V
    .locals 10

    .line 1
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    iget p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 6
    .line 7
    mul-int/lit8 p2, p2, 0x2

    .line 8
    .line 9
    sub-int p2, p1, p2

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 13
    .line 14
    .line 15
    move-result p2

    .line 16
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->P0:I

    .line 17
    .line 18
    mul-int/lit8 v2, v1, 0x2

    .line 19
    .line 20
    sub-int/2addr p2, v2

    .line 21
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 22
    .line 23
    .line 24
    move-result p2

    .line 25
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Y0:Landroid/view/View;

    .line 26
    .line 27
    const/16 v3, 0x8

    .line 28
    .line 29
    if-eqz v2, :cond_0

    .line 30
    .line 31
    invoke-virtual {v2}, Landroid/view/View;->getVisibility()I

    .line 32
    .line 33
    .line 34
    move-result v2

    .line 35
    if-eq v2, v3, :cond_0

    .line 36
    .line 37
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Y0:Landroid/view/View;

    .line 38
    .line 39
    const/high16 v4, -0x80000000

    .line 40
    .line 41
    invoke-static {p2, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 46
    .line 47
    .line 48
    move-result v5

    .line 49
    invoke-virtual {v2, v4, v5}, Landroid/view/View;->measure(II)V

    .line 50
    .line 51
    .line 52
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->Y0:Landroid/view/View;

    .line 53
    .line 54
    invoke-virtual {v2}, Landroid/view/View;->getMeasuredHeight()I

    .line 55
    .line 56
    .line 57
    move-result v2

    .line 58
    goto :goto_0

    .line 59
    :cond_0
    const/4 v2, 0x0

    .line 60
    :goto_0
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->j0()I

    .line 61
    .line 62
    .line 63
    move-result v4

    .line 64
    if-lez v4, :cond_1

    .line 65
    .line 66
    div-int v5, p2, v4

    .line 67
    .line 68
    goto :goto_1

    .line 69
    :cond_1
    const/4 v5, 0x0

    .line 70
    :goto_1
    const/high16 v6, 0x40000000    # 2.0f

    .line 71
    .line 72
    invoke-static {v5, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 73
    .line 74
    .line 75
    move-result v5

    .line 76
    invoke-static {v0, v0}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 77
    .line 78
    .line 79
    move-result v7

    .line 80
    const/4 v8, 0x0

    .line 81
    :goto_2
    if-ge v0, v4, :cond_2

    .line 82
    .line 83
    iget-object v9, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->f1:[Lcom/anagh/openliquid/internal/editscreen/CustomizeOptionTileView;

    .line 84
    .line 85
    aget-object v9, v9, v0

    .line 86
    .line 87
    invoke-virtual {v9, v5, v7}, Landroid/view/View;->measure(II)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v9}, Landroid/view/View;->getMeasuredHeight()I

    .line 91
    .line 92
    .line 93
    move-result v9

    .line 94
    invoke-static {v8, v9}, Ljava/lang/Math;->max(II)I

    .line 95
    .line 96
    .line 97
    move-result v8

    .line 98
    add-int/lit8 v0, v0, 0x1

    .line 99
    .line 100
    goto :goto_2

    .line 101
    :cond_2
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->d1:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 102
    .line 103
    if-eqz v0, :cond_3

    .line 104
    .line 105
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eq v0, v3, :cond_3

    .line 110
    .line 111
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->d1:Lcom/anagh/openliquid/internal/editscreen/CustomizeDarkModeSwitchView;

    .line 112
    .line 113
    invoke-static {p2, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 114
    .line 115
    .line 116
    move-result v4

    .line 117
    iget v5, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->R0:I

    .line 118
    .line 119
    invoke-static {v5, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    invoke-virtual {v0, v4, v5}, Landroid/view/View;->measure(II)V

    .line 124
    .line 125
    .line 126
    :cond_3
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->e1:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 127
    .line 128
    if-eqz v0, :cond_4

    .line 129
    .line 130
    invoke-virtual {v0}, Landroid/view/View;->getVisibility()I

    .line 131
    .line 132
    .line 133
    move-result v0

    .line 134
    if-eq v0, v3, :cond_4

    .line 135
    .line 136
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->e1:Lcom/anagh/openliquid/customui/ColorSeekBar;

    .line 137
    .line 138
    invoke-static {p2, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 139
    .line 140
    .line 141
    move-result p2

    .line 142
    iget v3, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->T0:I

    .line 143
    .line 144
    invoke-static {v3, v6}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    invoke-virtual {v0, p2, v3}, Landroid/view/View;->measure(II)V

    .line 149
    .line 150
    .line 151
    :cond_4
    add-int/2addr v2, v1

    .line 152
    add-int/2addr v2, v1

    .line 153
    add-int/2addr v2, v8

    .line 154
    iget p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->U0:I

    .line 155
    .line 156
    add-int/2addr v2, p2

    .line 157
    add-int/2addr v2, v1

    .line 158
    iget p2, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 159
    .line 160
    add-int/2addr v2, p2

    .line 161
    invoke-virtual {p0, p1, v2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 162
    .line 163
    .line 164
    return-void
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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    .line 1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0, v0, v1}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->k0(FF)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    const/4 p1, 0x0

    .line 22
    return p1

    .line 23
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->onTouchEvent(Landroid/view/MotionEvent;)Z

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

.method public setCardInsetPx(I)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 7
    .line 8
    if-ne v0, p1, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->V0:I

    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 14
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
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setExtraRevealHeightPx(I)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->U0:I

    .line 2
    .line 3
    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    const/4 v1, 0x0

    .line 8
    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    .line 9
    .line 10
    .line 11
    move-result p1

    .line 12
    sub-int/2addr v0, p1

    .line 13
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->W0:I

    .line 14
    .line 15
    if-ne v1, p1, :cond_0

    .line 16
    .line 17
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

    .line 18
    .line 19
    if-ne v1, v0, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->W0:I

    .line 23
    .line 24
    iput v0, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->X0:I

    .line 25
    .line 26
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->i0()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->l0()V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 33
    .line 34
    .line 35
    move-result p1

    .line 36
    if-lez p1, :cond_1

    .line 37
    .line 38
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 39
    .line 40
    .line 41
    move-result p1

    .line 42
    if-lez p1, :cond_1

    .line 43
    .line 44
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->G()V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 48
    .line 49
    .line 50
    :cond_1
    :goto_0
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

.method public setFallbackBackground(Landroid/graphics/drawable/GradientDrawable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->g1:Landroid/graphics/drawable/GradientDrawable;

    .line 2
    .line 3
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_1

    .line 8
    .line 9
    iget-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->g1:Landroid/graphics/drawable/GradientDrawable;

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/CustomizeGlassCardView;->l0()V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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
