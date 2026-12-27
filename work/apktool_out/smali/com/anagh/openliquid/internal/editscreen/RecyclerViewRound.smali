.class public Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;
.super Landroidx/recyclerview/widget/RecyclerView;
.source "SourceFile"


# instance fields
.field public U0:F

.field public V0:F

.field public W0:F

.field public X0:F

.field public Y0:F

.field public final Z0:Landroid/graphics/Paint;

.field public final a1:Landroid/graphics/RectF;

.field public b1:F

.field public c1:F

.field public final d1:Z

.field public final e1:Z

.field public final f1:Z

.field public final g1:Z

.field public final h1:Z

.field public final i1:Landroid/graphics/Path;

.field public j1:Z

.field public k1:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroidx/recyclerview/widget/RecyclerView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    const/high16 v1, 0x43c80000    # 400.0f

    .line 6
    .line 7
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->U0:F

    .line 8
    .line 9
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->V0:F

    .line 10
    .line 11
    const/high16 v1, -0x40800000    # -1.0f

    .line 12
    .line 13
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->W0:F

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->X0:F

    .line 17
    .line 18
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->Y0:F

    .line 19
    .line 20
    new-instance v2, Landroid/graphics/RectF;

    .line 21
    .line 22
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->a1:Landroid/graphics/RectF;

    .line 26
    .line 27
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->b1:F

    .line 28
    .line 29
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->c1:F

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->d1:Z

    .line 33
    .line 34
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->e1:Z

    .line 35
    .line 36
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->f1:Z

    .line 37
    .line 38
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->g1:Z

    .line 39
    .line 40
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->h1:Z

    .line 41
    .line 42
    new-instance v2, Landroid/graphics/Path;

    .line 43
    .line 44
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 45
    .line 46
    .line 47
    iput-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->i1:Landroid/graphics/Path;

    .line 48
    .line 49
    new-instance v2, LB2/c;

    .line 50
    .line 51
    const/16 v3, 0x9

    .line 52
    .line 53
    invoke-direct {v2, v3, p0}, LB2/c;-><init>(ILjava/lang/Object;)V

    .line 54
    .line 55
    .line 56
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->j1:Z

    .line 57
    .line 58
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->k1:Z

    .line 59
    .line 60
    if-eqz p2, :cond_1

    .line 61
    .line 62
    sget-object v3, Lcom/anagh/openliquid/g;->w:[I

    .line 63
    .line 64
    invoke-virtual {p1, p2, v3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    const/4 p2, 0x5

    .line 69
    const/4 v3, -0x1

    .line 70
    invoke-virtual {p1, p2, v3}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 71
    .line 72
    .line 73
    move-result p2

    .line 74
    int-to-float p2, p2

    .line 75
    iput p2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->W0:F

    .line 76
    .line 77
    const/4 p2, 0x2

    .line 78
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 79
    .line 80
    .line 81
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 82
    .line 83
    .line 84
    move-result p2

    .line 85
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->h1:Z

    .line 86
    .line 87
    const/4 p2, 0x6

    .line 88
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 89
    .line 90
    .line 91
    move-result p2

    .line 92
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->d1:Z

    .line 93
    .line 94
    const/4 p2, 0x7

    .line 95
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 96
    .line 97
    .line 98
    move-result p2

    .line 99
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->e1:Z

    .line 100
    .line 101
    const/4 p2, 0x3

    .line 102
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 103
    .line 104
    .line 105
    move-result p2

    .line 106
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->f1:Z

    .line 107
    .line 108
    const/4 p2, 0x4

    .line 109
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 110
    .line 111
    .line 112
    move-result p2

    .line 113
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->g1:Z

    .line 114
    .line 115
    invoke-virtual {p1, v0}, Landroid/content/res/TypedArray;->hasValue(I)Z

    .line 116
    .line 117
    .line 118
    move-result p2

    .line 119
    if-eqz p2, :cond_0

    .line 120
    .line 121
    const p2, -0x272728

    .line 122
    .line 123
    .line 124
    invoke-virtual {p1, v0, p2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 125
    .line 126
    .line 127
    move-result p2

    .line 128
    invoke-virtual {p0, p2}, Landroid/view/View;->setBackgroundColor(I)V

    .line 129
    .line 130
    .line 131
    :cond_0
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 132
    .line 133
    .line 134
    :cond_1
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 135
    .line 136
    .line 137
    invoke-virtual {p0, v2}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 138
    .line 139
    .line 140
    invoke-virtual {p0, v1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 141
    .line 142
    .line 143
    new-instance p1, Landroid/graphics/Paint;

    .line 144
    .line 145
    invoke-direct {p1, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 146
    .line 147
    .line 148
    iput-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->Z0:Landroid/graphics/Paint;

    .line 149
    .line 150
    const p2, 0x3f505050

    .line 151
    .line 152
    .line 153
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 154
    .line 155
    .line 156
    return-void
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
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->k1:Z

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    instance-of v1, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 10
    .line 11
    const/4 v2, 0x1

    .line 12
    if-eqz v1, :cond_0

    .line 13
    .line 14
    check-cast v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 15
    .line 16
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 17
    .line 18
    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_0

    .line 21
    .line 22
    const/4 v0, 0x0

    .line 23
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->j1:Z

    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->j1:Z

    .line 27
    .line 28
    :goto_0
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->k1:Z

    .line 29
    .line 30
    :cond_1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->j1:Z

    .line 31
    .line 32
    if-eqz v0, :cond_2

    .line 33
    .line 34
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->i1:Landroid/graphics/Path;

    .line 35
    .line 36
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 37
    .line 38
    .line 39
    :cond_2
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->draw(Landroid/graphics/Canvas;)V

    .line 40
    .line 41
    .line 42
    return-void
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

.method public getRectHeight()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->V0:F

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

.method public getRectWidth()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->U0:F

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

.method public getRoundRadius()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->W0:F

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

.method public final onAttachedToWindow()V
    .locals 1

    .line 1
    invoke-super {p0}, Landroidx/recyclerview/widget/RecyclerView;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->k1:Z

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
.end method

.method public final onDetachedFromWindow()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->k1:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroidx/recyclerview/widget/RecyclerView;->onDetachedFromWindow()V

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
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->h1:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 6
    .line 7
    .line 8
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->X0:F

    .line 9
    .line 10
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->U0:F

    .line 11
    .line 12
    const/high16 v2, 0x40000000    # 2.0f

    .line 13
    .line 14
    div-float/2addr v1, v2

    .line 15
    sub-float/2addr v0, v1

    .line 16
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->Y0:F

    .line 17
    .line 18
    iget v3, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->V0:F

    .line 19
    .line 20
    div-float/2addr v3, v2

    .line 21
    sub-float/2addr v1, v3

    .line 22
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 23
    .line 24
    .line 25
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->U0:F

    .line 26
    .line 27
    div-float/2addr v0, v2

    .line 28
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->b1:F

    .line 29
    .line 30
    div-float/2addr v1, v2

    .line 31
    sub-float/2addr v0, v1

    .line 32
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->c1:F

    .line 33
    .line 34
    mul-float v1, v1, v2

    .line 35
    .line 36
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    .line 37
    .line 38
    .line 39
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->a1:Landroid/graphics/RectF;

    .line 40
    .line 41
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->c1:F

    .line 42
    .line 43
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->Z0:Landroid/graphics/Paint;

    .line 44
    .line 45
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 46
    .line 47
    .line 48
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 49
    .line 50
    .line 51
    :cond_0
    invoke-super {p0, p1}, Landroidx/recyclerview/widget/RecyclerView;->onDraw(Landroid/graphics/Canvas;)V

    .line 52
    .line 53
    .line 54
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
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroidx/recyclerview/widget/RecyclerView;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    int-to-float p1, p1

    .line 5
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->U0:F

    .line 6
    .line 7
    int-to-float p2, p2

    .line 8
    iput p2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->V0:F

    .line 9
    .line 10
    const/high16 p3, 0x40000000    # 2.0f

    .line 11
    .line 12
    div-float p4, p1, p3

    .line 13
    .line 14
    iput p4, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->X0:F

    .line 15
    .line 16
    div-float/2addr p2, p3

    .line 17
    iput p2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->Y0:F

    .line 18
    .line 19
    const/high16 p2, 0x41200000    # 10.0f

    .line 20
    .line 21
    div-float/2addr p1, p2

    .line 22
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->b1:F

    .line 23
    .line 24
    const/high16 p2, 0x41000000    # 8.0f

    .line 25
    .line 26
    div-float p2, p1, p2

    .line 27
    .line 28
    iput p2, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->c1:F

    .line 29
    .line 30
    iget-object p3, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->a1:Landroid/graphics/RectF;

    .line 31
    .line 32
    const/4 p4, 0x0

    .line 33
    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 34
    .line 35
    .line 36
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->x0()V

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
.end method

.method public setDarkModeBackgroundColor(I)V
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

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

.method public setIsSquare(Z)V
    .locals 0

    return-void
.end method

.method public setRectHeight(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->V0:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->V0:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->x0()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 13
    .line 14
    .line 15
    :cond_0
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

.method public setRectWidth(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->U0:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->U0:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->x0()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 13
    .line 14
    .line 15
    :cond_0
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

.method public setRoundRadius(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->W0:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->W0:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->x0()V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p0}, Landroid/view/View;->invalidateOutline()V

    .line 13
    .line 14
    .line 15
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 16
    .line 17
    .line 18
    :cond_0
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

.method public final x0()V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->i1:Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->U0:F

    .line 7
    .line 8
    const/4 v2, 0x0

    .line 9
    cmpg-float v1, v1, v2

    .line 10
    .line 11
    if-lez v1, :cond_6

    .line 12
    .line 13
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->V0:F

    .line 14
    .line 15
    cmpg-float v1, v1, v2

    .line 16
    .line 17
    if-gtz v1, :cond_0

    .line 18
    .line 19
    goto :goto_5

    .line 20
    :cond_0
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->W0:F

    .line 21
    .line 22
    cmpl-float v3, v1, v2

    .line 23
    .line 24
    if-lez v3, :cond_1

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    invoke-static {v1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    :goto_0
    iget v3, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->U0:F

    .line 36
    .line 37
    iget v4, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->V0:F

    .line 38
    .line 39
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->d1:Z

    .line 40
    .line 41
    if-eqz v5, :cond_2

    .line 42
    .line 43
    move v5, v1

    .line 44
    goto :goto_1

    .line 45
    :cond_2
    const/4 v5, 0x0

    .line 46
    :goto_1
    iget-boolean v6, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->e1:Z

    .line 47
    .line 48
    if-eqz v6, :cond_3

    .line 49
    .line 50
    move v6, v1

    .line 51
    goto :goto_2

    .line 52
    :cond_3
    const/4 v6, 0x0

    .line 53
    :goto_2
    iget-boolean v7, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->g1:Z

    .line 54
    .line 55
    if-eqz v7, :cond_4

    .line 56
    .line 57
    move v7, v1

    .line 58
    goto :goto_3

    .line 59
    :cond_4
    const/4 v7, 0x0

    .line 60
    :goto_3
    iget-boolean v8, p0, Lcom/anagh/openliquid/internal/editscreen/RecyclerViewRound;->f1:Z

    .line 61
    .line 62
    if-eqz v8, :cond_5

    .line 63
    .line 64
    move v8, v1

    .line 65
    goto :goto_4

    .line 66
    :cond_5
    const/4 v8, 0x0

    .line 67
    :goto_4
    invoke-static/range {v3 .. v8}, Lw3/f0;->c(FFFFFF)Landroid/graphics/Path;

    .line 68
    .line 69
    .line 70
    move-result-object v1

    .line 71
    invoke-virtual {v0, v1}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 72
    .line 73
    .line 74
    :cond_6
    :goto_5
    return-void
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
