.class public Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;
.super Landroid/widget/LinearLayout;
.source "SourceFile"


# instance fields
.field public A:Z

.field public B:Z

.field public k:F

.field public l:F

.field public m:F

.field public final n:Landroid/graphics/Paint;

.field public final o:Landroid/graphics/RectF;

.field public p:F

.field public q:F

.field public final r:Z

.field public final s:Z

.field public final t:Z

.field public final u:Z

.field public final v:Z

.field public final w:Landroid/graphics/Path;

.field public x:Z

.field public y:Lw3/A;

.field public final z:LB2/c;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, p2, v0}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 3
    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

    .line 7
    .line 8
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

    .line 9
    .line 10
    const/high16 v2, -0x40800000    # -1.0f

    .line 11
    .line 12
    iput v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->m:F

    .line 13
    .line 14
    new-instance v2, Landroid/graphics/RectF;

    .line 15
    .line 16
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->o:Landroid/graphics/RectF;

    .line 20
    .line 21
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->p:F

    .line 22
    .line 23
    iput v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->q:F

    .line 24
    .line 25
    const/4 v1, 0x1

    .line 26
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->r:Z

    .line 27
    .line 28
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->s:Z

    .line 29
    .line 30
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->t:Z

    .line 31
    .line 32
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->u:Z

    .line 33
    .line 34
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->v:Z

    .line 35
    .line 36
    new-instance v2, Landroid/graphics/Path;

    .line 37
    .line 38
    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    .line 39
    .line 40
    .line 41
    iput-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->w:Landroid/graphics/Path;

    .line 42
    .line 43
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->x:Z

    .line 44
    .line 45
    new-instance v2, LB2/c;

    .line 46
    .line 47
    const/16 v3, 0x8

    .line 48
    .line 49
    invoke-direct {v2, v3, p0}, LB2/c;-><init>(ILjava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    iput-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->z:LB2/c;

    .line 53
    .line 54
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->A:Z

    .line 55
    .line 56
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->B:Z

    .line 57
    .line 58
    const v3, -0x272728

    .line 59
    .line 60
    .line 61
    if-eqz p2, :cond_0

    .line 62
    .line 63
    sget-object v4, Lcom/anagh/openliquid/g;->p:[I

    .line 64
    .line 65
    invoke-virtual {p1, p2, v4}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 66
    .line 67
    .line 68
    move-result-object p1

    .line 69
    const/4 p2, 0x5

    .line 70
    const/4 v4, -0x1

    .line 71
    invoke-virtual {p1, p2, v4}, Landroid/content/res/TypedArray;->getDimensionPixelSize(II)I

    .line 72
    .line 73
    .line 74
    move-result p2

    .line 75
    int-to-float p2, p2

    .line 76
    iput p2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->m:F

    .line 77
    .line 78
    const/4 p2, 0x2

    .line 79
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 80
    .line 81
    .line 82
    invoke-virtual {p1, v1, v0}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 83
    .line 84
    .line 85
    move-result p2

    .line 86
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->v:Z

    .line 87
    .line 88
    const/4 p2, 0x6

    .line 89
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 90
    .line 91
    .line 92
    move-result p2

    .line 93
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->r:Z

    .line 94
    .line 95
    const/4 p2, 0x7

    .line 96
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 97
    .line 98
    .line 99
    move-result p2

    .line 100
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->s:Z

    .line 101
    .line 102
    const/4 p2, 0x3

    .line 103
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 104
    .line 105
    .line 106
    move-result p2

    .line 107
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->t:Z

    .line 108
    .line 109
    const/4 p2, 0x4

    .line 110
    invoke-virtual {p1, p2, v1}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    .line 111
    .line 112
    .line 113
    move-result p2

    .line 114
    iput-boolean p2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->u:Z

    .line 115
    .line 116
    invoke-virtual {p1, v0, v3}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 117
    .line 118
    .line 119
    move-result v3

    .line 120
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 121
    .line 122
    .line 123
    :cond_0
    invoke-virtual {p0, v0}, Landroid/view/View;->setWillNotDraw(Z)V

    .line 124
    .line 125
    .line 126
    invoke-virtual {p0, v3}, Landroid/view/View;->setBackgroundColor(I)V

    .line 127
    .line 128
    .line 129
    invoke-virtual {p0, v2}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 130
    .line 131
    .line 132
    invoke-virtual {p0, v1}, Landroid/view/View;->setClipToOutline(Z)V

    .line 133
    .line 134
    .line 135
    new-instance p1, Landroid/graphics/Paint;

    .line 136
    .line 137
    invoke-direct {p1, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 138
    .line 139
    .line 140
    iput-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->n:Landroid/graphics/Paint;

    .line 141
    .line 142
    const p2, 0x3f505050

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    .line 146
    .line 147
    .line 148
    return-void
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
.method public final a()V
    .locals 11

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->w:Landroid/graphics/Path;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 4
    .line 5
    .line 6
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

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
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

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
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->m:F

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
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->r:Z

    .line 36
    .line 37
    if-eqz v3, :cond_2

    .line 38
    .line 39
    move v5, v1

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    const/4 v5, 0x0

    .line 42
    :goto_1
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->s:Z

    .line 43
    .line 44
    if-eqz v3, :cond_3

    .line 45
    .line 46
    move v6, v1

    .line 47
    goto :goto_2

    .line 48
    :cond_3
    const/4 v6, 0x0

    .line 49
    :goto_2
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->u:Z

    .line 50
    .line 51
    if-eqz v3, :cond_4

    .line 52
    .line 53
    move v7, v1

    .line 54
    goto :goto_3

    .line 55
    :cond_4
    const/4 v7, 0x0

    .line 56
    :goto_3
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->t:Z

    .line 57
    .line 58
    if-eqz v3, :cond_5

    .line 59
    .line 60
    move v8, v1

    .line 61
    goto :goto_4

    .line 62
    :cond_5
    const/4 v8, 0x0

    .line 63
    :goto_4
    iget v4, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

    .line 64
    .line 65
    move v9, v8

    .line 66
    move v8, v7

    .line 67
    move v7, v6

    .line 68
    move v6, v5

    .line 69
    iget v5, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

    .line 70
    .line 71
    invoke-static/range {v4 .. v9}, Lw3/f0;->c(FFFFFF)Landroid/graphics/Path;

    .line 72
    .line 73
    .line 74
    move-result-object v1

    .line 75
    invoke-virtual {v0, v1}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    .line 76
    .line 77
    .line 78
    iget-object v4, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->y:Lw3/A;

    .line 79
    .line 80
    if-eqz v4, :cond_6

    .line 81
    .line 82
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

    .line 83
    .line 84
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 85
    .line 86
    .line 87
    move-result v0

    .line 88
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

    .line 89
    .line 90
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 91
    .line 92
    .line 93
    move-result v10

    .line 94
    move v5, v6

    .line 95
    move v6, v7

    .line 96
    move v7, v8

    .line 97
    move v8, v9

    .line 98
    move v9, v0

    .line 99
    invoke-virtual/range {v4 .. v10}, Lw3/A;->b(FFFFII)V

    .line 100
    .line 101
    .line 102
    :cond_6
    :goto_5
    return-void
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 4

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->B:Z

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->v:Z

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/view/View;->getClipToOutline()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->A:Z

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    instance-of v3, v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 25
    .line 26
    if-eqz v3, :cond_1

    .line 27
    .line 28
    check-cast v0, Lcom/anagh/openliquid/internal/core/LiquidGlassView;

    .line 29
    .line 30
    invoke-virtual {v0}, Lcom/anagh/openliquid/internal/core/LiquidGlassView;->B()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    iput-boolean v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->A:Z

    .line 37
    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->A:Z

    .line 40
    .line 41
    :goto_0
    iput-boolean v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->B:Z

    .line 42
    .line 43
    :cond_2
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->A:Z

    .line 44
    .line 45
    if-eqz v0, :cond_3

    .line 46
    .line 47
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->w:Landroid/graphics/Path;

    .line 48
    .line 49
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 50
    .line 51
    .line 52
    :cond_3
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->draw(Landroid/graphics/Canvas;)V

    .line 53
    .line 54
    .line 55
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->x:Z

    .line 56
    .line 57
    if-eqz v0, :cond_4

    .line 58
    .line 59
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->y:Lw3/A;

    .line 60
    .line 61
    if-eqz v0, :cond_4

    .line 62
    .line 63
    invoke-virtual {v0, p1}, Lw3/A;->a(Landroid/graphics/Canvas;)V

    .line 64
    .line 65
    .line 66
    :cond_4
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
.end method

.method public getRectHeight()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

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
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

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
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->m:F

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
    invoke-super {p0}, Landroid/widget/LinearLayout;->onAttachedToWindow()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->B:Z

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
    iput-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->B:Z

    .line 3
    .line 4
    invoke-super {p0}, Landroid/widget/LinearLayout;->onDetachedFromWindow()V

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
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->v:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 6
    .line 7
    .line 8
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

    .line 9
    .line 10
    const/high16 v1, 0x40000000    # 2.0f

    .line 11
    .line 12
    div-float/2addr v0, v1

    .line 13
    iget v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->p:F

    .line 14
    .line 15
    div-float/2addr v2, v1

    .line 16
    sub-float/2addr v0, v2

    .line 17
    iget v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->q:F

    .line 18
    .line 19
    mul-float v2, v2, v1

    .line 20
    .line 21
    invoke-virtual {p1, v0, v2}, Landroid/graphics/Canvas;->translate(FF)V

    .line 22
    .line 23
    .line 24
    iget-object v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->o:Landroid/graphics/RectF;

    .line 25
    .line 26
    iget v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->q:F

    .line 27
    .line 28
    iget-object v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->n:Landroid/graphics/Paint;

    .line 29
    .line 30
    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 34
    .line 35
    .line 36
    :cond_0
    invoke-super {p0, p1}, Landroid/widget/LinearLayout;->onDraw(Landroid/graphics/Canvas;)V

    .line 37
    .line 38
    .line 39
    return-void
.end method

.method public final onSizeChanged(IIII)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/LinearLayout;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    int-to-float p1, p1

    .line 5
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

    .line 6
    .line 7
    int-to-float p2, p2

    .line 8
    iput p2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

    .line 9
    .line 10
    const/high16 p2, 0x41200000    # 10.0f

    .line 11
    .line 12
    div-float/2addr p1, p2

    .line 13
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->p:F

    .line 14
    .line 15
    const/high16 p2, 0x41000000    # 8.0f

    .line 16
    .line 17
    div-float p2, p1, p2

    .line 18
    .line 19
    iput p2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->q:F

    .line 20
    .line 21
    iget-object p3, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->o:Landroid/graphics/RectF;

    .line 22
    .line 23
    const/4 p4, 0x0

    .line 24
    invoke-virtual {p3, p4, p4, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->a()V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0}, Landroid/view/View;->getClipToOutline()Z

    .line 31
    .line 32
    .line 33
    move-result p1

    .line 34
    if-eqz p1, :cond_0

    .line 35
    .line 36
    iget-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->z:LB2/c;

    .line 37
    .line 38
    invoke-virtual {p0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 39
    .line 40
    .line 41
    :cond_0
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

.method public setDarkModeTransparentBackground(Z)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    const p1, -0x66e3e3e4

    .line 4
    .line 5
    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const p1, -0x66212122

    .line 8
    .line 9
    .line 10
    :goto_0
    invoke-virtual {p0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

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

.method public setGlassEdgeEnabled(Z)V
    .locals 8

    .line 1
    iget-boolean v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->x:Z

    .line 2
    .line 3
    if-ne v0, p1, :cond_0

    .line 4
    .line 5
    return-void

    .line 6
    :cond_0
    iput-boolean p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->x:Z

    .line 7
    .line 8
    if-eqz p1, :cond_7

    .line 9
    .line 10
    iget-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->y:Lw3/A;

    .line 11
    .line 12
    if-nez p1, :cond_1

    .line 13
    .line 14
    new-instance p1, Lw3/A;

    .line 15
    .line 16
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    invoke-direct {p1, v0}, Lw3/A;-><init>(Landroid/content/Context;)V

    .line 21
    .line 22
    .line 23
    iput-object p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->y:Lw3/A;

    .line 24
    .line 25
    :cond_1
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

    .line 26
    .line 27
    const/4 v0, 0x0

    .line 28
    cmpl-float p1, p1, v0

    .line 29
    .line 30
    if-lez p1, :cond_7

    .line 31
    .line 32
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

    .line 33
    .line 34
    cmpl-float p1, p1, v0

    .line 35
    .line 36
    if-lez p1, :cond_7

    .line 37
    .line 38
    iget p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->m:F

    .line 39
    .line 40
    cmpl-float v1, p1, v0

    .line 41
    .line 42
    if-lez v1, :cond_2

    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 46
    .line 47
    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1}, Lcom/anagh/openliquid/internal/b0;->h(Landroid/content/Context;)F

    .line 50
    .line 51
    .line 52
    move-result p1

    .line 53
    :goto_0
    iget-object v1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->y:Lw3/A;

    .line 54
    .line 55
    iget v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

    .line 56
    .line 57
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 58
    .line 59
    .line 60
    move-result v6

    .line 61
    iget v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

    .line 62
    .line 63
    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    .line 64
    .line 65
    .line 66
    move-result v7

    .line 67
    iget-boolean v2, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->r:Z

    .line 68
    .line 69
    if-eqz v2, :cond_3

    .line 70
    .line 71
    move v2, p1

    .line 72
    goto :goto_1

    .line 73
    :cond_3
    const/4 v2, 0x0

    .line 74
    :goto_1
    iget-boolean v3, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->s:Z

    .line 75
    .line 76
    if-eqz v3, :cond_4

    .line 77
    .line 78
    move v3, p1

    .line 79
    goto :goto_2

    .line 80
    :cond_4
    const/4 v3, 0x0

    .line 81
    :goto_2
    iget-boolean v4, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->u:Z

    .line 82
    .line 83
    if-eqz v4, :cond_5

    .line 84
    .line 85
    move v4, p1

    .line 86
    goto :goto_3

    .line 87
    :cond_5
    const/4 v4, 0x0

    .line 88
    :goto_3
    iget-boolean v5, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->t:Z

    .line 89
    .line 90
    if-eqz v5, :cond_6

    .line 91
    .line 92
    move v5, p1

    .line 93
    goto :goto_4

    .line 94
    :cond_6
    const/4 v5, 0x0

    .line 95
    :goto_4
    invoke-virtual/range {v1 .. v7}, Lw3/A;->b(FFFFII)V

    .line 96
    .line 97
    .line 98
    :cond_7
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 99
    .line 100
    .line 101
    return-void
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
.end method

.method public setIsSquare(Z)V
    .locals 0

    return-void
.end method

.method public setRectHeight(F)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->l:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->a()V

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
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->k:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->a()V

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
    iget v0, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->m:F

    .line 2
    .line 3
    cmpl-float v0, v0, p1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iput p1, p0, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->m:F

    .line 8
    .line 9
    invoke-virtual {p0}, Lcom/anagh/openliquid/internal/editscreen/LinearLayoutRound;->a()V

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
