.class public Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;
.super Landroid/widget/FrameLayout;
.source "SourceFile"


# instance fields
.field public final k:Landroid/graphics/Path;

.field public final l:Landroid/graphics/Path;

.field public final m:Landroid/graphics/Paint;

.field public final n:Landroid/graphics/Paint;

.field public o:F

.field public p:F

.field public q:I

.field public r:I

.field public final s:F

.field public final t:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 7

    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x1

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v2}, Landroid/widget/FrameLayout;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    .line 5
    .line 6
    .line 7
    new-instance v3, Landroid/graphics/Path;

    .line 8
    .line 9
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 10
    .line 11
    .line 12
    iput-object v3, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->k:Landroid/graphics/Path;

    .line 13
    .line 14
    new-instance v3, Landroid/graphics/Path;

    .line 15
    .line 16
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v3, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->l:Landroid/graphics/Path;

    .line 20
    .line 21
    new-instance v3, Landroid/graphics/Paint;

    .line 22
    .line 23
    invoke-direct {v3, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 24
    .line 25
    .line 26
    iput-object v3, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->m:Landroid/graphics/Paint;

    .line 27
    .line 28
    new-instance v4, Landroid/graphics/Paint;

    .line 29
    .line 30
    invoke-direct {v4, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 31
    .line 32
    .line 33
    iput-object v4, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->n:Landroid/graphics/Paint;

    .line 34
    .line 35
    iput v2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->q:I

    .line 36
    .line 37
    iput v2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->r:I

    .line 38
    .line 39
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 40
    .line 41
    .line 42
    move-result-object v5

    .line 43
    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 44
    .line 45
    .line 46
    move-result-object v5

    .line 47
    iget v5, v5, Landroid/util/DisplayMetrics;->density:F

    .line 48
    .line 49
    const/high16 v6, 0x41600000    # 14.0f

    .line 50
    .line 51
    mul-float v5, v5, v6

    .line 52
    .line 53
    iput v5, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->o:F

    .line 54
    .line 55
    const/4 v5, 0x0

    .line 56
    iput v5, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->p:F

    .line 57
    .line 58
    iput v5, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->s:F

    .line 59
    .line 60
    iput v5, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->t:F

    .line 61
    .line 62
    if-eqz p2, :cond_0

    .line 63
    .line 64
    sget-object v6, Lcom/anagh/openliquid/g;->C:[I

    .line 65
    .line 66
    invoke-virtual {p1, p2, v6}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    :try_start_0
    iget p2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->o:F

    .line 71
    .line 72
    invoke-virtual {p1, v2, p2}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 73
    .line 74
    .line 75
    move-result p2

    .line 76
    iput p2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->o:F

    .line 77
    .line 78
    const/4 p2, 0x5

    .line 79
    invoke-virtual {p1, p2, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 80
    .line 81
    .line 82
    move-result p2

    .line 83
    iput p2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->p:F

    .line 84
    .line 85
    const/4 p2, 0x4

    .line 86
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 87
    .line 88
    .line 89
    move-result p2

    .line 90
    iput p2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->q:I

    .line 91
    .line 92
    const/4 p2, 0x3

    .line 93
    invoke-virtual {p1, p2, v2}, Landroid/content/res/TypedArray;->getColor(II)I

    .line 94
    .line 95
    .line 96
    move-result p2

    .line 97
    iput p2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->r:I

    .line 98
    .line 99
    invoke-virtual {p1, v0, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 100
    .line 101
    .line 102
    move-result p2

    .line 103
    iput p2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->s:F

    .line 104
    .line 105
    invoke-virtual {p1, v1, v5}, Landroid/content/res/TypedArray;->getDimension(IF)F

    .line 106
    .line 107
    .line 108
    move-result p2

    .line 109
    iput p2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->t:F
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    .line 111
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 112
    .line 113
    .line 114
    goto :goto_0

    .line 115
    :catchall_0
    move-exception p2

    .line 116
    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    .line 117
    .line 118
    .line 119
    throw p2

    .line 120
    :cond_0
    :goto_0
    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 121
    .line 122
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 123
    .line 124
    .line 125
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->r:I

    .line 126
    .line 127
    invoke-virtual {v3, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 128
    .line 129
    .line 130
    sget-object p1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    .line 131
    .line 132
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 133
    .line 134
    .line 135
    sget-object p1, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    .line 136
    .line 137
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setStrokeCap(Landroid/graphics/Paint$Cap;)V

    .line 138
    .line 139
    .line 140
    sget-object p1, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    .line 141
    .line 142
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setStrokeJoin(Landroid/graphics/Paint$Join;)V

    .line 143
    .line 144
    .line 145
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->p:F

    .line 146
    .line 147
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    .line 148
    .line 149
    .line 150
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->q:I

    .line 151
    .line 152
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 153
    .line 154
    .line 155
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->s:F

    .line 156
    .line 157
    cmpl-float p1, p1, v5

    .line 158
    .line 159
    if-lez p1, :cond_1

    .line 160
    .line 161
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->t:F

    .line 162
    .line 163
    cmpl-float p1, p1, v5

    .line 164
    .line 165
    if-lez p1, :cond_1

    .line 166
    .line 167
    new-instance p1, Landroid/graphics/DashPathEffect;

    .line 168
    .line 169
    iget p2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->s:F

    .line 170
    .line 171
    iget v3, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->t:F

    .line 172
    .line 173
    new-array v0, v0, [F

    .line 174
    .line 175
    aput p2, v0, v2

    .line 176
    .line 177
    aput v3, v0, v1

    .line 178
    .line 179
    invoke-direct {p1, v0, v5}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    .line 180
    .line 181
    .line 182
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 183
    .line 184
    .line 185
    return-void

    .line 186
    :cond_1
    const/4 p1, 0x0

    .line 187
    invoke-virtual {v4, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 188
    .line 189
    .line 190
    return-void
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
.method public final a(II)V
    .locals 9

    .line 1
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->k:Landroid/graphics/Path;

    .line 2
    .line 3
    iget-object v7, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->l:Landroid/graphics/Path;

    .line 4
    .line 5
    if-lez p1, :cond_0

    .line 6
    .line 7
    if-gtz p2, :cond_1

    .line 8
    .line 9
    :cond_0
    move-object v1, v7

    .line 10
    goto :goto_0

    .line 11
    :cond_1
    iget v1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->o:F

    .line 12
    .line 13
    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    int-to-float v2, v2

    .line 18
    const/high16 v8, 0x3f000000    # 0.5f

    .line 19
    .line 20
    mul-float v2, v2, v8

    .line 21
    .line 22
    invoke-static {v1, v2}, Ljava/lang/Math;->min(FF)F

    .line 23
    .line 24
    .line 25
    move-result v5

    .line 26
    int-to-float v3, p1

    .line 27
    int-to-float v4, p2

    .line 28
    const/4 v1, 0x0

    .line 29
    const/4 v2, 0x0

    .line 30
    move v6, v5

    .line 31
    invoke-static/range {v0 .. v6}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 32
    .line 33
    .line 34
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->p:F

    .line 35
    .line 36
    const/4 p2, 0x0

    .line 37
    cmpl-float p1, p1, p2

    .line 38
    .line 39
    if-lez p1, :cond_2

    .line 40
    .line 41
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->q:I

    .line 42
    .line 43
    invoke-static {p1}, Landroid/graphics/Color;->alpha(I)I

    .line 44
    .line 45
    .line 46
    move-result p1

    .line 47
    if-lez p1, :cond_2

    .line 48
    .line 49
    iget p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->p:F

    .line 50
    .line 51
    mul-float v2, p1, v8

    .line 52
    .line 53
    sub-float/2addr v5, v2

    .line 54
    invoke-static {p2, v5}, Ljava/lang/Math;->max(FF)F

    .line 55
    .line 56
    .line 57
    move-result v6

    .line 58
    sub-float/2addr v3, v2

    .line 59
    sub-float v5, v4, v2

    .line 60
    .line 61
    move v4, v3

    .line 62
    move v3, v2

    .line 63
    move-object v1, v7

    .line 64
    move v7, v6

    .line 65
    invoke-static/range {v1 .. v7}, Lm3/w;->b(Landroid/graphics/Path;FFFFFF)V

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_2
    move-object v1, v7

    .line 70
    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    .line 71
    .line 72
    .line 73
    return-void

    .line 74
    :goto_0
    invoke-virtual {v0}, Landroid/graphics/Path;->reset()V

    .line 75
    .line 76
    .line 77
    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    .line 78
    .line 79
    .line 80
    return-void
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

.method public final dispatchDraw(Landroid/graphics/Canvas;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_3

    .line 6
    .line 7
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-gtz v0, :cond_0

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    iget-object v1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->k:Landroid/graphics/Path;

    .line 19
    .line 20
    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    .line 21
    .line 22
    .line 23
    iget v2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->r:I

    .line 24
    .line 25
    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    .line 26
    .line 27
    .line 28
    move-result v2

    .line 29
    if-lez v2, :cond_1

    .line 30
    .line 31
    iget-object v2, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->m:Landroid/graphics/Paint;

    .line 32
    .line 33
    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 34
    .line 35
    .line 36
    :cond_1
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 37
    .line 38
    .line 39
    invoke-virtual {p1, v0}, Landroid/graphics/Canvas;->restoreToCount(I)V

    .line 40
    .line 41
    .line 42
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->p:F

    .line 43
    .line 44
    const/4 v1, 0x0

    .line 45
    cmpl-float v0, v0, v1

    .line 46
    .line 47
    if-lez v0, :cond_2

    .line 48
    .line 49
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->q:I

    .line 50
    .line 51
    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    if-lez v0, :cond_2

    .line 56
    .line 57
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->l:Landroid/graphics/Path;

    .line 58
    .line 59
    iget-object v1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->n:Landroid/graphics/Paint;

    .line 60
    .line 61
    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 62
    .line 63
    .line 64
    :cond_2
    return-void

    .line 65
    :cond_3
    :goto_0
    invoke-super {p0, p1}, Landroid/widget/FrameLayout;->dispatchDraw(Landroid/graphics/Canvas;)V

    .line 66
    .line 67
    .line 68
    return-void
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
    invoke-super {p0, p1, p2, p3, p4}, Landroid/widget/FrameLayout;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->a(II)V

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

.method public setCornerRadiusPx(F)V
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(FF)F

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->o:F

    .line 7
    .line 8
    sub-float/2addr v0, p1

    .line 9
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/high16 v1, 0x3e800000    # 0.25f

    .line 14
    .line 15
    cmpl-float v0, v0, v1

    .line 16
    .line 17
    if-lez v0, :cond_0

    .line 18
    .line 19
    iput p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->o:F

    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    .line 22
    .line 23
    .line 24
    move-result p1

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-virtual {p0, p1, v0}, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->a(II)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void
    .line 36
    .line 37
    .line 38
    .line 39
.end method

.method public setFillColor(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->r:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->r:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->m:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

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

.method public setStrokeColor(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->q:I

    .line 2
    .line 3
    if-eq v0, p1, :cond_0

    .line 4
    .line 5
    iput p1, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->q:I

    .line 6
    .line 7
    iget-object v0, p0, Lcom/anagh/openliquid/wallpaper/SmoothFrameLayout;->n:Landroid/graphics/Paint;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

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
