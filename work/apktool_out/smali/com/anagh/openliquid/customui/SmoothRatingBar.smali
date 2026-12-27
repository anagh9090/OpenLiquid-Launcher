.class public Lcom/anagh/openliquid/customui/SmoothRatingBar;
.super Landroid/view/View;
.source "SourceFile"


# instance fields
.field public final k:Landroid/graphics/Paint;

.field public final l:Landroid/graphics/Paint;

.field public final m:Landroid/graphics/Path;

.field public n:I

.field public o:I

.field public final p:F

.field public final q:F

.field public r:F

.field public s:F

.field public t:F

.field public u:F

.field public v:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 5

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
    const/4 v1, 0x1

    .line 8
    invoke-direct {p2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->k:Landroid/graphics/Paint;

    .line 12
    .line 13
    new-instance v2, Landroid/graphics/Paint;

    .line 14
    .line 15
    invoke-direct {v2, v1}, Landroid/graphics/Paint;-><init>(I)V

    .line 16
    .line 17
    .line 18
    iput-object v2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->l:Landroid/graphics/Paint;

    .line 19
    .line 20
    new-instance v3, Landroid/graphics/Path;

    .line 21
    .line 22
    invoke-direct {v3}, Landroid/graphics/Path;-><init>()V

    .line 23
    .line 24
    .line 25
    iput-object v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->m:Landroid/graphics/Path;

    .line 26
    .line 27
    const/4 v3, 0x5

    .line 28
    iput v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 29
    .line 30
    iput v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 31
    .line 32
    const/high16 v0, -0x40800000    # -1.0f

    .line 33
    .line 34
    iput v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->v:F

    .line 35
    .line 36
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const v3, 0x7f070336

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    iput v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->p:F

    .line 48
    .line 49
    const v3, 0x7f070337

    .line 50
    .line 51
    .line 52
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 53
    .line 54
    .line 55
    move-result v3

    .line 56
    iput v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->q:F

    .line 57
    .line 58
    const v3, 0x7f070335

    .line 59
    .line 60
    .line 61
    invoke-virtual {v0, v3}, Landroid/content/res/Resources;->getDimension(I)F

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    .line 66
    .line 67
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    .line 71
    .line 72
    .line 73
    const v3, 0x7f06037b

    .line 74
    .line 75
    .line 76
    invoke-static {p1, v3}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 77
    .line 78
    .line 79
    move-result v3

    .line 80
    const v4, 0x7f0600a6

    .line 81
    .line 82
    .line 83
    invoke-static {p1, v4}, Landroid/support/v4/media/session/i;->l(Landroid/content/Context;I)I

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    invoke-virtual {p2, v3}, Landroid/graphics/Paint;->setColor(I)V

    .line 88
    .line 89
    .line 90
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setColor(I)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 94
    .line 95
    .line 96
    const/4 p1, 0x0

    .line 97
    cmpl-float p1, v0, p1

    .line 98
    .line 99
    if-lez p1, :cond_0

    .line 100
    .line 101
    new-instance p1, Landroid/graphics/CornerPathEffect;

    .line 102
    .line 103
    invoke-direct {p1, v0}, Landroid/graphics/CornerPathEffect;-><init>(F)V

    .line 104
    .line 105
    .line 106
    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 107
    .line 108
    .line 109
    invoke-virtual {v2, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    .line 110
    .line 111
    .line 112
    :cond_0
    invoke-virtual {p0, v1}, Landroid/view/View;->setClickable(Z)V

    .line 113
    .line 114
    .line 115
    invoke-virtual {p0, v1}, Landroid/view/View;->setFocusable(Z)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {p0, v1}, Landroid/view/View;->setImportantForAccessibility(I)V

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
.end method


# virtual methods
.method public final a(FZ)I
    .locals 5

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 2
    .line 3
    int-to-float v1, v0

    .line 4
    iget v2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 5
    .line 6
    mul-float v1, v1, v2

    .line 7
    .line 8
    const/4 v2, 0x1

    .line 9
    sub-int/2addr v0, v2

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-static {v3, v0}, Ljava/lang/Math;->max(II)I

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    int-to-float v0, v0

    .line 16
    iget v4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->s:F

    .line 17
    .line 18
    mul-float v0, v0, v4

    .line 19
    .line 20
    add-float/2addr v0, v1

    .line 21
    const/4 v1, 0x0

    .line 22
    cmpg-float v4, v0, v1

    .line 23
    .line 24
    if-gtz v4, :cond_0

    .line 25
    .line 26
    iget p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 27
    .line 28
    return p1

    .line 29
    :cond_0
    iget v4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->t:F

    .line 30
    .line 31
    sub-float/2addr p1, v4

    .line 32
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 33
    .line 34
    .line 35
    move-result v4

    .line 36
    if-ne v4, v2, :cond_1

    .line 37
    .line 38
    sub-float p1, v0, p1

    .line 39
    .line 40
    :cond_1
    if-eqz p2, :cond_2

    .line 41
    .line 42
    iget p2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 43
    .line 44
    neg-float p2, p2

    .line 45
    const/high16 v4, 0x3e800000    # 0.25f

    .line 46
    .line 47
    mul-float p2, p2, v4

    .line 48
    .line 49
    cmpg-float p2, p1, p2

    .line 50
    .line 51
    if-gez p2, :cond_2

    .line 52
    .line 53
    return v3

    .line 54
    :cond_2
    cmpg-float p2, p1, v1

    .line 55
    .line 56
    if-gtz p2, :cond_3

    .line 57
    .line 58
    return v2

    .line 59
    :cond_3
    cmpl-float p2, p1, v0

    .line 60
    .line 61
    if-ltz p2, :cond_4

    .line 62
    .line 63
    iget p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 64
    .line 65
    return p1

    .line 66
    :cond_4
    iget p2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 67
    .line 68
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->s:F

    .line 69
    .line 70
    add-float/2addr p2, v0

    .line 71
    div-float/2addr p1, p2

    .line 72
    float-to-double p1, p1

    .line 73
    invoke-static {p1, p2}, Ljava/lang/Math;->floor(D)D

    .line 74
    .line 75
    .line 76
    move-result-wide p1

    .line 77
    double-to-int p1, p1

    .line 78
    add-int/2addr p1, v2

    .line 79
    iget p2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 80
    .line 81
    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    .line 82
    .line 83
    .line 84
    move-result p1

    .line 85
    invoke-static {v2, p1}, Ljava/lang/Math;->max(II)I

    .line 86
    .line 87
    .line 88
    move-result p1

    .line 89
    return p1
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

.method public final b(I)V
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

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
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 13
    .line 14
    if-ne v0, p1, :cond_0

    .line 15
    .line 16
    goto :goto_0

    .line 17
    :cond_0
    iput p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 18
    .line 19
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 20
    .line 21
    .line 22
    const/4 p1, 0x4

    .line 23
    :try_start_0
    invoke-virtual {p0, p1}, Landroid/view/View;->sendAccessibilityEvent(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 24
    .line 25
    .line 26
    :catchall_0
    :goto_0
    return-void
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

.method public getNumStars()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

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

.method public getRating()F
    .locals 1

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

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

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 6

    .line 1
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 2
    .line 3
    if-lez v0, :cond_4

    .line 4
    .line 5
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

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
    goto :goto_4

    .line 13
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x1

    .line 19
    if-ne v0, v2, :cond_1

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 v2, 0x0

    .line 23
    :goto_0
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 24
    .line 25
    iget v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->s:F

    .line 26
    .line 27
    add-float/2addr v0, v3

    .line 28
    :goto_1
    iget v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 29
    .line 30
    if-ge v1, v3, :cond_4

    .line 31
    .line 32
    if-eqz v2, :cond_2

    .line 33
    .line 34
    add-int/lit8 v3, v3, -0x1

    .line 35
    .line 36
    sub-int/2addr v3, v1

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    move v3, v1

    .line 39
    :goto_2
    iget v4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 40
    .line 41
    if-ge v3, v4, :cond_3

    .line 42
    .line 43
    iget-object v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->k:Landroid/graphics/Paint;

    .line 44
    .line 45
    goto :goto_3

    .line 46
    :cond_3
    iget-object v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->l:Landroid/graphics/Paint;

    .line 47
    .line 48
    :goto_3
    iget v4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->t:F

    .line 49
    .line 50
    int-to-float v5, v1

    .line 51
    mul-float v5, v5, v0

    .line 52
    .line 53
    add-float/2addr v5, v4

    .line 54
    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    .line 55
    .line 56
    .line 57
    iget v4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->u:F

    .line 58
    .line 59
    invoke-virtual {p1, v5, v4}, Landroid/graphics/Canvas;->translate(FF)V

    .line 60
    .line 61
    .line 62
    iget-object v4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->m:Landroid/graphics/Path;

    .line 63
    .line 64
    invoke-virtual {p1, v4, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    .line 65
    .line 66
    .line 67
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    .line 68
    .line 69
    .line 70
    add-int/lit8 v1, v1, 0x1

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_4
    :goto_4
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
.end method

.method public final onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V
    .locals 6

    .line 1
    :try_start_0
    invoke-super {p0, p1}, Landroid/view/View;->onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    .line 2
    .line 3
    .line 4
    const-class v0, Lcom/anagh/openliquid/customui/SmoothRatingBar;

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setClassName(Ljava/lang/CharSequence;)V

    .line 11
    .line 12
    .line 13
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 14
    .line 15
    const/16 v1, 0x1e

    .line 16
    .line 17
    if-lt v0, v1, :cond_0

    .line 18
    .line 19
    new-instance v2, Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    .line 20
    .line 21
    iget v2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 22
    .line 23
    int-to-float v2, v2

    .line 24
    iget v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 25
    .line 26
    int-to-float v3, v3

    .line 27
    invoke-static {v2, v3}, LI3/s;->i(FF)Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    .line 28
    .line 29
    .line 30
    move-result-object v2

    .line 31
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setRangeInfo(Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;)V

    .line 32
    .line 33
    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget v2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 36
    .line 37
    int-to-float v2, v2

    .line 38
    iget v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 39
    .line 40
    int-to-float v3, v3

    .line 41
    const/4 v4, 0x0

    .line 42
    const/4 v5, 0x0

    .line 43
    invoke-static {v5, v4, v2, v3}, Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;->obtain(IFFF)Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    .line 44
    .line 45
    .line 46
    move-result-object v2

    .line 47
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setRangeInfo(Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;)V

    .line 48
    .line 49
    .line 50
    :goto_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 51
    .line 52
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 53
    .line 54
    .line 55
    iget v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 56
    .line 57
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 58
    .line 59
    .line 60
    const-string v3, " / "

    .line 61
    .line 62
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    .line 64
    .line 65
    iget v3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 66
    .line 67
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 68
    .line 69
    .line 70
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {p1, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentDescription(Ljava/lang/CharSequence;)V

    .line 75
    .line 76
    .line 77
    if-lt v0, v1, :cond_1

    .line 78
    .line 79
    invoke-static {p1, v2}, LI3/s;->p(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;)V

    .line 80
    .line 81
    .line 82
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_3

    .line 87
    .line 88
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 89
    .line 90
    iget v1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 91
    .line 92
    if-ge v0, v1, :cond_2

    .line 93
    .line 94
    sget-object v0, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_FORWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 95
    .line 96
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V

    .line 97
    .line 98
    .line 99
    :cond_2
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 100
    .line 101
    if-lez v0, :cond_3

    .line 102
    .line 103
    sget-object v0, Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;->ACTION_SCROLL_BACKWARD:Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;

    .line 104
    .line 105
    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->addAction(Landroid/view/accessibility/AccessibilityNodeInfo$AccessibilityAction;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 106
    .line 107
    .line 108
    :catchall_0
    :cond_3
    return-void
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    invoke-super {p0, p1, p2}, Landroid/view/View;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 8
    .line 9
    .line 10
    move-result p1

    .line 11
    return p1

    .line 12
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getLayoutDirection()I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    const/4 v1, 0x1

    .line 17
    if-ne v0, v1, :cond_1

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    :goto_0
    const/16 v2, 0x15

    .line 23
    .line 24
    const/4 v3, -0x1

    .line 25
    if-ne p1, v2, :cond_3

    .line 26
    .line 27
    iget p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 28
    .line 29
    if-eqz v0, :cond_2

    .line 30
    .line 31
    const/4 v3, 0x1

    .line 32
    :cond_2
    add-int/2addr p1, v3

    .line 33
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->b(I)V

    .line 34
    .line 35
    .line 36
    return v1

    .line 37
    :cond_3
    const/16 v2, 0x16

    .line 38
    .line 39
    if-ne p1, v2, :cond_5

    .line 40
    .line 41
    iget p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 42
    .line 43
    if-eqz v0, :cond_4

    .line 44
    .line 45
    goto :goto_1

    .line 46
    :cond_4
    const/4 v3, 0x1

    .line 47
    :goto_1
    add-int/2addr p1, v3

    .line 48
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->b(I)V

    .line 49
    .line 50
    .line 51
    return v1

    .line 52
    :cond_5
    invoke-super {p0, p1, p2}, Landroid/view/View;->onKeyDown(ILandroid/view/KeyEvent;)Z

    .line 53
    .line 54
    .line 55
    move-result p1

    .line 56
    return p1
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

.method public final onMeasure(II)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 6
    .line 7
    .line 8
    move-result v1

    .line 9
    add-int/2addr v1, v0

    .line 10
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 11
    .line 12
    .line 13
    move-result v0

    .line 14
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 15
    .line 16
    .line 17
    move-result v2

    .line 18
    add-int/2addr v2, v0

    .line 19
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 20
    .line 21
    int-to-float v3, v0

    .line 22
    iget v4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->p:F

    .line 23
    .line 24
    mul-float v3, v3, v4

    .line 25
    .line 26
    add-int/lit8 v0, v0, -0x1

    .line 27
    .line 28
    const/4 v4, 0x0

    .line 29
    invoke-static {v4, v0}, Ljava/lang/Math;->max(II)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    int-to-float v0, v0

    .line 34
    iget v4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->q:F

    .line 35
    .line 36
    mul-float v0, v0, v4

    .line 37
    .line 38
    add-float/2addr v0, v3

    .line 39
    int-to-float v1, v1

    .line 40
    add-float/2addr v0, v1

    .line 41
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iget v1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->p:F

    .line 46
    .line 47
    int-to-float v2, v2

    .line 48
    add-float/2addr v1, v2

    .line 49
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    invoke-static {v0, p1}, Landroid/view/View;->resolveSize(II)I

    .line 54
    .line 55
    .line 56
    move-result p1

    .line 57
    invoke-static {v1, p2}, Landroid/view/View;->resolveSize(II)I

    .line 58
    .line 59
    .line 60
    move-result p2

    .line 61
    invoke-virtual {p0, p1, p2}, Landroid/view/View;->setMeasuredDimension(II)V

    .line 62
    .line 63
    .line 64
    return-void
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

.method public final onSizeChanged(IIII)V
    .locals 9

    .line 1
    invoke-super {p0, p1, p2, p3, p4}, Landroid/view/View;->onSizeChanged(IIII)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 5
    .line 6
    .line 7
    move-result p3

    .line 8
    sub-int/2addr p1, p3

    .line 9
    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    .line 10
    .line 11
    .line 12
    move-result p3

    .line 13
    sub-int/2addr p1, p3

    .line 14
    int-to-float p1, p1

    .line 15
    const/4 p3, 0x0

    .line 16
    invoke-static {p3, p1}, Ljava/lang/Math;->max(FF)F

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 21
    .line 22
    .line 23
    move-result p4

    .line 24
    sub-int/2addr p2, p4

    .line 25
    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    .line 26
    .line 27
    .line 28
    move-result p4

    .line 29
    sub-int/2addr p2, p4

    .line 30
    int-to-float p2, p2

    .line 31
    invoke-static {p3, p2}, Ljava/lang/Math;->max(FF)F

    .line 32
    .line 33
    .line 34
    move-result p2

    .line 35
    cmpg-float p4, p1, p3

    .line 36
    .line 37
    if-lez p4, :cond_8

    .line 38
    .line 39
    cmpg-float p4, p2, p3

    .line 40
    .line 41
    if-lez p4, :cond_8

    .line 42
    .line 43
    iget p4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 44
    .line 45
    if-gtz p4, :cond_0

    .line 46
    .line 47
    goto/16 :goto_5

    .line 48
    .line 49
    :cond_0
    int-to-float v0, p4

    .line 50
    iget v1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->p:F

    .line 51
    .line 52
    mul-float v0, v0, v1

    .line 53
    .line 54
    add-int/lit8 p4, p4, -0x1

    .line 55
    .line 56
    const/4 v1, 0x0

    .line 57
    invoke-static {v1, p4}, Ljava/lang/Math;->max(II)I

    .line 58
    .line 59
    .line 60
    move-result p4

    .line 61
    int-to-float p4, p4

    .line 62
    iget v2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->q:F

    .line 63
    .line 64
    mul-float p4, p4, v2

    .line 65
    .line 66
    add-float/2addr p4, v0

    .line 67
    const/high16 v0, 0x3f800000    # 1.0f

    .line 68
    .line 69
    cmpl-float v2, p4, p1

    .line 70
    .line 71
    if-lez v2, :cond_1

    .line 72
    .line 73
    div-float p4, p1, p4

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_1
    const/high16 p4, 0x3f800000    # 1.0f

    .line 77
    .line 78
    :goto_0
    iget v2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->p:F

    .line 79
    .line 80
    cmpl-float v3, v2, p2

    .line 81
    .line 82
    if-lez v3, :cond_2

    .line 83
    .line 84
    div-float v0, p2, v2

    .line 85
    .line 86
    :cond_2
    invoke-static {p4, v0}, Ljava/lang/Math;->min(FF)F

    .line 87
    .line 88
    .line 89
    move-result p4

    .line 90
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->p:F

    .line 91
    .line 92
    mul-float v0, v0, p4

    .line 93
    .line 94
    iput v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 95
    .line 96
    iget v2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->q:F

    .line 97
    .line 98
    mul-float v2, v2, p4

    .line 99
    .line 100
    iput v2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->s:F

    .line 101
    .line 102
    iget p4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 103
    .line 104
    int-to-float v2, p4

    .line 105
    mul-float v2, v2, v0

    .line 106
    .line 107
    add-int/lit8 p4, p4, -0x1

    .line 108
    .line 109
    invoke-static {v1, p4}, Ljava/lang/Math;->max(II)I

    .line 110
    .line 111
    .line 112
    move-result p4

    .line 113
    int-to-float p4, p4

    .line 114
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->s:F

    .line 115
    .line 116
    mul-float p4, p4, v0

    .line 117
    .line 118
    add-float/2addr p4, v2

    .line 119
    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    int-to-float v0, v0

    .line 124
    const/high16 v2, 0x3f000000    # 0.5f

    .line 125
    .line 126
    invoke-static {p1, p4, v2, v0}, Lw3/a0;->a(FFFF)F

    .line 127
    .line 128
    .line 129
    move-result p1

    .line 130
    iput p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->t:F

    .line 131
    .line 132
    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    .line 133
    .line 134
    .line 135
    move-result p1

    .line 136
    int-to-float p1, p1

    .line 137
    iget p4, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 138
    .line 139
    invoke-static {p2, p4, v2, p1}, Lw3/a0;->a(FFFF)F

    .line 140
    .line 141
    .line 142
    move-result p1

    .line 143
    iput p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->u:F

    .line 144
    .line 145
    iget p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->v:F

    .line 146
    .line 147
    sub-float/2addr p4, p1

    .line 148
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 149
    .line 150
    .line 151
    move-result p1

    .line 152
    const/high16 p2, 0x3e800000    # 0.25f

    .line 153
    .line 154
    cmpl-float p1, p1, p2

    .line 155
    .line 156
    if-lez p1, :cond_7

    .line 157
    .line 158
    iget p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 159
    .line 160
    iget-object p2, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->m:Landroid/graphics/Path;

    .line 161
    .line 162
    invoke-virtual {p2}, Landroid/graphics/Path;->reset()V

    .line 163
    .line 164
    .line 165
    cmpg-float p3, p1, p3

    .line 166
    .line 167
    if-gtz p3, :cond_3

    .line 168
    .line 169
    goto :goto_4

    .line 170
    :cond_3
    mul-float v2, v2, p1

    .line 171
    .line 172
    const p3, 0x3f051eb8    # 0.52f

    .line 173
    .line 174
    .line 175
    mul-float p3, p3, p1

    .line 176
    .line 177
    const p4, 0x3ef5c28f    # 0.48f

    .line 178
    .line 179
    .line 180
    mul-float p1, p1, p4

    .line 181
    .line 182
    const p4, 0x3ee66666    # 0.45f

    .line 183
    .line 184
    .line 185
    mul-float p4, p4, p1

    .line 186
    .line 187
    :goto_1
    const/16 v0, 0xa

    .line 188
    .line 189
    if-ge v1, v0, :cond_6

    .line 190
    .line 191
    int-to-double v3, v1

    .line 192
    const-wide v5, 0x3fe41b2f769cf0e0L    # 0.6283185307179586

    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    mul-double v3, v3, v5

    .line 198
    .line 199
    const-wide v5, -0x4006de04abbbd2e8L    # -1.5707963267948966

    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    add-double/2addr v3, v5

    .line 205
    rem-int/lit8 v0, v1, 0x2

    .line 206
    .line 207
    if-nez v0, :cond_4

    .line 208
    .line 209
    move v0, p1

    .line 210
    goto :goto_2

    .line 211
    :cond_4
    move v0, p4

    .line 212
    :goto_2
    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    .line 213
    .line 214
    .line 215
    move-result-wide v5

    .line 216
    float-to-double v7, v0

    .line 217
    mul-double v5, v5, v7

    .line 218
    .line 219
    double-to-float v0, v5

    .line 220
    add-float/2addr v0, v2

    .line 221
    invoke-static {v3, v4}, Ljava/lang/Math;->sin(D)D

    .line 222
    .line 223
    .line 224
    move-result-wide v3

    .line 225
    mul-double v3, v3, v7

    .line 226
    .line 227
    double-to-float v3, v3

    .line 228
    add-float/2addr v3, p3

    .line 229
    if-nez v1, :cond_5

    .line 230
    .line 231
    invoke-virtual {p2, v0, v3}, Landroid/graphics/Path;->moveTo(FF)V

    .line 232
    .line 233
    .line 234
    goto :goto_3

    .line 235
    :cond_5
    invoke-virtual {p2, v0, v3}, Landroid/graphics/Path;->lineTo(FF)V

    .line 236
    .line 237
    .line 238
    :goto_3
    add-int/lit8 v1, v1, 0x1

    .line 239
    .line 240
    goto :goto_1

    .line 241
    :cond_6
    invoke-virtual {p2}, Landroid/graphics/Path;->close()V

    .line 242
    .line 243
    .line 244
    :goto_4
    iget p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 245
    .line 246
    iput p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->v:F

    .line 247
    .line 248
    :cond_7
    return-void

    .line 249
    :cond_8
    :goto_5
    iput p3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 250
    .line 251
    iput p3, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->s:F

    .line 252
    .line 253
    return-void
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

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    .line 1
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_7

    .line 7
    .line 8
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 9
    .line 10
    if-lez v0, :cond_7

    .line 11
    .line 12
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->r:F

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    cmpg-float v0, v0, v2

    .line 16
    .line 17
    if-gtz v0, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 21
    .line 22
    .line 23
    move-result v0

    .line 24
    const/4 v2, 0x1

    .line 25
    if-eqz v0, :cond_5

    .line 26
    .line 27
    if-eq v0, v2, :cond_4

    .line 28
    .line 29
    const/4 v3, 0x2

    .line 30
    if-eq v0, v3, :cond_3

    .line 31
    .line 32
    const/4 v3, 0x3

    .line 33
    if-eq v0, v3, :cond_1

    .line 34
    .line 35
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 36
    .line 37
    .line 38
    move-result p1

    .line 39
    return p1

    .line 40
    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 41
    .line 42
    .line 43
    move-result-object p1

    .line 44
    if-eqz p1, :cond_2

    .line 45
    .line 46
    invoke-interface {p1, v1}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 47
    .line 48
    .line 49
    :cond_2
    return v2

    .line 50
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 51
    .line 52
    .line 53
    move-result p1

    .line 54
    invoke-virtual {p0, p1, v2}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->a(FZ)I

    .line 55
    .line 56
    .line 57
    move-result p1

    .line 58
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->b(I)V

    .line 59
    .line 60
    .line 61
    return v2

    .line 62
    :cond_4
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 63
    .line 64
    .line 65
    move-result p1

    .line 66
    invoke-virtual {p0, p1, v1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->a(FZ)I

    .line 67
    .line 68
    .line 69
    move-result p1

    .line 70
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->b(I)V

    .line 71
    .line 72
    .line 73
    invoke-super {p0}, Landroid/view/View;->performClick()Z

    .line 74
    .line 75
    .line 76
    return v2

    .line 77
    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 78
    .line 79
    .line 80
    move-result-object v0

    .line 81
    if-eqz v0, :cond_6

    .line 82
    .line 83
    invoke-interface {v0, v2}, Landroid/view/ViewParent;->requestDisallowInterceptTouchEvent(Z)V

    .line 84
    .line 85
    .line 86
    :cond_6
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    .line 87
    .line 88
    .line 89
    move-result p1

    .line 90
    invoke-virtual {p0, p1, v1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->a(FZ)I

    .line 91
    .line 92
    .line 93
    move-result p1

    .line 94
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->b(I)V

    .line 95
    .line 96
    .line 97
    return v2

    .line 98
    :cond_7
    :goto_0
    return v1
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

.method public final performAccessibilityAction(ILandroid/os/Bundle;)Z
    .locals 1

    .line 1
    invoke-super {p0, p1, p2}, Landroid/view/View;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    .line 2
    .line 3
    .line 4
    move-result p2

    .line 5
    const/4 v0, 0x1

    .line 6
    if-eqz p2, :cond_0

    .line 7
    .line 8
    return v0

    .line 9
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    .line 10
    .line 11
    .line 12
    move-result p2

    .line 13
    if-nez p2, :cond_1

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_1
    const/16 p2, 0x1000

    .line 17
    .line 18
    if-ne p1, p2, :cond_2

    .line 19
    .line 20
    iget p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 21
    .line 22
    add-int/2addr p1, v0

    .line 23
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->b(I)V

    .line 24
    .line 25
    .line 26
    return v0

    .line 27
    :cond_2
    const/16 p2, 0x2000

    .line 28
    .line 29
    if-ne p1, p2, :cond_3

    .line 30
    .line 31
    iget p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 32
    .line 33
    sub-int/2addr p1, v0

    .line 34
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->b(I)V

    .line 35
    .line 36
    .line 37
    return v0

    .line 38
    :cond_3
    :goto_0
    const/4 p1, 0x0

    .line 39
    return p1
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

.method public setNumStars(I)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 3
    .line 4
    .line 5
    move-result p1

    .line 6
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 7
    .line 8
    if-eq v0, p1, :cond_1

    .line 9
    .line 10
    iput p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->n:I

    .line 11
    .line 12
    iget v0, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 13
    .line 14
    if-le v0, p1, :cond_0

    .line 15
    .line 16
    iput p1, p0, Lcom/anagh/openliquid/customui/SmoothRatingBar;->o:I

    .line 17
    .line 18
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    .line 22
    .line 23
    .line 24
    :cond_1
    return-void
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

.method public setOnRatingChangeListener(LI3/t;)V
    .locals 0

    .line 1
    return-void
    .line 2
    .line 3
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

.method public setRating(F)V
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/anagh/openliquid/customui/SmoothRatingBar;->b(I)V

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
.end method
