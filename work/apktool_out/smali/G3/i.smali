.class public final LG3/i;
.super Landroid/view/animation/Animation;
.source "SourceFile"

# interfaces
.implements Landroid/view/animation/Animation$AnimationListener;


# instance fields
.field public final k:Landroid/widget/ImageView;

.field public final l:Lcom/anagh/openliquid/cropper/CropOverlayView;

.field public final m:[F

.field public final n:[F

.field public final o:Landroid/graphics/RectF;

.field public final p:Landroid/graphics/RectF;

.field public final q:[F

.field public final r:[F

.field public final s:Landroid/graphics/RectF;

.field public final t:[F

.field public final u:[F


# direct methods
.method public constructor <init>(Landroid/widget/ImageView;Lcom/anagh/openliquid/cropper/CropOverlayView;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/view/animation/Animation;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x8

    .line 5
    .line 6
    new-array v1, v0, [F

    .line 7
    .line 8
    iput-object v1, p0, LG3/i;->m:[F

    .line 9
    .line 10
    new-array v1, v0, [F

    .line 11
    .line 12
    iput-object v1, p0, LG3/i;->n:[F

    .line 13
    .line 14
    new-instance v1, Landroid/graphics/RectF;

    .line 15
    .line 16
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 17
    .line 18
    .line 19
    iput-object v1, p0, LG3/i;->o:Landroid/graphics/RectF;

    .line 20
    .line 21
    new-instance v1, Landroid/graphics/RectF;

    .line 22
    .line 23
    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    .line 24
    .line 25
    .line 26
    iput-object v1, p0, LG3/i;->p:Landroid/graphics/RectF;

    .line 27
    .line 28
    const/16 v1, 0x9

    .line 29
    .line 30
    new-array v2, v1, [F

    .line 31
    .line 32
    iput-object v2, p0, LG3/i;->q:[F

    .line 33
    .line 34
    new-array v2, v1, [F

    .line 35
    .line 36
    iput-object v2, p0, LG3/i;->r:[F

    .line 37
    .line 38
    new-instance v2, Landroid/graphics/RectF;

    .line 39
    .line 40
    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    .line 41
    .line 42
    .line 43
    iput-object v2, p0, LG3/i;->s:Landroid/graphics/RectF;

    .line 44
    .line 45
    new-array v0, v0, [F

    .line 46
    .line 47
    iput-object v0, p0, LG3/i;->t:[F

    .line 48
    .line 49
    new-array v0, v1, [F

    .line 50
    .line 51
    iput-object v0, p0, LG3/i;->u:[F

    .line 52
    .line 53
    iput-object p1, p0, LG3/i;->k:Landroid/widget/ImageView;

    .line 54
    .line 55
    iput-object p2, p0, LG3/i;->l:Lcom/anagh/openliquid/cropper/CropOverlayView;

    .line 56
    .line 57
    const-wide/16 p1, 0x12c

    .line 58
    .line 59
    invoke-virtual {p0, p1, p2}, Landroid/view/animation/Animation;->setDuration(J)V

    .line 60
    .line 61
    .line 62
    const/4 p1, 0x1

    .line 63
    invoke-virtual {p0, p1}, Landroid/view/animation/Animation;->setFillAfter(Z)V

    .line 64
    .line 65
    .line 66
    new-instance p1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    .line 67
    .line 68
    invoke-direct {p1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p0, p1}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    .line 72
    .line 73
    .line 74
    invoke-virtual {p0, p0}, Landroid/view/animation/Animation;->setAnimationListener(Landroid/view/animation/Animation$AnimationListener;)V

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


# virtual methods
.method public final applyTransformation(FLandroid/view/animation/Transformation;)V
    .locals 5

    .line 1
    iget-object p2, p0, LG3/i;->s:Landroid/graphics/RectF;

    .line 2
    .line 3
    iget-object v0, p0, LG3/i;->o:Landroid/graphics/RectF;

    .line 4
    .line 5
    iget v1, v0, Landroid/graphics/RectF;->left:F

    .line 6
    .line 7
    iget-object v2, p0, LG3/i;->p:Landroid/graphics/RectF;

    .line 8
    .line 9
    iget v3, v2, Landroid/graphics/RectF;->left:F

    .line 10
    .line 11
    invoke-static {v3, v1, p1, v1}, Lw3/a0;->a(FFFF)F

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    iput v1, p2, Landroid/graphics/RectF;->left:F

    .line 16
    .line 17
    iget v1, v0, Landroid/graphics/RectF;->top:F

    .line 18
    .line 19
    iget v3, v2, Landroid/graphics/RectF;->top:F

    .line 20
    .line 21
    invoke-static {v3, v1, p1, v1}, Lw3/a0;->a(FFFF)F

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    iput v1, p2, Landroid/graphics/RectF;->top:F

    .line 26
    .line 27
    iget v1, v0, Landroid/graphics/RectF;->right:F

    .line 28
    .line 29
    iget v3, v2, Landroid/graphics/RectF;->right:F

    .line 30
    .line 31
    invoke-static {v3, v1, p1, v1}, Lw3/a0;->a(FFFF)F

    .line 32
    .line 33
    .line 34
    move-result v1

    .line 35
    iput v1, p2, Landroid/graphics/RectF;->right:F

    .line 36
    .line 37
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    .line 38
    .line 39
    iget v1, v2, Landroid/graphics/RectF;->bottom:F

    .line 40
    .line 41
    invoke-static {v1, v0, p1, v0}, Lw3/a0;->a(FFFF)F

    .line 42
    .line 43
    .line 44
    move-result v0

    .line 45
    iput v0, p2, Landroid/graphics/RectF;->bottom:F

    .line 46
    .line 47
    iget-object v0, p0, LG3/i;->l:Lcom/anagh/openliquid/cropper/CropOverlayView;

    .line 48
    .line 49
    invoke-virtual {v0, p2}, Lcom/anagh/openliquid/cropper/CropOverlayView;->setCropWindowRect(Landroid/graphics/RectF;)V

    .line 50
    .line 51
    .line 52
    const/4 p2, 0x0

    .line 53
    const/4 v1, 0x0

    .line 54
    :goto_0
    iget-object v2, p0, LG3/i;->t:[F

    .line 55
    .line 56
    array-length v3, v2

    .line 57
    if-ge v1, v3, :cond_0

    .line 58
    .line 59
    iget-object v3, p0, LG3/i;->m:[F

    .line 60
    .line 61
    aget v3, v3, v1

    .line 62
    .line 63
    iget-object v4, p0, LG3/i;->n:[F

    .line 64
    .line 65
    aget v4, v4, v1

    .line 66
    .line 67
    invoke-static {v4, v3, p1, v3}, Lw3/a0;->a(FFFF)F

    .line 68
    .line 69
    .line 70
    move-result v3

    .line 71
    aput v3, v2, v1

    .line 72
    .line 73
    add-int/lit8 v1, v1, 0x1

    .line 74
    .line 75
    goto :goto_0

    .line 76
    :cond_0
    iget-object v1, p0, LG3/i;->k:Landroid/widget/ImageView;

    .line 77
    .line 78
    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    .line 79
    .line 80
    .line 81
    move-result v3

    .line 82
    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    invoke-virtual {v0, v2, v3, v4}, Lcom/anagh/openliquid/cropper/CropOverlayView;->h([FII)V

    .line 87
    .line 88
    .line 89
    :goto_1
    iget-object v2, p0, LG3/i;->u:[F

    .line 90
    .line 91
    array-length v3, v2

    .line 92
    if-ge p2, v3, :cond_1

    .line 93
    .line 94
    iget-object v3, p0, LG3/i;->q:[F

    .line 95
    .line 96
    aget v3, v3, p2

    .line 97
    .line 98
    iget-object v4, p0, LG3/i;->r:[F

    .line 99
    .line 100
    aget v4, v4, p2

    .line 101
    .line 102
    invoke-static {v4, v3, p1, v3}, Lw3/a0;->a(FFFF)F

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    aput v3, v2, p2

    .line 107
    .line 108
    add-int/lit8 p2, p2, 0x1

    .line 109
    .line 110
    goto :goto_1

    .line 111
    :cond_1
    invoke-virtual {v1}, Landroid/widget/ImageView;->getImageMatrix()Landroid/graphics/Matrix;

    .line 112
    .line 113
    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1, v2}, Landroid/graphics/Matrix;->setValues([F)V

    .line 116
    .line 117
    .line 118
    invoke-virtual {v1, p1}, Landroid/widget/ImageView;->setImageMatrix(Landroid/graphics/Matrix;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1}, Landroid/view/View;->invalidate()V

    .line 122
    .line 123
    .line 124
    invoke-virtual {v0}, Landroid/view/View;->invalidate()V

    .line 125
    .line 126
    .line 127
    return-void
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

.method public final onAnimationEnd(Landroid/view/animation/Animation;)V
    .locals 0

    .line 1
    iget-object p1, p0, LG3/i;->k:Landroid/widget/ImageView;

    .line 2
    .line 3
    invoke-virtual {p1}, Landroid/view/View;->clearAnimation()V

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

.method public final onAnimationRepeat(Landroid/view/animation/Animation;)V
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

.method public final onAnimationStart(Landroid/view/animation/Animation;)V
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
